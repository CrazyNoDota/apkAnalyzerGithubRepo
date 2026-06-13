.class public Lm0/d;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final A:Lm0/i;

.field public final B:Z

.field public C:Ljava/util/concurrent/ExecutorService;

.field public volatile D:Lcom/google/android/gms/internal/play_billing/B0;

.field public final E:Ljava/lang/Long;

.field public final a:Ljava/lang/Object;

.field public volatile b:I

.field public final c:Ljava/lang/String;

.field public final d:Landroid/os/Handler;

.field public volatile e:LS1/d;

.field public final f:Landroid/content/Context;

.field public final g:Lb2/a;

.field public volatile h:Lcom/google/android/gms/internal/play_billing/d;

.field public volatile i:Lm0/t;

.field public j:Z

.field public k:Z

.field public l:I

.field public m:Z

.field public n:Z

.field public o:Z

.field public p:Z

.field public q:Z

.field public r:Z

.field public s:Z

.field public t:Z

.field public u:Z

.field public v:Z

.field public w:Z

.field public x:Z

.field public y:Z

.field public z:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lm0/d;->a:Ljava/lang/Object;

    const/4 v0, 0x0

    iput v0, p0, Lm0/d;->b:I

    new-instance v1, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v2

    invoke-direct {v1, v2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object v1, p0, Lm0/d;->d:Landroid/os/Handler;

    iput v0, p0, Lm0/d;->l:I

    new-instance v0, Ljava/util/Random;

    .line 3
    invoke-direct {v0}, Ljava/util/Random;-><init>()V

    invoke-virtual {v0}, Ljava/util/Random;->nextLong()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    iput-object v2, p0, Lm0/d;->E:Ljava/lang/Long;

    .line 4
    invoke-static {}, Lm0/d;->p()Ljava/lang/String;

    move-result-object v2

    iput-object v2, p0, Lm0/d;->c:Ljava/lang/String;

    .line 5
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    iput-object p1, p0, Lm0/d;->f:Landroid/content/Context;

    .line 6
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/c2;->r()Lcom/google/android/gms/internal/play_billing/b2;

    move-result-object p1

    .line 7
    invoke-virtual {p1}, Lcom/google/android/gms/internal/play_billing/h1;->d()V

    iget-object v3, p1, Lcom/google/android/gms/internal/play_billing/h1;->g:Lcom/google/android/gms/internal/play_billing/i1;

    .line 8
    check-cast v3, Lcom/google/android/gms/internal/play_billing/c2;

    invoke-static {v3, v2}, Lcom/google/android/gms/internal/play_billing/c2;->q(Lcom/google/android/gms/internal/play_billing/c2;Ljava/lang/String;)V

    .line 9
    iget-object v2, p0, Lm0/d;->f:Landroid/content/Context;

    .line 10
    invoke-virtual {v2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v2

    .line 11
    invoke-virtual {p1}, Lcom/google/android/gms/internal/play_billing/h1;->d()V

    iget-object v3, p1, Lcom/google/android/gms/internal/play_billing/h1;->g:Lcom/google/android/gms/internal/play_billing/i1;

    .line 12
    check-cast v3, Lcom/google/android/gms/internal/play_billing/c2;

    invoke-static {v3, v2}, Lcom/google/android/gms/internal/play_billing/c2;->p(Lcom/google/android/gms/internal/play_billing/c2;Ljava/lang/String;)V

    .line 13
    invoke-virtual {p1}, Lcom/google/android/gms/internal/play_billing/h1;->d()V

    iget-object v2, p1, Lcom/google/android/gms/internal/play_billing/h1;->g:Lcom/google/android/gms/internal/play_billing/i1;

    .line 14
    check-cast v2, Lcom/google/android/gms/internal/play_billing/c2;

    invoke-static {v2, v0, v1}, Lcom/google/android/gms/internal/play_billing/c2;->o(Lcom/google/android/gms/internal/play_billing/c2;J)V

    .line 15
    iget-object v0, p0, Lm0/d;->f:Landroid/content/Context;

    .line 16
    invoke-virtual {p1}, Lcom/google/android/gms/internal/play_billing/h1;->b()Lcom/google/android/gms/internal/play_billing/i1;

    move-result-object p1

    check-cast p1, Lcom/google/android/gms/internal/play_billing/c2;

    .line 17
    new-instance v1, Lb2/a;

    invoke-direct {v1, v0, p1}, Lb2/a;-><init>(Landroid/content/Context;Lcom/google/android/gms/internal/play_billing/c2;)V

    iput-object v1, p0, Lm0/d;->g:Lb2/a;

    iget-object p1, p0, Lm0/d;->f:Landroid/content/Context;

    .line 18
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Lm0/i;Landroid/content/Context;)V
    .locals 4

    .line 19
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 20
    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lm0/d;->a:Ljava/lang/Object;

    const/4 v0, 0x0

    iput v0, p0, Lm0/d;->b:I

    new-instance v1, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v2

    invoke-direct {v1, v2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object v1, p0, Lm0/d;->d:Landroid/os/Handler;

    iput v0, p0, Lm0/d;->l:I

    new-instance v0, Ljava/util/Random;

    .line 21
    invoke-direct {v0}, Ljava/util/Random;-><init>()V

    invoke-virtual {v0}, Ljava/util/Random;->nextLong()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    iput-object v2, p0, Lm0/d;->E:Ljava/lang/Long;

    .line 22
    invoke-static {}, Lm0/d;->p()Ljava/lang/String;

    move-result-object v2

    iput-object v2, p0, Lm0/d;->c:Ljava/lang/String;

    .line 23
    invoke-virtual {p2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p2

    iput-object p2, p0, Lm0/d;->f:Landroid/content/Context;

    .line 24
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/c2;->r()Lcom/google/android/gms/internal/play_billing/b2;

    move-result-object p2

    .line 25
    invoke-static {}, Lm0/d;->p()Ljava/lang/String;

    move-result-object v2

    .line 26
    invoke-virtual {p2}, Lcom/google/android/gms/internal/play_billing/h1;->d()V

    iget-object v3, p2, Lcom/google/android/gms/internal/play_billing/h1;->g:Lcom/google/android/gms/internal/play_billing/i1;

    .line 27
    check-cast v3, Lcom/google/android/gms/internal/play_billing/c2;

    invoke-static {v3, v2}, Lcom/google/android/gms/internal/play_billing/c2;->q(Lcom/google/android/gms/internal/play_billing/c2;Ljava/lang/String;)V

    .line 28
    iget-object v2, p0, Lm0/d;->f:Landroid/content/Context;

    .line 29
    invoke-virtual {v2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v2

    .line 30
    invoke-virtual {p2}, Lcom/google/android/gms/internal/play_billing/h1;->d()V

    iget-object v3, p2, Lcom/google/android/gms/internal/play_billing/h1;->g:Lcom/google/android/gms/internal/play_billing/i1;

    .line 31
    check-cast v3, Lcom/google/android/gms/internal/play_billing/c2;

    invoke-static {v3, v2}, Lcom/google/android/gms/internal/play_billing/c2;->p(Lcom/google/android/gms/internal/play_billing/c2;Ljava/lang/String;)V

    .line 32
    invoke-virtual {p2}, Lcom/google/android/gms/internal/play_billing/h1;->d()V

    iget-object v2, p2, Lcom/google/android/gms/internal/play_billing/h1;->g:Lcom/google/android/gms/internal/play_billing/i1;

    .line 33
    check-cast v2, Lcom/google/android/gms/internal/play_billing/c2;

    invoke-static {v2, v0, v1}, Lcom/google/android/gms/internal/play_billing/c2;->o(Lcom/google/android/gms/internal/play_billing/c2;J)V

    .line 34
    iget-object v0, p0, Lm0/d;->f:Landroid/content/Context;

    .line 35
    invoke-virtual {p2}, Lcom/google/android/gms/internal/play_billing/h1;->b()Lcom/google/android/gms/internal/play_billing/i1;

    move-result-object p2

    check-cast p2, Lcom/google/android/gms/internal/play_billing/c2;

    .line 36
    new-instance v1, Lb2/a;

    invoke-direct {v1, v0, p2}, Lb2/a;-><init>(Landroid/content/Context;Lcom/google/android/gms/internal/play_billing/c2;)V

    iput-object v1, p0, Lm0/d;->g:Lb2/a;

    const-string p2, "BillingClient"

    const-string v0, "Billing client should have a valid listener but the provided is null."

    .line 37
    invoke-static {p2, v0}, Lcom/google/android/gms/internal/play_billing/q0;->g(Ljava/lang/String;Ljava/lang/String;)V

    new-instance p2, LS1/d;

    iget-object v0, p0, Lm0/d;->f:Landroid/content/Context;

    iget-object v1, p0, Lm0/d;->g:Lb2/a;

    const/4 v2, 0x0

    .line 38
    invoke-direct {p2, v0, v2, v2, v1}, LS1/d;-><init>(Landroid/content/Context;Lb0/n;LI1/g;Lb2/a;)V

    iput-object p2, p0, Lm0/d;->e:LS1/d;

    iput-object p1, p0, Lm0/d;->A:Lm0/i;

    iget-object p1, p0, Lm0/d;->f:Landroid/content/Context;

    .line 39
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Lm0/i;Landroid/content/Context;Lb0/n;)V
    .locals 5

    .line 40
    invoke-static {}, Lm0/d;->p()Ljava/lang/String;

    move-result-object v0

    .line 41
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 42
    new-instance v1, Ljava/lang/Object;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    iput-object v1, p0, Lm0/d;->a:Ljava/lang/Object;

    const/4 v1, 0x0

    iput v1, p0, Lm0/d;->b:I

    new-instance v2, Landroid/os/Handler;

    .line 43
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v3

    invoke-direct {v2, v3}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object v2, p0, Lm0/d;->d:Landroid/os/Handler;

    iput v1, p0, Lm0/d;->l:I

    new-instance v2, Ljava/util/Random;

    .line 44
    invoke-direct {v2}, Ljava/util/Random;-><init>()V

    invoke-virtual {v2}, Ljava/util/Random;->nextLong()J

    move-result-wide v2

    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v4

    iput-object v4, p0, Lm0/d;->E:Ljava/lang/Long;

    iput-object v0, p0, Lm0/d;->c:Ljava/lang/String;

    .line 45
    invoke-virtual {p2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p2

    iput-object p2, p0, Lm0/d;->f:Landroid/content/Context;

    .line 46
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/c2;->r()Lcom/google/android/gms/internal/play_billing/b2;

    move-result-object p2

    .line 47
    invoke-virtual {p2}, Lcom/google/android/gms/internal/play_billing/h1;->d()V

    iget-object v4, p2, Lcom/google/android/gms/internal/play_billing/h1;->g:Lcom/google/android/gms/internal/play_billing/i1;

    .line 48
    check-cast v4, Lcom/google/android/gms/internal/play_billing/c2;

    invoke-static {v4, v0}, Lcom/google/android/gms/internal/play_billing/c2;->q(Lcom/google/android/gms/internal/play_billing/c2;Ljava/lang/String;)V

    .line 49
    iget-object v0, p0, Lm0/d;->f:Landroid/content/Context;

    .line 50
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v0

    .line 51
    invoke-virtual {p2}, Lcom/google/android/gms/internal/play_billing/h1;->d()V

    iget-object v4, p2, Lcom/google/android/gms/internal/play_billing/h1;->g:Lcom/google/android/gms/internal/play_billing/i1;

    .line 52
    check-cast v4, Lcom/google/android/gms/internal/play_billing/c2;

    invoke-static {v4, v0}, Lcom/google/android/gms/internal/play_billing/c2;->p(Lcom/google/android/gms/internal/play_billing/c2;Ljava/lang/String;)V

    .line 53
    invoke-virtual {p2}, Lcom/google/android/gms/internal/play_billing/h1;->d()V

    iget-object v0, p2, Lcom/google/android/gms/internal/play_billing/h1;->g:Lcom/google/android/gms/internal/play_billing/i1;

    .line 54
    check-cast v0, Lcom/google/android/gms/internal/play_billing/c2;

    invoke-static {v0, v2, v3}, Lcom/google/android/gms/internal/play_billing/c2;->o(Lcom/google/android/gms/internal/play_billing/c2;J)V

    .line 55
    iget-object v0, p0, Lm0/d;->f:Landroid/content/Context;

    .line 56
    invoke-virtual {p2}, Lcom/google/android/gms/internal/play_billing/h1;->b()Lcom/google/android/gms/internal/play_billing/i1;

    move-result-object p2

    check-cast p2, Lcom/google/android/gms/internal/play_billing/c2;

    .line 57
    new-instance v2, Lb2/a;

    invoke-direct {v2, v0, p2}, Lb2/a;-><init>(Landroid/content/Context;Lcom/google/android/gms/internal/play_billing/c2;)V

    iput-object v2, p0, Lm0/d;->g:Lb2/a;

    if-nez p3, :cond_0

    .line 58
    const-string p2, "BillingClient"

    const-string v0, "Billing client should have a valid listener but the provided is null."

    .line 59
    invoke-static {p2, v0}, Lcom/google/android/gms/internal/play_billing/q0;->g(Ljava/lang/String;Ljava/lang/String;)V

    :cond_0
    new-instance p2, LS1/d;

    iget-object v0, p0, Lm0/d;->f:Landroid/content/Context;

    iget-object v2, p0, Lm0/d;->g:Lb2/a;

    const/4 v3, 0x0

    .line 60
    invoke-direct {p2, v0, p3, v3, v2}, LS1/d;-><init>(Landroid/content/Context;Lb0/n;LI1/g;Lb2/a;)V

    iput-object p2, p0, Lm0/d;->e:LS1/d;

    iput-object p1, p0, Lm0/d;->A:Lm0/i;

    iput-boolean v1, p0, Lm0/d;->B:Z

    iget-object p1, p0, Lm0/d;->f:Landroid/content/Context;

    .line 61
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Lm0/i;Landroid/content/Context;Lb0/n;LI1/g;)V
    .locals 5

    .line 62
    invoke-static {}, Lm0/d;->p()Ljava/lang/String;

    move-result-object v0

    .line 63
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 64
    new-instance v1, Ljava/lang/Object;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    iput-object v1, p0, Lm0/d;->a:Ljava/lang/Object;

    const/4 v1, 0x0

    iput v1, p0, Lm0/d;->b:I

    new-instance v2, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v3

    invoke-direct {v2, v3}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object v2, p0, Lm0/d;->d:Landroid/os/Handler;

    iput v1, p0, Lm0/d;->l:I

    new-instance v2, Ljava/util/Random;

    .line 65
    invoke-direct {v2}, Ljava/util/Random;-><init>()V

    invoke-virtual {v2}, Ljava/util/Random;->nextLong()J

    move-result-wide v2

    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v4

    iput-object v4, p0, Lm0/d;->E:Ljava/lang/Long;

    iput-object v0, p0, Lm0/d;->c:Ljava/lang/String;

    .line 66
    invoke-virtual {p2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p2

    iput-object p2, p0, Lm0/d;->f:Landroid/content/Context;

    .line 67
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/c2;->r()Lcom/google/android/gms/internal/play_billing/b2;

    move-result-object p2

    .line 68
    invoke-virtual {p2}, Lcom/google/android/gms/internal/play_billing/h1;->d()V

    iget-object v4, p2, Lcom/google/android/gms/internal/play_billing/h1;->g:Lcom/google/android/gms/internal/play_billing/i1;

    .line 69
    check-cast v4, Lcom/google/android/gms/internal/play_billing/c2;

    invoke-static {v4, v0}, Lcom/google/android/gms/internal/play_billing/c2;->q(Lcom/google/android/gms/internal/play_billing/c2;Ljava/lang/String;)V

    .line 70
    iget-object v0, p0, Lm0/d;->f:Landroid/content/Context;

    .line 71
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v0

    .line 72
    invoke-virtual {p2}, Lcom/google/android/gms/internal/play_billing/h1;->d()V

    iget-object v4, p2, Lcom/google/android/gms/internal/play_billing/h1;->g:Lcom/google/android/gms/internal/play_billing/i1;

    .line 73
    check-cast v4, Lcom/google/android/gms/internal/play_billing/c2;

    invoke-static {v4, v0}, Lcom/google/android/gms/internal/play_billing/c2;->p(Lcom/google/android/gms/internal/play_billing/c2;Ljava/lang/String;)V

    .line 74
    invoke-virtual {p2}, Lcom/google/android/gms/internal/play_billing/h1;->d()V

    iget-object v0, p2, Lcom/google/android/gms/internal/play_billing/h1;->g:Lcom/google/android/gms/internal/play_billing/i1;

    .line 75
    check-cast v0, Lcom/google/android/gms/internal/play_billing/c2;

    invoke-static {v0, v2, v3}, Lcom/google/android/gms/internal/play_billing/c2;->o(Lcom/google/android/gms/internal/play_billing/c2;J)V

    .line 76
    iget-object v0, p0, Lm0/d;->f:Landroid/content/Context;

    .line 77
    invoke-virtual {p2}, Lcom/google/android/gms/internal/play_billing/h1;->b()Lcom/google/android/gms/internal/play_billing/i1;

    move-result-object p2

    check-cast p2, Lcom/google/android/gms/internal/play_billing/c2;

    .line 78
    new-instance v2, Lb2/a;

    invoke-direct {v2, v0, p2}, Lb2/a;-><init>(Landroid/content/Context;Lcom/google/android/gms/internal/play_billing/c2;)V

    iput-object v2, p0, Lm0/d;->g:Lb2/a;

    if-nez p3, :cond_0

    .line 79
    const-string p2, "BillingClient"

    const-string v0, "Billing client should have a valid listener but the provided is null."

    .line 80
    invoke-static {p2, v0}, Lcom/google/android/gms/internal/play_billing/q0;->g(Ljava/lang/String;Ljava/lang/String;)V

    :cond_0
    new-instance p2, LS1/d;

    iget-object v0, p0, Lm0/d;->f:Landroid/content/Context;

    iget-object v2, p0, Lm0/d;->g:Lb2/a;

    .line 81
    invoke-direct {p2, v0, p3, p4, v2}, LS1/d;-><init>(Landroid/content/Context;Lb0/n;LI1/g;Lb2/a;)V

    iput-object p2, p0, Lm0/d;->e:LS1/d;

    iput-object p1, p0, Lm0/d;->A:Lm0/i;

    if-eqz p4, :cond_1

    const/4 v1, 0x1

    :cond_1
    iput-boolean v1, p0, Lm0/d;->B:Z

    return-void
.end method

.method public static m(Ljava/util/concurrent/Callable;JLjava/lang/Runnable;Landroid/os/Handler;Ljava/util/concurrent/ExecutorService;)Ljava/util/concurrent/Future;
    .locals 2

    .line 1
    :try_start_0
    invoke-interface {p5, p0}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/util/concurrent/Callable;)Ljava/util/concurrent/Future;

    .line 2
    .line 3
    .line 4
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    long-to-double p1, p1

    .line 6
    new-instance p5, LC0/j;

    .line 7
    .line 8
    const/16 v0, 0xe

    .line 9
    .line 10
    invoke-direct {p5, p0, v0, p3}, LC0/j;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    const-wide v0, 0x3fee666666666666L    # 0.95

    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    mul-double/2addr p1, v0

    .line 19
    double-to-long p1, p1

    .line 20
    invoke-virtual {p4, p5, p1, p2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 21
    .line 22
    .line 23
    return-object p0

    .line 24
    :catch_0
    move-exception p0

    .line 25
    const-string p1, "BillingClient"

    .line 26
    .line 27
    const-string p2, "Async task throws exception!"

    .line 28
    .line 29
    invoke-static {p1, p2, p0}, Lcom/google/android/gms/internal/play_billing/q0;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 30
    .line 31
    .line 32
    const/4 p0, 0x0

    .line 33
    return-object p0
.end method

.method public static p()Ljava/lang/String;
    .locals 2

    .line 1
    :try_start_0
    const-string v0, "com.android.billingclient.ktx.BuildConfig"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "VERSION_NAME"

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 19
    .line 20
    return-object v0

    .line 21
    :catch_0
    const-string v0, "7.1.1"

    .line 22
    .line 23
    return-object v0
.end method


# virtual methods
.method public final A(LI1/q;Lm0/h;ILjava/lang/Exception;)V
    .locals 1

    .line 1
    const/16 v0, 0xe

    .line 2
    .line 3
    invoke-static {p4}, Lm0/F;->a(Ljava/lang/Exception;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p4

    .line 7
    invoke-virtual {p0, p3, v0, p2, p4}, Lm0/d;->I(IILm0/h;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-static {p2}, LM0/a;->s(Lm0/h;)Li2/l;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    iget-object p1, p1, LI1/q;->g:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast p1, Lg2/g;

    .line 17
    .line 18
    invoke-virtual {p1, p2}, Lg2/g;->a(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final B(LI1/q;Lm0/h;ILjava/lang/String;Ljava/lang/Exception;)V
    .locals 1

    .line 1
    const-string v0, "BillingClient"

    .line 2
    .line 3
    invoke-static {v0, p4, p5}, Lcom/google/android/gms/internal/play_billing/q0;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    const/4 p4, 0x4

    .line 7
    invoke-static {p5}, Lm0/F;->a(Ljava/lang/Exception;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p5

    .line 11
    invoke-virtual {p0, p3, p4, p2, p5}, Lm0/d;->I(IILm0/h;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-static {p2}, LM0/a;->s(Lm0/h;)Li2/l;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    iget-object p1, p1, LI1/q;->g:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast p1, Lg2/g;

    .line 21
    .line 22
    invoke-virtual {p1, p2}, Lg2/g;->a(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public final C(LI1/q;Lm0/h;ILjava/lang/Exception;)V
    .locals 1

    .line 1
    const/16 v0, 0xf

    .line 2
    .line 3
    invoke-static {p4}, Lm0/F;->a(Ljava/lang/Exception;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p4

    .line 7
    invoke-virtual {p0, p3, v0, p2, p4}, Lm0/d;->I(IILm0/h;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1, p2}, LI1/q;->d(Lm0/h;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final D()Landroid/os/Handler;
    .locals 2

    .line 1
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lm0/d;->d:Landroid/os/Handler;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    new-instance v0, Landroid/os/Handler;

    .line 11
    .line 12
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 17
    .line 18
    .line 19
    :goto_0
    return-object v0
.end method

.method public final E()Lm0/h;
    .locals 3

    .line 1
    const-string v0, "BillingClient"

    .line 2
    .line 3
    const-string v1, "Service connection is valid. No need to re-initialize."

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/google/android/gms/internal/play_billing/q0;->f(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/U1;->q()Lcom/google/android/gms/internal/play_billing/T1;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/h1;->d()V

    .line 13
    .line 14
    .line 15
    iget-object v1, v0, Lcom/google/android/gms/internal/play_billing/h1;->g:Lcom/google/android/gms/internal/play_billing/i1;

    .line 16
    .line 17
    check-cast v1, Lcom/google/android/gms/internal/play_billing/U1;

    .line 18
    .line 19
    const/4 v2, 0x6

    .line 20
    invoke-static {v1, v2}, Lcom/google/android/gms/internal/play_billing/U1;->p(Lcom/google/android/gms/internal/play_billing/U1;I)V

    .line 21
    .line 22
    .line 23
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/q2;->o()Lcom/google/android/gms/internal/play_billing/p2;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v1}, Lcom/google/android/gms/internal/play_billing/h1;->d()V

    .line 28
    .line 29
    .line 30
    iget-object v2, v1, Lcom/google/android/gms/internal/play_billing/h1;->g:Lcom/google/android/gms/internal/play_billing/i1;

    .line 31
    .line 32
    check-cast v2, Lcom/google/android/gms/internal/play_billing/q2;

    .line 33
    .line 34
    invoke-static {v2}, Lcom/google/android/gms/internal/play_billing/q2;->n(Lcom/google/android/gms/internal/play_billing/q2;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/h1;->d()V

    .line 38
    .line 39
    .line 40
    iget-object v2, v0, Lcom/google/android/gms/internal/play_billing/h1;->g:Lcom/google/android/gms/internal/play_billing/i1;

    .line 41
    .line 42
    check-cast v2, Lcom/google/android/gms/internal/play_billing/U1;

    .line 43
    .line 44
    invoke-virtual {v1}, Lcom/google/android/gms/internal/play_billing/h1;->b()Lcom/google/android/gms/internal/play_billing/i1;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    check-cast v1, Lcom/google/android/gms/internal/play_billing/q2;

    .line 49
    .line 50
    invoke-static {v2, v1}, Lcom/google/android/gms/internal/play_billing/U1;->o(Lcom/google/android/gms/internal/play_billing/U1;Lcom/google/android/gms/internal/play_billing/q2;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/h1;->b()Lcom/google/android/gms/internal/play_billing/i1;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    check-cast v0, Lcom/google/android/gms/internal/play_billing/U1;

    .line 58
    .line 59
    invoke-virtual {p0, v0}, Lm0/d;->s(Lcom/google/android/gms/internal/play_billing/U1;)V

    .line 60
    .line 61
    .line 62
    sget-object v0, Lm0/H;->j:Lm0/h;

    .line 63
    .line 64
    return-object v0
.end method

.method public final F(LI1/q;Lm0/h;ILjava/lang/Exception;)V
    .locals 2

    .line 1
    const-string v0, "BillingClient"

    .line 2
    .line 3
    const-string v1, "getBillingConfig got an exception."

    .line 4
    .line 5
    invoke-static {v0, v1, p4}, Lcom/google/android/gms/internal/play_billing/q0;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 6
    .line 7
    .line 8
    const/16 v0, 0xd

    .line 9
    .line 10
    invoke-static {p4}, Lm0/F;->a(Ljava/lang/Exception;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p4

    .line 14
    invoke-virtual {p0, p3, v0, p2, p4}, Lm0/d;->I(IILm0/h;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1, p2}, LI1/q;->e(Lm0/h;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final G(LI1/q;Lm0/h;ILjava/lang/Exception;)V
    .locals 1

    .line 1
    const/16 v0, 0x10

    .line 2
    .line 3
    invoke-static {p4}, Lm0/F;->a(Ljava/lang/Exception;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p4

    .line 7
    invoke-virtual {p0, p3, v0, p2, p4}, Lm0/d;->I(IILm0/h;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-static {p2}, LM0/a;->s(Lm0/h;)Li2/l;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    iget-object p1, p1, LI1/q;->g:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast p1, Lg2/g;

    .line 17
    .line 18
    invoke-virtual {p1, p2}, Lg2/g;->a(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final H(IILm0/h;)V
    .locals 0

    .line 1
    :try_start_0
    invoke-static {p1, p2, p3}, Lm0/F;->b(IILm0/h;)Lcom/google/android/gms/internal/play_billing/S1;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, Lm0/d;->r(Lcom/google/android/gms/internal/play_billing/S1;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :catchall_0
    move-exception p1

    .line 10
    const-string p2, "BillingClient"

    .line 11
    .line 12
    const-string p3, "Unable to log."

    .line 13
    .line 14
    invoke-static {p2, p3, p1}, Lcom/google/android/gms/internal/play_billing/q0;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final I(IILm0/h;Ljava/lang/String;)V
    .locals 0

    .line 1
    :try_start_0
    invoke-static {p1, p2, p3, p4}, Lm0/F;->c(IILm0/h;Ljava/lang/String;)Lcom/google/android/gms/internal/play_billing/S1;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, Lm0/d;->r(Lcom/google/android/gms/internal/play_billing/S1;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :catchall_0
    move-exception p1

    .line 10
    const-string p2, "BillingClient"

    .line 11
    .line 12
    const-string p3, "Unable to log."

    .line 13
    .line 14
    invoke-static {p2, p3, p1}, Lcom/google/android/gms/internal/play_billing/q0;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final J(I)V
    .locals 2

    .line 1
    :try_start_0
    invoke-static {p1}, Lm0/F;->d(I)Lcom/google/android/gms/internal/play_billing/U1;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, Lm0/d;->s(Lcom/google/android/gms/internal/play_billing/U1;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :catchall_0
    move-exception p1

    .line 10
    const-string v0, "BillingClient"

    .line 11
    .line 12
    const-string v1, "Unable to log."

    .line 13
    .line 14
    invoke-static {v0, v1, p1}, Lcom/google/android/gms/internal/play_billing/q0;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final K(Lm0/h;)V
    .locals 2

    .line 1
    invoke-static {}, Ljava/lang/Thread;->interrupted()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance v0, LC0/j;

    .line 9
    .line 10
    const/16 v1, 0x12

    .line 11
    .line 12
    invoke-direct {v0, p0, v1, p1}, LC0/j;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    iget-object p1, p0, Lm0/d;->d:Landroid/os/Handler;

    .line 16
    .line 17
    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public a(Lm0/b;LI1/q;)V
    .locals 8

    .line 1
    invoke-virtual {p0}, Lm0/d;->g()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x3

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    sget-object p1, Lm0/H;->k:Lm0/h;

    .line 9
    .line 10
    const/4 v0, 0x2

    .line 11
    invoke-virtual {p0, v0, v1, p1}, Lm0/d;->H(IILm0/h;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p2, p1}, LI1/q;->a(Lm0/h;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    iget-object v0, p1, Lm0/b;->a:Ljava/lang/String;

    .line 19
    .line 20
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    const-string p1, "BillingClient"

    .line 27
    .line 28
    const-string v0, "Please provide a valid purchase token."

    .line 29
    .line 30
    invoke-static {p1, v0}, Lcom/google/android/gms/internal/play_billing/q0;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    sget-object p1, Lm0/H;->h:Lm0/h;

    .line 34
    .line 35
    const/16 v0, 0x1a

    .line 36
    .line 37
    invoke-virtual {p0, v0, v1, p1}, Lm0/d;->H(IILm0/h;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p2, p1}, LI1/q;->a(Lm0/h;)V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :cond_1
    iget-boolean v0, p0, Lm0/d;->o:Z

    .line 45
    .line 46
    if-nez v0, :cond_2

    .line 47
    .line 48
    sget-object p1, Lm0/H;->b:Lm0/h;

    .line 49
    .line 50
    const/16 v0, 0x1b

    .line 51
    .line 52
    invoke-virtual {p0, v0, v1, p1}, Lm0/d;->H(IILm0/h;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p2, p1}, LI1/q;->a(Lm0/h;)V

    .line 56
    .line 57
    .line 58
    return-void

    .line 59
    :cond_2
    new-instance v2, Lm0/p;

    .line 60
    .line 61
    const/4 v0, 0x5

    .line 62
    invoke-direct {v2, p0, p2, p1, v0}, Lm0/p;-><init>(Lm0/d;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 63
    .line 64
    .line 65
    new-instance v5, LC0/j;

    .line 66
    .line 67
    const/16 p1, 0x14

    .line 68
    .line 69
    invoke-direct {v5, p0, p1, p2}, LC0/j;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p0}, Lm0/d;->D()Landroid/os/Handler;

    .line 73
    .line 74
    .line 75
    move-result-object v6

    .line 76
    invoke-virtual {p0}, Lm0/d;->q()Ljava/util/concurrent/ExecutorService;

    .line 77
    .line 78
    .line 79
    move-result-object v7

    .line 80
    const-wide/16 v3, 0x7530

    .line 81
    .line 82
    invoke-static/range {v2 .. v7}, Lm0/d;->m(Ljava/util/concurrent/Callable;JLjava/lang/Runnable;Landroid/os/Handler;Ljava/util/concurrent/ExecutorService;)Ljava/util/concurrent/Future;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    if-nez p1, :cond_3

    .line 87
    .line 88
    invoke-virtual {p0}, Lm0/d;->n()Lm0/h;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    const/16 v0, 0x19

    .line 93
    .line 94
    invoke-virtual {p0, v0, v1, p1}, Lm0/d;->H(IILm0/h;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {p2, p1}, LI1/q;->a(Lm0/h;)V

    .line 98
    .line 99
    .line 100
    :cond_3
    return-void
.end method

.method public b(LI1/q;LN2/w;)V
    .locals 9

    .line 1
    invoke-virtual {p0}, Lm0/d;->g()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p1, LI1/q;->g:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Lg2/g;

    .line 8
    .line 9
    const/4 v2, 0x4

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    sget-object p1, Lm0/H;->k:Lm0/h;

    .line 13
    .line 14
    const/4 p2, 0x2

    .line 15
    invoke-virtual {p0, p2, v2, p1}, Lm0/d;->H(IILm0/h;)V

    .line 16
    .line 17
    .line 18
    invoke-static {p1}, LM0/a;->s(Lm0/h;)Li2/l;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {v1, p1}, Lg2/g;->a(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    new-instance v3, Lm0/p;

    .line 27
    .line 28
    const/4 v0, 0x0

    .line 29
    invoke-direct {v3, p0, p2, p1, v0}, Lm0/p;-><init>(Lm0/d;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 30
    .line 31
    .line 32
    new-instance v6, LC0/j;

    .line 33
    .line 34
    invoke-direct {v6, p0, p1, p2}, LC0/j;-><init>(Lm0/d;LI1/q;LN2/w;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0}, Lm0/d;->D()Landroid/os/Handler;

    .line 38
    .line 39
    .line 40
    move-result-object v7

    .line 41
    invoke-virtual {p0}, Lm0/d;->q()Ljava/util/concurrent/ExecutorService;

    .line 42
    .line 43
    .line 44
    move-result-object v8

    .line 45
    const-wide/16 v4, 0x7530

    .line 46
    .line 47
    invoke-static/range {v3 .. v8}, Lm0/d;->m(Ljava/util/concurrent/Callable;JLjava/lang/Runnable;Landroid/os/Handler;Ljava/util/concurrent/ExecutorService;)Ljava/util/concurrent/Future;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    if-nez p1, :cond_1

    .line 52
    .line 53
    invoke-virtual {p0}, Lm0/d;->n()Lm0/h;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    const/16 p2, 0x19

    .line 58
    .line 59
    invoke-virtual {p0, p2, v2, p1}, Lm0/d;->H(IILm0/h;)V

    .line 60
    .line 61
    .line 62
    invoke-static {p1}, LM0/a;->s(Lm0/h;)Li2/l;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    invoke-virtual {v1, p1}, Lg2/g;->a(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    :cond_1
    return-void
.end method

.method public final c(LI1/q;)V
    .locals 9

    .line 1
    invoke-virtual {p0}, Lm0/d;->g()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    sget-object v0, Lm0/H;->k:Lm0/h;

    .line 9
    .line 10
    const/4 v2, 0x2

    .line 11
    invoke-virtual {p0, p1, v0, v2, v1}, Lm0/d;->C(LI1/q;Lm0/h;ILjava/lang/Exception;)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    iget-boolean v0, p0, Lm0/d;->x:Z

    .line 16
    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    const-string v0, "BillingClient"

    .line 20
    .line 21
    const-string v2, "Current client doesn\'t support alternative billing only."

    .line 22
    .line 23
    invoke-static {v0, v2}, Lcom/google/android/gms/internal/play_billing/q0;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    sget-object v0, Lm0/H;->C:Lm0/h;

    .line 27
    .line 28
    const/16 v2, 0x42

    .line 29
    .line 30
    invoke-virtual {p0, p1, v0, v2, v1}, Lm0/d;->C(LI1/q;Lm0/h;ILjava/lang/Exception;)V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :cond_1
    new-instance v3, LV1/c;

    .line 35
    .line 36
    const/4 v0, 0x3

    .line 37
    invoke-direct {v3, p0, p1, v0}, LV1/c;-><init>(Lm0/d;Ljava/lang/Object;I)V

    .line 38
    .line 39
    .line 40
    new-instance v6, LC0/j;

    .line 41
    .line 42
    const/16 v0, 0x16

    .line 43
    .line 44
    invoke-direct {v6, p0, v0, p1}, LC0/j;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0}, Lm0/d;->D()Landroid/os/Handler;

    .line 48
    .line 49
    .line 50
    move-result-object v7

    .line 51
    invoke-virtual {p0}, Lm0/d;->q()Ljava/util/concurrent/ExecutorService;

    .line 52
    .line 53
    .line 54
    move-result-object v8

    .line 55
    const-wide/16 v4, 0x7530

    .line 56
    .line 57
    invoke-static/range {v3 .. v8}, Lm0/d;->m(Ljava/util/concurrent/Callable;JLjava/lang/Runnable;Landroid/os/Handler;Ljava/util/concurrent/ExecutorService;)Ljava/util/concurrent/Future;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    if-nez v0, :cond_2

    .line 62
    .line 63
    invoke-virtual {p0}, Lm0/d;->n()Lm0/h;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    const/16 v2, 0x19

    .line 68
    .line 69
    invoke-virtual {p0, p1, v0, v2, v1}, Lm0/d;->C(LI1/q;Lm0/h;ILjava/lang/Exception;)V

    .line 70
    .line 71
    .line 72
    :cond_2
    return-void
.end method

.method public d()V
    .locals 5

    .line 1
    const/16 v0, 0xc

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lm0/d;->J(I)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lm0/d;->a:Ljava/lang/Object;

    .line 7
    .line 8
    monitor-enter v0

    .line 9
    :try_start_0
    iget-object v1, p0, Lm0/d;->e:LS1/d;

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    iget-object v1, p0, Lm0/d;->e:LS1/d;

    .line 14
    .line 15
    iget-object v2, v1, LS1/d;->f:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v2, Lm0/I;

    .line 18
    .line 19
    iget-object v3, v1, LS1/d;->b:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v3, Landroid/content/Context;

    .line 22
    .line 23
    invoke-virtual {v2, v3}, Lm0/I;->b(Landroid/content/Context;)V

    .line 24
    .line 25
    .line 26
    iget-object v1, v1, LS1/d;->g:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast v1, Lm0/I;

    .line 29
    .line 30
    invoke-virtual {v1, v3}, Lm0/I;->b(Landroid/content/Context;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :catchall_0
    move-exception v1

    .line 35
    :try_start_1
    const-string v2, "BillingClient"

    .line 36
    .line 37
    const-string v3, "There was an exception while shutting down broadcast manager while ending connection!"

    .line 38
    .line 39
    invoke-static {v2, v3, v1}, Lcom/google/android/gms/internal/play_billing/q0;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_3

    .line 40
    .line 41
    .line 42
    :cond_0
    :goto_0
    :try_start_2
    const-string v1, "BillingClient"

    .line 43
    .line 44
    const-string v2, "Unbinding from service."

    .line 45
    .line 46
    invoke-static {v1, v2}, Lcom/google/android/gms/internal/play_billing/q0;->f(Ljava/lang/String;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0}, Lm0/d;->u()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 50
    .line 51
    .line 52
    goto :goto_1

    .line 53
    :catchall_1
    move-exception v1

    .line 54
    :try_start_3
    const-string v2, "BillingClient"

    .line 55
    .line 56
    const-string v3, "There was an exception while unbinding from the service while ending connection!"

    .line 57
    .line 58
    invoke-static {v2, v3, v1}, Lcom/google/android/gms/internal/play_billing/q0;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 59
    .line 60
    .line 61
    :goto_1
    const/4 v1, 0x3

    .line 62
    :try_start_4
    monitor-enter p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 63
    :try_start_5
    iget-object v2, p0, Lm0/d;->C:Ljava/util/concurrent/ExecutorService;

    .line 64
    .line 65
    if-eqz v2, :cond_1

    .line 66
    .line 67
    invoke-interface {v2}, Ljava/util/concurrent/ExecutorService;->shutdownNow()Ljava/util/List;

    .line 68
    .line 69
    .line 70
    const/4 v2, 0x0

    .line 71
    iput-object v2, p0, Lm0/d;->C:Ljava/util/concurrent/ExecutorService;

    .line 72
    .line 73
    iput-object v2, p0, Lm0/d;->D:Lcom/google/android/gms/internal/play_billing/B0;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 74
    .line 75
    :cond_1
    :try_start_6
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    .line 76
    goto :goto_2

    .line 77
    :catchall_2
    move-exception v2

    .line 78
    goto :goto_3

    .line 79
    :goto_2
    :try_start_7
    invoke-virtual {p0, v1}, Lm0/d;->t(I)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 80
    .line 81
    .line 82
    goto :goto_4

    .line 83
    :catchall_3
    move-exception v1

    .line 84
    goto :goto_5

    .line 85
    :goto_3
    :try_start_8
    monitor-exit p0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    .line 86
    :try_start_9
    throw v2
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 87
    :catchall_4
    move-exception v2

    .line 88
    :try_start_a
    const-string v3, "BillingClient"

    .line 89
    .line 90
    const-string v4, "There was an exception while shutting down the executor service while ending connection!"

    .line 91
    .line 92
    invoke-static {v3, v4, v2}, Lcom/google/android/gms/internal/play_billing/q0;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    .line 93
    .line 94
    .line 95
    goto :goto_2

    .line 96
    :goto_4
    :try_start_b
    monitor-exit v0

    .line 97
    return-void

    .line 98
    :catchall_5
    move-exception v2

    .line 99
    invoke-virtual {p0, v1}, Lm0/d;->t(I)V

    .line 100
    .line 101
    .line 102
    throw v2

    .line 103
    :goto_5
    monitor-exit v0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_3

    .line 104
    throw v1
.end method

.method public final e(LI1/q;)V
    .locals 9

    .line 1
    invoke-virtual {p0}, Lm0/d;->g()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const-string v1, "BillingClient"

    .line 6
    .line 7
    const/16 v2, 0xd

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    const-string v0, "Service disconnected."

    .line 12
    .line 13
    invoke-static {v1, v0}, Lcom/google/android/gms/internal/play_billing/q0;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    sget-object v0, Lm0/H;->k:Lm0/h;

    .line 17
    .line 18
    const/4 v1, 0x2

    .line 19
    invoke-virtual {p0, v1, v2, v0}, Lm0/d;->H(IILm0/h;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1, v0}, LI1/q;->e(Lm0/h;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    iget-boolean v0, p0, Lm0/d;->u:Z

    .line 27
    .line 28
    if-nez v0, :cond_1

    .line 29
    .line 30
    const-string v0, "Current client doesn\'t support get billing config."

    .line 31
    .line 32
    invoke-static {v1, v0}, Lcom/google/android/gms/internal/play_billing/q0;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    sget-object v0, Lm0/H;->y:Lm0/h;

    .line 36
    .line 37
    const/16 v1, 0x20

    .line 38
    .line 39
    invoke-virtual {p0, v1, v2, v0}, Lm0/d;->H(IILm0/h;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p1, v0}, LI1/q;->e(Lm0/h;)V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :cond_1
    new-instance v3, LV1/c;

    .line 47
    .line 48
    const/4 v0, 0x2

    .line 49
    invoke-direct {v3, p0, p1, v0}, LV1/c;-><init>(Lm0/d;Ljava/lang/Object;I)V

    .line 50
    .line 51
    .line 52
    new-instance v6, LC0/j;

    .line 53
    .line 54
    const/16 v0, 0x15

    .line 55
    .line 56
    invoke-direct {v6, p0, v0, p1}, LC0/j;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0}, Lm0/d;->D()Landroid/os/Handler;

    .line 60
    .line 61
    .line 62
    move-result-object v7

    .line 63
    invoke-virtual {p0}, Lm0/d;->q()Ljava/util/concurrent/ExecutorService;

    .line 64
    .line 65
    .line 66
    move-result-object v8

    .line 67
    const-wide/16 v4, 0x7530

    .line 68
    .line 69
    invoke-static/range {v3 .. v8}, Lm0/d;->m(Ljava/util/concurrent/Callable;JLjava/lang/Runnable;Landroid/os/Handler;Ljava/util/concurrent/ExecutorService;)Ljava/util/concurrent/Future;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    if-nez v0, :cond_2

    .line 74
    .line 75
    invoke-virtual {p0}, Lm0/d;->n()Lm0/h;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    const/16 v1, 0x19

    .line 80
    .line 81
    invoke-virtual {p0, v1, v2, v0}, Lm0/d;->H(IILm0/h;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {p1, v0}, LI1/q;->e(Lm0/h;)V

    .line 85
    .line 86
    .line 87
    :cond_2
    return-void
.end method

.method public final f(LI1/q;)V
    .locals 9

    .line 1
    invoke-virtual {p0}, Lm0/d;->g()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    sget-object v0, Lm0/H;->k:Lm0/h;

    .line 9
    .line 10
    const/4 v2, 0x2

    .line 11
    invoke-virtual {p0, p1, v0, v2, v1}, Lm0/d;->A(LI1/q;Lm0/h;ILjava/lang/Exception;)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    iget-boolean v0, p0, Lm0/d;->x:Z

    .line 16
    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    const-string v0, "BillingClient"

    .line 20
    .line 21
    const-string v2, "Current client doesn\'t support alternative billing only."

    .line 22
    .line 23
    invoke-static {v0, v2}, Lcom/google/android/gms/internal/play_billing/q0;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    sget-object v0, Lm0/H;->C:Lm0/h;

    .line 27
    .line 28
    const/16 v2, 0x42

    .line 29
    .line 30
    invoke-virtual {p0, p1, v0, v2, v1}, Lm0/d;->A(LI1/q;Lm0/h;ILjava/lang/Exception;)V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :cond_1
    new-instance v3, LV1/c;

    .line 35
    .line 36
    const/4 v0, 0x1

    .line 37
    invoke-direct {v3, p0, p1, v0}, LV1/c;-><init>(Lm0/d;Ljava/lang/Object;I)V

    .line 38
    .line 39
    .line 40
    new-instance v6, LC0/j;

    .line 41
    .line 42
    const/16 v0, 0xd

    .line 43
    .line 44
    invoke-direct {v6, p0, v0, p1}, LC0/j;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0}, Lm0/d;->D()Landroid/os/Handler;

    .line 48
    .line 49
    .line 50
    move-result-object v7

    .line 51
    invoke-virtual {p0}, Lm0/d;->q()Ljava/util/concurrent/ExecutorService;

    .line 52
    .line 53
    .line 54
    move-result-object v8

    .line 55
    const-wide/16 v4, 0x7530

    .line 56
    .line 57
    invoke-static/range {v3 .. v8}, Lm0/d;->m(Ljava/util/concurrent/Callable;JLjava/lang/Runnable;Landroid/os/Handler;Ljava/util/concurrent/ExecutorService;)Ljava/util/concurrent/Future;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    if-nez v0, :cond_2

    .line 62
    .line 63
    invoke-virtual {p0}, Lm0/d;->n()Lm0/h;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    const/16 v2, 0x19

    .line 68
    .line 69
    invoke-virtual {p0, p1, v0, v2, v1}, Lm0/d;->A(LI1/q;Lm0/h;ILjava/lang/Exception;)V

    .line 70
    .line 71
    .line 72
    :cond_2
    return-void
.end method

.method public final g()Z
    .locals 4

    .line 1
    iget-object v0, p0, Lm0/d;->a:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget v1, p0, Lm0/d;->b:I

    .line 5
    .line 6
    const/4 v2, 0x2

    .line 7
    const/4 v3, 0x0

    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    iget-object v1, p0, Lm0/d;->h:Lcom/google/android/gms/internal/play_billing/d;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    iget-object v1, p0, Lm0/d;->i:Lm0/t;

    .line 15
    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    const/4 v3, 0x1

    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception v1

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    :goto_0
    monitor-exit v0

    .line 23
    return v3

    .line 24
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    throw v1
.end method

.method public h(LR1/d;LF0/m;)Lm0/h;
    .locals 26

    .line 1
    move-object/from16 v8, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    move-object/from16 v6, p2

    .line 6
    .line 7
    const-string v9, "BUY_INTENT"

    .line 8
    .line 9
    const-string v1, "proxyPackageVersion"

    .line 10
    .line 11
    iget-object v2, v8, Lm0/d;->e:LS1/d;

    .line 12
    .line 13
    const/4 v10, 0x2

    .line 14
    if-eqz v2, :cond_43

    .line 15
    .line 16
    iget-object v2, v8, Lm0/d;->e:LS1/d;

    .line 17
    .line 18
    iget-object v2, v2, LS1/d;->c:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v2, Lb0/n;

    .line 21
    .line 22
    if-eqz v2, :cond_43

    .line 23
    .line 24
    invoke-virtual/range {p0 .. p0}, Lm0/d;->g()Z

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    if-nez v2, :cond_0

    .line 29
    .line 30
    sget-object v0, Lm0/H;->k:Lm0/h;

    .line 31
    .line 32
    invoke-virtual {v8, v10, v10, v0}, Lm0/d;->H(IILm0/h;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v8, v0}, Lm0/d;->K(Lm0/h;)V

    .line 36
    .line 37
    .line 38
    return-object v0

    .line 39
    :cond_0
    new-instance v2, Ljava/util/ArrayList;

    .line 40
    .line 41
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 42
    .line 43
    .line 44
    iget-object v3, v6, LF0/m;->f:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast v3, Ljava/util/ArrayList;

    .line 47
    .line 48
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 49
    .line 50
    .line 51
    iget-object v3, v6, LF0/m;->e:Ljava/lang/Object;

    .line 52
    .line 53
    check-cast v3, Lcom/google/android/gms/internal/play_billing/D;

    .line 54
    .line 55
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 56
    .line 57
    .line 58
    move-result-object v4

    .line 59
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 60
    .line 61
    .line 62
    move-result v5

    .line 63
    if-eqz v5, :cond_1

    .line 64
    .line 65
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v4

    .line 69
    goto :goto_0

    .line 70
    :cond_1
    const/4 v4, 0x0

    .line 71
    :goto_0
    if-nez v4, :cond_42

    .line 72
    .line 73
    invoke-virtual {v3}, Lcom/google/android/gms/internal/play_billing/D;->iterator()Ljava/util/Iterator;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    check-cast v4, Lcom/google/android/gms/internal/play_billing/A;

    .line 78
    .line 79
    invoke-virtual {v4}, Lcom/google/android/gms/internal/play_billing/A;->hasNext()Z

    .line 80
    .line 81
    .line 82
    move-result v5

    .line 83
    if-eqz v5, :cond_2

    .line 84
    .line 85
    invoke-virtual {v4}, Lcom/google/android/gms/internal/play_billing/A;->next()Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v4

    .line 89
    goto :goto_1

    .line 90
    :cond_2
    const/4 v4, 0x0

    .line 91
    :goto_1
    check-cast v4, Lm0/e;

    .line 92
    .line 93
    iget-object v5, v4, Lm0/e;->a:Lm0/m;

    .line 94
    .line 95
    iget-object v7, v5, Lm0/m;->c:Ljava/lang/String;

    .line 96
    .line 97
    iget-object v5, v5, Lm0/m;->d:Ljava/lang/String;

    .line 98
    .line 99
    const-string v12, "subs"

    .line 100
    .line 101
    invoke-virtual {v5, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    move-result v12

    .line 105
    const/16 v13, 0x9

    .line 106
    .line 107
    const-string v14, "BillingClient"

    .line 108
    .line 109
    if-eqz v12, :cond_4

    .line 110
    .line 111
    iget-boolean v12, v8, Lm0/d;->j:Z

    .line 112
    .line 113
    if-eqz v12, :cond_3

    .line 114
    .line 115
    goto :goto_2

    .line 116
    :cond_3
    const-string v0, "Current client doesn\'t support subscriptions."

    .line 117
    .line 118
    invoke-static {v14, v0}, Lcom/google/android/gms/internal/play_billing/q0;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    sget-object v0, Lm0/H;->m:Lm0/h;

    .line 122
    .line 123
    invoke-virtual {v8, v13, v10, v0}, Lm0/d;->H(IILm0/h;)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {v8, v0}, Lm0/d;->K(Lm0/h;)V

    .line 127
    .line 128
    .line 129
    return-object v0

    .line 130
    :cond_4
    :goto_2
    iget-object v12, v6, LF0/m;->b:Ljava/lang/Object;

    .line 131
    .line 132
    check-cast v12, Ljava/lang/String;

    .line 133
    .line 134
    if-nez v12, :cond_5

    .line 135
    .line 136
    iget-object v12, v6, LF0/m;->c:Ljava/lang/Object;

    .line 137
    .line 138
    check-cast v12, Ljava/lang/String;

    .line 139
    .line 140
    if-nez v12, :cond_5

    .line 141
    .line 142
    iget-object v12, v6, LF0/m;->d:Ljava/lang/Object;

    .line 143
    .line 144
    check-cast v12, Lm0/g;

    .line 145
    .line 146
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 147
    .line 148
    .line 149
    iget v12, v12, Lm0/g;->a:I

    .line 150
    .line 151
    if-nez v12, :cond_5

    .line 152
    .line 153
    iget-object v12, v6, LF0/m;->e:Ljava/lang/Object;

    .line 154
    .line 155
    check-cast v12, Lcom/google/android/gms/internal/play_billing/D;

    .line 156
    .line 157
    invoke-interface {v12}, Ljava/util/Collection;->stream()Ljava/util/stream/Stream;

    .line 158
    .line 159
    .line 160
    move-result-object v12

    .line 161
    new-instance v15, Lm0/D;

    .line 162
    .line 163
    invoke-direct {v15}, Ljava/lang/Object;-><init>()V

    .line 164
    .line 165
    .line 166
    invoke-interface {v12, v15}, Ljava/util/stream/Stream;->anyMatch(Ljava/util/function/Predicate;)Z

    .line 167
    .line 168
    .line 169
    move-result v12

    .line 170
    if-nez v12, :cond_5

    .line 171
    .line 172
    iget-boolean v12, v6, LF0/m;->a:Z

    .line 173
    .line 174
    if-nez v12, :cond_5

    .line 175
    .line 176
    goto :goto_3

    .line 177
    :cond_5
    iget-boolean v12, v8, Lm0/d;->m:Z

    .line 178
    .line 179
    if-eqz v12, :cond_41

    .line 180
    .line 181
    :goto_3
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 182
    .line 183
    .line 184
    move-result v12

    .line 185
    const/4 v15, 0x1

    .line 186
    if-le v12, v15, :cond_7

    .line 187
    .line 188
    iget-boolean v12, v8, Lm0/d;->s:Z

    .line 189
    .line 190
    if-eqz v12, :cond_6

    .line 191
    .line 192
    goto :goto_4

    .line 193
    :cond_6
    const-string v0, "Current client doesn\'t support multi-item purchases."

    .line 194
    .line 195
    invoke-static {v14, v0}, Lcom/google/android/gms/internal/play_billing/q0;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 196
    .line 197
    .line 198
    sget-object v0, Lm0/H;->r:Lm0/h;

    .line 199
    .line 200
    const/16 v1, 0x13

    .line 201
    .line 202
    invoke-virtual {v8, v1, v10, v0}, Lm0/d;->H(IILm0/h;)V

    .line 203
    .line 204
    .line 205
    invoke-virtual {v8, v0}, Lm0/d;->K(Lm0/h;)V

    .line 206
    .line 207
    .line 208
    return-object v0

    .line 209
    :cond_7
    :goto_4
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    .line 210
    .line 211
    .line 212
    move-result v12

    .line 213
    if-nez v12, :cond_9

    .line 214
    .line 215
    iget-boolean v12, v8, Lm0/d;->t:Z

    .line 216
    .line 217
    if-eqz v12, :cond_8

    .line 218
    .line 219
    goto :goto_5

    .line 220
    :cond_8
    const-string v0, "Current client doesn\'t support purchases with ProductDetails."

    .line 221
    .line 222
    invoke-static {v14, v0}, Lcom/google/android/gms/internal/play_billing/q0;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 223
    .line 224
    .line 225
    sget-object v0, Lm0/H;->t:Lm0/h;

    .line 226
    .line 227
    const/16 v1, 0x14

    .line 228
    .line 229
    invoke-virtual {v8, v1, v10, v0}, Lm0/d;->H(IILm0/h;)V

    .line 230
    .line 231
    .line 232
    invoke-virtual {v8, v0}, Lm0/d;->K(Lm0/h;)V

    .line 233
    .line 234
    .line 235
    return-object v0

    .line 236
    :cond_9
    :goto_5
    iget-object v12, v6, LF0/m;->e:Ljava/lang/Object;

    .line 237
    .line 238
    check-cast v12, Lcom/google/android/gms/internal/play_billing/D;

    .line 239
    .line 240
    invoke-virtual {v12}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 241
    .line 242
    .line 243
    move-result v12

    .line 244
    if-eqz v12, :cond_a

    .line 245
    .line 246
    sget-object v12, Lm0/H;->j:Lm0/h;

    .line 247
    .line 248
    move-object/from16 v18, v5

    .line 249
    .line 250
    move-object/from16 v17, v7

    .line 251
    .line 252
    move-object/from16 v19, v9

    .line 253
    .line 254
    goto/16 :goto_a

    .line 255
    .line 256
    :cond_a
    iget-object v12, v6, LF0/m;->e:Ljava/lang/Object;

    .line 257
    .line 258
    check-cast v12, Lcom/google/android/gms/internal/play_billing/D;

    .line 259
    .line 260
    const/4 v13, 0x0

    .line 261
    invoke-interface {v12, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 262
    .line 263
    .line 264
    move-result-object v12

    .line 265
    check-cast v12, Lm0/e;

    .line 266
    .line 267
    const/16 v16, 0x1

    .line 268
    .line 269
    move/from16 v13, v16

    .line 270
    .line 271
    :goto_6
    iget-object v15, v6, LF0/m;->e:Ljava/lang/Object;

    .line 272
    .line 273
    check-cast v15, Lcom/google/android/gms/internal/play_billing/D;

    .line 274
    .line 275
    invoke-virtual {v15}, Ljava/util/AbstractCollection;->size()I

    .line 276
    .line 277
    .line 278
    move-result v15

    .line 279
    const-string v11, "play_pass_subs"

    .line 280
    .line 281
    if-ge v13, v15, :cond_d

    .line 282
    .line 283
    iget-object v15, v6, LF0/m;->e:Ljava/lang/Object;

    .line 284
    .line 285
    check-cast v15, Lcom/google/android/gms/internal/play_billing/D;

    .line 286
    .line 287
    invoke-interface {v15, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 288
    .line 289
    .line 290
    move-result-object v15

    .line 291
    check-cast v15, Lm0/e;

    .line 292
    .line 293
    invoke-virtual {v15}, Lm0/e;->a()Lm0/m;

    .line 294
    .line 295
    .line 296
    move-result-object v18

    .line 297
    invoke-virtual/range {v18 .. v18}, Lm0/m;->c()Ljava/lang/String;

    .line 298
    .line 299
    .line 300
    move-result-object v10

    .line 301
    invoke-virtual {v12}, Lm0/e;->a()Lm0/m;

    .line 302
    .line 303
    .line 304
    move-result-object v18

    .line 305
    move-object/from16 v19, v9

    .line 306
    .line 307
    invoke-virtual/range {v18 .. v18}, Lm0/m;->c()Ljava/lang/String;

    .line 308
    .line 309
    .line 310
    move-result-object v9

    .line 311
    invoke-virtual {v10, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 312
    .line 313
    .line 314
    move-result v9

    .line 315
    if-nez v9, :cond_c

    .line 316
    .line 317
    invoke-virtual {v15}, Lm0/e;->a()Lm0/m;

    .line 318
    .line 319
    .line 320
    move-result-object v9

    .line 321
    invoke-virtual {v9}, Lm0/m;->c()Ljava/lang/String;

    .line 322
    .line 323
    .line 324
    move-result-object v9

    .line 325
    invoke-virtual {v9, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 326
    .line 327
    .line 328
    move-result v9

    .line 329
    if-eqz v9, :cond_b

    .line 330
    .line 331
    goto :goto_7

    .line 332
    :cond_b
    const-string v9, "All products should have same ProductType."

    .line 333
    .line 334
    const/4 v10, 0x5

    .line 335
    invoke-static {v9, v10}, Lm0/H;->a(Ljava/lang/String;I)Lm0/h;

    .line 336
    .line 337
    .line 338
    move-result-object v12

    .line 339
    move-object/from16 v18, v5

    .line 340
    .line 341
    move-object/from16 v17, v7

    .line 342
    .line 343
    goto/16 :goto_a

    .line 344
    .line 345
    :cond_c
    :goto_7
    add-int/lit8 v13, v13, 0x1

    .line 346
    .line 347
    move-object/from16 v9, v19

    .line 348
    .line 349
    const/4 v10, 0x2

    .line 350
    goto :goto_6

    .line 351
    :cond_d
    move-object/from16 v19, v9

    .line 352
    .line 353
    invoke-virtual {v12}, Lm0/e;->a()Lm0/m;

    .line 354
    .line 355
    .line 356
    move-result-object v9

    .line 357
    invoke-virtual {v9}, Lm0/m;->d()Ljava/lang/String;

    .line 358
    .line 359
    .line 360
    move-result-object v9

    .line 361
    new-instance v10, Ljava/util/HashSet;

    .line 362
    .line 363
    invoke-direct {v10}, Ljava/util/HashSet;-><init>()V

    .line 364
    .line 365
    .line 366
    new-instance v13, Ljava/util/HashSet;

    .line 367
    .line 368
    invoke-direct {v13}, Ljava/util/HashSet;-><init>()V

    .line 369
    .line 370
    .line 371
    iget-object v15, v6, LF0/m;->e:Ljava/lang/Object;

    .line 372
    .line 373
    check-cast v15, Lcom/google/android/gms/internal/play_billing/D;

    .line 374
    .line 375
    invoke-interface {v15}, Ljava/util/List;->size()I

    .line 376
    .line 377
    .line 378
    move-result v0

    .line 379
    move-object/from16 v18, v5

    .line 380
    .line 381
    move-object/from16 v17, v7

    .line 382
    .line 383
    const/4 v5, 0x0

    .line 384
    :goto_8
    const-string v7, "."

    .line 385
    .line 386
    if-ge v5, v0, :cond_11

    .line 387
    .line 388
    invoke-interface {v15, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 389
    .line 390
    .line 391
    move-result-object v20

    .line 392
    check-cast v20, Lm0/e;

    .line 393
    .line 394
    invoke-virtual/range {v20 .. v20}, Lm0/e;->a()Lm0/m;

    .line 395
    .line 396
    .line 397
    move-result-object v21

    .line 398
    move/from16 v22, v0

    .line 399
    .line 400
    invoke-virtual/range {v21 .. v21}, Lm0/m;->c()Ljava/lang/String;

    .line 401
    .line 402
    .line 403
    move-result-object v0

    .line 404
    move-object/from16 v21, v15

    .line 405
    .line 406
    const-string v15, "subs"

    .line 407
    .line 408
    invoke-virtual {v0, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 409
    .line 410
    .line 411
    invoke-virtual/range {v20 .. v20}, Lm0/e;->a()Lm0/m;

    .line 412
    .line 413
    .line 414
    move-result-object v0

    .line 415
    invoke-virtual {v0}, Lm0/m;->b()Ljava/lang/String;

    .line 416
    .line 417
    .line 418
    move-result-object v0

    .line 419
    invoke-virtual {v10, v0}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 420
    .line 421
    .line 422
    move-result v0

    .line 423
    if-eqz v0, :cond_e

    .line 424
    .line 425
    invoke-virtual/range {v20 .. v20}, Lm0/e;->a()Lm0/m;

    .line 426
    .line 427
    .line 428
    move-result-object v0

    .line 429
    invoke-virtual {v0}, Lm0/m;->b()Ljava/lang/String;

    .line 430
    .line 431
    .line 432
    move-result-object v0

    .line 433
    new-instance v5, Ljava/lang/StringBuilder;

    .line 434
    .line 435
    const-string v9, "ProductId can not be duplicated. Invalid product id: "

    .line 436
    .line 437
    invoke-direct {v5, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 438
    .line 439
    .line 440
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 441
    .line 442
    .line 443
    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 444
    .line 445
    .line 446
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 447
    .line 448
    .line 449
    move-result-object v0

    .line 450
    const/4 v5, 0x5

    .line 451
    invoke-static {v0, v5}, Lm0/H;->a(Ljava/lang/String;I)Lm0/h;

    .line 452
    .line 453
    .line 454
    move-result-object v12

    .line 455
    goto/16 :goto_a

    .line 456
    .line 457
    :cond_e
    invoke-virtual/range {v20 .. v20}, Lm0/e;->a()Lm0/m;

    .line 458
    .line 459
    .line 460
    move-result-object v0

    .line 461
    invoke-virtual {v0}, Lm0/m;->b()Ljava/lang/String;

    .line 462
    .line 463
    .line 464
    move-result-object v0

    .line 465
    invoke-virtual {v10, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 466
    .line 467
    .line 468
    invoke-virtual {v12}, Lm0/e;->a()Lm0/m;

    .line 469
    .line 470
    .line 471
    move-result-object v0

    .line 472
    invoke-virtual {v0}, Lm0/m;->c()Ljava/lang/String;

    .line 473
    .line 474
    .line 475
    move-result-object v0

    .line 476
    invoke-virtual {v0, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 477
    .line 478
    .line 479
    move-result v0

    .line 480
    if-nez v0, :cond_10

    .line 481
    .line 482
    invoke-virtual/range {v20 .. v20}, Lm0/e;->a()Lm0/m;

    .line 483
    .line 484
    .line 485
    move-result-object v0

    .line 486
    invoke-virtual {v0}, Lm0/m;->c()Ljava/lang/String;

    .line 487
    .line 488
    .line 489
    move-result-object v0

    .line 490
    invoke-virtual {v0, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 491
    .line 492
    .line 493
    move-result v0

    .line 494
    if-nez v0, :cond_10

    .line 495
    .line 496
    invoke-virtual/range {v20 .. v20}, Lm0/e;->a()Lm0/m;

    .line 497
    .line 498
    .line 499
    move-result-object v0

    .line 500
    invoke-virtual {v0}, Lm0/m;->d()Ljava/lang/String;

    .line 501
    .line 502
    .line 503
    move-result-object v0

    .line 504
    invoke-virtual {v9, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 505
    .line 506
    .line 507
    move-result v0

    .line 508
    if-eqz v0, :cond_f

    .line 509
    .line 510
    goto :goto_9

    .line 511
    :cond_f
    const-string v0, "All products must have the same package name."

    .line 512
    .line 513
    const/4 v5, 0x5

    .line 514
    invoke-static {v0, v5}, Lm0/H;->a(Ljava/lang/String;I)Lm0/h;

    .line 515
    .line 516
    .line 517
    move-result-object v12

    .line 518
    goto :goto_a

    .line 519
    :cond_10
    :goto_9
    add-int/lit8 v5, v5, 0x1

    .line 520
    .line 521
    move-object/from16 v15, v21

    .line 522
    .line 523
    move/from16 v0, v22

    .line 524
    .line 525
    goto/16 :goto_8

    .line 526
    .line 527
    :cond_11
    invoke-virtual {v13}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 528
    .line 529
    .line 530
    move-result-object v0

    .line 531
    :cond_12
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 532
    .line 533
    .line 534
    move-result v5

    .line 535
    if-eqz v5, :cond_13

    .line 536
    .line 537
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 538
    .line 539
    .line 540
    move-result-object v5

    .line 541
    check-cast v5, Ljava/lang/String;

    .line 542
    .line 543
    invoke-virtual {v10, v5}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 544
    .line 545
    .line 546
    move-result v9

    .line 547
    if-eqz v9, :cond_12

    .line 548
    .line 549
    new-instance v0, Ljava/lang/StringBuilder;

    .line 550
    .line 551
    const-string v9, "OldProductId must not be one of the products to be purchased. Invalid old product id: "

    .line 552
    .line 553
    invoke-direct {v0, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 554
    .line 555
    .line 556
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 557
    .line 558
    .line 559
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 560
    .line 561
    .line 562
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 563
    .line 564
    .line 565
    move-result-object v0

    .line 566
    const/4 v5, 0x5

    .line 567
    invoke-static {v0, v5}, Lm0/H;->a(Ljava/lang/String;I)Lm0/h;

    .line 568
    .line 569
    .line 570
    move-result-object v12

    .line 571
    goto :goto_a

    .line 572
    :cond_13
    const/4 v5, 0x5

    .line 573
    invoke-virtual {v12}, Lm0/e;->a()Lm0/m;

    .line 574
    .line 575
    .line 576
    move-result-object v0

    .line 577
    invoke-virtual {v0}, Lm0/m;->a()Lm0/j;

    .line 578
    .line 579
    .line 580
    move-result-object v0

    .line 581
    if-eqz v0, :cond_14

    .line 582
    .line 583
    iget-object v0, v0, Lm0/j;->f:LG0/f;

    .line 584
    .line 585
    if-eqz v0, :cond_14

    .line 586
    .line 587
    const-string v0, "Both autoPayDetails and autoPayBalanceThreshold is required for constructing ProductDetailsParams for autopay."

    .line 588
    .line 589
    invoke-static {v0, v5}, Lm0/H;->a(Ljava/lang/String;I)Lm0/h;

    .line 590
    .line 591
    .line 592
    move-result-object v12

    .line 593
    goto :goto_a

    .line 594
    :cond_14
    sget-object v12, Lm0/H;->j:Lm0/h;

    .line 595
    .line 596
    :goto_a
    sget-object v0, Lm0/H;->j:Lm0/h;

    .line 597
    .line 598
    if-eq v12, v0, :cond_15

    .line 599
    .line 600
    const/16 v0, 0x78

    .line 601
    .line 602
    const/4 v1, 0x2

    .line 603
    invoke-virtual {v8, v0, v1, v12}, Lm0/d;->H(IILm0/h;)V

    .line 604
    .line 605
    .line 606
    invoke-virtual {v8, v12}, Lm0/d;->K(Lm0/h;)V

    .line 607
    .line 608
    .line 609
    return-object v12

    .line 610
    :cond_15
    iget-boolean v0, v8, Lm0/d;->m:Z

    .line 611
    .line 612
    if-eqz v0, :cond_39

    .line 613
    .line 614
    iget-boolean v0, v8, Lm0/d;->o:Z

    .line 615
    .line 616
    iget-boolean v5, v8, Lm0/d;->v:Z

    .line 617
    .line 618
    iget-object v7, v8, Lm0/d;->A:Lm0/i;

    .line 619
    .line 620
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 621
    .line 622
    .line 623
    iget-object v7, v8, Lm0/d;->A:Lm0/i;

    .line 624
    .line 625
    iget-boolean v7, v7, Lm0/i;->a:Z

    .line 626
    .line 627
    iget-boolean v9, v8, Lm0/d;->B:Z

    .line 628
    .line 629
    iget-object v10, v8, Lm0/d;->c:Ljava/lang/String;

    .line 630
    .line 631
    iget-object v11, v8, Lm0/d;->E:Ljava/lang/Long;

    .line 632
    .line 633
    invoke-virtual {v11}, Ljava/lang/Long;->longValue()J

    .line 634
    .line 635
    .line 636
    move-result-wide v11

    .line 637
    iget-object v13, v8, Lm0/d;->f:Landroid/content/Context;

    .line 638
    .line 639
    invoke-virtual {v13}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 640
    .line 641
    .line 642
    move-result-object v13

    .line 643
    new-instance v15, Landroid/os/Bundle;

    .line 644
    .line 645
    invoke-direct {v15}, Landroid/os/Bundle;-><init>()V

    .line 646
    .line 647
    .line 648
    invoke-static {v15, v10, v11, v12}, Lcom/google/android/gms/internal/play_billing/q0;->b(Landroid/os/Bundle;Ljava/lang/String;J)V

    .line 649
    .line 650
    .line 651
    iget-object v10, v6, LF0/m;->d:Ljava/lang/Object;

    .line 652
    .line 653
    check-cast v10, Lm0/g;

    .line 654
    .line 655
    iget v10, v10, Lm0/g;->a:I

    .line 656
    .line 657
    if-eqz v10, :cond_16

    .line 658
    .line 659
    const-string v11, "prorationMode"

    .line 660
    .line 661
    invoke-virtual {v15, v11, v10}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 662
    .line 663
    .line 664
    :cond_16
    iget-object v10, v6, LF0/m;->b:Ljava/lang/Object;

    .line 665
    .line 666
    check-cast v10, Ljava/lang/String;

    .line 667
    .line 668
    invoke-static {v10}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 669
    .line 670
    .line 671
    move-result v10

    .line 672
    if-nez v10, :cond_17

    .line 673
    .line 674
    iget-object v10, v6, LF0/m;->b:Ljava/lang/Object;

    .line 675
    .line 676
    check-cast v10, Ljava/lang/String;

    .line 677
    .line 678
    const-string v11, "accountId"

    .line 679
    .line 680
    invoke-virtual {v15, v11, v10}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 681
    .line 682
    .line 683
    :cond_17
    iget-object v10, v6, LF0/m;->c:Ljava/lang/Object;

    .line 684
    .line 685
    check-cast v10, Ljava/lang/String;

    .line 686
    .line 687
    invoke-static {v10}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 688
    .line 689
    .line 690
    move-result v10

    .line 691
    if-nez v10, :cond_18

    .line 692
    .line 693
    iget-object v10, v6, LF0/m;->c:Ljava/lang/Object;

    .line 694
    .line 695
    check-cast v10, Ljava/lang/String;

    .line 696
    .line 697
    const-string v11, "obfuscatedProfileId"

    .line 698
    .line 699
    invoke-virtual {v15, v11, v10}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 700
    .line 701
    .line 702
    :cond_18
    const/4 v10, 0x0

    .line 703
    invoke-static {v10}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 704
    .line 705
    .line 706
    move-result v11

    .line 707
    if-nez v11, :cond_19

    .line 708
    .line 709
    new-instance v11, Ljava/util/ArrayList;

    .line 710
    .line 711
    filled-new-array {v10}, [Ljava/lang/String;

    .line 712
    .line 713
    .line 714
    move-result-object v12

    .line 715
    invoke-static {v12}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 716
    .line 717
    .line 718
    move-result-object v10

    .line 719
    invoke-direct {v11, v10}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 720
    .line 721
    .line 722
    const-string v10, "skusToReplace"

    .line 723
    .line 724
    invoke-virtual {v15, v10, v11}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 725
    .line 726
    .line 727
    :cond_19
    iget-object v10, v6, LF0/m;->d:Ljava/lang/Object;

    .line 728
    .line 729
    check-cast v10, Lm0/g;

    .line 730
    .line 731
    iget-object v10, v10, Lm0/g;->b:Ljava/lang/String;

    .line 732
    .line 733
    invoke-static {v10}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 734
    .line 735
    .line 736
    move-result v10

    .line 737
    if-nez v10, :cond_1a

    .line 738
    .line 739
    iget-object v10, v6, LF0/m;->d:Ljava/lang/Object;

    .line 740
    .line 741
    check-cast v10, Lm0/g;

    .line 742
    .line 743
    iget-object v10, v10, Lm0/g;->b:Ljava/lang/String;

    .line 744
    .line 745
    const-string v11, "oldSkuPurchaseToken"

    .line 746
    .line 747
    invoke-virtual {v15, v11, v10}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 748
    .line 749
    .line 750
    :cond_1a
    const/4 v10, 0x0

    .line 751
    invoke-static {v10}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 752
    .line 753
    .line 754
    move-result v11

    .line 755
    if-nez v11, :cond_1b

    .line 756
    .line 757
    const-string v11, "oldSkuPurchaseId"

    .line 758
    .line 759
    invoke-virtual {v15, v11, v10}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 760
    .line 761
    .line 762
    :cond_1b
    iget-object v11, v6, LF0/m;->d:Ljava/lang/Object;

    .line 763
    .line 764
    check-cast v11, Lm0/g;

    .line 765
    .line 766
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 767
    .line 768
    .line 769
    invoke-static {v10}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 770
    .line 771
    .line 772
    move-result v11

    .line 773
    if-nez v11, :cond_1c

    .line 774
    .line 775
    iget-object v11, v6, LF0/m;->d:Ljava/lang/Object;

    .line 776
    .line 777
    check-cast v11, Lm0/g;

    .line 778
    .line 779
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 780
    .line 781
    .line 782
    const-string v11, "originalExternalTransactionId"

    .line 783
    .line 784
    invoke-virtual {v15, v11, v10}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 785
    .line 786
    .line 787
    :cond_1c
    invoke-static {v10}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 788
    .line 789
    .line 790
    move-result v11

    .line 791
    if-nez v11, :cond_1d

    .line 792
    .line 793
    const-string v11, "paymentsPurchaseParams"

    .line 794
    .line 795
    invoke-virtual {v15, v11, v10}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 796
    .line 797
    .line 798
    :cond_1d
    if-eqz v0, :cond_1e

    .line 799
    .line 800
    const-string v0, "enablePendingPurchases"

    .line 801
    .line 802
    const/4 v10, 0x1

    .line 803
    invoke-virtual {v15, v0, v10}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 804
    .line 805
    .line 806
    goto :goto_b

    .line 807
    :cond_1e
    const/4 v10, 0x1

    .line 808
    :goto_b
    if-eqz v5, :cond_1f

    .line 809
    .line 810
    if-eqz v7, :cond_1f

    .line 811
    .line 812
    const-string v0, "enablePendingPurchaseForSubscriptions"

    .line 813
    .line 814
    invoke-virtual {v15, v0, v10}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 815
    .line 816
    .line 817
    :cond_1f
    if-eqz v9, :cond_20

    .line 818
    .line 819
    const-string v0, "enableAlternativeBilling"

    .line 820
    .line 821
    invoke-virtual {v15, v0, v10}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 822
    .line 823
    .line 824
    :cond_20
    iget-object v0, v6, LF0/m;->e:Ljava/lang/Object;

    .line 825
    .line 826
    check-cast v0, Lcom/google/android/gms/internal/play_billing/D;

    .line 827
    .line 828
    invoke-interface {v0}, Ljava/util/Collection;->stream()Ljava/util/stream/Stream;

    .line 829
    .line 830
    .line 831
    move-result-object v0

    .line 832
    new-instance v5, Lcom/google/android/gms/internal/play_billing/a;

    .line 833
    .line 834
    const/4 v7, 0x0

    .line 835
    invoke-direct {v5, v7}, Lcom/google/android/gms/internal/play_billing/a;-><init>(I)V

    .line 836
    .line 837
    .line 838
    invoke-interface {v0, v5}, Ljava/util/stream/Stream;->anyMatch(Ljava/util/function/Predicate;)Z

    .line 839
    .line 840
    .line 841
    move-result v0

    .line 842
    if-eqz v0, :cond_21

    .line 843
    .line 844
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/Q0;->n()Lcom/google/android/gms/internal/play_billing/P0;

    .line 845
    .line 846
    .line 847
    move-result-object v0

    .line 848
    iget-object v5, v6, LF0/m;->e:Ljava/lang/Object;

    .line 849
    .line 850
    check-cast v5, Lcom/google/android/gms/internal/play_billing/D;

    .line 851
    .line 852
    invoke-interface {v5}, Ljava/util/Collection;->stream()Ljava/util/stream/Stream;

    .line 853
    .line 854
    .line 855
    move-result-object v5

    .line 856
    new-instance v7, Lcom/google/android/gms/internal/play_billing/a;

    .line 857
    .line 858
    const/4 v9, 0x1

    .line 859
    invoke-direct {v7, v9}, Lcom/google/android/gms/internal/play_billing/a;-><init>(I)V

    .line 860
    .line 861
    .line 862
    invoke-interface {v5, v7}, Ljava/util/stream/Stream;->filter(Ljava/util/function/Predicate;)Ljava/util/stream/Stream;

    .line 863
    .line 864
    .line 865
    move-result-object v5

    .line 866
    new-instance v7, Lcom/google/android/gms/internal/play_billing/t;

    .line 867
    .line 868
    invoke-direct {v7, v13}, Lcom/google/android/gms/internal/play_billing/t;-><init>(Ljava/lang/String;)V

    .line 869
    .line 870
    .line 871
    invoke-interface {v5, v7}, Ljava/util/stream/Stream;->map(Ljava/util/function/Function;)Ljava/util/stream/Stream;

    .line 872
    .line 873
    .line 874
    move-result-object v5

    .line 875
    sget-object v7, Lcom/google/android/gms/internal/play_billing/q;->a:Ljava/util/stream/Collector;

    .line 876
    .line 877
    invoke-interface {v5, v7}, Ljava/util/stream/Stream;->collect(Ljava/util/stream/Collector;)Ljava/lang/Object;

    .line 878
    .line 879
    .line 880
    move-result-object v5

    .line 881
    check-cast v5, Ljava/lang/Iterable;

    .line 882
    .line 883
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/h1;->d()V

    .line 884
    .line 885
    .line 886
    iget-object v7, v0, Lcom/google/android/gms/internal/play_billing/h1;->g:Lcom/google/android/gms/internal/play_billing/i1;

    .line 887
    .line 888
    check-cast v7, Lcom/google/android/gms/internal/play_billing/Q0;

    .line 889
    .line 890
    invoke-static {v7, v5}, Lcom/google/android/gms/internal/play_billing/Q0;->o(Lcom/google/android/gms/internal/play_billing/Q0;Ljava/lang/Iterable;)V

    .line 891
    .line 892
    .line 893
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/h1;->b()Lcom/google/android/gms/internal/play_billing/i1;

    .line 894
    .line 895
    .line 896
    move-result-object v0

    .line 897
    check-cast v0, Lcom/google/android/gms/internal/play_billing/Q0;

    .line 898
    .line 899
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/U0;->b()[B

    .line 900
    .line 901
    .line 902
    move-result-object v0

    .line 903
    const-string v5, "subscriptionProductReplacementParamsList"

    .line 904
    .line 905
    invoke-virtual {v15, v5, v0}, Landroid/os/Bundle;->putByteArray(Ljava/lang/String;[B)V

    .line 906
    .line 907
    .line 908
    :cond_21
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 909
    .line 910
    .line 911
    move-result v0

    .line 912
    const-string v5, "SKU_OFFER_ID_TOKEN_LIST"

    .line 913
    .line 914
    const-string v7, "additionalSkuTypes"

    .line 915
    .line 916
    const-string v9, "additionalSkus"

    .line 917
    .line 918
    const-string v10, "skuDetailsTokens"

    .line 919
    .line 920
    if-nez v0, :cond_26

    .line 921
    .line 922
    new-instance v0, Ljava/util/ArrayList;

    .line 923
    .line 924
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 925
    .line 926
    .line 927
    new-instance v12, Ljava/util/ArrayList;

    .line 928
    .line 929
    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    .line 930
    .line 931
    .line 932
    new-instance v12, Ljava/util/ArrayList;

    .line 933
    .line 934
    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    .line 935
    .line 936
    .line 937
    new-instance v12, Ljava/util/ArrayList;

    .line 938
    .line 939
    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    .line 940
    .line 941
    .line 942
    new-instance v12, Ljava/util/ArrayList;

    .line 943
    .line 944
    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    .line 945
    .line 946
    .line 947
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 948
    .line 949
    .line 950
    move-result-object v12

    .line 951
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    .line 952
    .line 953
    .line 954
    move-result v13

    .line 955
    if-nez v13, :cond_25

    .line 956
    .line 957
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 958
    .line 959
    .line 960
    move-result v12

    .line 961
    if-nez v12, :cond_22

    .line 962
    .line 963
    invoke-virtual {v15, v10, v0}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 964
    .line 965
    .line 966
    :cond_22
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 967
    .line 968
    .line 969
    move-result v0

    .line 970
    const/4 v10, 0x1

    .line 971
    if-le v0, v10, :cond_23

    .line 972
    .line 973
    new-instance v0, Ljava/util/ArrayList;

    .line 974
    .line 975
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 976
    .line 977
    .line 978
    move-result v12

    .line 979
    add-int/lit8 v12, v12, -0x1

    .line 980
    .line 981
    invoke-direct {v0, v12}, Ljava/util/ArrayList;-><init>(I)V

    .line 982
    .line 983
    .line 984
    new-instance v12, Ljava/util/ArrayList;

    .line 985
    .line 986
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 987
    .line 988
    .line 989
    move-result v13

    .line 990
    add-int/lit8 v13, v13, -0x1

    .line 991
    .line 992
    invoke-direct {v12, v13}, Ljava/util/ArrayList;-><init>(I)V

    .line 993
    .line 994
    .line 995
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 996
    .line 997
    .line 998
    move-result v13

    .line 999
    if-lt v10, v13, :cond_24

    .line 1000
    .line 1001
    invoke-virtual {v15, v9, v0}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 1002
    .line 1003
    .line 1004
    invoke-virtual {v15, v7, v12}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 1005
    .line 1006
    .line 1007
    :cond_23
    move-object/from16 v20, v1

    .line 1008
    .line 1009
    move-object/from16 v22, v4

    .line 1010
    .line 1011
    move-object/from16 v21, v14

    .line 1012
    .line 1013
    goto/16 :goto_f

    .line 1014
    .line 1015
    :cond_24
    invoke-virtual {v2, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1016
    .line 1017
    .line 1018
    move-result-object v0

    .line 1019
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1020
    .line 1021
    .line 1022
    new-instance v0, Ljava/lang/ClassCastException;

    .line 1023
    .line 1024
    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    .line 1025
    .line 1026
    .line 1027
    throw v0

    .line 1028
    :cond_25
    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1029
    .line 1030
    .line 1031
    move-result-object v0

    .line 1032
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1033
    .line 1034
    .line 1035
    new-instance v0, Ljava/lang/ClassCastException;

    .line 1036
    .line 1037
    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    .line 1038
    .line 1039
    .line 1040
    throw v0

    .line 1041
    :cond_26
    new-instance v0, Ljava/util/ArrayList;

    .line 1042
    .line 1043
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 1044
    .line 1045
    .line 1046
    move-result v2

    .line 1047
    add-int/lit8 v2, v2, -0x1

    .line 1048
    .line 1049
    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 1050
    .line 1051
    .line 1052
    new-instance v2, Ljava/util/ArrayList;

    .line 1053
    .line 1054
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 1055
    .line 1056
    .line 1057
    move-result v12

    .line 1058
    add-int/lit8 v12, v12, -0x1

    .line 1059
    .line 1060
    invoke-direct {v2, v12}, Ljava/util/ArrayList;-><init>(I)V

    .line 1061
    .line 1062
    .line 1063
    new-instance v12, Ljava/util/ArrayList;

    .line 1064
    .line 1065
    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    .line 1066
    .line 1067
    .line 1068
    new-instance v13, Ljava/util/ArrayList;

    .line 1069
    .line 1070
    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    .line 1071
    .line 1072
    .line 1073
    new-instance v11, Ljava/util/ArrayList;

    .line 1074
    .line 1075
    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    .line 1076
    .line 1077
    .line 1078
    new-instance v6, Ljava/util/ArrayList;

    .line 1079
    .line 1080
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 1081
    .line 1082
    .line 1083
    move-object/from16 v20, v1

    .line 1084
    .line 1085
    move-object/from16 v21, v14

    .line 1086
    .line 1087
    const/4 v1, 0x0

    .line 1088
    :goto_c
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 1089
    .line 1090
    .line 1091
    move-result v14

    .line 1092
    if-ge v1, v14, :cond_2c

    .line 1093
    .line 1094
    invoke-interface {v3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1095
    .line 1096
    .line 1097
    move-result-object v14

    .line 1098
    check-cast v14, Lm0/e;

    .line 1099
    .line 1100
    move-object/from16 v22, v4

    .line 1101
    .line 1102
    iget-object v4, v14, Lm0/e;->a:Lm0/m;

    .line 1103
    .line 1104
    iget-object v8, v4, Lm0/m;->h:Ljava/lang/String;

    .line 1105
    .line 1106
    invoke-virtual {v8}, Ljava/lang/String;->isEmpty()Z

    .line 1107
    .line 1108
    .line 1109
    move-result v8

    .line 1110
    if-nez v8, :cond_27

    .line 1111
    .line 1112
    iget-object v8, v4, Lm0/m;->h:Ljava/lang/String;

    .line 1113
    .line 1114
    invoke-virtual {v12, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1115
    .line 1116
    .line 1117
    :cond_27
    iget-object v8, v14, Lm0/e;->b:Ljava/lang/String;

    .line 1118
    .line 1119
    invoke-virtual {v13, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1120
    .line 1121
    .line 1122
    iget-object v8, v4, Lm0/m;->i:Ljava/lang/String;

    .line 1123
    .line 1124
    iget-object v14, v4, Lm0/m;->k:Ljava/util/ArrayList;

    .line 1125
    .line 1126
    if-eqz v14, :cond_29

    .line 1127
    .line 1128
    invoke-virtual {v14}, Ljava/util/ArrayList;->isEmpty()Z

    .line 1129
    .line 1130
    .line 1131
    move-result v14

    .line 1132
    if-nez v14, :cond_29

    .line 1133
    .line 1134
    iget-object v4, v4, Lm0/m;->k:Ljava/util/ArrayList;

    .line 1135
    .line 1136
    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 1137
    .line 1138
    .line 1139
    move-result-object v4

    .line 1140
    :goto_d
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 1141
    .line 1142
    .line 1143
    move-result v14

    .line 1144
    if-eqz v14, :cond_29

    .line 1145
    .line 1146
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1147
    .line 1148
    .line 1149
    move-result-object v14

    .line 1150
    check-cast v14, Lm0/j;

    .line 1151
    .line 1152
    move-object/from16 v23, v4

    .line 1153
    .line 1154
    iget-object v4, v14, Lm0/j;->e:Ljava/lang/String;

    .line 1155
    .line 1156
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1157
    .line 1158
    .line 1159
    move-result v4

    .line 1160
    if-nez v4, :cond_28

    .line 1161
    .line 1162
    iget-object v8, v14, Lm0/j;->e:Ljava/lang/String;

    .line 1163
    .line 1164
    goto :goto_e

    .line 1165
    :cond_28
    move-object/from16 v4, v23

    .line 1166
    .line 1167
    goto :goto_d

    .line 1168
    :cond_29
    :goto_e
    invoke-static {v8}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1169
    .line 1170
    .line 1171
    move-result v4

    .line 1172
    if-nez v4, :cond_2a

    .line 1173
    .line 1174
    invoke-virtual {v11, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1175
    .line 1176
    .line 1177
    :cond_2a
    if-lez v1, :cond_2b

    .line 1178
    .line 1179
    invoke-interface {v3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1180
    .line 1181
    .line 1182
    move-result-object v4

    .line 1183
    check-cast v4, Lm0/e;

    .line 1184
    .line 1185
    iget-object v4, v4, Lm0/e;->a:Lm0/m;

    .line 1186
    .line 1187
    iget-object v4, v4, Lm0/m;->c:Ljava/lang/String;

    .line 1188
    .line 1189
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1190
    .line 1191
    .line 1192
    invoke-interface {v3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1193
    .line 1194
    .line 1195
    move-result-object v4

    .line 1196
    check-cast v4, Lm0/e;

    .line 1197
    .line 1198
    iget-object v4, v4, Lm0/e;->a:Lm0/m;

    .line 1199
    .line 1200
    iget-object v4, v4, Lm0/m;->d:Ljava/lang/String;

    .line 1201
    .line 1202
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1203
    .line 1204
    .line 1205
    :cond_2b
    add-int/lit8 v1, v1, 0x1

    .line 1206
    .line 1207
    move-object/from16 v8, p0

    .line 1208
    .line 1209
    move-object/from16 v4, v22

    .line 1210
    .line 1211
    goto :goto_c

    .line 1212
    :cond_2c
    move-object/from16 v22, v4

    .line 1213
    .line 1214
    invoke-virtual {v15, v5, v13}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 1215
    .line 1216
    .line 1217
    const-string v1, "AUTO_PAY_BALANCE_THRESHOLD_LIST"

    .line 1218
    .line 1219
    invoke-virtual {v15, v1, v6}, Landroid/os/Bundle;->putIntegerArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 1220
    .line 1221
    .line 1222
    invoke-virtual {v12}, Ljava/util/ArrayList;->isEmpty()Z

    .line 1223
    .line 1224
    .line 1225
    move-result v1

    .line 1226
    if-nez v1, :cond_2d

    .line 1227
    .line 1228
    invoke-virtual {v15, v10, v12}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 1229
    .line 1230
    .line 1231
    :cond_2d
    invoke-virtual {v11}, Ljava/util/ArrayList;->isEmpty()Z

    .line 1232
    .line 1233
    .line 1234
    move-result v1

    .line 1235
    if-nez v1, :cond_2e

    .line 1236
    .line 1237
    const-string v1, "SKU_SERIALIZED_DOCID_LIST"

    .line 1238
    .line 1239
    invoke-virtual {v15, v1, v11}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 1240
    .line 1241
    .line 1242
    :cond_2e
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 1243
    .line 1244
    .line 1245
    move-result v1

    .line 1246
    if-nez v1, :cond_2f

    .line 1247
    .line 1248
    invoke-virtual {v15, v9, v0}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 1249
    .line 1250
    .line 1251
    invoke-virtual {v15, v7, v2}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 1252
    .line 1253
    .line 1254
    :cond_2f
    :goto_f
    invoke-virtual {v15, v5}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 1255
    .line 1256
    .line 1257
    move-result v0

    .line 1258
    move-object/from16 v8, p0

    .line 1259
    .line 1260
    if-eqz v0, :cond_30

    .line 1261
    .line 1262
    iget-boolean v0, v8, Lm0/d;->q:Z

    .line 1263
    .line 1264
    if-eqz v0, :cond_31

    .line 1265
    .line 1266
    :cond_30
    move-object/from16 v4, v22

    .line 1267
    .line 1268
    goto :goto_10

    .line 1269
    :cond_31
    sget-object v0, Lm0/H;->s:Lm0/h;

    .line 1270
    .line 1271
    const/16 v1, 0x15

    .line 1272
    .line 1273
    const/4 v2, 0x2

    .line 1274
    invoke-virtual {v8, v1, v2, v0}, Lm0/d;->H(IILm0/h;)V

    .line 1275
    .line 1276
    .line 1277
    invoke-virtual {v8, v0}, Lm0/d;->K(Lm0/h;)V

    .line 1278
    .line 1279
    .line 1280
    return-object v0

    .line 1281
    :goto_10
    iget-object v0, v4, Lm0/e;->a:Lm0/m;

    .line 1282
    .line 1283
    invoke-virtual {v0}, Lm0/m;->d()Ljava/lang/String;

    .line 1284
    .line 1285
    .line 1286
    move-result-object v0

    .line 1287
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1288
    .line 1289
    .line 1290
    move-result v0

    .line 1291
    if-nez v0, :cond_32

    .line 1292
    .line 1293
    iget-object v0, v4, Lm0/e;->a:Lm0/m;

    .line 1294
    .line 1295
    invoke-virtual {v0}, Lm0/m;->d()Ljava/lang/String;

    .line 1296
    .line 1297
    .line 1298
    move-result-object v0

    .line 1299
    const-string v1, "skuPackageName"

    .line 1300
    .line 1301
    invoke-virtual {v15, v1, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 1302
    .line 1303
    .line 1304
    const/4 v9, 0x0

    .line 1305
    const/4 v10, 0x1

    .line 1306
    goto :goto_11

    .line 1307
    :cond_32
    const/4 v9, 0x0

    .line 1308
    const/4 v10, 0x0

    .line 1309
    :goto_11
    invoke-static {v9}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1310
    .line 1311
    .line 1312
    move-result v0

    .line 1313
    if-nez v0, :cond_33

    .line 1314
    .line 1315
    const-string v0, "accountName"

    .line 1316
    .line 1317
    invoke-virtual {v15, v0, v9}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 1318
    .line 1319
    .line 1320
    :cond_33
    invoke-virtual/range {p1 .. p1}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 1321
    .line 1322
    .line 1323
    move-result-object v0

    .line 1324
    if-nez v0, :cond_34

    .line 1325
    .line 1326
    const-string v0, "Activity\'s intent is null."

    .line 1327
    .line 1328
    move-object/from16 v11, v21

    .line 1329
    .line 1330
    invoke-static {v11, v0}, Lcom/google/android/gms/internal/play_billing/q0;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 1331
    .line 1332
    .line 1333
    goto :goto_12

    .line 1334
    :cond_34
    move-object/from16 v11, v21

    .line 1335
    .line 1336
    const-string v1, "PROXY_PACKAGE"

    .line 1337
    .line 1338
    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 1339
    .line 1340
    .line 1341
    move-result-object v2

    .line 1342
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1343
    .line 1344
    .line 1345
    move-result v2

    .line 1346
    if-nez v2, :cond_35

    .line 1347
    .line 1348
    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 1349
    .line 1350
    .line 1351
    move-result-object v0

    .line 1352
    const-string v1, "proxyPackage"

    .line 1353
    .line 1354
    invoke-virtual {v15, v1, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 1355
    .line 1356
    .line 1357
    :try_start_0
    iget-object v1, v8, Lm0/d;->f:Landroid/content/Context;

    .line 1358
    .line 1359
    invoke-virtual {v1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 1360
    .line 1361
    .line 1362
    move-result-object v1

    .line 1363
    const/4 v2, 0x0

    .line 1364
    invoke-virtual {v1, v0, v2}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 1365
    .line 1366
    .line 1367
    move-result-object v0

    .line 1368
    iget-object v0, v0, Landroid/content/pm/PackageInfo;->versionName:Ljava/lang/String;
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 1369
    .line 1370
    move-object/from16 v1, v20

    .line 1371
    .line 1372
    :try_start_1
    invoke-virtual {v15, v1, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_1
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_1 .. :try_end_1} :catch_1

    .line 1373
    .line 1374
    .line 1375
    goto :goto_12

    .line 1376
    :catch_0
    move-object/from16 v1, v20

    .line 1377
    .line 1378
    :catch_1
    const-string v0, "package not found"

    .line 1379
    .line 1380
    invoke-virtual {v15, v1, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 1381
    .line 1382
    .line 1383
    :cond_35
    :goto_12
    iget-boolean v0, v8, Lm0/d;->t:Z

    .line 1384
    .line 1385
    if-eqz v0, :cond_36

    .line 1386
    .line 1387
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    .line 1388
    .line 1389
    .line 1390
    move-result v0

    .line 1391
    if-nez v0, :cond_36

    .line 1392
    .line 1393
    const/16 v0, 0x11

    .line 1394
    .line 1395
    :goto_13
    move v3, v0

    .line 1396
    goto :goto_14

    .line 1397
    :cond_36
    iget-boolean v0, v8, Lm0/d;->r:Z

    .line 1398
    .line 1399
    if-eqz v0, :cond_37

    .line 1400
    .line 1401
    if-eqz v10, :cond_37

    .line 1402
    .line 1403
    const/16 v0, 0xf

    .line 1404
    .line 1405
    goto :goto_13

    .line 1406
    :cond_37
    iget-boolean v0, v8, Lm0/d;->o:Z

    .line 1407
    .line 1408
    if-eqz v0, :cond_38

    .line 1409
    .line 1410
    const/16 v3, 0x9

    .line 1411
    .line 1412
    goto :goto_14

    .line 1413
    :cond_38
    const/4 v0, 0x6

    .line 1414
    goto :goto_13

    .line 1415
    :goto_14
    new-instance v20, Lm0/q;

    .line 1416
    .line 1417
    move-object/from16 v1, v20

    .line 1418
    .line 1419
    move-object/from16 v2, p0

    .line 1420
    .line 1421
    move-object/from16 v4, v17

    .line 1422
    .line 1423
    move-object/from16 v5, v18

    .line 1424
    .line 1425
    move-object/from16 v6, p2

    .line 1426
    .line 1427
    move-object v7, v15

    .line 1428
    invoke-direct/range {v1 .. v7}, Lm0/q;-><init>(Lm0/d;ILjava/lang/String;Ljava/lang/String;LF0/m;Landroid/os/Bundle;)V

    .line 1429
    .line 1430
    .line 1431
    iget-object v0, v8, Lm0/d;->d:Landroid/os/Handler;

    .line 1432
    .line 1433
    invoke-virtual/range {p0 .. p0}, Lm0/d;->q()Ljava/util/concurrent/ExecutorService;

    .line 1434
    .line 1435
    .line 1436
    move-result-object v25

    .line 1437
    const-wide/16 v21, 0x1388

    .line 1438
    .line 1439
    const/16 v23, 0x0

    .line 1440
    .line 1441
    move-object/from16 v24, v0

    .line 1442
    .line 1443
    invoke-static/range {v20 .. v25}, Lm0/d;->m(Ljava/util/concurrent/Callable;JLjava/lang/Runnable;Landroid/os/Handler;Ljava/util/concurrent/ExecutorService;)Ljava/util/concurrent/Future;

    .line 1444
    .line 1445
    .line 1446
    move-result-object v0

    .line 1447
    goto :goto_15

    .line 1448
    :cond_39
    move-object v11, v14

    .line 1449
    const/4 v9, 0x0

    .line 1450
    new-instance v1, Lm0/p;

    .line 1451
    .line 1452
    const/4 v0, 0x4

    .line 1453
    move-object/from16 v2, v17

    .line 1454
    .line 1455
    move-object/from16 v3, v18

    .line 1456
    .line 1457
    invoke-direct {v1, v8, v2, v3, v0}, Lm0/p;-><init>(Lm0/d;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 1458
    .line 1459
    .line 1460
    iget-object v5, v8, Lm0/d;->d:Landroid/os/Handler;

    .line 1461
    .line 1462
    invoke-virtual/range {p0 .. p0}, Lm0/d;->q()Ljava/util/concurrent/ExecutorService;

    .line 1463
    .line 1464
    .line 1465
    move-result-object v6

    .line 1466
    const-wide/16 v2, 0x1388

    .line 1467
    .line 1468
    const/4 v4, 0x0

    .line 1469
    invoke-static/range {v1 .. v6}, Lm0/d;->m(Ljava/util/concurrent/Callable;JLjava/lang/Runnable;Landroid/os/Handler;Ljava/util/concurrent/ExecutorService;)Ljava/util/concurrent/Future;

    .line 1470
    .line 1471
    .line 1472
    move-result-object v0

    .line 1473
    :goto_15
    if-nez v0, :cond_3a

    .line 1474
    .line 1475
    :try_start_2
    sget-object v0, Lm0/H;->d:Lm0/h;

    .line 1476
    .line 1477
    const/16 v1, 0x19

    .line 1478
    .line 1479
    const/4 v2, 0x2

    .line 1480
    invoke-virtual {v8, v1, v2, v0}, Lm0/d;->H(IILm0/h;)V

    .line 1481
    .line 1482
    .line 1483
    invoke-virtual {v8, v0}, Lm0/d;->K(Lm0/h;)V

    .line 1484
    .line 1485
    .line 1486
    return-object v0

    .line 1487
    :catch_2
    move-exception v0

    .line 1488
    goto/16 :goto_1b

    .line 1489
    .line 1490
    :catch_3
    move-exception v0

    .line 1491
    goto/16 :goto_1c

    .line 1492
    .line 1493
    :catch_4
    move-exception v0

    .line 1494
    goto/16 :goto_1c

    .line 1495
    .line 1496
    :cond_3a
    sget-object v1, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 1497
    .line 1498
    const-wide/16 v2, 0x1388

    .line 1499
    .line 1500
    invoke-interface {v0, v2, v3, v1}, Ljava/util/concurrent/Future;->get(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;

    .line 1501
    .line 1502
    .line 1503
    move-result-object v0

    .line 1504
    move-object v1, v0

    .line 1505
    check-cast v1, Landroid/os/Bundle;

    .line 1506
    .line 1507
    invoke-static {v11, v1}, Lcom/google/android/gms/internal/play_billing/q0;->a(Ljava/lang/String;Landroid/os/Bundle;)I

    .line 1508
    .line 1509
    .line 1510
    move-result v0

    .line 1511
    invoke-static {v11, v1}, Lcom/google/android/gms/internal/play_billing/q0;->e(Ljava/lang/String;Landroid/os/Bundle;)Ljava/lang/String;

    .line 1512
    .line 1513
    .line 1514
    move-result-object v2

    .line 1515
    if-eqz v0, :cond_40

    .line 1516
    .line 1517
    new-instance v3, Ljava/lang/StringBuilder;

    .line 1518
    .line 1519
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 1520
    .line 1521
    .line 1522
    const-string v4, "Unable to buy item, Error response code: "

    .line 1523
    .line 1524
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1525
    .line 1526
    .line 1527
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1528
    .line 1529
    .line 1530
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1531
    .line 1532
    .line 1533
    move-result-object v3

    .line 1534
    invoke-static {v11, v3}, Lcom/google/android/gms/internal/play_billing/q0;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 1535
    .line 1536
    .line 1537
    invoke-static {v2, v0}, Lm0/H;->a(Ljava/lang/String;I)Lm0/h;

    .line 1538
    .line 1539
    .line 1540
    move-result-object v2
    :try_end_2
    .catch Ljava/util/concurrent/TimeoutException; {:try_start_2 .. :try_end_2} :catch_4
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_3
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    .line 1541
    if-nez v1, :cond_3b

    .line 1542
    .line 1543
    :goto_16
    const/4 v3, 0x1

    .line 1544
    const/4 v10, 0x1

    .line 1545
    goto :goto_18

    .line 1546
    :cond_3b
    :try_start_3
    const-string v0, "LOG_REASON"

    .line 1547
    .line 1548
    invoke-virtual {v1, v0}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 1549
    .line 1550
    .line 1551
    move-result-object v0

    .line 1552
    if-nez v0, :cond_3c

    .line 1553
    .line 1554
    goto :goto_16

    .line 1555
    :cond_3c
    instance-of v3, v0, Ljava/lang/Integer;

    .line 1556
    .line 1557
    if-eqz v3, :cond_3d

    .line 1558
    .line 1559
    check-cast v0, Ljava/lang/Integer;

    .line 1560
    .line 1561
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 1562
    .line 1563
    .line 1564
    move-result v0

    .line 1565
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/f1;->n(I)I

    .line 1566
    .line 1567
    .line 1568
    move-result v10

    .line 1569
    const/4 v3, 0x1

    .line 1570
    goto :goto_18

    .line 1571
    :catchall_0
    move-exception v0

    .line 1572
    goto :goto_17

    .line 1573
    :cond_3d
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1574
    .line 1575
    .line 1576
    move-result-object v0

    .line 1577
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 1578
    .line 1579
    .line 1580
    move-result-object v0

    .line 1581
    new-instance v3, Ljava/lang/StringBuilder;

    .line 1582
    .line 1583
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 1584
    .line 1585
    .line 1586
    const-string v4, "Unexpected type for bundle log reason: "

    .line 1587
    .line 1588
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1589
    .line 1590
    .line 1591
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1592
    .line 1593
    .line 1594
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1595
    .line 1596
    .line 1597
    move-result-object v0

    .line 1598
    invoke-static {v11, v0}, Lcom/google/android/gms/internal/play_billing/q0;->g(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 1599
    .line 1600
    .line 1601
    goto :goto_16

    .line 1602
    :goto_17
    :try_start_4
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 1603
    .line 1604
    .line 1605
    move-result-object v0

    .line 1606
    const-string v3, "Failed to get log reason from bundle: "

    .line 1607
    .line 1608
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 1609
    .line 1610
    .line 1611
    move-result-object v0

    .line 1612
    invoke-virtual {v3, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 1613
    .line 1614
    .line 1615
    move-result-object v0

    .line 1616
    invoke-static {v11, v0}, Lcom/google/android/gms/internal/play_billing/q0;->g(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_4
    .catch Ljava/util/concurrent/TimeoutException; {:try_start_4 .. :try_end_4} :catch_4
    .catch Ljava/util/concurrent/CancellationException; {:try_start_4 .. :try_end_4} :catch_3
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_2

    .line 1617
    .line 1618
    .line 1619
    goto :goto_16

    .line 1620
    :goto_18
    if-ne v10, v3, :cond_3e

    .line 1621
    .line 1622
    const/16 v10, 0x17

    .line 1623
    .line 1624
    :cond_3e
    if-nez v1, :cond_3f

    .line 1625
    .line 1626
    :goto_19
    const/4 v1, 0x2

    .line 1627
    goto :goto_1a

    .line 1628
    :cond_3f
    :try_start_5
    const-string v0, "ADDITIONAL_LOG_DETAILS"

    .line 1629
    .line 1630
    invoke-virtual {v1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1631
    .line 1632
    .line 1633
    move-result-object v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 1634
    move-object v9, v0

    .line 1635
    goto :goto_19

    .line 1636
    :catchall_1
    move-exception v0

    .line 1637
    :try_start_6
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 1638
    .line 1639
    .line 1640
    move-result-object v0

    .line 1641
    const-string v1, "Failed to get additional log details from bundle: "

    .line 1642
    .line 1643
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 1644
    .line 1645
    .line 1646
    move-result-object v0

    .line 1647
    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 1648
    .line 1649
    .line 1650
    move-result-object v0

    .line 1651
    invoke-static {v11, v0}, Lcom/google/android/gms/internal/play_billing/q0;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 1652
    .line 1653
    .line 1654
    goto :goto_19

    .line 1655
    :goto_1a
    invoke-virtual {v8, v10, v1, v2, v9}, Lm0/d;->I(IILm0/h;Ljava/lang/String;)V

    .line 1656
    .line 1657
    .line 1658
    invoke-virtual {v8, v2}, Lm0/d;->K(Lm0/h;)V

    .line 1659
    .line 1660
    .line 1661
    return-object v2

    .line 1662
    :cond_40
    new-instance v0, Landroid/content/Intent;

    .line 1663
    .line 1664
    const-class v2, Lcom/android/billingclient/api/ProxyBillingActivity;

    .line 1665
    .line 1666
    move-object/from16 v3, p1

    .line 1667
    .line 1668
    invoke-direct {v0, v3, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 1669
    .line 1670
    .line 1671
    move-object/from16 v2, v19

    .line 1672
    .line 1673
    invoke-virtual {v1, v2}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 1674
    .line 1675
    .line 1676
    move-result-object v1

    .line 1677
    check-cast v1, Landroid/app/PendingIntent;

    .line 1678
    .line 1679
    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    .line 1680
    .line 1681
    .line 1682
    invoke-virtual {v3, v0}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V
    :try_end_6
    .catch Ljava/util/concurrent/TimeoutException; {:try_start_6 .. :try_end_6} :catch_4
    .catch Ljava/util/concurrent/CancellationException; {:try_start_6 .. :try_end_6} :catch_3
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_2

    .line 1683
    .line 1684
    .line 1685
    sget-object v0, Lm0/H;->j:Lm0/h;

    .line 1686
    .line 1687
    return-object v0

    .line 1688
    :goto_1b
    const-string v1, "Exception while launching billing flow. Try to reconnect"

    .line 1689
    .line 1690
    invoke-static {v11, v1, v0}, Lcom/google/android/gms/internal/play_billing/q0;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 1691
    .line 1692
    .line 1693
    sget-object v1, Lm0/H;->k:Lm0/h;

    .line 1694
    .line 1695
    invoke-static {v0}, Lm0/F;->a(Ljava/lang/Exception;)Ljava/lang/String;

    .line 1696
    .line 1697
    .line 1698
    move-result-object v0

    .line 1699
    const/4 v2, 0x5

    .line 1700
    const/4 v3, 0x2

    .line 1701
    invoke-virtual {v8, v2, v3, v1, v0}, Lm0/d;->I(IILm0/h;Ljava/lang/String;)V

    .line 1702
    .line 1703
    .line 1704
    invoke-virtual {v8, v1}, Lm0/d;->K(Lm0/h;)V

    .line 1705
    .line 1706
    .line 1707
    return-object v1

    .line 1708
    :goto_1c
    const-string v1, "Time out while launching billing flow. Try to reconnect"

    .line 1709
    .line 1710
    invoke-static {v11, v1, v0}, Lcom/google/android/gms/internal/play_billing/q0;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 1711
    .line 1712
    .line 1713
    sget-object v1, Lm0/H;->l:Lm0/h;

    .line 1714
    .line 1715
    invoke-static {v0}, Lm0/F;->a(Ljava/lang/Exception;)Ljava/lang/String;

    .line 1716
    .line 1717
    .line 1718
    move-result-object v0

    .line 1719
    const/4 v2, 0x4

    .line 1720
    const/4 v3, 0x2

    .line 1721
    invoke-virtual {v8, v2, v3, v1, v0}, Lm0/d;->I(IILm0/h;Ljava/lang/String;)V

    .line 1722
    .line 1723
    .line 1724
    invoke-virtual {v8, v1}, Lm0/d;->K(Lm0/h;)V

    .line 1725
    .line 1726
    .line 1727
    return-object v1

    .line 1728
    :cond_41
    move v3, v10

    .line 1729
    move-object v11, v14

    .line 1730
    const-string v0, "Current client doesn\'t support extra params for buy intent."

    .line 1731
    .line 1732
    invoke-static {v11, v0}, Lcom/google/android/gms/internal/play_billing/q0;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 1733
    .line 1734
    .line 1735
    sget-object v0, Lm0/H;->g:Lm0/h;

    .line 1736
    .line 1737
    const/16 v1, 0x12

    .line 1738
    .line 1739
    invoke-virtual {v8, v1, v3, v0}, Lm0/d;->H(IILm0/h;)V

    .line 1740
    .line 1741
    .line 1742
    invoke-virtual {v8, v0}, Lm0/d;->K(Lm0/h;)V

    .line 1743
    .line 1744
    .line 1745
    return-object v0

    .line 1746
    :cond_42
    new-instance v0, Ljava/lang/ClassCastException;

    .line 1747
    .line 1748
    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    .line 1749
    .line 1750
    .line 1751
    throw v0

    .line 1752
    :cond_43
    move v3, v10

    .line 1753
    sget-object v0, Lm0/H;->D:Lm0/h;

    .line 1754
    .line 1755
    const/16 v1, 0xc

    .line 1756
    .line 1757
    invoke-virtual {v8, v1, v3, v0}, Lm0/d;->H(IILm0/h;)V

    .line 1758
    .line 1759
    .line 1760
    return-object v0
.end method

.method public i(Lb0/o;LI1/g;)V
    .locals 8

    .line 1
    invoke-virtual {p0}, Lm0/d;->g()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x7

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    sget-object p1, Lm0/H;->k:Lm0/h;

    .line 9
    .line 10
    const/4 v0, 0x2

    .line 11
    invoke-virtual {p0, v0, v1, p1}, Lm0/d;->H(IILm0/h;)V

    .line 12
    .line 13
    .line 14
    new-instance v0, Ljava/util/ArrayList;

    .line 15
    .line 16
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p2, p1, v0}, LI1/g;->a(Lm0/h;Ljava/util/ArrayList;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    iget-boolean v0, p0, Lm0/d;->t:Z

    .line 24
    .line 25
    if-nez v0, :cond_1

    .line 26
    .line 27
    const-string p1, "BillingClient"

    .line 28
    .line 29
    const-string v0, "Querying product details is not supported."

    .line 30
    .line 31
    invoke-static {p1, v0}, Lcom/google/android/gms/internal/play_billing/q0;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    sget-object p1, Lm0/H;->t:Lm0/h;

    .line 35
    .line 36
    const/16 v0, 0x14

    .line 37
    .line 38
    invoke-virtual {p0, v0, v1, p1}, Lm0/d;->H(IILm0/h;)V

    .line 39
    .line 40
    .line 41
    new-instance v0, Ljava/util/ArrayList;

    .line 42
    .line 43
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p2, p1, v0}, LI1/g;->a(Lm0/h;Ljava/util/ArrayList;)V

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    :cond_1
    new-instance v2, Lm0/p;

    .line 51
    .line 52
    const/4 v0, 0x1

    .line 53
    invoke-direct {v2, p0, p1, p2, v0}, Lm0/p;-><init>(Lm0/d;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 54
    .line 55
    .line 56
    new-instance v5, LC0/j;

    .line 57
    .line 58
    const/16 p1, 0x11

    .line 59
    .line 60
    invoke-direct {v5, p0, p1, p2}, LC0/j;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0}, Lm0/d;->D()Landroid/os/Handler;

    .line 64
    .line 65
    .line 66
    move-result-object v6

    .line 67
    invoke-virtual {p0}, Lm0/d;->q()Ljava/util/concurrent/ExecutorService;

    .line 68
    .line 69
    .line 70
    move-result-object v7

    .line 71
    const-wide/16 v3, 0x7530

    .line 72
    .line 73
    invoke-static/range {v2 .. v7}, Lm0/d;->m(Ljava/util/concurrent/Callable;JLjava/lang/Runnable;Landroid/os/Handler;Ljava/util/concurrent/ExecutorService;)Ljava/util/concurrent/Future;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    if-nez p1, :cond_2

    .line 78
    .line 79
    invoke-virtual {p0}, Lm0/d;->n()Lm0/h;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    const/16 v0, 0x19

    .line 84
    .line 85
    invoke-virtual {p0, v0, v1, p1}, Lm0/d;->H(IILm0/h;)V

    .line 86
    .line 87
    .line 88
    new-instance v0, Ljava/util/ArrayList;

    .line 89
    .line 90
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 91
    .line 92
    .line 93
    invoke-virtual {p2, p1, v0}, LI1/g;->a(Lm0/h;Ljava/util/ArrayList;)V

    .line 94
    .line 95
    .line 96
    :cond_2
    return-void
.end method

.method public final j(LI1/q;LN2/w;)V
    .locals 9

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-virtual {p0}, Lm0/d;->g()Z

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    const/16 v2, 0x9

    .line 7
    .line 8
    if-nez v1, :cond_0

    .line 9
    .line 10
    sget-object p2, Lm0/H;->k:Lm0/h;

    .line 11
    .line 12
    invoke-virtual {p0, v0, v2, p2}, Lm0/d;->H(IILm0/h;)V

    .line 13
    .line 14
    .line 15
    sget-object v0, Lcom/google/android/gms/internal/play_billing/D;->g:Lcom/google/android/gms/internal/play_billing/A;

    .line 16
    .line 17
    sget-object v0, Lcom/google/android/gms/internal/play_billing/T;->j:Lcom/google/android/gms/internal/play_billing/T;

    .line 18
    .line 19
    invoke-virtual {p1, p2, v0}, LI1/q;->h(Lm0/h;Ljava/util/List;)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    iget-object p2, p2, LN2/w;->b:Ljava/lang/String;

    .line 24
    .line 25
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_1

    .line 30
    .line 31
    const-string p2, "BillingClient"

    .line 32
    .line 33
    const-string v0, "Please provide a valid product type."

    .line 34
    .line 35
    invoke-static {p2, v0}, Lcom/google/android/gms/internal/play_billing/q0;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    sget-object p2, Lm0/H;->f:Lm0/h;

    .line 39
    .line 40
    const/16 v0, 0x32

    .line 41
    .line 42
    invoke-virtual {p0, v0, v2, p2}, Lm0/d;->H(IILm0/h;)V

    .line 43
    .line 44
    .line 45
    sget-object v0, Lcom/google/android/gms/internal/play_billing/D;->g:Lcom/google/android/gms/internal/play_billing/A;

    .line 46
    .line 47
    sget-object v0, Lcom/google/android/gms/internal/play_billing/T;->j:Lcom/google/android/gms/internal/play_billing/T;

    .line 48
    .line 49
    invoke-virtual {p1, p2, v0}, LI1/q;->h(Lm0/h;Ljava/util/List;)V

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_1
    new-instance v3, Lm0/p;

    .line 54
    .line 55
    invoke-direct {v3, p0, p2, p1, v0}, Lm0/p;-><init>(Lm0/d;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 56
    .line 57
    .line 58
    new-instance v6, LC0/j;

    .line 59
    .line 60
    const/16 p2, 0xc

    .line 61
    .line 62
    invoke-direct {v6, p0, p2, p1}, LC0/j;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p0}, Lm0/d;->D()Landroid/os/Handler;

    .line 66
    .line 67
    .line 68
    move-result-object v7

    .line 69
    invoke-virtual {p0}, Lm0/d;->q()Ljava/util/concurrent/ExecutorService;

    .line 70
    .line 71
    .line 72
    move-result-object v8

    .line 73
    const-wide/16 v4, 0x7530

    .line 74
    .line 75
    invoke-static/range {v3 .. v8}, Lm0/d;->m(Ljava/util/concurrent/Callable;JLjava/lang/Runnable;Landroid/os/Handler;Ljava/util/concurrent/ExecutorService;)Ljava/util/concurrent/Future;

    .line 76
    .line 77
    .line 78
    move-result-object p2

    .line 79
    if-nez p2, :cond_2

    .line 80
    .line 81
    invoke-virtual {p0}, Lm0/d;->n()Lm0/h;

    .line 82
    .line 83
    .line 84
    move-result-object p2

    .line 85
    const/16 v0, 0x19

    .line 86
    .line 87
    invoke-virtual {p0, v0, v2, p2}, Lm0/d;->H(IILm0/h;)V

    .line 88
    .line 89
    .line 90
    sget-object v0, Lcom/google/android/gms/internal/play_billing/D;->g:Lcom/google/android/gms/internal/play_billing/A;

    .line 91
    .line 92
    sget-object v0, Lcom/google/android/gms/internal/play_billing/T;->j:Lcom/google/android/gms/internal/play_billing/T;

    .line 93
    .line 94
    invoke-virtual {p1, p2, v0}, LI1/q;->h(Lm0/h;Ljava/util/List;)V

    .line 95
    .line 96
    .line 97
    :cond_2
    :goto_0
    return-void
.end method

.method public final k(LR1/d;LI1/q;)V
    .locals 8

    .line 1
    if-eqz p1, :cond_3

    .line 2
    .line 3
    invoke-virtual {p0}, Lm0/d;->g()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x10

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    sget-object p1, Lm0/H;->k:Lm0/h;

    .line 12
    .line 13
    const/4 p2, 0x2

    .line 14
    invoke-virtual {p0, p2, v1, p1}, Lm0/d;->H(IILm0/h;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    iget-boolean v0, p0, Lm0/d;->x:Z

    .line 19
    .line 20
    if-nez v0, :cond_1

    .line 21
    .line 22
    const-string p1, "BillingClient"

    .line 23
    .line 24
    const-string p2, "Current Play Store version doesn\'t support alternative billing only."

    .line 25
    .line 26
    invoke-static {p1, p2}, Lcom/google/android/gms/internal/play_billing/q0;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    sget-object p1, Lm0/H;->C:Lm0/h;

    .line 30
    .line 31
    const/16 p2, 0x42

    .line 32
    .line 33
    invoke-virtual {p0, p2, v1, p1}, Lm0/d;->H(IILm0/h;)V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :cond_1
    iget-object v6, p0, Lm0/d;->d:Landroid/os/Handler;

    .line 38
    .line 39
    new-instance v0, Lm0/r;

    .line 40
    .line 41
    invoke-direct {v0, p0, v6, p2}, Lm0/r;-><init>(Lm0/d;Landroid/os/Handler;LI1/q;)V

    .line 42
    .line 43
    .line 44
    new-instance v2, Lm0/J;

    .line 45
    .line 46
    invoke-direct {v2, p0, p2, p1, v0}, Lm0/J;-><init>(Lm0/d;LI1/q;LR1/d;Lm0/r;)V

    .line 47
    .line 48
    .line 49
    new-instance v5, LC0/j;

    .line 50
    .line 51
    const/16 p1, 0x13

    .line 52
    .line 53
    invoke-direct {v5, p0, p1, p2}, LC0/j;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p0}, Lm0/d;->q()Ljava/util/concurrent/ExecutorService;

    .line 57
    .line 58
    .line 59
    move-result-object v7

    .line 60
    const-wide/16 v3, 0x7530

    .line 61
    .line 62
    invoke-static/range {v2 .. v7}, Lm0/d;->m(Ljava/util/concurrent/Callable;JLjava/lang/Runnable;Landroid/os/Handler;Ljava/util/concurrent/ExecutorService;)Ljava/util/concurrent/Future;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    if-nez p1, :cond_2

    .line 67
    .line 68
    invoke-virtual {p0}, Lm0/d;->n()Lm0/h;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    const/16 p2, 0x19

    .line 73
    .line 74
    invoke-virtual {p0, p2, v1, p1}, Lm0/d;->H(IILm0/h;)V

    .line 75
    .line 76
    .line 77
    return-void

    .line 78
    :cond_2
    sget-object p1, Lm0/H;->a:Lm0/h;

    .line 79
    .line 80
    return-void

    .line 81
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 82
    .line 83
    const-string p2, "Please provide a valid activity."

    .line 84
    .line 85
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    throw p1
.end method

.method public l(Li2/F;)V
    .locals 8

    .line 1
    iget-object v0, p0, Lm0/d;->a:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-virtual {p0}, Lm0/d;->g()Z

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    const/4 v2, 0x1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lm0/d;->E()Lm0/h;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    monitor-exit v0

    .line 16
    goto/16 :goto_2

    .line 17
    .line 18
    :catchall_0
    move-exception p1

    .line 19
    goto/16 :goto_4

    .line 20
    .line 21
    :cond_0
    iget v1, p0, Lm0/d;->b:I

    .line 22
    .line 23
    const/4 v3, 0x6

    .line 24
    if-ne v1, v2, :cond_1

    .line 25
    .line 26
    const-string v1, "BillingClient"

    .line 27
    .line 28
    const-string v4, "Client is already in the process of connecting to billing service."

    .line 29
    .line 30
    invoke-static {v1, v4}, Lcom/google/android/gms/internal/play_billing/q0;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    sget-object v1, Lm0/H;->e:Lm0/h;

    .line 34
    .line 35
    const/16 v4, 0x25

    .line 36
    .line 37
    invoke-virtual {p0, v4, v3, v1}, Lm0/d;->H(IILm0/h;)V

    .line 38
    .line 39
    .line 40
    monitor-exit v0

    .line 41
    goto/16 :goto_2

    .line 42
    .line 43
    :cond_1
    iget v1, p0, Lm0/d;->b:I

    .line 44
    .line 45
    const/4 v4, 0x3

    .line 46
    if-ne v1, v4, :cond_2

    .line 47
    .line 48
    const-string v1, "BillingClient"

    .line 49
    .line 50
    const-string v4, "Client was already closed and can\'t be reused. Please create another instance."

    .line 51
    .line 52
    invoke-static {v1, v4}, Lcom/google/android/gms/internal/play_billing/q0;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    sget-object v1, Lm0/H;->k:Lm0/h;

    .line 56
    .line 57
    const/16 v4, 0x26

    .line 58
    .line 59
    invoke-virtual {p0, v4, v3, v1}, Lm0/d;->H(IILm0/h;)V

    .line 60
    .line 61
    .line 62
    monitor-exit v0

    .line 63
    goto/16 :goto_2

    .line 64
    .line 65
    :cond_2
    invoke-virtual {p0, v2}, Lm0/d;->t(I)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p0}, Lm0/d;->u()V

    .line 69
    .line 70
    .line 71
    const-string v1, "BillingClient"

    .line 72
    .line 73
    const-string v4, "Starting in-app billing setup."

    .line 74
    .line 75
    invoke-static {v1, v4}, Lcom/google/android/gms/internal/play_billing/q0;->f(Ljava/lang/String;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    new-instance v1, Lm0/t;

    .line 79
    .line 80
    invoke-direct {v1, p0, p1}, Lm0/t;-><init>(Lm0/d;Li2/F;)V

    .line 81
    .line 82
    .line 83
    iput-object v1, p0, Lm0/d;->i:Lm0/t;

    .line 84
    .line 85
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 86
    new-instance v0, Landroid/content/Intent;

    .line 87
    .line 88
    const-string v1, "com.android.vending.billing.InAppBillingService.BIND"

    .line 89
    .line 90
    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    const-string v1, "com.android.vending"

    .line 94
    .line 95
    invoke-virtual {v0, v1}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 96
    .line 97
    .line 98
    iget-object v1, p0, Lm0/d;->f:Landroid/content/Context;

    .line 99
    .line 100
    invoke-virtual {v1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    const/4 v4, 0x0

    .line 105
    invoke-virtual {v1, v0, v4}, Landroid/content/pm/PackageManager;->queryIntentServices(Landroid/content/Intent;I)Ljava/util/List;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    const/16 v5, 0x29

    .line 110
    .line 111
    if-eqz v1, :cond_8

    .line 112
    .line 113
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 114
    .line 115
    .line 116
    move-result v6

    .line 117
    if-nez v6, :cond_8

    .line 118
    .line 119
    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object v1

    .line 123
    check-cast v1, Landroid/content/pm/ResolveInfo;

    .line 124
    .line 125
    iget-object v1, v1, Landroid/content/pm/ResolveInfo;->serviceInfo:Landroid/content/pm/ServiceInfo;

    .line 126
    .line 127
    const/16 v5, 0x28

    .line 128
    .line 129
    if-eqz v1, :cond_7

    .line 130
    .line 131
    iget-object v6, v1, Landroid/content/pm/ServiceInfo;->packageName:Ljava/lang/String;

    .line 132
    .line 133
    iget-object v1, v1, Landroid/content/pm/ServiceInfo;->name:Ljava/lang/String;

    .line 134
    .line 135
    const-string v7, "com.android.vending"

    .line 136
    .line 137
    invoke-static {v6, v7}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 138
    .line 139
    .line 140
    move-result v7

    .line 141
    if-eqz v7, :cond_6

    .line 142
    .line 143
    if-eqz v1, :cond_6

    .line 144
    .line 145
    new-instance v5, Landroid/content/ComponentName;

    .line 146
    .line 147
    invoke-direct {v5, v6, v1}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 148
    .line 149
    .line 150
    new-instance v1, Landroid/content/Intent;

    .line 151
    .line 152
    invoke-direct {v1, v0}, Landroid/content/Intent;-><init>(Landroid/content/Intent;)V

    .line 153
    .line 154
    .line 155
    invoke-virtual {v1, v5}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 156
    .line 157
    .line 158
    iget-object v0, p0, Lm0/d;->c:Ljava/lang/String;

    .line 159
    .line 160
    const-string v5, "playBillingLibraryVersion"

    .line 161
    .line 162
    invoke-virtual {v1, v5, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 163
    .line 164
    .line 165
    iget-object v0, p0, Lm0/d;->a:Ljava/lang/Object;

    .line 166
    .line 167
    monitor-enter v0

    .line 168
    :try_start_1
    iget v5, p0, Lm0/d;->b:I

    .line 169
    .line 170
    const/4 v6, 0x2

    .line 171
    if-ne v5, v6, :cond_3

    .line 172
    .line 173
    invoke-virtual {p0}, Lm0/d;->E()Lm0/h;

    .line 174
    .line 175
    .line 176
    move-result-object v1

    .line 177
    monitor-exit v0

    .line 178
    goto :goto_2

    .line 179
    :catchall_1
    move-exception p1

    .line 180
    goto :goto_0

    .line 181
    :cond_3
    iget v5, p0, Lm0/d;->b:I

    .line 182
    .line 183
    if-eq v5, v2, :cond_4

    .line 184
    .line 185
    const-string v1, "BillingClient"

    .line 186
    .line 187
    const-string v4, "Client state no longer CONNECTING, returning service disconnected."

    .line 188
    .line 189
    invoke-static {v1, v4}, Lcom/google/android/gms/internal/play_billing/q0;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 190
    .line 191
    .line 192
    sget-object v1, Lm0/H;->k:Lm0/h;

    .line 193
    .line 194
    const/16 v4, 0x75

    .line 195
    .line 196
    invoke-virtual {p0, v4, v3, v1}, Lm0/d;->H(IILm0/h;)V

    .line 197
    .line 198
    .line 199
    monitor-exit v0

    .line 200
    goto :goto_2

    .line 201
    :cond_4
    iget-object v5, p0, Lm0/d;->i:Lm0/t;

    .line 202
    .line 203
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 204
    iget-object v0, p0, Lm0/d;->f:Landroid/content/Context;

    .line 205
    .line 206
    invoke-virtual {v0, v1, v5, v2}, Landroid/content/Context;->bindService(Landroid/content/Intent;Landroid/content/ServiceConnection;I)Z

    .line 207
    .line 208
    .line 209
    move-result v0

    .line 210
    if-eqz v0, :cond_5

    .line 211
    .line 212
    const-string v0, "BillingClient"

    .line 213
    .line 214
    const-string v1, "Service was bonded successfully."

    .line 215
    .line 216
    invoke-static {v0, v1}, Lcom/google/android/gms/internal/play_billing/q0;->f(Ljava/lang/String;Ljava/lang/String;)V

    .line 217
    .line 218
    .line 219
    const/4 v1, 0x0

    .line 220
    goto :goto_2

    .line 221
    :cond_5
    const-string v0, "BillingClient"

    .line 222
    .line 223
    const-string v1, "Connection to Billing service is blocked."

    .line 224
    .line 225
    invoke-static {v0, v1}, Lcom/google/android/gms/internal/play_billing/q0;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 226
    .line 227
    .line 228
    const/16 v5, 0x27

    .line 229
    .line 230
    goto :goto_1

    .line 231
    :goto_0
    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 232
    throw p1

    .line 233
    :cond_6
    const-string v0, "BillingClient"

    .line 234
    .line 235
    const-string v1, "The device doesn\'t have valid Play Store."

    .line 236
    .line 237
    invoke-static {v0, v1}, Lcom/google/android/gms/internal/play_billing/q0;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 238
    .line 239
    .line 240
    goto :goto_1

    .line 241
    :cond_7
    const-string v0, "BillingClient"

    .line 242
    .line 243
    const-string v1, "The device doesn\'t have valid Play Store."

    .line 244
    .line 245
    invoke-static {v0, v1}, Lcom/google/android/gms/internal/play_billing/q0;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 246
    .line 247
    .line 248
    :cond_8
    :goto_1
    invoke-virtual {p0, v4}, Lm0/d;->t(I)V

    .line 249
    .line 250
    .line 251
    const-string v0, "BillingClient"

    .line 252
    .line 253
    const-string v1, "Billing service unavailable on device."

    .line 254
    .line 255
    invoke-static {v0, v1}, Lcom/google/android/gms/internal/play_billing/q0;->f(Ljava/lang/String;Ljava/lang/String;)V

    .line 256
    .line 257
    .line 258
    sget-object v1, Lm0/H;->c:Lm0/h;

    .line 259
    .line 260
    invoke-virtual {p0, v5, v3, v1}, Lm0/d;->H(IILm0/h;)V

    .line 261
    .line 262
    .line 263
    :goto_2
    if-eqz v1, :cond_a

    .line 264
    .line 265
    iget-boolean v0, p1, Li2/F;->a:Z

    .line 266
    .line 267
    if-eqz v0, :cond_9

    .line 268
    .line 269
    const-string p1, "InAppPurchasePlugin"

    .line 270
    .line 271
    const-string v0, "Tried to call onBillingSetupFinished multiple times."

    .line 272
    .line 273
    invoke-static {p1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 274
    .line 275
    .line 276
    goto :goto_3

    .line 277
    :cond_9
    iput-boolean v2, p1, Li2/F;->a:Z

    .line 278
    .line 279
    invoke-static {v1}, LM0/a;->s(Lm0/h;)Li2/l;

    .line 280
    .line 281
    .line 282
    move-result-object v0

    .line 283
    iget-object p1, p1, Li2/F;->b:Lg2/g;

    .line 284
    .line 285
    invoke-virtual {p1, v0}, Lg2/g;->a(Ljava/lang/Object;)V

    .line 286
    .line 287
    .line 288
    :cond_a
    :goto_3
    return-void

    .line 289
    :goto_4
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 290
    throw p1
.end method

.method public final n()Lm0/h;
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x3

    .line 3
    filled-new-array {v0, v1}, [I

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    iget-object v2, p0, Lm0/d;->a:Ljava/lang/Object;

    .line 8
    .line 9
    monitor-enter v2

    .line 10
    :goto_0
    const/4 v3, 0x2

    .line 11
    if-ge v0, v3, :cond_1

    .line 12
    .line 13
    :try_start_0
    aget v3, v1, v0

    .line 14
    .line 15
    iget v4, p0, Lm0/d;->b:I

    .line 16
    .line 17
    if-ne v4, v3, :cond_0

    .line 18
    .line 19
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    sget-object v0, Lm0/H;->k:Lm0/h;

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :catchall_0
    move-exception v0

    .line 24
    goto :goto_2

    .line 25
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    :try_start_1
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 29
    sget-object v0, Lm0/H;->i:Lm0/h;

    .line 30
    .line 31
    :goto_1
    return-object v0

    .line 32
    :goto_2
    :try_start_2
    monitor-exit v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 33
    throw v0
.end method

.method public final o()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    iget-object v0, p0, Lm0/d;->f:Landroid/content/Context;

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final declared-synchronized q()Ljava/util/concurrent/ExecutorService;
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lm0/d;->C:Ljava/util/concurrent/ExecutorService;

    .line 3
    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    sget v0, Lcom/google/android/gms/internal/play_billing/q0;->a:I

    .line 7
    .line 8
    new-instance v1, LL0/a;

    .line 9
    .line 10
    invoke-direct {v1}, LL0/a;-><init>()V

    .line 11
    .line 12
    .line 13
    invoke-static {v0, v1}, Ljava/util/concurrent/Executors;->newFixedThreadPool(ILjava/util/concurrent/ThreadFactory;)Ljava/util/concurrent/ExecutorService;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lm0/d;->C:Ljava/util/concurrent/ExecutorService;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception v0

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    :goto_0
    iget-object v0, p0, Lm0/d;->C:Ljava/util/concurrent/ExecutorService;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    .line 24
    monitor-exit p0

    .line 25
    return-object v0

    .line 26
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 27
    throw v0
.end method

.method public final r(Lcom/google/android/gms/internal/play_billing/S1;)V
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, Lm0/d;->g:Lb2/a;

    .line 2
    .line 3
    iget v1, p0, Lm0/d;->l:I

    .line 4
    .line 5
    invoke-virtual {v0, p1, v1}, Lb2/a;->B(Lcom/google/android/gms/internal/play_billing/S1;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :catchall_0
    move-exception p1

    .line 10
    const-string v0, "BillingClient"

    .line 11
    .line 12
    const-string v1, "Unable to log."

    .line 13
    .line 14
    invoke-static {v0, v1, p1}, Lcom/google/android/gms/internal/play_billing/q0;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final s(Lcom/google/android/gms/internal/play_billing/U1;)V
    .locals 5

    .line 1
    const-string v0, "Unable to log."

    .line 2
    .line 3
    :try_start_0
    iget-object v1, p0, Lm0/d;->g:Lb2/a;

    .line 4
    .line 5
    iget v2, p0, Lm0/d;->l:I

    .line 6
    .line 7
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 8
    .line 9
    .line 10
    :try_start_1
    iget-object v3, v1, Lb2/a;->g:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v3, Lcom/google/android/gms/internal/play_billing/c2;

    .line 13
    .line 14
    invoke-virtual {v3}, Lcom/google/android/gms/internal/play_billing/i1;->g()Lcom/google/android/gms/internal/play_billing/h1;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    check-cast v3, Lcom/google/android/gms/internal/play_billing/b2;

    .line 19
    .line 20
    invoke-virtual {v3}, Lcom/google/android/gms/internal/play_billing/h1;->d()V

    .line 21
    .line 22
    .line 23
    iget-object v4, v3, Lcom/google/android/gms/internal/play_billing/h1;->g:Lcom/google/android/gms/internal/play_billing/i1;

    .line 24
    .line 25
    check-cast v4, Lcom/google/android/gms/internal/play_billing/c2;

    .line 26
    .line 27
    invoke-static {v4, v2}, Lcom/google/android/gms/internal/play_billing/c2;->n(Lcom/google/android/gms/internal/play_billing/c2;I)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v3}, Lcom/google/android/gms/internal/play_billing/h1;->b()Lcom/google/android/gms/internal/play_billing/i1;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    check-cast v2, Lcom/google/android/gms/internal/play_billing/c2;

    .line 35
    .line 36
    iput-object v2, v1, Lb2/a;->g:Ljava/lang/Object;

    .line 37
    .line 38
    invoke-virtual {v1, p1}, Lb2/a;->C(Lcom/google/android/gms/internal/play_billing/U1;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :catchall_0
    move-exception p1

    .line 43
    :try_start_2
    const-string v1, "BillingLogger"

    .line 44
    .line 45
    invoke-static {v1, v0, p1}, Lcom/google/android/gms/internal/play_billing/q0;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 46
    .line 47
    .line 48
    :goto_0
    return-void

    .line 49
    :catchall_1
    move-exception p1

    .line 50
    const-string v1, "BillingClient"

    .line 51
    .line 52
    invoke-static {v1, v0, p1}, Lcom/google/android/gms/internal/play_billing/q0;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 53
    .line 54
    .line 55
    return-void
.end method

.method public final t(I)V
    .locals 6

    .line 1
    const-string v0, "Setting clientState from "

    .line 2
    .line 3
    iget-object v1, p0, Lm0/d;->a:Ljava/lang/Object;

    .line 4
    .line 5
    monitor-enter v1

    .line 6
    :try_start_0
    iget v2, p0, Lm0/d;->b:I

    .line 7
    .line 8
    const/4 v3, 0x3

    .line 9
    if-ne v2, v3, :cond_0

    .line 10
    .line 11
    monitor-exit v1

    .line 12
    return-void

    .line 13
    :catchall_0
    move-exception p1

    .line 14
    goto :goto_2

    .line 15
    :cond_0
    const-string v2, "BillingClient"

    .line 16
    .line 17
    iget v3, p0, Lm0/d;->b:I

    .line 18
    .line 19
    const/4 v4, 0x2

    .line 20
    const/4 v5, 0x1

    .line 21
    if-eqz v3, :cond_3

    .line 22
    .line 23
    if-eq v3, v5, :cond_2

    .line 24
    .line 25
    if-eq v3, v4, :cond_1

    .line 26
    .line 27
    const-string v3, "CLOSED"

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    const-string v3, "CONNECTED"

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_2
    const-string v3, "CONNECTING"

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_3
    const-string v3, "DISCONNECTED"

    .line 37
    .line 38
    :goto_0
    if-eqz p1, :cond_6

    .line 39
    .line 40
    if-eq p1, v5, :cond_5

    .line 41
    .line 42
    if-eq p1, v4, :cond_4

    .line 43
    .line 44
    const-string v4, "CLOSED"

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_4
    const-string v4, "CONNECTED"

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_5
    const-string v4, "CONNECTING"

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_6
    const-string v4, "DISCONNECTED"

    .line 54
    .line 55
    :goto_1
    new-instance v5, Ljava/lang/StringBuilder;

    .line 56
    .line 57
    invoke-direct {v5, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string v0, " to "

    .line 64
    .line 65
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    invoke-static {v2, v0}, Lcom/google/android/gms/internal/play_billing/q0;->f(Ljava/lang/String;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    iput p1, p0, Lm0/d;->b:I

    .line 79
    .line 80
    monitor-exit v1

    .line 81
    return-void

    .line 82
    :goto_2
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 83
    throw p1
.end method

.method public final u()V
    .locals 5

    .line 1
    iget-object v0, p0, Lm0/d;->a:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lm0/d;->i:Lm0/t;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    :try_start_1
    iget-object v2, p0, Lm0/d;->f:Landroid/content/Context;

    .line 10
    .line 11
    iget-object v3, p0, Lm0/d;->i:Lm0/t;

    .line 12
    .line 13
    invoke-virtual {v2, v3}, Landroid/content/Context;->unbindService(Landroid/content/ServiceConnection;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 14
    .line 15
    .line 16
    :try_start_2
    iput-object v1, p0, Lm0/d;->h:Lcom/google/android/gms/internal/play_billing/d;

    .line 17
    .line 18
    iput-object v1, p0, Lm0/d;->i:Lm0/t;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :catchall_0
    move-exception v1

    .line 22
    goto :goto_1

    .line 23
    :catchall_1
    move-exception v2

    .line 24
    :try_start_3
    const-string v3, "BillingClient"

    .line 25
    .line 26
    const-string v4, "There was an exception while unbinding service!"

    .line 27
    .line 28
    invoke-static {v3, v4, v2}, Lcom/google/android/gms/internal/play_billing/q0;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 29
    .line 30
    .line 31
    :try_start_4
    iput-object v1, p0, Lm0/d;->h:Lcom/google/android/gms/internal/play_billing/d;

    .line 32
    .line 33
    iput-object v1, p0, Lm0/d;->i:Lm0/t;

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :catchall_2
    move-exception v2

    .line 37
    iput-object v1, p0, Lm0/d;->h:Lcom/google/android/gms/internal/play_billing/d;

    .line 38
    .line 39
    iput-object v1, p0, Lm0/d;->i:Lm0/t;

    .line 40
    .line 41
    throw v2

    .line 42
    :cond_0
    :goto_0
    monitor-exit v0

    .line 43
    return-void

    .line 44
    :goto_1
    monitor-exit v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 45
    throw v1
.end method

.method public final v(Lm0/h;ILjava/lang/String;Ljava/lang/Exception;)LE1/b;
    .locals 1

    .line 1
    const-string v0, "BillingClient"

    .line 2
    .line 3
    invoke-static {v0, p3, p4}, Lcom/google/android/gms/internal/play_billing/q0;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    const/4 p3, 0x7

    .line 7
    invoke-static {p4}, Lm0/F;->a(Ljava/lang/Exception;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p4

    .line 11
    invoke-virtual {p0, p2, p3, p1, p4}, Lm0/d;->I(IILm0/h;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    new-instance p2, LE1/b;

    .line 15
    .line 16
    iget p3, p1, Lm0/h;->a:I

    .line 17
    .line 18
    iget-object p1, p1, Lm0/h;->b:Ljava/lang/String;

    .line 19
    .line 20
    new-instance p4, Ljava/util/ArrayList;

    .line 21
    .line 22
    invoke-direct {p4}, Ljava/util/ArrayList;-><init>()V

    .line 23
    .line 24
    .line 25
    invoke-direct {p2, p3, p1, p4}, LE1/b;-><init>(ILjava/lang/String;Ljava/util/ArrayList;)V

    .line 26
    .line 27
    .line 28
    return-object p2
.end method

.method public final w(Lm0/h;ILjava/lang/String;Ljava/lang/Exception;)Lm0/w;
    .locals 1

    .line 1
    const-string v0, "BillingClient"

    .line 2
    .line 3
    invoke-static {v0, p3, p4}, Lcom/google/android/gms/internal/play_billing/q0;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    const/16 p3, 0xb

    .line 7
    .line 8
    invoke-static {p4}, Lm0/F;->a(Ljava/lang/Exception;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p4

    .line 12
    invoke-virtual {p0, p2, p3, p1, p4}, Lm0/d;->I(IILm0/h;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    new-instance p2, Lm0/w;

    .line 16
    .line 17
    const/4 p3, 0x0

    .line 18
    invoke-direct {p2, p1, p3}, Lm0/w;-><init>(Lm0/h;Ljava/util/ArrayList;)V

    .line 19
    .line 20
    .line 21
    return-object p2
.end method

.method public final x(Lm0/h;ILjava/lang/String;Ljava/lang/Exception;)Lm0/w;
    .locals 2

    .line 1
    const/16 v0, 0x9

    .line 2
    .line 3
    invoke-static {p4}, Lm0/F;->a(Ljava/lang/Exception;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {p0, p2, v0, p1, v1}, Lm0/d;->I(IILm0/h;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const-string p2, "BillingClient"

    .line 11
    .line 12
    invoke-static {p2, p3, p4}, Lcom/google/android/gms/internal/play_billing/q0;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 13
    .line 14
    .line 15
    new-instance p2, Lm0/w;

    .line 16
    .line 17
    const/4 p3, 0x0

    .line 18
    invoke-direct {p2, p1, p3}, Lm0/w;-><init>(Lm0/h;Ljava/util/ArrayList;)V

    .line 19
    .line 20
    .line 21
    return-object p2
.end method

.method public final y(IILm0/h;)V
    .locals 7

    .line 1
    iget v0, p3, Lm0/h;->a:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "Unable to create logging payload"

    .line 5
    .line 6
    const-string v3, "BillingLogger"

    .line 7
    .line 8
    const/4 v4, 0x5

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    sget v0, Lm0/F;->a:I

    .line 12
    .line 13
    :try_start_0
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/S1;->r()Lcom/google/android/gms/internal/play_billing/R1;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/W1;->r()Lcom/google/android/gms/internal/play_billing/V1;

    .line 18
    .line 19
    .line 20
    move-result-object v5

    .line 21
    iget v6, p3, Lm0/h;->a:I

    .line 22
    .line 23
    invoke-virtual {v5, v6}, Lcom/google/android/gms/internal/play_billing/V1;->e(I)V

    .line 24
    .line 25
    .line 26
    iget-object p3, p3, Lm0/h;->b:Ljava/lang/String;

    .line 27
    .line 28
    invoke-virtual {v5}, Lcom/google/android/gms/internal/play_billing/h1;->d()V

    .line 29
    .line 30
    .line 31
    iget-object v6, v5, Lcom/google/android/gms/internal/play_billing/h1;->g:Lcom/google/android/gms/internal/play_billing/i1;

    .line 32
    .line 33
    check-cast v6, Lcom/google/android/gms/internal/play_billing/W1;

    .line 34
    .line 35
    invoke-static {v6, p3}, Lcom/google/android/gms/internal/play_billing/W1;->o(Lcom/google/android/gms/internal/play_billing/W1;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v5, p1}, Lcom/google/android/gms/internal/play_billing/V1;->f(I)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0, v5}, Lcom/google/android/gms/internal/play_billing/R1;->e(Lcom/google/android/gms/internal/play_billing/V1;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0, v4}, Lcom/google/android/gms/internal/play_billing/R1;->f(I)V

    .line 45
    .line 46
    .line 47
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/g2;->o()Lcom/google/android/gms/internal/play_billing/e2;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-virtual {p1}, Lcom/google/android/gms/internal/play_billing/h1;->d()V

    .line 52
    .line 53
    .line 54
    iget-object p3, p1, Lcom/google/android/gms/internal/play_billing/h1;->g:Lcom/google/android/gms/internal/play_billing/i1;

    .line 55
    .line 56
    check-cast p3, Lcom/google/android/gms/internal/play_billing/g2;

    .line 57
    .line 58
    invoke-static {p3, p2}, Lcom/google/android/gms/internal/play_billing/g2;->n(Lcom/google/android/gms/internal/play_billing/g2;I)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p1}, Lcom/google/android/gms/internal/play_billing/h1;->b()Lcom/google/android/gms/internal/play_billing/i1;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    check-cast p1, Lcom/google/android/gms/internal/play_billing/g2;

    .line 66
    .line 67
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/h1;->d()V

    .line 68
    .line 69
    .line 70
    iget-object p2, v0, Lcom/google/android/gms/internal/play_billing/h1;->g:Lcom/google/android/gms/internal/play_billing/i1;

    .line 71
    .line 72
    check-cast p2, Lcom/google/android/gms/internal/play_billing/S1;

    .line 73
    .line 74
    invoke-static {p2, p1}, Lcom/google/android/gms/internal/play_billing/S1;->p(Lcom/google/android/gms/internal/play_billing/S1;Lcom/google/android/gms/internal/play_billing/g2;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/h1;->b()Lcom/google/android/gms/internal/play_billing/i1;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    check-cast p1, Lcom/google/android/gms/internal/play_billing/S1;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 82
    .line 83
    move-object v1, p1

    .line 84
    goto :goto_0

    .line 85
    :catch_0
    move-exception p1

    .line 86
    invoke-static {v3, v2, p1}, Lcom/google/android/gms/internal/play_billing/q0;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 87
    .line 88
    .line 89
    :goto_0
    invoke-virtual {p0, v1}, Lm0/d;->r(Lcom/google/android/gms/internal/play_billing/S1;)V

    .line 90
    .line 91
    .line 92
    return-void

    .line 93
    :cond_0
    sget p1, Lm0/F;->a:I

    .line 94
    .line 95
    :try_start_1
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/U1;->q()Lcom/google/android/gms/internal/play_billing/T1;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    invoke-virtual {p1}, Lcom/google/android/gms/internal/play_billing/h1;->d()V

    .line 100
    .line 101
    .line 102
    iget-object p3, p1, Lcom/google/android/gms/internal/play_billing/h1;->g:Lcom/google/android/gms/internal/play_billing/i1;

    .line 103
    .line 104
    check-cast p3, Lcom/google/android/gms/internal/play_billing/U1;

    .line 105
    .line 106
    invoke-static {p3, v4}, Lcom/google/android/gms/internal/play_billing/U1;->p(Lcom/google/android/gms/internal/play_billing/U1;I)V

    .line 107
    .line 108
    .line 109
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/g2;->o()Lcom/google/android/gms/internal/play_billing/e2;

    .line 110
    .line 111
    .line 112
    move-result-object p3

    .line 113
    invoke-virtual {p3}, Lcom/google/android/gms/internal/play_billing/h1;->d()V

    .line 114
    .line 115
    .line 116
    iget-object v0, p3, Lcom/google/android/gms/internal/play_billing/h1;->g:Lcom/google/android/gms/internal/play_billing/i1;

    .line 117
    .line 118
    check-cast v0, Lcom/google/android/gms/internal/play_billing/g2;

    .line 119
    .line 120
    invoke-static {v0, p2}, Lcom/google/android/gms/internal/play_billing/g2;->n(Lcom/google/android/gms/internal/play_billing/g2;I)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {p3}, Lcom/google/android/gms/internal/play_billing/h1;->b()Lcom/google/android/gms/internal/play_billing/i1;

    .line 124
    .line 125
    .line 126
    move-result-object p2

    .line 127
    check-cast p2, Lcom/google/android/gms/internal/play_billing/g2;

    .line 128
    .line 129
    invoke-virtual {p1}, Lcom/google/android/gms/internal/play_billing/h1;->d()V

    .line 130
    .line 131
    .line 132
    iget-object p3, p1, Lcom/google/android/gms/internal/play_billing/h1;->g:Lcom/google/android/gms/internal/play_billing/i1;

    .line 133
    .line 134
    check-cast p3, Lcom/google/android/gms/internal/play_billing/U1;

    .line 135
    .line 136
    invoke-static {p3, p2}, Lcom/google/android/gms/internal/play_billing/U1;->n(Lcom/google/android/gms/internal/play_billing/U1;Lcom/google/android/gms/internal/play_billing/g2;)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {p1}, Lcom/google/android/gms/internal/play_billing/h1;->b()Lcom/google/android/gms/internal/play_billing/i1;

    .line 140
    .line 141
    .line 142
    move-result-object p1

    .line 143
    check-cast p1, Lcom/google/android/gms/internal/play_billing/U1;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 144
    .line 145
    move-object v1, p1

    .line 146
    goto :goto_1

    .line 147
    :catch_1
    move-exception p1

    .line 148
    invoke-static {v3, v2, p1}, Lcom/google/android/gms/internal/play_billing/q0;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 149
    .line 150
    .line 151
    :goto_1
    invoke-virtual {p0, v1}, Lm0/d;->s(Lcom/google/android/gms/internal/play_billing/U1;)V

    .line 152
    .line 153
    .line 154
    return-void
.end method

.method public final z(LI1/q;Lm0/h;ILjava/lang/Exception;)V
    .locals 2

    .line 1
    const-string v0, "BillingClient"

    .line 2
    .line 3
    const-string v1, "Error in acknowledge purchase!"

    .line 4
    .line 5
    invoke-static {v0, v1, p4}, Lcom/google/android/gms/internal/play_billing/q0;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x3

    .line 9
    invoke-static {p4}, Lm0/F;->a(Ljava/lang/Exception;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p4

    .line 13
    invoke-virtual {p0, p3, v0, p2, p4}, Lm0/d;->I(IILm0/h;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1, p2}, LI1/q;->a(Lm0/h;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method
