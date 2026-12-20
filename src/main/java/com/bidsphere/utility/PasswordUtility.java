package com.bidsphere.utility;

import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public class PasswordUtility {

	private static final int ITERATIONS = 600_000;

	private static final SecureRandom RANDOM = new SecureRandom();

	private static byte[] derive(String password, byte[] salt, int rounds) {

		PBEKeySpec spec = new PBEKeySpec(password.toCharArray(), salt, rounds, 256);

		try {

			SecretKeyFactory factory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");

			return factory.generateSecret(spec).getEncoded();

		} catch (GeneralSecurityException e) {

			throw new IllegalStateException("Password hashing failed", e);

		} finally {

			spec.clearPassword();
		}
	}

	public static String hashPassword(String password) {

		byte[] salt = new byte[16];

		RANDOM.nextBytes(salt);

		byte[] hash = derive(password, salt, ITERATIONS);

		Base64.Encoder encoder = Base64.getEncoder();

		return ITERATIONS + ":" + encoder.encodeToString(salt) + ":" + encoder.encodeToString(hash);
	}

	public static boolean verifyPassword(String password, String stored) {

		if (password == null || stored == null) {
			return false;
		}

		String[] parts = stored.split(":", -1);

		if (parts.length != 3) {
			return false;
		}

		try {

			int rounds = Integer.parseInt(parts[0]);

			if (rounds < 600_000 || rounds > 2_000_000) {
				return false;
			}

			byte[] salt = Base64.getDecoder().decode(parts[1]);

			byte[] expected = Base64.getDecoder().decode(parts[2]);

			if (salt.length != 16 || expected.length != 32) {
				return false;
			}

			byte[] actual = derive(password, salt, rounds);

			return MessageDigest.isEqual(expected, actual);

		} catch (IllegalArgumentException e) {

			return false;
		}
	}

}
