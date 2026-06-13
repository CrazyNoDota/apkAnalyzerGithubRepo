package i0;

import A2.i;
import R1.m;
import android.content.Context;
import androidx.window.extensions.core.util.function.Consumer;
import androidx.window.extensions.layout.WindowLayoutInfo;
import g0.C0329j;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public final class f implements A.a, Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f3600a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C0329j f3602c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ReentrantLock f3601b = new ReentrantLock();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashSet f3603d = new LinkedHashSet();

    public f(Context context) {
        this.f3600a = context;
    }

    @Override // A.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void accept(WindowLayoutInfo windowLayoutInfo) {
        i.e(windowLayoutInfo, "value");
        ReentrantLock reentrantLock = this.f3601b;
        reentrantLock.lock();
        try {
            this.f3602c = e.b(this.f3600a, windowLayoutInfo);
            Iterator it = this.f3603d.iterator();
            while (it.hasNext()) {
                ((A.a) it.next()).accept(this.f3602c);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void b(m mVar) {
        ReentrantLock reentrantLock = this.f3601b;
        reentrantLock.lock();
        try {
            C0329j c0329j = this.f3602c;
            if (c0329j != null) {
                mVar.accept(c0329j);
            }
            this.f3603d.add(mVar);
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final boolean c() {
        return this.f3603d.isEmpty();
    }

    public final void d(m mVar) {
        ReentrantLock reentrantLock = this.f3601b;
        reentrantLock.lock();
        try {
            this.f3603d.remove(mVar);
        } finally {
            reentrantLock.unlock();
        }
    }
}
