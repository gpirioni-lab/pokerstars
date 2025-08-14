package com.sumsub.sns.core.data.model;

import android.graphics.drawable.Drawable;
import android.util.Patterns;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sk.r;

@Metadata(bv = {}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\b\b\u0018\u00002\u00020\u0001:\u0001&B[\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0015\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0002\u0012\u0016\b\u0002\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001e¢\u0006\u0004\b$\u0010%J\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\t\u0010\u0004\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0006\u001a\u00020\u0005HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\u000f\u0010\rR\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0015\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u000b\u001a\u0004\b\u0016\u0010\rR\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u000b\u001a\u0004\b\u001d\u0010\rR%\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001e8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006'"}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSSupportItem;", "", "", "isValid", "toString", "", "hashCode", "other", "", "equals", "title", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "subtitle", "getSubtitle", "Lcom/sumsub/sns/core/data/model/SNSSupportItem$Type;", "type", "Lcom/sumsub/sns/core/data/model/SNSSupportItem$Type;", "getType", "()Lcom/sumsub/sns/core/data/model/SNSSupportItem$Type;", "value", "getValue", "Landroid/graphics/drawable/Drawable;", "iconDrawable", "Landroid/graphics/drawable/Drawable;", "getIconDrawable", "()Landroid/graphics/drawable/Drawable;", "iconName", "getIconName", "Lkotlin/Function1;", "", "onClick", "Lkotlin/jvm/functions/Function1;", "getOnClick", "()Lkotlin/jvm/functions/Function1;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/sumsub/sns/core/data/model/SNSSupportItem$Type;Ljava/lang/String;Landroid/graphics/drawable/Drawable;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Type", "idensic-mobile-sdk-publicapi_release"}, k = 1, mv = {1, 7, 1})
public final class SNSSupportItem {
    private final Drawable iconDrawable;
    private final String iconName;
    private final Function1<SNSSupportItem, Unit> onClick;
    private final String subtitle;
    private final String title;
    @NotNull
    private final Type type;
    @NotNull
    private final String value;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSSupportItem$Type;", "", "(Ljava/lang/String;I)V", "Url", "Email", "Custom", "idensic-mobile-sdk-publicapi_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum Type {
        Url,
        Email,
        Custom
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Type.values().length];
            iArr[Type.Url.ordinal()] = 1;
            iArr[Type.Email.ordinal()] = 2;
            iArr[Type.Custom.ordinal()] = 3;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public SNSSupportItem(String str, String str2, @NotNull Type type2, @NotNull String str3, Drawable drawable, String str4, Function1<? super SNSSupportItem, Unit> function1) {
        this.title = str;
        this.subtitle = str2;
        this.type = type2;
        this.value = str3;
        this.iconDrawable = drawable;
        this.iconName = str4;
        this.onClick = function1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SNSSupportItem)) {
            return false;
        }
        SNSSupportItem sNSSupportItem = (SNSSupportItem) obj;
        return Intrinsics.a(this.title, sNSSupportItem.title) && Intrinsics.a(this.subtitle, sNSSupportItem.subtitle) && this.type == sNSSupportItem.type && Intrinsics.a(this.value, sNSSupportItem.value) && Intrinsics.a(this.iconDrawable, sNSSupportItem.iconDrawable) && Intrinsics.a(this.iconName, sNSSupportItem.iconName) && Intrinsics.a(this.onClick, sNSSupportItem.onClick);
    }

    public final Drawable getIconDrawable() {
        return this.iconDrawable;
    }

    public final String getIconName() {
        return this.iconName;
    }

    public final Function1<SNSSupportItem, Unit> getOnClick() {
        return this.onClick;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final Type getType() {
        return this.type;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        String str = this.title;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subtitle;
        int hashCode2 = (((((hashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.type.hashCode()) * 31) + this.value.hashCode()) * 31;
        Drawable drawable = this.iconDrawable;
        int hashCode3 = (hashCode2 + (drawable == null ? 0 : drawable.hashCode())) * 31;
        String str3 = this.iconName;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Function1<SNSSupportItem, Unit> function1 = this.onClick;
        if (function1 != null) {
            i10 = function1.hashCode();
        }
        return hashCode4 + i10;
    }

    public final String isValid() {
        boolean z10;
        if (this.value.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10 || r.E(this.value)) {
            return this + ". Value must not be empty or blank.";
        }
        int i10 = WhenMappings.$EnumSwitchMapping$0[this.type.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    throw new r();
                } else if (this.onClick != null) {
                    return null;
                } else {
                    return this + ". You have to implement your own onClick callback if you want to use a Custom type.";
                }
            } else if (Patterns.EMAIL_ADDRESS.matcher(this.value).matches()) {
                return null;
            } else {
                return this + ". Invalid email format";
            }
        } else if (Patterns.WEB_URL.matcher(this.value).matches()) {
            return null;
        } else {
            return this + ". Invalid url format";
        }
    }

    @NotNull
    public String toString() {
        return "SNSSupportItem(title=" + this.title + ", subtitle=" + this.subtitle + ", type=" + this.type + ", value=" + this.value + ", iconDrawable=" + this.iconDrawable + ", iconName=" + this.iconName + ", onClick=" + this.onClick + ')';
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SNSSupportItem(String str, String str2, Type type2, String str3, Drawable drawable, String str4, Function1 function1, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, type2, str3, (i10 & 16) != 0 ? null : drawable, (i10 & 32) != 0 ? null : str4, (i10 & 64) != 0 ? null : function1);
    }
}
