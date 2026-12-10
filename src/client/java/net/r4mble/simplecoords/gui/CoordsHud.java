package net.r4mble.simplecoords.gui;

import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Identifier;
import net.r4mble.simplecoords.SimpleCoords;
import net.r4mble.simplecoords.SimpleCoordsClient;
import org.joml.Matrix3x2fStack;

public class CoordsHud {
    private static final Identifier HUD_LAYER_ID = Identifier.of(SimpleCoords.MOD_ID, "coords_hud");

    public static void register() {
        HudElementRegistry.addLast(HUD_LAYER_ID, (context, tickCounter) -> render(context));
    }

    private static void render(DrawContext drawContext) {
        MinecraftClient client = MinecraftClient.getInstance();
        PlayerEntity player = client.player;

        if (player == null) return;
        if (client.options.hudHidden) return;
        if (SimpleCoordsClient.config.HudScale() <= 0f) return;

        int posX = 2;
        int posY = 2;
        int padding = 2;

        int textHeight = client.textRenderer.fontHeight;
        int textWidth = 0;

        String coords = "";
        String facing = "";
        String biome = "";
        String fps = "";

        Matrix3x2fStack matrices = drawContext.getMatrices();
        matrices.pushMatrix();
        matrices.scale(SimpleCoordsClient.config.HudScale(), SimpleCoordsClient.config.HudScale());

        int drawCount = 0;

        if (SimpleCoordsClient.config.showCoords()) {
            double x = player.getX();
            double y = player.getY();
            double z = player.getZ();

            if (SimpleCoordsClient.config.showFractionalCoords()) {
                if (SimpleCoordsClient.config.showFullInfo()) {
                    coords = String.format("X: %.2f Y: %.2f Z: %.2f", x, y, z).replace(',', '.');
                } else {
                    coords = String.format("%.2f %.2f %.2f", x, y, z).replace(',', '.');
                }
            } else {
                long intX = Math.round(x);
                long intY = Math.round(y);
                long intZ = Math.round(z);
                if (SimpleCoordsClient.config.showFullInfo()) {
                    coords = String.format("X: %d Y: %d Z: %d", intX, intY, intZ);
                } else {
                    coords = String.format("%d %d %d", intX, intY, intZ);
                }
            }
            textWidth = Math.max(textWidth, client.textRenderer.getWidth(coords));
            drawCount++;
        }

        if (SimpleCoordsClient.config.showFacing()) {
            facing = player.getHorizontalFacing().toString();
            facing = facing.substring(0, 1).toUpperCase() + facing.substring(1);
            if (SimpleCoordsClient.config.showFullInfo()) {
                facing = "Facing: " + facing;
            }
            textWidth = Math.max(textWidth, client.textRenderer.getWidth(facing));
            drawCount++;
        }

        if (SimpleCoordsClient.config.showBiome()) {
            biome = player.getEntityWorld().getBiome(player.getBlockPos()).getIdAsString();
            if (SimpleCoordsClient.config.showFullInfo()) {
                biome = "Biome: " + biome;
            }
            textWidth = Math.max(textWidth, client.textRenderer.getWidth(biome));
            drawCount++;
        }

        if (SimpleCoordsClient.config.showFPS()) {
            fps = client.getCurrentFps() + " fps";
            textWidth = Math.max(textWidth, client.textRenderer.getWidth(fps));
            drawCount++;
        }

        if (drawCount > 0) {
            drawContext.fill(
                    posX - padding,
                    posY - padding,
                    posX + textWidth + padding,
                    posY + drawCount * textHeight + padding,
                    SimpleCoordsClient.config.backgroundColor()
            );

            int line = 0;
            if (SimpleCoordsClient.config.showCoords()) {
                drawContext.drawTextWithShadow(client.textRenderer, coords, posX, posY + line * textHeight, SimpleCoordsClient.config.textColor());
                line++;
            }
            if (SimpleCoordsClient.config.showFacing()) {
                drawContext.drawTextWithShadow(client.textRenderer, facing, posX, posY + line * textHeight, SimpleCoordsClient.config.textColor());
                line++;
            }
            if (SimpleCoordsClient.config.showBiome()) {
                drawContext.drawTextWithShadow(client.textRenderer, biome, posX, posY + line * textHeight, SimpleCoordsClient.config.textColor());
                line++;
            }
            if (SimpleCoordsClient.config.showFPS()) {
                drawContext.drawTextWithShadow(client.textRenderer, fps, posX, posY + line * textHeight, SimpleCoordsClient.config.textColor());
                line++;
            }
        }

        matrices.popMatrix();
    }
}