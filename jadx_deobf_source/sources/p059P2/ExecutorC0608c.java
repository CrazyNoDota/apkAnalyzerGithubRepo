package p059P2;

import java.util.concurrent.Executor;
import p003A2.AbstractC0010h;
import p034I2.AbstractC0323J;
import p034I2.AbstractC0370s;
import p052N2.AbstractC0553a;
import p052N2.AbstractC0576x;
import p052N2.C0561i;
import p157r2.C2048j;
import p157r2.InterfaceC2047i;

/* JADX INFO: renamed from: P2.c */
/* JADX INFO: loaded from: classes.dex */
public final class ExecutorC0608c extends AbstractC0323J implements Executor {

    /* JADX INFO: renamed from: h */
    public static final ExecutorC0608c f1421h = new ExecutorC0608c();

    /* JADX INFO: renamed from: i */
    public static final AbstractC0370s f1422i;

    static {
        C0617l c0617l = C0617l.f1438h;
        int i3 = AbstractC0576x.f1329a;
        if (64 >= i3) {
            i3 = 64;
        }
        int iM1090k = AbstractC0553a.m1090k("kotlinx.coroutines.io.parallelism", i3, 0, 0, 12);
        c0617l.getClass();
        if (iM1090k < 1) {
            throw new IllegalArgumentException(AbstractC0010h.m15j("Expected positive parallelism level, but got ", iM1090k).toString());
        }
        AbstractC0370s c0561i = c0617l;
        if (iM1090k < AbstractC0616k.f1433d) {
            if (iM1090k < 1) {
                throw new IllegalArgumentException(AbstractC0010h.m15j("Expected positive parallelism level, but got ", iM1090k).toString());
            }
            c0561i = new C0561i(c0617l, iM1090k);
        }
        f1422i = c0561i;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        mo781g(C2048j.f5625f, runnable);
    }

    @Override // p034I2.AbstractC0370s
    /* JADX INFO: renamed from: g */
    public final void mo781g(InterfaceC2047i interfaceC2047i, Runnable runnable) {
        f1422i.mo781g(interfaceC2047i, runnable);
    }

    @Override // p034I2.AbstractC0370s
    public final String toString() {
        return "Dispatchers.IO";
    }
}
