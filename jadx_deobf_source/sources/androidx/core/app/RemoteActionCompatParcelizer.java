package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import p089Z.AbstractC0864a;
import p089Z.C0865b;
import p089Z.InterfaceC0866c;

/* JADX INFO: loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(AbstractC0864a abstractC0864a) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        InterfaceC0866c interfaceC0866cM1564g = remoteActionCompat.f2453a;
        if (abstractC0864a.mo1562e(1)) {
            interfaceC0866cM1564g = abstractC0864a.m1564g();
        }
        remoteActionCompat.f2453a = (IconCompat) interfaceC0866cM1564g;
        CharSequence charSequence = remoteActionCompat.f2454b;
        if (abstractC0864a.mo1562e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((C0865b) abstractC0864a).f2130e);
        }
        remoteActionCompat.f2454b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.f2455c;
        if (abstractC0864a.mo1562e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((C0865b) abstractC0864a).f2130e);
        }
        remoteActionCompat.f2455c = charSequence2;
        remoteActionCompat.f2456d = (PendingIntent) abstractC0864a.m1563f(remoteActionCompat.f2456d, 4);
        boolean z3 = remoteActionCompat.f2457e;
        if (abstractC0864a.mo1562e(5)) {
            z3 = ((C0865b) abstractC0864a).f2130e.readInt() != 0;
        }
        remoteActionCompat.f2457e = z3;
        boolean z4 = remoteActionCompat.f2458f;
        if (abstractC0864a.mo1562e(6)) {
            z4 = ((C0865b) abstractC0864a).f2130e.readInt() != 0;
        }
        remoteActionCompat.f2458f = z4;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, AbstractC0864a abstractC0864a) {
        abstractC0864a.getClass();
        IconCompat iconCompat = remoteActionCompat.f2453a;
        abstractC0864a.mo1565h(1);
        abstractC0864a.m1566i(iconCompat);
        CharSequence charSequence = remoteActionCompat.f2454b;
        abstractC0864a.mo1565h(2);
        Parcel parcel = ((C0865b) abstractC0864a).f2130e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.f2455c;
        abstractC0864a.mo1565h(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        PendingIntent pendingIntent = remoteActionCompat.f2456d;
        abstractC0864a.mo1565h(4);
        parcel.writeParcelable(pendingIntent, 0);
        boolean z3 = remoteActionCompat.f2457e;
        abstractC0864a.mo1565h(5);
        parcel.writeInt(z3 ? 1 : 0);
        boolean z4 = remoteActionCompat.f2458f;
        abstractC0864a.mo1565h(6);
        parcel.writeInt(z4 ? 1 : 0);
    }
}
