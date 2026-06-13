package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.K */
/* JADX INFO: loaded from: classes.dex */
public final class C1244K implements InterfaceC1249P {

    /* JADX INFO: renamed from: a */
    public InterfaceC1249P[] f3288a;

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC1249P
    /* JADX INFO: renamed from: a */
    public final boolean mo2650a(Class cls) {
        for (InterfaceC1249P interfaceC1249P : this.f3288a) {
            if (interfaceC1249P.mo2650a(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC1249P
    /* JADX INFO: renamed from: b */
    public final C1262b0 mo2651b(Class cls) {
        for (InterfaceC1249P interfaceC1249P : this.f3288a) {
            if (interfaceC1249P.mo2650a(cls)) {
                return interfaceC1249P.mo2651b(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }
}
