package com.riceliker.analysismagic.Item.Fireball;

public class FireballRegister {
    public static class SnipeFireballScript1 extends SnipeFireballScript{
        @Override
        public int getDamage() {
            return 8;
        }

        @Override
        public float getSpeed() {
            return 4;
        }

        @Override
        public float powerCost() {
            return 1f;
        }
    }
    public static class SnipeFireballScript2 extends SnipeFireballScript{
        @Override
        public int getDamage() {
            return 16;
        }

        @Override
        public float getSpeed() {
            return 4;
        }

        @Override
        public float powerCost() {
            return 2f;
        }
    }
    public static class SnipeFireballScript3 extends SnipeFireballScript{
        @Override
        public int getDamage() {
            return 32;
        }

        @Override
        public float getSpeed() {
            return 4;
        }

        @Override
        public float powerCost() {
            return 4f;
        }
    }
    public static class BoobFireballScript1 extends BoobFireballScript{
        @Override
        public int getBoobLevel() {
            return 2;
        }

        @Override
        public float getSpeed() {
            return 2;
        }

        @Override
        public float powerCost() {
            return 32;
        }
    }

    public static class BoobFireballScript2 extends BoobFireballScript{
        @Override
        public int getBoobLevel() {
            return 3;
        }

        @Override
        public float getSpeed() {
            return 1;
        }

        @Override
        public float powerCost() {
            return 48;
        }
    }

    public static class BoobFireballScript3 extends BoobFireballScript{
        @Override
        public int getBoobLevel() {
            return 4;
        }

        @Override
        public float getSpeed() {
            return 0.5f;
        }

        @Override
        public float powerCost() {
            return 64;
        }
    }
}
