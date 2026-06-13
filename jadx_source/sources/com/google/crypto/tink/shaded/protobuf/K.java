package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: loaded from: classes.dex */
public final class K implements P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public P[] f3146a;

    @Override // com.google.crypto.tink.shaded.protobuf.P
    public final boolean a(Class cls) {
        for (P p3 : this.f3146a) {
            if (p3.a(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.P
    public final b0 b(Class cls) {
        for (P p3 : this.f3146a) {
            if (p3.a(cls)) {
                return p3.b(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }
}
