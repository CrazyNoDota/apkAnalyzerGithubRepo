package p044L2;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p003A2.AbstractC0011i;
import p034I2.C0349f;
import p048M2.AbstractC0519b;
import p048M2.AbstractC0520c;
import p048M2.AbstractC0529l;
import p048M2.C0525h;
import p048M2.InterfaceC0527j;
import p052N2.C0575w;
import p150p2.C1949h;
import p157r2.InterfaceC2042d;
import p157r2.InterfaceC2047i;

/* JADX INFO: renamed from: L2.q */
/* JADX INFO: loaded from: classes.dex */
public final class C0496q extends AbstractC0519b implements InterfaceC0483d, InterfaceC0484e, InterfaceC0527j {

    /* JADX INFO: renamed from: j */
    public static final AtomicReferenceFieldUpdater f1173j = AtomicReferenceFieldUpdater.newUpdater(C0496q.class, Object.class, "_state");
    private volatile Object _state;

    /* JADX INFO: renamed from: i */
    public int f1174i;

    public C0496q(Object obj) {
        this._state = obj;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m974a(Object obj, Object obj2) {
        int i3;
        AbstractC0520c[] abstractC0520cArr;
        C0575w c0575w;
        synchronized (this) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1173j;
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (obj != null && !AbstractC0011i.m22a(obj3, obj)) {
                return false;
            }
            if (AbstractC0011i.m22a(obj3, obj2)) {
                return true;
            }
            atomicReferenceFieldUpdater.set(this, obj2);
            int i4 = this.f1174i;
            if ((i4 & 1) != 0) {
                this.f1174i = i4 + 2;
                return true;
            }
            int i5 = i4 + 1;
            this.f1174i = i5;
            AbstractC0520c[] abstractC0520cArr2 = this.f1222f;
            while (true) {
                C0498s[] c0498sArr = (C0498s[]) abstractC0520cArr2;
                if (c0498sArr != null) {
                    for (C0498s c0498s : c0498sArr) {
                        if (c0498s != null) {
                            while (true) {
                                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = C0498s.f1177a;
                                Object obj4 = atomicReferenceFieldUpdater2.get(c0498s);
                                if (obj4 != null && obj4 != (c0575w = AbstractC0497r.f1176b)) {
                                    C0575w c0575w2 = AbstractC0497r.f1175a;
                                    if (obj4 != c0575w2) {
                                        while (!atomicReferenceFieldUpdater2.compareAndSet(c0498s, obj4, c0575w2)) {
                                            if (atomicReferenceFieldUpdater2.get(c0498s) != obj4) {
                                                break;
                                            }
                                        }
                                        ((C0349f) obj4).mo811m(C1949h.f5410a);
                                        break;
                                    }
                                    while (!atomicReferenceFieldUpdater2.compareAndSet(c0498s, obj4, c0575w)) {
                                        if (atomicReferenceFieldUpdater2.get(c0498s) != obj4) {
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                synchronized (this) {
                    i3 = this.f1174i;
                    if (i3 == i5) {
                        this.f1174i = i5 + 1;
                        return true;
                    }
                    abstractC0520cArr = this.f1222f;
                }
                abstractC0520cArr2 = abstractC0520cArr;
                i5 = i3;
            }
        }
    }

    @Override // p044L2.InterfaceC0484e
    /* JADX INFO: renamed from: b */
    public final Object mo903b(Object obj, InterfaceC2042d interfaceC2042d) {
        if (obj == null) {
            obj = AbstractC0529l.f1242a;
        }
        m974a(null, obj);
        return C1949h.f5410a;
    }

    @Override // p048M2.InterfaceC0527j
    /* JADX INFO: renamed from: d */
    public final InterfaceC0483d mo975d(InterfaceC2047i interfaceC2047i, int i3, int i4) {
        return ((((i3 < 0 || i3 >= 2) && i3 != -2) || i4 != 2) && !((i3 == 0 || i3 == -3) && i4 == 1)) ? new C0525h(this, interfaceC2047i, i3, i4) : this;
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
    @Override // p044L2.InterfaceC0483d
    /* JADX INFO: renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object mo384g(p044L2.InterfaceC0484e r18, p157r2.InterfaceC2042d r19) {
        /*
            Method dump skipped, instruction units count: 371
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p044L2.C0496q.mo384g(L2.e, r2.d):java.lang.Object");
    }
}
