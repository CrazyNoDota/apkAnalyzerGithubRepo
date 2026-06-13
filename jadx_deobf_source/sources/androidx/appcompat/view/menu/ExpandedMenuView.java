package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import p009C0.C0098d;
import p124j.InterfaceC1532i;
import p124j.MenuItemC1534k;

/* JADX INFO: loaded from: classes.dex */
public final class ExpandedMenuView extends ListView implements InterfaceC1532i, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: f */
    public static final int[] f2239f = {R.attr.background, R.attr.divider};

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        C0098d c0098dM408I = C0098d.m408I(context, attributeSet, f2239f, R.attr.listViewStyle);
        TypedArray typedArray = (TypedArray) c0098dM408I.f124g;
        if (typedArray.hasValue(0)) {
            setBackgroundDrawable(c0098dM408I.m444v(0));
        }
        if (typedArray.hasValue(1)) {
            setDivider(c0098dM408I.m444v(1));
        }
        c0098dM408I.m420M();
    }

    @Override // p124j.InterfaceC1532i
    /* JADX INFO: renamed from: a */
    public final boolean mo1724a(MenuItemC1534k menuItemC1534k) {
        throw null;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i3, long j3) {
        throw null;
    }
}
