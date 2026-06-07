package org.example;
import oshi.SystemInfo;
import oshi.hardware.CentralProcessor;
import oshi.hardware.GlobalMemory;
import oshi.hardware.HardwareAbstractionLayer;
import oshi.hardware.ComputerSystem;
import oshi.software.os.OperatingSystem;

public class HardwareService {

    public static SystemInfo systemInfo = new SystemInfo(); //importa objeto do pacote OSHI

    public static String pegarSistemaOperacional(){
        return systemInfo.getOperatingSystem().toString();
    };

    public static String pegarNomeDoProcessador(){
        return  systemInfo.getHardware().getProcessor().getProcessorIdentifier().getName();
    }; //pega o nome do processador

    public static int pegarNucleoFisicoProcessador(){
        return systemInfo.getHardware().getProcessor().getPhysicalProcessorCount();

    }

    public static double pegarMemoriaRam(){
        // Acessa o componente de memória do hardware
        GlobalMemory memory = systemInfo.getHardware().getMemory();

        // Pega o valor total bruto em Bytes
        long totalBytes = memory.getTotal();

        // Retorna o valor convertido para Gigabytes
        return totalBytes / (1024.0 * 1024.0 * 1024.0);

            };











}
