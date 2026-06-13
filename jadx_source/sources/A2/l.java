package A2;

import I2.C0065v;

/* JADX INFO: loaded from: classes.dex */
public final class l extends m implements F2.c, z2.l {
    @Override // A2.c
    public final F2.a b() {
        r.f23a.getClass();
        return this;
    }

    public final void f() {
        if (this.f18l) {
            throw new UnsupportedOperationException("Kotlin reflection is not yet supported for synthetic Java properties");
        }
        F2.a aVarE = e();
        if (aVarE == this) {
            throw new C0065v("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
        }
        ((l) ((F2.c) aVarE)).f();
    }

    @Override // z2.l
    public final Object j(Object obj) {
        f();
        throw null;
    }
}
