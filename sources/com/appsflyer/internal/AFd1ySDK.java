package com.appsflyer.internal;

import android.util.Base64;
import com.appsflyer.AFLogger;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s0;
import kotlin.text.Regex;
import kotlin.text.b;
import org.jetbrains.annotations.NotNull;
import sk.m;
import sk.r;

@Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0016\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0017\u0012\u0006\u0010\u0013\u001a\u00020\u0002\u0012\u0006\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0013\u0010\r\u001a\u00020\nX\u0002¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0013\u0010\u0007\u001a\u00020\nX\u0002¢\u0006\u0006\n\u0004\b\r\u0010\fR\u0014\u0010\u0003\u001a\u00020\u000e8CX\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u000fR\u0011\u0010\u0011\u001a\u00020\n8G¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0010R\u0011\u0010\u0012\u001a\u00020\n8G¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0010"}, d2 = {"Lcom/appsflyer/internal/AFd1ySDK;", "", "Lcom/appsflyer/internal/AFb1gSDK;", "AFKeystoreWrapper", "Lcom/appsflyer/internal/AFb1gSDK;", "AFInAppEventType", "Lcom/appsflyer/internal/AFb1fSDK;", "AFInAppEventParameterName", "Lcom/appsflyer/internal/AFb1fSDK;", "afErrorLog", "", "afInfoLog", "Lsk/m;", "values", "", "()Z", "()Ljava/lang/String;", "afRDLog", "valueOf", "p0", "p1", "<init>", "(Lcom/appsflyer/internal/AFb1gSDK;Lcom/appsflyer/internal/AFb1fSDK;)V", "AFa1wSDK"}, k = 1, mv = {1, 6, 0})
public class AFd1ySDK {
    @NotNull
    public static String AFInAppEventType = "https://%scdn-%ssettings.%s/android/v1/%s/settings";
    /* access modifiers changed from: private */
    @NotNull
    public static final List<String> AFLogger = r.m("googleplay", "playstore", "googleplaystore");
    @NotNull
    public static final AFa1wSDK AFa1wSDK = new AFa1wSDK((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    public static AFc1cSDK afRDLog;
    @NotNull
    public static String valueOf = "https://%scdn-%stestsettings.%s/android/v1/%s/settings";
    /* access modifiers changed from: private */
    @NotNull
    public final AFb1fSDK AFInAppEventParameterName;
    /* access modifiers changed from: private */
    @NotNull
    public final AFb1gSDK AFKeystoreWrapper;
    @NotNull
    private final m afInfoLog = o.a(new Function0<String>(this) {
        private /* synthetic */ AFd1ySDK AFInAppEventType;

        {
            this.AFInAppEventType = r1;
        }

        @NotNull
        /* renamed from: values */
        public final String invoke() {
            boolean z10;
            String values = AFa1bSDK.values(this.AFInAppEventType.AFInAppEventParameterName, this.AFInAppEventType.AFKeystoreWrapper.AFKeystoreWrapper());
            if (values == null || r.E(values)) {
                z10 = true;
            } else {
                z10 = false;
            }
            String str = "";
            if (!z10) {
                String obj = s.n1(values).toString();
                if (!AFa1wSDK.AFInAppEventType().contains(obj.toLowerCase(Locale.getDefault()))) {
                    values = "-".concat(obj);
                } else {
                    s0 s0Var = s0.f39155a;
                    AFLogger.afWarnLog(String.format("AF detected using redundant Google-Play channel for attribution - %s. Using without channel postfix.", Arrays.copyOf(new Object[]{obj}, 1)));
                    values = str;
                }
            }
            if (values != null) {
                str = values;
            }
            return s.n1(str).toString();
        }
    });
    @NotNull
    public final m values = o.a(new Function0<String>(this) {
        private /* synthetic */ AFd1ySDK valueOf;

        {
            this.valueOf = r1;
        }

        @NotNull
        /* renamed from: values */
        public final String invoke() {
            return AFd1ySDK.AFInAppEventParameterName(this.valueOf.AFKeystoreWrapper.values.values.getPackageName(), AFd1ySDK.AFKeystoreWrapper(this.valueOf));
        }
    });

    public /* synthetic */ class AFa1vSDK {
        public static final /* synthetic */ int[] AFInAppEventParameterName;

        static {
            int[] iArr = new int[AFd1zSDK.values().length];
            iArr[AFd1zSDK.DEFAULT.ordinal()] = 1;
            iArr[AFd1zSDK.API.ordinal()] = 2;
            iArr[AFd1zSDK.RC.ordinal()] = 3;
            AFInAppEventParameterName = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\b\u0003\u0018\u00002\u00020\u0012B\t\b\u0002¢\u0006\u0004\b\u0010\u0010\u0011R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00018\u0007X\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0012\u0010\t\u001a\u00020\u0002X\u0002¢\u0006\u0006\n\u0004\b\u0005\u0010\bR\u0012\u0010\u000b\u001a\u00020\u0002X\u0002¢\u0006\u0006\n\u0004\b\n\u0010\bR\u001c\u0010\n\u001a\u0004\u0018\u00010\f@\u0007X\n¢\u0006\f\n\u0004\b\r\u0010\u000e\"\u0004\b\u0007\u0010\u000f"}, d2 = {"Lcom/appsflyer/internal/AFd1ySDK$AFa1wSDK;", "", "", "AFLogger", "Ljava/util/List;", "AFInAppEventType", "()Ljava/util/List;", "values", "Ljava/lang/String;", "AFKeystoreWrapper", "valueOf", "AFInAppEventParameterName", "Lcom/appsflyer/internal/AFc1cSDK;", "afRDLog", "Lcom/appsflyer/internal/AFc1cSDK;", "(Lcom/appsflyer/internal/AFc1cSDK;)V", "<init>", "()V", ""}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class AFa1wSDK {
        private AFa1wSDK() {
        }

        public /* synthetic */ AFa1wSDK(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public static List<String> AFInAppEventType() {
            return AFd1ySDK.AFLogger;
        }

        public static void values(AFc1cSDK aFc1cSDK) {
            AFd1ySDK.afRDLog = aFc1cSDK;
        }
    }

    public AFd1ySDK(@NotNull AFb1gSDK aFb1gSDK, @NotNull AFb1fSDK aFb1fSDK) {
        this.AFKeystoreWrapper = aFb1gSDK;
        this.AFInAppEventParameterName = aFb1fSDK;
    }

    public static final void AFInAppEventType(AFc1cSDK aFc1cSDK) {
        AFa1wSDK.values(aFc1cSDK);
    }

    public static final /* synthetic */ String AFInAppEventParameterName(String str, String str2) {
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = new StringBuilder();
        sb3.append(str);
        sb3.append(str2);
        sb2.append(new Regex("[^\\w]+").replace(Base64.encodeToString(MessageDigest.getInstance("SHA-256").digest(sb3.toString().getBytes(b.f43366b)), 2).toLowerCase(Locale.ROOT), "").substring(0, 6));
        sb2.append('-');
        return sb2.toString();
    }

    public static boolean AFKeystoreWrapper() {
        return afRDLog == null;
    }

    @NotNull
    public final String AFInAppEventType() {
        AFd1zSDK aFd1zSDK;
        if (AFKeystoreWrapper()) {
            aFd1zSDK = AFd1zSDK.DEFAULT;
        } else {
            aFd1zSDK = AFd1zSDK.API;
        }
        int i10 = AFa1vSDK.AFInAppEventParameterName[aFd1zSDK.ordinal()];
        if (i10 == 1) {
            return (String) this.values.getValue();
        }
        if (i10 == 2) {
            AFc1cSDK aFc1cSDK = afRDLog;
            String str = aFc1cSDK != null ? aFc1cSDK.AFInAppEventParameterName : null;
            if (str == null) {
                return "";
            }
            return str;
        } else if (i10 == 3) {
            return "";
        } else {
            throw new r();
        }
    }

    @NotNull
    public final String valueOf() {
        AFd1zSDK aFd1zSDK;
        if (AFKeystoreWrapper()) {
            aFd1zSDK = AFd1zSDK.DEFAULT;
        } else {
            aFd1zSDK = AFd1zSDK.API;
        }
        int i10 = AFa1vSDK.AFInAppEventParameterName[aFd1zSDK.ordinal()];
        if (i10 == 1) {
            return "appsflyersdk.com";
        }
        if (i10 == 2) {
            AFc1cSDK aFc1cSDK = afRDLog;
            String str = aFc1cSDK != null ? aFc1cSDK.valueOf : null;
            if (str == null) {
                return "";
            }
            return str;
        } else if (i10 == 3) {
            return "";
        } else {
            throw new r();
        }
    }

    public static final /* synthetic */ String AFKeystoreWrapper(AFd1ySDK aFd1ySDK) {
        return (String) aFd1ySDK.afInfoLog.getValue();
    }
}
