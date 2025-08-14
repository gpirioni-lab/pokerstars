package com.urbanairship.util;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.a;

public class AttributeSetConfigParser implements ConfigParser {

    /* renamed from: a  reason: collision with root package name */
    private final Context f38000a;

    /* renamed from: b  reason: collision with root package name */
    private final AttributeSet f38001b;

    public AttributeSetConfigParser(@NonNull Context context, @NonNull AttributeSet attributeSet) {
        this.f38000a = context;
        this.f38001b = attributeSet;
    }

    public boolean getBoolean(@NonNull String str, boolean z10) {
        int attributeResourceValue = this.f38001b.getAttributeResourceValue((String) null, str, 0);
        if (attributeResourceValue != 0) {
            return this.f38000a.getResources().getBoolean(attributeResourceValue);
        }
        return this.f38001b.getAttributeBooleanValue((String) null, str, z10);
    }

    public int getColor(@NonNull String str, int i10) {
        int attributeResourceValue = this.f38001b.getAttributeResourceValue((String) null, str, 0);
        if (attributeResourceValue != 0) {
            return a.getColor(this.f38000a, attributeResourceValue);
        }
        String string = getString(str);
        if (UAStringUtil.isEmpty(string)) {
            return i10;
        }
        return Color.parseColor(string);
    }

    public int getCount() {
        return this.f38001b.getAttributeCount();
    }

    public int getDrawableResourceId(@NonNull String str) {
        int attributeResourceValue = this.f38001b.getAttributeResourceValue((String) null, str, 0);
        if (attributeResourceValue != 0) {
            return attributeResourceValue;
        }
        String attributeValue = this.f38001b.getAttributeValue((String) null, str);
        if (attributeValue != null) {
            return this.f38000a.getResources().getIdentifier(attributeValue, "drawable", this.f38000a.getPackageName());
        }
        return 0;
    }

    public int getInt(@NonNull String str, int i10) {
        String string = getString(str);
        if (UAStringUtil.isEmpty(string)) {
            return i10;
        }
        return Integer.parseInt(string);
    }

    public long getLong(@NonNull String str, long j10) {
        String string = getString(str);
        if (UAStringUtil.isEmpty(string)) {
            return j10;
        }
        return Long.parseLong(string);
    }

    @Nullable
    public String getName(int i10) {
        if (i10 < getCount() && i10 >= 0) {
            return this.f38001b.getAttributeName(i10);
        }
        throw new IndexOutOfBoundsException("Index out of bounds: " + i10 + " count: " + getCount());
    }

    public int getRawResourceId(@NonNull String str) {
        int attributeResourceValue = this.f38001b.getAttributeResourceValue((String) null, str, 0);
        if (attributeResourceValue != 0) {
            return attributeResourceValue;
        }
        String attributeValue = this.f38001b.getAttributeValue((String) null, str);
        if (attributeValue != null) {
            return this.f38000a.getResources().getIdentifier(attributeValue, "raw", this.f38000a.getPackageName());
        }
        return 0;
    }

    @Nullable
    public String getString(@NonNull String str) {
        int attributeResourceValue = this.f38001b.getAttributeResourceValue((String) null, str, 0);
        if (attributeResourceValue != 0) {
            return this.f38000a.getString(attributeResourceValue);
        }
        return this.f38001b.getAttributeValue((String) null, str);
    }

    @Nullable
    public String[] getStringArray(@NonNull String str) {
        int attributeResourceValue = this.f38001b.getAttributeResourceValue((String) null, str, 0);
        if (attributeResourceValue != 0) {
            return this.f38000a.getResources().getStringArray(attributeResourceValue);
        }
        String attributeValue = this.f38001b.getAttributeValue((String) null, str);
        if (attributeValue == null) {
            return new String[0];
        }
        return attributeValue.split("[, ]+");
    }

    @NonNull
    public String getString(@NonNull String str, @NonNull String str2) {
        String string = getString(str);
        return string == null ? str2 : string;
    }
}
