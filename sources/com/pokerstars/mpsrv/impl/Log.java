package com.pokerstars.mpsrv.impl;

import com.pokerstars.mpsrv.Configuration;
import com.pokerstars.mpsrv.Logger;
import java.util.Arrays;
import org.jetbrains.annotations.NotNull;

public final class Log {
    @NotNull
    public static final Log INSTANCE = new Log();
    private static final int levelNameMaxLen = 4;

    public enum Level {
        DEBUG,
        INFO,
        WARN,
        FAIL
    }

    public static final class Tags {
        @NotNull
        public static final String BILL = "BILL";
        @NotNull
        public static final Tags INSTANCE = new Tags();

        private Tags() {
        }
    }

    private Log() {
    }

    public static final void log(@NotNull Level level, @NotNull String str, @NotNull String str2, @NotNull Object... objArr) {
        try {
            if (Configuration.isInternalBuild() || level != Level.DEBUG) {
                String v02 = s.v0(level.name(), levelNameMaxLen, ' ');
                String v03 = s.v0(str, 4, ' ');
                Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
                String format = String.format(str2, Arrays.copyOf(copyOf, copyOf.length));
                Logger.log(false, v02 + ": " + v03 + " - " + format);
            }
        } catch (Throwable unused) {
        }
    }

    public final int getLevelNameMaxLen() {
        return levelNameMaxLen;
    }
}
