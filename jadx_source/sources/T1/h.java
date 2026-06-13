package T1;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f1824f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ i f1825g;

    public /* synthetic */ h(i iVar, int i3) {
        this.f1824f = i3;
        this.f1825g = iVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1824f) {
            case 0:
                this.f1825g.b();
                break;
            default:
                this.f1825g.b();
                break;
        }
    }
}
