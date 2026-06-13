package p121i0;

import android.content.Context;
import androidx.window.extensions.layout.WindowLayoutComponent;
import java.util.LinkedHashMap;
import java.util.concurrent.locks.ReentrantLock;
import p064R.ExecutorC0636d;
import p066R1.C0666m;
import p117h0.InterfaceC1390a;
import p150p2.C1949h;

/* JADX INFO: renamed from: i0.d */
/* JADX INFO: loaded from: classes.dex */
public final class C1415d implements InterfaceC1390a {

    /* JADX INFO: renamed from: a */
    public final WindowLayoutComponent f3757a;

    /* JADX INFO: renamed from: b */
    public final ReentrantLock f3758b = new ReentrantLock();

    /* JADX INFO: renamed from: c */
    public final LinkedHashMap f3759c = new LinkedHashMap();

    /* JADX INFO: renamed from: d */
    public final LinkedHashMap f3760d = new LinkedHashMap();

    public C1415d(WindowLayoutComponent windowLayoutComponent) {
        this.f3757a = windowLayoutComponent;
    }

    @Override // p117h0.InterfaceC1390a
    /* JADX INFO: renamed from: a */
    public final void mo3054a(C0666m c0666m) {
        ReentrantLock reentrantLock = this.f3758b;
        reentrantLock.lock();
        LinkedHashMap linkedHashMap = this.f3760d;
        try {
            Context context = (Context) linkedHashMap.get(c0666m);
            if (context == null) {
                return;
            }
            LinkedHashMap linkedHashMap2 = this.f3759c;
            C1417f c1417f = (C1417f) linkedHashMap2.get(context);
            if (c1417f == null) {
                return;
            }
            c1417f.m3072d(c0666m);
            linkedHashMap.remove(c0666m);
            if (c1417f.m3071c()) {
                linkedHashMap2.remove(context);
                this.f3757a.removeWindowLayoutInfoListener(c1417f);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // p117h0.InterfaceC1390a
    /* JADX INFO: renamed from: b */
    public final void mo3055b(Context context, ExecutorC0636d executorC0636d, C0666m c0666m) {
        C1949h c1949h;
        ReentrantLock reentrantLock = this.f3758b;
        reentrantLock.lock();
        LinkedHashMap linkedHashMap = this.f3759c;
        try {
            C1417f c1417f = (C1417f) linkedHashMap.get(context);
            LinkedHashMap linkedHashMap2 = this.f3760d;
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
                this.f3757a.addWindowLayoutInfoListener(context, c1417f2);
            }
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
