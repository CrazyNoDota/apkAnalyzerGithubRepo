package R2;

import q2.AbstractC0644c;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f1603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1604b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1605c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f1606d;
    public final boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public q f1607f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public q f1608g;

    public q() {
        this.f1603a = new byte[8192];
        this.e = true;
        this.f1606d = false;
    }

    public final q a() {
        q qVar = this.f1607f;
        if (qVar == this) {
            qVar = null;
        }
        q qVar2 = this.f1608g;
        A2.i.b(qVar2);
        qVar2.f1607f = this.f1607f;
        q qVar3 = this.f1607f;
        A2.i.b(qVar3);
        qVar3.f1608g = this.f1608g;
        this.f1607f = null;
        this.f1608g = null;
        return qVar;
    }

    public final void b(q qVar) {
        A2.i.e(qVar, "segment");
        qVar.f1608g = this;
        qVar.f1607f = this.f1607f;
        q qVar2 = this.f1607f;
        A2.i.b(qVar2);
        qVar2.f1608g = qVar;
        this.f1607f = qVar;
    }

    public final q c() {
        this.f1606d = true;
        return new q(this.f1603a, this.f1604b, this.f1605c, true);
    }

    public final void d(q qVar, int i3) {
        A2.i.e(qVar, "sink");
        if (!qVar.e) {
            throw new IllegalStateException("only owner can write");
        }
        int i4 = qVar.f1605c;
        int i5 = i4 + i3;
        byte[] bArr = qVar.f1603a;
        if (i5 > 8192) {
            if (qVar.f1606d) {
                throw new IllegalArgumentException();
            }
            int i6 = qVar.f1604b;
            if (i5 - i6 > 8192) {
                throw new IllegalArgumentException();
            }
            AbstractC0644c.K0(0, i6, i4, bArr, bArr);
            qVar.f1605c -= qVar.f1604b;
            qVar.f1604b = 0;
        }
        int i7 = qVar.f1605c;
        int i8 = this.f1604b;
        AbstractC0644c.K0(i7, i8, i8 + i3, this.f1603a, bArr);
        qVar.f1605c += i3;
        this.f1604b += i3;
    }

    public q(byte[] bArr, int i3, int i4, boolean z3) {
        A2.i.e(bArr, "data");
        this.f1603a = bArr;
        this.f1604b = i3;
        this.f1605c = i4;
        this.f1606d = z3;
        this.e = false;
    }
}
