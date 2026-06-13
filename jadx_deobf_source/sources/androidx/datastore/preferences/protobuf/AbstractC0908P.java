package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.P */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0908P {

    /* JADX INFO: renamed from: a */
    public static final C0907O f2543a;

    /* JADX INFO: renamed from: b */
    public static final C0907O f2544b;

    static {
        C0910S c0910s = C0910S.f2545c;
        C0907O c0907o = null;
        try {
            c0907o = (C0907O) Class.forName("androidx.datastore.preferences.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        f2543a = c0907o;
        f2544b = new C0907O();
    }
}
