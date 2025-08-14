package we;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import com.squareup.picasso.f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class p implements f0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f28759a = new a((DefaultConstructorMarker) null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @NotNull
    public String a() {
        return "circleImageTransformation";
    }

    @NotNull
    public Bitmap b(@NotNull Bitmap bitmap) {
        int min = Math.min(bitmap.getWidth(), bitmap.getHeight());
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        Matrix matrix = new Matrix();
        matrix.setTranslate((float) (-((bitmap.getWidth() - min) / 2)), (float) (-((bitmap.getHeight() - min) / 2)));
        bitmapShader.setLocalMatrix(matrix);
        Paint paint = new Paint(1);
        paint.setShader(bitmapShader);
        Bitmap createBitmap = Bitmap.createBitmap(min, min, bitmap.getConfig());
        float f10 = (float) min;
        new Canvas(createBitmap).drawOval(new RectF(0.0f, 0.0f, f10, f10), paint);
        bitmap.recycle();
        return createBitmap;
    }
}
