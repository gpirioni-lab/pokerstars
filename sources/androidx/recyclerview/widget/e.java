package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;

public class e implements p {

    /* renamed from: a  reason: collision with root package name */
    final p f6370a;

    /* renamed from: b  reason: collision with root package name */
    int f6371b = 0;

    /* renamed from: c  reason: collision with root package name */
    int f6372c = -1;

    /* renamed from: d  reason: collision with root package name */
    int f6373d = -1;

    /* renamed from: e  reason: collision with root package name */
    Object f6374e = null;

    public e(@NonNull p pVar) {
        this.f6370a = pVar;
    }

    public void a(int i10, int i11) {
        int i12;
        if (this.f6371b == 1 && i10 >= (i12 = this.f6372c)) {
            int i13 = this.f6373d;
            if (i10 <= i12 + i13) {
                this.f6373d = i13 + i11;
                this.f6372c = Math.min(i10, i12);
                return;
            }
        }
        e();
        this.f6372c = i10;
        this.f6373d = i11;
        this.f6371b = 1;
    }

    public void b(int i10, int i11) {
        int i12;
        if (this.f6371b != 2 || (i12 = this.f6372c) < i10 || i12 > i10 + i11) {
            e();
            this.f6372c = i10;
            this.f6373d = i11;
            this.f6371b = 2;
            return;
        }
        this.f6373d += i11;
        this.f6372c = i10;
    }

    @SuppressLint({"UnknownNullness"})
    public void c(int i10, int i11, Object obj) {
        int i12;
        if (this.f6371b == 3) {
            int i13 = this.f6372c;
            int i14 = this.f6373d;
            if (i10 <= i13 + i14 && (i12 = i10 + i11) >= i13 && this.f6374e == obj) {
                this.f6372c = Math.min(i10, i13);
                this.f6373d = Math.max(i14 + i13, i12) - this.f6372c;
                return;
            }
        }
        e();
        this.f6372c = i10;
        this.f6373d = i11;
        this.f6374e = obj;
        this.f6371b = 3;
    }

    public void d(int i10, int i11) {
        e();
        this.f6370a.d(i10, i11);
    }

    public void e() {
        int i10 = this.f6371b;
        if (i10 != 0) {
            if (i10 == 1) {
                this.f6370a.a(this.f6372c, this.f6373d);
            } else if (i10 == 2) {
                this.f6370a.b(this.f6372c, this.f6373d);
            } else if (i10 == 3) {
                this.f6370a.c(this.f6372c, this.f6373d, this.f6374e);
            }
            this.f6374e = null;
            this.f6371b = 0;
        }
    }
}
