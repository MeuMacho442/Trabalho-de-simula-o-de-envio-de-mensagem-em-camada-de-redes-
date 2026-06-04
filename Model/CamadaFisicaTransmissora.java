/************************************************************************************************
*Autor............: Gustavo Henrique Oliveira Fernandes
*Matricula........: 202410104
*Inicio...........: -/08/2025 entre 22 a 26
*Ultima alteracao.: -/08/2025 entre 22 a 30
*Nome.............: CamadaFisicaTransmissora
*Funcao...........: receber a mesagem repassada pela a camada de aplicacao transmissora e codifica-la na sequencia manchester, ou manchester diferencial, ou Binaria
                    e apos passa-la para a classe que simula o processo de envio da mensagem do emissor para o receptor  
**************************************************************************************************/


package Model;


public class CamadaFisicaTransmissora {     
    private int tipoDeCodificaco = 0; //recebe o tipo de codificao a ser estabelecido 
    private MeioDeComunicacao meioDeComunicacao; //variavel que simula o envio da menssagem por meio de estruturas fisicas, sinais de ondas ou correntes eletricas
    

    /********************************************************************************************
     * Metodo: Construtor da classe CamadaFisicaTransmissora
     * Funcao: instancia a variavel meioDeComunicacao da classe CamadaAplicacaoTransmissora
     * Parametros: vazio 
     * Retorno: retorna a instância da classe  
     ********************************************************************************************/   
    public CamadaFisicaTransmissora() {
           meioDeComunicacao = new MeioDeComunicacao(); 
    }//fim do construtor CamadaFisicaTransmissora
    
    
     /********************************************************************************************
     * Metodo: camadaFisicaTransmissora
     * Funcao: estabelecer o tipo de codificacao do quadro da mensagem codificada em inteiros, e o tranforma em um fluxo bruto de bits a ser codificado 
               pelas deferentes formas de representacao de sinal. 
     * Parametros: Quadro de inteiros com a mensagem codificada  
     * Retorno: vazio  
     ********************************************************************************************/
    protected void camadaFisicaTransmissora(int quadro[]) {
            
        int[] fluxoBrutosDeBits = null;
        switch(tipoDeCodificaco) {
           case 1:                  
                 fluxoBrutosDeBits = CamadaFisicaTransmissoraCodificacaoBinaria(quadro);
                 break;
           case 2:
                 
                 fluxoBrutosDeBits = CamadaFisicaTransmissoraCodificacaoManchester(quadro);
                 
                 break;
           case 3:
                 fluxoBrutosDeBits = CamadaFisicaTransmissoraCodificacaoManchesterDiferencial(quadro);
                 break;
           default:
            System.out.println("erro");
        }   
       
         meioDeComunicacao.setTipoDeCodificacao(tipoDeCodificaco);    //Comunica para a classe que simula a camada fisica receptora o tipo de codificacao 
                                                                      //estabelecida pelo emissor na camada de aplicacao transmissora.  
         meioDeComunicacao.meioDeComunicacao(fluxoBrutosDeBits); //simula a transmicao do fluxo bruto de bits pelo meio fisico de transmissao
        
    }//fim do metodo camadaFisicaTransmissora
    
    
    protected void funcaoVioladora(int[] quadros) {
           meioDeComunicacao.setTipoDeCodificacao(2);
           meioDeComunicacao.sinalizacaoViolacao();
           meioDeComunicacao.meioDeComunicacao(quadros);
    }
    
    
    
    
    /********************************************************************************************
     * Metodo: CamadaFisicaTransmissoraCodificacaoBinaria
     * Funcao: estabelecer o tipo de codificacao do quadro da mensagem codificada em inteiros, e o tranforma em um fluxo bruto de bits a ser codificado pelas deferentes formas de representacao de sinal. 
     * Parametros: Quadro de inteiros com a mensagem codificada  
     * Retorno: quadro de inteiros para representar o fluxo bruto de bits  
     ********************************************************************************************/
    private int[] CamadaFisicaTransmissoraCodificacaoBinaria(int quadro[]) {
          return quadro; 
    }//fim do metodo CamadaFisicaTransmissoraCodificacaoBinaria


