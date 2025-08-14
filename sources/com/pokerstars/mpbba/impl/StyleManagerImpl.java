package com.pokerstars.mpbba.impl;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.text.TextUtils;
import android.util.JsonReader;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import com.pokerstars.mpbba.R;
import com.pokerstars.mpbba.api.PlatformApplication;
import com.pokerstars.mpbba.api.StyleManager;
import com.pokerstars.mpbba.api.Transformer;
import com.pokerstars.mpbba.api.utils.SizeType;
import com.pokerstars.mpbba.impl.activities.DialogActivityImpl;
import com.pokerstars.mpbba.impl.components.MessageBoxFragmentImpl;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpbba.impl.styler.StyleImpl;
import com.pokerstars.mpbba.impl.utils.DisplayUtils;
import com.pokerstars.mpbba.impl.utils.LogUtils;
import com.pokerstars.mpsrv.Logger;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.ref.WeakReference;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

public class StyleManagerImpl {
    private static final String STYLE_MANAGER_IMPL_SHARED_PREFERENCES_KEY = "StyleManagerImplSharedPreferencesKey";
    public static final String TAG = "STM";
    @Nullable
    private static StyleManagerImpl styleManagerImpl;
    private WeakReference<Context> applyStyleContext = new WeakReference<>((Object) null);
    private StyleImpl containerStyle = new StyleImpl();
    private final HashMap<String, PropertyApplier<?>> propertyApplyMap = new HashMap<>();
    private final HashMap<String, Transformer> transformers = new HashMap<>();

