package androidx.appcompat.widget;

import android.content.res.AssetFileDescriptor;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Movie;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import androidx.annotation.RequiresApi;
import androidx.core.content.res.h;
import f0.a;
import java.io.IOException;
import java.io.InputStream;
import org.xmlpull.v1.XmlPullParserException;

class y1 extends Resources {

    /* renamed from: a  reason: collision with root package name */
    private final Resources f1534a;

    public y1(Resources resources) {
        super(resources.getAssets(), resources.getDisplayMetrics(), resources.getConfiguration());
        this.f1534a = resources;
    }

    /* access modifiers changed from: package-private */
    public final Drawable a(int i10) throws Resources.NotFoundException {
        return super.getDrawable(i10);
    }

    public XmlResourceParser getAnimation(int i10) throws Resources.NotFoundException {
        return this.f1534a.getAnimation(i10);
    }

    public boolean getBoolean(int i10) throws Resources.NotFoundException {
        return this.f1534a.getBoolean(i10);
    }

    public int getColor(int i10) throws Resources.NotFoundException {
        return this.f1534a.getColor(i10);
    }

    public ColorStateList getColorStateList(int i10) throws Resources.NotFoundException {
        return this.f1534a.getColorStateList(i10);
    }

    public Configuration getConfiguration() {
        return this.f1534a.getConfiguration();
    }

    public float getDimension(int i10) throws Resources.NotFoundException {
        return this.f1534a.getDimension(i10);
    }

    public int getDimensionPixelOffset(int i10) throws Resources.NotFoundException {
        return this.f1534a.getDimensionPixelOffset(i10);
    }

    public int getDimensionPixelSize(int i10) throws Resources.NotFoundException {
        return this.f1534a.getDimensionPixelSize(i10);
    }

    public DisplayMetrics getDisplayMetrics() {
        return this.f1534a.getDisplayMetrics();
    }

    @RequiresApi
    public Drawable getDrawable(int i10, Resources.Theme theme) throws Resources.NotFoundException {
        return h.f(this.f1534a, i10, theme);
    }

    @RequiresApi
    public Drawable getDrawableForDensity(int i10, int i11) throws Resources.NotFoundException {
        return h.g(this.f1534a, i10, i11, (Resources.Theme) null);
    }

    public float getFraction(int i10, int i11, int i12) {
        return this.f1534a.getFraction(i10, i11, i12);
    }

    public int getIdentifier(String str, String str2, String str3) {
        return this.f1534a.getIdentifier(str, str2, str3);
    }

    public int[] getIntArray(int i10) throws Resources.NotFoundException {
        return this.f1534a.getIntArray(i10);
    }

    public int getInteger(int i10) throws Resources.NotFoundException {
        return this.f1534a.getInteger(i10);
    }

    public XmlResourceParser getLayout(int i10) throws Resources.NotFoundException {
        return this.f1534a.getLayout(i10);
    }

    public Movie getMovie(int i10) throws Resources.NotFoundException {
        return this.f1534a.getMovie(i10);
    }

    public String getQuantityString(int i10, int i11, Object... objArr) throws Resources.NotFoundException {
        return this.f1534a.getQuantityString(i10, i11, objArr);
    }

    public CharSequence getQuantityText(int i10, int i11) throws Resources.NotFoundException {
        return this.f1534a.getQuantityText(i10, i11);
    }

    public String getResourceEntryName(int i10) throws Resources.NotFoundException {
        return this.f1534a.getResourceEntryName(i10);
    }

    public String getResourceName(int i10) throws Resources.NotFoundException {
        return this.f1534a.getResourceName(i10);
    }

    public String getResourcePackageName(int i10) throws Resources.NotFoundException {
        return this.f1534a.getResourcePackageName(i10);
    }

    public String getResourceTypeName(int i10) throws Resources.NotFoundException {
        return this.f1534a.getResourceTypeName(i10);
    }

    public String getString(int i10) throws Resources.NotFoundException {
        return this.f1534a.getString(i10);
    }

    public String[] getStringArray(int i10) throws Resources.NotFoundException {
        return this.f1534a.getStringArray(i10);
    }

    public CharSequence getText(int i10) throws Resources.NotFoundException {
        return this.f1534a.getText(i10);
    }

    public CharSequence[] getTextArray(int i10) throws Resources.NotFoundException {
        return this.f1534a.getTextArray(i10);
    }

    public void getValue(int i10, TypedValue typedValue, boolean z10) throws Resources.NotFoundException {
        this.f1534a.getValue(i10, typedValue, z10);
    }

    @RequiresApi
    public void getValueForDensity(int i10, int i11, TypedValue typedValue, boolean z10) throws Resources.NotFoundException {
        a.a(this.f1534a, i10, i11, typedValue, z10);
    }

    public XmlResourceParser getXml(int i10) throws Resources.NotFoundException {
        return this.f1534a.getXml(i10);
    }

    public TypedArray obtainAttributes(AttributeSet attributeSet, int[] iArr) {
        return this.f1534a.obtainAttributes(attributeSet, iArr);
    }

    public TypedArray obtainTypedArray(int i10) throws Resources.NotFoundException {
        return this.f1534a.obtainTypedArray(i10);
    }

    public InputStream openRawResource(int i10) throws Resources.NotFoundException {
        return this.f1534a.openRawResource(i10);
    }

    public AssetFileDescriptor openRawResourceFd(int i10) throws Resources.NotFoundException {
        return this.f1534a.openRawResourceFd(i10);
    }

    public void parseBundleExtra(String str, AttributeSet attributeSet, Bundle bundle) throws XmlPullParserException {
        this.f1534a.parseBundleExtra(str, attributeSet, bundle);
    }

    public void parseBundleExtras(XmlResourceParser xmlResourceParser, Bundle bundle) throws XmlPullParserException, IOException {
        this.f1534a.parseBundleExtras(xmlResourceParser, bundle);
    }

    public void updateConfiguration(Configuration configuration, DisplayMetrics displayMetrics) {
        super.updateConfiguration(configuration, displayMetrics);
        Resources resources = this.f1534a;
        if (resources != null) {
            resources.updateConfiguration(configuration, displayMetrics);
        }
    }

    @RequiresApi
    public Drawable getDrawableForDensity(int i10, int i11, Resources.Theme theme) {
        return h.g(this.f1534a, i10, i11, theme);
    }

    public String getQuantityString(int i10, int i11) throws Resources.NotFoundException {
        return this.f1534a.getQuantityString(i10, i11);
    }

    public String getString(int i10, Object... objArr) throws Resources.NotFoundException {
        return this.f1534a.getString(i10, objArr);
    }

    public CharSequence getText(int i10, CharSequence charSequence) {
        return this.f1534a.getText(i10, charSequence);
    }

    public void getValue(String str, TypedValue typedValue, boolean z10) throws Resources.NotFoundException {
        this.f1534a.getValue(str, typedValue, z10);
    }

    public InputStream openRawResource(int i10, TypedValue typedValue) throws Resources.NotFoundException {
        return this.f1534a.openRawResource(i10, typedValue);
    }
}
