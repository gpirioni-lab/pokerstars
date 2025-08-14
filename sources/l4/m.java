package l4;

import java.io.InputStream;
import java.util.concurrent.Callable;

public final /* synthetic */ class m implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ InputStream f12024a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f12025b;

    public /* synthetic */ m(InputStream inputStream, String str) {
        this.f12024a = inputStream;
        this.f12025b = str;
    }

    public final Object call() {
        return t.p(this.f12024a, this.f12025b);
    }
}
