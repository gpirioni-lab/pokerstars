package we;

import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.y6;
import com.pokerstars.mpbba.impl.utils.HtmlCompat;
import hf.i;
import hf.u0;
import org.jetbrains.annotations.NotNull;
import tf.q;

public final class v0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final v0 f28793a = new v0();

    private v0() {
    }

    /* access modifiers changed from: private */
    public static final void c(View view) {
        Fragment r10 = g3.r();
        if (r10 != null) {
            i.j().g(r10, u0.J("sn.responsiblegaming", y6.b.DIALOG));
        }
    }

    public final void b(@NotNull ViewGroup viewGroup, @NotNull TextView textView, @NotNull ImageView imageView) {
        q.a aVar = q.f39874p0;
        int i10 = 8;
        if (aVar.c().N()) {
            textView.setText(HtmlCompat.fromHtml((Fragment) null, aVar.c().r()));
            textView.setMovementMethod(LinkMovementMethod.getInstance());
            if (aVar.c().X()) {
                i10 = 0;
            }
            imageView.setVisibility(i10);
            viewGroup.setVisibility(0);
            if (aVar.c().q0()) {
                textView.setOnClickListener(new u0());
                return;
            }
            return;
        }
        viewGroup.setVisibility(8);
    }
}
