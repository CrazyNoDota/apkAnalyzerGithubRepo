package p009C0;

import android.os.IBinder;
import android.os.Messenger;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: C0.h */
/* JADX INFO: loaded from: classes.dex */
public final class C0102h implements Parcelable {
    public static final Parcelable.Creator<C0102h> CREATOR = new C0100f();

    /* JADX INFO: renamed from: a */
    public final Messenger f128a;

    public C0102h(IBinder iBinder) {
        this.f128a = new Messenger(iBinder);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        try {
            Messenger messenger = this.f128a;
            messenger.getClass();
            IBinder binder = messenger.getBinder();
            Messenger messenger2 = ((C0102h) obj).f128a;
            messenger2.getClass();
            return binder.equals(messenger2.getBinder());
        } catch (ClassCastException unused) {
            return false;
        }
    }

    public final int hashCode() {
        Messenger messenger = this.f128a;
        messenger.getClass();
        return messenger.getBinder().hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        Messenger messenger = this.f128a;
        messenger.getClass();
        parcel.writeStrongBinder(messenger.getBinder());
    }
}
