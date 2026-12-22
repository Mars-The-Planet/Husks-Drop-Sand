package com.mars.huskssand;

import com.mojang.serialization.MapCodec;
import net.minecraftforge.common.loot.IGlobalLootModifier;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

import java.util.function.Supplier;

import static com.mars.huskssand.Constants.MOD_ID;

@Mod(Constants.MOD_ID)
public class HusksSand {
    public static final DeferredRegister<MapCodec<? extends IGlobalLootModifier>> GLOBAL_LOOT_MODIFIER_SERIALIZERS =
            DeferredRegister.create(ForgeRegistries.Keys.GLOBAL_LOOT_MODIFIER_SERIALIZERS, MOD_ID);

    public static final Supplier<MapCodec<HuskLootModifier>> MY_LOOT_MODIFIER =
            GLOBAL_LOOT_MODIFIER_SERIALIZERS.register("husklootmodifier", () -> HuskLootModifier.CODEC);

    public HusksSand(FMLJavaModLoadingContext context) {
        CommonClass.init();

        var modEventBus = context.getModBusGroup();
        GLOBAL_LOOT_MODIFIER_SERIALIZERS.register(modEventBus);
    }
}
