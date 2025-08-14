package com.pokerstars.casinog.activities;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.pokerstars.casinog.fragments.kb;
import com.pokerstars.mpbba.api.components.MessageBoxFragment;
import com.pokerstars.mpbba.impl.utils.Notifications;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ld.f0;
import org.jetbrains.annotations.NotNull;

public final class ActivityExternalHolder extends androidx.appcompat.app.d {
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    public static final a f23710k = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    public static Map<String, Object> f23711l = new LinkedHashMap();

    /* renamed from: f  reason: collision with root package name */
    private androidx.appcompat.app.c f23712f;

    /* renamed from: g  reason: collision with root package name */
    private Fragment f23713g;

    /* renamed from: h  reason: collision with root package name */
    private String f23714h = "";

    /* renamed from: i  reason: collision with root package name */
    private Notifications.NotificationType f23715i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final Notifications.Listener f23716j = new md.b(this);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void b(a aVar, String str, String str2, boolean z10, ArrayList arrayList, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = f0.A0().getAppName();
            }
            if ((i10 & 4) != 0) {
                z10 = true;
            }
            if ((i10 & 8) != 0) {
                arrayList = new ArrayList();
            }
            aVar.a(str, str2, z10, arrayList);
        }

        public final void a(@NotNull String str, @NotNull String str2, boolean z10, @NotNull ArrayList<b> arrayList) {
            c().clear();
            c().put("TITLE", str);
            c().put("TEXT", str2);
            c().put("CANCELABLE", Boolean.valueOf(z10));
            int i10 = 0;
            for (T next : arrayList) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    r.t();
                }
                b bVar = (b) next;
                if (i10 == 0) {
                    a aVar = ActivityExternalHolder.f23710k;
                    aVar.c().put("ACTION1TEXT", bVar.c());
                    aVar.c().put("ACTION1", bVar.b());
                } else if (i10 != 1) {
                    a aVar2 = ActivityExternalHolder.f23710k;
                    aVar2.c().put("ACTION3TEXT", bVar.c());
                    aVar2.c().put("ACTION3", bVar.b());
                } else {
                    a aVar3 = ActivityExternalHolder.f23710k;
                    aVar3.c().put("ACTION2TEXT", bVar.c());
                    aVar3.c().put("ACTION2", bVar.b());
                }
                i10 = i11;
            }
        }

        @NotNull
        public final Map<String, Object> c() {
            return ActivityExternalHolder.f23711l;
        }
    }

    public static final class b {
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        public static final a f23717c = new a((DefaultConstructorMarker) null);
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final String f23718a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final DialogInterface.OnClickListener f23719b;

        public static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* access modifiers changed from: private */
            public static final void c(MessageBoxFragment.AlertScreenButton alertScreenButton, DialogInterface dialogInterface, int i10) {
                alertScreenButton.getAction();
            }

            @NotNull
            public final b b(@NotNull MessageBoxFragment.AlertScreenButton alertScreenButton) {
                return new b(alertScreenButton.getText(), new md.c(alertScreenButton));
            }

            @NotNull
            public final ArrayList<b> d(@NotNull List<? extends MessageBoxFragment.AlertScreenButton> list) {
                ArrayList<b> arrayList = new ArrayList<>();
                for (MessageBoxFragment.AlertScreenButton b10 : list) {
                    arrayList.add(b.f23717c.b(b10));
                }
                return arrayList;
            }
        }

        public b(@NotNull String str, @NotNull DialogInterface.OnClickListener onClickListener) {
            this.f23718a = str;
            this.f23719b = onClickListener;
        }

        @NotNull
        public static final ArrayList<b> a(@NotNull List<? extends MessageBoxFragment.AlertScreenButton> list) {
            return f23717c.d(list);
        }

        @NotNull
        public final DialogInterface.OnClickListener b() {
            return this.f23719b;
        }

        @NotNull
        public final String c() {
            return this.f23718a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.a(this.f23718a, bVar.f23718a) && Intrinsics.a(this.f23719b, bVar.f23719b);
        }

        public int hashCode() {
            return (this.f23718a.hashCode() * 31) + this.f23719b.hashCode();
        }

        @NotNull
        public String toString() {
            String str = this.f23718a;
            DialogInterface.OnClickListener onClickListener = this.f23719b;
            return "DialogButton(text=" + str + ", action=" + onClickListener + ")";
        }
    }

    public enum c {
        EXTERNAL_ACTIVITY_HOLDER,
        PLAID,
        ANY
    }

    public enum d {
        RECONNECTING,
        FRAGMENT_PROPERTY,
        DIALOG_PROPERTY
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v3, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v2, resolved type: android.content.DialogInterface$OnClickListener} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final androidx.appcompat.app.c B() {
        /*
            r12 = this;
            androidx.appcompat.app.c$a r0 = new androidx.appcompat.app.c$a
            r0.<init>(r12)
            java.util.Map<java.lang.String, java.lang.Object> r1 = f23711l
            java.lang.String r2 = "TITLE"
            java.lang.Object r1 = r1.get(r2)
            boolean r2 = r1 instanceof java.lang.String
            r3 = 0
            if (r2 == 0) goto L_0x0015
            java.lang.String r1 = (java.lang.String) r1
            goto L_0x0016
        L_0x0015:
            r1 = r3
        L_0x0016:
            java.util.Map<java.lang.String, java.lang.Object> r2 = f23711l
            java.lang.String r4 = "TEXT"
            java.lang.Object r2 = r2.get(r4)
            boolean r4 = r2 instanceof java.lang.String
            if (r4 == 0) goto L_0x0025
            java.lang.String r2 = (java.lang.String) r2
            goto L_0x0026
        L_0x0025:
            r2 = r3
        L_0x0026:
            java.util.Map<java.lang.String, java.lang.Object> r4 = f23711l
            java.lang.String r5 = "CANCELABLE"
            java.lang.Object r4 = r4.get(r5)
            boolean r5 = r4 instanceof java.lang.Boolean
            if (r5 == 0) goto L_0x0035
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            goto L_0x0036
        L_0x0035:
            r4 = r3
        L_0x0036:
            if (r4 == 0) goto L_0x003d
            boolean r4 = r4.booleanValue()
            goto L_0x003e
        L_0x003d:
            r4 = 1
        L_0x003e:
            java.util.Map<java.lang.String, java.lang.Object> r5 = f23711l
            java.lang.String r6 = "ACTION1TEXT"
            java.lang.Object r5 = r5.get(r6)
            boolean r6 = r5 instanceof java.lang.String
            if (r6 == 0) goto L_0x004d
            java.lang.String r5 = (java.lang.String) r5
            goto L_0x004e
        L_0x004d:
            r5 = r3
        L_0x004e:
            if (r5 != 0) goto L_0x0056
            java.lang.String r5 = "TXTCLI_OK"
            java.lang.String r5 = com.pokerstars.mpsrv.Translation.translate(r5)
        L_0x0056:
            java.util.Map<java.lang.String, java.lang.Object> r6 = f23711l
            java.lang.String r7 = "ACTION2TEXT"
            java.lang.Object r6 = r6.get(r7)
            boolean r7 = r6 instanceof java.lang.String
            if (r7 == 0) goto L_0x0065
            java.lang.String r6 = (java.lang.String) r6
            goto L_0x0066
        L_0x0065:
            r6 = r3
        L_0x0066:
            java.util.Map<java.lang.String, java.lang.Object> r7 = f23711l
            java.lang.String r8 = "ACTION1"
            java.lang.Object r7 = r7.get(r8)
            boolean r8 = r7 instanceof android.content.DialogInterface.OnClickListener
            if (r8 == 0) goto L_0x0075
            android.content.DialogInterface$OnClickListener r7 = (android.content.DialogInterface.OnClickListener) r7
            goto L_0x0076
        L_0x0075:
            r7 = r3
        L_0x0076:
            java.util.Map<java.lang.String, java.lang.Object> r8 = f23711l
            java.lang.String r9 = "ACTION2"
            java.lang.Object r8 = r8.get(r9)
            boolean r9 = r8 instanceof android.content.DialogInterface.OnClickListener
            if (r9 == 0) goto L_0x0085
            android.content.DialogInterface$OnClickListener r8 = (android.content.DialogInterface.OnClickListener) r8
            goto L_0x0086
        L_0x0085:
            r8 = r3
        L_0x0086:
            java.util.Map<java.lang.String, java.lang.Object> r9 = f23711l
            java.lang.String r10 = "ACTION3TEXT"
            java.lang.Object r9 = r9.get(r10)
            boolean r10 = r9 instanceof java.lang.String
            if (r10 == 0) goto L_0x0095
            java.lang.String r9 = (java.lang.String) r9
            goto L_0x0096
        L_0x0095:
            r9 = r3
        L_0x0096:
            java.util.Map<java.lang.String, java.lang.Object> r10 = f23711l
            java.lang.String r11 = "ACTION3"
            java.lang.Object r10 = r10.get(r11)
            boolean r11 = r10 instanceof android.content.DialogInterface.OnClickListener
            if (r11 == 0) goto L_0x00a5
            r3 = r10
            android.content.DialogInterface$OnClickListener r3 = (android.content.DialogInterface.OnClickListener) r3
        L_0x00a5:
            androidx.appcompat.app.c$a r1 = r0.setTitle((java.lang.CharSequence) r1)
            androidx.appcompat.app.c$a r1 = r1.setMessage((java.lang.CharSequence) r2)
            androidx.appcompat.app.c$a r1 = r1.setCancelable(r4)
            androidx.appcompat.app.c$a r1 = r1.setPositiveButton((java.lang.CharSequence) r5, (android.content.DialogInterface.OnClickListener) r7)
            androidx.appcompat.app.c$a r1 = r1.setNegativeButton((java.lang.CharSequence) r6, (android.content.DialogInterface.OnClickListener) r8)
            androidx.appcompat.app.c$a r1 = r1.setNeutralButton((java.lang.CharSequence) r9, (android.content.DialogInterface.OnClickListener) r3)
            md.a r2 = new md.a
            r2.<init>(r12)
            r1.setOnDismissListener(r2)
            androidx.appcompat.app.c r0 = r0.show()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.casinog.activities.ActivityExternalHolder.B():androidx.appcompat.app.c");
    }

    /* access modifiers changed from: private */
    public static final void C(ActivityExternalHolder activityExternalHolder, DialogInterface dialogInterface) {
        if (activityExternalHolder.f23713g == null) {
            activityExternalHolder.finish();
        }
    }

    private final void D() {
        this.f23715i = x(this.f23714h);
        this.f23713g = w(this.f23714h);
        Notifications.NotificationType notificationType = this.f23715i;
        if (notificationType != null) {
            Notifications.addListener(notificationType, this.f23716j);
        }
        Fragment fragment = this.f23713g;
        if (fragment != null) {
            androidx.appcompat.app.c cVar = this.f23712f;
            if (cVar != null) {
                cVar.hide();
            }
            getSupportFragmentManager().q().b(16908290, fragment).j();
        } else if (!f23711l.isEmpty()) {
            this.f23712f = B();
        }
    }

    public static final void v(@NotNull String str, @NotNull String str2, boolean z10, @NotNull ArrayList<b> arrayList) {
        f23710k.a(str, str2, z10, arrayList);
    }

    private final Fragment w(String str) {
        if (Intrinsics.a(str, "RECONNECTING")) {
            return new kb();
        }
        Intrinsics.a(str, "DIALOG_PROPERTY");
        return null;
    }

    private final Notifications.NotificationType x(String str) {
        if (Intrinsics.a(str, "RECONNECTING")) {
            return Notifications.NotificationType.CONNECTION_STATE_CHANGE;
        }
        return null;
    }

    /* access modifiers changed from: private */
    public static final void y(ActivityExternalHolder activityExternalHolder, Bundle bundle, Fragment fragment) {
        if (activityExternalHolder.f23712f != null) {
            activityExternalHolder.z();
        } else {
            activityExternalHolder.finish();
        }
    }

    private final void z() {
        Fragment fragment = this.f23713g;
        if (fragment != null) {
            getSupportFragmentManager().q().p(fragment).j();
            this.f23713g = null;
            androidx.appcompat.app.c cVar = this.f23712f;
            if (cVar != null) {
                cVar.show();
            }
        }
    }

    public final void A(@NotNull d dVar) {
        this.f23714h = dVar.name();
        D();
    }

    public void onBackPressed() {
        if (Intrinsics.a(this.f23714h, "FRAGMENT_PROPERTY")) {
            super.onBackPressed();
        }
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        String str;
        Bundle extras;
        super.onCreate(bundle);
        try {
            Intent intent = getIntent();
            if (intent == null || (extras = intent.getExtras()) == null) {
                str = null;
            } else {
                str = extras.getString("ARG_SCREEN_NAME");
            }
            this.f23714h = str;
        } catch (Throwable th2) {
            f0.A0().onReportError("ActivityExternalHolder.onCreate() failed getting screenName", th2);
        }
        D();
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        Notifications.NotificationType notificationType = this.f23715i;
        if (notificationType != null) {
            Notifications.removeListener(notificationType, this.f23716j);
        }
        f23711l.clear();
        androidx.appcompat.app.c cVar = this.f23712f;
        if (cVar != null) {
            cVar.dismiss();
        }
        this.f23712f = null;
        super.onDestroy();
    }

    /* access modifiers changed from: protected */
    public void onPause() {
        overridePendingTransition(0, 0);
        super.onPause();
    }
}
