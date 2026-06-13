package j;

/* JADX INFO: renamed from: j.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0405e implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C0406f f4091f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ MenuItemC0411k f4092g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ MenuC0410j f4093h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ b0.n f4094i;

    public RunnableC0405e(b0.n nVar, C0406f c0406f, MenuItemC0411k menuItemC0411k, MenuC0410j menuC0410j) {
        this.f4094i = nVar;
        this.f4091f = c0406f;
        this.f4092g = menuItemC0411k;
        this.f4093h = menuC0410j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0406f c0406f = this.f4091f;
        if (c0406f != null) {
            b0.n nVar = this.f4094i;
            ((ViewOnKeyListenerC0407g) nVar.f2760f).f4102E = true;
            c0406f.f4096b.c(false);
            ((ViewOnKeyListenerC0407g) nVar.f2760f).f4102E = false;
        }
        MenuItemC0411k menuItemC0411k = this.f4092g;
        if (menuItemC0411k.isEnabled() && menuItemC0411k.hasSubMenu()) {
            this.f4093h.p(menuItemC0411k, null, 4);
        }
    }
}
