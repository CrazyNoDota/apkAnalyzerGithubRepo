package i0;

import A2.r;
import R1.m;
import android.app.Activity;
import android.content.Context;
import androidx.window.extensions.layout.WindowLayoutComponent;
import androidx.window.extensions.layout.WindowLayoutInfo;
import c0.C0186a;
import d0.C0301d;
import h0.InterfaceC0342a;
import java.util.LinkedHashMap;
import java.util.concurrent.locks.ReentrantLock;
import p2.C0638h;
import q2.l;

/* JADX INFO: renamed from: i0.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0361c implements InterfaceC0342a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WindowLayoutComponent f3591a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0186a f3592b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ReentrantLock f3593c = new ReentrantLock();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f3594d = new LinkedHashMap();
    public final LinkedHashMap e = new LinkedHashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinkedHashMap f3595f = new LinkedHashMap();

    public C0361c(WindowLayoutComponent windowLayoutComponent, C0186a c0186a) {
        this.f3591a = windowLayoutComponent;
        this.f3592b = c0186a;
    }

    @Override // h0.InterfaceC0342a
    public final void a(m mVar) {
        ReentrantLock reentrantLock = this.f3593c;
        reentrantLock.lock();
        LinkedHashMap linkedHashMap = this.e;
        try {
            Context context = (Context) linkedHashMap.get(mVar);
            if (context == null) {
                return;
            }
            LinkedHashMap linkedHashMap2 = this.f3594d;
            f fVar = (f) linkedHashMap2.get(context);
            if (fVar == null) {
                return;
            }
            fVar.d(mVar);
            linkedHashMap.remove(mVar);
            if (fVar.f3603d.isEmpty()) {
                linkedHashMap2.remove(context);
                C0301d c0301d = (C0301d) this.f3595f.remove(fVar);
                if (c0301d != null) {
                    c0301d.f3306a.invoke(c0301d.f3307b, c0301d.f3308c);
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // h0.InterfaceC0342a
    public final void b(Context context, R.d dVar, m mVar) {
        C0638h c0638h;
        ReentrantLock reentrantLock = this.f3593c;
        reentrantLock.lock();
        LinkedHashMap linkedHashMap = this.f3594d;
        try {
            f fVar = (f) linkedHashMap.get(context);
            LinkedHashMap linkedHashMap2 = this.e;
            if (fVar != null) {
                fVar.b(mVar);
                linkedHashMap2.put(mVar, context);
                c0638h = C0638h.f5170a;
            } else {
                c0638h = null;
            }
            if (c0638h == null) {
                f fVar2 = new f(context);
                linkedHashMap.put(context, fVar2);
                linkedHashMap2.put(mVar, context);
                fVar2.b(mVar);
                if (!(context instanceof Activity)) {
                    fVar2.accept(new WindowLayoutInfo(l.f5286f));
                    reentrantLock.unlock();
                    return;
                } else {
                    this.f3595f.put(fVar2, this.f3592b.a(this.f3591a, r.a(WindowLayoutInfo.class), (Activity) context, new C0360b(fVar2)));
                }
            }
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
