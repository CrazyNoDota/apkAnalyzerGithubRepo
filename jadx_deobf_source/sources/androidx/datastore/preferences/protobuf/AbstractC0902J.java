package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.J */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0902J {

    /* JADX INFO: renamed from: a */
    public static final C0901I f2522a;

    /* JADX INFO: renamed from: b */
    public static final C0901I f2523b;

    static {
        C0910S c0910s = C0910S.f2545c;
        C0901I c0901i = null;
        try {
            c0901i = (C0901I) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        f2522a = c0901i;
        f2523b = new C0901I();
    }
}
