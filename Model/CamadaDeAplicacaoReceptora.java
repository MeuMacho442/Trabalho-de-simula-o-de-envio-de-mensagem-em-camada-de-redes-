/************************************************************************************************
* Autor............: Gustavo Henrique Oliveira Fernandes
* Matricula........: 202410104
* Inicio...........: -/08/2025 (entre 22 a 26)
* Ultima alteracao.: -/08/2025 (entre 22 a 30)
* Nome.............: CamadaDeAplicacaoReceptora
* Funcao...........: Classe responsável por receber os dados da camada física já decodificados,
*                    converter os bits recebidos em caracteres e entregar a mensagem para a
*                    aplicacao receptora.
**************************************************************************************************/

package Model;

public class CamadaDeAplicacaoReceptora {
       
       private AplicacaoReceptora aplicacaoReceptora;
       private static int Aviso = 0;
       /********************************************************************************************
       * Metodo: Construtor CamadaDeAplicacaoReceptora
       * Funcao: Inicializa a aplicação receptora.
       * Parametros: nenhum
       * Retorno: instancia da classe CamadaDeAplicacaoReceptora
       ********************************************************************************************/
       public CamadaDeAplicacaoReceptora() {
               aplicacaoReceptora = new AplicacaoReceptora();            
       }//fim do construtor CamadaDeAplicacaoReceptora
         
        
       /********************************************************************************************
       * Metodo: camadaDeAplicacaoReceptora
       * Funcao: Recebe um vetor de inteiros (quadro de bits), converte para String (mensagem) 
       *         e entrega à aplicação receptora.
       * Parametros: int[] quadro -> vetor de inteiros representando a mensagem codificada
       * Retorno: nenhum
       ********************************************************************************************/ 
       protected void camadaDeAplicacaoReceptora(int[] quadro) {
               String mensagem;
               mensagem = converterBinarioParaTexto(quadro);
             
             if(Aviso == 0) {
               aplicacaoReceptora.aplicacaoReceptora(mensagem);  
               return;
             }
            aplicacaoReceptora.aplicacaoReceptora("Erro");
            Aviso = 0;
       }//fim do metodo camadaDeAplicacaoReceptora  

       
       /********************************************************************************************
       * Metodo: converterBinarioParaTexto
       * Funcao: Transforma um vetor de inteiros (cada inteiro = 32 bits) em uma String, 
       *         considerando cada grupo de 8 bits como um caractere.
       * Parametros: int[] quadro -> vetor de inteiros com os dados recebidos
       * Retorno: String -> mensagem convertida para texto
       ********************************************************************************************/
       private String converterBinarioParaTexto(int[] quadro) {
              String resultado = ""; int inteiro = 0;
              for(int i = 0; i < quadro.length; i++) {
                 for(int j = 0; j < 32; j += 8) {
                        inteiro = quadro[i]<<j; 
                        inteiro = inteiro>>>24;
                        resultado = resultado + (char)inteiro; 
                }
                  
              }

             return resultado;
       }//fim do metodo converterBinarioParaTexto

      protected static void setAviso() {
            Aviso = 1;
      }      
}//fim da classe CamadaDeAplicacaoReceptora
