package p148p0;

import android.content.Context;
import android.net.ConnectivityManager;
import java.net.MalformedURLException;
import java.net.URL;
import p001A0.InterfaceC0001a;
import p003A2.AbstractC0010h;
import p096b0.C1022o;
import p152q0.AbstractC1951a;
import p152q0.AbstractC1965o;
import p152q0.AbstractC1967q;
import p152q0.AbstractC1968r;
import p152q0.AbstractC1969s;
import p152q0.AbstractC1972v;
import p152q0.C1952b;
import p152q0.C1953c;
import p152q0.C1954d;
import p152q0.C1955e;
import p152q0.C1956f;
import p152q0.C1957g;
import p152q0.C1958h;
import p152q0.C1959i;
import p152q0.C1960j;
import p152q0.C1961k;
import p152q0.C1962l;
import p152q0.C1964n;
import p159s0.InterfaceC2063g;
import p170v1.C2114d;

/* JADX INFO: renamed from: p0.c */
/* JADX INFO: loaded from: classes.dex */
public final class C1924c implements InterfaceC2063g {

    /* JADX INFO: renamed from: a */
    public final C1022o f5354a;

    /* JADX INFO: renamed from: b */
    public final ConnectivityManager f5355b;

    /* JADX INFO: renamed from: c */
    public final Context f5356c;

    /* JADX INFO: renamed from: d */
    public final URL f5357d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC0001a f5358e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC0001a f5359f;

    /* JADX INFO: renamed from: g */
    public final int f5360g;

    public C1924c(Context context, InterfaceC0001a interfaceC0001a, InterfaceC0001a interfaceC0001a2) {
        C2114d c2114d = new C2114d();
        C1953c c1953c = C1953c.f5426a;
        c2114d.m3968a(AbstractC1965o.class, c1953c);
        c2114d.m3968a(C1959i.class, c1953c);
        C1956f c1956f = C1956f.f5439a;
        c2114d.m3968a(AbstractC1969s.class, c1956f);
        c2114d.m3968a(C1962l.class, c1956f);
        C1954d c1954d = C1954d.f5428a;
        c2114d.m3968a(AbstractC1967q.class, c1954d);
        c2114d.m3968a(C1960j.class, c1954d);
        C1952b c1952b = C1952b.f5413a;
        c2114d.m3968a(AbstractC1951a.class, c1952b);
        c2114d.m3968a(C1958h.class, c1952b);
        C1955e c1955e = C1955e.f5431a;
        c2114d.m3968a(AbstractC1968r.class, c1955e);
        c2114d.m3968a(C1961k.class, c1955e);
        C1957g c1957g = C1957g.f5447a;
        c2114d.m3968a(AbstractC1972v.class, c1957g);
        c2114d.m3968a(C1964n.class, c1957g);
        c2114d.f5726d = true;
        this.f5354a = new C1022o(14, c2114d);
        this.f5356c = context;
        this.f5355b = (ConnectivityManager) context.getSystemService("connectivity");
        this.f5357d = m3793b(C1922a.f5345c);
        this.f5358e = interfaceC0001a2;
        this.f5359f = interfaceC0001a;
        this.f5360g = 130000;
    }

    /* JADX INFO: renamed from: b */
    public static URL m3793b(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException(AbstractC0010h.m17l("Invalid url: ", str), e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x010a  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p156r0.C2031h m3794a(p156r0.C2031h r7) {
        /*
            Method dump skipped, instruction units count: 290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p148p0.C1924c.m3794a(r0.h):r0.h");
    }
}
