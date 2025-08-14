package d8;

import android.content.Context;
import android.content.DialogInterface;

public final /* synthetic */ class v implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ z f18361a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f18362b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f18363c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Context f18364d;

    public /* synthetic */ v(z zVar, String str, String str2, Context context) {
        this.f18361a = zVar;
        this.f18362b = str;
        this.f18363c = str2;
        this.f18364d = context;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f18361a.h(this.f18362b, this.f18363c, this.f18364d, dialogInterface, i10);
    }
}
