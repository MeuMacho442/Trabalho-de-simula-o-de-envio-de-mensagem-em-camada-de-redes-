/************************************************************************************************
*Autor............: Gustavo Henrique Oliveira Fernandes
*Matricula........: 202410104
*Inicio...........: 22/08/2025
*Ultima alteracao.: 30/08/2025
*Nome.............: Janela
*Funcao...........: Estabelecer o alocamento de componentes de butões na tela de interação com o usuário. 
**************************************************************************************************/

//Importações necessarias para a implementaçao funcional
package View;
import javafx.stage.Stage;
import javafx.scene.layout.Pane;
import javafx.scene.control.TextArea;
import javafx.scene.Scene;
import javafx.scene.paint.Color;
import javafx.stage.StageStyle;
import javafx.scene.layout.StackPane;
import javafx.scene.control.Label;
import javafx.application.Platform;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;

public class Janela {
      
      private Stage primaryStage; //instancia da classe para alocar a cena raiz de execucao
      private Pane primeiraJanela; //Painel principal, sendo o node raiz de alocoamento de componentes em tela
      private Pane painel_esquerdo; //Node principal para alocar os componentes de iteracao com o usuario 
      private CustomizarPainelEsquerdo customizar; //instancia da classe responsavel por customizar a o painel principal de interação com o usuario 
      private GerenciadorDeFiguras figuraComputador; //Esttabelece a imagem a ser alocadoa para representar o Emissor
      private GerenciadorDeFiguras figuraSegundoComputador; //Esttabelece a imagem a ser alocadoa para representar o receptor
      private PainelDeRoalgem interfaceMessagemEmissora; //Estabelece uma interface que simula o envio e recebimento de mensagens entre o receptor e emissor
      private PainelDeRoalgem interfaceMessagemReceptora; //Estabelece uma interface que simula o envio e recebimento de mensagens entre o receptor e emissor
      private static Pane MeioDeComunicao; //Painel que estabelece uma simulacao do meio de comunicao entre o envio de sinal
      private JanelaAviso janelaAviso;
      
      
     /********************************************************************************************
     * Metodo: Construtor da classe Janela
     * Funcao: Instancia e inicializa o alocamento de componentes na tela
     * Parametros: stage - instancia da classe Stage, fundamental para estabelecer o node
     *             raiz da interface  
     * Retorno: retorna a instância da classe  
     ********************************************************************************************/

      public Janela(Stage stage) {
            this.primaryStage = stage;
            configurarJanela(); 
      }// fim do construtor janela

     /********************************************************************************************
     * Metodo: configurarJanela
     * Funcao: estableece a cena principal e carrega todos os componentes de iteracao da tela, chamando as fucoes auxiliares como:
     *          ->  configurarPrimeiraJanela()
     *          ->  ConfigurarPaineEsquerdo()
     *          ->  ConfigurarCanalMeioComunicacao()
     * Parametros: vazio  
     * Retorno: vazio  
     ********************************************************************************************/      
      private void configurarJanela() {
             this.primeiraJanela = new Pane();  
             interfaceMessagemEmissora = new PainelDeRoalgem(0);
             interfaceMessagemReceptora = new PainelDeRoalgem(0);           
             configurarPrimeiraJanela();
             ConfigurarPaineEsquerdo();
             ConfigurarCanalMeioComunicacao();
             Scene scene = new Scene(primeiraJanela, 900, 650);
             primaryStage.setScene(scene);               
             primaryStage.setResizable(false); 
             primaryStage.show();
             primaryStage.setTitle("Simulador");
             primeiraJanela.requestFocus();
             janelaAviso = new JanelaAviso();
             janelaAviso.iniciar();
      } // fim do metodo configurarJanela 
    
