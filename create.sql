-- public.categoria definition

-- Drop table

-- DROP TABLE public.categoria;

CREATE TABLE public.categoria (
    nombre varchar(60) NOT NULL,
    descripcion varchar(500) NULL,
    CONSTRAINT categoria_pkey PRIMARY KEY (nombre)
);

-- public.libro definition

-- Drop table

-- DROP TABLE public.libro;

CREATE TABLE public.libro (
    id_libro int4 NOT NULL DEFAULT nextval('seq_libro_id_libro'::regclass),
    titulo varchar(150) NOT NULL,
    isbn bpchar(13) NOT NULL,
    editorial varchar(100) NULL,
    paginas int4 NULL,
    ano varchar(4) NULL,
    CONSTRAINT libro_pkey PRIMARY KEY (id_libro)
);

-- public.usuario definition

-- Drop table

-- DROP TABLE public.usuario;

CREATE TABLE public.usuario (
    id_usuario varchar(10) NOT NULL,
    clave varchar(8) NOT NULL,
    nombre varchar(150) NOT NULL,
    direccion varchar(200) NULL,
    email varchar(30) NOT NULL,
    tipo_usuario varchar(15) NULL DEFAULT 'Normal'::character varying,
    CONSTRAINT usuario_pkey PRIMARY KEY (id_usuario),
    CONSTRAINT usuario_tipo_usuario_check CHECK (((tipo_usuario)::text = ANY ((ARRAY['Normal'::character varying, 'Administrador'::character varying])::text[])))
);

-- public.autor definition

-- Drop table

-- DROP TABLE public.autor;

CREATE TABLE public.autor (
    libro int4 NOT NULL DEFAULT currval('seq_libro_id_libro'::regclass),
    nombre varchar(100) NOT NULL,
    orden int4 NOT NULL,
    CONSTRAINT autor_pkey PRIMARY KEY (libro, nombre),
    CONSTRAINT autor_libro_fkey FOREIGN KEY (libro) REFERENCES public.libro(id_libro) ON DELETE CASCADE ON UPDATE CASCADE
);

-- public.ejemplar definition

-- Drop table

-- DROP TABLE public.ejemplar;

CREATE TABLE public.ejemplar (
    libro int4 NOT NULL DEFAULT currval('seq_libro_id_libro'::regclass),
    num_ejemplar int4 NOT NULL,
    ano_compra varchar(4) NOT NULL,
    localizador varchar(25) NOT NULL,
    CONSTRAINT ejemplar_pkey PRIMARY KEY (libro, num_ejemplar),
    CONSTRAINT ejemplar_libro_fkey FOREIGN KEY (libro) REFERENCES public.libro(id_libro) ON DELETE RESTRICT ON UPDATE CASCADE
);

-- public.prestamos definition

-- Drop table

-- DROP TABLE public.prestamos;

CREATE TABLE public.prestamos (
    id_prestamo serial4 NOT NULL,
    id_usuario varchar(10) NOT NULL,
    id_libro int4 NOT NULL,
    num_ejemplar int4 NOT NULL,
    fecha_prestamo date NOT NULL DEFAULT CURRENT_DATE,
    fecha_devolucion date NULL,
    CONSTRAINT prestamos_pkey PRIMARY KEY (id_prestamo),
    CONSTRAINT fk_ejemplar FOREIGN KEY (id_libro,num_ejemplar) REFERENCES public.ejemplar(libro,num_ejemplar) ON DELETE RESTRICT ON UPDATE CASCADE,
    CONSTRAINT fk_usuario FOREIGN KEY (id_usuario) REFERENCES public.usuario(id_usuario) ON DELETE RESTRICT ON UPDATE CASCADE
);

-- public.cat_tiene_libro definition

-- Drop table

-- DROP TABLE public.cat_tiene_libro;

CREATE TABLE public.cat_tiene_libro (
    categoria varchar(60) NOT NULL,
    libro int4 NOT NULL DEFAULT currval('seq_libro_id_libro'::regclass),
    CONSTRAINT cat_tiene_libro_pkey PRIMARY KEY (categoria, libro),
    CONSTRAINT cat_tiene_libro_categoria_fkey FOREIGN KEY (categoria) REFERENCES public.categoria(nombre) ON DELETE RESTRICT ON UPDATE CASCADE,
    CONSTRAINT cat_tiene_libro_libro_fkey FOREIGN KEY (libro) REFERENCES public.libro(id_libro) ON DELETE CASCADE ON UPDATE CASCADE
);

