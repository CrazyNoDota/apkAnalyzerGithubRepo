.class public final synthetic LR1/t;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic f:I

.field public final synthetic g:Ljava/lang/Object;

.field public final synthetic h:Ljava/lang/Object;

.field public final synthetic i:J

.field public final synthetic j:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LC0/d;LV1/e;LC/k;J)V
    .locals 1

    .line 1
    const/4 v0, 0x2

    iput v0, p0, LR1/t;->f:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR1/t;->g:Ljava/lang/Object;

    iput-object p2, p0, LR1/t;->h:Ljava/lang/Object;

    iput-object p3, p0, LR1/t;->j:Ljava/lang/Object;

    iput-wide p4, p0, LR1/t;->i:J

    return-void
.end method

.method public synthetic constructor <init>(LR1/u;LR1/z;JLandroid/view/KeyEvent;I)V
    .locals 0

    .line 2
    iput p6, p0, LR1/t;->f:I

    iput-object p1, p0, LR1/t;->g:Ljava/lang/Object;

    iput-object p2, p0, LR1/t;->h:Ljava/lang/Object;

    iput-wide p3, p0, LR1/t;->i:J

    iput-object p5, p0, LR1/t;->j:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 11

    .line 1
    iget v0, p0, LR1/t;->f:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LR1/t;->g:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, LC0/d;

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    iget-object v1, p0, LR1/t;->h:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v1, LV1/e;

    .line 16
    .line 17
    iget-object v1, v1, LV1/e;->d:LI1/v;

    .line 18
    .line 19
    iget-object v1, v1, LI1/v;->c:Ljava/lang/Object;

    .line 20
    .line 21
    move-object v3, v1

    .line 22
    check-cast v3, Ljava/lang/String;

    .line 23
    .line 24
    sget-object v1, LM0/a;->e:Landroid/content/Context;

    .line 25
    .line 26
    invoke-virtual {v1}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    .line 27
    .line 28
    .line 29
    move-result-object v6

    .line 30
    iget-object v1, v0, LC0/d;->h:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast v1, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 33
    .line 34
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-nez v1, :cond_2

    .line 39
    .line 40
    iget-object v1, p0, LR1/t;->j:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast v1, LC/k;

    .line 43
    .line 44
    const-string v2, "FLTFireBGExecutor"

    .line 45
    .line 46
    if-eqz v1, :cond_0

    .line 47
    .line 48
    new-instance v4, Ljava/lang/StringBuilder;

    .line 49
    .line 50
    const-string v5, "Creating background FlutterEngine instance, with args: "

    .line 51
    .line 52
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v1}, LC/k;->C()[Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v5

    .line 59
    invoke-static {v5}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v5

    .line 63
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v4

    .line 70
    invoke-static {v2, v4}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 71
    .line 72
    .line 73
    new-instance v2, LS1/c;

    .line 74
    .line 75
    sget-object v4, LM0/a;->e:Landroid/content/Context;

    .line 76
    .line 77
    invoke-virtual {v1}, LC/k;->C()[Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    invoke-direct {v2, v4, v1}, LS1/c;-><init>(Landroid/content/Context;[Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    iput-object v2, v0, LC0/d;->i:Ljava/lang/Object;

    .line 85
    .line 86
    goto :goto_0

    .line 87
    :cond_0
    const-string v1, "Creating background FlutterEngine instance."

    .line 88
    .line 89
    invoke-static {v2, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 90
    .line 91
    .line 92
    new-instance v1, LS1/c;

    .line 93
    .line 94
    sget-object v2, LM0/a;->e:Landroid/content/Context;

    .line 95
    .line 96
    const/4 v4, 0x0

    .line 97
    invoke-direct {v1, v2, v4}, LS1/c;-><init>(Landroid/content/Context;[Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    iput-object v1, v0, LC0/d;->i:Ljava/lang/Object;

    .line 101
    .line 102
    :goto_0
    iget-wide v1, p0, LR1/t;->i:J

    .line 103
    .line 104
    invoke-static {v1, v2}, Lio/flutter/view/FlutterCallbackInformation;->lookupCallbackInformation(J)Lio/flutter/view/FlutterCallbackInformation;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    iget-object v2, v0, LC0/d;->i:Ljava/lang/Object;

    .line 109
    .line 110
    check-cast v2, LS1/c;

    .line 111
    .line 112
    iget-object v10, v2, LS1/c;->c:LT1/b;

    .line 113
    .line 114
    new-instance v2, LC0/d;

    .line 115
    .line 116
    const-string v4, "plugins.flutter.io/firebase_messaging_background"

    .line 117
    .line 118
    invoke-direct {v2, v10, v4}, LC0/d;-><init>(Lb2/g;Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    iput-object v2, v0, LC0/d;->g:Ljava/lang/Object;

    .line 122
    .line 123
    invoke-virtual {v2, v0}, LC0/d;->P(Lb2/m;)V

    .line 124
    .line 125
    .line 126
    new-instance v0, Lz1/g;

    .line 127
    .line 128
    invoke-direct {v0, v6, v3, v1}, Lz1/g;-><init>(Landroid/content/res/AssetManager;Ljava/lang/String;Lio/flutter/view/FlutterCallbackInformation;)V

    .line 129
    .line 130
    .line 131
    iget-boolean v2, v10, LT1/b;->k:Z

    .line 132
    .line 133
    if-eqz v2, :cond_1

    .line 134
    .line 135
    const-string v0, "DartExecutor"

    .line 136
    .line 137
    const-string v1, "Attempted to run a DartExecutor that is already running."

    .line 138
    .line 139
    invoke-static {v0, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 140
    .line 141
    .line 142
    goto :goto_2

    .line 143
    :cond_1
    const-string v2, "DartExecutor#executeDartCallback"

    .line 144
    .line 145
    invoke-static {v2}, Ln2/a;->b(Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    :try_start_0
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    iget-object v2, v10, LT1/b;->f:Lio/flutter/embedding/engine/FlutterJNI;

    .line 152
    .line 153
    iget-object v4, v1, Lio/flutter/view/FlutterCallbackInformation;->callbackName:Ljava/lang/String;

    .line 154
    .line 155
    iget-object v5, v1, Lio/flutter/view/FlutterCallbackInformation;->callbackLibraryPath:Ljava/lang/String;

    .line 156
    .line 157
    iget-wide v8, v10, LT1/b;->h:J

    .line 158
    .line 159
    const/4 v7, 0x0

    .line 160
    invoke-virtual/range {v2 .. v9}, Lio/flutter/embedding/engine/FlutterJNI;->runBundleAndSnapshotFromLibrary(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/content/res/AssetManager;Ljava/util/List;J)V

    .line 161
    .line 162
    .line 163
    const/4 v0, 0x1

    .line 164
    iput-boolean v0, v10, LT1/b;->k:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 165
    .line 166
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 167
    .line 168
    .line 169
    goto :goto_2

    .line 170
    :catchall_0
    move-exception v0

    .line 171
    :try_start_1
    invoke-static {}, Landroid/os/Trace;->endSection()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 172
    .line 173
    .line 174
    goto :goto_1

    .line 175
    :catchall_1
    move-exception v1

    .line 176
    invoke-virtual {v0, v1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 177
    .line 178
    .line 179
    :goto_1
    throw v0

    .line 180
    :cond_2
    :goto_2
    return-void

    .line 181
    :pswitch_0
    iget-object v0, p0, LR1/t;->g:Ljava/lang/Object;

    .line 182
    .line 183
    move-object v1, v0

    .line 184
    check-cast v1, LR1/u;

    .line 185
    .line 186
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 187
    .line 188
    .line 189
    iget-object v0, p0, LR1/t;->h:Ljava/lang/Object;

    .line 190
    .line 191
    check-cast v0, LR1/z;

    .line 192
    .line 193
    iget-wide v2, v0, LR1/z;->b:J

    .line 194
    .line 195
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 196
    .line 197
    .line 198
    move-result-object v3

    .line 199
    iget-wide v4, p0, LR1/t;->i:J

    .line 200
    .line 201
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 202
    .line 203
    .line 204
    move-result-object v4

    .line 205
    iget-object v0, p0, LR1/t;->j:Ljava/lang/Object;

    .line 206
    .line 207
    check-cast v0, Landroid/view/KeyEvent;

    .line 208
    .line 209
    invoke-virtual {v0}, Landroid/view/KeyEvent;->getEventTime()J

    .line 210
    .line 211
    .line 212
    move-result-wide v5

    .line 213
    const/4 v2, 0x0

    .line 214
    invoke-virtual/range {v1 .. v6}, LR1/u;->c(ZLjava/lang/Long;Ljava/lang/Long;J)V

    .line 215
    .line 216
    .line 217
    return-void

    .line 218
    :pswitch_1
    iget-object v0, p0, LR1/t;->g:Ljava/lang/Object;

    .line 219
    .line 220
    move-object v1, v0

    .line 221
    check-cast v1, LR1/u;

    .line 222
    .line 223
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 224
    .line 225
    .line 226
    iget-object v0, p0, LR1/t;->h:Ljava/lang/Object;

    .line 227
    .line 228
    check-cast v0, LR1/z;

    .line 229
    .line 230
    iget-wide v2, v0, LR1/z;->b:J

    .line 231
    .line 232
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 233
    .line 234
    .line 235
    move-result-object v3

    .line 236
    iget-wide v4, p0, LR1/t;->i:J

    .line 237
    .line 238
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 239
    .line 240
    .line 241
    move-result-object v4

    .line 242
    iget-object v0, p0, LR1/t;->j:Ljava/lang/Object;

    .line 243
    .line 244
    check-cast v0, Landroid/view/KeyEvent;

    .line 245
    .line 246
    invoke-virtual {v0}, Landroid/view/KeyEvent;->getEventTime()J

    .line 247
    .line 248
    .line 249
    move-result-wide v5

    .line 250
    const/4 v2, 0x0

    .line 251
    invoke-virtual/range {v1 .. v6}, LR1/u;->c(ZLjava/lang/Long;Ljava/lang/Long;J)V

    .line 252
    .line 253
    .line 254
    return-void

    .line 255
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
