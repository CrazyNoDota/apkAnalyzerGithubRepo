package p024G0;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import p013D0.C0139j;
import p028H0.AbstractC0247a;
import p091a.AbstractC0872a;

/* JADX INFO: renamed from: G0.h */
/* JADX INFO: loaded from: classes.dex */
public final class C0216h extends AbstractC0247a {
    public static final Parcelable.Creator<C0216h> CREATOR = new C0139j(5);

    /* JADX INFO: renamed from: a */
    public final int f414a;

    /* JADX INFO: renamed from: b */
    public List f415b;

    public C0216h(int i3, List list) {
        this.f414a = i3;
        this.f415b = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iM1620G0 = AbstractC0872a.m1620G0(parcel, 20293);
        AbstractC0872a.m1626J0(parcel, 1, 4);
        parcel.writeInt(this.f414a);
        List list = this.f415b;
        if (list != null) {
            int iM1620G02 = AbstractC0872a.m1620G0(parcel, 2);
            int size = list.size();
            parcel.writeInt(size);
            for (int i4 = 0; i4 < size; i4++) {
                Parcelable parcelable = (Parcelable) list.get(i4);
                if (parcelable == null) {
                    parcel.writeInt(0);
                } else {
                    int iDataPosition = parcel.dataPosition();
                    parcel.writeInt(1);
                    int iDataPosition2 = parcel.dataPosition();
                    parcelable.writeToParcel(parcel, 0);
                    int iDataPosition3 = parcel.dataPosition();
                    parcel.setDataPosition(iDataPosition);
                    parcel.writeInt(iDataPosition3 - iDataPosition2);
                    parcel.setDataPosition(iDataPosition3);
                }
            }
            AbstractC0872a.m1624I0(parcel, iM1620G02);
        }
        AbstractC0872a.m1624I0(parcel, iM1620G0);
    }
}
