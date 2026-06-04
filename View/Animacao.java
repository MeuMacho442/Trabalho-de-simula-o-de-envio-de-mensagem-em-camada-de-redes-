/************************************************************************************************
* Autor............: Gustavo Henrique Oliveira Fernandes
* Matricula........: 202410104
* Inicio...........: -/08/2025 (entre 22 a 26)
* Ultima alteracao.: -/08/2025 (entre 22 a 30)
* Nome.............: Animacao
* Funcao...........: Simular visualmente a transmissão de bits pelo meio de comunicação. 
*                    Desenha linhas representando sinais "alto" e "baixo", controla a movimentação
*                    das linhas no painel e gerencia a continuidade do sinal usando uma lista dupla.
**************************************************************************************************/


package View;

import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.shape.Line;
import javafx.application.Platform;
import javafx.scene.paint.Color;
import Model.ListaDupla;
import Model.ListaDupla.Element;

public class Animacao { 
      
     private Pane MeioDeComunicao; // Painel onde as linhas representando os sinais serão desenhadas
     private Line linha; 
     private ListaDupla<Line> lista; //lista duplamente encadeada para amarmazenar cada linha em cadeia em que eh desenhada
     private static int anterior = 0; //recurso em que armazena o estado anterior da onda digitalizada, util para decidr quando se desenha linhas verticais
     
    /********************************************************************************************
    * Método: Construtor Animacao
    * Função: Inicializa o painel de comunicação e a lista duplamente encadeada para armazenar as linhas da animação
    * Parâmetros: nenhum
    * Retorno: nenhum
    ********************************************************************************************/
     public Animacao() {
           MeioDeComunicao = Janela.getPane();
           lista = new ListaDupla<>(); 
     }//fim do construtor Animacao
     
    /********************************************************************************************
    * Método: iniciar
    * Função: Recebe um bit e o prepara para ser animado. Divide o byte em 4 partes de 8 bits
    *         e chama o método anima para cada byte não nulo.
    * Parâmetros: int bitSinal -> byte a ser transmitido
    * Retorno: nenhum
    ********************************************************************************************/
     public void iniciar(int bitSinal) {
         int temp, cont = 0;
         for(int j = 0; j < 4; j++) {
            temp = bitSinal<<(j*8);
            temp = temp>>>24;
            if(verificarBitsEhNulo(temp)) {
                continue; 
            }
            anima(temp);
         }  
     }//fim do metodo iniciar 
     
     /********************************************************************************************
    * Método: anima
    * Função: Percorre cada bit do byte e chama o método desenhar para representar "alto" ou "baixo"
    *         Adiciona uma pausa entre cada bit para simular o tempo de transmissão.
    * Parâmetros: int temp -> byte a ser animado
    * Retorno: nenhum
    ********************************************************************************************/
     private void anima(int temp) {
            int desplayMask = 1<<7;
            for(int i = 0; i < 8; i++) {
                if((desplayMask & temp) == 0) {
                   desenhar("baixo");
                } else {
                   desenhar("alto");
                }

                desplayMask = desplayMask>>1; 

                try {
                    Thread.sleep(140);
                } catch(Exception ex) {

                }
            }
     }//fim do metodo anima
     
    /********************************************************************************************
    * Método: FinalizarMovimentacao
    * Função: Move todas as linhas da lista até a posição final do painel de comunicação
    * Parâmetros: nenhum
    * Retorno: nenhum
    ********************************************************************************************/
     public void FinalizarMovimentacao() {
           Element ptr = lista.getHead();
           while(((Line)ptr.getValor()).getStartX() < 680) {
                mover();
                try {
                     Thread.sleep(140);
                } catch(Exception ex) {

                }
    
           }
     } //fim do metodo FinalizarMovimentacao
 
