package p128k;

import android.view.View;
import androidx.appcompat.widget.Toolbar;
import p124j.MenuItemC1534k;

/* JADX INFO: renamed from: k.k0 */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnClickListenerC1678k0 implements View.OnClickListener {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f4614f = 0;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ Object f4615g;

    public ViewOnClickListenerC1678k0(C1688p0 c1688p0) {
        this.f4615g = c1688p0;
        c1688p0.f4637a.getContext();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f4614f) {
            case 0:
                C1680l0 c1680l0 = ((Toolbar) this.f4615g).f2420N;
                MenuItemC1534k menuItemC1534k = c1680l0 == null ? null : c1680l0.f4617g;
                if (menuItemC1534k != null) {
                    menuItemC1534k.collapseActionView();
                }
                break;
            default:
                C1688p0 c1688p0 = (C1688p0) this.f4615g;
                if (c1688p0.f4647k != null) {
                    c1688p0.getClass();
                }
                break;
        }
    }

    public ViewOnClickListenerC1678k0(Toolbar toolbar) {
        this.f4615g = toolbar;
    }
}
