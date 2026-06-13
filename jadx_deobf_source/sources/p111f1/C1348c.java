package p111f1;

import com.google.crypto.tink.shaded.protobuf.AbstractC1259a;
import com.google.crypto.tink.shaded.protobuf.AbstractC1275i;
import com.google.crypto.tink.shaded.protobuf.C1287o;
import java.security.GeneralSecurityException;
import p004B.C0050c;
import p056P.AbstractC0602b;
import p084X0.InterfaceC0826j;
import p087Y0.C0843g;
import p087Y0.C0844h;
import p108e1.AbstractC1328d;
import p108e1.C1327c;
import p108e1.C1335k;
import p126j1.C1571Q;
import p126j1.C1572S;
import p126j1.C1573T;
import p126j1.C1574U;
import p126j1.C1575V;
import p126j1.C1582b;
import p126j1.C1586d;
import p126j1.C1590f;
import p126j1.EnumC1569O;
import p126j1.EnumC1577X;
import p130k1.AbstractC1721p;

/* JADX INFO: renamed from: f1.c */
/* JADX INFO: loaded from: classes.dex */
public final class C1348c extends AbstractC1328d {

    /* JADX INFO: renamed from: e */
    public static final C1335k f3546e = new C1335k(C1346a.class, new C0050c(20));

    /* JADX INFO: renamed from: f */
    public static final C1335k f3547f = new C1335k(C1355j.class, new C0050c(22));

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f3548d = 1;

    public /* synthetic */ C1348c(Class cls, C0843g[] c0843gArr) {
        super(cls, c0843gArr);
    }

    /* JADX INFO: renamed from: s */
    public static C1327c m3032s(int i3, int i4, EnumC1569O enumC1569O, int i5) {
        C1572S c1572sM3369D = C1573T.m3369D();
        C1574U c1574uM3376D = C1575V.m3376D();
        c1574uM3376D.m2919e();
        C1575V.m3377y((C1575V) c1574uM3376D.f3398g, enumC1569O);
        c1574uM3376D.m2919e();
        C1575V.m3378z((C1575V) c1574uM3376D.f3398g, i4);
        C1575V c1575v = (C1575V) c1574uM3376D.m2916b();
        c1572sM3369D.m2919e();
        C1573T.m3371y((C1573T) c1572sM3369D.f3398g, c1575v);
        c1572sM3369D.m2919e();
        C1573T.m3372z((C1573T) c1572sM3369D.f3398g, i3);
        return new C1327c((C1573T) c1572sM3369D.m2916b(), i5);
    }

    /* JADX INFO: renamed from: t */
    public static void m3033t(C1590f c1590f) {
        if (c1590f.m3415A() < 10) {
            throw new GeneralSecurityException("tag size too short");
        }
        if (c1590f.m3415A() > 16) {
            throw new GeneralSecurityException("tag size too long");
        }
    }

    /* JADX INFO: renamed from: u */
    public static void m3034u(C1575V c1575v) {
        if (c1575v.m3380C() < 10) {
            throw new GeneralSecurityException("tag size too small");
        }
        int iOrdinal = c1575v.m3379B().ordinal();
        if (iOrdinal == 1) {
            if (c1575v.m3380C() > 20) {
                throw new GeneralSecurityException("tag size too big");
            }
            return;
        }
        if (iOrdinal == 2) {
            if (c1575v.m3380C() > 48) {
                throw new GeneralSecurityException("tag size too big");
            }
            return;
        }
        if (iOrdinal == 3) {
            if (c1575v.m3380C() > 32) {
                throw new GeneralSecurityException("tag size too big");
            }
        } else if (iOrdinal == 4) {
            if (c1575v.m3380C() > 64) {
                throw new GeneralSecurityException("tag size too big");
            }
        } else {
            if (iOrdinal != 5) {
                throw new GeneralSecurityException("unknown hash type");
            }
            if (c1575v.m3380C() > 28) {
                throw new GeneralSecurityException("tag size too big");
            }
        }
    }

    @Override // p108e1.AbstractC1328d
    /* JADX INFO: renamed from: k */
    public int mo1548k() {
        switch (this.f3548d) {
            case 1:
                return 2;
            default:
                return super.mo1548k();
        }
    }

    @Override // p108e1.AbstractC1328d
    /* JADX INFO: renamed from: l */
    public final String mo1549l() {
        switch (this.f3548d) {
            case 0:
                return "type.googleapis.com/google.crypto.tink.AesCmacKey";
            default:
                return "type.googleapis.com/google.crypto.tink.HmacKey";
        }
    }

    @Override // p108e1.AbstractC1328d
    /* JADX INFO: renamed from: n */
    public final AbstractC0602b mo1550n() {
        switch (this.f3548d) {
            case 0:
                return new C1347b(C1586d.class);
            default:
                return new C0844h(this);
        }
    }

    @Override // p108e1.AbstractC1328d
    /* JADX INFO: renamed from: o */
    public final EnumC1577X mo1551o() {
        switch (this.f3548d) {
        }
        return EnumC1577X.f4432h;
    }

    @Override // p108e1.AbstractC1328d
    /* JADX INFO: renamed from: p */
    public final AbstractC1259a mo1552p(AbstractC1275i abstractC1275i) {
        switch (this.f3548d) {
            case 0:
                return C1582b.m3392F(abstractC1275i, C1287o.m2884a());
            default:
                return C1571Q.m3362G(abstractC1275i, C1287o.m2884a());
        }
    }

    @Override // p108e1.AbstractC1328d
    /* JADX INFO: renamed from: r */
    public final void mo1553r(AbstractC1259a abstractC1259a) throws GeneralSecurityException {
        switch (this.f3548d) {
            case 0:
                C1582b c1582b = (C1582b) abstractC1259a;
                AbstractC1721p.m3629c(c1582b.m3397D());
                if (c1582b.m3395B().size() != 32) {
                    throw new GeneralSecurityException("AesCmacKey size wrong, must be 32 bytes");
                }
                m3033t(c1582b.m3396C());
                return;
            default:
                C1571Q c1571q = (C1571Q) abstractC1259a;
                AbstractC1721p.m3629c(c1571q.m3367E());
                if (c1571q.m3365C().size() < 16) {
                    throw new GeneralSecurityException("key too short");
                }
                m3034u(c1571q.m3366D());
                return;
        }
    }

    public C1348c() {
        super(C1571Q.class, new C0843g(InterfaceC0826j.class, 11));
    }
}
