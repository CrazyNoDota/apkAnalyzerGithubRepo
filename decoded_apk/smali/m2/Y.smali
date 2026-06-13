.class public final synthetic Lm2/Y;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic f:Lm2/a0;

.field public final synthetic g:Landroid/webkit/WebView;

.field public final synthetic h:Ljava/lang/String;

.field public final synthetic i:Z


# direct methods
.method public synthetic constructor <init>(Lm2/a0;Landroid/webkit/WebView;Ljava/lang/String;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lm2/Y;->f:Lm2/a0;

    iput-object p2, p0, Lm2/Y;->g:Landroid/webkit/WebView;

    iput-object p3, p0, Lm2/Y;->h:Ljava/lang/String;

    iput-boolean p4, p0, Lm2/Y;->i:Z

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 9

    .line 1
    new-instance v0, Lm2/q;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-direct {v0, v1}, Lm2/q;-><init>(I)V

    .line 5
    .line 6
    .line 7
    iget-object v1, p0, Lm2/Y;->f:Lm2/a0;

    .line 8
    .line 9
    iget-object v2, v1, Lm2/a0;->a:Lm2/o;

    .line 10
    .line 11
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    iget-object v3, p0, Lm2/Y;->g:Landroid/webkit/WebView;

    .line 15
    .line 16
    const-string v4, "webViewArg"

    .line 17
    .line 18
    invoke-static {v3, v4}, LA2/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    iget-object v4, p0, Lm2/Y;->h:Ljava/lang/String;

    .line 22
    .line 23
    const-string v5, "urlArg"

    .line 24
    .line 25
    invoke-static {v4, v5}, LA2/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    iget-object v2, v2, Lm2/o;->a:LI1/E;

    .line 29
    .line 30
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    iget-object v5, v2, LI1/E;->h:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast v5, Lm2/d;

    .line 36
    .line 37
    invoke-virtual {v5, v1}, Lm2/d;->d(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v5

    .line 41
    if-nez v5, :cond_0

    .line 42
    .line 43
    const-string v0, ""

    .line 44
    .line 45
    const-string v1, "missing-instance-error"

    .line 46
    .line 47
    const-string v2, "Callback to `WebViewClient.doUpdateVisitedHistory` failed because native instance was not in the instance manager."

    .line 48
    .line 49
    invoke-static {v1, v2, v0}, Lk/d0;->g(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_0
    invoke-virtual {v2}, LI1/E;->d()Lb2/l;

    .line 54
    .line 55
    .line 56
    move-result-object v5

    .line 57
    new-instance v6, LI1/C;

    .line 58
    .line 59
    const-string v7, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.doUpdateVisitedHistory"

    .line 60
    .line 61
    const/4 v8, 0x0

    .line 62
    iget-object v2, v2, LI1/E;->g:Ljava/lang/Object;

    .line 63
    .line 64
    check-cast v2, Lb2/g;

    .line 65
    .line 66
    invoke-direct {v6, v2, v7, v5, v8}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 67
    .line 68
    .line 69
    iget-boolean v2, p0, Lm2/Y;->i:Z

    .line 70
    .line 71
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    filled-new-array {v1, v3, v4, v2}, [Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    invoke-static {v1}, Lq2/e;->N([Ljava/lang/Object;)Ljava/util/List;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    new-instance v2, Lm2/N;

    .line 84
    .line 85
    const/4 v3, 0x2

    .line 86
    invoke-direct {v2, v3, v0}, Lm2/N;-><init>(ILjava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v6, v1, v2}, LI1/C;->o(Ljava/lang/Object;Lb2/d;)V

    .line 90
    .line 91
    .line 92
    :goto_0
    return-void
.end method
