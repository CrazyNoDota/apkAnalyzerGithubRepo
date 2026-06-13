.class public final LS1/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ln2/b;


# static fields
.field public static y:J = 0x1L

.field public static final z:Ljava/util/HashMap;


# instance fields
.field public final a:Lio/flutter/embedding/engine/FlutterJNI;

.field public final b:Lio/flutter/embedding/engine/renderer/j;

.field public final c:LT1/b;

.field public final d:LS1/d;

.field public final e:Lc2/a;

.field public final f:LC0/d;

.field public final g:La2/b;

.field public final h:LK1/c;

.field public final i:LC/k;

.field public final j:LK1/c;

.field public final k:La2/j;

.field public final l:Lz1/g;

.field public final m:LK1/c;

.field public final n:LK1/c;

.field public final o:La2/l;

.field public final p:LK1/c;

.field public final q:LC/k;

.field public final r:Lz1/g;

.field public final s:Lio/flutter/plugin/platform/q;

.field public final t:Lio/flutter/plugin/platform/p;

.field public final u:Lb2/a;

.field public final v:Ljava/util/HashSet;

.field public final w:J

.field public final x:LS1/a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LS1/c;->z:Ljava/util/HashMap;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lio/flutter/embedding/engine/FlutterJNI;Lio/flutter/plugin/platform/q;[Ljava/lang/String;ZZ)V
    .locals 5

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    iput-object v0, p0, LS1/c;->v:Ljava/util/HashSet;

    .line 5
    new-instance v0, LS1/a;

    invoke-direct {v0, p0}, LS1/a;-><init>(LS1/c;)V

    iput-object v0, p0, LS1/c;->x:LS1/a;

    .line 6
    sget-wide v0, LS1/c;->y:J

    const-wide/16 v2, 0x1

    add-long/2addr v2, v0

    sput-wide v2, LS1/c;->y:J

    iput-wide v0, p0, LS1/c;->w:J

    .line 7
    sget-object v2, LS1/c;->z:Ljava/util/HashMap;

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-virtual {v2, v0, p0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    :try_start_0
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {p1, v0, v1}, Landroid/content/Context;->createPackageContext(Ljava/lang/String;I)Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    move-result-object v0
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    .line 9
    :catch_0
    invoke-virtual {p1}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    move-result-object v0

    .line 10
    :goto_0
    invoke-static {}, LC0/d;->F()LC0/d;

    move-result-object v1

    if-nez p2, :cond_0

    .line 11
    iget-object p2, v1, LC0/d;->g:Ljava/lang/Object;

    .line 12
    new-instance p2, Lio/flutter/embedding/engine/FlutterJNI;

    invoke-direct {p2}, Lio/flutter/embedding/engine/FlutterJNI;-><init>()V

    .line 13
    :cond_0
    iput-object p2, p0, LS1/c;->a:Lio/flutter/embedding/engine/FlutterJNI;

    .line 14
    new-instance v2, LT1/b;

    iget-wide v3, p0, LS1/c;->w:J

    invoke-direct {v2, p2, v0, v3, v4}, LT1/b;-><init>(Lio/flutter/embedding/engine/FlutterJNI;Landroid/content/res/AssetManager;J)V

    iput-object v2, p0, LS1/c;->c:LT1/b;

    .line 15
    iget-object v0, v2, LT1/b;->i:LT1/j;

    invoke-virtual {p2, v0}, Lio/flutter/embedding/engine/FlutterJNI;->setPlatformMessageHandler(LT1/k;)V

    .line 16
    invoke-static {}, LC0/d;->F()LC0/d;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    new-instance v0, LC0/d;

    invoke-direct {v0, v2, p2}, LC0/d;-><init>(LT1/b;Lio/flutter/embedding/engine/FlutterJNI;)V

    iput-object v0, p0, LS1/c;->f:LC0/d;

    .line 18
    new-instance v0, Ly1/d;

    invoke-direct {v0, v2}, Ly1/d;-><init>(LT1/b;)V

    .line 19
    new-instance v0, La2/b;

    invoke-direct {v0, v2}, La2/b;-><init>(LT1/b;)V

    iput-object v0, p0, LS1/c;->g:La2/b;

    .line 20
    new-instance v0, Lz1/g;

    const/16 v3, 0x16

    invoke-direct {v0, v2, v3}, Lz1/g;-><init>(LT1/b;I)V

    .line 21
    new-instance v3, LK1/c;

    const/16 v4, 0x15

    invoke-direct {v3, v2, v4}, LK1/c;-><init>(LT1/b;I)V

    iput-object v3, p0, LS1/c;->h:LK1/c;

    .line 22
    new-instance v3, LC/k;

    invoke-direct {v3, v2, v4}, LC/k;-><init>(LT1/b;I)V

    iput-object v3, p0, LS1/c;->i:LC/k;

    .line 23
    new-instance v3, LK1/c;

    const/16 v4, 0x12

    invoke-direct {v3, v2, v4}, LK1/c;-><init>(LT1/b;I)V

    iput-object v3, p0, LS1/c;->j:LK1/c;

    .line 24
    new-instance v3, Lz1/g;

    const/16 v4, 0x17

    invoke-direct {v3, v2, v4}, Lz1/g;-><init>(LT1/b;I)V

    iput-object v3, p0, LS1/c;->l:Lz1/g;

    .line 25
    new-instance v3, Lz1/g;

    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v4

    invoke-direct {v3, v2, v4}, Lz1/g;-><init>(LT1/b;Landroid/content/pm/PackageManager;)V

    .line 26
    new-instance v4, La2/j;

    invoke-direct {v4, v2, p6}, La2/j;-><init>(LT1/b;Z)V

    iput-object v4, p0, LS1/c;->k:La2/j;

    .line 27
    new-instance p6, LK1/c;

    const/16 v4, 0x19

    invoke-direct {p6, v2, v4}, LK1/c;-><init>(LT1/b;I)V

    iput-object p6, p0, LS1/c;->m:LK1/c;

    .line 28
    new-instance p6, LK1/c;

    const/16 v4, 0x1a

    invoke-direct {p6, v2, v4}, LK1/c;-><init>(LT1/b;I)V

    iput-object p6, p0, LS1/c;->n:LK1/c;

    .line 29
    new-instance p6, La2/l;

    invoke-direct {p6, v2}, La2/l;-><init>(LT1/b;)V

    iput-object p6, p0, LS1/c;->o:La2/l;

    .line 30
    new-instance p6, LK1/c;

    const/16 v4, 0x1b

    invoke-direct {p6, v2, v4}, LK1/c;-><init>(LT1/b;I)V

    iput-object p6, p0, LS1/c;->p:LK1/c;

    .line 31
    new-instance p6, LC/k;

    invoke-direct {p6, v2, v4}, LC/k;-><init>(LT1/b;I)V

    iput-object p6, p0, LS1/c;->q:LC/k;

    .line 32
    new-instance p6, Lz1/g;

    const/16 v4, 0x1c

    invoke-direct {p6, v2, v4}, Lz1/g;-><init>(LT1/b;I)V

    iput-object p6, p0, LS1/c;->r:Lz1/g;

    .line 33
    new-instance p6, Lc2/a;

    invoke-direct {p6, p1, v0}, Lc2/a;-><init>(Landroid/content/Context;Lz1/g;)V

    iput-object p6, p0, LS1/c;->e:Lc2/a;

    .line 34
    iget-object v0, v1, LC0/d;->h:Ljava/lang/Object;

    check-cast v0, LV1/e;

    .line 35
    invoke-virtual {p2}, Lio/flutter/embedding/engine/FlutterJNI;->isAttached()Z

    move-result v2

    if-nez v2, :cond_1

    .line 36
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v2

    invoke-virtual {v0, v2}, LV1/e;->c(Landroid/content/Context;)V

    .line 37
    invoke-virtual {v0, p1, p4}, LV1/e;->a(Landroid/content/Context;[Ljava/lang/String;)V

    .line 38
    :cond_1
    new-instance p4, Lio/flutter/plugin/platform/p;

    invoke-direct {p4}, Lio/flutter/plugin/platform/p;-><init>()V

    .line 39
    iget-object v2, p3, Lio/flutter/plugin/platform/q;->f:Lio/flutter/plugin/platform/n;

    iput-object v2, p4, Lio/flutter/plugin/platform/p;->f:Lio/flutter/plugin/platform/n;

    .line 40
    iput-object p2, p4, Lio/flutter/plugin/platform/p;->j:Lio/flutter/embedding/engine/FlutterJNI;

    .line 41
    iput-object p2, p3, Lio/flutter/plugin/platform/q;->j:Lio/flutter/embedding/engine/FlutterJNI;

    .line 42
    iget-object v2, p0, LS1/c;->x:LS1/a;

    invoke-virtual {p2, v2}, Lio/flutter/embedding/engine/FlutterJNI;->addEngineLifecycleListener(LS1/b;)V

    .line 43
    invoke-virtual {p2, p3}, Lio/flutter/embedding/engine/FlutterJNI;->setPlatformViewsController(Lio/flutter/plugin/platform/q;)V

    .line 44
    invoke-virtual {p2, p4}, Lio/flutter/embedding/engine/FlutterJNI;->setPlatformViewsController2(Lio/flutter/plugin/platform/p;)V

    .line 45
    invoke-virtual {p2, p6}, Lio/flutter/embedding/engine/FlutterJNI;->setLocalizationPlugin(Lc2/a;)V

    .line 46
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v1, 0x0

    invoke-virtual {p2, v1}, Lio/flutter/embedding/engine/FlutterJNI;->setDeferredComponentManager(LU1/a;)V

    .line 47
    invoke-virtual {p2}, Lio/flutter/embedding/engine/FlutterJNI;->isAttached()Z

    move-result v1

    if-nez v1, :cond_3

    .line 48
    invoke-virtual {p2}, Lio/flutter/embedding/engine/FlutterJNI;->attachToNative()V

    .line 49
    invoke-virtual {p2}, Lio/flutter/embedding/engine/FlutterJNI;->isAttached()Z

    move-result v1

    if-eqz v1, :cond_2

    goto :goto_1

    .line 50
    :cond_2
    new-instance p1, Ljava/lang/RuntimeException;

    const-string p2, "FlutterEngine failed to attach to its native Object reference."

    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 51
    :cond_3
    :goto_1
    new-instance v1, Lio/flutter/embedding/engine/renderer/j;

    invoke-direct {v1, p2}, Lio/flutter/embedding/engine/renderer/j;-><init>(Lio/flutter/embedding/engine/FlutterJNI;)V

    iput-object v1, p0, LS1/c;->b:Lio/flutter/embedding/engine/renderer/j;

    .line 52
    iput-object p3, p0, LS1/c;->s:Lio/flutter/plugin/platform/q;

    .line 53
    iput-object p4, p0, LS1/c;->t:Lio/flutter/plugin/platform/p;

    .line 54
    new-instance p2, Lb2/a;

    const/16 v1, 0x8

    const/4 v2, 0x0

    .line 55
    invoke-direct {p2, v1, v2}, Lb2/a;-><init>(IZ)V

    .line 56
    iput-object p3, p2, Lb2/a;->g:Ljava/lang/Object;

    .line 57
    iput-object p4, p2, Lb2/a;->h:Ljava/lang/Object;

    .line 58
    iput-object p2, p0, LS1/c;->u:Lb2/a;

    .line 59
    new-instance p2, LS1/d;

    .line 60
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p3

    invoke-direct {p2, p3, p0, v0}, LS1/d;-><init>(Landroid/content/Context;LS1/c;LV1/e;)V

    iput-object p2, p0, LS1/c;->d:LS1/d;

    .line 61
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p3

    invoke-virtual {p3}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object p3

    invoke-virtual {p6, p3}, Lc2/a;->b(Landroid/content/res/Configuration;)V

    if-eqz p5, :cond_4

    .line 62
    iget-object p3, v0, LV1/e;->d:LI1/v;

    .line 63
    iget-boolean p3, p3, LI1/v;->a:Z

    if-eqz p3, :cond_4

    .line 64
    invoke-static {p0}, LM0/a;->z(LS1/c;)V

    .line 65
    :cond_4
    invoke-static {p1, p0}, LT2/a;->d(Landroid/content/Context;Ln2/b;)V

    .line 66
    new-instance p1, Le2/a;

    invoke-direct {p1, v3}, Le2/a;-><init>(Lz1/g;)V

    .line 67
    invoke-virtual {p2, p1}, LS1/d;->a(LX1/a;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;[Ljava/lang/String;)V
    .locals 7

    .line 1
    new-instance v3, Lio/flutter/plugin/platform/q;

    invoke-direct {v3}, Lio/flutter/plugin/platform/q;-><init>()V

    const/4 v2, 0x0

    const/4 v5, 0x1

    const/4 v6, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v4, p2

    .line 2
    invoke-direct/range {v0 .. v6}, LS1/c;-><init>(Landroid/content/Context;Lio/flutter/embedding/engine/FlutterJNI;Lio/flutter/plugin/platform/q;[Ljava/lang/String;ZZ)V

    return-void
.end method
