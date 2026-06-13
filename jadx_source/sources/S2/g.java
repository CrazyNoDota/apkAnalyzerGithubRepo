package S2;

import A2.j;
import A2.q;
import java.io.IOException;
import p2.C0638h;
import z2.p;

/* JADX INFO: loaded from: classes.dex */
public final class g extends j implements p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ R2.p f1680g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ q f1681h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ q f1682i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ q f1683j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(R2.p pVar, q qVar, q qVar2, q qVar3) {
        super(2);
        this.f1680g = pVar;
        this.f1681h = qVar;
        this.f1682i = qVar2;
        this.f1683j = qVar3;
    }

    @Override // z2.p
    public final Object i(Object obj, Object obj2) throws IOException {
        int iIntValue = ((Number) obj).intValue();
        long jLongValue = ((Number) obj2).longValue();
        if (iIntValue == 21589) {
            if (jLongValue < 1) {
                throw new IOException("bad zip: extended timestamp extra too short");
            }
            R2.p pVar = this.f1680g;
            pVar.e(1L);
            byte bD = pVar.f1601g.d();
            boolean z3 = (bD & 1) == 1;
            boolean z4 = (bD & 2) == 2;
            boolean z5 = (bD & 4) == 4;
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
                this.f1681h.f22f = Long.valueOf(((long) pVar.a()) * 1000);
            }
            if (z4) {
                this.f1682i.f22f = Long.valueOf(((long) pVar.a()) * 1000);
            }
            if (z5) {
                this.f1683j.f22f = Long.valueOf(((long) pVar.a()) * 1000);
            }
        }
        return C0638h.f5170a;
    }
}
