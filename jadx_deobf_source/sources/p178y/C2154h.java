package p178y;

import android.os.Process;

/* JADX INFO: renamed from: y.h */
/* JADX INFO: loaded from: classes.dex */
public final class C2154h extends Thread {

    /* JADX INFO: renamed from: f */
    public final int f5818f;

    public C2154h(Runnable runnable) {
        super(runnable, "fonts-androidx");
        this.f5818f = 10;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(this.f5818f);
        super.run();
    }
}
