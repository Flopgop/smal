package net.flamgop.auth.minecraft;

import java.util.UUID;

final class ParsingHelper {
    private ParsingHelper() {}

    public static UUID uuidFromString(String str) {
        if (str == null || str.length() != 32) {
            throw new IllegalArgumentException("Invalid UUID length");
        }

        long msb = Long.parseUnsignedLong(str, 0, 16, 16);
        long lsb = Long.parseUnsignedLong(str, 16, 32, 16);

        return new UUID(msb, lsb);
    }
}
