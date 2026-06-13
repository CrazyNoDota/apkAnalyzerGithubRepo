package p031I;

import android.os.Parcel;
import android.os.Parcelable;
import p071T.C0721B;
import p128k.C1660b0;
import p128k.C1686o0;

/* JADX INFO: renamed from: I.b */
/* JADX INFO: loaded from: classes.dex */
public final class C0263b implements Parcelable.ClassLoaderCreator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f509a;

    public /* synthetic */ C0263b(int i3) {
        this.f509a = i3;
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        switch (this.f509a) {
            case 0:
                if (parcel.readParcelable(classLoader) == null) {
                    return AbstractC0264c.f510b;
                }
                throw new IllegalStateException("superState must be null");
            case 1:
                return new C0721B(parcel, classLoader);
            case 2:
                return new C1660b0(parcel, classLoader);
            default:
                return new C1686o0(parcel, classLoader);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i3) {
        switch (this.f509a) {
            case 0:
                return new AbstractC0264c[i3];
            case 1:
                return new C0721B[i3];
            case 2:
                return new C1660b0[i3];
            default:
                return new C1686o0[i3];
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f509a) {
            case 0:
                if (parcel.readParcelable(null) == null) {
                    return AbstractC0264c.f510b;
                }
                throw new IllegalStateException("superState must be null");
            case 1:
                return new C0721B(parcel, null);
            case 2:
                return new C1660b0(parcel, null);
            default:
                return new C1686o0(parcel, null);
        }
    }
}
