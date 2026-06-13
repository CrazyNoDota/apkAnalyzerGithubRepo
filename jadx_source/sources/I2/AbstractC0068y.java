package I2;

/* JADX INFO: renamed from: I2.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0068y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f736a = 0;

    static {
        String property;
        int i3 = N2.x.f1277a;
        try {
            property = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            property = null;
        }
        if (!(property != null ? Boolean.parseBoolean(property) : false)) {
            RunnableC0067x runnableC0067x = RunnableC0067x.f734o;
            return;
        }
        P2.d dVar = C.f656a;
        J2.c cVar = N2.o.f1266a;
        J2.c cVar2 = cVar.f952k;
        if (cVar instanceof InterfaceC0069z) {
            return;
        }
        RunnableC0067x runnableC0067x2 = RunnableC0067x.f734o;
    }
}
