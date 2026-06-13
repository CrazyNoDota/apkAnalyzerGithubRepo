package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0152p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0151o f2508a = new C0151o();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0151o f2509b;

    static {
        S s3 = S.f2426c;
        C0151o c0151o = null;
        try {
            c0151o = (C0151o) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        f2509b = c0151o;
    }
}
