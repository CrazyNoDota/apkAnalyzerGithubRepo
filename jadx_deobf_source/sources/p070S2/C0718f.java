package p070S2;

import java.io.IOException;
import p003A2.AbstractC0012j;
import p003A2.C0016n;
import p003A2.C0018p;
import p067R2.C0695p;
import p150p2.C1949h;
import p184z2.InterfaceC2203p;

/* JADX INFO: renamed from: S2.f */
/* JADX INFO: loaded from: classes.dex */
public final class C0718f extends AbstractC0012j implements InterfaceC2203p {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C0016n f1750g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ long f1751h;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ C0018p f1752i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C0695p f1753j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C0018p f1754k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C0018p f1755l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0718f(C0016n c0016n, long j3, C0018p c0018p, C0695p c0695p, C0018p c0018p2, C0018p c0018p3) {
        super(2);
        this.f1750g = c0016n;
        this.f1751h = j3;
        this.f1752i = c0018p;
        this.f1753j = c0695p;
        this.f1754k = c0018p2;
        this.f1755l = c0018p3;
    }

    @Override // p184z2.InterfaceC2203p
    /* JADX INFO: renamed from: i */
    public final Object mo664i(Object obj, Object obj2) throws IOException {
        int iIntValue = ((Number) obj).intValue();
        long jLongValue = ((Number) obj2).longValue();
        if (iIntValue == 1) {
            C0016n c0016n = this.f1750g;
            if (c0016n.f19f) {
                throw new IOException("bad zip: zip64 extra repeated");
            }
            c0016n.f19f = true;
            if (jLongValue < this.f1751h) {
                throw new IOException("bad zip: zip64 extra too short");
            }
            C0018p c0018p = this.f1752i;
            long jM1311b = c0018p.f21f;
            C0695p c0695p = this.f1753j;
            if (jM1311b == 4294967295L) {
                jM1311b = c0695p.m1311b();
            }
            c0018p.f21f = jM1311b;
            C0018p c0018p2 = this.f1754k;
            c0018p2.f21f = c0018p2.f21f == 4294967295L ? c0695p.m1311b() : 0L;
            C0018p c0018p3 = this.f1755l;
            c0018p3.f21f = c0018p3.f21f == 4294967295L ? c0695p.m1311b() : 0L;
        }
        return C1949h.f5410a;
    }
}
