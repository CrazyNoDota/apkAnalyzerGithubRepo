package p054O0;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: renamed from: O0.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC0595a extends Binder implements IInterface {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1384a;

    public AbstractBinderC0595a(String str, int i3) {
        this.f1384a = i3;
        switch (i3) {
            case 2:
                attachInterface(this, str);
                break;
            default:
                attachInterface(this, str);
                break;
        }
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        int i3 = this.f1384a;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public boolean mo498d(int i3, Parcel parcel, Parcel parcel2) {
        return false;
    }

    /* JADX INFO: renamed from: e */
    public abstract boolean mo1138e(int i3, Parcel parcel, Parcel parcel2);

    @Override // android.os.Binder
    public boolean onTransact(int i3, Parcel parcel, Parcel parcel2, int i4) {
        switch (this.f1384a) {
            case 1:
                if (i3 <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i3, parcel, parcel2, i4)) {
                    return true;
                }
                return mo498d(i3, parcel, parcel2);
            case 2:
                if (i3 <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i3, parcel, parcel2, i4)) {
                    return true;
                }
                return mo1138e(i3, parcel, parcel2);
            default:
                return super.onTransact(i3, parcel, parcel2, i4);
        }
    }
}
