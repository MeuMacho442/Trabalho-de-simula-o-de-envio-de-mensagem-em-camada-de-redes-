/************************************************************************************************
*Autor............: Gustavo Henrique Oliveira Fernandes
*Matricula........: 202410104
*Inicio...........: 16/03/2025
*Ultima alteracao.: 21/03/2025
*Nome.............: ConfigurarButao
*Funcao...........: Estabelecer o alocamento de componentes de butoes na tela de interação com o usuário. 
**************************************************************************************************/


package View;
import javafx.scene.control.Button;

public class ConfigurarButao {

        private Button butao;
	private String titulo;

       public ConfigurarButao(String titulo) {
            butao = new Button(titulo);
       } 

       /********************************************************************************************
       * Método: Construtor da classe
       * Função: Instancia e configura um botão com posicao, tamanho e titulo inicial.
       * Parâmetros: int x, int y - posição do botão na tela
       *             int largura, int altura - dimensões do botão
       *             String titulo - texto exibido no botão
       * Retorno: retorna a instância da classe  
       ********************************************************************************************/

        public ConfigurarButao(int x, int y, int largura, int altura, String titulo) {
               butao = new Button(titulo); 
               butao.setLayoutX(x); butao.setLayoutY(y);
               butao.setPrefSize(largura, altura);
               titulo = this.titulo;               
        } //fim do construtor

       /********************************************************************************************
       * Metodo: customizar
       * Funcao: Aplica estilo ao botao (cor, fundo, tamanho e fonte da letra, borda arredondada)
       * Parametros: String cor -> cor do texto
       *             String cor_fundo -> cor de fundo
       *             String tamanho_fonte -> tamanho da fonte em pixels
       *             String fonte -> nome da fonte
       *             String radius -> raio da borda arredondada
       * Retorno: vazio
       ********************************************************************************************/ 
        public void customizar(String cor, String cor_fundo, String tamanho_fonte, String fonte, String radius) {
               butao.setStyle(
                   "-fx-background-color: " + cor + ";" +
                   "-fx-text-fill: " + cor_fundo + ";" +
                   "-fx-font-size: " + tamanho_fonte + "px;" +
                   "-fx-font-family: " + fonte + ";" + 
                   "-fx-background-radius: " + radius + ";"
               );
        } // fim do metodo customizar

        /********************************************************************************************
        * Metodo: Construtor da classe
        * Funcao: reposiciona os butoes na tela
        * Parâmetros: int x, int y - posição do botão na tela             
        * Retorno: vazia  
        ********************************************************************************************/  
        public void setPosicao(double x, double y) {
               butao.setLayoutX(x); 
               butao.setLayoutY(y);
        }// fim do metodo setPosicao
        
       	/********************************************************************************************
        * Metodo: setPosicao
        * Funcao: Reposiciona o botao na tela
        * Parametros: int x, int y -> nova posicao do botao
        * Retorno: vazio
        ********************************************************************************************/ 
        public void setDimensao(int x, int y) {
               butao.setPrefWidth(x); 
               butao.setPrefHeight(y);
        } //fim do metodo setDimensao
         
       /********************************************************************************************
        * Metodo: setDimensao
        * Funcao: Define a largura e altura do botao
        * Parametros: int x -> largura, int y -> altura
        * Retorno: vazio
        ********************************************************************************************/
        public void setDimensaoX(int x) {
               butao.setPrefWidth(x); 
        }//fim do metodo setDimensaoX

        /********************************************************************************************
        * Metodo: setDimensaoX
        * Funcao: Define apenas a largura do botao
        * Parametros: int x -> largura
        * Retorno: vazio
        ********************************************************************************************/
        public void setDimensaoY(int y) {
               butao.setPrefHeight(y); 
        } // fim do metodo setDimensaoY
        
       /********************************************************************************************
        * Metodo: getButton
        * Funcao: Retorna o objeto Button associado a esta classe
        * Parametros: nenhum
        * Retorno: Button -> botao configurado
        ********************************************************************************************/  
        public Button getButton() {
               return butao;
        }//fim do metodo getButton
        
               
}// fim da classe
