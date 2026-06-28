package cn.ksmcbrigade.frapi;

import net.neoforged.fml.common.Mod;
import org.sinytra.fabric.rendering.generated.FabricRenderingV1;
import org.sinytra.fabric.rendering_fluids.FabricRenderingFabricV1;

@Mod("vkn_ffapi")
public class ModMain {
    public ModMain(){
        new FabricRenderingV1().onInitializeClient();
        new FabricRenderingFabricV1().onInitializeClient();
    }
}
