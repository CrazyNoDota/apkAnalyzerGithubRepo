package Z;

import android.os.Parcel;
import android.util.SparseIntArray;
import k.d0;
import o.C0609b;

/* JADX INFO: loaded from: classes.dex */
public final class b extends a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SparseIntArray f2031d;
    public final Parcel e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f2032f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f2033g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f2034h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2035i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2036j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f2037k;

    public b(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new C0609b(), new C0609b(), new C0609b());
    }

    @Override // Z.a
    public final b a() {
        Parcel parcel = this.e;
        int iDataPosition = parcel.dataPosition();
        int i3 = this.f2036j;
        if (i3 == this.f2032f) {
            i3 = this.f2033g;
        }
        return new b(parcel, iDataPosition, i3, d0.c(new StringBuilder(), this.f2034h, "  "), this.f2028a, this.f2029b, this.f2030c);
    }

    @Override // Z.a
    public final boolean e(int i3) {
        while (this.f2036j < this.f2033g) {
            int i4 = this.f2037k;
            if (i4 == i3) {
                return true;
            }
            if (String.valueOf(i4).compareTo(String.valueOf(i3)) > 0) {
                return false;
            }
            int i5 = this.f2036j;
            Parcel parcel = this.e;
            parcel.setDataPosition(i5);
            int i6 = parcel.readInt();
            this.f2037k = parcel.readInt();
            this.f2036j += i6;
        }
        return this.f2037k == i3;
    }

    @Override // Z.a
    public final void h(int i3) {
        int i4 = this.f2035i;
        SparseIntArray sparseIntArray = this.f2031d;
        Parcel parcel = this.e;
        if (i4 >= 0) {
            int i5 = sparseIntArray.get(i4);
            int iDataPosition = parcel.dataPosition();
            parcel.setDataPosition(i5);
            parcel.writeInt(iDataPosition - i5);
            parcel.setDataPosition(iDataPosition);
        }
        this.f2035i = i3;
        sparseIntArray.put(i3, parcel.dataPosition());
        parcel.writeInt(0);
        parcel.writeInt(i3);
    }

    public b(Parcel parcel, int i3, int i4, String str, C0609b c0609b, C0609b c0609b2, C0609b c0609b3) {
        super(c0609b, c0609b2, c0609b3);
        this.f2031d = new SparseIntArray();
        this.f2035i = -1;
        this.f2037k = -1;
        this.e = parcel;
        this.f2032f = i3;
        this.f2033g = i4;
        this.f2036j = i3;
        this.f2034h = str;
    }
}
