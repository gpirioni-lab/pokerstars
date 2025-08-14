package cf;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.google.gson.JsonObject;
import de.h;
import hf.i;
import java.util.ArrayList;
import kotlin.random.c;
import ld.m1;
import ld.o1;
import me.a;
import org.jetbrains.annotations.NotNull;
import we.o0;

public final class q2 extends n {

    /* renamed from: e  reason: collision with root package name */
    private final LinearLayout f29969e;

    /* renamed from: f  reason: collision with root package name */
    private final TextView f29970f;

    public q2(@NotNull View view, String str, @NotNull Fragment fragment) {
        super(view, str, fragment);
        this.f29969e = (LinearLayout) view.findViewById(m1.imagesHolder);
        this.f29970f = (TextView) view.findViewById(m1.Eg);
    }

    /* access modifiers changed from: private */
    public static final void x(q2 q2Var, a.c cVar, View view) {
        q2Var.y(cVar.a());
    }

    private final void y(JsonObject jsonObject) {
        h hVar;
        if (jsonObject == null) {
            jsonObject = new JsonObject();
        }
        Fragment u10 = u();
        if (u10 instanceof h) {
            hVar = (h) u10;
        } else {
            hVar = null;
        }
        if (hVar != null) {
            jsonObject.addProperty("lobby", hVar.n1());
        }
        i.j().g(u(), jsonObject);
    }

    public void o(@NotNull a aVar, int i10) {
        View view = this.itemView;
        c.a aVar2 = c.f39167a;
        view.setBackgroundColor(Color.argb(255, aVar2.d(256), aVar2.d(256), aVar2.d(256)));
        TextView textView = this.f29970f;
        if (textView != null) {
            textView.setText(aVar.h());
        }
        ArrayList<a.c> a10 = aVar.a();
        if (a10 != null) {
            for (a.c cVar : a10) {
                TextView textView2 = (TextView) LayoutInflater.from(this.itemView.getContext()).inflate(o1.layout_labelled_image, (ViewGroup) null, false).findViewById(m1.call_to_action_item);
                textView2.setText(cVar.c());
                String b10 = cVar.b();
                if (b10 != null) {
                    textView2.setBackgroundResource(o0.n(b10));
                }
                textView2.setOnClickListener(new p2(this, cVar));
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -1, 1.0f);
                layoutParams.setMargins(12, 12, 12, 12);
                textView2.setLayoutParams(layoutParams);
                LinearLayout linearLayout = this.f29969e;
                if (linearLayout != null) {
                    linearLayout.addView(textView2);
                }
            }
        }
    }
}
