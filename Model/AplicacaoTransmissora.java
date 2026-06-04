/************************************************************************************************
*Autor............: Gustavo Henrique Oliveira Fernandes
*Matricula........: 202410104
*Inicio...........: 22/08/2025
*Ultima alteracao.: -/08/2025
*Nome.............: AplicacaoTransmissora
*Funcao...........: Estabelecer uma ponte de envio de mensagem entre o emissor e o receptor. Responsavel por acessar o campo de texto da interface, capturar  
*                   a mensagem escrita pelo usuario e repassa-la a classe CamadaAplicacaoTransmissora, 
*                   que dara inicio ao processo de envio.
**************************************************************************************************/

package Model;

//importacoes nececssarias para o envio de mensagem         
import javafx.scene.control.TextArea;
import Controller.Controle;
        
public class AplicacaoTransmissora {
 
      private TextArea campoTexto; //variavel para armazenar o campo de texto da interface de usuario
      private String[] opcao; //guarda a opcao escolhida pelo usuario no ComboBox (ex: protocolo de envio)
      private CamadaAplicacaoTransmissora camadaAplicacaoTransmissora; //instancia da camada responsavel por processar a aplicacao transmissora
      private Controle controle; //ponte de comunicacao com a classe Controle para atualizar a interface
      
      /********************************************************************************************
      * Metodo: AplicacaoTransmissora (construtor)
      * Funcao: Inicializa a classe recebendo o campo de texto da interface e uma instancia de 
      *         Controle para poder atualizar a interface quando necessario.
      * Parametros: campoTexto - TextArea onde o usuário digita a mensagem
      *             controle   - ponte de comunicacao entre a camada de transmissao e a interface
      * Retorno: nenhum (construtor)
      ********************************************************************************************/ 
      public AplicacaoTransmissora(TextArea campoTexto, Controle controle) {
             this.controle = controle;
             camadaAplicacaoTransmissora = new CamadaAplicacaoTransmissora();
             this.campoTexto = campoTexto;
             opcao = new String[3];
      } //fim do construtor AplicacaoTransmissora
      
      /********************************************************************************************
      * Metodo: aplicacaoTransmissora
      * Funcao: Recupera o texto do campo de entrada, configura a camada de aplicacao transmissora 
      *         com a opcao selecionada (protocolo) e inicia o processo de envio da mensagem.
      * Parametros: nenhum
      * Retorno: vazio
      ********************************************************************************************/
      public void aplicacaoTransmissora() {
         String mensagem;  //variavel local para armazenar a mensagem a ser enviada
         mensagem = campoTexto.getText();  //captura o texto digitado na interface
         if(mensagem.equals("")) {
              return;
         } 
         camadaAplicacaoTransmissora.setTexto(opcao); //define a opcao/protocolo para a camada de transmissao
         camadaAplicacaoTransmissora.CamadaDeAplicacaoTransmissora(mensagem); //inicia o processo de envio
      } //fim do metodo aplicacaoTransmissora    
      
      /********************************************************************************************
      * Metodo: setarTexto
      * Funcao: Define a opcao selecionada pelo usuario (ex.: protocolo de envio) e atualiza a 
      *         interface grafica exibindo a mensagem digitada no painel de mensagens do emissor.
      * Parâmetros: entrada - String representando a opcao escolhida no ComboBox
      * Retorno: vazio
      ********************************************************************************************/
      public void setarTexto(String entrada, String entradaEnquadramento, String entradaErro) {
            opcao[0] = entrada;
            opcao[1] = entradaEnquadramento;
            opcao[2] = entradaErro;
            controle.AdicionarTextoInterfaceEmissora(campoTexto.getText());
      }//fim do metodo setarTexto
} //fim da classe AplicacaoTransmissora      
