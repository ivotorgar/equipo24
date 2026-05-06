// IVO TORREGROSA Y VICTOR MARTINEZ 
// EQUIPO 24

import java.util.Scanner;

public class Proyecto2 {

    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        System.out.println("Cuantos mensajes quieres introducir?");
        int numero = scanner.nextInt();
        scanner.nextLine();
        
        String[] lista = new String[numero];
        
        for (int i = 0; i < numero; i++){
            System.out.println("Mensaje " + (i + 1) + " : " );
            lista[i] = scanner.nextLine();
            }
        
        System.out.println("Introduce la clave de cifrado: ");
        String clave = scanner.nextLine();
        
        System.out.println("Salida del programa: ");
       
        System.out.println("Mensajes Originales: ");
        
        for(String m : lista){
            System.out.println(m);
        }
        
        System.out.println("Mensajes cifrados: ");
        
        for (String m : lista){
            String cifrado = "";
            for (int i = 0; i < m.length(); i++){
                char letra = m.charAt(i);
                if (Character.isLetter(letra)){
                    char base = Character.isLowerCase(letra) ? 'a' : 'A';
                        letra = (char)(base + (letra - base + clave));
                }
                cifrado += letra;
            }
            
            System.out.println(cifrado);
           
        }
        
        String secreto = "Hqfxqwur surjudpdgruhv Pdfld-Vhyhur 2026";
        int claveDescifrada = 2;
        String descifrado = "";
        
        for (int i = 0; i<secreto.length(); i++){
            char letra = secreto.charAt(i);
            if (Character.isLetter(letra)){
                char base = Character.isLowerCase(letra) ? 'a' : 'A';
                 letra = (char)(base + (letra + base - claveDescifrada + 26) % 26);             
            }
            descifrado += letra;
    }
        System.out.println("Mensaje cifrado: " + secreto);
        System.out.println("Mensaje cifrado: " + descifrado);
        
    }
    
 
}
