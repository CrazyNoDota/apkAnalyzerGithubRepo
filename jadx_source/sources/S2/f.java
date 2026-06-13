package S2;

import A2.j;
import A2.n;
import java.io.IOException;
import p2.C0638h;
import z2.p;

/* JADX INFO: loaded from: classes.dex */
public final class f extends j implements p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ n f1674g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f1675h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ A2.p f1676i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ R2.p f1677j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ A2.p f1678k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ A2.p f1679l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(n nVar, long j3, A2.p pVar, R2.p pVar2, A2.p pVar3, A2.p pVar4) {
        super(2);
        this.f1674g = nVar;
        this.f1675h = j3;
        this.f1676i = pVar;
        this.f1677j = pVar2;
        this.f1678k = pVar3;
        this.f1679l = pVar4;
    }

    @Override // z2.p
    public final Object i(Object obj, Object obj2) throws IOException {
        int iIntValue = ((Number) obj).intValue();
        long jLongValue = ((Number) obj2).longValue();
        if (iIntValue == 1) {
            n nVar = this.f1674g;
            if (nVar.f19f) {
                throw new IOException("bad zip: zip64 extra repeated");
            }
            nVar.f19f = true;
            if (jLongValue < this.f1675h) {
                throw new IOException("bad zip: zip64 extra too short");
            }
            A2.p pVar = this.f1676i;
            long jB = pVar.f21f;
            R2.p pVar2 = this.f1677j;
            if (jB == 4294967295L) {
                jB = pVar2.b();
            }
            pVar.f21f = jB;
            A2.p pVar3 = this.f1678k;
            pVar3.f21f = pVar3.f21f == 4294967295L ? pVar2.b() : 0L;
            A2.p pVar4 = this.f1679l;
            pVar4.f21f = pVar4.f21f == 4294967295L ? pVar2.b() : 0L;
        }
        return C0638h.f5170a;
    }
}
