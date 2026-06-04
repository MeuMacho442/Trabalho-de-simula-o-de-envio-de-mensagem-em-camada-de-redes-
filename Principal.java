/************************************************************************************************
*Autor............: Gustavo Henrique Oliveira Fernandes
*Matricula........: 202410104
*Inicio...........: 22/08/2025
*Ultima alteracao.: -/08/2025 //descolhecido
*Nome.............: Principal
*Funcao...........: instanciar a classe Janela e o Controler. Fundamentais para, respectivamente, 
                      - construir a interface de iteracao com o usuario
                      - Comunicar a classe do diretorio View com o diretorio Model 
**************************************************************************************************/

//importacoe necessarias para inicializacao do programa
import javafx.application.Application;
import javafx.stage.Stage;
import View.Janela;
import Controller.Controle;

public class Principal extends Application { //extende da classe abstrata Aplcation
  
  /********************************************************************************************
  * Método: start
  * Função: Estabelece a cena principal, inicializa a instancia da classe Controle, permitindo 
  *         uma coesao entre a interface de iteracao com o usuario e a logica de processamento de dados
  * Parâmetros: primaryStage - instancia da classe Stage, relizando uma passagem por ponteiro para manipula-la
  *             diretamente da classe janela
  * Retorno: vazio  
  ********************************************************************************************/
  @Override
  public void start(Stage primaryStage) {
       Janela janela = new Janela(primaryStage);  
       new Controle(janela).iniciar();
  }//fim do metodo start  

   /********************************************************************************************
  * Método: main
  * Função: Estrutura todo o fluxo de execucao do projeto
  * Parâmetros: args
  * Retorno: vazio  
  ********************************************************************************************/
  public static void main(String[] args) {
      launch(args); //Como houve uma extensao da classe Application, podemoas acessar o metodo launch(String) da super classe.  
  } 
}//fim da Classe Principal