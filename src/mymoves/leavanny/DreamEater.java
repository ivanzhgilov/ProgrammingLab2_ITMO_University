package mymoves.leavanny;

import ru.ifmo.se.pokemon.*;

public class DreamEater extends SpecialMove {
    public DreamEater() {
        super(Type.PSYCHIC, 100, 1.0);
    }

    private boolean flag = false;
    private double halfTakenDamage = 0;

    @Override
    protected void applyOppDamage(Pokemon pokemon, double damage) {
        if (pokemon.getCondition() == Status.SLEEP) {
            halfTakenDamage = Math.round(damage / 2);
            flag = true;
            super.applyOppDamage(pokemon, damage);
        } else {
            flag = false;
            halfTakenDamage = 0;
            super.applyOppDamage(pokemon, 0);
        }
    }


    @Override
    protected void applySelfEffects(Pokemon pokemon) {
        if (flag) {
            int recoverableHealth = (int) Math.round(Math.min(pokemon.getStat(Stat.HP) - pokemon.getHP(), halfTakenDamage));
            pokemon.setMod(Stat.HP, -recoverableHealth);
        }
    }

    @Override
    protected String describe() {
        if (flag) {
            return "проводит атаку Dream Eater";
        } else return "неудачно проводит атаку Dream Eater, противник не спит";
    }
}
