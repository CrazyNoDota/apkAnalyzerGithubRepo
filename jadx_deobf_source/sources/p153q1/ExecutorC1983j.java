package p153q1;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Logger;
import p009C0.RunnableC0104j;
import p024G0.AbstractC0223o;
import p043L0.RunnableC0479b;

/* JADX INFO: renamed from: q1.j */
/* JADX INFO: loaded from: classes.dex */
public final class ExecutorC1983j implements Executor {

    /* JADX INFO: renamed from: k */
    public static final Logger f5517k = Logger.getLogger(ExecutorC1983j.class.getName());

    /* JADX INFO: renamed from: f */
    public final Executor f5518f;

    /* JADX INFO: renamed from: g */
    public final ArrayDeque f5519g = new ArrayDeque();

    /* JADX INFO: renamed from: h */
    public int f5520h = 1;

    /* JADX INFO: renamed from: i */
    public long f5521i = 0;

    /* JADX INFO: renamed from: j */
    public final RunnableC0104j f5522j = new RunnableC0104j(this);

    public ExecutorC1983j(Executor executor) {
        AbstractC0223o.m636f(executor);
        this.f5518f = executor;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        AbstractC0223o.m636f(runnable);
        synchronized (this.f5519g) {
            int i3 = this.f5520h;
            if (i3 != 4 && i3 != 3) {
                long j3 = this.f5521i;
                RunnableC0479b runnableC0479b = new RunnableC0479b(runnable, 1);
                this.f5519g.add(runnableC0479b);
                this.f5520h = 2;
                try {
                    this.f5518f.execute(this.f5522j);
                    if (this.f5520h != 2) {
                        return;
                    }
                    synchronized (this.f5519g) {
                        try {
                            if (this.f5521i == j3 && this.f5520h == 2) {
                                this.f5520h = 3;
                            }
                        } finally {
                        }
                    }
                    return;
                } catch (Error | RuntimeException e) {
                    synchronized (this.f5519g) {
                        try {
                            int i4 = this.f5520h;
                            boolean z3 = true;
                            if ((i4 != 1 && i4 != 2) || !this.f5519g.removeLastOccurrence(runnableC0479b)) {
                                z3 = false;
                            }
                            if (!(e instanceof RejectedExecutionException) || z3) {
                                throw e;
                            }
                        } finally {
                        }
                    }
                    return;
                }
            }
            this.f5519g.add(runnable);
        }
    }

    public final String toString() {
        return "SequentialExecutor@" + System.identityHashCode(this) + "{" + this.f5518f + "}";
    }
}
