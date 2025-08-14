package com.google.android.play.core.integrity;

import android.content.Context;
import com.google.android.play.integrity.internal.aa;
import com.google.android.play.integrity.internal.ab;
import com.google.android.play.integrity.internal.ac;
import com.google.android.play.integrity.internal.z;

final class j {

    /* renamed from: a  reason: collision with root package name */
    private final j f17553a = this;

    /* renamed from: b  reason: collision with root package name */
    private final ac f17554b;

    /* renamed from: c  reason: collision with root package name */
    private final ac f17555c;

    /* renamed from: d  reason: collision with root package name */
    private final ac f17556d;

    /* renamed from: e  reason: collision with root package name */
    private final ac f17557e;

    /* synthetic */ j(Context context, i iVar) {
        aa b10 = ab.b(context);
        this.f17554b = b10;
        ac b11 = z.b(o.f17563a);
        this.f17555c = b11;
        ac b12 = z.b(new v(b10, b11));
        this.f17556d = b12;
        this.f17557e = z.b(new n(b12));
    }

    public final IntegrityManager a() {
        return (IntegrityManager) this.f17557e.a();
    }
}
