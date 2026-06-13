package p031I;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: I.c */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0264c implements Parcelable {

    /* JADX INFO: renamed from: a */
    public final Parcelable f511a;

    /* JADX INFO: renamed from: b */
    public static final C0262a f510b = new C0262a();
    public static final Parcelable.Creator<AbstractC0264c> CREATOR = new C0263b(0);

    public AbstractC0264c() {
        this.f511a = null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeParcelable(this.f511a, i3);
    }

    public AbstractC0264c(Parcelable parcelable) {
        if (parcelable != null) {
            this.f511a = parcelable == f510b ? null : parcelable;
            return;
        }
        throw new IllegalArgumentException("superState must not be null");
    }

    public AbstractC0264c(Parcel parcel, ClassLoader classLoader) {
        Parcelable parcelable = parcel.readParcelable(classLoader);
        this.f511a = parcelable == null ? f510b : parcelable;
    }
}
