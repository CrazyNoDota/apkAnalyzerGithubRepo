.class public final synthetic Lm2/d0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic f:Lm2/e0;

.field public final synthetic g:I

.field public final synthetic h:I

.field public final synthetic i:I

.field public final synthetic j:I


# direct methods
.method public synthetic constructor <init>(Lm2/e0;IIII)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lm2/d0;->f:Lm2/e0;

    iput p2, p0, Lm2/d0;->g:I

    iput p3, p0, Lm2/d0;->h:I

    iput p4, p0, Lm2/d0;->i:I

    iput p5, p0, Lm2/d0;->j:I

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 15

    .line 1
    iget v0, p0, Lm2/d0;->g:I

    .line 2
    .line 3
    int-to-long v0, v0

    .line 4
    iget v2, p0, Lm2/d0;->h:I

    .line 5
    .line 6
    int-to-long v2, v2

    .line 7
    iget v4, p0, Lm2/d0;->i:I

    .line 8
    .line 9
    int-to-long v4, v4

    .line 10
    iget v6, p0, Lm2/d0;->j:I

    .line 11
    .line 12
    int-to-long v6, v6

    .line 13
    new-instance v8, Lm2/q;

    .line 14
    .line 15
    const/4 v9, 0x3

    .line 16
    invoke-direct {v8, v9}, Lm2/q;-><init>(I)V

    .line 17
    .line 18
    .line 19
    iget-object v9, p0, Lm2/d0;->f:Lm2/e0;

    .line 20
    .line 21
    iget-object v10, v9, Lm2/e0;->f:Lm2/k;

    .line 22
    .line 23
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    .line 25
    .line 26
    iget-object v10, v10, Lm2/k;->a:LI1/E;

    .line 27
    .line 28
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    .line 30
    .line 31
    iget-object v11, v10, LI1/E;->h:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast v11, Lm2/d;

    .line 34
    .line 35
    invoke-virtual {v11, v9}, Lm2/d;->d(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v11

    .line 39
    if-nez v11, :cond_0

    .line 40
    .line 41
    const-string v0, ""

    .line 42
    .line 43
    const-string v1, "missing-instance-error"

    .line 44
    .line 45
    const-string v2, "Callback to `WebView.onScrollChanged` failed because native instance was not in the instance manager."

    .line 46
    .line 47
    invoke-static {v1, v2, v0}, Lk/d0;->g(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_0
    invoke-virtual {v10}, LI1/E;->d()Lb2/l;

    .line 52
    .line 53
    .line 54
    move-result-object v11

    .line 55
    new-instance v12, LI1/C;

    .line 56
    .line 57
    const-string v13, "dev.flutter.pigeon.webview_flutter_android.WebView.onScrollChanged"

    .line 58
    .line 59
    const/4 v14, 0x0

    .line 60
    iget-object v10, v10, LI1/E;->g:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast v10, Lb2/g;

    .line 63
    .line 64
    invoke-direct {v12, v10, v13, v11, v14}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 65
    .line 66
    .line 67
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 80
    .line 81
    .line 82
    move-result-object v3

    .line 83
    filled-new-array {v9, v0, v1, v2, v3}, [Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    invoke-static {v0}, Lq2/e;->N([Ljava/lang/Object;)Ljava/util/List;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    new-instance v1, Lm2/C;

    .line 92
    .line 93
    const/16 v2, 0x12

    .line 94
    .line 95
    invoke-direct {v1, v2, v8}, Lm2/C;-><init>(ILjava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {v12, v0, v1}, LI1/C;->o(Ljava/lang/Object;Lb2/d;)V

    .line 99
    .line 100
    .line 101
    :goto_0
    return-void
.end method
