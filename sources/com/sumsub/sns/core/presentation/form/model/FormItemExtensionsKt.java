package com.sumsub.sns.core.presentation.form.model;

import com.sumsub.sns.core.data.model.FieldType;
import com.sumsub.sns.core.data.model.o;
import com.sumsub.sns.core.data.model.remote.c;
import com.sumsub.sns.core.data.source.applicant.remote.f;
import com.sumsub.sns.core.data.source.applicant.remote.g;
import com.sumsub.sns.core.presentation.form.FormItemValueProvider;
import com.sumsub.sns.core.presentation.form.HostViewModel;
import com.sumsub.sns.core.presentation.form.model.FormItem;
import com.sumsub.sns.core.presentation.util.ApplicantDataFieldFormatUtilsKt;
import com.sumsub.sns.core.widget.autocompletePhone.util.ExtensionsKt;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sk.r;

@Metadata(bv = {}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a \u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000\u001a\u0014\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0000\u001a\u0014\u0010\u000b\u001a\u00020\u0000*\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\t\u001a\u0018\u0010\r\u001a\u0004\u0018\u00010\u0005*\u00020\f2\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0000\"\u0018\u0010\u0011\u001a\u00020\u0007*\u00020\u000e8BX\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010\"\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0012*\u0004\u0018\u00010\u000e8BX\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014\"\u0015\u0010\u0019\u001a\u00020\u0000*\u00020\u00168F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018\"\u0015\u0010\u001b\u001a\u00020\u0000*\u00020\u00168F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0018¨\u0006\u001c"}, d2 = {"Lcom/sumsub/sns/core/presentation/form/model/FormItem;", "Lcom/sumsub/sns/core/presentation/form/HostViewModel$ValidationStrings;", "strings", "Lcom/sumsub/sns/core/presentation/form/FormItemValueProvider;", "valueProvider", "", "findError", "", "check", "", "error", "copyWithError", "Lcom/sumsub/sns/core/presentation/form/model/FieldError;", "getErrorMessage", "Lcom/sumsub/sns/core/presentation/form/model/FormItem$MultiFileAttachments;", "getHasRequiredDocsRange", "(Lcom/sumsub/sns/core/presentation/form/model/FormItem$MultiFileAttachments;)Z", "hasRequiredDocsRange", "Lcom/sumsub/sns/core/data/model/o;", "getMappedItemFormat", "(Lcom/sumsub/sns/core/presentation/form/model/FormItem$MultiFileAttachments;)Lcom/sumsub/sns/core/data/model/o;", "mappedItemFormat", "Lcom/sumsub/sns/core/presentation/form/model/FormItem$Phone;", "getInternalCountryCodeItem", "(Lcom/sumsub/sns/core/presentation/form/model/FormItem$Phone;)Lcom/sumsub/sns/core/presentation/form/model/FormItem;", "internalCountryCodeItem", "getInternalCountryPhoneCodeItem", "internalCountryPhoneCodeItem", "idensic-mobile-sdk-ui_release"}, k = 2, mv = {1, 7, 1})
public final class FormItemExtensionsKt {

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FieldError.values().length];
            iArr[FieldError.REQUIRED.ordinal()] = 1;
            iArr[FieldError.NOT_VALID.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final boolean check(@NotNull FormItem formItem, @NotNull FormItemValueProvider formItemValueProvider) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z20;
        boolean z21;
        boolean z22;
        boolean z23;
        if (formItem instanceof FormItem.Text) {
            z10 = true;
        } else {
            z10 = formItem instanceof FormItem.TextArea;
        }
        if (z10) {
            z11 = true;
        } else {
            z11 = formItem instanceof FormItem.Bool;
        }
        if (z11) {
            z12 = true;
        } else {
            z12 = formItem instanceof FormItem.Date;
        }
        if (z12) {
            z13 = true;
        } else {
            z13 = formItem instanceof FormItem.DateTime;
        }
        if (z13) {
            z14 = true;
        } else {
            z14 = formItem instanceof FormItem.CountrySelect;
        }
        if (z14) {
            z15 = true;
        } else {
            z15 = formItem instanceof FormItem.SelectDropdown;
        }
        boolean z24 = false;
        if (z15) {
            if (QuestionnaireResponseExtensionsKt.check(formItem.getItem(), formItemValueProvider.getValue(formItem)) == null) {
                return true;
            }
            return false;
        } else if (formItem instanceof FormItem.Phone) {
            String value = formItemValueProvider.getValue(getInternalCountryCodeItem((FormItem.Phone) formItem));
            String value2 = formItemValueProvider.getValue(formItem);
            if (value2 == null) {
                value2 = "";
            }
            String a10 = c.Companion.a(value, value2);
            Object check = QuestionnaireResponseExtensionsKt.check(formItem.getItem(), a10);
            if (check == null) {
                FormItem.Phone phone = (FormItem.Phone) formItem;
                if (ExtensionsKt.isPhoneDigitCountValid(value2) || !(!r.E(a10))) {
                    z23 = false;
                } else {
                    z23 = true;
                }
                if (z23) {
                    check = formItem;
                } else {
                    check = null;
                }
            }
            if ((Intrinsics.a(formItem.getItem().v(), Boolean.TRUE) && r.E(a10)) || check != null) {
                z24 = true;
            }
            return !z24;
        } else {
            if (formItem instanceof FormItem.Select) {
                String value3 = formItemValueProvider.getValue(formItem);
                if (value3 == null || value3.length() == 0) {
                    z22 = true;
                } else {
                    z22 = false;
                }
                if (!Intrinsics.a(formItem.getItem().v(), Boolean.TRUE) || !z22) {
                    return true;
                }
            } else if (formItem instanceof FormItem.MultiSelect) {
                List<String> values = formItemValueProvider.getValues(formItem);
                if (values == null || values.isEmpty()) {
                    z21 = true;
                } else {
                    z21 = false;
                }
                if (!Intrinsics.a(formItem.getItem().v(), Boolean.TRUE) || !z21) {
                    return true;
                }
            } else if (formItem instanceof FormItem.FileAttachment) {
                String value4 = formItemValueProvider.getValue(formItem);
                if (!Intrinsics.a(formItem.getItem().v(), Boolean.TRUE) || value4 != null) {
                    return true;
                }
            } else if (formItem instanceof FormItem.MultiFileAttachments) {
                List<String> values2 = formItemValueProvider.getValues(formItem);
                if (values2 == null) {
                    values2 = r.j();
                }
                boolean z25 = !values2.isEmpty();
                if (formItem.isRequired() || (z25 && getHasRequiredDocsRange((FormItem.MultiFileAttachments) formItem))) {
                    z20 = true;
                } else {
                    z20 = false;
                }
                String valueOf = String.valueOf(values2.size());
                o mappedItemFormat = getMappedItemFormat((FormItem.MultiFileAttachments) formItem);
                if (!z20 || ApplicantDataFieldFormatUtilsKt.checkField(mappedItemFormat, valueOf)) {
                    return true;
                }
            } else {
                if (formItem instanceof FormItem.Description) {
                    z16 = true;
                } else {
                    z16 = formItem instanceof FormItem.Hidden;
                }
                if (z16) {
                    z17 = true;
                } else {
                    z17 = formItem instanceof FormItem.Section;
                }
                if (z17) {
                    z18 = true;
                } else {
                    z18 = formItem instanceof FormItem.Subtitle;
                }
                if (z18) {
                    z19 = true;
                } else {
                    z19 = formItem instanceof FormItem.Title;
                }
                if (z19) {
                    return true;
                }
                throw new r();
            }
            return false;
        }
    }

    @NotNull
    public static final FormItem copyWithError(@NotNull FormItem formItem, CharSequence charSequence) {
        boolean z10;
        boolean z11;
        boolean z12;
        if (formItem instanceof FormItem.Date) {
            return FormItem.Date.copy$default((FormItem.Date) formItem, (g) null, (String) null, false, (String) null, charSequence, 15, (Object) null);
        }
        if (formItem instanceof FormItem.DateTime) {
            return FormItem.DateTime.copy$default((FormItem.DateTime) formItem, (g) null, (String) null, (String) null, charSequence, 7, (Object) null);
        }
        if (formItem instanceof FormItem.MultiSelect) {
            return FormItem.MultiSelect.copy$default((FormItem.MultiSelect) formItem, (g) null, (String) null, (List) null, charSequence, false, 23, (Object) null);
        }
        if (formItem instanceof FormItem.Select) {
            return FormItem.Select.copy$default((FormItem.Select) formItem, (g) null, (String) null, (String) null, charSequence, 7, (Object) null);
        }
        if (formItem instanceof FormItem.Text) {
            return FormItem.Text.copy$default((FormItem.Text) formItem, (g) null, (String) null, (String) null, false, charSequence, (List) null, 47, (Object) null);
        }
        if (formItem instanceof FormItem.TextArea) {
            return FormItem.TextArea.copy$default((FormItem.TextArea) formItem, (g) null, (String) null, (String) null, charSequence, 7, (Object) null);
        }
        if (formItem instanceof FormItem.Bool) {
            return FormItem.Bool.copy$default((FormItem.Bool) formItem, (g) null, (String) null, (String) null, charSequence, 7, (Object) null);
        }
        if (formItem instanceof FormItem.FileAttachment) {
            return FormItem.FileAttachment.copy$default((FormItem.FileAttachment) formItem, (g) null, (String) null, (String) null, (String) null, charSequence, 15, (Object) null);
        }
        if (formItem instanceof FormItem.MultiFileAttachments) {
            return FormItem.MultiFileAttachments.copy$default((FormItem.MultiFileAttachments) formItem, (g) null, (String) null, (List) null, (String) null, charSequence, false, 47, (Object) null);
        }
        if (formItem instanceof FormItem.Phone) {
            return FormItem.Phone.copy$default((FormItem.Phone) formItem, (String) null, (g) null, (Map) null, (Map) null, (String) null, false, (String) null, charSequence, 127, (Object) null);
        }
        if (formItem instanceof FormItem.SelectDropdown) {
            return FormItem.SelectDropdown.copy$default((FormItem.SelectDropdown) formItem, (g) null, (String) null, (String) null, false, charSequence, 15, (Object) null);
        }
        if (formItem instanceof FormItem.CountrySelect) {
            return FormItem.CountrySelect.copy$default((FormItem.CountrySelect) formItem, (String) null, (g) null, (Map) null, (String) null, false, charSequence, 31, (Object) null);
        }
        boolean z13 = true;
        if (formItem instanceof FormItem.Description) {
            z10 = true;
        } else {
            z10 = formItem instanceof FormItem.Hidden;
        }
        if (z10) {
            z11 = true;
        } else {
            z11 = formItem instanceof FormItem.Section;
        }
        if (z11) {
            z12 = true;
        } else {
            z12 = formItem instanceof FormItem.Subtitle;
        }
        if (!z12) {
            z13 = formItem instanceof FormItem.Title;
        }
        if (z13) {
            return formItem;
        }
        throw new r();
    }

    public static final String findError(@NotNull FormItem formItem, HostViewModel.ValidationStrings validationStrings, @NotNull FormItemValueProvider formItemValueProvider) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z20;
        boolean z21;
        boolean z22 = true;
        if (formItem instanceof FormItem.Text) {
            z10 = true;
        } else {
            z10 = formItem instanceof FormItem.TextArea;
        }
        if (z10) {
            z11 = true;
        } else {
            z11 = formItem instanceof FormItem.Bool;
        }
        if (z11) {
            z12 = true;
        } else {
            z12 = formItem instanceof FormItem.Date;
        }
        if (z12) {
            z13 = true;
        } else {
            z13 = formItem instanceof FormItem.DateTime;
        }
        if (z13) {
            z14 = true;
        } else {
            z14 = formItem instanceof FormItem.CountrySelect;
        }
        if (z14) {
            z15 = true;
        } else {
            z15 = formItem instanceof FormItem.SelectDropdown;
        }
        if (z15) {
            FieldError check = QuestionnaireResponseExtensionsKt.check(formItem.getItem(), formItemValueProvider.getValue(formItem));
            if (check != null) {
                return getErrorMessage(check, validationStrings);
            }
        } else if (formItem instanceof FormItem.Phone) {
            String value = formItemValueProvider.getValue(getInternalCountryCodeItem((FormItem.Phone) formItem));
            String value2 = formItemValueProvider.getValue(formItem);
            if (value2 == null) {
                value2 = "";
            }
            FieldError check2 = QuestionnaireResponseExtensionsKt.check(formItem.getItem(), c.Companion.a(value, value2));
            if (check2 == null && !ExtensionsKt.isPhoneDigitCountValid(value2)) {
                return getErrorMessage(FieldError.NOT_VALID, validationStrings);
            }
            if (check2 != null) {
                return getErrorMessage(check2, validationStrings);
            }
        } else {
            if (formItem instanceof FormItem.MultiSelect) {
                z16 = true;
            } else {
                z16 = formItem instanceof FormItem.Select;
            }
            if (z16) {
                z17 = true;
            } else {
                z17 = formItem instanceof FormItem.FileAttachment;
            }
            if (z17) {
                z18 = true;
            } else {
                z18 = formItem instanceof FormItem.MultiFileAttachments;
            }
            if (z18) {
                String errorMessage = getErrorMessage(FieldError.REQUIRED, validationStrings);
                if (!check(formItem, formItemValueProvider)) {
                    return errorMessage;
                }
            } else {
                if (formItem instanceof FormItem.Description) {
                    z19 = true;
                } else {
                    z19 = formItem instanceof FormItem.Hidden;
                }
                if (z19) {
                    z20 = true;
                } else {
                    z20 = formItem instanceof FormItem.Section;
                }
                if (z20) {
                    z21 = true;
                } else {
                    z21 = formItem instanceof FormItem.Subtitle;
                }
                if (!z21) {
                    z22 = formItem instanceof FormItem.Title;
                }
                if (!z22) {
                    throw new r();
                }
            }
        }
        return null;
    }

    public static final String getErrorMessage(@NotNull FieldError fieldError, HostViewModel.ValidationStrings validationStrings) {
        int i10 = WhenMappings.$EnumSwitchMapping$0[fieldError.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                throw new r();
            } else if (validationStrings != null) {
                return validationStrings.isNotValid();
            }
        } else if (validationStrings != null) {
            return validationStrings.isRequired();
        }
        return null;
    }

    private static final boolean getHasRequiredDocsRange(FormItem.MultiFileAttachments multiFileAttachments) {
        boolean z10;
        boolean z11;
        o fieldFormat = QuestionnaireResponseExtensionsKt.getFieldFormat(multiFileAttachments.getItem());
        if (fieldFormat != null) {
            if (!(fieldFormat instanceof o.d) || ((int) ((o.d) fieldFormat).a().d()) <= 0) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (!(fieldFormat instanceof o.j) || ((o.j) fieldFormat).a() <= 0.0d) {
                z11 = false;
            } else {
                z11 = true;
            }
            if (z10 || z11) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public static final FormItem getInternalCountryCodeItem(@NotNull FormItem.Phone phone) {
        return new FormItem.Hidden("internal." + phone.getSectionId(), new g(phone.getItem().p() + ".countryCode", (String) null, (String) null, FieldType.text.name(), Boolean.FALSE, (String) null, (String) null, (String) null, (List) null, 480, (DefaultConstructorMarker) null));
    }

    @NotNull
    public static final FormItem getInternalCountryPhoneCodeItem(@NotNull FormItem.Phone phone) {
        return new FormItem.Hidden("internal." + phone.getSectionId(), new g(phone.getItem().p() + ".countryPhoneCode", (String) null, (String) null, FieldType.text.name(), Boolean.FALSE, (String) null, (String) null, (String) null, (List) null, 480, (DefaultConstructorMarker) null));
    }

    private static final o getMappedItemFormat(FormItem.MultiFileAttachments multiFileAttachments) {
        o fieldFormat;
        if (multiFileAttachments == null || (fieldFormat = QuestionnaireResponseExtensionsKt.getFieldFormat(multiFileAttachments.getItem())) == null) {
            return null;
        }
        if (!(fieldFormat instanceof o.h) || !multiFileAttachments.isRequired()) {
            return fieldFormat;
        }
        return new o.d(new f(1.0d, ((o.h) fieldFormat).a()));
    }
}
