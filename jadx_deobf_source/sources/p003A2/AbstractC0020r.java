package p003A2;

/* JADX INFO: renamed from: A2.r */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0020r {

    /* JADX INFO: renamed from: a */
    public static final C0021s f23a;

    static {
        C0021s c0021s = null;
        try {
            c0021s = (C0021s) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (c0021s == null) {
            c0021s = new C0021s();
        }
        f23a = c0021s;
    }

    /* JADX INFO: renamed from: a */
    public static C0007e m34a(Class cls) {
        f23a.getClass();
        return new C0007e(cls);
    }
}
