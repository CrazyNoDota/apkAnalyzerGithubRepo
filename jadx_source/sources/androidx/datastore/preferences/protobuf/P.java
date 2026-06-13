package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
public abstract class P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final O f2424a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final O f2425b;

    static {
        S s3 = S.f2426c;
        O o3 = null;
        try {
            o3 = (O) Class.forName("androidx.datastore.preferences.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        f2424a = o3;
        f2425b = new O();
    }
}
