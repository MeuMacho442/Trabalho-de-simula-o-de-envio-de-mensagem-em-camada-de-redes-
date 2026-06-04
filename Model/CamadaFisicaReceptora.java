/************************************************************************************************
* Autor............: Gustavo Henrique Oliveira Fernandes
* Matricula........: 202410104
* Inicio...........: -/08/2025 (entre 22 a 26)
* Ultima alteracao.: -/08/2025 (entre 22 a 30)
* Nome.............: Animacao
* Funcao...........: Simular o processo de decodificaao do tipo de sinal enviado binario -> binario, manchester -> binario, manchester -> binario
                     realizando o processo contrario em que foi descrito na camada fisica transmissora. 
                     Apos, repassa-la para a camada de aplicao receptora
**************************************************************************************************/


package Model;



public class CamadaFisicaReceptora {
      private int tipoDeCodificacao; //variavel para controlar o tipo de decodificaao a ser realizada
      private CamadaEnlaceDadosReceptora camadaEnlaceDadosReceptora; //variavel para simular a passagem da informacao para a camada de rede superior
       
      /********************************************************************************************
      * Metodo: Construtor CamadaFisicaReceptora
      * Funcao: Inicializa os objetos necessários para repssar a menssagem para a camada superior.
      * Parametros: nenhum
      * Retorno: instacia da classe CamadaFisicaReceptora
      ********************************************************************************************/ 
      public CamadaFisicaReceptora() {
           camadaEnlaceDadosReceptora = new CamadaEnlaceDadosReceptora();
      }//fim do construtor CamadaFisicaReceptora       
                                 
      /********************************************************************************************
      * Metodo: camadaFisicaReceptora
      * Funcao: Cordena o tipo de codificacao necessaria para repassar: binario -> binario, manchester -> binario, manchester -> binario.
      * Parametros: quadro de inteiros em que simula o fluxo bruto de bits
      * Retorno: vazio
      ********************************************************************************************/         
      protected void camadaFisicaReceptora(int[] quadros) {
             int[] fluxoBrutosDeBits = null;
             switch(tipoDeCodificacao) {
                case 1:
                fluxoBrutosDeBits = CamadaFisicaReceptoraCodificacaoBinaria(quadros);  
                break;
                case 2:
                System.out.println("------------------------------------------");
                fluxoBrutosDeBits = CamadaFisicaReceptoraCodificacaoManchester(quadros);
              
                 
                break;
                case 3:
                fluxoBrutosDeBits = CamadaFisicaReceptoraCodificacaoManchesterDiferencial(quadros);
                break;
                default:
                  System.out.println("Erro");
                break;  
             }
             camadaEnlaceDadosReceptora.camadaEnlaceDadosReceptora(fluxoBrutosDeBits); 
      } //fim do metodo camadaFisicaReceptora
      
      /********************************************************************************************
      * Metodo: CamadaFisicaReceptoraCodificacaoBinaria
      * Funcao: toma o fluxo Brutode Bits e retorna esse mesmo fluxo. Isso porque no caso da codificicacao binario temos uma funcao entidade, em que f(x) = x
      * Parâmetros: quadro de inteiros
      * Retorno: quadro de inteiros decodificada
      ********************************************************************************************/
      private int[] CamadaFisicaReceptoraCodificacaoBinaria(int[] quadro) {
              return quadro;
      }//fim do metodo CamadaFisicaReceptoraCodificacaoBinaria
 
