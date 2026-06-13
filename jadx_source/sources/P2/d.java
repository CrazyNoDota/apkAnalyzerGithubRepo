package P2;

/* JADX INFO: loaded from: classes.dex */
public final class d extends g {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final d f1369i;

    static {
        int i3 = k.f1378c;
        int i4 = k.f1379d;
        long j3 = k.e;
        String str = k.f1376a;
        d dVar = new d();
        dVar.f1371h = new b(i3, i4, j3, str);
        f1369i = dVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // I2.AbstractC0062s
    public final String toString() {
        return "Dispatchers.Default";
    }
}
