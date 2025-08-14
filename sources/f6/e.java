package f6;

import androidx.annotation.NonNull;
import d6.b;

public class e extends b<c> {
    public e(c cVar) {
        super(cVar);
    }

    public void a() {
        ((c) this.f10977a).stop();
        ((c) this.f10977a).k();
    }

    @NonNull
    public Class<c> b() {
        return c.class;
    }

    public int getSize() {
        return ((c) this.f10977a).i();
    }

    public void initialize() {
        ((c) this.f10977a).e().prepareToDraw();
    }
}
