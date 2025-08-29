/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.raven.swing;

import com.raven.model.Model_Menu;
import java.awt.Component;
import javax.swing.DefaultListCellRenderer;
import javax.swing.DefaultListModel;
import javax.swing.JList;
import javax.swing.ListCellRenderer;

/**
 *
 * @author UltraBook 3.1
 */
public class ListMenu <E extends Object> extends JList<E> {
    private final DefaultListModel model;
    public ListMenu(){
        model = new DefaultListModel();
        setModel(model);
    }

    @Override
    public ListCellRenderer<? super E> getCellRenderer() {
        return  new DefaultListCellRenderer(){
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object o, int index, boolean isSelected, boolean cellHasFocus) {
                Model_Menu data;
                if (o instanceof Model_Menu){
                    data= (Model_Menu)o;
                    
                }else{
                    data = new Model_Menu("",o + "", Model_Menu.MenuType.EMPTY);
                }
                Menuitem item = new Menuitem(data);
                return item;
            }
            
     
        };
    }
    public void addItem (Model_Menu data){
        model.addElement(data);
    }
}
    

