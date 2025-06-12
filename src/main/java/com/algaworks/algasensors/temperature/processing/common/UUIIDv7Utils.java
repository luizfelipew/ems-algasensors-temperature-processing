package com.algaworks.algasensors.temperature.processing.common;

import java.time.Instant;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.util.Objects;
import java.util.UUID;

public class UUIIDv7Utils {

    private UUIIDv7Utils() {
    }

    public static OffsetDateTime extractOffSetDateTime(UUID uuid) {
        if (Objects.isNull(uuid)) {
            return null;
        }

        long timeStamp = uuid.getMostSignificantBits() >>> 16;

        return OffsetDateTime.ofInstant(Instant.ofEpochMilli(timeStamp), ZoneId.systemDefault());
    }
}
