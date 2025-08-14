package nd;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.m;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.pokerstars.mf.z2;
import de.c0;
import org.jetbrains.annotations.NotNull;

public final class i extends FragmentStateAdapter {
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final m f27327o;

    public i(@NotNull FragmentManager fragmentManager, @NotNull m mVar) {
        super(fragmentManager, mVar);
        this.f27327o = mVar;
    }

    @NotNull
    public Fragment G(int i10) {
        if (i10 == 0) {
            return c0.a.c(c0.f24950m0, 0, (Long) null, false, (String) null, 14, (Object) null);
        }
        if (i10 != 1) {
            return c0.a.c(c0.f24950m0, 2, (Long) null, false, (String) null, 14, (Object) null);
        }
        return c0.a.c(c0.f24950m0, 1, (Long) null, false, (String) null, 14, (Object) null);
    }

    @NotNull
    public final CharSequence Y(int i10) {
        if (i10 == 0) {
            return z2.r("TXTMOB_Next_Races", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        }
        if (i10 == 1) {
            return z2.r("TXTMOB_My_Races", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        }
        if (i10 != 2) {
            return "";
        }
        return z2.r("TXTCLI_Completed", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
    }

    public int getItemCount() {
        return 3;
    }
}