     /********************************************************************************************
     * Metodo: configurarPrimeiraJanela
     * Funcao: instancia os componentes de representacao do emissor e receptor na tela, define sua posicao e o redimensiona  
     *         estiliza a cor de fundo do painel raiz. Ademais, chama os metodos:
     *         -> ConfigurarFiguraEmisssor()
     *         -> ConfigurarFiguraReceptor() 
     * Parametros: vazio  
     * Retorno: vazio  
     ********************************************************************************************/
      private void configurarPrimeiraJanela() {
             primeiraJanela.setStyle("-fx-background-color: #FFDBBB;");
             //configura componente node figura
             figuraComputador = new GerenciadorDeFiguras("/img/imagem01.png");
             figuraComputador.setPosicao(20,100); 
             figuraComputador.setRedimensionar(250,250);
             
             figuraSegundoComputador = new GerenciadorDeFiguras("/img/imagem01.png");
             figuraSegundoComputador.setRedimensionar(250,250);
             Platform.runLater(() -> {
                       figuraSegundoComputador.setPosicao(primeiraJanela.getWidth()-(20+ figuraSegundoComputador.getPane().getWidth()), 100);
             });
             //configura componente node texto 
             ConfigurarFiguraEmisssor();
             ConfigurarFiguraReceptor();
      }// fim do metodo configurarPrimeiraJanela

      
    /********************************************************************************************
     * Metodo: configurarPrimeiraJanela
     * Funcao: instancia os componentes de representacao do canal de envio de sinal digital entre o emissor e o receptor. Definido seu tamnho, largura e posica           
     * Parametros: vazio  
     * Retorno: vazio  
     ********************************************************************************************/
      private void ConfigurarCanalMeioComunicacao() {
             MeioDeComunicao = new Pane();
             MeioDeComunicao.setPrefWidth(620);
             MeioDeComunicao.setPrefHeight(80);
             MeioDeComunicao.setLayoutX(140);
             MeioDeComunicao.setLayoutY(390);
             MeioDeComunicao.setStyle("-fx-background-color: black;");
             Rectangle clip = new Rectangle(620, 80);
             MeioDeComunicao.setClip(clip);
             primeiraJanela.getChildren().add(MeioDeComunicao);
      } //fim do metodo ConfigurarCanalMeioComunicacao

      
     /********************************************************************************************
     * Metodo: ConfigurarFiguraReceptor
     * Funcao: Estabelece uma label em que indica o receptor da mensagem, aloca-o em um StackPane, desenha linhas que representa sua ligacao com
               o canal de comunicacao entre os diferentes os dois nodes da redes que representam o receptor e o emissor. Bem como aloca a interface que
               simula o registro de mensagens enviados pelo emissor. Ademais aloca tres nos componentes de telas - como o node figuraSegundoComputador, o  
               node panelTextoReceptor, o node interfaceMessagemReceptora - em relacao a node raiz da cena.             
     * Parâmetros: vazio  
     * Retorno: vazio  
     ********************************************************************************************/

      private void ConfigurarFiguraReceptor() {
           Label TextoReceptor = new Label("Receptor");
                 TextoReceptor.setTextFill(Color.WHITE);
                 TextoReceptor.setFont(Font.font("BOLD", 16));
                 
           StackPane panelTextoReceptor = new StackPane(TextoReceptor);
                 panelTextoReceptor.setStyle("-fx-background-color: red;" + 
                                                  "-fx-background-radius: 20px;");
                 panelTextoReceptor.setPrefWidth(90);                                 
                 panelTextoReceptor.setPrefHeight(20);
               
                 Platform.runLater(() -> {
                     panelTextoReceptor.setLayoutX(primeiraJanela.getWidth()-(20+ figuraSegundoComputador.getPane().getWidth()) + (figuraSegundoComputador.getPane().getWidth()-panelTextoReceptor.getWidth())/2);
                     panelTextoReceptor.setLayoutY(160-panelTextoReceptor.getHeight());
                     double x1 = primeiraJanela.getWidth()-(20+ figuraSegundoComputador.getPane().getWidth()) + figuraSegundoComputador.getPane().getWidth()/2;
                     double y1 = 40+figuraSegundoComputador.getPane().getHeight();
                     double x2 = primeiraJanela.getWidth()-(20+ figuraSegundoComputador.getPane().getWidth()) + figuraSegundoComputador.getPane().getWidth()/2;
                     double y2 = 140+figuraSegundoComputador.getPane().getHeight();
                     Line line = new Line(x1, y1, x2, y2);
                     line.setStroke(Color.BLACK); 
                     primeiraJanela.getChildren().add(line);
                 });        
                  interfaceMessagemReceptora.setPosicao(676,170);
                  interfaceMessagemReceptora.setTamanho(158, 97);
         
                  primeiraJanela.getChildren().add(figuraSegundoComputador.getPane());
                  primeiraJanela.getChildren().add(panelTextoReceptor);
                  primeiraJanela.getChildren().add(interfaceMessagemReceptora.getPainel());
      }  //fim do metodo ConfigurarFiguraReceptor

