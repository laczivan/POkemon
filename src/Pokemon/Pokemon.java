package Pokemon;

public class Pokemon implements Capturable {

    private String name;
    private String tipoPrincipal;
    private String tipoSecundario;
    private int numeroPokedex;

    public Pokemon(String name, String tipoPrincipal, String tipoSecundario, int numeroPokedex) {
        this.name = name;
        this.tipoPrincipal = tipoPrincipal;
        this.tipoSecundario = tipoSecundario;
        this.numeroPokedex = numeroPokedex;

    }
    public String getName() {
        return name;
    }
    public String getTipoPrincipal() {
        return tipoPrincipal;

    }
    public String getTipoSecudario() {
        return tipoSecundario;
    }
    public int getnumeroPokedex(){
        return numeroPokedex;
    }

    @Override
    public String obtenerInformacion() {
        return "Pokemon{" + "name=" + name + ", tipoPrincipal=" + tipoPrincipal;

    }

}
