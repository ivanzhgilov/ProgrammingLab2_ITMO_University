package mypokemons;

import mymoves.leavanny.*;

public class Leavanny extends Swadloon {
    public Leavanny(String name, int level) {
        super(name, level);
        setStats(75, 103, 80, 70, 80, 92);
        addMove(new DreamEater());
    }
}
