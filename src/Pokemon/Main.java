package Pokemon;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.printf("Bienvenido a la pokedex :)");
        Pokemon Charmander = new Pokemon("Charmander", "Fuego", "", 3);
        Pokemon Bulbasor = new Pokemon("Bulbasor", "Agua", "", 2);
        PokemonLegendario Mewton = new PokemonLegendario("Mewton", "Psiquico", "", 615, "Colonia Allende");
        PokemonLegendario Rayquaza = new PokemonLegendario("Rayquaza", "Dragon", "", 897, "Colonia Mexiquito");

        Set<Capturable> pokemonSet = new HashSet<>();
        pokemonSet.add(Charmander);
        pokemonSet.add(Bulbasor);
        pokemonSet.add(Mewton);
        pokemonSet.add(Rayquaza);

        for(Capturable pokemon : pokemonSet){
            System.out.println(pokemon.obtenerInformacion());
        }

    }
}
