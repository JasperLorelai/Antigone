package eu.jasperlorelai.antigone.nms.shared.parameters.config;

import java.util.List;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.stream.Collectors;

import com.google.common.base.CaseFormat;

import org.jspecify.annotations.Nullable;
import org.jspecify.annotations.NullMarked;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;

import eu.jasperlorelai.antigone.nms.shared.util.Default;
import eu.jasperlorelai.antigone.nms.shared.util.ConfigKey;
import eu.jasperlorelai.antigone.nms.shared.util.Description;
import eu.jasperlorelai.antigone.nms.shared.util.ConfigSupplier;
import eu.jasperlorelai.antigone.nms.shared.parameters.ConfigParameter;
import eu.jasperlorelai.antigone.nms.shared.util.ConfigSupplier.FromString;

@NullMarked
public class EntityTypesParameter extends ConfigParameter<Class<?>, Class<? extends LivingEntity>[]> {

	private final FromString<Class<? extends LivingEntity>> fromString;

	/**
	 * Note: {@link HurtByTargetGoal#setAlertOthers(Class[])} is sometimes unnecessarily passed an empty array when not calling it at all and leaving the field null will do.
	 */
	@SuppressWarnings("unchecked")
	public static final Class<? extends LivingEntity>[] EMPTY = new Class[0];

	public EntityTypesParameter(FromString<Class<? extends LivingEntity>> fromString, @ConfigKey String name) {
		this(fromString, name, (Class<? extends LivingEntity>[]) null);
	}

	public EntityTypesParameter(FromString<Class<? extends LivingEntity>> fromString, @ConfigKey String name, Class<? extends LivingEntity> @Nullable [] def) {
		this(fromString, name, def == null ? null : new Default<>(def, defaultToString(def)));
	}

	private EntityTypesParameter(FromString<Class<? extends LivingEntity>> fromString, @ConfigKey String name, @Nullable Default<Class<? extends LivingEntity>[]> def) {
		super(name, Class[].class, null, def);
		this.fromString = fromString;
	}

	private static String defaultToString(Class<? extends LivingEntity>[] def) {
		if (def == EMPTY) return "Empty";
		return Arrays.stream(def)
				.map(clazz -> CaseFormat.UPPER_UNDERSCORE.to(CaseFormat.LOWER_CAMEL, clazz.getSimpleName()))
				.collect(Collectors.joining(", "));
	}

	@Override
	@SuppressWarnings("unchecked")
	public ConfigSupplier<Class<? extends LivingEntity>[]> getSupplier() {
		return ConfigSupplier.fromList(list -> {
			List<Class<? extends LivingEntity>> newList = new ArrayList<>();
			for (String s : list) {
				Class<? extends LivingEntity> entity = fromString.apply(s);
				if (entity == null) continue;
				newList.add(entity);
			}
			return newList.toArray(new Class[0]);
		});
	}

	@Override
	public String documentType() {
		return Description.hyperlink("LivingEntityClass", "#LivingEntityClass") + " List";
	}

}
