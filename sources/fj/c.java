package fj;

import androidx.annotation.NonNull;

public class c {

    /* renamed from: a  reason: collision with root package name */
    private String f38420a;

    /* renamed from: b  reason: collision with root package name */
    private String f38421b;

    c() {
    }

    @NonNull
    public String a() {
        return this.f38420a;
    }

    /* access modifiers changed from: package-private */
    public void b(@NonNull String str, @NonNull String str2) {
        this.f38420a = str;
        this.f38421b = str2;
    }

    @NonNull
    public String c() {
        return this.f38421b;
    }

    public String toString() {
        return "CssProperty{key='" + this.f38420a + '\'' + ", value='" + this.f38421b + '\'' + '}';
    }
}
