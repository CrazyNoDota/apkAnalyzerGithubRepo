package p032I0;

import android.content.Context;
import android.os.Build;
import p008C.C0087k;
import p013D0.C0132c;
import p013D0.C0136g;
import p017E0.C0151b;
import p021F0.C0166a;
import p021F0.C0169d;
import p021F0.C0183r;
import p021F0.C0186u;
import p021F0.C0187v;
import p024G0.AbstractC0223o;
import p024G0.C0216h;
import p024G0.C0217i;
import p040K1.C0448c;
import p054O0.AbstractC0597c;
import p054O0.HandlerC0599e;
import p081W0.C0805i;
import p081W0.C0813q;
import p180y1.C2169d;
import p183z1.C2186g;

/* JADX INFO: renamed from: I0.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0267c {

    /* JADX INFO: renamed from: i */
    public static final C2186g f514i = new C2186g(new C0266b(), new C2169d(1));

    /* JADX INFO: renamed from: a */
    public final Context f515a;

    /* JADX INFO: renamed from: b */
    public final String f516b;

    /* JADX INFO: renamed from: c */
    public final C2186g f517c;

    /* JADX INFO: renamed from: d */
    public final C0217i f518d;

    /* JADX INFO: renamed from: e */
    public final C0166a f519e;

    /* JADX INFO: renamed from: f */
    public final int f520f;

    /* JADX INFO: renamed from: g */
    public final C0136g f521g;

    /* JADX INFO: renamed from: h */
    public final C0169d f522h;

    public C0267c(Context context, C2186g c2186g, C0151b c0151b) {
        C0217i c0217i = C0217i.f416a;
        AbstractC0223o.m637g(context, "Null context is not permitted.");
        AbstractC0223o.m637g(c2186g, "Api must not be null.");
        AbstractC0223o.m637g(c0151b, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context applicationContext = context.getApplicationContext();
        AbstractC0223o.m637g(applicationContext, "The provided context did not have an application context.");
        this.f515a = applicationContext;
        String attributionTag = Build.VERSION.SDK_INT >= 30 ? context.getAttributionTag() : null;
        this.f516b = attributionTag;
        this.f517c = c2186g;
        this.f518d = c0217i;
        this.f519e = new C0166a(c2186g, attributionTag);
        C0169d c0169dM544d = C0169d.m544d(applicationContext);
        this.f522h = c0169dM544d;
        this.f520f = c0169dM544d.f293h.getAndIncrement();
        this.f521g = c0151b.f243a;
        HandlerC0599e handlerC0599e = c0169dM544d.f298m;
        handlerC0599e.sendMessage(handlerC0599e.obtainMessage(7, this));
    }

    /* JADX INFO: renamed from: a */
    public final C0813q m675a(C0216h c0216h) {
        C0448c c0448c = new C0448c(2);
        C0132c[] c0132cArr = {AbstractC0597c.f1386a};
        c0448c.f1015g = new C0087k(3, c0216h);
        C0186u c0186u = new C0186u(c0448c, c0132cArr, false);
        C0805i c0805i = new C0805i();
        C0169d c0169d = this.f522h;
        c0169d.getClass();
        C0183r c0183r = new C0183r(new C0187v(c0186u, c0805i, this.f521g), c0169d.f294i.get(), this);
        HandlerC0599e handlerC0599e = c0169d.f298m;
        handlerC0599e.sendMessage(handlerC0599e.obtainMessage(4, c0183r));
        return c0805i.f1990a;
    }
}
