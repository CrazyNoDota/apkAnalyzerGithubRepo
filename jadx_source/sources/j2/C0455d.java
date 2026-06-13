package j2;

import G0.f;
import I1.C;
import M.k;
import android.content.Context;
import android.util.Log;
import b2.g;
import b2.l;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: renamed from: j2.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0455d implements X1.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Context f4261f;

    public static void b(g gVar, final C0455d c0455d) {
        f fVarL = gVar.l();
        C0453b c0453b = C0453b.f4258d;
        C c3 = new C(gVar, "dev.flutter.pigeon.path_provider_android.PathProviderApi.getTemporaryPath", (l) c0453b, fVarL);
        if (c0455d != null) {
            final int i3 = 0;
            c3.p(new b2.c(c0455d) { // from class: j2.a

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ C0455d f4257g;

                {
                    this.f4257g = c0455d;
                }

                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    switch (i3) {
                        case 0:
                            C0455d c0455d2 = this.f4257g;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, c0455d2.f4261f.getCacheDir().getPath());
                            } catch (Throwable th) {
                                arrayList = T2.a.W(th);
                            }
                            gVar2.f(arrayList);
                            break;
                        case 1:
                            C0455d c0455d3 = this.f4257g;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                Context context = c0455d3.f4261f;
                                File filesDir = context.getFilesDir();
                                if (filesDir == null) {
                                    filesDir = new File(context.getDataDir().getPath(), "files");
                                }
                                arrayList2.add(0, filesDir.getPath());
                            } catch (Throwable th2) {
                                arrayList2 = T2.a.W(th2);
                            }
                            gVar2.f(arrayList2);
                            break;
                        case 2:
                            C0455d c0455d4 = this.f4257g;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                Context context2 = c0455d4.f4261f;
                                File dir = context2.getDir("flutter", 0);
                                if (dir == null) {
                                    dir = new File(context2.getDataDir().getPath(), "app_flutter");
                                }
                                arrayList3.add(0, dir.getPath());
                            } catch (Throwable th3) {
                                arrayList3 = T2.a.W(th3);
                            }
                            gVar2.f(arrayList3);
                            break;
                        case 3:
                            C0455d c0455d5 = this.f4257g;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, c0455d5.f4261f.getCacheDir().getPath());
                            } catch (Throwable th4) {
                                arrayList4 = T2.a.W(th4);
                            }
                            gVar2.f(arrayList4);
                            break;
                        case 4:
                            C0455d c0455d6 = this.f4257g;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                String absolutePath = null;
                                File externalFilesDir = c0455d6.f4261f.getExternalFilesDir(null);
                                if (externalFilesDir != null) {
                                    absolutePath = externalFilesDir.getAbsolutePath();
                                }
                                arrayList5.add(0, absolutePath);
                            } catch (Throwable th5) {
                                arrayList5 = T2.a.W(th5);
                            }
                            gVar2.f(arrayList5);
                            break;
                        case 5:
                            C0455d c0455d7 = this.f4257g;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                c0455d7.getClass();
                                ArrayList arrayList7 = new ArrayList();
                                for (File file : c0455d7.f4261f.getExternalCacheDirs()) {
                                    if (file != null) {
                                        arrayList7.add(file.getAbsolutePath());
                                    }
                                }
                                arrayList6.add(0, arrayList7);
                            } catch (Throwable th6) {
                                arrayList6 = T2.a.W(th6);
                            }
                            gVar2.f(arrayList6);
                            break;
                        default:
                            C0455d c0455d8 = this.f4257g;
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                arrayList8.add(0, c0455d8.a((EnumC0454c) ((ArrayList) obj).get(0)));
                            } catch (Throwable th7) {
                                arrayList8 = T2.a.W(th7);
                            }
                            gVar2.f(arrayList8);
                            break;
                    }
                }
            });
        } else {
            c3.p(null);
        }
        C c4 = new C(gVar, "dev.flutter.pigeon.path_provider_android.PathProviderApi.getApplicationSupportPath", (l) c0453b, gVar.l());
        if (c0455d != null) {
            final int i4 = 1;
            c4.p(new b2.c(c0455d) { // from class: j2.a

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ C0455d f4257g;

                {
                    this.f4257g = c0455d;
                }

                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    switch (i4) {
                        case 0:
                            C0455d c0455d2 = this.f4257g;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, c0455d2.f4261f.getCacheDir().getPath());
                            } catch (Throwable th) {
                                arrayList = T2.a.W(th);
                            }
                            gVar2.f(arrayList);
                            break;
                        case 1:
                            C0455d c0455d3 = this.f4257g;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                Context context = c0455d3.f4261f;
                                File filesDir = context.getFilesDir();
                                if (filesDir == null) {
                                    filesDir = new File(context.getDataDir().getPath(), "files");
                                }
                                arrayList2.add(0, filesDir.getPath());
                            } catch (Throwable th2) {
                                arrayList2 = T2.a.W(th2);
                            }
                            gVar2.f(arrayList2);
                            break;
                        case 2:
                            C0455d c0455d4 = this.f4257g;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                Context context2 = c0455d4.f4261f;
                                File dir = context2.getDir("flutter", 0);
                                if (dir == null) {
                                    dir = new File(context2.getDataDir().getPath(), "app_flutter");
                                }
                                arrayList3.add(0, dir.getPath());
                            } catch (Throwable th3) {
                                arrayList3 = T2.a.W(th3);
                            }
                            gVar2.f(arrayList3);
                            break;
                        case 3:
                            C0455d c0455d5 = this.f4257g;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, c0455d5.f4261f.getCacheDir().getPath());
                            } catch (Throwable th4) {
                                arrayList4 = T2.a.W(th4);
                            }
                            gVar2.f(arrayList4);
                            break;
                        case 4:
                            C0455d c0455d6 = this.f4257g;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                String absolutePath = null;
                                File externalFilesDir = c0455d6.f4261f.getExternalFilesDir(null);
                                if (externalFilesDir != null) {
                                    absolutePath = externalFilesDir.getAbsolutePath();
                                }
                                arrayList5.add(0, absolutePath);
                            } catch (Throwable th5) {
                                arrayList5 = T2.a.W(th5);
                            }
                            gVar2.f(arrayList5);
                            break;
                        case 5:
                            C0455d c0455d7 = this.f4257g;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                c0455d7.getClass();
                                ArrayList arrayList7 = new ArrayList();
                                for (File file : c0455d7.f4261f.getExternalCacheDirs()) {
                                    if (file != null) {
                                        arrayList7.add(file.getAbsolutePath());
                                    }
                                }
                                arrayList6.add(0, arrayList7);
                            } catch (Throwable th6) {
                                arrayList6 = T2.a.W(th6);
                            }
                            gVar2.f(arrayList6);
                            break;
                        default:
                            C0455d c0455d8 = this.f4257g;
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                arrayList8.add(0, c0455d8.a((EnumC0454c) ((ArrayList) obj).get(0)));
                            } catch (Throwable th7) {
                                arrayList8 = T2.a.W(th7);
                            }
                            gVar2.f(arrayList8);
                            break;
                    }
                }
            });
        } else {
            c4.p(null);
        }
        C c5 = new C(gVar, "dev.flutter.pigeon.path_provider_android.PathProviderApi.getApplicationDocumentsPath", (l) c0453b, gVar.l());
        if (c0455d != null) {
            final int i5 = 2;
            c5.p(new b2.c(c0455d) { // from class: j2.a

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ C0455d f4257g;

                {
                    this.f4257g = c0455d;
                }

                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    switch (i5) {
                        case 0:
                            C0455d c0455d2 = this.f4257g;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, c0455d2.f4261f.getCacheDir().getPath());
                            } catch (Throwable th) {
                                arrayList = T2.a.W(th);
                            }
                            gVar2.f(arrayList);
                            break;
                        case 1:
                            C0455d c0455d3 = this.f4257g;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                Context context = c0455d3.f4261f;
                                File filesDir = context.getFilesDir();
                                if (filesDir == null) {
                                    filesDir = new File(context.getDataDir().getPath(), "files");
                                }
                                arrayList2.add(0, filesDir.getPath());
                            } catch (Throwable th2) {
                                arrayList2 = T2.a.W(th2);
                            }
                            gVar2.f(arrayList2);
                            break;
                        case 2:
                            C0455d c0455d4 = this.f4257g;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                Context context2 = c0455d4.f4261f;
                                File dir = context2.getDir("flutter", 0);
                                if (dir == null) {
                                    dir = new File(context2.getDataDir().getPath(), "app_flutter");
                                }
                                arrayList3.add(0, dir.getPath());
                            } catch (Throwable th3) {
                                arrayList3 = T2.a.W(th3);
                            }
                            gVar2.f(arrayList3);
                            break;
                        case 3:
                            C0455d c0455d5 = this.f4257g;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, c0455d5.f4261f.getCacheDir().getPath());
                            } catch (Throwable th4) {
                                arrayList4 = T2.a.W(th4);
                            }
                            gVar2.f(arrayList4);
                            break;
                        case 4:
                            C0455d c0455d6 = this.f4257g;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                String absolutePath = null;
                                File externalFilesDir = c0455d6.f4261f.getExternalFilesDir(null);
                                if (externalFilesDir != null) {
                                    absolutePath = externalFilesDir.getAbsolutePath();
                                }
                                arrayList5.add(0, absolutePath);
                            } catch (Throwable th5) {
                                arrayList5 = T2.a.W(th5);
                            }
                            gVar2.f(arrayList5);
                            break;
                        case 5:
                            C0455d c0455d7 = this.f4257g;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                c0455d7.getClass();
                                ArrayList arrayList7 = new ArrayList();
                                for (File file : c0455d7.f4261f.getExternalCacheDirs()) {
                                    if (file != null) {
                                        arrayList7.add(file.getAbsolutePath());
                                    }
                                }
                                arrayList6.add(0, arrayList7);
                            } catch (Throwable th6) {
                                arrayList6 = T2.a.W(th6);
                            }
                            gVar2.f(arrayList6);
                            break;
                        default:
                            C0455d c0455d8 = this.f4257g;
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                arrayList8.add(0, c0455d8.a((EnumC0454c) ((ArrayList) obj).get(0)));
                            } catch (Throwable th7) {
                                arrayList8 = T2.a.W(th7);
                            }
                            gVar2.f(arrayList8);
                            break;
                    }
                }
            });
        } else {
            c5.p(null);
        }
        C c6 = new C(gVar, "dev.flutter.pigeon.path_provider_android.PathProviderApi.getApplicationCachePath", (l) c0453b, gVar.l());
        if (c0455d != null) {
            final int i6 = 3;
            c6.p(new b2.c(c0455d) { // from class: j2.a

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ C0455d f4257g;

                {
                    this.f4257g = c0455d;
                }

                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    switch (i6) {
                        case 0:
                            C0455d c0455d2 = this.f4257g;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, c0455d2.f4261f.getCacheDir().getPath());
                            } catch (Throwable th) {
                                arrayList = T2.a.W(th);
                            }
                            gVar2.f(arrayList);
                            break;
                        case 1:
                            C0455d c0455d3 = this.f4257g;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                Context context = c0455d3.f4261f;
                                File filesDir = context.getFilesDir();
                                if (filesDir == null) {
                                    filesDir = new File(context.getDataDir().getPath(), "files");
                                }
                                arrayList2.add(0, filesDir.getPath());
                            } catch (Throwable th2) {
                                arrayList2 = T2.a.W(th2);
                            }
                            gVar2.f(arrayList2);
                            break;
                        case 2:
                            C0455d c0455d4 = this.f4257g;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                Context context2 = c0455d4.f4261f;
                                File dir = context2.getDir("flutter", 0);
                                if (dir == null) {
                                    dir = new File(context2.getDataDir().getPath(), "app_flutter");
                                }
                                arrayList3.add(0, dir.getPath());
                            } catch (Throwable th3) {
                                arrayList3 = T2.a.W(th3);
                            }
                            gVar2.f(arrayList3);
                            break;
                        case 3:
                            C0455d c0455d5 = this.f4257g;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, c0455d5.f4261f.getCacheDir().getPath());
                            } catch (Throwable th4) {
                                arrayList4 = T2.a.W(th4);
                            }
                            gVar2.f(arrayList4);
                            break;
                        case 4:
                            C0455d c0455d6 = this.f4257g;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                String absolutePath = null;
                                File externalFilesDir = c0455d6.f4261f.getExternalFilesDir(null);
                                if (externalFilesDir != null) {
                                    absolutePath = externalFilesDir.getAbsolutePath();
                                }
                                arrayList5.add(0, absolutePath);
                            } catch (Throwable th5) {
                                arrayList5 = T2.a.W(th5);
                            }
                            gVar2.f(arrayList5);
                            break;
                        case 5:
                            C0455d c0455d7 = this.f4257g;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                c0455d7.getClass();
                                ArrayList arrayList7 = new ArrayList();
                                for (File file : c0455d7.f4261f.getExternalCacheDirs()) {
                                    if (file != null) {
                                        arrayList7.add(file.getAbsolutePath());
                                    }
                                }
                                arrayList6.add(0, arrayList7);
                            } catch (Throwable th6) {
                                arrayList6 = T2.a.W(th6);
                            }
                            gVar2.f(arrayList6);
                            break;
                        default:
                            C0455d c0455d8 = this.f4257g;
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                arrayList8.add(0, c0455d8.a((EnumC0454c) ((ArrayList) obj).get(0)));
                            } catch (Throwable th7) {
                                arrayList8 = T2.a.W(th7);
                            }
                            gVar2.f(arrayList8);
                            break;
                    }
                }
            });
        } else {
            c6.p(null);
        }
        C c7 = new C(gVar, "dev.flutter.pigeon.path_provider_android.PathProviderApi.getExternalStoragePath", (l) c0453b, gVar.l());
        if (c0455d != null) {
            final int i7 = 4;
            c7.p(new b2.c(c0455d) { // from class: j2.a

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ C0455d f4257g;

                {
                    this.f4257g = c0455d;
                }

                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    switch (i7) {
                        case 0:
                            C0455d c0455d2 = this.f4257g;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, c0455d2.f4261f.getCacheDir().getPath());
                            } catch (Throwable th) {
                                arrayList = T2.a.W(th);
                            }
                            gVar2.f(arrayList);
                            break;
                        case 1:
                            C0455d c0455d3 = this.f4257g;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                Context context = c0455d3.f4261f;
                                File filesDir = context.getFilesDir();
                                if (filesDir == null) {
                                    filesDir = new File(context.getDataDir().getPath(), "files");
                                }
                                arrayList2.add(0, filesDir.getPath());
                            } catch (Throwable th2) {
                                arrayList2 = T2.a.W(th2);
                            }
                            gVar2.f(arrayList2);
                            break;
                        case 2:
                            C0455d c0455d4 = this.f4257g;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                Context context2 = c0455d4.f4261f;
                                File dir = context2.getDir("flutter", 0);
                                if (dir == null) {
                                    dir = new File(context2.getDataDir().getPath(), "app_flutter");
                                }
                                arrayList3.add(0, dir.getPath());
                            } catch (Throwable th3) {
                                arrayList3 = T2.a.W(th3);
                            }
                            gVar2.f(arrayList3);
                            break;
                        case 3:
                            C0455d c0455d5 = this.f4257g;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, c0455d5.f4261f.getCacheDir().getPath());
                            } catch (Throwable th4) {
                                arrayList4 = T2.a.W(th4);
                            }
                            gVar2.f(arrayList4);
                            break;
                        case 4:
                            C0455d c0455d6 = this.f4257g;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                String absolutePath = null;
                                File externalFilesDir = c0455d6.f4261f.getExternalFilesDir(null);
                                if (externalFilesDir != null) {
                                    absolutePath = externalFilesDir.getAbsolutePath();
                                }
                                arrayList5.add(0, absolutePath);
                            } catch (Throwable th5) {
                                arrayList5 = T2.a.W(th5);
                            }
                            gVar2.f(arrayList5);
                            break;
                        case 5:
                            C0455d c0455d7 = this.f4257g;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                c0455d7.getClass();
                                ArrayList arrayList7 = new ArrayList();
                                for (File file : c0455d7.f4261f.getExternalCacheDirs()) {
                                    if (file != null) {
                                        arrayList7.add(file.getAbsolutePath());
                                    }
                                }
                                arrayList6.add(0, arrayList7);
                            } catch (Throwable th6) {
                                arrayList6 = T2.a.W(th6);
                            }
                            gVar2.f(arrayList6);
                            break;
                        default:
                            C0455d c0455d8 = this.f4257g;
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                arrayList8.add(0, c0455d8.a((EnumC0454c) ((ArrayList) obj).get(0)));
                            } catch (Throwable th7) {
                                arrayList8 = T2.a.W(th7);
                            }
                            gVar2.f(arrayList8);
                            break;
                    }
                }
            });
        } else {
            c7.p(null);
        }
        C c8 = new C(gVar, "dev.flutter.pigeon.path_provider_android.PathProviderApi.getExternalCachePaths", (l) c0453b, gVar.l());
        if (c0455d != null) {
            final int i8 = 5;
            c8.p(new b2.c(c0455d) { // from class: j2.a

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ C0455d f4257g;

                {
                    this.f4257g = c0455d;
                }

                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    switch (i8) {
                        case 0:
                            C0455d c0455d2 = this.f4257g;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, c0455d2.f4261f.getCacheDir().getPath());
                            } catch (Throwable th) {
                                arrayList = T2.a.W(th);
                            }
                            gVar2.f(arrayList);
                            break;
                        case 1:
                            C0455d c0455d3 = this.f4257g;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                Context context = c0455d3.f4261f;
                                File filesDir = context.getFilesDir();
                                if (filesDir == null) {
                                    filesDir = new File(context.getDataDir().getPath(), "files");
                                }
                                arrayList2.add(0, filesDir.getPath());
                            } catch (Throwable th2) {
                                arrayList2 = T2.a.W(th2);
                            }
                            gVar2.f(arrayList2);
                            break;
                        case 2:
                            C0455d c0455d4 = this.f4257g;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                Context context2 = c0455d4.f4261f;
                                File dir = context2.getDir("flutter", 0);
                                if (dir == null) {
                                    dir = new File(context2.getDataDir().getPath(), "app_flutter");
                                }
                                arrayList3.add(0, dir.getPath());
                            } catch (Throwable th3) {
                                arrayList3 = T2.a.W(th3);
                            }
                            gVar2.f(arrayList3);
                            break;
                        case 3:
                            C0455d c0455d5 = this.f4257g;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, c0455d5.f4261f.getCacheDir().getPath());
                            } catch (Throwable th4) {
                                arrayList4 = T2.a.W(th4);
                            }
                            gVar2.f(arrayList4);
                            break;
                        case 4:
                            C0455d c0455d6 = this.f4257g;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                String absolutePath = null;
                                File externalFilesDir = c0455d6.f4261f.getExternalFilesDir(null);
                                if (externalFilesDir != null) {
                                    absolutePath = externalFilesDir.getAbsolutePath();
                                }
                                arrayList5.add(0, absolutePath);
                            } catch (Throwable th5) {
                                arrayList5 = T2.a.W(th5);
                            }
                            gVar2.f(arrayList5);
                            break;
                        case 5:
                            C0455d c0455d7 = this.f4257g;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                c0455d7.getClass();
                                ArrayList arrayList7 = new ArrayList();
                                for (File file : c0455d7.f4261f.getExternalCacheDirs()) {
                                    if (file != null) {
                                        arrayList7.add(file.getAbsolutePath());
                                    }
                                }
                                arrayList6.add(0, arrayList7);
                            } catch (Throwable th6) {
                                arrayList6 = T2.a.W(th6);
                            }
                            gVar2.f(arrayList6);
                            break;
                        default:
                            C0455d c0455d8 = this.f4257g;
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                arrayList8.add(0, c0455d8.a((EnumC0454c) ((ArrayList) obj).get(0)));
                            } catch (Throwable th7) {
                                arrayList8 = T2.a.W(th7);
                            }
                            gVar2.f(arrayList8);
                            break;
                    }
                }
            });
        } else {
            c8.p(null);
        }
        C c9 = new C(gVar, "dev.flutter.pigeon.path_provider_android.PathProviderApi.getExternalStoragePaths", (l) c0453b, gVar.l());
        if (c0455d == null) {
            c9.p(null);
        } else {
            final int i9 = 6;
            c9.p(new b2.c(c0455d) { // from class: j2.a

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ C0455d f4257g;

                {
                    this.f4257g = c0455d;
                }

                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    switch (i9) {
                        case 0:
                            C0455d c0455d2 = this.f4257g;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, c0455d2.f4261f.getCacheDir().getPath());
                            } catch (Throwable th) {
                                arrayList = T2.a.W(th);
                            }
                            gVar2.f(arrayList);
                            break;
                        case 1:
                            C0455d c0455d3 = this.f4257g;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                Context context = c0455d3.f4261f;
                                File filesDir = context.getFilesDir();
                                if (filesDir == null) {
                                    filesDir = new File(context.getDataDir().getPath(), "files");
                                }
                                arrayList2.add(0, filesDir.getPath());
                            } catch (Throwable th2) {
                                arrayList2 = T2.a.W(th2);
                            }
                            gVar2.f(arrayList2);
                            break;
                        case 2:
                            C0455d c0455d4 = this.f4257g;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                Context context2 = c0455d4.f4261f;
                                File dir = context2.getDir("flutter", 0);
                                if (dir == null) {
                                    dir = new File(context2.getDataDir().getPath(), "app_flutter");
                                }
                                arrayList3.add(0, dir.getPath());
                            } catch (Throwable th3) {
                                arrayList3 = T2.a.W(th3);
                            }
                            gVar2.f(arrayList3);
                            break;
                        case 3:
                            C0455d c0455d5 = this.f4257g;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, c0455d5.f4261f.getCacheDir().getPath());
                            } catch (Throwable th4) {
                                arrayList4 = T2.a.W(th4);
                            }
                            gVar2.f(arrayList4);
                            break;
                        case 4:
                            C0455d c0455d6 = this.f4257g;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                String absolutePath = null;
                                File externalFilesDir = c0455d6.f4261f.getExternalFilesDir(null);
                                if (externalFilesDir != null) {
                                    absolutePath = externalFilesDir.getAbsolutePath();
                                }
                                arrayList5.add(0, absolutePath);
                            } catch (Throwable th5) {
                                arrayList5 = T2.a.W(th5);
                            }
                            gVar2.f(arrayList5);
                            break;
                        case 5:
                            C0455d c0455d7 = this.f4257g;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                c0455d7.getClass();
                                ArrayList arrayList7 = new ArrayList();
                                for (File file : c0455d7.f4261f.getExternalCacheDirs()) {
                                    if (file != null) {
                                        arrayList7.add(file.getAbsolutePath());
                                    }
                                }
                                arrayList6.add(0, arrayList7);
                            } catch (Throwable th6) {
                                arrayList6 = T2.a.W(th6);
                            }
                            gVar2.f(arrayList6);
                            break;
                        default:
                            C0455d c0455d8 = this.f4257g;
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                arrayList8.add(0, c0455d8.a((EnumC0454c) ((ArrayList) obj).get(0)));
                            } catch (Throwable th7) {
                                arrayList8 = T2.a.W(th7);
                            }
                            gVar2.f(arrayList8);
                            break;
                    }
                }
            });
        }
    }

    public final ArrayList a(EnumC0454c enumC0454c) {
        String str;
        ArrayList arrayList = new ArrayList();
        Context context = this.f4261f;
        switch (enumC0454c.ordinal()) {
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
            case k.STRING_SET_FIELD_NUMBER /* 6 */:
                str = "pictures";
                break;
            case k.DOUBLE_FIELD_NUMBER /* 7 */:
                str = "movies";
                break;
            case k.BYTES_FIELD_NUMBER /* 8 */:
                str = "downloads";
                break;
            case 9:
                str = "dcim";
                break;
            case 10:
                str = "documents";
                break;
            default:
                throw new RuntimeException("Unrecognized directory: " + enumC0454c);
        }
        for (File file : context.getExternalFilesDirs(str)) {
            if (file != null) {
                arrayList.add(file.getAbsolutePath());
            }
        }
        return arrayList;
    }

    @Override // X1.a
    public final void d(C c3) {
        b((g) c3.f513g, null);
    }

    @Override // X1.a
    public final void g(C c3) {
        try {
            b((g) c3.f513g, this);
        } catch (Exception e) {
            Log.e("PathProviderPlugin", "Received exception while setting up PathProviderPlugin", e);
        }
        this.f4261f = (Context) c3.f512f;
    }
}
