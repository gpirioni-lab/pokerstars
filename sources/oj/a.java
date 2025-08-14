package oj;

import androidx.annotation.NonNull;
import bj.s;
import java.util.ArrayList;
import java.util.List;

class a {

    /* renamed from: a  reason: collision with root package name */
    private final List<no.a> f39409a = new ArrayList(2);

    /* renamed from: b  reason: collision with root package name */
    private boolean f39410b;

    a() {
    }

    private void c() {
        if (this.f39410b) {
            throw new IllegalStateException("SimpleExtBuilder is already built, do not mutate SimpleExtPlugin after configuration is finished");
        }
    }

    /* access modifiers changed from: package-private */
    public void a(int i10, char c10, char c11, @NonNull s sVar) {
        c();
        this.f39409a.add(new b(c10, c11, i10, sVar));
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public List<no.a> b() {
        c();
        this.f39410b = true;
        return this.f39409a;
    }
}
