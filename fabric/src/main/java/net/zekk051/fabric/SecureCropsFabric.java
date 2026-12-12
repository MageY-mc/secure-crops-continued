package net.zekk051.fabric;

import net.fabricmc.api.ModInitializer;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.gamerules.GameRuleCategory;
import net.zekk051.SecureCrops;

public final class SecureCropsFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        GameRuleCategory category = GameRuleCategory.register(SecureCrops.CATEGORY_ID);
        SecureCrops.CATEGORY = category;
        SecureCrops.SECURE_FARMLAND_AND_CROPS = Registry.register(
            BuiltInRegistries.GAME_RULE,
            SecureCrops.RULE_FARMLAND_AND_CROPS_ID,
            SecureCrops.createBooleanRule(category)
        );
        SecureCrops.SECURE_FARMLAND_BREAK_CROPS = Registry.register(
            BuiltInRegistries.GAME_RULE,
            SecureCrops.RULE_FARMLAND_BREAK_CROPS_ID,
            SecureCrops.createBooleanRule(category)
        );
        SecureCrops.SECURE_FARMLAND_IF_EMPTY = Registry.register(
            BuiltInRegistries.GAME_RULE,
            SecureCrops.RULE_FARMLAND_IF_EMPTY_ID,
            SecureCrops.createBooleanRule(category)
        );
    }
}
