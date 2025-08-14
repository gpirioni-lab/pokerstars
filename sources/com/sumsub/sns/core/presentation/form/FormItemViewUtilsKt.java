package com.sumsub.sns.core.presentation.form;

import com.sumsub.sns.core.data.listener.SNSCountryPicker;
import com.sumsub.sns.core.data.model.h;
import com.sumsub.sns.core.presentation.form.model.FormItem;
import com.sumsub.sns.core.presentation.form.model.QuestionnaireResponseExtensionsKt;
import com.sumsub.sns.core.presentation.form.viewutils.DateTimeViewKt;
import com.sumsub.sns.core.presentation.form.viewutils.DateVIewKt;
import com.sumsub.sns.core.presentation.form.viewutils.MultiFileAttachmentViewKt;
import com.sumsub.sns.core.presentation.form.viewutils.PhoneViewKt;
import com.sumsub.sns.core.presentation.util.ApplicantDataFieldFormatUtilsKt;
import com.sumsub.sns.core.widget.applicantData.SNSApplicantDataBaseFieldView;
import com.sumsub.sns.core.widget.applicantData.SNSApplicantDataBoolFieldView;
import com.sumsub.sns.core.widget.applicantData.SNSApplicantDataCalendarFieldView;
import com.sumsub.sns.core.widget.applicantData.SNSApplicantDataDateTimeFieldView;
import com.sumsub.sns.core.widget.applicantData.SNSApplicantDataFileFieldView;
import com.sumsub.sns.core.widget.applicantData.SNSApplicantDataMutilselectFieldView;
import com.sumsub.sns.core.widget.applicantData.SNSApplicantDataPhoneFieldView;
import com.sumsub.sns.core.widget.applicantData.SNSApplicantDataSelectionCountryFieldView;
import com.sumsub.sns.core.widget.applicantData.SNSApplicantDataSelectionFieldView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sk.r;

