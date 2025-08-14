package yi;

import android.graphics.ImageDecoder;
import com.urbanairship.util.ImageUtils;

public final /* synthetic */ class c implements ImageDecoder.OnHeaderDecodedListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f40823a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f40824b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f40825c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f40826d;

    public /* synthetic */ c(int i10, int i11, int i12, int i13) {
        this.f40823a = i10;
        this.f40824b = i11;
        this.f40825c = i12;
        this.f40826d = i13;
    }

    public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
        ImageUtils.h(this.f40823a, this.f40824b, this.f40825c, this.f40826d, imageDecoder, imageInfo, source);
    }
}