    /* renamed from: com.pokerstars.mpbba.impl.StyleManagerImpl$18  reason: invalid class name */
    static /* synthetic */ class AnonymousClass18 {
        static final /* synthetic */ int[] $SwitchMap$com$pokerstars$mpbba$api$utils$SizeType;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|6) */
        /* JADX WARNING: Code restructure failed: missing block: B:7:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        static {
            /*
                com.pokerstars.mpbba.api.utils.SizeType[] r0 = com.pokerstars.mpbba.api.utils.SizeType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                $SwitchMap$com$pokerstars$mpbba$api$utils$SizeType = r0
                com.pokerstars.mpbba.api.utils.SizeType r1 = com.pokerstars.mpbba.api.utils.SizeType.PX     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$api$utils$SizeType     // Catch:{ NoSuchFieldError -> 0x001d }
                com.pokerstars.mpbba.api.utils.SizeType r1 = com.pokerstars.mpbba.api.utils.SizeType.PERCENT     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.mpbba.impl.StyleManagerImpl.AnonymousClass18.<clinit>():void");
        }
    }

    public static class CustomizedStateListDrawable extends StateListDrawable {
        private Drawable current;
        private Drawable defaultDrawable;
        private Drawable pressedDrawable;
        private boolean useCustomMode = false;

        public void addState(int[] iArr, Drawable drawable) {
            super.addState(iArr, drawable);
            if (iArr.length == 0) {
                this.defaultDrawable = drawable;
            } else {
                this.pressedDrawable = drawable;
            }
        }

        @NonNull
        public Drawable getCurrent() {
            if (!this.useCustomMode) {
                return super.getCurrent();
            }
            Drawable drawable = this.current;
            if (drawable == null) {
                return this;
            }
            return drawable;
        }

        public boolean setState(@NonNull int[] iArr) {
            if (!this.useCustomMode) {
                return super.setState(iArr);
            }
            Drawable drawable = this.current;
            this.current = this.defaultDrawable;
            if (this.pressedDrawable != null) {
                for (int i10 : iArr) {
                    if (i10 == 16842919) {
                        this.current = this.pressedDrawable;
                    }
                }
            }
            if (drawable != null) {
                return true;
            }
            return false;
        }

        public void setUseCustomMode(boolean z10) {
            this.useCustomMode = z10;
        }
    }

    public static abstract class PropertyApplier<T> {
        private final Class<T> type;

        public PropertyApplier(Class<T> cls) {
            this.type = cls;
        }

        public abstract void apply(T t10, StyleManager.Style style, StyleImpl.StyleValue styleValue);

        public boolean canApply(Object obj) {
            return obj != null && this.type.isAssignableFrom(obj.getClass());
        }
    }

    public static class StateListDrawableHelper {
        private Drawable defaultDrawable = null;
        private Drawable pressedDrawable = null;

        public CustomizedStateListDrawable build() {
            CustomizedStateListDrawable customizedStateListDrawable = new CustomizedStateListDrawable();
            Drawable drawable = this.pressedDrawable;
            if (drawable != null) {
                customizedStateListDrawable.addState(new int[]{16842919}, drawable);
            }
            Drawable drawable2 = this.defaultDrawable;
            if (drawable2 != null) {
                customizedStateListDrawable.addState(new int[0], drawable2);
            }
            return customizedStateListDrawable;
        }

        public void setDefaultDrawable(Drawable drawable) {
            this.defaultDrawable = drawable;
        }

        public void setPressedDrawable(Drawable drawable) {
            this.pressedDrawable = drawable;
        }
    }

    public interface StyleManagerRunnableInterface {
        void run(@NonNull StyleManagerImpl styleManagerImpl) throws StyleManager.StyleException;
    }

    public StyleManagerImpl() {
        initPropertyApplyMap();
    }

    private void addSource(@Nullable String str, @Nullable String str2, boolean z10, boolean z11) throws StyleManager.StyleException {
        if (z10) {
            this.containerStyle = new StyleImpl();
        }
        if (str2 == null) {
            try {
                processLocalFile(getContext(), str);
            } catch (Throwable th2) {
                this.containerStyle = new StyleImpl();
                throw new StyleManager.StyleException(th2);
            }
        } else {
            addStylesFromStream(new ByteArrayInputStream(str2.getBytes(StandardCharsets.UTF_8)));
        }
        if (z11) {
            applyStaticTransformers();
            applyParentStyles();
            StyleImpl styleImpl = this.containerStyle;
            applyReferencedProperties((String) null, (String) null, styleImpl, 0, styleImpl.getStyleDictionary().size());
            verifyStyles(this.containerStyle, (String) null, 0);
        }
    }

    private void addStylesFromStream(InputStream inputStream) throws IOException {
        HashMap<String, StyleImpl.StyleValue> styleDictionary = readJsonStream(inputStream).getStyleDictionary();
        for (String next : styleDictionary.keySet()) {
            this.containerStyle.setStyle(next, styleDictionary.get(next));
        }
    }

    private void appendExclusiveIfHasAny(StringBuilder sb2, @NonNull String str, int i10, int i11) {
        int i12 = i10 + 1;
        if (i12 < i11) {
            sb2.append(str.substring(i12, i11));
        }
    }

    @Nullable
    public static String applyDynamicTransformers(@Nullable String str) {
        StyleManagerImpl instance = getInstance();
        if (instance == null) {
            return null;
        }
        try {
            String evaluateTransformerString = instance.evaluateTransformerString(str, false);
            if (evaluateTransformerString == null) {
                return str;
            }
            return evaluateTransformerString;
        } catch (StyleManager.StyleException e10) {
            LogUtils.logExceptionWithMessage(false, "applyDynamicTrasformers failed", e10);
            return null;
        }
    }

    private void applyParentStyles() {
        StyleImpl styleImpl;
        Collection<StyleImpl.StyleValue> values = getStyles().values();
        int size = values.size();
        for (StyleImpl.StyleValue next : values) {
            int i10 = 0;
            StyleImpl styleImpl2 = null;
            while (true) {
                StyleImpl styleImpl3 = (StyleImpl) next.getRawStyle();
                if (styleImpl3 != null) {
                    StyleImpl.StyleValue styleValue = styleImpl3.getStyleDictionary().get("base");
                    if (styleValue != null) {
                        String rawString = styleValue.getRawString();
                        if (rawString != null) {
                            styleImpl = getReferencedStyle(rawString);
                            if (styleImpl != null) {
                                styleImpl3.applyParentStyle(styleImpl);
                            }
                        } else {
                            styleImpl = null;
                        }
                        if (i10 < size) {
                            styleImpl2 = styleImpl;
                        } else {
                            throw new IllegalArgumentException("applyParentStyles() - Found cycle which contains " + rawString);
                        }
                    } else {
                        styleImpl2 = null;
                    }
                }
                i10++;
                if (styleImpl2 == null) {
                }
            }
        }
    }

    private void applyReferencedProperties(String str, String str2, StyleImpl styleImpl, int i10, int i11) {
        if (i10 <= i11) {
            HashMap<String, StyleImpl.StyleValue> styleDictionary = styleImpl.getStyleDictionary();
            Iterator it = new ArrayList(styleDictionary.keySet()).iterator();
            while (it.hasNext()) {
                String str3 = (String) it.next();
                StyleImpl.StyleValue styleValue = styleDictionary.get(str3);
                int i12 = i10;
                if (i10 == 0) {
                    str = str3;
                }
                do {
                    if (styleValue != null) {
                        String rawString = styleValue.getRawString();
                        StyleManager.Style rawStyle = styleValue.getRawStyle();
                        if (rawString != null) {
                            if (isStyleReferenceValue(styleValue) && (styleValue = getReferencedValue(rawString)) != null) {
                                styleImpl.updatePropertyFromReference(str3, styleValue);
                            }
                        } else if (rawStyle != null) {
                            applyReferencedProperties(str, str3, (StyleImpl) rawStyle, i10 + 1, i11);
                            styleValue = null;
                        }
                        i12++;
                    }
                    if (i12 >= i11) {
                        break;
                    }
                } while (styleValue != null);
            }
            return;
        }
        throw new IllegalArgumentException("applyReferencedProperties() - Found cycle under style " + str + " which contains propertyName " + str2);
    }

    private void applyStaticTransformers() throws StyleManager.StyleException {
        applyTransformers(this.containerStyle, true);
    }

    private boolean applyTransformers(@NonNull StyleImpl styleImpl, boolean z10) throws StyleManager.StyleException {
        HashMap<String, StyleImpl.StyleValue> styleDictionary = styleImpl.getStyleDictionary();
        HashMap hashMap = new HashMap();
        HashSet hashSet = new HashSet();
        for (Map.Entry next : styleDictionary.entrySet()) {
            String str = (String) next.getKey();
            StyleImpl.StyleValue styleValue = (StyleImpl.StyleValue) next.getValue();
            String evaluateTransformerString = evaluateTransformerString(str, z10);
            String str2 = null;
            boolean z11 = false;
            StyleImpl styleImpl2 = (StyleImpl) styleValue.getRawStyle();
            if (styleImpl2 != null) {
                z11 = applyTransformers(styleImpl2, z10);
            } else {
                str2 = evaluateTransformerString(styleValue.getRawString(), z10);
                if (str2 != null) {
                    styleValue = new StyleImpl.StyleValue(str2);
                }
            }
            if (evaluateTransformerString != null) {
                hashMap.put(evaluateTransformerString, styleValue);
                hashSet.add(str);
            } else if (z11 || str2 != null) {
                hashMap.put(str, styleValue);
            }
        }
        boolean z12 = !hashMap.isEmpty();
        if (z12) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                styleDictionary.remove((String) it.next());
            }
            styleDictionary.putAll(hashMap);
        }
        return z12;
    }

    @NonNull
    public static String buildPath(@NonNull String[] strArr) {
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < strArr.length; i10++) {
            sb2.append(strArr[i10]);
            if (i10 != strArr.length - 1) {
                sb2.append(".");
            }
        }
        return sb2.toString();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0032, code lost:
        r14 = r1.substring(r10 + 1, r13);
     */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x006c  */
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.lang.String evaluateTransformerString(@androidx.annotation.Nullable java.lang.String r17, boolean r18) throws com.pokerstars.mpbba.api.StyleManager.StyleException {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r4 = 2
            java.lang.String r5 = "STM"
            r6 = 0
            r7 = 1
            if (r1 == 0) goto L_0x0086
            int r8 = r17.length()
            r9 = -1
            r10 = 1
            r11 = 0
            r12 = 0
        L_0x0018:
            if (r10 == 0) goto L_0x0087
            java.lang.String r10 = "{"
            int r10 = r1.indexOf(r10, r12)
            if (r10 < 0) goto L_0x0069
            java.lang.String r12 = "}"
            int r12 = r1.indexOf(r12, r10)
            if (r12 <= 0) goto L_0x0069
            java.lang.String r13 = "."
            int r13 = r1.indexOf(r13, r10)
            if (r13 <= 0) goto L_0x0069
            int r14 = r10 + 1
            java.lang.String r14 = r1.substring(r14, r13)
            java.util.HashMap<java.lang.String, com.pokerstars.mpbba.api.Transformer> r15 = r0.transformers
            java.lang.Object r15 = r15.get(r14)
            com.pokerstars.mpbba.api.Transformer r15 = (com.pokerstars.mpbba.api.Transformer) r15
            if (r15 == 0) goto L_0x0069
            boolean r11 = r15.staticTransformer()
            if (r11 != 0) goto L_0x004d
            if (r18 != 0) goto L_0x004b
            goto L_0x004d
        L_0x004b:
            r11 = 1
            goto L_0x0069
        L_0x004d:
            int r13 = r13 + 1
            java.lang.String r11 = r1.substring(r13, r12)
            java.lang.String r13 = r15.transform(r11)
            com.pokerstars.mpsrv.impl.Log$Level r15 = com.pokerstars.mpsrv.impl.Log.Level.INFO
            r3 = 3
            java.lang.Object[] r3 = new java.lang.Object[r3]
            r3[r6] = r14
            r3[r7] = r11
            r3[r4] = r13
            java.lang.String r11 = "Transform %s.%s() = %s"
            com.pokerstars.mpsrv.impl.Log.log(r15, r5, r11, r3)
            r11 = 1
            goto L_0x006a
        L_0x0069:
            r13 = 0
        L_0x006a:
            if (r11 == 0) goto L_0x007d
            if (r13 == 0) goto L_0x0075
            r0.appendExclusiveIfHasAny(r2, r1, r9, r10)
            r2.append(r13)
            goto L_0x007d
        L_0x0075:
            if (r12 >= 0) goto L_0x0079
            r3 = r12
            goto L_0x007a
        L_0x0079:
            r3 = r8
        L_0x007a:
            r0.appendExclusiveIfHasAny(r2, r1, r9, r3)
        L_0x007d:
            if (r10 <= 0) goto L_0x0083
            if (r12 >= r8) goto L_0x0083
            r10 = 1
            goto L_0x0084
        L_0x0083:
            r10 = 0
        L_0x0084:
            r9 = r12
            goto L_0x0018
        L_0x0086:
            r11 = 0
        L_0x0087:
            if (r11 == 0) goto L_0x009a
            com.pokerstars.mpsrv.impl.Log$Level r3 = com.pokerstars.mpsrv.impl.Log.Level.INFO
            java.lang.Object[] r4 = new java.lang.Object[r4]
            r4[r6] = r1
            java.lang.String r1 = r2.toString()
            r4[r7] = r1
            java.lang.String r1 = "foundTransformation - %s -> %s"
            com.pokerstars.mpsrv.impl.Log.log(r3, r5, r1, r4)
        L_0x009a:
            if (r11 == 0) goto L_0x00a1
            java.lang.String r3 = r2.toString()
            goto L_0x00a2
        L_0x00a1:
            r3 = 0
        L_0x00a2:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.mpbba.impl.StyleManagerImpl.evaluateTransformerString(java.lang.String, boolean):java.lang.String");
    }

