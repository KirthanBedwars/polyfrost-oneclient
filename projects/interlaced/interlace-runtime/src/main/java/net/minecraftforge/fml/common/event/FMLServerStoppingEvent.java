package net.minecraftforge.fml.common.event;

import net.minecraftforge.fml.common.LoaderState;

import static org.polyfrost.interlace.runtime.InterlacedHelper.unimplemented;

public class FMLServerStoppingEvent extends FMLStateEvent {
    static { unimplemented(); }

    public FMLServerStoppingEvent(Object... data)
    {
        super(data);
    }
    
    @Override
    public LoaderState.ModState getModState()
    {
        return LoaderState.ModState.AVAILABLE;
    }
}
