package com.google.android.gms.common.api;

import A2.h;
import D0.j;
import G0.o;
import H0.a;
import M.k;
import a.AbstractC0119a;
import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.Arrays;
import z1.g;

/* JADX INFO: loaded from: classes.dex */
public final class Status extends a implements ReflectedParcelable {
    public static final Parcelable.Creator<Status> CREATOR = new j(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2825a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2826b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PendingIntent f2827c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final D0.a f2828d;

    public Status(int i3, String str, PendingIntent pendingIntent, D0.a aVar) {
        this.f2825a = i3;
        this.f2826b = str;
        this.f2827c = pendingIntent;
        this.f2828d = aVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.f2825a == status.f2825a && o.h(this.f2826b, status.f2826b) && o.h(this.f2827c, status.f2827c) && o.h(this.f2828d, status.f2828d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f2825a), this.f2826b, this.f2827c, this.f2828d});
    }

    public final String toString() {
        g gVar = new g(this);
        String strJ = this.f2826b;
        if (strJ == null) {
            int i3 = this.f2825a;
            switch (i3) {
                case -1:
                    strJ = "SUCCESS_CACHE";
                    break;
                case 0:
                    strJ = "SUCCESS";
                    break;
                case 1:
                case 9:
                case 11:
                case 12:
                default:
                    strJ = h.j("unknown status code: ", i3);
                    break;
                case 2:
                    strJ = "SERVICE_VERSION_UPDATE_REQUIRED";
                    break;
                case 3:
                    strJ = "SERVICE_DISABLED";
                    break;
                case 4:
                    strJ = "SIGN_IN_REQUIRED";
                    break;
                case 5:
                    strJ = "INVALID_ACCOUNT";
                    break;
                case k.STRING_SET_FIELD_NUMBER /* 6 */:
                    strJ = "RESOLUTION_REQUIRED";
                    break;
                case k.DOUBLE_FIELD_NUMBER /* 7 */:
                    strJ = "NETWORK_ERROR";
                    break;
                case k.BYTES_FIELD_NUMBER /* 8 */:
                    strJ = "INTERNAL_ERROR";
                    break;
                case 10:
                    strJ = "DEVELOPER_ERROR";
                    break;
                case 13:
                    strJ = "ERROR";
                    break;
                case 14:
                    strJ = "INTERRUPTED";
                    break;
                case 15:
                    strJ = "TIMEOUT";
                    break;
                case 16:
                    strJ = "CANCELED";
                    break;
                case 17:
                    strJ = "API_NOT_CONNECTED";
                    break;
                case 18:
                    strJ = "DEAD_CLIENT";
                    break;
                case 19:
                    strJ = "REMOTE_EXCEPTION";
                    break;
                case 20:
                    strJ = "CONNECTION_SUSPENDED_DURING_CALL";
                    break;
                case 21:
                    strJ = "RECONNECTION_TIMED_OUT_DURING_UPDATE";
                    break;
                case 22:
                    strJ = "RECONNECTION_TIMED_OUT";
                    break;
            }
        }
        gVar.l(strJ, "statusCode");
        gVar.l(this.f2827c, "resolution");
        return gVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iG0 = AbstractC0119a.G0(parcel, 20293);
        AbstractC0119a.J0(parcel, 1, 4);
        parcel.writeInt(this.f2825a);
        AbstractC0119a.D0(parcel, 2, this.f2826b);
        AbstractC0119a.C0(parcel, 3, this.f2827c, i3);
        AbstractC0119a.C0(parcel, 4, this.f2828d, i3);
        AbstractC0119a.I0(parcel, iG0);
    }
}
