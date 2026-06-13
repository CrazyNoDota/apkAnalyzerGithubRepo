package androidx.appcompat.view.menu;

import C0.d;
import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import j.InterfaceC0409i;
import j.MenuItemC0411k;

/* JADX INFO: loaded from: classes.dex */
public final class ExpandedMenuView extends ListView implements InterfaceC0409i, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f2134f = {R.attr.background, R.attr.divider};

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        d dVarI = d.I(context, attributeSet, f2134f, R.attr.listViewStyle);
        TypedArray typedArray = (TypedArray) dVarI.f115g;
        if (typedArray.hasValue(0)) {
            setBackgroundDrawable(dVarI.v(0));
        }
        if (typedArray.hasValue(1)) {
            setDivider(dVarI.v(1));
        }
        dVarI.M();
    }

    @Override // j.InterfaceC0409i
    public final boolean a(MenuItemC0411k menuItemC0411k) {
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
