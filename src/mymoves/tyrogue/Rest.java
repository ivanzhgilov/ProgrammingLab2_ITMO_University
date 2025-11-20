package mymoves.tyrogue;


import ru.ifmo.se.pokemon.*;

public class Rest extends StatusMove {
    public Rest() {
        super(Type.NORMAL, 0, 1.0);
    }
    @Override
    protected void applySelfEffects(Pokemon pokemon) {
        Effect effect = new Effect().condition(Status.SLEEP).turns(2);
        pokemon.addEffect(effect);
        pokemon.setMod(Stat.HP, (int) -(pokemon.getStat(Stat.HP) - pokemon.getHP()));
    }

    @Override
    protected boolean checkAccuracy(Pokemon att, Pokemon def) {
        return true;
    }

    @Override
    protected String describe() {
        return "восстанавливает силы, использовав Rest";
    }
}
