package p183z1;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: z1.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ExecutorC2180a implements Executor {

    /* JADX INFO: renamed from: g */
    public static final ExecutorC2180a f5860g = new ExecutorC2180a(0);

    /* JADX INFO: renamed from: h */
    public static final ExecutorC2180a f5861h = new ExecutorC2180a(1);

    /* JADX INFO: renamed from: i */
    public static final ExecutorC2180a f5862i = new ExecutorC2180a(2);

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f5863f;

    public /* synthetic */ ExecutorC2180a(int i3) {
        this.f5863f = i3;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f5863f) {
            case 0:
                runnable.run();
                break;
            case 1:
                runnable.run();
                break;
            default:
                runnable.run();
                break;
        }
    }
}
