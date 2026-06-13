package I;

import T.B;
import android.os.Parcel;
import android.os.Parcelable;
import k.b0;
import k.o0;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Parcelable.ClassLoaderCreator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f477a;

    public /* synthetic */ b(int i3) {
        this.f477a = i3;
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        switch (this.f477a) {
            case 0:
                if (parcel.readParcelable(classLoader) == null) {
                    return c.f478b;
                }
                throw new IllegalStateException("superState must be null");
            case 1:
                return new B(parcel, classLoader);
            case 2:
                return new b0(parcel, classLoader);
            default:
                return new o0(parcel, classLoader);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i3) {
        switch (this.f477a) {
            case 0:
                return new c[i3];
            case 1:
                return new B[i3];
            case 2:
                return new b0[i3];
            default:
                return new o0[i3];
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f477a) {
            case 0:
                if (parcel.readParcelable(null) == null) {
                    return c.f478b;
                }
                throw new IllegalStateException("superState must be null");
            case 1:
                return new B(parcel, null);
            case 2:
                return new b0(parcel, null);
            default:
                return new o0(parcel, null);
        }
    }
}