    /********************************************************************************************
    * Método: desenhar
    * Função: Desenha uma linha representando um bit "alto" ou "baixo". Cria linhas verticais 
    *         quando há mudança de fase para manter continuidade visual do sinal.
    *         Adiciona as linhas na lista e no painel usando Platform.runLater para thread do JavaFX.
    * Parâmetros: String IntensidadeSinal -> "alto" ou "baixo"
    * Retorno: nenhum
    ********************************************************************************************/
     private void desenhar(String IntensidadeSinal) {
             
             Line novaLinha, linhaVertical;
             switch (IntensidadeSinal) {
               case "alto":
                 novaLinha = new Line(-32, 25, 0, 25);
                 novaLinha.setStroke(Color.GREEN);
                 novaLinha.setStrokeWidth(3);
                 if(anterior != 1) {
                     linhaVertical = new Line(0, 55, 0, 25);
                     linhaVertical.setStroke(Color.GREEN);
                     linhaVertical.setStrokeWidth(3);
                     lista.inserirInicio(linhaVertical);
                     eliminarRedudancia(); 
                     anterior = 1;     
                     Platform.runLater(() -> {
                        MeioDeComunicao.getChildren().add(linhaVertical);
                     });
                 }
                 break;
              case "baixo":
                novaLinha = new Line(-32, 55, 0, 55);
                novaLinha.setStroke(Color.GREEN); 
                novaLinha.setStrokeWidth(3);
                if(anterior != 0) {
                     linhaVertical = new Line(0, 55, 0, 25);
                     linhaVertical.setStroke(Color.GREEN);
                     linhaVertical.setStrokeWidth(3);
                     lista.inserirInicio(linhaVertical);
                     eliminarRedudancia(); 
                     anterior = 0;
                     Platform.runLater(() -> {
                         MeioDeComunicao.getChildren().add(linhaVertical);
                     });
                }
                break;
               default:
               return;
           }

          Line finalLinha = novaLinha;
          lista.inserirInicio(finalLinha);
          eliminarRedudancia();
         Platform.runLater(() -> {
                  mover();
                  MeioDeComunicao.getChildren().add(finalLinha);
         });
  } //fim do metodo desenhar 
     
    /********************************************************************************************
    * Método: eliminarRedudancia
    * Função: Limita o tamanho da lista de linhas para não exceder 40 elementos,
    *         removendo o final da lista se necessário.
    * Parâmetros: nenhum
    * Retorno: nenhum
    ********************************************************************************************/
     private void eliminarRedudancia() {
            if(lista.getComprimentoLista() > 40) {
                lista.removerFim();
            }
     }//fim do metodo eliminarRedudancia


    /********************************************************************************************
    * Método: mover
    * Função: Move todas as linhas da lista horizontalmente para frente, simulando
    *         a propagação do sinal pelo painel de comunicação.
    * Parâmetros: nenhum
    * Retorno: nenhum
    ********************************************************************************************/
     public void mover() {
           Element ptr = lista.getTail();
           double anterior; 
           while(ptr != null) {
                ((Line)ptr.getValor()).setStartX(((Line)ptr.getValor()).getStartX()+34);     
                ((Line)ptr.getValor()).setEndX(((Line)ptr.getValor()).getEndX()+34);
                ptr = ptr.getPrev();
           }
     }//fim do metodo mover 
     
    /********************************************************************************************
    * Método: verificarBitsEhNulo
    * Função: Verifica se todos os bits de um byte são zero, retornando true se for o caso
    * Parâmetros: int temp -> byte a ser verificado
    * Retorno: boolean -> true se todos os bits forem 0, false caso contrário
    ********************************************************************************************/     
     private boolean verificarBitsEhNulo(int temp) {
           int cont = 0;
           int dispalyMask = 1; 
           for(int i = 0; i < 8; i++) {
                if((dispalyMask & temp) == 0) {
                   cont++;
                } 
                dispalyMask = dispalyMask<<1; 
          }
          if(cont == 8) {
             return true;
          }
          
          return false;
     } //fim do metodo verificarBitsEhNulo
}
