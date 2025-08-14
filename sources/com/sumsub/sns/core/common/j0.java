package com.sumsub.sns.core.common;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.pdf.PdfRenderer;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.webkit.MimeTypeMap;
import androidx.exifinterface.media.a;
import java.io.File;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import ln.c1;
import ln.i;
import ln.m0;
import org.jetbrains.annotations.NotNull;
import sk.u;
import sk.y;

@Metadata(bv = {}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a!\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H@ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a \u0010\n\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\u0001H\u0002\u001a \u0010\u0004\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\u0001H\u0002\u001a\f\u0010\u0004\u001a\u0004\u0018\u00010\u0006*\u00020\u0000\u001a!\u0010\n\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u0005\u0002\u0004\n\u0002\b\u0019¨\u0006\r"}, d2 = {"Ljava/io/File;", "", "maxPhotoDimension", "Landroid/graphics/Bitmap;", "a", "(Ljava/io/File;ILkotlin/coroutines/d;)Ljava/lang/Object;", "", "filePath", "reqWidth", "reqHeight", "b", "Landroid/graphics/BitmapFactory$Options;", "options", "idensic-mobile-sdk-internal-core_release"}, k = 2, mv = {1, 7, 1})
public final class j0 {

    @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "Landroid/graphics/Bitmap;", "kotlin.jvm.PlatformType", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @f(c = "com.sumsub.sns.core.common.SNSBitmapExtensionsKt$decodeImage$2", f = "SNSBitmapExtensions.kt", l = {}, m = "invokeSuspend")
    static final class b extends l implements Function2<m0, d<? super Bitmap>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f33483a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ File f33484b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f33485c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(File file, int i10, d<? super b> dVar) {
            super(2, dVar);
            this.f33484b = file;
            this.f33485c = i10;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, d<? super Bitmap> dVar) {
            return ((b) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            return new b(this.f33484b, this.f33485c, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object unused = d.f();
            if (this.f33483a == 0) {
                u.b(obj);
                a aVar = new a(this.f33484b);
                String absolutePath = this.f33484b.getAbsolutePath();
                int i10 = this.f33485c;
                Bitmap a10 = j0.b(absolutePath, i10, i10);
                if (aVar.s() == 0) {
                    return a10;
                }
                int width = a10.getWidth();
                int height = a10.getHeight();
                Matrix matrix = new Matrix();
                matrix.setRotate((float) aVar.s());
                Unit unit = Unit.f39065a;
                Bitmap createBitmap = Bitmap.createBitmap(a10, 0, 0, width, height, matrix, true);
                a10.recycle();
                return createBitmap;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "Landroid/graphics/Bitmap;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @f(c = "com.sumsub.sns.core.common.SNSBitmapExtensionsKt$decodePdf$2", f = "SNSBitmapExtensions.kt", l = {}, m = "invokeSuspend")
    static final class c extends l implements Function2<m0, d<? super Bitmap>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f33486a;

        /* renamed from: b  reason: collision with root package name */
        private /* synthetic */ Object f33487b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ File f33488c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ int f33489d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(File file, int i10, d<? super c> dVar) {
            super(2, dVar);
            this.f33488c = file;
            this.f33489d = i10;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, d<? super Bitmap> dVar) {
            return ((c) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            c cVar = new c(this.f33488c, this.f33489d, dVar);
            cVar.f33487b = obj;
            return cVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            int i10;
            int i11;
            Object unused = d.f();
            if (this.f33486a == 0) {
                u.b(obj);
                m0 m0Var = (m0) this.f33487b;
                try {
                    PdfRenderer pdfRenderer = new PdfRenderer(ParcelFileDescriptor.open(this.f33488c, 268435456));
                    PdfRenderer.Page openPage = pdfRenderer.openPage(0);
                    if (openPage.getWidth() < openPage.getHeight()) {
                        i10 = c.b(((float) this.f33489d) * (((float) openPage.getWidth()) / ((float) openPage.getHeight())));
                    } else {
                        i10 = this.f33489d;
                    }
                    if (openPage.getHeight() < openPage.getWidth()) {
                        i11 = c.b(((float) this.f33489d) * (((float) openPage.getHeight()) / ((float) openPage.getWidth())));
                    } else {
                        i11 = this.f33489d;
                    }
                    Bitmap createBitmap = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
                    openPage.render(createBitmap, new Rect(0, 0, i10, i11), (Matrix) null, 1);
                    openPage.close();
                    pdfRenderer.close();
                    return createBitmap;
                } catch (Exception e10) {
                    com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
                    String a10 = com.sumsub.log.c.a(m0Var);
                    String message = e10.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    aVar.e(a10, message, e10);
                    return null;
                }
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* access modifiers changed from: private */
    public static final Bitmap b(String str, int i10, int i11) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(str, options);
        options.inSampleSize = a(options, i10, i11);
        options.inJustDecodeBounds = false;
        return BitmapFactory.decodeFile(str, options);
    }

    public static final Object a(@NotNull File file, int i10, @NotNull d<? super Bitmap> dVar) throws IOException {
        return i.g(c1.b(), new b(file, i10, (d<? super b>) null), dVar);
    }

    private static final int a(BitmapFactory.Options options, int i10, int i11) {
        Pair a10 = y.a(Integer.valueOf(options.outHeight), Integer.valueOf(options.outWidth));
        int intValue = ((Number) a10.a()).intValue();
        int intValue2 = ((Number) a10.b()).intValue();
        int i12 = 1;
        if (intValue > i11 || intValue2 > i10) {
            int i13 = intValue / 2;
            int i14 = intValue2 / 2;
            while (i13 / i12 >= i11 && i14 / i12 >= i10) {
                i12 *= 2;
            }
        }
        return i12;
    }

    public static final String a(@NotNull File file) {
        String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(Uri.fromFile(file).toString());
        if (fileExtensionFromUrl != null) {
            return MimeTypeMap.getSingleton().getMimeTypeFromExtension(fileExtensionFromUrl);
        }
        return null;
    }

    public static final Object b(@NotNull File file, int i10, @NotNull d<? super Bitmap> dVar) {
        return i.g(c1.b(), new c(file, i10, (d<? super c>) null), dVar);
    }
}
