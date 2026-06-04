package View;

import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.scene.layout.Pane;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.scene.control.TextField;
import javafx.geometry.Pos;
import javafx.scene.control.ComboBox;
import javafx.application.Platform;
import javafx.scene.layout.StackPane;
import javafx.scene.control.Button;

public class JanelaAviso {
   
   private Pane painelPrincipal;
   private Stage popUpStage;
   private VBox estruturaVertical;
   private Text mensagem;
   private ComboBox<String> selecionarDecodificacao;
   private ComboBox<String> selecionarProbabilidadeErro;
   private ComboBox<String> selecionarEnquadramento;
   private ConfigurarButao butaoOk;

    public JanelaAviso() {
        painelPrincipal = new Pane();          
        popUpStage = new Stage();
        popUpStage.initModality(Modality.APPLICATION_MODAL);
        popUpStage.setTitle("Aviso");
        Scene scene = new Scene(painelPrincipal, 200, 200); 
        popUpStage.setScene(scene);
        popUpStage.setResizable(false);
        popUpStage.setTitle("Aviso");
        estruturaVertical = new VBox();
        selecionarDecodificacao = new ComboBox<>();   
        selecionarProbabilidadeErro = new ComboBox<>();
        selecionarEnquadramento = new ComboBox<>();
    }
    
    public void iniciar() {       
       configurarPainelPrincipal(); 
       configurarComboBoxTipoDeCodificacao();
       configurarComboBoxSelecionarProbabilidadeErro();  
       configurarComboBoxSelecionarEnquadramento();
       configurarEstruturaVertical();
       configurarCampoTexto();
       configurarButaoOk();  
    }
    

    private void configurarComboBoxTipoDeCodificacao() {
          selecionarDecodificacao.getItems().addAll("Binaria", "Manchester", "Manchester Diferencial");
          selecionarDecodificacao.setValue("Binaria");
          selecionarDecodificacao.setPrefWidth(180);        
          selecionarDecodificacao.setStyle("-fx-background-color: #C0C0C0;" + 
                                           "-fx-font-size: 12px;" +
                                           "-fx-background-radius: 6;");
   } 

   
   private void configurarCampoTexto() {
           StackPane pane = new StackPane();
           pane.setPrefSize(120, 40);
           mensagem = new Text("Configure a rede");

          Platform.runLater(() -> {
              mensagem.setLayoutX(45-mensagem.getBoundsInLocal().getWidth()/2);  
              mensagem.setLayoutY((60-mensagem.getBoundsInLocal().getHeight())/2);              
          });                  
            mensagem.setStyle("-fx-font-size: 12px;" +
             "-fx-font-weight: bold;" +
             "-fx-fill: black;");

           pane.setLayoutX(40); pane.setLayoutY(5); 
           pane.setStyle("-fx-background-color: #C0C0C0;" + 
           "-fx-background-radius: 10;"); 
           pane.getChildren().add(mensagem);
           painelPrincipal.getChildren().add(pane);
   }


   private void configurarComboBoxSelecionarProbabilidadeErro() {
          selecionarProbabilidadeErro.getItems().addAll("0%", "10%", "20%", "30%", 
           "40%", "50%", "60%", "70%", "80%", "90%", "100%");
          selecionarProbabilidadeErro.setValue("0%");
          selecionarProbabilidadeErro.setPrefWidth(100);
          selecionarProbabilidadeErro.setStyle("-fx-background-color: #C0C0C0;" + 
                                           "-fx-font-size: 12px;" +
                                           "-fx-background-radius: 6;");
   }

   private void configurarComboBoxSelecionarEnquadramento() {
            selecionarEnquadramento.getItems().addAll("contagem de caracter", "insercao de Byte", "insercao de bit",
            "violacao da camada fisica");
            selecionarEnquadramento.setValue("contagem de caracter");
            selecionarEnquadramento.setPrefWidth(180);
            selecionarEnquadramento.setStyle("-fx-background-color: #C0C0C0;" + 
                                           "-fx-font-size: 12px;" +
                                           "-fx-background-radius: 6;");
            
   }

   private void configurarEstruturaVertical() {
          estruturaVertical.setSpacing(10); 
          estruturaVertical.getChildren().add(selecionarDecodificacao);
          estruturaVertical.getChildren().add(selecionarEnquadramento);
          estruturaVertical.getChildren().add(selecionarProbabilidadeErro);
          popUpStage.setOnShown(evente -> {
                   double largura = estruturaVertical.getWidth();
                   double altura = estruturaVertical.getHeight();
                   estruturaVertical.setLayoutX((200-largura)/2);
                   estruturaVertical.setLayoutY((200-altura)/2);                             
          });
          painelPrincipal.getChildren().add(estruturaVertical);
   }

   private void configurarButaoOk() {
        butaoOk = new ConfigurarButao(75,15+(200-25)/2+35+20,50,25,"ok");
        butaoOk.customizar("#C0C0C0", "black", "12", "BOLD", "6");
           
           butaoOk.getButton().setOnAction(e -> {
                   popUpStage .close();
           });
         
            butaoOk.getButton().setOnMouseEntered(e -> {
                    butaoOk.customizar("lightblue", "black", "12", "ARIAL","6");
            }); 
            butaoOk.getButton().setOnMouseExited(e -> {
                    butaoOk.customizar("#C0C0C0", "black", "12", "ARIAL","6");
            });
            butaoOk.getButton().setOnMousePressed(e -> {
                    butaoOk.customizar("#C0C0C0", "black", "12", "ARIAL","6");
            });
            
            butaoOk.getButton().setOnMouseReleased(e -> {
                   butaoOk.customizar("lightblue", "black", "12", "ARIAL","6");
            });
       


        painelPrincipal.getChildren().add(butaoOk.getButton());
   }  

    public void mostrarAviso() {
         popUpStage.showAndWait();
    }    

    

    private void configurarPainelPrincipal() {
          painelPrincipal.setStyle("-fx-background-color: #E0ffff;");
    }
    

    
    /********************************************************************************************
    * Metodo: getSelecionarDecodificacao
    * Funcao: Retorna o valor selecionado no ComboBox de decodificacao
    * Parametros: nenhum
    * Retorno: String -> valor selecionado
    ********************************************************************************************/
    public String getSelecionarDecodificacao() {
           return selecionarDecodificacao.getValue();
    }// fim do metodo getSelecionarDecodificacao

    public String getSelecionarEnquadramento() {
           return selecionarEnquadramento.getValue();
    }

    public String getSelecionarProbabilidade() {
           return selecionarProbabilidadeErro.getValue();
    }
}
