package p155r;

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
import p033I1.C0271C;
import p056P.AbstractC0602b;
import p143o.C1893c;
import p169v.AbstractC2105b;

/* JADX INFO: renamed from: r.m */
/* JADX INFO: loaded from: classes.dex */
public final class C2012m {

    /* JADX INFO: renamed from: a */
    public final Context f5549a;

    /* JADX INFO: renamed from: e */
    public CharSequence f5553e;

    /* JADX INFO: renamed from: f */
    public CharSequence f5554f;

    /* JADX INFO: renamed from: g */
    public PendingIntent f5555g;

    /* JADX INFO: renamed from: h */
    public IconCompat f5556h;

    /* JADX INFO: renamed from: i */
    public int f5557i;

    /* JADX INFO: renamed from: j */
    public int f5558j;

    /* JADX INFO: renamed from: l */
    public AbstractC0602b f5560l;

    /* JADX INFO: renamed from: n */
    public Bundle f5562n;

    /* JADX INFO: renamed from: q */
    public String f5565q;

    /* JADX INFO: renamed from: r */
    public final boolean f5566r;

    /* JADX INFO: renamed from: s */
    public final Notification f5567s;

    /* JADX INFO: renamed from: t */
    public final ArrayList f5568t;

    /* JADX INFO: renamed from: b */
    public final ArrayList f5550b = new ArrayList();

    /* JADX INFO: renamed from: c */
    public final ArrayList f5551c = new ArrayList();

    /* JADX INFO: renamed from: d */
    public final ArrayList f5552d = new ArrayList();

    /* JADX INFO: renamed from: k */
    public boolean f5559k = true;

    /* JADX INFO: renamed from: m */
    public boolean f5561m = false;

    /* JADX INFO: renamed from: o */
    public int f5563o = 0;

    /* JADX INFO: renamed from: p */
    public int f5564p = 0;

    public C2012m(Context context, String str) {
        Notification notification = new Notification();
        this.f5567s = notification;
        this.f5549a = context;
        this.f5565q = str;
        notification.when = System.currentTimeMillis();
        notification.audioStreamType = -1;
        this.f5558j = 0;
        this.f5568t = new ArrayList();
        this.f5566r = true;
    }

    /* JADX INFO: renamed from: b */
    public static CharSequence m3846b(String str) {
        return (str != null && str.length() > 5120) ? str.subSequence(0, 5120) : str;
    }

