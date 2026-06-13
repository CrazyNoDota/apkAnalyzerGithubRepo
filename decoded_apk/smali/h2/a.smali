.class public final synthetic Lh2/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic f:LC0/d;

.field public final synthetic g:LV1/e;

.field public final synthetic h:Landroid/os/Handler;

.field public final synthetic i:LC/k;

.field public final synthetic j:J


# direct methods
.method public synthetic constructor <init>(LC0/d;LV1/e;Landroid/os/Handler;LC/k;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lh2/a;->f:LC0/d;

    iput-object p2, p0, Lh2/a;->g:LV1/e;

    iput-object p3, p0, Lh2/a;->h:Landroid/os/Handler;

    iput-object p4, p0, Lh2/a;->i:LC/k;

    iput-wide p5, p0, Lh2/a;->j:J

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 9

    .line 1
    iget-object v1, p0, Lh2/a;->f:LC0/d;

    .line 2
    .line 3
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    sget-object v0, LM0/a;->e:Landroid/content/Context;

    .line 7
    .line 8
    iget-object v8, p0, Lh2/a;->g:LV1/e;

    .line 9
    .line 10
    invoke-virtual {v8, v0}, LV1/e;->c(Landroid/content/Context;)V

    .line 11
    .line 12
    .line 13
    sget-object v6, LM0/a;->e:Landroid/content/Context;

    .line 14
    .line 15
    new-instance v7, LR1/t;

    .line 16
    .line 17
    iget-object v3, p0, Lh2/a;->i:LC/k;

    .line 18
    .line 19
    iget-wide v4, p0, Lh2/a;->j:J

    .line 20
    .line 21
    move-object v0, v7

    .line 22
    move-object v2, v8

    .line 23
    invoke-direct/range {v0 .. v5}, LR1/t;-><init>(LC0/d;LV1/e;LC/k;J)V

    .line 24
    .line 25
    .line 26
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    if-ne v0, v1, :cond_2

    .line 35
    .line 36
    iget-object v0, v8, LV1/e;->b:Ly1/d;

    .line 37
    .line 38
    if-eqz v0, :cond_1

    .line 39
    .line 40
    iget-boolean v0, v8, LV1/e;->a:Z

    .line 41
    .line 42
    iget-object v5, p0, Lh2/a;->h:Landroid/os/Handler;

    .line 43
    .line 44
    if-eqz v0, :cond_0

    .line 45
    .line 46
    invoke-virtual {v5, v7}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_0
    new-instance v0, LV1/b;

    .line 51
    .line 52
    const/4 v1, 0x0

    .line 53
    move-object v2, v0

    .line 54
    move-object v3, v8

    .line 55
    move-object v4, v6

    .line 56
    move-object v6, v7

    .line 57
    move v7, v1

    .line 58
    invoke-direct/range {v2 .. v7}, LV1/b;-><init>(LV1/e;Landroid/content/Context;Landroid/os/Handler;LR1/t;I)V

    .line 59
    .line 60
    .line 61
    iget-object v1, v8, LV1/e;->f:Ljava/util/concurrent/ExecutorService;

    .line 62
    .line 63
    invoke-interface {v1, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 64
    .line 65
    .line 66
    :goto_0
    return-void

    .line 67
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 68
    .line 69
    const-string v1, "ensureInitializationComplete must be called after startInitialization"

    .line 70
    .line 71
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    throw v0

    .line 75
    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 76
    .line 77
    const-string v1, "ensureInitializationComplete must be called on the main thread"

    .line 78
    .line 79
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    throw v0
.end method
