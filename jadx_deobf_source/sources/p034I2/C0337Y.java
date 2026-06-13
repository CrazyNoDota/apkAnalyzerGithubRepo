package p034I2;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: I2.Y */
/* JADX INFO: loaded from: classes.dex */
public final class C0337Y implements InterfaceC0326M {

    /* JADX INFO: renamed from: g */
    public static final AtomicIntegerFieldUpdater f722g = AtomicIntegerFieldUpdater.newUpdater(C0337Y.class, "_isCompleting");

    /* JADX INFO: renamed from: h */
    public static final AtomicReferenceFieldUpdater f723h = AtomicReferenceFieldUpdater.newUpdater(C0337Y.class, Object.class, "_rootCause");

    /* JADX INFO: renamed from: i */
    public static final AtomicReferenceFieldUpdater f724i = AtomicReferenceFieldUpdater.newUpdater(C0337Y.class, Object.class, "_exceptionsHolder");
    private volatile Object _exceptionsHolder;
    private volatile int _isCompleting = 0;
    private volatile Object _rootCause;

    /* JADX INFO: renamed from: f */
    public final C0342b0 f725f;

    public C0337Y(C0342b0 c0342b0, Throwable th) {
        this.f725f = c0342b0;
        this._rootCause = th;
    }

    /* JADX INFO: renamed from: a */
    public final void m797a(Throwable th) {
        Throwable thM798c = m798c();
        if (thM798c == null) {
            f723h.set(this, th);
            return;
        }
        if (th == thM798c) {
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f724i;
        Object obj = atomicReferenceFieldUpdater.get(this);
        if (obj == null) {
            atomicReferenceFieldUpdater.set(this, th);
            return;
        }
        if (!(obj instanceof Throwable)) {
            if (obj instanceof ArrayList) {
                ((ArrayList) obj).add(th);
                return;
            } else {
                throw new IllegalStateException(("State is " + obj).toString());
            }
        }
        if (th == obj) {
            return;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(th);
        atomicReferenceFieldUpdater.set(this, arrayList);
    }

    @Override // p034I2.InterfaceC0326M
    /* JADX INFO: renamed from: b */
    public final boolean mo779b() {
        return m798c() == null;
    }

    /* JADX INFO: renamed from: c */
    public final Throwable m798c() {
        return (Throwable) f723h.get(this);
    }

    /* JADX INFO: renamed from: d */
    public final boolean m799d() {
        return m798c() != null;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m800e() {
        return f722g.get(this) != 0;
    }

    @Override // p034I2.InterfaceC0326M
    /* JADX INFO: renamed from: f */
    public final C0342b0 mo780f() {
        return this.f725f;
    }

    /* JADX INFO: renamed from: g */
    public final ArrayList m801g(Throwable th) {
        ArrayList arrayList;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f724i;
        Object obj = atomicReferenceFieldUpdater.get(this);
        if (obj == null) {
            arrayList = new ArrayList(4);
        } else if (obj instanceof Throwable) {
            ArrayList arrayList2 = new ArrayList(4);
            arrayList2.add(obj);
            arrayList = arrayList2;
        } else {
            if (!(obj instanceof ArrayList)) {
                throw new IllegalStateException(("State is " + obj).toString());
            }
            arrayList = (ArrayList) obj;
        }
        Throwable thM798c = m798c();
        if (thM798c != null) {
            arrayList.add(0, thM798c);
        }
        if (th != null && !th.equals(thM798c)) {
            arrayList.add(th);
        }
        atomicReferenceFieldUpdater.set(this, AbstractC0374w.f774g);
        return arrayList;
    }

    public final String toString() {
        return "Finishing[cancelling=" + m799d() + ", completing=" + m800e() + ", rootCause=" + m798c() + ", exceptions=" + f724i.get(this) + ", list=" + this.f725f + ']';
    }
}
