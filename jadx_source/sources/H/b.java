package H;

import android.database.DataSetObserver;
import k.I;
import k.f0;

/* JADX INFO: loaded from: classes.dex */
public final class b extends DataSetObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f447b;

    public /* synthetic */ b(int i3, Object obj) {
        this.f446a = i3;
        this.f447b = obj;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        switch (this.f446a) {
            case 0:
                f0 f0Var = (f0) this.f447b;
                f0Var.f448f = true;
                f0Var.notifyDataSetChanged();
                break;
            default:
                I i3 = (I) this.f447b;
                if (i3.f4289A.isShowing()) {
                    i3.c();
                }
                break;
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        switch (this.f446a) {
            case 0:
                f0 f0Var = (f0) this.f447b;
                f0Var.f448f = false;
                f0Var.notifyDataSetInvalidated();
                break;
            default:
                ((I) this.f447b).dismiss();
                break;
        }
    }
}
