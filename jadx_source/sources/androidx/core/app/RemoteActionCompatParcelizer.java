package androidx.core.app;

import Z.a;
import Z.b;
import Z.c;
import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;

/* JADX INFO: loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(a aVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        c cVarG = remoteActionCompat.f2338a;
        if (aVar.e(1)) {
            cVarG = aVar.g();
        }
        remoteActionCompat.f2338a = (IconCompat) cVarG;
        CharSequence charSequence = remoteActionCompat.f2339b;
        if (aVar.e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((b) aVar).e);
        }
        remoteActionCompat.f2339b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.f2340c;
        if (aVar.e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((b) aVar).e);
        }
        remoteActionCompat.f2340c = charSequence2;
        remoteActionCompat.f2341d = (PendingIntent) aVar.f(remoteActionCompat.f2341d, 4);
        boolean z3 = remoteActionCompat.e;
        if (aVar.e(5)) {
            z3 = ((b) aVar).e.readInt() != 0;
        }
        remoteActionCompat.e = z3;
        boolean z4 = remoteActionCompat.f2342f;
        if (aVar.e(6)) {
            z4 = ((b) aVar).e.readInt() != 0;
        }
        remoteActionCompat.f2342f = z4;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, a aVar) {
        aVar.getClass();
        IconCompat iconCompat = remoteActionCompat.f2338a;
        aVar.h(1);
        aVar.i(iconCompat);
        CharSequence charSequence = remoteActionCompat.f2339b;
        aVar.h(2);
        Parcel parcel = ((b) aVar).e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.f2340c;
        aVar.h(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        PendingIntent pendingIntent = remoteActionCompat.f2341d;
        aVar.h(4);
        parcel.writeParcelable(pendingIntent, 0);
        boolean z3 = remoteActionCompat.e;
        aVar.h(5);
        parcel.writeInt(z3 ? 1 : 0);
        boolean z4 = remoteActionCompat.f2342f;
        aVar.h(6);
        parcel.writeInt(z4 ? 1 : 0);
    }
}
