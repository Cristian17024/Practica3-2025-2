import java.util.ArrayList;

public class Catalogo {

    private ArrayList<Pelicula> peliculas;

    public Catalogo() {
        peliculas = new ArrayList<>();
    }

        public void agregarPelicula(Pelicula pelicula){
                peliculas.add(pelicula) ;


        }

        public String getPeliculas() {
            for (Pelicula pelicula : peliculas) {
                System.out.println(pelicula.getInformacion());
            }
        }

        public void buscarPeliculaPorTitulo(String titulo){
            for(Libro libro : libros){
                    if(libro.getTitulo().equalsIgnoreCase(titulo)){
                        System.out.println(libro.getInformacion);
                        break;
                    }
            }
        }

        public String toString(){
            StringBuilder sb = new StringBuilder();
            for(Libro libro : liros){
                sb.append(libro.toString()).append("\n");
            }
            return sb.toString();
        }

}




