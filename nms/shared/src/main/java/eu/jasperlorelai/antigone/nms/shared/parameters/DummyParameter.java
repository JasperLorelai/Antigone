package eu.jasperlorelai.antigone.nms.shared.parameters;

import com.google.gson.JsonObject;

import org.jspecify.annotations.Nullable;
import org.jspecify.annotations.NullMarked;

import eu.jasperlorelai.antigone.nms.shared.util.Default;

@NullMarked
public class DummyParameter<T> extends ClassParameter<T> {

	public DummyParameter(Class<T> type, T def) {
		this(type, new Default<>(def));
	}

	private DummyParameter(Class<T> type, Default<T> def) {
		super(type, def);
	}

	@Override
	public void documentExtra(JsonObject doc) {
		// Unused
	}

	@Override
	@Nullable
	public String documentType() {
		return null; // Unused
	}

}
