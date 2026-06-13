package h2;

import I1.B;
import I1.C;
import I1.C0032g;
import I1.RunnableC0033h;
import R1.AbstractActivityC0099d;
import android.os.Build;
import android.util.Log;
import androidx.lifecycle.q;
import b2.C0184a;
import b2.p;
import com.google.firebase.messaging.FirebaseMessaging;
import g2.RunnableC0337d;
import g2.RunnableC0338e;
import io.flutter.plugins.firebase.core.FlutterFirebasePlugin;
import io.flutter.plugins.firebase.core.FlutterFirebasePluginRegistry;
import io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingBackgroundService;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: h2.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0349f implements FlutterFirebasePlugin, b2.m, p, X1.a, Y1.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f3526f = new HashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public C0.d f3527g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public AbstractActivityC0099d f3528h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final androidx.lifecycle.p f3529i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public C0348e f3530j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final androidx.lifecycle.p f3531k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public C0348e f3532l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public B f3533m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Map f3534n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public C0350g f3535o;

    public C0349f() {
        if (androidx.lifecycle.p.f2567l == null) {
            androidx.lifecycle.p.f2567l = new androidx.lifecycle.p();
        }
        this.f3529i = androidx.lifecycle.p.f2567l;
        if (androidx.lifecycle.p.f2568m == null) {
            androidx.lifecycle.p.f2568m = new androidx.lifecycle.p();
        }
        this.f3531k = androidx.lifecycle.p.f2568m;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0055 A[PHI: r3
      0x0055: PHI (r3v2 I1.B) = (r3v1 I1.B), (r3v1 I1.B), (r3v4 I1.B) binds: [B:11:0x002c, B:13:0x0036, B:15:0x004b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // b2.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean a(android.content.Intent r9) {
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
            java.util.HashMap r2 = io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingReceiver.f3935a
            java.lang.Object r3 = r2.get(r0)
            I1.B r3 = (I1.B) r3
            java.lang.String r4 = "notification"
            r5 = 0
            if (r3 != 0) goto L55
            I1.G r6 = I1.G.c()
            java.util.HashMap r6 = r6.b(r0)
            if (r6 == 0) goto L55
            I1.B r3 = T2.a.v(r6)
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
            r8.f3533m = r3
            r8.f3534n = r6
            r2.remove(r0)
            java.util.HashMap r0 = T2.a.I(r3)
            I1.A r1 = r3.c()
            if (r1 != 0) goto L71
            java.util.Map r1 = r8.f3534n
            if (r1 == 0) goto L71
            r0.put(r4, r1)
        L71:
            C0.d r1 = r8.f3527g
            java.lang.String r2 = "Messaging#onMessageOpenedApp"
            r1.G(r2, r0, r5)
            R1.d r0 = r8.f3528h
            r0.setIntent(r9)
            r9 = 1
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: h2.C0349f.a(android.content.Intent):boolean");
    }

    @Override // Y1.a
    public final void b() {
        this.f3528h = null;
    }

    @Override // Y1.a
    public final void c() {
        this.f3528h = null;
    }

    @Override // X1.a
    public final void d(C c3) {
        this.f3531k.e(this.f3532l);
        this.f3529i.e(this.f3530j);
    }

    @Override // io.flutter.plugins.firebase.core.FlutterFirebasePlugin
    public final W0.h didReinitializeFirebaseCore() {
        W0.i iVar = new W0.i();
        FlutterFirebasePlugin.cachedThreadPool.execute(new RunnableC0337d(iVar, 1));
        return iVar.f1900a;
    }

    @Override // Y1.a
    public final void e(e1.n nVar) {
        ((HashSet) nVar.f3356d).add(this);
        ((HashSet) nVar.f3354b).add(this.f3535o);
        AbstractActivityC0099d abstractActivityC0099d = (AbstractActivityC0099d) nVar.f3353a;
        this.f3528h = abstractActivityC0099d;
        if (abstractActivityC0099d.getIntent() == null || this.f3528h.getIntent().getExtras() == null || (this.f3528h.getIntent().getFlags() & 1048576) == 1048576) {
            return;
        }
        a(this.f3528h.getIntent());
    }

    @Override // Y1.a
    public final void f(e1.n nVar) {
        ((HashSet) nVar.f3356d).add(this);
        this.f3528h = (AbstractActivityC0099d) nVar.f3353a;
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
    @Override // X1.a
    public final void g(C c3) {
        C0.d dVar = new C0.d((b2.g) c3.f513g, "plugins.flutter.io/firebase_messaging");
        this.f3527g = dVar;
        dVar.P(this);
        C0350g c0350g = new C0350g();
        c0350g.f3537b = false;
        this.f3535o = c0350g;
        final int i3 = 0;
        ?? r4 = new q(this) { // from class: h2.e

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public final /* synthetic */ C0349f f3525g;

            {
                this.f3525g = this;
            }

            @Override // androidx.lifecycle.q
            public final void t(Object obj) {
                switch (i3) {
                    case 0:
                        C0349f c0349f = this.f3525g;
                        c0349f.getClass();
                        c0349f.f3527g.G("Messaging#onMessage", T2.a.I((B) obj), null);
                        break;
                    default:
                        this.f3525g.f3527g.G("Messaging#onTokenRefresh", (String) obj, null);
                        break;
                }
            }
        };
        this.f3530j = r4;
        final int i4 = 1;
        this.f3532l = new q(this) { // from class: h2.e

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public final /* synthetic */ C0349f f3525g;

            {
                this.f3525g = this;
            }

            @Override // androidx.lifecycle.q
            public final void t(Object obj) {
                switch (i4) {
                    case 0:
                        C0349f c0349f = this.f3525g;
                        c0349f.getClass();
                        c0349f.f3527g.G("Messaging#onMessage", T2.a.I((B) obj), null);
                        break;
                    default:
                        this.f3525g.f3527g.G("Messaging#onTokenRefresh", (String) obj, null);
                        break;
                }
            }
        };
        this.f3529i.c(r4);
        this.f3531k.c(this.f3532l);
        FlutterFirebasePluginRegistry.registerPlugin("plugins.flutter.io/firebase_messaging", this);
    }

    @Override // io.flutter.plugins.firebase.core.FlutterFirebasePlugin
    public final W0.h getPluginConstantsForFirebaseApp(m1.g gVar) {
        W0.i iVar = new W0.i();
        FlutterFirebasePlugin.cachedThreadPool.execute(new RunnableC0338e(gVar, iVar, 1));
        return iVar.f1900a;
    }

    @Override // b2.m
    public final void h(C0184a c0184a, M1.c cVar) {
        final int i3;
        final int i4;
        final int i5;
        final int i6;
        Object obj;
        W0.q qVarR;
        long jIntValue;
        long jIntValue2;
        i3 = 1;
        i4 = 3;
        i5 = 0;
        i6 = 2;
        String str = (String) c0184a.f2767g;
        str.getClass();
        obj = c0184a.f2768h;
        switch (str) {
            case "Messaging#getInitialMessage":
                final W0.i iVar = new W0.i();
                FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable(this) { // from class: h2.c

                    /* JADX INFO: renamed from: g, reason: collision with root package name */
                    public final /* synthetic */ C0349f f3519g;

                    {
                        this.f3519g = this;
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
                        throw new UnsupportedOperationException("Method not decompiled: h2.RunnableC0346c.run():void");
                    }
                });
                qVarR = iVar.f1900a;
                break;
            case "Messaging#setAutoInitEnabled":
                W0.i iVar2 = new W0.i();
                FlutterFirebasePlugin.cachedThreadPool.execute(new RunnableC0033h(this, (Map) obj, iVar2, 2));
                qVarR = iVar2.f1900a;
                break;
            case "Messaging#deleteToken":
                W0.i iVar3 = new W0.i();
                FlutterFirebasePlugin.cachedThreadPool.execute(new RunnableC0337d(iVar3, 2));
                qVarR = iVar3.f1900a;
                break;
            case "Messaging#unsubscribeFromTopic":
                final Map map = (Map) obj;
                final W0.i iVar4 = new W0.i();
                FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: h2.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i5) {
                            case 0:
                                Map map2 = map;
                                W0.i iVar5 = iVar4;
                                try {
                                    FirebaseMessaging firebaseMessagingD = FirebaseMessaging.d();
                                    Object obj2 = map2.get("topic");
                                    Objects.requireNonNull(obj2);
                                    final String str2 = (String) obj2;
                                    W0.q qVar = firebaseMessagingD.f3279i;
                                    final int i7 = 1;
                                    W0.g gVar = new W0.g() { // from class: I1.s
                                        @Override // W0.g
                                        public final W0.q a(Object obj3) {
                                            String str3 = str2;
                                            M m3 = (M) obj3;
                                            switch (i7) {
                                                case 0:
                                                    G g3 = FirebaseMessaging.f3269m;
                                                    m3.getClass();
                                                    W0.q qVarD = m3.d(new J("S", str3));
                                                    m3.f();
                                                    return qVarD;
                                                default:
                                                    G g4 = FirebaseMessaging.f3269m;
                                                    m3.getClass();
                                                    W0.q qVarD2 = m3.d(new J("U", str3));
                                                    m3.f();
                                                    return qVarD2;
                                            }
                                        }
                                    };
                                    qVar.getClass();
                                    W0.p pVar = W0.j.f1901a;
                                    W0.q qVar2 = new W0.q();
                                    qVar.f1915b.e(new W0.m(pVar, gVar, qVar2));
                                    qVar.p();
                                    M0.a.b(qVar2);
                                    iVar5.b(null);
                                } catch (Exception e) {
                                    iVar5.a(e);
                                    return;
                                }
                                break;
                            case 1:
                                Map map3 = map;
                                W0.i iVar6 = iVar4;
                                try {
                                    FirebaseMessaging firebaseMessagingD2 = FirebaseMessaging.d();
                                    Object obj3 = map3.get("enabled");
                                    Objects.requireNonNull(obj3);
                                    boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                                    firebaseMessagingD2.getClass();
                                    m1.g gVarD = m1.g.d();
                                    gVarD.a();
                                    gVarD.f4863a.getSharedPreferences("com.google.firebase.messaging", 0).edit().putBoolean("export_to_big_query", zBooleanValue).apply();
                                    iVar6.b(null);
                                } catch (Exception e3) {
                                    iVar6.a(e3);
                                    return;
                                }
                                break;
                            case 2:
                                Map map4 = map;
                                W0.i iVar7 = iVar4;
                                try {
                                    FirebaseMessaging firebaseMessagingD3 = FirebaseMessaging.d();
                                    Object obj4 = map4.get("topic");
                                    Objects.requireNonNull(obj4);
                                    final String str3 = (String) obj4;
                                    W0.q qVar3 = firebaseMessagingD3.f3279i;
                                    final int i8 = 0;
                                    W0.g gVar2 = new W0.g() { // from class: I1.s
                                        @Override // W0.g
                                        public final W0.q a(Object obj32) {
                                            String str32 = str3;
                                            M m3 = (M) obj32;
                                            switch (i8) {
                                                case 0:
                                                    G g3 = FirebaseMessaging.f3269m;
                                                    m3.getClass();
                                                    W0.q qVarD = m3.d(new J("S", str32));
                                                    m3.f();
                                                    return qVarD;
                                                default:
                                                    G g4 = FirebaseMessaging.f3269m;
                                                    m3.getClass();
                                                    W0.q qVarD2 = m3.d(new J("U", str32));
                                                    m3.f();
                                                    return qVarD2;
                                            }
                                        }
                                    };
                                    qVar3.getClass();
                                    W0.p pVar2 = W0.j.f1901a;
                                    W0.q qVar4 = new W0.q();
                                    qVar3.f1915b.e(new W0.m(pVar2, gVar2, qVar4));
                                    qVar3.p();
                                    M0.a.b(qVar4);
                                    iVar7.b(null);
                                } catch (Exception e4) {
                                    iVar7.a(e4);
                                    return;
                                }
                                break;
                            default:
                                Map map5 = map;
                                W0.i iVar8 = iVar4;
                                try {
                                    FirebaseMessaging.d().i(T2.a.v(map5));
                                    iVar8.b(null);
                                } catch (Exception e5) {
                                    iVar8.a(e5);
                                }
                                break;
                        }
                    }
                });
                qVarR = iVar4.f1900a;
                break;
            case "Messaging#subscribeToTopic":
                final Map map2 = (Map) obj;
                final W0.i iVar5 = new W0.i();
                FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: h2.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i6) {
                            case 0:
                                Map map22 = map2;
                                W0.i iVar52 = iVar5;
                                try {
                                    FirebaseMessaging firebaseMessagingD = FirebaseMessaging.d();
                                    Object obj2 = map22.get("topic");
                                    Objects.requireNonNull(obj2);
                                    final String str2 = (String) obj2;
                                    W0.q qVar = firebaseMessagingD.f3279i;
                                    final int i7 = 1;
                                    W0.g gVar = new W0.g() { // from class: I1.s
                                        @Override // W0.g
                                        public final W0.q a(Object obj32) {
                                            String str32 = str2;
                                            M m3 = (M) obj32;
                                            switch (i7) {
                                                case 0:
                                                    G g3 = FirebaseMessaging.f3269m;
                                                    m3.getClass();
                                                    W0.q qVarD = m3.d(new J("S", str32));
                                                    m3.f();
                                                    return qVarD;
                                                default:
                                                    G g4 = FirebaseMessaging.f3269m;
                                                    m3.getClass();
                                                    W0.q qVarD2 = m3.d(new J("U", str32));
                                                    m3.f();
                                                    return qVarD2;
                                            }
                                        }
                                    };
                                    qVar.getClass();
                                    W0.p pVar = W0.j.f1901a;
                                    W0.q qVar2 = new W0.q();
                                    qVar.f1915b.e(new W0.m(pVar, gVar, qVar2));
                                    qVar.p();
                                    M0.a.b(qVar2);
                                    iVar52.b(null);
                                } catch (Exception e) {
                                    iVar52.a(e);
                                    return;
                                }
                                break;
                            case 1:
                                Map map3 = map2;
                                W0.i iVar6 = iVar5;
                                try {
                                    FirebaseMessaging firebaseMessagingD2 = FirebaseMessaging.d();
                                    Object obj3 = map3.get("enabled");
                                    Objects.requireNonNull(obj3);
                                    boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                                    firebaseMessagingD2.getClass();
                                    m1.g gVarD = m1.g.d();
                                    gVarD.a();
                                    gVarD.f4863a.getSharedPreferences("com.google.firebase.messaging", 0).edit().putBoolean("export_to_big_query", zBooleanValue).apply();
                                    iVar6.b(null);
                                } catch (Exception e3) {
                                    iVar6.a(e3);
                                    return;
                                }
                                break;
                            case 2:
                                Map map4 = map2;
                                W0.i iVar7 = iVar5;
                                try {
                                    FirebaseMessaging firebaseMessagingD3 = FirebaseMessaging.d();
                                    Object obj4 = map4.get("topic");
                                    Objects.requireNonNull(obj4);
                                    final String str3 = (String) obj4;
                                    W0.q qVar3 = firebaseMessagingD3.f3279i;
                                    final int i8 = 0;
                                    W0.g gVar2 = new W0.g() { // from class: I1.s
                                        @Override // W0.g
                                        public final W0.q a(Object obj32) {
                                            String str32 = str3;
                                            M m3 = (M) obj32;
                                            switch (i8) {
                                                case 0:
                                                    G g3 = FirebaseMessaging.f3269m;
                                                    m3.getClass();
                                                    W0.q qVarD = m3.d(new J("S", str32));
                                                    m3.f();
                                                    return qVarD;
                                                default:
                                                    G g4 = FirebaseMessaging.f3269m;
                                                    m3.getClass();
                                                    W0.q qVarD2 = m3.d(new J("U", str32));
                                                    m3.f();
                                                    return qVarD2;
                                            }
                                        }
                                    };
                                    qVar3.getClass();
                                    W0.p pVar2 = W0.j.f1901a;
                                    W0.q qVar4 = new W0.q();
                                    qVar3.f1915b.e(new W0.m(pVar2, gVar2, qVar4));
                                    qVar3.p();
                                    M0.a.b(qVar4);
                                    iVar7.b(null);
                                } catch (Exception e4) {
                                    iVar7.a(e4);
                                    return;
                                }
                                break;
                            default:
                                Map map5 = map2;
                                W0.i iVar8 = iVar5;
                                try {
                                    FirebaseMessaging.d().i(T2.a.v(map5));
                                    iVar8.b(null);
                                } catch (Exception e5) {
                                    iVar8.a(e5);
                                }
                                break;
                        }
                    }
                });
                qVarR = iVar5.f1900a;
                break;
            case "Messaging#setDeliveryMetricsExportToBigQuery":
                final Map map3 = (Map) obj;
                final W0.i iVar6 = new W0.i();
                FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: h2.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i3) {
                            case 0:
                                Map map22 = map3;
                                W0.i iVar52 = iVar6;
                                try {
                                    FirebaseMessaging firebaseMessagingD = FirebaseMessaging.d();
                                    Object obj2 = map22.get("topic");
                                    Objects.requireNonNull(obj2);
                                    final String str2 = (String) obj2;
                                    W0.q qVar = firebaseMessagingD.f3279i;
                                    final int i7 = 1;
                                    W0.g gVar = new W0.g() { // from class: I1.s
                                        @Override // W0.g
                                        public final W0.q a(Object obj32) {
                                            String str32 = str2;
                                            M m3 = (M) obj32;
                                            switch (i7) {
                                                case 0:
                                                    G g3 = FirebaseMessaging.f3269m;
                                                    m3.getClass();
                                                    W0.q qVarD = m3.d(new J("S", str32));
                                                    m3.f();
                                                    return qVarD;
                                                default:
                                                    G g4 = FirebaseMessaging.f3269m;
                                                    m3.getClass();
                                                    W0.q qVarD2 = m3.d(new J("U", str32));
                                                    m3.f();
                                                    return qVarD2;
                                            }
                                        }
                                    };
                                    qVar.getClass();
                                    W0.p pVar = W0.j.f1901a;
                                    W0.q qVar2 = new W0.q();
                                    qVar.f1915b.e(new W0.m(pVar, gVar, qVar2));
                                    qVar.p();
                                    M0.a.b(qVar2);
                                    iVar52.b(null);
                                } catch (Exception e) {
                                    iVar52.a(e);
                                    return;
                                }
                                break;
                            case 1:
                                Map map32 = map3;
                                W0.i iVar62 = iVar6;
                                try {
                                    FirebaseMessaging firebaseMessagingD2 = FirebaseMessaging.d();
                                    Object obj3 = map32.get("enabled");
                                    Objects.requireNonNull(obj3);
                                    boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                                    firebaseMessagingD2.getClass();
                                    m1.g gVarD = m1.g.d();
                                    gVarD.a();
                                    gVarD.f4863a.getSharedPreferences("com.google.firebase.messaging", 0).edit().putBoolean("export_to_big_query", zBooleanValue).apply();
                                    iVar62.b(null);
                                } catch (Exception e3) {
                                    iVar62.a(e3);
                                    return;
                                }
                                break;
                            case 2:
                                Map map4 = map3;
                                W0.i iVar7 = iVar6;
                                try {
                                    FirebaseMessaging firebaseMessagingD3 = FirebaseMessaging.d();
                                    Object obj4 = map4.get("topic");
                                    Objects.requireNonNull(obj4);
                                    final String str3 = (String) obj4;
                                    W0.q qVar3 = firebaseMessagingD3.f3279i;
                                    final int i8 = 0;
                                    W0.g gVar2 = new W0.g() { // from class: I1.s
                                        @Override // W0.g
                                        public final W0.q a(Object obj32) {
                                            String str32 = str3;
                                            M m3 = (M) obj32;
                                            switch (i8) {
                                                case 0:
                                                    G g3 = FirebaseMessaging.f3269m;
                                                    m3.getClass();
                                                    W0.q qVarD = m3.d(new J("S", str32));
                                                    m3.f();
                                                    return qVarD;
                                                default:
                                                    G g4 = FirebaseMessaging.f3269m;
                                                    m3.getClass();
                                                    W0.q qVarD2 = m3.d(new J("U", str32));
                                                    m3.f();
                                                    return qVarD2;
                                            }
                                        }
                                    };
                                    qVar3.getClass();
                                    W0.p pVar2 = W0.j.f1901a;
                                    W0.q qVar4 = new W0.q();
                                    qVar3.f1915b.e(new W0.m(pVar2, gVar2, qVar4));
                                    qVar3.p();
                                    M0.a.b(qVar4);
                                    iVar7.b(null);
                                } catch (Exception e4) {
                                    iVar7.a(e4);
                                    return;
                                }
                                break;
                            default:
                                Map map5 = map3;
                                W0.i iVar8 = iVar6;
                                try {
                                    FirebaseMessaging.d().i(T2.a.v(map5));
                                    iVar8.b(null);
                                } catch (Exception e5) {
                                    iVar8.a(e5);
                                }
                                break;
                        }
                    }
                });
                qVarR = iVar6.f1900a;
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
                AbstractActivityC0099d abstractActivityC0099d = this.f3528h;
                C.k kVarC = abstractActivityC0099d != null ? C.k.c(abstractActivityC0099d.getIntent()) : null;
                List list = FlutterFirebaseMessagingBackgroundService.f3933m;
                M0.a.e.getSharedPreferences("io.flutter.firebase.messaging.callback", 0).edit().putLong("callback_handle", jIntValue).apply();
                M0.a.e.getSharedPreferences("io.flutter.firebase.messaging.callback", 0).edit().putLong("user_callback_handle", jIntValue2).apply();
                if (FlutterFirebaseMessagingBackgroundService.f3934n != null) {
                    Log.w("FLTFireMsgService", "Attempted to start a duplicate background isolate. Returning...");
                } else {
                    C0.d dVar = new C0.d(26);
                    FlutterFirebaseMessagingBackgroundService.f3934n = dVar;
                    dVar.R(jIntValue, kVarC);
                }
                qVarR = M0.a.r(null);
                break;
            case "Messaging#sendMessage":
                final Map map5 = (Map) obj;
                final W0.i iVar7 = new W0.i();
                FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: h2.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i4) {
                            case 0:
                                Map map22 = map5;
                                W0.i iVar52 = iVar7;
                                try {
                                    FirebaseMessaging firebaseMessagingD = FirebaseMessaging.d();
                                    Object obj22 = map22.get("topic");
                                    Objects.requireNonNull(obj22);
                                    final String str2 = (String) obj22;
                                    W0.q qVar = firebaseMessagingD.f3279i;
                                    final int i7 = 1;
                                    W0.g gVar = new W0.g() { // from class: I1.s
                                        @Override // W0.g
                                        public final W0.q a(Object obj32) {
                                            String str32 = str2;
                                            M m3 = (M) obj32;
                                            switch (i7) {
                                                case 0:
                                                    G g3 = FirebaseMessaging.f3269m;
                                                    m3.getClass();
                                                    W0.q qVarD = m3.d(new J("S", str32));
                                                    m3.f();
                                                    return qVarD;
                                                default:
                                                    G g4 = FirebaseMessaging.f3269m;
                                                    m3.getClass();
                                                    W0.q qVarD2 = m3.d(new J("U", str32));
                                                    m3.f();
                                                    return qVarD2;
                                            }
                                        }
                                    };
                                    qVar.getClass();
                                    W0.p pVar = W0.j.f1901a;
                                    W0.q qVar2 = new W0.q();
                                    qVar.f1915b.e(new W0.m(pVar, gVar, qVar2));
                                    qVar.p();
                                    M0.a.b(qVar2);
                                    iVar52.b(null);
                                } catch (Exception e) {
                                    iVar52.a(e);
                                    return;
                                }
                                break;
                            case 1:
                                Map map32 = map5;
                                W0.i iVar62 = iVar7;
                                try {
                                    FirebaseMessaging firebaseMessagingD2 = FirebaseMessaging.d();
                                    Object obj32 = map32.get("enabled");
                                    Objects.requireNonNull(obj32);
                                    boolean zBooleanValue = ((Boolean) obj32).booleanValue();
                                    firebaseMessagingD2.getClass();
                                    m1.g gVarD = m1.g.d();
                                    gVarD.a();
                                    gVarD.f4863a.getSharedPreferences("com.google.firebase.messaging", 0).edit().putBoolean("export_to_big_query", zBooleanValue).apply();
                                    iVar62.b(null);
                                } catch (Exception e3) {
                                    iVar62.a(e3);
                                    return;
                                }
                                break;
                            case 2:
                                Map map42 = map5;
                                W0.i iVar72 = iVar7;
                                try {
                                    FirebaseMessaging firebaseMessagingD3 = FirebaseMessaging.d();
                                    Object obj4 = map42.get("topic");
                                    Objects.requireNonNull(obj4);
                                    final String str3 = (String) obj4;
                                    W0.q qVar3 = firebaseMessagingD3.f3279i;
                                    final int i8 = 0;
                                    W0.g gVar2 = new W0.g() { // from class: I1.s
                                        @Override // W0.g
                                        public final W0.q a(Object obj322) {
                                            String str32 = str3;
                                            M m3 = (M) obj322;
                                            switch (i8) {
                                                case 0:
                                                    G g3 = FirebaseMessaging.f3269m;
                                                    m3.getClass();
                                                    W0.q qVarD = m3.d(new J("S", str32));
                                                    m3.f();
                                                    return qVarD;
                                                default:
                                                    G g4 = FirebaseMessaging.f3269m;
                                                    m3.getClass();
                                                    W0.q qVarD2 = m3.d(new J("U", str32));
                                                    m3.f();
                                                    return qVarD2;
                                            }
                                        }
                                    };
                                    qVar3.getClass();
                                    W0.p pVar2 = W0.j.f1901a;
                                    W0.q qVar4 = new W0.q();
                                    qVar3.f1915b.e(new W0.m(pVar2, gVar2, qVar4));
                                    qVar3.p();
                                    M0.a.b(qVar4);
                                    iVar72.b(null);
                                } catch (Exception e4) {
                                    iVar72.a(e4);
                                    return;
                                }
                                break;
                            default:
                                Map map52 = map5;
                                W0.i iVar8 = iVar7;
                                try {
                                    FirebaseMessaging.d().i(T2.a.v(map52));
                                    iVar8.b(null);
                                } catch (Exception e5) {
                                    iVar8.a(e5);
                                }
                                break;
                        }
                    }
                });
                qVarR = iVar7.f1900a;
                break;
            case "Messaging#requestPermission":
                if (Build.VERSION.SDK_INT < 33) {
                    final W0.i iVar8 = new W0.i();
                    FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable(this) { // from class: h2.c

                        /* JADX INFO: renamed from: g, reason: collision with root package name */
                        public final /* synthetic */ C0349f f3519g;

                        {
                            this.f3519g = this;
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
                            throw new UnsupportedOperationException("Method not decompiled: h2.RunnableC0346c.run():void");
                        }
                    });
                    qVarR = iVar8.f1900a;
                    break;
                } else {
                    final W0.i iVar9 = new W0.i();
                    FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable(this) { // from class: h2.c

                        /* JADX INFO: renamed from: g, reason: collision with root package name */
                        public final /* synthetic */ C0349f f3519g;

                        {
                            this.f3519g = this;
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
                            throw new UnsupportedOperationException("Method not decompiled: h2.RunnableC0346c.run():void");
                        }
                    });
                    qVarR = iVar9.f1900a;
                    break;
                }
                break;
            case "Messaging#getNotificationSettings":
                final W0.i iVar10 = new W0.i();
                FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable(this) { // from class: h2.c

                    /* JADX INFO: renamed from: g, reason: collision with root package name */
                    public final /* synthetic */ C0349f f3519g;

                    {
                        this.f3519g = this;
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
                        throw new UnsupportedOperationException("Method not decompiled: h2.RunnableC0346c.run():void");
                    }
                });
                qVarR = iVar10.f1900a;
                break;
            case "Messaging#getToken":
                final W0.i iVar11 = new W0.i();
                FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable(this) { // from class: h2.c

                    /* JADX INFO: renamed from: g, reason: collision with root package name */
                    public final /* synthetic */ C0349f f3519g;

                    {
                        this.f3519g = this;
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
                        throw new UnsupportedOperationException("Method not decompiled: h2.RunnableC0346c.run():void");
                    }
                });
                qVarR = iVar11.f1900a;
                break;
            default:
                cVar.c();
                return;
        }
        qVarR.g(new C0032g(this, 5, cVar));
    }
}
