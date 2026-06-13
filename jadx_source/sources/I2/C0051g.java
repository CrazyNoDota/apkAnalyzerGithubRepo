package I2;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: renamed from: I2.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0051g extends C0058n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f702c = AtomicIntegerFieldUpdater.newUpdater(C0051g.class, "_resumed");
    private volatile int _resumed;

    public C0051g(C0050f c0050f, Throwable th, boolean z3) {
        if (th == null) {
            th = new CancellationException("Continuation " + c0050f + " was cancelled normally");
        }
        super(th, z3);
        this._resumed = 0;
    }
}
