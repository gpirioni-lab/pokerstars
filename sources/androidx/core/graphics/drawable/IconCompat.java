package androidx.core.graphics.drawable;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.core.util.i;
import androidx.versionedparcelable.CustomVersionedParcelable;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;

public class IconCompat extends CustomVersionedParcelable {

    /* renamed from: k  reason: collision with root package name */
    static final PorterDuff.Mode f4472k = PorterDuff.Mode.SRC_IN;

    /* renamed from: a  reason: collision with root package name */
    public int f4473a;

    /* renamed from: b  reason: collision with root package name */
    Object f4474b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    public byte[] f4475c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    public Parcelable f4476d;

    /* renamed from: e  reason: collision with root package name */
    public int f4477e;

    /* renamed from: f  reason: collision with root package name */
    public int f4478f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    public ColorStateList f4479g;

    /* renamed from: h  reason: collision with root package name */
    PorterDuff.Mode f4480h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    public String f4481i;
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    public String f4482j;

    @RequiresApi
    static class a {
        static IconCompat a(@NonNull Object obj) {
            i.g(obj);
            int d10 = d(obj);
            if (d10 == 2) {
                return IconCompat.i((Resources) null, c(obj), b(obj));
            }
            if (d10 == 4) {
                return IconCompat.g(e(obj));
            }
            if (d10 == 6) {
                return IconCompat.d(e(obj));
            }
            IconCompat iconCompat = new IconCompat(-1);
            iconCompat.f4474b = obj;
            return iconCompat;
        }

        static int b(@NonNull Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return c.a(obj);
            }
            try {
                return ((Integer) obj.getClass().getMethod("getResId", new Class[0]).invoke(obj, new Object[0])).intValue();
            } catch (IllegalAccessException e10) {
                Log.e("IconCompat", "Unable to get icon resource", e10);
                return 0;
            } catch (InvocationTargetException e11) {
                Log.e("IconCompat", "Unable to get icon resource", e11);
                return 0;
            } catch (NoSuchMethodException e12) {
                Log.e("IconCompat", "Unable to get icon resource", e12);
                return 0;
            }
        }

