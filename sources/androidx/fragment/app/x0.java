package androidx.fragment.app;

import androidx.lifecycle.a1;
import androidx.lifecycle.b1;
import androidx.lifecycle.u0;
import androidx.lifecycle.w0;
import androidx.lifecycle.x0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import kotlin.reflect.d;
import org.jetbrains.annotations.NotNull;
import sk.m;

public final class x0 {

    static final class a extends t implements Function0<o2.a> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ Fragment f5839l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(Fragment fragment) {
            super(0);
            this.f5839l = fragment;
        }

        @NotNull
        /* renamed from: b */
        public final o2.a invoke() {
            return this.f5839l.getDefaultViewModelCreationExtras();
        }
    }

    static final class b extends t implements Function0<x0.b> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ Fragment f5840l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(Fragment fragment) {
            super(0);
            this.f5840l = fragment;
        }

        @NotNull
        public final x0.b invoke() {
            return this.f5840l.getDefaultViewModelProviderFactory();
        }
    }

    @NotNull
    public static final <VM extends u0> m<VM> c(@NotNull Fragment fragment, @NotNull d<VM> dVar, @NotNull Function0<? extends a1> function0, @NotNull Function0<? extends o2.a> function02, Function0<? extends x0.b> function03) {
        if (function03 == null) {
            function03 = new b(fragment);
        }
        return new w0(dVar, function0, function03, function02);
    }

    /* access modifiers changed from: private */
    public static final b1 d(m<? extends b1> mVar) {
        return (b1) mVar.getValue();
    }
}
