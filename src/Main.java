public class Main {
    static void main(String[] args) {
        // Instanciación de los 3 objetos de tipo Mascota
        Mascota Mascota1 = new Mascota("Toto","Perro",11);
        Mascota Mascota2 = new Mascota("Arturo","Gato",4);
        Mascota Mascota3 = new Mascota("Pepe","Hamster", 2);
        // Impresion de resultados mediante Concatenacion
        System.out.println(Mascota1.nombre + " es un " + Mascota1.especie + " y tiene " + Mascota1.edad + " años");
        System.out.println(Mascota2.nombre + " es un " + Mascota2.especie + " y tiene " + Mascota2.edad + " años");
        // Impresion de resultado mediante la clase String.format()
        String resultado3 = String.format("La tercer mascota llamada %s es un %s y tiene %d años",Mascota3.nombre,Mascota3.especie,Mascota3.edad);
        System.out.println(resultado3);
    }
}