module fxministudio {
    requires transitive javafx.controls;
    requires transitive javafx.graphics;
    requires transitive javafx.base;
    requires java.desktop;
    
    exports com.fxministudio;
    exports com.fxministudio.view;
    exports com.fxministudio.controller;
    exports com.fxministudio.model;
    exports com.fxministudio.service;
}
