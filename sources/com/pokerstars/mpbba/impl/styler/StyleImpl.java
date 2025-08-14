package com.pokerstars.mpbba.impl.styler;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.JsonReader;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.pokerstars.mpbba.api.PlatformApplication;
import com.pokerstars.mpbba.api.StyleManager;
import com.pokerstars.mpbba.api.utils.FontsCache;
import com.pokerstars.mpbba.impl.StyleManagerImpl;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpbba.impl.utils.LogUtils;
import com.pokerstars.mpsrv.Logger;
import d0.a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

public class StyleImpl implements StyleManager.Style {
    /* access modifiers changed from: private */
    public final HashMap<String, StyleValue> styleDictionary = new HashMap<>();

    /* renamed from: com.pokerstars.mpbba.impl.styler.StyleImpl$1  reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$android$util$JsonToken;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|6) */
        /* JADX WARNING: Code restructure failed: missing block: B:7:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        static {
            /*
                android.util.JsonToken[] r0 = android.util.JsonToken.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                $SwitchMap$android$util$JsonToken = r0
                android.util.JsonToken r1 = android.util.JsonToken.STRING     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = $SwitchMap$android$util$JsonToken     // Catch:{ NoSuchFieldError -> 0x001d }
                android.util.JsonToken r1 = android.util.JsonToken.BEGIN_OBJECT     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.mpbba.impl.styler.StyleImpl.AnonymousClass1.<clinit>():void");
        }
    }

    static {
        FontsCache fontsCache = PlatformApplication.getInstance().getFontsCache();
        fontsCache.put(StyleConstants.SystemFontNames.DEFAULT, Typeface.DEFAULT);
        fontsCache.put(StyleConstants.SystemFontNames.SYSTEM_BOLD, Typeface.DEFAULT_BOLD);
        fontsCache.put("serif", Typeface.SERIF);
        fontsCache.put("sans-serif", Typeface.SANS_SERIF);
        fontsCache.put(StyleConstants.SystemFontNames.MONOSPACE, Typeface.MONOSPACE);
    }

    private void addCommaForNonLast(StringBuilder sb2, int i10, int i11) {
        if (i10 < i11 - 1) {
            sb2.append(",");
        }
    }

    public static Typeface addLocalTypeFace(String str, Uri uri) {
        Typeface createFromFile = Typeface.createFromFile(uri.getPath());
        PlatformApplication.getInstance().getFontsCache().put(str, createFromFile);
        return createFromFile;
    }

    private void appendTextToStringBuilder(StringBuilder sb2, String str) {
        sb2.append("\"");
        sb2.append(str);
        sb2.append("\"");
    }

    private static Drawable createDrawableFromClassName(String str) {
        Context context = getContext();
        try {
            Object newInstance = Class.forName(str).getConstructor(new Class[]{Context.class}).newInstance(new Object[]{context});
            if (newInstance instanceof Drawable) {
                return (Drawable) newInstance;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    private static Drawable createDrawableFromColor(String str) {
        try {
            return new ColorDrawable(parseRGBAColor(str));
        } catch (Exception unused) {
            return null;
        }
    }

    public static Drawable createDrawableFromResourceId(String str) {
        Context context = getContext();
        try {
            int identifier = context.getResources().getIdentifier(str, "drawable", context.getPackageName());
            if (identifier != 0) {
                return a.b(context, identifier);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    @NonNull
    private static Context getContext() {
        StyleManagerImpl instance = StyleManagerImpl.getInstance();
        if (instance != null) {
            return instance.getContext();
        }
        return PlatformApplication.getInstance().getApplicationContext();
    }

    @Nullable
    public static String getLocalResourceName(String str) {
        if (isLocalResourceProperty(str)) {
            return str.substring(1);
        }
        return null;
    }

    @Nullable
    public static Drawable getResourcesDrawableFromProperty(String str) {
        if (isLocalResourceProperty(str)) {
            str = getLocalResourceName(str);
        }
        Drawable createDrawableFromColor = createDrawableFromColor(str);
        if (createDrawableFromColor == null) {
            createDrawableFromColor = createDrawableFromResourceId(str);
        }
        if (createDrawableFromColor == null) {
            createDrawableFromColor = createDrawableFromClassName(str);
        }
        if (createDrawableFromColor == null) {
            Logger.log(false, "Failed to create a drawable for " + str);
        }
        return createDrawableFromColor;
    }

    private static String getStringFromArray(String[] strArr, int i10) {
        if (strArr == null || strArr.length <= i10) {
            return null;
        }
        return strArr[i10];
    }

    @SuppressLint({"DiscouragedApi"})
    @Nullable
    public static Typeface getTypeface(StyleValue styleValue) {
        String localResourceName;
        String string = styleValue.getString();
        PlatformApplication instance = PlatformApplication.getInstance();
        FontsCache fontsCache = instance.getFontsCache();
        Typeface typeface = fontsCache.get(string);
        if (typeface != null || (localResourceName = getLocalResourceName(styleValue.string)) == null) {
            return typeface;
        }
        Context context = getContext();
        int identifier = context.getResources().getIdentifier(localResourceName, StyleConstants.PropertyNames.FONT, context.getPackageName());
        if (identifier == 0 || string == null) {
            return typeface;
        }
        return fontsCache.get(instance.getApplicationContext(), identifier, string);
    }

    public static boolean isColorProperty(String str) {
        return str != null && str.startsWith(StyleConstants.SpecialSymbols.STYLE_COLOR_PREFIX);
    }

    public static boolean isLocalResourceProperty(String str) {
        return str != null && str.startsWith("&");
    }

    public static boolean isRemoteProperty(StyleValue styleValue) {
        String string;
        if (styleValue == null || (string = styleValue.getString()) == null) {
            return false;
        }
        return isRemoteProperty(string);
    }

    @Nullable
    public static Integer parseColor(String str) {
        if (str != null) {
            try {
                return Integer.valueOf(parseRGBAColor(str));
            } catch (IllegalArgumentException e10) {
                LogUtils.logExceptionWithMessage(false, "Could not parse color from " + str, e10);
            }
        }
        return null;
    }

    public static Float parseFloat(String str) {
        if (str != null) {
            try {
                return Float.valueOf(Float.parseFloat(str));
            } catch (Exception e10) {
                LogUtils.logExceptionWithMessage(false, "Could not parse float from " + str, e10);
            }
        }
        return null;
    }

    public static Integer parseInteger(String str) {
        if (str != null) {
            try {
                return Integer.valueOf(Integer.parseInt(str));
            } catch (Exception e10) {
                LogUtils.logExceptionWithMessage(false, "Could not parse integer from " + str, e10);
            }
        }
        return null;
    }

    private static int parseRGBAColor(String str) {
        if (isColorProperty(str) && str.length() == 9) {
            str = str.charAt(0) + str.substring(7, 9) + str.substring(1, 7);
        }
        return Color.parseColor(str);
    }

    public static Rect parseRect(String str) {
        int i10;
        int i11;
        int i12;
        Rect rect = new Rect();
        String[] parseStringArray = parseStringArray(str);
        int i13 = 0;
        Integer parseInteger = parseInteger(getStringFromArray(parseStringArray, 0));
        Integer parseInteger2 = parseInteger(getStringFromArray(parseStringArray, 1));
        Integer parseInteger3 = parseInteger(getStringFromArray(parseStringArray, 2));
        Integer parseInteger4 = parseInteger(getStringFromArray(parseStringArray, 3));
        if (parseInteger == null) {
            i10 = 0;
        } else {
            i10 = parseInteger.intValue();
        }
        rect.top = i10;
        if (parseInteger2 == null) {
            i11 = 0;
        } else {
            i11 = parseInteger2.intValue();
        }
        rect.right = i11;
        if (parseInteger3 == null) {
            i12 = 0;
        } else {
            i12 = parseInteger3.intValue();
        }
        rect.bottom = i12;
        if (parseInteger4 != null) {
            i13 = parseInteger4.intValue();
        }
        rect.left = i13;
        return rect;
    }

    public static RectF parseRectF(String str) {
        float f10;
        float f11;
        float f12;
        RectF rectF = new RectF();
        String[] parseStringArray = parseStringArray(str);
        Float parseFloat = parseFloat(getStringFromArray(parseStringArray, 0));
        Float parseFloat2 = parseFloat(getStringFromArray(parseStringArray, 1));
        Float parseFloat3 = parseFloat(getStringFromArray(parseStringArray, 2));
        Float parseFloat4 = parseFloat(getStringFromArray(parseStringArray, 3));
        float f13 = 0.0f;
        if (parseFloat == null) {
            f10 = 0.0f;
        } else {
            f10 = parseFloat.floatValue();
        }
        rectF.top = f10;
        if (parseFloat2 == null) {
            f11 = 0.0f;
        } else {
            f11 = parseFloat2.floatValue();
        }
        rectF.right = f11;
        if (parseFloat3 == null) {
            f12 = 0.0f;
        } else {
            f12 = parseFloat3.floatValue();
        }
        rectF.bottom = f12;
        if (parseFloat4 != null) {
            f13 = parseFloat4.floatValue();
        }
        rectF.left = f13;
        return rectF;
    }

    @NonNull
    public static String[] parseStringArray(String str) {
        return str != null ? str.split(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX) : new String[0];
    }

    public void applyParentStyle(StyleImpl styleImpl) {
        HashMap<String, StyleValue> styleDictionary2 = styleImpl.getStyleDictionary();
        for (String next : styleDictionary2.keySet()) {
            if ("base".equals(next) || !this.styleDictionary.containsKey(next)) {
                this.styleDictionary.put(next, styleDictionary2.get(next));
            }
        }
        if (!styleDictionary2.containsKey("base")) {
            this.styleDictionary.remove("base");
        }
    }

    public boolean contains(String str) {
        return this.styleDictionary.containsKey(str);
    }

    public Boolean getBoolean(String str) {
        StyleValue styleValueForPath = getStyleValueForPath(getContext(), str);
        if (styleValueForPath != null) {
            return styleValueForPath.getBoolean();
        }
        return null;
    }

    @Nullable
    public Integer getColor(String str) {
        return parseColor(getStringForPath(str));
    }

    public Drawable getDrawable(String str) {
        String stringForPath = getStringForPath(str);
        if (stringForPath != null) {
            return getResourcesDrawableFromProperty(stringForPath);
        }
        return null;
    }

    @Nullable
    public Float getFloat(String str) {
        return parseFloat(getStringForPath(str));
    }

    public String[] getProperties() {
        return (String[]) this.styleDictionary.keySet().toArray(new String[this.styleDictionary.size()]);
    }

    public Drawable getStateDrawable(String str, String str2) {
        Context context = getContext();
        StyleValue styleValueForPath = getStyleValueForPath(context, str);
        StyleValue styleValueForPath2 = getStyleValueForPath(context, str2);
        if (styleValueForPath2 == null) {
            return getDrawable(str);
        }
        return StyleManagerImpl.getStateListDrawable(styleValueForPath, styleValueForPath2);
    }

    public String getString(String str) {
        return getStringForPath(str);
    }

    @Nullable
    public String getStringForPath(String str) {
        StyleValue styleValueForPath;
        if (str == null || (styleValueForPath = getStyleValueForPath(getContext(), str)) == null) {
            return null;
        }
        return styleValueForPath.getString();
    }

    public StyleManager.Style getStyle(String str) {
        StyleValue styleValueForPath;
        if (str == null || (styleValueForPath = getStyleValueForPath(getContext(), str)) == null) {
            return null;
        }
        return styleValueForPath.getStyle();
    }

    @NonNull
    public HashMap<String, StyleValue> getStyleDictionary() {
        return this.styleDictionary;
    }

    @Nullable
    public StyleValue getStyleValueForPath(@Nullable Context context, @NonNull String str) {
        StyleImpl styleImpl = this;
        StyleValue styleValue = null;
        for (String str2 : str.split("\\.")) {
            if (styleImpl == null || (styleValue = styleImpl.getValue(context, str2)) == null) {
                return null;
            }
            styleImpl = (StyleImpl) styleValue.getStyle();
        }
        return styleValue;
    }

    public StyleValue getValue(@Nullable Context context, @Nullable String str) {
        if (context == null) {
            context = getContext();
        }
        String styleSuffix = PlatformApplication.getInstance().getStyleSuffix(context);
        HashMap<String, StyleValue> hashMap = this.styleDictionary;
        StyleValue styleValue = hashMap.get(str + styleSuffix);
        if (styleValue != null || styleSuffix.length() <= 0) {
            return styleValue;
        }
        return this.styleDictionary.get(str);
    }

    public void setStyle(JsonReader jsonReader) throws IOException {
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            int i10 = AnonymousClass1.$SwitchMap$android$util$JsonToken[jsonReader.peek().ordinal()];
            if (i10 == 1) {
                this.styleDictionary.put(nextName, new StyleValue(jsonReader.nextString()));
            } else if (i10 != 2) {
                jsonReader.skipValue();
            } else {
                jsonReader.beginObject();
                StyleImpl styleImpl = new StyleImpl();
                styleImpl.setStyle(jsonReader);
                this.styleDictionary.put(nextName, new StyleValue((StyleManager.Style) styleImpl));
                jsonReader.endObject();
            }
        }
    }

    @NonNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(StyleConstants.SpecialSymbols.PLACEHOLDER_START);
        ArrayList<String> arrayList = new ArrayList<>(this.styleDictionary.keySet());
        Collections.sort(arrayList);
        int size = arrayList.size();
        int i10 = 0;
        for (String str : arrayList) {
            appendTextToStringBuilder(sb2, str);
            sb2.append(":");
            sb2.append(getValue(getContext(), str));
            addCommaForNonLast(sb2, i10, size);
            i10++;
        }
        sb2.append(StyleConstants.SpecialSymbols.PLACEHOLDER_END);
        return sb2.toString();
    }

    public void updatePropertyFromReference(String str, StyleValue styleValue) {
        this.styleDictionary.put(str, styleValue);
    }

    public static boolean isRemoteProperty(String str) {
        return !isLocalResourceProperty(str) && !isColorProperty(str);
    }

    public static class StyleValue {
        /* access modifiers changed from: private */
        public String string = null;
        private StyleManager.Style style = null;