    /* JADX INFO: renamed from: a */
    public final Notification m3847a() {
        Bundle bundle;
        int i3;
        ArrayList arrayList;
        int i4;
        C0271C c0271c = new C0271C();
        new ArrayList();
        c0271c.f549i = new Bundle();
        c0271c.f548h = this;
        Context context = this.f5549a;
        c0271c.f546f = context;
        if (Build.VERSION.SDK_INT >= 26) {
            c0271c.f547g = AbstractC2017r.m3874a(context, this.f5565q);
        } else {
            c0271c.f547g = new Notification.Builder(this.f5549a);
        }
        Notification notification = this.f5567s;
        int i5 = 0;
        ((Notification.Builder) c0271c.f547g).setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(this.f5553e).setContentText(this.f5554f).setContentInfo(null).setContentIntent(this.f5555g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & 128) != 0).setNumber(this.f5557i).setProgress(0, 0, false);
        Notification.Builder builder = (Notification.Builder) c0271c.f547g;
        IconCompat iconCompat = this.f5556h;
        AbstractC2015p.m3867b(builder, iconCompat == null ? null : AbstractC2105b.m3960c(iconCompat, context));
        ((Notification.Builder) c0271c.f547g).setSubText(null).setUsesChronometer(false).setPriority(this.f5558j);
        for (C2006g c2006g : this.f5550b) {
            if (c2006g.f5539b == null && (i4 = c2006g.f5542e) != 0) {
                c2006g.f5539b = IconCompat.m1776b(i4);
            }
            IconCompat iconCompat2 = c2006g.f5539b;
            Notification.Action.Builder builderM3866a = AbstractC2015p.m3866a(iconCompat2 != null ? AbstractC2105b.m3960c(iconCompat2, null) : null, c2006g.f5543f, c2006g.f5544g);
            Bundle bundle2 = c2006g.f5538a;
            Bundle bundle3 = bundle2 != null ? new Bundle(bundle2) : new Bundle();
            boolean z3 = c2006g.f5540c;
            bundle3.putBoolean("android.support.allowGeneratedReplies", z3);
            int i6 = Build.VERSION.SDK_INT;
            AbstractC2016q.m3869a(builderM3866a, z3);
            bundle3.putInt("android.support.action.semanticAction", 0);
            if (i6 >= 28) {
                AbstractC2018s.m3882b(builderM3866a, 0);
            }
            if (i6 >= 29) {
                AbstractC2019t.m3885c(builderM3866a, false);
            }
            if (i6 >= 31) {
                AbstractC2020u.m3887a(builderM3866a, false);
            }
            bundle3.putBoolean("android.support.action.showsUserInterface", c2006g.f5541d);
            AbstractC2013n.m3851b(builderM3866a, bundle3);
            AbstractC2013n.m3850a((Notification.Builder) c0271c.f547g, AbstractC2013n.m3853d(builderM3866a));
        }
        Bundle bundle4 = this.f5562n;
        if (bundle4 != null) {
            ((Bundle) c0271c.f549i).putAll(bundle4);
        }
        int i7 = Build.VERSION.SDK_INT;
        ((Notification.Builder) c0271c.f547g).setShowWhen(this.f5559k);
        AbstractC2013n.m3858i((Notification.Builder) c0271c.f547g, this.f5561m);
        AbstractC2013n.m3856g((Notification.Builder) c0271c.f547g, null);
        AbstractC2013n.m3859j((Notification.Builder) c0271c.f547g, null);
        AbstractC2013n.m3857h((Notification.Builder) c0271c.f547g, false);
        AbstractC2014o.m3861b((Notification.Builder) c0271c.f547g, null);
        AbstractC2014o.m3862c((Notification.Builder) c0271c.f547g, this.f5563o);
        AbstractC2014o.m3865f((Notification.Builder) c0271c.f547g, this.f5564p);
        AbstractC2014o.m3863d((Notification.Builder) c0271c.f547g, null);
        AbstractC2014o.m3864e((Notification.Builder) c0271c.f547g, notification.sound, notification.audioAttributes);
        ArrayList arrayList2 = this.f5568t;
        ArrayList arrayList3 = this.f5551c;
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
                    C1893c c1893c = new C1893c(arrayList2.size() + arrayList.size());
                    c1893c.addAll(arrayList);
                    c1893c.addAll(arrayList2);
                    arrayList2 = new ArrayList(c1893c);
                }
            }
        }
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                AbstractC2014o.m3860a((Notification.Builder) c0271c.f547g, (String) it2.next());
            }
        }
        ArrayList arrayList4 = this.f5552d;
        if (arrayList4.size() > 0) {
            if (this.f5562n == null) {
                this.f5562n = new Bundle();
            }
            Bundle bundle5 = this.f5562n.getBundle("android.car.EXTENSIONS");
            if (bundle5 == null) {
                bundle5 = new Bundle();
            }
            Bundle bundle6 = new Bundle(bundle5);
            Bundle bundle7 = new Bundle();
            int i8 = 0;
            while (i8 < arrayList4.size()) {
                String string = Integer.toString(i8);
                C2006g c2006g2 = (C2006g) arrayList4.get(i8);
                Bundle bundle8 = new Bundle();
                if (c2006g2.f5539b == null && (i3 = c2006g2.f5542e) != 0) {
                    c2006g2.f5539b = IconCompat.m1776b(i3);
                }
                IconCompat iconCompat3 = c2006g2.f5539b;
                bundle8.putInt("icon", iconCompat3 != null ? iconCompat3.m1777c() : i5);
                bundle8.putCharSequence("title", c2006g2.f5543f);
                bundle8.putParcelable("actionIntent", c2006g2.f5544g);
                Bundle bundle9 = c2006g2.f5538a;
                Bundle bundle10 = bundle9 != null ? new Bundle(bundle9) : new Bundle();
                bundle10.putBoolean("android.support.allowGeneratedReplies", c2006g2.f5540c);
                bundle8.putBundle("extras", bundle10);
                bundle8.putParcelableArray("remoteInputs", null);
                bundle8.putBoolean("showsUserInterface", c2006g2.f5541d);
                bundle8.putInt("semanticAction", 0);
                bundle7.putBundle(string, bundle8);
                i8++;
                i5 = 0;
            }
            bundle5.putBundle("invisible_actions", bundle7);
            bundle6.putBundle("invisible_actions", bundle7);
            if (this.f5562n == null) {
                this.f5562n = new Bundle();
            }
            this.f5562n.putBundle("android.car.EXTENSIONS", bundle5);
            ((Bundle) c0271c.f549i).putBundle("android.car.EXTENSIONS", bundle6);
        }
        int i9 = Build.VERSION.SDK_INT;
        ((Notification.Builder) c0271c.f547g).setExtras(this.f5562n);
        AbstractC2016q.m3873e((Notification.Builder) c0271c.f547g, null);
        if (i9 >= 26) {
            AbstractC2017r.m3875b((Notification.Builder) c0271c.f547g, 0);
            AbstractC2017r.m3878e((Notification.Builder) c0271c.f547g, null);
            AbstractC2017r.m3879f((Notification.Builder) c0271c.f547g, null);
            AbstractC2017r.m3880g((Notification.Builder) c0271c.f547g, 0L);
            AbstractC2017r.m3877d((Notification.Builder) c0271c.f547g, 0);
            if (!TextUtils.isEmpty(this.f5565q)) {
                ((Notification.Builder) c0271c.f547g).setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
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
            AbstractC2019t.m3883a((Notification.Builder) c0271c.f547g, this.f5566r);
            AbstractC2019t.m3884b((Notification.Builder) c0271c.f547g, null);
        }
        C2012m c2012m = (C2012m) c0271c.f548h;
        AbstractC0602b abstractC0602b = c2012m.f5560l;
        if (abstractC0602b != null) {
            abstractC0602b.mo1146a(c0271c);
        }
        int i10 = Build.VERSION.SDK_INT;
        Notification.Builder builder2 = (Notification.Builder) c0271c.f547g;
        Notification notificationBuild = i10 >= 26 ? builder2.build() : builder2.build();
        if (abstractC0602b != null) {
            c2012m.f5560l.getClass();
        }
        if (abstractC0602b != null && (bundle = notificationBuild.extras) != null) {
            bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", abstractC0602b.mo1148d());
        }
        return notificationBuild;
    }

    /* JADX INFO: renamed from: c */
    public final void m3848c(Bitmap bitmap) {
        IconCompat iconCompat;
        if (bitmap == null) {
            iconCompat = null;
        } else {
            if (Build.VERSION.SDK_INT < 27) {
                Resources resources = this.f5549a.getResources();
                int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.compat_notification_large_icon_max_width);
                int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.compat_notification_large_icon_max_height);
                if (bitmap.getWidth() > dimensionPixelSize || bitmap.getHeight() > dimensionPixelSize2) {
                    double dMin = Math.min(((double) dimensionPixelSize) / ((double) Math.max(1, bitmap.getWidth())), ((double) dimensionPixelSize2) / ((double) Math.max(1, bitmap.getHeight())));
                    bitmap = Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(((double) bitmap.getWidth()) * dMin), (int) Math.ceil(((double) bitmap.getHeight()) * dMin), true);
                }
            }
            PorterDuff.Mode mode = IconCompat.f2459k;
            bitmap.getClass();
            IconCompat iconCompat2 = new IconCompat(1);
            iconCompat2.f2461b = bitmap;
            iconCompat = iconCompat2;
        }
        this.f5556h = iconCompat;
    }

    /* JADX INFO: renamed from: d */
    public final void m3849d(AbstractC0602b abstractC0602b) {
        if (this.f5560l != abstractC0602b) {
            this.f5560l = abstractC0602b;
            if (((C2012m) abstractC0602b.f1397a) != this) {
                abstractC0602b.f1397a = this;
                m3849d(abstractC0602b);
            }
        }
    }
}
