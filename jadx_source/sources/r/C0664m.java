package r;

import I1.C;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Iterator;
import kz.oigroup.sapar.R;
import o.C0610c;
import v.AbstractC0703b;

/* JADX INFO: renamed from: r.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0664m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f5301a;
    public CharSequence e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public CharSequence f5305f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public PendingIntent f5306g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public IconCompat f5307h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5308i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5309j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public P.b f5311l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Bundle f5313n;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f5316q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final boolean f5317r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Notification f5318s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final ArrayList f5319t;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f5302b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f5303c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f5304d = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f5310k = true;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f5312m = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f5314o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f5315p = 0;

    public C0664m(Context context, String str) {
        Notification notification = new Notification();
        this.f5318s = notification;
        this.f5301a = context;
        this.f5316q = str;
        notification.when = System.currentTimeMillis();
        notification.audioStreamType = -1;
        this.f5309j = 0;
        this.f5319t = new ArrayList();
        this.f5317r = true;
    }

    public static CharSequence b(String str) {
        return (str != null && str.length() > 5120) ? str.subSequence(0, 5120) : str;
    }

    public final Notification a() {
        Bundle bundle;
        int i3;
        ArrayList arrayList;
        int i4;
        C c3 = new C();
        new ArrayList();
        c3.f515i = new Bundle();
        c3.f514h = this;
        Context context = this.f5301a;
        c3.f512f = context;
        if (Build.VERSION.SDK_INT >= 26) {
            c3.f513g = r.a(context, this.f5316q);
        } else {
            c3.f513g = new Notification.Builder(this.f5301a);
        }
        Notification notification = this.f5318s;
        int i5 = 0;
        ((Notification.Builder) c3.f513g).setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(this.e).setContentText(this.f5305f).setContentInfo(null).setContentIntent(this.f5306g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & 128) != 0).setNumber(this.f5308i).setProgress(0, 0, false);
        Notification.Builder builder = (Notification.Builder) c3.f513g;
        IconCompat iconCompat = this.f5307h;
        p.b(builder, iconCompat == null ? null : AbstractC0703b.c(iconCompat, context));
        ((Notification.Builder) c3.f513g).setSubText(null).setUsesChronometer(false).setPriority(this.f5309j);
        for (C0658g c0658g : this.f5302b) {
            if (c0658g.f5292b == null && (i4 = c0658g.e) != 0) {
                c0658g.f5292b = IconCompat.b(i4);
            }
            IconCompat iconCompat2 = c0658g.f5292b;
            Notification.Action.Builder builderA = p.a(iconCompat2 != null ? AbstractC0703b.c(iconCompat2, null) : null, c0658g.f5295f, c0658g.f5296g);
            Bundle bundle2 = c0658g.f5291a;
            Bundle bundle3 = bundle2 != null ? new Bundle(bundle2) : new Bundle();
            boolean z3 = c0658g.f5293c;
            bundle3.putBoolean("android.support.allowGeneratedReplies", z3);
            int i6 = Build.VERSION.SDK_INT;
            q.a(builderA, z3);
            bundle3.putInt("android.support.action.semanticAction", 0);
            if (i6 >= 28) {
                s.b(builderA, 0);
            }
            if (i6 >= 29) {
                t.c(builderA, false);
            }
            if (i6 >= 31) {
                u.a(builderA, false);
            }
            bundle3.putBoolean("android.support.action.showsUserInterface", c0658g.f5294d);
            AbstractC0665n.b(builderA, bundle3);
            AbstractC0665n.a((Notification.Builder) c3.f513g, AbstractC0665n.d(builderA));
        }
        Bundle bundle4 = this.f5313n;
        if (bundle4 != null) {
            ((Bundle) c3.f515i).putAll(bundle4);
        }
        int i7 = Build.VERSION.SDK_INT;
        ((Notification.Builder) c3.f513g).setShowWhen(this.f5310k);
        AbstractC0665n.i((Notification.Builder) c3.f513g, this.f5312m);
        AbstractC0665n.g((Notification.Builder) c3.f513g, null);
        AbstractC0665n.j((Notification.Builder) c3.f513g, null);
        AbstractC0665n.h((Notification.Builder) c3.f513g, false);
        o.b((Notification.Builder) c3.f513g, null);
        o.c((Notification.Builder) c3.f513g, this.f5314o);
        o.f((Notification.Builder) c3.f513g, this.f5315p);
        o.d((Notification.Builder) c3.f513g, null);
        o.e((Notification.Builder) c3.f513g, notification.sound, notification.audioAttributes);
        ArrayList arrayList2 = this.f5319t;
        ArrayList arrayList3 = this.f5303c;
        if (i7 < 28) {
            if (arrayList3 == null) {
                arrayList = null;
            } else {
                arrayList = new ArrayList(arrayList3.size());
                Iterator it = arrayList3.iterator();
                if (it.hasNext()) {
                    it.next().getClass();
                    throw new ClassCastException();
                }
            }
            if (arrayList != null) {
                if (arrayList2 == null) {
                    arrayList2 = arrayList;
                } else {
                    C0610c c0610c = new C0610c(arrayList2.size() + arrayList.size());
                    c0610c.addAll(arrayList);
                    c0610c.addAll(arrayList2);
                    arrayList2 = new ArrayList(c0610c);
                }
            }
        }
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                o.a((Notification.Builder) c3.f513g, (String) it2.next());
            }
        }
        ArrayList arrayList4 = this.f5304d;
        if (arrayList4.size() > 0) {
            if (this.f5313n == null) {
                this.f5313n = new Bundle();
            }
            Bundle bundle5 = this.f5313n.getBundle("android.car.EXTENSIONS");
            if (bundle5 == null) {
                bundle5 = new Bundle();
            }
            Bundle bundle6 = new Bundle(bundle5);
            Bundle bundle7 = new Bundle();
            int i8 = 0;
            while (i8 < arrayList4.size()) {
                String string = Integer.toString(i8);
                C0658g c0658g2 = (C0658g) arrayList4.get(i8);
                Bundle bundle8 = new Bundle();
                if (c0658g2.f5292b == null && (i3 = c0658g2.e) != 0) {
                    c0658g2.f5292b = IconCompat.b(i3);
                }
                IconCompat iconCompat3 = c0658g2.f5292b;
                bundle8.putInt("icon", iconCompat3 != null ? iconCompat3.c() : i5);
                bundle8.putCharSequence("title", c0658g2.f5295f);
                bundle8.putParcelable("actionIntent", c0658g2.f5296g);
                Bundle bundle9 = c0658g2.f5291a;
                Bundle bundle10 = bundle9 != null ? new Bundle(bundle9) : new Bundle();
                bundle10.putBoolean("android.support.allowGeneratedReplies", c0658g2.f5293c);
                bundle8.putBundle("extras", bundle10);
                bundle8.putParcelableArray("remoteInputs", null);
                bundle8.putBoolean("showsUserInterface", c0658g2.f5294d);
                bundle8.putInt("semanticAction", 0);
                bundle7.putBundle(string, bundle8);
                i8++;
                i5 = 0;
            }
            bundle5.putBundle("invisible_actions", bundle7);
            bundle6.putBundle("invisible_actions", bundle7);
            if (this.f5313n == null) {
                this.f5313n = new Bundle();
            }
            this.f5313n.putBundle("android.car.EXTENSIONS", bundle5);
            ((Bundle) c3.f515i).putBundle("android.car.EXTENSIONS", bundle6);
        }
        int i9 = Build.VERSION.SDK_INT;
        ((Notification.Builder) c3.f513g).setExtras(this.f5313n);
        q.e((Notification.Builder) c3.f513g, null);
        if (i9 >= 26) {
            r.b((Notification.Builder) c3.f513g, 0);
            r.e((Notification.Builder) c3.f513g, null);
            r.f((Notification.Builder) c3.f513g, null);
            r.g((Notification.Builder) c3.f513g, 0L);
            r.d((Notification.Builder) c3.f513g, 0);
            if (!TextUtils.isEmpty(this.f5316q)) {
                ((Notification.Builder) c3.f513g).setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
            }
        }
        if (i9 >= 28) {
            Iterator it3 = arrayList3.iterator();
            if (it3.hasNext()) {
                it3.next().getClass();
                throw new ClassCastException();
            }
        }
        if (i9 >= 29) {
            t.a((Notification.Builder) c3.f513g, this.f5317r);
            t.b((Notification.Builder) c3.f513g, null);
        }
        C0664m c0664m = (C0664m) c3.f514h;
        P.b bVar = c0664m.f5311l;
        if (bVar != null) {
            bVar.a(c3);
        }
        int i10 = Build.VERSION.SDK_INT;
        Notification.Builder builder2 = (Notification.Builder) c3.f513g;
        Notification notificationBuild = i10 >= 26 ? builder2.build() : builder2.build();
        if (bVar != null) {
            c0664m.f5311l.getClass();
        }
        if (bVar != null && (bundle = notificationBuild.extras) != null) {
            bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", bVar.d());
        }
        return notificationBuild;
    }

    public final void c(Bitmap bitmap) {
        IconCompat iconCompat;
        if (bitmap == null) {
            iconCompat = null;
        } else {
            if (Build.VERSION.SDK_INT < 27) {
                Resources resources = this.f5301a.getResources();
                int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.compat_notification_large_icon_max_width);
                int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.compat_notification_large_icon_max_height);
                if (bitmap.getWidth() > dimensionPixelSize || bitmap.getHeight() > dimensionPixelSize2) {
                    double dMin = Math.min(((double) dimensionPixelSize) / ((double) Math.max(1, bitmap.getWidth())), ((double) dimensionPixelSize2) / ((double) Math.max(1, bitmap.getHeight())));
                    bitmap = Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(((double) bitmap.getWidth()) * dMin), (int) Math.ceil(((double) bitmap.getHeight()) * dMin), true);
                }
            }
            PorterDuff.Mode mode = IconCompat.f2343k;
            bitmap.getClass();
            IconCompat iconCompat2 = new IconCompat(1);
            iconCompat2.f2345b = bitmap;
            iconCompat = iconCompat2;
        }
        this.f5307h = iconCompat;
    }

    public final void d(P.b bVar) {
        if (this.f5311l != bVar) {
            this.f5311l = bVar;
            if (((C0664m) bVar.f1343a) != this) {
                bVar.f1343a = this;
                d(bVar);
            }
        }
    }
}
