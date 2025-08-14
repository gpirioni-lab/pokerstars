package o;

import android.widget.CompoundButton;
import o.n;

public final /* synthetic */ class m implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ n f13057a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ n.b f13058b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f13059c;

    public /* synthetic */ m(n nVar, n.b bVar, String str) {
        this.f13057a = nVar;
        this.f13058b = bVar;
        this.f13059c = str;
    }

    public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
        this.f13057a.I(this.f13058b, this.f13059c, compoundButton, z10);
    }
}
