package p034I2;

import p154q2.C1986b;

/* JADX INFO: renamed from: I2.I */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0322I extends AbstractC0370s {

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ int f703k = 0;

    /* JADX INFO: renamed from: h */
    public long f704h;

    /* JADX INFO: renamed from: i */
    public boolean f705i;

    /* JADX INFO: renamed from: j */
    public C1986b f706j;

    /* JADX INFO: renamed from: i */
    public final void m785i(boolean z3) {
        long j3 = this.f704h - (z3 ? 4294967296L : 1L);
        this.f704h = j3;
        if (j3 <= 0 && this.f705i) {
            shutdown();
        }
    }

    /* JADX INFO: renamed from: j */
    public abstract Thread mo786j();

    /* JADX INFO: renamed from: k */
    public final void m787k(boolean z3) {
        this.f704h = (z3 ? 4294967296L : 1L) + this.f704h;
        if (z3) {
            return;
        }
        this.f705i = true;
    }

    /* JADX INFO: renamed from: l */
    public abstract long mo782l();

    /* JADX INFO: renamed from: m */
    public final boolean m788m() {
        C1986b c1986b = this.f706j;
        if (c1986b == null) {
            return false;
        }
        AbstractC0315B abstractC0315B = (AbstractC0315B) (c1986b.isEmpty() ? null : c1986b.removeFirst());
        if (abstractC0315B == null) {
            return false;
        }
        abstractC0315B.run();
        return true;
    }

    public abstract void shutdown();
}
