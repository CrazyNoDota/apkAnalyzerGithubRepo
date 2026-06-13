package I2;

/* JADX INFO: loaded from: classes.dex */
public abstract class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f704a = new ThreadLocal();

    public static I a() {
        ThreadLocal threadLocal = f704a;
        I i3 = (I) threadLocal.get();
        if (i3 != null) {
            return i3;
        }
        C0048d c0048d = new C0048d(Thread.currentThread());
        threadLocal.set(c0048d);
        return c0048d;
    }
}
