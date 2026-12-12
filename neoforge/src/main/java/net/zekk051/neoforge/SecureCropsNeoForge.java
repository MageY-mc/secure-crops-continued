package net.zekk051.neoforge;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.gamerules.GameRuleCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.RegisterGameRuleCategoryEvent;
import net.neoforged.neoforge.registries.RegisterEvent;
import net.zekk051.SecureCrops;

@Mod(SecureCrops.MOD_ID)
public final class SecureCropsNeoForge {
    public SecureCropsNeoForge(IEventBus modBus) {
        SecureCrops.CATEGORY = new GameRuleCategory(SecureCrops.CATEGORY_ID);
        modBus.addListener(this::onRegisterCategories);
        modBus.addListener(this::onRegisterGameRules);
    }

    private void onRegisterCategories(RegisterGameRuleCategoryEvent event) {
        event.register(SecureCrops.CATEGORY);
    }

    private void onRegisterGameRules(RegisterEvent event) {
        event.register(Registries.GAME_RULE, helper -> {
            SecureCrops.SECURE_FARMLAND_AND_CROPS = SecureCrops.createBooleanRule(SecureCrops.CATEGORY);
            SecureCrops.SECURE_FARMLAND_BREAK_CROPS = SecureCrops.createBooleanRule(SecureCrops.CATEGORY);
            SecureCrops.SECURE_FARMLAND_IF_EMPTY = SecureCrops.createBooleanRule(SecureCrops.CATEGORY);

            helper.register(SecureCrops.RULE_FARMLAND_AND_CROPS_ID, SecureCrops.SECURE_FARMLAND_AND_CROPS);
            helper.register(SecureCrops.RULE_FARMLAND_BREAK_CROPS_ID, SecureCrops.SECURE_FARMLAND_BREAK_CROPS);
            helper.register(SecureCrops.RULE_FARMLAND_IF_EMPTY_ID, SecureCrops.SECURE_FARMLAND_IF_EMPTY);
        });
    }
}
