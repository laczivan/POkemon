package Pokemon;

public class PokemonLegendario extends Pokemon {

    private String ubicacionEspecial;

    public PokemonLegendario(String name, String tipoPrincipal, String tipoSecundario, int numeroPokedex) {
        super(name, tipoPrincipal, tipoSecundario, numeroPokedex);
        this.ubicacionEspecial = tipoPrincipal;
    }

    @Override
    public String obtenerInformacion() {
        return obtenerInformacion();
    }
}
