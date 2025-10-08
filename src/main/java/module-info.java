module org.sysimc {
    requires javafx.controls;
    requires javafx.fxml;


    opens org to javafx.fxml;
    exports org;
    exports org.controller to javafx.fxml;
    opens org.controller to javafx.fxml;
    exports org.view;
    opens org.view to javafx.fxml;
}