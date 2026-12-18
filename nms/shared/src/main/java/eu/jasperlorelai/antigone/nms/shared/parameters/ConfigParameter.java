package eu.jasperlorelai.antigone.nms.shared.parameters;

import com.google.gson.JsonObject;

import org.jspecify.annotations.Nullable;
import org.jspecify.annotations.NullMarked;

import eu.jasperlorelai.antigone.nms.shared.util.Default;
import eu.jasperlorelai.antigone.nms.shared.util.ConfigKey;
import eu.jasperlorelai.antigone.nms.shared.util.ConfigSupplier;

@NullMarked
public abstract class ConfigParameter<T, D> extends DocumentedParameter<T, D> {

	private final String name;
	@Nullable
	private final ConfigSupplier<@Nullable D> supplier;

	public ConfigParameter(@ConfigKey String name, T type, @Nullable ConfigSupplier<@Nullable D> supplier, @Nullable Default<D> def) {
		super(type, def);
		this.name = name;
		this.supplier = supplier;
	}

	public ConfigParameter(@ConfigKey String name, T type, @Nullable ConfigSupplier<@Nullable D> supplier) {
		this(name, type, supplier, null);
	}

	public String getName() {
		return name;
	}

	@Nullable
	public ConfigSupplier<@Nullable D> getSupplier() {
		return supplier;
	}

	@Override
	public void documentFurther(JsonObject doc) {
		doc.addProperty("name", getName());
	}

}
