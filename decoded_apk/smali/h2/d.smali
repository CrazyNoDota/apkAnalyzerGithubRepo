.class public final synthetic Lh2/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic f:I

.field public final synthetic g:Ljava/util/Map;

.field public final synthetic h:LW0/i;


# direct methods
.method public synthetic constructor <init>(Ljava/util/Map;LW0/i;I)V
    .locals 0

    .line 1
    iput p3, p0, Lh2/d;->f:I

    iput-object p1, p0, Lh2/d;->g:Ljava/util/Map;

    iput-object p2, p0, Lh2/d;->h:LW0/i;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    .line 1
    iget v0, p0, Lh2/d;->f:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lh2/d;->g:Ljava/util/Map;

    .line 7
    .line 8
    iget-object v1, p0, Lh2/d;->h:LW0/i;

    .line 9
    .line 10
    :try_start_0
    invoke-static {}, Lcom/google/firebase/messaging/FirebaseMessaging;->d()Lcom/google/firebase/messaging/FirebaseMessaging;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    invoke-static {v0}, LT2/a;->v(Ljava/util/Map;)LI1/B;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v2, v0}, Lcom/google/firebase/messaging/FirebaseMessaging;->i(LI1/B;)V

    .line 19
    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    invoke-virtual {v1, v0}, LW0/i;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :catch_0
    move-exception v0

    .line 27
    invoke-virtual {v1, v0}, LW0/i;->a(Ljava/lang/Exception;)V

    .line 28
    .line 29
    .line 30
    :goto_0
    return-void

    .line 31
    :pswitch_0
    iget-object v0, p0, Lh2/d;->g:Ljava/util/Map;

    .line 32
    .line 33
    iget-object v1, p0, Lh2/d;->h:LW0/i;

    .line 34
    .line 35
    :try_start_1
    invoke-static {}, Lcom/google/firebase/messaging/FirebaseMessaging;->d()Lcom/google/firebase/messaging/FirebaseMessaging;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    const-string v3, "topic"

    .line 40
    .line 41
    invoke-interface {v0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    check-cast v0, Ljava/lang/String;

    .line 49
    .line 50
    iget-object v2, v2, Lcom/google/firebase/messaging/FirebaseMessaging;->i:LW0/q;

    .line 51
    .line 52
    new-instance v3, LI1/s;

    .line 53
    .line 54
    const/4 v4, 0x0

    .line 55
    invoke-direct {v3, v0, v4}, LI1/s;-><init>(Ljava/lang/String;I)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 59
    .line 60
    .line 61
    sget-object v0, LW0/j;->a:LW0/p;

    .line 62
    .line 63
    new-instance v4, LW0/q;

    .line 64
    .line 65
    invoke-direct {v4}, LW0/q;-><init>()V

    .line 66
    .line 67
    .line 68
    new-instance v5, LW0/m;

    .line 69
    .line 70
    invoke-direct {v5, v0, v3, v4}, LW0/m;-><init>(Ljava/util/concurrent/Executor;LW0/g;LW0/q;)V

    .line 71
    .line 72
    .line 73
    iget-object v0, v2, LW0/q;->b:LF0/u;

    .line 74
    .line 75
    invoke-virtual {v0, v5}, LF0/u;->e(LW0/n;)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v2}, LW0/q;->p()V

    .line 79
    .line 80
    .line 81
    invoke-static {v4}, LM0/a;->b(LW0/h;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    const/4 v0, 0x0

    .line 85
    invoke-virtual {v1, v0}, LW0/i;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 86
    .line 87
    .line 88
    goto :goto_1

    .line 89
    :catch_1
    move-exception v0

    .line 90
    invoke-virtual {v1, v0}, LW0/i;->a(Ljava/lang/Exception;)V

    .line 91
    .line 92
    .line 93
    :goto_1
    return-void

    .line 94
    :pswitch_1
    iget-object v0, p0, Lh2/d;->g:Ljava/util/Map;

    .line 95
    .line 96
    iget-object v1, p0, Lh2/d;->h:LW0/i;

    .line 97
    .line 98
    :try_start_2
    invoke-static {}, Lcom/google/firebase/messaging/FirebaseMessaging;->d()Lcom/google/firebase/messaging/FirebaseMessaging;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    const-string v3, "enabled"

    .line 103
    .line 104
    invoke-interface {v0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    check-cast v0, Ljava/lang/Boolean;

    .line 112
    .line 113
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 114
    .line 115
    .line 116
    move-result v0

    .line 117
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 118
    .line 119
    .line 120
    invoke-static {}, Lm1/g;->d()Lm1/g;

    .line 121
    .line 122
    .line 123
    move-result-object v2

    .line 124
    invoke-virtual {v2}, Lm1/g;->a()V

    .line 125
    .line 126
    .line 127
    iget-object v2, v2, Lm1/g;->a:Landroid/content/Context;

    .line 128
    .line 129
    const-string v3, "com.google.firebase.messaging"

    .line 130
    .line 131
    const/4 v4, 0x0

    .line 132
    invoke-virtual {v2, v3, v4}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 133
    .line 134
    .line 135
    move-result-object v2

    .line 136
    invoke-interface {v2}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 137
    .line 138
    .line 139
    move-result-object v2

    .line 140
    const-string v3, "export_to_big_query"

    .line 141
    .line 142
    invoke-interface {v2, v3, v0}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 147
    .line 148
    .line 149
    const/4 v0, 0x0

    .line 150
    invoke-virtual {v1, v0}, LW0/i;->b(Ljava/lang/Object;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    .line 151
    .line 152
    .line 153
    goto :goto_2

    .line 154
    :catch_2
    move-exception v0

    .line 155
    invoke-virtual {v1, v0}, LW0/i;->a(Ljava/lang/Exception;)V

    .line 156
    .line 157
    .line 158
    :goto_2
    return-void

    .line 159
    :pswitch_2
    iget-object v0, p0, Lh2/d;->g:Ljava/util/Map;

    .line 160
    .line 161
    iget-object v1, p0, Lh2/d;->h:LW0/i;

    .line 162
    .line 163
    :try_start_3
    invoke-static {}, Lcom/google/firebase/messaging/FirebaseMessaging;->d()Lcom/google/firebase/messaging/FirebaseMessaging;

    .line 164
    .line 165
    .line 166
    move-result-object v2

    .line 167
    const-string v3, "topic"

    .line 168
    .line 169
    invoke-interface {v0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object v0

    .line 173
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    check-cast v0, Ljava/lang/String;

    .line 177
    .line 178
    iget-object v2, v2, Lcom/google/firebase/messaging/FirebaseMessaging;->i:LW0/q;

    .line 179
    .line 180
    new-instance v3, LI1/s;

    .line 181
    .line 182
    const/4 v4, 0x1

    .line 183
    invoke-direct {v3, v0, v4}, LI1/s;-><init>(Ljava/lang/String;I)V

    .line 184
    .line 185
    .line 186
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 187
    .line 188
    .line 189
    sget-object v0, LW0/j;->a:LW0/p;

    .line 190
    .line 191
    new-instance v4, LW0/q;

    .line 192
    .line 193
    invoke-direct {v4}, LW0/q;-><init>()V

    .line 194
    .line 195
    .line 196
    new-instance v5, LW0/m;

    .line 197
    .line 198
    invoke-direct {v5, v0, v3, v4}, LW0/m;-><init>(Ljava/util/concurrent/Executor;LW0/g;LW0/q;)V

    .line 199
    .line 200
    .line 201
    iget-object v0, v2, LW0/q;->b:LF0/u;

    .line 202
    .line 203
    invoke-virtual {v0, v5}, LF0/u;->e(LW0/n;)V

    .line 204
    .line 205
    .line 206
    invoke-virtual {v2}, LW0/q;->p()V

    .line 207
    .line 208
    .line 209
    invoke-static {v4}, LM0/a;->b(LW0/h;)Ljava/lang/Object;

    .line 210
    .line 211
    .line 212
    const/4 v0, 0x0

    .line 213
    invoke-virtual {v1, v0}, LW0/i;->b(Ljava/lang/Object;)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_3

    .line 214
    .line 215
    .line 216
    goto :goto_3

    .line 217
    :catch_3
    move-exception v0

    .line 218
    invoke-virtual {v1, v0}, LW0/i;->a(Ljava/lang/Exception;)V

    .line 219
    .line 220
    .line 221
    :goto_3
    return-void

    .line 222
    nop

    .line 223
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
