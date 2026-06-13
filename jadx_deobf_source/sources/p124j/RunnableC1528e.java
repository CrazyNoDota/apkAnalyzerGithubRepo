package p124j;

import p096b0.C1021n;

/* JADX INFO: renamed from: j.e */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1528e implements Runnable {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C1529f f4281f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ MenuItemC1534k f4282g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ MenuC1533j f4283h;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ C1021n f4284i;

    public RunnableC1528e(C1021n c1021n, C1529f c1529f, MenuItemC1534k menuItemC1534k, MenuC1533j menuC1533j) {
        this.f4284i = c1021n;
        this.f4281f = c1529f;
        this.f4282g = menuItemC1534k;
        this.f4283h = menuC1533j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1529f c1529f = this.f4281f;
        if (c1529f != null) {
            C1021n c1021n = this.f4284i;
            ((ViewOnKeyListenerC1530g) c1021n.f2895f).f4292E = true;
            c1529f.f4286b.m3265c(false);
            ((ViewOnKeyListenerC1530g) c1021n.f2895f).f4292E = false;
        }
        MenuItemC1534k menuItemC1534k = this.f4282g;
        if (menuItemC1534k.isEnabled() && menuItemC1534k.hasSubMenu()) {
            this.f4283h.m3278p(menuItemC1534k, null, 4);
        }
    }
}
