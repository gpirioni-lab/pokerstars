package o;

import android.widget.CompoundButton;
import o.u;

public final /* synthetic */ class t implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ u f13092a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ u.b f13093b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f13094c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f13095d;

    public /* synthetic */ t(u uVar, u.b bVar, String str, String str2) {
        this.f13092a = uVar;
        this.f13093b = bVar;
        this.f13094c = str;
        this.f13095d = str2;
    }

    public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
        this.f13092a.J(this.f13093b, this.f13094c, this.f13095d, compoundButton, z10);
    }
}
