package p147p;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: p.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1914a {

    /* JADX INFO: renamed from: c */
    public static final C1914a f5323c;

    /* JADX INFO: renamed from: d */
    public static final C1914a f5324d;

    /* JADX INFO: renamed from: a */
    public final boolean f5325a;

    /* JADX INFO: renamed from: b */
    public final CancellationException f5326b;

    static {
        if (AbstractFutureC1920g.f5338i) {
            f5324d = null;
            f5323c = null;
        } else {
            f5324d = new C1914a(false, null);
            f5323c = new C1914a(true, null);
        }
    }

    public C1914a(boolean z3, CancellationException cancellationException) {
        this.f5325a = z3;
        this.f5326b = cancellationException;
    }
}
