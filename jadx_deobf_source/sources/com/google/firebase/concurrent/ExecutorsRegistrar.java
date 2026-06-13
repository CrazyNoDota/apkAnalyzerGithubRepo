package com.google.firebase.concurrent;

import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import p091a.AbstractC0872a;
import p094a2.C0878d;
import p138m2.C1840N;
import p145o1.InterfaceC1909a;
import p145o1.InterfaceC1910b;
import p145o1.InterfaceC1911c;
import p145o1.InterfaceC1912d;
import p149p1.C1925a;
import p149p1.C1928d;
import p149p1.C1936l;
import p149p1.C1940p;

/* JADX INFO: loaded from: classes.dex */
public class ExecutorsRegistrar implements ComponentRegistrar {

    /* JADX INFO: renamed from: a */
    public static final C1936l f3399a = new C1936l(new C1928d(2));

    /* JADX INFO: renamed from: b */
    public static final C1936l f3400b = new C1936l(new C1928d(3));

    /* JADX INFO: renamed from: c */
    public static final C1936l f3401c = new C1936l(new C1928d(4));

    /* JADX INFO: renamed from: d */
    public static final C1936l f3402d = new C1936l(new C1928d(5));

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        C1940p c1940p = new C1940p(InterfaceC1909a.class, ScheduledExecutorService.class);
        C1940p[] c1940pArr = {new C1940p(InterfaceC1909a.class, ExecutorService.class), new C1940p(InterfaceC1909a.class, Executor.class)};
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(c1940p);
        for (C1940p c1940p2 : c1940pArr) {
            AbstractC0872a.m1646e(c1940p2, "Null interface");
        }
        Collections.addAll(hashSet, c1940pArr);
        C1925a c1925a = new C1925a(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new C1840N(7), hashSet3);
        C1940p c1940p3 = new C1940p(InterfaceC1910b.class, ScheduledExecutorService.class);
        C1940p[] c1940pArr2 = {new C1940p(InterfaceC1910b.class, ExecutorService.class), new C1940p(InterfaceC1910b.class, Executor.class)};
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        HashSet hashSet6 = new HashSet();
        hashSet4.add(c1940p3);
        for (C1940p c1940p4 : c1940pArr2) {
            AbstractC0872a.m1646e(c1940p4, "Null interface");
        }
        Collections.addAll(hashSet4, c1940pArr2);
        C1925a c1925a2 = new C1925a(null, new HashSet(hashSet4), new HashSet(hashSet5), 0, 0, new C1840N(8), hashSet6);
        C1940p c1940p5 = new C1940p(InterfaceC1911c.class, ScheduledExecutorService.class);
        C1940p[] c1940pArr3 = {new C1940p(InterfaceC1911c.class, ExecutorService.class), new C1940p(InterfaceC1911c.class, Executor.class)};
        HashSet hashSet7 = new HashSet();
        HashSet hashSet8 = new HashSet();
        HashSet hashSet9 = new HashSet();
        hashSet7.add(c1940p5);
        for (C1940p c1940p6 : c1940pArr3) {
            AbstractC0872a.m1646e(c1940p6, "Null interface");
        }
        Collections.addAll(hashSet7, c1940pArr3);
        C1925a c1925a3 = new C1925a(null, new HashSet(hashSet7), new HashSet(hashSet8), 0, 0, new C1840N(9), hashSet9);
        C0878d c0878dM3796b = C1925a.m3796b(new C1940p(InterfaceC1912d.class, Executor.class));
        c0878dM3796b.f2162f = new C1840N(10);
        return Arrays.asList(c1925a, c1925a2, c1925a3, c0878dM3796b.m1706b());
    }
}
