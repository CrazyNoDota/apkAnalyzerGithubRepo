package p034I2;

/* JADX INFO: renamed from: I2.i0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0356i0 {

    /* JADX INFO: renamed from: a */
    public static final ThreadLocal f745a = new ThreadLocal();

    /* JADX INFO: renamed from: a */
    public static AbstractC0322I m863a() {
        ThreadLocal threadLocal = f745a;
        AbstractC0322I abstractC0322I = (AbstractC0322I) threadLocal.get();
        if (abstractC0322I != null) {
            return abstractC0322I;
        }
        C0345d c0345d = new C0345d(Thread.currentThread());
        threadLocal.set(c0345d);
        return c0345d;
    }
}
