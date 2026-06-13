.class public final Lh2/h;
.super Landroid/os/AsyncTask;
.source "SourceFile"


# instance fields
.field public final synthetic a:Lio/flutter/plugins/firebase/messaging/a;


# direct methods
.method public constructor <init>(Lio/flutter/plugins/firebase/messaging/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lh2/h;->a:Lio/flutter/plugins/firebase/messaging/a;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/os/AsyncTask;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final doInBackground([Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    check-cast p1, [Ljava/lang/Void;

    .line 2
    .line 3
    :goto_0
    iget-object p1, p0, Lh2/h;->a:Lio/flutter/plugins/firebase/messaging/a;

    .line 4
    .line 5
    iget-object v0, p1, Lio/flutter/plugins/firebase/messaging/a;->f:Lh2/m;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v2, 0x0

    .line 9
    if-eqz v0, :cond_2

    .line 10
    .line 11
    iget-object v3, v0, Lh2/m;->b:Ljava/lang/Object;

    .line 12
    .line 13
    monitor-enter v3

    .line 14
    :try_start_0
    iget-object v4, v0, Lh2/m;->c:Landroid/app/job/JobParameters;

    .line 15
    .line 16
    if-nez v4, :cond_1

    .line 17
    .line 18
    monitor-exit v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    :cond_0
    :goto_1
    move-object v3, v2

    .line 20
    goto :goto_2

    .line 21
    :catchall_0
    move-exception p1

    .line 22
    goto :goto_3

    .line 23
    :cond_1
    :try_start_1
    invoke-static {v4}, LC/d;->f(Landroid/app/job/JobParameters;)Landroid/app/job/JobWorkItem;

    .line 24
    .line 25
    .line 26
    move-result-object v4
    :try_end_1
    .catch Ljava/lang/SecurityException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 27
    :try_start_2
    monitor-exit v3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 28
    if-eqz v4, :cond_0

    .line 29
    .line 30
    invoke-static {v4}, LC/d;->h(Landroid/app/job/JobWorkItem;)Landroid/content/Intent;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    iget-object v5, v0, Lh2/m;->a:Lio/flutter/plugins/firebase/messaging/a;

    .line 35
    .line 36
    invoke-virtual {v5}, Landroid/content/Context;->getClassLoader()Ljava/lang/ClassLoader;

    .line 37
    .line 38
    .line 39
    move-result-object v5

    .line 40
    invoke-virtual {v3, v5}, Landroid/content/Intent;->setExtrasClassLoader(Ljava/lang/ClassLoader;)V

    .line 41
    .line 42
    .line 43
    new-instance v3, Lh2/l;

    .line 44
    .line 45
    invoke-direct {v3, v0, v4}, Lh2/l;-><init>(Lh2/m;Landroid/app/job/JobWorkItem;)V

    .line 46
    .line 47
    .line 48
    goto :goto_2

    .line 49
    :catch_0
    move-exception v0

    .line 50
    :try_start_3
    const-string v4, "JobServiceEngineImpl"

    .line 51
    .line 52
    const-string v5, "Failed to run mParams.dequeueWork()!"

    .line 53
    .line 54
    invoke-static {v4, v5, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 55
    .line 56
    .line 57
    monitor-exit v3

    .line 58
    goto :goto_1

    .line 59
    :goto_2
    if-eqz v3, :cond_2

    .line 60
    .line 61
    goto :goto_4

    .line 62
    :goto_3
    monitor-exit v3
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 63
    throw p1

    .line 64
    :cond_2
    iget-object v0, p1, Lio/flutter/plugins/firebase/messaging/a;->j:Ljava/util/ArrayList;

    .line 65
    .line 66
    monitor-enter v0

    .line 67
    :try_start_4
    iget-object v3, p1, Lio/flutter/plugins/firebase/messaging/a;->j:Ljava/util/ArrayList;

    .line 68
    .line 69
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 70
    .line 71
    .line 72
    move-result v3

    .line 73
    if-lez v3, :cond_3

    .line 74
    .line 75
    iget-object p1, p1, Lio/flutter/plugins/firebase/messaging/a;->j:Ljava/util/ArrayList;

    .line 76
    .line 77
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    move-object v3, p1

    .line 82
    check-cast v3, Lh2/k;

    .line 83
    .line 84
    monitor-exit v0

    .line 85
    goto :goto_4

    .line 86
    :catchall_1
    move-exception p1

    .line 87
    goto/16 :goto_7

    .line 88
    .line 89
    :cond_3
    monitor-exit v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 90
    move-object v3, v2

    .line 91
    :goto_4
    if-eqz v3, :cond_6

    .line 92
    .line 93
    iget-object p1, p0, Lh2/h;->a:Lio/flutter/plugins/firebase/messaging/a;

    .line 94
    .line 95
    invoke-interface {v3}, Lh2/k;->getIntent()Landroid/content/Intent;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    check-cast p1, Lio/flutter/plugins/firebase/messaging/FlutterFirebaseMessagingBackgroundService;

    .line 100
    .line 101
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 102
    .line 103
    .line 104
    sget-object v2, Lio/flutter/plugins/firebase/messaging/FlutterFirebaseMessagingBackgroundService;->n:LC0/d;

    .line 105
    .line 106
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 107
    .line 108
    .line 109
    sget-object v2, LM0/a;->e:Landroid/content/Context;

    .line 110
    .line 111
    const-string v4, "io.flutter.firebase.messaging.callback"

    .line 112
    .line 113
    invoke-virtual {v2, v4, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 114
    .line 115
    .line 116
    move-result-object v1

    .line 117
    const-string v2, "callback_handle"

    .line 118
    .line 119
    const-wide/16 v4, 0x0

    .line 120
    .line 121
    invoke-interface {v1, v2, v4, v5}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    .line 122
    .line 123
    .line 124
    move-result-wide v1

    .line 125
    cmp-long v1, v1, v4

    .line 126
    .line 127
    if-eqz v1, :cond_5

    .line 128
    .line 129
    sget-object v1, Lio/flutter/plugins/firebase/messaging/FlutterFirebaseMessagingBackgroundService;->m:Ljava/util/List;

    .line 130
    .line 131
    monitor-enter v1

    .line 132
    :try_start_5
    sget-object v2, Lio/flutter/plugins/firebase/messaging/FlutterFirebaseMessagingBackgroundService;->n:LC0/d;

    .line 133
    .line 134
    iget-object v2, v2, LC0/d;->h:Ljava/lang/Object;

    .line 135
    .line 136
    check-cast v2, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 137
    .line 138
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 139
    .line 140
    .line 141
    move-result v2

    .line 142
    if-nez v2, :cond_4

    .line 143
    .line 144
    const-string p1, "FLTFireMsgService"

    .line 145
    .line 146
    const-string v2, "Service has not yet started, messages will be queued."

    .line 147
    .line 148
    invoke-static {p1, v2}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 149
    .line 150
    .line 151
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 152
    .line 153
    .line 154
    monitor-exit v1

    .line 155
    goto :goto_6

    .line 156
    :catchall_2
    move-exception p1

    .line 157
    goto :goto_5

    .line 158
    :cond_4
    monitor-exit v1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 159
    new-instance v1, Ljava/util/concurrent/CountDownLatch;

    .line 160
    .line 161
    const/4 v2, 0x1

    .line 162
    invoke-direct {v1, v2}, Ljava/util/concurrent/CountDownLatch;-><init>(I)V

    .line 163
    .line 164
    .line 165
    new-instance v2, Landroid/os/Handler;

    .line 166
    .line 167
    invoke-virtual {p1}, Landroid/content/Context;->getMainLooper()Landroid/os/Looper;

    .line 168
    .line 169
    .line 170
    move-result-object p1

    .line 171
    invoke-direct {v2, p1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 172
    .line 173
    .line 174
    new-instance p1, LI1/m;

    .line 175
    .line 176
    invoke-direct {p1, v0, v1}, LI1/m;-><init>(Landroid/content/Intent;Ljava/util/concurrent/CountDownLatch;)V

    .line 177
    .line 178
    .line 179
    invoke-virtual {v2, p1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 180
    .line 181
    .line 182
    :try_start_6
    invoke-virtual {v1}, Ljava/util/concurrent/CountDownLatch;->await()V
    :try_end_6
    .catch Ljava/lang/InterruptedException; {:try_start_6 .. :try_end_6} :catch_1

    .line 183
    .line 184
    .line 185
    goto :goto_6

    .line 186
    :catch_1
    move-exception p1

    .line 187
    const-string v0, "FLTFireMsgService"

    .line 188
    .line 189
    const-string v1, "Exception waiting to execute Dart callback"

    .line 190
    .line 191
    invoke-static {v0, v1, p1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 192
    .line 193
    .line 194
    goto :goto_6

    .line 195
    :goto_5
    :try_start_7
    monitor-exit v1
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 196
    throw p1

    .line 197
    :cond_5
    const-string p1, "FLTFireMsgService"

    .line 198
    .line 199
    const-string v0, "A background message could not be handled in Dart as no onBackgroundMessage handler has been registered."

    .line 200
    .line 201
    invoke-static {p1, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 202
    .line 203
    .line 204
    :goto_6
    invoke-interface {v3}, Lh2/k;->a()V

    .line 205
    .line 206
    .line 207
    goto/16 :goto_0

    .line 208
    .line 209
    :cond_6
    return-object v2

    .line 210
    :goto_7
    :try_start_8
    monitor-exit v0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_1

    .line 211
    throw p1
.end method

.method public final onCancelled(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Void;

    .line 2
    .line 3
    iget-object p1, p0, Lh2/h;->a:Lio/flutter/plugins/firebase/messaging/a;

    .line 4
    .line 5
    invoke-virtual {p1}, Lio/flutter/plugins/firebase/messaging/a;->c()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final onPostExecute(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Void;

    .line 2
    .line 3
    iget-object p1, p0, Lh2/h;->a:Lio/flutter/plugins/firebase/messaging/a;

    .line 4
    .line 5
    invoke-virtual {p1}, Lio/flutter/plugins/firebase/messaging/a;->c()V

    .line 6
    .line 7
    .line 8
    return-void
.end method
