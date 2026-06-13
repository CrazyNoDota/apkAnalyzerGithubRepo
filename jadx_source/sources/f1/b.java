package f1;

import com.google.crypto.tink.shaded.protobuf.AbstractC0272a;
import com.google.crypto.tink.shaded.protobuf.AbstractC0280i;
import com.google.crypto.tink.shaded.protobuf.C0279h;
import com.google.crypto.tink.shaded.protobuf.C0286o;
import e1.C0314c;
import j1.C0427a;
import j1.C0428b;
import j1.C0429c;
import j1.C0430d;
import j1.C0431e;
import j1.C0432f;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class b extends P.b {
    @Override // P.b
    public final AbstractC0272a b(AbstractC0272a abstractC0272a) {
        C0430d c0430d = (C0430d) abstractC0272a;
        C0427a c0427aE = C0428b.E();
        c0427aE.e();
        C0428b.y((C0428b) c0427aE.f3251g);
        byte[] bArrA = k1.o.a(c0430d.A());
        C0279h c0279hI = AbstractC0280i.i(bArrA, 0, bArrA.length);
        c0427aE.e();
        C0428b.z((C0428b) c0427aE.f3251g, c0279hI);
        C0432f c0432fB = c0430d.B();
        c0427aE.e();
        C0428b.A((C0428b) c0427aE.f3251g, c0432fB);
        return (C0428b) c0427aE.b();
    }

    @Override // P.b
    public final Map j() {
        HashMap map = new HashMap();
        C0429c c0429cC = C0430d.C();
        c0429cC.e();
        C0430d.y((C0430d) c0429cC.f3251g);
        C0431e c0431eB = C0432f.B();
        c0431eB.e();
        C0432f.y((C0432f) c0431eB.f3251g);
        C0432f c0432f = (C0432f) c0431eB.b();
        c0429cC.e();
        C0430d.z((C0430d) c0429cC.f3251g, c0432f);
        map.put("AES_CMAC", new C0314c((C0430d) c0429cC.b(), 1));
        C0429c c0429cC2 = C0430d.C();
        c0429cC2.e();
        C0430d.y((C0430d) c0429cC2.f3251g);
        C0431e c0431eB2 = C0432f.B();
        c0431eB2.e();
        C0432f.y((C0432f) c0431eB2.f3251g);
        C0432f c0432f2 = (C0432f) c0431eB2.b();
        c0429cC2.e();
        C0430d.z((C0430d) c0429cC2.f3251g, c0432f2);
        map.put("AES256_CMAC", new C0314c((C0430d) c0429cC2.b(), 1));
        C0429c c0429cC3 = C0430d.C();
        c0429cC3.e();
        C0430d.y((C0430d) c0429cC3.f3251g);
        C0431e c0431eB3 = C0432f.B();
        c0431eB3.e();
        C0432f.y((C0432f) c0431eB3.f3251g);
        C0432f c0432f3 = (C0432f) c0431eB3.b();
        c0429cC3.e();
        C0430d.z((C0430d) c0429cC3.f3251g, c0432f3);
        map.put("AES256_CMAC_RAW", new C0314c((C0430d) c0429cC3.b(), 3));
        return Collections.unmodifiableMap(map);
    }

    @Override // P.b
    public final AbstractC0272a k(AbstractC0280i abstractC0280i) {
        return C0430d.D(abstractC0280i, C0286o.a());
    }

    @Override // P.b
    public final void l(AbstractC0272a abstractC0272a) throws GeneralSecurityException {
        C0430d c0430d = (C0430d) abstractC0272a;
        c.t(c0430d.B());
        if (c0430d.A() != 32) {
            throw new GeneralSecurityException("AesCmacKey size wrong, must be 32 bytes");
        }
    }
}
