module exercises.last {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires mysql.connector.j;

    opens controladores to javafx.fxml;
    exports controladores;
    opens exercises.last to javafx.fxml;
    exports exercises.last;
    opens modelos to javafx.base;
    exports modelos;
}
