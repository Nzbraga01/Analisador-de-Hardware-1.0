package org.example;

public class Main {
    public static void main(String[] args) {



      String modeloSistemaOperacional = HardwareService.pegarSistemaOperacional();
        System.out.println(modeloSistemaOperacional);

      String modeloProcessador = HardwareService.pegarNomeDoProcessador();
        System.out.println(modeloProcessador);

        int nucleoFisicoProcessador = HardwareService.pegarNucleoFisicoProcessador();
        System.out.println("O número de Núcles físicos do processador é de: " + nucleoFisicoProcessador);


      double memoriaRam = HardwareService.pegarMemoriaRam();
        System.out.printf("Total de Memória RAM instalada: %.2f GB\n", memoriaRam   );


       String analiseDeHardware = Rules.analisadorDeNucleos();
        System.out.println(analiseDeHardware);

        String analisadorDeMemoriaRam =  Rules.analisadorDeMemoriaRam();
         System.out.println(analisadorDeMemoriaRam);

    }
}
