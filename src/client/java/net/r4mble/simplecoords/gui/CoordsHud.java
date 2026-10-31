package net.r4mble.simplecoords.gui;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.entity.player.PlayerEntity;
import net.r4mble.simplecoords.SimpleCoordsClient;
import org.joml.Matrix3x2fStack;

@Environment(EnvType.CLIENT)
public class CoordsHud implements HudRenderCallback {
    int posX = 2;
    int posY = 2;
    int padding = 2;
    int offset = 5;

    @Override
    public void onHudRender(DrawContext drawContext, RenderTickCounter tickCounter) {
        MinecraftClient client = MinecraftClient.getInstance();
        PlayerEntity player = client.player;
        if (player != null) {
            int textHeight = client.textRenderer.fontHeight;
            int textWidth = 0;
            int drawCount = 0;
            String coords = "";
            String facing = "";
            String fps = "";
            String biome = "";
            int facingNumber = 0;
            int biomeNumber = 0;
            int fpsNumber = 0;
            if (SimpleCoordsClient.config.HudScale() > 0f) {
                Matrix3x2fStack matrices = drawContext.getMatrices();
                matrices.pushMatrix();
                matrices.scale(SimpleCoordsClient.config.HudScale(), SimpleCoordsClient.config.HudScale());
                if (SimpleCoordsClient.config.showCoords()) {
                    double x = player.getX();
                    double y = player.getY();
                    double z = player.getZ();
<<<<<<< HEAD
                    if(SimpleCoordsClient.config.showFractionalCoords()) {
                        if(SimpleCoordsClient.config.showFullInfo()) {
                            coords = String.format("X: %.2f Y: %.2f Z: %.2f", x, y, z).replace(',', '.');
                        } else {
                            coords = String.format("%.2f %.2f %.2f", x, y, z).replace(',', '.');
                        }
                    } else {
                        long IntX = Math.round(x);
                        long IntY = Math.round(y);
                        long IntZ = Math.round(z);
                        if(SimpleCoordsClient.config.showFullInfo()) {
                            coords = String.format("X: %d Y: %d Z: %d", IntX, IntY, IntZ).replace(',', '.');
                        } else {
                            coords = String.format("%d %d %d", IntX, IntY, IntZ).replace(',', '.');
                        }
                    }
                    textWidth = Math.max(textWidth, client.textRenderer.getWidth(coords));
                    drawCount++;

                }
                if (SimpleCoordsClient.config.showFacing()) {
                    facing = player.getHorizontalFacing().toString();
                    facing = facing.substring(0, 1).toUpperCase() + facing.substring(1);
                    if(SimpleCoordsClient.config.showFullInfo()) {
                        facing = "Facing: " + facing;
                    }
                    textWidth = Math.max(textWidth, client.textRenderer.getWidth(facing));
                    facingNumber = drawCount;
                    drawCount++;

                }
                if (SimpleCoordsClient.config.showBiome()) {
                    biome = player.getWorld().getBiome(player.getBlockPos()).getIdAsString();
                    if(SimpleCoordsClient.config.showFullInfo()) {
                        biome = "Biome: " + biome;
                    }
                    textWidth = Math.max(textWidth, client.textRenderer.getWidth(biome));
                    biomeNumber = drawCount;
                    drawCount++;
                }
                if (SimpleCoordsClient.config.showFPS()) {
                    fps = client.getCurrentFps() + " fps";
                    textWidth = Math.max(textWidth, client.textRenderer.getWidth(fps));
                    fpsNumber = drawCount;
                    drawCount++;

                }
                if (drawCount > 0) {
                    drawContext.fill(0, 0, textWidth + padding + offset, posY + drawCount * textHeight + padding, SimpleCoordsClient.config.backgroundColor());
                    drawContext.drawTextWithShadow(client.textRenderer, coords, posX, posY, SimpleCoordsClient.config.textColor());
                    drawContext.drawTextWithShadow(client.textRenderer, facing, posX, posY + facingNumber * textHeight + 1, SimpleCoordsClient.config.textColor());
                    drawContext.drawTextWithShadow(client.textRenderer, biome, posX, posY + biomeNumber * textHeight + 1, SimpleCoordsClient.config.textColor());
                    drawContext.drawTextWithShadow(client.textRenderer, fps, posX, posY + fpsNumber * textHeight + 1, SimpleCoordsClient.config.textColor());
                }
                matrices.popMatrix();
            }
        }
    }
}