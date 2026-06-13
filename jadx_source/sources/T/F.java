package T;

import B.C0001b;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public final class F extends C0001b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final G f1696d;

    public F(G g3) {
        this.f1696d = g3;
    }

    @Override // B.C0001b
    public final void b(View view, C.j jVar) {
        this.f61a.onInitializeAccessibilityNodeInfo(view, jVar.f97a);
        G g3 = this.f1696d;
        if (g3.f1697d.l()) {
            return;
        }
        RecyclerView recyclerView = g3.f1697d;
        if (recyclerView.getLayoutManager() != null) {
            recyclerView.getLayoutManager().getClass();
            RecyclerView.j(view);
        }
    }

    @Override // B.C0001b
    public final boolean c(View view, int i3, Bundle bundle) {
        if (super.c(view, i3, bundle)) {
            return true;
        }
        G g3 = this.f1696d;
        if (!g3.f1697d.l()) {
            RecyclerView recyclerView = g3.f1697d;
            if (recyclerView.getLayoutManager() != null) {
                z zVar = recyclerView.getLayoutManager().f1785b.f2654f;
            }
        }
        return false;
    }
}
