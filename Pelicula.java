public class Pelicula {
    private String titulo;
    private String director;
    private int añoDeEstreno;
    private String genero;
    private int duracion;

    public Pelicula(String titulo, String director, int añoDeEstreno, String genero, int duracion){
        this.titulo = titulo;
        this.director = director;
        this.añoDeEstreno = añoDeEstreno;
        this.genero = genero;
        this.duracion = duracion;
    }

    public boolean esClasica(){
        int añoActual = 2025;
        int esClasica = añoActual - añoDeEstreno;
                return esClasica >= 25;
    }

    public String getInformacion(){
        return "Titulo" + titulo + "Director" + director + "Año de Estreno" + añoDeEstreno + "Genero" + genero + "Duracion" + duracion;
    }
    public String toString(){
        return "INFORMACION DEL LIBRO: " + titulo + "Director" + director + "Año de Estreno" + añoDeEstreno + "Genero" + genero + "Duracion" + duracion;
    }

    public String getTitulo(){
        return titulo;
    }
}
