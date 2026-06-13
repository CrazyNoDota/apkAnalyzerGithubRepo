package G0;

import a.AbstractC0119a;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class b extends H0.a {
    public static final Parcelable.Creator<b> CREATOR = new D0.j(9);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f350b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f351c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f352d;
    public final int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f353f;

    public b(g gVar, boolean z3, boolean z4, int[] iArr, int i3, int[] iArr2) {
        this.f349a = gVar;
        this.f350b = z3;
        this.f351c = z4;
        this.f352d = iArr;
        this.e = i3;
        this.f353f = iArr2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iG0 = AbstractC0119a.G0(parcel, 20293);
        AbstractC0119a.C0(parcel, 1, this.f349a, i3);
        AbstractC0119a.J0(parcel, 2, 4);
        parcel.writeInt(this.f350b ? 1 : 0);
        AbstractC0119a.J0(parcel, 3, 4);
        parcel.writeInt(this.f351c ? 1 : 0);
        int[] iArr = this.f352d;
        if (iArr != null) {
            int iG02 = AbstractC0119a.G0(parcel, 4);
            parcel.writeIntArray(iArr);
            AbstractC0119a.I0(parcel, iG02);
        }
        AbstractC0119a.J0(parcel, 5, 4);
        parcel.writeInt(this.e);
        int[] iArr2 = this.f353f;
        if (iArr2 != null) {
            int iG03 = AbstractC0119a.G0(parcel, 6);
            parcel.writeIntArray(iArr2);
            AbstractC0119a.I0(parcel, iG03);
        }
        AbstractC0119a.I0(parcel, iG0);
    }
}
