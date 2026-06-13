.class public final synthetic LC0/l;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/Handler$Callback;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, LC0/l;->a:I

    iput-object p2, p0, LC0/l;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final handleMessage(Landroid/os/Message;)Z
    .locals 6

    .line 1
    iget v0, p0, LC0/l;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const-string v0, "Timeout waiting for ServiceConnection callback "

    .line 7
    .line 8
    iget v1, p1, Landroid/os/Message;->what:I

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    const/4 v3, 0x1

    .line 12
    if-eqz v1, :cond_4

    .line 13
    .line 14
    if-eq v1, v3, :cond_0

    .line 15
    .line 16
    goto/16 :goto_4

    .line 17
    .line 18
    :cond_0
    iget-object v1, p0, LC0/l;->b:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v1, LG0/y;

    .line 21
    .line 22
    iget-object v1, v1, LG0/y;->a:Ljava/util/HashMap;

    .line 23
    .line 24
    monitor-enter v1

    .line 25
    :try_start_0
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast p1, LG0/v;

    .line 28
    .line 29
    iget-object v2, p0, LC0/l;->b:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast v2, LG0/y;

    .line 32
    .line 33
    iget-object v2, v2, LG0/y;->a:Ljava/util/HashMap;

    .line 34
    .line 35
    invoke-virtual {v2, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    check-cast v2, LG0/x;

    .line 40
    .line 41
    if-eqz v2, :cond_3

    .line 42
    .line 43
    iget v4, v2, LG0/x;->b:I

    .line 44
    .line 45
    const/4 v5, 0x3

    .line 46
    if-ne v4, v5, :cond_3

    .line 47
    .line 48
    const-string v4, "GmsClientSupervisor"

    .line 49
    .line 50
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v5

    .line 54
    invoke-virtual {v0, v5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    new-instance v5, Ljava/lang/Exception;

    .line 59
    .line 60
    invoke-direct {v5}, Ljava/lang/Exception;-><init>()V

    .line 61
    .line 62
    .line 63
    invoke-static {v4, v0, v5}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 64
    .line 65
    .line 66
    iget-object v0, v2, LG0/x;->f:Landroid/content/ComponentName;

    .line 67
    .line 68
    if-nez v0, :cond_1

    .line 69
    .line 70
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 71
    .line 72
    .line 73
    const/4 v0, 0x0

    .line 74
    :cond_1
    if-nez v0, :cond_2

    .line 75
    .line 76
    new-instance v0, Landroid/content/ComponentName;

    .line 77
    .line 78
    iget-object p1, p1, LG0/v;->b:Ljava/lang/String;

    .line 79
    .line 80
    invoke-static {p1}, LG0/o;->f(Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    const-string v4, "unknown"

    .line 84
    .line 85
    invoke-direct {v0, p1, v4}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    goto :goto_0

    .line 89
    :catchall_0
    move-exception p1

    .line 90
    goto :goto_2

    .line 91
    :cond_2
    :goto_0
    invoke-virtual {v2, v0}, LG0/x;->onServiceDisconnected(Landroid/content/ComponentName;)V

    .line 92
    .line 93
    .line 94
    :cond_3
    monitor-exit v1

    .line 95
    :goto_1
    move v2, v3

    .line 96
    goto :goto_4

    .line 97
    :goto_2
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 98
    throw p1

    .line 99
    :cond_4
    iget-object v0, p0, LC0/l;->b:Ljava/lang/Object;

    .line 100
    .line 101
    check-cast v0, LG0/y;

    .line 102
    .line 103
    iget-object v0, v0, LG0/y;->a:Ljava/util/HashMap;

    .line 104
    .line 105
    monitor-enter v0

    .line 106
    :try_start_1
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 107
    .line 108
    check-cast p1, LG0/v;

    .line 109
    .line 110
    iget-object v1, p0, LC0/l;->b:Ljava/lang/Object;

    .line 111
    .line 112
    check-cast v1, LG0/y;

    .line 113
    .line 114
    iget-object v1, v1, LG0/y;->a:Ljava/util/HashMap;

    .line 115
    .line 116
    invoke-virtual {v1, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    check-cast v1, LG0/x;

    .line 121
    .line 122
    if-eqz v1, :cond_6

    .line 123
    .line 124
    iget-object v4, v1, LG0/x;->a:Ljava/util/HashMap;

    .line 125
    .line 126
    invoke-virtual {v4}, Ljava/util/HashMap;->isEmpty()Z

    .line 127
    .line 128
    .line 129
    move-result v4

    .line 130
    if-eqz v4, :cond_6

    .line 131
    .line 132
    iget-boolean v4, v1, LG0/x;->c:Z

    .line 133
    .line 134
    if-eqz v4, :cond_5

    .line 135
    .line 136
    iget-object v4, v1, LG0/x;->e:LG0/v;

    .line 137
    .line 138
    iget-object v5, v1, LG0/x;->g:LG0/y;

    .line 139
    .line 140
    iget-object v5, v5, LG0/y;->c:LO0/e;

    .line 141
    .line 142
    invoke-virtual {v5, v3, v4}, Landroid/os/Handler;->removeMessages(ILjava/lang/Object;)V

    .line 143
    .line 144
    .line 145
    iget-object v4, v1, LG0/x;->g:LG0/y;

    .line 146
    .line 147
    iget-object v5, v4, LG0/y;->d:LJ0/a;

    .line 148
    .line 149
    iget-object v4, v4, LG0/y;->b:Landroid/content/Context;

    .line 150
    .line 151
    invoke-virtual {v5, v4, v1}, LJ0/a;->b(Landroid/content/Context;Landroid/content/ServiceConnection;)V

    .line 152
    .line 153
    .line 154
    iput-boolean v2, v1, LG0/x;->c:Z

    .line 155
    .line 156
    const/4 v2, 0x2

    .line 157
    iput v2, v1, LG0/x;->b:I

    .line 158
    .line 159
    :cond_5
    iget-object v1, p0, LC0/l;->b:Ljava/lang/Object;

    .line 160
    .line 161
    check-cast v1, LG0/y;

    .line 162
    .line 163
    iget-object v1, v1, LG0/y;->a:Ljava/util/HashMap;

    .line 164
    .line 165
    invoke-virtual {v1, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    goto :goto_3

    .line 169
    :catchall_1
    move-exception p1

    .line 170
    goto :goto_5

    .line 171
    :cond_6
    :goto_3
    monitor-exit v0

    .line 172
    goto :goto_1

    .line 173
    :goto_4
    return v2

    .line 174
    :goto_5
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 175
    throw p1

    .line 176
    :pswitch_0
    const-string v0, "Received response for unknown request: "

    .line 177
    .line 178
    const-string v1, "MessengerIpcClient"

    .line 179
    .line 180
    iget v2, p1, Landroid/os/Message;->arg1:I

    .line 181
    .line 182
    const/4 v3, 0x3

    .line 183
    invoke-static {v1, v3}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 184
    .line 185
    .line 186
    move-result v1

    .line 187
    if-eqz v1, :cond_7

    .line 188
    .line 189
    new-instance v1, Ljava/lang/StringBuilder;

    .line 190
    .line 191
    const-string v3, "Received response to request: "

    .line 192
    .line 193
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 194
    .line 195
    .line 196
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 197
    .line 198
    .line 199
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object v1

    .line 203
    const-string v3, "MessengerIpcClient"

    .line 204
    .line 205
    invoke-static {v3, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 206
    .line 207
    .line 208
    :cond_7
    iget-object v1, p0, LC0/l;->b:Ljava/lang/Object;

    .line 209
    .line 210
    check-cast v1, LC0/m;

    .line 211
    .line 212
    monitor-enter v1

    .line 213
    :try_start_2
    iget-object v3, v1, LC0/m;->e:Landroid/util/SparseArray;

    .line 214
    .line 215
    invoke-virtual {v3, v2}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 216
    .line 217
    .line 218
    move-result-object v3

    .line 219
    check-cast v3, LC0/n;

    .line 220
    .line 221
    if-nez v3, :cond_8

    .line 222
    .line 223
    const-string p1, "MessengerIpcClient"

    .line 224
    .line 225
    new-instance v3, Ljava/lang/StringBuilder;

    .line 226
    .line 227
    invoke-direct {v3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 228
    .line 229
    .line 230
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 231
    .line 232
    .line 233
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    move-result-object v0

    .line 237
    invoke-static {p1, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 238
    .line 239
    .line 240
    monitor-exit v1

    .line 241
    goto :goto_6

    .line 242
    :catchall_2
    move-exception p1

    .line 243
    goto :goto_7

    .line 244
    :cond_8
    iget-object v0, v1, LC0/m;->e:Landroid/util/SparseArray;

    .line 245
    .line 246
    invoke-virtual {v0, v2}, Landroid/util/SparseArray;->remove(I)V

    .line 247
    .line 248
    .line 249
    invoke-virtual {v1}, LC0/m;->c()V

    .line 250
    .line 251
    .line 252
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 253
    invoke-virtual {p1}, Landroid/os/Message;->getData()Landroid/os/Bundle;

    .line 254
    .line 255
    .line 256
    move-result-object p1

    .line 257
    const-string v0, "unsupported"

    .line 258
    .line 259
    const/4 v1, 0x0

    .line 260
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 261
    .line 262
    .line 263
    move-result v0

    .line 264
    if-eqz v0, :cond_9

    .line 265
    .line 266
    const-string p1, "Not supported by GmsCore"

    .line 267
    .line 268
    new-instance v0, LC0/o;

    .line 269
    .line 270
    const/4 v1, 0x0

    .line 271
    invoke-direct {v0, p1, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 272
    .line 273
    .line 274
    invoke-virtual {v3, v0}, LC0/n;->b(LC0/o;)V

    .line 275
    .line 276
    .line 277
    goto :goto_6

    .line 278
    :cond_9
    iget v0, v3, LC0/n;->e:I

    .line 279
    .line 280
    packed-switch v0, :pswitch_data_1

    .line 281
    .line 282
    .line 283
    const-string v0, "data"

    .line 284
    .line 285
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 286
    .line 287
    .line 288
    move-result-object p1

    .line 289
    if-nez p1, :cond_a

    .line 290
    .line 291
    sget-object p1, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 292
    .line 293
    :cond_a
    invoke-virtual {v3, p1}, LC0/n;->c(Landroid/os/Bundle;)V

    .line 294
    .line 295
    .line 296
    goto :goto_6

    .line 297
    :pswitch_1
    const-string v0, "ack"

    .line 298
    .line 299
    const/4 v1, 0x0

    .line 300
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 301
    .line 302
    .line 303
    move-result p1

    .line 304
    const/4 v0, 0x0

    .line 305
    if-eqz p1, :cond_b

    .line 306
    .line 307
    invoke-virtual {v3, v0}, LC0/n;->c(Landroid/os/Bundle;)V

    .line 308
    .line 309
    .line 310
    goto :goto_6

    .line 311
    :cond_b
    new-instance p1, LC0/o;

    .line 312
    .line 313
    const-string v1, "Invalid response to one way request"

    .line 314
    .line 315
    invoke-direct {p1, v1, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 316
    .line 317
    .line 318
    invoke-virtual {v3, p1}, LC0/n;->b(LC0/o;)V

    .line 319
    .line 320
    .line 321
    :goto_6
    const/4 p1, 0x1

    .line 322
    return p1

    .line 323
    :goto_7
    :try_start_3
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 324
    throw p1

    .line 325
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch

    .line 326
    .line 327
    .line 328
    .line 329
    .line 330
    .line 331
    :pswitch_data_1
    .packed-switch 0x0
        :pswitch_1
    .end packed-switch
.end method
