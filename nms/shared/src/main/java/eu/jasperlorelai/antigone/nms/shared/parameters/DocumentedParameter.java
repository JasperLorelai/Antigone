package eu.jasperlorelai.antigone.nms.shared.parameters;

import com.google.gson.JsonObject;

import org.jspecify.annotations.Nullable;
import org.jspecify.annotations.NullMarked;

import eu.jasperlorelai.antigone.nms.shared.util.Default;

@NullMarked
public abstract class DocumentedParameter<T, D extends @Nullable Object> extends AntigoneParameter<T, D> {

	public DocumentedParameter(T type) {
		this(type, null);
	}

	public DocumentedParameter(T type, @Nullable Default<D> def) {
		super(type, def);
	}

	@Override
	public final void documentExtra(JsonObject doc) {
		Default<D> def = getDefault();
		if (def != null) doc.addProperty("default", def.description());
		documentFurther(doc);
	}

	public abstract void documentFurther(JsonObject doc);

}
