package p023G;

/* JADX INFO: renamed from: G.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0193a {

    /* JADX INFO: renamed from: a */
    public int f337a;

    /* JADX INFO: renamed from: b */
    public int f338b;

    /* JADX INFO: renamed from: c */
    public float f339c;

    /* JADX INFO: renamed from: d */
    public float f340d;

    /* JADX INFO: renamed from: e */
    public long f341e;

    /* JADX INFO: renamed from: f */
    public long f342f;

    /* JADX INFO: renamed from: g */
    public long f343g;

    /* JADX INFO: renamed from: h */
    public float f344h;

    /* JADX INFO: renamed from: i */
    public int f345i;

    /* JADX INFO: renamed from: a */
    public final float m578a(long j3) {
        if (j3 < this.f341e) {
            return 0.0f;
        }
        long j4 = this.f343g;
        if (j4 < 0 || j3 < j4) {
            return ViewOnTouchListenerC0198f.m587b((j3 - r0) / this.f337a, 0.0f, 1.0f) * 0.5f;
        }
        float f2 = this.f344h;
        return (ViewOnTouchListenerC0198f.m587b((j3 - j4) / this.f345i, 0.0f, 1.0f) * f2) + (1.0f - f2);
    }
}
