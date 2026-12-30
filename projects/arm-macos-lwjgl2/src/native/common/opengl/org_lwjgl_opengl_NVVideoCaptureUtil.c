

/**
 * JNI implementation of the NVVideoCaptureUtil class (GLX & WGL only).
 *
 */

#include <jni.h>
#include "common_tools.h"
#include "extgl.h"
#include "org_lwjgl_opengl_NVVideoCaptureUtil.h"

JNIEXPORT jboolean JNICALL Java_org_lwjgl_opengl_NVVideoCaptureUtil_nglBindVideoCaptureDeviceNV(JNIEnv *env, jclass clazz, jobject peer_info, jint video_slot, jlong device) {
	#ifdef __APPLE__
		return false;
	#else
		return extgl_BindVideoCaptureDeviceNV(env, peer_info, video_slot, device);
	#endif
}

JNIEXPORT jint JNICALL Java_org_lwjgl_opengl_NVVideoCaptureUtil_nglEnumerateVideoCaptureDevicesNV(JNIEnv *env, jclass clazz, jobject peer_info, jobject devices, jint devices_position) {
	#ifdef __APPLE__
		return 0;
	#else
		return extgl_EnumerateVideoCaptureDevicesNV(env, peer_info, devices, devices_position);
	#endif
}

JNIEXPORT jboolean JNICALL Java_org_lwjgl_opengl_NVVideoCaptureUtil_nglLockVideoCaptureDeviceNV(JNIEnv *env, jclass clazz, jobject peer_info, jlong device) {
	#ifdef __APPLE__
		return false;
	#else
		return extgl_LockVideoCaptureDeviceNV(env, peer_info, device);
	#endif
}

JNIEXPORT jboolean JNICALL Java_org_lwjgl_opengl_NVVideoCaptureUtil_nglQueryVideoCaptureDeviceNV(JNIEnv *env, jclass clazz, jobject peer_info, jlong device, jint attribute, jobject value, jint value_position) {
	#ifdef __APPLE__
		return false;
	#else
		return extgl_QueryVideoCaptureDeviceNV(env, peer_info, device, attribute, value, value_position);
	#endif
}

JNIEXPORT jboolean JNICALL Java_org_lwjgl_opengl_NVVideoCaptureUtil_nglReleaseVideoCaptureDeviceNV(JNIEnv *env, jclass clazz, jobject peer_info, jlong device) {
	#ifdef __APPLE__
		return false;
	#else
		return extgl_ReleaseVideoCaptureDeviceNV(env, peer_info, device);
	#endif
}