public class operadores_logicos {
    public static void main(String[] args) {

        /*los operadores logixos en java son simbolos que combinan o invierten 
        expresiones boolenas tri=ue o false para toamr decicisones en codifices if o biucles wlite o for o 
        validaciones. en la practica los tres principales son && || ! */

        //and && devuelve true solo si todas las condiciones son verdaderas, el resultado es false
        //not  || devuelce true si al menos una condicion es verdadesa solo da false si todas son falsas
        //not ! invierte el valor booleno (true pasa a false y vice verasa)

    

        //primera variable
        boolean valor1 = true;
        //segunda variable
        boolean valor2 = true;
        //tercera variable
        boolean valor3 = true;
        //cuarat variable
        boolean valor4 = false;

        //operadores logicos: &&
        System.out.println("primer resultado "+ (valor1 && valor2));
        System.out.println("segundo resultado "+ (valor3 && valor4));

        //operadores logicos: ||
        System.out.println("primer resultado "+ (valor1 || valor2));
        System.out.println("segundo resultado "+ (valor3 || valor4));

        //operadores logicos: !
        System.out.println("primer resultado "+ (!valor1));
        System.out.println("segundo resultado "+ (!valor2));
        





         
    }
    
}
