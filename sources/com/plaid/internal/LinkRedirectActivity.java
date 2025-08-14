package com.plaid.internal;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.appcompat.app.d;
import androidx.lifecycle.a1;
import androidx.lifecycle.v0;
import androidx.lifecycle.w0;
import androidx.lifecycle.x0;
import com.plaid.internal.le;
import com.plaid.link.Plaid;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.t;
import ln.o0;
import ln.y1;
import org.jetbrains.annotations.NotNull;
import sk.m;

@Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/plaid/internal/LinkRedirectActivity;", "Landroidx/appcompat/app/d;", "<init>", "()V", "link-sdk_release"}, k = 1, mv = {1, 6, 0})
public final class LinkRedirectActivity extends d {

    /* renamed from: b  reason: collision with root package name */
    public static final /* synthetic */ int f21443b = 0;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final m f21444a = new w0(n0.b(f8.class), new a(this), new b(this));

    public static final class a extends t implements Function0<a1> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ ComponentActivity f21445a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(ComponentActivity componentActivity) {
            super(0);
            this.f21445a = componentActivity;
        }

        public Object invoke() {
            return this.f21445a.getViewModelStore();
        }
    }

    public static final class b extends t implements Function0<x0.b> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ LinkRedirectActivity f21446a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(LinkRedirectActivity linkRedirectActivity) {
            super(0);
            this.f21446a = linkRedirectActivity;
        }

        public Object invoke() {
            LinkRedirectActivity linkRedirectActivity = this.f21446a;
            int i10 = LinkRedirectActivity.f21443b;
            linkRedirectActivity.getClass();
            return new g8(Plaid.INSTANCE.providePlaidComponent$link_sdk_release(linkRedirectActivity.getApplication()));
        }
    }

    public void onCreate(Bundle bundle) {
        le leVar;
        le leVar2;
        super.onCreate(bundle);
        f8 f8Var = (f8) this.f21444a.getValue();
        Intent intent = getIntent();
        f8Var.getClass();
        Uri data = intent.getData();
        if (data == null) {
            leVar = new le.d(new IllegalStateException("Redirect with no oauth state provided"));
        } else {
            if (Intrinsics.a(data.getHost(), "complete")) {
                leVar2 = new le.b(data.toString());
            } else {
                leVar2 = new le.a(data.toString());
            }
            leVar = leVar2;
        }
        y1 unused = k.d(v0.a(f8Var), (CoroutineContext) null, (o0) null, new e8(this, leVar, (kotlin.coroutines.d<? super e8>) null), 3, (Object) null);
        finish();
    }
}
