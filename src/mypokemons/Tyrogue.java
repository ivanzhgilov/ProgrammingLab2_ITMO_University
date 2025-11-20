package mypokemons;

import ru.ifmo.se.pokemon.Pokemon;
import ru.ifmo.se.pokemon.Stat;
import ru.ifmo.se.pokemon.Type;
import mymoves.tyrogue.*;

public class Tyrogue extends Pokemon {
    public Tyrogue (String name, int level) {
        super(name, level);
        setType(Type.FIGHTING);
        setStats(35, 35, 35, 35, 35, 35);
        setMove(new Confide(), new Rest(), new Facade());
    }

}
