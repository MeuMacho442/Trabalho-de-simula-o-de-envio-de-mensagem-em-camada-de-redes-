/************************************************************************************************
* Autor............: Gustavo Henrique Oliveira Fernandes
* Matricula........: 202410104
* Inicio...........: -/08/2025 (entre 22 a 26)
* Ultima alteracao.: -/08/2025 (entre 22 a 30)
* Nome.............: CustomizarPainelEsquerdo
* Funcao...........: Classe responsavel por criar e configurar o painel esquerdo da interface,
*                    incluindo campo de texto, botao de envio e comboBox para selecao de decodificacao.
**************************************************************************************************/

package View;

import javafx.scene.layout.Pane;
import javafx.scene.control.TextArea;
import javafx.application.Platform;
import javafx.scene.control.ComboBox;

public class CustomizarPainelEsquerdo {
  
    private Pane painelEsquerdo;
    private TextArea campoTexto;
    private ConfigurarButao butao_enviar;
    private ConfigurarButao butao_configurar_rede;
    
    /********************************************************************************************
    * Metodo: Construtor CustomizarPainelEsquerdo
    * Funcao: Inicializa o painel esquerdo e os componentes basicos (botao e ComboBox)
    * Parametros: Pane pane -> painel onde os componentes serao adicionados
    * Retorno: nenhum
    ********************************************************************************************/
    public CustomizarPainelEsquerdo(Pane pane) {
          this.painelEsquerdo = pane;
          this.butao_enviar = new ConfigurarButao("Codificar");
          this.butao_configurar_rede = new ConfigurarButao("Configurar Rede");
          painelEsquerdo.setStyle("-fx-background-color: #f3f3f3;");
          painelEsquerdo.setLayoutY(500);  
          painelEsquerdo.setPrefSize(900, 200);          
    }   

    /********************************************************************************************
    * Metodo: iniciar
    * Funcao: Configura todos os componentes do painel (campo de texto, botao e ComboBox) e
    *         adiciona-os ao painel esquerdo
    * Parametros: nenhum
    * Retorno: nenhum
    ********************************************************************************************/
    public void iniciar() {
          ConfigurarCampoTexto();
          ConfigurarButaoEnviar();
          ConfigurarButaoConfigurarRede();
          painelEsquerdo.getChildren().add(campoTexto);
          painelEsquerdo.getChildren().add(butao_enviar.getButton());
          painelEsquerdo.getChildren().add(butao_configurar_rede.getButton());

    }// fim do metodo iniciar
   
     
    /********************************************************************************************
    * Metodo: ConfigurarCampoTexto
    * Funcao: Inicializa e estiliza o campo de texto para insercao de mensagens
    * Parametros: nenhum
    * Retorno: nenhum
    ********************************************************************************************/ 
   private void ConfigurarCampoTexto() {
          campoTexto = new TextArea();
          campoTexto.setWrapText(true);
          campoTexto.setStyle("-fx-text-alignment: left; -fx-alignment: top-left;" +
                              "-fx-control-inner-background: black;" +
                              "-fx-text-fill: #00FF00;" +
                              "-fx-font-size: 12px;" +
                              "-fx-prompt-text-fill: #008000;");
          campoTexto.setPrefWidth(500);
          campoTexto.setPrefHeight(80);
          campoTexto.setLayoutX(5);
          campoTexto.setLayoutY(15);  
          //campoTexto.setLayoutY(5);              
          campoTexto.setPromptText("Insira a mensagem a ser codificada: ");
   }//fim do metodo ConfigurarCampoTexto
 
    /********************************************************************************************
    * Metodo: ConfigurarButaoEnviar
    * Funcao: Configura o estilo, posicao e dimensao do botao de envio
    * Parametros: nenhum
    * Retorno: nenhum
    ********************************************************************************************/
    private void ConfigurarButaoEnviar() {
           butao_enviar.customizar("#C0C0C0", "black", "12", "ARIAL","6");
           Platform.runLater(() -> {
             //butao_enviar.setPosicao(10,10+(int)campoTexto.getHeight());
             butao_enviar.setPosicao(5,105);
             butao_enviar.setDimensaoX(110);
             
           });  
    }//fim do metodo ConfigurarButaoEnviar
    
    private void ConfigurarButaoConfigurarRede() {
          butao_configurar_rede.customizar("#C0C0C0", "black", "12", "ARIAL","6");
          Platform.runLater(() -> {
             butao_configurar_rede.setPosicao((int)campoTexto.getWidth()-(int)butao_configurar_rede.getButton().getWidth(),105);
             butao_configurar_rede.setDimensaoX(110);
             //System.out.println(10+(int)campoTexto.getHeight());
           });
    }
    
    /********************************************************************************************
    * Metodo: getCampoTexto
    * Funcao: Retorna o TextArea utilizado para insercao de mensagem
    * Parametros: nenhum
    * Retorno: TextArea -> campo de texto
    ********************************************************************************************/
    public TextArea getCampoTexto() {
           return campoTexto;
    }// fim do metodo getCampoTexto
    
    /********************************************************************************************
    * Metodo: getButao_enviar
    * Funcao: Retorna o botao de envio configurado
    * Parametros: nenhum
    * Retorno: ConfigurarButao -> botao de envio
    ********************************************************************************************/
    public ConfigurarButao getButao_enviar() {
           return butao_enviar;
    }
    
    public ConfigurarButao getButao_Configurar_rede() {
           return butao_configurar_rede;
    }

}//fim da classe
