package cf;

import android.view.View;
import android.widget.TextView;
import com.google.gson.JsonObject;
import com.pokerstars.mf.w1;
import ld.m1;
import org.jetbrains.annotations.NotNull;

public final class x4 extends o {

    /* renamed from: d  reason: collision with root package name */
    private final TextView f30224d;

    public x4(@NotNull View view, @NotNull String str) {
        super(view, str, false);
        this.f30224d = (TextView) view.findViewById(m1.Eg);
    }

    public void m(@NotNull JsonObject jsonObject, int i10) {
        String O = w1.O(jsonObject.get("lbl"), "");
        TextView textView = this.f30224d;
        if (textView != null) {
            textView.setText(O);
        }
    }
}
