package u5;

import androidx.annotation.NonNull;
import java.io.File;
import r5.d;
import r5.h;
import w5.a;

class e<DataType> implements a.b {

    /* renamed from: a  reason: collision with root package name */
    private final d<DataType> f15418a;

    /* renamed from: b  reason: collision with root package name */
    private final DataType f15419b;

    /* renamed from: c  reason: collision with root package name */
    private final h f15420c;

    e(d<DataType> dVar, DataType datatype, h hVar) {
        this.f15418a = dVar;
        this.f15419b = datatype;
        this.f15420c = hVar;
    }

    public boolean a(@NonNull File file) {
        return this.f15418a.a(this.f15419b, file, this.f15420c);
    }
}
