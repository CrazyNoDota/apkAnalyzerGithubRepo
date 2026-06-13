package r;

import I1.C;
import android.app.Notification;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import androidx.core.graphics.drawable.IconCompat;
import v.AbstractC0703b;

/* JADX INFO: renamed from: r.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0661j extends P.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public IconCompat f5297b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public IconCompat f5298c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f5299d;

    @Override // P.b
    public final void a(C c3) {
        Bitmap bitmapA;
        Notification.BigPictureStyle bigContentTitle = new Notification.BigPictureStyle((Notification.Builder) c3.f513g).setBigContentTitle(null);
        IconCompat iconCompat = this.f5297b;
        Context context = (Context) c3.f512f;
        if (iconCompat != null) {
            if (Build.VERSION.SDK_INT >= 31) {
                AbstractC0660i.a(bigContentTitle, AbstractC0703b.c(iconCompat, context));
            } else if (iconCompat.d() == 1) {
                IconCompat iconCompat2 = this.f5297b;
                int i3 = iconCompat2.f2344a;
                if (i3 == -1) {
                    Object obj = iconCompat2.f2345b;
                    bitmapA = obj instanceof Bitmap ? (Bitmap) obj : null;
                } else if (i3 == 1) {
                    bitmapA = (Bitmap) iconCompat2.f2345b;
                } else {
                    if (i3 != 5) {
                        throw new IllegalStateException("called getBitmap() on " + iconCompat2);
                    }
                    bitmapA = IconCompat.a((Bitmap) iconCompat2.f2345b, true);
                }
                bigContentTitle = bigContentTitle.bigPicture(bitmapA);
            }
        }
        if (this.f5299d) {
            IconCompat iconCompat3 = this.f5298c;
            if (iconCompat3 == null) {
                bigContentTitle.bigLargeIcon((Bitmap) null);
            } else {
                AbstractC0659h.a(bigContentTitle, AbstractC0703b.c(iconCompat3, context));
            }
        }
        if (Build.VERSION.SDK_INT >= 31) {
            AbstractC0660i.c(bigContentTitle, false);
            AbstractC0660i.b(bigContentTitle, null);
        }
    }

    @Override // P.b
    public final String d() {
        return "androidx.core.app.NotificationCompat$BigPictureStyle";
    }
}
