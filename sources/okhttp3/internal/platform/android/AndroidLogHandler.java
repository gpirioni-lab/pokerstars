package okhttp3.internal.platform.android;

import java.util.logging.Handler;
import java.util.logging.LogRecord;
import org.jetbrains.annotations.NotNull;

public final class AndroidLogHandler extends Handler {
    @NotNull
    public static final AndroidLogHandler INSTANCE = new AndroidLogHandler();

    private AndroidLogHandler() {
    }

    public void close() {
    }

    public void flush() {
    }

    public void publish(@NotNull LogRecord logRecord) {
        AndroidLog.INSTANCE.androidLog$okhttp(logRecord.getLoggerName(), AndroidLogKt.getAndroidLevel(logRecord), logRecord.getMessage(), logRecord.getThrown());
    }
}
