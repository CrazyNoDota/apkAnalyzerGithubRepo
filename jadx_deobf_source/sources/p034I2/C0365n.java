package p034I2;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: renamed from: I2.n */
/* JADX INFO: loaded from: classes.dex */
public class C0365n {

    /* JADX INFO: renamed from: b */
    public static final AtomicIntegerFieldUpdater f755b = AtomicIntegerFieldUpdater.newUpdater(C0365n.class, "_handled");
    private volatile int _handled;

    /* JADX INFO: renamed from: a */
    public final Throwable f756a;

    public C0365n(Throwable th, boolean z3) {
        this.f756a = th;
        this._handled = z3 ? 1 : 0;
    }

    public final String toString() {
        return getClass().getSimpleName() + '[' + this.f756a + ']';
    }
}
