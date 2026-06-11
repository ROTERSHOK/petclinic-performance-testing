package org.springframework.samples.petclinic.owner;

import org.springframework.format.Formatter;
import org.springframework.stereotype.Component;

import java.text.ParseException;
import java.util.Collection;
import java.util.Locale;
import java.util.Objects;

@Component
public class GolemTypeFormatter implements Formatter<GolemType> {

	private final GolemTypeRepository types;

	public GolemTypeFormatter(GolemTypeRepository types) {
		this.types = types;
	}

	@Override
	public String print(GolemType golemType, Locale locale) {
		String name = golemType.getName();
		return name != null ? name : "<null>";
	}

	@Override
	public GolemType parse(String text, Locale locale) throws ParseException {
		Collection<GolemType> findGolemTypes = this.types.findGolemTypes();
		for (GolemType type : findGolemTypes) {
			if (Objects.equals(type.getName(), text)) {
				return type;
			}
		}
		throw new ParseException("type not found: " + text, 0);
	}

}
