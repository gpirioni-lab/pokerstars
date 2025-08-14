package k4;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Xml;
import androidx.core.content.res.h;
import androidx.lifecycle.m;
import androidx.lifecycle.v;
import androidx.vectordrawable.graphics.drawable.e;
import androidx.vectordrawable.graphics.drawable.j;
import d0.a;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.xmlpull.v1.XmlPullParserException;

@Metadata(bv = {}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0016\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u0001H\u0000\u001a$\u0010\b\u001a\u00020\u0003*\u00020\u00052\b\b\u0001\u0010\u0002\u001a\u00020\u00012\f\u0010\u0007\u001a\b\u0018\u00010\u0006R\u00020\u0005H\u0000\u001a\u001e\u0010\n\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\t\u001a\u00020\u00052\b\b\u0001\u0010\u0002\u001a\u00020\u0001H\u0001\u001a\u0010\u0010\f\u001a\u0004\u0018\u00010\u000b*\u0004\u0018\u00010\u0000H\u0000¨\u0006\r"}, d2 = {"Landroid/content/Context;", "", "resId", "Landroid/graphics/drawable/Drawable;", "a", "Landroid/content/res/Resources;", "Landroid/content/res/Resources$Theme;", "theme", "b", "resources", "d", "Landroidx/lifecycle/m;", "c", "coil-base_release"}, k = 2, mv = {1, 4, 0})
public final class c {
    @NotNull
    public static final Drawable a(@NotNull Context context, int i10) {
        Drawable b10 = a.b(context, i10);
        if (b10 != null) {
            return b10;
        }
        throw new IllegalStateException(("Invalid resource ID: " + i10).toString());
    }

    @NotNull
    public static final Drawable b(@NotNull Resources resources, int i10, Resources.Theme theme) {
        Drawable f10 = h.f(resources, i10, theme);
        if (f10 != null) {
            return f10;
        }
        throw new IllegalStateException(("Invalid resource ID: " + i10).toString());
    }

    public static final m c(Context context) {
        while (!(context instanceof v)) {
            if (!(context instanceof ContextWrapper)) {
                return null;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return ((v) context).getLifecycle();
    }

    @NotNull
    @SuppressLint({"ResourceType"})
    public static final Drawable d(@NotNull Context context, @NotNull Resources resources, int i10) {
        String name;
        XmlResourceParser xml = resources.getXml(i10);
        int next = xml.next();
        while (next != 2 && next != 1) {
            next = xml.next();
        }
        if (next == 2) {
            if (Build.VERSION.SDK_INT < 24 && (name = xml.getName()) != null) {
                int hashCode = name.hashCode();
                if (hashCode != -820387517) {
                    if (hashCode == 2118620333 && name.equals("animated-vector")) {
                        return e.b(context, resources, xml, Xml.asAttributeSet(xml), context.getTheme());
                    }
                } else if (name.equals("vector")) {
                    return j.c(resources, xml, Xml.asAttributeSet(xml), context.getTheme());
                }
            }
            return b(resources, i10, context.getTheme());
        }
        throw new XmlPullParserException("No start tag found.");
    }
}
