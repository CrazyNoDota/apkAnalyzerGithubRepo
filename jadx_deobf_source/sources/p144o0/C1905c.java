package p144o0;

import p128k.AbstractC1664d0;

/* JADX INFO: renamed from: o0.c */
/* JADX INFO: loaded from: classes.dex */
public final class C1905c {

    /* JADX INFO: renamed from: a */
    public final String f5315a;

    public C1905c(String str) {
        if (str == null) {
            throw new NullPointerException("name is null");
        }
        this.f5315a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1905c)) {
            return false;
        }
        return this.f5315a.equals(((C1905c) obj).f5315a);
    }

    public final int hashCode() {
        return this.f5315a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return AbstractC1664d0.m3553c(new StringBuilder("Encoding{name=\""), this.f5315a, "\"}");
    }
}
