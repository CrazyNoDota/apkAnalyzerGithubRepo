.class public LO1/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LX1/a;
.implements Lb2/m;
.implements LY1/a;
.implements Lb2/p;


# instance fields
.field public f:LC0/d;

.field public g:LC0/d;

.field public h:Lb2/h;

.field public i:Le1/n;

.field public j:Ljava/lang/String;

.field public k:Z

.field public l:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, LO1/a;->k:Z

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a(Landroid/content/Intent;)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LO1/a;->i(Landroid/content/Intent;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public final b()V
    .locals 1

    .line 1
    iget-object v0, p0, LO1/a;->i:Le1/n;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, v0, Le1/n;->d:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v0, Ljava/util/HashSet;

    .line 8
    .line 9
    invoke-virtual {v0, p0}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    iput-object v0, p0, LO1/a;->i:Le1/n;

    .line 14
    .line 15
    return-void
.end method

.method public final c()V
    .locals 0

    .line 1
    invoke-virtual {p0}, LO1/a;->b()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final d(LI1/C;)V
    .locals 1

    .line 1
    iget-object p1, p0, LO1/a;->f:LC0/d;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-virtual {p1, v0}, LC0/d;->P(Lb2/m;)V

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, LO1/a;->g:LC0/d;

    .line 8
    .line 9
    invoke-virtual {p1, v0}, LC0/d;->Q(LO1/a;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final e(Le1/n;)V
    .locals 1

    .line 1
    iput-object p1, p0, LO1/a;->i:Le1/n;

    .line 2
    .line 3
    iget-object v0, p1, Le1/n;->d:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, Ljava/util/HashSet;

    .line 6
    .line 7
    invoke-virtual {v0, p0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    iget-object p1, p1, Le1/n;->a:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast p1, LR1/d;

    .line 13
    .line 14
    invoke-virtual {p1}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {p0, p1}, LO1/a;->i(Landroid/content/Intent;)Z

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final f(Le1/n;)V
    .locals 0

    .line 1
    iput-object p1, p0, LO1/a;->i:Le1/n;

    .line 2
    .line 3
    iget-object p1, p1, Le1/n;->d:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p1, Ljava/util/HashSet;

    .line 6
    .line 7
    invoke-virtual {p1, p0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final g(LI1/C;)V
    .locals 3

    .line 1
    new-instance v0, LC0/d;

    .line 2
    .line 3
    iget-object v1, p1, LI1/C;->g:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v1, Lb2/g;

    .line 6
    .line 7
    const-string v2, "com.llfbandit.app_links/messages"

    .line 8
    .line 9
    invoke-direct {v0, v1, v2}, LC0/d;-><init>(Lb2/g;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, LO1/a;->f:LC0/d;

    .line 13
    .line 14
    invoke-virtual {v0, p0}, LC0/d;->P(Lb2/m;)V

    .line 15
    .line 16
    .line 17
    new-instance v0, LC0/d;

    .line 18
    .line 19
    iget-object p1, p1, LI1/C;->g:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast p1, Lb2/g;

    .line 22
    .line 23
    invoke-direct {v0, p1}, LC0/d;-><init>(Lb2/g;)V

    .line 24
    .line 25
    .line 26
    iput-object v0, p0, LO1/a;->g:LC0/d;

    .line 27
    .line 28
    invoke-virtual {v0, p0}, LC0/d;->Q(LO1/a;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final h(Lb2/a;LM1/c;)V
    .locals 2

    .line 1
    iget-object v0, p1, Lb2/a;->g:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ljava/lang/String;

    .line 4
    .line 5
    const-string v1, "getLatestLink"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object p1, p0, LO1/a;->l:Ljava/lang/String;

    .line 14
    .line 15
    invoke-virtual {p2, p1}, LM1/c;->b(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    iget-object p1, p1, Lb2/a;->g:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast p1, Ljava/lang/String;

    .line 22
    .line 23
    const-string v0, "getInitialLink"

    .line 24
    .line 25
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    if-eqz p1, :cond_1

    .line 30
    .line 31
    iget-object p1, p0, LO1/a;->j:Ljava/lang/String;

    .line 32
    .line 33
    invoke-virtual {p2, p1}, LM1/c;->b(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    invoke-virtual {p2}, LM1/c;->c()V

    .line 38
    .line 39
    .line 40
    :goto_0
    return-void
.end method

.method public final i(Landroid/content/Intent;)Z
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    invoke-virtual {p1}, Landroid/content/Intent;->toString()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const-string v2, "com.llfbandit.app_links"

    .line 10
    .line 11
    invoke-static {v2, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1}, Landroid/content/Intent;->getFlags()I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    const/high16 v3, 0x100000

    .line 19
    .line 20
    and-int/2addr v1, v3

    .line 21
    if-ne v1, v3, :cond_1

    .line 22
    .line 23
    return v0

    .line 24
    :cond_1
    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    const-string v3, "android.intent.action.SEND"

    .line 29
    .line 30
    invoke-virtual {v3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    if-nez v3, :cond_3

    .line 35
    .line 36
    const-string v3, "android.intent.action.SEND_MULTIPLE"

    .line 37
    .line 38
    invoke-virtual {v3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    if-nez v3, :cond_3

    .line 43
    .line 44
    const-string v3, "android.intent.action.SENDTO"

    .line 45
    .line 46
    invoke-virtual {v3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    if-eqz v3, :cond_2

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_2
    invoke-virtual {p1}, Landroid/content/Intent;->getDataString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    if-eqz p1, :cond_4

    .line 58
    .line 59
    new-instance v3, Ljava/lang/StringBuilder;

    .line 60
    .line 61
    const-string v4, "Handled intent: action: "

    .line 62
    .line 63
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    const-string v1, " / data: "

    .line 70
    .line 71
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    invoke-static {v2, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 82
    .line 83
    .line 84
    goto :goto_1

    .line 85
    :cond_3
    :goto_0
    const/4 p1, 0x0

    .line 86
    :cond_4
    :goto_1
    if-nez p1, :cond_5

    .line 87
    .line 88
    return v0

    .line 89
    :cond_5
    iget-object v0, p0, LO1/a;->j:Ljava/lang/String;

    .line 90
    .line 91
    if-nez v0, :cond_6

    .line 92
    .line 93
    iput-object p1, p0, LO1/a;->j:Ljava/lang/String;

    .line 94
    .line 95
    :cond_6
    iput-object p1, p0, LO1/a;->l:Ljava/lang/String;

    .line 96
    .line 97
    iget-object v0, p0, LO1/a;->h:Lb2/h;

    .line 98
    .line 99
    const/4 v1, 0x1

    .line 100
    if-eqz v0, :cond_7

    .line 101
    .line 102
    iput-boolean v1, p0, LO1/a;->k:Z

    .line 103
    .line 104
    invoke-virtual {v0, p1}, Lb2/h;->a(Ljava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    :cond_7
    return v1
.end method
