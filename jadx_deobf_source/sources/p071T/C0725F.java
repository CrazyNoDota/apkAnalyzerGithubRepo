package p071T;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import p004B.C0049b;
import p008C.C0086j;

/* JADX INFO: renamed from: T.F */
/* JADX INFO: loaded from: classes.dex */
public final class C0725F extends C0049b {

    /* JADX INFO: renamed from: d */
    public final C0726G f1773d;

    public C0725F(C0726G c0726g) {
        this.f1773d = c0726g;
    }

    @Override // p004B.C0049b
    /* JADX INFO: renamed from: b */
    public final void mo146b(View view, C0086j c0086j) {
        this.f65a.onInitializeAccessibilityNodeInfo(view, c0086j.f105a);
        C0726G c0726g = this.f1773d;
        if (c0726g.f1774d.m2161l()) {
            return;
        }
        RecyclerView recyclerView = c0726g.f1774d;
        if (recyclerView.getLayoutManager() != null) {
            recyclerView.getLayoutManager().getClass();
            RecyclerView.m2151j(view);
        }
    }

    @Override // p004B.C0049b
    /* JADX INFO: renamed from: c */
    public final boolean mo147c(View view, int i3, Bundle bundle) {
        if (super.mo147c(view, i3, bundle)) {
            return true;
        }
        C0726G c0726g = this.f1773d;
        if (!c0726g.f1774d.m2161l()) {
            RecyclerView recyclerView = c0726g.f1774d;
            if (recyclerView.getLayoutManager() != null) {
                C0760z c0760z = recyclerView.getLayoutManager().f1870b.f2782f;
            }
        }
        return false;
    }
}
