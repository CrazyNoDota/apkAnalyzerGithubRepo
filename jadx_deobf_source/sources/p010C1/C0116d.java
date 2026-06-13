package p010C1;

import android.net.TrafficStats;
import android.util.Log;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;
import p006B1.InterfaceC0075a;
import p014D1.C0145a;
import p014D1.C0146b;
import p014D1.C0147c;
import p018E1.C0157a;
import p018E1.C0158b;
import p018E1.C0159c;
import p018E1.C0160d;
import p018E1.C0161e;
import p024G0.AbstractC0223o;
import p024G0.C0214f;
import p045M.AbstractC0509j;
import p046M0.AbstractC0511a;
import p081W0.C0805i;
import p081W0.C0813q;
import p137m1.C1825g;
import p149p1.C1936l;
import p153q1.ExecutorC1983j;
import p183z1.C2186g;

/* JADX INFO: renamed from: C1.d */
/* JADX INFO: loaded from: classes.dex */
public final class C0116d implements InterfaceC0117e {

    /* JADX INFO: renamed from: m */
    public static final Object f168m = new Object();

    /* JADX INFO: renamed from: a */
    public final C1825g f169a;

    /* JADX INFO: renamed from: b */
    public final C0160d f170b;

    /* JADX INFO: renamed from: c */
    public final C2186g f171c;

    /* JADX INFO: renamed from: d */
    public final C0123k f172d;

    /* JADX INFO: renamed from: e */
    public final C1936l f173e;

    /* JADX INFO: renamed from: f */
    public final C0121i f174f;

    /* JADX INFO: renamed from: g */
    public final Object f175g;

    /* JADX INFO: renamed from: h */
    public final ExecutorService f176h;

    /* JADX INFO: renamed from: i */
    public final ExecutorC1983j f177i;

    /* JADX INFO: renamed from: j */
    public String f178j;

    /* JADX INFO: renamed from: k */
    public final HashSet f179k;

    /* JADX INFO: renamed from: l */
    public final ArrayList f180l;

    static {
        new AtomicInteger(1);
    }

