package com.plaid.internal;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.camera.view.h;
import androidx.core.content.FileProvider;
import b0.a;
import b0.i;
import com.plaid.internal.xd;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class of extends a<Unit, Uri> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final ec f23005a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final i f23006b = new i();
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public AtomicReference<Uri> f23007c = new AtomicReference<>();

    public of(@NotNull ec ecVar) {
        this.f23005a = ecVar;
    }

    public Intent createIntent(Context context, Object obj) {
        Uri uri;
        Unit unit = (Unit) obj;
        try {
            uri = FileProvider.getUriForFile(context, Intrinsics.i(context.getPackageName(), ".com.plaid.link.internal.PlaidFileProvider"), (File) j.b((CoroutineContext) null, new nf(this, (d<? super nf>) null), 1, (Object) null));
        } catch (IOException e10) {
            xd.a.a(xd.f23627a, (Throwable) e10, "Unable to create file", false, 4);
            uri = Uri.EMPTY;
        }
        if (h.a(this.f23007c, (Object) null, uri)) {
            xd.a.b(xd.f23627a, "Result URI was already set", false, 2);
        }
        Intent a10 = this.f23006b.createIntent(context, uri);
        a10.addFlags(2);
        return a10;
    }

    public a.C0117a getSynchronousResult(Context context, Object obj) {
        Unit unit = (Unit) obj;
        return null;
    }

    public Object parseResult(int i10, Intent intent) {
        if (i10 != -1) {
            return Uri.EMPTY;
        }
        Uri andSet = this.f23007c.getAndSet((Object) null);
        if (andSet != null) {
            return andSet;
        }
        xd.a.b(xd.f23627a, "Result URI should not be null", false, 2);
        return Uri.EMPTY;
    }
}