@Metadata(bv = {}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u001a\u001a\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003\u001a\u0014\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000\u001a\u0016\u0010\n\u001a\u0004\u0018\u00010\t*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000\u001a\u001c\u0010\f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u000b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¨\u0006\r"}, d2 = {"Lcom/sumsub/sns/core/widget/applicantData/SNSApplicantDataBaseFieldView;", "Lcom/sumsub/sns/core/presentation/form/model/FormItem;", "item", "Lcom/sumsub/sns/core/presentation/form/FormItemValueProvider;", "valueProvider", "", "setValueFromItem", "", "check", "", "getValueForItem", "", "getValuesForItem", "idensic-mobile-sdk-ui_release"}, k = 2, mv = {1, 7, 1})
public final class FormItemViewUtilsKt {
    public static final boolean check(@NotNull SNSApplicantDataBaseFieldView sNSApplicantDataBaseFieldView, @NotNull FormItem formItem) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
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
            if (QuestionnaireResponseExtensionsKt.check(formItem.getItem(), getValueForItem(sNSApplicantDataBaseFieldView, formItem)) == null) {
                return true;
            }
            return false;
        } else if (formItem instanceof FormItem.Phone) {
            return PhoneViewKt.check((SNSApplicantDataPhoneFieldView) sNSApplicantDataBaseFieldView, (FormItem.Phone) formItem);
        } else {
            if (formItem instanceof FormItem.Select) {
                String valueForItem = getValueForItem(sNSApplicantDataBaseFieldView, formItem);
                if (valueForItem == null || valueForItem.length() == 0) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                if (!Intrinsics.a(formItem.getItem().v(), Boolean.TRUE) || !z17) {
                    return true;
                }
            } else if (formItem instanceof FormItem.MultiSelect) {
                List<String> valuesForItem = getValuesForItem(sNSApplicantDataBaseFieldView, formItem);
                if (valuesForItem == null || valuesForItem.isEmpty()) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                if (!Intrinsics.a(formItem.getItem().v(), Boolean.TRUE) || !z16) {
                    return true;
                }
            } else if (formItem instanceof FormItem.FileAttachment) {
                String valueForItem2 = getValueForItem(sNSApplicantDataBaseFieldView, formItem);
                if (!Intrinsics.a(formItem.getItem().v(), Boolean.TRUE) || valueForItem2 != null) {
                    return true;
                }
            } else if (!(formItem instanceof FormItem.MultiFileAttachments)) {
                return true;
            } else {
                List<String> valuesForItem2 = getValuesForItem(sNSApplicantDataBaseFieldView, formItem);
                if (valuesForItem2 == null) {
                    valuesForItem2 = r.j();
                }
                if (!MultiFileAttachmentViewKt.isRequired(sNSApplicantDataBaseFieldView, (FormItem.MultiFileAttachments) formItem) || ApplicantDataFieldFormatUtilsKt.checkField(QuestionnaireResponseExtensionsKt.getFieldFormat(formItem.getItem()), String.valueOf(valuesForItem2.size()))) {
                    return true;
                }
            }
            return false;
        }
    }

    public static final String getValueForItem(@NotNull SNSApplicantDataBaseFieldView sNSApplicantDataBaseFieldView, @NotNull FormItem formItem) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        SNSApplicantDataFileFieldView sNSApplicantDataFileFieldView;
        List<SNSApplicantDataFileFieldView.Attachment> files;
        SNSApplicantDataFileFieldView.Attachment attachment;
        SNSApplicantDataSelectionCountryFieldView sNSApplicantDataSelectionCountryFieldView;
        SNSCountryPicker.CountryItem selectedCountry;
        SNSApplicantDataDateTimeFieldView sNSApplicantDataDateTimeFieldView;
        SNSApplicantDataCalendarFieldView sNSApplicantDataCalendarFieldView;
        SNSApplicantDataBoolFieldView sNSApplicantDataBoolFieldView;
        SNSApplicantDataSelectionFieldView sNSApplicantDataSelectionFieldView;
        h.e.a.C0552a selectedItem;
        SNSApplicantDataPhoneFieldView sNSApplicantDataPhoneFieldView;
        boolean z17 = true;
        if (formItem instanceof FormItem.Text) {
            z10 = true;
        } else {
            z10 = formItem instanceof FormItem.TextArea;
        }
        if (z10) {
            z11 = true;
        } else {
            z11 = formItem instanceof FormItem.Select;
        }
        Boolean bool = null;
        if (z11) {
            String value = sNSApplicantDataBaseFieldView.getValue();
            if (!r.E(value)) {
                return value;
            }
            return null;
        } else if (formItem instanceof FormItem.Phone) {
            if (sNSApplicantDataBaseFieldView instanceof SNSApplicantDataPhoneFieldView) {
                sNSApplicantDataPhoneFieldView = (SNSApplicantDataPhoneFieldView) sNSApplicantDataBaseFieldView;
            } else {
                sNSApplicantDataPhoneFieldView = null;
            }
            if (sNSApplicantDataPhoneFieldView != null) {
                return PhoneViewKt.getValueForItem(sNSApplicantDataPhoneFieldView);
            }
            return null;
        } else if (formItem instanceof FormItem.SelectDropdown) {
            if (sNSApplicantDataBaseFieldView instanceof SNSApplicantDataSelectionFieldView) {
                sNSApplicantDataSelectionFieldView = (SNSApplicantDataSelectionFieldView) sNSApplicantDataBaseFieldView;
            } else {
                sNSApplicantDataSelectionFieldView = null;
            }
            if (sNSApplicantDataSelectionFieldView == null || (selectedItem = sNSApplicantDataSelectionFieldView.getSelectedItem()) == null) {
                return null;
            }
            return selectedItem.c();
        } else if (formItem instanceof FormItem.Bool) {
            if (sNSApplicantDataBaseFieldView instanceof SNSApplicantDataBoolFieldView) {
                sNSApplicantDataBoolFieldView = (SNSApplicantDataBoolFieldView) sNSApplicantDataBaseFieldView;
            } else {
                sNSApplicantDataBoolFieldView = null;
            }
            if (sNSApplicantDataBoolFieldView != null) {
                bool = Boolean.valueOf(sNSApplicantDataBoolFieldView.isChecked());
            }
            return String.valueOf(bool);
        } else if (formItem instanceof FormItem.Date) {
            if (sNSApplicantDataBaseFieldView instanceof SNSApplicantDataCalendarFieldView) {
                sNSApplicantDataCalendarFieldView = (SNSApplicantDataCalendarFieldView) sNSApplicantDataBaseFieldView;
            } else {
                sNSApplicantDataCalendarFieldView = null;
            }
            if (sNSApplicantDataCalendarFieldView != null) {
                return DateVIewKt.getValueForItem(sNSApplicantDataCalendarFieldView);
            }
            return null;
        } else if (formItem instanceof FormItem.DateTime) {
            if (sNSApplicantDataBaseFieldView instanceof SNSApplicantDataDateTimeFieldView) {
                sNSApplicantDataDateTimeFieldView = (SNSApplicantDataDateTimeFieldView) sNSApplicantDataBaseFieldView;
            } else {
                sNSApplicantDataDateTimeFieldView = null;
            }
            if (sNSApplicantDataDateTimeFieldView != null) {
                return DateTimeViewKt.getValueForItem(sNSApplicantDataDateTimeFieldView);
            }
            return null;
        } else if (formItem instanceof FormItem.CountrySelect) {
            if (sNSApplicantDataBaseFieldView instanceof SNSApplicantDataSelectionCountryFieldView) {
                sNSApplicantDataSelectionCountryFieldView = (SNSApplicantDataSelectionCountryFieldView) sNSApplicantDataBaseFieldView;
            } else {
                sNSApplicantDataSelectionCountryFieldView = null;
            }
            if (sNSApplicantDataSelectionCountryFieldView == null || (selectedCountry = sNSApplicantDataSelectionCountryFieldView.getSelectedCountry()) == null) {
                return null;
            }
            return selectedCountry.getCode();
        } else if (formItem instanceof FormItem.FileAttachment) {
            if (sNSApplicantDataBaseFieldView instanceof SNSApplicantDataFileFieldView) {
                sNSApplicantDataFileFieldView = (SNSApplicantDataFileFieldView) sNSApplicantDataBaseFieldView;
            } else {
                sNSApplicantDataFileFieldView = null;
            }
            if (sNSApplicantDataFileFieldView == null || (files = sNSApplicantDataFileFieldView.getFiles()) == null || (attachment = (SNSApplicantDataFileFieldView.Attachment) z.j0(files)) == null) {
                return null;
            }
            return attachment.getId();
        } else {
            if (formItem instanceof FormItem.MultiFileAttachments) {
                z12 = true;
            } else {
                z12 = formItem instanceof FormItem.MultiSelect;
            }
            if (z12) {
                z13 = true;
            } else {
                z13 = formItem instanceof FormItem.Description;
            }
            if (z13) {
                z14 = true;
            } else {
                z14 = formItem instanceof FormItem.Hidden;
            }
            if (z14) {
                z15 = true;
            } else {
                z15 = formItem instanceof FormItem.Section;
            }
            if (z15) {
                z16 = true;
            } else {
                z16 = formItem instanceof FormItem.Subtitle;
            }
            if (!z16) {
                z17 = formItem instanceof FormItem.Title;
            }
            if (z17) {
                return null;
            }
            throw new r();
        }
    }

    public static final List<String> getValuesForItem(@NotNull SNSApplicantDataBaseFieldView sNSApplicantDataBaseFieldView, @NotNull FormItem formItem) {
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
        if (formItem instanceof FormItem.MultiSelect) {
            List<h.e.a.C0552a> selectedItems = ((SNSApplicantDataMutilselectFieldView) sNSApplicantDataBaseFieldView).getSelectedItems();
            ArrayList arrayList = new ArrayList(s.u(selectedItems, 10));
            for (h.e.a.C0552a c10 : selectedItems) {
                arrayList.add(c10.c());
            }
            return arrayList;
        }
        boolean z23 = true;
        if (formItem instanceof FormItem.MultiFileAttachments) {
            List<SNSApplicantDataFileFieldView.Attachment> files = ((SNSApplicantDataFileFieldView) sNSApplicantDataBaseFieldView).getFiles();
            ArrayList arrayList2 = new ArrayList(s.u(files, 10));
            for (SNSApplicantDataFileFieldView.Attachment id2 : files) {
                arrayList2.add(id2.getId());
            }
            if (!arrayList2.isEmpty()) {
                return arrayList2;
            }
        } else {
            if (formItem instanceof FormItem.Bool) {
                z10 = true;
            } else {
                z10 = formItem instanceof FormItem.CountrySelect;
            }
            if (z10) {
                z11 = true;
            } else {
                z11 = formItem instanceof FormItem.Date;
            }
            if (z11) {
                z12 = true;
            } else {
                z12 = formItem instanceof FormItem.DateTime;
            }
            if (z12) {
                z13 = true;
            } else {
                z13 = formItem instanceof FormItem.FileAttachment;
            }
            if (z13) {
                z14 = true;
            } else {
                z14 = formItem instanceof FormItem.Phone;
            }
            if (z14) {
                z15 = true;
            } else {
                z15 = formItem instanceof FormItem.Select;
            }
            if (z15) {
                z16 = true;
            } else {
                z16 = formItem instanceof FormItem.SelectDropdown;
            }
            if (z16) {
                z17 = true;
            } else {
                z17 = formItem instanceof FormItem.Text;
            }
            if (z17) {
                z18 = true;
            } else {
                z18 = formItem instanceof FormItem.TextArea;
            }
            if (z18) {
                z19 = true;
            } else {
                z19 = formItem instanceof FormItem.Hidden;
            }
            if (z19) {
                z20 = true;
            } else {
                z20 = formItem instanceof FormItem.Description;
            }
            if (z20) {
                z21 = true;
            } else {
                z21 = formItem instanceof FormItem.Section;
            }
            if (z21) {
                z22 = true;
            } else {
                z22 = formItem instanceof FormItem.Subtitle;
            }
            if (!z22) {
                z23 = formItem instanceof FormItem.Title;
            }
            if (!z23) {
                throw new r();
            }
        }
        return null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: com.sumsub.sns.core.widget.applicantData.SNSApplicantDataFileFieldView} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v4, resolved type: com.sumsub.sns.core.widget.applicantData.SNSApplicantDataMutilselectFieldView} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v7, resolved type: com.sumsub.sns.core.widget.applicantData.SNSApplicantDataFileFieldView} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v10, resolved type: com.sumsub.sns.core.widget.applicantData.SNSApplicantDataPhoneFieldView} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v13, resolved type: com.sumsub.sns.core.widget.applicantData.SNSApplicantDataSelectionCountryFieldView} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v16, resolved type: com.sumsub.sns.core.widget.applicantData.SNSApplicantDataSelectionFieldView} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v19, resolved type: com.sumsub.sns.core.widget.applicantData.SNSApplicantDataRadioGroupView} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v22, resolved type: com.sumsub.sns.core.widget.applicantData.SNSApplicantDataDateTimeFieldView} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v25, resolved type: com.sumsub.sns.core.widget.applicantData.SNSApplicantDataCalendarFieldView} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v28, resolved type: com.sumsub.sns.core.widget.applicantData.SNSApplicantDataBoolFieldView} */
    /* JADX WARNING: type inference failed for: r1v0 */
    /* JADX WARNING: type inference failed for: r1v31 */
    /* JADX WARNING: type inference failed for: r1v32 */
    /* JADX WARNING: type inference failed for: r1v33 */
    /* JADX WARNING: type inference failed for: r1v34 */
    /* JADX WARNING: type inference failed for: r1v35 */
    /* JADX WARNING: type inference failed for: r1v36 */
    /* JADX WARNING: type inference failed for: r1v37 */
    /* JADX WARNING: type inference failed for: r1v38 */
    /* JADX WARNING: type inference failed for: r1v39 */
    /* JADX WARNING: type inference failed for: r1v40 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void setValueFromItem(@org.jetbrains.annotations.NotNull com.sumsub.sns.core.widget.applicantData.SNSApplicantDataBaseFieldView r2, @org.jetbrains.annotations.NotNull com.sumsub.sns.core.presentation.form.model.FormItem r3, @org.jetbrains.annotations.NotNull com.sumsub.sns.core.presentation.form.FormItemValueProvider r4) {
        /*
            boolean r0 = r3 instanceof com.sumsub.sns.core.presentation.form.model.FormItem.Text
            if (r0 == 0) goto L_0x0006
            r0 = 1
            goto L_0x0008
        L_0x0006:
            boolean r0 = r3 instanceof com.sumsub.sns.core.presentation.form.model.FormItem.TextArea
        L_0x0008:
            if (r0 == 0) goto L_0x0019
            android.widget.EditText r2 = r2.getEditText()
            if (r2 == 0) goto L_0x0104
            java.lang.String r3 = r4.getValue(r3)
            r2.setText(r3)
            goto L_0x0104
        L_0x0019:
            boolean r0 = r3 instanceof com.sumsub.sns.core.presentation.form.model.FormItem.Bool
            r1 = 0
            if (r0 == 0) goto L_0x003a
            boolean r0 = r2 instanceof com.sumsub.sns.core.widget.applicantData.SNSApplicantDataBoolFieldView
            if (r0 == 0) goto L_0x0025
            r1 = r2
            com.sumsub.sns.core.widget.applicantData.SNSApplicantDataBoolFieldView r1 = (com.sumsub.sns.core.widget.applicantData.SNSApplicantDataBoolFieldView) r1
        L_0x0025:
            if (r1 != 0) goto L_0x0029
            goto L_0x0104
        L_0x0029:
            java.lang.String r2 = r4.getValue(r3)
            if (r2 == 0) goto L_0x0034
            boolean r2 = java.lang.Boolean.parseBoolean(r2)
            goto L_0x0035
        L_0x0034:
            r2 = 0
        L_0x0035:
            r1.setChecked(r2)
            goto L_0x0104
        L_0x003a:
            boolean r0 = r3 instanceof com.sumsub.sns.core.presentation.form.model.FormItem.Date
            if (r0 == 0) goto L_0x0050
            boolean r0 = r2 instanceof com.sumsub.sns.core.widget.applicantData.SNSApplicantDataCalendarFieldView
            if (r0 == 0) goto L_0x0045
            r1 = r2
            com.sumsub.sns.core.widget.applicantData.SNSApplicantDataCalendarFieldView r1 = (com.sumsub.sns.core.widget.applicantData.SNSApplicantDataCalendarFieldView) r1
        L_0x0045:
            if (r1 == 0) goto L_0x0104
            java.lang.String r2 = r4.getValue(r3)
            com.sumsub.sns.core.presentation.form.viewutils.DateVIewKt.setValueFromItem(r1, r2)
            goto L_0x0104
        L_0x0050:
            boolean r0 = r3 instanceof com.sumsub.sns.core.presentation.form.model.FormItem.DateTime
            if (r0 == 0) goto L_0x0066
            boolean r0 = r2 instanceof com.sumsub.sns.core.widget.applicantData.SNSApplicantDataDateTimeFieldView
            if (r0 == 0) goto L_0x005b
            r1 = r2
            com.sumsub.sns.core.widget.applicantData.SNSApplicantDataDateTimeFieldView r1 = (com.sumsub.sns.core.widget.applicantData.SNSApplicantDataDateTimeFieldView) r1
        L_0x005b:
            if (r1 == 0) goto L_0x0104
            java.lang.String r2 = r4.getValue(r3)
            com.sumsub.sns.core.presentation.form.viewutils.DateTimeViewKt.setValueFromItem(r1, r2)
            goto L_0x0104
        L_0x0066:
            boolean r0 = r3 instanceof com.sumsub.sns.core.presentation.form.model.FormItem.Select
            if (r0 == 0) goto L_0x007c
            boolean r0 = r2 instanceof com.sumsub.sns.core.widget.applicantData.SNSApplicantDataRadioGroupView
            if (r0 == 0) goto L_0x0071
            r1 = r2
            com.sumsub.sns.core.widget.applicantData.SNSApplicantDataRadioGroupView r1 = (com.sumsub.sns.core.widget.applicantData.SNSApplicantDataRadioGroupView) r1
        L_0x0071:
            if (r1 == 0) goto L_0x0104
            java.lang.String r2 = r4.getValue(r3)
            com.sumsub.sns.core.presentation.form.viewutils.SelectViewKt.setValueFromItem(r1, r2)
            goto L_0x0104
        L_0x007c:
            boolean r0 = r3 instanceof com.sumsub.sns.core.presentation.form.model.FormItem.SelectDropdown
            if (r0 == 0) goto L_0x0092
            boolean r0 = r2 instanceof com.sumsub.sns.core.widget.applicantData.SNSApplicantDataSelectionFieldView
            if (r0 == 0) goto L_0x0087
            r1 = r2
            com.sumsub.sns.core.widget.applicantData.SNSApplicantDataSelectionFieldView r1 = (com.sumsub.sns.core.widget.applicantData.SNSApplicantDataSelectionFieldView) r1
        L_0x0087:
            if (r1 == 0) goto L_0x0104
            java.lang.String r2 = r4.getValue(r3)
            com.sumsub.sns.core.presentation.form.viewutils.SelectDropdownViewKt.setValueFromItem(r1, r2)
            goto L_0x0104
        L_0x0092:
            boolean r0 = r3 instanceof com.sumsub.sns.core.presentation.form.model.FormItem.CountrySelect
            if (r0 == 0) goto L_0x00aa
            boolean r0 = r2 instanceof com.sumsub.sns.core.widget.applicantData.SNSApplicantDataSelectionCountryFieldView
            if (r0 == 0) goto L_0x009d
            r1 = r2
            com.sumsub.sns.core.widget.applicantData.SNSApplicantDataSelectionCountryFieldView r1 = (com.sumsub.sns.core.widget.applicantData.SNSApplicantDataSelectionCountryFieldView) r1
        L_0x009d:
            if (r1 == 0) goto L_0x0104
            r2 = r3
            com.sumsub.sns.core.presentation.form.model.FormItem$CountrySelect r2 = (com.sumsub.sns.core.presentation.form.model.FormItem.CountrySelect) r2
            java.lang.String r3 = r4.getValue(r3)
            com.sumsub.sns.core.presentation.form.viewutils.CountrySelectKt.setValueFromItem(r1, r2, r3)
            goto L_0x0104
        L_0x00aa:
            boolean r0 = r3 instanceof com.sumsub.sns.core.presentation.form.model.FormItem.Phone
            if (r0 == 0) goto L_0x00bd
            boolean r0 = r2 instanceof com.sumsub.sns.core.widget.applicantData.SNSApplicantDataPhoneFieldView
            if (r0 == 0) goto L_0x00b5
            r1 = r2
            com.sumsub.sns.core.widget.applicantData.SNSApplicantDataPhoneFieldView r1 = (com.sumsub.sns.core.widget.applicantData.SNSApplicantDataPhoneFieldView) r1
        L_0x00b5:
            if (r1 == 0) goto L_0x0104
            com.sumsub.sns.core.presentation.form.model.FormItem$Phone r3 = (com.sumsub.sns.core.presentation.form.model.FormItem.Phone) r3
            com.sumsub.sns.core.presentation.form.viewutils.PhoneViewKt.setValueFromItem(r1, r3, r4)
            goto L_0x0104
        L_0x00bd:
            boolean r0 = r3 instanceof com.sumsub.sns.core.presentation.form.model.FormItem.FileAttachment
            if (r0 == 0) goto L_0x00d5
            boolean r0 = r2 instanceof com.sumsub.sns.core.widget.applicantData.SNSApplicantDataFileFieldView
            if (r0 == 0) goto L_0x00c8
            r1 = r2
            com.sumsub.sns.core.widget.applicantData.SNSApplicantDataFileFieldView r1 = (com.sumsub.sns.core.widget.applicantData.SNSApplicantDataFileFieldView) r1
        L_0x00c8:
            if (r1 == 0) goto L_0x0104
            r2 = r3
            com.sumsub.sns.core.presentation.form.model.FormItem$FileAttachment r2 = (com.sumsub.sns.core.presentation.form.model.FormItem.FileAttachment) r2
            java.lang.String r3 = r4.getValue(r3)
            com.sumsub.sns.core.presentation.form.viewutils.FileAttachmentViewKt.setValueFromItem(r1, r2, r3)
            goto L_0x0104
        L_0x00d5:
            boolean r0 = r3 instanceof com.sumsub.sns.core.presentation.form.model.FormItem.MultiSelect
            if (r0 == 0) goto L_0x00ed
            boolean r0 = r2 instanceof com.sumsub.sns.core.widget.applicantData.SNSApplicantDataMutilselectFieldView
            if (r0 == 0) goto L_0x00e0
            r1 = r2
            com.sumsub.sns.core.widget.applicantData.SNSApplicantDataMutilselectFieldView r1 = (com.sumsub.sns.core.widget.applicantData.SNSApplicantDataMutilselectFieldView) r1
        L_0x00e0:
            if (r1 == 0) goto L_0x0104
            r2 = r3
            com.sumsub.sns.core.presentation.form.model.FormItem$MultiSelect r2 = (com.sumsub.sns.core.presentation.form.model.FormItem.MultiSelect) r2
            java.util.List r3 = r4.getValues(r3)
            com.sumsub.sns.core.presentation.form.viewutils.MultiselectViewKt.setValuesFromQuestionnaire(r1, r2, r3)
            goto L_0x0104
        L_0x00ed:
            boolean r0 = r3 instanceof com.sumsub.sns.core.presentation.form.model.FormItem.MultiFileAttachments
            if (r0 == 0) goto L_0x0104
            boolean r0 = r2 instanceof com.sumsub.sns.core.widget.applicantData.SNSApplicantDataFileFieldView
            if (r0 == 0) goto L_0x00f8
            r1 = r2
            com.sumsub.sns.core.widget.applicantData.SNSApplicantDataFileFieldView r1 = (com.sumsub.sns.core.widget.applicantData.SNSApplicantDataFileFieldView) r1
        L_0x00f8:
            if (r1 == 0) goto L_0x0104
            r2 = r3
            com.sumsub.sns.core.presentation.form.model.FormItem$MultiFileAttachments r2 = (com.sumsub.sns.core.presentation.form.model.FormItem.MultiFileAttachments) r2
            java.util.List r3 = r4.getValues(r3)
            com.sumsub.sns.core.presentation.form.viewutils.MultiFileAttachmentViewKt.setValuesFromQuestionnaire(r1, r2, r3)
        L_0x0104:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.presentation.form.FormItemViewUtilsKt.setValueFromItem(com.sumsub.sns.core.widget.applicantData.SNSApplicantDataBaseFieldView, com.sumsub.sns.core.presentation.form.model.FormItem, com.sumsub.sns.core.presentation.form.FormItemValueProvider):void");
    }
}
