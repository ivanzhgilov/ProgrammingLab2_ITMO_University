import ru.ifmo.se.pokemon.*;
import mypokemons.*;

public class Fight {
    public static void main(String[] args) {
        Battle fight = new Battle();
        fight.addAlly(new Hitmonchan("Hitmo", 5));
        fight.addAlly(new Sewaddle("Sewad", 5));
        fight.addAlly(new Leavanny("Leavi", 5));
        fight.addFoe(new Tyrogue("Tyro", 5));
        fight.addFoe(new Swadloon("Swadloo", 5));
        fight.addFoe(new Lugia("Lugi", 5));

        fight.go();
    }
}
