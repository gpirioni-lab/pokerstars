package com.appsflyer.internal;

import android.app.Activity;
import android.content.Context;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\bf\u0018\u0000 \u00012\u00020\u000e:\u0002\u0001\rJ\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u0003\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0003\u0010\f"}, d2 = {"Lcom/appsflyer/internal/AFb1iSDK;", "AFa1xSDK", "", "AFKeystoreWrapper", "()Z", "Landroid/content/Context;", "p0", "Lcom/appsflyer/internal/AFb1iSDK$AFa1vSDK;", "p1", "", "valueOf", "(Landroid/content/Context;Lcom/appsflyer/internal/AFb1iSDK$AFa1vSDK;)V", "(Landroid/content/Context;)V", "AFa1vSDK", ""}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface AFb1iSDK {
    @NotNull
    public static final AFa1xSDK AFa1xSDK = AFa1xSDK.AFInAppEventParameterName;

    public interface AFa1vSDK {
        void AFInAppEventType(@NotNull Activity activity);

        void AFInAppEventType(@NotNull Context context);
    }

    public static final class AFa1xSDK {
        static final /* synthetic */ AFa1xSDK AFInAppEventParameterName = new AFa1xSDK();
        private static long AFKeystoreWrapper = 500;

        private AFa1xSDK() {
        }

        public static long AFKeystoreWrapper() {
            return AFKeystoreWrapper;
        }
    }

    void AFKeystoreWrapper(@NotNull Context context);

    boolean AFKeystoreWrapper();

    void valueOf(@NotNull Context context, @NotNull AFa1vSDK aFa1vSDK);
}
