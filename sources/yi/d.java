package yi;

import android.graphics.ImageDecoder;
import com.urbanairship.util.ImageUtils;

public final /* synthetic */ class d implements ImageDecoder.OnHeaderDecodedListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f40827a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f40828b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f40829c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f40830d;

    public /* synthetic */ d(int i10, int i11, int i12, int i13) {
        this.f40827a = i10;
        this.f40828b = i11;
        this.f40829c = i12;
        this.f40830d = i13;
    }

    public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
        ImageUtils.f(this.f40827a, this.f40828b, this.f40829c, this.f40830d, imageDecoder, imageInfo, source);
    }
}
