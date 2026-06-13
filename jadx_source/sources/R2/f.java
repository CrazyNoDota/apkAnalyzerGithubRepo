package R2;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f1585a;

    static {
        i iVar;
        try {
            Class.forName("java.nio.file.Files");
            iVar = new j();
        } catch (ClassNotFoundException unused) {
            iVar = new i();
        }
        f1585a = iVar;
        String str = l.f1593g;
        String property = System.getProperty("java.io.tmpdir");
        A2.i.d(property, "getProperty(\"java.io.tmpdir\")");
        G0.f.k(property, false);
        ClassLoader classLoader = S2.c.class.getClassLoader();
        A2.i.d(classLoader, "ResourceFileSystem::class.java.classLoader");
        new S2.c(classLoader);
    }

    public final boolean a(l lVar) {
        A2.i.e(lVar, "path");
        return b(lVar) != null;
    }

    public abstract e b(l lVar);
}
