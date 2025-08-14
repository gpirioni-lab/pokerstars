package com.pokerstars.mf;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.gson.JsonElement;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

public abstract class j3 extends k3 {

    /* renamed from: c  reason: collision with root package name */
    private final boolean f31244c;

    /* renamed from: d  reason: collision with root package name */
    private final List<String> f31245d;

    /* renamed from: e  reason: collision with root package name */
    private final List<String> f31246e;

    j3(@NonNull String str, boolean z10, @NonNull List<String> list, @NonNull List<String> list2) {
        super(str);
        this.f31244c = z10;
        this.f31245d = list;
        this.f31246e = list2;
    }

    @Nullable
    static j3 h(@NonNull String str, @NonNull JsonElement jsonElement) {
        t3 m10 = t3.m(str, jsonElement);
        if (m10 == null) {
            return r3.m(str, jsonElement);
        }
        return m10;
    }

    public boolean c(@NonNull o3 o3Var) {
        return true;
    }

    public boolean d(@NonNull String str, @NonNull Set<String> set) {
        return true;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public List<String> e(@NonNull String str) {
        return Collections.emptyList();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        j3 j3Var = (j3) obj;
        if (this.f31244c != j3Var.f31244c || !Objects.equals(this.f31245d, j3Var.f31245d) || !Objects.equals(this.f31246e, j3Var.f31246e)) {
            return false;
        }
        return true;
    }

    @NonNull
    public abstract List<String> f();

    @NonNull
    public List<String> g() {
        return this.f31246e;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{Integer.valueOf(super.hashCode()), Boolean.valueOf(this.f31244c), this.f31245d, this.f31246e});
    }

    public abstract void i(@Nullable LinkedHashSet<String> linkedHashSet);
}
