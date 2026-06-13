.class public LM1/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lb2/m;
.implements LX1/a;


# instance fields
.field public f:LC0/d;

.field public g:LM1/a;

.field public h:Landroid/os/HandlerThread;

.field public i:Landroid/os/Handler;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static a(LM1/e;Lb2/a;)Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget-object p1, p1, Lb2/a;->h:Ljava/lang/Object;

    .line 5
    .line 6
    check-cast p1, Ljava/util/Map;

    .line 7
    .line 8
    iget-object p0, p0, LM1/e;->g:LM1/a;

    .line 9
    .line 10
    const-string v0, "key"

    .line 11
    .line 12
    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Ljava/lang/String;

    .line 17
    .line 18
    new-instance v0, Ljava/lang/StringBuilder;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 21
    .line 22
    .line 23
    iget-object p0, p0, LM1/a;->c:Ljava/lang/String;

    .line 24
    .line 25
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    const-string p0, "_"

    .line 29
    .line 30
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    return-object p0
.end method


# virtual methods
.method public final d(LI1/C;)V
    .locals 1

    .line 1
    iget-object p1, p0, LM1/e;->f:LC0/d;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    iget-object p1, p0, LM1/e;->h:Landroid/os/HandlerThread;

    .line 7
    .line 8
    invoke-virtual {p1}, Landroid/os/HandlerThread;->quitSafely()Z

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, LM1/e;->h:Landroid/os/HandlerThread;

    .line 12
    .line 13
    iget-object p1, p0, LM1/e;->f:LC0/d;

    .line 14
    .line 15
    invoke-virtual {p1, v0}, LC0/d;->P(Lb2/m;)V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, LM1/e;->f:LC0/d;

    .line 19
    .line 20
    :cond_0
    iput-object v0, p0, LM1/e;->g:LM1/a;

    .line 21
    .line 22
    return-void
.end method

.method public final g(LI1/C;)V
    .locals 3

    .line 1
    iget-object v0, p1, LI1/C;->g:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lb2/g;

    .line 4
    .line 5
    iget-object p1, p1, LI1/C;->f:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p1, Landroid/content/Context;

    .line 8
    .line 9
    :try_start_0
    new-instance v1, LM1/a;

    .line 10
    .line 11
    new-instance v2, Ljava/util/HashMap;

    .line 12
    .line 13
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 14
    .line 15
    .line 16
    invoke-direct {v1, p1, v2}, LM1/a;-><init>(Landroid/content/Context;Ljava/util/HashMap;)V

    .line 17
    .line 18
    .line 19
    iput-object v1, p0, LM1/e;->g:LM1/a;

    .line 20
    .line 21
    new-instance p1, Landroid/os/HandlerThread;

    .line 22
    .line 23
    const-string v1, "com.it_nomads.fluttersecurestorage.worker"

    .line 24
    .line 25
    invoke-direct {p1, v1}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    iput-object p1, p0, LM1/e;->h:Landroid/os/HandlerThread;

    .line 29
    .line 30
    invoke-virtual {p1}, Ljava/lang/Thread;->start()V

    .line 31
    .line 32
    .line 33
    new-instance p1, Landroid/os/Handler;

    .line 34
    .line 35
    iget-object v1, p0, LM1/e;->h:Landroid/os/HandlerThread;

    .line 36
    .line 37
    invoke-virtual {v1}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-direct {p1, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 42
    .line 43
    .line 44
    iput-object p1, p0, LM1/e;->i:Landroid/os/Handler;

    .line 45
    .line 46
    new-instance p1, LC0/d;

    .line 47
    .line 48
    const-string v1, "plugins.it_nomads.com/flutter_secure_storage"

    .line 49
    .line 50
    invoke-direct {p1, v0, v1}, LC0/d;-><init>(Lb2/g;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    iput-object p1, p0, LM1/e;->f:LC0/d;

    .line 54
    .line 55
    invoke-virtual {p1, p0}, LC0/d;->P(Lb2/m;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :catch_0
    move-exception p1

    .line 60
    const-string v0, "FlutterSecureStoragePl"

    .line 61
    .line 62
    const-string v1, "Registration failed"

    .line 63
    .line 64
    invoke-static {v0, v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 65
    .line 66
    .line 67
    :goto_0
    return-void
.end method

.method public final h(Lb2/a;LM1/c;)V
    .locals 2

    .line 1
    new-instance v0, LM1/c;

    .line 2
    .line 3
    invoke-direct {v0, p2}, LM1/c;-><init>(LM1/c;)V

    .line 4
    .line 5
    .line 6
    iget-object p2, p0, LM1/e;->i:Landroid/os/Handler;

    .line 7
    .line 8
    new-instance v1, LM1/d;

    .line 9
    .line 10
    invoke-direct {v1, p0, p1, v0}, LM1/d;-><init>(LM1/e;Lb2/a;LM1/c;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p2, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 14
    .line 15
    .line 16
    return-void
.end method
