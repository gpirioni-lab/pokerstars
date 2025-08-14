package ho;

import ko.x;

public class e {

    /* renamed from: a  reason: collision with root package name */
    public final x f41839a;

    /* renamed from: b  reason: collision with root package name */
    public final int f41840b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f41841c;

    /* renamed from: d  reason: collision with root package name */
    public final e f41842d;

    /* renamed from: e  reason: collision with root package name */
    public final f f41843e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f41844f = true;

    /* renamed from: g  reason: collision with root package name */
    public boolean f41845g = false;

    private e(x xVar, int i10, e eVar, f fVar, boolean z10) {
        this.f41839a = xVar;
        this.f41840b = i10;
        this.f41841c = z10;
        this.f41842d = eVar;
        this.f41843e = fVar;
    }

    public static e a(x xVar, int i10, e eVar, f fVar) {
        return new e(xVar, i10, eVar, fVar, true);
    }

    public static e b(x xVar, int i10, e eVar, f fVar) {
        return new e(xVar, i10, eVar, fVar, false);
    }
}
