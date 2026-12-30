
package org.lwjgl.test.opengl.awt;

import java.awt.Frame;
import java.awt.Color;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import org.lwjgl.LWJGLException;

/**
 * <p>
 * AWT version of the gears demo
 * <p>
 * @version $Revision$
 * $Id$
 */
public class AWTGears extends Frame {

	/**
	 * C'tor
	 */
	public AWTGears() throws LWJGLException {
		setTitle("Gears");
		setBackground(Color.BLACK);
		AWTGearsCanvas canvas = new AWTGearsCanvas();
		canvas.setSize(300, 300);
		add(canvas);
		addWindowListener(new WindowAdapter() {
			public void windowClosing(WindowEvent e) {
				dispose();
				System.exit(0);
			}
		});
		setResizable(true);
		pack();
		setVisible(true);
	}

	public static void main(String[] args) throws LWJGLException {
		new AWTGears();
	}
}
