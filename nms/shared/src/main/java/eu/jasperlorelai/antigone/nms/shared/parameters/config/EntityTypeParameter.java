package eu.jasperlorelai.antigone.nms.shared.parameters.config;

import com.google.common.base.CaseFormat;

import org.jspecify.annotations.Nullable;
import org.jspecify.annotations.NullMarked;

import eu.jasperlorelai.antigone.nms.shared.util.Default;
import eu.jasperlorelai.antigone.nms.shared.util.ConfigKey;
import eu.jasperlorelai.antigone.nms.shared.util.Description;
import eu.jasperlorelai.antigone.nms.shared.util.ConfigSupplier;
import eu.jasperlorelai.antigone.nms.shared.parameters.ConfigParameter;
import eu.jasperlorelai.antigone.nms.shared.util.ConfigSupplier.FromString;

@NullMarked
public class EntityTypeParameter<T> extends ConfigParameter<Class<?>, Class<? extends T>> {

	private final Class<? extends T> type;

	public EntityTypeParameter(Class<? extends T> type, FromString<@Nullable Class<? extends T>> fromString, @ConfigKey String name) {
		this(type, fromString, name, (Class<? extends T>) null);
	}

	public EntityTypeParameter(Class<? extends T> type, FromString<@Nullable Class<? extends T>> fromString, @ConfigKey String name, @Nullable Class<? extends T> def) {
		this(type, fromString, name, def == null ? null : new Default<>(def, CaseFormat.UPPER_CAMEL.to(CaseFormat.LOWER_UNDERSCORE, def.getSimpleName())));
	}

	private EntityTypeParameter(Class<? extends T> type, FromString<@Nullable Class<? extends T>> fromString, @ConfigKey String name, @Nullable Default<Class<? extends T>> def) {
		super(name, Class.class, ConfigSupplier.fromString(fromString), def);
		this.type = type;
	}

	@Override
	public String documentType() {
		return Description.hyperlink(type.getSimpleName() + "Class", "#" + type.getSimpleName() + "Class");
	}

}
