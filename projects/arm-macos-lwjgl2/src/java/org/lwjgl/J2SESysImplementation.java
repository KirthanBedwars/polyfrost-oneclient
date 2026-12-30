
package org.lwjgl;

import javax.swing.JOptionPane;
import javax.swing.UIManager;

/**
 * A SysImplementation which delegates as much as it can to J2SE.
 * <p>
 * @version $Revision$
 * $Id$
 */
abstract class J2SESysImplementation extends DefaultSysImplementation {

	public long getTime() {
		return System.currentTimeMillis();
	}

	public void alert(String title, String message) {
		try {
			UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
		} catch(Exception e) {
			LWJGLUtil.log("Caught exception while setting LAF: " + e);
		}
		JOptionPane.showMessageDialog(null, message, title, JOptionPane.WARNING_MESSAGE);
	}

	public String getClipboard() {
		try {
			java.awt.datatransfer.Clipboard clipboard = java.awt.Toolkit.getDefaultToolkit().getSystemClipboard();
			java.awt.datatransfer.Transferable transferable = clipboard.getContents(null);
			if (transferable.isDataFlavorSupported(java.awt.datatransfer.DataFlavor.stringFlavor)) {
				return (String)transferable.getTransferData(java.awt.datatransfer.DataFlavor.stringFlavor);
			}
		} catch (Exception e) {
			LWJGLUtil.log("Exception while getting clipboard: " + e);
		}
		return null;
	}


}
