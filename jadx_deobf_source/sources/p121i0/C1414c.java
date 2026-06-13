package p121i0;

import android.app.Activity;
import android.content.Context;
import androidx.window.extensions.layout.WindowLayoutComponent;
import androidx.window.extensions.layout.WindowLayoutInfo;
import java.util.LinkedHashMap;
import java.util.concurrent.locks.ReentrantLock;
import p003A2.AbstractC0020r;
import p064R.ExecutorC0636d;
import p066R1.C0666m;
import p100c0.C1045a;
import p104d0.C1314d;
import p117h0.InterfaceC1390a;
import p150p2.C1949h;
import p154q2.C1996l;

/* JADX INFO: renamed from: i0.c */
/* JADX INFO: loaded from: classes.dex */
public final class C1414c implements InterfaceC1390a {

    /* JADX INFO: renamed from: a */
    public final WindowLayoutComponent f3751a;

    /* JADX INFO: renamed from: b */
    public final C1045a f3752b;

    /* JADX INFO: renamed from: c */
    public final ReentrantLock f3753c = new ReentrantLock();

    /* JADX INFO: renamed from: d */
    public final LinkedHashMap f3754d = new LinkedHashMap();

    /* JADX INFO: renamed from: e */
    public final LinkedHashMap f3755e = new LinkedHashMap();

    /* JADX INFO: renamed from: f */
    public final LinkedHashMap f3756f = new LinkedHashMap();

    public C1414c(WindowLayoutComponent windowLayoutComponent, C1045a c1045a) {
        this.f3751a = windowLayoutComponent;
        this.f3752b = c1045a;
    }

    @Override // p117h0.InterfaceC1390a
    /* JADX INFO: renamed from: a */
    public final void mo3054a(C0666m c0666m) {
        ReentrantLock reentrantLock = this.f3753c;
        reentrantLock.lock();
        LinkedHashMap linkedHashMap = this.f3755e;
        try {
            Context context = (Context) linkedHashMap.get(c0666m);
            if (context == null) {
                return;
            }
            LinkedHashMap linkedHashMap2 = this.f3754d;
            C1417f c1417f = (C1417f) linkedHashMap2.get(context);
            if (c1417f == null) {
                return;
            }
            c1417f.m3072d(c0666m);
            linkedHashMap.remove(c0666m);
            if (c1417f.f3764d.isEmpty()) {
                linkedHashMap2.remove(context);
                C1314d c1314d = (C1314d) this.f3756f.remove(c1417f);
                if (c1314d != null) {
                    c1314d.f3455a.invoke(c1314d.f3456b, c1314d.f3457c);
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // p117h0.InterfaceC1390a
    /* JADX INFO: renamed from: b */
    public final void mo3055b(Context context, ExecutorC0636d executorC0636d, C0666m c0666m) {
        C1949h c1949h;
        ReentrantLock reentrantLock = this.f3753c;
        reentrantLock.lock();
        LinkedHashMap linkedHashMap = this.f3754d;
        try {
            C1417f c1417f = (C1417f) linkedHashMap.get(context);
            LinkedHashMap linkedHashMap2 = this.f3755e;
            if (c1417f != null) {
                c1417f.m3070b(c0666m);
                linkedHashMap2.put(c0666m, context);
                c1949h = C1949h.f5410a;
            } else {
                c1949h = null;
            }
            if (c1949h == null) {
                C1417f c1417f2 = new C1417f(context);
                linkedHashMap.put(context, c1417f2);
                linkedHashMap2.put(c0666m, context);
                c1417f2.m3070b(c0666m);
                if (!(context instanceof Activity)) {
                    c1417f2.accept(new WindowLayoutInfo(C1996l.f5533f));
                    reentrantLock.unlock();
                    return;
                } else {
                    this.f3756f.put(c1417f2, this.f3752b.m2259a(this.f3751a, AbstractC0020r.m34a(WindowLayoutInfo.class), (Activity) context, new C1413b(c1417f2)));
                }
            }
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
