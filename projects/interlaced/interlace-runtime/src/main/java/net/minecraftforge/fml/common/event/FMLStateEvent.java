

package net.minecraftforge.fml.common.event;

import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.LoaderState.ModState;
import net.minecraftforge.fml.relauncher.Side;

/**
 * The parent of all mod-state changing events
 */
public abstract class FMLStateEvent extends FMLEvent
{
    public FMLStateEvent(Object... data)
    {

    }

    /**
     * The current state of the mod
     * @return The current state of the mod
     */
    public abstract ModState getModState();

    /**
     * The side we're loading on. {@link Side#CLIENT} means we're loading in the client, {@link Side#SERVER} means
     * we're loading in the dedicated server.
     * @return Return which side we're loading on.
     */
    public Side getSide() {
        return FMLCommonHandler.instance().getSide();
    }
}
