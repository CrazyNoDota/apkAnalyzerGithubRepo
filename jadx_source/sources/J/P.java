package J;

/* JADX INFO: loaded from: classes.dex */
public final class P extends Z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Throwable f812b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P(Throwable th) {
        super(Integer.MAX_VALUE);
        A2.i.e(th, "finalException");
        this.f812b = th;
    }
}
