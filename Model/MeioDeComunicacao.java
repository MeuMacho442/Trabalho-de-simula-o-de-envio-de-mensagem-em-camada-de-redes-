/************************************************************************************************
* Autor............: Gustavo Henrique Oliveira Fernandes
* Matricula........: 202410104
* Inicio...........: -/08/2025 (entre 22 a 26)
* Ultima alteracao.: -/08/2025 (entre 22 a 30)
* Nome.............: MeioDeComunicacao
* Funcao...........: a classe em que simula o meio fisico de transmicao de mensagem
*                    entre emissor para o receptor.
**************************************************************************************************/


package Model;

import View.Animacao;
import java.util.Random;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.application.Platform;
import Controller.Controle;


public class MeioDeComunicacao { 
   private int tipoDeCodificaco = 0; // Atributo que define o tipo de codificação usada na transmissão de bits
   private int coeficienteProbablistico;
   private CamadaFisicaReceptora camadaFisicaReceptora;  // Instância da camada física receptora, responsável por decodificar os bits recebidos
   private Animacao simulacao;  // Instância da animação que simula visualmente o fluxo de bits pelo meio de comunicação
   private Random random;
   private int flagCamadaFisicaViolada = 0;
   
   /********************************************************************************************
   * Metodo: Construtor MeioDeComunicacao
   * Funcao: Inicializa os objetos necessários para simular a comunicação.
   *         Instancia a animação e a camada física receptora.
   * Parâmetros: nenhum
   * Retorno: não retorna valores
   ********************************************************************************************/
   public MeioDeComunicacao() {
      this.simulacao = new Animacao(); 
      this.camadaFisicaReceptora = new CamadaFisicaReceptora();
      this.random = new Random();
   }//fim do construtor MeioDeComunicacao

   /********************************************************************************************
   * Metodo: meioDeComunicacao
   * Funcao: Simula a transmissão de um vetor de bits do emissor para o receptor.
   *         Cada bit é copiado para um novo vetor (ponto B) e enviado para a animação.
   *         Ao final, o vetor processado é enviado para a camada física receptora.

   *         Agora adicionamos uma informacao de que informa com base na aleatoriedade de 
             que um bit do vetor de inteiro foi alterado.
             
   * Parâmetros: int[] fluxoBrutoDeBits -> vetor de bits a serem transmitidos
   * Retorno: nenhum
   ********************************************************************************************/
      protected void meioDeComunicacao(int[] fluxoBrutoDeBits) {
      
             
          int a = 0, flag = 0, posicao;
          int fluxoBrutoDeBitsPontoA[], fluxoBrutoDeBitsPontoB[] = new int[fluxoBrutoDeBits.length];
          fluxoBrutoDeBitsPontoA = fluxoBrutoDeBits; 
          while(fluxoBrutoDeBitsPontoA.length != a) {
               fluxoBrutoDeBitsPontoB[a] = fluxoBrutoDeBitsPontoA[a];
               if((random.nextInt(100) < coeficienteProbablistico) && flag == 0) {
                    System.out.println("Quadro antes da inversao em um dos bits: ");
                    mostrarBits(fluxoBrutoDeBitsPontoB[a]); 
                    posicao = random.nextInt(32 -8*(4-quatidadeByet(fluxoBrutoDeBitsPontoB[a]))) + 8*(4-quatidadeByet(fluxoBrutoDeBitsPontoB[a])); 
                    fluxoBrutoDeBitsPontoB[a] = (((~(fluxoBrutoDeBitsPontoB[a]>> posicao))<<31)>>> (31-posicao) | fluxoBrutoDeBitsPontoB[a]) & (((((~(fluxoBrutoDeBitsPontoB[a]>>(posicao)))<<31) | 2147483647) >> (31-posicao)) | (~0 << posicao+1)); //tecnica elegantemente algebrica para inverter um bit do quadro
                    mostrarAviso("Erro na transmissao da mensagem");
                    System.out.println("Quadro depois da inversao em um dos bits: ");
                    mostrarBits(fluxoBrutoDeBitsPontoB[a]);   
                    System.out.println("------------------------------------------------------------------------");
                    flag = 1;
               } 
                  
               simulacao.iniciar(fluxoBrutoDeBitsPontoB[a]);
               if((a+1) == fluxoBrutoDeBits.length) {
                   simulacao.FinalizarMovimentacao();      
               }
               a++;
          }
          
          camadaFisicaReceptora.setTipoDeCodificacao(tipoDeCodificaco);
         if(flagCamadaFisicaViolada == 0) {  
             camadaFisicaReceptora.camadaFisicaReceptora(fluxoBrutoDeBitsPontoB);
         } else {
             flagCamadaFisicaViolada = 0;     
             camadaFisicaReceptora.setCamadaEnlaceDadosReceptora(fluxoBrutoDeBitsPontoB);
         }
          
                      
      }//fim do metodo meioDeComunicacao

