package p128k;

/* JADX INFO: renamed from: k.q0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1690q0 implements Runnable {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f4652f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ ViewOnLongClickListenerC1692r0 f4653g;

    public /* synthetic */ RunnableC1690q0(ViewOnLongClickListenerC1692r0 viewOnLongClickListenerC1692r0, int i3) {
        this.f4652f = i3;
        this.f4653g = viewOnLongClickListenerC1692r0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f4652f) {
            case 0:
                this.f4653g.m3585c(false);
                break;
            default:
                this.f4653g.m3584a();
                break;
        }
    }
}
