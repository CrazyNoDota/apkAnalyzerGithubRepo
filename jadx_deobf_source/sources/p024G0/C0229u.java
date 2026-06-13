package p024G0;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import p013D0.C0132c;
import p013D0.C0139j;
import p028H0.AbstractC0247a;
import p091a.AbstractC0872a;

/* JADX INFO: renamed from: G0.u */
/* JADX INFO: loaded from: classes.dex */
public final class C0229u extends AbstractC0247a {
    public static final Parcelable.Creator<C0229u> CREATOR = new C0139j(8);

    /* JADX INFO: renamed from: a */
    public Bundle f440a;

    /* JADX INFO: renamed from: b */
    public C0132c[] f441b;

    /* JADX INFO: renamed from: c */
    public int f442c;

    /* JADX INFO: renamed from: d */
    public C0210b f443d;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iM1620G0 = AbstractC0872a.m1620G0(parcel, 20293);
        AbstractC0872a.m1609A0(parcel, 1, this.f440a);
        AbstractC0872a.m1616E0(parcel, 2, this.f441b, i3);
        AbstractC0872a.m1626J0(parcel, 3, 4);
        parcel.writeInt(this.f442c);
        AbstractC0872a.m1612C0(parcel, 4, this.f443d, i3);
        AbstractC0872a.m1624I0(parcel, iM1620G0);
    }
}
