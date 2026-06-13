package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.p */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0948p {

    /* JADX INFO: renamed from: a */
    public static final C0946o f2633a = new C0946o();

    /* JADX INFO: renamed from: b */
    public static final C0946o f2634b;

    static {
        C0910S c0910s = C0910S.f2545c;
        C0946o c0946o = null;
        try {
            c0946o = (C0946o) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        f2634b = c0946o;
    }
}
