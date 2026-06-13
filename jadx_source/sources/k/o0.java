package k;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class o0 extends I.c {
    public static final Parcelable.Creator<o0> CREATOR = new I.b(3);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4425c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f4426d;

    public o0(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f4425c = parcel.readInt();
        this.f4426d = parcel.readInt() != 0;
    }

    @Override // I.c, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        super.writeToParcel(parcel, i3);
        parcel.writeInt(this.f4425c);
        parcel.writeInt(this.f4426d ? 1 : 0);
    }
}
