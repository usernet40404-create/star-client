
package com.starclient;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class StarScreen extends Screen {

    public StarScreen() {
        super(Text.literal("Star Client"));
    }

    @Override
    protected void init() {
        int center = this.width / 2;
        int top = this.height / 2 - 65;

        addDrawableChild(ButtonWidget.builder(
            Text.literal("Hit Macro: " +
                (StarClient.enabled ? "ON" : "OFF")),
            button -> {
                StarClient.enabled = !StarClient.enabled;
                button.setMessage(Text.literal("Hit Macro: " +
                    (StarClient.enabled ? "ON" : "OFF")));
            }
        ).dimensions(center - 100, top, 200, 25).build());

        addDrawableChild(ButtonWidget.builder(
            Text.literal("CPS: -"),
            button -> {
                StarClient.cps = Math.max(1, StarClient.cps - 1);
            }
        ).dimensions(center - 100, top + 35, 60, 25).build());

        addDrawableChild(ButtonWidget.builder(
            Text.literal("CPS: +"),
            button -> {
                StarClient.cps = Math.min(20, StarClient.cps + 1);
            }
        ).dimensions(center + 40, top + 35, 60, 25).build());

        addDrawableChild(ButtonWidget.builder(
            Text.literal("Done"),
            button -> close()
        ).dimensions(center - 100, top + 75, 200, 25).build());
    }

    @Override
    public void render(DrawContext context,
                       int mouseX, int mouseY, float delta) {
        context.fill(0, 0, this.width, this.height, 0xCC101020);

        int center = this.width / 2;

        context.drawCenteredTextWithShadow(
            this.textRenderer,
            Text.literal("✦ STAR CLIENT ✦"),
            center,
            this.height / 2 - 100,
            0xAA77FF
        );

        context.drawCenteredTextWithShadow(
            this.textRenderer,
            Text.literal("Current CPS: " + StarClient.cps),
            center,
            this.height / 2 + 3,
            0xFFFFFF
        );

        super.render(context, mouseX, mouseY, delta);
    }
}
