package p119h2;

import android.os.Build;
import android.util.Log;
import androidx.lifecycle.C0979p;
import androidx.lifecycle.InterfaceC0980q;
import com.google.firebase.messaging.FirebaseMessaging;
import io.flutter.plugins.firebase.core.FlutterFirebasePlugin;
import io.flutter.plugins.firebase.core.FlutterFirebasePluginRegistry;
import io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingBackgroundService;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import p008C.C0087k;
import p009C0.C0098d;
import p033I1.C0270B;
import p033I1.C0271C;
import p033I1.C0294g;
import p033I1.RunnableC0295h;
import p046M0.AbstractC0511a;
import p047M1.C0515c;
import p066R1.AbstractActivityC0657d;
import p074T2.AbstractC0776a;
import p081W0.AbstractC0804h;
import p081W0.AbstractC0806j;
import p081W0.C0805i;
import p081W0.C0809m;
import p081W0.C0813q;
import p081W0.ExecutorC0812p;
import p081W0.InterfaceC0803g;
import p085X1.InterfaceC0833a;
import p088Y1.InterfaceC0863a;
import p098b2.C1024a;
import p098b2.InterfaceC1030g;
import p098b2.InterfaceC1036m;
import p098b2.InterfaceC1039p;
import p108e1.C1338n;
import p115g2.RunnableC1380d;
import p115g2.RunnableC1381e;
import p137m1.C1825g;

/* JADX INFO: renamed from: h2.f */
/* JADX INFO: loaded from: classes.dex */
public class C1398f implements FlutterFirebasePlugin, InterfaceC1036m, InterfaceC1039p, InterfaceC0833a, InterfaceC0863a {

    /* JADX INFO: renamed from: f */
    public final HashMap f3681f = new HashMap();

    /* JADX INFO: renamed from: g */
    public C0098d f3682g;

    /* JADX INFO: renamed from: h */
    public AbstractActivityC0657d f3683h;

    /* JADX INFO: renamed from: i */
    public final C0979p f3684i;

    /* JADX INFO: renamed from: j */
    public C1397e f3685j;

    /* JADX INFO: renamed from: k */
    public final C0979p f3686k;

    /* JADX INFO: renamed from: l */
    public C1397e f3687l;

    /* JADX INFO: renamed from: m */
    public C0270B f3688m;

    /* JADX INFO: renamed from: n */
    public Map f3689n;

    /* JADX INFO: renamed from: o */
    public C1399g f3690o;

