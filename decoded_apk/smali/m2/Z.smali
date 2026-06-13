.class public final synthetic Lm2/Z;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic f:Lm2/a0;

.field public final synthetic g:Landroid/webkit/WebView;

.field public final synthetic h:F

.field public final synthetic i:F


# direct methods
.method public synthetic constructor <init>(Lm2/a0;Landroid/webkit/WebView;FF)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lm2/Z;->f:Lm2/a0;

    iput-object p2, p0, Lm2/Z;->g:Landroid/webkit/WebView;

    iput p3, p0, Lm2/Z;->h:F

    iput p4, p0, Lm2/Z;->i:F

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 12

    .line 1
    iget v0, p0, Lm2/Z;->h:F

    .line 2
    .line 3
    float-to-double v0, v0

    .line 4
    iget v2, p0, Lm2/Z;->i:F

    .line 5
    .line 6
    float-to-double v2, v2

    .line 7
    new-instance v4, Lm2/q;

    .line 8
    .line 9
    const/4 v5, 0x2

    .line 10
    invoke-direct {v4, v5}, Lm2/q;-><init>(I)V

    .line 11
    .line 12
    .line 13
    iget-object v5, p0, Lm2/Z;->f:Lm2/a0;

    .line 14
    .line 15
    iget-object v6, v5, Lm2/a0;->a:Lm2/o;

    .line 16
    .line 17
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    iget-object v7, p0, Lm2/Z;->g:Landroid/webkit/WebView;

    .line 21
    .line 22
    const-string v8, "viewArg"

    .line 23
    .line 24
    invoke-static {v7, v8}, LA2/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    iget-object v6, v6, Lm2/o;->a:LI1/E;

    .line 28
    .line 29
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    .line 31
    .line 32
    iget-object v8, v6, LI1/E;->h:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast v8, Lm2/d;

    .line 35
    .line 36
    invoke-virtual {v8, v5}, Lm2/d;->d(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v8

    .line 40
    if-nez v8, :cond_0

    .line 41
    .line 42
    const-string v0, ""

    .line 43
    .line 44
    const-string v1, "missing-instance-error"

    .line 45
    .line 46
    const-string v2, "Callback to `WebViewClient.onScaleChanged` failed because native instance was not in the instance manager."

    .line 47
    .line 48
    invoke-static {v1, v2, v0}, Lk/d0;->g(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_0
    invoke-virtual {v6}, LI1/E;->d()Lb2/l;

    .line 53
    .line 54
    .line 55
    move-result-object v8

    .line 56
    new-instance v9, LI1/C;

    .line 57
    .line 58
    const-string v10, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onScaleChanged"

    .line 59
    .line 60
    const/4 v11, 0x0

    .line 61
    iget-object v6, v6, LI1/E;->g:Ljava/lang/Object;

    .line 62
    .line 63
    check-cast v6, Lb2/g;

    .line 64
    .line 65
    invoke-direct {v9, v6, v10, v8, v11}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 66
    .line 67
    .line 68
    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    invoke-static {v2, v3}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    filled-new-array {v5, v7, v0, v1}, [Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    invoke-static {v0}, Lq2/e;->N([Ljava/lang/Object;)Ljava/util/List;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    new-instance v1, Lm2/N;

    .line 85
    .line 86
    const/4 v2, 0x1

    .line 87
    invoke-direct {v1, v2, v4}, Lm2/N;-><init>(ILjava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v9, v0, v1}, LI1/C;->o(Ljava/lang/Object;Lb2/d;)V

    .line 91
    .line 92
    .line 93
    :goto_0
    return-void
.end method
