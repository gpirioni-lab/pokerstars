package androidx.constraintlayout.widget;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import p1.e;

public class g extends View {

    /* renamed from: a  reason: collision with root package name */
    private int f3849a;

    /* renamed from: b  reason: collision with root package name */
    private View f3850b;

    /* renamed from: c  reason: collision with root package name */
    private int f3851c;

    public void a(ConstraintLayout constraintLayout) {
        if (this.f3850b != null) {
            ConstraintLayout.b bVar = (ConstraintLayout.b) getLayoutParams();
            ConstraintLayout.b bVar2 = (ConstraintLayout.b) this.f3850b.getLayoutParams();
            bVar2.f3686v0.j1(0);
            e.b A = bVar.f3686v0.A();
            e.b bVar3 = e.b.FIXED;
            if (A != bVar3) {
                bVar.f3686v0.k1(bVar2.f3686v0.W());
            }
            if (bVar.f3686v0.T() != bVar3) {
                bVar.f3686v0.L0(bVar2.f3686v0.x());
            }
            bVar2.f3686v0.j1(8);
        }
    }

    public void b(ConstraintLayout constraintLayout) {
        if (this.f3849a == -1 && !isInEditMode()) {
            setVisibility(this.f3851c);
        }
        View findViewById = constraintLayout.findViewById(this.f3849a);
        this.f3850b = findViewById;
        if (findViewById != null) {
            ((ConstraintLayout.b) findViewById.getLayoutParams()).f3662j0 = true;
            this.f3850b.setVisibility(0);
            setVisibility(0);
        }
    }

    public View getContent() {
        return this.f3850b;
    }

    public int getEmptyVisibility() {
        return this.f3851c;
    }

    public void onDraw(Canvas canvas) {
        if (isInEditMode()) {
            canvas.drawRGB(223, 223, 223);
            Paint paint = new Paint();
            paint.setARGB(255, 210, 210, 210);
            paint.setTextAlign(Paint.Align.CENTER);
            paint.setTypeface(Typeface.create(Typeface.DEFAULT, 0));
            Rect rect = new Rect();
            canvas.getClipBounds(rect);
            paint.setTextSize((float) rect.height());
            int height = rect.height();
            int width = rect.width();
            paint.setTextAlign(Paint.Align.LEFT);
            paint.getTextBounds("?", 0, 1, rect);
            canvas.drawText("?", ((((float) width) / 2.0f) - (((float) rect.width()) / 2.0f)) - ((float) rect.left), ((((float) height) / 2.0f) + (((float) rect.height()) / 2.0f)) - ((float) rect.bottom), paint);
        }
    }

    public void setContentId(int i10) {
        View findViewById;
        if (this.f3849a != i10) {
            View view = this.f3850b;
            if (view != null) {
                view.setVisibility(0);
                ((ConstraintLayout.b) this.f3850b.getLayoutParams()).f3662j0 = false;
                this.f3850b = null;
            }
            this.f3849a = i10;
            if (i10 != -1 && (findViewById = ((View) getParent()).findViewById(i10)) != null) {
                findViewById.setVisibility(8);
            }
        }
    }

    public void setEmptyVisibility(int i10) {
        this.f3851c = i10;
    }
}
