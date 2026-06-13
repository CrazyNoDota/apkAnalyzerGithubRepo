package p067R2;

import p003A2.AbstractC0011i;
import p024G0.C0214f;
import p070S2.C0715c;

/* JADX INFO: renamed from: R2.f */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0685f {

    /* JADX INFO: renamed from: a */
    public static final C0688i f1653a;

    static {
        C0688i c0688i;
        try {
            Class.forName("java.nio.file.Files");
            c0688i = new C0689j();
        } catch (ClassNotFoundException unused) {
            c0688i = new C0688i();
        }
        f1653a = c0688i;
        String str = C0691l.f1661g;
        String property = System.getProperty("java.io.tmpdir");
        AbstractC0011i.m25d(property, "getProperty(\"java.io.tmpdir\")");
        C0214f.m613k(property, false);
        ClassLoader classLoader = C0715c.class.getClassLoader();
        AbstractC0011i.m25d(classLoader, "ResourceFileSystem::class.java.classLoader");
        new C0715c(classLoader);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m1291a(C0691l c0691l) {
        AbstractC0011i.m26e(c0691l, "path");
        return mo1292b(c0691l) != null;
    }

    /* JADX INFO: renamed from: b */
    public abstract C0684e mo1292b(C0691l c0691l);
}
