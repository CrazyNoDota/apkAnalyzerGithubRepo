package p024G0;

import android.os.Parcel;
import android.os.Parcelable;
import p013D0.C0139j;
import p028H0.AbstractC0247a;
import p091a.AbstractC0872a;

/* JADX INFO: renamed from: G0.b */
/* JADX INFO: loaded from: classes.dex */
public final class C0210b extends AbstractC0247a {
    public static final Parcelable.Creator<C0210b> CREATOR = new C0139j(9);

    /* JADX INFO: renamed from: a */
    public final C0215g f374a;

    /* JADX INFO: renamed from: b */
    public final boolean f375b;

    /* JADX INFO: renamed from: c */
    public final boolean f376c;

    /* JADX INFO: renamed from: d */
    public final int[] f377d;

    /* JADX INFO: renamed from: e */
    public final int f378e;

    /* JADX INFO: renamed from: f */
    public final int[] f379f;

    public C0210b(C0215g c0215g, boolean z3, boolean z4, int[] iArr, int i3, int[] iArr2) {
        this.f374a = c0215g;
        this.f375b = z3;
        this.f376c = z4;
        this.f377d = iArr;
        this.f378e = i3;
        this.f379f = iArr2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iM1620G0 = AbstractC0872a.m1620G0(parcel, 20293);
        AbstractC0872a.m1612C0(parcel, 1, this.f374a, i3);
        AbstractC0872a.m1626J0(parcel, 2, 4);
        parcel.writeInt(this.f375b ? 1 : 0);
        AbstractC0872a.m1626J0(parcel, 3, 4);
        parcel.writeInt(this.f376c ? 1 : 0);
        int[] iArr = this.f377d;
        if (iArr != null) {
            int iM1620G02 = AbstractC0872a.m1620G0(parcel, 4);
            parcel.writeIntArray(iArr);
            AbstractC0872a.m1624I0(parcel, iM1620G02);
        }
        AbstractC0872a.m1626J0(parcel, 5, 4);
        parcel.writeInt(this.f378e);
        int[] iArr2 = this.f379f;
        if (iArr2 != null) {
            int iM1620G03 = AbstractC0872a.m1620G0(parcel, 6);
            parcel.writeIntArray(iArr2);
            AbstractC0872a.m1624I0(parcel, iM1620G03);
        }
        AbstractC0872a.m1624I0(parcel, iM1620G0);
    }
}