    @Nullable
    public static StyleManagerImpl getInstance() {
        return styleManagerImpl;
    }

    @Nullable
    private StyleImpl getReferencedStyle(String str) {
        StyleImpl.StyleValue referencedValue = getReferencedValue(str);
        if (referencedValue == null) {
            return null;
        }
        StyleImpl styleImpl = (StyleImpl) referencedValue.getRawStyle();
        if (styleImpl != null) {
            return styleImpl;
        }
        throw new IllegalArgumentException("Could not find style reference to " + str);
    }

    @Nullable
    private StyleImpl.StyleValue getReferencedValue(String str) {
        if (TextUtils.isEmpty(str) || !str.startsWith(StyleConstants.SpecialSymbols.STYLE_REFERENCE_PREFIX)) {
            return null;
        }
        StyleImpl.StyleValue styleValue = getStyles().get(str);
        if (styleValue != null) {
            return styleValue;
        }
        throw new IllegalArgumentException("Could not find reference to " + str);
    }

    private static SharedPreferences getSharedPreferences(@NonNull Context context) {
        return context.getSharedPreferences(STYLE_MANAGER_IMPL_SHARED_PREFERENCES_KEY, 0);
    }

    private static String getSharedPrefsKeyName(String str, String str2) {
        return str + str2;
    }