   /********************************************************************************************
   * Metodo: setTipoDeCodificacao
   * Funcao: Define o tipo de codificação que será usado para transmitir os bits
   * Parametros: int tipoDeCodificaco -> valor da codificação
   * Retorno: nenhum
   ********************************************************************************************/
    protected void setTipoDeCodificacao(int tipoDeCodificaco) {
          this.tipoDeCodificaco = tipoDeCodificaco;
    }//fim do metodo setTipoDeCodificacao

    /********************************************************************************************
    * Metodo: setOpcao
    * Funcao: estabelcer qual o protoclo de comunicacao entre as camadas e repassa os demais padroes de 
               comunicacao para as camadas inferiores  
    * Parametros: String[] opcao
    * Retorno: nenhum 
    ********************************************************************************************/
    protected void setOpcao(String[] opcao) {
          String num = ""; int k = 0;
          while(opcao[2].charAt(k) != '%') {
              num += opcao[2].charAt(k);
              k++;
          } 
          coeficienteProbablistico = Integer.parseInt(num);
          camadaFisicaReceptora.setOpcao(opcao);
    }
    
    /********************************************************************************************
    * Metodo: mostrarBits
    * Funcao: mostrar a formatacao de bits sobre um inteiro  
    * Parametros: int num
    * Retorno: nenhum 
    ********************************************************************************************/
    private void mostrarBits(int num) {
            int display = 1<<31;
            String res = "";
            for(int i = 0; i < 32; i++) {
                 if((display & num) != 0) {
                   res += 1;
                 } else {
                   res += 0;  
                 }
                 if(i!=0 && (i+1)%8 == 0) {
                    res += " "; 
                 }
                  display = display>>>1;
            } 

           System.out.println(res);
     }
     
    /********************************************************************************************
    * Metodo: sinalizacaoViolacao
    * Funcao: realizar uma sinalizao a camada fisica receptora de que a camada fisica transmissora foi violada pelo
              padrao de enquadramento da camada enlace transmissora 
    * Parametros: nenhum
    * Retorno: nenhum 
    ********************************************************************************************/
     protected void sinalizacaoViolacao() {
          flagCamadaFisicaViolada++;
     }
     
     private int quatidadeByet(int num) {
          
           int resultado = 0, temp = num;
           for(int i = 0; i < 4; i++) {
               temp = num>>>24-i*8;
               temp = temp<<24;
               if(temp != 0) {   
                 resultado++;
               } 
               //mostrarBits(temp);
           }
           return resultado;
     }
    /********************************************************************************************
    * Metodo: mostrarAviso
    * Funcao: expoe o aviso de que houve erro no procedimento do envio de mensagem
    * Parametros: String mensagem, mensage de erro 
    * Retorno: nenhum 
    ********************************************************************************************/
      private void mostrarAviso(String mensagem) {
        Platform.runLater(() -> {
           Alert alerta = new Alert(AlertType.WARNING);
           alerta.setTitle("Aviso");
           alerta.setHeaderText(null); // deixa o cabeçalho vazio
           alerta.setContentText(mensagem);
           alerta.showAndWait(); // exibe a janela e espera o usuário fechar
           CamadaDeAplicacaoReceptora.setAviso();
       });  
    }
}
