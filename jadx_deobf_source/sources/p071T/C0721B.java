package p071T;

import android.os.Parcel;
import android.os.Parcelable;
import p031I.AbstractC0264c;
import p031I.C0263b;

/* JADX INFO: renamed from: T.B */
/* JADX INFO: loaded from: classes.dex */
public final class C0721B extends AbstractC0264c {
    public static final Parcelable.Creator<C0721B> CREATOR = new C0263b(1);

    /* JADX INFO: renamed from: c */
    public Parcelable f1760c;

    public C0721B(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f1760c = parcel.readParcelable(classLoader == null ? AbstractC0754t.class.getClassLoader() : classLoader);
    }

    @Override // p031I.AbstractC0264c, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        super.writeToParcel(parcel, i3);
        parcel.writeParcelable(this.f1760c, 0);
    }
}