    public static int getSizeForProperty(Context context, StyleManager.Style style, String str, boolean z10) {
        if (style instanceof StyleImpl) {
            return getSizeForProperty(context, ((StyleImpl) style).getValue(context, str), z10);
        }
        return 0;
    }

    @Nullable
    public static Drawable getStateListDrawable(StyleImpl.StyleValue styleValue, StyleImpl.StyleValue styleValue2) {
        String str;
        String str2 = null;
        if (styleValue == null) {
            str = null;
        } else {
            str = styleValue.getString();
        }
        if (str == null) {
            return null;
        }
        StateListDrawableHelper stateListDrawableHelper = new StateListDrawableHelper();
        stateListDrawableHelper.setDefaultDrawable(StyleImpl.getResourcesDrawableFromProperty(str));
        if (styleValue2 != null) {
            str2 = styleValue2.getString();
        }
        stateListDrawableHelper.setPressedDrawable(StyleImpl.getResourcesDrawableFromProperty(str2));
        return stateListDrawableHelper.build();
    }

    public static float getStylePropertySize(@NonNull Context context, @Nullable StyleManager.Style style, String str, boolean z10) {
        Float f10;
        int i10;
        if (style == null || (f10 = style.getFloat(str)) == null) {
            return 0.0f;
        }
        if (f10.floatValue() >= 1.0f) {
            return TypedValue.applyDimension(1, f10.floatValue(), context.getResources().getDisplayMetrics());
        }
        Point screenSize = DisplayUtils.getScreenSize(context);
        float floatValue = f10.floatValue();
        if (z10) {
            i10 = screenSize.x;
        } else {
            i10 = screenSize.y;
        }
        return floatValue * ((float) i10);
    }

