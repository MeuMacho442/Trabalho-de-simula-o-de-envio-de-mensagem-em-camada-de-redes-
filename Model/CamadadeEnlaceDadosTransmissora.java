/************************************************************************************************
*Autor............: Gustavo Henrique Oliveira Fernandes
*Matricula........: 202410104
*Inicio...........: -/08/2025
*Ultima alteracao.: -/08/2025
*Nome.............: AplicacaoTransmissora
*Funcao...........: receber um quadro binario da cmada de aplicaco transmissora e enquadra-la na sequencia insercao de bits, bytes, violacao da camada fisica e contage de caracters.
**************************************************************************************************/


package Model;

public class CamadadeEnlaceDadosTransmissora {
      
     private int tipoDeEnquadramento;    //define o tipo de enquadramento da mensagem
     private CamadaFisicaTransmissora camadaFisicaTransmissora; //permite o repasse da informcao com a caraga util + informacao de controle para sua camada inferior
     private int desvio = 0; //operador de desvio para o tipo de enquadramento de violação da camada fisica 

     public CamadadeEnlaceDadosTransmissora() {
          camadaFisicaTransmissora = new CamadaFisicaTransmissora();
     }
      
     /********************************************************************************************
     * Metodo: camadaEnlaceDadosTransmissora 
     * Funcao: estabelecer o protocolo de enquadramento de dados
     * Parametros: quadros, inteiros que contem a sequencia inteira da mensagem de envio
     * Retorno: nenhum 
     ********************************************************************************************/
     protected void camadaEnlaceDadosTransmissora(int[] quadros) {
            quadros = CamadaEnlaceDadosTransmissoraEnquadramento(quadros);
             
            switch(desvio) { 
              case 0:
                camadaFisicaTransmissora.camadaFisicaTransmissora(quadros);
              break;
              case 1:
                camadaFisicaTransmissora.funcaoVioladora(quadros);
                desvio = 0;
            }
     }

     /********************************************************************************************
     * Metodo:  CamadaEnlaceDadosTransmissoraEnquadramento
     * Funcao: estabelecer o protocolo de enquadramento de dados
     * Parametros: quadros, inteiros que contem a sequencia inteira da mensagem de envio
     * Retorno: nenhum 
     ********************************************************************************************/
     private int[] CamadaEnlaceDadosTransmissoraEnquadramento (int[] quadros) {
            int[]  quadroEnquadrado = null;
            switch(tipoDeEnquadramento) {
                 case 1:
                   quadroEnquadrado = CamadaEnlaceDadosTransmissoraEnquadramentoContagemDeCaracteres(quadros);
                 break;
                 case 2: 
                   quadroEnquadrado = CamadaEnlaceDadosTransmissoraEnquadramentoInsercaoDeBytes(quadros);
                 break;
                 case 3:                       
                   quadroEnquadrado = CamadaEnlaceDadosTransmissoraEnquadramentoInsercaoDeBits(quadros);                  
                  break;  
                 case 4:
                   quadroEnquadrado = CamadaEnlaceDadosTransmissoraEnquadramentoViolacaoDaCamadaFisica(quadros);
                   desvio = 1;
                 break;
            }

           return quadroEnquadrado;
     }
     
     /********************************************************************************************
     * Metodo: CamadaEnlaceDadosTransmissoraEnquadramentoViolacaoDaCamadaFisica
     * Funcao: receber uma sequencia inteira de bits e codifica-la no padrao manchester e delimitar 
               os sianais 00 para delimitar inicio e fim de quadro
     * Parametros: quadros, inteiros que contem a sequencia inteira e enquadrada da mensagem de envio
     * Retorno: int[] 
     ********************************************************************************************/   
     private int[] CamadaEnlaceDadosTransmissoraEnquadramentoViolacaoDaCamadaFisica(int[] quadros) {
               int[] quadroEnquadrado; int apontador = 32, temp = 0, displayMask = 1<<31, indice = 0, flagDeAviso = 0; 
               quadros = camadaFisicaTransmissora.CamadaFisicaTransmissoraCodificacaoManchester(quadros);

                
              
               quadroEnquadrado = new int[maiorInteiro32(32*(quadros.length-1) + 2 + 8*quatidadeByet(quadros[quadros.length-1]) +2*maiorInteiro8(32*(quadros.length-1) + 8*quatidadeByet(quadros[quadros.length-1])))]; //determina o tamanho do vetor
                apontador = 30; //faz o vetor andar duas posicoes a frente  
               
                for(int i = 0; i < 32*(quadros.length-1) + 8*quatidadeByet(quadros[quadros.length-1]); i++) {
                        
                        if((quadros[i/32] & displayMask) != 0) {
                                temp = temp | 1 << (apontador-1);
                        }                    //ghsuiao
                        apontador--;
                        //mostrarBits(temp);
                        displayMask = displayMask>>>1;
                        if(apontador < 1) {
                           apontador = 32;
                           quadroEnquadrado[indice] = temp;
                           temp = 0;
                           indice++;
                        }
                        
                        if(((i+1)%8 == 0)) {
                              for(int j = 0; j < 2; j++) {
                                   apontador--;
                                   if(apontador < 1) {
                                       apontador = 32;
                                       quadroEnquadrado[indice] = temp;
                                       temp = 0;
                                       indice++;
                                       if(i == (32*(quadros.length-1) + 8*quatidadeByet(quadros[quadros.length-1])-1)) {
                                            flagDeAviso = 1;
                                       } 
                                    }
                              }
                              
                        } 
                        
                        if(i == (32*(quadros.length-1) + 8*quatidadeByet(quadros[quadros.length-1])-1) && flagDeAviso == 0) {
                                quadroEnquadrado[indice] = temp;
                        }
                         
                        if((i+1)%32 == 0) {
                           displayMask = 1<<31; 
                        }
                }
                
               return quadroEnquadrado;
     }

