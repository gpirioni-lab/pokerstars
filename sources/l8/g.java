package l8;

import android.graphics.drawable.AnimationDrawable;
import android.view.View;
import android.widget.ImageView;
import y7.t;

public class g extends p {

    /* renamed from: s  reason: collision with root package name */
    protected ImageView f18617s;

    public g(View view) {
        super(view);
        ImageView imageView = (ImageView) view.findViewById(t.lpui_agent_is_typing_animated_indicator);
        this.f18617s = imageView;
        imageView.setVisibility(8);
        this.f26483d.setVisibility(8);
        this.f26484e.setVisibility(8);
    }

    public void A() {
        super.A();
        this.f18617s.setVisibility(8);
        ((AnimationDrawable) this.f18617s.getDrawable()).stop();
    }

    public void g0(String str, boolean z10) {
        super.g0(str, z10);
        this.f18617s.setVisibility(8);
        ((AnimationDrawable) this.f18617s.getDrawable()).stop();
    }

    public void i0() {
        this.f26484e.setVisibility(8);
        this.f18617s.setVisibility(0);
        ((AnimationDrawable) this.f18617s.getDrawable()).start();
    }
}
