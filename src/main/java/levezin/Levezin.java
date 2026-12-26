package levezin;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;

@Mod(modid = "levezin", name = "Levezin", version = "0.1", clientSideOnly = true)
public class Levezin {

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        MinecraftForge.EVENT_BUS.register(new HitDelayFix());
        MinecraftForge.EVENT_BUS.register(new AutoSprint());
        MinecraftForge.EVENT_BUS.register(new InfoHud());
        MinecraftForge.EVENT_BUS.register(new Keystrokes());
    }
}