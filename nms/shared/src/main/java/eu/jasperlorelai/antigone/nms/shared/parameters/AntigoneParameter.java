package eu.jasperlorelai.antigone.nms.shared.parameters;

import com.google.gson.JsonObject;

import org.jspecify.annotations.Nullable;
import org.jspecify.annotations.NullMarked;

import eu.jasperlorelai.antigone.nms.shared.util.Default;

@NullMarked
public abstract class AntigoneParameter<T, D extends @Nullable Object> {

	private final T type;
	@Nullable
	private final Default<D> def;

	public AntigoneParameter(T type) {
		this(type, null);
	}

	public AntigoneParameter(T type, @Nullable Default<D> def) {
		this.type = type;
		this.def = def;
	}

	public T getType() {
		return type;
	}

	@Nullable
	public Default<D> getDefault() {
		return def;
	}

	public JsonObject document() {
		JsonObject doc = new JsonObject();
		doc.addProperty("type", documentType());
		documentExtra(doc);
		return doc;
	}

	public abstract void documentExtra(JsonObject doc);

	@Nullable
	public abstract String documentType();

}
