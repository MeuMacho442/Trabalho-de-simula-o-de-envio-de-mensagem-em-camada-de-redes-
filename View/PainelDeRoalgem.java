/************************************************************************************************
* Autor............: Gustavo Henrique Oliveira Fernandes
* Matricula........: 202410104
* Inicio...........: -/08/2025 (entre 22 a 26)
* Ultima alteracao.: -/08/2025 (entre 22 a 30)
* Nome.............: PainelDeRoalgem
* Funcao...........: Classe responsavel por criar e gerenciar um painel de rolagem. Pode ser
*                    usado para exibir textos dinamicos ou logs de comunicacao com rolagem
*                    automatica e estilo configuravel.
**************************************************************************************************/

package View;

import javafx.scene.control.ScrollPane;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Text;
import javafx.scene.layout.VBox;
import javafx.application.Platform;
import javafx.beans.value.ChangeListener;
import javafx.scene.input.MouseEvent;

public class PainelDeRoalgem {

     private ScrollPane painelRolagem;
     private StackPane pane;
     private VBox estruturaVertical;  
     private boolean flag = true; 
           
     /********************************************************************************************
     * Metodo: Construtor PainelDeRoalgem
     * Funcao: Inicializa o painel de rolagem de acordo com o tipo selecionado
     * Parametros: int tipo -> 0 = entre hosts, 1 = meio de comunicacao
     * Retorno: nenhum
     ********************************************************************************************/
     public PainelDeRoalgem(int tipo) {
       switch(tipo) {
         case 0:
         costumizacaoEntreHosts();
         break;
         case 1:
         costumizarMeioDeComunicacao();
         break;
         default:
         System.out.println("definido");
       } 
     }// fim do metodo PainelDeRoalgem
     
     /********************************************************************************************
     * Metodo: costumizarMeioDeComunicacao
     * Funcao: Configura o painel de rolagem para exibir logs do meio de comunicacao
     * Parametros: nenhum
     * Retorno: nenhum
     ********************************************************************************************/
     private void costumizarMeioDeComunicacao() {
           painelRolagem = new ScrollPane();
           painelRolagem.getStylesheets().add(getClass().getResource("/estilo.css").toExternalForm());
           painelRolagem.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
           
           pane = new StackPane(painelRolagem); 
           //pane.setStyle("-fx-background-color: black;");
     }// fim do metodo costumizarMeioDeComunicacao
     
     /********************************************************************************************
     * Metodo: costumizacaoEntreHosts
     * Funcao: Configura o painel de rolagem para exibir logs entre hosts com estilo azul
     * Parametros: nenhum
     * Retorno: nenhum
     ********************************************************************************************/
     private void costumizacaoEntreHosts() {
        estruturaVertical = new VBox(4); 
        painelRolagem = new ScrollPane(estruturaVertical);
        painelRolagem.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        //painelRolagem.setVvalue(1.0);
        pane = new StackPane(painelRolagem); 
        pane.setStyle("-fx-background-color: blue;");
     }//fim do metodo costumizacaoEntreHosts
    
     
     /********************************************************************************************
     * Metodo: AdicionarTexto
     * Funcao: Adiciona um texto ao painel de rolagem e garante que a rolagem automatica funcione
     * Parametros: String mensagem -> texto a ser adicionado no painel
     * Retorno: nenhum
     ********************************************************************************************/ 
     public void AdicionarTexto(String mensagem) {
           configurarThumb();
           mensagem = "Emissor:\n" + mensagem + "\n-----------------------------";
           Text texto = new Text(mensagem);
           texto.setWrappingWidth(140);
           estruturaVertical.getChildren().add(texto);  
     }// fim do metodo AdicionarTexto

     /********************************************************************************************
     * Metodo: configurarThumb
     * Funcao: Configura eventos do mouse para pausar a rolagem automatica quando o usuario
     *         interage com o painel
     * Parametros: nenhum
     * Retorno: nenhum
     ********************************************************************************************/
     private void configurarThumb() {
              flag = true;
               estruturaVertical.setOnMouseEntered((MouseEvent e) -> {
                    flag = false;
               });   
               
               pane.setOnMouseEntered((MouseEvent e) -> {
                    flag = false;
               });   

                     
               new Thread(() -> {
                   executor();
               }).start();
     }// fim do metodo configurarThumb
     
     /********************************************************************************************
     * Metodo: executor
     * Funcao: Thread que realiza a rolagem automatica do ScrollPane enquanto flag for true
     * Parametros: nenhum
     * Retorno: nenhum
     ********************************************************************************************/
     private void executor() {
              while(flag) {
                      painelRolagem.setVvalue(1.0);
                      try {
                           Thread.sleep(12);
                      } catch(Exception ex) {

                      }
              }
     }// fim do metodo executor
     
     public void setPosicao(double x, double y) {
            pane.setLayoutX(x); pane.setLayoutY(y); 
     }
     
     /********************************************************************************************
     * Metodo: setTamanho
     * Funcao: Define o tamanho do ScrollPane
     * Parametros: double x, double y -> largura e altura do painel
     * Retorno: nenhum
     ********************************************************************************************/
     public void setTamanho(double x, double y) {
            painelRolagem.setPrefSize(x,y);  
     } //fim do metodo setTamanho
     
     /********************************************************************************************
     * Metodo: getPainel
     * Funcao: Retorna o StackPane que contem o ScrollPane
     * Parametros: nenhum
     * Retorno: StackPane -> painel principal
     ********************************************************************************************/
     public StackPane getPainel() {
           return pane;
     }//fim do metodo getPainel
}// fim da classe
