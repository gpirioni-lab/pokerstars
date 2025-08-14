package b8;

import android.content.Context;
import android.graphics.PorterDuff;
import android.net.Uri;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageSwitcher;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.squareup.picasso.q;
import java.io.File;
import m7.b;
import rb.d;
import s9.i0;
import s9.l;
import s9.r;
import sa.j0;
import sa.n0;
import ua.g;
import y7.p;
import y7.s;
import y7.t;
import y7.v;
import y7.y;

public class c extends Fragment {
    private String I;
    private EditText K;
    private Button L;
    private ImageButton O;
    private TextView P;
    private TextView Q;
    private ImageView R;
    private String S;
    private boolean T;
    private int X;
    private g Y;
    private String Z;

    /* renamed from: a0  reason: collision with root package name */
    private boolean f17306a0;

    /* renamed from: f0  reason: collision with root package name */
    private p0 f17307f0;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f17308a;

        /* JADX WARNING: Can't wrap try/catch for region: R(8:0|1|2|3|4|5|6|(3:7|8|10)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        static {
            /*
                ua.g[] r0 = ua.g.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f17308a = r0
                ua.g r1 = ua.g.PDF     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f17308a     // Catch:{ NoSuchFieldError -> 0x001d }
                ua.g r1 = ua.g.DOCX     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f17308a     // Catch:{ NoSuchFieldError -> 0x0028 }
                ua.g r1 = ua.g.XLSX     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f17308a     // Catch:{ NoSuchFieldError -> 0x0033 }
                ua.g r1 = ua.g.PPTX     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: b8.c.a.<clinit>():void");
        }
    }

    private void A0() {
        String l10 = r.l(getActivity().getApplicationContext(), Uri.parse(this.S));
        File file = new File(l10);
        if (!file.isFile()) {
            return;
        }
        if (file.delete()) {
            u7.c cVar = u7.c.f17176a;
            cVar.a("CaptionPreviewFragment", "deleteImageFile: File deleted successfully (" + l10 + ")");
            return;
        }
        u7.c cVar2 = u7.c.f17176a;
        cVar2.p("CaptionPreviewFragment", "deleteImageFile: Error deleting file (" + l10 + ")");
    }

    private void B0() {
        int i10;
        if (d.b(this.Y)) {
            int i11 = a.f17308a[this.Y.ordinal()];
            if (i11 == 1) {
                i10 = s.lp_pdf_thumbnail;
            } else if (i11 == 2) {
                i10 = s.lp_docx_thumbnail;
            } else if (i11 == 3) {
                i10 = s.lp_xlsx_thumbnail;
            } else if (i11 != 4) {
                i10 = s.lp_messaging_ui_icon_image_broken;
            } else {
                i10 = s.lp_pptx_thumbnail;
            }
            this.R.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
            this.R.setImageResource(i10);
            this.R.setContentDescription(getResources().getString(y.lp_accessibility_file_icon));
            String b10 = l.b(Uri.parse(this.S), getActivity());
            if (b10 != null) {
                this.Q.setVisibility(0);
                this.Q.setText(b10);
                return;
            }
            return;
        }
        i0.a(requireContext()).p(this.S).f(s.lp_messaging_ui_icon_image_broken).u((float) this.X).g().c().n(q.NO_STORE, q.NO_CACHE).o(com.squareup.picasso.r.NO_STORE, com.squareup.picasso.r.NO_CACHE).k(this.R);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C0(View view) {
        view.performAccessibilityAction(128, (Bundle) null);
        H0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean D0(TextView textView, int i10, KeyEvent keyEvent) {
        if (i10 != 4) {
            return false;
        }
        H0();
        return true;
    }

    public static c E0(String str, String str2, int i10, boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putString("BRAND_ID", str);
        bundle.putString("IMAGE_URI", str2);
        bundle.putInt("IMAGE_ORIENTATION", i10);
        bundle.putBoolean("IMAGE_FROM_CAMERA", z10);
        c cVar = new c();
        cVar.setArguments(bundle);
        return cVar;
    }

    private void F0() {
        this.L.setEnabled(true);
        this.O.setEnabled(true);
        Button button = this.L;
        Context requireContext = requireContext();
        int i10 = y7.q.lp_send_button_text_enable;
        button.setTextColor(androidx.core.content.a.getColor(requireContext, i10));
        this.O.getDrawable().setColorFilter(androidx.core.content.a.getColor(requireContext(), i10), PorterDuff.Mode.SRC_IN);
        a aVar = new a(this);
        if (b.b(p.M)) {
            this.O.setVisibility(0);
            this.L.setVisibility(8);
            this.O.setOnClickListener(aVar);
        } else {
            this.O.setVisibility(8);
            this.L.setVisibility(0);
            this.L.setOnClickListener(aVar);
        }
        this.K.setHint(y.lp_add_a_caption);
        if (b.b(p.f18955i)) {
            this.K.setInputType(278529);
            this.K.setImeOptions(4);
            this.K.setOnEditorActionListener(new b(this));
        } else {
            this.K.setInputType(147457);
        }
        this.K.setTextColor(androidx.core.content.a.getColor(requireContext(), y7.q.f18958a0));
        this.K.setHintTextColor(androidx.core.content.a.getColor(requireContext(), y7.q.Z));
        this.P.setText(y.lp_accessibility_image_caption);
        if (getView() != null) {
            getView().getRootView().clearFocus();
        }
        G0();
    }

    private void G0() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) getActivity().getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        this.L.setMaxWidth(displayMetrics.widthPixels / 2);
    }

    private void H0() {
        u7.c.f17176a.a("CaptionPreviewFragment", "startFileUpload: uploading file...");
        j0 a10 = n0.b().a();
        g gVar = this.Y;
        String str = this.I;
        a10.L0(gVar, str, str, this.S, this.K.getText().toString(), this.T);
        this.f17306a0 = true;
        p0 p0Var = this.f17307f0;
        if (p0Var != null) {
            p0Var.N();
        }
    }

    public void onCreate(@Nullable Bundle bundle) {
        int i10;
        super.onCreate(bundle);
        if (getArguments() != null) {
            this.I = getArguments().getString("BRAND_ID");
            this.S = getArguments().getString("IMAGE_URI");
            this.X = getArguments().getInt("IMAGE_ORIENTATION", 0);
            this.T = getArguments().getBoolean("IMAGE_FROM_CAMERA", false);
            u7.c cVar = u7.c.f17176a;
            cVar.a("CaptionPreviewFragment", "onCreate: Displaying preview image with URI: " + this.S);
        }
        g a10 = d.a(this.S, getActivity());
        this.Y = a10;
        if (d.b(a10)) {
            i10 = y.lp_send_document;
        } else {
            i10 = y.lp_send_photo;
        }
        this.Z = getString(i10);
    }

    public View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(v.lpmessaging_ui_fragment_caption_preview, viewGroup, false);
    }

    public void onDestroy() {
        p0 p0Var = this.f17307f0;
        if (p0Var != null) {
            p0Var.d(false, this.Z);
            this.f17307f0 = null;
        }
        if (this.T && !this.f17306a0) {
            A0();
        }
        super.onDestroy();
    }

    public void onDestroyView() {
        this.O.setOnClickListener((View.OnClickListener) null);
        this.K.setOnEditorActionListener((TextView.OnEditorActionListener) null);
        super.onDestroyView();
    }

    public void onPause() {
        p0 p0Var = this.f17307f0;
        if (p0Var != null) {
            p0Var.d(false, this.Z);
            this.f17307f0 = null;
        }
        super.onPause();
    }

    public void onResume() {
        super.onResume();
        Fragment parentFragment = getParentFragment();
        if (parentFragment instanceof p0) {
            this.f17307f0 = (p0) parentFragment;
        }
        p0 p0Var = this.f17307f0;
        if (p0Var != null) {
            p0Var.d(true, this.Z);
        }
    }

    public void onViewCreated(@NonNull View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.R = (ImageView) view.findViewById(t.lpui_caption_preview_image);
        this.Q = (TextView) view.findViewById(t.lpui_caption_preview_text);
        this.K = (EditText) view.findViewById(t.U);
        ((ImageSwitcher) view.findViewById(t.H)).setVisibility(8);
        this.L = (Button) view.findViewById(t.S);
        this.O = (ImageButton) view.findViewById(t.T);
        this.P = (TextView) view.findViewById(t.lpui_id_for_enter_text);
        F0();
        B0();
    }
}
