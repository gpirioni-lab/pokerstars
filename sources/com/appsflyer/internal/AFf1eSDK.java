package com.appsflyer.internal;

import android.content.Intent;
import com.appsflyer.AFLogger;
import java.util.ConcurrentModificationException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.n0;
import kotlin.reflect.d;
import org.jetbrains.annotations.NotNull;
import sk.t;
import sk.u;

public final class AFf1eSDK {
    @NotNull
    final Intent AFInAppEventType;

    public AFf1eSDK(@NotNull Intent intent) {
        this.AFInAppEventType = intent;
    }

    public final String AFInAppEventParameterName(@NotNull final String str) {
        AnonymousClass5 r02 = new Function0<String>(this) {
            private /* synthetic */ AFf1eSDK AFKeystoreWrapper;

            {
                this.AFKeystoreWrapper = r1;
            }

            /* renamed from: AFInAppEventType */
            public final String invoke() {
                return this.AFKeystoreWrapper.AFInAppEventType.getStringExtra(str);
            }
        };
        StringBuilder sb2 = new StringBuilder("Error while trying to read ");
        sb2.append(str);
        sb2.append(" extra from intent");
        return (String) AFInAppEventType(r02, sb2.toString(), (Object) null, true);
    }

    public final boolean AFInAppEventType(@NotNull final String str) {
        AnonymousClass3 r02 = new Function0<Boolean>(this) {
            private /* synthetic */ AFf1eSDK values;

            {
                this.values = r1;
            }

            @NotNull
            /* renamed from: values */
            public final Boolean invoke() {
                return Boolean.valueOf(this.values.AFInAppEventType.hasExtra(str));
            }
        };
        StringBuilder sb2 = new StringBuilder("Error while trying to check presence of ");
        sb2.append(str);
        sb2.append(" extra from intent");
        Boolean bool = (Boolean) AFInAppEventType(r02, sb2.toString(), Boolean.TRUE, true);
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    public final Intent AFInAppEventType(@NotNull final String str, final long j10) {
        AnonymousClass4 r02 = new Function0<Intent>(this) {
            private /* synthetic */ AFf1eSDK AFInAppEventType;

            {
                this.AFInAppEventType = r1;
            }

            @NotNull
            /* renamed from: values */
            public final Intent invoke() {
                return this.AFInAppEventType.AFInAppEventType.putExtra(str, j10);
            }
        };
        StringBuilder sb2 = new StringBuilder("Error while trying to write ");
        sb2.append(str);
        sb2.append(" extra to intent");
        return (Intent) AFInAppEventType(r02, sb2.toString(), (Object) null, true);
    }

    public final <T> T AFInAppEventType(Function0<? extends T> function0, String str, T t10, boolean z10) {
        T t11;
        T t12;
        synchronized (this.AFInAppEventType) {
            try {
                t.a aVar = t.f39789b;
                t11 = t.b(function0.invoke());
            } catch (Throwable th2) {
                t.a aVar2 = t.f39789b;
                t11 = t.b(u.a(th2));
            }
            d[] dVarArr = {n0.b(ConcurrentModificationException.class), n0.b(ArrayIndexOutOfBoundsException.class)};
            Throwable e10 = t.e(t11);
            if (e10 != null) {
                try {
                    if (m.z(dVarArr, n0.b(e10.getClass()))) {
                        if (z10) {
                            t10 = AFInAppEventType(function0, str, t10, false);
                        } else {
                            AFLogger.afErrorLog(str, e10, false, false);
                        }
                        t12 = t.b(t10);
                        t11 = t12;
                    } else {
                        throw e10;
                    }
                } catch (Throwable th3) {
                    t.a aVar3 = t.f39789b;
                    t12 = t.b(u.a(th3));
                }
            }
            u.b(t11);
        }
        return t11;
    }
}
