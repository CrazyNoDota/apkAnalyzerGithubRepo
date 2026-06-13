package k;

/* JADX INFO: loaded from: classes.dex */
public final class O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4324b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4325c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4326d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4327f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f4328g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f4329h;

    public final void a(int i3, int i4) {
        this.f4325c = i3;
        this.f4326d = i4;
        this.f4329h = true;
        if (this.f4328g) {
            if (i4 != Integer.MIN_VALUE) {
                this.f4323a = i4;
            }
            if (i3 != Integer.MIN_VALUE) {
                this.f4324b = i3;
                return;
            }
            return;
        }
        if (i3 != Integer.MIN_VALUE) {
            this.f4323a = i3;
        }
        if (i4 != Integer.MIN_VALUE) {
            this.f4324b = i4;
        }
    }
}
