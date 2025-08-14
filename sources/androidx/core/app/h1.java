package androidx.core.app;

import android.app.Person;
import android.graphics.drawable.Icon;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.graphics.drawable.IconCompat;

public class h1 {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    CharSequence f4341a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    IconCompat f4342b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    String f4343c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    String f4344d;

    /* renamed from: e  reason: collision with root package name */
    boolean f4345e;

    /* renamed from: f  reason: collision with root package name */
    boolean f4346f;

    @RequiresApi
    static class a {
        static h1 a(Person person) {
            IconCompat iconCompat;
            b f10 = new b().f(person.getName());
            if (person.getIcon() != null) {
                iconCompat = IconCompat.b(person.getIcon());
            } else {
                iconCompat = null;
            }
            return f10.c(iconCompat).g(person.getUri()).e(person.getKey()).b(person.isBot()).d(person.isImportant()).a();
        }

        static Person b(h1 h1Var) {
            Icon icon;
            Person.Builder name = new Person.Builder().setName(h1Var.c());
            if (h1Var.a() != null) {
                icon = h1Var.a().r();
            } else {
                icon = null;
            }
            return name.setIcon(icon).setUri(h1Var.d()).setKey(h1Var.b()).setBot(h1Var.e()).setImportant(h1Var.f()).build();
        }
    }

    public static class b {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        CharSequence f4347a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        IconCompat f4348b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        String f4349c;
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        String f4350d;

        /* renamed from: e  reason: collision with root package name */
        boolean f4351e;

        /* renamed from: f  reason: collision with root package name */
        boolean f4352f;

        @NonNull
        public h1 a() {
            return new h1(this);
        }

        @NonNull
        public b b(boolean z10) {
            this.f4351e = z10;
            return this;
        }

        @NonNull
        public b c(@Nullable IconCompat iconCompat) {
            this.f4348b = iconCompat;
            return this;
        }

        @NonNull
        public b d(boolean z10) {
            this.f4352f = z10;
            return this;
        }

        @NonNull
        public b e(@Nullable String str) {
            this.f4350d = str;
            return this;
        }

        @NonNull
        public b f(@Nullable CharSequence charSequence) {
            this.f4347a = charSequence;
            return this;
        }

        @NonNull
        public b g(@Nullable String str) {
            this.f4349c = str;
            return this;
        }
    }

    h1(b bVar) {
        this.f4341a = bVar.f4347a;
        this.f4342b = bVar.f4348b;
        this.f4343c = bVar.f4349c;
        this.f4344d = bVar.f4350d;
        this.f4345e = bVar.f4351e;
        this.f4346f = bVar.f4352f;
    }

    @Nullable
    public IconCompat a() {
        return this.f4342b;
    }

    @Nullable
    public String b() {
        return this.f4344d;
    }

    @Nullable
    public CharSequence c() {
        return this.f4341a;
    }

    @Nullable
    public String d() {
        return this.f4343c;
    }

    public boolean e() {
        return this.f4345e;
    }

    public boolean f() {
        return this.f4346f;
    }

    @NonNull
    public String g() {
        String str = this.f4343c;
        if (str != null) {
            return str;
        }
        if (this.f4341a == null) {
            return "";
        }
        return "name:" + this.f4341a;
    }

    @RequiresApi
    @NonNull
    public Person h() {
        return a.b(this);
    }
}
