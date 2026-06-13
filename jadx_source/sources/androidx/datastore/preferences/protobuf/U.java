package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
public final class U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC0157v f2432a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2433b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object[] f2434c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2435d;

    public U(AbstractC0157v abstractC0157v, String str, Object[] objArr) {
        this.f2432a = abstractC0157v;
        this.f2433b = str;
        this.f2434c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f2435d = cCharAt;
            return;
        }
        int i3 = cCharAt & 8191;
        int i4 = 1;
        int i5 = 13;
        while (true) {
            int i6 = i4 + 1;
            char cCharAt2 = str.charAt(i4);
            if (cCharAt2 < 55296) {
                this.f2435d = i3 | (cCharAt2 << i5);
                return;
            } else {
                i3 |= (cCharAt2 & 8191) << i5;
                i5 += 13;
                i4 = i6;
            }
        }
    }

    public final AbstractC0137a a() {
        return this.f2432a;
    }

    public final Object[] b() {
        return this.f2434c;
    }

    public final String c() {
        return this.f2433b;
    }

    public final int d() {
        int i3 = this.f2435d;
        if ((i3 & 1) != 0) {
            return 1;
        }
        return (i3 & 4) == 4 ? 3 : 2;
    }
}
