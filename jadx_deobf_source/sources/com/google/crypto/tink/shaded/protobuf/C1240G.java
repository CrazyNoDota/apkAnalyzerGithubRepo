package com.google.crypto.tink.shaded.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.G */
/* JADX INFO: loaded from: classes.dex */
public final class C1240G extends AbstractC1242I {

    /* JADX INFO: renamed from: c */
    public static final Class f3285c = Collections.unmodifiableList(Collections.emptyList()).getClass();

    /* JADX INFO: renamed from: d */
    public static List m2644d(int i3, long j3, Object obj) {
        List list;
        List list2 = (List) AbstractC1288o0.f3381c.m2879i(j3, obj);
        if (list2.isEmpty()) {
            List c1238e = list2 instanceof InterfaceC1239F ? new C1238E(i3) : ((list2 instanceof InterfaceC1257Y) && (list2 instanceof InterfaceC1302z)) ? ((InterfaceC1302z) list2).mo2641d(i3) : new ArrayList(i3);
            AbstractC1288o0.m2906v(j3, obj, c1238e);
            return c1238e;
        }
        if (f3285c.isAssignableFrom(list2.getClass())) {
            ArrayList arrayList = new ArrayList(list2.size() + i3);
            arrayList.addAll(list2);
            AbstractC1288o0.m2906v(j3, obj, arrayList);
            list = arrayList;
        } else {
            if (!(list2 instanceof C1278j0)) {
                if (!(list2 instanceof InterfaceC1257Y) || !(list2 instanceof InterfaceC1302z)) {
                    return list2;
                }
                InterfaceC1302z interfaceC1302z = (InterfaceC1302z) list2;
                if (((AbstractC1261b) interfaceC1302z).f3323f) {
                    return list2;
                }
                InterfaceC1302z interfaceC1302zMo2641d = interfaceC1302z.mo2641d(list2.size() + i3);
                AbstractC1288o0.m2906v(j3, obj, interfaceC1302zMo2641d);
                return interfaceC1302zMo2641d;
            }
            C1238E c1238e2 = new C1238E(list2.size() + i3);
            c1238e2.addAll((C1278j0) list2);
            AbstractC1288o0.m2906v(j3, obj, c1238e2);
            list = c1238e2;
        }
        return list;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1242I
    /* JADX INFO: renamed from: a */
    public final void mo2645a(long j3, Object obj) {
        Object objUnmodifiableList;
        List list = (List) AbstractC1288o0.f3381c.m2879i(j3, obj);
        if (list instanceof InterfaceC1239F) {
            objUnmodifiableList = ((InterfaceC1239F) list).mo2639a();
        } else {
            if (f3285c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof InterfaceC1257Y) && (list instanceof InterfaceC1302z)) {
                AbstractC1261b abstractC1261b = (AbstractC1261b) ((InterfaceC1302z) list);
                if (abstractC1261b.f3323f) {
                    abstractC1261b.f3323f = false;
                    return;
                }
                return;
            }
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        AbstractC1288o0.m2906v(j3, obj, objUnmodifiableList);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1242I
    /* JADX INFO: renamed from: b */
    public final void mo2646b(long j3, Object obj, Object obj2) {
        List list = (List) AbstractC1288o0.f3381c.m2879i(j3, obj2);
        List listM2644d = m2644d(list.size(), j3, obj);
        int size = listM2644d.size();
        int size2 = list.size();
        if (size > 0 && size2 > 0) {
            listM2644d.addAll(list);
        }
        if (size > 0) {
            list = listM2644d;
        }
        AbstractC1288o0.m2906v(j3, obj, list);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1242I
    /* JADX INFO: renamed from: c */
    public final List mo2647c(long j3, Object obj) {
        return m2644d(10, j3, obj);
    }
}
