.class public Lh2/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/flutter/plugins/firebase/core/FlutterFirebasePlugin;
.implements Lb2/m;
.implements Lb2/p;
.implements LX1/a;
.implements LY1/a;


# instance fields
.field public final f:Ljava/util/HashMap;

.field public g:LC0/d;

.field public h:LR1/d;

.field public final i:Landroidx/lifecycle/p;

.field public j:Lh2/e;

.field public final k:Landroidx/lifecycle/p;

.field public l:Lh2/e;

.field public m:LI1/B;

.field public n:Ljava/util/Map;

.field public o:Lh2/g;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/HashMap;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lh2/f;->f:Ljava/util/HashMap;

    .line 10
    .line 11
    sget-object v0, Landroidx/lifecycle/p;->l:Landroidx/lifecycle/p;

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    new-instance v0, Landroidx/lifecycle/p;

    .line 16
    .line 17
    invoke-direct {v0}, Landroidx/lifecycle/p;-><init>()V

    .line 18
    .line 19
    .line 20
    sput-object v0, Landroidx/lifecycle/p;->l:Landroidx/lifecycle/p;

    .line 21
    .line 22
    :cond_0
    sget-object v0, Landroidx/lifecycle/p;->l:Landroidx/lifecycle/p;

    .line 23
    .line 24
    iput-object v0, p0, Lh2/f;->i:Landroidx/lifecycle/p;

    .line 25
    .line 26
    sget-object v0, Landroidx/lifecycle/p;->m:Landroidx/lifecycle/p;

    .line 27
    .line 28
    if-nez v0, :cond_1

    .line 29
    .line 30
    new-instance v0, Landroidx/lifecycle/p;

    .line 31
    .line 32
    invoke-direct {v0}, Landroidx/lifecycle/p;-><init>()V

    .line 33
    .line 34
    .line 35
    sput-object v0, Landroidx/lifecycle/p;->m:Landroidx/lifecycle/p;

    .line 36
    .line 37
    :cond_1
    sget-object v0, Landroidx/lifecycle/p;->m:Landroidx/lifecycle/p;

    .line 38
    .line 39
    iput-object v0, p0, Lh2/f;->k:Landroidx/lifecycle/p;

    .line 40
    .line 41
    return-void
.end method


