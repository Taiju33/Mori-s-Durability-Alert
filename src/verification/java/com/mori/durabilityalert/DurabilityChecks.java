package com.mori.durabilityalert;

/** GradleのdurabilityChecksタスクで実行する、独立した動作検証です。 */
public final class DurabilityChecks {
    public static void main(String[] args) {
        // しきい値の逆転や境界判定の誤差、修理後の判定更新漏れ、
        // 警告無効化の不備、ゼロ除算、整数のオーバーフローを検出します。
        record Case(String name, int maximum, int damage, int warning, int critical, DurabilityStatus expected) {}
        var cases = new Case[] {
            new Case("healthy", 100, 0, 10, 5, DurabilityStatus.NONE),
            new Case("above warning", 1000, 899, 10, 5, DurabilityStatus.NONE),
            new Case("exact warning", 1000, 900, 10, 5, DurabilityStatus.WARNING),
            new Case("above critical", 1000, 949, 10, 5, DurabilityStatus.WARNING),
            new Case("exact critical", 1000, 950, 10, 5, DurabilityStatus.CRITICAL),
            new Case("last durability", 100, 99, 10, 5, DurabilityStatus.CRITICAL),
            new Case("fully damaged", 100, 100, 10, 5, DurabilityStatus.CRITICAL),
            new Case("small item above warning", 9, 8, 10, 5, DurabilityStatus.NONE),
            new Case("small item at warning", 10, 9, 10, 5, DurabilityStatus.WARNING),
            new Case("small item at critical", 20, 19, 10, 5, DurabilityStatus.CRITICAL),
            new Case("repaired above critical", 1000, 930, 10, 5, DurabilityStatus.WARNING),
            new Case("repaired above warning", 1000, 800, 10, 5, DurabilityStatus.NONE),
            new Case("custom warning", 100, 80, 20, 2, DurabilityStatus.WARNING),
            new Case("custom critical", 100, 98, 20, 2, DurabilityStatus.CRITICAL),
            new Case("no durability", 0, 0, 10, 5, DurabilityStatus.NONE),
            new Case("invalid maximum", -1, 0, 10, 5, DurabilityStatus.NONE),
            new Case("negative damage", 100, -1, 10, 5, DurabilityStatus.NONE),
            new Case("warning disabled", 100, 99, 0, 5, DurabilityStatus.NONE),
            new Case("critical disabled", 100, 99, 10, 0, DurabilityStatus.WARNING),
            new Case("critical capped", 100, 90, 10, 20, DurabilityStatus.CRITICAL),
            new Case("large maximum", Integer.MAX_VALUE, 2_000_000_000, 10, 5, DurabilityStatus.WARNING),
            new Case("large healthy item", Integer.MAX_VALUE, 0, 10, 5, DurabilityStatus.NONE),
            new Case("overdamaged item", 100, Integer.MAX_VALUE, 10, 5, DurabilityStatus.CRITICAL)
        };
        int failed = 0;
        for (var test : cases) {
            var actual = DurabilityStatus.evaluate(test.maximum, test.damage, test.warning, test.critical);
            if (actual != test.expected) {
                failed++;
                System.err.println(test.name + ": expected " + test.expected + ", got " + actual);
            }
        }
        if (failed > 0) {
            throw new AssertionError(failed + " durability checks failed");
        }
        System.out.println("Passed " + cases.length + " durability checks.");
    }
}
