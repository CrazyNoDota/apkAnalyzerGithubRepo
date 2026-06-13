package p009C0;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: C0.f */
/* JADX INFO: loaded from: classes.dex */
public final class C0100f implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        return new C0102h(parcel.readStrongBinder());
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i3) {
        return new C0102h[i3];
    }
}
