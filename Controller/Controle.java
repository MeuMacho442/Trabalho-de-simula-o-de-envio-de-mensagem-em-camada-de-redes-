/************************************************************************************************
*Autor............: Gustavo Henrique Oliveira Fernandes
*Matricula........: 202410104
*Inicio...........: 22/08/2025
*Ultima alteracao.: 30/08/2025
*Nome.............: Controller
*Funcao...........: Estabelecer a comunicacao entre as classes de diretorio View e as classes do diretorio Model 
**************************************************************************************************/


package Controller; 

//importacoes necessarias para o funcionamento do programa

import View.CustomizarPainelEsquerdo;
import View.Janela;
import View.ConfigurarButao;
import Model.AplicacaoTransmissora;
import javafx.scene.control.ComboBox;
import View.PainelDeRoalgem;
import javafx.application.Platform;
import javafx.util.Duration;


public class Controle {
      private Janela janela; //variavel para servir como ponteiro que referencia a instancia da classe Janela
      private static ConfigurarButao butao_enviar; //variavel para servir como ponteiro que referencia a instancia da classe ConfigurarButao
      private AplicacaoTransmissora aplicacao; //define uma instancia da classe AplicacaoTransmissora, onde iniciara o projeto de envio de entre cada classe
      private PainelDeRoalgem interfaceMessagemEmissora; // define uma instancia da classe PainelDeRoalgem, um recurso visual para sinalizar que a mensagem enviada
      private static PainelDeRoalgem interfaceMessagemReceptora;//define uma instancia da classe PainelDeRoalgem, um recurso visual para sinalizar que a mensagem recebida
      private ConfigurarButao butao_configurar_rede;
      

      
      /********************************************************************************************
      * Metodo: Construtor da classe Controle
      * Funcao: Realiza a associação entre a classe Janela e as instancias necessárias para 
      *         manipulação de eventos e atualização da interface gráfica.
      * Parâmetros: janela - instancia da classe Janela, permitindo o acesso aos componentes da interface 
      * Retorno: objeto Controle instanciado
      ********************************************************************************************/
      public Controle(Janela janela) {
           this.janela = janela;
           this.aplicacao = new AplicacaoTransmissora(janela.getCustomizar().getCampoTexto(), this);  
           butao_enviar = janela.getButtonIniciar();
           butao_configurar_rede = janela.getButtonConfigurar(); 
           interfaceMessagemEmissora = janela.getInterfaceMessagemEmissora();
           interfaceMessagemReceptora = janela.getInterfaceMessagemReceptora(); 
      }//fim do construtor Controle 
      
      /********************************************************************************************
      * Metodo: iniciar
      * Funcao: Invoca os métodos de configuração de eventos dos botões, 
      *         inicializando a interface de interação do usuário.
      * Parametros: vazio
      * Retorno: vazio
      ********************************************************************************************/
      public void iniciar() {
            ActionButao_enviar();
            ActionButao_Configurar_rede();
      } //fim do metodo iniciar
       
 
     /********************************************************************************************
      * Metodo: ActionButao_enviar
      * Funcao: Configura os eventos do botão de envio de mensagem, 
      *         incluindo ação principal (thread para transmissão) e efeitos visuais ao interagir.
      * Parametros: vazio
      * Retorno: vazio
      ********************************************************************************************/
      private void ActionButao_enviar() {
             //Evento principal: ao clicar, inicia a aplicação transmissora em uma nova thread 
             butao_enviar.getButton().setOnAction(e -> {
                    if(janela.getCustomizar().getCampoTexto().getText().equals("")) {
                         return;
                    } 
                    butao_enviar.getButton().setDisable(true); 
                    aplicacao.setarTexto(janela.getInformacaoCombox(), janela.getInformacaoComboxTipoDeEnquadramento(), janela.getInformacaoComboxSelecionarProbabilidadeErro());
                    new Thread(() -> {
                          aplicacao.aplicacaoTransmissora();
                    }).start();
                   
             });
             
            //Eventos de interação visual 
            butao_enviar.getButton().setOnMouseEntered(e -> {
                    butao_enviar.customizar("lightblue", "black", "12", "ARIAL","6");
            }); 
            butao_enviar.getButton().setOnMouseExited(e -> {
                    butao_enviar.customizar("#C0C0C0", "black", "12", "ARIAL","6");
            });
            butao_enviar.getButton().setOnMousePressed(e -> {
                    butao_enviar.customizar("#C0C0C0", "black", "12", "ARIAL","6");
            });
            
            butao_enviar.getButton().setOnMouseReleased(e -> {
                   butao_enviar.customizar("lightblue", "black", "12", "ARIAL","6");
            });
            
      }//fim do metodo ActionButao_enviar
      
      private void ActionButao_Configurar_rede() {
              //Eventos de interação visual 
            butao_configurar_rede.getButton().setOnAction(e -> {
                 janela.emissaoAviso();
                 butao_configurar_rede.getButton().setOnMouseExited(j -> {
                    butao_configurar_rede.customizar("#C0C0C0", "black", "12", "ARIAL","6");
                 });
            });
              
            butao_configurar_rede.getButton().setOnMouseEntered(e -> {
                    butao_configurar_rede.customizar("lightblue", "black", "12", "ARIAL","6");
            }); 
            butao_configurar_rede.getButton().setOnMouseExited(e -> {
                    butao_configurar_rede.customizar("#C0C0C0", "black", "12", "ARIAL","6");
            });
            butao_configurar_rede.getButton().setOnMousePressed(e -> {
                    butao_configurar_rede.customizar("#C0C0C0", "black", "12", "ARIAL","6");
            });
            
            butao_configurar_rede.getButton().setOnMouseReleased(e -> {
                   butao_configurar_rede.customizar("lightblue", "black", "12", "ARIAL","6");
            });
      }
     
      /********************************************************************************************
      * Metodo: AdicionarTextoInterfaceEmissora
      * Funcao: Exibe na interface do emissor o texto enviado, 
      *         simulando o envio da mensagem pelo usuário.
      * Parametros: mensagem - string contendo o texto a ser exibido no painel emissor
      * Retorno: vazio
      ********************************************************************************************/ 
      public void AdicionarTextoInterfaceEmissora(String mensagem) {
             interfaceMessagemEmissora.AdicionarTexto(mensagem);
      }//fim do metodo AdicionarTextoInterfaceEmissora
      
      /********************************************************************************************
      * Metodo: AdicionarTextoInterfaceReceptora
      * Funcao: Exibe na interface do receptor o texto recebido, 
      *         simulando a chegada de uma mensagem.
      * Parametros: mensagem - string contendo o texto a ser exibido no painel receptor
      * Retorno: vazio
      ********************************************************************************************/ 
      public static void AdicionarTextoInterfaceReceptora(String mensagem) {
             interfaceMessagemReceptora.AdicionarTexto(mensagem);
             butao_enviar.getButton().setDisable(false);   
      }//fim do metodo AdicionarTextoInterfaceReceptora

      public static void AdicionarTextoInterfaceReceptoraSemDesabilitar(String mensagem) {
             interfaceMessagemReceptora.AdicionarTexto(mensagem);
            // butao_enviar.getButton().setDisable(false);   
      }//fim do metodo AdicionarTextoInterfaceReceptora  
}
