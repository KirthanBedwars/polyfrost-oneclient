
package org.lwjgl.test.applet;

import org.lwjgl.LWJGLException;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.AWTGLCanvas;

import static org.lwjgl.opengl.GL11.*;

public class OpenGL extends AWTGLCanvas implements Test {

	float	angle;
	float x;
	float y;

	public OpenGL() throws LWJGLException {
	}

	public void initGL() {
		glMatrixMode(GL_PROJECTION_MATRIX);
		glLoadIdentity();
		glOrtho(0, 640, 0, 480, 1, -1);
		x = 320;
		y = 240;
		glMatrixMode(GL_MODELVIEW_MATRIX);
		setVSyncEnabled(true);
	}

	public void paintGL() {
		glClear(GL_COLOR_BUFFER_BIT);

		glPushMatrix();
		glTranslatef(x, y, 0.0f);
		glRotatef(angle, 0, 0, 1.0f);
		glBegin(GL_QUADS);
		glVertex2i(-50, -50);
		glVertex2i(50, -50);
		glVertex2i(50, 50);
		glVertex2i(-50, 50);
		glEnd();
		glPopMatrix();

		angle += 1;

		if (Mouse.isCreated()) {
			Mouse.poll();
			while (Mouse.next()) {
				x += Mouse.getEventDX();
				y += Mouse.getEventDY();
			}
		}
		if (Keyboard.isCreated()) {
			Keyboard.poll();
		}
		while (Keyboard.isCreated() && Keyboard.next()) {
			if (Keyboard.getEventKey() != Keyboard.KEY_NONE) {
				String key_name = Keyboard.getKeyName(Keyboard.getEventKey());
				if (Keyboard.getEventKeyState()) {
					switch (Keyboard.getEventKey()) {
						case Keyboard.KEY_G:
							Mouse.setGrabbed(!Mouse.isGrabbed());
							break;
						default:
							break;
					}
					System.out.println("Pressed: " + key_name);
				} else
					System.out.println("Released: " + key_name);
			}
			if (Keyboard.getEventCharacter() != Keyboard.CHAR_NONE)
				System.out.println("Typed: " + Keyboard.getEventCharacter());
		}
		if (Keyboard.isCreated()) {
			if (Keyboard.isKeyDown(Keyboard.KEY_UP))
				y += 5;
			else if (Keyboard.isKeyDown(Keyboard.KEY_DOWN))
				y -= 5;
			if (Keyboard.isKeyDown(Keyboard.KEY_LEFT))
				x -= 5;
			else if (Keyboard.isKeyDown(Keyboard.KEY_RIGHT))
				x += 5;
		}
		try {
			swapBuffers();
			if (isVisible()) {
				Thread.yield(); // Helps input responsiveness on linux
				repaint();
			}
		} catch (Exception e) {/*OK*/
		}
	}

	public void start() {
	}

	public void stop() {
	}
}
