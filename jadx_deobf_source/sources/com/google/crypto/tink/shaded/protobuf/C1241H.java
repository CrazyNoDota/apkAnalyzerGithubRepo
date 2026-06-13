package com.google.crypto.tink.shaded.protobuf;

import java.util.List;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.H */
/* JADX INFO: loaded from: classes.dex */
public final class C1241H extends AbstractC1242I {
    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1242I
    /* JADX INFO: renamed from: a */
    public final void mo2645a(long j3, Object obj) {
        ((AbstractC1261b) ((InterfaceC1302z) AbstractC1288o0.f3381c.m2879i(j3, obj))).f3323f = false;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1242I
    /* JADX INFO: renamed from: b */
    public final void mo2646b(long j3, Object obj, Object obj2) {
        AbstractC1286n0 abstractC1286n0 = AbstractC1288o0.f3381c;
        InterfaceC1302z interfaceC1302zMo2641d = (InterfaceC1302z) abstractC1286n0.m2879i(j3, obj);
        InterfaceC1302z interfaceC1302z = (InterfaceC1302z) abstractC1286n0.m2879i(j3, obj2);
        int size = interfaceC1302zMo2641d.size();
        int size2 = interfaceC1302z.size();
        if (size > 0 && size2 > 0) {
            if (!((AbstractC1261b) interfaceC1302zMo2641d).f3323f) {
                interfaceC1302zMo2641d = interfaceC1302zMo2641d.mo2641d(size2 + size);
            }
            interfaceC1302zMo2641d.addAll(interfaceC1302z);
        }
        if (size > 0) {
            interfaceC1302z = interfaceC1302zMo2641d;
        }
        AbstractC1288o0.m2906v(j3, obj, interfaceC1302z);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1242I
    /* JADX INFO: renamed from: c */
    public final List mo2647c(long j3, Object obj) {
        InterfaceC1302z interfaceC1302z = (InterfaceC1302z) AbstractC1288o0.f3381c.m2879i(j3, obj);
        if (((AbstractC1261b) interfaceC1302z).f3323f) {
            return interfaceC1302z;
        }
        int size = interfaceC1302z.size();
        InterfaceC1302z interfaceC1302zMo2641d = interfaceC1302z.mo2641d(size == 0 ? 10 : size * 2);
        AbstractC1288o0.m2906v(j3, obj, interfaceC1302zMo2641d);
        return interfaceC1302zMo2641d;
    }
}
