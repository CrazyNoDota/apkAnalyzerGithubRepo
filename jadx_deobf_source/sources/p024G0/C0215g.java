package p024G0;

import android.os.Parcel;
import android.os.Parcelable;
import p013D0.C0139j;
import p028H0.AbstractC0247a;
import p091a.AbstractC0872a;

/* JADX INFO: renamed from: G0.g */
/* JADX INFO: loaded from: classes.dex */
public final class C0215g extends AbstractC0247a {
    public static final Parcelable.Creator<C0215g> CREATOR = new C0139j(7);

    /* JADX INFO: renamed from: a */
    public final int f409a;

    /* JADX INFO: renamed from: b */
    public final boolean f410b;

    /* JADX INFO: renamed from: c */
    public final boolean f411c;

    /* JADX INFO: renamed from: d */
    public final int f412d;

    /* JADX INFO: renamed from: e */
    public final int f413e;

    public C0215g(int i3, boolean z3, boolean z4, int i4, int i5) {
        this.f409a = i3;
        this.f410b = z3;
        this.f411c = z4;
        this.f412d = i4;
        this.f413e = i5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iM1620G0 = AbstractC0872a.m1620G0(parcel, 20293);
        AbstractC0872a.m1626J0(parcel, 1, 4);
        parcel.writeInt(this.f409a);
        AbstractC0872a.m1626J0(parcel, 2, 4);
        parcel.writeInt(this.f410b ? 1 : 0);
        AbstractC0872a.m1626J0(parcel, 3, 4);
        parcel.writeInt(this.f411c ? 1 : 0);
        AbstractC0872a.m1626J0(parcel, 4, 4);
        parcel.writeInt(this.f412d);
        AbstractC0872a.m1626J0(parcel, 5, 4);
        parcel.writeInt(this.f413e);
        AbstractC0872a.m1624I0(parcel, iM1620G0);
    }
}
