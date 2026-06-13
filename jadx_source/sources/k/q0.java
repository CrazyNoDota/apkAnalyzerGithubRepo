package k;

/* JADX INFO: loaded from: classes.dex */
public final class q0 implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f4443f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ r0 f4444g;

    public /* synthetic */ q0(r0 r0Var, int i3) {
        this.f4443f = i3;
        this.f4444g = r0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f4443f) {
            case 0:
                this.f4444g.c(false);
                break;
            default:
                this.f4444g.a();
                break;
        }
    }
}
