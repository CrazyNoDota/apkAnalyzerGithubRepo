package L2;

import I2.C0050f;
import N2.w;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p2.C0638h;
import r2.InterfaceC0670d;
import r2.InterfaceC0675i;

/* JADX INFO: loaded from: classes.dex */
public final class q extends M2.b implements d, e, M2.j {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f1125j = AtomicReferenceFieldUpdater.newUpdater(q.class, Object.class, "_state");
    private volatile Object _state;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1126i;

    public q(Object obj) {
        this._state = obj;
    }

    public final boolean a(Object obj, Object obj2) {
        int i3;
        M2.c[] cVarArr;
        w wVar;
        synchronized (this) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1125j;
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (obj != null && !A2.i.a(obj3, obj)) {
                return false;
            }
            if (A2.i.a(obj3, obj2)) {
                return true;
            }
            atomicReferenceFieldUpdater.set(this, obj2);
            int i4 = this.f1126i;
            if ((i4 & 1) != 0) {
                this.f1126i = i4 + 2;
                return true;
            }
            int i5 = i4 + 1;
            this.f1126i = i5;
            M2.c[] cVarArr2 = this.f1172f;
            while (true) {
                s[] sVarArr = (s[]) cVarArr2;
                if (sVarArr != null) {
                    for (s sVar : sVarArr) {
                        if (sVar != null) {
                            while (true) {
                                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = s.f1129a;
                                Object obj4 = atomicReferenceFieldUpdater2.get(sVar);
                                if (obj4 != null && obj4 != (wVar = r.f1128b)) {
                                    w wVar2 = r.f1127a;
                                    if (obj4 != wVar2) {
                                        while (!atomicReferenceFieldUpdater2.compareAndSet(sVar, obj4, wVar2)) {
                                            if (atomicReferenceFieldUpdater2.get(sVar) != obj4) {
                                                break;
                                            }
                                        }
                                        ((C0050f) obj4).m(C0638h.f5170a);
                                        break;
                                    }
                                    while (!atomicReferenceFieldUpdater2.compareAndSet(sVar, obj4, wVar)) {
                                        if (atomicReferenceFieldUpdater2.get(sVar) != obj4) {
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                synchronized (this) {
                    i3 = this.f1126i;
                    if (i3 == i5) {
                        this.f1126i = i5 + 1;
                        return true;
                    }
                    cVarArr = this.f1172f;
                }
                cVarArr2 = cVarArr;
                i5 = i3;
            }
        }
    }

    @Override // L2.e
    public final Object b(Object obj, InterfaceC0670d interfaceC0670d) {
        if (obj == null) {
            obj = M2.l.f1192a;
        }
        a(null, obj);
        return C0638h.f5170a;
    }

    @Override // M2.j
    public final d d(InterfaceC0675i interfaceC0675i, int i3, int i4) {
        return ((((i3 < 0 || i3 >= 2) && i3 != -2) || i4 != 2) && !((i3 == 0 || i3 == -3) && i4 == 1)) ? new M2.h(this, interfaceC0675i, i3, i4) : this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x0150, code lost:
    
        if (r5 != r3) goto L83;
     */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d4 A[Catch: all -> 0x003f, TryCatch #2 {all -> 0x003f, blocks: (B:14:0x0039, B:50:0x00cc, B:52:0x00d4, B:55:0x00db, B:56:0x00e1, B:58:0x00e4, B:68:0x0105, B:71:0x0118, B:72:0x0130, B:78:0x0144, B:75:0x013b, B:77:0x0141, B:60:0x00ea, B:64:0x00f1, B:21:0x0054, B:24:0x005f, B:49:0x00bc), top: B:102:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e4 A[Catch: all -> 0x003f, TryCatch #2 {all -> 0x003f, blocks: (B:14:0x0039, B:50:0x00cc, B:52:0x00d4, B:55:0x00db, B:56:0x00e1, B:58:0x00e4, B:68:0x0105, B:71:0x0118, B:72:0x0130, B:78:0x0144, B:75:0x013b, B:77:0x0141, B:60:0x00ea, B:64:0x00f1, B:21:0x0054, B:24:0x005f, B:49:0x00bc), top: B:102:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0103 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0118 A[Catch: all -> 0x003f, TryCatch #2 {all -> 0x003f, blocks: (B:14:0x0039, B:50:0x00cc, B:52:0x00d4, B:55:0x00db, B:56:0x00e1, B:58:0x00e4, B:68:0x0105, B:71:0x0118, B:72:0x0130, B:78:0x0144, B:75:0x013b, B:77:0x0141, B:60:0x00ea, B:64:0x00f1, B:21:0x0054, B:24:0x005f, B:49:0x00bc), top: B:102:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x014f A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:70:0x0117 -> B:50:0x00cc). Please report as a decompilation issue!!! */
    @Override // L2.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(L2.e r18, r2.InterfaceC0670d r19) {
        /*
            Method dump skipped, instruction units count: 371
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: L2.q.g(L2.e, r2.d):java.lang.Object");
    }
}
