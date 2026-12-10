package com.mori.durabilityalert;

import net.minecraftforge.common.ForgeConfigSpec;

public final class ClientConfig {
    public static final ForgeConfigSpec SPEC;
    public static final ForgeConfigSpec.BooleanValue ENABLED;
    public static final ForgeConfigSpec.IntValue WARNING_PERCENT;
    public static final ForgeConfigSpec.IntValue CRITICAL_PERCENT;
    public static final ForgeConfigSpec.IntValue HORIZONTAL_OFFSET;
    public static final ForgeConfigSpec.IntValue VERTICAL_OFFSET;

    static {
        var builder = new ForgeConfigSpec.Builder();
        ENABLED = builder.comment("装備中の防具と両手に持っているアイテムの耐久値警告を表示します。")
                .define("enabled", true);
        WARNING_PERCENT = builder.comment("残り耐久値がこの割合（％）以下になると警告します。0ですべての警告を無効にします。")
                .defineInRange("warningPercent", 10, 0, 100);
        CRITICAL_PERCENT = builder.comment("赤色の警告を出す残り耐久値の割合（％）です。0で赤色の警告を無効にします。上限はwarningPercentです。")
                .defineInRange("criticalPercent", 5, 0, 100);
        HORIZONTAL_OFFSET = builder.comment("画面左端からHUDまでの距離（GUIピクセル）です。画面内に収まるよう補正します。")
                .defineInRange("horizontalOffset", 8, 0, 10000);
        VERTICAL_OFFSET = builder.comment("画面上端からHUDまでの距離（GUIピクセル）です。画面内に収まるよう補正します。")
                .defineInRange("verticalOffset", 8, 0, 10000);
        SPEC = builder.build();
    }

    private ClientConfig() {}
}
