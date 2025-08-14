package we;

import com.pokerstars.mpsrv.AvatarGalleryCategory;
import com.pokerstars.mpsrv.PYRAvatarCategoryType;
import com.pokerstars.mpsrv.VectorAvatarGalleryImage;
import de.p;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.UUID;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import le.c;
import le.d;
import org.jetbrains.annotations.NotNull;

public final class k {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f28700a = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public static c f28701b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public static c f28702c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public static boolean f28703d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final c a() {
            return k.f28702c;
        }

        public final c b() {
            return k.f28701b;
        }

        public final void c(boolean z10) {
            k.f28703d = z10;
        }

        public final void d(c cVar) {
            k.f28702c = cVar;
        }

        public final void e(c cVar) {
            k.f28701b = cVar;
        }
    }

    private final String g(long j10, VectorAvatarGalleryImage vectorAvatarGalleryImage) {
        int size = vectorAvatarGalleryImage.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (vectorAvatarGalleryImage.get(i10).getImageId() == j10) {
                return vectorAvatarGalleryImage.get(i10).getDescription();
            }
        }
        return "";
    }

    private final ArrayList<c> h(VectorAvatarGalleryImage vectorAvatarGalleryImage, AvatarGalleryCategory avatarGalleryCategory) {
        boolean z10;
        ArrayList<c> arrayList = new ArrayList<>();
        int size = avatarGalleryCategory.getImageIds().size();
        for (int i10 = 0; i10 < size; i10++) {
            Long l10 = avatarGalleryCategory.getImageIds().get(i10);
            String g10 = g(l10.longValue(), vectorAvatarGalleryImage);
            if (avatarGalleryCategory.getType() == PYRAvatarCategoryType.PYRAGT_ApprovedCustom) {
                z10 = true;
            } else {
                z10 = false;
            }
            arrayList.add(new c(g10, l10.longValue(), z10));
        }
        return arrayList;
    }

    private final ArrayList<c> j(d dVar, int i10) {
        boolean z10;
        if (!dVar.c().isEmpty()) {
            ArrayList<c> arrayList = new ArrayList<>();
            int i11 = 0;
            for (boolean z11 = true; z11; z11 = z10) {
                Iterator<d> it = dVar.c().iterator();
                z10 = false;
                while (it.hasNext()) {
                    d next = it.next();
                    if (i11 < next.a().size() && (arrayList.size() < i10 || i10 == -1)) {
                        arrayList.add(next.a().get(i11));
                        z10 = true;
                    }
                }
                i11++;
            }
            return arrayList;
        } else if (i10 == -1) {
            return dVar.a();
        } else {
            return new ArrayList<>(z.M0(dVar.a(), i10));
        }
    }

    private final ArrayList<d> l(VectorAvatarGalleryImage vectorAvatarGalleryImage, AvatarGalleryCategory avatarGalleryCategory) {
        VectorAvatarGalleryImage vectorAvatarGalleryImage2 = vectorAvatarGalleryImage;
        ArrayList<d> arrayList = new ArrayList<>();
        int size = avatarGalleryCategory.getSubcategories().size();
        for (int i10 = 0; i10 < size; i10++) {
            AvatarGalleryCategory avatarGalleryCategory2 = avatarGalleryCategory.getSubcategories().get(i10);
            if (avatarGalleryCategory2.getSubcategories().size() > 0) {
                arrayList.add(new d(UUID.randomUUID(), avatarGalleryCategory2.getName(), avatarGalleryCategory2.getType(), l(vectorAvatarGalleryImage2, avatarGalleryCategory2), h(vectorAvatarGalleryImage2, avatarGalleryCategory2)));
            } else {
                arrayList.add(new d(UUID.randomUUID(), avatarGalleryCategory2.getName(), avatarGalleryCategory2.getType(), new ArrayList(), h(vectorAvatarGalleryImage2, avatarGalleryCategory2)));
            }
        }
        return arrayList;
    }

    @NotNull
    public final ArrayList<d> f(@NotNull ArrayList<d> arrayList, int i10) {
        ArrayList<d> arrayList2 = new ArrayList<>();
        Iterator<d> it = arrayList.iterator();
        while (it.hasNext()) {
            d next = it.next();
            if (!r.E(next.d())) {
                arrayList2.add(new d(next.b(), next.d(), next.e(), (ArrayList) null, j(next, i10), 8, (DefaultConstructorMarker) null));
            }
        }
        return arrayList2;
    }

    @NotNull
    public final String i(@NotNull ArrayList<d> arrayList, @NotNull UUID uuid, @NotNull String str) {
        for (d dVar : arrayList) {
            if (Intrinsics.a(dVar.b(), uuid)) {
                return dVar.d();
            }
        }
        return str;
    }

    @NotNull
    public final HashMap<UUID, Boolean> k(@NotNull ArrayList<d> arrayList) {
        int i10;
        HashMap<UUID, Boolean> hashMap = new HashMap<>();
        Iterator<d> it = arrayList.iterator();
        while (it.hasNext()) {
            d next = it.next();
            boolean z10 = false;
            if (next.c().size() == 0) {
                i10 = next.a().size();
            } else {
                Iterator<d> it2 = next.c().iterator();
                int i11 = 0;
                while (it2.hasNext()) {
                    i11 += it2.next().a().size();
                }
                i10 = i11;
            }
            UUID b10 = next.b();
            if (i10 > p.f25064p0.a()) {
                z10 = true;
            }
            hashMap.put(b10, Boolean.valueOf(z10));
        }
        return hashMap;
    }

    @NotNull
    public final ArrayList<d> m(VectorAvatarGalleryImage vectorAvatarGalleryImage, AvatarGalleryCategory avatarGalleryCategory) {
        ArrayList<d> arrayList = new ArrayList<>();
        if (!(vectorAvatarGalleryImage == null || avatarGalleryCategory == null)) {
            if (avatarGalleryCategory.getSubcategories().size() > 0) {
                return l(vectorAvatarGalleryImage, avatarGalleryCategory);
            }
            arrayList.add(new d(UUID.randomUUID(), avatarGalleryCategory.getName(), avatarGalleryCategory.getType(), new ArrayList(), h(vectorAvatarGalleryImage, avatarGalleryCategory)));
        }
        return arrayList;
    }
}
