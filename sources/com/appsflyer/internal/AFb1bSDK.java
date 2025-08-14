package com.appsflyer.internal;

import android.util.Base64;
import com.google.android.exoplayer2.upstream.CmcdConfiguration;
import java.nio.charset.Charset;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.b;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;
import p9.c;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\b\u0018\u0000 \u00012\u00020\u000b:\u0001\u0001B)\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\u0006\u0010\u0016\u001a\u00020\u0006\u0012\u0006\u0010\u0017\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\b\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\b\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0006H×\u0001¢\u0006\u0004\b\u0014\u0010\u0015R\u0012\u0010\u0005\u001a\u00020\u0002X\u0002¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0011\u0010\u0003\u001a\u00020\u0006X\u0007¢\u0006\u0006\n\u0004\b\u0005\u0010\u0007R\u0011\u0010\t\u001a\u00020\u0006X\u0007¢\u0006\u0006\n\u0004\b\b\u0010\u0007R\u0011\u0010\n\u001a\u00020\u0006X\u0007¢\u0006\u0006\n\u0004\b\n\u0010\u0007"}, d2 = {"Lcom/appsflyer/internal/AFb1bSDK;", "AFa1ySDK", "", "AFInAppEventType", "I", "values", "", "Ljava/lang/String;", "AFKeystoreWrapper", "AFInAppEventParameterName", "valueOf", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "Lorg/json/JSONObject;", "()Lorg/json/JSONObject;", "toString", "()Ljava/lang/String;", "p1", "p2", "p3", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AFb1bSDK {
    @NotNull
    public static final AFa1ySDK AFa1ySDK = new AFa1ySDK((DefaultConstructorMarker) null);
    public int AFInAppEventType;
    @NotNull
    public final String AFKeystoreWrapper;
    @NotNull
    public final String valueOf;
    @NotNull
    public final String values;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\b\u0003\u0018\u00002\u00020\u0010B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ1\u0010\u0007\u001a\u00020\u00062\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0016\u0010\u0005\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00040\u0003\"\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0002\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\f\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0002\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\r"}, d2 = {"Lcom/appsflyer/internal/AFb1bSDK$AFa1ySDK;", "", "p0", "", "", "p1", "", "AFInAppEventType", "(Ljava/lang/Integer;[Ljava/lang/String;)Z", "Lcom/appsflyer/internal/AFb1bSDK;", "valueOf", "(Ljava/lang/String;)Lcom/appsflyer/internal/AFb1bSDK;", "AFKeystoreWrapper", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "<init>", "()V", ""}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class AFa1ySDK {
        private AFa1ySDK() {
        }

        public /* synthetic */ AFa1ySDK(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private static boolean AFInAppEventType(Integer num, String... strArr) {
            boolean z10;
            boolean z11;
            boolean z12;
            if (num == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            int length = strArr.length;
            for (int i10 = 0; i10 < 3; i10++) {
                String str = strArr[i10];
                if (!z10) {
                    if (str == null || str.length() == 0) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (!z12) {
                        z11 = false;
                    }
                }
                z11 = true;
            }
            return z10;
        }

        private static String AFKeystoreWrapper(String str, String str2) {
            String obj = s.n1(str.substring(str2.length())).toString();
            Charset charset = b.f43366b;
            return new String(Base64.decode(obj.getBytes(charset), 2), charset);
        }

        public static AFb1bSDK valueOf(@NotNull String str) {
            List<String> O0 = s.O0(str, new String[]{"\n"}, false, 0, 6, (Object) null);
            if (O0.size() != 4) {
                return null;
            }
            String str2 = null;
            String str3 = null;
            String str4 = null;
            Integer num = null;
            for (String str5 : O0) {
                if (!r.R(str5, "label=", false, 2, (Object) null)) {
                    if (!r.R(str5, "hashName=", false, 2, (Object) null)) {
                        if (!r.R(str5, "stackTrace=", false, 2, (Object) null)) {
                            if (!r.R(str5, "c=", false, 2, (Object) null)) {
                                break;
                            }
                            num = Integer.valueOf(Integer.parseInt(s.n1(str5.substring(2)).toString()));
                        } else {
                            str4 = AFKeystoreWrapper(str5, "stackTrace=");
                        }
                    } else {
                        str3 = AFKeystoreWrapper(str5, "hashName=");
                    }
                } else {
                    str2 = AFKeystoreWrapper(str5, "label=");
                }
            }
            if (AFInAppEventType(num, str2, str3, str4)) {
                return null;
            }
            return new AFb1bSDK(str2, str3, str4, num.intValue());
        }
    }

    public AFb1bSDK(@NotNull String str, @NotNull String str2, @NotNull String str3, int i10) {
        this.AFKeystoreWrapper = str;
        this.values = str2;
        this.valueOf = str3;
        this.AFInAppEventType = i10;
    }

    @NotNull
    public final JSONObject AFKeystoreWrapper() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("label", this.AFKeystoreWrapper);
        jSONObject.put("hash_name", this.values);
        jSONObject.put(CmcdConfiguration.KEY_STREAM_TYPE, this.valueOf);
        jSONObject.put(c.f27618a, String.valueOf(this.AFInAppEventType));
        return jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AFb1bSDK)) {
            return false;
        }
        AFb1bSDK aFb1bSDK = (AFb1bSDK) obj;
        return Intrinsics.a(this.AFKeystoreWrapper, aFb1bSDK.AFKeystoreWrapper) && Intrinsics.a(this.values, aFb1bSDK.values) && Intrinsics.a(this.valueOf, aFb1bSDK.valueOf) && this.AFInAppEventType == aFb1bSDK.AFInAppEventType;
    }

    public final int hashCode() {
        return (((((this.AFKeystoreWrapper.hashCode() * 31) + this.values.hashCode()) * 31) + this.valueOf.hashCode()) * 31) + this.AFInAppEventType;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AFb1bSDK(AFInAppEventParameterName=");
        sb2.append(this.AFKeystoreWrapper);
        sb2.append(", AFInAppEventType=");
        sb2.append(this.values);
        sb2.append(", valueOf=");
        sb2.append(this.valueOf);
        sb2.append(", values=");
        sb2.append(this.AFInAppEventType);
        sb2.append(')');
        return sb2.toString();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ AFb1bSDK(String str, String str2, String str3, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i11 & 8) != 0 ? 1 : i10);
    }
}