     /********************************************************************************************
     * Metodo: CamadaFisicaTransmissoraCodificacaoManchester 
     * Funcao: estabelecer o tipo de codificacao do quadro da mensagem codificada em inteiros, e o tranforma em um fluxo bruto de bits a ser codificado 
               pelas deferentes formas de representacao de sinal. Nesse caso, a informacao sera dobrada. Tomemos a palavra uesb. Veja que como ele ocupa 32 bits de informacao a 
               a mensagem agora sera agora sera dobrada para o taamnho de 64 bits de informacao. Nesse caso, ue vai ocupar um unico inteiro de 32 bits, e o restante sb vai ocupar os 
               outos 32 bits de informacao. Sendo necessario agora dois iteiros para representa-la. Isso porque o sinal 0 se torna 01 e o 1 se torna 10.
     * Parametros: Quadro de inteiros com a mensagem codificada  
     * Retorno: quadro de inteiros para representar o fluxo bruto de bits  
     ********************************************************************************************/    
    protected int[] CamadaFisicaTransmissoraCodificacaoManchester(int quadro[]) {
               
          int[] resultadoArray = new int[maiorInteiro(64*(quadro.length-1) + 16*quatidadeByet(quadro[quadro.length-1]),32)];      //na codificacao manchester a informacao enviada eh dobrada 
          int a = 0, indice = 0;  
          for(int i = 0; i < quadro.length; i++) {
             int displayMask = 1<<31, temp = 1<<31, acumulador = 0, cosntante = 0; //declaramos uma mascara para pecorrer cada bit do quadro de inteiro a ser analisada.
             indice = 0;
             for(int j = 0; j < 32; j++) {
                    
                   
                   if(isolarByets(quadro[i], indice/8) == 0) {
                       break;
                   }
                   if(j%16 == 0 && j != 0) {               //no caso em que pecorremos os 16 bits mais significativos, teremos um inteiro de 32 bits de informacao, sendo necessario aramazena-lo no vetor de inteiro e reiniciar o processo com os outros 16 bits restante
                      cosntante = 16;                      //essa constante sera util para controlar o alocamento dos 16 bits restantes
                      quadro[i] <<= 16;                    //Pega os 16 bits restantes e os alocas para os 16 bits mais significativos 
                      displayMask = 1<<31;                 //Como os 16 bits menos significativos foram movidos para a metade mais signficativa, torna necessario realocar a mascara
                      resultadoArray[a] = acumulador;      //como sabemos que os 16 bits mais significativos se tornaram 32 bits de informacao armazenamos no fluxo de bits
                      indice = 0;
                      acumulador = 0;                      //Reinicializa o acumulador e recomeca o processo com os bits restantes
                      a++;
                   }

                   if((displayMask & quadro[i]) == 0) { //tecnica util para sabermos se estamos olhando para um sinal alto ou baixo
                        temp = displayMask>>>(j-cosntante+1); //no caso de ler 0, esse sinal se torna baixo e alto.  
                        acumulador = acumulador | temp; //acumula no resultado intermediario
                   } else {
                        temp = displayMask>>>(j-cosntante);//no caso de ler 0, esse sinal se torna alto e baixo. 
                        acumulador = acumulador | temp;//acumula no resultado intermediario
                   }
                   displayMask >>>=1; 
                   indice++;
             }
             resultadoArray[a] = acumulador;
             a++;
          }
          
          return resultadoArray;
    }//fim do metodo CamadaFisicaTransmissoraCodificacaoManchester

