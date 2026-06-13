package p061Q0;

import android.os.BadParcelableException;
import android.os.Parcel;
import android.os.Parcelable;
import p003A2.AbstractC0010h;

/* JADX INFO: renamed from: Q0.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0621a {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f1455a = 0;

    static {
        AbstractC0621a.class.getClassLoader();
    }

    /* JADX INFO: renamed from: a */
    public static Parcelable m1175a(Parcel parcel, Parcelable.Creator creator) {
        if (parcel.readInt() == 0) {
            return null;
        }
        return (Parcelable) creator.createFromParcel(parcel);
    }

    /* JADX INFO: renamed from: b */
    public static void m1176b(Parcel parcel) {
        int iDataAvail = parcel.dataAvail();
        if (iDataAvail > 0) {
            throw new BadParcelableException(AbstractC0010h.m15j("Parcel data not fully consumed, unread size: ", iDataAvail));
        }
    }
}
