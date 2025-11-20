package mymoves.tyrogue;

import ru.ifmo.se.pokemon.*;

public class Facade extends PhysicalMove {
    public Facade() {
        super(Type.NORMAL, 70, 1.0);
    }


    @Override
    protected double calcBaseDamage(Pokemon attacker, Pokemon defender) {
        Status current_condition = attacker.getCondition();
        if (current_condition == Status.BURN | current_condition == Status.POISON | current_condition == Status.PARALYZE) {
            this.power = 140;
        }
        else this.power = 70;
        return super.calcBaseDamage(attacker, defender);
    }

    @Override
    protected void applySelfEffects(Pokemon pokemon) {

    }

    @Override
    protected String describe() {
        return "проводит атаку Facade";
    }

}