-- public.devolucion definition

-- Drop table

-- DROP TABLE public.devolucion;

CREATE TABLE public.devolucion (
    id_devolucion serial4 NOT NULL,
    id_prestamo int4 NOT NULL,
    fecha_devolucion date NOT NULL DEFAULT CURRENT_DATE,
    CONSTRAINT devolucion_pkey PRIMARY KEY (id_devolucion)
);



CREATE OR REPLACE FUNCTION public.controla_secuencias_libro()
 RETURNS trigger
 LANGUAGE plpgsql
AS $function$
declare
    ejemplar integer;
begin
  case TG_OP
    when 'INSERT' then
      execute 'create sequence seq_ejemplares_libro_'||cast(NEW.id_libro as text);
      return new;
    when 'UPDATE' then
      IF OLD.id_libro <> NEW.id_libro THEN
         ejemplar:=nextval('seq_ejemplares_libro_'||cast(OLD.id_libro as text));
         execute 'drop sequence seq_ejemplares_libro_'||cast(OLD.id_libro as text);
         execute 'create sequence seq_ejemplares_libro_'||cast(NEW.id_libro as text)|| ' start '||cast(ejemplar as text);
      END IF;
      return new;
    when 'DELETE' then 
      execute 'drop sequence seq_ejemplares_libro_'||cast(OLD.id_libro as text);
      return old;
    else null;
  end case;
end;
$function$
;


CREATE OR REPLACE FUNCTION public.evitar_borrado_categoria_con_libros()
 RETURNS trigger
 LANGUAGE plpgsql
AS $function$
BEGIN
    IF EXISTS (SELECT 1 FROM cat_tiene_libro WHERE cat_tiene_libro.categoria = OLD.nombre) THEN
        RAISE EXCEPTION 'No se puede eliminar la categoría porque tiene libros asignados';
    END IF;
    RETURN OLD;
END;
$function$
;


CREATE OR REPLACE FUNCTION public.evitar_borrado_ejemplar_prestado()
 RETURNS trigger
 LANGUAGE plpgsql
AS $function$
BEGIN
    IF EXISTS (SELECT 1 FROM prestamo WHERE prestamo.id_libro = OLD.libro AND prestamo.num_ejemplar = OLD.num_ejemplar AND prestamo.fecha_devolucion IS NULL) THEN
        RAISE EXCEPTION 'No se puede eliminar el ejemplar porque está prestado';
    END IF;
    RETURN OLD;
END;
$function$
;


CREATE OR REPLACE FUNCTION public.evitar_borrado_usuario_con_prestamos()
 RETURNS trigger
 LANGUAGE plpgsql
AS $function$
BEGIN
    IF EXISTS (
        SELECT 1 
        FROM prestamos 
        WHERE prestamos.id_usuario = OLD.id_usuario 
          AND prestamos.fecha_devolucion IS NULL
    ) THEN
        RAISE EXCEPTION 'No se puede eliminar el usuario % porque tiene préstamos activos', OLD.id_usuario;
    END IF;
    RETURN OLD;
END;
$function$
;


CREATE OR REPLACE FUNCTION public.introduce_num_ejemplar()
 RETURNS trigger
 LANGUAGE plpgsql
AS $function$
begin
  new.num_ejemplar:=nextval('seq_ejemplares_libro_'||cast(new.libro as text));
  return new;
end;
$function$
;



create trigger afterlibros after
insert
    or
delete
    or
update
    on
    public.libro for each row execute function controla_secuencias_libro();


create trigger trigger_evitar_borrado_categoria before
delete
    on
    public.categoria for each row execute function evitar_borrado_categoria_con_libros();


create trigger trigger_evitar_borrado_ejemplar before
delete
    on
    public.ejemplar for each row execute function evitar_borrado_ejemplar_prestado();


create trigger trigger_evitar_borrado_usuario before
delete
    on
    public.usuario for each row execute function evitar_borrado_usuario_con_prestamos();


create trigger beforeinsertejemplares before
insert
    on
    public.ejemplar for each row execute function introduce_num_ejemplar();


create trigger trigger_evitar_borrado_cat_tiene_libro before
delete
    on
    public.cat_tiene_libro for each row execute function evitar_borrado_categoria_con_libros();

