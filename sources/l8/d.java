package l8;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.core.view.n0;
import i8.a;
import i8.c;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import m7.b;
import org.jetbrains.annotations.NotNull;
import y7.p;
import y7.q;
import y7.x;
import y7.y;

@Metadata(bv = {}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\b\u001a\u00020\u0002H\u0016J\b\u0010\t\u001a\u00020\u0006H\u0016R\u0016\u0010\f\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001c\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0016"}, d2 = {"Ll8/d;", "Ll8/p;", "", "text", "", "enabled", "", "g0", "q", "Q", "s", "Ljava/lang/String;", "markdownFormatText", "", "Li8/c;", "t", "Ljava/util/List;", "hyperlinkList", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "messaging_ui_release"}, k = 1, mv = {1, 6, 0})
public final class d extends p {
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    private String f18604s = "";
    @NotNull

    /* renamed from: t  reason: collision with root package name */
    private List<c> f18605t = new ArrayList();

    public d(@NotNull View view) {
        super(view);
    }

    public void Q() {
        String str;
        String string = getContext().getResources().getString(y.lp_accessibility_agent);
        String quantityString = getContext().getResources().getQuantityString(x.lp_accessibility_links, this.f18605t.size(), new Object[]{Integer.valueOf(this.f18605t.size())});
        String W = W();
        TextView textView = this.f26483d;
        textView.setContentDescription(this.f26483d.getText() + ", " + quantityString + ", " + W + ' ' + this.f26477n);
        if (TextUtils.isEmpty(this.f18669p)) {
            str = "";
        } else {
            str = this.f18669p;
        }
        C(string + ' ' + str + " : " + this.f26483d.getText() + ", " + quantityString + ' ' + W + ' ' + this.f26477n);
    }

    public void g0(String str, boolean z10) {
        super.g0(str, z10);
        if (str != null) {
            this.f18604s = str;
            a aVar = a.f18524a;
            List<c> b10 = aVar.b(str);
            this.f18605t = b10;
            SpannableStringBuilder a10 = aVar.a(str, b10, androidx.core.content.a.getColor(this.f26483d.getContext(), q.agent_bubble_message_markdown_hyperlink_text_color));
            this.f26483d.setMovementMethod(new j8.a(this.f18670q));
            this.f26483d.setText(a10);
            n0.l(this.f26483d);
        }
    }

    @NotNull
    public String q() {
        if (b.b(p.lp_markdown_hyperlink_copy_text_only)) {
            return super.q();
        }
        return this.f18604s;
    }
}
