package mymoves.lugia;

import ru.ifmo.se.pokemon.*;

public class Thunder extends SpecialMove {
    public Thunder() {
        super(Type.ELECTRIC, 110, 0.7);
    }

    @Override
    protected void applyOppEffects(Pokemon pokemon){
        if(Math.random() <= 0.3)
            Effect.paralyze(pokemon);
    }

    @Override
    protected String describe() {
        return "проводит атаку Thunder";
    }
}