     /********************************************************************************************
     * Metodo: CamadaEnlaceDadosTransmissoraEnquadramentoContagemDeCaracteres
     * Funcao: receber uma sequencia inteira de bits e injetar um byte de contagem da sequencia de
               caracteres que contêm o quadro 
     * Parametros: quadros
     * Retorno: int[] 
     ********************************************************************************************/
     private int[] CamadaEnlaceDadosTransmissoraEnquadramentoContagemDeCaracteres(int[] quadros) {
             int temp = 0, indiceQuadroEnquadrado = 0, auxiliarTemp = 0;
             int[] quadroEnquadrado = new int[maiorInteiro4((quadros.length-1)*4 + quatidadeByet(quadros[quadros.length-1]) + maiorInteiro3((quadros.length-1)*4 + quatidadeByet(quadros[quadros.length-1])))];
             
             for(int i = 0; i < (quadros.length-1)*4 + quatidadeByet(quadros[quadros.length-1]); i++) {
                    
                  if(quatidadeByet(temp) == 3) {
                       quadroEnquadrado[indiceQuadroEnquadrado]  =  (quatidadeByet(temp)+1)<<24 | temp;
                       indiceQuadroEnquadrado++;
                       temp = 0;
                  }
                  
                   auxiliarTemp = isolarByets(quadros[i/4], i%4);
                   auxiliarTemp = auxiliarTemp << 16-8*(i%3);
                   temp = temp | auxiliarTemp;
    
                   if(i == (quadros.length-1)*4 + quatidadeByet(quadros[quadros.length-1])-1) {
                      quadroEnquadrado[indiceQuadroEnquadrado]  =  (1+quatidadeByet(temp)<<24) | temp;
                   } 
             }      
             return quadroEnquadrado;
     }

   
     /********************************************************************************************
     * Metodo: CamadaEnlaceDadosTransmissoraEnquadramentoContagemDeCaracteres
     * Funcao: receber uma sequencia inteira de bits e injetar um byte de contagem da sequencia de
               caracteres que contêm o quadro 
     * Parametros: quadros
     * Retorno: int[] 
     ********************************************************************************************/
    private int[] CamadaEnlaceDadosTransmissoraEnquadramentoInsercaoDeBytes(int[] quadros) {
          int temp = 0, indiceQuadroEnquadrado = 0, auxiliarTemp = 0;   
          int[] quadroEnquadrado = new int[maiorInteiro4(contarFlag(quadros)+1+(quadros.length-1)*4 + quatidadeByet(quadros[quadros.length-1]) + maiorInteiro4((quadros.length-1)*4  + quatidadeByet(quadros[quadros.length-1])))];
          
            
          temp = (int)'~'<<24; //o byte ~ sera usado como flag de delimitacao do quadro          
 
          for(int i = 0; i < (quadros.length-1)*4 + quatidadeByet(quadros[quadros.length-1]); i++) { 
                   
                 auxiliarTemp = isolarByets(quadros[i/4], i%4);

                 if(auxiliarTemp == (int)'~' || auxiliarTemp == (int)'`') {
                     temp = temp | (int)'`' << 24-8*byteLivre(temp);
                     if(quatidadeByet(temp) == 4) {
                           quadroEnquadrado[indiceQuadroEnquadrado] = temp;
                           indiceQuadroEnquadrado++;
                           temp = 0; 
                     }  
                 }  
               
                 auxiliarTemp = auxiliarTemp << 24-8*byteLivre(temp);
                 temp = temp | auxiliarTemp;
                 
                 if(i == (quadros.length-1)*4 + quatidadeByet(quadros[quadros.length-1])-1) {
                      if(quatidadeByet(temp) == 4) {
                           quadroEnquadrado[indiceQuadroEnquadrado] = temp;
                           indiceQuadroEnquadrado++;
                           quadroEnquadrado[indiceQuadroEnquadrado] = (int)'~'<<24;
                      } else {
                        auxiliarTemp = (int)'~';
                        auxiliarTemp = auxiliarTemp << 24-8*byteLivre(temp);
                        temp = temp | auxiliarTemp;
                        quadroEnquadrado[indiceQuadroEnquadrado] = temp;
                      }   
                      break;
                 }

                 if(quatidadeByet(temp) == 4) {
                    quadroEnquadrado[indiceQuadroEnquadrado] = temp;
                    indiceQuadroEnquadrado++;
                    temp = 0;
                 } 

                 if(i%4 == 3) {
                     auxiliarTemp = (int)'~';  
                     auxiliarTemp = auxiliarTemp << 24-8*byteLivre(temp);
                     temp = temp | auxiliarTemp;
                     if(quatidadeByet(temp) == 4) {
                         quadroEnquadrado[indiceQuadroEnquadrado] = temp;
                         indiceQuadroEnquadrado++;
                         temp = 0;
                     }      
                 }
          }
          
          return quadroEnquadrado;
    }  
    
