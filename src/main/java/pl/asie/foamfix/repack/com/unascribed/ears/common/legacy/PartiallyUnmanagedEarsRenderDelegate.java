package pl.asie.foamfix.repack.com.unascribed.ears.common.legacy;

import static org.lwjgl.opengl.GL11.*;
import static org.lwjgl.opengl.GL12.*;

import pl.asie.foamfix.repack.com.unascribed.ears.common.render.DirectEarsRenderDelegate;

/**
 * A specialization of {@link DirectEarsRenderDelegate} that performs matrix manipulation and
 * render setup by making direct OpenGL calls.
 */
public abstract class PartiallyUnmanagedEarsRenderDelegate<TPeer, TModelPart> extends DirectEarsRenderDelegate<TPeer, TModelPart> {
	
	@Override
	protected void setUpRenderState() {
		AngelicaGlsmBridge.enable(GL_CULL_FACE);
		AngelicaGlsmBridge.enable(GL_RESCALE_NORMAL);
		AngelicaGlsmBridge.enable(GL_BLEND);
		AngelicaGlsmBridge.blendFunc(GL_SRC_ALPHA, GL_ONE_MINUS_SRC_ALPHA);
	}

	@Override
	protected void tearDownRenderState() {
		AngelicaGlsmBridge.disable(GL_BLEND);
		AngelicaGlsmBridge.disable(GL_RESCALE_NORMAL);
		AngelicaGlsmBridge.disable(GL_CULL_FACE);
	}
	
	@Override
	protected void pushMatrix() {
		AngelicaGlsmBridge.pushMatrix();
	}
	
	@Override
	protected void popMatrix() {
		AngelicaGlsmBridge.popMatrix();
	}
	
	@Override
	protected void doTranslate(float x, float y, float z) {
		AngelicaGlsmBridge.translatef(x, y, z);
	}
	
	@Override
	protected void doScale(float x, float y, float z) {
		AngelicaGlsmBridge.scalef(x, y, z);
	}
	
	@Override
	protected void doRotate(float ang, float x, float y, float z) {
		AngelicaGlsmBridge.rotatef(ang, x, y, z);
	}

	@Override
	protected void doRenderDebugDot(float r, float g, float b, float a) {
		AngelicaGlsmBridge.pointSize(8);
		AngelicaGlsmBridge.disable(GL_TEXTURE_2D);
		AngelicaGlsmBridge.begin(GL_POINTS);
			AngelicaGlsmBridge.color4f(r, g, b, a);
			AngelicaGlsmBridge.vertex3f(0, 0, 0);
		AngelicaGlsmBridge.end();
		AngelicaGlsmBridge.enable(GL_TEXTURE_2D);
	}
	
	@Override
	public void setEmissive(boolean emissive) {
		super.setEmissive(emissive);
		if (emissive) {
			AngelicaGlsmBridge.disable(GL_LIGHTING);
		} else {
			AngelicaGlsmBridge.enable(GL_LIGHTING);
		}
	}
	
}
