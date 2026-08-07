module com.soda3x.rundead.client {
  requires transitive javafx.controls;
  requires transitive javafx.fxml;
  requires atlantafx.base;
  requires transitive javafx.graphics;
  requires org.kordamp.ikonli.javafx;
  requires org.slf4j;
  requires java.net.http;
  requires java.desktop;
  opens com.soda3x.rundead.client to javafx.controls, javafx.fxml, javafx.graphics;
  opens com.soda3x.rundead.client.gui to javafx.controls, javafx.fxml, javafx.graphics;
  exports com.soda3x.rundead.client;
}