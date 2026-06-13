package p034I2;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: renamed from: I2.g */
/* JADX INFO: loaded from: classes.dex */
public final class C0351g extends C0365n {

    /* JADX INFO: renamed from: c */
    public static final AtomicIntegerFieldUpdater f743c = AtomicIntegerFieldUpdater.newUpdater(C0351g.class, "_resumed");
    private volatile int _resumed;

    public C0351g(C0349f c0349f, Throwable th, boolean z3) {
        if (th == null) {
            th = new CancellationException("Continuation " + c0349f + " was cancelled normally");
        }
        super(th, z3);
        this._resumed = 0;
    }
}
