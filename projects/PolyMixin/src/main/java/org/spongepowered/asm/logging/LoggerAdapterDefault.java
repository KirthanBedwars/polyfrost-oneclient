
package org.spongepowered.asm.logging;

/**
 * Default logger adapter which sinks log messages but doesn't emit them
 * anywhere, used only in cases where no logging framework is available and no
 * logging is desired.
 */
public class LoggerAdapterDefault extends LoggerAdapterAbstract {

    public LoggerAdapterDefault(String name) {
        super(name);
    }
    
    @Override
    public String getType() {
        return "Default Logger (No Logging)";
    }

    @Override
    public void catching(Level level, Throwable t) {
    }

    @Override
    public void log(Level level, String message, Object... params) {
    }

    @Override
    public void log(Level level, String message, Throwable t) {
    }

    @Override
    public <T extends Throwable> T throwing(T t) {
        return null;
    }

}
