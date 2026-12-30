
package org.lwjgl.test.applet;

import java.awt.Canvas;

import org.lwjgl.LWJGLException;
import org.lwjgl.input.Controllers;

public class ControllersTest extends Canvas implements Test {
	public void start() {
		try {
			Controllers.create();
		} catch (LWJGLException e) {
			e.printStackTrace();
			return;
		}
		System.out.println("Controllers.getControllerCount() = " + Controllers.getControllerCount());
	}
	
	public void stop() {
	}
}
