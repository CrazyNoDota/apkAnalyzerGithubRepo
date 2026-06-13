package p084X0;

import com.google.crypto.tink.shaded.protobuf.AbstractC1259a;
import com.google.crypto.tink.shaded.protobuf.AbstractC1275i;
import com.google.crypto.tink.shaded.protobuf.AbstractC1299w;
import com.google.crypto.tink.shaded.protobuf.C1236C;
import com.google.crypto.tink.shaded.protobuf.C1273h;
import com.google.crypto.tink.shaded.protobuf.C1281l;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import p009C0.C0098d;
import p056P.AbstractC0602b;
import p108e1.AbstractC1328d;
import p108e1.AbstractC1343s;
import p126j1.C1576W;
import p126j1.C1578Y;
import p126j1.C1583b0;
import p126j1.C1587d0;
import p126j1.C1589e0;
import p126j1.C1591f0;
import p126j1.C1593g0;
import p126j1.EnumC1577X;
import p126j1.EnumC1615r0;

/* JADX INFO: renamed from: X0.f */
/* JADX INFO: loaded from: classes.dex */
public final class C0822f {

    /* JADX INFO: renamed from: c */
    public static final C0822f f2026c;

    /* JADX INFO: renamed from: d */
    public static final C0822f f2027d;

    /* JADX INFO: renamed from: e */
    public static final C0822f f2028e;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2029a;

    /* JADX INFO: renamed from: b */
    public final Object f2030b;

    static {
        int i3 = 0;
        f2026c = new C0822f(i3, "ENABLED");
        f2027d = new C0822f(i3, "DISABLED");
        f2028e = new C0822f(i3, "DESTROYED");
    }

    public /* synthetic */ C0822f(int i3, Object obj) {
        this.f2029a = i3;
        this.f2030b = obj;
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m1522a(C1583b0 c1583b0) {
        C1591f0 c1591f0M1523b;
        synchronized (this) {
            c1591f0M1523b = m1523b(AbstractC0830n.m1537e(c1583b0), c1583b0.m3403C());
        }
        C1587d0 c1587d0 = (C1587d0) this.f2030b;
        c1587d0.m2919e();
        C1593g0.m3430z((C1593g0) c1587d0.f3398g, c1591f0M1523b);
    }

    /* JADX INFO: renamed from: b */
    public synchronized C1591f0 m1523b(C1578Y c1578y, EnumC1615r0 enumC1615r0) {
        int iM3026a;
        synchronized (this) {
            iM3026a = AbstractC1343s.m3026a();
            while (m1525d(iM3026a)) {
                iM3026a = AbstractC1343s.m3026a();
            }
        }
        return (C1591f0) c1589e0M3418H.m2916b();
        if (enumC1615r0 == EnumC1615r0.f4446g) {
            throw new GeneralSecurityException("unknown output prefix type");
        }
        C1589e0 c1589e0M3418H = C1591f0.m3418H();
        c1589e0M3418H.m2919e();
        C1591f0.m3419y((C1591f0) c1589e0M3418H.f3398g, c1578y);
        c1589e0M3418H.m2919e();
        C1591f0.m3417B((C1591f0) c1589e0M3418H.f3398g, iM3026a);
        c1589e0M3418H.m2919e();
        C1591f0.m3416A((C1591f0) c1589e0M3418H.f3398g);
        c1589e0M3418H.m2919e();
        C1591f0.m3420z((C1591f0) c1589e0M3418H.f3398g, enumC1615r0);
        return (C1591f0) c1589e0M3418H.m2916b();
    }

    /* JADX INFO: renamed from: c */
    public synchronized C0098d m1524c() {
        return C0098d.m410r((C1593g0) ((C1587d0) this.f2030b).m2916b());
    }

    /* JADX INFO: renamed from: d */
    public synchronized boolean m1525d(int i3) {
        Iterator it = Collections.unmodifiableList(((C1593g0) ((C1587d0) this.f2030b).f3398g).m3433C()).iterator();
        while (it.hasNext()) {
            if (((C1591f0) it.next()).m3422D() == i3) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public C1578Y m1526e(AbstractC1275i abstractC1275i) throws GeneralSecurityException {
        AbstractC1328d abstractC1328d = (AbstractC1328d) this.f2030b;
        try {
            AbstractC0602b abstractC0602bMo1550n = abstractC1328d.mo1550n();
            AbstractC1259a abstractC1259aMo1155k = abstractC0602bMo1550n.mo1155k(abstractC1275i);
            abstractC0602bMo1550n.mo1156l(abstractC1259aMo1155k);
            AbstractC1259a abstractC1259aMo1147b = abstractC0602bMo1550n.mo1147b(abstractC1259aMo1155k);
            C1576W c1576wM3383F = C1578Y.m3383F();
            String strMo1549l = abstractC1328d.mo1549l();
            c1576wM3383F.m2919e();
            C1578Y.m3384y((C1578Y) c1576wM3383F.f3398g, strMo1549l);
            try {
                int iMo2735b = ((AbstractC1299w) abstractC1259aMo1147b).mo2735b(null);
                byte[] bArr = new byte[iMo2735b];
                C1281l c1281l = new C1281l(bArr, iMo2735b);
                abstractC1259aMo1147b.mo2739f(c1281l);
                if (c1281l.f3372h - c1281l.f3373i != 0) {
                    throw new IllegalStateException("Did not write as much data as expected.");
                }
                C1273h c1273h = new C1273h(bArr);
                c1576wM3383F.m2919e();
                C1578Y.m3385z((C1578Y) c1576wM3383F.f3398g, c1273h);
                EnumC1577X enumC1577XMo1551o = abstractC1328d.mo1551o();
                c1576wM3383F.m2919e();
                C1578Y.m3381A((C1578Y) c1576wM3383F.f3398g, enumC1577XMo1551o);
                return (C1578Y) c1576wM3383F.m2916b();
            } catch (IOException e) {
                throw new RuntimeException(abstractC1259aMo1147b.m2736c("ByteString"), e);
            }
        } catch (C1236C e3) {
            throw new GeneralSecurityException("Unexpected proto", e3);
        }
    }

    public String toString() {
        switch (this.f2029a) {
            case 0:
                return (String) this.f2030b;
            default:
                return super.toString();
        }
    }

    public C0822f(AbstractC1328d abstractC1328d, Class cls) {
        this.f2029a = 2;
        if (((Map) abstractC1328d.f3486c).keySet().contains(cls) || Void.class.equals(cls)) {
            this.f2030b = abstractC1328d;
            return;
        }
        throw new IllegalArgumentException("Given internalKeyMananger " + abstractC1328d.toString() + " does not support primitive class " + cls.getName());
    }
}
