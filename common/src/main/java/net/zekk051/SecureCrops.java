package net.zekk051;

import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.serialization.Codec;
import java.lang.reflect.Constructor;
import java.util.function.ToIntFunction;
import net.minecraft.resources.Identifier;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.level.gamerules.GameRule;
import net.minecraft.world.level.gamerules.GameRuleCategory;
import net.minecraft.world.level.gamerules.GameRuleType;
import net.minecraft.world.level.gamerules.GameRuleTypeVisitor;
import net.minecraft.world.level.gamerules.GameRules;

public final class SecureCrops {
    public static final String MOD_ID = "securecrops";
    public static final String NAMESPACE = "secure_crops";

    public static final Identifier CATEGORY_ID = Identifier.fromNamespaceAndPath(NAMESPACE, "gamerule_category");
    public static final Identifier RULE_FARMLAND_AND_CROPS_ID = Identifier.fromNamespaceAndPath(NAMESPACE, "secure_farmland_and_crops");
    public static final Identifier RULE_FARMLAND_BREAK_CROPS_ID = Identifier.fromNamespaceAndPath(NAMESPACE, "secure_farmland_break_crops");
    public static final Identifier RULE_FARMLAND_IF_EMPTY_ID = Identifier.fromNamespaceAndPath(NAMESPACE, "secure_farmland_if_empty");

    public static volatile GameRuleCategory CATEGORY;
    public static volatile GameRule<Boolean> SECURE_FARMLAND_AND_CROPS;
    public static volatile GameRule<Boolean> SECURE_FARMLAND_BREAK_CROPS;
    public static volatile GameRule<Boolean> SECURE_FARMLAND_IF_EMPTY;

    private SecureCrops() {}

    /**
     * Constructs a boolean GameRule compatible with both MC 26.3 (Brigadier ArgumentType)
     * and MC 26.4+ (SerializableArgument.ContextFree / BooleanArgument.INSTANCE).
     */
    @SuppressWarnings("unchecked")
    public static GameRule<Boolean> createBooleanRule(GameRuleCategory category) {
        try {
            for (Constructor<?> ctor : GameRule.class.getConstructors()) {
                Class<?>[] params = ctor.getParameterTypes();
                if (params.length == 8) {
                    Object arg;
                    if (params[2] == ArgumentType.class) {
                        arg = BoolArgumentType.bool();
                    } else {
                        Class<?> boolArgClass = Class.forName("net.minecraft.commands.arguments.BooleanArgument");
                        arg = boolArgClass.getField("INSTANCE").get(null);
                    }
                    GameRules.VisitorCaller<Boolean> visitor = GameRuleTypeVisitor::visitBoolean;
                    ToIntFunction<Boolean> toInt = b -> b ? 1 : 0;
                    return (GameRule<Boolean>) ctor.newInstance(
                        category,
                        GameRuleType.BOOL,
                        arg,
                        visitor,
                        Codec.BOOL,
                        toInt,
                        Boolean.FALSE,
                        FeatureFlagSet.of()
                    );
                }
            }
            throw new IllegalStateException("No compatible 8-argument GameRule constructor found");
        } catch (ReflectiveOperationException e) {
            throw new RuntimeException("Failed to construct Secure Crops GameRule", e);
        }
    }
}
