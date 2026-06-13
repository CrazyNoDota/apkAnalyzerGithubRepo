package p;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: p.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0626a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0626a f5088c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0626a f5089d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f5090a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CancellationException f5091b;

    static {
        if (g.f5102i) {
            f5089d = null;
            f5088c = null;
        } else {
            f5089d = new C0626a(false, null);
            f5088c = new C0626a(true, null);
        }
    }

    public C0626a(boolean z3, CancellationException cancellationException) {
        this.f5090a = z3;
        this.f5091b = cancellationException;
    }
}
