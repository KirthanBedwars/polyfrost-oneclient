package net.minecraftforge.fml.common;

import com.google.common.eventbus.EventBus;
import net.fabricmc.api.EnvType;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraftforge.fml.relauncher.Side;
import org.apache.logging.log4j.Level;
import org.apache.logging.log4j.Logger;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

import static org.polyfrost.interlace.runtime.InterlacedHelper.unimplemented;

public class FMLCommonHandler {
    private static FMLCommonHandler instance;

    public static FMLCommonHandler instance() {
        if (instance == null) {
            instance = new FMLCommonHandler();
        }

        return instance;
    }

    public EventBus bus() { //TODO: MinecraftForge.EVENT_BUS game events
        unimplemented();
        return null;
    }

    public ModContainer findContainerFor(Object mod) {
        if (mod instanceof String) {
            return Loader.instance().getIndexedModList().get((String) mod);
        } else {
            return Loader.instance().getReversedModObjectList().get(mod);
        }
    }

    public Logger getFMLLogger() {
        return FMLLog.getLogger();
    }

    public Side getSide() {
        if (FabricLoader.getInstance().getEnvironmentType() == EnvType.CLIENT)
            return Side.CLIENT;
        return Side.SERVER;
    }

    public Side getEffectiveSide() {
        Thread thr = Thread.currentThread();
        if (thr.getName().equals("Server thread") || thr.getName().startsWith("Netty Server IO")) {
            return Side.SERVER;
        }
        return Side.CLIENT;
    }

    public void exitJava(int exitCode, boolean hardExit)
    {
        FMLLog.log(Level.INFO, "Java has been asked to exit (code %d) by %s.", exitCode, Thread.currentThread().getStackTrace()[1]);
        if (hardExit)
        {
            FMLLog.log(Level.INFO, "This is an abortive exit and could cause world corruption or other things");
        }
        if (Boolean.parseBoolean(System.getProperty("fml.debugExit", "false")))
        {
            FMLLog.log(Level.INFO, new Throwable(), "Exit trace");
        }
        else
        {
            FMLLog.log(Level.INFO, "If this was an unexpected exit, use -Dfml.debugExit=true as a JVM argument to find out where it was called");
        }
        if (hardExit)
        {
            Runtime.getRuntime().halt(exitCode);
        }
        else
        {
            Runtime.getRuntime().exit(exitCode);
        }
    }

    public static void callFuture(FutureTask<?> task)
    {
        try
        {
            task.run();
            task.get(); // Forces the exception to be thrown if any
        }
        catch (InterruptedException e)
        {
            FMLLog.log(Level.FATAL, e, "Exception caught executing FutureTask: " + e.toString());
        }
        catch (ExecutionException e)
        {
            FMLLog.log(Level.FATAL, e, "Exception caught executing FutureTask: " + e.toString());
        }
    }
}
