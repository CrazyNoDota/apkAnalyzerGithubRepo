package com.google.crypto.tink.shaded.protobuf;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class H extends I {
    @Override // com.google.crypto.tink.shaded.protobuf.I
    public final void a(long j3, Object obj) {
        ((AbstractC0273b) ((InterfaceC0296z) o0.f3235c.i(j3, obj))).f3180f = false;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.I
    public final void b(long j3, Object obj, Object obj2) {
        n0 n0Var = o0.f3235c;
        InterfaceC0296z interfaceC0296zD = (InterfaceC0296z) n0Var.i(j3, obj);
        InterfaceC0296z interfaceC0296z = (InterfaceC0296z) n0Var.i(j3, obj2);
        int size = interfaceC0296zD.size();
        int size2 = interfaceC0296z.size();
        if (size > 0 && size2 > 0) {
            if (!((AbstractC0273b) interfaceC0296zD).f3180f) {
                interfaceC0296zD = interfaceC0296zD.d(size2 + size);
            }
            interfaceC0296zD.addAll(interfaceC0296z);
        }
        if (size > 0) {
            interfaceC0296z = interfaceC0296zD;
        }
        o0.v(j3, obj, interfaceC0296z);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.I
    public final List c(long j3, Object obj) {
        InterfaceC0296z interfaceC0296z = (InterfaceC0296z) o0.f3235c.i(j3, obj);
        if (((AbstractC0273b) interfaceC0296z).f3180f) {
            return interfaceC0296z;
        }
        int size = interfaceC0296z.size();
        InterfaceC0296z interfaceC0296zD = interfaceC0296z.d(size == 0 ? 10 : size * 2);
        o0.v(j3, obj, interfaceC0296zD);
        return interfaceC0296zD;
    }
}
