package androidx.core.view;

import android.content.ClipData;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.ContentInfo;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.util.i;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.util.Objects;

public final class c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final f f4729a;

    public static final class a {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        private final C0055c f4730a;

        public a(@NonNull ClipData clipData, int i10) {
            if (Build.VERSION.SDK_INT >= 31) {
                this.f4730a = new b(clipData, i10);
            } else {
                this.f4730a = new d(clipData, i10);
            }
        }

        @NonNull
        public c a() {
            return this.f4730a.build();
        }

        @NonNull
        public a b(@Nullable Bundle bundle) {
            this.f4730a.setExtras(bundle);
            return this;
        }

        @NonNull
        public a c(int i10) {
            this.f4730a.setFlags(i10);
            return this;
        }

        @NonNull
        public a d(@Nullable Uri uri) {
            this.f4730a.a(uri);
            return this;
        }
    }

    @RequiresApi
    private static final class b implements C0055c {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        private final ContentInfo.Builder f4731a;

        b(@NonNull ClipData clipData, int i10) {
            this.f4731a = new ContentInfo.Builder(clipData, i10);
        }

        public void a(@Nullable Uri uri) {
            this.f4731a.setLinkUri(uri);
        }

        @NonNull
        public c build() {
            return new c(new e(this.f4731a.build()));
        }

        public void setExtras(@Nullable Bundle bundle) {
            this.f4731a.setExtras(bundle);
        }

        public void setFlags(int i10) {
            this.f4731a.setFlags(i10);
        }
    }

    /* renamed from: androidx.core.view.c$c  reason: collision with other inner class name */
    private interface C0055c {
        void a(@Nullable Uri uri);

        @NonNull
        c build();

        void setExtras(@Nullable Bundle bundle);

        void setFlags(int i10);
    }

    private static final class d implements C0055c {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        ClipData f4732a;

        /* renamed from: b  reason: collision with root package name */
        int f4733b;

        /* renamed from: c  reason: collision with root package name */
        int f4734c;
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        Uri f4735d;
        @Nullable

        /* renamed from: e  reason: collision with root package name */
        Bundle f4736e;

        d(@NonNull ClipData clipData, int i10) {
            this.f4732a = clipData;
            this.f4733b = i10;
        }

        public void a(@Nullable Uri uri) {
            this.f4735d = uri;
        }

        @NonNull
        public c build() {
            return new c(new g(this));
        }

        public void setExtras(@Nullable Bundle bundle) {
            this.f4736e = bundle;
        }

        public void setFlags(int i10) {
            this.f4734c = i10;
        }
    }

    @RequiresApi
    private static final class e implements f {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        private final ContentInfo f4737a;

        e(@NonNull ContentInfo contentInfo) {
            this.f4737a = (ContentInfo) i.g(contentInfo);
        }

        @NonNull
        public ContentInfo a() {
            return this.f4737a;
        }

        @NonNull
        public ClipData b() {
            return this.f4737a.getClip();
        }

        public int getFlags() {
            return this.f4737a.getFlags();
        }

        public int getSource() {
            return this.f4737a.getSource();
        }

        @NonNull
        public String toString() {
            return "ContentInfoCompat{" + this.f4737a + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
        }
    }

    private interface f {
        @Nullable
        ContentInfo a();

        @NonNull
        ClipData b();

        int getFlags();

        int getSource();
    }

    private static final class g implements f {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        private final ClipData f4738a;

        /* renamed from: b  reason: collision with root package name */
        private final int f4739b;

        /* renamed from: c  reason: collision with root package name */
        private final int f4740c;
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        private final Uri f4741d;
        @Nullable

        /* renamed from: e  reason: collision with root package name */
        private final Bundle f4742e;

        g(d dVar) {
            this.f4738a = (ClipData) i.g(dVar.f4732a);
            this.f4739b = i.c(dVar.f4733b, 0, 5, "source");
            this.f4740c = i.f(dVar.f4734c, 1);
            this.f4741d = dVar.f4735d;
            this.f4742e = dVar.f4736e;
        }

        @Nullable
        public ContentInfo a() {
            return null;
        }

        @NonNull
        public ClipData b() {
            return this.f4738a;
        }

        public int getFlags() {
            return this.f4740c;
        }

        public int getSource() {
            return this.f4739b;
        }

        @NonNull
        public String toString() {
            String str;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("ContentInfoCompat{clip=");
            sb2.append(this.f4738a.getDescription());
            sb2.append(", source=");
            sb2.append(c.e(this.f4739b));
            sb2.append(", flags=");
            sb2.append(c.a(this.f4740c));
            String str2 = "";
            if (this.f4741d == null) {
                str = str2;
            } else {
                str = ", hasLinkUri(" + this.f4741d.toString().length() + ")";
            }
            sb2.append(str);
            if (this.f4742e != null) {
                str2 = ", hasExtras";
            }
            sb2.append(str2);
            sb2.append(StyleConstants.SpecialSymbols.PLACEHOLDER_END);
            return sb2.toString();
        }
    }

    c(@NonNull f fVar) {
        this.f4729a = fVar;
    }

    @NonNull
    static String a(int i10) {
        return (i10 & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i10);
    }

    @NonNull
    static String e(int i10) {
        return i10 != 0 ? i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? i10 != 5 ? String.valueOf(i10) : "SOURCE_PROCESS_TEXT" : "SOURCE_AUTOFILL" : "SOURCE_DRAG_AND_DROP" : "SOURCE_INPUT_METHOD" : "SOURCE_CLIPBOARD" : "SOURCE_APP";
    }

    @RequiresApi
    @NonNull
    public static c g(@NonNull ContentInfo contentInfo) {
        return new c(new e(contentInfo));
    }

    @NonNull
    public ClipData b() {
        return this.f4729a.b();
    }

    public int c() {
        return this.f4729a.getFlags();
    }

    public int d() {
        return this.f4729a.getSource();
    }

    @RequiresApi
    @NonNull
    public ContentInfo f() {
        ContentInfo a10 = this.f4729a.a();
        Objects.requireNonNull(a10);
        ContentInfo contentInfo = a10;
        return a10;
    }

    @NonNull
    public String toString() {
        return this.f4729a.toString();
    }
}
