
package com.raven.model;

import javax.swing.Icon;
import javax.swing.ImageIcon;


public class Model_Menu {

   
    public String getName() {
        return name;
    }

   
    public void setName(String name) {
        this.name = name;
    }

   
    public String getIcon() {
        return icon;
    }

    
    public void setIcon(String icon) {
        this.icon = icon;
    }

  
    public MenuType getType() {
        return Type;
    }

    /**
     * @param Type the Type to set
     */
    public void setType(MenuType Type) {
        this.Type = Type;
    }

    public Model_Menu() {
    }

    public Model_Menu(String name, String icon, MenuType Type) {
        this.name = name;
        this.icon = icon;
        this.Type = Type;
    }
    
    private String name;
    private String icon;
    private MenuType Type;
    public Icon ToIcon(){
        
        return new ImageIcon(getClass().getResource("/com/raven/icon/"+icon+".png"));
        
    }
    public static enum MenuType{
    TITLE,MENU,EMPTY
}
    
    
}
