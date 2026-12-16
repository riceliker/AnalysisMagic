package com.riceliker.analysismagic.Item.Fireball;

import com.riceliker.analysismagic.Item.ItemRegister;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.RegistryObject;

import java.util.HashMap;
import java.util.Map;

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
    public static final HashMap<Integer, FireballScriptItem> script_map = new HashMap<>(Map.of(
        0, (FireballScriptItem)ItemRegister.item_empty_script.get(),

        1, (FireballScriptItem)ItemRegister.item_snipe_script1.get(),
        2, (FireballScriptItem)ItemRegister.item_snipe_script2.get(),
        3, (FireballScriptItem)ItemRegister.item_snipe_script3.get(),

        11, (FireballScriptItem)ItemRegister.item_boob_script1.get(),
        12, (FireballScriptItem)ItemRegister.item_boob_script2.get(),
        13, (FireballScriptItem)ItemRegister.item_boob_script3.get(),

        21, (FireballScriptItem)ItemRegister.item_lightning_script.get()
    ));
}
