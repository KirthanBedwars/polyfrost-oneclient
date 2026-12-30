package net.minecraftforge.fml.common.event;

import net.minecraftforge.fml.common.LoaderState;

import static org.polyfrost.interlace.runtime.InterlacedHelper.unimplemented;

public class FMLServerAboutToStartEvent extends FMLStateEvent {
    static { unimplemented(); }

    public FMLServerAboutToStartEvent(Object... data) {
        super(data);
    }

    @Override
    public LoaderState.ModState getModState()
    {
        return LoaderState.ModState.AVAILABLE;
    }
}
