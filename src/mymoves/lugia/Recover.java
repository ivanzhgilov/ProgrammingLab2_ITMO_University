package mymoves.lugia;

import ru.ifmo.se.pokemon.*;

public class Recover extends StatusMove {
    public Recover() {
        super(Type.NORMAL, 0, 1.0);
    }

    @Override
    protected boolean checkAccuracy(Pokemon att, Pokemon def) {
        return true;
    }

    @Override
    protected void applySelfEffects(Pokemon pokemon) {
        int recoverableHealth = (int) Math.round(Math.min(pokemon.getStat(Stat.HP) - pokemon.getHP(), pokemon.getStat(Stat.HP) / 2));
        pokemon.setMod(Stat.HP, -recoverableHealth);

    }

    @Override
    protected String describe() {
        return "восстанавливает здоровье, использовав Recover";
    }
}
