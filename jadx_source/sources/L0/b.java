package L0;

import a.AbstractC0119a;
import android.os.Process;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f1061f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Runnable f1062g;

    public /* synthetic */ b(Runnable runnable, int i3) {
        this.f1061f = i3;
        this.f1062g = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1061f) {
            case 0:
                Process.setThreadPriority(0);
                this.f1062g.run();
                break;
            case 1:
                this.f1062g.run();
                break;
            default:
                try {
                    this.f1062g.run();
                } catch (Exception e) {
                    AbstractC0119a.Y("Executor", "Background execution failure.", e);
                    return;
                }
                break;
        }
    }

    public String toString() {
        switch (this.f1061f) {
            case 1:
                return this.f1062g.toString();
            default:
                return super.toString();
        }
    }
}
