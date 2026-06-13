package p128k;

import android.os.Parcel;
import android.os.Parcelable;
import p031I.AbstractC0264c;
import p031I.C0263b;

/* JADX INFO: renamed from: k.o0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1686o0 extends AbstractC0264c {
    public static final Parcelable.Creator<C1686o0> CREATOR = new C0263b(3);

    /* JADX INFO: renamed from: c */
    public int f4633c;

    /* JADX INFO: renamed from: d */
    public boolean f4634d;

    public C1686o0(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f4633c = parcel.readInt();
        this.f4634d = parcel.readInt() != 0;
    }

    @Override // p031I.AbstractC0264c, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        super.writeToParcel(parcel, i3);
        parcel.writeInt(this.f4633c);
        parcel.writeInt(this.f4634d ? 1 : 0);
    }
}
