/************************************************************************************************
* Autor............: Gustavo Henrique Oliveira Fernandes
* Matricula........: 202410104
* Inicio...........: 30/08/2025 
* Ultima alteracao.: 31/08/2025 
* Nome.............: AplicacaoReceptora
* Funcao...........: Classe responsavel por representar a camada de aplicacao receptora no modelo.
*                    Recebe a mensagem convertida pela camada de aplicação e a exibe na interface
*                    grafica, garantindo que a atualização ocorra na thread correta do JavaFX.
**************************************************************************************************/

package Model;
//importacoes necessario
import Controller.Controle;
import javafx.application.Platform;

public class AplicacaoReceptora {
    /********************************************************************************************
     * Metodo: aplicacaoReceptora
     * Funcao: Recebe a mensagem ja convertida em String e envia para a interface grafica do 
     *         receptor. O metodo utiliza Platform.runLater para garantir que a atualizacao da UI
     *         seja feita na thread principal do JavaFX.
     * Parametros: String menssage -> mensagem recebida e pronta para ser exibida
     * Retorno: nenhum
     ********************************************************************************************/ 
     public void aplicacaoReceptora(String menssage) {
        Platform.runLater(() -> {
            Controle.AdicionarTextoInterfaceReceptora(menssage);
        });
     }//fim do metodo aplicacaoReceptora      
}//fim da classe AplicacaoReceptora