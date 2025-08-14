package g2;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

@RequiresApi
public final class h extends d {

    /* renamed from: f  reason: collision with root package name */
    private static Paint f11499f;

    public h(b bVar) {
        super(bVar);
    }

    private static Paint c() {
        if (f11499f == null) {
            TextPaint textPaint = new TextPaint();
            f11499f = textPaint;
            textPaint.setColor(a.a().b());
            f11499f.setStyle(Paint.Style.FILL);
        }
        return f11499f;
    }

    public void draw(@NonNull Canvas canvas, CharSequence charSequence, int i10, int i11, float f10, int i12, int i13, int i14, @NonNull Paint paint) {
        if (a.a().g()) {
            canvas.drawRect(f10, (float) i12, f10 + ((float) b()), (float) i14, c());
        }
        a().a(canvas, f10, (float) i13, paint);
    }
}
