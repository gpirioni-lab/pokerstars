package com.sumsub.sns.core.presentation.form;

import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.activity.result.ActivityResultRegistry;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.s;
import androidx.lifecycle.v;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.sumsub.log.a;
import com.sumsub.sns.core.R$id;
import com.sumsub.sns.core.R$layout;
import com.sumsub.sns.core.R$string;
import com.sumsub.sns.core.android.PickerLifecycleObserver;
import com.sumsub.sns.core.common.ExtensionsKt;
import com.sumsub.sns.core.common.LifecycleAwareFindView;
import com.sumsub.sns.core.common.b0;
import com.sumsub.sns.core.common.g;
import com.sumsub.sns.core.common.h;
import com.sumsub.sns.core.common.u;
import com.sumsub.sns.core.common.w;
import com.sumsub.sns.core.common.x;
import com.sumsub.sns.core.presentation.form.HostViewModel;
import com.sumsub.sns.core.presentation.form.model.ConditionValidator;
import com.sumsub.sns.core.presentation.form.model.FormItem;
import com.sumsub.sns.core.presentation.form.model.FormItemExtensionsKt;
import com.sumsub.sns.core.presentation.form.viewadapter.FormItemAdapter;
import com.sumsub.sns.core.presentation.util.FragmentUniqueIdHolder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.e0;
import kotlin.jvm.internal.n0;
import kotlin.reflect.l;
import on.l0;
import org.jetbrains.annotations.NotNull;
import ph.b;
import sk.m;
import wn.n;

