module io.jfxdevelop.demo2 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens io.jfxdevelop.demo2 to javafx.fxml;
    exports io.jfxdevelop.demo2;
}