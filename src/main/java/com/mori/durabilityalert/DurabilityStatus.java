package com.mori.durabilityalert;

/** ゲームクライアントに依存せず、耐久値から警告レベルを判定します。 */
public enum DurabilityStatus {
    NONE, WARNING, CRITICAL;

    public static DurabilityStatus evaluate(int maximum, int damage, int warningPercent, int criticalPercent) {
        if (maximum <= 0 || warningPercent <= 0) {
            return NONE;
        }
        long remaining = Math.max(0L, (long) maximum - Math.max(0, damage));
        // long型の整数で交差乗算し、10％・5％の境界での丸め誤差とオーバーフローを防ぎます。
        int effectiveCritical = Math.min(criticalPercent, warningPercent);
        if (effectiveCritical > 0 && remaining * 100 <= (long) maximum * effectiveCritical) {
            return CRITICAL;
        }
        if (remaining * 100 <= (long) maximum * warningPercent) {
            return WARNING;
        }
        return NONE;
    }
}
