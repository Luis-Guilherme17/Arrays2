package com.mycompany.array2;

public class Array2 {

    public static void main(String[] args) {
    String [] nomes = {"Professor", "Gilmar"};
    System.out.printf("Os dois valores são %s, %s\n" , nomes[0], nomes[1] );
    
    //0. Este modo faz a contagem de caracteres    
    System.out.printf("O nome %s tem %s letras\n", nomes[0], nomes[0].length() );
    
    //1. Este método transforma tudo em maiúsculo    
    System.out.printf("O nome %s em maiusculo é: %s.\n", nomes[0], nomes[0].toUpperCase() );
    
    //2. Este método transforma tudo em minusculo  
    System.out.printf("O nome %s em minusculo é: %s.\n", nomes[0], nomes[0].toLowerCase() );
    
    //3. Este método traz a letra em uma posição especifica 
    System.out.printf("A segunda letra de %s é: %s.\n", nomes[0], nomes[0].charAt(1) );
    
    //4. Este método traz uma parte da String
    System.out.printf("As 3 primeras letras de %s são: %s.\n", nomes[0], nomes[0].substring(0,3) );
    
    //5. Este método também traz a String a partir do indice selecionado 
    System.out.printf("As 3 ultimas letras de %s são: %s.\n", nomes[0], nomes[0].substring(6) );
    
    //6. Este método faz comparações
    System.out.printf("O nome %s é igual a 'Prof'? %s.\n", nomes[0], nomes[0].equals("Prof") );
    
    //7. Este método faz comparações sem levar em conta Case
    System.out.printf("O nome %s é igual a 'Prof'? %s.\n", nomes[0], nomes[0].equalsIgnoreCase("Prof") );
    
    //8. Este método verifica se contem alguma parte do texto
    System.out.printf("O nome %s contém 'Pro'? %s.\n", nomes[0], nomes[0].contains("Pro") );
    
    //9. Este método verifica se começa com determinada silaba
    System.out.printf("O nome %s começa com 'Pro'? %s.\n", nomes[0], nomes[0].startsWith("Pro") );
    
    //10. Este método verifica se termina com determinada silaba
    System.out.printf("O nome %s termina com 'So'? %s.\n", nomes[0], nomes[0].endsWith("Pro") );
    
    //11. Este método faz a substitução de uma parte ou toda da String 
    System.out.printf("Troque %s por 'instrutor'. Agora eu sou %s.\n", nomes[0], nomes[0].replace("Professor", "Instrutor") );
    }
}
