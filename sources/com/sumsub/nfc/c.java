package com.sumsub.nfc;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentFilter;
import android.nfc.NfcAdapter;
import android.nfc.Tag;
import android.nfc.tech.IsoDep;
import android.os.Build;
import androidx.appcompat.app.d;
import com.google.android.exoplayer2.C;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u0000  2\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0003J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J$\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\b2\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\tJ\u0006\u0010\u0005\u001a\u00020\u0004J\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\fJ\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014R\u0016\u0010\u0018\u001a\u00020\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0017R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0017R\u0016\u0010\u001a\u001a\u00020\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0017R$\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006!"}, d2 = {"Lcom/sumsub/nfc/c;", "", "Landroid/app/Activity;", "activity", "", "a", "c", "b", "Landroidx/appcompat/app/d;", "Lkotlin/Function1;", "Landroid/nfc/tech/IsoDep;", "callback", "Landroid/content/Intent;", "intent", "e", "(Landroid/app/Activity;)V", "d", "Lcom/sumsub/nfc/NfcActivityAttacher;", "Lcom/sumsub/nfc/NfcActivityAttacher;", "attacher", "Landroid/app/Activity;", "attachedActivity", "", "Z", "activityResumed", "actualNfcEnabled", "nfcEnabled", "f", "Lkotlin/jvm/functions/Function1;", "nfcCallback", "<init>", "()V", "g", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class c {
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public static final a f32632g = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final NfcActivityAttacher f32633a = new NfcActivityAttacher(this);

    /* renamed from: b  reason: collision with root package name */
    private Activity f32634b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f32635c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f32636d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f32637e;

    /* renamed from: f  reason: collision with root package name */
    private Function1<? super IsoDep, Unit> f32638f;

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\b"}, d2 = {"Lcom/sumsub/nfc/c$a;", "", "", "IsoDepTechnologyTag", "Ljava/lang/String;", "TAG", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final void b(Activity activity) {
        b bVar = b.f32631a;
        b.a(bVar, "NfcManager", "disableNfc", (Exception) null, 4, (Object) null);
        if (!this.f32636d) {
            b.a(bVar, "NfcManager", "NFC already disabled, ignoring", (Exception) null, 4, (Object) null);
            return;
        }
        try {
            NfcAdapter defaultAdapter = NfcAdapter.getDefaultAdapter(activity);
            if (defaultAdapter != null) {
                defaultAdapter.disableForegroundDispatch(activity);
                b.a(bVar, "NfcManager", "NFC disabled", (Exception) null, 4, (Object) null);
                return;
            }
            b.a(bVar, "NfcManager", "NfcAdapter is null", (Exception) null, 4, (Object) null);
        } catch (Exception e10) {
            b.f32631a.a("NfcManager", "Failed to disable NFC", e10);
        }
    }

    @SuppressLint({"UnspecifiedImmutableFlag"})
    private final void c(Activity activity) {
        PendingIntent pendingIntent;
        b bVar = b.f32631a;
        b.a(bVar, "NfcManager", "enableNfc", (Exception) null, 4, (Object) null);
        if (this.f32636d) {
            b.a(bVar, "NfcManager", "NFC already enabled, ignoring", (Exception) null, 4, (Object) null);
            return;
        }
        NfcAdapter defaultAdapter = NfcAdapter.getDefaultAdapter(activity);
        if (defaultAdapter != null) {
            Intent intent = new Intent(activity, activity.getClass());
            intent.setFlags(536870912);
            if (Build.VERSION.SDK_INT >= 31) {
                pendingIntent = PendingIntent.getActivity(activity, 0, intent, 167772160);
            } else {
                pendingIntent = PendingIntent.getActivity(activity, 0, intent, C.BUFFER_FLAG_FIRST_SAMPLE);
            }
            try {
                defaultAdapter.enableForegroundDispatch(activity, pendingIntent, (IntentFilter[]) null, new String[][]{new String[]{"android.nfc.tech.IsoDep"}});
                b.a(bVar, "NfcManager", "NFC enabled", (Exception) null, 4, (Object) null);
            } catch (Exception e10) {
                b.f32631a.a("NfcManager", "Failed to enable NFC", e10);
            }
        } else {
            b.a(bVar, "NfcManager", "NfcAdapter is null", (Exception) null, 4, (Object) null);
        }
    }

    public final void a(@NotNull d dVar, Function1<? super IsoDep, Unit> function1) {
        this.f32638f = function1;
        this.f32637e = true;
        this.f32633a.a(dVar);
    }

    public final void d(@NotNull Activity activity) {
        b.a(b.f32631a, "NfcManager", "onActivityPause", (Exception) null, 4, (Object) null);
        this.f32634b = null;
        this.f32635c = false;
        a(activity);
    }

    public final void e(@NotNull Activity activity) {
        b.a(b.f32631a, "NfcManager", "onActivityResume", (Exception) null, 4, (Object) null);
        this.f32634b = activity;
        this.f32635c = true;
        a(activity);
    }

    public final void a() {
        this.f32638f = null;
        this.f32637e = false;
        this.f32633a.a();
    }

    public final void a(Intent intent) {
        String[] techList;
        if (this.f32637e) {
            if (Intrinsics.a("android.nfc.action.TECH_DISCOVERED", intent != null ? intent.getAction() : null)) {
                b bVar = b.f32631a;
                b.a(bVar, "NfcManager", "onNewIntent:" + intent, (Exception) null, 4, (Object) null);
                Tag tag = (Tag) intent.getParcelableExtra("android.nfc.extra.TAG");
                boolean z10 = true;
                if (tag == null || (techList = tag.getTechList()) == null || !m.z(techList, "android.nfc.tech.IsoDep")) {
                    z10 = false;
                }
                if (z10) {
                    IsoDep isoDep = IsoDep.get(tag);
                    b.a(bVar, "NfcManager", "Got IsoDep in onNewIntent", (Exception) null, 4, (Object) null);
                    Function1<? super IsoDep, Unit> function1 = this.f32638f;
                    if (function1 != null) {
                        function1.invoke(isoDep);
                    }
                }
            }
        }
    }

    private final void a(Activity activity) {
        if (!this.f32635c || !this.f32637e) {
            b(activity);
            this.f32636d = false;
            return;
        }
        c(activity);
        this.f32636d = true;
    }
}