    public C1398f() {
        if (C0979p.f2693l == null) {
            C0979p.f2693l = new C0979p();
        }
        this.f3684i = C0979p.f2693l;
        if (C0979p.f2694m == null) {
            C0979p.f2694m = new C0979p();
        }
        this.f3686k = C0979p.f2694m;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0055 A[PHI: r3
      0x0055: PHI (r3v2 I1.B) = (r3v1 I1.B), (r3v1 I1.B), (r3v4 I1.B) binds: [B:11:0x002c, B:13:0x0036, B:15:0x004b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p098b2.InterfaceC1039p
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean mo1139a(android.content.Intent r9) {
        /*
            r8 = this;
            android.os.Bundle r0 = r9.getExtras()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            android.os.Bundle r0 = r9.getExtras()
            java.lang.String r2 = "google.message_id"
            java.lang.String r0 = r0.getString(r2)
            if (r0 != 0) goto L1e
            android.os.Bundle r0 = r9.getExtras()
            java.lang.String r2 = "message_id"
            java.lang.String r0 = r0.getString(r2)
        L1e:
            if (r0 != 0) goto L21
            return r1
        L21:
            java.util.HashMap r2 = io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingReceiver.f4115a
            java.lang.Object r3 = r2.get(r0)
            I1.B r3 = (p033I1.C0270B) r3
            java.lang.String r4 = "notification"
            r5 = 0
            if (r3 != 0) goto L55
            I1.G r6 = p033I1.C0275G.m711c()
            java.util.HashMap r6 = r6.m714b(r0)
            if (r6 == 0) goto L55
            I1.B r3 = p074T2.AbstractC0776a.m1455v(r6)
            java.lang.String r7 = "message"
            java.lang.Object r6 = r6.get(r7)
            java.util.Objects.requireNonNull(r6)
            java.util.Map r6 = (java.util.Map) r6
            java.lang.Object r7 = r6.get(r4)
            if (r7 != 0) goto L4e
            goto L55
        L4e:
            java.lang.Object r6 = r6.get(r4)
            java.util.Map r6 = (java.util.Map) r6
            goto L56
        L55:
            r6 = r5
        L56:
            if (r3 != 0) goto L59
            return r1
        L59:
            r8.f3688m = r3
            r8.f3689n = r6
            r2.remove(r0)
            java.util.HashMap r0 = p074T2.AbstractC0776a.m1415I(r3)
            I1.A r1 = r3.m684c()
            if (r1 != 0) goto L71
            java.util.Map r1 = r8.f3689n
            if (r1 == 0) goto L71
            r0.put(r4, r1)
        L71:
            C0.d r1 = r8.f3682g
            java.lang.String r2 = "Messaging#onMessageOpenedApp"
            r1.m416G(r2, r0, r5)
            R1.d r0 = r8.f3683h
            r0.setIntent(r9)
            r9 = 1
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: p119h2.C1398f.mo1139a(android.content.Intent):boolean");
    }

    @Override // p088Y1.InterfaceC0863a
    /* JADX INFO: renamed from: b */
    public final void mo1140b() {
        this.f3683h = null;
    }

    @Override // p088Y1.InterfaceC0863a
    /* JADX INFO: renamed from: c */
    public final void mo1141c() {
        this.f3683h = null;
    }

    @Override // p085X1.InterfaceC0833a
    /* JADX INFO: renamed from: d */
    public final void mo1064d(C0271C c0271c) {
        this.f3686k.m2130e(this.f3687l);
        this.f3684i.m2130e(this.f3685j);
    }

    @Override // io.flutter.plugins.firebase.core.FlutterFirebasePlugin
    public final AbstractC0804h didReinitializeFirebaseCore() {
        C0805i c0805i = new C0805i();
        FlutterFirebasePlugin.cachedThreadPool.execute(new RunnableC1380d(c0805i, 1));
        return c0805i.f1990a;
    }

    @Override // p088Y1.InterfaceC0863a
    /* JADX INFO: renamed from: e */
    public final void mo1142e(C1338n c1338n) {
        ((HashSet) c1338n.f3505d).add(this);
        ((HashSet) c1338n.f3503b).add(this.f3690o);
        AbstractActivityC0657d abstractActivityC0657d = (AbstractActivityC0657d) c1338n.f3502a;
        this.f3683h = abstractActivityC0657d;
        if (abstractActivityC0657d.getIntent() == null || this.f3683h.getIntent().getExtras() == null || (this.f3683h.getIntent().getFlags() & 1048576) == 1048576) {
            return;
        }
        mo1139a(this.f3683h.getIntent());
    }

    @Override // p088Y1.InterfaceC0863a
    /* JADX INFO: renamed from: f */
    public final void mo1143f(C1338n c1338n) {
        ((HashSet) c1338n.f3505d).add(this);
        this.f3683h = (AbstractActivityC0657d) c1338n.f3502a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [h2.e] */
    /* JADX WARN: Type inference failed for: r4v4, types: [androidx.lifecycle.q, h2.e] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p085X1.InterfaceC0833a
    /* JADX INFO: renamed from: g */
    public final void mo1065g(C0271C c0271c) {
        C0098d c0098d = new C0098d((InterfaceC1030g) c0271c.f547g, "plugins.flutter.io/firebase_messaging");
        this.f3682g = c0098d;
        c0098d.m423P(this);
        C1399g c1399g = new C1399g();
        c1399g.f3692b = false;
        this.f3690o = c1399g;
        final int i3 = 0;
        ?? r4 = new InterfaceC0980q(this) { // from class: h2.e

            /* JADX INFO: renamed from: g */
            public final /* synthetic */ C1398f f3680g;

            {
                this.f3680g = this;
            }

            @Override // androidx.lifecycle.InterfaceC0980q
            /* JADX INFO: renamed from: t */
            public final void mo924t(Object obj) {
                switch (i3) {
                    case 0:
                        C1398f c1398f = this.f3680g;
                        c1398f.getClass();
                        c1398f.f3682g.m416G("Messaging#onMessage", AbstractC0776a.m1415I((C0270B) obj), null);
                        break;
                    default:
                        this.f3680g.f3682g.m416G("Messaging#onTokenRefresh", (String) obj, null);
                        break;
                }
            }
        };
        this.f3685j = r4;
        final int i4 = 1;
        this.f3687l = new InterfaceC0980q(this) { // from class: h2.e

            /* JADX INFO: renamed from: g */
            public final /* synthetic */ C1398f f3680g;

            {
                this.f3680g = this;
            }

            @Override // androidx.lifecycle.InterfaceC0980q
            /* JADX INFO: renamed from: t */
            public final void mo924t(Object obj) {
                switch (i4) {
                    case 0:
                        C1398f c1398f = this.f3680g;
                        c1398f.getClass();
                        c1398f.f3682g.m416G("Messaging#onMessage", AbstractC0776a.m1415I((C0270B) obj), null);
                        break;
                    default:
                        this.f3680g.f3682g.m416G("Messaging#onTokenRefresh", (String) obj, null);
                        break;
                }
            }
        };
        this.f3684i.m2128c(r4);
        this.f3686k.m2128c(this.f3687l);
        FlutterFirebasePluginRegistry.registerPlugin("plugins.flutter.io/firebase_messaging", this);
    }

    @Override // io.flutter.plugins.firebase.core.FlutterFirebasePlugin
    public final AbstractC0804h getPluginConstantsForFirebaseApp(C1825g c1825g) {
        C0805i c0805i = new C0805i();
        FlutterFirebasePlugin.cachedThreadPool.execute(new RunnableC1381e(c1825g, c0805i, 1));
        return c0805i.f1990a;
    }

    @Override // p098b2.InterfaceC1036m
    /* JADX INFO: renamed from: h */
    public final void mo385h(C1024a c1024a, C0515c c0515c) {
        final int i3;
        final int i4;
        final int i5;
        final int i6;
        Object obj;
        C0813q c0813qM1033r;
        long jIntValue;
        long jIntValue2;
        i3 = 1;
        i4 = 3;
        i5 = 0;
        i6 = 2;
        String str = (String) c1024a.f2902g;
        str.getClass();
        obj = c1024a.f2903h;
        switch (str) {
            case "Messaging#getInitialMessage":
                final C0805i c0805i = new C0805i();
                FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable(this) { // from class: h2.c

                    /* JADX INFO: renamed from: g */
                    public final /* synthetic */ C1398f f3674g;

                    {
                        this.f3674g = this;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:80:0x017b A[PHI: r2
                      0x017b: PHI (r2v9 I1.B) = (r2v6 I1.B), (r2v11 I1.B) binds: [B:76:0x0168, B:78:0x0172] A[DONT_GENERATE, DONT_INLINE]] */
                    /* JADX WARN: Type inference failed for: r1v19, types: [int] */
                    /* JADX WARN: Type inference failed for: r1v23 */
                    /* JADX WARN: Type inference failed for: r1v24 */
                    /* JADX WARN: Type inference failed for: r1v25 */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void run() {
                        /*
                            Method dump skipped, instruction units count: 442
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: p119h2.RunnableC1395c.run():void");
                    }
                });
                c0813qM1033r = c0805i.f1990a;
                break;
            case "Messaging#setAutoInitEnabled":
                C0805i c0805i2 = new C0805i();
                FlutterFirebasePlugin.cachedThreadPool.execute(new RunnableC0295h(this, (Map) obj, c0805i2, 2));
                c0813qM1033r = c0805i2.f1990a;
                break;
            case "Messaging#deleteToken":
                C0805i c0805i3 = new C0805i();
                FlutterFirebasePlugin.cachedThreadPool.execute(new RunnableC1380d(c0805i3, 2));
                c0813qM1033r = c0805i3.f1990a;
                break;
            case "Messaging#unsubscribeFromTopic":
                final Map map = (Map) obj;
                final C0805i c0805i4 = new C0805i();
                FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: h2.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i5) {
                            case 0:
                                Map map2 = map;
                                C0805i c0805i5 = c0805i4;
                                try {
                                    FirebaseMessaging firebaseMessagingM2958d = FirebaseMessaging.m2958d();
                                    Object obj2 = map2.get("topic");
                                    Objects.requireNonNull(obj2);
                                    final String str2 = (String) obj2;
                                    C0813q c0813q = firebaseMessagingM2958d.f3428i;
                                    final int i7 = 1;
                                    InterfaceC0803g interfaceC0803g = new InterfaceC0803g() { // from class: I1.s
                                        @Override // p081W0.InterfaceC0803g
                                        /* JADX INFO: renamed from: a */
                                        public final C0813q mo406a(Object obj3) {
                                            String str3 = str2;
                                            C0281M c0281m = (C0281M) obj3;
                                            switch (i7) {
                                                case 0:
                                                    C0275G c0275g = FirebaseMessaging.f3417m;
                                                    c0281m.getClass();
                                                    C0813q c0813qM725d = c0281m.m725d(new C0278J("S", str3));
                                                    c0281m.m727f();
                                                    return c0813qM725d;
                                                default:
                                                    C0275G c0275g2 = FirebaseMessaging.f3417m;
                                                    c0281m.getClass();
                                                    C0813q c0813qM725d2 = c0281m.m725d(new C0278J("U", str3));
                                                    c0281m.m727f();
                                                    return c0813qM725d2;
                                            }
                                        }
                                    };
                                    c0813q.getClass();
                                    ExecutorC0812p executorC0812p = AbstractC0806j.f1991a;
                                    C0813q c0813q2 = new C0813q();
                                    c0813q.f2005b.m575e(new C0809m(executorC0812p, interfaceC0803g, c0813q2));
                                    c0813q.m1509p();
                                    AbstractC0511a.m1024b(c0813q2);
                                    c0805i5.m1495b(null);
                                } catch (Exception e) {
                                    c0805i5.m1494a(e);
                                    return;
                                }
                                break;
                            case 1:
                                Map map3 = map;
                                C0805i c0805i6 = c0805i4;
                                try {
                                    FirebaseMessaging firebaseMessagingM2958d2 = FirebaseMessaging.m2958d();
                                    Object obj3 = map3.get("enabled");
                                    Objects.requireNonNull(obj3);
                                    boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                                    firebaseMessagingM2958d2.getClass();
                                    C1825g c1825gM3738d = C1825g.m3738d();
                                    c1825gM3738d.m3742a();
                                    c1825gM3738d.f5092a.getSharedPreferences("com.google.firebase.messaging", 0).edit().putBoolean("export_to_big_query", zBooleanValue).apply();
                                    c0805i6.m1495b(null);
                                } catch (Exception e3) {
                                    c0805i6.m1494a(e3);
                                    return;
                                }
                                break;
                            case 2:
                                Map map4 = map;
                                C0805i c0805i7 = c0805i4;
                                try {
                                    FirebaseMessaging firebaseMessagingM2958d3 = FirebaseMessaging.m2958d();
                                    Object obj4 = map4.get("topic");
                                    Objects.requireNonNull(obj4);
                                    final String str3 = (String) obj4;
                                    C0813q c0813q3 = firebaseMessagingM2958d3.f3428i;
                                    final int i8 = 0;
                                    InterfaceC0803g interfaceC0803g2 = new InterfaceC0803g() { // from class: I1.s
                                        @Override // p081W0.InterfaceC0803g
                                        /* JADX INFO: renamed from: a */
                                        public final C0813q mo406a(Object obj32) {
                                            String str32 = str3;
                                            C0281M c0281m = (C0281M) obj32;
                                            switch (i8) {
                                                case 0:
                                                    C0275G c0275g = FirebaseMessaging.f3417m;
                                                    c0281m.getClass();
                                                    C0813q c0813qM725d = c0281m.m725d(new C0278J("S", str32));
                                                    c0281m.m727f();
                                                    return c0813qM725d;
                                                default:
                                                    C0275G c0275g2 = FirebaseMessaging.f3417m;
                                                    c0281m.getClass();
                                                    C0813q c0813qM725d2 = c0281m.m725d(new C0278J("U", str32));
                                                    c0281m.m727f();
                                                    return c0813qM725d2;
                                            }
                                        }
                                    };
                                    c0813q3.getClass();
                                    ExecutorC0812p executorC0812p2 = AbstractC0806j.f1991a;
                                    C0813q c0813q4 = new C0813q();
                                    c0813q3.f2005b.m575e(new C0809m(executorC0812p2, interfaceC0803g2, c0813q4));
                                    c0813q3.m1509p();
                                    AbstractC0511a.m1024b(c0813q4);
                                    c0805i7.m1495b(null);
                                } catch (Exception e4) {
                                    c0805i7.m1494a(e4);
                                    return;
                                }
                                break;
                            default:
                                Map map5 = map;
                                C0805i c0805i8 = c0805i4;
                                try {
                                    FirebaseMessaging.m2958d().m2965i(AbstractC0776a.m1455v(map5));
                                    c0805i8.m1495b(null);
                                } catch (Exception e5) {
                                    c0805i8.m1494a(e5);
                                }
                                break;
                        }
                    }
                });
                c0813qM1033r = c0805i4.f1990a;
                break;
            case "Messaging#subscribeToTopic":
                final Map map2 = (Map) obj;
                final C0805i c0805i5 = new C0805i();
                FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: h2.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i6) {
                            case 0:
                                Map map22 = map2;
                                C0805i c0805i52 = c0805i5;
                                try {
                                    FirebaseMessaging firebaseMessagingM2958d = FirebaseMessaging.m2958d();
                                    Object obj2 = map22.get("topic");
                                    Objects.requireNonNull(obj2);
                                    final String str2 = (String) obj2;
                                    C0813q c0813q = firebaseMessagingM2958d.f3428i;
                                    final int i7 = 1;
                                    InterfaceC0803g interfaceC0803g = new InterfaceC0803g() { // from class: I1.s
                                        @Override // p081W0.InterfaceC0803g
                                        /* JADX INFO: renamed from: a */
                                        public final C0813q mo406a(Object obj32) {
                                            String str32 = str2;
                                            C0281M c0281m = (C0281M) obj32;
                                            switch (i7) {
                                                case 0:
                                                    C0275G c0275g = FirebaseMessaging.f3417m;
                                                    c0281m.getClass();
                                                    C0813q c0813qM725d = c0281m.m725d(new C0278J("S", str32));
                                                    c0281m.m727f();
                                                    return c0813qM725d;
                                                default:
                                                    C0275G c0275g2 = FirebaseMessaging.f3417m;
                                                    c0281m.getClass();
                                                    C0813q c0813qM725d2 = c0281m.m725d(new C0278J("U", str32));
                                                    c0281m.m727f();
                                                    return c0813qM725d2;
                                            }
                                        }
                                    };
                                    c0813q.getClass();
                                    ExecutorC0812p executorC0812p = AbstractC0806j.f1991a;
                                    C0813q c0813q2 = new C0813q();
                                    c0813q.f2005b.m575e(new C0809m(executorC0812p, interfaceC0803g, c0813q2));
                                    c0813q.m1509p();
                                    AbstractC0511a.m1024b(c0813q2);
                                    c0805i52.m1495b(null);
                                } catch (Exception e) {
                                    c0805i52.m1494a(e);
                                    return;
                                }
                                break;
                            case 1:
                                Map map3 = map2;
                                C0805i c0805i6 = c0805i5;
                                try {
                                    FirebaseMessaging firebaseMessagingM2958d2 = FirebaseMessaging.m2958d();
                                    Object obj3 = map3.get("enabled");
                                    Objects.requireNonNull(obj3);
                                    boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                                    firebaseMessagingM2958d2.getClass();
                                    C1825g c1825gM3738d = C1825g.m3738d();
                                    c1825gM3738d.m3742a();
                                    c1825gM3738d.f5092a.getSharedPreferences("com.google.firebase.messaging", 0).edit().putBoolean("export_to_big_query", zBooleanValue).apply();
                                    c0805i6.m1495b(null);
                                } catch (Exception e3) {
                                    c0805i6.m1494a(e3);
                                    return;
                                }
                                break;
                            case 2:
                                Map map4 = map2;
                                C0805i c0805i7 = c0805i5;
                                try {
                                    FirebaseMessaging firebaseMessagingM2958d3 = FirebaseMessaging.m2958d();
                                    Object obj4 = map4.get("topic");
                                    Objects.requireNonNull(obj4);
                                    final String str3 = (String) obj4;
                                    C0813q c0813q3 = firebaseMessagingM2958d3.f3428i;
                                    final int i8 = 0;
                                    InterfaceC0803g interfaceC0803g2 = new InterfaceC0803g() { // from class: I1.s
                                        @Override // p081W0.InterfaceC0803g
                                        /* JADX INFO: renamed from: a */
                                        public final C0813q mo406a(Object obj32) {
                                            String str32 = str3;
                                            C0281M c0281m = (C0281M) obj32;
                                            switch (i8) {
                                                case 0:
                                                    C0275G c0275g = FirebaseMessaging.f3417m;
                                                    c0281m.getClass();
                                                    C0813q c0813qM725d = c0281m.m725d(new C0278J("S", str32));
                                                    c0281m.m727f();
                                                    return c0813qM725d;
                                                default:
                                                    C0275G c0275g2 = FirebaseMessaging.f3417m;
                                                    c0281m.getClass();
                                                    C0813q c0813qM725d2 = c0281m.m725d(new C0278J("U", str32));
                                                    c0281m.m727f();
                                                    return c0813qM725d2;
                                            }
                                        }
                                    };
                                    c0813q3.getClass();
                                    ExecutorC0812p executorC0812p2 = AbstractC0806j.f1991a;
                                    C0813q c0813q4 = new C0813q();
                                    c0813q3.f2005b.m575e(new C0809m(executorC0812p2, interfaceC0803g2, c0813q4));
                                    c0813q3.m1509p();
                                    AbstractC0511a.m1024b(c0813q4);
                                    c0805i7.m1495b(null);
                                } catch (Exception e4) {
                                    c0805i7.m1494a(e4);
                                    return;
                                }
                                break;
                            default:
                                Map map5 = map2;
                                C0805i c0805i8 = c0805i5;
                                try {
                                    FirebaseMessaging.m2958d().m2965i(AbstractC0776a.m1455v(map5));
                                    c0805i8.m1495b(null);
                                } catch (Exception e5) {
                                    c0805i8.m1494a(e5);
                                }
                                break;
                        }
                    }
                });
                c0813qM1033r = c0805i5.f1990a;
                break;
            case "Messaging#setDeliveryMetricsExportToBigQuery":
                final Map map3 = (Map) obj;
                final C0805i c0805i6 = new C0805i();
                FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: h2.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i3) {
                            case 0:
                                Map map22 = map3;
                                C0805i c0805i52 = c0805i6;
                                try {
                                    FirebaseMessaging firebaseMessagingM2958d = FirebaseMessaging.m2958d();
                                    Object obj2 = map22.get("topic");
                                    Objects.requireNonNull(obj2);
                                    final String str2 = (String) obj2;
                                    C0813q c0813q = firebaseMessagingM2958d.f3428i;
                                    final int i7 = 1;
                                    InterfaceC0803g interfaceC0803g = new InterfaceC0803g() { // from class: I1.s
                                        @Override // p081W0.InterfaceC0803g
                                        /* JADX INFO: renamed from: a */
                                        public final C0813q mo406a(Object obj32) {
                                            String str32 = str2;
                                            C0281M c0281m = (C0281M) obj32;
                                            switch (i7) {
                                                case 0:
                                                    C0275G c0275g = FirebaseMessaging.f3417m;
                                                    c0281m.getClass();
                                                    C0813q c0813qM725d = c0281m.m725d(new C0278J("S", str32));
                                                    c0281m.m727f();
                                                    return c0813qM725d;
                                                default:
                                                    C0275G c0275g2 = FirebaseMessaging.f3417m;
                                                    c0281m.getClass();
                                                    C0813q c0813qM725d2 = c0281m.m725d(new C0278J("U", str32));
                                                    c0281m.m727f();
                                                    return c0813qM725d2;
                                            }
                                        }
                                    };
                                    c0813q.getClass();
                                    ExecutorC0812p executorC0812p = AbstractC0806j.f1991a;
                                    C0813q c0813q2 = new C0813q();
                                    c0813q.f2005b.m575e(new C0809m(executorC0812p, interfaceC0803g, c0813q2));
                                    c0813q.m1509p();
                                    AbstractC0511a.m1024b(c0813q2);
                                    c0805i52.m1495b(null);
                                } catch (Exception e) {
                                    c0805i52.m1494a(e);
                                    return;
                                }
                                break;
                            case 1:
                                Map map32 = map3;
                                C0805i c0805i62 = c0805i6;
                                try {
                                    FirebaseMessaging firebaseMessagingM2958d2 = FirebaseMessaging.m2958d();
                                    Object obj3 = map32.get("enabled");
                                    Objects.requireNonNull(obj3);
                                    boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                                    firebaseMessagingM2958d2.getClass();
                                    C1825g c1825gM3738d = C1825g.m3738d();
                                    c1825gM3738d.m3742a();
                                    c1825gM3738d.f5092a.getSharedPreferences("com.google.firebase.messaging", 0).edit().putBoolean("export_to_big_query", zBooleanValue).apply();
                                    c0805i62.m1495b(null);
                                } catch (Exception e3) {
                                    c0805i62.m1494a(e3);
                                    return;
                                }
                                break;
                            case 2:
                                Map map4 = map3;
                                C0805i c0805i7 = c0805i6;
                                try {
                                    FirebaseMessaging firebaseMessagingM2958d3 = FirebaseMessaging.m2958d();
                                    Object obj4 = map4.get("topic");
                                    Objects.requireNonNull(obj4);
                                    final String str3 = (String) obj4;
                                    C0813q c0813q3 = firebaseMessagingM2958d3.f3428i;
                                    final int i8 = 0;
                                    InterfaceC0803g interfaceC0803g2 = new InterfaceC0803g() { // from class: I1.s
                                        @Override // p081W0.InterfaceC0803g
                                        /* JADX INFO: renamed from: a */
                                        public final C0813q mo406a(Object obj32) {
                                            String str32 = str3;
                                            C0281M c0281m = (C0281M) obj32;
                                            switch (i8) {
                                                case 0:
                                                    C0275G c0275g = FirebaseMessaging.f3417m;
                                                    c0281m.getClass();
                                                    C0813q c0813qM725d = c0281m.m725d(new C0278J("S", str32));
                                                    c0281m.m727f();
                                                    return c0813qM725d;
                                                default:
                                                    C0275G c0275g2 = FirebaseMessaging.f3417m;
                                                    c0281m.getClass();
                                                    C0813q c0813qM725d2 = c0281m.m725d(new C0278J("U", str32));
                                                    c0281m.m727f();
                                                    return c0813qM725d2;
                                            }
                                        }
                                    };
                                    c0813q3.getClass();
                                    ExecutorC0812p executorC0812p2 = AbstractC0806j.f1991a;
                                    C0813q c0813q4 = new C0813q();
                                    c0813q3.f2005b.m575e(new C0809m(executorC0812p2, interfaceC0803g2, c0813q4));
                                    c0813q3.m1509p();
                                    AbstractC0511a.m1024b(c0813q4);
                                    c0805i7.m1495b(null);
                                } catch (Exception e4) {
                                    c0805i7.m1494a(e4);
                                    return;
                                }
                                break;
                            default:
                                Map map5 = map3;
                                C0805i c0805i8 = c0805i6;
                                try {
                                    FirebaseMessaging.m2958d().m2965i(AbstractC0776a.m1455v(map5));
                                    c0805i8.m1495b(null);
                                } catch (Exception e5) {
                                    c0805i8.m1494a(e5);
                                }
                                break;
                        }
                    }
                });
                c0813qM1033r = c0805i6.f1990a;
                break;
            case "Messaging#startBackgroundIsolate":
                Map map4 = (Map) obj;
                Object obj2 = map4.get("pluginCallbackHandle");
                Object obj3 = map4.get("userCallbackHandle");
                if (obj2 instanceof Long) {
                    jIntValue = ((Long) obj2).longValue();
                } else {
                    if (!(obj2 instanceof Integer)) {
                        throw new IllegalArgumentException("Expected 'Long' or 'Integer' type for 'pluginCallbackHandle'.");
                    }
                    jIntValue = ((Integer) obj2).intValue();
                }
                if (obj3 instanceof Long) {
                    jIntValue2 = ((Long) obj3).longValue();
                } else {
                    if (!(obj3 instanceof Integer)) {
                        throw new IllegalArgumentException("Expected 'Long' or 'Integer' type for 'userCallbackHandle'.");
                    }
                    jIntValue2 = ((Integer) obj3).intValue();
                }
                AbstractActivityC0657d abstractActivityC0657d = this.f3683h;
                C0087k c0087kM375c = abstractActivityC0657d != null ? C0087k.m375c(abstractActivityC0657d.getIntent()) : null;
                List list = FlutterFirebaseMessagingBackgroundService.f4113m;
                AbstractC0511a.f1193e.getSharedPreferences("io.flutter.firebase.messaging.callback", 0).edit().putLong("callback_handle", jIntValue).apply();
                AbstractC0511a.f1193e.getSharedPreferences("io.flutter.firebase.messaging.callback", 0).edit().putLong("user_callback_handle", jIntValue2).apply();
                if (FlutterFirebaseMessagingBackgroundService.f4114n != null) {
                    Log.w("FLTFireMsgService", "Attempted to start a duplicate background isolate. Returning...");
                } else {
                    C0098d c0098d = new C0098d(26);
                    FlutterFirebaseMessagingBackgroundService.f4114n = c0098d;
                    c0098d.m425R(jIntValue, c0087kM375c);
                }
                c0813qM1033r = AbstractC0511a.m1033r(null);
                break;
            case "Messaging#sendMessage":
                final Map map5 = (Map) obj;
                final C0805i c0805i7 = new C0805i();
                FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: h2.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i4) {
                            case 0:
                                Map map22 = map5;
                                C0805i c0805i52 = c0805i7;
                                try {
                                    FirebaseMessaging firebaseMessagingM2958d = FirebaseMessaging.m2958d();
                                    Object obj22 = map22.get("topic");
                                    Objects.requireNonNull(obj22);
                                    final String str2 = (String) obj22;
                                    C0813q c0813q = firebaseMessagingM2958d.f3428i;
                                    final int i7 = 1;
                                    InterfaceC0803g interfaceC0803g = new InterfaceC0803g() { // from class: I1.s
                                        @Override // p081W0.InterfaceC0803g
                                        /* JADX INFO: renamed from: a */
                                        public final C0813q mo406a(Object obj32) {
                                            String str32 = str2;
                                            C0281M c0281m = (C0281M) obj32;
                                            switch (i7) {
                                                case 0:
                                                    C0275G c0275g = FirebaseMessaging.f3417m;
                                                    c0281m.getClass();
                                                    C0813q c0813qM725d = c0281m.m725d(new C0278J("S", str32));
                                                    c0281m.m727f();
                                                    return c0813qM725d;
                                                default:
                                                    C0275G c0275g2 = FirebaseMessaging.f3417m;
                                                    c0281m.getClass();
                                                    C0813q c0813qM725d2 = c0281m.m725d(new C0278J("U", str32));
                                                    c0281m.m727f();
                                                    return c0813qM725d2;
                                            }
                                        }
                                    };
                                    c0813q.getClass();
                                    ExecutorC0812p executorC0812p = AbstractC0806j.f1991a;
                                    C0813q c0813q2 = new C0813q();
                                    c0813q.f2005b.m575e(new C0809m(executorC0812p, interfaceC0803g, c0813q2));
                                    c0813q.m1509p();
                                    AbstractC0511a.m1024b(c0813q2);
                                    c0805i52.m1495b(null);
                                } catch (Exception e) {
                                    c0805i52.m1494a(e);
                                    return;
                                }
                                break;
                            case 1:
                                Map map32 = map5;
                                C0805i c0805i62 = c0805i7;
                                try {
                                    FirebaseMessaging firebaseMessagingM2958d2 = FirebaseMessaging.m2958d();
                                    Object obj32 = map32.get("enabled");
                                    Objects.requireNonNull(obj32);
                                    boolean zBooleanValue = ((Boolean) obj32).booleanValue();
                                    firebaseMessagingM2958d2.getClass();
                                    C1825g c1825gM3738d = C1825g.m3738d();
                                    c1825gM3738d.m3742a();
                                    c1825gM3738d.f5092a.getSharedPreferences("com.google.firebase.messaging", 0).edit().putBoolean("export_to_big_query", zBooleanValue).apply();
                                    c0805i62.m1495b(null);
                                } catch (Exception e3) {
                                    c0805i62.m1494a(e3);
                                    return;
                                }
                                break;
                            case 2:
                                Map map42 = map5;
                                C0805i c0805i72 = c0805i7;
                                try {
                                    FirebaseMessaging firebaseMessagingM2958d3 = FirebaseMessaging.m2958d();
                                    Object obj4 = map42.get("topic");
                                    Objects.requireNonNull(obj4);
                                    final String str3 = (String) obj4;
                                    C0813q c0813q3 = firebaseMessagingM2958d3.f3428i;
                                    final int i8 = 0;
                                    InterfaceC0803g interfaceC0803g2 = new InterfaceC0803g() { // from class: I1.s
                                        @Override // p081W0.InterfaceC0803g
                                        /* JADX INFO: renamed from: a */
                                        public final C0813q mo406a(Object obj322) {
                                            String str32 = str3;
                                            C0281M c0281m = (C0281M) obj322;
                                            switch (i8) {
                                                case 0:
                                                    C0275G c0275g = FirebaseMessaging.f3417m;
                                                    c0281m.getClass();
                                                    C0813q c0813qM725d = c0281m.m725d(new C0278J("S", str32));
                                                    c0281m.m727f();
                                                    return c0813qM725d;
                                                default:
                                                    C0275G c0275g2 = FirebaseMessaging.f3417m;
                                                    c0281m.getClass();
                                                    C0813q c0813qM725d2 = c0281m.m725d(new C0278J("U", str32));
                                                    c0281m.m727f();
                                                    return c0813qM725d2;
                                            }
                                        }
                                    };
                                    c0813q3.getClass();
                                    ExecutorC0812p executorC0812p2 = AbstractC0806j.f1991a;
                                    C0813q c0813q4 = new C0813q();
                                    c0813q3.f2005b.m575e(new C0809m(executorC0812p2, interfaceC0803g2, c0813q4));
                                    c0813q3.m1509p();
                                    AbstractC0511a.m1024b(c0813q4);
                                    c0805i72.m1495b(null);
                                } catch (Exception e4) {
                                    c0805i72.m1494a(e4);
                                    return;
                                }
                                break;
                            default:
                                Map map52 = map5;
                                C0805i c0805i8 = c0805i7;
                                try {
                                    FirebaseMessaging.m2958d().m2965i(AbstractC0776a.m1455v(map52));
                                    c0805i8.m1495b(null);
                                } catch (Exception e5) {
                                    c0805i8.m1494a(e5);
                                }
                                break;
                        }
                    }
                });
                c0813qM1033r = c0805i7.f1990a;
                break;
            case "Messaging#requestPermission":
                if (Build.VERSION.SDK_INT < 33) {
                    final C0805i c0805i8 = new C0805i();
                    FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable(this) { // from class: h2.c

                        /* JADX INFO: renamed from: g */
                        public final /* synthetic */ C1398f f3674g;

                        {
                            this.f3674g = this;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Removed duplicated region for block: B:80:0x017b A[PHI: r2
                          0x017b: PHI (r2v9 I1.B) = (r2v6 I1.B), (r2v11 I1.B) binds: [B:76:0x0168, B:78:0x0172] A[DONT_GENERATE, DONT_INLINE]] */
                        /* JADX WARN: Type inference failed for: r1v19, types: [int] */
                        /* JADX WARN: Type inference failed for: r1v23 */
                        /* JADX WARN: Type inference failed for: r1v24 */
                        /* JADX WARN: Type inference failed for: r1v25 */
                        @Override // java.lang.Runnable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void run() {
                            /*
                                Method dump skipped, instruction units count: 442
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: p119h2.RunnableC1395c.run():void");
                        }
                    });
                    c0813qM1033r = c0805i8.f1990a;
                    break;
                } else {
                    final C0805i c0805i9 = new C0805i();
                    FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable(this) { // from class: h2.c

                        /* JADX INFO: renamed from: g */
                        public final /* synthetic */ C1398f f3674g;

                        {
                            this.f3674g = this;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Removed duplicated region for block: B:80:0x017b A[PHI: r2
                          0x017b: PHI (r2v9 I1.B) = (r2v6 I1.B), (r2v11 I1.B) binds: [B:76:0x0168, B:78:0x0172] A[DONT_GENERATE, DONT_INLINE]] */
                        /* JADX WARN: Type inference failed for: r1v19, types: [int] */
                        /* JADX WARN: Type inference failed for: r1v23 */
                        /* JADX WARN: Type inference failed for: r1v24 */
                        /* JADX WARN: Type inference failed for: r1v25 */
                        @Override // java.lang.Runnable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void run() {
                            /*
                                Method dump skipped, instruction units count: 442
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: p119h2.RunnableC1395c.run():void");
                        }
                    });
                    c0813qM1033r = c0805i9.f1990a;
                    break;
                }
                break;
            case "Messaging#getNotificationSettings":
                final C0805i c0805i10 = new C0805i();
                FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable(this) { // from class: h2.c

                    /* JADX INFO: renamed from: g */
                    public final /* synthetic */ C1398f f3674g;

                    {
                        this.f3674g = this;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:80:0x017b A[PHI: r2
                      0x017b: PHI (r2v9 I1.B) = (r2v6 I1.B), (r2v11 I1.B) binds: [B:76:0x0168, B:78:0x0172] A[DONT_GENERATE, DONT_INLINE]] */
                    /* JADX WARN: Type inference failed for: r1v19, types: [int] */
                    /* JADX WARN: Type inference failed for: r1v23 */
                    /* JADX WARN: Type inference failed for: r1v24 */
                    /* JADX WARN: Type inference failed for: r1v25 */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void run() {
                        /*
                            Method dump skipped, instruction units count: 442
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: p119h2.RunnableC1395c.run():void");
                    }
                });
                c0813qM1033r = c0805i10.f1990a;
                break;
            case "Messaging#getToken":
                final C0805i c0805i11 = new C0805i();
                FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable(this) { // from class: h2.c

                    /* JADX INFO: renamed from: g */
                    public final /* synthetic */ C1398f f3674g;

                    {
                        this.f3674g = this;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:80:0x017b A[PHI: r2
                      0x017b: PHI (r2v9 I1.B) = (r2v6 I1.B), (r2v11 I1.B) binds: [B:76:0x0168, B:78:0x0172] A[DONT_GENERATE, DONT_INLINE]] */
                    /* JADX WARN: Type inference failed for: r1v19, types: [int] */
                    /* JADX WARN: Type inference failed for: r1v23 */
                    /* JADX WARN: Type inference failed for: r1v24 */
                    /* JADX WARN: Type inference failed for: r1v25 */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void run() {
                        /*
                            Method dump skipped, instruction units count: 442
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: p119h2.RunnableC1395c.run():void");
                    }
                });
                c0813qM1033r = c0805i11.f1990a;
                break;
            default:
                c0515c.mo1062c();
                return;
        }
        c0813qM1033r.m1500g(new C0294g(this, 5, c0515c));
    }
}
