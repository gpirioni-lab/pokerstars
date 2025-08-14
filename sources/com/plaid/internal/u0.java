package com.plaid.internal;

import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonWithCardsPaneOuterClass$ButtonWithCardsPane;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalizedString;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public final class u0 extends RecyclerView.h<a> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final List<ButtonWithCardsPaneOuterClass$ButtonWithCardsPane.Rendering.Card> f23356a = new ArrayList();

    public static final class a extends RecyclerView.f0 {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public final ob f23357a;

        public a(@NotNull ob obVar) {
            super(obVar);
            this.f23357a = obVar;
        }
    }

    public int getItemCount() {
        return this.f23356a.size();
    }

    public void onBindViewHolder(RecyclerView.f0 f0Var, int i10) {
        String str;
        String a10;
        a aVar = (a) f0Var;
        ButtonWithCardsPaneOuterClass$ButtonWithCardsPane.Rendering.Card card = this.f23356a.get(i10);
        aVar.getClass();
        Common$LocalizedString title = card.getTitle();
        String str2 = null;
        if (!(title == null || (a10 = g9.a(title, aVar.f23357a.getResources(), (String) null, 0, 6)) == null)) {
            aVar.f23357a.setTitle(a10);
        }
        ob obVar = aVar.f23357a;
        Common$LocalizedString detail = card.getDetail();
        if (detail == null) {
            str = null;
        } else {
            str = g9.a(detail, aVar.f23357a.getResources(), (String) null, 0, 6);
        }
        obVar.setDetail(str);
        ob obVar2 = aVar.f23357a;
        Common$LocalizedString label = card.getLabel();
        if (label != null) {
            str2 = g9.a(label, aVar.f23357a.getResources(), (String) null, 0, 6);
        }
        obVar2.setLabel(str2);
    }

    public RecyclerView.f0 onCreateViewHolder(ViewGroup viewGroup, int i10) {
        ob obVar = new ob(viewGroup.getContext(), (AttributeSet) null, 0);
        obVar.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        return new a(obVar);
    }
}
