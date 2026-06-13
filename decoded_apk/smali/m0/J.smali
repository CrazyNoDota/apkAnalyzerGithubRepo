.class public final synthetic Lm0/J;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:Lm0/d;

.field public final synthetic b:LI1/q;

.field public final synthetic c:LR1/d;

.field public final synthetic d:Lm0/r;


# direct methods
.method public synthetic constructor <init>(Lm0/d;LI1/q;LR1/d;Lm0/r;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lm0/J;->a:Lm0/d;

    .line 5
    .line 6
    iput-object p2, p0, Lm0/J;->b:LI1/q;

    .line 7
    .line 8
    iput-object p3, p0, Lm0/J;->c:LR1/d;

    .line 9
    .line 10
    iput-object p4, p0, Lm0/J;->d:Lm0/r;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 12

    .line 1
    iget-object v0, p0, Lm0/J;->a:Lm0/d;

    .line 2
    .line 3
    iget-object v1, p0, Lm0/J;->b:LI1/q;

    .line 4
    .line 5
    iget-object v2, p0, Lm0/J;->c:LR1/d;

    .line 6
    .line 7
    iget-object v3, p0, Lm0/J;->d:Lm0/r;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    const/4 v4, 0x0

    .line 13
    const/16 v5, 0x4a

    .line 14
    .line 15
    :try_start_0
    iget-object v6, v0, Lm0/d;->a:Ljava/lang/Object;

    .line 16
    .line 17
    monitor-enter v6
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 18
    :try_start_1
    iget-object v7, v0, Lm0/d;->h:Lcom/google/android/gms/internal/play_billing/d;

    .line 19
    .line 20
    monitor-exit v6
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 21
    if-nez v7, :cond_0

    .line 22
    .line 23
    :try_start_2
    sget-object v2, Lm0/H;->k:Lm0/h;

    .line 24
    .line 25
    const/16 v3, 0x77

    .line 26
    .line 27
    invoke-virtual {v0, v1, v2, v3, v4}, Lm0/d;->G(LI1/q;Lm0/h;ILjava/lang/Exception;)V

    .line 28
    .line 29
    .line 30
    goto :goto_2

    .line 31
    :catch_0
    move-exception v2

    .line 32
    goto :goto_0

    .line 33
    :catch_1
    move-exception v2

    .line 34
    goto :goto_1

    .line 35
    :cond_0
    iget-object v6, v0, Lm0/d;->f:Landroid/content/Context;

    .line 36
    .line 37
    invoke-virtual {v6}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v6

    .line 41
    iget-object v8, v0, Lm0/d;->c:Ljava/lang/String;

    .line 42
    .line 43
    iget-object v9, v0, Lm0/d;->E:Ljava/lang/Long;

    .line 44
    .line 45
    invoke-virtual {v9}, Ljava/lang/Long;->longValue()J

    .line 46
    .line 47
    .line 48
    move-result-wide v9

    .line 49
    sget v11, Lcom/google/android/gms/internal/play_billing/q0;->a:I

    .line 50
    .line 51
    new-instance v11, Landroid/os/Bundle;

    .line 52
    .line 53
    invoke-direct {v11}, Landroid/os/Bundle;-><init>()V

    .line 54
    .line 55
    .line 56
    invoke-static {v11, v8, v9, v10}, Lcom/google/android/gms/internal/play_billing/q0;->b(Landroid/os/Bundle;Ljava/lang/String;J)V

    .line 57
    .line 58
    .line 59
    new-instance v8, Lm0/v;

    .line 60
    .line 61
    new-instance v9, Ljava/lang/ref/WeakReference;

    .line 62
    .line 63
    invoke-direct {v9, v2}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    invoke-direct {v8, v9, v3}, Lm0/v;-><init>(Ljava/lang/ref/WeakReference;Lm0/r;)V

    .line 67
    .line 68
    .line 69
    check-cast v7, Lcom/google/android/gms/internal/play_billing/b;

    .line 70
    .line 71
    invoke-virtual {v7, v6, v11, v8}, Lcom/google/android/gms/internal/play_billing/b;->n(Ljava/lang/String;Landroid/os/Bundle;Lm0/v;)V
    :try_end_2
    .catch Landroid/os/DeadObjectException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 72
    .line 73
    .line 74
    goto :goto_2

    .line 75
    :catchall_0
    move-exception v2

    .line 76
    :try_start_3
    monitor-exit v6
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 77
    :try_start_4
    throw v2
    :try_end_4
    .catch Landroid/os/DeadObjectException; {:try_start_4 .. :try_end_4} :catch_1
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 78
    :goto_0
    sget-object v3, Lm0/H;->i:Lm0/h;

    .line 79
    .line 80
    invoke-virtual {v0, v1, v3, v5, v2}, Lm0/d;->G(LI1/q;Lm0/h;ILjava/lang/Exception;)V

    .line 81
    .line 82
    .line 83
    goto :goto_2

    .line 84
    :goto_1
    sget-object v3, Lm0/H;->k:Lm0/h;

    .line 85
    .line 86
    invoke-virtual {v0, v1, v3, v5, v2}, Lm0/d;->G(LI1/q;Lm0/h;ILjava/lang/Exception;)V

    .line 87
    .line 88
    .line 89
    :goto_2
    return-object v4
.end method
