.class public final synthetic LC0/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic f:I

.field public g:Ljava/lang/Object;

.field public final h:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LC0/j;->f:I

    iput-object p1, p0, LC0/j;->g:Ljava/lang/Object;

    iput-object p3, p0, LC0/j;->h:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;IZ)V
    .locals 0

    .line 2
    iput p3, p0, LC0/j;->f:I

    iput-object p1, p0, LC0/j;->h:Ljava/lang/Object;

    iput-object p2, p0, LC0/j;->g:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lm0/d;LI1/q;LN2/w;)V
    .locals 0

    const/16 p3, 0xf

    iput p3, p0, LC0/j;->f:I

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LC0/j;->g:Ljava/lang/Object;

    iput-object p2, p0, LC0/j;->h:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lq1/j;)V
    .locals 1

    const/16 v0, 0x17

    iput v0, p0, LC0/j;->f:I

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LC0/j;->h:Ljava/lang/Object;

    return-void
.end method

.method private final a()V
    .locals 4

    .line 1
    :try_start_0
    invoke-virtual {p0}, LC0/j;->b()V
    :try_end_0
    .catch Ljava/lang/Error; {:try_start_0 .. :try_end_0} :catch_0

    .line 2
    .line 3
    .line 4
    return-void

    .line 5
    :catch_0
    move-exception v0

    .line 6
    iget-object v1, p0, LC0/j;->h:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v1, Lq1/j;

    .line 9
    .line 10
    iget-object v1, v1, Lq1/j;->g:Ljava/util/ArrayDeque;

    .line 11
    .line 12
    monitor-enter v1

    .line 13
    :try_start_1
    iget-object v2, p0, LC0/j;->h:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v2, Lq1/j;

    .line 16
    .line 17
    const/4 v3, 0x1

    .line 18
    iput v3, v2, Lq1/j;->h:I

    .line 19
    .line 20
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 21
    throw v0

    .line 22
    :catchall_0
    move-exception v0

    .line 23
    :try_start_2
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 24
    throw v0
.end method