        public StyleValue(String str) {
            setString(str);
        }

        @Nullable
        private String getMultipleChoiceKey() {
            StyleValue styleValue;
            StyleManager.Style style2 = this.style;
            StyleImpl styleImpl = (StyleImpl) style2;
            if (style2 != null) {
                styleValue = styleImpl.getStyleDictionary().get(StyleConstants.SpecialSymbols.MULTIPLE_CHOICE_KEY);
            } else {
                styleValue = null;
            }
            if (styleValue == null) {
                return null;
            }
            return styleValue.getRawString();
        }

        @Nullable
        private StyleValue resolveMultipleChoice() {
            String multipleChoiceKey = getMultipleChoiceKey();
            if (multipleChoiceKey == null) {
                return this;
            }
            String applyDynamicTransformers = StyleManagerImpl.applyDynamicTransformers(multipleChoiceKey);
            if (applyDynamicTransformers != null) {
                multipleChoiceKey = applyDynamicTransformers;
            }
            StyleImpl styleImpl = (StyleImpl) getRawStyle();
            if (styleImpl == null) {
                return null;
            }
            HashMap a10 = styleImpl.styleDictionary;
            StyleValue styleValue = (StyleValue) a10.get(multipleChoiceKey);
            if (styleValue == null) {
                return (StyleValue) a10.get(StyleConstants.SpecialSymbols.WILD_CARD);
            }
            return styleValue;
        }

