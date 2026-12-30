

/**
 *
 * Include file to access public window features
 *
 * @version $Revision: 3116 $
 */

#include "context.h"

bool initPeerInfo(JNIEnv *env, jobject peer_info_handle, Display *display, int screen) {
    /*
	if ((*env)->GetDirectBufferCapacity(env, peer_info_handle) < sizeof(X11PeerInfo)) {
		throwException(env, "Handle too small");
		return false;
	}
	*/
	X11PeerInfo *peer_info = (*env)->GetDirectBufferAddress(env, peer_info_handle);

	peer_info->display = display;
	peer_info->screen = screen;
	return true;
}
