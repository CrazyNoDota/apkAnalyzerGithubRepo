.class public final synthetic Lm2/p;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic f:Lm2/r;

.field public final synthetic g:Ljava/lang/String;

.field public final synthetic h:Ljava/lang/String;

.field public final synthetic i:Ljava/lang/String;

.field public final synthetic j:Ljava/lang/String;

.field public final synthetic k:J


# direct methods
.method public synthetic constructor <init>(Lm2/r;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lm2/p;->f:Lm2/r;

    iput-object p2, p0, Lm2/p;->g:Ljava/lang/String;

    iput-object p3, p0, Lm2/p;->h:Ljava/lang/String;

    iput-object p4, p0, Lm2/p;->i:Ljava/lang/String;

    iput-object p5, p0, Lm2/p;->j:Ljava/lang/String;

    iput-wide p6, p0, Lm2/p;->k:J

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 11

    .line 1
    new-instance v0, Lm2/q;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lm2/q;-><init>(I)V

    .line 5
    .line 6
    .line 7
    iget-object v2, p0, Lm2/p;->f:Lm2/r;

    .line 8
    .line 9
    iget-object v1, v2, Lm2/r;->a:Lm2/k;

    .line 10
    .line 11
    iget-object v3, p0, Lm2/p;->g:Ljava/lang/String;

    .line 12
    .line 13
    const-string v4, "urlArg"

    .line 14
    .line 15
    invoke-static {v3, v4}, LA2/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    iget-object v4, p0, Lm2/p;->h:Ljava/lang/String;

    .line 19
    .line 20
    const-string v5, "userAgentArg"

    .line 21
    .line 22
    invoke-static {v4, v5}, LA2/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    iget-object v5, p0, Lm2/p;->i:Ljava/lang/String;

    .line 26
    .line 27
    const-string v6, "contentDispositionArg"

    .line 28
    .line 29
    invoke-static {v5, v6}, LA2/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    iget-object v6, p0, Lm2/p;->j:Ljava/lang/String;

    .line 33
    .line 34
    const-string v7, "mimetypeArg"

    .line 35
    .line 36
    invoke-static {v6, v7}, LA2/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    iget-object v1, v1, Lm2/k;->a:LI1/E;

    .line 40
    .line 41
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    .line 43
    .line 44
    iget-object v7, v1, LI1/E;->h:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast v7, Lm2/d;

    .line 47
    .line 48
    invoke-virtual {v7, v2}, Lm2/d;->d(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v7

    .line 52
    if-nez v7, :cond_0

    .line 53
    .line 54
    const-string v0, ""

    .line 55
    .line 56
    const-string v1, "missing-instance-error"

    .line 57
    .line 58
    const-string v2, "Callback to `DownloadListener.onDownloadStart` failed because native instance was not in the instance manager."

    .line 59
    .line 60
    invoke-static {v1, v2, v0}, Lk/d0;->g(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_0
    invoke-virtual {v1}, LI1/E;->d()Lb2/l;

    .line 65
    .line 66
    .line 67
    move-result-object v7

    .line 68
    new-instance v8, LI1/C;

    .line 69
    .line 70
    const-string v9, "dev.flutter.pigeon.webview_flutter_android.DownloadListener.onDownloadStart"

    .line 71
    .line 72
    const/4 v10, 0x0

    .line 73
    iget-object v1, v1, LI1/E;->g:Ljava/lang/Object;

    .line 74
    .line 75
    check-cast v1, Lb2/g;

    .line 76
    .line 77
    invoke-direct {v8, v1, v9, v7, v10}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 78
    .line 79
    .line 80
    iget-wide v9, p0, Lm2/p;->k:J

    .line 81
    .line 82
    invoke-static {v9, v10}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 83
    .line 84
    .line 85
    move-result-object v7

    .line 86
    filled-new-array/range {v2 .. v7}, [Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    invoke-static {v1}, Lq2/e;->N([Ljava/lang/Object;)Ljava/util/List;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    new-instance v2, Lm2/C;

    .line 95
    .line 96
    const/4 v3, 0x1

    .line 97
    invoke-direct {v2, v3, v0}, Lm2/C;-><init>(ILjava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {v8, v1, v2}, LI1/C;->o(Ljava/lang/Object;Lb2/d;)V

    .line 101
    .line 102
    .line 103
    :goto_0
    return-void
.end method
