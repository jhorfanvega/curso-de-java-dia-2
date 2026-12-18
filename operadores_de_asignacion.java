public class operadores_de_asignacion {
    public static void main(String[] args) {
        /*Los operadores de asignacion en java son simbolos que guardan o
        actualizan el  valor de una variable,empezando por lo simple(=) y 
        usando atajos compuestos*/

        //asignacion simples

        int a = 5;
        int b = 8;
        a = b;
        
        System.out.println("a= "+ a);


        //segundo ejemplo
/* 
        int c = 67, d = 66, e = 88, f = 33, g = 44; 

        c = c + 4;
        d = d - 7;
        e = e * 8;
        f = f / 9;
        g = g % 9;

        System.out.println("c= "+ c);
        System.out.println("d= "+ d);
        System.out.println("e= "+ e);
        System.out.println("f= "+ f);
        System.out.println("g= "+ g);*/

        //operaciones de asignacion compuestas

        
        int c = 67, d = 66, e = 88, f = 33, g = 44; 

        c += 4;
        d -= 7;
        e *= 8;
        f /= 9;
        g %= 9;

        System.out.println("c= "+ c);
        System.out.println("d= "+ d);
        System.out.println("e= "+ e);
        System.out.println("f= "+ f);
        System.out.println("g= "+ g);


    }

}
