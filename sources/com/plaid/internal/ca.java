package com.plaid.internal;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.d;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public abstract class ca extends d {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public a f21605a = a.C0304a.f21607a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f21606b;

    public static abstract class a {

        /* renamed from: com.plaid.internal.ca$a$a  reason: collision with other inner class name */
        public static final class C0304a extends a {
            @NotNull

            /* renamed from: a  reason: collision with root package name */
            public static final C0304a f21607a = new C0304a();

            public C0304a() {
                super((DefaultConstructorMarker) null);
            }
        }

        public static final class b extends a {
            @NotNull

            /* renamed from: a  reason: collision with root package name */
            public final Intent f21608a;

            public b(@NotNull Intent intent) {
                super((DefaultConstructorMarker) null);
                this.f21608a = intent;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof b) && Intrinsics.a(this.f21608a, ((b) obj).f21608a);
            }

            public int hashCode() {
                return this.f21608a.hashCode();
            }

            @NotNull
            public String toString() {
                StringBuilder a10 = da.a("OnCreate(intent=");
                a10.append(this.f21608a);
                a10.append(')');
                return a10.toString();
            }
        }

        public static final class c extends a {

            /* renamed from: a  reason: collision with root package name */
            public final Intent f21609a;

            public c(Intent intent) {
                super((DefaultConstructorMarker) null);
                this.f21609a = intent;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof c) && Intrinsics.a(this.f21609a, ((c) obj).f21609a);
            }

            public int hashCode() {
                Intent intent = this.f21609a;
                if (intent == null) {
                    return 0;
                }
                return intent.hashCode();
            }

            @NotNull
            public String toString() {
                StringBuilder a10 = da.a("OnNewIntent(intent=");
                a10.append(this.f21609a);
                a10.append(')');
                return a10.toString();
            }
        }

        public a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public abstract void a(Intent intent);

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            this.f21606b = bundle.getBoolean("outOfProcessActivityLaunched", false);
        }
        this.f21605a = new a.b(getIntent());
    }

    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        this.f21605a = new a.c(intent);
    }

    public void onResume() {
        super.onResume();
        a aVar = this.f21605a;
        if (this.f21606b) {
            this.f21606b = false;
            if (Intrinsics.a(aVar, a.C0304a.f21607a)) {
                Intent intent = new Intent();
                intent.putExtra("link_out_of_process_closed_redirect_uri", true);
                aVar = new a.c(intent);
            } else if (aVar instanceof a.b) {
                ((a.b) aVar).f21608a.putExtra("link_out_of_process_closed_redirect_uri", true);
            }
        }
        this.f21605a = a.C0304a.f21607a;
        if (!(aVar instanceof a.C0304a)) {
            if (aVar instanceof a.b) {
                a(((a.b) aVar).f21608a);
            } else if (aVar instanceof a.c) {
                a(((a.c) aVar).f21609a);
            }
        }
    }

    public void onSaveInstanceState(@NotNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("outOfProcessActivityLaunched", this.f21606b);
    }
}
