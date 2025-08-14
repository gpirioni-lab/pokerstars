package com.sumsub.sns.presentation.screen.intro;

import android.os.Bundle;
import androidx.lifecycle.n0;
import androidx.lifecycle.u0;
import b3.d;
import com.sumsub.sns.core.presentation.intro.SNSIntro;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00182\u00020\u0001:\u0001\rB#\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u000f\u001a\u00020\f\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0016\u0010\u0017J7\u0010\n\u001a\u00028\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u00108\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0019"}, d2 = {"Lcom/sumsub/sns/presentation/screen/intro/c;", "Landroidx/lifecycle/a;", "Landroidx/lifecycle/u0;", "T", "", "key", "Ljava/lang/Class;", "modelClass", "Landroidx/lifecycle/n0;", "state", "create", "(Ljava/lang/String;Ljava/lang/Class;Landroidx/lifecycle/n0;)Landroidx/lifecycle/u0;", "Lcom/sumsub/sns/core/a;", "a", "Lcom/sumsub/sns/core/a;", "serviceLocator", "Landroid/os/Bundle;", "b", "Landroid/os/Bundle;", "args", "Lb3/d;", "owner", "<init>", "(Lb3/d;Lcom/sumsub/sns/core/a;Landroid/os/Bundle;)V", "c", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
public final class c extends androidx.lifecycle.a {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final a f35294c = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final com.sumsub.sns.core.a f35295a;

    /* renamed from: b  reason: collision with root package name */
    private final Bundle f35296b;

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/presentation/screen/intro/c$a;", "", "", "ARG_PARAM_INTRO", "Ljava/lang/String;", "<init>", "()V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public c(@NotNull d dVar, @NotNull com.sumsub.sns.core.a aVar, Bundle bundle) {
        super(dVar, bundle);
        this.f35295a = aVar;
        this.f35296b = bundle;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public <T extends u0> T create(@NotNull String str, @NotNull Class<T> cls, @NotNull n0 n0Var) {
        SNSIntro sNSIntro;
        Bundle bundle = this.f35296b;
        if (bundle != null) {
            sNSIntro = (SNSIntro) bundle.getParcelable("arg_param_intro");
        } else {
            sNSIntro = null;
        }
        return new b(sNSIntro, this.f35295a.k(), this.f35295a.m(), this.f35295a.n());
    }
}
