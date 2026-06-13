package p070S2;

import java.io.IOException;
import p003A2.AbstractC0012j;
import p003A2.C0019q;
import p067R2.C0695p;
import p150p2.C1949h;
import p184z2.InterfaceC2203p;

/* JADX INFO: renamed from: S2.g */
/* JADX INFO: loaded from: classes.dex */
public final class C0719g extends AbstractC0012j implements InterfaceC2203p {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C0695p f1756g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C0019q f1757h;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ C0019q f1758i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C0019q f1759j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0719g(C0695p c0695p, C0019q c0019q, C0019q c0019q2, C0019q c0019q3) {
        super(2);
        this.f1756g = c0695p;
        this.f1757h = c0019q;
        this.f1758i = c0019q2;
        this.f1759j = c0019q3;
    }

    @Override // p184z2.InterfaceC2203p
    /* JADX INFO: renamed from: i */
    public final Object mo664i(Object obj, Object obj2) throws IOException {
        int iIntValue = ((Number) obj).intValue();
        long jLongValue = ((Number) obj2).longValue();
        if (iIntValue == 21589) {
            if (jLongValue < 1) {
                throw new IOException("bad zip: extended timestamp extra too short");
            }
            C0695p c0695p = this.f1756g;
            c0695p.m1314e(1L);
            byte bM1262d = c0695p.f1669g.m1262d();
            boolean z3 = (bM1262d & 1) == 1;
            boolean z4 = (bM1262d & 2) == 2;
            boolean z5 = (bM1262d & 4) == 4;
            long j3 = z3 ? 5L : 1L;
            if (z4) {
                j3 += 4;
            }
            if (z5) {
                j3 += 4;
            }
            if (jLongValue < j3) {
                throw new IOException("bad zip: extended timestamp extra too short");
            }
            if (z3) {
                this.f1757h.f22f = Long.valueOf(((long) c0695p.m1310a()) * 1000);
            }
            if (z4) {
                this.f1758i.f22f = Long.valueOf(((long) c0695p.m1310a()) * 1000);
            }
            if (z5) {
                this.f1759j.f22f = Long.valueOf(((long) c0695p.m1310a()) * 1000);
            }
        }
        return C1949h.f5410a;
    }
}
