package mypokemons;

import ru.ifmo.se.pokemon.*;
import mymoves.lugia.*;

public class Lugia extends Pokemon {
    public Lugia(String name, int level) {
        super(name, level);
        setType(Type.PSYCHIC, Type.FLYING);
        setStats(106, 90, 130, 90, 154, 110);
        setMove(new Recover(), new Thunderbolt(), new Thunder(), new Blizzard());
    }
}