# virtual methods
.method public b()V
    .locals 10

    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    :try_start_0
    iget-object v2, p0, LC0/j;->h:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v2, Lq1/j;

    .line 6
    .line 7
    iget-object v2, v2, Lq1/j;->g:Ljava/util/ArrayDeque;

    .line 8
    .line 9
    monitor-enter v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 10
    const/4 v3, 0x1

    .line 11
    if-nez v0, :cond_2

    .line 12
    .line 13
    :try_start_1
    iget-object v0, p0, LC0/j;->h:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v0, Lq1/j;

    .line 16
    .line 17
    iget v4, v0, Lq1/j;->h:I

    .line 18
    .line 19
    const/4 v5, 0x4

    .line 20
    if-ne v4, v5, :cond_1

    .line 21
    .line 22
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    .line 30
    .line 31
    .line 32
    :cond_0
    return-void

    .line 33
    :catchall_0
    move-exception v0

    .line 34
    goto :goto_3

    .line 35
    :cond_1
    :try_start_2
    iget-wide v6, v0, Lq1/j;->i:J

    .line 36
    .line 37
    const-wide/16 v8, 0x1

    .line 38
    .line 39
    add-long/2addr v6, v8

    .line 40
    iput-wide v6, v0, Lq1/j;->i:J

    .line 41
    .line 42
    iput v5, v0, Lq1/j;->h:I

    .line 43
    .line 44
    move v0, v3

    .line 45
    :cond_2
    iget-object v4, p0, LC0/j;->h:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast v4, Lq1/j;

    .line 48
    .line 49
    iget-object v4, v4, Lq1/j;->g:Ljava/util/ArrayDeque;

    .line 50
    .line 51
    invoke-virtual {v4}, Ljava/util/ArrayDeque;->poll()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v4

    .line 55
    check-cast v4, Ljava/lang/Runnable;

    .line 56
    .line 57
    iput-object v4, p0, LC0/j;->g:Ljava/lang/Object;

    .line 58
    .line 59
    if-nez v4, :cond_4

    .line 60
    .line 61
    iget-object v0, p0, LC0/j;->h:Ljava/lang/Object;

    .line 62
    .line 63
    check-cast v0, Lq1/j;

    .line 64
    .line 65
    iput v3, v0, Lq1/j;->h:I

    .line 66
    .line 67
    monitor-exit v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 68
    if-eqz v1, :cond_3

    .line 69
    .line 70
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    .line 75
    .line 76
    .line 77
    :cond_3
    return-void

    .line 78
    :cond_4
    :try_start_3
    monitor-exit v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 79
    :try_start_4
    invoke-static {}, Ljava/lang/Thread;->interrupted()Z

    .line 80
    .line 81
    .line 82
    move-result v2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 83
    or-int/2addr v1, v2

    .line 84
    const/4 v2, 0x0

    .line 85
    :try_start_5
    iget-object v3, p0, LC0/j;->g:Ljava/lang/Object;

    .line 86
    .line 87
    check-cast v3, Ljava/lang/Runnable;

    .line 88
    .line 89
    invoke-interface {v3}, Ljava/lang/Runnable;->run()V
    :try_end_5
    .catch Ljava/lang/RuntimeException; {:try_start_5 .. :try_end_5} :catch_0
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 90
    .line 91
    .line 92
    :goto_1
    :try_start_6
    iput-object v2, p0, LC0/j;->g:Ljava/lang/Object;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 93
    .line 94
    goto :goto_0

    .line 95
    :catchall_1
    move-exception v0

    .line 96
    goto :goto_4

    .line 97
    :catchall_2
    move-exception v0

    .line 98
    goto :goto_2

    .line 99
    :catch_0
    move-exception v3

    .line 100
    :try_start_7
    sget-object v4, Lq1/j;->k:Ljava/util/logging/Logger;

    .line 101
    .line 102
    sget-object v5, Ljava/util/logging/Level;->SEVERE:Ljava/util/logging/Level;

    .line 103
    .line 104
    new-instance v6, Ljava/lang/StringBuilder;

    .line 105
    .line 106
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 107
    .line 108
    .line 109
    const-string v7, "Exception while executing runnable "

    .line 110
    .line 111
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    iget-object v7, p0, LC0/j;->g:Ljava/lang/Object;

    .line 115
    .line 116
    check-cast v7, Ljava/lang/Runnable;

    .line 117
    .line 118
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v6

    .line 125
    invoke-virtual {v4, v5, v6, v3}, Ljava/util/logging/Logger;->log(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 126
    .line 127
    .line 128
    goto :goto_1

    .line 129
    :goto_2
    :try_start_8
    iput-object v2, p0, LC0/j;->g:Ljava/lang/Object;

    .line 130
    .line 131
    throw v0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_1

    .line 132
    :goto_3
    :try_start_9
    monitor-exit v2
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    .line 133
    :try_start_a
    throw v0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_1

    .line 134
    :goto_4
    if-eqz v1, :cond_5

    .line 135
    .line 136
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 137
    .line 138
    .line 139
    move-result-object v1

    .line 140
    invoke-virtual {v1}, Ljava/lang/Thread;->interrupt()V

    .line 141
    .line 142
    .line 143
    :cond_5
    throw v0
.end method

.method public final run()V
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    const/16 v3, 0x18

    .line 5
    .line 6
    iget v4, p0, LC0/j;->f:I

    .line 7
    .line 8
    packed-switch v4, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LC0/j;->g:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v0, Ly/d;

    .line 14
    .line 15
    iget-object v1, p0, LC0/j;->h:Ljava/lang/Object;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ly/d;->accept(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :pswitch_0
    iget-object v0, p0, LC0/j;->g:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v0, Lb0/n;

    .line 24
    .line 25
    iget-object v0, v0, Lb0/n;->f:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast v0, LC0/q;

    .line 28
    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    iget-object v1, p0, LC0/j;->h:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast v1, Landroid/graphics/Typeface;

    .line 34
    .line 35
    invoke-virtual {v0, v1}, LC0/q;->b(Landroid/graphics/Typeface;)V

    .line 36
    .line 37
    .line 38
    :cond_0
    return-void

    .line 39
    :pswitch_1
    invoke-direct {p0}, LC0/j;->a()V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :pswitch_2
    iget-object v0, p0, LC0/j;->g:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast v0, Lm0/d;

    .line 46
    .line 47
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 48
    .line 49
    .line 50
    sget-object v1, Lm0/H;->l:Lm0/h;

    .line 51
    .line 52
    iget-object v4, p0, LC0/j;->h:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast v4, LI1/q;

    .line 55
    .line 56
    invoke-virtual {v0, v4, v1, v3, v2}, Lm0/d;->C(LI1/q;Lm0/h;ILjava/lang/Exception;)V

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :pswitch_3
    iget-object v0, p0, LC0/j;->g:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast v0, Lm0/d;

    .line 63
    .line 64
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 65
    .line 66
    .line 67
    sget-object v1, Lm0/H;->l:Lm0/h;

    .line 68
    .line 69
    const/16 v2, 0xd

    .line 70
    .line 71
    invoke-virtual {v0, v3, v2, v1}, Lm0/d;->H(IILm0/h;)V

    .line 72
    .line 73
    .line 74
    iget-object v0, p0, LC0/j;->h:Ljava/lang/Object;

    .line 75
    .line 76
    check-cast v0, LI1/q;

    .line 77
    .line 78
    invoke-virtual {v0, v1}, LI1/q;->e(Lm0/h;)V

    .line 79
    .line 80
    .line 81
    return-void

    .line 82
    :pswitch_4
    iget-object v0, p0, LC0/j;->g:Ljava/lang/Object;

    .line 83
    .line 84
    check-cast v0, Lm0/d;

    .line 85
    .line 86
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 87
    .line 88
    .line 89
    sget-object v1, Lm0/H;->l:Lm0/h;

    .line 90
    .line 91
    const/4 v2, 0x3

    .line 92
    invoke-virtual {v0, v3, v2, v1}, Lm0/d;->H(IILm0/h;)V

    .line 93
    .line 94
    .line 95
    iget-object v0, p0, LC0/j;->h:Ljava/lang/Object;

    .line 96
    .line 97
    check-cast v0, LI1/q;

    .line 98
    .line 99
    invoke-virtual {v0, v1}, LI1/q;->a(Lm0/h;)V

    .line 100
    .line 101
    .line 102
    return-void

    .line 103
    :pswitch_5
    iget-object v0, p0, LC0/j;->g:Ljava/lang/Object;

    .line 104
    .line 105
    check-cast v0, Lm0/d;

    .line 106
    .line 107
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 108
    .line 109
    .line 110
    sget-object v1, Lm0/H;->l:Lm0/h;

    .line 111
    .line 112
    iget-object v4, p0, LC0/j;->h:Ljava/lang/Object;

    .line 113
    .line 114
    check-cast v4, LI1/q;

    .line 115
    .line 116
    invoke-virtual {v0, v4, v1, v3, v2}, Lm0/d;->G(LI1/q;Lm0/h;ILjava/lang/Exception;)V

    .line 117
    .line 118
    .line 119
    return-void

    .line 120
    :pswitch_6
    iget-object v0, p0, LC0/j;->g:Ljava/lang/Object;

    .line 121
    .line 122
    check-cast v0, Lm0/d;

    .line 123
    .line 124
    iget-object v1, p0, LC0/j;->h:Ljava/lang/Object;

    .line 125
    .line 126
    check-cast v1, Lm0/h;

    .line 127
    .line 128
    iget-object v3, v0, Lm0/d;->e:LS1/d;

    .line 129
    .line 130
    iget-object v3, v3, LS1/d;->c:Ljava/lang/Object;

    .line 131
    .line 132
    check-cast v3, Lb0/n;

    .line 133
    .line 134
    if-eqz v3, :cond_1

    .line 135
    .line 136
    iget-object v0, v0, Lm0/d;->e:LS1/d;

    .line 137
    .line 138
    iget-object v0, v0, LS1/d;->c:Ljava/lang/Object;

    .line 139
    .line 140
    check-cast v0, Lb0/n;

    .line 141
    .line 142
    invoke-virtual {v0, v1, v2}, Lb0/n;->j(Lm0/h;Ljava/util/List;)V

    .line 143
    .line 144
    .line 145
    goto :goto_0

    .line 146
    :cond_1
    const-string v0, "BillingClient"

    .line 147
    .line 148
    const-string v1, "No valid listener is set in BroadcastManager"

    .line 149
    .line 150
    invoke-static {v0, v1}, Lcom/google/android/gms/internal/play_billing/q0;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    :goto_0
    return-void

    .line 154
    :pswitch_7
    iget-object v0, p0, LC0/j;->g:Ljava/lang/Object;

    .line 155
    .line 156
    check-cast v0, Lm0/d;

    .line 157
    .line 158
    sget-object v1, Lm0/H;->l:Lm0/h;

    .line 159
    .line 160
    const/4 v2, 0x7

    .line 161
    invoke-virtual {v0, v3, v2, v1}, Lm0/d;->H(IILm0/h;)V

    .line 162
    .line 163
    .line 164
    new-instance v0, Ljava/util/ArrayList;

    .line 165
    .line 166
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 167
    .line 168
    .line 169
    iget-object v2, p0, LC0/j;->h:Ljava/lang/Object;

    .line 170
    .line 171
    check-cast v2, LI1/g;

    .line 172
    .line 173
    invoke-virtual {v2, v1, v0}, LI1/g;->a(Lm0/h;Ljava/util/ArrayList;)V

    .line 174
    .line 175
    .line 176
    return-void

    .line 177
    :pswitch_8
    iget-object v0, p0, LC0/j;->g:Ljava/lang/Object;

    .line 178
    .line 179
    check-cast v0, Lm0/d;

    .line 180
    .line 181
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 182
    .line 183
    .line 184
    sget-object v1, Lm0/H;->l:Lm0/h;

    .line 185
    .line 186
    const/16 v4, 0xb

    .line 187
    .line 188
    invoke-virtual {v0, v3, v4, v1}, Lm0/d;->H(IILm0/h;)V

    .line 189
    .line 190
    .line 191
    iget-object v0, p0, LC0/j;->h:Ljava/lang/Object;

    .line 192
    .line 193
    check-cast v0, LI1/q;

    .line 194
    .line 195
    invoke-virtual {v0, v1, v2}, LI1/q;->g(Lm0/h;Ljava/util/ArrayList;)V

    .line 196
    .line 197
    .line 198
    return-void

    .line 199
    :pswitch_9
    iget-object v0, p0, LC0/j;->g:Ljava/lang/Object;

    .line 200
    .line 201
    check-cast v0, Lm0/d;

    .line 202
    .line 203
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 204
    .line 205
    .line 206
    sget-object v1, Lm0/H;->l:Lm0/h;

    .line 207
    .line 208
    const/4 v2, 0x4

    .line 209
    invoke-virtual {v0, v3, v2, v1}, Lm0/d;->H(IILm0/h;)V

    .line 210
    .line 211
    .line 212
    iget-object v0, p0, LC0/j;->h:Ljava/lang/Object;

    .line 213
    .line 214
    check-cast v0, LI1/q;

    .line 215
    .line 216
    invoke-static {v1}, LM0/a;->s(Lm0/h;)Li2/l;

    .line 217
    .line 218
    .line 219
    move-result-object v1

    .line 220
    iget-object v0, v0, LI1/q;->g:Ljava/lang/Object;

    .line 221
    .line 222
    check-cast v0, Lg2/g;

    .line 223
    .line 224
    invoke-virtual {v0, v1}, Lg2/g;->a(Ljava/lang/Object;)V

    .line 225
    .line 226
    .line 227
    return-void

    .line 228
    :pswitch_a
    iget-object v1, p0, LC0/j;->g:Ljava/lang/Object;

    .line 229
    .line 230
    check-cast v1, Ljava/util/concurrent/Future;

    .line 231
    .line 232
    invoke-interface {v1}, Ljava/util/concurrent/Future;->isDone()Z

    .line 233
    .line 234
    .line 235
    move-result v2

    .line 236
    if-nez v2, :cond_2

    .line 237
    .line 238
    invoke-interface {v1}, Ljava/util/concurrent/Future;->isCancelled()Z

    .line 239
    .line 240
    .line 241
    move-result v2

    .line 242
    if-nez v2, :cond_2

    .line 243
    .line 244
    invoke-interface {v1, v0}, Ljava/util/concurrent/Future;->cancel(Z)Z

    .line 245
    .line 246
    .line 247
    const-string v0, "BillingClient"

    .line 248
    .line 249
    const-string v1, "Async task is taking too long, cancel it!"

    .line 250
    .line 251
    invoke-static {v0, v1}, Lcom/google/android/gms/internal/play_billing/q0;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 252
    .line 253
    .line 254
    iget-object v0, p0, LC0/j;->h:Ljava/lang/Object;

    .line 255
    .line 256
    check-cast v0, Ljava/lang/Runnable;

    .line 257
    .line 258
    if-eqz v0, :cond_2

    .line 259
    .line 260
    invoke-interface {v0}, Ljava/lang/Runnable;->run()V

    .line 261
    .line 262
    .line 263
    :cond_2
    return-void

    .line 264
    :pswitch_b
    iget-object v0, p0, LC0/j;->g:Ljava/lang/Object;

    .line 265
    .line 266
    check-cast v0, Lm0/d;

    .line 267
    .line 268
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 269
    .line 270
    .line 271
    sget-object v1, Lm0/H;->l:Lm0/h;

    .line 272
    .line 273
    iget-object v4, p0, LC0/j;->h:Ljava/lang/Object;

    .line 274
    .line 275
    check-cast v4, LI1/q;

    .line 276
    .line 277
    invoke-virtual {v0, v4, v1, v3, v2}, Lm0/d;->A(LI1/q;Lm0/h;ILjava/lang/Exception;)V

    .line 278
    .line 279
    .line 280
    return-void

    .line 281
    :pswitch_c
    iget-object v0, p0, LC0/j;->g:Ljava/lang/Object;

    .line 282
    .line 283
    check-cast v0, Lm0/d;

    .line 284
    .line 285
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 286
    .line 287
    .line 288
    sget-object v1, Lm0/H;->l:Lm0/h;

    .line 289
    .line 290
    const/16 v2, 0x9

    .line 291
    .line 292
    invoke-virtual {v0, v3, v2, v1}, Lm0/d;->H(IILm0/h;)V

    .line 293
    .line 294
    .line 295
    sget-object v0, Lcom/google/android/gms/internal/play_billing/D;->g:Lcom/google/android/gms/internal/play_billing/A;

    .line 296
    .line 297
    sget-object v0, Lcom/google/android/gms/internal/play_billing/T;->j:Lcom/google/android/gms/internal/play_billing/T;

    .line 298
    .line 299
    iget-object v2, p0, LC0/j;->h:Ljava/lang/Object;

    .line 300
    .line 301
    check-cast v2, LI1/q;

    .line 302
    .line 303
    invoke-virtual {v2, v1, v0}, LI1/q;->h(Lm0/h;Ljava/util/List;)V

    .line 304
    .line 305
    .line 306
    return-void

    .line 307
    :pswitch_d
    iget-object v0, p0, LC0/j;->g:Ljava/lang/Object;

    .line 308
    .line 309
    check-cast v0, Ljava/lang/ref/WeakReference;

    .line 310
    .line 311
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 312
    .line 313
    .line 314
    move-result-object v0

    .line 315
    check-cast v0, Lk/s;

    .line 316
    .line 317
    if-nez v0, :cond_3

    .line 318
    .line 319
    goto :goto_1

    .line 320
    :cond_3
    iget-boolean v1, v0, Lk/s;->m:Z

    .line 321
    .line 322
    if-eqz v1, :cond_4

    .line 323
    .line 324
    iget-object v1, v0, Lk/s;->a:Landroid/widget/TextView;

    .line 325
    .line 326
    iget-object v2, p0, LC0/j;->h:Ljava/lang/Object;

    .line 327
    .line 328
    check-cast v2, Landroid/graphics/Typeface;

    .line 329
    .line 330
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    .line 331
    .line 332
    .line 333
    iput-object v2, v0, Lk/s;->l:Landroid/graphics/Typeface;

    .line 334
    .line 335
    :cond_4
    :goto_1
    return-void

    .line 336
    :pswitch_e
    iget-object v0, p0, LC0/j;->h:Ljava/lang/Object;

    .line 337
    .line 338
    check-cast v0, Lk/i;

    .line 339
    .line 340
    iget-object v3, v0, Lk/i;->h:Lj/j;

    .line 341
    .line 342
    if-eqz v3, :cond_5

    .line 343
    .line 344
    iget-object v3, v3, Lj/j;->e:Lb0/o;

    .line 345
    .line 346
    if-eqz v3, :cond_5

    .line 347
    .line 348
    iget-object v3, v3, Lb0/o;->g:Ljava/lang/Object;

    .line 349
    .line 350
    check-cast v3, Landroidx/appcompat/widget/ActionMenuView;

    .line 351
    .line 352
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 353
    .line 354
    .line 355
    :cond_5
    iget-object v3, v0, Lk/i;->l:Landroidx/appcompat/widget/ActionMenuView;

    .line 356
    .line 357
    if-eqz v3, :cond_8

    .line 358
    .line 359
    invoke-virtual {v3}, Landroid/view/View;->getWindowToken()Landroid/os/IBinder;

    .line 360
    .line 361
    .line 362
    move-result-object v3

    .line 363
    if-eqz v3, :cond_8

    .line 364
    .line 365
    iget-object v3, p0, LC0/j;->g:Ljava/lang/Object;

    .line 366
    .line 367
    check-cast v3, Lk/f;

    .line 368
    .line 369
    invoke-virtual {v3}, Lj/n;->b()Z

    .line 370
    .line 371
    .line 372
    move-result v4

    .line 373
    if-eqz v4, :cond_6

    .line 374
    .line 375
    goto :goto_2

    .line 376
    :cond_6
    iget-object v4, v3, Lj/n;->e:Landroid/view/View;

    .line 377
    .line 378
    if-nez v4, :cond_7

    .line 379
    .line 380
    goto :goto_3

    .line 381
    :cond_7
    invoke-virtual {v3, v1, v1, v1, v1}, Lj/n;->d(IIZZ)V

    .line 382
    .line 383
    .line 384
    :goto_2
    iput-object v3, v0, Lk/i;->w:Lk/f;

    .line 385
    .line 386
    :cond_8
    :goto_3
    iput-object v2, v0, Lk/i;->y:LC0/j;

    .line 387
    .line 388
    return-void

    .line 389
    :pswitch_f
    iget-object v0, p0, LC0/j;->g:Ljava/lang/Object;

    .line 390
    .line 391
    check-cast v0, LW0/q;

    .line 392
    .line 393
    :try_start_0
    iget-object v1, p0, LC0/j;->h:Ljava/lang/Object;

    .line 394
    .line 395
    check-cast v1, Ljava/util/concurrent/Callable;

    .line 396
    .line 397
    invoke-interface {v1}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    .line 398
    .line 399
    .line 400
    move-result-object v1

    .line 401
    invoke-virtual {v0, v1}, LW0/q;->m(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 402
    .line 403
    .line 404
    goto :goto_6

    .line 405
    :catchall_0
    move-exception v1

    .line 406
    goto :goto_4

    .line 407
    :catch_0
    move-exception v1

    .line 408
    goto :goto_5

    .line 409
    :goto_4
    new-instance v2, Ljava/lang/RuntimeException;

    .line 410
    .line 411
    invoke-direct {v2, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 412
    .line 413
    .line 414
    invoke-virtual {v0, v2}, LW0/q;->l(Ljava/lang/Exception;)V

    .line 415
    .line 416
    .line 417
    goto :goto_6

    .line 418
    :goto_5
    invoke-virtual {v0, v1}, LW0/q;->l(Ljava/lang/Exception;)V

    .line 419
    .line 420
    .line 421
    :goto_6
    return-void

    .line 422
    :pswitch_10
    iget-object v0, p0, LC0/j;->h:Ljava/lang/Object;

    .line 423
    .line 424
    check-cast v0, LW0/m;

    .line 425
    .line 426
    :try_start_1
    iget-object v1, v0, LW0/m;->g:Ljava/lang/Object;

    .line 427
    .line 428
    check-cast v1, LW0/g;

    .line 429
    .line 430
    iget-object v2, p0, LC0/j;->g:Ljava/lang/Object;

    .line 431
    .line 432
    check-cast v2, LW0/h;

    .line 433
    .line 434
    invoke-virtual {v2}, LW0/h;->c()Ljava/lang/Object;

    .line 435
    .line 436
    .line 437
    move-result-object v2

    .line 438
    invoke-interface {v1, v2}, LW0/g;->a(Ljava/lang/Object;)LW0/q;

    .line 439
    .line 440
    .line 441
    move-result-object v1
    :try_end_1
    .catch LW0/f; {:try_start_1 .. :try_end_1} :catch_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_3
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 442
    if-nez v1, :cond_9

    .line 443
    .line 444
    new-instance v1, Ljava/lang/NullPointerException;

    .line 445
    .line 446
    const-string v2, "Continuation returned null"

    .line 447
    .line 448
    invoke-direct {v1, v2}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 449
    .line 450
    .line 451
    invoke-virtual {v0, v1}, LW0/m;->d(Ljava/lang/Exception;)V

    .line 452
    .line 453
    .line 454
    goto :goto_9

    .line 455
    :cond_9
    sget-object v2, LW0/j;->b:LW0/o;

    .line 456
    .line 457
    invoke-virtual {v1, v2, v0}, LW0/q;->a(Ljava/util/concurrent/Executor;LW0/e;)LW0/q;

    .line 458
    .line 459
    .line 460
    new-instance v3, LW0/m;

    .line 461
    .line 462
    invoke-direct {v3, v2, v0}, LW0/m;-><init>(LW0/o;LW0/d;)V

    .line 463
    .line 464
    .line 465
    iget-object v4, v1, LW0/q;->b:LF0/u;

    .line 466
    .line 467
    invoke-virtual {v4, v3}, LF0/u;->e(LW0/n;)V

    .line 468
    .line 469
    .line 470
    invoke-virtual {v1}, LW0/q;->p()V

    .line 471
    .line 472
    .line 473
    new-instance v3, LW0/m;

    .line 474
    .line 475
    invoke-direct {v3, v2, v0}, LW0/m;-><init>(LW0/o;LW0/b;)V

    .line 476
    .line 477
    .line 478
    invoke-virtual {v4, v3}, LF0/u;->e(LW0/n;)V

    .line 479
    .line 480
    .line 481
    invoke-virtual {v1}, LW0/q;->p()V

    .line 482
    .line 483
    .line 484
    goto :goto_9

    .line 485
    :catch_1
    move-exception v1

    .line 486
    goto :goto_7

    .line 487
    :catch_2
    move-exception v1

    .line 488
    goto :goto_8

    .line 489
    :goto_7
    invoke-virtual {v0, v1}, LW0/m;->d(Ljava/lang/Exception;)V

    .line 490
    .line 491
    .line 492
    goto :goto_9

    .line 493
    :catch_3
    invoke-virtual {v0}, LW0/m;->b()V

    .line 494
    .line 495
    .line 496
    goto :goto_9

    .line 497
    :goto_8
    invoke-virtual {v1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 498
    .line 499
    .line 500
    move-result-object v2

    .line 501
    instance-of v2, v2, Ljava/lang/Exception;

    .line 502
    .line 503
    if-eqz v2, :cond_a

    .line 504
    .line 505
    invoke-virtual {v1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 506
    .line 507
    .line 508
    move-result-object v1

    .line 509
    check-cast v1, Ljava/lang/Exception;

    .line 510
    .line 511
    invoke-virtual {v0, v1}, LW0/m;->d(Ljava/lang/Exception;)V

    .line 512
    .line 513
    .line 514
    goto :goto_9

    .line 515
    :cond_a
    invoke-virtual {v0, v1}, LW0/m;->d(Ljava/lang/Exception;)V

    .line 516
    .line 517
    .line 518
    :goto_9
    return-void

    .line 519
    :pswitch_11
    iget-object v0, p0, LC0/j;->h:Ljava/lang/Object;

    .line 520
    .line 521
    check-cast v0, LW0/m;

    .line 522
    .line 523
    iget-object v0, v0, LW0/m;->g:Ljava/lang/Object;

    .line 524
    .line 525
    monitor-enter v0

    .line 526
    :try_start_2
    iget-object v1, p0, LC0/j;->h:Ljava/lang/Object;

    .line 527
    .line 528
    check-cast v1, LW0/m;

    .line 529
    .line 530
    iget-object v1, v1, LW0/m;->i:Ljava/lang/Object;

    .line 531
    .line 532
    check-cast v1, LW0/e;

    .line 533
    .line 534
    if-eqz v1, :cond_b

    .line 535
    .line 536
    iget-object v2, p0, LC0/j;->g:Ljava/lang/Object;

    .line 537
    .line 538
    check-cast v2, LW0/h;

    .line 539
    .line 540
    invoke-virtual {v2}, LW0/h;->c()Ljava/lang/Object;

    .line 541
    .line 542
    .line 543
    move-result-object v2

    .line 544
    invoke-interface {v1, v2}, LW0/e;->p(Ljava/lang/Object;)V

    .line 545
    .line 546
    .line 547
    goto :goto_a

    .line 548
    :catchall_1
    move-exception v1

    .line 549
    goto :goto_b

    .line 550
    :cond_b
    :goto_a
    monitor-exit v0

    .line 551
    return-void

    .line 552
    :goto_b
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 553
    throw v1

    .line 554
    :pswitch_12
    iget-object v0, p0, LC0/j;->h:Ljava/lang/Object;

    .line 555
    .line 556
    check-cast v0, LW0/m;

    .line 557
    .line 558
    iget-object v0, v0, LW0/m;->g:Ljava/lang/Object;

    .line 559
    .line 560
    monitor-enter v0

    .line 561
    :try_start_3
    iget-object v1, p0, LC0/j;->h:Ljava/lang/Object;

    .line 562
    .line 563
    check-cast v1, LW0/m;

    .line 564
    .line 565
    iget-object v1, v1, LW0/m;->i:Ljava/lang/Object;

    .line 566
    .line 567
    check-cast v1, LW0/c;

    .line 568
    .line 569
    iget-object v2, p0, LC0/j;->g:Ljava/lang/Object;

    .line 570
    .line 571
    check-cast v2, LW0/h;

    .line 572
    .line 573
    invoke-interface {v1, v2}, LW0/c;->c(LW0/h;)V

    .line 574
    .line 575
    .line 576
    monitor-exit v0

    .line 577
    return-void

    .line 578
    :catchall_2
    move-exception v1

    .line 579
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 580
    throw v1

    .line 581
    :pswitch_13
    iget-object v0, p0, LC0/j;->h:Ljava/lang/Object;

    .line 582
    .line 583
    check-cast v0, LW0/l;

    .line 584
    .line 585
    :try_start_4
    iget-object v1, v0, LW0/l;->h:LW0/a;

    .line 586
    .line 587
    iget-object v2, p0, LC0/j;->g:Ljava/lang/Object;

    .line 588
    .line 589
    check-cast v2, LW0/h;

    .line 590
    .line 591
    invoke-interface {v1, v2}, LW0/a;->m(LW0/h;)Ljava/lang/Object;

    .line 592
    .line 593
    .line 594
    move-result-object v1

    .line 595
    check-cast v1, LW0/h;
    :try_end_4
    .catch LW0/f; {:try_start_4 .. :try_end_4} :catch_5
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_4

    .line 596
    .line 597
    if-nez v1, :cond_c

    .line 598
    .line 599
    new-instance v1, Ljava/lang/NullPointerException;

    .line 600
    .line 601
    const-string v2, "Continuation returned null"

    .line 602
    .line 603
    invoke-direct {v1, v2}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 604
    .line 605
    .line 606
    invoke-virtual {v0, v1}, LW0/l;->d(Ljava/lang/Exception;)V

    .line 607
    .line 608
    .line 609
    goto :goto_e

    .line 610
    :cond_c
    sget-object v2, LW0/j;->b:LW0/o;

    .line 611
    .line 612
    invoke-virtual {v1, v2, v0}, LW0/h;->a(Ljava/util/concurrent/Executor;LW0/e;)LW0/q;

    .line 613
    .line 614
    .line 615
    check-cast v1, LW0/q;

    .line 616
    .line 617
    new-instance v3, LW0/m;

    .line 618
    .line 619
    invoke-direct {v3, v2, v0}, LW0/m;-><init>(LW0/o;LW0/d;)V

    .line 620
    .line 621
    .line 622
    iget-object v4, v1, LW0/q;->b:LF0/u;

    .line 623
    .line 624
    invoke-virtual {v4, v3}, LF0/u;->e(LW0/n;)V

    .line 625
    .line 626
    .line 627
    invoke-virtual {v1}, LW0/q;->p()V

    .line 628
    .line 629
    .line 630
    new-instance v3, LW0/m;

    .line 631
    .line 632
    invoke-direct {v3, v2, v0}, LW0/m;-><init>(LW0/o;LW0/b;)V

    .line 633
    .line 634
    .line 635
    invoke-virtual {v4, v3}, LF0/u;->e(LW0/n;)V

    .line 636
    .line 637
    .line 638
    invoke-virtual {v1}, LW0/q;->p()V

    .line 639
    .line 640
    .line 641
    goto :goto_e

    .line 642
    :catch_4
    move-exception v1

    .line 643
    goto :goto_c

    .line 644
    :catch_5
    move-exception v1

    .line 645
    goto :goto_d

    .line 646
    :goto_c
    iget-object v0, v0, LW0/l;->i:LW0/q;

    .line 647
    .line 648
    invoke-virtual {v0, v1}, LW0/q;->l(Ljava/lang/Exception;)V

    .line 649
    .line 650
    .line 651
    goto :goto_e

    .line 652
    :goto_d
    invoke-virtual {v1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 653
    .line 654
    .line 655
    move-result-object v2

    .line 656
    instance-of v2, v2, Ljava/lang/Exception;

    .line 657
    .line 658
    if-eqz v2, :cond_d

    .line 659
    .line 660
    iget-object v0, v0, LW0/l;->i:LW0/q;

    .line 661
    .line 662
    invoke-virtual {v1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 663
    .line 664
    .line 665
    move-result-object v1

    .line 666
    check-cast v1, Ljava/lang/Exception;

    .line 667
    .line 668
    invoke-virtual {v0, v1}, LW0/q;->l(Ljava/lang/Exception;)V

    .line 669
    .line 670
    .line 671
    goto :goto_e

    .line 672
    :cond_d
    iget-object v0, v0, LW0/l;->i:LW0/q;

    .line 673
    .line 674
    invoke-virtual {v0, v1}, LW0/q;->l(Ljava/lang/Exception;)V

    .line 675
    .line 676
    .line 677
    :goto_e
    return-void

    .line 678
    :pswitch_14
    iget-object v0, p0, LC0/j;->g:Ljava/lang/Object;

    .line 679
    .line 680
    check-cast v0, LW0/h;

    .line 681
    .line 682
    check-cast v0, LW0/q;

    .line 683
    .line 684
    iget-boolean v0, v0, LW0/q;->d:Z

    .line 685
    .line 686
    if-eqz v0, :cond_e

    .line 687
    .line 688
    iget-object v0, p0, LC0/j;->h:Ljava/lang/Object;

    .line 689
    .line 690
    check-cast v0, LW0/l;

    .line 691
    .line 692
    iget-object v0, v0, LW0/l;->i:LW0/q;

    .line 693
    .line 694
    invoke-virtual {v0}, LW0/q;->n()V

    .line 695
    .line 696
    .line 697
    goto :goto_11

    .line 698
    :cond_e
    :try_start_5
    iget-object v0, p0, LC0/j;->h:Ljava/lang/Object;

    .line 699
    .line 700
    check-cast v0, LW0/l;

    .line 701
    .line 702
    iget-object v0, v0, LW0/l;->h:LW0/a;

    .line 703
    .line 704
    iget-object v1, p0, LC0/j;->g:Ljava/lang/Object;

    .line 705
    .line 706
    check-cast v1, LW0/h;

    .line 707
    .line 708
    invoke-interface {v0, v1}, LW0/a;->m(LW0/h;)Ljava/lang/Object;

    .line 709
    .line 710
    .line 711
    move-result-object v0
    :try_end_5
    .catch LW0/f; {:try_start_5 .. :try_end_5} :catch_7
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_6

    .line 712
    iget-object v1, p0, LC0/j;->h:Ljava/lang/Object;

    .line 713
    .line 714
    check-cast v1, LW0/l;

    .line 715
    .line 716
    iget-object v1, v1, LW0/l;->i:LW0/q;

    .line 717
    .line 718
    invoke-virtual {v1, v0}, LW0/q;->m(Ljava/lang/Object;)V

    .line 719
    .line 720
    .line 721
    goto :goto_11

    .line 722
    :catch_6
    move-exception v0

    .line 723
    goto :goto_f

    .line 724
    :catch_7
    move-exception v0

    .line 725
    goto :goto_10

    .line 726
    :goto_f
    iget-object v1, p0, LC0/j;->h:Ljava/lang/Object;

    .line 727
    .line 728
    check-cast v1, LW0/l;

    .line 729
    .line 730
    iget-object v1, v1, LW0/l;->i:LW0/q;

    .line 731
    .line 732
    invoke-virtual {v1, v0}, LW0/q;->l(Ljava/lang/Exception;)V

    .line 733
    .line 734
    .line 735
    goto :goto_11

    .line 736
    :goto_10
    invoke-virtual {v0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 737
    .line 738
    .line 739
    move-result-object v1

    .line 740
    instance-of v1, v1, Ljava/lang/Exception;

    .line 741
    .line 742
    if-eqz v1, :cond_f

    .line 743
    .line 744
    iget-object v1, p0, LC0/j;->h:Ljava/lang/Object;

    .line 745
    .line 746
    check-cast v1, LW0/l;

    .line 747
    .line 748
    iget-object v1, v1, LW0/l;->i:LW0/q;

    .line 749
    .line 750
    invoke-virtual {v0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 751
    .line 752
    .line 753
    move-result-object v0

    .line 754
    check-cast v0, Ljava/lang/Exception;

    .line 755
    .line 756
    invoke-virtual {v1, v0}, LW0/q;->l(Ljava/lang/Exception;)V

    .line 757
    .line 758
    .line 759
    goto :goto_11

    .line 760
    :cond_f
    iget-object v1, p0, LC0/j;->h:Ljava/lang/Object;

    .line 761
    .line 762
    check-cast v1, LW0/l;

    .line 763
    .line 764
    iget-object v1, v1, LW0/l;->i:LW0/q;

    .line 765
    .line 766
    invoke-virtual {v1, v0}, LW0/q;->l(Ljava/lang/Exception;)V

    .line 767
    .line 768
    .line 769
    :goto_11
    return-void

    .line 770
    :cond_10
    :pswitch_15
    :try_start_6
    iget-object v2, p0, LC0/j;->g:Ljava/lang/Object;

    .line 771
    .line 772
    check-cast v2, Ljava/lang/Runnable;

    .line 773
    .line 774
    invoke-interface {v2}, Ljava/lang/Runnable;->run()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 775
    .line 776
    .line 777
    goto :goto_12

    .line 778
    :catchall_3
    move-exception v2

    .line 779
    sget-object v3, Lr2/j;->f:Lr2/j;

    .line 780
    .line 781
    invoke-static {v2, v3}, LI2/w;->d(Ljava/lang/Throwable;Lr2/i;)V

    .line 782
    .line 783
    .line 784
    :goto_12
    iget-object v2, p0, LC0/j;->h:Ljava/lang/Object;

    .line 785
    .line 786
    check-cast v2, LN2/i;

    .line 787
    .line 788
    invoke-virtual {v2}, LN2/i;->i()Ljava/lang/Runnable;

    .line 789
    .line 790
    .line 791
    move-result-object v3

    .line 792
    if-nez v3, :cond_11

    .line 793
    .line 794
    goto :goto_13

    .line 795
    :cond_11
    iput-object v3, p0, LC0/j;->g:Ljava/lang/Object;

    .line 796
    .line 797
    add-int/2addr v1, v0

    .line 798
    const/16 v3, 0x10

    .line 799
    .line 800
    if-lt v1, v3, :cond_10

    .line 801
    .line 802
    iget-object v0, v2, LN2/i;->h:LP2/l;

    .line 803
    .line 804
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 805
    .line 806
    .line 807
    invoke-virtual {v0, v2, p0}, LP2/l;->g(Lr2/i;Ljava/lang/Runnable;)V

    .line 808
    .line 809
    .line 810
    :goto_13
    return-void

    .line 811
    :pswitch_16
    iget-object v3, p0, LC0/j;->h:Ljava/lang/Object;

    .line 812
    .line 813
    check-cast v3, LF0/m;

    .line 814
    .line 815
    iget-object v4, v3, LF0/m;->f:Ljava/lang/Object;

    .line 816
    .line 817
    check-cast v4, LF0/d;

    .line 818
    .line 819
    iget-object v4, v4, LF0/d;->j:Ljava/util/concurrent/ConcurrentHashMap;

    .line 820
    .line 821
    iget-object v5, v3, LF0/m;->c:Ljava/lang/Object;

    .line 822
    .line 823
    check-cast v5, LF0/a;

    .line 824
    .line 825
    invoke-virtual {v4, v5}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 826
    .line 827
    .line 828
    move-result-object v4

    .line 829
    check-cast v4, LF0/k;

    .line 830
    .line 831
    if-nez v4, :cond_12

    .line 832
    .line 833
    goto :goto_14

    .line 834
    :cond_12
    iget-object v5, p0, LC0/j;->g:Ljava/lang/Object;

    .line 835
    .line 836
    check-cast v5, LD0/a;

    .line 837
    .line 838
    iget v6, v5, LD0/a;->b:I

    .line 839
    .line 840
    if-nez v6, :cond_13

    .line 841
    .line 842
    move v1, v0

    .line 843
    :cond_13
    if-eqz v1, :cond_15

    .line 844
    .line 845
    iput-boolean v0, v3, LF0/m;->a:Z

    .line 846
    .line 847
    iget-object v0, v3, LF0/m;->b:Ljava/lang/Object;

    .line 848
    .line 849
    check-cast v0, LE0/a;

    .line 850
    .line 851
    invoke-interface {v0}, LE0/a;->l()Z

    .line 852
    .line 853
    .line 854
    move-result v1

    .line 855
    if-eqz v1, :cond_14

    .line 856
    .line 857
    iget-boolean v1, v3, LF0/m;->a:Z

    .line 858
    .line 859
    if-eqz v1, :cond_16

    .line 860
    .line 861
    iget-object v1, v3, LF0/m;->d:Ljava/lang/Object;

    .line 862
    .line 863
    check-cast v1, LG0/d;

    .line 864
    .line 865
    if-eqz v1, :cond_16

    .line 866
    .line 867
    iget-object v2, v3, LF0/m;->e:Ljava/lang/Object;

    .line 868
    .line 869
    check-cast v2, Ljava/util/Set;

    .line 870
    .line 871
    invoke-interface {v0, v1, v2}, LE0/a;->e(LG0/d;Ljava/util/Set;)V

    .line 872
    .line 873
    .line 874
    goto :goto_14

    .line 875
    :cond_14
    :try_start_7
    invoke-interface {v0}, LE0/a;->g()Ljava/util/Set;

    .line 876
    .line 877
    .line 878
    move-result-object v1

    .line 879
    invoke-interface {v0, v2, v1}, LE0/a;->e(LG0/d;Ljava/util/Set;)V
    :try_end_7
    .catch Ljava/lang/SecurityException; {:try_start_7 .. :try_end_7} :catch_8

    .line 880
    .line 881
    .line 882
    goto :goto_14

    .line 883
    :catch_8
    move-exception v1

    .line 884
    const-string v3, "GoogleApiManager"

    .line 885
    .line 886
    const-string v5, "Failed to get service from broker. "

    .line 887
    .line 888
    invoke-static {v3, v5, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 889
    .line 890
    .line 891
    const-string v1, "Failed to get service from broker."

    .line 892
    .line 893
    invoke-interface {v0, v1}, LE0/a;->k(Ljava/lang/String;)V

    .line 894
    .line 895
    .line 896
    new-instance v0, LD0/a;

    .line 897
    .line 898
    const/16 v1, 0xa

    .line 899
    .line 900
    invoke-direct {v0, v1}, LD0/a;-><init>(I)V

    .line 901
    .line 902
    .line 903
    invoke-virtual {v4, v0, v2}, LF0/k;->o(LD0/a;Ljava/lang/RuntimeException;)V

    .line 904
    .line 905
    .line 906
    goto :goto_14

    .line 907
    :cond_15
    invoke-virtual {v4, v5, v2}, LF0/k;->o(LD0/a;Ljava/lang/RuntimeException;)V

    .line 908
    .line 909
    .line 910
    :cond_16
    :goto_14
    return-void

    .line 911
    :pswitch_17
    iget-object v0, p0, LC0/j;->g:Ljava/lang/Object;

    .line 912
    .line 913
    check-cast v0, LC0/m;

    .line 914
    .line 915
    iget-object v1, p0, LC0/j;->h:Ljava/lang/Object;

    .line 916
    .line 917
    check-cast v1, LC0/n;

    .line 918
    .line 919
    iget v1, v1, LC0/n;->a:I

    .line 920
    .line 921
    const-string v3, "Timing out request: "

    .line 922
    .line 923
    monitor-enter v0

    .line 924
    :try_start_8
    iget-object v4, v0, LC0/m;->e:Landroid/util/SparseArray;

    .line 925
    .line 926
    invoke-virtual {v4, v1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 927
    .line 928
    .line 929
    move-result-object v4

    .line 930
    check-cast v4, LC0/n;

    .line 931
    .line 932
    if-eqz v4, :cond_17

    .line 933
    .line 934
    new-instance v5, Ljava/lang/StringBuilder;

    .line 935
    .line 936
    invoke-direct {v5, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 937
    .line 938
    .line 939
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 940
    .line 941
    .line 942
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 943
    .line 944
    .line 945
    move-result-object v3

    .line 946
    const-string v5, "MessengerIpcClient"

    .line 947
    .line 948
    invoke-static {v5, v3}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 949
    .line 950
    .line 951
    iget-object v3, v0, LC0/m;->e:Landroid/util/SparseArray;

    .line 952
    .line 953
    invoke-virtual {v3, v1}, Landroid/util/SparseArray;->remove(I)V

    .line 954
    .line 955
    .line 956
    const-string v1, "Timed out waiting for response"

    .line 957
    .line 958
    new-instance v3, LC0/o;

    .line 959
    .line 960
    invoke-direct {v3, v1, v2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 961
    .line 962
    .line 963
    invoke-virtual {v4, v3}, LC0/n;->b(LC0/o;)V

    .line 964
    .line 965
    .line 966
    invoke-virtual {v0}, LC0/m;->c()V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 967
    .line 968
    .line 969
    :cond_17
    monitor-exit v0

    .line 970
    goto :goto_15

    .line 971
    :catchall_4
    move-exception v1

    .line 972
    goto :goto_16

    .line 973
    :goto_15
    return-void

    .line 974
    :goto_16
    :try_start_9
    monitor-exit v0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 975
    throw v1

    .line 976
    :pswitch_18
    iget-object v0, p0, LC0/j;->g:Ljava/lang/Object;

    .line 977
    .line 978
    check-cast v0, LC0/m;

    .line 979
    .line 980
    iget-object v2, p0, LC0/j;->h:Ljava/lang/Object;

    .line 981
    .line 982
    check-cast v2, Landroid/os/IBinder;

    .line 983
    .line 984
    monitor-enter v0

    .line 985
    if-nez v2, :cond_18

    .line 986
    .line 987
    :try_start_a
    const-string v2, "Null service connection"

    .line 988
    .line 989
    invoke-virtual {v0, v2, v1}, LC0/m;->a(Ljava/lang/String;I)V

    .line 990
    .line 991
    .line 992
    monitor-exit v0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    .line 993
    goto :goto_17

    .line 994
    :catchall_5
    move-exception v1

    .line 995
    goto :goto_18

    .line 996
    :cond_18
    :try_start_b
    new-instance v3, Lz1/g;

    .line 997
    .line 998
    invoke-direct {v3, v2}, Lz1/g;-><init>(Landroid/os/IBinder;)V

    .line 999
    .line 1000
    .line 1001
    iput-object v3, v0, LC0/m;->c:Lz1/g;
    :try_end_b
    .catch Landroid/os/RemoteException; {:try_start_b .. :try_end_b} :catch_9
    .catchall {:try_start_b .. :try_end_b} :catchall_5

    .line 1002
    .line 1003
    const/4 v2, 0x2

    .line 1004
    :try_start_c
    iput v2, v0, LC0/m;->a:I

    .line 1005
    .line 1006
    iget-object v2, v0, LC0/m;->f:LC0/p;

    .line 1007
    .line 1008
    iget-object v2, v2, LC0/p;->h:Ljava/lang/Object;

    .line 1009
    .line 1010
    check-cast v2, Ljava/util/concurrent/ScheduledExecutorService;

    .line 1011
    .line 1012
    new-instance v3, LC0/k;

    .line 1013
    .line 1014
    invoke-direct {v3, v0, v1}, LC0/k;-><init>(LC0/m;I)V

    .line 1015
    .line 1016
    .line 1017
    invoke-interface {v2, v3}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 1018
    .line 1019
    .line 1020
    monitor-exit v0

    .line 1021
    goto :goto_17

    .line 1022
    :catch_9
    move-exception v2

    .line 1023
    invoke-virtual {v2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 1024
    .line 1025
    .line 1026
    move-result-object v2

    .line 1027
    invoke-virtual {v0, v2, v1}, LC0/m;->a(Ljava/lang/String;I)V

    .line 1028
    .line 1029
    .line 1030
    monitor-exit v0

    .line 1031
    :goto_17
    return-void

    .line 1032
    :goto_18
    monitor-exit v0
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_5

    .line 1033
    throw v1

    .line 1034
    nop

    .line 1035
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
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

.method public toString()Ljava/lang/String;
    .locals 4

    .line 1
    iget v0, p0, LC0/j;->f:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0

    .line 11
    :pswitch_0
    iget-object v0, p0, LC0/j;->g:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v0, Ljava/lang/Runnable;

    .line 14
    .line 15
    const-string v1, "}"

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    new-instance v2, Ljava/lang/StringBuilder;

    .line 20
    .line 21
    const-string v3, "SequentialExecutorWorker{running="

    .line 22
    .line 23
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    goto :goto_1

    .line 37
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 38
    .line 39
    const-string v2, "SequentialExecutorWorker{state="

    .line 40
    .line 41
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    iget-object v2, p0, LC0/j;->h:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast v2, Lq1/j;

    .line 47
    .line 48
    iget v2, v2, Lq1/j;->h:I

    .line 49
    .line 50
    const/4 v3, 0x1

    .line 51
    if-eq v2, v3, :cond_4

    .line 52
    .line 53
    const/4 v3, 0x2

    .line 54
    if-eq v2, v3, :cond_3

    .line 55
    .line 56
    const/4 v3, 0x3

    .line 57
    if-eq v2, v3, :cond_2

    .line 58
    .line 59
    const/4 v3, 0x4

    .line 60
    if-eq v2, v3, :cond_1

    .line 61
    .line 62
    const-string v2, "null"

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_1
    const-string v2, "RUNNING"

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_2
    const-string v2, "QUEUED"

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_3
    const-string v2, "QUEUING"

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_4
    const-string v2, "IDLE"

    .line 75
    .line 76
    :goto_0
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    :goto_1
    return-object v0

    .line 87
    :pswitch_data_0
    .packed-switch 0x17
        :pswitch_0
    .end packed-switch
.end method
