package k;

import android.view.View;
import androidx.appcompat.widget.Toolbar;
import j.MenuItemC0411k;

/* JADX INFO: loaded from: classes.dex */
public final class k0 implements View.OnClickListener {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f4407f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f4408g;

    public k0(p0 p0Var) {
        this.f4408g = p0Var;
        p0Var.f4429a.getContext();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f4407f) {
            case 0:
                l0 l0Var = ((Toolbar) this.f4408g).f2306N;
                MenuItemC0411k menuItemC0411k = l0Var == null ? null : l0Var.f4410g;
                if (menuItemC0411k != null) {
                    menuItemC0411k.collapseActionView();
                }
                break;
            default:
                p0 p0Var = (p0) this.f4408g;
                if (p0Var.f4438k != null) {
                    p0Var.getClass();
                }
                break;
        }
    }

    public k0(Toolbar toolbar) {
        this.f4408g = toolbar;
    }
}
