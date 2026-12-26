package levezin;

import java.util.ArrayDeque;
import net.minecraft.client.Minecraft;
import net.minecraftforge.client.event.MouseEvent;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class InfoHud {

    private final ArrayDeque<Long> clicks = new ArrayDeque<Long>();

    @SubscribeEvent
    public void onMouse(MouseEvent event) {
        if (event.button == 0 && event.buttonstate) {
            clicks.add(System.currentTimeMillis());
        }
    }

    @SubscribeEvent
    public void onHud(RenderGameOverlayEvent.Text event) {
        long limit = System.currentTimeMillis() - 1000;
        while (!clicks.isEmpty() && clicks.peek() < limit) {
            clicks.poll();
        }
        Minecraft mc = Minecraft.getMinecraft();
        mc.fontRendererObj.drawStringWithShadow("Levezin", 4, 4, 0x7CFC9A);
        mc.fontRendererObj.drawStringWithShadow("FPS " + Minecraft.getDebugFPS(), 4, 16, 0xFFFFFF);
        mc.fontRendererObj.drawStringWithShadow("CPS " + clicks.size(), 4, 26, 0xFFFFFF);
    }
}
