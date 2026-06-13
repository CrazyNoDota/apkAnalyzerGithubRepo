package T;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class B extends I.c {
    public static final Parcelable.Creator<B> CREATOR = new I.b(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Parcelable f1684c;

    public B(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f1684c = parcel.readParcelable(classLoader == null ? t.class.getClassLoader() : classLoader);
    }

    @Override // I.c, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        super.writeToParcel(parcel, i3);
        parcel.writeParcelable(this.f1684c, 0);
    }
}
