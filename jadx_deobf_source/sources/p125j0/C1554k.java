package p125j0;

import android.app.Activity;
import android.content.Context;
import android.os.IBinder;
import android.view.Window;
import android.view.WindowManager;
import io.flutter.plugin.platform.ViewOnAttachStateChangeListenerC1475A;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.ReentrantLock;
import p064R.ExecutorC0636d;
import p066R1.C0666m;
import p096b0.C1022o;
import p113g0.C1372j;
import p117h0.InterfaceC1390a;
import p150p2.C1949h;
import p154q2.C1996l;

/* JADX INFO: renamed from: j0.k */
/* JADX INFO: loaded from: classes.dex */
public final class C1554k implements InterfaceC1390a {

    /* JADX INFO: renamed from: c */
    public static volatile C1554k f4417c;

    /* JADX INFO: renamed from: d */
    public static final ReentrantLock f4418d = new ReentrantLock();

    /* JADX INFO: renamed from: a */
    public final C1552i f4419a;

    /* JADX INFO: renamed from: b */
    public final CopyOnWriteArrayList f4420b = new CopyOnWriteArrayList();

    public C1554k(C1552i c1552i) {
        this.f4419a = c1552i;
        if (c1552i != null) {
            c1552i.m3323h(new C1022o(6, this));
        }
    }

    @Override // p117h0.InterfaceC1390a
    /* JADX INFO: renamed from: a */
    public final void mo3054a(C0666m c0666m) {
        synchronized (f4418d) {
            try {
                if (this.f4419a == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                for (C1553j c1553j : this.f4420b) {
                    if (c1553j.f4415b == c0666m) {
                        arrayList.add(c1553j);
                    }
                }
                this.f4420b.removeAll(arrayList);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Activity activity = ((C1553j) it.next()).f4414a;
                    CopyOnWriteArrayList copyOnWriteArrayList = this.f4420b;
                    if (copyOnWriteArrayList == null || !copyOnWriteArrayList.isEmpty()) {
                        Iterator it2 = copyOnWriteArrayList.iterator();
                        while (it2.hasNext()) {
                            if (((C1553j) it2.next()).f4414a.equals(activity)) {
                                break;
                            }
                        }
                    }
                    C1552i c1552i = this.f4419a;
                    if (c1552i != null) {
                        c1552i.m3321f(activity);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p117h0.InterfaceC1390a
    /* JADX INFO: renamed from: b */
    public final void mo3055b(Context context, ExecutorC0636d executorC0636d, C0666m c0666m) {
        Object next;
        WindowManager.LayoutParams attributes;
        C1949h c1949h = null;
        iBinder = null;
        IBinder iBinder = null;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        C1996l c1996l = C1996l.f5533f;
        if (activity != null) {
            ReentrantLock reentrantLock = f4418d;
            reentrantLock.lock();
            try {
                C1552i c1552i = this.f4419a;
                if (c1552i == null) {
                    c0666m.accept(new C1372j(c1996l));
                    return;
                }
                CopyOnWriteArrayList copyOnWriteArrayList = this.f4420b;
                boolean z3 = false;
                if (copyOnWriteArrayList == null || !copyOnWriteArrayList.isEmpty()) {
                    Iterator it = copyOnWriteArrayList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        } else if (((C1553j) it.next()).f4414a.equals(activity)) {
                            z3 = true;
                            break;
                        }
                    }
                }
                C1553j c1553j = new C1553j(activity, executorC0636d, c0666m);
                copyOnWriteArrayList.add(c1553j);
                if (z3) {
                    Iterator it2 = copyOnWriteArrayList.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        } else {
                            next = it2.next();
                            if (activity.equals(((C1553j) next).f4414a)) {
                                break;
                            }
                        }
                    }
                    C1553j c1553j2 = (C1553j) next;
                    C1372j c1372j = c1553j2 != null ? c1553j2.f4416c : null;
                    if (c1372j != null) {
                        c1553j.f4416c = c1372j;
                        c1553j.f4415b.accept(c1372j);
                    }
                } else {
                    Window window = activity.getWindow();
                    if (window != null && (attributes = window.getAttributes()) != null) {
                        iBinder = attributes.token;
                    }
                    if (iBinder != null) {
                        c1552i.m3322g(iBinder, activity);
                    } else {
                        activity.getWindow().getDecorView().addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC1475A(c1552i, activity));
                    }
                }
                reentrantLock.unlock();
                c1949h = C1949h.f5410a;
            } finally {
                reentrantLock.unlock();
            }
        }
        if (c1949h == null) {
            c0666m.accept(new C1372j(c1996l));
        }
    }
}
