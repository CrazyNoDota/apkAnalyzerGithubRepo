package I2;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: renamed from: I2.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0058n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f713b = AtomicIntegerFieldUpdater.newUpdater(C0058n.class, "_handled");
    private volatile int _handled;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Throwable f714a;

    public C0058n(Throwable th, boolean z3) {
        this.f714a = th;
        this._handled = z3 ? 1 : 0;
    }

    public final String toString() {
        return getClass().getSimpleName() + '[' + this.f714a + ']';
    }
}
