package cf;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import ld.m1;
import le.j;
import le.r;
import org.jetbrains.annotations.NotNull;
import we.o0;

public final class e8 extends s {

    /* renamed from: e  reason: collision with root package name */
    private final TextView f29562e;

    /* renamed from: f  reason: collision with root package name */
    private final TextView f29563f;

    /* renamed from: g  reason: collision with root package name */
    private final TextView f29564g;

    /* renamed from: h  reason: collision with root package name */
    private final ImageView f29565h;

    /* renamed from: i  reason: collision with root package name */
    private final ImageView f29566i;

    public e8(@NotNull View view) {
        super(view);
        this.f29562e = (TextView) view.findViewById(m1.tag);
        this.f29563f = (TextView) view.findViewById(m1.Eg);
        this.f29564g = (TextView) view.findViewById(m1.subtitle);
        this.f29565h = (ImageView) view.findViewById(m1.iconLeft);
        this.f29566i = (ImageView) view.findViewById(m1.iconRight);
    }

    private final void v(j jVar) {
        String str;
        String d10 = jVar.d();
        if (d10 != null) {
            TextView textView = this.f29562e;
            if (textView != null) {
                textView.setText(d10);
            }
            TextView textView2 = this.f29562e;
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
        }
        TextView textView3 = this.f29564g;
        if (textView3 != null) {
            textView3.setText(jVar.c());
        }
        TextView textView4 = this.f29564g;
        if (textView4 != null) {
            textView4.setVisibility(0);
        }
        r a10 = jVar.a();
        String str2 = null;
        if (a10 != null) {
            str = a10.a();
        } else {
            str = null;
        }
        if (str != null) {
            ImageView imageView = this.f29565h;
            if (imageView != null) {
                imageView.setImageResource(o0.m(str));
            }
            ImageView imageView2 = this.f29565h;
            if (imageView2 != null) {
                imageView2.setVisibility(0);
            }
        }
        r b10 = jVar.b();
        if (b10 != null) {
            str2 = b10.a();
        }
        if (str2 != null) {
            ImageView imageView3 = this.f29566i;
            if (imageView3 != null) {
                imageView3.setImageResource(o0.m(str2));
            }
            ImageView imageView4 = this.f29566i;
            if (imageView4 != null) {
                imageView4.setVisibility(0);
            }
        }
    }

    public void u(Fragment fragment) {
        String d10 = p().d();
        if (d10 != null) {
            TextView textView = this.f29563f;
            if (textView != null) {
                textView.setText(d10);
            }
            TextView textView2 = this.f29563f;
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
        }
        j o10 = p().o();
        if (o10 != null) {
            v(o10);
        }
    }
}
