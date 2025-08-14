package cf;

import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.google.gson.JsonObject;
import com.pokerstars.mf.w1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ld.m1;
import org.jetbrains.annotations.NotNull;

public class r6 extends i0 {
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    public static final a f30032m = new a((DefaultConstructorMarker) null);

    /* renamed from: l  reason: collision with root package name */
    private final TextView f30033l;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public r6(@NotNull View view, String str, @NotNull Fragment fragment) {
        super(view, str, fragment);
        this.f30033l = (TextView) view.findViewById(m1.Eg);
    }

    public boolean T() {
        return true;
    }

    public final TextView U() {
        return this.f30033l;
    }

    public void m(@NotNull JsonObject jsonObject, int i10) {
        super.m(jsonObject, i10);
        String z10 = w1.z(jsonObject, "title");
        TextView textView = this.f30033l;
        if (textView != null) {
            textView.setText(z10);
        }
    }
}
