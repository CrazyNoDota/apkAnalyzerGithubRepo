package p028H0;

import android.os.Parcel;

/* JADX INFO: renamed from: H0.b */
/* JADX INFO: loaded from: classes.dex */
public class C0248b extends RuntimeException {
    public C0248b(String str, Parcel parcel) {
        super(str + " Parcel: pos=" + parcel.dataPosition() + " size=" + parcel.dataSize());
    }
}
