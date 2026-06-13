package q1;

import G0.o;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class j implements Executor {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Logger f5270k = Logger.getLogger(j.class.getName());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Executor f5271f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayDeque f5272g = new ArrayDeque();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5273h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f5274i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C0.j f5275j = new C0.j(this);

    public j(Executor executor) {
        o.f(executor);
        this.f5271f = executor;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        o.f(runnable);
        synchronized (this.f5272g) {
            int i3 = this.f5273h;
            if (i3 != 4 && i3 != 3) {
                long j3 = this.f5274i;
                L0.b bVar = new L0.b(runnable, 1);
                this.f5272g.add(bVar);
                this.f5273h = 2;
                try {
                    this.f5271f.execute(this.f5275j);
                    if (this.f5273h != 2) {
                        return;
                    }
                    synchronized (this.f5272g) {
                        try {
                            if (this.f5274i == j3 && this.f5273h == 2) {
                                this.f5273h = 3;
                            }
                        } finally {
                        }
                    }
                    return;
                } catch (Error | RuntimeException e) {
                    synchronized (this.f5272g) {
                        try {
                            int i4 = this.f5273h;
                            boolean z3 = true;
                            if ((i4 != 1 && i4 != 2) || !this.f5272g.removeLastOccurrence(bVar)) {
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
            this.f5272g.add(runnable);
        }
    }

    public final String toString() {
        return "SequentialExecutor@" + System.identityHashCode(this) + "{" + this.f5271f + "}";
    }
}
