package net.r4mble.simplecoords.gui;

import com.mojang.authlib.minecraft.client.MinecraftClient;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;
import net.r4mble.simplecoords.SimpleCoordsClient;
import org.joml.Matrix3x2fStack;

@Environment(EnvType.CLIENT)
public class CoordsHud {
    int posX = 2;
    int posY = 2;
    int padding = 2;
    int offset = 5;

    public void register() {
        HudElementRegistry.addLast(
                Identifier.fromNamespaceAndPath("simplecoords", "coords_hud"),
                this::render
        );
    }

    private void render(GuiGraphicsExtractor graphics, DeltaTracker deltaTracker) {
        Minecraft client = Minecraft.getInstance();
        Player player = client.player;
        if (player != null) {
            int textHeight = client.gui.getFont().lineHeight;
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
                Matrix3x2fStack matrices = graphics.pose();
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
                    fps = client.getFps() + " fps";
                    textWidth = Math.max(textWidth, client.gui.getFont().width(fps));
                    fpsNumber = drawCount;
                    drawCount++;

                }
                if (drawCount > 0) {
                    graphics.fill(0, 0, textWidth + padding + offset, posY + drawCount * textHeight + padding, SimpleCoordsClient.config.backgroundColor());
                    graphics.text(client.font, coords, posX, posY, SimpleCoordsClient.config.textColor(), true);
                    graphics.text(client.font, facing, posX, posY + facingNumber * textHeight + 1, SimpleCoordsClient.config.textColor(), true);
                    graphics.text(client.font, biome, posX, posY + biomeNumber * textHeight + 1, SimpleCoordsClient.config.textColor(), true);
                    graphics.text(client.font, fps, posX, posY + fpsNumber * textHeight + 1, SimpleCoordsClient.config.textColor(), true);
                }
                matrices.popMatrix();
            }
        }
    }
}