      /********************************************************************************************
      * Metodo: CamadaFisicaReceptoraCodificacaoManchester
      * Funcao: toma o fluxo Bruto de Bits e retorna sua decoficacao. Nesse caso veja de que como o 0 torna 01 e o 1 se torna 10, se temos a sequencia
                y = 010110100101, para passar para binaria basta declararmos uma mascara x = 100000000000 e pecorrer de duas em duas posicao, fazer a operacao
                y & x de relizar o deslocamento adequado e armazena-lo em um resultado intermediario e assim repetir a operacao
      * Parametros: quadro de inteiros
      * Retorno: quadro de inteiros decodificada
      ********************************************************************************************/
      private int[] CamadaFisicaReceptoraCodificacaoManchester(int[] quadro) {
              int[] resultadoArray = new int[maiorInteiro(((quadro.length-1)*32+8*quatidadeByet(quadro[quadro.length-1]))/2, 32)];  //veja que como eh garantido que o processo de transmissao seja dobrado, entao o fluxo de bits ser divisivel por 2
              int displayMask, acumalador = 0, intermediario = 0, indice = 0;

              for(int i = 0; i < quadro.length; i++) {
                 displayMask = 1<<31; //aloca a mascara a partir do bit mais significativo
                 indice = 0;    

                 for(int j = 0; j < 32; j = j+2) {//nesse caso devemos relizar um percuso de dois a dois bits
                     //mostrarBits(isolarByets(quadro[i],indice/8));
                     //if(isolarByets(quadro[i],indice/8) == 0) {
                     //     break;
                     //} 
                     intermediario = (quadro[i] & displayMask);  //nesse caso realizamos a opercao x & y descritos anteriormente
                    
                    /****
                     * veja que para cada 32 bits do fluxo bruto de bits anterior, a decodificacao se torna metade da informacao transmitida
                     * Portanto, 32 bits se torna 16 bits de informacao, para o caso em que (i+1)%2 = 1, devemos aloca-la nos 16 bits mais significativos do inteiro
                     * E para o caso em que (i+1)%2 = 0, isso signfica que temos um inteiro com os 16 bits menos significativos ociosos. 
                     ****/
                          
                     if((i+1)%2 == 0) {
                         intermediario >>>= 16-j/2; //para esse caso o padrao de alocamento sera para os 16 bits menos significativo, apos relocamos para esquerda no passo equivalente a j/2, sendo sitetizado na expressao x >>>= 16-j/2. O que pode ser mostrado por inducao 
                     } else {
                         intermediario <<= j/2; //Ja para esse o padrao de desslocamento sera para os 16 bits mais significativos, potnto sendo necessario um deslocamento para esquerda na razao de j/2, o que pode ser mostrado por inducao
                     }
                                          
                     acumalador = acumalador | intermediario; //acumula o resultado temporario da operacao
                     
                     displayMask >>>=2;//aloca em cada dois a dois bits
                     indice +=2;
                 }  
                                  
  
                if((i+1)%2 == 0) {//para o caso em que (i+1)%2 for igual a 0, entao e grantido de que foram porcessados 64 bits de informacao, sendo portanto processado 32 bits de informacao uteis, sendo necessaria aloca-la no vetor de inteiros de 32 bits
                    
                    resultadoArray[(i-1)/2] = acumalador; 
                    intermediario = 0;
                    acumalador = 0;
                }        
              } 
              return resultadoArray;
      }// fim do metodo CamadaFisicaReceptoraCodificacaoManchester
      
