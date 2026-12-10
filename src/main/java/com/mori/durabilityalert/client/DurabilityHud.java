package com.mori.durabilityalert.client;

import com.mori.durabilityalert.ClientConfig;
import com.mori.durabilityalert.DurabilityStatus;
import com.mori.durabilityalert.MorisDurabilityAlert;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.AddGuiOverlayLayersEvent;
import net.minecraftforge.client.gui.overlay.ForgeLayeredDraw;
import net.minecraftforge.eventbus.api.listener.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.ArrayList;
import java.util.List;

@Mod.EventBusSubscriber(modid = MorisDurabilityAlert.MOD_ID, value = Dist.CLIENT)
public final class DurabilityHud {
    private static final EquipmentSlot[] SLOTS = {
            EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS,
            EquipmentSlot.FEET, EquipmentSlot.MAINHAND, EquipmentSlot.OFFHAND
    };
    private static final int YELLOW = 0xFFFFD54F;
    private static final int RED = 0xFFFF6161;
    private static final int PADDING = 6;
    private static final int HEADER_HEIGHT = 15;
    private static final int ROW_HEIGHT = 25;

    private DurabilityHud() {}

    @SubscribeEvent
    public static void addLayer(AddGuiOverlayLayersEvent event) {
        event.getLayeredDraw().add(ForgeLayeredDraw.PRE_SLEEP_STACK,
                Identifier.fromNamespaceAndPath(MorisDurabilityAlert.MOD_ID, "durability_warning"),
                DurabilityHud::render);
    }

    private static void render(GuiGraphics graphics, DeltaTracker deltaTracker) {
        var minecraft = Minecraft.getInstance();
        var player = minecraft.player;
        if (!ClientConfig.ENABLED.get() || minecraft.level == null || player == null
                || !player.isAlive() || player.isSpectator() || minecraft.options.hideGui) {
            return;
        }

        List<Warning> warnings = new ArrayList<>(SLOTS.length);
        for (var slot : SLOTS) {
            var stack = player.getItemBySlot(slot);
            if (stack.isEmpty() || !stack.isDamageableItem()) {
                continue;
            }
            var status = DurabilityStatus.evaluate(stack.getMaxDamage(), stack.getDamageValue(),
                    ClientConfig.WARNING_PERCENT.get(), ClientConfig.CRITICAL_PERCENT.get());
            if (status != DurabilityStatus.NONE) {
                warnings.add(new Warning(slot, stack, status));
            }
        }
        if (warnings.isEmpty()) {
            return;
        }

        var font = minecraft.font;
        int width = Math.min(300, graphics.guiWidth() - 8);
        int height = PADDING * 2 + HEADER_HEIGHT + warnings.size() * ROW_HEIGHT;
        int x = Math.min(ClientConfig.HORIZONTAL_OFFSET.get(), Math.max(0, graphics.guiWidth() - width));
        int y = Math.min(ClientConfig.VERTICAL_OFFSET.get(), Math.max(0, graphics.guiHeight() - height));
        boolean critical = warnings.stream().anyMatch(warning -> warning.status == DurabilityStatus.CRITICAL);
        int accent = critical ? RED : YELLOW;

        graphics.fill(x, y, x + width, y + height, 0xC0181B22);
        graphics.fill(x, y, x + 2, y + height, accent);
        String title = Component.translatable("hud.moris_durability_alert.title").getString();
        graphics.drawString(font, font.plainSubstrByWidth(title, width - PADDING * 2),
                x + PADDING, y + PADDING, accent);

        int rowY = y + PADDING + HEADER_HEIGHT;
        for (var warning : warnings) {
            int color = warning.status == DurabilityStatus.CRITICAL ? RED : YELLOW;
            graphics.renderItem(warning.stack, x + PADDING, rowY + 2);
            String slotName = Component.translatable("slot.moris_durability_alert." + warning.slot.getName()).getString();
            String label = slotName + ": " + warning.stack.getHoverName().getString();
            int textX = x + PADDING + 21;
            int textWidth = width - PADDING * 2 - 21;
            graphics.drawString(font, font.plainSubstrByWidth(label, textWidth), textX, rowY, color);
            int remaining = Math.max(0, warning.stack.getMaxDamage() - warning.stack.getDamageValue());
            String key = warning.status == DurabilityStatus.CRITICAL
                    ? "hud.moris_durability_alert.critical" : "hud.moris_durability_alert.remaining";
            String durability = Component.translatable(key, remaining, warning.stack.getMaxDamage()).getString();
            graphics.drawString(font, font.plainSubstrByWidth(durability, textWidth), textX, rowY + 11, color);
            rowY += ROW_HEIGHT;
        }
    }

    private record Warning(EquipmentSlot slot, ItemStack stack, DurabilityStatus status) {}
}
