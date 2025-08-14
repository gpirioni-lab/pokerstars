package b1;

import android.media.MediaMuxer;
import android.os.ParcelFileDescriptor;
import androidx.core.util.a;
import b1.o0;

public final /* synthetic */ class q0 implements o0.i.d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ s f7940a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ParcelFileDescriptor f7941b;

    public /* synthetic */ q0(s sVar, ParcelFileDescriptor parcelFileDescriptor) {
        this.f7940a = sVar;
        this.f7941b = parcelFileDescriptor;
    }

    public final MediaMuxer a(int i10, a aVar) {
        return o0.i.b0(this.f7940a, this.f7941b, i10, aVar);
    }
}
