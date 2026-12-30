package dev.spiritstudios.snapper.util;

import ca.weblite.objc.Client;
import ca.weblite.objc.Proxy;
import dev.spiritstudios.snapper.Snapper;

import java.nio.file.Path;

public class MacActions implements PlatformHelper {

    /* Screenshot copy logic (ScreenshotActions, ScreenshotActionsMac) heavily inspired by
    ScreenshotViewer by LGatodu47. (https://github.com/LGatodu47/ScreenshotViewer).
    Including their license here because it seems like the right thing to do.
    <3 - WorldWidePixel */

    

    // Code in ScreenshotActionsMac taken from ScreenshotToClipboard: https://github.com/comp500/ScreenshotToClipboard
    

    @Override
    public void copyScreenshot(Path screenshot) {
        Client client = Client.getInstance();
        Proxy url = client.sendProxy("NSURL", "fileURLWithPath:", screenshot.toAbsolutePath().toString());

        Proxy image = client.sendProxy("NSImage", "alloc");
        image.send("initWithContentsOfURL:", url);

        Proxy array = client.sendProxy("NSArray", "array");
        array = array.sendProxy("arrayByAddingObject:", image);

        Proxy pasteboard = client.sendProxy("NSPasteboard", "generalPasteboard");
        pasteboard.send("clearContents");
        boolean wasSuccessful = pasteboard.sendBoolean("writeObjects:", array);
        if (!wasSuccessful) {
            Snapper.LOGGER.error("Failed to write image to pasteboard.");
        }
    }
}
