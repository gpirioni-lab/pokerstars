package ad;

import java.util.Date;

public abstract class d<T extends Date> {

    /* renamed from: b  reason: collision with root package name */
    public static final d<Date> f19061b = new a(Date.class);

    /* renamed from: a  reason: collision with root package name */
    private final Class<T> f19062a;

    class a extends d<Date> {
        a(Class cls) {
            super(cls);
        }
    }

    protected d(Class<T> cls) {
        this.f19062a = cls;
    }
}
