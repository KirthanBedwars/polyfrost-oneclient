package net.minecraftforge.fml.common.event;

import net.minecraftforge.fml.common.LoaderState.ModState;

import static org.polyfrost.interlace.runtime.InterlacedHelper.unimplemented;

public class FMLServerStartedEvent extends FMLStateEvent
{
    static { unimplemented(); }

    public FMLServerStartedEvent(Object... data)
    {
        super(data);
    }
    
    @Override
    public ModState getModState()
    {
        return ModState.AVAILABLE;
    }

}
