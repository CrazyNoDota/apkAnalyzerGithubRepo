package j0;

import R1.m;
import android.app.Activity;
import android.content.Context;
import android.os.IBinder;
import android.view.Window;
import android.view.WindowManager;
import b0.o;
import g0.C0329j;
import h0.InterfaceC0342a;
import io.flutter.plugin.platform.A;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.ReentrantLock;
import p2.C0638h;
import q2.l;

/* JADX INFO: loaded from: classes.dex */
public final class k implements InterfaceC0342a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile k f4219c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ReentrantLock f4220d = new ReentrantLock();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f4221a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArrayList f4222b = new CopyOnWriteArrayList();

    public k(i iVar) {
        this.f4221a = iVar;
        if (iVar != null) {
            iVar.h(new o(6, this));
        }
    }

    @Override // h0.InterfaceC0342a
    public final void a(m mVar) {
        synchronized (f4220d) {
            try {
                if (this.f4221a == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                for (j jVar : this.f4222b) {
                    if (jVar.f4217b == mVar) {
                        arrayList.add(jVar);
                    }
                }
                this.f4222b.removeAll(arrayList);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Activity activity = ((j) it.next()).f4216a;
                    CopyOnWriteArrayList copyOnWriteArrayList = this.f4222b;
                    if (copyOnWriteArrayList == null || !copyOnWriteArrayList.isEmpty()) {
                        Iterator it2 = copyOnWriteArrayList.iterator();
                        while (it2.hasNext()) {
                            if (((j) it2.next()).f4216a.equals(activity)) {
                                break;
                            }
                        }
                    }
                    i iVar = this.f4221a;
                    if (iVar != null) {
                        iVar.f(activity);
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
    @Override // h0.InterfaceC0342a
    public final void b(Context context, R.d dVar, m mVar) {
        Object next;
        WindowManager.LayoutParams attributes;
        C0638h c0638h = null;
        iBinder = null;
        IBinder iBinder = null;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        l lVar = l.f5286f;
        if (activity != null) {
            ReentrantLock reentrantLock = f4220d;
            reentrantLock.lock();
            try {
                i iVar = this.f4221a;
                if (iVar == null) {
                    mVar.accept(new C0329j(lVar));
                    return;
                }
                CopyOnWriteArrayList copyOnWriteArrayList = this.f4222b;
                boolean z3 = false;
                if (copyOnWriteArrayList == null || !copyOnWriteArrayList.isEmpty()) {
                    Iterator it = copyOnWriteArrayList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        } else if (((j) it.next()).f4216a.equals(activity)) {
                            z3 = true;
                            break;
                        }
                    }
                }
                j jVar = new j(activity, dVar, mVar);
                copyOnWriteArrayList.add(jVar);
                if (z3) {
                    Iterator it2 = copyOnWriteArrayList.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        } else {
                            next = it2.next();
                            if (activity.equals(((j) next).f4216a)) {
                                break;
                            }
                        }
                    }
                    j jVar2 = (j) next;
                    C0329j c0329j = jVar2 != null ? jVar2.f4218c : null;
                    if (c0329j != null) {
                        jVar.f4218c = c0329j;
                        jVar.f4217b.accept(c0329j);
                    }
                } else {
                    Window window = activity.getWindow();
                    if (window != null && (attributes = window.getAttributes()) != null) {
                        iBinder = attributes.token;
                    }
                    if (iBinder != null) {
                        iVar.g(iBinder, activity);
                    } else {
                        activity.getWindow().getDecorView().addOnAttachStateChangeListener(new A(iVar, activity));
                    }
                }
                reentrantLock.unlock();
                c0638h = C0638h.f5170a;
            } finally {
                reentrantLock.unlock();
            }
        }
        if (c0638h == null) {
            mVar.accept(new C0329j(lVar));
        }
    }
}
