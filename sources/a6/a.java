package a6;

import android.annotation.SuppressLint;
import android.graphics.ColorSpace;
import android.graphics.ImageDecoder;
import android.os.Build;
import android.util.Log;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import b6.l;
import b6.m;
import b6.r;
import java.io.IOException;
import r5.b;
import r5.g;
import r5.h;
import r5.i;
import r5.j;
import u5.v;

@RequiresApi
public abstract class a<T> implements j<ImageDecoder.Source, T> {

    /* renamed from: a  reason: collision with root package name */
    final r f370a = r.a();

    /* renamed from: a6.a$a  reason: collision with other inner class name */
    class C0009a implements ImageDecoder.OnHeaderDecodedListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f371a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f372b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ boolean f373c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ b f374d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ l f375e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ i f376f;

        /* renamed from: a6.a$a$a  reason: collision with other inner class name */
        class C0010a implements ImageDecoder.OnPartialImageListener {
            C0010a() {
            }

            public boolean onPartialImage(@NonNull ImageDecoder.DecodeException decodeException) {
                return false;
            }
        }

        C0009a(int i10, int i11, boolean z10, b bVar, l lVar, i iVar) {
            this.f371a = i10;
            this.f372b = i11;
            this.f373c = z10;
            this.f374d = bVar;
            this.f375e = lVar;
            this.f376f = iVar;
        }

        @SuppressLint({"Override"})
        public void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
            ColorSpace.Named named;
            boolean z10 = false;
            if (a.this.f370a.c(this.f371a, this.f372b, this.f373c, false)) {
                imageDecoder.setAllocator(3);
            } else {
                imageDecoder.setAllocator(1);
            }
            if (this.f374d == b.PREFER_RGB_565) {
                imageDecoder.setMemorySizePolicy(0);
            }
            imageDecoder.setOnPartialImageListener(new C0010a());
            Size size = imageInfo.getSize();
            int i10 = this.f371a;
            if (i10 == Integer.MIN_VALUE) {
                i10 = size.getWidth();
            }
            int i11 = this.f372b;
            if (i11 == Integer.MIN_VALUE) {
                i11 = size.getHeight();
            }
            float b10 = this.f375e.b(size.getWidth(), size.getHeight(), i10, i11);
            int round = Math.round(((float) size.getWidth()) * b10);
            int round2 = Math.round(((float) size.getHeight()) * b10);
            if (Log.isLoggable("ImageDecoder", 2)) {
                Log.v("ImageDecoder", "Resizing from [" + size.getWidth() + "x" + size.getHeight() + "] to [" + round + "x" + round2 + "] scaleFactor: " + b10);
            }
            imageDecoder.setTargetSize(round, round2);
            int i12 = Build.VERSION.SDK_INT;
            if (i12 >= 28) {
                if (this.f376f == i.DISPLAY_P3 && imageInfo.getColorSpace() != null && imageInfo.getColorSpace().isWideGamut()) {
                    z10 = true;
                }
                if (z10) {
                    named = ColorSpace.Named.DISPLAY_P3;
                } else {
                    named = ColorSpace.Named.SRGB;
                }
                imageDecoder.setTargetColorSpace(ColorSpace.get(named));
            } else if (i12 >= 26) {
                imageDecoder.setTargetColorSpace(ColorSpace.get(ColorSpace.Named.SRGB));
            }
        }
    }

    /* access modifiers changed from: protected */
    public abstract v<T> c(ImageDecoder.Source source, int i10, int i11, ImageDecoder.OnHeaderDecodedListener onHeaderDecodedListener) throws IOException;

    @Nullable
    /* renamed from: d */
    public final v<T> a(@NonNull ImageDecoder.Source source, int i10, int i11, @NonNull h hVar) throws IOException {
        boolean z10;
        b bVar = (b) hVar.c(m.f8162f);
        l lVar = (l) hVar.c(l.f8160h);
        g gVar = m.f8166j;
        if (hVar.c(gVar) == null || !((Boolean) hVar.c(gVar)).booleanValue()) {
            z10 = false;
        } else {
            z10 = true;
        }
        return c(source, i10, i11, new C0009a(i10, i11, z10, bVar, lVar, (i) hVar.c(m.f8163g)));
    }

    /* renamed from: e */
    public final boolean b(@NonNull ImageDecoder.Source source, @NonNull h hVar) {
        return true;
    }
}
