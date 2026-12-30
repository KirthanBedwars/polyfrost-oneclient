
package org.lwjgl.test.openal;

import java.nio.FloatBuffer;

import org.lwjgl.BufferUtils;
import org.lwjgl.openal.AL;
import org.lwjgl.openal.AL10;
import org.lwjgl.openal.ALC10;
import org.lwjgl.opengl.DisplayMode;

/**
 *
 * This is a basic test, which contains the most used stuff
 *
 * @version $Revision$
 * $Id$
 */
public abstract class BasicTest {

  /**
   * Creates an instance of PlayTest
   */
  protected BasicTest() {
    try {
    	AL.create();

    	System.out.println("Default device: " + ALC10.alcGetString(null, ALC10.ALC_DEFAULT_DEVICE_SPECIFIER));

    	if(ALC10.alcIsExtensionPresent(null, "ALC_ENUMERATION_EXT")) {
    		String[] devices = ALC10.alcGetString(null, ALC10.ALC_DEVICE_SPECIFIER).split("\0");
			System.out.println("Available devices: ");
    		for(int i=0; i<devices.length; i++) {
    			System.out.println(i +": " + devices[i]);
    		}
    	}
    } catch (Exception e) {
    	System.out.println("Unable to create OpenAL.\nPlease make sure that OpenAL is available on this system. Exception: " + e);
    	return;
    }
  }

  /**
   * Shutdowns OpenAL
   */
  protected void alExit() {
    if(AL.isCreated()) {
      AL.destroy();
    }
  }

  /**
   * Creates a float buffer to hold specified float array
   * - strictly a utility method
   *
   * @param array to hold
   * @return created FloatBuffer
   */
  protected FloatBuffer createFloatBuffer(float[] data) {
    FloatBuffer temp = BufferUtils.createFloatBuffer(data.length).put(data);
    temp.flip();
    return temp;
  }

  /**
   * Pauses the invoking thread for specified milliseconds
   *
   * @param time Milliseconds to sleep
   */
  protected void pause(long time) {
    try {
      Thread.sleep(time);
    } catch (InterruptedException inte) {
    }
  }

  /**
   * Exits the test NOW, printing errorcode to stdout
   *
   * @param error Error code causing exit
   */
  protected void exit(int error) {
    System.out.println("OpenAL Error: " + AL10.alGetString(error));
    alExit();
    System.exit(-1);
  }

  /**
   * Sets the display mode for fullscreen mode
   */
  protected boolean setDisplayMode() {
    try {
		// get modes
		DisplayMode[] dm = org.lwjgl.util.Display.getAvailableDisplayModes(640, 480, -1, -1, -1, -1, 60, 60);

      org.lwjgl.util.Display.setDisplayMode(dm, new String[] {
          "width=" + 640,
          "height=" + 480,
          "freq=" + 60,
          "bpp=" + org.lwjgl.opengl.Display.getDisplayMode().getBitsPerPixel()
         });
      return true;
    } catch (Exception e) {
      e.printStackTrace();
    }

    return false;
  }
}
