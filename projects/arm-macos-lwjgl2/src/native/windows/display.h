
 
/**
 * $Id$
 *
 * Windows specific library for display handling.
 *
 * @version $Revision$
 */

#ifndef _DISPLAY_H
#define _DISPLAY_H

#include <jni.h>

extern jobjectArray getAvailableDisplayModes(JNIEnv *env);
extern void switchDisplayMode(JNIEnv * env, jobject mode);
extern void resetDisplayMode(JNIEnv * env);
extern void restoreDisplayMode(void);
extern void setGammaRamp(JNIEnv * env, jobject gammaRampBuffer);
extern jobject getCurrentGammaRamp(JNIEnv *env);
extern jobject getCurrentDisplayMode(JNIEnv * env);
extern jobject getVersion(JNIEnv * env, char *driver);
extern jobject convertToNativeRamp(JNIEnv *env, jobject float_gamma_obj);

#endif
