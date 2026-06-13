package p089Z;

import android.os.Parcel;
import android.util.SparseIntArray;
import p128k.AbstractC1664d0;
import p143o.C1892b;

/* JADX INFO: renamed from: Z.b */
/* JADX INFO: loaded from: classes.dex */
public final class C0865b extends AbstractC0864a {

    /* JADX INFO: renamed from: d */
    public final SparseIntArray f2129d;

    /* JADX INFO: renamed from: e */
    public final Parcel f2130e;

    /* JADX INFO: renamed from: f */
    public final int f2131f;

    /* JADX INFO: renamed from: g */
    public final int f2132g;

    /* JADX INFO: renamed from: h */
    public final String f2133h;

    /* JADX INFO: renamed from: i */
    public int f2134i;

    /* JADX INFO: renamed from: j */
    public int f2135j;

    /* JADX INFO: renamed from: k */
    public int f2136k;

    public C0865b(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new C1892b(), new C1892b(), new C1892b());
    }

    @Override // p089Z.AbstractC0864a
    /* JADX INFO: renamed from: a */
    public final C0865b mo1558a() {
        Parcel parcel = this.f2130e;
        int iDataPosition = parcel.dataPosition();
        int i3 = this.f2135j;
        if (i3 == this.f2131f) {
            i3 = this.f2132g;
        }
        return new C0865b(parcel, iDataPosition, i3, AbstractC1664d0.m3553c(new StringBuilder(), this.f2133h, "  "), this.f2126a, this.f2127b, this.f2128c);
    }

    @Override // p089Z.AbstractC0864a
    /* JADX INFO: renamed from: e */
    public final boolean mo1562e(int i3) {
        while (this.f2135j < this.f2132g) {
            int i4 = this.f2136k;
            if (i4 == i3) {
                return true;
            }
            if (String.valueOf(i4).compareTo(String.valueOf(i3)) > 0) {
                return false;
            }
            int i5 = this.f2135j;
            Parcel parcel = this.f2130e;
            parcel.setDataPosition(i5);
            int i6 = parcel.readInt();
            this.f2136k = parcel.readInt();
            this.f2135j += i6;
        }
        return this.f2136k == i3;
    }

    @Override // p089Z.AbstractC0864a
    /* JADX INFO: renamed from: h */
    public final void mo1565h(int i3) {
        int i4 = this.f2134i;
        SparseIntArray sparseIntArray = this.f2129d;
        Parcel parcel = this.f2130e;
        if (i4 >= 0) {
            int i5 = sparseIntArray.get(i4);
            int iDataPosition = parcel.dataPosition();
            parcel.setDataPosition(i5);
            parcel.writeInt(iDataPosition - i5);
            parcel.setDataPosition(iDataPosition);
        }
        this.f2134i = i3;
        sparseIntArray.put(i3, parcel.dataPosition());
        parcel.writeInt(0);
        parcel.writeInt(i3);
    }

    public C0865b(Parcel parcel, int i3, int i4, String str, C1892b c1892b, C1892b c1892b2, C1892b c1892b3) {
        super(c1892b, c1892b2, c1892b3);
        this.f2129d = new SparseIntArray();
        this.f2134i = -1;
        this.f2136k = -1;
        this.f2130e = parcel;
        this.f2131f = i3;
        this.f2132g = i4;
        this.f2135j = i3;
        this.f2133h = str;
    }
}
