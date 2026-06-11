package org.springframework.samples.petclinic.owner;

import org.springframework.util.StringUtils;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;

public class GolemValidator implements Validator {

	private static final String REQUIRED = "required";

	@Override
	public void validate(Object obj, Errors errors) {
		Golem golem = (Golem) obj;
		String name = golem.getName();
		// name validation
		if (!StringUtils.hasText(name)) {
			errors.rejectValue("name", REQUIRED, REQUIRED);
		}

		// type validation
		if (golem.isNew() && golem.getType() == null) {
			errors.rejectValue("type", REQUIRED, REQUIRED);
		}

//		// birth date validation
//		if (golem.getSummoned() == null) {
//			errors.rejectValue("birthDate", REQUIRED, REQUIRED);
//		}
	}

	@Override
	public boolean supports(Class<?> clazz) {
		return Golem.class.isAssignableFrom(clazz);
	}

}