     /********************************************************************************************
     * Metodo: CamadaEnlaceDadosTransmissoraEnquadramentoInsercaoDeBits
     * Funcao: receber uma sequencia inteira de bits e injetar um bits de padrao 01111110 na mesagem de
               envio, para cada quadro de delimitacao 
     * Parametros: quadros
     * Retorno: int[] 
     ********************************************************************************************/
     private int[] CamadaEnlaceDadosTransmissoraEnquadramentoInsercaoDeBits(int[] quadros) {
              int[] quadroEnquadrado;
              int temp = 0, displayMask = 1<<31, indice = 0, apontador = 32, tamanho = 32*(quadros.length-1) + 8*quatidadeByet(quadros[quadros.length-1]), cont = 0;
              ListaDupla<Integer> listaEnacadeada = new ListaDupla<>();
              
              apontador--;
               for(int j = 0; j < 6; j++) {
                   temp = temp | 1 << (apontador-1);
                   apontador--;    
               }
              apontador--;
              for(int i = 0; i < tamanho; i++) {
                   if((displayMask & quadros[indice]) != 0) {
                      temp = temp | 1 << (apontador-1); 
                      cont++;
                   } else { cont = 0;}
                   if(cont == 5) {
                      apontador--;
                   }
                   apontador--;
                   displayMask = displayMask>>>1;
                   if(apontador < 1) {
                      apontador = 32;
                      listaEnacadeada.inserirFim(temp);
                      //displayMask = 1<<31;
                      temp = 0;
                   }
                   if(((i+1)%8 == 0 && i != 0) || i == (tamanho-1)) {
                      apontador--;
                      if(apontador < 1) {
                         apontador = 32;
                         
                         listaEnacadeada.inserirFim(temp);
                        // displayMask = 1<<31;
                         temp = 0;
                      }  
                      for(int j = 0; j < 6; j++) {
                         temp = temp | 1 << (apontador-1);
                         apontador--;
                         if(apontador < 1) {
                            apontador = 32;
                            listaEnacadeada.inserirFim(temp);
                           // displayMask = 1<<31;
                            temp = 0;
                         }
                      }
                      apontador--;
                      
                      if(apontador < 1 || (i == tamanho-1 && apontador != 0)) {
                            apontador = 32;
                            listaEnacadeada.inserirFim(temp);
                           // displayMask = 1<<31;
                            temp = 0;
                      } 
                      
                   }
                   
                   if((i+1)%32 == 0 && i != 0) {
                         displayMask = 1<<31; 
                         indice++;
                   }
              }
             
             quadroEnquadrado = new int[listaEnacadeada.getComprimentoLista()];
             
             for(int i = 0; listaEnacadeada.getHead() != null; i++) {
                   
                   quadroEnquadrado[i] = ((Integer)listaEnacadeada.getHead().getValor()).intValue();
                   listaEnacadeada.removerInicio();
             }
             
             return quadroEnquadrado;  
     }
     
     
     /********************************************************************************************
     * Metodo: contarFlag
     * Funcao: receber uma sequencia inteira de bits e contar quantos caracteres especiais do tipo '~' e '`' existem
     * Parametros: quadros
     * Retorno: int 
     ********************************************************************************************/
     private int contarFlag(int[] quadros) {
           int soma = 0;
           for(int i = 0; i < quadros.length; i++) {
               for(int j = 0; j < 4; j++) {  
                   if(isolarByets(quadros[i], j) == (int)'~' || isolarByets(quadros[i], j) == (int)'`') {
                       soma++;
                   }
               }    
           }
           return soma;
     }
     
