package cf;

import android.view.View;
import com.pokerstars.mppoker.GameItem;

public final /* synthetic */ class g implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ h f29599a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ GameItem f29600b;

    public /* synthetic */ g(h hVar, GameItem gameItem) {
        this.f29599a = hVar;
        this.f29600b = gameItem;
    }

    public final void onClick(View view) {
        h.E(this.f29599a, this.f29600b, view);
    }
}