    public static float getStylePropertySizeWithSavedData(@NonNull Context context, StyleManager.Style style, String str, String str2, boolean z10) {
        if (str != null) {
            float f10 = getSharedPreferences(context).getFloat(getSharedPrefsKeyName(str, str2), Float.MIN_VALUE);
            if (f10 != Float.MIN_VALUE) {
                return f10;
            }
        }
        return getStylePropertySize(context, style, str2, z10);
    }

    @NonNull
    private HashMap<String, StyleImpl.StyleValue> getStyles() {
        return this.containerStyle.getStyleDictionary();
    }

    public static void init() {
        styleManagerImpl = new StyleManagerImpl();
    }

    private boolean isStyleReferenceValue(StyleImpl.StyleValue styleValue) {
        String rawString = styleValue.getRawString();
        if (rawString == null || !rawString.startsWith(StyleConstants.SpecialSymbols.STYLE_REFERENCE_PREFIX)) {
            return false;
        }
        return true;
    }

    private void processLocalFile(Context context, String str) throws IOException {
        InputStream open = context.getAssets().open(str);
        addStylesFromStream(open);
        open.close();
    }

    private StyleImpl readJsonStream(@NonNull InputStream inputStream) throws IOException {
        StyleImpl styleImpl = new StyleImpl();
        JsonReader jsonReader = new JsonReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
        try {
            jsonReader.beginObject();
            styleImpl.setStyle(jsonReader);
            jsonReader.endObject();
            try {
                jsonReader.close();
            } catch (Throwable unused) {
            }
            return styleImpl;
        } catch (Throwable unused2) {
        }
        throw th;
    }

    public static void run(@NonNull StyleManagerRunnableInterface styleManagerRunnableInterface) throws StyleManager.StyleException {
        StyleManagerImpl styleManagerImpl2 = styleManagerImpl;
        if (styleManagerImpl2 != null) {
            styleManagerRunnableInterface.run(styleManagerImpl2);
        }
    }

    public static void safeRun(@NonNull StyleManagerRunnableInterface styleManagerRunnableInterface) {
        try {
            run(styleManagerRunnableInterface);
        } catch (StyleManager.StyleException e10) {
            PlatformApplication.getInstance().onReportError("StyleManager failed", e10);
        }
    }

    public static void saveStyleData(@NonNull Context context, @NonNull String str, @NonNull String str2, float f10) {
        getSharedPreferences(context).edit().putFloat(getSharedPrefsKeyName(str, str2), f10).apply();
    }

    public static void setBackground(@Nullable View view, @Nullable StyleImpl.StyleValue styleValue) {
        if (view != null && styleValue != null) {
            view.setBackground(StyleImpl.getResourcesDrawableFromProperty(styleValue.getString()));
        }
    }

    public static void setImageSrc(ImageView imageView, @Nullable StyleImpl.StyleValue styleValue) {
        String string;
        if (styleValue != null && (string = styleValue.getString()) != null) {
            imageView.setImageDrawable(StyleImpl.getResourcesDrawableFromProperty(string));
        }
    }

    public static void setTypeface(@Nullable TextView textView, @Nullable StyleImpl.StyleValue styleValue) {
        if (textView != null && styleValue != null) {
            textView.setTypeface(StyleImpl.getTypeface(styleValue));
        }
    }

