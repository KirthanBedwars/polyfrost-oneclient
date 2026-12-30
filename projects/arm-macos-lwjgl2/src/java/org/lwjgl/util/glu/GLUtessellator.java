

package org.lwjgl.util.glu;

public interface GLUtessellator {

	void gluDeleteTess();

	void gluTessProperty(int which, double value);

	/* Returns tessellator property */
	void gluGetTessProperty(int which, double[] value,
			int value_offset); /* gluGetTessProperty() */

	void gluTessNormal(double x, double y, double z);

	void gluTessCallback(int which,
			GLUtessellatorCallback aCallback);

	void gluTessVertex(double[] coords, int coords_offset,
			Object vertexData);

	void gluTessBeginPolygon(Object data);

	void gluTessBeginContour();

	void gluTessEndContour();

	void gluTessEndPolygon();

	/*******************************************************/

	/* Obsolete calls -- for backward compatibility */

	void gluBeginPolygon();

	/*ARGSUSED*/
	void gluNextContour(int type);

	void gluEndPolygon();

}