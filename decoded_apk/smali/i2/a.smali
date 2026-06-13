.class public Li2/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LX1/a;
.implements LY1/a;


# instance fields
.field public f:Li2/G;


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
    .locals 3

    .line 1
    iget-object v0, p0, Li2/a;->f:Li2/G;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iput-object v1, v0, Li2/G;->h:LR1/d;

    .line 5
    .line 6
    iget-object v2, v0, Li2/G;->f:Lm0/d;

    .line 7
    .line 8
    if-eqz v2, :cond_0

    .line 9
    .line 10
    invoke-virtual {v2}, Lm0/d;->d()V

    .line 11
    .line 12
    .line 13
    iput-object v1, v0, Li2/G;->f:Lm0/d;

    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public final c()V
    .locals 2

    .line 1
    iget-object v0, p0, Li2/a;->f:Li2/G;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iput-object v1, v0, Li2/G;->h:LR1/d;

    .line 5
    .line 6
    return-void
.end method

.method public final d(LI1/C;)V
    .locals 1

    .line 1
    iget-object p1, p1, LI1/C;->g:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p1, Lb2/g;

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-static {p1, v0}, Li2/G;->d(Lb2/g;Li2/G;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Li2/a;->f:Li2/G;

    .line 10
    .line 11
    return-void
.end method

.method public final e(Le1/n;)V
    .locals 3

    .line 1
    iget-object v0, p1, Le1/n;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LR1/d;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "PROXY_PACKAGE"

    .line 10
    .line 11
    const-string v2, "io.flutter.plugins.inapppurchase"

    .line 12
    .line 13
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Li2/a;->f:Li2/G;

    .line 17
    .line 18
    iget-object p1, p1, Le1/n;->a:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast p1, LR1/d;

    .line 21
    .line 22
    iput-object p1, v0, Li2/G;->h:LR1/d;

    .line 23
    .line 24
    return-void
.end method

.method public final f(Le1/n;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Li2/a;->e(Le1/n;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final g(LI1/C;)V
    .locals 5

    .line 1
    iget-object v0, p1, LI1/C;->g:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lb2/g;

    .line 4
    .line 5
    new-instance v1, Lb0/o;

    .line 6
    .line 7
    const/4 v2, 0x3

    .line 8
    invoke-direct {v1, v2, v0}, Lb0/o;-><init>(ILjava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    new-instance v2, Li2/G;

    .line 12
    .line 13
    new-instance v3, Ly1/d;

    .line 14
    .line 15
    const/16 v4, 0xc

    .line 16
    .line 17
    invoke-direct {v3, v4}, Ly1/d;-><init>(I)V

    .line 18
    .line 19
    .line 20
    iget-object p1, p1, LI1/C;->f:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast p1, Landroid/content/Context;

    .line 23
    .line 24
    invoke-direct {v2, p1, v1, v3}, Li2/G;-><init>(Landroid/content/Context;Lb0/o;Ly1/d;)V

    .line 25
    .line 26
    .line 27
    iput-object v2, p0, Li2/a;->f:Li2/G;

    .line 28
    .line 29
    invoke-static {v0, v2}, Li2/G;->d(Lb2/g;Li2/G;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method
