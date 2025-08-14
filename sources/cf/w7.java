package cf;

import android.view.View;
import android.widget.TextView;
import cf.v7;

public final /* synthetic */ class w7 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TextView f30200a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ v7 f30201b;

    public /* synthetic */ w7(TextView textView, v7 v7Var) {
        this.f30200a = textView;
        this.f30201b = v7Var;
    }

    public final void onClick(View view) {
        v7.i.c(this.f30200a, this.f30201b, view);
    }
}
