package mymoves.hitmonchan;

import ru.ifmo.se.pokemon.*;

public class CometPunch extends PhysicalMove {
    public CometPunch() {
        super(Type.NORMAL, 18, 0.85);
    }

    private double calcPower() {
        double attackPower = 18;
        double value = Math.random();
        if (value < 0.375) attackPower *= 2;
        else if (value < 0.75) attackPower *= 3;
        else if (value < 0.875) attackPower *= 4;
        else attackPower *= 5;

        return attackPower;
    }

    @Override
    protected double calcBaseDamage(Pokemon def, Pokemon att) {
        this.power = calcPower();
        return super.calcBaseDamage(def, att);
    }

    @Override
    protected String describe() {
        return "проводит атаку Comet Punch";
    }
}
