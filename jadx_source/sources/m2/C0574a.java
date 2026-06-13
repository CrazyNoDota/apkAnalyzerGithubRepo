package m2;

/* JADX INFO: renamed from: m2.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0574a extends Throwable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f4950f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f4951g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f4952h;

    public C0574a(String str, String str2, String str3) {
        this.f4950f = str;
        this.f4951g = str2;
        this.f4952h = str3;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.f4951g;
    }
}
