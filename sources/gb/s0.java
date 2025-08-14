package gb;

import android.content.ContentValues;

public final /* synthetic */ class s0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ z0 f25878a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ContentValues f25879b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f25880c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ o3 f25881d;

    public /* synthetic */ s0(z0 z0Var, ContentValues contentValues, String str, o3 o3Var) {
        this.f25878a = z0Var;
        this.f25879b = contentValues;
        this.f25880c = str;
        this.f25881d = o3Var;
    }

    public final void run() {
        this.f25878a.g1(this.f25879b, this.f25880c, this.f25881d);
    }
}
