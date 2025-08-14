package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.os.Parcelable;
import androidx.versionedparcelable.a;

public class IconCompatParcelizer {
    public static IconCompat read(a aVar) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.f4473a = aVar.p(iconCompat.f4473a, 1);
        iconCompat.f4475c = aVar.j(iconCompat.f4475c, 2);
        iconCompat.f4476d = aVar.r(iconCompat.f4476d, 3);
        iconCompat.f4477e = aVar.p(iconCompat.f4477e, 4);
        iconCompat.f4478f = aVar.p(iconCompat.f4478f, 5);
        iconCompat.f4479g = (ColorStateList) aVar.r(iconCompat.f4479g, 6);
        iconCompat.f4481i = aVar.t(iconCompat.f4481i, 7);
        iconCompat.f4482j = aVar.t(iconCompat.f4482j, 8);
        iconCompat.p();
        return iconCompat;
    }

    public static void write(IconCompat iconCompat, a aVar) {
        aVar.x(true, true);
        iconCompat.q(aVar.f());
        int i10 = iconCompat.f4473a;
        if (-1 != i10) {
            aVar.F(i10, 1);
        }
        byte[] bArr = iconCompat.f4475c;
        if (bArr != null) {
            aVar.B(bArr, 2);
        }
        Parcelable parcelable = iconCompat.f4476d;
        if (parcelable != null) {
            aVar.H(parcelable, 3);
        }
        int i11 = iconCompat.f4477e;
        if (i11 != 0) {
            aVar.F(i11, 4);
        }
        int i12 = iconCompat.f4478f;
        if (i12 != 0) {
            aVar.F(i12, 5);
        }
        ColorStateList colorStateList = iconCompat.f4479g;
        if (colorStateList != null) {
            aVar.H(colorStateList, 6);
        }
        String str = iconCompat.f4481i;
        if (str != null) {
            aVar.J(str, 7);
        }
        String str2 = iconCompat.f4482j;
        if (str2 != null) {
            aVar.J(str2, 8);
        }
    }
}
