

/**
 * $Id$
 *
 * Include file to access public window features
 *
 * @version $Revision$
 */
#ifndef _LWJGL_WINDOW_H_INCLUDED_
	#define _LWJGL_WINDOW_H_INCLUDED_

	#define WIN32_LEAN_AND_MEAN
	#ifndef _WIN32_WINDOWS
		#define _WIN32_WINDOWS 0x0500
	#endif
	#ifndef WINVER
		#define WINVER 0x0500
	#endif
	#ifndef _WIN32_WINNT
		#define _WIN32_WINNT 0x0400
	#endif

	#define _UNICODE
	#include <tchar.h>

	#define UNICODE
	#include <windows.h>
	#include <jni.h>
	#include "common_tools.h"

	#ifdef _PRIVATE_WINDOW_H_
		#define WINDOW_H_API
	#else
		#define WINDOW_H_API extern
	#endif /* _PRIVATE_WINDOW_H_ */

#endif /* _LWJGL_WINDOW_H_INCLUDED_ */
