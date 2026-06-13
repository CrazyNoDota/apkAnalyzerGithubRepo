package X0;

import com.google.crypto.tink.shaded.protobuf.AbstractC0272a;
import com.google.crypto.tink.shaded.protobuf.AbstractC0280i;
import com.google.crypto.tink.shaded.protobuf.AbstractC0293w;
import com.google.crypto.tink.shaded.protobuf.C;
import com.google.crypto.tink.shaded.protobuf.C0279h;
import com.google.crypto.tink.shaded.protobuf.C0283l;
import e1.AbstractC0315d;
import e1.s;
import j1.W;
import j1.X;
import j1.Y;
import j1.b0;
import j1.d0;
import j1.e0;
import j1.f0;
import j1.g0;
import j1.r0;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f f1935c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f f1936d;
    public static final f e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f1938b;

    static {
        int i3 = 0;
        f1935c = new f(i3, "ENABLED");
        f1936d = new f(i3, "DISABLED");
        e = new f(i3, "DESTROYED");
    }

    public /* synthetic */ f(int i3, Object obj) {
        this.f1937a = i3;
        this.f1938b = obj;
    }

    public synchronized void a(b0 b0Var) {
        f0 f0VarB;
        synchronized (this) {
            f0VarB = b(n.e(b0Var), b0Var.C());
        }
        d0 d0Var = (d0) this.f1938b;
        d0Var.e();
        g0.z((g0) d0Var.f3251g, f0VarB);
    }

    public synchronized f0 b(Y y2, r0 r0Var) {
        int iA;
        synchronized (this) {
            iA = s.a();
            while (d(iA)) {
                iA = s.a();
            }
        }
        return (f0) e0VarH.b();
        if (r0Var == r0.f4248g) {
            throw new GeneralSecurityException("unknown output prefix type");
        }
        e0 e0VarH = f0.H();
        e0VarH.e();
        f0.y((f0) e0VarH.f3251g, y2);
        e0VarH.e();
        f0.B((f0) e0VarH.f3251g, iA);
        e0VarH.e();
        f0.A((f0) e0VarH.f3251g);
        e0VarH.e();
        f0.z((f0) e0VarH.f3251g, r0Var);
        return (f0) e0VarH.b();
    }

    public synchronized C0.d c() {
        return C0.d.r((g0) ((d0) this.f1938b).b());
    }

    public synchronized boolean d(int i3) {
        Iterator it = Collections.unmodifiableList(((g0) ((d0) this.f1938b).f3251g).C()).iterator();
        while (it.hasNext()) {
            if (((f0) it.next()).D() == i3) {
                return true;
            }
        }
        return false;
    }

    public Y e(AbstractC0280i abstractC0280i) throws GeneralSecurityException {
        AbstractC0315d abstractC0315d = (AbstractC0315d) this.f1938b;
        try {
            P.b bVarN = abstractC0315d.n();
            AbstractC0272a abstractC0272aK = bVarN.k(abstractC0280i);
            bVarN.l(abstractC0272aK);
            AbstractC0272a abstractC0272aB = bVarN.b(abstractC0272aK);
            W wF = Y.F();
            String strL = abstractC0315d.l();
            wF.e();
            Y.y((Y) wF.f3251g, strL);
            try {
                int iB = ((AbstractC0293w) abstractC0272aB).b(null);
                byte[] bArr = new byte[iB];
                C0283l c0283l = new C0283l(bArr, iB);
                abstractC0272aB.f(c0283l);
                if (c0283l.f3226h - c0283l.f3227i != 0) {
                    throw new IllegalStateException("Did not write as much data as expected.");
                }
                C0279h c0279h = new C0279h(bArr);
                wF.e();
                Y.z((Y) wF.f3251g, c0279h);
                X xO = abstractC0315d.o();
                wF.e();
                Y.A((Y) wF.f3251g, xO);
                return (Y) wF.b();
            } catch (IOException e3) {
                throw new RuntimeException(abstractC0272aB.c("ByteString"), e3);
            }
        } catch (C e4) {
            throw new GeneralSecurityException("Unexpected proto", e4);
        }
    }

    public String toString() {
        switch (this.f1937a) {
            case 0:
                return (String) this.f1938b;
            default:
                return super.toString();
        }
    }

    public f(AbstractC0315d abstractC0315d, Class cls) {
        this.f1937a = 2;
        if (((Map) abstractC0315d.f3337c).keySet().contains(cls) || Void.class.equals(cls)) {
            this.f1938b = abstractC0315d;
            return;
        }
        throw new IllegalArgumentException("Given internalKeyMananger " + abstractC0315d.toString() + " does not support primitive class " + cls.getName());
    }
}
