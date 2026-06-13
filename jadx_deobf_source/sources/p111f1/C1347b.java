package p111f1;

import com.google.crypto.tink.shaded.protobuf.AbstractC1259a;
import com.google.crypto.tink.shaded.protobuf.AbstractC1275i;
import com.google.crypto.tink.shaded.protobuf.C1273h;
import com.google.crypto.tink.shaded.protobuf.C1287o;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p056P.AbstractC0602b;
import p108e1.C1327c;
import p126j1.C1580a;
import p126j1.C1582b;
import p126j1.C1584c;
import p126j1.C1586d;
import p126j1.C1588e;
import p126j1.C1590f;
import p130k1.AbstractC1720o;

/* JADX INFO: renamed from: f1.b */
/* JADX INFO: loaded from: classes.dex */
public final class C1347b extends AbstractC0602b {
    @Override // p056P.AbstractC0602b
    /* JADX INFO: renamed from: b */
    public final AbstractC1259a mo1147b(AbstractC1259a abstractC1259a) {
        C1586d c1586d = (C1586d) abstractC1259a;
        C1580a c1580aM3391E = C1582b.m3391E();
        c1580aM3391E.m2919e();
        C1582b.m3393y((C1582b) c1580aM3391E.f3398g);
        byte[] bArrM3626a = AbstractC1720o.m3626a(c1586d.m3410A());
        C1273h c1273hM2809i = AbstractC1275i.m2809i(bArrM3626a, 0, bArrM3626a.length);
        c1580aM3391E.m2919e();
        C1582b.m3394z((C1582b) c1580aM3391E.f3398g, c1273hM2809i);
        C1590f c1590fM3411B = c1586d.m3411B();
        c1580aM3391E.m2919e();
        C1582b.m3390A((C1582b) c1580aM3391E.f3398g, c1590fM3411B);
        return (C1582b) c1580aM3391E.m2916b();
    }

    @Override // p056P.AbstractC0602b
    /* JADX INFO: renamed from: j */
    public final Map mo1154j() {
        HashMap map = new HashMap();
        C1584c c1584cM3406C = C1586d.m3406C();
        c1584cM3406C.m2919e();
        C1586d.m3408y((C1586d) c1584cM3406C.f3398g);
        C1588e c1588eM3412B = C1590f.m3412B();
        c1588eM3412B.m2919e();
        C1590f.m3413y((C1590f) c1588eM3412B.f3398g);
        C1590f c1590f = (C1590f) c1588eM3412B.m2916b();
        c1584cM3406C.m2919e();
        C1586d.m3409z((C1586d) c1584cM3406C.f3398g, c1590f);
        map.put("AES_CMAC", new C1327c((C1586d) c1584cM3406C.m2916b(), 1));
        C1584c c1584cM3406C2 = C1586d.m3406C();
        c1584cM3406C2.m2919e();
        C1586d.m3408y((C1586d) c1584cM3406C2.f3398g);
        C1588e c1588eM3412B2 = C1590f.m3412B();
        c1588eM3412B2.m2919e();
        C1590f.m3413y((C1590f) c1588eM3412B2.f3398g);
        C1590f c1590f2 = (C1590f) c1588eM3412B2.m2916b();
        c1584cM3406C2.m2919e();
        C1586d.m3409z((C1586d) c1584cM3406C2.f3398g, c1590f2);
        map.put("AES256_CMAC", new C1327c((C1586d) c1584cM3406C2.m2916b(), 1));
        C1584c c1584cM3406C3 = C1586d.m3406C();
        c1584cM3406C3.m2919e();
        C1586d.m3408y((C1586d) c1584cM3406C3.f3398g);
        C1588e c1588eM3412B3 = C1590f.m3412B();
        c1588eM3412B3.m2919e();
        C1590f.m3413y((C1590f) c1588eM3412B3.f3398g);
        C1590f c1590f3 = (C1590f) c1588eM3412B3.m2916b();
        c1584cM3406C3.m2919e();
        C1586d.m3409z((C1586d) c1584cM3406C3.f3398g, c1590f3);
        map.put("AES256_CMAC_RAW", new C1327c((C1586d) c1584cM3406C3.m2916b(), 3));
        return Collections.unmodifiableMap(map);
    }

    @Override // p056P.AbstractC0602b
    /* JADX INFO: renamed from: k */
    public final AbstractC1259a mo1155k(AbstractC1275i abstractC1275i) {
        return C1586d.m3407D(abstractC1275i, C1287o.m2884a());
    }

    @Override // p056P.AbstractC0602b
    /* JADX INFO: renamed from: l */
    public final void mo1156l(AbstractC1259a abstractC1259a) throws GeneralSecurityException {
        C1586d c1586d = (C1586d) abstractC1259a;
        C1348c.m3033t(c1586d.m3411B());
        if (c1586d.m3410A() != 32) {
            throw new GeneralSecurityException("AesCmacKey size wrong, must be 32 bytes");
        }
    }
}
