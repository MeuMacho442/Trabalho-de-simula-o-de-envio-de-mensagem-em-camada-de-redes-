/************************************************************************************************
*Autor............: Gustavo Henrique Oliveira Fernandes
*Matricula........: 202410104
*Inicio...........: 22/08/2025
*Ultima alteracao.: -/08/2025
*Nome.............: AplicacaoTransmissora
*Funcao...........: receber a mensagem da camada de aplicacao transmissora e codifica-la em um inteiro de 32 bits. 
                    Por exemplo: a palavra Uesb, cabe em um inteiro. Assim, basta realizar uma conversao de cada caracter para inteiro                 
                    e aloca-la em cada Byet desejada, ao final estara representada em um inteiro. 
                    Todos os algoritimos apresentados sao de minha propria autoria
**************************************************************************************************/

package Model;

public class CamadaAplicacaoTransmissora {
      
      private CamadadeEnlaceDadosTransmissora camadadeEnlaceDadosTransmissora; //varivel da classe CamadaFisicaTransmissora, simulando a passagem do quadro da informacao em um inteiro em diferentes sistemas de codificacao: manchester, manchester diferencial, binaria 

     /********************************************************************************************
     * Metodo: Construtor da classe CamadaAplicacaoTransmissora
     * Funcao: instancia a variavel camadaFisicaTransmissora da classe CamadaAplicacaoTransmissora
     * Parametros: vazio 
     * Retorno: retorna a instância da classe  
     ********************************************************************************************/
      public CamadaAplicacaoTransmissora() {
           camadadeEnlaceDadosTransmissora = new CamadadeEnlaceDadosTransmissora();
      }//fim do construtor CamadaAplicacaoTransmissora
      
     /********************************************************************************************
     * Metodo: CamadaDeAplicacaoTransmissora
     * Funcao: recebe a mensagem a ser enviada e a armazena no quadro de inteiros, cada um contendo exatamente 32 bits
     *         Nesse caso, se termos a menssagem: UesbUesb, veja que cada palavra tem 32 bits, 64 bits no total. Gerando um quador
     *         de tamanho 2, cada um contendo os 32 bits de informacao de cada palavra.
     * Parametros: vazio 
     * Retorno: retorna a instância da classe  
     ********************************************************************************************/
      protected void CamadaDeAplicacaoTransmissora(String mensagem) {
              int[] quadro;  //quadro de inteiro que representa a mensagem a ser enviada
              quadro = converterQuadros(mensagem); //converte essa mensagem em uma sequencia de vetores de interios    
              camadadeEnlaceDadosTransmissora.camadaEnlaceDadosTransmissora(quadro); //passa a mensagem para a proxima camada de informacao
      } //fim do metodo CamadaDeAplicacaoTransmissora         
      
     /********************************************************************************************
     * Metodo: converterQuadros
     * Funcao: recebe a mensagem a ser enviada e o codifica no quadro de inteiros
     * Parametros: String mensagem - recebe a mensagem a ser codificada em uma seqeuncia de inteiros 
     * Retorno: retorna a sequencia de array de inteiros da mensagem a ser enviada 
     ********************************************************************************************/
      private int[] converterQuadros(String mensagem) {
                  int[] resultadoArray = new int[maiorInteiroMod4(mensagem.length())]; //o tamanho do inteiro eh determinda pelo maior inteiro da razao do comprimento da palavra por quatro
                  int resultado = 0, index = 0;                              //definem o inteiro a ser armazenado e sua posicao
                  for(int i = 0; i < mensagem.length(); i++) {
                       int valor = (int)mensagem.charAt(i);                  //tranforma o caracter em um inteiro nos 8 bits menos significativos da sequencia de 32 bits de informacao 
                       int temp = 0; 
                       temp = valor;
                       switch(i % 4) {                                       //a quatro possibilidade especificas para cada posicao do caracter no vetor de caracteres
                          case 0:                                            //caso i%4 seja 0, entao o caracter esta na posicao, 0, 4, 8, 4k, k > 0. O que significa que deve ser alocado para os bits mais significativos. 
                            temp <<= 24;                                     //para o alocamento ao bits mais significativos basta alocar 24 bits de informacao a esquerda 
                            resultado = resultado | temp;                    //acumala-o para o valor temporario. Assim, se temos a sequencia 10101001, deve ter o reultado temporario em: 10101001 00000000 
                                                                             // 00000000 00000000 
                            if((i+1) == mensagem.length()) {                 //tratamento em casos em que o comprimento da palavra nao eh multipla de quatro e tem resto da divisao igual a 1. 
                               resultadoArray[index] = resultado;            //aramzena-a no vetor e finaliza a execucao
                            }
                            break;
                          case 1:
                            temp <<= 16;                                     //caso i%4 seja 1, entao o caracter na posicao, 1, 5, 9, 4k+1, k > 0. O que significa que deve ser alocado para o segundo bit mais significativo.
                            resultado = resultado | temp;                    //acumala a sequencia ao bit mais significativo no segundo bloco mais signicativo
                            if((i+1) == mensagem.length()) {                 //tratamento em casos em que o comprimento da palavra nao eh multipla de quatro e tem o resto da divisao igual a 2.
                               resultadoArray[index] = resultado;
                            }
                            break;
                          case 2:
                            temp <<= 8;                                       //caso i%4 seja 2, entao o caracter na posicao, 2, 6, 10, 4k+2, k > 0. O que significa que deve ser alocado para o terceiro bit mais significativo.
                            resultado = resultado | temp;                     //acumala a sequencia aos outros dois blocos de bits mais significativo
                            if((i+1) == mensagem.length()) {                  //tratamento em casos em que o comprimento da palavra nao eh multipla de quatro e tem resto da divisao igual 3.
                               resultadoArray[index] = resultado;
                            }
                            break;
                          default:                             //Nesse caso, o valor i%4 = 3. Portanto, deve estar nos bits menos significativos, nao sendo necessario realizar deslocamento de bits
                            resultado = resultado | temp;      //acumala a sequencia aos outros tres blocos de bits mais significativo
                            resultadoArray[index] = resultado; //veja que nesse monento a sequencia esta toda completa ocupando todos os 32 bits de informacao do inteiro, sendo necessario armazenala no vetor, e alocar outro inteiro para alocar a outra sequencia de caracteres se ouver
                            resultado = 0;                     //Como para o caso i%4 = 3 eh certezaque o inteiro estara completo, anula o acumulador anterior e reistabelece o aculador
                            index++;                           //atualiza o proximo indice a ser armazenado
                            break; 
                       }    
                  }
              return resultadoArray; 
      } //fim do metodo converterQuadros 
      
     /********************************************************************************************
     * Metodo: maiorInteiroMod4
     * Funcao: recebe um inteiro e retorna o maior inteiro na divisao por quatro
     * Parametros: int Valor - inteiro para a divisao
     * Retorno: int  
     ********************************************************************************************/ 
      private int maiorInteiroMod4(int valor) {
              if(valor%4 == 0) {
                    return valor/4;
              }
              return (valor/4+1);
      }//fim do metodo  maiorInteiroMod4

     /********************************************************************************************
     * Metodo: setTexto
     * Funcao: recebe uma string para definir o tipo de codificacao a ser realizada: manchester, manchester diferencial, binaria 
     * Parametros: String opcao- "Binaria", "Manchester", "Manchester diferencial"
     * Retorno: vazio 
     ********************************************************************************************/
      protected void setTexto(String[] opcao) {
              camadadeEnlaceDadosTransmissora.setOpcao(opcao);
      }//fim do metodo setTexto
}


    
