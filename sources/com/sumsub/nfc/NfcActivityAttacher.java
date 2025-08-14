package com.sumsub.nfc;

import android.app.Activity;
import androidx.appcompat.app.d;
import androidx.lifecycle.f;
import androidx.lifecycle.g;
import androidx.lifecycle.m;
import androidx.lifecycle.v;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 \u00132\u00020\u0001:\u0002\u0005\u0014B\u000f\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0005\u001a\u00020\u0004R\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0007R\u0018\u0010\f\u001a\u00060\tR\u00020\u00008\u0002X\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0015"}, d2 = {"Lcom/sumsub/nfc/NfcActivityAttacher;", "", "Landroidx/appcompat/app/d;", "activity", "", "a", "Lcom/sumsub/nfc/c;", "Lcom/sumsub/nfc/c;", "nfcReader", "Lcom/sumsub/nfc/NfcActivityAttacher$Observer;", "b", "Lcom/sumsub/nfc/NfcActivityAttacher$Observer;", "observer", "Ljava/lang/ref/WeakReference;", "c", "Ljava/lang/ref/WeakReference;", "attachedActivityRef", "<init>", "(Lcom/sumsub/nfc/c;)V", "d", "Observer", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class NfcActivityAttacher {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static final a f32622d = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final c f32623a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Observer f32624b = new Observer();

    /* renamed from: c  reason: collision with root package name */
    private WeakReference<d> f32625c;

    @Metadata(bv = {}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/sumsub/nfc/NfcActivityAttacher$Observer;", "Landroidx/lifecycle/g;", "Landroidx/lifecycle/v;", "owner", "", "onResume", "onPause", "onDestroy", "<init>", "(Lcom/sumsub/nfc/NfcActivityAttacher;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    private final class Observer implements g {
        public Observer() {
        }

        public /* synthetic */ void onCreate(v vVar) {
            f.a(this, vVar);
        }

        public void onDestroy(@NotNull v vVar) {
            b.a(b.f32631a, "NfcActivityAttacher", "LifecycleObserver onDestroy", (Exception) null, 4, (Object) null);
            NfcActivityAttacher.this.a();
        }

        public void onPause(@NotNull v vVar) {
            b.a(b.f32631a, "NfcActivityAttacher", "LifecycleObserver onPause", (Exception) null, 4, (Object) null);
            NfcActivityAttacher.this.f32623a.d((Activity) vVar);
        }

        public void onResume(@NotNull v vVar) {
            b.a(b.f32631a, "NfcActivityAttacher", "LifecycleObserver onResume", (Exception) null, 4, (Object) null);
            NfcActivityAttacher.this.f32623a.e((Activity) vVar);
        }

        public /* synthetic */ void onStart(v vVar) {
            f.e(this, vVar);
        }

        public /* synthetic */ void onStop(v vVar) {
            f.f(this, vVar);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/sumsub/nfc/NfcActivityAttacher$a;", "", "", "TAG", "Ljava/lang/String;", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public NfcActivityAttacher(@NotNull c cVar) {
        this.f32623a = cVar;
    }

    public final void a(@NotNull d dVar) {
        if (this.f32625c == null) {
            this.f32625c = new WeakReference<>(dVar);
            dVar.getLifecycle().a(this.f32624b);
            b bVar = b.f32631a;
            b.a(bVar, "NfcActivityAttacher", "Attached to " + dVar, (Exception) null, 4, (Object) null);
            if (dVar.getLifecycle().b() == m.b.RESUMED) {
                b.a(bVar, "NfcActivityAttacher", "onActivityResume on attach", (Exception) null, 4, (Object) null);
                this.f32623a.e(dVar);
                return;
            }
            return;
        }
        throw new IllegalStateException("Can't attach activity twice");
    }

    public final void a() {
        WeakReference<d> weakReference = this.f32625c;
        d dVar = weakReference != null ? weakReference.get() : null;
        if (weakReference == null || dVar == null) {
            b.a(b.f32631a, "NfcActivityAttacher", "Detach called but attachedActivity is null", (Exception) null, 4, (Object) null);
            return;
        }
        b bVar = b.f32631a;
        b.a(bVar, "NfcActivityAttacher", "Detached from " + dVar, (Exception) null, 4, (Object) null);
        dVar.getLifecycle().d(this.f32624b);
        this.f32625c = null;
        if (dVar.getLifecycle().b() == m.b.RESUMED) {
            b.a(bVar, "NfcActivityAttacher", "onActivityPause on detach", (Exception) null, 4, (Object) null);
            this.f32623a.d(dVar);
        }
    }
}
