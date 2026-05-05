package web.service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

public class LoginService {

	private static final String VALID_USERNAME = "keshav";
	private static final String VALID_PASSWORD = "Keshav@123";
	private static final String VALID_DOB = "2005-09-08";

	private static final DateTimeFormatter DOB_FORMATTER = DateTimeFormatter
			.ofPattern("uuuu-MM-dd")
			.withResolverStyle(ResolverStyle.STRICT);

	public static boolean login(String username, String password, String dob) {

		if (isBlank(username) || isBlank(password) || isBlank(dob)) {
			return false;
		}

		if (!isValidDob(dob)) {
			return false;
		}

		return VALID_USERNAME.equals(username.trim())
				&& VALID_PASSWORD.equals(password)
				&& VALID_DOB.equals(dob);
	}

	private static boolean isBlank(String value) {
		return value == null || value.trim().isEmpty();
	}

	private static boolean isValidDob(String dob) {
		try {
			LocalDate.parse(dob, DOB_FORMATTER);
			return true;
		} catch (DateTimeParseException e) {
			return false;
		}
	}
}