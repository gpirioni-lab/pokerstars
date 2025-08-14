package com.pokerstars.mpbba.impl.utils;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class NotificationsBundleUtils {
    @NotNull
    public static final NotificationsBundleUtils INSTANCE = new NotificationsBundleUtils();

    public static final class LogOutAndShowMessage implements Serializable {
        @NotNull
        private final String message;
        @NotNull
        private final String title;

        public LogOutAndShowMessage(@NotNull String str, @NotNull String str2) {
            this.title = str;
            this.message = str2;
        }

        public static /* synthetic */ LogOutAndShowMessage copy$default(LogOutAndShowMessage logOutAndShowMessage, String str, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = logOutAndShowMessage.title;
            }
            if ((i10 & 2) != 0) {
                str2 = logOutAndShowMessage.message;
            }
            return logOutAndShowMessage.copy(str, str2);
        }

        @NotNull
        public final String component1() {
            return this.title;
        }

        @NotNull
        public final String component2() {
            return this.message;
        }

        @NotNull
        public final LogOutAndShowMessage copy(@NotNull String str, @NotNull String str2) {
            return new LogOutAndShowMessage(str, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LogOutAndShowMessage)) {
                return false;
            }
            LogOutAndShowMessage logOutAndShowMessage = (LogOutAndShowMessage) obj;
            return Intrinsics.a(this.title, logOutAndShowMessage.title) && Intrinsics.a(this.message, logOutAndShowMessage.message);
        }

        @NotNull
        public final String getMessage() {
            return this.message;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            return (this.title.hashCode() * 31) + this.message.hashCode();
        }

        @NotNull
        public String toString() {
            String str = this.title;
            String str2 = this.message;
            return "LogOutAndShowMessage(title=" + str + ", message=" + str2 + ")";
        }
    }

    private NotificationsBundleUtils() {
    }
}
