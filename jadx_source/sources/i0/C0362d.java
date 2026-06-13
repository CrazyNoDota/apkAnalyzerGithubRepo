package i0;

import R1.m;
import android.content.Context;
import androidx.window.extensions.layout.WindowLayoutComponent;
import h0.InterfaceC0342a;
import java.util.LinkedHashMap;
import java.util.concurrent.locks.ReentrantLock;
import p2.C0638h;

/* JADX INFO: renamed from: i0.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0362d implements InterfaceC0342a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WindowLayoutComponent f3596a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ReentrantLock f3597b = new ReentrantLock();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f3598c = new LinkedHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f3599d = new LinkedHashMap();

    public C0362d(WindowLayoutComponent windowLayoutComponent) {
        this.f3596a = windowLayoutComponent;
    }

    @Override // h0.InterfaceC0342a
    public final void a(m mVar) {
        ReentrantLock reentrantLock = this.f3597b;
        reentrantLock.lock();
        LinkedHashMap linkedHashMap = this.f3599d;
        try {
            Context context = (Context) linkedHashMap.get(mVar);
            if (context == null) {
                return;
            }
            LinkedHashMap linkedHashMap2 = this.f3598c;
            f fVar = (f) linkedHashMap2.get(context);
            if (fVar == null) {
                return;
            }
            fVar.d(mVar);
            linkedHashMap.remove(mVar);
            if (fVar.c()) {
                linkedHashMap2.remove(context);
                this.f3596a.removeWindowLayoutInfoListener(fVar);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // h0.InterfaceC0342a
    public final void b(Context context, R.d dVar, m mVar) {
        C0638h c0638h;
        ReentrantLock reentrantLock = this.f3597b;
        reentrantLock.lock();
        LinkedHashMap linkedHashMap = this.f3598c;
        try {
            f fVar = (f) linkedHashMap.get(context);
            LinkedHashMap linkedHashMap2 = this.f3599d;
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
                this.f3596a.addWindowLayoutInfoListener(context, fVar2);
            }
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
