/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

import aplicacion.Categoria;
import java.util.List;
import javax.swing.table.*;

/**
 *
 * @author alumnogreibd
 */
public class ModeloTablaCategorias extends AbstractTableModel {
    
    private List<Categoria> categorias;
    private final String[] columnas = {"Nombre", "Descripción"};

    public ModeloTablaCategorias(List<Categoria> categorias) {
        this.categorias = categorias;
    }

    @Override
    public int getRowCount() {
        return categorias.size();
    }

    @Override
    public int getColumnCount() {
        return columnas.length;
    }

    @Override
    public String getColumnName(int col) {
        return columnas[col];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Categoria categoria = categorias.get(rowIndex);
        return (columnIndex == 0) ? categoria.getNombre() : categoria.getDescripcion();
    }

    public void setCategorias(List<Categoria> nuevasCategorias) {
        this.categorias = nuevasCategorias;
        fireTableDataChanged();
    }

    public Categoria getCategoriaAt(int rowIndex) {
        return categorias.get(rowIndex);
    }
    
}
