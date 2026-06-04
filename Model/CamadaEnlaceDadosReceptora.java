/************************************************************************************************
*Autor............: Gustavo Henrique Oliveira Fernandes
*Matricula........: 202410104
*Inicio...........: -/08/2025
*Ultima alteracao.: -/08/2025
*Nome.............: CamadaEnlaceDadosReceptora
*Funcao...........: receber um quadro binario da cmada de aplicaco transmissora e desenquadra-la na sequencia insercao de bits, bytes, violacao da camada fisica e contage de caracters.
**************************************************************************************************/


package Model;

public class CamadaEnlaceDadosReceptora {
    
    private int tipoDeEnquadramento;
    private CamadaDeAplicacaoReceptora camadaDeAplicacaoReceptora; 
    
    public CamadaEnlaceDadosReceptora() {
         camadaDeAplicacaoReceptora = new CamadaDeAplicacaoReceptora();
    }

    protected void camadaEnlaceDadosReceptora(int[] quadro) {
              quadro = CamadaEnlaceDadosReceptoraEnquadramento(quadro);
              camadaDeAplicacaoReceptora.camadaDeAplicacaoReceptora(quadro);
    }
    

    /********************************************************************************************
     * Metodo:  CamadaEnlaceDadosTransmissoraEnquadramento
     * Funcao: desenquadrar a informcao de controle com base no protocolo de enquadramento de dados usado
     * Parametros: quadros, inteiros que contem a sequencia inteira da mensagem de envio
     * Retorno: nenhum 
     ********************************************************************************************/
    private int[] CamadaEnlaceDadosReceptoraEnquadramento(int[] quadro) {
         switch(tipoDeEnquadramento) {
             case 1:
              
               quadro = CamadaEnlaceDadosReceptoraEnquadramentoContagemDeCaracteres(quadro);
              
             break;
             case 2:
               quadro = CamadaEnlaceDadosReceptoraEnquadramentoInsercaoDeBytes(quadro); 
             break;
             case 3:
               quadro = CamadaEnlaceDadosReceptoraEnquadramentoInsercaoDeBits(quadro);        
                
             break;
             case 4:               
                quadro = CamadaEnlaceDadosReceptoraEnquadramentoViolacaoDaCamadaFisica(quadro);
                quadro = CamadaFisicaReceptoraCodificacaoManchester(quadro);
                
             break;
             default:
             System.out.println("Erro");
             break;
         }
         return quadro;
    }
     /********************************************************************************************
     * Metodo: CamadaEnlaceDadosReceptoraEnquadramentoViolacaoDaCamadaFisica 
     * Funcao: desenquadrar a informcao de controle com base no protocolo da violcao da camada fisica
               para isso, basta pecorrer o vetor de dois em dois e desconsiderar o padrao de flag 
               usado, seja 00 ou 11. 
     * Parametros: quadros, inteiros que contem a sequencia inteira da mensagem de envio
     * Retorno: int[] 
     ********************************************************************************************/

    private int[] CamadaEnlaceDadosReceptoraEnquadramentoViolacaoDaCamadaFisica(int[] quadro) {
               int[] quadroDesenquadrado = new int[quadro.length];
               int temp =0, apontador = 32, a = 0, displayMask = 1 << 31, auxliarTemp = 0;
               for(int i = 0; i < quadro.length*32; i+= 2) {
                   if(((quadro[i/32] & displayMask) != 0) || (quadro[(i+1)/32] & (displayMask>>>1)) != 0) {
                        for(int j = 0; j < 2; j++) {
                            if((quadro[(i+j)/32] & (displayMask >>> j)) != 0) {
                                     auxliarTemp = 1;
                            } else {
                                     auxliarTemp = 0;
                            }
                            temp = temp | auxliarTemp << (apontador-1);
                            apontador--;
                            if(apontador < 1 && i != quadro.length*32-4) {
                                 quadroDesenquadrado[a] = temp;
                                 temp = 0;
                                 apontador = 32;
                                 a++;
                            }
                        }
                       
                   }
                    displayMask = displayMask >>> 2;
                   if(displayMask < 1) {
                      displayMask = 1<<31;
                   }
                   if(i == quadro.length*32-4) {
                          quadroDesenquadrado[a] = temp;
                          temp = 0;       
                          a++;
                          break;
                   }
               }
               return quadroDesenquadrado;  
    }
    

