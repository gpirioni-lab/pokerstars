package d8;

import android.content.Context;
import android.content.DialogInterface;

public final /* synthetic */ class t implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ z f18357a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f18358b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f18359c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Context f18360d;

    public /* synthetic */ t(z zVar, String str, String str2, Context context) {
        this.f18357a = zVar;
        this.f18358b = str;
        this.f18359c = str2;
        this.f18360d = context;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f18357a.j(this.f18358b, this.f18359c, this.f18360d, dialogInterface, i10);
    }
}
