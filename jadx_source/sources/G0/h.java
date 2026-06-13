package G0;

import a.AbstractC0119a;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class h extends H0.a {
    public static final Parcelable.Creator<h> CREATOR = new D0.j(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f385a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f386b;

    public h(int i3, List list) {
        this.f385a = i3;
        this.f386b = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iG0 = AbstractC0119a.G0(parcel, 20293);
        AbstractC0119a.J0(parcel, 1, 4);
        parcel.writeInt(this.f385a);
        List list = this.f386b;
        if (list != null) {
            int iG02 = AbstractC0119a.G0(parcel, 2);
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
            AbstractC0119a.I0(parcel, iG02);
        }
        AbstractC0119a.I0(parcel, iG0);
    }
}
