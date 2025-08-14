package com.sumsub.sns.core.presentation.form;

import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import com.sumsub.log.a;
import com.sumsub.sns.core.presentation.form.model.ConditionValidator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J \u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u0003J&\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00032\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0010J\u0016\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0003J\u0016\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0003J\u001a\u0010\u0016\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0003H\u0016J \u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00102\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0003H\u0016R\u000e\u0010\u0005\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0007X\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/sumsub/sns/core/presentation/form/ItemValueCache;", "Lcom/sumsub/sns/core/presentation/form/model/ConditionValidator$ItemValueCache;", "clientTag", "", "(Ljava/lang/String;)V", "logTag", "valueMap", "", "Lcom/sumsub/sns/core/presentation/form/ItemValue;", "onValueChanged", "", "sectionId", "itemId", "value", "onValuesChanged", "values", "", "restoreFromBundle", "bundle", "Landroid/os/Bundle;", "key", "saveToBundle", "valueFor", "valuesFor", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ItemValueCache implements ConditionValidator.ItemValueCache {
    @NotNull
    private final String logTag;
    @NotNull
    private final Map<String, ItemValue> valueMap;

    public ItemValueCache() {
        this((String) null, 1, (DefaultConstructorMarker) null);
    }

    public ItemValueCache(@NotNull String str) {
        this.logTag = str + "_ItemValueCache";
        this.valueMap = new LinkedHashMap();
    }

    public final void onValueChanged(@NotNull String str, @NotNull String str2, String str3) {
        a aVar = a.f32454a;
        String str4 = this.logTag;
        wg.a.d(aVar, str4, "onValueChanged: s=" + str + ", i=" + str2 + " -> v=" + str3, (Throwable) null, 4, (Object) null);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append('.');
        sb2.append(str2);
        String sb3 = sb2.toString();
        if (str3 == null) {
            this.valueMap.remove(sb3);
        } else {
            this.valueMap.put(sb3, new ItemValue(str3, (List) null, 2, (DefaultConstructorMarker) null));
        }
    }

    public final void onValuesChanged(@NotNull String str, @NotNull String str2, List<String> list) {
        a aVar = a.f32454a;
        String str3 = this.logTag;
        wg.a.d(aVar, str3, "onValuesChanged: s=" + str + ", i=" + str2 + " -> v=" + list, (Throwable) null, 4, (Object) null);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append('.');
        sb2.append(str2);
        String sb3 = sb2.toString();
        if (list == null) {
            this.valueMap.remove(sb3);
        } else {
            this.valueMap.put(sb3, new ItemValue((String) null, list, 1, (DefaultConstructorMarker) null));
        }
    }

    public final void restoreFromBundle(@NotNull Bundle bundle, @NotNull String str) {
        Object obj;
        Bundle bundle2 = bundle.getBundle(str);
        if (bundle2 != null) {
            a aVar = a.f32454a;
            String str2 = this.logTag;
            wg.a.d(aVar, str2, "restoring " + bundle2.size() + " items ...", (Throwable) null, 4, (Object) null);
            int i10 = 0;
            for (T next : bundle2.keySet()) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    r.t();
                }
                String str3 = (String) next;
                if (Build.VERSION.SDK_INT >= 33) {
                    obj = bundle2.getParcelable(str3, ItemValue.class);
                } else {
                    obj = (ItemValue) bundle2.getParcelable(str3);
                }
                ItemValue itemValue = (ItemValue) obj;
                if (itemValue != null) {
                    this.valueMap.put(str3, itemValue);
                }
                i10 = i11;
            }
        }
    }

    public final void saveToBundle(@NotNull Bundle bundle, @NotNull String str) {
        Bundle bundle2 = new Bundle();
        a aVar = a.f32454a;
        String str2 = this.logTag;
        wg.a.d(aVar, str2, "storing " + this.valueMap.size() + " items ...", (Throwable) null, 4, (Object) null);
        for (Map.Entry next : this.valueMap.entrySet()) {
            bundle2.putParcelable((String) next.getKey(), (Parcelable) next.getValue());
        }
        bundle.putBundle(str, bundle2);
    }

    public String valueFor(@NotNull String str, @NotNull String str2) {
        Map<String, ItemValue> map = this.valueMap;
        ItemValue itemValue = map.get(str + '.' + str2);
        if (itemValue != null) {
            return itemValue.getValue();
        }
        return null;
    }

    public List<String> valuesFor(@NotNull String str, @NotNull String str2) {
        Map<String, ItemValue> map = this.valueMap;
        ItemValue itemValue = map.get(str + '.' + str2);
        if (itemValue != null) {
            return itemValue.getValues();
        }
        return null;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ItemValueCache(String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "" : str);
    }
}
