module com.example.fafa {
    requires javafx.controls;
    requires javafx.fxml;
    requires jakarta.persistence;
    requires org.hibernate.orm.core;
    requires java.naming;
    requires java.desktop;
    requires org.hibernate.validator;
    requires org.postgresql.jdbc;
    requires jakarta.validation;
    opens com.example.fafa to javafx.fxml;
    opens com.example.fafa.model to org.hibernate.orm.core, javafx.base;
    exports com.example.fafa;
    exports com.example.fafa.controller.performance;
    opens com.example.fafa.controller.performance to javafx.fxml;
    opens com.example.fafa.util to org.hibernate.orm.core;
    exports com.example.fafa.controller.componenttype;
    opens com.example.fafa.controller.componenttype to javafx.fxml;
    exports com.example.fafa.controller.computer;
    opens com.example.fafa.controller.computer to javafx.fxml;
}
