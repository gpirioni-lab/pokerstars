package de;

import de.c0;
import java.util.Comparator;
import mf.a;

public final /* synthetic */ class d0 implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f24973a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f24974b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f24975c;

    public /* synthetic */ d0(int i10, int i11, int i12) {
        this.f24973a = i10;
        this.f24974b = i11;
        this.f24975c = i12;
    }

    public final int compare(Object obj, Object obj2) {
        return c0.b.c(this.f24973a, this.f24974b, this.f24975c, (a) obj, (a) obj2);
    }
}
