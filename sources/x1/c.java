package x1;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

public abstract class c extends a {

    /* renamed from: i  reason: collision with root package name */
    private int f16097i;

    /* renamed from: j  reason: collision with root package name */
    private int f16098j;

    /* renamed from: k  reason: collision with root package name */
    private LayoutInflater f16099k;

    @Deprecated
    public c(Context context, int i10, Cursor cursor, boolean z10) {
        super(context, cursor, z10);
        this.f16098j = i10;
        this.f16097i = i10;
        this.f16099k = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    public View f(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f16099k.inflate(this.f16098j, viewGroup, false);
    }

    public View g(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f16099k.inflate(this.f16097i, viewGroup, false);
    }
}