     /********************************************************************************************
     * Metodo: ConfigurarFigura Emisssor
     * Funcao: Mesma funcao do metodo anterior, no entanto alocando os nodes: figuraComputador, panelTextoEmissor, interfaceMessagemEmissora em relacao ao 
               node raiz da cena
     * Parametros: vazio  
     * Retorno: vazio  
     ********************************************************************************************/
      private void ConfigurarFiguraEmisssor() {
           Label TextoEmissor = new Label("Emissor");
                   TextoEmissor.setTextFill(Color.WHITE);
                   TextoEmissor.setFont(Font.font("BOLD", 16));
             StackPane panelTextoEmissor = new StackPane(TextoEmissor);
                       panelTextoEmissor.setStyle("-fx-background-color: blue;" + 
                                                  "-fx-background-radius: 20px;");
                       panelTextoEmissor.setPrefWidth(90);
                       panelTextoEmissor.setPrefHeight(20);
                         
             Platform.runLater(() -> { 
                      panelTextoEmissor.setLayoutX(20+(figuraComputador.getPane().getWidth()-panelTextoEmissor.getWidth())/2); 
                      panelTextoEmissor.setLayoutY(160-panelTextoEmissor.getHeight());
                      double x1 = 20+figuraComputador.getPane().getWidth()/2; double y1 = 40+figuraComputador.getPane().getHeight();
                      double x2 = 20+figuraComputador.getPane().getWidth()/2; double y2 = 140+figuraComputador.getPane().getHeight();
                     // System.out.println(x2 + " " + y2);
                      Line line = new Line(x1, y1, x2, y2);
                      line.setStroke(Color.BLACK); 
                      primeiraJanela.getChildren().add(line);
             });
             
             
             interfaceMessagemEmissora.setPosicao(65.5,170);
             interfaceMessagemEmissora.setTamanho(158, 97);
             
             primeiraJanela.getChildren().add(figuraComputador.getPane());
             primeiraJanela.getChildren().add(panelTextoEmissor);
             primeiraJanela.getChildren().add(interfaceMessagemEmissora.getPainel());
      } // fim do metodo ConfigurarFiguraEmisssor

      
     /********************************************************************************************
     * Metodo: ConfigurarPaineEsquerdo()
     * Funcao: Chama a instancia da classe CustomizarPainelEsquerdo, reponsavel por estilizar esse no na arvore de componentes. Bem como o aloca para
               se tornar node filho da raiz da cena
     * Parametros: vazio  
     * Retorno: vazio  
     ********************************************************************************************/
      private void ConfigurarPaineEsquerdo() {
              this.painel_esquerdo = new Pane();
              customizar = new CustomizarPainelEsquerdo(painel_esquerdo);
              customizar.iniciar(); 
              primeiraJanela.getChildren().add(painel_esquerdo);
      }  // fim do metodo ConfigurarPaineEsquerdo 
      
      public void emissaoAviso() {
           janelaAviso.mostrarAviso();
      }     

     /********************************************************************************************
     * Metodo: getInterfaceMessagemReceptora
     * Funcao: retornar a instancia interfaceMessagemReceptora da classe PainelDeRoalgem
     * Parametros: vazio  
     * Retorno: vazio  
     ********************************************************************************************/

      public PainelDeRoalgem getInterfaceMessagemReceptora() {
            return interfaceMessagemReceptora; 
      }

     /********************************************************************************************
     * Metodo: getInterfaceMessagemEmissora
     * Funcao: retornar a instancia rfaceMessagemEmissora da classe PainelDeRoalgem
     * Parametros: vazio  
     * Retorno: vazio  
     ********************************************************************************************/
      public PainelDeRoalgem getInterfaceMessagemEmissora() {
            return interfaceMessagemEmissora; 
      }// fim do metodo ConfigurarPaineEsquerdo

     /********************************************************************************************
     * Metodo: getCustomizar()
     * Funcao: retornar a instancia customizar da classe CustomizarPainelEsquerdo
     * Parametros: vazio  
     * Retorno: vazio  
     ********************************************************************************************/
      public CustomizarPainelEsquerdo getCustomizar() {
            return customizar;
      }//fim do metodo CustomizarPainelEsquerdo

     /********************************************************************************************
     * Metodo: getButtonIniciar()
     * Funcao: retornar a instancia customizar.getButao_enviar() da classe ConfigurarButao
     * Parametros: vazio  
     * Retorno: vazio  
     ********************************************************************************************/
      public ConfigurarButao getButtonIniciar() {
             return customizar.getButao_enviar();
      } // fim do metodo getButtonIniciar
      
      public ConfigurarButao getButtonConfigurar() {
             return customizar.getButao_Configurar_rede();
      }
  
     /********************************************************************************************
     * Metodo: getInformacaoCombox
     * Funcao: retornar a informacao do tipo de codificao de envio de mensagem entre o emissor e recptor
     * Parametros: vazio  
     * Retorno: vazio  
     ********************************************************************************************/
      public String getInformacaoCombox() {
            return janelaAviso.getSelecionarDecodificacao();
      } //fim do metodo getInformacaoCombox

      public String getInformacaoComboxTipoDeEnquadramento() {
             return janelaAviso.getSelecionarEnquadramento();
      }

      public String getInformacaoComboxSelecionarProbabilidadeErro() {
             return janelaAviso.getSelecionarProbabilidade();
      } 
    
     /********************************************************************************************
     * Metodo: getPrimeiraJanela
     * Funcao: retornar a instancia primeiraJanela da classe Pane
     * Parametros: vazio  
     * Retorno: vazio  
     ********************************************************************************************/  
      public Pane getPrimeiraJanela() {
           return primeiraJanela;
      }//fim do metodo getPrimeiraJanela
      
      /********************************************************************************************
     * Metodo: getPane()
     * Funcao: retornar a instancia MeioDeComunicao da classe Pane
     * Parametros: vazio  
     * Retorno: vazio  
     ********************************************************************************************/
      protected static Pane getPane() {
           return MeioDeComunicao;
      }//fim do metodo getPane
}//fim da classe Janela
