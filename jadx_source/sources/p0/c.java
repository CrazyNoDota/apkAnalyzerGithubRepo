package p0;

import android.content.Context;
import android.net.ConnectivityManager;
import b0.o;
import java.net.MalformedURLException;
import java.net.URL;
import q0.AbstractC0640a;
import q0.d;
import q0.e;
import q0.f;
import q0.h;
import q0.i;
import q0.j;
import q0.k;
import q0.l;
import q0.n;
import q0.q;
import q0.r;
import q0.s;
import q0.v;
import s0.g;
import v1.C0709d;

/* JADX INFO: loaded from: classes.dex */
public final class c implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f5117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConnectivityManager f5118b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f5119c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final URL f5120d;
    public final A0.a e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final A0.a f5121f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f5122g;

    public c(Context context, A0.a aVar, A0.a aVar2) {
        C0709d c0709d = new C0709d();
        q0.c cVar = q0.c.f5185a;
        c0709d.a(q0.o.class, cVar);
        c0709d.a(i.class, cVar);
        f fVar = f.f5197a;
        c0709d.a(s.class, fVar);
        c0709d.a(l.class, fVar);
        d dVar = d.f5187a;
        c0709d.a(q.class, dVar);
        c0709d.a(j.class, dVar);
        q0.b bVar = q0.b.f5173a;
        c0709d.a(AbstractC0640a.class, bVar);
        c0709d.a(h.class, bVar);
        e eVar = e.f5190a;
        c0709d.a(r.class, eVar);
        c0709d.a(k.class, eVar);
        q0.g gVar = q0.g.f5204a;
        c0709d.a(v.class, gVar);
        c0709d.a(n.class, gVar);
        c0709d.f5470d = true;
        this.f5117a = new o(14, c0709d);
        this.f5119c = context;
        this.f5118b = (ConnectivityManager) context.getSystemService("connectivity");
        this.f5120d = b(C0629a.f5109c);
        this.e = aVar2;
        this.f5121f = aVar;
        this.f5122g = 130000;
    }

    public static URL b(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException(A2.h.l("Invalid url: ", str), e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x010a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final r0.h a(r0.h r7) {
        /*
            Method dump skipped, instruction units count: 290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.c.a(r0.h):r0.h");
    }
}
