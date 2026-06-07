package org.example;

public class Rules {

    public static String analisadorDeNucleos(){

        int quantidadeDeNucleos = HardwareService.pegarNucleoFisicoProcessador();

        if (quantidadeDeNucleos > 6){
            return "Processador excelente! Ideal para o uso pesado: Desenvolvimento, Arquitetura, Engenharia... ";
        }

        if (quantidadeDeNucleos >=4){
            return "Processador para uso moderado. Ideal para o uso em: Planilhas, Vídeos e Multitarefas básica.";
        }

        else return "Processador um pouco mais antigo. Ideal para navegação básica.";


    }

    public static String analisadorDeMemoriaRam(){
        double memoriaRam = HardwareService.pegarMemoriaRam();
        if (memoriaRam >=14){
            return " Memória ram: excelente! Ideal para Programação,Arquitetura, Engenharia";
        }
        if (memoriaRam >6){
            return " Memória ram: Boa! Ideal para multitarefas básica.";
        }

        else return " Memória ram Limitada! Uso limitado";
        };



}
