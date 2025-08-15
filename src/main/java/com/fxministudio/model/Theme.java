package com.fxministudio.model;

public class Theme {
    private final String name;
    private final String cssFile;
    private final boolean isDark;
    
    public Theme(String name, String cssFile, boolean isDark) {
        super();
        this.name = name;
        this.cssFile = cssFile;
        this.isDark = isDark;
    }
    
    public String getName() { return name; }
    public String getCssFile() { return cssFile; }
    public boolean isDark() { return isDark; }
    
    @Override
    public String toString() {
        return name;
    }
}
