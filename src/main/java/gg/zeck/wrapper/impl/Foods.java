package gg.zeck.wrapper.impl;

import gg.zeck.wrapper.Wrapper;

public class Foods
extends Wrapper {
    public Foods(Object handle) {
        super(handle);
    }

    public static FoodProperties apple() {
        return wrap(Foods.zeckInstance.getMappings().foods.apple());
    }

    public static FoodProperties bakedPotato() {
        return wrap(Foods.zeckInstance.getMappings().foods.bakedPotato());
    }

    public static FoodProperties beef() {
        return wrap(Foods.zeckInstance.getMappings().foods.beef());
    }

    public static FoodProperties beetroot() {
        return wrap(Foods.zeckInstance.getMappings().foods.beetroot());
    }

    public static FoodProperties beetrootSoup() {
        return wrap(Foods.zeckInstance.getMappings().foods.beetrootSoup());
    }

    public static FoodProperties bread() {
        return wrap(Foods.zeckInstance.getMappings().foods.bread());
    }

    public static FoodProperties carrot() {
        return wrap(Foods.zeckInstance.getMappings().foods.carrot());
    }

    public static FoodProperties chicken() {
        return wrap(Foods.zeckInstance.getMappings().foods.chicken());
    }

    public static FoodProperties chorusFruit() {
        return wrap(Foods.zeckInstance.getMappings().foods.chorusFruit());
    }

    public static FoodProperties cod() {
        return wrap(Foods.zeckInstance.getMappings().foods.cod());
    }

    public static FoodProperties cookedBeef() {
        return wrap(Foods.zeckInstance.getMappings().foods.cookedBeef());
    }

    public static FoodProperties cookedChicken() {
        return wrap(Foods.zeckInstance.getMappings().foods.cookedChicken());
    }

    public static FoodProperties cookedCod() {
        return wrap(Foods.zeckInstance.getMappings().foods.cookedCod());
    }

    public static FoodProperties cookedMutton() {
        return wrap(Foods.zeckInstance.getMappings().foods.cookedMutton());
    }

    public static FoodProperties cookedPorkchop() {
        return wrap(Foods.zeckInstance.getMappings().foods.cookedPorkchop());
    }

    public static FoodProperties cookedRabbit() {
        return wrap(Foods.zeckInstance.getMappings().foods.cookedRabbit());
    }

    public static FoodProperties cookedSalmon() {
        return wrap(Foods.zeckInstance.getMappings().foods.cookedSalmon());
    }

    public static FoodProperties cookie() {
        return wrap(Foods.zeckInstance.getMappings().foods.cookie());
    }

    public static FoodProperties driedKelp() {
        return wrap(Foods.zeckInstance.getMappings().foods.driedKelp());
    }

    public static FoodProperties enchantedGoldenApple() {
        return wrap(Foods.zeckInstance.getMappings().foods.enchantedGoldenApple());
    }

    public static FoodProperties goldenApple() {
        return wrap(Foods.zeckInstance.getMappings().foods.goldenApple());
    }

    public static FoodProperties goldenCarrot() {
        return wrap(Foods.zeckInstance.getMappings().foods.goldenCarrot());
    }

    public static FoodProperties honeyBottle() {
        return wrap(Foods.zeckInstance.getMappings().foods.honeyBottle());
    }

    public static FoodProperties melonSlice() {
        return wrap(Foods.zeckInstance.getMappings().foods.melonSlice());
    }

    public static FoodProperties mushroomStew() {
        return wrap(Foods.zeckInstance.getMappings().foods.mushroomStew());
    }

    public static FoodProperties mutton() {
        return wrap(Foods.zeckInstance.getMappings().foods.mutton());
    }

    public static FoodProperties poisonousPotato() {
        return wrap(Foods.zeckInstance.getMappings().foods.poisonousPotato());
    }

    public static FoodProperties porkchop() {
        return wrap(Foods.zeckInstance.getMappings().foods.porkchop());
    }

    public static FoodProperties potato() {
        return wrap(Foods.zeckInstance.getMappings().foods.potato());
    }

    public static FoodProperties pufferfish() {
        return wrap(Foods.zeckInstance.getMappings().foods.pufferfish());
    }

    public static FoodProperties pumpkinPie() {
        return wrap(Foods.zeckInstance.getMappings().foods.pumpkinPie());
    }

    public static FoodProperties rabbit() {
        return wrap(Foods.zeckInstance.getMappings().foods.rabbit());
    }

    public static FoodProperties rabbitStew() {
        return wrap(Foods.zeckInstance.getMappings().foods.rabbitStew());
    }

    public static FoodProperties rottenFlesh() {
        return wrap(Foods.zeckInstance.getMappings().foods.rottenFlesh());
    }

    public static FoodProperties salmon() {
        return wrap(Foods.zeckInstance.getMappings().foods.salmon());
    }

    public static FoodProperties spiderEye() {
        return wrap(Foods.zeckInstance.getMappings().foods.spiderEye());
    }

    public static FoodProperties suspiciousStew() {
        return wrap(Foods.zeckInstance.getMappings().foods.suspiciousStew());
    }

    public static FoodProperties sweetBerries() {
        return wrap(Foods.zeckInstance.getMappings().foods.sweetBerries());
    }

    public static FoodProperties glowBerries() {
        return wrap(Foods.zeckInstance.getMappings().foods.glowBerries());
    }

    public static FoodProperties tropicalFish() {
        return wrap(Foods.zeckInstance.getMappings().foods.tropicalFish());
    }

    private static FoodProperties wrap(Object handle) {
        return new FoodProperties(handle);
    }
}
