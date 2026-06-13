.class public final synthetic LI1/t;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic f:I

.field public final synthetic g:Lcom/google/firebase/messaging/FirebaseMessaging;

.field public final synthetic h:LW0/i;


# direct methods
.method public synthetic constructor <init>(Lcom/google/firebase/messaging/FirebaseMessaging;LW0/i;I)V
    .locals 0

    .line 1
    iput p3, p0, LI1/t;->f:I

    iput-object p1, p0, LI1/t;->g:Lcom/google/firebase/messaging/FirebaseMessaging;

    iput-object p2, p0, LI1/t;->h:LW0/i;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    iget v1, p0, LI1/t;->f:I

    .line 3
    .line 4
    packed-switch v1, :pswitch_data_0

    .line 5
    .line 6
    .line 7
    iget-object v1, p0, LI1/t;->g:Lcom/google/firebase/messaging/FirebaseMessaging;

    .line 8
    .line 9
    iget-object v2, p0, LI1/t;->h:LW0/i;

    .line 10
    .line 11
    sget-object v3, Lcom/google/firebase/messaging/FirebaseMessaging;->m:LI1/G;

    .line 12
    .line 13
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    :try_start_0
    iget-object v3, v1, Lcom/google/firebase/messaging/FirebaseMessaging;->d:Le1/n;

    .line 17
    .line 18
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    new-instance v4, Landroid/os/Bundle;

    .line 22
    .line 23
    invoke-direct {v4}, Landroid/os/Bundle;-><init>()V

    .line 24
    .line 25
    .line 26
    const-string v5, "delete"

    .line 27
    .line 28
    const-string v6, "1"

    .line 29
    .line 30
    invoke-virtual {v4, v5, v6}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    iget-object v5, v3, Le1/n;->a:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast v5, Lm1/g;

    .line 36
    .line 37
    invoke-static {v5}, LI1/x;->b(Lm1/g;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v5

    .line 41
    const-string v6, "*"

    .line 42
    .line 43
    invoke-virtual {v3, v5, v6, v4}, Le1/n;->r(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)LW0/q;

    .line 44
    .line 45
    .line 46
    move-result-object v4

    .line 47
    invoke-virtual {v3, v4}, Le1/n;->l(LW0/q;)LW0/q;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    invoke-static {v3}, LM0/a;->b(LW0/h;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    iget-object v3, v1, Lcom/google/firebase/messaging/FirebaseMessaging;->c:Landroid/content/Context;

    .line 55
    .line 56
    invoke-static {v3}, Lcom/google/firebase/messaging/FirebaseMessaging;->e(Landroid/content/Context;)LI1/G;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    invoke-virtual {v1}, Lcom/google/firebase/messaging/FirebaseMessaging;->f()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v4

    .line 64
    iget-object v1, v1, Lcom/google/firebase/messaging/FirebaseMessaging;->a:Lm1/g;

    .line 65
    .line 66
    invoke-static {v1}, LI1/x;->b(Lm1/g;)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    monitor-enter v3
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 71
    :try_start_1
    invoke-static {v4, v1}, LI1/G;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    iget-object v4, v3, LI1/G;->a:Landroid/content/SharedPreferences;

    .line 76
    .line 77
    invoke-interface {v4}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 78
    .line 79
    .line 80
    move-result-object v4

    .line 81
    invoke-interface {v4, v1}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 82
    .line 83
    .line 84
    invoke-interface {v4}, Landroid/content/SharedPreferences$Editor;->commit()Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 85
    .line 86
    .line 87
    :try_start_2
    monitor-exit v3

    .line 88
    invoke-virtual {v2, v0}, LW0/i;->b(Ljava/lang/Object;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 89
    .line 90
    .line 91
    goto :goto_1

    .line 92
    :catch_0
    move-exception v0

    .line 93
    goto :goto_0

    .line 94
    :catchall_0
    move-exception v0

    .line 95
    :try_start_3
    monitor-exit v3
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 96
    :try_start_4
    throw v0
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 97
    :goto_0
    invoke-virtual {v2, v0}, LW0/i;->a(Ljava/lang/Exception;)V

    .line 98
    .line 99
    .line 100
    :goto_1
    return-void

    .line 101
    :pswitch_0
    iget-object v1, p0, LI1/t;->h:LW0/i;

    .line 102
    .line 103
    sget-object v2, Lcom/google/firebase/messaging/FirebaseMessaging;->m:LI1/G;

    .line 104
    .line 105
    iget-object v2, p0, LI1/t;->g:Lcom/google/firebase/messaging/FirebaseMessaging;

    .line 106
    .line 107
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 108
    .line 109
    .line 110
    :try_start_5
    iget-object v3, v2, Lcom/google/firebase/messaging/FirebaseMessaging;->b:LA1/a;

    .line 111
    .line 112
    iget-object v2, v2, Lcom/google/firebase/messaging/FirebaseMessaging;->a:Lm1/g;

    .line 113
    .line 114
    invoke-static {v2}, LI1/x;->b(Lm1/g;)Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v2

    .line 118
    check-cast v3, Lz1/f;

    .line 119
    .line 120
    invoke-virtual {v3, v2}, Lz1/f;->a(Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {v1, v0}, LW0/i;->b(Ljava/lang/Object;)V
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_1

    .line 124
    .line 125
    .line 126
    goto :goto_2

    .line 127
    :catch_1
    move-exception v0

    .line 128
    invoke-virtual {v1, v0}, LW0/i;->a(Ljava/lang/Exception;)V

    .line 129
    .line 130
    .line 131
    :goto_2
    return-void

    .line 132
    :pswitch_1
    iget-object v0, p0, LI1/t;->h:LW0/i;

    .line 133
    .line 134
    sget-object v1, Lcom/google/firebase/messaging/FirebaseMessaging;->m:LI1/G;

    .line 135
    .line 136
    iget-object v1, p0, LI1/t;->g:Lcom/google/firebase/messaging/FirebaseMessaging;

    .line 137
    .line 138
    :try_start_6
    invoke-virtual {v1}, Lcom/google/firebase/messaging/FirebaseMessaging;->a()Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v1

    .line 142
    invoke-virtual {v0, v1}, LW0/i;->b(Ljava/lang/Object;)V
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_2

    .line 143
    .line 144
    .line 145
    goto :goto_3

    .line 146
    :catch_2
    move-exception v1

    .line 147
    invoke-virtual {v0, v1}, LW0/i;->a(Ljava/lang/Exception;)V

    .line 148
    .line 149
    .line 150
    :goto_3
    return-void

    .line 151
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