@Metadata(bv = {}, d1 = {"\u0000½\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n*\u0003JMY\u0018\u0000 p2\u00020\u0001:\u0001pB\u0007¢\u0006\u0004\bn\u0010oJ\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J&\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u001a\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010\u000e\u001a\u00020\u0004H\u0016J\b\u0010\u000f\u001a\u00020\u0004H\u0016J\u0010\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0002H\u0016J\u0006\u0010\u0013\u001a\u00020\u0012J\u001a\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\b\u0010\u0017\u001a\u00020\u0004H\u0002J\u001c\u0010\u001a\u001a\u00020\u00042\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u001e\u0010 \u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001b2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0002J\u0010\u0010\"\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u001eH\u0002J\b\u0010#\u001a\u00020\u0004H\u0002J\u0018\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\u001d*\b\u0012\u0004\u0012\u00020$0\u001dH\u0002J\u0016\u0010&\u001a\b\u0012\u0004\u0012\u00020$0\u001d2\u0006\u0010!\u001a\u00020\u001eH\u0002J\u0010\u0010(\u001a\u00020\u00042\u0006\u0010'\u001a\u00020$H\u0002J \u0010,\u001a\u00020\u00042\u0006\u0010)\u001a\u00020\u00182\u000e\u0010+\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010\u001dH\u0002J\u001a\u0010.\u001a\u00020\u00042\u0006\u0010)\u001a\u00020\u00182\b\u0010-\u001a\u0004\u0018\u00010*H\u0002R\u0018\u0010!\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b!\u0010/R\u001d\u00105\u001a\u0004\u0018\u0001008BX\u0002¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u001d\u00108\u001a\u0004\u0018\u0001008BX\u0002¢\u0006\f\n\u0004\b6\u00102\u001a\u0004\b7\u00104R\u001d\u0010=\u001a\u0004\u0018\u0001098BX\u0002¢\u0006\f\n\u0004\b:\u00102\u001a\u0004\b;\u0010<R\u0018\u0010?\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0018\u0010B\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0018\u0010E\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010H\u001a\u00020G8\u0002X\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0014\u0010K\u001a\u00020J8\u0002X\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010N\u001a\u00020M8\u0002X\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010P\u001a\u00020\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010(\u001a\u00020\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010QR\u001c\u0010R\u001a\b\u0012\u0004\u0012\u00020$0\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\"\u0010V\u001a\u000e\u0012\u0004\u0012\u00020U\u0012\u0004\u0012\u00020\u00180T8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u0016\u0010X\u001a\u00020\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bX\u0010QR\u0014\u0010Z\u001a\u00020Y8\u0002X\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u001b\u0010a\u001a\u00020\\8BX\u0002¢\u0006\f\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`R\u0014\u0010d\u001a\u00020\u00188BX\u0004¢\u0006\u0006\u001a\u0004\bb\u0010cR\u0014\u0010f\u001a\u00020\u00188BX\u0004¢\u0006\u0006\u001a\u0004\be\u0010cR\u0016\u0010j\u001a\u0004\u0018\u00010g8BX\u0004¢\u0006\u0006\u001a\u0004\bh\u0010iR\u0016\u0010m\u001a\u0004\u0018\u00010\b8BX\u0004¢\u0006\u0006\u001a\u0004\bk\u0010l¨\u0006q"}, d2 = {"Lcom/sumsub/sns/core/presentation/form/FormFragment;", "Landroidx/fragment/app/Fragment;", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "view", "onViewCreated", "onDestroyView", "onDestroy", "outState", "onSaveInstanceState", "", "validateForm", "Lcom/sumsub/sns/core/presentation/form/HostViewModel$FormViewState;", "state", "handleFormStateUpdated", "removeObserver", "", "mimeTypes", "prepareObserver", "", "currentPageNumber", "", "Lcom/sumsub/sns/core/presentation/form/HostViewModel$Page;", "pages", "showPage", "page", "showQuestions", "updateVisibleItems", "Lcom/sumsub/sns/core/presentation/form/model/FormItem;", "filterItemsByConditions", "prepareFormItems", "item", "updateItemCache", "requestId", "Landroid/net/Uri;", "uris", "handleMultiFilePickResult", "uri", "handleFilePickResult", "Lcom/sumsub/sns/core/presentation/form/HostViewModel$Page;", "Landroid/widget/TextView;", "tvTitle$delegate", "Lcom/sumsub/sns/core/common/LifecycleAwareFindView;", "getTvTitle", "()Landroid/widget/TextView;", "tvTitle", "tvSubtitle$delegate", "getTvSubtitle", "tvSubtitle", "Landroidx/recyclerview/widget/RecyclerView;", "list$delegate", "getList", "()Landroidx/recyclerview/widget/RecyclerView;", "list", "Landroidx/recyclerview/widget/LinearLayoutManager;", "listLayoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "Lcom/sumsub/sns/core/presentation/form/viewadapter/FormItemAdapter;", "formItemAdapter", "Lcom/sumsub/sns/core/presentation/form/viewadapter/FormItemAdapter;", "Lcom/sumsub/sns/core/android/PickerLifecycleObserver;", "observer", "Lcom/sumsub/sns/core/android/PickerLifecycleObserver;", "Lcom/sumsub/sns/core/presentation/util/FragmentUniqueIdHolder;", "uniqueIdHolder", "Lcom/sumsub/sns/core/presentation/util/FragmentUniqueIdHolder;", "com/sumsub/sns/core/presentation/form/FormFragment$adapterItemValueProvider$1", "adapterItemValueProvider", "Lcom/sumsub/sns/core/presentation/form/FormFragment$adapterItemValueProvider$1;", "com/sumsub/sns/core/presentation/form/FormFragment$formItemValidationValueProvider$1", "formItemValidationValueProvider", "Lcom/sumsub/sns/core/presentation/form/FormFragment$formItemValidationValueProvider$1;", "scrollRestored", "Z", "visibleItems", "Ljava/util/List;", "", "Lcom/sumsub/sns/core/presentation/form/FieldId;", "itemErrorMap", "Ljava/util/Map;", "disableSubmitModelUpdates", "com/sumsub/sns/core/presentation/form/FormFragment$fieldViewCallback$1", "fieldViewCallback", "Lcom/sumsub/sns/core/presentation/form/FormFragment$fieldViewCallback$1;", "Lcom/sumsub/sns/core/presentation/form/ItemValueCache;", "itemValueCache$delegate", "Lsk/m;", "getItemValueCache", "()Lcom/sumsub/sns/core/presentation/form/ItemValueCache;", "itemValueCache", "getClientTag", "()Ljava/lang/String;", "clientTag", "getLogTag", "logTag", "Lcom/sumsub/sns/core/presentation/form/HostViewModel;", "getHostViewModel", "()Lcom/sumsub/sns/core/presentation/form/HostViewModel;", "hostViewModel", "getContent", "()Landroid/view/ViewGroup;", "content", "<init>", "()V", "Companion", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
public final class FormFragment extends Fragment {
    static final /* synthetic */ l<Object>[] $$delegatedProperties = {n0.j(new e0(FormFragment.class, "tvTitle", "getTvTitle()Landroid/widget/TextView;", 0)), n0.j(new e0(FormFragment.class, "tvSubtitle", "getTvSubtitle()Landroid/widget/TextView;", 0)), n0.j(new e0(FormFragment.class, "list", "getList()Landroidx/recyclerview/widget/RecyclerView;", 0))};
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    @NotNull
    private final FormFragment$adapterItemValueProvider$1 adapterItemValueProvider = new FormFragment$adapterItemValueProvider$1(this);
    /* access modifiers changed from: private */
    public boolean disableSubmitModelUpdates;
    @NotNull
    private final FormFragment$fieldViewCallback$1 fieldViewCallback = new FormFragment$fieldViewCallback$1(this);
    private FormItemAdapter formItemAdapter;
    @NotNull
    private final FormFragment$formItemValidationValueProvider$1 formItemValidationValueProvider = new FormFragment$formItemValidationValueProvider$1(this);
    /* access modifiers changed from: private */
    @NotNull
    public Map<FieldId, String> itemErrorMap = n0.i();
    @NotNull
    private final m itemValueCache$delegate = o.a(new FormFragment$itemValueCache$2(this));
    @NotNull
    private final LifecycleAwareFindView list$delegate = w.a(this, R$id.sns_list);
    private LinearLayoutManager listLayoutManager;
    /* access modifiers changed from: private */
    public PickerLifecycleObserver observer;
    private HostViewModel.Page page;
    private boolean scrollRestored;
    @NotNull
    private final LifecycleAwareFindView tvSubtitle$delegate = w.a(this, R$id.sns_subtitle);
    @NotNull
    private final LifecycleAwareFindView tvTitle$delegate = w.a(this, R$id.sns_title);
    @NotNull
    private final FragmentUniqueIdHolder uniqueIdHolder = new FragmentUniqueIdHolder();
    private boolean updateItemCache;
    @NotNull
    private List<? extends FormItem> visibleItems = r.j();

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/sumsub/sns/core/presentation/form/FormFragment$Companion;", "", "()V", "ARG_CLIENT_TAG", "", "KEY_CACHE_BUNDLE", "KEY_OBSERVER_ITEM_ID", "SCROLL_STATE", "newInstance", "Landroidx/fragment/app/Fragment;", "clientTag", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Fragment newInstance(@NotNull String str) {
            Bundle bundle = new Bundle();
            bundle.putString("client_tag", str);
            FormFragment formFragment = new FormFragment();
            formFragment.setArguments(bundle);
            return formFragment;
        }
    }

    private final List<FormItem> filterItemsByConditions(List<? extends FormItem> list) {
        l0<HostViewModel.FormViewState> formViewState;
        HostViewModel.FormViewState value;
        List<HostViewModel.Page> pages;
        boolean z10;
        HostViewModel hostViewModel = getHostViewModel();
        if (hostViewModel == null || (formViewState = hostViewModel.getFormViewState()) == null || (value = formViewState.getValue()) == null || (pages = value.getPages()) == null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (HostViewModel.Page items : pages) {
            boolean unused = w.z(arrayList, items.getItems());
        }
        ConditionValidator.CheckResult checkConditions = ConditionValidator.INSTANCE.checkConditions(arrayList, getItemValueCache());
        Set<String> component1 = checkConditions.component1();
        Set<FieldId> component2 = checkConditions.component2();
        if (!component1.isEmpty()) {
            a aVar = a.f32454a;
            String logTag = getLogTag();
            wg.a.d(aVar, logTag, "hidden sections: " + component1.size(), (Throwable) null, 4, (Object) null);
        }
        if (b0.f33428a.isDebug()) {
            ArrayList<FormItem> arrayList2 = new ArrayList<>();
            for (T next : list) {
                if (component2.contains(FormFragmentKt.getFieldId((FormItem) next))) {
                    arrayList2.add(next);
                }
            }
            a aVar2 = a.f32454a;
            String logTag2 = getLogTag();
            wg.a.d(aVar2, logTag2, "hidden items: " + arrayList2.size(), (Throwable) null, 4, (Object) null);
            for (FormItem formItem : arrayList2) {
                a aVar3 = a.f32454a;
                String logTag3 = getLogTag();
                wg.a.d(aVar3, logTag3, "hidden " + formItem, (Throwable) null, 4, (Object) null);
            }
        }
        List V0 = z.V0(list);
        ArrayList arrayList3 = new ArrayList();
        for (Object next2 : V0) {
            FormItem formItem2 = (FormItem) next2;
            boolean z11 = formItem2 instanceof FormItem.Section;
            if ((!z11 || component1.contains(((FormItem.Section) formItem2).getSectionId())) && (z11 || component2.contains(FormFragmentKt.getFieldId(formItem2)))) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10) {
                arrayList3.add(next2);
            }
        }
        return arrayList3;
    }

    /* access modifiers changed from: private */
    public final String getClientTag() {
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("client_tag") : null;
        return string == null ? "_" : string;
    }

    private final ViewGroup getContent() {
        return getList();
    }

    /* access modifiers changed from: private */
    public final HostViewModel getHostViewModel() {
        FormViewModelProvider formViewModelProvider;
        FormViewModelProvider formViewModelProvider2;
        HostViewModel hostViewModel;
        Fragment parentFragment = getParentFragment();
        if (parentFragment instanceof FormViewModelProvider) {
            formViewModelProvider = (FormViewModelProvider) parentFragment;
        } else {
            formViewModelProvider = null;
        }
        if (formViewModelProvider != null && (hostViewModel = formViewModelProvider.getHostViewModel()) != null) {
            return hostViewModel;
        }
        s activity = getActivity();
        if (activity instanceof FormViewModelProvider) {
            formViewModelProvider2 = (FormViewModelProvider) activity;
        } else {
            formViewModelProvider2 = null;
        }
        if (formViewModelProvider2 != null) {
            return formViewModelProvider2.getHostViewModel();
        }
        return null;
    }

    /* access modifiers changed from: private */
    public final ItemValueCache getItemValueCache() {
        return (ItemValueCache) this.itemValueCache$delegate.getValue();
    }

    private final RecyclerView getList() {
        return (RecyclerView) this.list$delegate.a(this, $$delegatedProperties[2]);
    }

    /* access modifiers changed from: private */
    public final String getLogTag() {
        return getClientTag() + "::FormFragment";
    }

    private final TextView getTvSubtitle() {
        return (TextView) this.tvSubtitle$delegate.a(this, $$delegatedProperties[1]);
    }

    private final TextView getTvTitle() {
        return (TextView) this.tvTitle$delegate.a(this, $$delegatedProperties[0]);
    }

    /* access modifiers changed from: private */
    public final void handleFilePickResult(String str, Uri uri) {
        HostViewModel hostViewModel;
        a aVar = a.f32454a;
        String logTag = getLogTag();
        wg.a.d(aVar, logTag, "handleFilePickResult: " + str + " -> " + uri, (Throwable) null, 4, (Object) null);
        if (uri != null) {
            try {
                zn.a a10 = u.a();
                FieldId fieldId = (FieldId) a10.b(n.c(a10.a(), n0.g(FieldId.class)), str);
                if (fieldId != null && (hostViewModel = getHostViewModel()) != null) {
                    hostViewModel.onPickedFiles(requireContext(), fieldId, q.e(uri));
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* access modifiers changed from: private */
    public final void handleFormStateUpdated(HostViewModel.FormViewState formViewState, Bundle bundle) {
        Object obj;
        RecyclerView.p layoutManager;
        String[] strArr;
        wg.a.d(a.f32454a, getLogTag(), "handleFormStateUpdated: " + formViewState, (Throwable) null, 4, (Object) null);
        HostViewModel.Page page2 = null;
        if (!formViewState.getPages().isEmpty()) {
            PickerLifecycleObserver pickerLifecycleObserver = this.observer;
            if (pickerLifecycleObserver != null) {
                strArr = pickerLifecycleObserver.a();
            } else {
                strArr = null;
            }
            if (strArr == null) {
                removeObserver();
            }
            prepareObserver(formViewState.getMimeTypes(), bundle);
        }
        showPage(formViewState.getCurrentPageIndex(), formViewState.getPages());
        HostViewModel.Page currentPage = formViewState.getCurrentPage();
        if (currentPage != null) {
            if (!currentPage.getItems().isEmpty()) {
                page2 = currentPage;
            }
            if (page2 != null && bundle != null) {
                if (Build.VERSION.SDK_INT >= 33) {
                    obj = bundle.getParcelable("SCROLL_STATE", Parcelable.class);
                } else {
                    obj = bundle.getParcelable("SCROLL_STATE");
                }
                Parcelable parcelable = (Parcelable) obj;
                if (parcelable != null && !this.scrollRestored) {
                    RecyclerView list = getList();
                    if (!(list == null || (layoutManager = list.getLayoutManager()) == null)) {
                        layoutManager.onRestoreInstanceState(parcelable);
                    }
                    this.scrollRestored = true;
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public final void handleMultiFilePickResult(String str, List<? extends Uri> list) {
        HostViewModel hostViewModel;
        a aVar = a.f32454a;
        String logTag = getLogTag();
        wg.a.d(aVar, logTag, "handleMultiFilePickResult: " + str + " -> " + list, (Throwable) null, 4, (Object) null);
        if (list != null && !list.isEmpty()) {
            try {
                zn.a a10 = u.a();
                FieldId fieldId = (FieldId) a10.b(n.c(a10.a(), n0.g(FieldId.class)), str);
                if (fieldId != null && (hostViewModel = getHostViewModel()) != null) {
                    hostViewModel.onPickedFiles(requireContext(), fieldId, list);
                }
            } catch (Throwable unused) {
            }
        }
    }

    private final List<FormItem> prepareFormItems(HostViewModel.Page page2) {
        List<FormItem> items = page2.getItems();
        ArrayList arrayList = new ArrayList();
        String title = page2.getTitle();
        if (title != null) {
            arrayList.add(new FormItem.Title(title, ""));
        }
        String subtitle = page2.getSubtitle();
        if (subtitle != null) {
            arrayList.add(new FormItem.Subtitle(subtitle, ""));
        }
        arrayList.addAll(items);
        return arrayList;
    }

    private final void prepareObserver(String str, Bundle bundle) {
        String string;
        if (this.observer == null) {
            ActivityResultRegistry activityResultRegistry = requireActivity().getActivityResultRegistry();
            String uniqueId = this.uniqueIdHolder.getUniqueId();
            if (str == null) {
                str = getString(R$string.sns_questionnaire_mime_types);
            }
            PickerLifecycleObserver pickerLifecycleObserver = new PickerLifecycleObserver(activityResultRegistry, uniqueId, g.a(str), new FormFragment$prepareObserver$1(this), new FormFragment$prepareObserver$2(this));
            if (!(bundle == null || (string = bundle.getString("OBSERVER_ITEM_ID")) == null)) {
                pickerLifecycleObserver.c(string);
            }
            getLifecycle().a(pickerLifecycleObserver);
            this.observer = pickerLifecycleObserver;
        }
    }

    private final void removeObserver() {
        PickerLifecycleObserver pickerLifecycleObserver = this.observer;
        if (pickerLifecycleObserver != null) {
            getLifecycle().d(pickerLifecycleObserver);
            this.observer = null;
        }
    }

    private final void showPage(int i10, List<HostViewModel.Page> list) {
        Integer num;
        String f10;
        Spanned spanned;
        List<FormItem> items;
        HostViewModel.Page page2 = (HostViewModel.Page) z.k0(list, i10);
        a aVar = a.f32454a;
        String logTag = getLogTag();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("showPage: ");
        sb2.append(i10);
        sb2.append(" has ");
        Spanned spanned2 = null;
        if (page2 == null || (items = page2.getItems()) == null) {
            num = null;
        } else {
            num = Integer.valueOf(items.size());
        }
        sb2.append(num);
        sb2.append(" items");
        wg.a.d(aVar, logTag, sb2.toString(), (Throwable) null, 4, (Object) null);
        if (!list.isEmpty() && page2 != null) {
            TextView tvTitle = getTvTitle();
            if (tvTitle != null) {
                String title = page2.getTitle();
                if (title != null) {
                    spanned = h.a((CharSequence) title, requireContext());
                } else {
                    spanned = null;
                }
                h.a(tvTitle, (CharSequence) spanned);
            }
            TextView tvSubtitle = getTvSubtitle();
            if (tvSubtitle != null) {
                String subtitle = page2.getSubtitle();
                if (!(subtitle == null || (f10 = k.f(subtitle)) == null)) {
                    spanned2 = h.a((CharSequence) f10, requireContext());
                }
                h.a(tvSubtitle, (CharSequence) spanned2);
            }
            TextView tvTitle2 = getTvTitle();
            if (tvTitle2 != null) {
                ExtensionsKt.handleUrlClicks(tvTitle2, new FormFragment$showPage$1(this));
            }
            TextView tvSubtitle2 = getTvSubtitle();
            if (tvSubtitle2 != null) {
                ExtensionsKt.handleUrlClicks(tvSubtitle2, new FormFragment$showPage$2(this));
            }
            showQuestions(page2);
        }
    }

    /* JADX WARNING: type inference failed for: r5v6, types: [java.util.List, java.util.Collection] */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x009d, code lost:
        if (r6 != false) goto L_0x00a1;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void showQuestions(com.sumsub.sns.core.presentation.form.HostViewModel.Page r12) {
        /*
            r11 = this;
            com.sumsub.sns.core.presentation.form.HostViewModel$Page r0 = r11.page
            boolean r0 = kotlin.jvm.internal.Intrinsics.a(r0, r12)
            if (r0 == 0) goto L_0x0017
            com.sumsub.log.a r1 = com.sumsub.log.a.f32454a
            java.lang.String r2 = r11.getLogTag()
            r4 = 0
            r5 = 4
            r6 = 0
            java.lang.String r3 = "skipping page update"
            wg.a.d(r1, r2, r3, r4, r5, r6)
            return
        L_0x0017:
            boolean r0 = r11.isAdded()
            if (r0 != 0) goto L_0x001e
            return
        L_0x001e:
            com.sumsub.log.a r1 = com.sumsub.log.a.f32454a
            java.lang.String r2 = r11.getLogTag()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r3 = "creating views for page "
            r0.append(r3)
            int r3 = r12.getIndex()
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            r4 = 0
            r5 = 4
            r6 = 0
            wg.a.d(r1, r2, r3, r4, r5, r6)
            r0 = 1
            r11.disableSubmitModelUpdates = r0
            java.util.Map r1 = kotlin.collections.n0.i()
            r11.itemErrorMap = r1
            r11.updateItemCache = r0
            r11.updateVisibleItems()
            r1 = 0
            r11.updateItemCache = r1
            java.util.List<? extends com.sumsub.sns.core.presentation.form.model.FormItem> r2 = r11.visibleItems
            java.util.Iterator r2 = r2.iterator()
        L_0x0056:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x00cc
            java.lang.Object r3 = r2.next()
            com.sumsub.sns.core.presentation.form.model.FormItem r3 = (com.sumsub.sns.core.presentation.form.model.FormItem) r3
            com.sumsub.sns.core.common.b0 r4 = com.sumsub.sns.core.common.b0.f33428a
            boolean r4 = r4.isDebug()
            if (r4 == 0) goto L_0x0056
            com.sumsub.log.a r4 = com.sumsub.log.a.f32454a
            java.lang.String r6 = r11.getLogTag()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r7 = "showing view for "
            r5.append(r7)
            java.lang.String r7 = r3.toShortString()
            r5.append(r7)
            java.lang.String r7 = r5.toString()
            r8 = 0
            r9 = 4
            r10 = 0
            r5 = r4
            wg.a.d(r5, r6, r7, r8, r9, r10)
            java.lang.String r5 = r3.getValue()
            if (r5 != 0) goto L_0x00a1
            java.util.List r5 = r3.getValues()
            if (r5 == 0) goto L_0x00a0
            boolean r6 = r5.isEmpty()
            r6 = r6 ^ r0
            if (r6 == 0) goto L_0x00a0
            goto L_0x00a1
        L_0x00a0:
            r5 = 0
        L_0x00a1:
            if (r5 == 0) goto L_0x0056
            java.lang.String r6 = r11.getLogTag()
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r8 = "initial value for "
            r7.append(r8)
            java.lang.String r3 = r3.toShortString()
            r7.append(r3)
            java.lang.String r3 = " = "
            r7.append(r3)
            r7.append(r5)
            java.lang.String r7 = r7.toString()
            r8 = 0
            r9 = 4
            r10 = 0
            r5 = r4
            wg.a.d(r5, r6, r7, r8, r9, r10)
            goto L_0x0056
        L_0x00cc:
            r11.disableSubmitModelUpdates = r1
            r11.page = r12
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.presentation.form.FormFragment.showQuestions(com.sumsub.sns.core.presentation.form.HostViewModel$Page):void");
    }

    private final void updateItemCache(FormItem formItem) {
        String str = "";
        if (formItem.isMultivalued()) {
            ItemValueCache itemValueCache = getItemValueCache();
            String sectionId = formItem.getSectionId();
            if (sectionId == null) {
                sectionId = str;
            }
            String p10 = formItem.getItem().p();
            if (p10 != null) {
                str = p10;
            }
            List<String> values = formItem.getValues();
            if (values == null || !(!values.isEmpty())) {
                values = null;
            }
            itemValueCache.onValuesChanged(sectionId, str, values);
            return;
        }
        ItemValueCache itemValueCache2 = getItemValueCache();
        String sectionId2 = formItem.getSectionId();
        if (sectionId2 == null) {
            sectionId2 = str;
        }
        String p11 = formItem.getItem().p();
        if (p11 != null) {
            str = p11;
        }
        itemValueCache2.onValueChanged(sectionId2, str, formItem.getValue());
    }

    /* access modifiers changed from: private */
    public final void updateVisibleItems() {
        l0<HostViewModel.FormViewState> formViewState;
        HostViewModel.FormViewState value;
        HostViewModel.Page page2;
        Object obj;
        HostViewModel hostViewModel = getHostViewModel();
        if (hostViewModel != null && (formViewState = hostViewModel.getFormViewState()) != null && (value = formViewState.getValue()) != null && (page2 = (HostViewModel.Page) z.k0(value.getPages(), value.getCurrentPageIndex())) != null) {
            List<FormItem> filterItemsByConditions = filterItemsByConditions(prepareFormItems(page2));
            ArrayList<FormItem> arrayList = new ArrayList<>(s.u(filterItemsByConditions, 10));
            for (FormItem formItem : filterItemsByConditions) {
                String str = this.itemErrorMap.get(FormFragmentKt.getFieldId(formItem));
                if (str != null) {
                    a aVar = a.f32454a;
                    String logTag = getLogTag();
                    wg.a.d(aVar, logTag, "field with error " + formItem.toShortString(), (Throwable) null, 4, (Object) null);
                    FormItem copyWithError = FormItemExtensionsKt.copyWithError(formItem, str);
                    if (copyWithError != null) {
                        formItem = copyWithError;
                    }
                }
                arrayList.add(formItem);
            }
            this.visibleItems = arrayList;
            if (this.updateItemCache) {
                for (FormItem updateItemCache2 : arrayList) {
                    updateItemCache(updateItemCache2);
                }
            }
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (((FormItem) obj) instanceof FormItem.Phone) {
                    break;
                }
            }
            FormItem formItem2 = (FormItem) obj;
            if (formItem2 != null) {
                a aVar2 = a.f32454a;
                String logTag2 = getLogTag();
                wg.a.d(aVar2, logTag2, "phone field error=" + formItem2.getError(), (Throwable) null, 4, (Object) null);
            }
            a aVar3 = a.f32454a;
            String logTag3 = getLogTag();
            wg.a.d(aVar3, logTag3, "visible " + arrayList.size() + " items", (Throwable) null, 4, (Object) null);
            FormItemAdapter formItemAdapter2 = this.formItemAdapter;
            if (formItemAdapter2 != null) {
                formItemAdapter2.setResources(arrayList);
            }
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: validateForm$lambda-7  reason: not valid java name */
    public static final void m21validateForm$lambda7(FormFragment formFragment, int i10) {
        RecyclerView list = formFragment.getList();
        if (list != null) {
            list.scrollToPosition(i10);
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.uniqueIdHolder.onCreate(bundle);
        if (bundle != null) {
            getItemValueCache().restoreFromBundle(bundle, "cache_bundle");
        }
        if (bundle != null) {
            prepareObserver((String) null, bundle);
        }
    }

    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        wg.a.d(a.f32454a, getLogTag(), "onCreateView", (Throwable) null, 4, (Object) null);
        return layoutInflater.inflate(R$layout.sns_form_fragment, viewGroup, false);
    }

    public void onDestroy() {
        wg.a.d(a.f32454a, getLogTag(), "onDestroy", (Throwable) null, 4, (Object) null);
        removeObserver();
        super.onDestroy();
    }

    public void onDestroyView() {
        wg.a.d(a.f32454a, getLogTag(), "onDestroyView", (Throwable) null, 4, (Object) null);
        super.onDestroyView();
    }

    public void onSaveInstanceState(@NotNull Bundle bundle) {
        Parcelable parcelable;
        RecyclerView.p layoutManager;
        String b10;
        super.onSaveInstanceState(bundle);
        this.uniqueIdHolder.onSaveInstanceState(bundle);
        PickerLifecycleObserver pickerLifecycleObserver = this.observer;
        if (!(pickerLifecycleObserver == null || (b10 = pickerLifecycleObserver.b()) == null)) {
            bundle.putString("OBSERVER_ITEM_ID", b10);
        }
        RecyclerView list = getList();
        if (list == null || (layoutManager = list.getLayoutManager()) == null) {
            parcelable = null;
        } else {
            parcelable = layoutManager.onSaveInstanceState();
        }
        bundle.putParcelable("SCROLL_STATE", parcelable);
        getItemValueCache().saveToBundle(bundle, "cache_bundle");
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        l0<HostViewModel.FormViewState> formViewState;
        super.onViewCreated(view, bundle);
        RecyclerView list = getList();
        if (list != null) {
            this.listLayoutManager = new LinearLayoutManager(list.getContext());
            list.setLayoutManager(new LinearLayoutManager(list.getContext()));
            FormItemAdapter formItemAdapter2 = new FormItemAdapter(this.adapterItemValueProvider);
            formItemAdapter2.setCallback(this.fieldViewCallback);
            this.formItemAdapter = formItemAdapter2;
            list.setAdapter(formItemAdapter2);
        }
        HostViewModel hostViewModel = getHostViewModel();
        if (hostViewModel != null && (formViewState = hostViewModel.getFormViewState()) != null) {
            x.b(formViewState, (v) this, new FormFragment$onViewCreated$2(this, bundle, (d<? super FormFragment$onViewCreated$2>) null));
        }
    }

    public final boolean validateForm() {
        l0<HostViewModel.FormViewState> formViewState;
        HostViewModel.FormViewState value;
        HostViewModel.ValidationStrings validationStrings;
        RecyclerView list;
        if (getContent() == null) {
            return false;
        }
        FormItem formItem = null;
        HostViewModel hostViewModel = getHostViewModel();
        if (hostViewModel == null || (formViewState = hostViewModel.getFormViewState()) == null || (value = formViewState.getValue()) == null || (validationStrings = value.getValidationStrings()) == null) {
            return false;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (FormItem formItem2 : this.visibleItems) {
            if (!FormItemExtensionsKt.check(formItem2, this.formItemValidationValueProvider)) {
                if (formItem == null) {
                    formItem = formItem2;
                }
                a aVar = a.f32454a;
                String logTag = getLogTag();
                wg.a.d(aVar, logTag, "failed check for " + formItem2.toShortString(), (Throwable) null, 4, (Object) null);
                String findError = FormItemExtensionsKt.findError(formItem2, validationStrings, this.formItemValidationValueProvider);
                if (findError != null) {
                    linkedHashMap.put(FormFragmentKt.getFieldId(formItem2), findError);
                }
            }
        }
        this.itemErrorMap = linkedHashMap;
        if (formItem == null) {
            return true;
        }
        updateVisibleItems();
        Iterator<? extends FormItem> it = this.visibleItems.iterator();
        int i10 = 0;
        while (true) {
            if (!it.hasNext()) {
                i10 = -1;
                break;
            } else if (Intrinsics.a(FormFragmentKt.getFieldId((FormItem) it.next()), FormFragmentKt.getFieldId(formItem))) {
                break;
            } else {
                i10++;
            }
        }
        a aVar2 = a.f32454a;
        String logTag2 = getLogTag();
        wg.a.d(aVar2, logTag2, "validateForm: scroll to " + i10 + " position", (Throwable) null, 4, (Object) null);
        if (i10 >= 0 && (list = getList()) != null) {
            list.post(new b(this, i10));
        }
        return false;
    }
}