    public C0116d(C1825g c1825g, InterfaceC0075a interfaceC0075a, ExecutorService executorService, ExecutorC1983j executorC1983j) {
        c1825g.m3742a();
        C0160d c0160d = new C0160d(c1825g.f5092a, interfaceC0075a);
        C2186g c2186g = new C2186g(c1825g);
        if (C0214f.f406h == null) {
            C0214f.f406h = new C0214f(2);
        }
        C0214f c0214f = C0214f.f406h;
        if (C0123k.f188d == null) {
            C0123k.f188d = new C0123k(c0214f);
        }
        C0123k c0123k = C0123k.f188d;
        C1936l c1936l = new C1936l(new C0114b(0, c1825g));
        C0121i c0121i = new C0121i();
        this.f175g = new Object();
        this.f179k = new HashSet();
        this.f180l = new ArrayList();
        this.f169a = c1825g;
        this.f170b = c0160d;
        this.f171c = c2186g;
        this.f172d = c0123k;
        this.f173e = c1936l;
        this.f174f = c0121i;
        this.f176h = executorService;
        this.f177i = executorC1983j;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX INFO: renamed from: a */
    public final void m465a() {
        C0146b c0146bM4035B;
        synchronized (f168m) {
            try {
                C1825g c1825g = this.f169a;
                c1825g.m3742a();
                C2186g c2186gM4031k = C2186g.m4031k(c1825g.f5092a);
                try {
                    c0146bM4035B = this.f171c.m4035B();
                    int i3 = c0146bM4035B.f233b;
                    boolean z3 = true;
                    if (i3 != 2 && i3 != 1) {
                        z3 = false;
                    }
                    if (z3) {
                        String strM470f = m470f(c0146bM4035B);
                        C2186g c2186g = this.f171c;
                        C0145a c0145aM500a = c0146bM4035B.m500a();
                        c0145aM500a.f225a = strM470f;
                        c0145aM500a.f226b = 3;
                        c0146bM4035B = c0145aM500a.m499a();
                        c2186g.m4047y(c0146bM4035B);
                    }
                    if (c2186gM4031k != null) {
                        c2186gM4031k.m4036C();
                    }
                } catch (Throwable th) {
                    if (c2186gM4031k != null) {
                        c2186gM4031k.m4036C();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        m473i(c0146bM4035B);
        this.f177i.execute(new RunnableC0115c(this, 2));
    }

    /* JADX INFO: renamed from: b */
    public final C0146b m466b(C0146b c0146b) throws C0118f {
        int responseCode;
        C0159c c0159cM526f;
        C1825g c1825g = this.f169a;
        c1825g.m3742a();
        String str = c1825g.f5094c.f5102a;
        String str2 = c0146b.f232a;
        C1825g c1825g2 = this.f169a;
        c1825g2.m3742a();
        String str3 = c1825g2.f5094c.f5108g;
        String str4 = c0146b.f235d;
        C0160d c0160d = this.f170b;
        C0161e c0161e = c0160d.f260c;
        if (!c0161e.m531a()) {
            throw new C0118f("Firebase Installations Service is unavailable. Please try again later.");
        }
        URL urlM522a = C0160d.m522a("projects/" + str3 + "/installations/" + str2 + "/authTokens:generate");
        for (int i3 = 0; i3 <= 1; i3++) {
            TrafficStats.setThreadStatsTag(32771);
            HttpURLConnection httpURLConnectionM530c = c0160d.m530c(urlM522a, str);
            try {
                try {
                    httpURLConnectionM530c.setRequestMethod("POST");
                    httpURLConnectionM530c.addRequestProperty("Authorization", "FIS_v2 " + str4);
                    httpURLConnectionM530c.setDoOutput(true);
                    C0160d.m528h(httpURLConnectionM530c);
                    responseCode = httpURLConnectionM530c.getResponseCode();
                    c0161e.m532b(responseCode);
                } catch (Throwable th) {
                    httpURLConnectionM530c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    throw th;
                }
            } catch (IOException | AssertionError unused) {
            }
            if (responseCode >= 200 && responseCode < 300) {
                c0159cM526f = C0160d.m526f(httpURLConnectionM530c);
            } else {
                C0160d.m523b(httpURLConnectionM530c, null, str, str3);
                if (responseCode == 401 || responseCode == 404) {
                    C0158b c0158bM521a = C0159c.m521a();
                    c0158bM521a.f250a = 3;
                    c0159cM526f = c0158bM521a.m518a();
                } else {
                    if (responseCode == 429) {
                        throw new C0118f("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                    }
                    if (responseCode < 500 || responseCode >= 600) {
                        Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                        C0158b c0158bM521a2 = C0159c.m521a();
                        c0158bM521a2.f250a = 2;
                        c0159cM526f = c0158bM521a2.m518a();
                    }
                    httpURLConnectionM530c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                }
            }
            httpURLConnectionM530c.disconnect();
            TrafficStats.clearThreadStatsTag();
            int iM989b = AbstractC0509j.m989b(c0159cM526f.f255c);
            if (iM989b == 0) {
                C0123k c0123k = this.f172d;
                c0123k.getClass();
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                c0123k.f189a.getClass();
                long seconds = timeUnit.toSeconds(System.currentTimeMillis());
                C0145a c0145aM500a = c0146b.m500a();
                c0145aM500a.f227c = c0159cM526f.f253a;
                c0145aM500a.f229e = Long.valueOf(c0159cM526f.f254b);
                c0145aM500a.f230f = Long.valueOf(seconds);
                return c0145aM500a.m499a();
            }
            if (iM989b == 1) {
                C0145a c0145aM500a2 = c0146b.m500a();
                c0145aM500a2.f231g = "BAD CONFIG";
                c0145aM500a2.f226b = 5;
                return c0145aM500a2.m499a();
            }
            if (iM989b != 2) {
                throw new C0118f("Firebase Installations Service is unavailable. Please try again later.");
            }
            synchronized (this) {
                this.f178j = null;
            }
            C0145a c0145aM500a3 = c0146b.m500a();
            c0145aM500a3.f226b = 2;
            return c0145aM500a3.m499a();
        }
        throw new C0118f("Firebase Installations Service is unavailable. Please try again later.");
    }

    /* JADX INFO: renamed from: c */
    public final C0813q m467c() {
        String str;
        m469e();
        synchronized (this) {
            str = this.f178j;
        }
        if (str != null) {
            return AbstractC0511a.m1033r(str);
        }
        C0805i c0805i = new C0805i();
        C0120h c0120h = new C0120h(c0805i);
        synchronized (this.f175g) {
            this.f180l.add(c0120h);
        }
        C0813q c0813q = c0805i.f1990a;
        this.f176h.execute(new RunnableC0115c(this, 0));
        return c0813q;
    }

    /* JADX INFO: renamed from: d */
    public final C0813q m468d() {
        m469e();
        C0805i c0805i = new C0805i();
        C0119g c0119g = new C0119g(this.f172d, c0805i);
        synchronized (this.f175g) {
            this.f180l.add(c0119g);
        }
        this.f176h.execute(new RunnableC0115c(this, 1));
        return c0805i.f1990a;
    }

    /* JADX INFO: renamed from: e */
    public final void m469e() {
        C1825g c1825g = this.f169a;
        c1825g.m3742a();
        AbstractC0223o.m634d(c1825g.f5094c.f5103b, "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        c1825g.m3742a();
        AbstractC0223o.m634d(c1825g.f5094c.f5108g, "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        c1825g.m3742a();
        AbstractC0223o.m634d(c1825g.f5094c.f5102a, "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        c1825g.m3742a();
        String str = c1825g.f5094c.f5103b;
        Pattern pattern = C0123k.f187c;
        AbstractC0223o.m631a("Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.", str.contains(":"));
        c1825g.m3742a();
        AbstractC0223o.m631a("Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.", C0123k.f187c.matcher(c1825g.f5094c.f5102a).matches());
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x001e  */
    /* JADX INFO: renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String m470f(p014D1.C0146b r6) {
        /*
            r5 = this;
            m1.g r0 = r5.f169a
            r0.m3742a()
            java.lang.String r0 = r0.f5093b
            java.lang.String r1 = "CHIME_ANDROID_SDK"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L1e
            m1.g r0 = r5.f169a
            r0.m3742a()
            java.lang.String r1 = "[DEFAULT]"
            java.lang.String r0 = r0.f5093b
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L5b
        L1e:
            r0 = 1
            int r6 = r6.f233b
            if (r6 != r0) goto L5b
            p1.l r6 = r5.f173e
            java.lang.Object r6 = r6.get()
            D1.c r6 = (p014D1.C0147c) r6
            android.content.SharedPreferences r0 = r6.f240a
            monitor-enter(r0)
            android.content.SharedPreferences r1 = r6.f240a     // Catch: java.lang.Throwable -> L3f
            monitor-enter(r1)     // Catch: java.lang.Throwable -> L3f
            android.content.SharedPreferences r2 = r6.f240a     // Catch: java.lang.Throwable -> L56
            java.lang.String r3 = "|S|id"
            r4 = 0
            java.lang.String r2 = r2.getString(r3, r4)     // Catch: java.lang.Throwable -> L56
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L56
            if (r2 == 0) goto L41
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3f
            goto L46
        L3f:
            r6 = move-exception
            goto L59
        L41:
            java.lang.String r2 = r6.m501a()     // Catch: java.lang.Throwable -> L3f
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3f
        L46:
            boolean r6 = android.text.TextUtils.isEmpty(r2)
            if (r6 == 0) goto L55
            C1.i r6 = r5.f174f
            r6.getClass()
            java.lang.String r2 = p010C1.C0121i.m476a()
        L55:
            return r2
        L56:
            r6 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L56
            throw r6     // Catch: java.lang.Throwable -> L3f
        L59:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3f
            throw r6
        L5b:
            C1.i r6 = r5.f174f
            r6.getClass()
            java.lang.String r6 = p010C1.C0121i.m476a()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p010C1.C0116d.m470f(D1.b):java.lang.String");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [E1.d] */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [E1.a] */
    /* JADX INFO: renamed from: g */
    public final C0146b m471g(C0146b c0146b) throws C0118f {
        int responseCode;
        String str = c0146b.f232a;
        String string = null;
        if (str != null && str.length() == 11) {
            C0147c c0147c = (C0147c) this.f173e.get();
            synchronized (c0147c.f240a) {
                try {
                    String[] strArr = C0147c.f239c;
                    int i3 = 0;
                    while (true) {
                        if (i3 < 4) {
                            String str2 = strArr[i3];
                            String string2 = c0147c.f240a.getString("|T|" + c0147c.f241b + "|" + str2, null);
                            if (string2 == null || string2.isEmpty()) {
                                i3++;
                            } else if (string2.startsWith("{")) {
                                try {
                                    string = new JSONObject(string2).getString("token");
                                } catch (JSONException unused) {
                                }
                            } else {
                                string = string2;
                            }
                        }
                    }
                } finally {
                }
            }
        }
        C0160d c0160d = this.f170b;
        C1825g c1825g = this.f169a;
        c1825g.m3742a();
        String str3 = c1825g.f5094c.f5102a;
        String str4 = c0146b.f232a;
        C1825g c1825g2 = this.f169a;
        c1825g2.m3742a();
        String str5 = c1825g2.f5094c.f5108g;
        C1825g c1825g3 = this.f169a;
        c1825g3.m3742a();
        String str6 = c1825g3.f5094c.f5103b;
        C0161e c0161e = c0160d.f260c;
        if (!c0161e.m531a()) {
            throw new C0118f("Firebase Installations Service is unavailable. Please try again later.");
        }
        URL urlM522a = C0160d.m522a("projects/" + str5 + "/installations");
        int i4 = 0;
        C0157a c0157a = c0160d;
        while (i4 <= 1) {
            TrafficStats.setThreadStatsTag(32769);
            HttpURLConnection httpURLConnectionM530c = c0157a.m530c(urlM522a, str3);
            try {
                try {
                    httpURLConnectionM530c.setRequestMethod("POST");
                    httpURLConnectionM530c.setDoOutput(true);
                    if (string != null) {
                        httpURLConnectionM530c.addRequestProperty("x-goog-fis-android-iid-migration-auth", string);
                    }
                    C0160d.m527g(httpURLConnectionM530c, str4, str6);
                    responseCode = httpURLConnectionM530c.getResponseCode();
                    c0161e.m532b(responseCode);
                } catch (IOException | AssertionError unused2) {
                }
                if (responseCode >= 200 && responseCode < 300) {
                    C0157a c0157aM525e = C0160d.m525e(httpURLConnectionM530c);
                    httpURLConnectionM530c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    c0157a = c0157aM525e;
                } else {
                    try {
                        C0160d.m523b(httpURLConnectionM530c, str6, str3, str5);
                    } catch (IOException | AssertionError unused3) {
                        httpURLConnectionM530c.disconnect();
                        TrafficStats.clearThreadStatsTag();
                    }
                    if (responseCode == 429) {
                        throw new C0118f("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                    }
                    if (responseCode < 500 || responseCode >= 600) {
                        Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                        C0157a c0157a2 = new C0157a(null, null, null, null, 2);
                        httpURLConnectionM530c.disconnect();
                        TrafficStats.clearThreadStatsTag();
                        c0157a = c0157a2;
                    } else {
                        httpURLConnectionM530c.disconnect();
                        TrafficStats.clearThreadStatsTag();
                        i4++;
                        c0157a = c0157a;
                    }
                    httpURLConnectionM530c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    i4++;
                    c0157a = c0157a;
                }
                int iM989b = AbstractC0509j.m989b(c0157a.f249e);
                if (iM989b != 0) {
                    if (iM989b != 1) {
                        throw new C0118f("Firebase Installations Service is unavailable. Please try again later.");
                    }
                    C0145a c0145aM500a = c0146b.m500a();
                    c0145aM500a.f231g = "BAD CONFIG";
                    c0145aM500a.f226b = 5;
                    return c0145aM500a.m499a();
                }
                String str7 = c0157a.f246b;
                String str8 = c0157a.f247c;
                C0123k c0123k = this.f172d;
                c0123k.getClass();
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                c0123k.f189a.getClass();
                long seconds = timeUnit.toSeconds(System.currentTimeMillis());
                C0159c c0159c = c0157a.f248d;
                String str9 = c0159c.f253a;
                long j3 = c0159c.f254b;
                C0145a c0145aM500a2 = c0146b.m500a();
                c0145aM500a2.f225a = str7;
                c0145aM500a2.f226b = 4;
                c0145aM500a2.f227c = str9;
                c0145aM500a2.f228d = str8;
                c0145aM500a2.f229e = Long.valueOf(j3);
                c0145aM500a2.f230f = Long.valueOf(seconds);
                return c0145aM500a2.m499a();
            } finally {
                httpURLConnectionM530c.disconnect();
                TrafficStats.clearThreadStatsTag();
            }
        }
        throw new C0118f("Firebase Installations Service is unavailable. Please try again later.");
    }

    /* JADX INFO: renamed from: h */
    public final void m472h(Exception exc) {
        synchronized (this.f175g) {
            try {
                Iterator it = this.f180l.iterator();
                while (it.hasNext()) {
                    if (((InterfaceC0122j) it.next()).mo475b(exc)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m473i(C0146b c0146b) {
        synchronized (this.f175g) {
            try {
                Iterator it = this.f180l.iterator();
                while (it.hasNext()) {
                    if (((InterfaceC0122j) it.next()).mo474a(c0146b)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
