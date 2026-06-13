package p155r;

import android.app.Notification;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import androidx.core.graphics.drawable.IconCompat;
import p033I1.C0271C;
import p056P.AbstractC0602b;
import p169v.AbstractC2105b;

/* JADX INFO: renamed from: r.j */
/* JADX INFO: loaded from: classes.dex */
public final class C2009j extends AbstractC0602b {

    /* JADX INFO: renamed from: b */
    public IconCompat f5545b;

    /* JADX INFO: renamed from: c */
    public IconCompat f5546c;

    /* JADX INFO: renamed from: d */
    public boolean f5547d;

    @Override // p056P.AbstractC0602b
    /* JADX INFO: renamed from: a */
    public final void mo1146a(C0271C c0271c) {
        Bitmap bitmapM1775a;
        Notification.BigPictureStyle bigContentTitle = new Notification.BigPictureStyle((Notification.Builder) c0271c.f547g).setBigContentTitle(null);
        IconCompat iconCompat = this.f5545b;
        Context context = (Context) c0271c.f546f;
        if (iconCompat != null) {
            if (Build.VERSION.SDK_INT >= 31) {
                AbstractC2008i.m3838a(bigContentTitle, AbstractC2105b.m3960c(iconCompat, context));
            } else if (iconCompat.m1778d() == 1) {
                IconCompat iconCompat2 = this.f5545b;
                int i3 = iconCompat2.f2460a;
                if (i3 == -1) {
                    Object obj = iconCompat2.f2461b;
                    bitmapM1775a = obj instanceof Bitmap ? (Bitmap) obj : null;
                } else if (i3 == 1) {
                    bitmapM1775a = (Bitmap) iconCompat2.f2461b;
                } else {
                    if (i3 != 5) {
                        throw new IllegalStateException("called getBitmap() on " + iconCompat2);
                    }
                    bitmapM1775a = IconCompat.m1775a((Bitmap) iconCompat2.f2461b, true);
                }
                bigContentTitle = bigContentTitle.bigPicture(bitmapM1775a);
            }
        }
        if (this.f5547d) {
            IconCompat iconCompat3 = this.f5546c;
            if (iconCompat3 == null) {
                bigContentTitle.bigLargeIcon((Bitmap) null);
            } else {
                AbstractC2007h.m3837a(bigContentTitle, AbstractC2105b.m3960c(iconCompat3, context));
            }
        }
        if (Build.VERSION.SDK_INT >= 31) {
            AbstractC2008i.m3840c(bigContentTitle, false);
            AbstractC2008i.m3839b(bigContentTitle, null);
        }
    }

    @Override // p056P.AbstractC0602b
    /* JADX INFO: renamed from: d */
    public final String mo1148d() {
        return "androidx.core.app.NotificationCompat$BigPictureStyle";
    }
}
