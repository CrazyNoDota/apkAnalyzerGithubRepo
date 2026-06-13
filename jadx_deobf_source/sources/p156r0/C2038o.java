package p156r0;

import android.content.Context;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Set;
import p001A0.InterfaceC0001a;
import p033I1.RunnableC0272D;
import p096b0.C1022o;
import p131k2.C1744h;
import p144o0.C1905c;
import p148p0.C1922a;
import p172w0.InterfaceC2118b;
import p176x0.C2142j;
import p176x0.C2143k;

/* JADX INFO: renamed from: r0.o */
/* JADX INFO: loaded from: classes.dex */
public final class C2038o {

    /* JADX INFO: renamed from: e */
    public static volatile C2033j f5613e;

    /* JADX INFO: renamed from: a */
    public final InterfaceC0001a f5614a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC0001a f5615b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC2118b f5616c;

    /* JADX INFO: renamed from: d */
    public final C2142j f5617d;

    public C2038o(InterfaceC0001a interfaceC0001a, InterfaceC0001a interfaceC0001a2, InterfaceC2118b interfaceC2118b, C2142j c2142j, C2143k c2143k) {
        this.f5614a = interfaceC0001a;
        this.f5615b = interfaceC0001a2;
        this.f5616c = interfaceC2118b;
        this.f5617d = c2142j;
        c2143k.getClass();
        c2143k.f5794a.execute(new RunnableC0272D(11, c2143k));
    }

    /* JADX INFO: renamed from: a */
    public static C2038o m3896a() {
        C2033j c2033j = f5613e;
        if (c2033j != null) {
            return (C2038o) c2033j.f5605k.get();
        }
        throw new IllegalStateException("Not initialized!");
    }

    /* JADX INFO: renamed from: b */
    public static void m3897b(Context context) {
        if (f5613e == null) {
            synchronized (C2038o.class) {
                try {
                    if (f5613e == null) {
                        C1022o c1022o = new C1022o();
                        context.getClass();
                        c1022o.f2897g = context;
                        f5613e = c1022o.m2212b();
                    }
                } finally {
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final C2037n m3898c(C1922a c1922a) {
        byte[] bytes;
        Set setUnmodifiableSet = c1922a != null ? Collections.unmodifiableSet(C1922a.f5346d) : Collections.singleton(new C1905c("proto"));
        C1744h c1744hM3894a = C2032i.m3894a();
        c1922a.getClass();
        c1744hM3894a.f4814g = "cct";
        String str = c1922a.f5349a;
        String str2 = c1922a.f5350b;
        if (str2 == null && str == null) {
            bytes = null;
        } else {
            if (str2 == null) {
                str2 = "";
            }
            bytes = ("1$" + str + "\\" + str2).getBytes(Charset.forName("UTF-8"));
        }
        c1744hM3894a.f4815h = bytes;
        return new C2037n(setUnmodifiableSet, c1744hM3894a.m3658r(), this);
    }
}
