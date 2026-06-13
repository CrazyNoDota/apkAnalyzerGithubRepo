package com.google.firebase.concurrent;

import a.AbstractC0119a;
import a2.C0125d;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import m2.C0568N;
import o1.InterfaceC0625a;
import o1.b;
import o1.c;
import p1.C0630a;
import p1.d;
import p1.l;
import p1.p;

/* JADX INFO: loaded from: classes.dex */
public class ExecutorsRegistrar implements ComponentRegistrar {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f3252a = new l(new d(2));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l f3253b = new l(new d(3));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final l f3254c = new l(new d(4));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final l f3255d = new l(new d(5));

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        p pVar = new p(InterfaceC0625a.class, ScheduledExecutorService.class);
        p[] pVarArr = {new p(InterfaceC0625a.class, ExecutorService.class), new p(InterfaceC0625a.class, Executor.class)};
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(pVar);
        for (p pVar2 : pVarArr) {
            AbstractC0119a.e(pVar2, "Null interface");
        }
        Collections.addAll(hashSet, pVarArr);
        C0630a c0630a = new C0630a(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new C0568N(7), hashSet3);
        p pVar3 = new p(b.class, ScheduledExecutorService.class);
        p[] pVarArr2 = {new p(b.class, ExecutorService.class), new p(b.class, Executor.class)};
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        HashSet hashSet6 = new HashSet();
        hashSet4.add(pVar3);
        for (p pVar4 : pVarArr2) {
            AbstractC0119a.e(pVar4, "Null interface");
        }
        Collections.addAll(hashSet4, pVarArr2);
        C0630a c0630a2 = new C0630a(null, new HashSet(hashSet4), new HashSet(hashSet5), 0, 0, new C0568N(8), hashSet6);
        p pVar5 = new p(c.class, ScheduledExecutorService.class);
        p[] pVarArr3 = {new p(c.class, ExecutorService.class), new p(c.class, Executor.class)};
        HashSet hashSet7 = new HashSet();
        HashSet hashSet8 = new HashSet();
        HashSet hashSet9 = new HashSet();
        hashSet7.add(pVar5);
        for (p pVar6 : pVarArr3) {
            AbstractC0119a.e(pVar6, "Null interface");
        }
        Collections.addAll(hashSet7, pVarArr3);
        C0630a c0630a3 = new C0630a(null, new HashSet(hashSet7), new HashSet(hashSet8), 0, 0, new C0568N(9), hashSet9);
        C0125d c0125dB = C0630a.b(new p(o1.d.class, Executor.class));
        c0125dB.f2062f = new C0568N(10);
        return Arrays.asList(c0630a, c0630a2, c0630a3, c0125dB.b());
    }
}
