package pl.asie.foamfix.repack.com.unascribed.ears.common.legacy;

import java.lang.reflect.Method;

import org.lwjgl.opengl.GL11;

import pl.asie.foamfix.coremod.util.ModCompatibility;

/**
 * Routes legacy immediate-mode GL calls through Angelica's GLStateManager when present.
 */
public final class AngelicaGlsmBridge {
	private static Boolean useGlsm;
	private static Method glPushMatrix;
	private static Method glPopMatrix;
	private static Method glTranslatef;
	private static Method glScalef;
	private static Method glRotatef;
	private static Method glEnable;
	private static Method glDisable;
	private static Method glBlendFunc;
	private static Method glBindTexture;
	private static Method glPointSize;
	private static Method glBegin;
	private static Method glEnd;
	private static Method glColor4f;
	private static Method glVertex3f;

	private AngelicaGlsmBridge() {
	}

	private static void ensureInit() {
		if (useGlsm != null) {
			return;
		}

		if (!ModCompatibility.isAngelicaPresent()) {
			useGlsm = false;
			return;
		}

		try {
			Class<?> glsm = Class.forName("com.gtnewhorizons.angelica.glsm.GLStateManager");
			glPushMatrix = glsm.getMethod("glPushMatrix");
			glPopMatrix = glsm.getMethod("glPopMatrix");
			glTranslatef = glsm.getMethod("glTranslatef", float.class, float.class, float.class);
			glScalef = glsm.getMethod("glScalef", float.class, float.class, float.class);
			glRotatef = glsm.getMethod("glRotatef", float.class, float.class, float.class, float.class);
			glEnable = glsm.getMethod("glEnable", int.class);
			glDisable = glsm.getMethod("glDisable", int.class);
			glBlendFunc = glsm.getMethod("glBlendFunc", int.class, int.class);
			glBindTexture = glsm.getMethod("glBindTexture", int.class, int.class);
			glPointSize = glsm.getMethod("glPointSize", float.class);
			glBegin = glsm.getMethod("glBegin", int.class);
			glEnd = glsm.getMethod("glEnd");
			glColor4f = glsm.getMethod("glColor4f", float.class, float.class, float.class, float.class);
			glVertex3f = glsm.getMethod("glVertex3f", float.class, float.class, float.class);
			useGlsm = true;
		} catch (Throwable t) {
			useGlsm = false;
		}
	}

	private static void invoke(Method method, Object... args) {
		try {
			method.invoke(null, args);
		} catch (Throwable t) {
			if (t instanceof RuntimeException) {
				throw (RuntimeException) t;
			}
			throw new RuntimeException(t);
		}
	}

	public static void pushMatrix() {
		ensureInit();
		if (useGlsm) {
			invoke(glPushMatrix);
		} else {
			GL11.glPushMatrix();
		}
	}

	public static void popMatrix() {
		ensureInit();
		if (useGlsm) {
			invoke(glPopMatrix);
		} else {
			GL11.glPopMatrix();
		}
	}

	public static void translatef(float x, float y, float z) {
		ensureInit();
		if (useGlsm) {
			invoke(glTranslatef, x, y, z);
		} else {
			GL11.glTranslatef(x, y, z);
		}
	}

	public static void scalef(float x, float y, float z) {
		ensureInit();
		if (useGlsm) {
			invoke(glScalef, x, y, z);
		} else {
			GL11.glScalef(x, y, z);
		}
	}

	public static void rotatef(float ang, float x, float y, float z) {
		ensureInit();
		if (useGlsm) {
			invoke(glRotatef, ang, x, y, z);
		} else {
			GL11.glRotatef(ang, x, y, z);
		}
	}

	public static void enable(int cap) {
		ensureInit();
		if (useGlsm) {
			invoke(glEnable, cap);
		} else {
			GL11.glEnable(cap);
		}
	}

	public static void disable(int cap) {
		ensureInit();
		if (useGlsm) {
			invoke(glDisable, cap);
		} else {
			GL11.glDisable(cap);
		}
	}

	public static void blendFunc(int src, int dst) {
		ensureInit();
		if (useGlsm) {
			invoke(glBlendFunc, src, dst);
		} else {
			GL11.glBlendFunc(src, dst);
		}
	}

	public static void bindTexture(int target, int texture) {
		ensureInit();
		if (useGlsm) {
			invoke(glBindTexture, target, texture);
		} else {
			GL11.glBindTexture(target, texture);
		}
	}

	public static void pointSize(float size) {
		ensureInit();
		if (useGlsm) {
			invoke(glPointSize, size);
		} else {
			GL11.glPointSize(size);
		}
	}

	public static void begin(int mode) {
		ensureInit();
		if (useGlsm) {
			invoke(glBegin, mode);
		} else {
			GL11.glBegin(mode);
		}
	}

	public static void end() {
		ensureInit();
		if (useGlsm) {
			invoke(glEnd);
		} else {
			GL11.glEnd();
		}
	}

	public static void color4f(float r, float g, float b, float a) {
		ensureInit();
		if (useGlsm) {
			invoke(glColor4f, r, g, b, a);
		} else {
			GL11.glColor4f(r, g, b, a);
		}
	}

	public static void vertex3f(float x, float y, float z) {
		ensureInit();
		if (useGlsm) {
			invoke(glVertex3f, x, y, z);
		} else {
			GL11.glVertex3f(x, y, z);
		}
	}
}
