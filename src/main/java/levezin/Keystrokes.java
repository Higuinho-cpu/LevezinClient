package levezin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.client.settings.KeyBinding;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class Keystrokes {

    @SubscribeEvent
    public void onHud(RenderGameOverlayEvent.Text event) {
        GameSettings keys = Minecraft.getMinecraft().gameSettings;
        draw("W", keys.keyBindForward, 22, 40, 16);
        draw("A", keys.keyBindLeft, 4, 58, 16);
        draw("S", keys.keyBindBack, 22, 58, 16);
        draw("D", keys.keyBindRight, 40, 58, 16);
        draw("---", keys.keyBindJump, 4, 76, 52);
    }

    private void draw(String text, KeyBinding key, int x, int y, int width) {
        Gui.drawRect(x, y, x + width, y + 16, key.isKeyDown() ? 0xCC7CFC9A : 0x80000000);
        Minecraft.getMinecraft().fontRendererObj.drawString(text, x + 5, y + 4, 0xFFFFFF);
    }
}
