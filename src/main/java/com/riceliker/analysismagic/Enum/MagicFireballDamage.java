package com.riceliker.analysismagic.Enum;

public enum MagicFireballDamage {
    None(0, 6), Damage1(1, 12), Damage2(2, 24), Damage3(2, 48);
    public final int value;
    public final int damage;
    MagicFireballDamage(int value, int damage) {
        this.value = value;
        this.damage = damage;
    }
}
