package p127j2;

import android.content.Context;
import android.util.Log;
import java.io.File;
import java.util.ArrayList;
import p024G0.C0214f;
import p033I1.C0271C;
import p045M.C0510k;
import p074T2.AbstractC0776a;
import p085X1.InterfaceC0833a;
import p098b2.InterfaceC1026c;
import p098b2.InterfaceC1030g;
import p098b2.InterfaceC1035l;
import p183z1.C2186g;

/* JADX INFO: renamed from: j2.d */
/* JADX INFO: loaded from: classes.dex */
public class C1631d implements InterfaceC0833a {

    /* JADX INFO: renamed from: f */
    public Context f4459f;

    /* JADX INFO: renamed from: b */
    public static void m3535b(InterfaceC1030g interfaceC1030g, final C1631d c1631d) {
        C0214f c0214fM2237l = interfaceC1030g.m2237l();
        C1629b c1629b = C1629b.f4456d;
        C0271C c0271c = new C0271C(interfaceC1030g, "dev.flutter.pigeon.path_provider_android.PathProviderApi.getTemporaryPath", (InterfaceC1035l) c1629b, c0214fM2237l);
        if (c1631d != null) {
            final int i3 = 0;
            c0271c.m700p(new InterfaceC1026c(c1631d) { // from class: j2.a

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ C1631d f4455g;

                {
                    this.f4455g = c1631d;
                }

                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    switch (i3) {
                        case 0:
                            C1631d c1631d2 = this.f4455g;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, c1631d2.f4459f.getCacheDir().getPath());
                            } catch (Throwable th) {
                                arrayList = AbstractC0776a.m1427W(th);
                            }
                            c2186g.mo747f(arrayList);
                            break;
                        case 1:
                            C1631d c1631d3 = this.f4455g;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                Context context = c1631d3.f4459f;
                                File filesDir = context.getFilesDir();
                                if (filesDir == null) {
                                    filesDir = new File(context.getDataDir().getPath(), "files");
                                }
                                arrayList2.add(0, filesDir.getPath());
                            } catch (Throwable th2) {
                                arrayList2 = AbstractC0776a.m1427W(th2);
                            }
                            c2186g.mo747f(arrayList2);
                            break;
                        case 2:
                            C1631d c1631d4 = this.f4455g;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                Context context2 = c1631d4.f4459f;
                                File dir = context2.getDir("flutter", 0);
                                if (dir == null) {
                                    dir = new File(context2.getDataDir().getPath(), "app_flutter");
                                }
                                arrayList3.add(0, dir.getPath());
                            } catch (Throwable th3) {
                                arrayList3 = AbstractC0776a.m1427W(th3);
                            }
                            c2186g.mo747f(arrayList3);
                            break;
                        case 3:
                            C1631d c1631d5 = this.f4455g;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, c1631d5.f4459f.getCacheDir().getPath());
                            } catch (Throwable th4) {
                                arrayList4 = AbstractC0776a.m1427W(th4);
                            }
                            c2186g.mo747f(arrayList4);
                            break;
                        case 4:
                            C1631d c1631d6 = this.f4455g;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                String absolutePath = null;
                                File externalFilesDir = c1631d6.f4459f.getExternalFilesDir(null);
                                if (externalFilesDir != null) {
                                    absolutePath = externalFilesDir.getAbsolutePath();
                                }
                                arrayList5.add(0, absolutePath);
                            } catch (Throwable th5) {
                                arrayList5 = AbstractC0776a.m1427W(th5);
                            }
                            c2186g.mo747f(arrayList5);
                            break;
                        case 5:
                            C1631d c1631d7 = this.f4455g;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                c1631d7.getClass();
                                ArrayList arrayList7 = new ArrayList();
                                for (File file : c1631d7.f4459f.getExternalCacheDirs()) {
                                    if (file != null) {
                                        arrayList7.add(file.getAbsolutePath());
                                    }
                                }
                                arrayList6.add(0, arrayList7);
                            } catch (Throwable th6) {
                                arrayList6 = AbstractC0776a.m1427W(th6);
                            }
                            c2186g.mo747f(arrayList6);
                            break;
                        default:
                            C1631d c1631d8 = this.f4455g;
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                arrayList8.add(0, c1631d8.m3536a((EnumC1630c) ((ArrayList) obj).get(0)));
                            } catch (Throwable th7) {
                                arrayList8 = AbstractC0776a.m1427W(th7);
                            }
                            c2186g.mo747f(arrayList8);
                            break;
                    }
                }
            });
        } else {
            c0271c.m700p(null);
        }
        C0271C c0271c2 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.path_provider_android.PathProviderApi.getApplicationSupportPath", (InterfaceC1035l) c1629b, interfaceC1030g.m2237l());
        if (c1631d != null) {
            final int i4 = 1;
            c0271c2.m700p(new InterfaceC1026c(c1631d) { // from class: j2.a

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ C1631d f4455g;

                {
                    this.f4455g = c1631d;
                }

                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    switch (i4) {
                        case 0:
                            C1631d c1631d2 = this.f4455g;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, c1631d2.f4459f.getCacheDir().getPath());
                            } catch (Throwable th) {
                                arrayList = AbstractC0776a.m1427W(th);
                            }
                            c2186g.mo747f(arrayList);
                            break;
                        case 1:
                            C1631d c1631d3 = this.f4455g;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                Context context = c1631d3.f4459f;
                                File filesDir = context.getFilesDir();
                                if (filesDir == null) {
                                    filesDir = new File(context.getDataDir().getPath(), "files");
                                }
                                arrayList2.add(0, filesDir.getPath());
                            } catch (Throwable th2) {
                                arrayList2 = AbstractC0776a.m1427W(th2);
                            }
                            c2186g.mo747f(arrayList2);
                            break;
                        case 2:
                            C1631d c1631d4 = this.f4455g;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                Context context2 = c1631d4.f4459f;
                                File dir = context2.getDir("flutter", 0);
                                if (dir == null) {
                                    dir = new File(context2.getDataDir().getPath(), "app_flutter");
                                }
                                arrayList3.add(0, dir.getPath());
                            } catch (Throwable th3) {
                                arrayList3 = AbstractC0776a.m1427W(th3);
                            }
                            c2186g.mo747f(arrayList3);
                            break;
                        case 3:
                            C1631d c1631d5 = this.f4455g;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, c1631d5.f4459f.getCacheDir().getPath());
                            } catch (Throwable th4) {
                                arrayList4 = AbstractC0776a.m1427W(th4);
                            }
                            c2186g.mo747f(arrayList4);
                            break;
                        case 4:
                            C1631d c1631d6 = this.f4455g;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                String absolutePath = null;
                                File externalFilesDir = c1631d6.f4459f.getExternalFilesDir(null);
                                if (externalFilesDir != null) {
                                    absolutePath = externalFilesDir.getAbsolutePath();
                                }
                                arrayList5.add(0, absolutePath);
                            } catch (Throwable th5) {
                                arrayList5 = AbstractC0776a.m1427W(th5);
                            }
                            c2186g.mo747f(arrayList5);
                            break;
                        case 5:
                            C1631d c1631d7 = this.f4455g;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                c1631d7.getClass();
                                ArrayList arrayList7 = new ArrayList();
                                for (File file : c1631d7.f4459f.getExternalCacheDirs()) {
                                    if (file != null) {
                                        arrayList7.add(file.getAbsolutePath());
                                    }
                                }
                                arrayList6.add(0, arrayList7);
                            } catch (Throwable th6) {
                                arrayList6 = AbstractC0776a.m1427W(th6);
                            }
                            c2186g.mo747f(arrayList6);
                            break;
                        default:
                            C1631d c1631d8 = this.f4455g;
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                arrayList8.add(0, c1631d8.m3536a((EnumC1630c) ((ArrayList) obj).get(0)));
                            } catch (Throwable th7) {
                                arrayList8 = AbstractC0776a.m1427W(th7);
                            }
                            c2186g.mo747f(arrayList8);
                            break;
                    }
                }
            });
        } else {
            c0271c2.m700p(null);
        }
        C0271C c0271c3 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.path_provider_android.PathProviderApi.getApplicationDocumentsPath", (InterfaceC1035l) c1629b, interfaceC1030g.m2237l());
        if (c1631d != null) {
            final int i5 = 2;
            c0271c3.m700p(new InterfaceC1026c(c1631d) { // from class: j2.a

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ C1631d f4455g;

                {
                    this.f4455g = c1631d;
                }

                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    switch (i5) {
                        case 0:
                            C1631d c1631d2 = this.f4455g;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, c1631d2.f4459f.getCacheDir().getPath());
                            } catch (Throwable th) {
                                arrayList = AbstractC0776a.m1427W(th);
                            }
                            c2186g.mo747f(arrayList);
                            break;
                        case 1:
                            C1631d c1631d3 = this.f4455g;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                Context context = c1631d3.f4459f;
                                File filesDir = context.getFilesDir();
                                if (filesDir == null) {
                                    filesDir = new File(context.getDataDir().getPath(), "files");
                                }
                                arrayList2.add(0, filesDir.getPath());
                            } catch (Throwable th2) {
                                arrayList2 = AbstractC0776a.m1427W(th2);
                            }
                            c2186g.mo747f(arrayList2);
                            break;
                        case 2:
                            C1631d c1631d4 = this.f4455g;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                Context context2 = c1631d4.f4459f;
                                File dir = context2.getDir("flutter", 0);
                                if (dir == null) {
                                    dir = new File(context2.getDataDir().getPath(), "app_flutter");
                                }
                                arrayList3.add(0, dir.getPath());
                            } catch (Throwable th3) {
                                arrayList3 = AbstractC0776a.m1427W(th3);
                            }
                            c2186g.mo747f(arrayList3);
                            break;
                        case 3:
                            C1631d c1631d5 = this.f4455g;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, c1631d5.f4459f.getCacheDir().getPath());
                            } catch (Throwable th4) {
                                arrayList4 = AbstractC0776a.m1427W(th4);
                            }
                            c2186g.mo747f(arrayList4);
                            break;
                        case 4:
                            C1631d c1631d6 = this.f4455g;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                String absolutePath = null;
                                File externalFilesDir = c1631d6.f4459f.getExternalFilesDir(null);
                                if (externalFilesDir != null) {
                                    absolutePath = externalFilesDir.getAbsolutePath();
                                }
                                arrayList5.add(0, absolutePath);
                            } catch (Throwable th5) {
                                arrayList5 = AbstractC0776a.m1427W(th5);
                            }
                            c2186g.mo747f(arrayList5);
                            break;
                        case 5:
                            C1631d c1631d7 = this.f4455g;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                c1631d7.getClass();
                                ArrayList arrayList7 = new ArrayList();
                                for (File file : c1631d7.f4459f.getExternalCacheDirs()) {
                                    if (file != null) {
                                        arrayList7.add(file.getAbsolutePath());
                                    }
                                }
                                arrayList6.add(0, arrayList7);
                            } catch (Throwable th6) {
                                arrayList6 = AbstractC0776a.m1427W(th6);
                            }
                            c2186g.mo747f(arrayList6);
                            break;
                        default:
                            C1631d c1631d8 = this.f4455g;
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                arrayList8.add(0, c1631d8.m3536a((EnumC1630c) ((ArrayList) obj).get(0)));
                            } catch (Throwable th7) {
                                arrayList8 = AbstractC0776a.m1427W(th7);
                            }
                            c2186g.mo747f(arrayList8);
                            break;
                    }
                }
            });
        } else {
            c0271c3.m700p(null);
        }
        C0271C c0271c4 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.path_provider_android.PathProviderApi.getApplicationCachePath", (InterfaceC1035l) c1629b, interfaceC1030g.m2237l());
        if (c1631d != null) {
            final int i6 = 3;
            c0271c4.m700p(new InterfaceC1026c(c1631d) { // from class: j2.a

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ C1631d f4455g;

                {
                    this.f4455g = c1631d;
                }

                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    switch (i6) {
                        case 0:
                            C1631d c1631d2 = this.f4455g;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, c1631d2.f4459f.getCacheDir().getPath());
                            } catch (Throwable th) {
                                arrayList = AbstractC0776a.m1427W(th);
                            }
                            c2186g.mo747f(arrayList);
                            break;
                        case 1:
                            C1631d c1631d3 = this.f4455g;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                Context context = c1631d3.f4459f;
                                File filesDir = context.getFilesDir();
                                if (filesDir == null) {
                                    filesDir = new File(context.getDataDir().getPath(), "files");
                                }
                                arrayList2.add(0, filesDir.getPath());
                            } catch (Throwable th2) {
                                arrayList2 = AbstractC0776a.m1427W(th2);
                            }
                            c2186g.mo747f(arrayList2);
                            break;
                        case 2:
                            C1631d c1631d4 = this.f4455g;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                Context context2 = c1631d4.f4459f;
                                File dir = context2.getDir("flutter", 0);
                                if (dir == null) {
                                    dir = new File(context2.getDataDir().getPath(), "app_flutter");
                                }
                                arrayList3.add(0, dir.getPath());
                            } catch (Throwable th3) {
                                arrayList3 = AbstractC0776a.m1427W(th3);
                            }
                            c2186g.mo747f(arrayList3);
                            break;
                        case 3:
                            C1631d c1631d5 = this.f4455g;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, c1631d5.f4459f.getCacheDir().getPath());
                            } catch (Throwable th4) {
                                arrayList4 = AbstractC0776a.m1427W(th4);
                            }
                            c2186g.mo747f(arrayList4);
                            break;
                        case 4:
                            C1631d c1631d6 = this.f4455g;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                String absolutePath = null;
                                File externalFilesDir = c1631d6.f4459f.getExternalFilesDir(null);
                                if (externalFilesDir != null) {
                                    absolutePath = externalFilesDir.getAbsolutePath();
                                }
                                arrayList5.add(0, absolutePath);
                            } catch (Throwable th5) {
                                arrayList5 = AbstractC0776a.m1427W(th5);
                            }
                            c2186g.mo747f(arrayList5);
                            break;
                        case 5:
                            C1631d c1631d7 = this.f4455g;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                c1631d7.getClass();
                                ArrayList arrayList7 = new ArrayList();
                                for (File file : c1631d7.f4459f.getExternalCacheDirs()) {
                                    if (file != null) {
                                        arrayList7.add(file.getAbsolutePath());
                                    }
                                }
                                arrayList6.add(0, arrayList7);
                            } catch (Throwable th6) {
                                arrayList6 = AbstractC0776a.m1427W(th6);
                            }
                            c2186g.mo747f(arrayList6);
                            break;
                        default:
                            C1631d c1631d8 = this.f4455g;
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                arrayList8.add(0, c1631d8.m3536a((EnumC1630c) ((ArrayList) obj).get(0)));
                            } catch (Throwable th7) {
                                arrayList8 = AbstractC0776a.m1427W(th7);
                            }
                            c2186g.mo747f(arrayList8);
                            break;
                    }
                }
            });
        } else {
            c0271c4.m700p(null);
        }
        C0271C c0271c5 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.path_provider_android.PathProviderApi.getExternalStoragePath", (InterfaceC1035l) c1629b, interfaceC1030g.m2237l());
        if (c1631d != null) {
            final int i7 = 4;
            c0271c5.m700p(new InterfaceC1026c(c1631d) { // from class: j2.a

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ C1631d f4455g;

                {
                    this.f4455g = c1631d;
                }

                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    switch (i7) {
                        case 0:
                            C1631d c1631d2 = this.f4455g;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, c1631d2.f4459f.getCacheDir().getPath());
                            } catch (Throwable th) {
                                arrayList = AbstractC0776a.m1427W(th);
                            }
                            c2186g.mo747f(arrayList);
                            break;
                        case 1:
                            C1631d c1631d3 = this.f4455g;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                Context context = c1631d3.f4459f;
                                File filesDir = context.getFilesDir();
                                if (filesDir == null) {
                                    filesDir = new File(context.getDataDir().getPath(), "files");
                                }
                                arrayList2.add(0, filesDir.getPath());
                            } catch (Throwable th2) {
                                arrayList2 = AbstractC0776a.m1427W(th2);
                            }
                            c2186g.mo747f(arrayList2);
                            break;
                        case 2:
                            C1631d c1631d4 = this.f4455g;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                Context context2 = c1631d4.f4459f;
                                File dir = context2.getDir("flutter", 0);
                                if (dir == null) {
                                    dir = new File(context2.getDataDir().getPath(), "app_flutter");
                                }
                                arrayList3.add(0, dir.getPath());
                            } catch (Throwable th3) {
                                arrayList3 = AbstractC0776a.m1427W(th3);
                            }
                            c2186g.mo747f(arrayList3);
                            break;
                        case 3:
                            C1631d c1631d5 = this.f4455g;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, c1631d5.f4459f.getCacheDir().getPath());
                            } catch (Throwable th4) {
                                arrayList4 = AbstractC0776a.m1427W(th4);
                            }
                            c2186g.mo747f(arrayList4);
                            break;
                        case 4:
                            C1631d c1631d6 = this.f4455g;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                String absolutePath = null;
                                File externalFilesDir = c1631d6.f4459f.getExternalFilesDir(null);
                                if (externalFilesDir != null) {
                                    absolutePath = externalFilesDir.getAbsolutePath();
                                }
                                arrayList5.add(0, absolutePath);
                            } catch (Throwable th5) {
                                arrayList5 = AbstractC0776a.m1427W(th5);
                            }
                            c2186g.mo747f(arrayList5);
                            break;
                        case 5:
                            C1631d c1631d7 = this.f4455g;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                c1631d7.getClass();
                                ArrayList arrayList7 = new ArrayList();
                                for (File file : c1631d7.f4459f.getExternalCacheDirs()) {
                                    if (file != null) {
                                        arrayList7.add(file.getAbsolutePath());
                                    }
                                }
                                arrayList6.add(0, arrayList7);
                            } catch (Throwable th6) {
                                arrayList6 = AbstractC0776a.m1427W(th6);
                            }
                            c2186g.mo747f(arrayList6);
                            break;
                        default:
                            C1631d c1631d8 = this.f4455g;
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                arrayList8.add(0, c1631d8.m3536a((EnumC1630c) ((ArrayList) obj).get(0)));
                            } catch (Throwable th7) {
                                arrayList8 = AbstractC0776a.m1427W(th7);
                            }
                            c2186g.mo747f(arrayList8);
                            break;
                    }
                }
            });
        } else {
            c0271c5.m700p(null);
        }
        C0271C c0271c6 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.path_provider_android.PathProviderApi.getExternalCachePaths", (InterfaceC1035l) c1629b, interfaceC1030g.m2237l());
        if (c1631d != null) {
            final int i8 = 5;
            c0271c6.m700p(new InterfaceC1026c(c1631d) { // from class: j2.a

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ C1631d f4455g;

                {
                    this.f4455g = c1631d;
                }

                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    switch (i8) {
                        case 0:
                            C1631d c1631d2 = this.f4455g;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, c1631d2.f4459f.getCacheDir().getPath());
                            } catch (Throwable th) {
                                arrayList = AbstractC0776a.m1427W(th);
                            }
                            c2186g.mo747f(arrayList);
                            break;
                        case 1:
                            C1631d c1631d3 = this.f4455g;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                Context context = c1631d3.f4459f;
                                File filesDir = context.getFilesDir();
                                if (filesDir == null) {
                                    filesDir = new File(context.getDataDir().getPath(), "files");
                                }
                                arrayList2.add(0, filesDir.getPath());
                            } catch (Throwable th2) {
                                arrayList2 = AbstractC0776a.m1427W(th2);
                            }
                            c2186g.mo747f(arrayList2);
                            break;
                        case 2:
                            C1631d c1631d4 = this.f4455g;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                Context context2 = c1631d4.f4459f;
                                File dir = context2.getDir("flutter", 0);
                                if (dir == null) {
                                    dir = new File(context2.getDataDir().getPath(), "app_flutter");
                                }
                                arrayList3.add(0, dir.getPath());
                            } catch (Throwable th3) {
                                arrayList3 = AbstractC0776a.m1427W(th3);
                            }
                            c2186g.mo747f(arrayList3);
                            break;
                        case 3:
                            C1631d c1631d5 = this.f4455g;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, c1631d5.f4459f.getCacheDir().getPath());
                            } catch (Throwable th4) {
                                arrayList4 = AbstractC0776a.m1427W(th4);
                            }
                            c2186g.mo747f(arrayList4);
                            break;
                        case 4:
                            C1631d c1631d6 = this.f4455g;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                String absolutePath = null;
                                File externalFilesDir = c1631d6.f4459f.getExternalFilesDir(null);
                                if (externalFilesDir != null) {
                                    absolutePath = externalFilesDir.getAbsolutePath();
                                }
                                arrayList5.add(0, absolutePath);
                            } catch (Throwable th5) {
                                arrayList5 = AbstractC0776a.m1427W(th5);
                            }
                            c2186g.mo747f(arrayList5);
                            break;
                        case 5:
                            C1631d c1631d7 = this.f4455g;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                c1631d7.getClass();
                                ArrayList arrayList7 = new ArrayList();
                                for (File file : c1631d7.f4459f.getExternalCacheDirs()) {
                                    if (file != null) {
                                        arrayList7.add(file.getAbsolutePath());
                                    }
                                }
                                arrayList6.add(0, arrayList7);
                            } catch (Throwable th6) {
                                arrayList6 = AbstractC0776a.m1427W(th6);
                            }
                            c2186g.mo747f(arrayList6);
                            break;
                        default:
                            C1631d c1631d8 = this.f4455g;
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                arrayList8.add(0, c1631d8.m3536a((EnumC1630c) ((ArrayList) obj).get(0)));
                            } catch (Throwable th7) {
                                arrayList8 = AbstractC0776a.m1427W(th7);
                            }
                            c2186g.mo747f(arrayList8);
                            break;
                    }
                }
            });
        } else {
            c0271c6.m700p(null);
        }
        C0271C c0271c7 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.path_provider_android.PathProviderApi.getExternalStoragePaths", (InterfaceC1035l) c1629b, interfaceC1030g.m2237l());
        if (c1631d == null) {
            c0271c7.m700p(null);
        } else {
            final int i9 = 6;
            c0271c7.m700p(new InterfaceC1026c(c1631d) { // from class: j2.a

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ C1631d f4455g;

                {
                    this.f4455g = c1631d;
                }

                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    switch (i9) {
                        case 0:
                            C1631d c1631d2 = this.f4455g;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, c1631d2.f4459f.getCacheDir().getPath());
                            } catch (Throwable th) {
                                arrayList = AbstractC0776a.m1427W(th);
                            }
                            c2186g.mo747f(arrayList);
                            break;
                        case 1:
                            C1631d c1631d3 = this.f4455g;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                Context context = c1631d3.f4459f;
                                File filesDir = context.getFilesDir();
                                if (filesDir == null) {
                                    filesDir = new File(context.getDataDir().getPath(), "files");
                                }
                                arrayList2.add(0, filesDir.getPath());
                            } catch (Throwable th2) {
                                arrayList2 = AbstractC0776a.m1427W(th2);
                            }
                            c2186g.mo747f(arrayList2);
                            break;
                        case 2:
                            C1631d c1631d4 = this.f4455g;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                Context context2 = c1631d4.f4459f;
                                File dir = context2.getDir("flutter", 0);
                                if (dir == null) {
                                    dir = new File(context2.getDataDir().getPath(), "app_flutter");
                                }
                                arrayList3.add(0, dir.getPath());
                            } catch (Throwable th3) {
                                arrayList3 = AbstractC0776a.m1427W(th3);
                            }
                            c2186g.mo747f(arrayList3);
                            break;
                        case 3:
                            C1631d c1631d5 = this.f4455g;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, c1631d5.f4459f.getCacheDir().getPath());
                            } catch (Throwable th4) {
                                arrayList4 = AbstractC0776a.m1427W(th4);
                            }
                            c2186g.mo747f(arrayList4);
                            break;
                        case 4:
                            C1631d c1631d6 = this.f4455g;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                String absolutePath = null;
                                File externalFilesDir = c1631d6.f4459f.getExternalFilesDir(null);
                                if (externalFilesDir != null) {
                                    absolutePath = externalFilesDir.getAbsolutePath();
                                }
                                arrayList5.add(0, absolutePath);
                            } catch (Throwable th5) {
                                arrayList5 = AbstractC0776a.m1427W(th5);
                            }
                            c2186g.mo747f(arrayList5);
                            break;
                        case 5:
                            C1631d c1631d7 = this.f4455g;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                c1631d7.getClass();
                                ArrayList arrayList7 = new ArrayList();
                                for (File file : c1631d7.f4459f.getExternalCacheDirs()) {
                                    if (file != null) {
                                        arrayList7.add(file.getAbsolutePath());
                                    }
                                }
                                arrayList6.add(0, arrayList7);
                            } catch (Throwable th6) {
                                arrayList6 = AbstractC0776a.m1427W(th6);
                            }
                            c2186g.mo747f(arrayList6);
                            break;
                        default:
                            C1631d c1631d8 = this.f4455g;
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                arrayList8.add(0, c1631d8.m3536a((EnumC1630c) ((ArrayList) obj).get(0)));
                            } catch (Throwable th7) {
                                arrayList8 = AbstractC0776a.m1427W(th7);
                            }
                            c2186g.mo747f(arrayList8);
                            break;
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: a */
    public final ArrayList m3536a(EnumC1630c enumC1630c) {
        String str;
        ArrayList arrayList = new ArrayList();
        Context context = this.f4459f;
        switch (enumC1630c.ordinal()) {
            case 0:
                str = null;
                break;
            case 1:
                str = "music";
                break;
            case 2:
                str = "podcasts";
                break;
            case 3:
                str = "ringtones";
                break;
            case 4:
                str = "alarms";
                break;
            case 5:
                str = "notifications";
                break;
            case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                str = "pictures";
                break;
            case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                str = "movies";
                break;
            case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                str = "downloads";
                break;
            case 9:
                str = "dcim";
                break;
            case 10:
                str = "documents";
                break;
            default:
                throw new RuntimeException("Unrecognized directory: " + enumC1630c);
        }
        for (File file : context.getExternalFilesDirs(str)) {
            if (file != null) {
                arrayList.add(file.getAbsolutePath());
            }
        }
        return arrayList;
    }

    @Override // p085X1.InterfaceC0833a
    /* JADX INFO: renamed from: d */
    public final void mo1064d(C0271C c0271c) {
        m3535b((InterfaceC1030g) c0271c.f547g, null);
    }

    @Override // p085X1.InterfaceC0833a
    /* JADX INFO: renamed from: g */
    public final void mo1065g(C0271C c0271c) {
        try {
            m3535b((InterfaceC1030g) c0271c.f547g, this);
        } catch (Exception e) {
            Log.e("PathProviderPlugin", "Received exception while setting up PathProviderPlugin", e);
        }
        this.f4459f = (Context) c0271c.f546f;
    }
}
