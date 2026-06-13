package y1;

import W0.q;
import android.content.Context;
import java.util.Set;
import java.util.concurrent.Executor;
import m1.C0552c;

/* JADX INFO: loaded from: classes.dex */
public final class c implements e, f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0552c f5585a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f5586b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final B1.a f5587c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set f5588d;
    public final Executor e;

    public c(Context context, String str, Set set, B1.a aVar, Executor executor) {
        this.f5585a = new C0552c(context, str);
        this.f5588d = set;
        this.e = executor;
        this.f5587c = aVar;
        this.f5586b = context;
    }

    public final synchronized int a() {
        boolean zG;
        long jCurrentTimeMillis = System.currentTimeMillis();
        h hVar = (h) this.f5585a.get();
        synchronized (hVar) {
            zG = hVar.g(jCurrentTimeMillis);
        }
        if (!zG) {
            return 1;
        }
        synchronized (hVar) {
            String strD = hVar.d(System.currentTimeMillis());
            hVar.f5591a.edit().putString("last-used-date", strD).commit();
            hVar.f(strD);
        }
        return 3;
    }

    public final q b() {
        if (!x.e.a(this.f5586b)) {
            return M0.a.r("");
        }
        return M0.a.d(this.e, new b(this, 0));
    }

    public final void c() {
        if (this.f5588d.size() <= 0) {
            M0.a.r(null);
        } else if (!x.e.a(this.f5586b)) {
            M0.a.r(null);
        } else {
            M0.a.d(this.e, new b(this, 1));
        }
    }
}
