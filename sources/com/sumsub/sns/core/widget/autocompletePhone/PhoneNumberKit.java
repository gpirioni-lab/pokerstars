package com.sumsub.sns.core.widget.autocompletePhone;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import androidx.fragment.app.s;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.sumsub.log.a;
import com.sumsub.sns.core.common.b0;
import com.sumsub.sns.core.common.h;
import com.sumsub.sns.core.data.listener.SNSCountryPicker;
import com.sumsub.sns.core.data.model.remote.c;
import com.sumsub.sns.core.widget.SNSFlaggedInputLayout;
import com.sumsub.sns.core.widget.autocompletePhone.bottomsheet.SNSPickerDialog;
import com.urbanairship.util.Attributes;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s0;
import org.jetbrains.annotations.NotNull;
import sh.b;

@Metadata(bv = {}, d1 = {"\u0000s\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0016*\u00013\u0018\u0000 F2\u00020\u0001:\u0002FGBU\u0012\u001a\u0010\u0017\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\u001bj\u0004\u0018\u0001`\u001c\u0012\u001a\u0010 \u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001bj\u0004\u0018\u0001`\u001f\u0012\b\u0010!\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#¢\u0006\u0004\bD\u0010EJ\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\n\u0010\n\u001a\u0004\u0018\u00010\tH\u0002J\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\r\u001a\u00020\u0004J\u000e\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010J\u0010\u0010\u0013\u001a\u00020\u000e2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006J2\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0010R(\u0010\u0017\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\u001bj\u0004\u0018\u0001`\u001c8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001dR(\u0010 \u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001bj\u0004\u0018\u0001`\u001f8\u0002X\u0004¢\u0006\u0006\n\u0004\b \u0010\u001dR\u0016\u0010!\u001a\u0004\u0018\u00010\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010$\u001a\u0004\u0018\u00010#8\u0002X\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010&\u001a\u00020\u001e8\u0002X\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010(R(\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010)\u001a\u0004\u0018\u00010\u000b8\u0006@BX\u000e¢\u0006\f\n\u0004\b\f\u0010*\u001a\u0004\b+\u0010,R(\u0010-\u001a\u0004\u0018\u00010\u001e2\b\u0010)\u001a\u0004\u0018\u00010\u001e8\u0006@BX\u000e¢\u0006\f\n\u0004\b-\u0010'\u001a\u0004\b.\u0010/R\u0014\u00101\u001a\u0002008\u0002X\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00104\u001a\u0002038\u0002X\u0004¢\u0006\u0006\n\u0004\b4\u00105R(\u0010;\u001a\u0004\u0018\u00010\u00022\b\u00106\u001a\u0004\u0018\u00010\u00028B@BX\u000e¢\u0006\f\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u0014\u0010<\u001a\u00020\u00048BX\u0004¢\u0006\u0006\u001a\u0004\b<\u0010=R\u001c\u0010B\u001a\u0004\u0018\u00010\t8FX\u0004¢\u0006\f\u0012\u0004\b@\u0010A\u001a\u0004\b>\u0010?R\u0011\u0010C\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\bC\u0010=¨\u0006H"}, d2 = {"Lcom/sumsub/sns/core/widget/autocompletePhone/PhoneNumberKit;", "", "", "number", "", "validate", "Landroid/content/Context;", "context", "setFragmentResultListener", "", "getCountryRequestKey", "Lcom/sumsub/sns/core/data/listener/SNSCountryPicker$CountryItem;", "country", "isUser", "", "setCountry", "Landroid/os/Bundle;", "state", "saveInstanceState", "detach", "Lcom/sumsub/sns/core/widget/SNSFlaggedInputLayout;", "input", "", "countries", "defaultCountry", "savedInstanceState", "attachToInput", "", "Lcom/sumsub/sns/core/data/model/CountryCodeToNameMap;", "Ljava/util/Map;", "Lcom/sumsub/sns/core/data/model/remote/c;", "Lcom/sumsub/sns/core/data/model/PhoneCountryCodeWithMasks;", "phoneMasks", "viewId", "Ljava/lang/String;", "Lcom/sumsub/sns/core/widget/autocompletePhone/PhoneNumberKit$ValidationListener;", "validListener", "Lcom/sumsub/sns/core/widget/autocompletePhone/PhoneNumberKit$ValidationListener;", "defaultMask", "Lcom/sumsub/sns/core/data/model/remote/c;", "Lcom/sumsub/sns/core/widget/SNSFlaggedInputLayout;", "<set-?>", "Lcom/sumsub/sns/core/data/listener/SNSCountryPicker$CountryItem;", "getCountry", "()Lcom/sumsub/sns/core/data/listener/SNSCountryPicker$CountryItem;", "mask", "getMask", "()Lcom/sumsub/sns/core/data/model/remote/c;", "Lcom/sumsub/sns/core/widget/autocompletePhone/PhoneNumberViewController;", "phoneNumberViewController", "Lcom/sumsub/sns/core/widget/autocompletePhone/PhoneNumberViewController;", "com/sumsub/sns/core/widget/autocompletePhone/PhoneNumberKit$textWatcher$1", "textWatcher", "Lcom/sumsub/sns/core/widget/autocompletePhone/PhoneNumberKit$textWatcher$1;", "value", "getRawInput", "()Ljava/lang/CharSequence;", "setRawInput", "(Ljava/lang/CharSequence;)V", "rawInput", "isBlank", "()Z", "getPurePhoneNumber", "()Ljava/lang/String;", "getPurePhoneNumber$annotations", "()V", "purePhoneNumber", "isValid", "<init>", "(Ljava/util/Map;Ljava/util/Map;Ljava/lang/String;Lcom/sumsub/sns/core/widget/autocompletePhone/PhoneNumberKit$ValidationListener;)V", "Companion", "ValidationListener", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
public final class PhoneNumberKit {
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    public final Map<String, String> countries;
    private SNSCountryPicker.CountryItem country;
    /* access modifiers changed from: private */
    @NotNull
    public final c defaultMask = new c("", q.e("###############"));
    /* access modifiers changed from: private */
    public SNSFlaggedInputLayout input;
    /* access modifiers changed from: private */
    public c mask;
    /* access modifiers changed from: private */
    public final Map<String, c> phoneMasks;
    /* access modifiers changed from: private */
    @NotNull
    public final PhoneNumberViewController phoneNumberViewController;
    @NotNull
    private final PhoneNumberKit$textWatcher$1 textWatcher;
    /* access modifiers changed from: private */
    public final ValidationListener validListener;
    private final String viewId;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/widget/autocompletePhone/PhoneNumberKit$Companion;", "", "()V", "ARG_COUNTRY", "", "COUNTRY_PICKER_REQUEST_KEY", "COUNTRY_PICKER_RESULT_KEY", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&ø\u0001\u0000\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Lcom/sumsub/sns/core/widget/autocompletePhone/PhoneNumberKit$ValidationListener;", "", "onValidate", "", "isValid", "", "isBlank", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public interface ValidationListener {
        void onValidate(boolean z10, boolean z11);
    }

    public PhoneNumberKit(Map<String, String> map, Map<String, c> map2, String str, ValidationListener validationListener) {
        this.countries = map;
        this.phoneMasks = map2;
        this.viewId = str;
        this.validListener = validationListener;
        PhoneNumberViewController phoneNumberViewController2 = new PhoneNumberViewController();
        phoneNumberViewController2.setPhoneCountryCodeWithMasks(map2 == null ? n0.i() : map2);
        phoneNumberViewController2.setOnViewStateUpdated(new PhoneNumberKit$phoneNumberViewController$1$1(this));
        this.phoneNumberViewController = phoneNumberViewController2;
        this.textWatcher = new PhoneNumberKit$textWatcher$1(this);
    }

    public static /* synthetic */ void attachToInput$default(PhoneNumberKit phoneNumberKit, SNSFlaggedInputLayout sNSFlaggedInputLayout, List list, SNSCountryPicker.CountryItem countryItem, Bundle bundle, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            bundle = null;
        }
        phoneNumberKit.attachToInput(sNSFlaggedInputLayout, list, countryItem, bundle);
    }

    /* access modifiers changed from: private */
    /* renamed from: attachToInput$lambda-7  reason: not valid java name */
    public static final void m55attachToInput$lambda7(List list, boolean z10, PhoneNumberKit phoneNumberKit, View view) {
        String str;
        String str2;
        SNSCountryPicker countryPicker = b0.f33428a.getCountryPicker();
        Context context = view.getContext();
        PhoneNumberKit$attachToInput$2$1 phoneNumberKit$attachToInput$2$1 = new PhoneNumberKit$attachToInput$2$1(phoneNumberKit);
        if (z10) {
            str = phoneNumberKit.getCountryRequestKey();
        } else {
            str = null;
        }
        if (z10) {
            str2 = "phone_number_kit_country_picker_result_key";
        } else {
            str2 = null;
        }
        countryPicker.pickCountry(context, list, phoneNumberKit$attachToInput$2$1, str, str2);
    }

    private final String getCountryRequestKey() {
        String str = this.viewId;
        if (str == null) {
            return null;
        }
        s0 s0Var = s0.f39155a;
        return String.format("phone_number_kit_country_picker_request_key_%s", Arrays.copyOf(new Object[]{str}, 1));
    }

    private final CharSequence getRawInput() {
        EditText editText;
        SNSFlaggedInputLayout sNSFlaggedInputLayout = this.input;
        if (sNSFlaggedInputLayout == null || (editText = sNSFlaggedInputLayout.getEditText()) == null) {
            return null;
        }
        return editText.getText();
    }

    /* access modifiers changed from: private */
    public final boolean isBlank() {
        String purePhoneNumber = getPurePhoneNumber();
        if (purePhoneNumber != null) {
            return r.E(purePhoneNumber);
        }
        return true;
    }

    public static /* synthetic */ void setCountry$default(PhoneNumberKit phoneNumberKit, SNSCountryPicker.CountryItem countryItem, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        phoneNumberKit.setCountry(countryItem, z10);
    }

    private final boolean setFragmentResultListener(Context context) {
        String countryRequestKey;
        s a10 = h.a(context);
        if (a10 == null || (countryRequestKey = getCountryRequestKey()) == null) {
            return false;
        }
        a10.getSupportFragmentManager().C1(countryRequestKey, a10, new b(this));
        return true;
    }

    /* access modifiers changed from: private */
    /* renamed from: setFragmentResultListener$lambda-10  reason: not valid java name */
    public static final void m56setFragmentResultListener$lambda10(PhoneNumberKit phoneNumberKit, String str, Bundle bundle) {
        Object obj;
        SNSPickerDialog.Item item;
        if (Build.VERSION.SDK_INT >= 33) {
            obj = bundle.getParcelable("phone_number_kit_country_picker_result_key", SNSPickerDialog.Item.class);
        } else {
            obj = (SNSPickerDialog.Item) bundle.getParcelable("phone_number_kit_country_picker_result_key");
        }
        if (obj instanceof SNSPickerDialog.Item) {
            item = (SNSPickerDialog.Item) obj;
        } else {
            item = null;
        }
        if (item != null) {
            phoneNumberKit.setCountry(new SNSCountryPicker.CountryItem(item.getId(), item.getTitle()), true);
        }
    }

    /* access modifiers changed from: private */
    public final void setRawInput(CharSequence charSequence) {
        Integer num;
        EditText editText;
        int i10;
        EditText editText2;
        EditText editText3;
        SNSFlaggedInputLayout sNSFlaggedInputLayout = this.input;
        if (sNSFlaggedInputLayout != null) {
            sNSFlaggedInputLayout.setTag(StyleConstants.SpecialSymbols.STYLE_COLOR_PREFIX);
        }
        SNSFlaggedInputLayout sNSFlaggedInputLayout2 = this.input;
        if (!(sNSFlaggedInputLayout2 == null || (editText3 = sNSFlaggedInputLayout2.getEditText()) == null)) {
            editText3.setText(charSequence);
        }
        SNSFlaggedInputLayout sNSFlaggedInputLayout3 = this.input;
        if (sNSFlaggedInputLayout3 == null || (editText2 = sNSFlaggedInputLayout3.getEditText()) == null) {
            num = null;
        } else {
            num = Integer.valueOf(editText2.length());
        }
        SNSFlaggedInputLayout sNSFlaggedInputLayout4 = this.input;
        if (!(sNSFlaggedInputLayout4 == null || (editText = sNSFlaggedInputLayout4.getEditText()) == null)) {
            if (num != null) {
                i10 = num.intValue();
            } else {
                i10 = 0;
            }
            editText.setSelection(i10);
        }
        SNSFlaggedInputLayout sNSFlaggedInputLayout5 = this.input;
        if (sNSFlaggedInputLayout5 != null) {
            sNSFlaggedInputLayout5.setTag((Object) null);
        }
    }

    private final boolean validate(CharSequence charSequence) {
        PhoneNumberViewController phoneNumberViewController2 = this.phoneNumberViewController;
        if (charSequence == null) {
            charSequence = "";
        }
        return phoneNumberViewController2.validate(charSequence);
    }

    /* JADX WARNING: Incorrect type for immutable var: ssa=com.sumsub.sns.core.data.listener.SNSCountryPicker$CountryItem, code=java.lang.Object, for r5v0, types: [com.sumsub.sns.core.data.listener.SNSCountryPicker$CountryItem] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void attachToInput(@org.jetbrains.annotations.NotNull com.sumsub.sns.core.widget.SNSFlaggedInputLayout r3, @org.jetbrains.annotations.NotNull java.util.List<com.sumsub.sns.core.data.listener.SNSCountryPicker.CountryItem> r4, java.lang.Object r5, android.os.Bundle r6) {
        /*
            r2 = this;
            if (r6 == 0) goto L_0x001c
            java.lang.String r5 = "country"
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 33
            if (r0 < r1) goto L_0x0011
            java.lang.Class<com.sumsub.sns.core.data.listener.SNSCountryPicker$CountryItem> r0 = com.sumsub.sns.core.data.listener.SNSCountryPicker.CountryItem.class
            java.lang.Object r5 = r6.getParcelable(r5, r0)
            goto L_0x0017
        L_0x0011:
            android.os.Parcelable r5 = r6.getParcelable(r5)
            com.sumsub.sns.core.data.listener.SNSCountryPicker$CountryItem r5 = (com.sumsub.sns.core.data.listener.SNSCountryPicker.CountryItem) r5
        L_0x0017:
            r6 = r5
            com.sumsub.sns.core.data.listener.SNSCountryPicker$CountryItem r6 = (com.sumsub.sns.core.data.listener.SNSCountryPicker.CountryItem) r6
            r2.country = r6
        L_0x001c:
            r2.input = r3
            com.sumsub.sns.core.widget.autocompletePhone.Constants r6 = com.sumsub.sns.core.widget.autocompletePhone.Constants.INSTANCE
            int r6 = r6.getTOOLKIT_TAG()
            r3.setTag(r6, r2)
            android.widget.EditText r6 = r3.getEditText()
            if (r6 != 0) goto L_0x002e
            goto L_0x0032
        L_0x002e:
            r0 = 3
            r6.setInputType(r0)
        L_0x0032:
            android.widget.EditText r6 = r3.getEditText()
            if (r6 == 0) goto L_0x003d
            com.sumsub.sns.core.widget.autocompletePhone.PhoneNumberKit$textWatcher$1 r0 = r2.textWatcher
            r6.addTextChangedListener(r0)
        L_0x003d:
            r6 = 0
            r3.setStartIconVisible(r6)
            r3.setStartIconCheckable(r6)
            r6 = 0
            r3.setStartIconTintList(r6)
            android.content.Context r0 = r3.getContext()
            boolean r0 = r2.setFragmentResultListener(r0)
            android.widget.FrameLayout r3 = r3.getFlagTouchInterceptor()
            sh.a r1 = new sh.a
            r1.<init>(r4, r0, r2)
            r3.setOnClickListener(r1)
            com.sumsub.sns.core.widget.autocompletePhone.PhoneNumberViewController r3 = r2.phoneNumberViewController
            com.sumsub.sns.core.data.listener.SNSCountryPicker$CountryItem r5 = (com.sumsub.sns.core.data.listener.SNSCountryPicker.CountryItem) r5
            if (r5 == 0) goto L_0x0066
            java.lang.String r6 = r5.getCode()
        L_0x0066:
            r3.setApplicantCountry(r6)
            r3 = 1
            r2.setCountry(r5, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.widget.autocompletePhone.PhoneNumberKit.attachToInput(com.sumsub.sns.core.widget.SNSFlaggedInputLayout, java.util.List, com.sumsub.sns.core.data.listener.SNSCountryPicker$CountryItem, android.os.Bundle):void");
    }

    public final void detach(Context context) {
        s a10;
        String countryRequestKey;
        EditText editText;
        SNSFlaggedInputLayout sNSFlaggedInputLayout = this.input;
        if (!(sNSFlaggedInputLayout == null || (editText = sNSFlaggedInputLayout.getEditText()) == null)) {
            editText.removeTextChangedListener(this.textWatcher);
        }
        SNSFlaggedInputLayout sNSFlaggedInputLayout2 = this.input;
        if (sNSFlaggedInputLayout2 != null) {
            sNSFlaggedInputLayout2.setTag(Constants.INSTANCE.getTOOLKIT_TAG(), (Object) null);
        }
        this.input = null;
        if (context != null && (a10 = h.a(context)) != null && (countryRequestKey = getCountryRequestKey()) != null) {
            a10.getSupportFragmentManager().w(countryRequestKey);
        }
    }

    public final SNSCountryPicker.CountryItem getCountry() {
        return this.country;
    }

    public final c getMask() {
        return this.mask;
    }

    public final String getPurePhoneNumber() {
        c cVar;
        CharSequence rawInput = getRawInput();
        if (rawInput == null || (cVar = this.mask) == null) {
            return null;
        }
        return cVar.a(rawInput.toString());
    }

    public final boolean isValid() {
        boolean validate = validate(getRawInput());
        if (!validate) {
            a aVar = a.f32454a;
            wg.a.d(aVar, "SNSPhoneNumberKit", "valid=" + validate, (Throwable) null, 4, (Object) null);
        }
        return validate;
    }

    public final void saveInstanceState(@NotNull Bundle bundle) {
        bundle.putParcelable(Attributes.COUNTRY, this.country);
    }

    /* JADX WARNING: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void setCountry(com.sumsub.sns.core.data.listener.SNSCountryPicker.CountryItem r9, boolean r10) {
        /*
            r8 = this;
            com.sumsub.sns.core.data.listener.SNSCountryPicker$CountryItem r0 = r8.country
            r1 = 0
            if (r0 == 0) goto L_0x000a
            java.lang.String r0 = r0.getCode()
            goto L_0x000b
        L_0x000a:
            r0 = r1
        L_0x000b:
            if (r9 == 0) goto L_0x0012
            java.lang.String r2 = r9.getCode()
            goto L_0x0013
        L_0x0012:
            r2 = r1
        L_0x0013:
            boolean r0 = kotlin.jvm.internal.Intrinsics.a(r0, r2)
            r0 = r0 ^ 1
            if (r9 == 0) goto L_0x007e
            r8.country = r9
            com.sumsub.log.a r2 = com.sumsub.log.a.f32454a
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "setCountry: "
            r3.append(r4)
            r3.append(r9)
            java.lang.String r4 = r3.toString()
            r5 = 0
            r6 = 4
            r7 = 0
            java.lang.String r3 = "SNSPhoneNumberKit"
            wg.a.d(r2, r3, r4, r5, r6, r7)
            com.sumsub.sns.core.widget.SNSFlaggedInputLayout r2 = r8.input
            if (r2 == 0) goto L_0x0047
            android.widget.EditText r2 = r2.getEditText()
            if (r2 == 0) goto L_0x0047
            android.content.Context r2 = r2.getContext()
            goto L_0x0048
        L_0x0047:
            r2 = r1
        L_0x0048:
            if (r2 == 0) goto L_0x007b
            android.graphics.drawable.Drawable r2 = com.sumsub.sns.core.data.listener.SNSDefaultCountryPickerKt.getFlagDrawable(r9, r2)
            com.sumsub.sns.core.widget.SNSFlaggedInputLayout r3 = r8.input
            if (r3 == 0) goto L_0x005b
            com.sumsub.sns.core.widget.SNSFlagView r3 = r3.getFlagView()
            if (r3 == 0) goto L_0x005b
            r3.setImageDrawable(r2)
        L_0x005b:
            if (r0 == 0) goto L_0x0069
            com.sumsub.sns.core.widget.autocompletePhone.PhoneNumberViewController r0 = r8.phoneNumberViewController
            java.lang.String r9 = r9.getCode()
            r0.onCountrySelected(r9, r10)
            kotlin.Unit r9 = kotlin.Unit.f39065a
            goto L_0x007c
        L_0x0069:
            com.sumsub.sns.core.widget.autocompletePhone.PhoneNumberKit$ValidationListener r9 = r8.validListener
            if (r9 == 0) goto L_0x007b
            boolean r10 = r8.isValid()
            boolean r0 = r8.isBlank()
            r9.onValidate(r10, r0)
            kotlin.Unit r9 = kotlin.Unit.f39065a
            goto L_0x007c
        L_0x007b:
            r9 = r1
        L_0x007c:
            if (r9 != 0) goto L_0x00a1
        L_0x007e:
            com.sumsub.sns.core.widget.SNSFlaggedInputLayout r9 = r8.input
            if (r9 == 0) goto L_0x00a1
            com.sumsub.sns.core.widget.SNSFlagView r9 = r9.getFlagView()
            if (r9 == 0) goto L_0x00a1
            r8.country = r1
            android.content.res.Resources r10 = r9.getResources()
            int r0 = com.sumsub.sns.core.R$drawable.sns_ic_flag_placeholder
            android.content.Context r1 = r9.getContext()
            android.content.res.Resources$Theme r1 = r1.getTheme()
            android.graphics.drawable.Drawable r10 = androidx.core.content.res.h.f(r10, r0, r1)
            r9.setImageDrawable(r10)
            kotlin.Unit r9 = kotlin.Unit.f39065a
        L_0x00a1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.widget.autocompletePhone.PhoneNumberKit.setCountry(com.sumsub.sns.core.data.listener.SNSCountryPicker$CountryItem, boolean):void");
    }
}
