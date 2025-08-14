package b8;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.squareup.picasso.e;
import java.io.File;
import k8.b;
import s9.i0;
import u7.c;
import y7.t;
import y7.v;
import y7.w;

public class n0 extends Fragment implements MenuItem.OnMenuItemClickListener {
    public static final String Q = n0.class.getSimpleName();
    public static String R = "imageUri";
    private String I;
    private k8.b K;
    private ImageView L;
    private p0 O;
    private Menu P;

    class a extends androidx.core.view.a {
        a() {
        }

        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onPopulateAccessibilityEvent(view, accessibilityEvent);
            view.setClickable(false);
            view.setLongClickable(true);
        }
    }

    class b implements e {
        b() {
        }

        public void onError(Exception exc) {
        }

        public void onSuccess() {
            View view = n0.this.getView();
            if (view != null) {
                view.findViewById(t.lpui_full_image_progress_bar).setVisibility(8);
                view.findViewById(t.lpui_full_image_view).setVisibility(0);
            }
        }
    }

    public static n0 A0(String str) {
        Bundle bundle = new Bundle();
        bundle.putString(R, str);
        n0 n0Var = new n0();
        n0Var.setArguments(bundle);
        return n0Var;
    }

    private void B0() {
        Fragment parentFragment = getParentFragment();
        if (parentFragment instanceof k8.b) {
            this.K = (k8.b) getParentFragment();
        }
        if (parentFragment instanceof p0) {
            this.O = (p0) getParentFragment();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z0(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        getActivity().getMenuInflater().inflate(w.lpmessaging_ui_item_copy_menu, contextMenu);
        if (!TextUtils.isEmpty(this.I)) {
            int i10 = t.context_menu_share;
            contextMenu.findItem(i10).setVisible(true);
            contextMenu.findItem(i10).setOnMenuItemClickListener(this);
            int i11 = t.context_menu_save;
            contextMenu.findItem(i11).setVisible(true);
            contextMenu.findItem(i11).setOnMenuItemClickListener(this);
            contextMenu.findItem(t.context_menu_copy).setVisible(false);
        }
        this.P = contextMenu;
    }

    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (getArguments() != null) {
            this.I = getArguments().getString(R);
        }
    }

    public View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(v.lpmessaging_ui_fragment_full_image, viewGroup, false);
    }

    public void onDestroy() {
        this.O = null;
        this.K = null;
        super.onDestroy();
    }

    public void onDestroyView() {
        if (this.L != null) {
            Menu menu = this.P;
            if (menu != null) {
                int size = menu.size();
                for (int i10 = 0; i10 < size; i10++) {
                    MenuItem item = this.P.getItem(i10);
                    c cVar = c.f17176a;
                    String str = Q;
                    cVar.p(str, "Nullify item " + item);
                    if (item != null) {
                        item.setOnMenuItemClickListener((MenuItem.OnMenuItemClickListener) null);
                    }
                }
                this.P = null;
            }
            this.L.setOnCreateContextMenuListener((View.OnCreateContextMenuListener) null);
            androidx.core.view.n0.v0(this.L, (androidx.core.view.a) null);
            this.L = null;
        }
        i0.a(requireContext()).d(Q);
        super.onDestroyView();
    }

    public boolean onMenuItemClick(MenuItem menuItem) {
        k8.b bVar = this.K;
        if (bVar == null) {
            return false;
        }
        if (menuItem.getItemId() == t.context_menu_share) {
            bVar.n(this.I, b.a.SHARE);
            return true;
        } else if (menuItem.getItemId() != t.context_menu_save) {
            return false;
        } else {
            bVar.o(this.I);
            return true;
        }
    }

    public void onPause() {
        p0 p0Var = this.O;
        if (p0Var != null) {
            p0Var.h(false);
        }
        this.O = null;
        this.K = null;
        super.onPause();
    }

    public void onResume() {
        super.onResume();
        B0();
        p0 p0Var = this.O;
        if (p0Var != null) {
            p0Var.h(true);
        }
    }

    public void onViewCreated(@NonNull View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (getActivity() != null) {
            c cVar = c.f17176a;
            String str = Q;
            cVar.a(str, "onViewCreated: ImageUriString: " + this.I);
            InputMethodManager inputMethodManager = (InputMethodManager) getActivity().getSystemService("input_method");
            if (inputMethodManager != null) {
                inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
            }
            ImageView imageView = (ImageView) view.findViewById(t.lpui_full_image_view);
            this.L = imageView;
            imageView.setOnCreateContextMenuListener(new m0(this));
            androidx.core.view.n0.v0(this.L, new a());
            i0.a(requireContext()).o(new File(this.I)).w(str).l(this.L, new b());
        }
    }
}
