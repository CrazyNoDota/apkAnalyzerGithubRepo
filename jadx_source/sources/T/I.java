package T;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class I implements Parcelable {
    public static final Parcelable.Creator<I> CREATOR = new D0.j(13);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1698a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1699b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f1700c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f1701d;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return "FullSpanItem{mPosition=" + this.f1698a + ", mGapDir=" + this.f1699b + ", mHasUnwantedGapAfter=" + this.f1701d + ", mGapPerSpan=" + Arrays.toString(this.f1700c) + '}';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f1698a);
        parcel.writeInt(this.f1699b);
        parcel.writeInt(this.f1701d ? 1 : 0);
        int[] iArr = this.f1700c;
        if (iArr == null || iArr.length <= 0) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(iArr.length);
            parcel.writeIntArray(this.f1700c);
        }
    }
}
