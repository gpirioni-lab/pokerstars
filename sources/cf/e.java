package cf;

import android.view.View;
import android.widget.TextView;
import com.google.gson.JsonObject;
import com.pokerstars.mf.e1;
import com.pokerstars.mf.o3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public abstract class e extends d {
    public e(@NotNull View view, @NotNull JsonObject jsonObject, int i10, @NotNull le.e eVar) {
        super(view, jsonObject, eVar);
        view.getLayoutParams().height = i10;
    }

    public void v(int i10, o3 o3Var, int i11) {
        super.v(i10, o3Var, i11);
        if (o3Var != null) {
            boolean P = o3Var.P();
            e1 r10 = o3Var.r();
            long t10 = o3Var.t();
            if (!P || r10 == null) {
                TextView textView = this.f29525f;
                if (textView != null) {
                    textView.setVisibility(8);
                    return;
                }
                return;
            }
            TextView textView2 = this.f29525f;
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
            TextView textView3 = this.f29525f;
            if (textView3 != null) {
                ag.e.b(textView3, r10.getCode(), t10, 0, 4, (Object) null);
            }
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(View view, JsonObject jsonObject, int i10, le.e eVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(view, jsonObject, i10, (i11 & 8) != 0 ? le.e.DEFAULT : eVar);
    }
}
