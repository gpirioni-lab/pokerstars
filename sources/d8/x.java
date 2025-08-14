package d8;

import android.content.Context;
import android.content.DialogInterface;

public final /* synthetic */ class x implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ z f18365a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f18366b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Context f18367c;

    public /* synthetic */ x(z zVar, String str, Context context) {
        this.f18365a = zVar;
        this.f18366b = str;
        this.f18367c = context;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f18365a.l(this.f18366b, this.f18367c, dialogInterface, i10);
    }
}
