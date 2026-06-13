package p019E2;

import java.util.Iterator;
import p007B2.InterfaceC0076a;

/* JADX INFO: renamed from: E2.a */
/* JADX INFO: loaded from: classes.dex */
public class C0162a implements Iterable, InterfaceC0076a {

    /* JADX INFO: renamed from: f */
    public final int f266f;

    /* JADX INFO: renamed from: g */
    public final int f267g;

    /* JADX INFO: renamed from: h */
    public final int f268h;

    public C0162a(int i3, int i4, int i5) {
        if (i5 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i5 == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.f266f = i3;
        if (i5 > 0) {
            if (i3 < i4) {
                int i6 = i4 % i5;
                int i7 = i3 % i5;
                int i8 = ((i6 < 0 ? i6 + i5 : i6) - (i7 < 0 ? i7 + i5 : i7)) % i5;
                i4 -= i8 < 0 ? i8 + i5 : i8;
            }
        } else {
            if (i5 >= 0) {
                throw new IllegalArgumentException("Step is zero.");
            }
            if (i3 > i4) {
                int i9 = -i5;
                int i10 = i3 % i9;
                int i11 = i4 % i9;
                int i12 = ((i10 < 0 ? i10 + i9 : i10) - (i11 < 0 ? i11 + i9 : i11)) % i9;
                i4 += i12 < 0 ? i12 + i9 : i12;
            }
        }
        this.f267g = i4;
        this.f268h = i5;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C0162a) {
            if (!isEmpty() || !((C0162a) obj).isEmpty()) {
                C0162a c0162a = (C0162a) obj;
                if (this.f266f != c0162a.f266f || this.f267g != c0162a.f267g || this.f268h != c0162a.f268h) {
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.f266f * 31) + this.f267g) * 31) + this.f268h;
    }

    public boolean isEmpty() {
        int i3 = this.f268h;
        int i4 = this.f267g;
        int i5 = this.f266f;
        if (i3 > 0) {
            if (i5 <= i4) {
                return false;
            }
        } else if (i5 >= i4) {
            return false;
        }
        return true;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C0163b(this.f266f, this.f267g, this.f268h);
    }

    public String toString() {
        StringBuilder sb;
        int i3 = this.f267g;
        int i4 = this.f266f;
        int i5 = this.f268h;
        if (i5 > 0) {
            sb = new StringBuilder();
            sb.append(i4);
            sb.append("..");
            sb.append(i3);
            sb.append(" step ");
            sb.append(i5);
        } else {
            sb = new StringBuilder();
            sb.append(i4);
            sb.append(" downTo ");
            sb.append(i3);
            sb.append(" step ");
            sb.append(-i5);
        }
        return sb.toString();
    }
}
