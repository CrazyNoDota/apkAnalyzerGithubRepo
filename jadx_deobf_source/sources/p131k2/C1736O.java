package p131k2;

import p003A2.AbstractC0011i;

/* JADX INFO: renamed from: k2.O */
/* JADX INFO: loaded from: classes.dex */
public final class C1736O {

    /* JADX INFO: renamed from: a */
    public final String f4799a;

    /* JADX INFO: renamed from: b */
    public final EnumC1734M f4800b;

    public C1736O(String str, EnumC1734M enumC1734M) {
        this.f4799a = str;
        this.f4800b = enumC1734M;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1736O)) {
            return false;
        }
        C1736O c1736o = (C1736O) obj;
        return AbstractC0011i.m22a(this.f4799a, c1736o.f4799a) && this.f4800b == c1736o.f4800b;
    }

    public final int hashCode() {
        String str = this.f4799a;
        return this.f4800b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return "StringListResult(jsonEncodedValue=" + this.f4799a + ", type=" + this.f4800b + ")";
    }
}
