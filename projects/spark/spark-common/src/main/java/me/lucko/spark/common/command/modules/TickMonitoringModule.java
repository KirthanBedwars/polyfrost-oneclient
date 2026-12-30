

package me.lucko.spark.common.command.modules;

import me.lucko.spark.common.SparkPlatform;
import me.lucko.spark.common.command.Command;
import me.lucko.spark.common.command.CommandModule;
import me.lucko.spark.common.command.CommandResponseHandler;
import me.lucko.spark.common.command.tabcomplete.TabCompleter;
import me.lucko.spark.common.monitor.tick.ReportPredicate;
import me.lucko.spark.common.monitor.tick.TickMonitor;
import me.lucko.spark.common.tick.TickHook;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;

import java.util.function.Consumer;

import static net.kyori.adventure.text.Component.text;

public class TickMonitoringModule implements CommandModule {

    /** The tick hook instance currently running, if any */
    private TickMonitor activeTickMonitor = null;

    @Override
    public void close() {
        if (this.activeTickMonitor != null) {
            this.activeTickMonitor.close();
            this.activeTickMonitor = null;
        }
    }

    @Override
    public void registerCommands(Consumer<Command> consumer) {
        consumer.accept(Command.builder()
                .aliases("tickmonitor", "tickmonitoring")
                .argumentUsage("threshold", "percentage increase")
                .argumentUsage("threshold-tick", "tick duration")
                .argumentUsage("without-gc", null)
                .executor((platform, sender, resp, arguments) -> {
                    TickHook tickHook = platform.getTickHook();
                    if (tickHook == null) {
                        resp.replyPrefixed(text("Not supported!", NamedTextColor.RED));
                        return;
                    }

                    if (this.activeTickMonitor == null) {
                        ReportPredicate reportPredicate;

                        int threshold;
                        if ((threshold = arguments.intFlag("threshold")) != -1) {
                            reportPredicate = new ReportPredicate.PercentageChangeGt(threshold);
                        } else if ((threshold = arguments.intFlag("threshold-tick")) != -1) {
                            reportPredicate = new ReportPredicate.DurationGt(threshold);
                        } else {
                            reportPredicate = new ReportPredicate.PercentageChangeGt(100);
                        }

                        this.activeTickMonitor = new ReportingTickMonitor(platform, resp, tickHook, reportPredicate, !arguments.boolFlag("without-gc"));
                        this.activeTickMonitor.start();
                    } else {
                        close();
                        resp.broadcastPrefixed(text("Tick monitor disabled."));
                    }
                })
                .tabCompleter((platform, sender, arguments) -> TabCompleter.completeForOpts(arguments, "--threshold", "--threshold-tick", "--without-gc"))
                .build()
        );
    }

    private static class ReportingTickMonitor extends TickMonitor {
        private final CommandResponseHandler resp;

        ReportingTickMonitor(SparkPlatform platform, CommandResponseHandler resp, TickHook tickHook, ReportPredicate reportPredicate, boolean monitorGc) {
            super(platform, tickHook, reportPredicate, monitorGc);
            this.resp = resp;
        }

        @Override
        protected void sendMessage(Component message) {
            this.resp.broadcastPrefixed(message);
        }
    }
}
