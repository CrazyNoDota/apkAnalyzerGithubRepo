package I0;

import C.k;
import F0.r;
import F0.u;
import F0.v;
import G0.h;
import G0.i;
import G0.o;
import O0.e;
import W0.q;
import android.content.Context;
import android.os.Build;
import z1.g;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final g f482i = new g(new b(), new y1.d(1));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f483a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f484b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f485c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f486d;
    public final F0.a e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f487f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final D0.g f488g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final F0.d f489h;

    public c(Context context, g gVar, E0.b bVar) {
        i iVar = i.f387a;
        o.g(context, "Null context is not permitted.");
        o.g(gVar, "Api must not be null.");
        o.g(bVar, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context applicationContext = context.getApplicationContext();
        o.g(applicationContext, "The provided context did not have an application context.");
        this.f483a = applicationContext;
        String attributionTag = Build.VERSION.SDK_INT >= 30 ? context.getAttributionTag() : null;
        this.f484b = attributionTag;
        this.f485c = gVar;
        this.f486d = iVar;
        this.e = new F0.a(gVar, attributionTag);
        F0.d dVarD = F0.d.d(applicationContext);
        this.f489h = dVarD;
        this.f487f = dVarD.f273h.getAndIncrement();
        this.f488g = bVar.f227a;
        e eVar = dVarD.f278m;
        eVar.sendMessage(eVar.obtainMessage(7, this));
    }

    public final q a(h hVar) {
        K1.c cVar = new K1.c(2);
        D0.c[] cVarArr = {O0.c.f1332a};
        cVar.f970g = new k(3, hVar);
        u uVar = new u(cVar, cVarArr, false);
        W0.i iVar = new W0.i();
        F0.d dVar = this.f489h;
        dVar.getClass();
        r rVar = new r(new v(uVar, iVar, this.f488g), dVar.f274i.get(), this);
        e eVar = dVar.f278m;
        eVar.sendMessage(eVar.obtainMessage(4, rVar));
        return iVar.f1900a;
    }
}
