package View;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;

public class GerenciadorDeFiguras {
    private ImageView image;
    private StackPane pane;

    public GerenciadorDeFiguras(String caminho) {
        image = new ImageView(new Image(getClass().getResource(caminho).toExternalForm()));
        pane = new StackPane(image);
        pane.setStyle("-fx-background-color: transparent;");
    }

    public void setImagem(String caminho) {
        image.setImage(new Image(getClass().getResourceAsStream(caminho)));
    }

    public void setRedimensionar(double x, double y) {
        image.setFitWidth(x);
        image.setFitHeight(y);
        image.setPreserveRatio(true);
    }

    public void setPosicao(double x, double y) {
        pane.setLayoutX(x);
        pane.setLayoutY(y);
    }

    public void setPosicaoX(double x) {
        pane.setLayoutX(x);
    }

    public void setPosicaoY(double y) {
        pane.setLayoutY(y);
    }

    public StackPane getPane() {
        return pane;
    }

    public ImageView getImage() {
       return image;
    } 
}
