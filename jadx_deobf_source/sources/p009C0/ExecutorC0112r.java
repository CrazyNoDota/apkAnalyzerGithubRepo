package p009C0;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: C0.r */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ExecutorC0112r implements Executor {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ ExecutorC0112r f160f = new ExecutorC0112r();

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }
}
