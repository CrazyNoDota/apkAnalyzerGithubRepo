package D0;

import a.AbstractC0119a;
import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class a extends H0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f182a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f183b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PendingIntent f184c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f185d;
    public static final a e = new a(0);
    public static final Parcelable.Creator<a> CREATOR = new j(0);

    public a(int i3, int i4, PendingIntent pendingIntent, String str) {
        this.f182a = i3;
        this.f183b = i4;
        this.f184c = pendingIntent;
        this.f185d = str;
    }

    public static String a(int i3) {
        if (i3 == 99) {
            return "UNFINISHED";
        }
        if (i3 == 1500) {
            return "DRIVE_EXTERNAL_STORAGE_REQUIRED";
        }
        switch (i3) {
            case -1:
                return "UNKNOWN";
            case 0:
                return "SUCCESS";
            case 1:
                return "SERVICE_MISSING";
            case 2:
                return "SERVICE_VERSION_UPDATE_REQUIRED";
            case 3:
                return "SERVICE_DISABLED";
            case 4:
                return "SIGN_IN_REQUIRED";
            case 5:
                return "INVALID_ACCOUNT";
            case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                return "RESOLUTION_REQUIRED";
            case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                return "NETWORK_ERROR";
            case M.k.BYTES_FIELD_NUMBER /* 8 */:
                return "INTERNAL_ERROR";
            case 9:
                return "SERVICE_INVALID";
            case 10:
                return "DEVELOPER_ERROR";
            case 11:
                return "LICENSE_CHECK_FAILED";
            default:
                switch (i3) {
                    case 13:
                        return "CANCELED";
                    case 14:
                        return "TIMEOUT";
                    case 15:
                        return "INTERRUPTED";
                    case 16:
                        return "API_UNAVAILABLE";
                    case 17:
                        return "SIGN_IN_FAILED";
                    case 18:
                        return "SERVICE_UPDATING";
                    case 19:
                        return "SERVICE_MISSING_PERMISSION";
                    case 20:
                        return "RESTRICTED_PROFILE";
                    case 21:
                        return "API_VERSION_UPDATE_REQUIRED";
                    case 22:
                        return "RESOLUTION_ACTIVITY_NOT_FOUND";
                    case 23:
                        return "API_DISABLED";
                    case 24:
                        return "API_DISABLED_FOR_CONNECTION";
                    default:
                        return A2.h.i(i3, "UNKNOWN_ERROR_CODE(", ")");
                }
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f183b == aVar.f183b && G0.o.h(this.f184c, aVar.f184c) && G0.o.h(this.f185d, aVar.f185d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f183b), this.f184c, this.f185d});
    }

    public final String toString() {
        z1.g gVar = new z1.g(this);
        gVar.l(a(this.f183b), "statusCode");
        gVar.l(this.f184c, "resolution");
        gVar.l(this.f185d, "message");
        return gVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iG0 = AbstractC0119a.G0(parcel, 20293);
        AbstractC0119a.J0(parcel, 1, 4);
        parcel.writeInt(this.f182a);
        AbstractC0119a.J0(parcel, 2, 4);
        parcel.writeInt(this.f183b);
        AbstractC0119a.C0(parcel, 3, this.f184c, i3);
        AbstractC0119a.D0(parcel, 4, this.f185d);
        AbstractC0119a.I0(parcel, iG0);
    }

    public a(int i3) {
        this(1, i3, null, null);
    }

    public a(int i3, PendingIntent pendingIntent) {
        this(1, i3, pendingIntent, null);
    }
}
