package p043L0;

import android.os.Process;
import p091a.AbstractC0872a;

/* JADX INFO: renamed from: L0.b */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0479b implements Runnable {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f1109f;

    /* JADX INFO: renamed from: g */
    public final Runnable f1110g;

    public /* synthetic */ RunnableC0479b(Runnable runnable, int i3) {
        this.f1109f = i3;
        this.f1110g = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1109f) {
            case 0:
                Process.setThreadPriority(0);
                this.f1110g.run();
                break;
            case 1:
                this.f1110g.run();
                break;
            default:
                try {
                    this.f1110g.run();
                } catch (Exception e) {
                    AbstractC0872a.m1640Y("Executor", "Background execution failure.", e);
                    return;
                }
                break;
        }
    }

    public String toString() {
        switch (this.f1109f) {
            case 1:
                return this.f1110g.toString();
            default:
                return super.toString();
        }
    }
}
