package com.riceliker.analysismagic.Enum;

public enum MagicFireBallType {
    None(0, 3),
    Lance1(1, 3f), Lance2(2, 2f), Lance3(3, 1f),
    Blast1(4, 2f), Blast2(5, 1.5f), Blast3(6, 1.0f), Blast4(7, 0.5f),
    Lightning(8, 2f);
    public final int value;
    public final float speed;
    MagicFireBallType(int value, float speed) {
        this.value = value;
        this.speed = speed;
    }
}
