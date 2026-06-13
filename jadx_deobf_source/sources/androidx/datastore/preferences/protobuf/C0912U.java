package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.U */
/* JADX INFO: loaded from: classes.dex */
public final class C0912U {

    /* JADX INFO: renamed from: a */
    public final AbstractC0957v f2551a;

    /* JADX INFO: renamed from: b */
    public final String f2552b;

    /* JADX INFO: renamed from: c */
    public final Object[] f2553c;

    /* JADX INFO: renamed from: d */
    public final int f2554d;

    public C0912U(AbstractC0957v abstractC0957v, String str, Object[] objArr) {
        this.f2551a = abstractC0957v;
        this.f2552b = str;
        this.f2553c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f2554d = cCharAt;
            return;
        }
        int i3 = cCharAt & 8191;
        int i4 = 1;
        int i5 = 13;
        while (true) {
            int i6 = i4 + 1;
            char cCharAt2 = str.charAt(i4);
            if (cCharAt2 < 55296) {
                this.f2554d = i3 | (cCharAt2 << i5);
                return;
            } else {
                i3 |= (cCharAt2 & 8191) << i5;
                i5 += 13;
                i4 = i6;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC0918a m1870a() {
        return this.f2551a;
    }

    /* JADX INFO: renamed from: b */
    public final Object[] m1871b() {
        return this.f2553c;
    }

    /* JADX INFO: renamed from: c */
    public final String m1872c() {
        return this.f2552b;
    }

    /* JADX INFO: renamed from: d */
    public final int m1873d() {
        int i3 = this.f2554d;
        if ((i3 & 1) != 0) {
            return 1;
        }
        return (i3 & 4) == 4 ? 3 : 2;
    }
}