# virtual methods
.method public final a(Landroid/content/Intent;)Z
    .locals 8

    .line 1
    invoke-virtual {p1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    invoke-virtual {p1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v2, "google.message_id"

    .line 14
    .line 15
    invoke-virtual {v0, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    if-nez v0, :cond_1

    .line 20
    .line 21
    invoke-virtual {p1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    const-string v2, "message_id"

    .line 26
    .line 27
    invoke-virtual {v0, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    :cond_1
    if-nez v0, :cond_2

    .line 32
    .line 33
    return v1

    .line 34
    :cond_2
    sget-object v2, Lio/flutter/plugins/firebase/messaging/FlutterFirebaseMessagingReceiver;->a:Ljava/util/HashMap;

    .line 35
    .line 36
    invoke-virtual {v2, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    check-cast v3, LI1/B;

    .line 41
    .line 42
    const-string v4, "notification"

    .line 43
    .line 44
    const/4 v5, 0x0

    .line 45
    if-nez v3, :cond_4

    .line 46
    .line 47
    invoke-static {}, LI1/G;->c()LI1/G;

    .line 48
    .line 49
    .line 50
    move-result-object v6

    .line 51
    invoke-virtual {v6, v0}, LI1/G;->b(Ljava/lang/String;)Ljava/util/HashMap;

    .line 52
    .line 53
    .line 54
    move-result-object v6

    .line 55
    if-eqz v6, :cond_4

    .line 56
    .line 57
    invoke-static {v6}, LT2/a;->v(Ljava/util/Map;)LI1/B;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    const-string v7, "message"

    .line 62
    .line 63
    invoke-virtual {v6, v7}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v6

    .line 67
    invoke-static {v6}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    check-cast v6, Ljava/util/Map;

    .line 71
    .line 72
    invoke-interface {v6, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v7

    .line 76
    if-nez v7, :cond_3

    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_3
    invoke-interface {v6, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v6

    .line 83
    check-cast v6, Ljava/util/Map;

    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_4
    :goto_0
    move-object v6, v5

    .line 87
    :goto_1
    if-nez v3, :cond_5

    .line 88
    .line 89
    return v1

    .line 90
    :cond_5
    iput-object v3, p0, Lh2/f;->m:LI1/B;

    .line 91
    .line 92
    iput-object v6, p0, Lh2/f;->n:Ljava/util/Map;

    .line 93
    .line 94
    invoke-virtual {v2, v0}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    invoke-static {v3}, LT2/a;->I(LI1/B;)Ljava/util/HashMap;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    invoke-virtual {v3}, LI1/B;->c()LI1/A;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    if-nez v1, :cond_6

    .line 106
    .line 107
    iget-object v1, p0, Lh2/f;->n:Ljava/util/Map;

    .line 108
    .line 109
    if-eqz v1, :cond_6

    .line 110
    .line 111
    invoke-virtual {v0, v4, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    :cond_6
    iget-object v1, p0, Lh2/f;->g:LC0/d;

    .line 115
    .line 116
    const-string v2, "Messaging#onMessageOpenedApp"

    .line 117
    .line 118
    invoke-virtual {v1, v2, v0, v5}, LC0/d;->G(Ljava/lang/String;Ljava/lang/Object;Lb2/n;)V

    .line 119
    .line 120
    .line 121
    iget-object v0, p0, Lh2/f;->h:LR1/d;

    .line 122
    .line 123
    invoke-virtual {v0, p1}, Landroid/app/Activity;->setIntent(Landroid/content/Intent;)V

    .line 124
    .line 125
    .line 126
    const/4 p1, 0x1

    .line 127
    return p1
.end method

.method public final b()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lh2/f;->h:LR1/d;

    .line 3
    .line 4
    return-void
.end method

.method public final c()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lh2/f;->h:LR1/d;

    .line 3
    .line 4
    return-void
.end method

.method public final d(LI1/C;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lh2/f;->k:Landroidx/lifecycle/p;

    .line 2
    .line 3
    iget-object v0, p0, Lh2/f;->l:Lh2/e;

    .line 4
    .line 5
    invoke-virtual {p1, v0}, Landroidx/lifecycle/p;->e(Landroidx/lifecycle/q;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lh2/f;->i:Landroidx/lifecycle/p;

    .line 9
    .line 10
    iget-object v0, p0, Lh2/f;->j:Lh2/e;

    .line 11
    .line 12
    invoke-virtual {p1, v0}, Landroidx/lifecycle/p;->e(Landroidx/lifecycle/q;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final didReinitializeFirebaseCore()LW0/h;
    .locals 4

    .line 1
    new-instance v0, LW0/i;

    .line 2
    .line 3
    invoke-direct {v0}, LW0/i;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, Lio/flutter/plugins/firebase/core/FlutterFirebasePlugin;->cachedThreadPool:Ljava/util/concurrent/ExecutorService;

    .line 7
    .line 8
    new-instance v2, Lg2/d;

    .line 9
    .line 10
    const/4 v3, 0x1

    .line 11
    invoke-direct {v2, v0, v3}, Lg2/d;-><init>(LW0/i;I)V

    .line 12
    .line 13
    .line 14
    invoke-interface {v1, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 15
    .line 16
    .line 17
    iget-object v0, v0, LW0/i;->a:LW0/q;

    .line 18
    .line 19
    return-object v0
.end method

.method public final e(Le1/n;)V
    .locals 2

    .line 1
    iget-object v0, p1, Le1/n;->d:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ljava/util/HashSet;

    .line 4
    .line 5
    invoke-virtual {v0, p0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lh2/f;->o:Lh2/g;

    .line 9
    .line 10
    iget-object v1, p1, Le1/n;->b:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v1, Ljava/util/HashSet;

    .line 13
    .line 14
    invoke-virtual {v1, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    iget-object p1, p1, Le1/n;->a:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast p1, LR1/d;

    .line 20
    .line 21
    iput-object p1, p0, Lh2/f;->h:LR1/d;

    .line 22
    .line 23
    invoke-virtual {p1}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    if-eqz p1, :cond_0

    .line 28
    .line 29
    iget-object p1, p0, Lh2/f;->h:LR1/d;

    .line 30
    .line 31
    invoke-virtual {p1}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {p1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    if-eqz p1, :cond_0

    .line 40
    .line 41
    iget-object p1, p0, Lh2/f;->h:LR1/d;

    .line 42
    .line 43
    invoke-virtual {p1}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-virtual {p1}, Landroid/content/Intent;->getFlags()I

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    const/high16 v0, 0x100000

    .line 52
    .line 53
    and-int/2addr p1, v0

    .line 54
    if-eq p1, v0, :cond_0

    .line 55
    .line 56
    iget-object p1, p0, Lh2/f;->h:LR1/d;

    .line 57
    .line 58
    invoke-virtual {p1}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    invoke-virtual {p0, p1}, Lh2/f;->a(Landroid/content/Intent;)Z

    .line 63
    .line 64
    .line 65
    :cond_0
    return-void
.end method

.method public final f(Le1/n;)V
    .locals 1

    .line 1
    iget-object v0, p1, Le1/n;->d:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ljava/util/HashSet;

    .line 4
    .line 5
    invoke-virtual {v0, p0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    iget-object p1, p1, Le1/n;->a:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast p1, LR1/d;

    .line 11
    .line 12
    iput-object p1, p0, Lh2/f;->h:LR1/d;

    .line 13
    .line 14
    return-void
.end method

.method public final g(LI1/C;)V
    .locals 3

    .line 1
    iget-object p1, p1, LI1/C;->g:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p1, Lb2/g;

    .line 4
    .line 5
    new-instance v0, LC0/d;

    .line 6
    .line 7
    const-string v1, "plugins.flutter.io/firebase_messaging"

    .line 8
    .line 9
    invoke-direct {v0, p1, v1}, LC0/d;-><init>(Lb2/g;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lh2/f;->g:LC0/d;

    .line 13
    .line 14
    invoke-virtual {v0, p0}, LC0/d;->P(Lb2/m;)V

    .line 15
    .line 16
    .line 17
    new-instance p1, Lh2/g;

    .line 18
    .line 19
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 20
    .line 21
    .line 22
    const/4 v0, 0x0

    .line 23
    iput-boolean v0, p1, Lh2/g;->b:Z

    .line 24
    .line 25
    iput-object p1, p0, Lh2/f;->o:Lh2/g;

    .line 26
    .line 27
    new-instance p1, Lh2/e;

    .line 28
    .line 29
    const/4 v0, 0x0

    .line 30
    invoke-direct {p1, p0, v0}, Lh2/e;-><init>(Lh2/f;I)V

    .line 31
    .line 32
    .line 33
    iput-object p1, p0, Lh2/f;->j:Lh2/e;

    .line 34
    .line 35
    new-instance v0, Lh2/e;

    .line 36
    .line 37
    const/4 v2, 0x1

    .line 38
    invoke-direct {v0, p0, v2}, Lh2/e;-><init>(Lh2/f;I)V

    .line 39
    .line 40
    .line 41
    iput-object v0, p0, Lh2/f;->l:Lh2/e;

    .line 42
    .line 43
    iget-object v0, p0, Lh2/f;->i:Landroidx/lifecycle/p;

    .line 44
    .line 45
    invoke-virtual {v0, p1}, Landroidx/lifecycle/p;->c(Landroidx/lifecycle/q;)V

    .line 46
    .line 47
    .line 48
    iget-object p1, p0, Lh2/f;->k:Landroidx/lifecycle/p;

    .line 49
    .line 50
    iget-object v0, p0, Lh2/f;->l:Lh2/e;

    .line 51
    .line 52
    invoke-virtual {p1, v0}, Landroidx/lifecycle/p;->c(Landroidx/lifecycle/q;)V

    .line 53
    .line 54
    .line 55
    invoke-static {v1, p0}, Lio/flutter/plugins/firebase/core/FlutterFirebasePluginRegistry;->registerPlugin(Ljava/lang/String;Lio/flutter/plugins/firebase/core/FlutterFirebasePlugin;)V

    .line 56
    .line 57
    .line 58
    return-void
.end method

.method public final getPluginConstantsForFirebaseApp(Lm1/g;)LW0/h;
    .locals 4

    .line 1
    new-instance v0, LW0/i;

    .line 2
    .line 3
    invoke-direct {v0}, LW0/i;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, Lio/flutter/plugins/firebase/core/FlutterFirebasePlugin;->cachedThreadPool:Ljava/util/concurrent/ExecutorService;

    .line 7
    .line 8
    new-instance v2, Lg2/e;

    .line 9
    .line 10
    const/4 v3, 0x1

    .line 11
    invoke-direct {v2, p1, v0, v3}, Lg2/e;-><init>(Lm1/g;LW0/i;I)V

    .line 12
    .line 13
    .line 14
    invoke-interface {v1, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 15
    .line 16
    .line 17
    iget-object p1, v0, LW0/i;->a:LW0/q;

    .line 18
    .line 19
    return-object p1
.end method

.method public final h(Lb2/a;LM1/c;)V
    .locals 10

    .line 1
    const/4 v0, 0x5

    .line 2
    const/4 v1, 0x1

    .line 3
    const/4 v2, 0x3

    .line 4
    const/4 v3, 0x0

    .line 5
    const/4 v4, 0x2

    .line 6
    iget-object v5, p1, Lb2/a;->g:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v5, Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    iget-object p1, p1, Lb2/a;->h:Ljava/lang/Object;

    .line 14
    .line 15
    const/4 v6, -0x1

    .line 16
    invoke-virtual {v5}, Ljava/lang/String;->hashCode()I

    .line 17
    .line 18
    .line 19
    move-result v7

    .line 20
    sparse-switch v7, :sswitch_data_0

    .line 21
    .line 22
    .line 23
    goto/16 :goto_0

    .line 24
    .line 25
    :sswitch_0
    const-string v7, "Messaging#getToken"

    .line 26
    .line 27
    invoke-virtual {v5, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v5

    .line 31
    if-nez v5, :cond_0

    .line 32
    .line 33
    goto/16 :goto_0

    .line 34
    .line 35
    :cond_0
    const/16 v6, 0xa

    .line 36
    .line 37
    goto/16 :goto_0

    .line 38
    .line 39
    :sswitch_1
    const-string v7, "Messaging#getNotificationSettings"

    .line 40
    .line 41
    invoke-virtual {v5, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v5

    .line 45
    if-nez v5, :cond_1

    .line 46
    .line 47
    goto/16 :goto_0

    .line 48
    .line 49
    :cond_1
    const/16 v6, 0x9

    .line 50
    .line 51
    goto/16 :goto_0

    .line 52
    .line 53
    :sswitch_2
    const-string v7, "Messaging#requestPermission"

    .line 54
    .line 55
    invoke-virtual {v5, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v5

    .line 59
    if-nez v5, :cond_2

    .line 60
    .line 61
    goto/16 :goto_0

    .line 62
    .line 63
    :cond_2
    const/16 v6, 0x8

    .line 64
    .line 65
    goto/16 :goto_0

    .line 66
    .line 67
    :sswitch_3
    const-string v7, "Messaging#sendMessage"

    .line 68
    .line 69
    invoke-virtual {v5, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v5

    .line 73
    if-nez v5, :cond_3

    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_3
    const/4 v6, 0x7

    .line 77
    goto :goto_0

    .line 78
    :sswitch_4
    const-string v7, "Messaging#startBackgroundIsolate"

    .line 79
    .line 80
    invoke-virtual {v5, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result v5

    .line 84
    if-nez v5, :cond_4

    .line 85
    .line 86
    goto :goto_0

    .line 87
    :cond_4
    const/4 v6, 0x6

    .line 88
    goto :goto_0

    .line 89
    :sswitch_5
    const-string v7, "Messaging#setDeliveryMetricsExportToBigQuery"

    .line 90
    .line 91
    invoke-virtual {v5, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result v5

    .line 95
    if-nez v5, :cond_5

    .line 96
    .line 97
    goto :goto_0

    .line 98
    :cond_5
    move v6, v0

    .line 99
    goto :goto_0

    .line 100
    :sswitch_6
    const-string v7, "Messaging#subscribeToTopic"

    .line 101
    .line 102
    invoke-virtual {v5, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    move-result v5

    .line 106
    if-nez v5, :cond_6

    .line 107
    .line 108
    goto :goto_0

    .line 109
    :cond_6
    const/4 v6, 0x4

    .line 110
    goto :goto_0

    .line 111
    :sswitch_7
    const-string v7, "Messaging#unsubscribeFromTopic"

    .line 112
    .line 113
    invoke-virtual {v5, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    move-result v5

    .line 117
    if-nez v5, :cond_7

    .line 118
    .line 119
    goto :goto_0

    .line 120
    :cond_7
    move v6, v2

    .line 121
    goto :goto_0

    .line 122
    :sswitch_8
    const-string v7, "Messaging#deleteToken"

    .line 123
    .line 124
    invoke-virtual {v5, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 125
    .line 126
    .line 127
    move-result v5

    .line 128
    if-nez v5, :cond_8

    .line 129
    .line 130
    goto :goto_0

    .line 131
    :cond_8
    move v6, v4

    .line 132
    goto :goto_0

    .line 133
    :sswitch_9
    const-string v7, "Messaging#setAutoInitEnabled"

    .line 134
    .line 135
    invoke-virtual {v5, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 136
    .line 137
    .line 138
    move-result v5

    .line 139
    if-nez v5, :cond_9

    .line 140
    .line 141
    goto :goto_0

    .line 142
    :cond_9
    move v6, v1

    .line 143
    goto :goto_0

    .line 144
    :sswitch_a
    const-string v7, "Messaging#getInitialMessage"

    .line 145
    .line 146
    invoke-virtual {v5, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 147
    .line 148
    .line 149
    move-result v5

    .line 150
    if-nez v5, :cond_a

    .line 151
    .line 152
    goto :goto_0

    .line 153
    :cond_a
    move v6, v3

    .line 154
    :goto_0
    packed-switch v6, :pswitch_data_0

    .line 155
    .line 156
    .line 157
    invoke-virtual {p2}, LM1/c;->c()V

    .line 158
    .line 159
    .line 160
    return-void

    .line 161
    :pswitch_0
    new-instance p1, LW0/i;

    .line 162
    .line 163
    invoke-direct {p1}, LW0/i;-><init>()V

    .line 164
    .line 165
    .line 166
    sget-object v1, Lio/flutter/plugins/firebase/core/FlutterFirebasePlugin;->cachedThreadPool:Ljava/util/concurrent/ExecutorService;

    .line 167
    .line 168
    new-instance v2, Lh2/c;

    .line 169
    .line 170
    invoke-direct {v2, p0, p1, v4}, Lh2/c;-><init>(Lh2/f;LW0/i;I)V

    .line 171
    .line 172
    .line 173
    invoke-interface {v1, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 174
    .line 175
    .line 176
    iget-object p1, p1, LW0/i;->a:LW0/q;

    .line 177
    .line 178
    goto/16 :goto_5

    .line 179
    .line 180
    :pswitch_1
    new-instance p1, LW0/i;

    .line 181
    .line 182
    invoke-direct {p1}, LW0/i;-><init>()V

    .line 183
    .line 184
    .line 185
    sget-object v1, Lio/flutter/plugins/firebase/core/FlutterFirebasePlugin;->cachedThreadPool:Ljava/util/concurrent/ExecutorService;

    .line 186
    .line 187
    new-instance v3, Lh2/c;

    .line 188
    .line 189
    invoke-direct {v3, p0, p1, v2}, Lh2/c;-><init>(Lh2/f;LW0/i;I)V

    .line 190
    .line 191
    .line 192
    invoke-interface {v1, v3}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 193
    .line 194
    .line 195
    iget-object p1, p1, LW0/i;->a:LW0/q;

    .line 196
    .line 197
    goto/16 :goto_5

    .line 198
    .line 199
    :pswitch_2
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 200
    .line 201
    const/16 v3, 0x21

    .line 202
    .line 203
    if-lt p1, v3, :cond_b

    .line 204
    .line 205
    new-instance p1, LW0/i;

    .line 206
    .line 207
    invoke-direct {p1}, LW0/i;-><init>()V

    .line 208
    .line 209
    .line 210
    sget-object v2, Lio/flutter/plugins/firebase/core/FlutterFirebasePlugin;->cachedThreadPool:Ljava/util/concurrent/ExecutorService;

    .line 211
    .line 212
    new-instance v3, Lh2/c;

    .line 213
    .line 214
    invoke-direct {v3, p0, p1, v1}, Lh2/c;-><init>(Lh2/f;LW0/i;I)V

    .line 215
    .line 216
    .line 217
    invoke-interface {v2, v3}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 218
    .line 219
    .line 220
    iget-object p1, p1, LW0/i;->a:LW0/q;

    .line 221
    .line 222
    goto/16 :goto_5

    .line 223
    .line 224
    :cond_b
    new-instance p1, LW0/i;

    .line 225
    .line 226
    invoke-direct {p1}, LW0/i;-><init>()V

    .line 227
    .line 228
    .line 229
    sget-object v1, Lio/flutter/plugins/firebase/core/FlutterFirebasePlugin;->cachedThreadPool:Ljava/util/concurrent/ExecutorService;

    .line 230
    .line 231
    new-instance v3, Lh2/c;

    .line 232
    .line 233
    invoke-direct {v3, p0, p1, v2}, Lh2/c;-><init>(Lh2/f;LW0/i;I)V

    .line 234
    .line 235
    .line 236
    invoke-interface {v1, v3}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 237
    .line 238
    .line 239
    iget-object p1, p1, LW0/i;->a:LW0/q;

    .line 240
    .line 241
    goto/16 :goto_5

    .line 242
    .line 243
    :pswitch_3
    check-cast p1, Ljava/util/Map;

    .line 244
    .line 245
    new-instance v1, LW0/i;

    .line 246
    .line 247
    invoke-direct {v1}, LW0/i;-><init>()V

    .line 248
    .line 249
    .line 250
    sget-object v3, Lio/flutter/plugins/firebase/core/FlutterFirebasePlugin;->cachedThreadPool:Ljava/util/concurrent/ExecutorService;

    .line 251
    .line 252
    new-instance v4, Lh2/d;

    .line 253
    .line 254
    invoke-direct {v4, p1, v1, v2}, Lh2/d;-><init>(Ljava/util/Map;LW0/i;I)V

    .line 255
    .line 256
    .line 257
    invoke-interface {v3, v4}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 258
    .line 259
    .line 260
    iget-object p1, v1, LW0/i;->a:LW0/q;

    .line 261
    .line 262
    goto/16 :goto_5

    .line 263
    .line 264
    :pswitch_4
    check-cast p1, Ljava/util/Map;

    .line 265
    .line 266
    const-string v1, "pluginCallbackHandle"

    .line 267
    .line 268
    invoke-interface {p1, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 269
    .line 270
    .line 271
    move-result-object v1

    .line 272
    const-string v2, "userCallbackHandle"

    .line 273
    .line 274
    invoke-interface {p1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 275
    .line 276
    .line 277
    move-result-object p1

    .line 278
    instance-of v2, v1, Ljava/lang/Long;

    .line 279
    .line 280
    if-eqz v2, :cond_c

    .line 281
    .line 282
    check-cast v1, Ljava/lang/Long;

    .line 283
    .line 284
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 285
    .line 286
    .line 287
    move-result-wide v1

    .line 288
    goto :goto_1

    .line 289
    :cond_c
    instance-of v2, v1, Ljava/lang/Integer;

    .line 290
    .line 291
    if-eqz v2, :cond_11

    .line 292
    .line 293
    check-cast v1, Ljava/lang/Integer;

    .line 294
    .line 295
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 296
    .line 297
    .line 298
    move-result v1

    .line 299
    int-to-long v1, v1

    .line 300
    :goto_1
    instance-of v4, p1, Ljava/lang/Long;

    .line 301
    .line 302
    if-eqz v4, :cond_d

    .line 303
    .line 304
    check-cast p1, Ljava/lang/Long;

    .line 305
    .line 306
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 307
    .line 308
    .line 309
    move-result-wide v4

    .line 310
    goto :goto_2

    .line 311
    :cond_d
    instance-of v4, p1, Ljava/lang/Integer;

    .line 312
    .line 313
    if-eqz v4, :cond_10

    .line 314
    .line 315
    check-cast p1, Ljava/lang/Integer;

    .line 316
    .line 317
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 318
    .line 319
    .line 320
    move-result p1

    .line 321
    int-to-long v4, p1

    .line 322
    :goto_2
    iget-object p1, p0, Lh2/f;->h:LR1/d;

    .line 323
    .line 324
    const/4 v6, 0x0

    .line 325
    if-eqz p1, :cond_e

    .line 326
    .line 327
    invoke-virtual {p1}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 328
    .line 329
    .line 330
    move-result-object p1

    .line 331
    invoke-static {p1}, LC/k;->c(Landroid/content/Intent;)LC/k;

    .line 332
    .line 333
    .line 334
    move-result-object p1

    .line 335
    goto :goto_3

    .line 336
    :cond_e
    move-object p1, v6

    .line 337
    :goto_3
    sget-object v7, Lio/flutter/plugins/firebase/messaging/FlutterFirebaseMessagingBackgroundService;->m:Ljava/util/List;

    .line 338
    .line 339
    sget-object v7, LM0/a;->e:Landroid/content/Context;

    .line 340
    .line 341
    const-string v8, "io.flutter.firebase.messaging.callback"

    .line 342
    .line 343
    invoke-virtual {v7, v8, v3}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 344
    .line 345
    .line 346
    move-result-object v7

    .line 347
    invoke-interface {v7}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 348
    .line 349
    .line 350
    move-result-object v7

    .line 351
    const-string v9, "callback_handle"

    .line 352
    .line 353
    invoke-interface {v7, v9, v1, v2}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    .line 354
    .line 355
    .line 356
    move-result-object v7

    .line 357
    invoke-interface {v7}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 358
    .line 359
    .line 360
    sget-object v7, LM0/a;->e:Landroid/content/Context;

    .line 361
    .line 362
    invoke-virtual {v7, v8, v3}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 363
    .line 364
    .line 365
    move-result-object v3

    .line 366
    invoke-interface {v3}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 367
    .line 368
    .line 369
    move-result-object v3

    .line 370
    const-string v7, "user_callback_handle"

    .line 371
    .line 372
    invoke-interface {v3, v7, v4, v5}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    .line 373
    .line 374
    .line 375
    move-result-object v3

    .line 376
    invoke-interface {v3}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 377
    .line 378
    .line 379
    sget-object v3, Lio/flutter/plugins/firebase/messaging/FlutterFirebaseMessagingBackgroundService;->n:LC0/d;

    .line 380
    .line 381
    if-eqz v3, :cond_f

    .line 382
    .line 383
    const-string p1, "FLTFireMsgService"

    .line 384
    .line 385
    const-string v1, "Attempted to start a duplicate background isolate. Returning..."

    .line 386
    .line 387
    invoke-static {p1, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 388
    .line 389
    .line 390
    goto :goto_4

    .line 391
    :cond_f
    new-instance v3, LC0/d;

    .line 392
    .line 393
    const/16 v4, 0x1a

    .line 394
    .line 395
    invoke-direct {v3, v4}, LC0/d;-><init>(I)V

    .line 396
    .line 397
    .line 398
    sput-object v3, Lio/flutter/plugins/firebase/messaging/FlutterFirebaseMessagingBackgroundService;->n:LC0/d;

    .line 399
    .line 400
    invoke-virtual {v3, v1, v2, p1}, LC0/d;->R(JLC/k;)V

    .line 401
    .line 402
    .line 403
    :goto_4
    invoke-static {v6}, LM0/a;->r(Ljava/lang/Object;)LW0/q;

    .line 404
    .line 405
    .line 406
    move-result-object p1

    .line 407
    goto/16 :goto_5

    .line 408
    .line 409
    :cond_10
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 410
    .line 411
    const-string p2, "Expected \'Long\' or \'Integer\' type for \'userCallbackHandle\'."

    .line 412
    .line 413
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 414
    .line 415
    .line 416
    throw p1

    .line 417
    :cond_11
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 418
    .line 419
    const-string p2, "Expected \'Long\' or \'Integer\' type for \'pluginCallbackHandle\'."

    .line 420
    .line 421
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 422
    .line 423
    .line 424
    throw p1

    .line 425
    :pswitch_5
    check-cast p1, Ljava/util/Map;

    .line 426
    .line 427
    new-instance v2, LW0/i;

    .line 428
    .line 429
    invoke-direct {v2}, LW0/i;-><init>()V

    .line 430
    .line 431
    .line 432
    sget-object v3, Lio/flutter/plugins/firebase/core/FlutterFirebasePlugin;->cachedThreadPool:Ljava/util/concurrent/ExecutorService;

    .line 433
    .line 434
    new-instance v4, Lh2/d;

    .line 435
    .line 436
    invoke-direct {v4, p1, v2, v1}, Lh2/d;-><init>(Ljava/util/Map;LW0/i;I)V

    .line 437
    .line 438
    .line 439
    invoke-interface {v3, v4}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 440
    .line 441
    .line 442
    iget-object p1, v2, LW0/i;->a:LW0/q;

    .line 443
    .line 444
    goto :goto_5

    .line 445
    :pswitch_6
    check-cast p1, Ljava/util/Map;

    .line 446
    .line 447
    new-instance v1, LW0/i;

    .line 448
    .line 449
    invoke-direct {v1}, LW0/i;-><init>()V

    .line 450
    .line 451
    .line 452
    sget-object v2, Lio/flutter/plugins/firebase/core/FlutterFirebasePlugin;->cachedThreadPool:Ljava/util/concurrent/ExecutorService;

    .line 453
    .line 454
    new-instance v3, Lh2/d;

    .line 455
    .line 456
    invoke-direct {v3, p1, v1, v4}, Lh2/d;-><init>(Ljava/util/Map;LW0/i;I)V

    .line 457
    .line 458
    .line 459
    invoke-interface {v2, v3}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 460
    .line 461
    .line 462
    iget-object p1, v1, LW0/i;->a:LW0/q;

    .line 463
    .line 464
    goto :goto_5

    .line 465
    :pswitch_7
    check-cast p1, Ljava/util/Map;

    .line 466
    .line 467
    new-instance v1, LW0/i;

    .line 468
    .line 469
    invoke-direct {v1}, LW0/i;-><init>()V

    .line 470
    .line 471
    .line 472
    sget-object v2, Lio/flutter/plugins/firebase/core/FlutterFirebasePlugin;->cachedThreadPool:Ljava/util/concurrent/ExecutorService;

    .line 473
    .line 474
    new-instance v4, Lh2/d;

    .line 475
    .line 476
    invoke-direct {v4, p1, v1, v3}, Lh2/d;-><init>(Ljava/util/Map;LW0/i;I)V

    .line 477
    .line 478
    .line 479
    invoke-interface {v2, v4}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 480
    .line 481
    .line 482
    iget-object p1, v1, LW0/i;->a:LW0/q;

    .line 483
    .line 484
    goto :goto_5

    .line 485
    :pswitch_8
    new-instance p1, LW0/i;

    .line 486
    .line 487
    invoke-direct {p1}, LW0/i;-><init>()V

    .line 488
    .line 489
    .line 490
    sget-object v1, Lio/flutter/plugins/firebase/core/FlutterFirebasePlugin;->cachedThreadPool:Ljava/util/concurrent/ExecutorService;

    .line 491
    .line 492
    new-instance v2, Lg2/d;

    .line 493
    .line 494
    invoke-direct {v2, p1, v4}, Lg2/d;-><init>(LW0/i;I)V

    .line 495
    .line 496
    .line 497
    invoke-interface {v1, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 498
    .line 499
    .line 500
    iget-object p1, p1, LW0/i;->a:LW0/q;

    .line 501
    .line 502
    goto :goto_5

    .line 503
    :pswitch_9
    check-cast p1, Ljava/util/Map;

    .line 504
    .line 505
    new-instance v1, LW0/i;

    .line 506
    .line 507
    invoke-direct {v1}, LW0/i;-><init>()V

    .line 508
    .line 509
    .line 510
    sget-object v2, Lio/flutter/plugins/firebase/core/FlutterFirebasePlugin;->cachedThreadPool:Ljava/util/concurrent/ExecutorService;

    .line 511
    .line 512
    new-instance v3, LI1/h;

    .line 513
    .line 514
    invoke-direct {v3, p0, p1, v1, v4}, LI1/h;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 515
    .line 516
    .line 517
    invoke-interface {v2, v3}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 518
    .line 519
    .line 520
    iget-object p1, v1, LW0/i;->a:LW0/q;

    .line 521
    .line 522
    goto :goto_5

    .line 523
    :pswitch_a
    new-instance p1, LW0/i;

    .line 524
    .line 525
    invoke-direct {p1}, LW0/i;-><init>()V

    .line 526
    .line 527
    .line 528
    sget-object v1, Lio/flutter/plugins/firebase/core/FlutterFirebasePlugin;->cachedThreadPool:Ljava/util/concurrent/ExecutorService;

    .line 529
    .line 530
    new-instance v2, Lh2/c;

    .line 531
    .line 532
    invoke-direct {v2, p0, p1, v3}, Lh2/c;-><init>(Lh2/f;LW0/i;I)V

    .line 533
    .line 534
    .line 535
    invoke-interface {v1, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 536
    .line 537
    .line 538
    iget-object p1, p1, LW0/i;->a:LW0/q;

    .line 539
    .line 540
    :goto_5
    new-instance v1, LI1/g;

    .line 541
    .line 542
    invoke-direct {v1, p0, v0, p2}, LI1/g;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 543
    .line 544
    .line 545
    invoke-virtual {p1, v1}, LW0/q;->g(LW0/c;)LW0/q;

    .line 546
    .line 547
    .line 548
    return-void

    .line 549
    :sswitch_data_0
    .sparse-switch
        -0x659116c6 -> :sswitch_a
        -0x6304bde1 -> :sswitch_9
        -0x27332c11 -> :sswitch_8
        0x191cc013 -> :sswitch_7
        0x1e2dde89 -> :sswitch_6
        0x243b9fa3 -> :sswitch_5
        0x3756bbda -> :sswitch_4
        0x457e7c40 -> :sswitch_3
        0x4964bddf -> :sswitch_2
        0x4a23be05 -> :sswitch_1
        0x56fbb702 -> :sswitch_0
    .end sparse-switch

    .line 550
    .line 551
    .line 552
    .line 553
    .line 554
    .line 555
    .line 556
    .line 557
    .line 558
    .line 559
    .line 560
    .line 561
    .line 562
    .line 563
    .line 564
    .line 565
    .line 566
    .line 567
    .line 568
    .line 569
    .line 570
    .line 571
    .line 572
    .line 573
    .line 574
    .line 575
    .line 576
    .line 577
    .line 578
    .line 579
    .line 580
    .line 581
    .line 582
    .line 583
    .line 584
    .line 585
    .line 586
    .line 587
    .line 588
    .line 589
    .line 590
    .line 591
    .line 592
    .line 593
    .line 594
    .line 595
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
