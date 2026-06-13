package p121i0;

import android.content.Context;
import androidx.window.extensions.core.util.function.Consumer;
import androidx.window.extensions.layout.WindowLayoutInfo;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.locks.ReentrantLock;
import p000A.InterfaceC0000a;
import p003A2.AbstractC0011i;
import p066R1.C0666m;
import p113g0.C1372j;

/* JADX INFO: renamed from: i0.f */
/* JADX INFO: loaded from: classes.dex */
public final class C1417f implements InterfaceC0000a, Consumer {

    /* JADX INFO: renamed from: a */
    public final Context f3761a;

    /* JADX INFO: renamed from: c */
    public C1372j f3763c;

    /* JADX INFO: renamed from: b */
    public final ReentrantLock f3762b = new ReentrantLock();

    /* JADX INFO: renamed from: d */
    public final LinkedHashSet f3764d = new LinkedHashSet();

    public C1417f(Context context) {
        this.f3761a = context;
    }

    @Override // p000A.InterfaceC0000a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void accept(WindowLayoutInfo windowLayoutInfo) {
        AbstractC0011i.m26e(windowLayoutInfo, "value");
        ReentrantLock reentrantLock = this.f3762b;
        reentrantLock.lock();
        try {
            this.f3763c = AbstractC1416e.m3067b(this.f3761a, windowLayoutInfo);
            Iterator it = this.f3764d.iterator();
            while (it.hasNext()) {
                ((InterfaceC0000a) it.next()).accept(this.f3763c);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m3070b(C0666m c0666m) {
        ReentrantLock reentrantLock = this.f3762b;
        reentrantLock.lock();
        try {
            C1372j c1372j = this.f3763c;
            if (c1372j != null) {
                c0666m.accept(c1372j);
            }
            this.f3764d.add(c0666m);
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m3071c() {
        return this.f3764d.isEmpty();
    }

    /* JADX INFO: renamed from: d */
    public final void m3072d(C0666m c0666m) {
        ReentrantLock reentrantLock = this.f3762b;
        reentrantLock.lock();
        try {
            this.f3764d.remove(c0666m);
        } finally {
            reentrantLock.unlock();
        }
    }
}
