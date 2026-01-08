package pro1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class ListarFicheros {

    public static void main(String[] args) {
        
        //1.- Determinar el comando segun el SO
        List<String> comando = new ArrayList<>();
        //System.out.get -- COSAS -- da informacion MUY UTIL
        String os = System.getProperty("os.name").toLowerCase();

            //WINDOWS
        if (os.contains("win")) {
            comando.add("cmd.exe");
            comando.add("/c");
            comando.add("dir");
        } else {
            //LINUX
            comando.add("ls");
            comando.add("-l");
        }

        //2.- Configurar ProcessBuilder --> Le pasamos la lista de comandos a ejecutar
        ProcessBuilder pb = new ProcessBuilder(comando);

        //Unimos la salida de error a la salida estandar
        //IMPORTANTE pronto la redireccionaremos el error a un fichero
        pb.redirectErrorStream(true);

        try {
            //3.- Iniciar el proceso
            Process proceso = pb.start();

            //4.- Leer la salida del comando linea a linea
            try (BufferedReader br = new BufferedReader(new InputStreamReader(proceso.getInputStream()))) {
                String linea;
                System.out.println("--- LISTADO DE FICHEROS ---");
                while ((linea = br.readLine()) != null) {
                    System.out.println(linea);
                }
            }

            //5.- Esperar a que termine y obtener el codigo de salida
            int codigoSalida = proceso.waitFor();
            System.out.println("Proceso terminado con codigo: " + codigoSalida);
            
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
    }
    
}
