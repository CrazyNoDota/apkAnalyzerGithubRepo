package p059P2;

/* JADX INFO: renamed from: P2.d */
/* JADX INFO: loaded from: classes.dex */
public final class C0609d extends AbstractC0612g {

    /* JADX INFO: renamed from: i */
    public static final C0609d f1423i;

    static {
        int i3 = AbstractC0616k.f1432c;
        int i4 = AbstractC0616k.f1433d;
        long j3 = AbstractC0616k.f1434e;
        String str = AbstractC0616k.f1430a;
        C0609d c0609d = new C0609d();
        c0609d.f1425h = new ExecutorC0607b(i3, i4, j3, str);
        f1423i = c0609d;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // p034I2.AbstractC0370s
    public final String toString() {
        return "Dispatchers.Default";
    }
}
