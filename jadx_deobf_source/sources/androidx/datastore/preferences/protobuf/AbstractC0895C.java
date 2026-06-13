package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.C */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0895C {

    /* JADX INFO: renamed from: a */
    public static final C0894B f2511a;

    /* JADX INFO: renamed from: b */
    public static final C0894B f2512b;

    static {
        C0910S c0910s = C0910S.f2545c;
        C0894B c0894b = null;
        try {
            c0894b = (C0894B) Class.forName("androidx.datastore.preferences.protobuf.ListFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        f2511a = c0894b;
        f2512b = new C0894B();
    }
}
