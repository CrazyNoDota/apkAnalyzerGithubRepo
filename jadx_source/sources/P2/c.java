package P2;

import I2.AbstractC0062s;
import I2.J;
import N2.AbstractC0095a;
import N2.x;
import java.util.concurrent.Executor;
import r2.C0676j;
import r2.InterfaceC0675i;

/* JADX INFO: loaded from: classes.dex */
public final class c extends J implements Executor {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final c f1367h = new c();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final AbstractC0062s f1368i;

    static {
        l lVar = l.f1383h;
        int i3 = x.f1277a;
        if (64 >= i3) {
            i3 = 64;
        }
        int iK = AbstractC0095a.k("kotlinx.coroutines.io.parallelism", i3, 0, 0, 12);
        lVar.getClass();
        if (iK < 1) {
            throw new IllegalArgumentException(A2.h.j("Expected positive parallelism level, but got ", iK).toString());
        }
        AbstractC0062s iVar = lVar;
        if (iK < k.f1379d) {
            if (iK < 1) {
                throw new IllegalArgumentException(A2.h.j("Expected positive parallelism level, but got ", iK).toString());
            }
            iVar = new N2.i(lVar, iK);
        }
        f1368i = iVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        g(C0676j.f5373f, runnable);
    }

    @Override // I2.AbstractC0062s
    public final void g(InterfaceC0675i interfaceC0675i, Runnable runnable) {
        f1368i.g(interfaceC0675i, runnable);
    }

    @Override // I2.AbstractC0062s
    public final String toString() {
        return "Dispatchers.IO";
    }
}
