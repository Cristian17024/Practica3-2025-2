public class Main {
    public static void main(String[] args){
        Pelicula pelicula = new Pelicula();

        Pelicula pelicula1 = new Pelicula("Pacific Rim", "Guillermo del toro", 2002, "CSF",2);
        Pelicula pelicula2 = new Pelicula("Transformers", "Michael Bay", 2009, "CSF",3);
        Pelicula pelicula3 = new Pelicula("Avenger", "Rusos", 2022, "CSF",2);

        pelicula.agregarPelicula(pelicula1);
        pelicula.agregarPelicula(pelicula2);
        pelicula.agregarPelicula(pelicula3);

        System.out.println("Peliculas:");
        biblioteca.mostrarPeliculas();
    }
}
