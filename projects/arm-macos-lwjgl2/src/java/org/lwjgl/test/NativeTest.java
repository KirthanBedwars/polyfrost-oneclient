
package org.lwjgl.test;

import org.lwjgl.Sys;
import java.awt.Toolkit;

/**
 * <br>
 * Simple test that just checks that the native library loads
 *
 * @version $Revision: 2983 $
 */
public class NativeTest {
  
  public void invokeSys() {
    Sys.getVersion();
  }
  
  /**
   * Entry point for test
   * 
   * @param args ignored
   */
  public static void main(String[] args) {
    // try to "load" awt - work around for headless issue on linux
    Toolkit.getDefaultToolkit();
	  new NativeTest().invokeSys();
	  System.out.println("OK");
  }
}
