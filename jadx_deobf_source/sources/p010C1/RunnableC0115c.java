package p010C1;

import android.text.TextUtils;
import java.io.IOException;
import java.util.Iterator;
import p014D1.C0146b;
import p137m1.C1825g;
import p183z1.C2186g;

/* JADX INFO: renamed from: C1.c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0115c implements Runnable {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f166f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C0116d f167g;

    public /* synthetic */ RunnableC0115c(C0116d c0116d, int i3) {
        this.f166f = i3;
        this.f167g = c0116d;
    }

    /* JADX WARN: Finally extract failed */
    @Override // java.lang.Runnable
    public final void run() {
        C0146b c0146bM4035B;
        C0146b c0146bM471g;
        switch (this.f166f) {
            case 0:
                this.f167g.m465a();
                return;
            case 1:
                this.f167g.m465a();
                return;
            default:
                C0116d c0116d = this.f167g;
                c0116d.getClass();
                Object obj = C0116d.f168m;
                synchronized (obj) {
                    try {
                        C1825g c1825g = c0116d.f169a;
                        c1825g.m3742a();
                        C2186g c2186gM4031k = C2186g.m4031k(c1825g.f5092a);
                        try {
                            c0146bM4035B = c0116d.f171c.m4035B();
                            if (c2186gM4031k != null) {
                                c2186gM4031k.m4036C();
                            }
                        } catch (Throwable th) {
                            if (c2186gM4031k != null) {
                                c2186gM4031k.m4036C();
                            }
                            throw th;
                        }
                    } finally {
                    }
                }
                try {
                    int i3 = c0146bM4035B.f233b;
                    if (i3 == 5) {
                        c0146bM471g = c0116d.m471g(c0146bM4035B);
                    } else {
                        if (i3 == 3) {
                            c0146bM471g = c0116d.m471g(c0146bM4035B);
                        } else if (!c0116d.f172d.m477a(c0146bM4035B)) {
                            return;
                        } else {
                            c0146bM471g = c0116d.m466b(c0146bM4035B);
                        }
                    }
                    synchronized (obj) {
                        try {
                            C1825g c1825g2 = c0116d.f169a;
                            c1825g2.m3742a();
                            C2186g c2186gM4031k2 = C2186g.m4031k(c1825g2.f5092a);
                            try {
                                c0116d.f171c.m4047y(c0146bM471g);
                                if (c2186gM4031k2 != null) {
                                    c2186gM4031k2.m4036C();
                                }
                            } catch (Throwable th2) {
                                if (c2186gM4031k2 != null) {
                                    c2186gM4031k2.m4036C();
                                }
                                throw th2;
                            }
                        } finally {
                        }
                    }
                    synchronized (c0116d) {
                        try {
                            if (c0116d.f179k.size() != 0 && !TextUtils.equals(c0146bM4035B.f232a, c0146bM471g.f232a)) {
                                Iterator it = c0116d.f179k.iterator();
                                if (it.hasNext()) {
                                    if (it.next() != null) {
                                        throw new ClassCastException();
                                    }
                                    throw null;
                                }
                            }
                        } finally {
                        }
                    }
                    if (c0146bM471g.f233b == 4) {
                        String str = c0146bM471g.f232a;
                        synchronized (c0116d) {
                            c0116d.f178j = str;
                        }
                    }
                    int i4 = c0146bM471g.f233b;
                    if (i4 == 5) {
                        c0116d.m472h(new C0118f());
                        return;
                    } else if (i4 == 2 || i4 == 1) {
                        c0116d.m472h(new IOException("Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."));
                        return;
                    } else {
                        c0116d.m473i(c0146bM471g);
                        return;
                    }
                } catch (C0118f e) {
                    c0116d.m472h(e);
                    return;
                }
        }
    }
}
