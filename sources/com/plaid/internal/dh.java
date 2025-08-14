package com.plaid.internal;

import android.content.pm.PackageManager;
import com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowStartRequest;
import com.plaid.internal.core.protos.link.workflow.primitives.Configuration$DeviceMetadata;
import com.plaid.internal.core.protos.link.workflow.primitives.Configuration$SDKMetadata;
import java.util.Locale;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import sk.m;

public final class dh {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final String f22050a;

    /* renamed from: b  reason: collision with root package name */
    public final String f22051b;

    /* renamed from: c  reason: collision with root package name */
    public final String f22052c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public final String f22053d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public final String f22054e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public final PackageManager f22055f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public final Function0<String> f22056g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public final m f22057h = o.a(a.f22060a);
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public final m f22058i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    public final m f22059j;

    public static final class a extends t implements Function0<Locale> {

        /* renamed from: a  reason: collision with root package name */
        public static final a f22060a = new a();

        public a() {
            super(0);
        }

        public Object invoke() {
            return Locale.getDefault();
        }
    }

    public static final class b extends t implements Function0<Configuration$DeviceMetadata> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ r4 f22061a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ dh f22062b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(r4 r4Var, dh dhVar) {
            super(0);
            this.f22061a = r4Var;
            this.f22062b = dhVar;
        }

        public Object invoke() {
            Configuration$DeviceMetadata.a newBuilder = Configuration$DeviceMetadata.newBuilder();
            r4 r4Var = this.f22061a;
            dh dhVar = this.f22062b;
            newBuilder.d(r4Var.c());
            newBuilder.e(r4Var.e());
            newBuilder.f(r4Var.f());
            newBuilder.g(r4Var.d());
            newBuilder.c(dh.a(dhVar).toLanguageTag());
            newBuilder.a(((Locale) dhVar.f22057h.getValue()).getCountry());
            newBuilder.b(((Locale) dhVar.f22057h.getValue()).getLanguage());
            return (Configuration$DeviceMetadata) newBuilder.build();
        }
    }

    public static final class c extends t implements Function0<Configuration$SDKMetadata> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ dh f22063a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(dh dhVar) {
            super(0);
            this.f22063a = dhVar;
        }

        public Object invoke() {
            Configuration$SDKMetadata.a newBuilder = Configuration$SDKMetadata.newBuilder();
            dh dhVar = this.f22063a;
            newBuilder.a(a3.CLIENT_TYPE_ANDROID);
            newBuilder.c(dhVar.f22050a);
            newBuilder.b("05375db3695");
            newBuilder.a(dhVar.f22053d);
            if (dhVar.f22051b != null) {
                newBuilder.a((Configuration$SDKMetadata.WrappingSDK) Configuration$SDKMetadata.WrappingSDK.newBuilder().a(a3.CLIENT_TYPE_REACTNATIVEANDROID).a(dhVar.f22051b).build());
            }
            return (Configuration$SDKMetadata) newBuilder.build();
        }
    }

    public dh(@NotNull r4 r4Var, @NotNull String str, String str2, String str3, @NotNull String str4, @NotNull String str5, @NotNull PackageManager packageManager, @NotNull Function0<String> function0) {
        this.f22050a = str;
        this.f22051b = str2;
        this.f22052c = str3;
        this.f22053d = str4;
        this.f22054e = str5;
        this.f22055f = packageManager;
        this.f22056g = function0;
        this.f22058i = o.a(new b(r4Var, this));
        this.f22059j = o.a(new c(this));
    }

    public static final Locale a(dh dhVar) {
        return (Locale) dhVar.f22057h.getValue();
    }

    public final Workflow$LinkWorkflowStartRequest.a a() {
        Workflow$LinkWorkflowStartRequest.a a10 = Workflow$LinkWorkflowStartRequest.newBuilder().a((Configuration$SDKMetadata) this.f22059j.getValue()).a((Configuration$DeviceMetadata) this.f22058i.getValue());
        String invoke = this.f22056g.invoke();
        if (invoke == null) {
            invoke = "";
        }
        return a10.a(invoke);
    }
}
