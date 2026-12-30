
package org.lwjgl.test.openal;

import java.nio.IntBuffer;

import org.lwjgl.BufferUtils;
import org.lwjgl.openal.AL;
import org.lwjgl.openal.ALC10;

/**
 *
 * This is a test for the ALC part of OpenAL
 *
 * @version $Revision$
 * $Id$
 */
public class ALCTest extends BasicTest {

	/**
	 * Creates an instance of ALCTest
	 */
	public ALCTest() {
		super();
	}

	/**
	 * Runs the actual test, using supplied arguments
	 */
	protected void execute(String[] args) {
		//error stuff
		int lastError = ALC10.ALC_NO_ERROR;

		//create attribute list for context creation
		IntBuffer buffer = BufferUtils.createIntBuffer(7);

		if ((lastError = ALC10.alcGetError(AL.getDevice())) != ALC10.ALC_NO_ERROR) {
			System.out.println("ALC Error: " + ALC10.alcGetString(AL.getDevice(), lastError));
			System.exit(-1);
		}

		//query        
		System.out.println(
			"DEFAULT_DEVICE_SPECIFIER: "
				+ ALC10.alcGetString(AL.getDevice(), ALC10.ALC_DEFAULT_DEVICE_SPECIFIER));
		System.out.println(
			"DEVICE_SPECIFIER: " + ALC10.alcGetString(AL.getDevice(), ALC10.ALC_DEVICE_SPECIFIER));
		System.out.println("EXTENSIONS: " + ALC10.alcGetString(AL.getDevice(), ALC10.ALC_EXTENSIONS));

		//mo query
		buffer.rewind();
    buffer.position(0);
    	ALC10.alcGetInteger(AL.getDevice(), ALC10.ALC_MAJOR_VERSION, buffer);
    	ALC10.alcGetInteger(AL.getDevice(), ALC10.ALC_MINOR_VERSION, (IntBuffer) buffer.position(1));

		System.out.println("ALC_MAJOR_VERSION: " + buffer.get(0));
		System.out.println("ALC_MINOR_VERSION: " + buffer.get(1));

		//no check for ALC_ALL_ATTRIBUTES / ALC_ATTRIBUTES_SIZE since it 
		//is buggy on win32 - my dev platform

		//get an enumerstion value
		System.out.println(
			"Value of ALC_MAJOR_VERSION: "
				+ ALC10.alcGetEnumValue(AL.getDevice(), "ALC_MAJOR_VERSION"));

		alExit();
	}

	/**
	 * main entry point
	 *
	 * @param args String array containing arguments
	 */
	public static void main(String[] args) {
		ALCTest alcTest = new ALCTest();
		alcTest.execute(args);
		System.exit(0);
	}
}