package levezin;

import java.lang.reflect.Field;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.relauncher.ReflectionHelper;

public class HitDelayFix {

    private final Field counter = ReflectionHelper.findField(Minecraft.class, "leftClickCounter", "field_71429_W");

    @SubscribeEvent
    public void onTick(TickEvent.ClientTickEvent event) throws IllegalAccessException {
        if (event.phase == TickEvent.Phase.START) {
            counter.setInt(Minecraft.getMinecraft(), 0);
        }
    }
}
