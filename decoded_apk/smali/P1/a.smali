.class public final LP1/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LX1/a;
.implements Lb2/m;
.implements LY1/a;


# instance fields
.field public f:LC0/d;

.field public g:LR1/d;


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


# virtual methods
.method public final b()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, LP1/a;->g:LR1/d;

    .line 3
    .line 4
    return-void
.end method

.method public final c()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, LP1/a;->g:LR1/d;

    .line 3
    .line 4
    return-void
.end method

.method public final d(LI1/C;)V
    .locals 1

    .line 1
    const-string v0, "binding"

    .line 2
    .line 3
    invoke-static {p1, v0}, LA2/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LP1/a;->f:LC0/d;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1, v0}, LC0/d;->P(Lb2/m;)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    const-string p1, "channel"

    .line 16
    .line 17
    invoke-static {p1}, LA2/i;->g(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    throw v0
.end method

.method public final e(Le1/n;)V
    .locals 1

    .line 1
    const-string v0, "binding"

    .line 2
    .line 3
    invoke-static {p1, v0}, LA2/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p1, Le1/n;->a:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p1, LR1/d;

    .line 9
    .line 10
    iput-object p1, p0, LP1/a;->g:LR1/d;

    .line 11
    .line 12
    return-void
.end method

.method public final f(Le1/n;)V
    .locals 1

    .line 1
    const-string v0, "binding"

    .line 2
    .line 3
    invoke-static {p1, v0}, LA2/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p1, Le1/n;->a:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p1, LR1/d;

    .line 9
    .line 10
    iput-object p1, p0, LP1/a;->g:LR1/d;

    .line 11
    .line 12
    return-void
.end method

.method public final g(LI1/C;)V
    .locals 2

    .line 1
    const-string v0, "flutterPluginBinding"

    .line 2
    .line 3
    invoke-static {p1, v0}, LA2/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "flutterPluginBinding.applicationContext"

    .line 7
    .line 8
    iget-object v1, p1, LI1/C;->f:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v1, Landroid/content/Context;

    .line 11
    .line 12
    invoke-static {v1, v0}, LA2/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    new-instance v0, LC0/d;

    .line 16
    .line 17
    const-string v1, "restart"

    .line 18
    .line 19
    iget-object p1, p1, LI1/C;->g:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast p1, Lb2/g;

    .line 22
    .line 23
    invoke-direct {v0, p1, v1}, LC0/d;-><init>(Lb2/g;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    iput-object v0, p0, LP1/a;->f:LC0/d;

    .line 27
    .line 28
    invoke-virtual {v0, p0}, LC0/d;->P(Lb2/m;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final h(Lb2/a;LM1/c;)V
    .locals 2

    .line 1
    const-string v0, "call"

    .line 2
    .line 3
    invoke-static {p1, v0}, LA2/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p1, Lb2/a;->g:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p1, Ljava/lang/String;

    .line 9
    .line 10
    const-string v0, "restartApp"

    .line 11
    .line 12
    invoke-static {p1, v0}, LA2/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    if-eqz p1, :cond_2

    .line 17
    .line 18
    iget-object p1, p0, LP1/a;->g:LR1/d;

    .line 19
    .line 20
    if-eqz p1, :cond_1

    .line 21
    .line 22
    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v0, v1}, Landroid/content/pm/PackageManager;->getLaunchIntentForPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    if-eqz v0, :cond_0

    .line 35
    .line 36
    const v1, 0x10008000

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0, v1}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 40
    .line 41
    .line 42
    :cond_0
    invoke-virtual {p1, v0}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p1}, Landroid/app/Activity;->finishAffinity()V

    .line 46
    .line 47
    .line 48
    :cond_1
    const-string p1, "ok"

    .line 49
    .line 50
    invoke-virtual {p2, p1}, LM1/c;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_2
    invoke-virtual {p2}, LM1/c;->c()V

    .line 55
    .line 56
    .line 57
    :goto_0
    return-void
.end method
