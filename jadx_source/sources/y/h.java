package y;

import android.os.Process;

/* JADX INFO: loaded from: classes.dex */
public final class h extends Thread {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f5556f;

    public h(Runnable runnable) {
        super(runnable, "fonts-androidx");
        this.f5556f = 10;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(this.f5556f);
        super.run();
    }
}
