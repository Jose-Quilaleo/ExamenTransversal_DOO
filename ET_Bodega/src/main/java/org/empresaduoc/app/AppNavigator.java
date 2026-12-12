package org.empresaduoc.app;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.empresaduoc.controller.FormController;
import org.empresaduoc.model.Carga;

public class AppNavigator {
    private static Stage mainStage;
    public static void setStage(Stage stage) { mainStage = stage; }
    public static void showView(String fxml, String title) {
        try {
            FXMLLoader loader = new FXMLLoader(AppNavigator.class.getResource("/view/" + fxml));
            Parent root = loader.load();
            mainStage.setTitle(title);
            mainStage.setScene(new Scene(root, 700, 450));
            mainStage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static void showViewWithData(String fxml, String title, Carga carga) {
        try {
            FXMLLoader loader = new FXMLLoader(AppNavigator.class.getResource("/view/" + fxml));
            Parent root = loader.load();
            //
            FormController controller = loader.getController();
            controller.initData(carga);
            //
            mainStage.setTitle(title);
            mainStage.setScene(new Scene(root, 700, 450));
            mainStage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
