package G;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f315a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f316b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f317c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f318d;
    public long e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f319f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f320g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f321h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f322i;

    public final float a(long j3) {
        if (j3 < this.e) {
            return 0.0f;
        }
        long j4 = this.f320g;
        if (j4 < 0 || j3 < j4) {
            return f.b((j3 - r0) / this.f315a, 0.0f, 1.0f) * 0.5f;
        }
        float f2 = this.f321h;
        return (f.b((j3 - j4) / this.f322i, 0.0f, 1.0f) * f2) + (1.0f - f2);
    }
}