     /********************************************************************************************
     * Metodo: isolarByets
     * Funcao: seja um inteiro que contem cada byte de 8 bits, podemos acessar cada byte especifico numa
               divisao de 0 1 2 3, sendo 0 o byte mais significativo e 3 o menos significativo.
               Assim, se queremos acessar o segundo byte mais significativo sobre uma sequencia inteira a
               basta aplicar a funcao em f(a, 1) = 000000000 000000000 000000000 k, seja k o segundo byte mais significativo
     * Parametros: quadros
     * Retorno: int 
     ********************************************************************************************/
     private int isolarByets(int num, int posicao) {
           int resultado = 0, temp = num;
           temp = num>>>24-posicao*8;
           temp = temp << 24;
           temp = temp >>> 24;
           return temp;
     }

     /********************************************************************************************
     * Metodo: byteLivre
     * Funcao: seja a sequencia binaria sobre um inteiro: 01010101 01011100 11011100 00000000, entao temos que:
               f(01010101 01011100 11011100 00000000) = 3, ou seja o terceiro byte mais significativo esta livre
               f(01010101 01011100 00000000 00000000) = 2, ou seja o segundo byte significativo esta livre
               Portanto a funcao eh establecer qual byte mais significativo está livre. Por exemplo, na
               ilustracao anterior o byte 2 e 3 estavam livres, porem 2 é mais significativo que 3, assim retornamos 2.  
     * Parametros: quadros
     * Retorno: int 
     ********************************************************************************************/
     private int byteLivre(int num) {
         int temp;
         for(int i = 0; i < 4; i++) {
             temp = isolarByets(num, i);
             if(temp == 0) {
               return i;
             }
         }
         return -1;    
     }
     
     /********************************************************************************************
     * Metodo: maiorInteiro8
     * Funcao: retonar o maior inteiro na divisao por 8  
     * Parametros: quadros
     * Retorno: int 
     ********************************************************************************************/ 
     private int maiorInteiro8(int num) {
            if(num%8 == 0) {
               return num/8;
            }
            
            return num/8+1;
     }
     /********************************************************************************************
     * Metodo: maiorInteiro4
     * Funcao: retonar o maior inteiro na divisao por 4  
     * Parametros: num
     * Retorno: int 
     ********************************************************************************************/
     private int maiorInteiro4(int num) {
           if(num%4 == 0) {
               return num/4;
           } 
          
          return num/4+1;
     }
       
      /********************************************************************************************
     * Metodo: maiorInteiro3
     * Funcao: retonar o maior inteiro na divisao por 4  
     * Parametros: num
     * Retorno: int 
     ********************************************************************************************/
      private int maiorInteiro3(int num) {
           if(num%3 == 0) {
               return num/3;
           } 
          
          return num/3+1;
     }
     /********************************************************************************************
     * Metodo: maiorInteiro2
     * Funcao: retonar o maior inteiro na divisao por 4  
     * Parametros: num
     * Retorno: int 
     ********************************************************************************************/
     private int maiorInteiro32(int num) {
         if(num%32 == 0) {
               return num/32;
           } 
          
          return num/32+1;
     }
     
     /********************************************************************************************
     * Metodo: quatidadeByet
     * Funcao: seja um inteiro com essa sequencia:
               01011101 11011010 11011010 11011010
               a quantidade de byte, isto eh: f(01011101 11011010 11011010 11011010) = 4
               f(01011101 11011010 11011010 00000000) = 3
               Assim, a funcao desse metodo eh retornar a quantidade de bytes para qualquer valor do tipo inteiro
               dentro de seus limites estruturais de 32 bits para cada inteiro  
     * Parametros: num
     * Retorno: int 
     ********************************************************************************************/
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
     * Metodo: setOpcao
     * Funcao: estabelcer qual o protoclo de comunicacao entre as camadas e repassa os demais padroes de 
               comunicacao para as camadas inferiores  
     * Parametros: String[] opcao
     * Retorno: nenhum 
     ********************************************************************************************/

     protected void setOpcao(String[] opcao) {
         camadaFisicaTransmissora.setOpcao(opcao);
         switch(opcao[1]) {
            case "contagem de caracter":
                 tipoDeEnquadramento = 1;
            break;  
            case "insercao de Byte":
                 tipoDeEnquadramento = 2;
            break;
            case "insercao de bit":
                 tipoDeEnquadramento = 3;
            break;
            
            case "violacao da camada fisica":
                 tipoDeEnquadramento = 4;
            break;
            default:
             System.out.println("Erro inesperado");
         }  
     }
}
