package id;

import android.widget.CompoundButton;
import com.plaid.internal.qc;

public final /* synthetic */ class a0 implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ qc f26190a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CompoundButton.OnCheckedChangeListener f26191b;

    public /* synthetic */ a0(qc qcVar, CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f26190a = qcVar;
        this.f26191b = onCheckedChangeListener;
    }

    public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
        qc.a(this.f26190a, this.f26191b, compoundButton, z10);
    }
}
