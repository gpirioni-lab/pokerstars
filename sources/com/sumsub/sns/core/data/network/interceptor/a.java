package com.sumsub.sns.core.data.network.interceptor;

import android.os.Build;
import com.sumsub.sns.core.common.b0;
import com.sumsub.sns.core.common.h;
import com.sumsub.sns.core.data.source.settings.b;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;
import sk.m;

@Metadata(bv = {}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u001b\u0010\u000e\u001a\u00020\n8BX\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0007\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/sumsub/sns/core/data/network/interceptor/a;", "Lokhttp3/Interceptor;", "Lokhttp3/Interceptor$Chain;", "chain", "Lokhttp3/Response;", "intercept", "Lcom/sumsub/sns/core/data/source/settings/b;", "a", "Lcom/sumsub/sns/core/data/source/settings/b;", "repository", "", "b", "Lsk/m;", "()Ljava/lang/String;", "deviceId", "<init>", "(Lcom/sumsub/sns/core/data/source/settings/b;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class a implements Interceptor {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final b f34130a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final m f34131b = o.a(new C0564a(this));

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
    /* renamed from: com.sumsub.sns.core.data.network.interceptor.a$a  reason: collision with other inner class name */
    static final class C0564a extends t implements Function0<String> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f34132a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        C0564a(a aVar) {
            super(0);
            this.f34132a = aVar;
        }

        @NotNull
        /* renamed from: a */
        public final String invoke() {
            return this.f34132a.f34130a.a();
        }
    }

    public a(@NotNull b bVar) {
        this.f34130a = bVar;
    }

    @NotNull
    public synchronized Response intercept(@NotNull Interceptor.Chain chain) {
        Request.Builder addHeader;
        String str;
        String str2;
        Request.Builder addHeader2 = chain.request().newBuilder().addHeader("X-Network-Type", this.f34130a.f()).addHeader("X-Applicant-Id", this.f34130a.d());
        b0 b0Var = b0.f33428a;
        Request.Builder addHeader3 = addHeader2.addHeader("X-Mob-App", b0Var.getPackageName());
        addHeader = addHeader3.addHeader("X-Mob-App-Ver", b0Var.getVersionName() + '/' + b0Var.getVersionCode()).addHeader("X-Mob-Dev", h.b()).addHeader("X-Mob-Dev-Id", a()).addHeader("X-Mob-Sdk-Ver", "1.27.1").addHeader("X-Mob-Sdk-Locale", b0Var.getLocale().toString()).addHeader("X-Mob-OS", "Android").addHeader("X-Mob-OS-Ver", Build.VERSION.RELEASE).addHeader("X-Client-Id", "msdk2").addHeader("X-Debug", String.valueOf(b0Var.isDebug())).addHeader("X-Device-Fingerprint", a());
        if (chain.request().headers().get("X-Session-Id") == null) {
            addHeader.addHeader("X-Session-Id", String.valueOf(this.f34130a.e()));
        }
        Map<String, String> settings = b0Var.getSettings();
        if (!(settings == null || (str2 = settings.get("appFrameworkName")) == null)) {
            addHeader.addHeader("X-Mob-App-Framework", str2);
        }
        Map<String, String> settings2 = b0Var.getSettings();
        if (!(settings2 == null || (str = settings2.get("appFrameworkVersion")) == null)) {
            addHeader.addHeader("X-Mob-App-Framework-Ver", str);
        }
        return chain.proceed(addHeader.build());
    }

    private final String a() {
        return (String) this.f34131b.getValue();
    }
}
