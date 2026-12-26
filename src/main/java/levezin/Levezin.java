package levezin;

import net.minecraft.client.Minecraft;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@Mod(modid = "levezin", name = "Levezin", version = "0.1", clientSideOnly = true)
public class Levezin {

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        MinecraftForge.EVENT_BUS.register(this);
    }

    @SubscribeEvent
    public void onHud(RenderGameOverlayEvent.Text event) {
        Minecraft.getMinecraft().fontRendererObj.drawStringWithShadow("Levezin 0.1", 4, 4, 0x7CFC9A);
    }
}
