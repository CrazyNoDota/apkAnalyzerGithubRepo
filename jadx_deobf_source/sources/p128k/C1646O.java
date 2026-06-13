package p128k;

/* JADX INFO: renamed from: k.O */
/* JADX INFO: loaded from: classes.dex */
public final class C1646O {

    /* JADX INFO: renamed from: a */
    public int f4523a;

    /* JADX INFO: renamed from: b */
    public int f4524b;

    /* JADX INFO: renamed from: c */
    public int f4525c;

    /* JADX INFO: renamed from: d */
    public int f4526d;

    /* JADX INFO: renamed from: e */
    public int f4527e;

    /* JADX INFO: renamed from: f */
    public int f4528f;

    /* JADX INFO: renamed from: g */
    public boolean f4529g;

    /* JADX INFO: renamed from: h */
    public boolean f4530h;

    /* JADX INFO: renamed from: a */
    public final void m3550a(int i3, int i4) {
        this.f4525c = i3;
        this.f4526d = i4;
        this.f4530h = true;
        if (this.f4529g) {
            if (i4 != Integer.MIN_VALUE) {
                this.f4523a = i4;
            }
            if (i3 != Integer.MIN_VALUE) {
                this.f4524b = i3;
                return;
            }
            return;
        }
        if (i3 != Integer.MIN_VALUE) {
            this.f4523a = i3;
        }
        if (i4 != Integer.MIN_VALUE) {
            this.f4524b = i4;
        }
    }
}