      /********************************************************************************************
      * Metodo: CamadaFisicaReceptoraCodificacaoManchesterDiferencial
      * Funcao: toma o fluxo Bruto de Bits e retorna sua decoficacao. Nesse caso veja de que se vemos a sequencia de sinais 10, significa por padrao que foi enviado
                um sinal zero, caso haja uma inversao de sinal, por exemplo caso vejamos 01, entao significa de que foi detectado o 1 no envio de sinal. Diante disso, bastara
                somente sabermos quando sera enviado o sinal 1 e aloca-lo em sua posicao correta e pecorrer o o bit quadro analisado em duas e duas posicoes. O padrao matematico mostra de 
                que esse padrao de deslocamento sempre sera para esquerda na razao de j/2, seja j a variavel que se acumula de dois em dois a medida em que analisamos os quadro o pecorrendo                   
                de dois em dois,para os quadros de 32 bits na posicao impar do vetor, e o equivalente a um deslocamento para a direita de 16 bits e apos um deslocamento para direita na 
                razao de j/2    
      * Parametros: quadro de inteiros
      * Retorno: quadro de inteiros decodificada
      ********************************************************************************************/
      private int[] CamadaFisicaReceptoraCodificacaoManchesterDiferencial(int[] quadro) {
              int[] resultadoArray = new int[quadro.length/2]; //veja que como eh garantido que o processo de transmissao seja dobrado, entao o fluxo de bits ser divisivel por 2
              int displayMask, acumalador = 0, index = 0, temp = 0;
              boolean[] inversor = new boolean[2];
              
              for(int i = 0; i < quadro.length; i++) {
                 displayMask = 1<<31;
                 
                 if(i == 0 && (displayMask & quadro[0]) ==  0) {//no caso em que e detectada o envio de sinal 01, no inicio do inteiro analisado, significa de que o sinal um foi enviado
                    acumalador = 1<<31; //assim, o registro no acumulador no bit mais significativo
                    index = (index+1)%2;  //realiza a mudanca de estado
                 }

                /**
                 * Nesse caso temos novamente o modelamento de uma maquina finita de estados. Por exemplo, se a inversao de sinal for quando
                   ve o 0 entao aloca 1 para sua devida posica, mas agora a proxima inversao sinal sera quando se ve o 1. E assim sucessivemente, como se houvesse uma transicao entre
                   cada estado em que determina quando sera alocado o bit de sinal 1. Nao eh necessario se preucupar com os bits 0, pois se todos o bit 1 eh alocada sem sua posicao correta, 
                   entao os bits 0 estarao em sua devida posicao 
                 * 
                 */              
                for(int j = 0; j < 32; j = j+2) {
                   inversor[0] = ((displayMask & quadro[i]) == 0); //representacao do estado 0, quando o bit que indica a inversao for 0
                   inversor[1] = !inversor[0]; //representacao do estado 1, quando o bit que indica a inversao for 1

                   switch((i+1)%2) {//quando verifica se esta analisando a posicao impar ou par do quadro de inteiros
                     case 0: //para o caso em que o quadro de inteiros estiver na posicao par
                       if(inversor[index]) {//verifica se houve de inversao de sinal
                          temp =  displayMask<<j/2; //aloca para a esquerda na razao de j/2, nos bits mais significativos
                          acumalador = acumalador | temp>>>16; //como eha par, deve ser alocado para os bits menos significativos
                          index = (1+index)%2; //transita de estado
                       }
                     break;
                     case 1:
                       if(inversor[index]) {//verifica se houve de inversao de sinal
                          acumalador = acumalador | displayMask<<j/2;//aloca para a esquerda na razao de j/2, nos bits mais significativos, como eh impar ja esta na sua correta posicao
                          index = (1+index)%2;//transita de estado
                       }
                     break;
                   }
                   displayMask = displayMask>>>2; //permite pecorrer o quandro de inteiro analisado em duas a duas posicoes a esquerda
                 }
                
                if((i+1)%2 == 0) {//para cada par de inteiros analisados, se pecorreu 64 bits de informacao, que se divide a metade tornando-se 32 bits
                      
                    resultadoArray[(i-1)/2] = acumalador;
                    acumalador = 0;
                }
              }
              return resultadoArray;
      }//fim do metodo CamadaFisicaReceptoraCodificacaoManchesterDiferencial
      
       /********************************************************************************************
      * Metodo: setTipoDeCodificacao
      * Funcao: define qual tipo de decodificacao deve ser alocada    
      * Parametros: int
      * Retorno: vazio
      ********************************************************************************************/

      protected void setTipoDeCodificacao(int tipoDeCodificacao) {
           this.tipoDeCodificacao = tipoDeCodificacao;
      }//fim do metodo setTipoDeCodificacao
      
      protected void setOpcao(String[] opcao) {
           camadaEnlaceDadosReceptora.setOpcao(opcao);
      }//fim do metodo setTipoDeCodificacao
      
      protected void setCamadaEnlaceDadosReceptora(int[] fluxoBrutoBits) {
             camadaEnlaceDadosReceptora.camadaEnlaceDadosReceptora(fluxoBrutoBits);
      }


     private int isolarByets(int num, int posicao) {
           int resultado = 0, temp = num;
           temp = num>>>24-posicao*8;
           temp = temp << 24;
           temp = temp >>> 24;
           return temp;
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

     protected int maiorInteiro(int num, int a) {
          if(num % a == 0) {
             return num/a;
          }
          return num/a+1;
    }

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
}