    public static void setViewWidth(Context context, View view, StyleImpl.StyleValue styleValue) {
        if (styleValue != null && view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = getSizeForProperty(context, styleValue, true);
                return;
            }
            Logger.log(false, "Could not setViewWidth() as view " + view + " does not have LayoutParams");
        }
    }

    private void verifyStyles(StyleManager.Style style, String str, int i10) {
        for (String str2 : ((StyleImpl) style).getProperties()) {
            if (i10 == 0) {
                if (str2.startsWith(StyleConstants.SpecialSymbols.STYLE_REFERENCE_PREFIX)) {
                    str = str2;
                } else {
                    throw new IllegalArgumentException("Found first level style without @ reference prefix: " + str2);
                }
            } else if (str2.startsWith(StyleConstants.SpecialSymbols.STYLE_REFERENCE_PREFIX)) {
                throw new IllegalArgumentException("Found non first level property with @ reference prefix: " + str2 + " in style " + str);
            }
            StyleManager.Style style2 = style.getStyle(str2);
            if (style2 != null) {
                verifyStyles(style2, str, i10 + 1);
            }
        }
    }

    public void addTransformer(Transformer transformer) {
        this.transformers.put(transformer.getKey(), transformer);
    }

    public void apply(@Nullable Context context, StyleManager.Style style, Object obj) {
        StyleImpl.StyleValue value;
        if (obj != null && (style instanceof StyleImpl)) {
            for (String next : this.propertyApplyMap.keySet()) {
                PropertyApplier propertyApplier = this.propertyApplyMap.get(next);
                if (!(propertyApplier == null || !propertyApplier.canApply(obj) || (value = ((StyleImpl) style).getValue(context, next)) == null)) {
                    propertyApplier.apply(obj, style, value);
                }
            }
        }
    }

    public void applyStyle(@Nullable StyleManager.Style style, @Nullable String str, @Nullable Object obj, @Nullable Context context) {
        if (obj != null) {
            if (context == null) {
                if (obj instanceof View) {
                    context = ((View) obj).getContext();
                } else if (obj instanceof Window) {
                    context = ((Window) obj).getContext();
                }
            }
            this.applyStyleContext = new WeakReference<>(context);
            if (style == null) {
                style = this.containerStyle;
            }
            if (str != null) {
                style = style.getStyle(str);
            }
            if (style != null) {
                apply(context, style, obj);
            }
            this.applyStyleContext = new WeakReference<>((Object) null);
        }
    }

    public void convertDpRectFToPxRect(RectF rectF) {
        rectF.left = (float) convertDpToPixels(rectF.left);
        rectF.right = (float) convertDpToPixels(rectF.right);
        rectF.top = (float) convertDpToPixels(rectF.top);
        rectF.bottom = (float) convertDpToPixels(rectF.bottom);
    }

    public void convertDpRectToPxRect(Rect rect) {
        rect.left = convertDpToPixels((float) rect.left);
        rect.right = convertDpToPixels((float) rect.right);
        rect.top = convertDpToPixels((float) rect.top);
        rect.bottom = convertDpToPixels((float) rect.bottom);
    }

    public int convertDpToPixels(float f10) {
        return (int) TypedValue.applyDimension(1, f10, getContext().getResources().getDisplayMetrics());
    }

    @NonNull
    public Context getContext() {
        Context context = this.applyStyleContext.get();
        if (context != null) {
            return context;
        }
        return PlatformApplication.getInstance().getApplicationContext();
    }

    @Nullable
    public StyleManager.Style getStyle(@Nullable String str) {
        return str == null ? this.containerStyle : this.containerStyle.getStyle(str);
    }

    /* access modifiers changed from: protected */
    public void initPropertyApplyMap() {
        Class<Object> cls = Object.class;
        Class<MessageBoxFragmentImpl.MessageBoxHtmlStyle> cls2 = MessageBoxFragmentImpl.MessageBoxHtmlStyle.class;
        this.propertyApplyMap.put(StyleConstants.PropertyNames.FONT, new PropertyApplier<TextView>(TextView.class) {
            public void apply(TextView textView, StyleManager.Style style, StyleImpl.StyleValue styleValue) {
                StyleManagerImpl.setTypeface(textView, styleValue);
            }
        });
        this.propertyApplyMap.put(StyleConstants.PropertyNames.FONT_SIZE, new PropertyApplier<TextView>(TextView.class) {
            public void apply(TextView textView, StyleManager.Style style, StyleImpl.StyleValue styleValue) {
                Integer parseInteger = StyleImpl.parseInteger(styleValue.getString());
                if (parseInteger != null) {
                    textView.setTextSize((float) parseInteger.intValue());
                }
            }
        });
        this.propertyApplyMap.put("color", new PropertyApplier<TextView>(TextView.class) {
            public void apply(TextView textView, StyleManager.Style style, StyleImpl.StyleValue styleValue) {
                Integer parseColor;
                String string = styleValue.getString();
                if (string != null && (parseColor = StyleImpl.parseColor(string)) != null) {
                    textView.setTextColor(parseColor.intValue());
                }
            }
        });
        this.propertyApplyMap.put("image", new PropertyApplier<ImageView>(ImageView.class) {
            public void apply(ImageView imageView, StyleManager.Style style, StyleImpl.StyleValue styleValue) {
                StyleImpl styleImpl = (StyleImpl) style;
                if (styleImpl.contains(StyleConstants.PropertyNames.IMAGE_PRESSED)) {
                    imageView.setImageDrawable(StyleManagerImpl.getStateListDrawable(styleValue, styleImpl.getValue(StyleManagerImpl.this.getContext(), StyleConstants.PropertyNames.IMAGE_PRESSED)));
                } else {
                    StyleManagerImpl.setImageSrc(imageView, styleValue);
                }
            }
        });
        this.propertyApplyMap.put(StyleConstants.PropertyNames.BACKGROUND, new PropertyApplier<View>(View.class) {
            public void apply(View view, StyleManager.Style style, StyleImpl.StyleValue styleValue) {
                StyleImpl styleImpl = (StyleImpl) style;
                if (styleImpl.contains(StyleConstants.PropertyNames.IMAGE_PRESSED)) {
                    view.setBackground(StyleManagerImpl.getStateListDrawable(styleValue, styleImpl.getValue(StyleManagerImpl.this.getContext(), StyleConstants.PropertyNames.IMAGE_PRESSED)));
                } else {
                    StyleManagerImpl.setBackground(view, styleValue);
                }
            }
        });
        this.propertyApplyMap.put(StyleConstants.PropertyNames.PADDING, new PropertyApplier<View>(View.class) {
            public void apply(View view, StyleManager.Style style, StyleImpl.StyleValue styleValue) {
                Rect parseRect = StyleImpl.parseRect(styleValue.getString());
                StyleManagerImpl.this.convertDpRectToPxRect(parseRect);
                view.setPadding(parseRect.left, parseRect.top, parseRect.right, parseRect.bottom);
            }
        });
        this.propertyApplyMap.put(StyleConstants.PropertyNames.MARGIN, new PropertyApplier<View>(View.class) {
            public void apply(View view, StyleManager.Style style, StyleImpl.StyleValue styleValue) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    Rect parseRect = StyleImpl.parseRect(styleValue.getString());
                    StyleManagerImpl.this.convertDpRectToPxRect(parseRect);
                    ((ViewGroup.MarginLayoutParams) layoutParams).setMargins(parseRect.left, parseRect.top, parseRect.right, parseRect.bottom);
                    return;
                }
                Logger.log(false, "Could not apply margin as view " + view + " does not have MarginLayoutParams");
            }
        });
        this.propertyApplyMap.put("width", new PropertyApplier<Object>(cls) {
            public void apply(Object obj, StyleManager.Style style, StyleImpl.StyleValue styleValue) {
                Boolean bool;
                Context context = StyleManagerImpl.this.getContext();
                if (obj instanceof View) {
                    StyleManagerImpl.setViewWidth(context, (View) obj, styleValue);
                } else if (obj instanceof Window) {
                    Window window = (Window) obj;
                    int sizeForProperty = StyleManagerImpl.getSizeForProperty(context, styleValue, true);
                    if (sizeForProperty > 0) {
                        Point screenSize = DisplayUtils.getScreenSize(context);
                        int i10 = 4;
                        if (!(style == null || (bool = style.getBoolean(StyleConstants.PropertyNames.WINDOW_PADDING)) == null || bool.booleanValue())) {
                            i10 = 2;
                        }
                        sizeForProperty += context.getResources().getDimensionPixelSize(R.dimen.dialog_webview_padding) * i10;
                        int i11 = screenSize.x;
                        if (i11 < sizeForProperty) {
                            sizeForProperty = i11;
                        }
                    }
                    window.setLayout(sizeForProperty, window.getAttributes().height);
                } else if (obj instanceof DialogActivityImpl.DialogSize) {
                    ((DialogActivityImpl.DialogSize) obj).width = (float) StyleManagerImpl.getSizeForProperty(context, styleValue, true);
                }
            }

            public boolean canApply(Object obj) {
                return (obj instanceof View) || (obj instanceof Window) || (obj instanceof DialogActivityImpl.DialogSize);
            }
        });
        this.propertyApplyMap.put("height", new PropertyApplier<Object>(cls) {
            public void apply(Object obj, StyleManager.Style style, StyleImpl.StyleValue styleValue) {
                if (obj instanceof View) {
                    ViewGroup.LayoutParams layoutParams = ((View) obj).getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.height = StyleManagerImpl.getSizeForProperty(StyleManagerImpl.this.getContext(), styleValue, false);
                        return;
                    }
                    Logger.log(false, "Could not apply height as view " + obj + " does not have LayoutParams");
                } else if (obj instanceof DialogActivityImpl.DialogSize) {
                    ((DialogActivityImpl.DialogSize) obj).height = (float) StyleManagerImpl.getSizeForProperty(StyleManagerImpl.this.getContext(), styleValue, false);
                }
            }

            public boolean canApply(Object obj) {
                return (obj instanceof View) || (obj instanceof DialogActivityImpl.DialogSize);
            }
        });
        this.propertyApplyMap.put(StyleConstants.PropertyNames.ANCHOR, new PropertyApplier<DialogActivityImpl.DialogSize>(DialogActivityImpl.DialogSize.class) {
            public void apply(DialogActivityImpl.DialogSize dialogSize, StyleManager.Style style, StyleImpl.StyleValue styleValue) {
                dialogSize.anchor = StyleImpl.parseFloat(styleValue.getString()).floatValue();
            }
        });
        this.propertyApplyMap.put(StyleConstants.PropertyNames.NAVIGATION_INSET_START, new PropertyApplier<Toolbar>(Toolbar.class) {
            public void apply(Toolbar toolbar, StyleManager.Style style, StyleImpl.StyleValue styleValue) {
                toolbar.setContentInsetStartWithNavigation(StyleManagerImpl.this.convertDpToPixels(StyleImpl.parseFloat(styleValue.getString()).floatValue()));
            }
        });
        this.propertyApplyMap.put(StyleConstants.PropertyNames.ALL_CAPS, new PropertyApplier<TextView>(TextView.class) {
            public void apply(TextView textView, StyleManager.Style style, StyleImpl.StyleValue styleValue) {
                Boolean bool = styleValue.getBoolean();
                if (bool != null) {
                    textView.setAllCaps(bool.booleanValue());
                }
            }
        });
        this.propertyApplyMap.put(StyleConstants.PropertyNames.HTML_TEXT_COLOR, new PropertyApplier<MessageBoxFragmentImpl.MessageBoxHtmlStyle>(cls2) {
            public void apply(MessageBoxFragmentImpl.MessageBoxHtmlStyle messageBoxHtmlStyle, StyleManager.Style style, StyleImpl.StyleValue styleValue) {
                messageBoxHtmlStyle.htmlTextColor = styleValue.getString();
            }
        });
        this.propertyApplyMap.put(StyleConstants.PropertyNames.PLAIN_NAV_BAR_TEXT_COLOR, new PropertyApplier<MessageBoxFragmentImpl.MessageBoxHtmlStyle>(cls2) {
            public void apply(MessageBoxFragmentImpl.MessageBoxHtmlStyle messageBoxHtmlStyle, StyleManager.Style style, StyleImpl.StyleValue styleValue) {
                messageBoxHtmlStyle.navBarTextColor = styleValue.getString();
            }
        });
        this.propertyApplyMap.put(StyleConstants.PropertyNames.PLAIN_NAV_BAR_TEXT_COLOR, new PropertyApplier<MessageBoxFragmentImpl.MessageBoxHtmlStyle>(cls2) {
            public void apply(MessageBoxFragmentImpl.MessageBoxHtmlStyle messageBoxHtmlStyle, StyleManager.Style style, StyleImpl.StyleValue styleValue) {
                messageBoxHtmlStyle.navBarTextColor = styleValue.getString();
            }
        });
        this.propertyApplyMap.put(StyleConstants.PropertyNames.PLAIN_NAV_BAR_BG_COLOR, new PropertyApplier<MessageBoxFragmentImpl.MessageBoxHtmlStyle>(cls2) {
            public void apply(MessageBoxFragmentImpl.MessageBoxHtmlStyle messageBoxHtmlStyle, StyleManager.Style style, StyleImpl.StyleValue styleValue) {
                messageBoxHtmlStyle.navBarBgColor = styleValue.getString();
            }
        });
        this.propertyApplyMap.put(StyleConstants.PropertyNames.PLAIN_BORDER_BOTTOM_COLOR, new PropertyApplier<MessageBoxFragmentImpl.MessageBoxHtmlStyle>(cls2) {
            public void apply(MessageBoxFragmentImpl.MessageBoxHtmlStyle messageBoxHtmlStyle, StyleManager.Style style, StyleImpl.StyleValue styleValue) {
                messageBoxHtmlStyle.borderBottomColor = styleValue.getString();
            }
        });
    }

    public void load(@NonNull String str, boolean z10, boolean z11) throws StyleManager.StyleException {
        addSource(str, (String) null, z10, z11);
    }

    public void loadFromJsonString(@NonNull String str, boolean z10, boolean z11) throws StyleManager.StyleException {
        addSource((String) null, str, z10, z11);
    }

    @NonNull
    public String toString() {
        return "Styles: " + this.containerStyle.toString();
    }

    public static int getSizeForProperty(Context context, StyleImpl.StyleValue styleValue, boolean z10) {
        String string;
        float floatValue;
        if (styleValue == null || context == null || (string = styleValue.getString()) == null) {
            return 0;
        }
        SizeType sizeType = SizeType.getSizeType(string);
        if (sizeType.suffix != null) {
            string = string.substring(0, string.length() - sizeType.suffix.length());
        }
        Float parseFloat = StyleImpl.parseFloat(string);
        if (parseFloat != null) {
            int i10 = AnonymousClass18.$SwitchMap$com$pokerstars$mpbba$api$utils$SizeType[sizeType.ordinal()];
            if (i10 == 1) {
                return parseFloat.intValue();
            }
            if (i10 != 2) {
                floatValue = TypedValue.applyDimension(sizeType.typedValue, parseFloat.floatValue(), context.getResources().getDisplayMetrics());
            } else {
                Point screenSize = DisplayUtils.getScreenSize(context);
                if (parseFloat.floatValue() == 0.0f) {
                    return -2;
                }
                floatValue = ((float) (z10 ? screenSize.x : screenSize.y)) * parseFloat.floatValue();
            }
            return (int) floatValue;
        }
        Logger.log(false, "Could not get size style because could not parse: " + styleValue);
        return 0;
    }
}
