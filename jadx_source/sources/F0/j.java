package F0;

/* JADX INFO: loaded from: classes.dex */
public final class j implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f281f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ k f282g;

    public j(k kVar, int i3) {
        this.f282g = kVar;
        this.f281f = i3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f282g.i(this.f281f);
    }
}
