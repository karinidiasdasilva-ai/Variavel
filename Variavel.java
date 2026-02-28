import java.util.*; 
import java.time.*;
// Comendo que importa os dados da biblioteca que serão usados.
public class Variavel {
// Início do código de execução.Declaração da classe variável.
    public static void main (String[] args) {
        // Declaração do método executor main(), ou superclasse.
        int horaAtual = LocalDateTime.now().getHour();
        int minutoAtual = LocalDateTime.now().getMinute();
        int segundoAtual = LocalDateTime.now().getSecond();
            //Declaração da variável que vai receber a tempo no horário atual.   
        System.out.println(horaAtual + ":" + minutoAtual + ":" + segundoAtual);
    }// Finalizou o método execortor main.    
}// Finalizou a classe variável.
