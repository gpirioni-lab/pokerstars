package androidx.core.app;

import android.app.RemoteInput;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public final class j1 {

    /* renamed from: a  reason: collision with root package name */
    private final String f4355a;

    /* renamed from: b  reason: collision with root package name */
    private final CharSequence f4356b;

    /* renamed from: c  reason: collision with root package name */
    private final CharSequence[] f4357c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f4358d;

    /* renamed from: e  reason: collision with root package name */
    private final int f4359e;

    /* renamed from: f  reason: collision with root package name */
    private final Bundle f4360f;

    /* renamed from: g  reason: collision with root package name */
    private final Set<String> f4361g;

    @RequiresApi
    static class a {
        static void a(Object obj, Intent intent, Bundle bundle) {
            RemoteInput.addResultsToIntent((RemoteInput[]) obj, intent, bundle);
        }

        public static RemoteInput b(j1 j1Var) {
            Set<String> d10;
            RemoteInput.Builder addExtras = new RemoteInput.Builder(j1Var.i()).setLabel(j1Var.h()).setChoices(j1Var.e()).setAllowFreeFormInput(j1Var.c()).addExtras(j1Var.g());
            if (Build.VERSION.SDK_INT >= 26 && (d10 = j1Var.d()) != null) {
                for (String d11 : d10) {
                    b.d(addExtras, d11, true);
                }
            }
            if (Build.VERSION.SDK_INT >= 29) {
                c.b(addExtras, j1Var.f());
            }
            return addExtras.build();
        }

        static Bundle c(Intent intent) {
            return RemoteInput.getResultsFromIntent(intent);
        }
    }

    @RequiresApi
    static class b {
        static void a(j1 j1Var, Intent intent, Map<String, Uri> map) {
            RemoteInput.addDataResultToIntent(j1.a(j1Var), intent, map);
        }

        static Set<String> b(Object obj) {
            return ((RemoteInput) obj).getAllowedDataTypes();
        }

        static Map<String, Uri> c(Intent intent, String str) {
            return RemoteInput.getDataResultsFromIntent(intent, str);
        }

        static RemoteInput.Builder d(RemoteInput.Builder builder, String str, boolean z10) {
            return builder.setAllowDataType(str, z10);
        }
    }

    @RequiresApi
    static class c {
        static int a(Object obj) {
            return ((RemoteInput) obj).getEditChoicesBeforeSending();
        }

        static RemoteInput.Builder b(RemoteInput.Builder builder, int i10) {
            return builder.setEditChoicesBeforeSending(i10);
        }
    }

    public static final class d {

        /* renamed from: a  reason: collision with root package name */
        private final String f4362a;

        /* renamed from: b  reason: collision with root package name */
        private final Set<String> f4363b = new HashSet();

        /* renamed from: c  reason: collision with root package name */
        private final Bundle f4364c = new Bundle();

        /* renamed from: d  reason: collision with root package name */
        private CharSequence f4365d;

        /* renamed from: e  reason: collision with root package name */
        private CharSequence[] f4366e;

        /* renamed from: f  reason: collision with root package name */
        private boolean f4367f = true;

        /* renamed from: g  reason: collision with root package name */
        private int f4368g = 0;

        public d(@NonNull String str) {
            if (str != null) {
                this.f4362a = str;
                return;
            }
            throw new IllegalArgumentException("Result key can't be null");
        }

        @NonNull
        public d a(@NonNull Bundle bundle) {
            if (bundle != null) {
                this.f4364c.putAll(bundle);
            }
            return this;
        }

        @NonNull
        public j1 b() {
            return new j1(this.f4362a, this.f4365d, this.f4366e, this.f4367f, this.f4368g, this.f4364c, this.f4363b);
        }

        @NonNull
        public d c(boolean z10) {
            this.f4367f = z10;
            return this;
        }

        @NonNull
        public d d(@Nullable CharSequence[] charSequenceArr) {
            this.f4366e = charSequenceArr;
            return this;
        }

        @NonNull
        public d e(@Nullable CharSequence charSequence) {
            this.f4365d = charSequence;
            return this;
        }
    }

    j1(String str, CharSequence charSequence, CharSequence[] charSequenceArr, boolean z10, int i10, Bundle bundle, Set<String> set) {
        this.f4355a = str;
        this.f4356b = charSequence;
        this.f4357c = charSequenceArr;
        this.f4358d = z10;
        this.f4359e = i10;
        this.f4360f = bundle;
        this.f4361g = set;
        if (f() == 2 && !c()) {
            throw new IllegalArgumentException("setEditChoicesBeforeSending requires setAllowFreeFormInput");
        }
    }

    @RequiresApi
    static RemoteInput a(j1 j1Var) {
        return a.b(j1Var);
    }

    @RequiresApi
    static RemoteInput[] b(j1[] j1VarArr) {
        if (j1VarArr == null) {
            return null;
        }
        RemoteInput[] remoteInputArr = new RemoteInput[j1VarArr.length];
        for (int i10 = 0; i10 < j1VarArr.length; i10++) {
            remoteInputArr[i10] = a(j1VarArr[i10]);
        }
        return remoteInputArr;
    }

    @Nullable
    public static Bundle j(@NonNull Intent intent) {
        return a.c(intent);
    }

    public boolean c() {
        return this.f4358d;
    }

    @Nullable
    public Set<String> d() {
        return this.f4361g;
    }

    @Nullable
    public CharSequence[] e() {
        return this.f4357c;
    }

    public int f() {
        return this.f4359e;
    }

    @NonNull
    public Bundle g() {
        return this.f4360f;
    }

    @Nullable
    public CharSequence h() {
        return this.f4356b;
    }

    @NonNull
    public String i() {
        return this.f4355a;
    }

    public boolean k() {
        if (c() || ((e() != null && e().length != 0) || d() == null || d().isEmpty())) {
            return false;
        }
        return true;
    }
}