    /********************************************************************************************
     * Metodo: CamadaFisicaTransmissoraCodificacaoManchesterDiferencial 
     * Funcao: estabelecer o tipo de codificacao do quadro da mensagem codificada em inteiros, e o tranforma em um fluxo bruto de bits a ser codificado 
               pelas deferentes formas de representacao de sinal. Nesse caso a informacao tambem sera dobrada. No entanto, tem a peculiaridade de que toda vez em que ver o 1 havera
               a inversao de sinal, toda vez que detecta o zero o sinal se mantem instavel e nao se inverte. Nesse sentido, estabeleci o padrrao de toda vez que o sinal
               comecar em 01, entao temos o 1 como leitura inicial. Toda vez em que comecar com 10, temos entao o zero. 
     * Parametros: Quadro de inteiros com a mensagem codificada  
     * Retorno: quadro de inteiros para representar o fluxo bruto de bits  
     ********************************************************************************************/    
    private int[] CamadaFisicaTransmissoraCodificacaoManchesterDiferencial(int quadro[]) {
          int[] resultadoArray = new int[2*quadro.length];
          int a = 0, IndiceBinario = 0;
          int displayMask, temp, acumulador = 0, cosntante;
          int[] vetorDeslocamento = new int[2];  //na codificacao manchester a informacao enviada eh dobrada
          
          for(int i = 0; i < quadro.length; i++) {
              displayMask = 1<<31; temp = 0; acumulador = 0; cosntante = 0; 
               
              for(int j = 0; j <32; j++) {
                 if(j%16 == 0 && j != 0) {  //essa estrutura de controle tem a mesma finalidade que a vista anterior na codificao manchester
                      cosntante = 16;
                      quadro[i] <<= 16;
                      displayMask = 1<<31; 
                      resultadoArray[a] = acumulador;
                      acumulador = 0;
                      a++;
                 }

                 /****
                  * aqui temos um modelamento de uma maquina finita de estados. Supomos de que temos uma sequencia de 00000
                  * essa mensagem codificada em manchester diferencial se torna 1010101010, perceba de que o 1 eh alocado a exatos "displayMask>>>(j-cosntante)" e acumulado no
                  * no resultado intermediario
                  * Caso ve o 1, entao o padrao varia e o 1 deve ser alocado a exatos "displayMask>>>(j-cosntante+1)" e acumalado no resultado intermediario. Se o ve novamente
                  * entao o aloca a exatos "displayMask>>>(j-cosntante)" e repete esse mesmo padrao
                  ****/
                 vetorDeslocamento[0] = displayMask>>>(j-cosntante); 
                 vetorDeslocamento[1] = displayMask>>>(j-cosntante+1); 
                                                                                                                           
                 if((displayMask & quadro[i]) != 0) {
                     IndiceBinario = (IndiceBinario+1)%2; //caso veja 1, realiza uma transicao de estado
                 }
                   
                 acumulador = acumulador | vetorDeslocamento[IndiceBinario]; //acumula no resultado intermediario
                 
                 displayMask >>>=1; //ao final realiza um deslocamento para direita
              }
              resultadoArray[a] = acumulador;
              a++;
          } 
           
          return resultadoArray;
    }//fim do metodo CamadaFisicaTransmissoraCodificacaoManchesterDiferencial
    

    /********************************************************************************************
     * Metodo: setOpcao
     * Funcao: mensagem entre classes para sinalizar a tecnica de codificacao, 
     * Parametros: String Opcao - define o tipo de mensagem a ser codificada  
     * Retorno: vazio  
     ********************************************************************************************/
    protected void setOpcao(String[] Opcao) {
         
         if(Opcao[0].equals("Binaria")) {
             tipoDeCodificaco = 1;
         } else if(Opcao[0].equals("Manchester")) {
             tipoDeCodificaco = 2;
         } else {
            tipoDeCodificaco = 3;
         }
         meioDeComunicacao.setOpcao(Opcao);
    }//fim do metodo setOpcao

    protected int maiorInteiro(int num, int a) {
          if(num % a == 0) {
             return num/a;
          }
          return num/a+1;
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
      private int isolarByets(int num, int posicao) {
           int resultado = 0, temp = num;
           temp = num>>>24-posicao*8;
           temp = temp << 24;
           temp = temp >>> 24;
           return temp;
     } 
}
