package lk.ijse.util;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.AnchorPane;

public class NavigationUtil {

    public static void loadUI(AnchorPane container, String fxml) {
        try {
                Parent root = FXMLLoader.load(
                    NavigationUtil.class.getResource("/lk/ijse/" + fxml)
                );

            container.getChildren().clear();
            container.getChildren().add(root);

            AnchorPane.setTopAnchor(root, 0.0);
            AnchorPane.setBottomAnchor(root, 0.0);
            AnchorPane.setLeftAnchor(root, 0.0);
            AnchorPane.setRightAnchor(root, 0.0);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