        @Nullable
        public Boolean getBoolean() {
            String str = this.string;
            if (str == null) {
                return null;
            }
            return Boolean.valueOf(str);
        }

        @Nullable
        public String getRawString() {
            return this.string;
        }

        @Nullable
        public StyleManager.Style getRawStyle() {
            return this.style;
        }

        @Nullable
        public String getString() {
            StyleValue resolveMultipleChoice = resolveMultipleChoice();
            if (resolveMultipleChoice == null) {
                return null;
            }
            return StyleManagerImpl.applyDynamicTransformers(resolveMultipleChoice.getRawString());
        }

        @Nullable
        public StyleManager.Style getStyle() {
            StyleValue resolveMultipleChoice = resolveMultipleChoice();
            if (resolveMultipleChoice == null) {
                return null;
            }
            return resolveMultipleChoice.getRawStyle();
        }

        public void setString(String str) {
            this.string = str;
            this.style = null;
        }

        public void setStyle(StyleManager.Style style2) {
            this.style = style2;
            this.string = null;
        }

        @NonNull
        public String toString() {
            StyleManager.Style style2 = this.style;
            if (style2 != null) {
                return style2.toString();
            }
            if (this.string == null) {
                return "";
            }
            return "\"" + this.string + "\"";
        }

        public StyleValue(StyleManager.Style style2) {
            setStyle(style2);
        }
    }

    public void setStyle(String str, StyleValue styleValue) {
        this.styleDictionary.put(str, styleValue);
    }
}