    /********************************************************************************************
     * Metodo: CamadaEnlaceDadosReceptoraEnquadramentoViolacaoDaCamadaFisica 
     * Funcao: desenquadrar a informcao de controle com base no protocolo de contagem de caracteres
               para isso, basta considerar a informacao de controle e contar quantos caracteres fazem parte do quadro de leitura. 
     * Parametros: quadros, inteiros que contem a sequencia inteira da mensagem de envio
     * Retorno: int[] 
     ********************************************************************************************/
    private int[] CamadaEnlaceDadosReceptoraEnquadramentoContagemDeCaracteres(int[] quadro) {
         
            int indice = 0, temp = 0, byteLivre = 0, a = 0, indiceByteLivreDoQuadro = 0, cont = 0;
            int[] quadroDesenquadrado = new int[maiorInteiro4(3*quadro.length-4 + quatidadeByet(quadro[quadro.length-1]))]; 
          try {  
            for(int i = 0;  i < 4*(quadro.length-1) + quatidadeByet(quadro[quadro.length-1]); i++) {
                if(cont != 0) {
                      temp = temp | isolarByets(quadro[indice], byteLivre) << (24-indiceByteLivreDoQuadro*8);
                      indiceByteLivreDoQuadro++;
                      cont--; 
                } else {
                      cont = isolarByets(quadro[indice], byteLivre)-1;
                }
                if(quatidadeByet(temp) == 4 || i == (4*(quadro.length-1) + quatidadeByet(quadro[quadro.length-1])-1)) {
                      quadroDesenquadrado[a] = temp;
                      a++;
                      temp = 0;
                      indiceByteLivreDoQuadro = 0;
                }
                byteLivre++;
                if((i+1) % 4 == 0) {
                   byteLivre = 0;
                   indice++;
                }  
             } 
         } catch(Exception ex) {

         }
            
            return quadroDesenquadrado;
    }
    
     /********************************************************************************************
     * Metodo: CamadaEnlaceDadosReceptoraEnquadramentoViolacaoDaCamadaFisica 
     * Funcao: desenquadrar a informcao de controle com base no protocolo de insercao de bytes.
               Assim, pois, seja a sequencia ~asda~fgfh~, esse algoritmo simula um
               automato finito de estado, caso veja ainformcao de controle ~, a descarta.
               Caso veja a informcao de controle escape '`', entao pegue qualquer alfabeto de entrada adjacente do byte
               Formalmente, entao, temos uma maquina de tres estados {q0, q1, q2}, cada estado refere-se ao comportamento
               do algoritimo. Caso seja q0, entao a informaco deve ser considerada, caso q1, a informcao deve ser descartada
               caso q2, entao considere a informacao adjacente, qualquer que seja.     
     * Parametros: quadros, inteiros que contem a sequencia inteira da mensagem de envio
     * Retorno: int[] 
     ********************************************************************************************/ 
    private int[] CamadaEnlaceDadosReceptoraEnquadramentoInsercaoDeBytes(int[] quadro) {
            int indiceByte = 0, temp = 0, auxiliarTemp = 0, indiceByteLivre = 0, a = 0;
            int[] quadroDesenquadrado = new int[maiorInteiro5(4*(quadro.length-1)+quatidadeByet(quadro[quadro.length-1])-1)];
            //System.out.println(4*(quadro.length-1)+quatidadeByet(quadro[quadro.length-1]));
            for(int i = 0; i < 4*(quadro.length-1)+quatidadeByet(quadro[quadro.length-1])-1; i++) {
                  temp = isolarByets(quadro[i/4], i%4);
                  switch((char) temp) {
                     case '~':
                        auxiliarTemp = auxiliarTemp | 0;
                     break;
                     case '`':
                        i++;
                        auxiliarTemp = auxiliarTemp | isolarByets(quadro[i/4], i%4) << 24-8*indiceByteLivre;
                        indiceByteLivre++;
                     break;
                     default:
                        auxiliarTemp = auxiliarTemp | isolarByets(quadro[i/4], i%4) << 24-8*indiceByteLivre;
                        indiceByteLivre++;
                  }
                   
                  if(indiceByteLivre > 3 || i == (4*(quadro.length-1)+quatidadeByet(quadro[quadro.length-1])-2)) {
                     indiceByteLivre = 0;
                     quadroDesenquadrado[a] = auxiliarTemp;   
                     auxiliarTemp = 0;
                     a++;
                  }
            }
            return quadroDesenquadrado;
    }
    
