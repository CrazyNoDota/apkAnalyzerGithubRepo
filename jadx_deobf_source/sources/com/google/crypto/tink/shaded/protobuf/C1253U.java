package com.google.crypto.tink.shaded.protobuf;

import androidx.datastore.preferences.protobuf.C0936j;
import p003A2.AbstractC0010h;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.U */
/* JADX INFO: loaded from: classes.dex */
public final class C1253U implements InterfaceC1264c0 {

    /* JADX INFO: renamed from: a */
    public final AbstractC1259a f3312a;

    /* JADX INFO: renamed from: b */
    public final C1272g0 f3313b;

    /* JADX INFO: renamed from: c */
    public final C1289p f3314c;

    public C1253U(C1272g0 c1272g0, C1289p c1289p, AbstractC1259a abstractC1259a) {
        this.f3313b = c1272g0;
        c1289p.getClass();
        this.f3314c = c1289p;
        this.f3312a = abstractC1259a;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC1264c0
    /* JADX INFO: renamed from: a */
    public final boolean mo2711a(Object obj) {
        this.f3314c.getClass();
        AbstractC0010h.m20o(obj);
        throw null;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC1264c0
    /* JADX INFO: renamed from: b */
    public final void mo2712b(Object obj, Object obj2) {
        AbstractC1266d0.m2749B(this.f3313b, obj, obj2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC1264c0
    /* JADX INFO: renamed from: c */
    public final Object mo2713c() {
        AbstractC1259a abstractC1259a = this.f3312a;
        return abstractC1259a instanceof AbstractC1299w ? ((AbstractC1299w) abstractC1259a).m2935s() : abstractC1259a.mo2737d().m2917c();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC1264c0
    /* JADX INFO: renamed from: d */
    public final void mo2714d(Object obj) {
        this.f3313b.getClass();
        C1272g0.m2806b(obj);
        this.f3314c.getClass();
        AbstractC0010h.m20o(obj);
        throw null;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC1264c0
    /* JADX INFO: renamed from: e */
    public final int mo2715e(AbstractC1299w abstractC1299w) {
        this.f3313b.getClass();
        C1270f0 c1270f0 = abstractC1299w.unknownFields;
        int i3 = c1270f0.f3342d;
        if (i3 != -1) {
            return i3;
        }
        int iM2831O = 0;
        for (int i4 = 0; i4 < c1270f0.f3339a; i4++) {
            int i5 = c1270f0.f3340b[i4] >>> 3;
            iM2831O += C1281l.m2831O(3, (AbstractC1275i) c1270f0.f3341c[i4]) + C1281l.m2849g0(2, i5) + (C1281l.m2848f0(1) * 2);
        }
        c1270f0.f3342d = iM2831O;
        return iM2831O;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC1264c0
    /* JADX INFO: renamed from: f */
    public final boolean mo2716f(AbstractC1299w abstractC1299w, Object obj) {
        this.f3313b.getClass();
        return abstractC1299w.unknownFields.equals(((AbstractC1299w) obj).unknownFields);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC1264c0
    /* JADX INFO: renamed from: g */
    public final void mo2717g(Object obj, byte[] bArr, int i3, int i4, C1265d c1265d) {
        AbstractC1299w abstractC1299w = (AbstractC1299w) obj;
        if (abstractC1299w.unknownFields == C1270f0.f3338f) {
            abstractC1299w.unknownFields = C1270f0.m2796c();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC1264c0
    /* JADX INFO: renamed from: h */
    public final void mo2718h(Object obj, C1245L c1245l) {
        this.f3314c.getClass();
        AbstractC0010h.m20o(obj);
        throw null;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC1264c0
    /* JADX INFO: renamed from: i */
    public final int mo2719i(AbstractC1299w abstractC1299w) {
        this.f3313b.getClass();
        return abstractC1299w.unknownFields.hashCode();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC1264c0
    /* JADX INFO: renamed from: j */
    public final void mo2720j(Object obj, C0936j c0936j, C1287o c1287o) {
        this.f3313b.getClass();
        C1272g0.m2805a(obj);
        this.f3314c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }
}