        @Nullable
        static String c(@NonNull Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return c.b(obj);
            }
            try {
                return (String) obj.getClass().getMethod("getResPackage", new Class[0]).invoke(obj, new Object[0]);
            } catch (IllegalAccessException e10) {
                Log.e("IconCompat", "Unable to get icon package", e10);
                return null;
            } catch (InvocationTargetException e11) {
                Log.e("IconCompat", "Unable to get icon package", e11);
                return null;
            } catch (NoSuchMethodException e12) {
                Log.e("IconCompat", "Unable to get icon package", e12);
                return null;
            }
        }

        static int d(@NonNull Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return c.c(obj);
            }
            try {
                return ((Integer) obj.getClass().getMethod("getType", new Class[0]).invoke(obj, new Object[0])).intValue();
            } catch (IllegalAccessException e10) {
                Log.e("IconCompat", "Unable to get icon type " + obj, e10);
                return -1;
            } catch (InvocationTargetException e11) {
                Log.e("IconCompat", "Unable to get icon type " + obj, e11);
                return -1;
            } catch (NoSuchMethodException e12) {
                Log.e("IconCompat", "Unable to get icon type " + obj, e12);
                return -1;
            }
        }

        @Nullable
        static Uri e(@NonNull Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return c.d(obj);
            }
            try {
                return (Uri) obj.getClass().getMethod("getUri", new Class[0]).invoke(obj, new Object[0]);
            } catch (IllegalAccessException e10) {
                Log.e("IconCompat", "Unable to get icon uri", e10);
                return null;
            } catch (InvocationTargetException e11) {
                Log.e("IconCompat", "Unable to get icon uri", e11);
                return null;
            } catch (NoSuchMethodException e12) {
                Log.e("IconCompat", "Unable to get icon uri", e12);
                return null;
            }
        }

        static Drawable f(Icon icon, Context context) {
            return icon.loadDrawable(context);
        }

        static Icon g(IconCompat iconCompat, Context context) {
            Icon icon;
            switch (iconCompat.f4473a) {
                case -1:
                    return (Icon) iconCompat.f4474b;
                case 1:
                    icon = Icon.createWithBitmap((Bitmap) iconCompat.f4474b);
                    break;
                case 2:
                    icon = Icon.createWithResource(iconCompat.l(), iconCompat.f4477e);
                    break;
                case 3:
                    icon = Icon.createWithData((byte[]) iconCompat.f4474b, iconCompat.f4477e, iconCompat.f4478f);
                    break;
                case 4:
                    icon = Icon.createWithContentUri((String) iconCompat.f4474b);
                    break;
                case 5:
                    if (Build.VERSION.SDK_INT < 26) {
                        icon = Icon.createWithBitmap(IconCompat.c((Bitmap) iconCompat.f4474b, false));
                        break;
                    } else {
                        icon = b.b((Bitmap) iconCompat.f4474b);
                        break;
                    }
                case 6:
                    int i10 = Build.VERSION.SDK_INT;
                    if (i10 >= 30) {
                        icon = d.a(iconCompat.n());
                        break;
                    } else if (context != null) {
                        InputStream o10 = iconCompat.o(context);
                        if (o10 != null) {
                            if (i10 < 26) {
                                icon = Icon.createWithBitmap(IconCompat.c(BitmapFactory.decodeStream(o10), false));
                                break;
                            } else {
                                icon = b.b(BitmapFactory.decodeStream(o10));
                                break;
                            }
                        } else {
                            throw new IllegalStateException("Cannot load adaptive icon from uri: " + iconCompat.n());
                        }
                    } else {
                        throw new IllegalArgumentException("Context is required to resolve the file uri of the icon: " + iconCompat.n());
                    }
                default:
                    throw new IllegalArgumentException("Unknown type");
            }
            ColorStateList colorStateList = iconCompat.f4479g;
            if (colorStateList != null) {
                icon.setTintList(colorStateList);
            }
            PorterDuff.Mode mode = iconCompat.f4480h;
            if (mode != IconCompat.f4472k) {
                icon.setTintMode(mode);
            }
            return icon;
        }
    }

    @RequiresApi
    static class b {
        static Drawable a(Drawable drawable, Drawable drawable2) {
            return new AdaptiveIconDrawable(drawable, drawable2);
        }

        static Icon b(Bitmap bitmap) {
            return Icon.createWithAdaptiveBitmap(bitmap);
        }
    }

    @RequiresApi
    static class c {
        static int a(Object obj) {
            return ((Icon) obj).getResId();
        }

        static String b(Object obj) {
            return ((Icon) obj).getResPackage();
        }

        static int c(Object obj) {
            return ((Icon) obj).getType();
        }

        static Uri d(Object obj) {
            return ((Icon) obj).getUri();
        }
    }

    @RequiresApi
    static class d {
        static Icon a(Uri uri) {
            return Icon.createWithAdaptiveBitmapContentUri(uri);
        }
    }

    public IconCompat() {
        this.f4473a = -1;
        this.f4475c = null;
        this.f4476d = null;
        this.f4477e = 0;
        this.f4478f = 0;
        this.f4479g = null;
        this.f4480h = f4472k;
        this.f4481i = null;
    }

    @RequiresApi
    @Nullable
    public static IconCompat b(@NonNull Icon icon) {
        return a.a(icon);
    }

    @VisibleForTesting
    static Bitmap c(Bitmap bitmap, boolean z10) {
        int min = (int) (((float) Math.min(bitmap.getWidth(), bitmap.getHeight())) * 0.6666667f);
        Bitmap createBitmap = Bitmap.createBitmap(min, min, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint(3);
        float f10 = (float) min;
        float f11 = 0.5f * f10;
        float f12 = 0.9166667f * f11;
        if (z10) {
            float f13 = 0.010416667f * f10;
            paint.setColor(0);
            paint.setShadowLayer(f13, 0.0f, f10 * 0.020833334f, 1023410176);
            canvas.drawCircle(f11, f11, f12, paint);
            paint.setShadowLayer(f13, 0.0f, 0.0f, 503316480);
            canvas.drawCircle(f11, f11, f12, paint);
            paint.clearShadowLayer();
        }
        paint.setColor(-16777216);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        Matrix matrix = new Matrix();
        matrix.setTranslate(((float) (-(bitmap.getWidth() - min))) / 2.0f, ((float) (-(bitmap.getHeight() - min))) / 2.0f);
        bitmapShader.setLocalMatrix(matrix);
        paint.setShader(bitmapShader);
        canvas.drawCircle(f11, f11, f12, paint);
        canvas.setBitmap((Bitmap) null);
        return createBitmap;
    }

    @NonNull
    public static IconCompat d(@NonNull Uri uri) {
        androidx.core.util.c.c(uri);
        return e(uri.toString());
    }

    @NonNull
    public static IconCompat e(@NonNull String str) {
        androidx.core.util.c.c(str);
        IconCompat iconCompat = new IconCompat(6);
        iconCompat.f4474b = str;
        return iconCompat;
    }

    @NonNull
    public static IconCompat f(@NonNull Bitmap bitmap) {
        androidx.core.util.c.c(bitmap);
        IconCompat iconCompat = new IconCompat(1);
        iconCompat.f4474b = bitmap;
        return iconCompat;
    }

    @NonNull
    public static IconCompat g(@NonNull Uri uri) {
        androidx.core.util.c.c(uri);
        return h(uri.toString());
    }

    @NonNull
    public static IconCompat h(@NonNull String str) {
        androidx.core.util.c.c(str);
        IconCompat iconCompat = new IconCompat(4);
        iconCompat.f4474b = str;
        return iconCompat;
    }

    @NonNull
    public static IconCompat i(@Nullable Resources resources, @NonNull String str, int i10) {
        androidx.core.util.c.c(str);
        if (i10 != 0) {
            IconCompat iconCompat = new IconCompat(2);
            iconCompat.f4477e = i10;
            if (resources != null) {
                try {
                    iconCompat.f4474b = resources.getResourceName(i10);
                } catch (Resources.NotFoundException unused) {
                    throw new IllegalArgumentException("Icon resource cannot be found");
                }
            } else {
                iconCompat.f4474b = str;
            }
            iconCompat.f4482j = str;
            return iconCompat;
        }
        throw new IllegalArgumentException("Drawable resource ID must not be 0");
    }

    private static String t(int i10) {
        switch (i10) {
            case 1:
                return "BITMAP";
            case 2:
                return "RESOURCE";
            case 3:
                return "DATA";
            case 4:
                return "URI";
            case 5:
                return "BITMAP_MASKABLE";
            case 6:
                return "URI_MASKABLE";
            default:
                return "UNKNOWN";
        }
    }

    @Nullable
    public Bitmap j() {
        int i10 = this.f4473a;
        if (i10 == -1 && Build.VERSION.SDK_INT >= 23) {
            Object obj = this.f4474b;
            if (obj instanceof Bitmap) {
                return (Bitmap) obj;
            }
            return null;
        } else if (i10 == 1) {
            return (Bitmap) this.f4474b;
        } else {
            if (i10 == 5) {
                return c((Bitmap) this.f4474b, true);
            }
            throw new IllegalStateException("called getBitmap() on " + this);
        }
    }

    public int k() {
        int i10 = this.f4473a;
        if (i10 == -1 && Build.VERSION.SDK_INT >= 23) {
            return a.b(this.f4474b);
        }
        if (i10 == 2) {
            return this.f4477e;
        }
        throw new IllegalStateException("called getResId() on " + this);
    }

    @NonNull
    public String l() {
        int i10 = this.f4473a;
        if (i10 == -1 && Build.VERSION.SDK_INT >= 23) {
            return a.c(this.f4474b);
        }
        if (i10 == 2) {
            String str = this.f4482j;
            if (str == null || TextUtils.isEmpty(str)) {
                return ((String) this.f4474b).split(":", -1)[0];
            }
            return this.f4482j;
        }
        throw new IllegalStateException("called getResPackage() on " + this);
    }

    public int m() {
        int i10 = this.f4473a;
        if (i10 != -1 || Build.VERSION.SDK_INT < 23) {
            return i10;
        }
        return a.d(this.f4474b);
    }

    @NonNull
    public Uri n() {
        int i10 = this.f4473a;
        if (i10 == -1 && Build.VERSION.SDK_INT >= 23) {
            return a.e(this.f4474b);
        }
        if (i10 == 4 || i10 == 6) {
            return Uri.parse((String) this.f4474b);
        }
        throw new IllegalStateException("called getUri() on " + this);
    }

    @Nullable
    public InputStream o(@NonNull Context context) {
        Uri n10 = n();
        String scheme = n10.getScheme();
        if ("content".equals(scheme) || "file".equals(scheme)) {
            try {
                return context.getContentResolver().openInputStream(n10);
            } catch (Exception e10) {
                Log.w("IconCompat", "Unable to load image from URI: " + n10, e10);
                return null;
            }
        } else {
            try {
                return new FileInputStream(new File((String) this.f4474b));
            } catch (FileNotFoundException e11) {
                Log.w("IconCompat", "Unable to load image from path: " + n10, e11);
                return null;
            }
        }
    }

    public void p() {
        this.f4480h = PorterDuff.Mode.valueOf(this.f4481i);
        switch (this.f4473a) {
            case -1:
                Parcelable parcelable = this.f4476d;
                if (parcelable != null) {
                    this.f4474b = parcelable;
                    return;
                }
                throw new IllegalArgumentException("Invalid icon");
            case 1:
            case 5:
                Parcelable parcelable2 = this.f4476d;
                if (parcelable2 != null) {
                    this.f4474b = parcelable2;
                    return;
                }
                byte[] bArr = this.f4475c;
                this.f4474b = bArr;
                this.f4473a = 3;
                this.f4477e = 0;
                this.f4478f = bArr.length;
                return;
            case 2:
            case 4:
            case 6:
                String str = new String(this.f4475c, Charset.forName("UTF-16"));
                this.f4474b = str;
                if (this.f4473a == 2 && this.f4482j == null) {
                    this.f4482j = str.split(":", -1)[0];
                    return;
                }
                return;
            case 3:
                this.f4474b = this.f4475c;
                return;
            default:
                return;
        }
    }

    public void q(boolean z10) {
        this.f4481i = this.f4480h.name();
        switch (this.f4473a) {
            case -1:
                if (!z10) {
                    this.f4476d = (Parcelable) this.f4474b;
                    return;
                }
                throw new IllegalArgumentException("Can't serialize Icon created with IconCompat#createFromIcon");
            case 1:
            case 5:
                if (z10) {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    ((Bitmap) this.f4474b).compress(Bitmap.CompressFormat.PNG, 90, byteArrayOutputStream);
                    this.f4475c = byteArrayOutputStream.toByteArray();
                    return;
                }
                this.f4476d = (Parcelable) this.f4474b;
                return;
            case 2:
                this.f4475c = ((String) this.f4474b).getBytes(Charset.forName("UTF-16"));
                return;
            case 3:
                this.f4475c = (byte[]) this.f4474b;
                return;
            case 4:
            case 6:
                this.f4475c = this.f4474b.toString().getBytes(Charset.forName("UTF-16"));
                return;
            default:
                return;
        }
    }

    @RequiresApi
    @NonNull
    @Deprecated
    public Icon r() {
        return s((Context) null);
    }

    @RequiresApi
    @NonNull
    public Icon s(@Nullable Context context) {
        if (Build.VERSION.SDK_INT >= 23) {
            return a.g(this, context);
        }
        throw new UnsupportedOperationException("This method is only supported on API level 23+");
    }

    @NonNull
    public String toString() {
        if (this.f4473a == -1) {
            return String.valueOf(this.f4474b);
        }
        StringBuilder sb2 = new StringBuilder("Icon(typ=");
        sb2.append(t(this.f4473a));
        switch (this.f4473a) {
            case 1:
            case 5:
                sb2.append(" size=");
                sb2.append(((Bitmap) this.f4474b).getWidth());
                sb2.append("x");
                sb2.append(((Bitmap) this.f4474b).getHeight());
                break;
            case 2:
                sb2.append(" pkg=");
                sb2.append(this.f4482j);
                sb2.append(" id=");
                sb2.append(String.format("0x%08x", new Object[]{Integer.valueOf(k())}));
                break;
            case 3:
                sb2.append(" len=");
                sb2.append(this.f4477e);
                if (this.f4478f != 0) {
                    sb2.append(" off=");
                    sb2.append(this.f4478f);
                    break;
                }
                break;
            case 4:
            case 6:
                sb2.append(" uri=");
                sb2.append(this.f4474b);
                break;
        }
        if (this.f4479g != null) {
            sb2.append(" tint=");
            sb2.append(this.f4479g);
        }
        if (this.f4480h != f4472k) {
            sb2.append(" mode=");
            sb2.append(this.f4480h);
        }
        sb2.append(")");
        return sb2.toString();
    }

    IconCompat(int i10) {
        this.f4475c = null;
        this.f4476d = null;
        this.f4477e = 0;
        this.f4478f = 0;
        this.f4479g = null;
        this.f4480h = f4472k;
        this.f4481i = null;
        this.f4473a = i10;
    }
}
