package cf;

import ae.j0;
import android.view.View;
import com.google.gson.JsonObject;
import com.pokerstars.mf.MfLobbyService;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class j3 extends o {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final j0 f29768d;

    public j3(@NotNull View view, @NotNull String str) {
        super(view, str, false, 4, (DefaultConstructorMarker) null);
        this.f29768d = j0.a(view);
    }

    public void m(@NotNull JsonObject jsonObject, int i10) {
        this.f29768d.f19671b.setText(MfLobbyService.n1().R0());
        this.f29768d.b().setVisibility(0);
    }
}
