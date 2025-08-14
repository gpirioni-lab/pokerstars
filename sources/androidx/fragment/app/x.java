package androidx.fragment.app;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.b;
import androidx.core.content.a;
import androidx.core.util.i;
import java.io.FileDescriptor;
import java.io.PrintWriter;

public abstract class x<E> extends u {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final Activity f5834a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final Context f5835b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    private final Handler f5836c;

    /* renamed from: d  reason: collision with root package name */
    private final int f5837d;

    /* renamed from: e  reason: collision with root package name */
    final FragmentManager f5838e;

    x(@NonNull s sVar) {
        this(sVar, sVar, new Handler(), 0);
    }

    @Nullable
    public View c(int i10) {
        return null;
    }

    public boolean d() {
        return true;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public Activity e() {
        return this.f5834a;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public Context f() {
        return this.f5835b;
    }

    @NonNull
    public Handler g() {
        return this.f5836c;
    }

    public void h(@NonNull String str, @Nullable FileDescriptor fileDescriptor, @NonNull PrintWriter printWriter, @Nullable String[] strArr) {
    }

    @Nullable
    public abstract E i();

    @NonNull
    public LayoutInflater j() {
        return LayoutInflater.from(this.f5835b);
    }

    @Deprecated
    public void k(@NonNull Fragment fragment, @NonNull String[] strArr, int i10) {
    }

    public boolean l(@NonNull String str) {
        return false;
    }

    public void m(@NonNull Fragment fragment, @NonNull Intent intent, int i10, @Nullable Bundle bundle) {
        if (i10 == -1) {
            a.startActivity(this.f5835b, intent, bundle);
            return;
        }
        throw new IllegalStateException("Starting activity with a requestCode requires a FragmentActivity host");
    }

    @Deprecated
    public void n(@NonNull Fragment fragment, @NonNull IntentSender intentSender, int i10, @Nullable Intent intent, int i11, int i12, int i13, @Nullable Bundle bundle) throws IntentSender.SendIntentException {
        if (i10 == -1) {
            b.l(this.f5834a, intentSender, i10, intent, i11, i12, i13, bundle);
        } else {
            throw new IllegalStateException("Starting intent sender with a requestCode requires a FragmentActivity host");
        }
    }

    public void o() {
    }

    x(@Nullable Activity activity, @NonNull Context context, @NonNull Handler handler, int i10) {
        this.f5838e = new i0();
        this.f5834a = activity;
        this.f5835b = (Context) i.h(context, "context == null");
        this.f5836c = (Handler) i.h(handler, "handler == null");
        this.f5837d = i10;
    }
}
