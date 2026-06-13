package io.flutter.view;

import android.os.Build;
import android.util.Log;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityRecord;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: io.flutter.view.k */
/* JADX INFO: loaded from: classes.dex */
public final class C1516k {

    /* JADX INFO: renamed from: a */
    public final Method f4247a;

    /* JADX INFO: renamed from: b */
    public final Method f4248b;

    /* JADX INFO: renamed from: c */
    public final Method f4249c;

    /* JADX INFO: renamed from: d */
    public final Method f4250d;

    /* JADX INFO: renamed from: e */
    public final Field f4251e;

    /* JADX INFO: renamed from: f */
    public final Method f4252f;

    /* JADX WARN: Multi-variable type inference failed */
    public C1516k() throws NoSuchMethodException {
        Method method;
        Method method2;
        Method method3;
        Field field;
        Method method4;
        Method method5;
        Method method6 = null;
        try {
            method = AccessibilityNodeInfo.class.getMethod("getSourceNodeId", null);
        } catch (NoSuchMethodException unused) {
            Log.w("AccessibilityBridge", "can't invoke AccessibilityNodeInfo#getSourceNodeId with reflection");
            method = null;
        }
        try {
            method2 = AccessibilityRecord.class.getMethod("getSourceNodeId", null);
        } catch (NoSuchMethodException unused2) {
            Log.w("AccessibilityBridge", "can't invoke AccessibiiltyRecord#getSourceNodeId with reflection");
            method2 = null;
        }
        if (Build.VERSION.SDK_INT > 26) {
            try {
                Field declaredField = AccessibilityNodeInfo.class.getDeclaredField("mChildNodeIds");
                declaredField.setAccessible(true);
                method4 = Class.forName("android.util.LongArray").getMethod("get", Integer.TYPE);
                field = declaredField;
                method3 = null;
            } catch (ClassNotFoundException | NoSuchFieldException | NoSuchMethodException | NullPointerException unused3) {
                Log.w("AccessibilityBridge", "can't access childNodeIdsField with reflection");
                method3 = null;
                field = null;
                method4 = field;
            }
            this.f4247a = method;
            this.f4248b = method6;
            this.f4249c = method2;
            this.f4250d = method3;
            this.f4251e = field;
            this.f4252f = method4;
        }
        try {
            method5 = AccessibilityNodeInfo.class.getMethod("getParentNodeId", null);
        } catch (NoSuchMethodException unused4) {
            Log.w("AccessibilityBridge", "can't invoke getParentNodeId with reflection");
            method5 = null;
        }
        try {
            method3 = AccessibilityNodeInfo.class.getMethod("getChildId", Integer.TYPE);
            field = null;
        } catch (NoSuchMethodException unused5) {
            Log.w("AccessibilityBridge", "can't invoke getChildId with reflection");
            method3 = null;
            field = null;
        }
        method6 = method5;
        method4 = field;
        this.f4247a = method;
        this.f4248b = method6;
        this.f4249c = method2;
        this.f4250d = method3;
        this.f4251e = field;
        this.f4252f = method4;
    }

    /* JADX INFO: renamed from: a */
    public static Long m3234a(C1516k c1516k, AccessibilityRecord accessibilityRecord) {
        Method method = c1516k.f4249c;
        if (method == null) {
            return null;
        }
        try {
            return (Long) method.invoke(accessibilityRecord, null);
        } catch (IllegalAccessException e) {
            Log.w("AccessibilityBridge", "Failed to access the getRecordSourceNodeId method.", e);
            return null;
        } catch (InvocationTargetException e3) {
            Log.w("AccessibilityBridge", "The getRecordSourceNodeId method threw an exception when invoked.", e3);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m3235b(long j3, int i3) {
        return (j3 & (1 << i3)) != 0;
    }
}