     /********************************************************************************************
     * Metodo:  CamadaEnlaceDadosReceptoraEnquadramentoInsercaoDeBits
     * Funcao: desenquadrar a informcao de controle com base no protocolo de insercao de bits     
     * Parametros: quadros, inteiros que contem a sequencia inteira da mensagem de envio
     * Retorno: int[] 
     ********************************************************************************************/
    private int[] CamadaEnlaceDadosReceptoraEnquadramentoInsercaoDeBits(int[] quadro) {
             int cont = 0, apontador = 32, displayMask = 1<<31, temp = 0, indice = 0, auxliarTemp = 0, indiceVetor = 0, indiceByteLivre = 0;
             int[] quadroDesenquadrado =  new int[maiorInteiro(quadro.length*32, 32)];
                  
             for(int i = 0; i < quadro.length*32; i++) {
                    temp = displayMask & quadro[indiceVetor];
                    temp = (temp != 0) ? 1 : 0; 
                    if(cont == 5 && temp == 0) {
                          auxliarTemp = auxliarTemp | 0;
                          cont = 0; 
                    } else {
                         auxliarTemp = auxliarTemp | temp << (apontador-1);                     
                         apontador--;
                    }                 
                    cont = (cont == 5) ? 0 : cont;                   
                    cont = (temp != 0) ? cont+1 : 0;  
                   
                   if(displayMask == 1) {
                        displayMask = 1<<31;
                        indiceVetor++;  
                   } else {                     
                      displayMask = displayMask>>>1; 
                   }
       
                   if(apontador < 1 || i == quadro.length*32-1) {
                       quadroDesenquadrado[indice] = auxliarTemp;
                       apontador = 32; 
                       auxliarTemp = 0;
                       indice++;
                   }  
             }

             auxliarTemp = 0;
             indiceVetor = 0;
             int[] quadroDesenquadradoFinal = new int[((quadroDesenquadrado.length-1)*4 + quatidadeByet(quadroDesenquadrado[quadroDesenquadrado.length-1])-1)];
              
             for(int i = 1; i < 4*(quadroDesenquadrado.length-1) + quatidadeByet(quadroDesenquadrado[quadroDesenquadrado.length-1]); i+=2) {
                      temp = isolarByets(quadroDesenquadrado[i/4], i%4);
                      auxliarTemp = auxliarTemp | temp << 24 - 8*indiceByteLivre;
                      indiceByteLivre++; 
                      if(indiceByteLivre > 3 || i == 4*(quadroDesenquadrado.length-1) + quatidadeByet(quadroDesenquadrado[quadroDesenquadrado.length-1])-2) {
                             indiceByteLivre = 0;
                             quadroDesenquadradoFinal[indiceVetor] = auxliarTemp;   
                             auxliarTemp = 0;
                             indiceVetor++;     
                      } 

            }
             
               
             return quadroDesenquadradoFinal;
    }
    
    /********************************************************************************************
     * Metodo: CamadaFisicaTransmissoraCodificacaoManchester 
     * Funcao: estabelecer o tipo de codificacao do quadro da mensagem codificada em inteiros, e o tranforma em um fluxo bruto de bits a ser codificado 
               pelas deferentes formas de representacao de sinal. Nesse caso, a informacao sera dobrada. Tomemos a palavra uesb. Veja que como ele ocupa 32 bits de informacao a 
               a mensagem agora sera agora sera dobrada para o taamnho de 64 bits de informacao. Nesse caso, ue vai ocupar um unico inteiro de 32 bits, e o restante sb vai ocupar os 
               outos 32 bits de informacao. Sendo necessario agora dois iteiros para representa-la. Isso porque o sinal 0 se torna 01 e o 1 se torna 10.
     * Parametros: Quadro de inteiros com a mensagem codificada  
     * Retorno: quadro de inteiros para representar o fluxo bruto de bits  
     ********************************************************************************************/
    private int[] CamadaFisicaReceptoraCodificacaoManchester(int[] quadro) {
              int[] resultadoArray = new int[maiorInteiro(((quadro.length-1)*32+8*quatidadeByet(quadro[quadro.length-1]))/2, 32)];  //veja que como eh garantido que o processo de transmissao seja dobrado, entao o fluxo de bits ser divisivel por 2
              int displayMask, acumalador = 0, intermediario = 0, indice = 0;

              for(int i = 0; i < quadro.length; i++) {
                 displayMask = 1<<31; //aloca a mascara a partir do bit mais significativo
                 indice = 0;    

                 for(int j = 0; j < 32; j = j+2) {//nesse caso devemos relizar um percuso de dois a dois bits
                     //mostrarBits(isolarByets(quadro[i],indice/8));
                     if(isolarByets(quadro[i],indice/8) == 0) {
                          break;
                     } 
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
     * Metodo: byteLivre
     * Funcao: seja a sequencia binaria sobre um inteiro: 01010101 01011100 11011100 00000000, entao temos que:
               f(01010101 01011100 11011100 00000000) = 3, ou seja o terceiro byte mais significativo esta livre
               f(01010101 01011100 00000000 00000000) = 2, ou seja o segundo byte significativo esta livre
               Portanto a funcao eh establecer qual byte mais significativo está livre. Por exemplo, na
               ilustracao anterior o byte 2 e 3 estavam livres, porem 2 é mais significativo que 3, assim retornamos 2.  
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
    
    private int maiorInteiro5(int num) {
           if(num%5 == 0) {
               return num/5;
           } 
          
          return num/5+1;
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
     * Metodo: maiorInteiro
     * Funcao: retonar o maior inteiro na divisao por a, qualquer que seja a>0 
     * Parametros: num, a -> int
     * Retorno: int 
     ********************************************************************************************/

     private int maiorInteiro(int num, int a) {
            if(num%a == 0) {
               return num/a; 
           } 
          
          return num/a+1;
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









