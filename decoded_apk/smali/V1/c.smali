.class public final LV1/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LV1/e;Landroid/content/Context;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LV1/c;->a:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/c;->c:Ljava/lang/Object;

    iput-object p2, p0, LV1/c;->b:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lm0/d;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p3, p0, LV1/c;->a:I

    iput-object p1, p0, LV1/c;->b:Ljava/lang/Object;

    iput-object p2, p0, LV1/c;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 16

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const/4 v2, 0x0

    .line 4
    const/16 v0, 0x77

    .line 5
    .line 6
    const/4 v3, 0x0

    .line 7
    iget v4, v1, LV1/c;->a:I

    .line 8
    .line 9
    packed-switch v4, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    iget-object v2, v1, LV1/c;->b:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v2, Lm0/d;

    .line 15
    .line 16
    iget-object v4, v1, LV1/c;->c:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v4, LI1/q;

    .line 19
    .line 20
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    const/16 v5, 0x46

    .line 24
    .line 25
    :try_start_0
    iget-object v6, v2, Lm0/d;->a:Ljava/lang/Object;

    .line 26
    .line 27
    monitor-enter v6
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 28
    :try_start_1
    iget-object v7, v2, Lm0/d;->h:Lcom/google/android/gms/internal/play_billing/d;

    .line 29
    .line 30
    monitor-exit v6
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 31
    if-nez v7, :cond_0

    .line 32
    .line 33
    :try_start_2
    sget-object v6, Lm0/H;->k:Lm0/h;

    .line 34
    .line 35
    invoke-virtual {v2, v4, v6, v0, v3}, Lm0/d;->C(LI1/q;Lm0/h;ILjava/lang/Exception;)V

    .line 36
    .line 37
    .line 38
    goto :goto_2

    .line 39
    :catch_0
    move-exception v0

    .line 40
    goto :goto_0

    .line 41
    :catch_1
    move-exception v0

    .line 42
    goto :goto_1

    .line 43
    :cond_0
    iget-object v0, v2, Lm0/d;->f:Landroid/content/Context;

    .line 44
    .line 45
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    iget-object v6, v2, Lm0/d;->c:Ljava/lang/String;

    .line 50
    .line 51
    iget-object v8, v2, Lm0/d;->E:Ljava/lang/Long;

    .line 52
    .line 53
    invoke-virtual {v8}, Ljava/lang/Long;->longValue()J

    .line 54
    .line 55
    .line 56
    move-result-wide v8

    .line 57
    sget v10, Lcom/google/android/gms/internal/play_billing/q0;->a:I

    .line 58
    .line 59
    new-instance v10, Landroid/os/Bundle;

    .line 60
    .line 61
    invoke-direct {v10}, Landroid/os/Bundle;-><init>()V

    .line 62
    .line 63
    .line 64
    invoke-static {v10, v6, v8, v9}, Lcom/google/android/gms/internal/play_billing/q0;->b(Landroid/os/Bundle;Ljava/lang/String;J)V

    .line 65
    .line 66
    .line 67
    new-instance v6, Lm0/u;

    .line 68
    .line 69
    iget-object v8, v2, Lm0/d;->g:Lb2/a;

    .line 70
    .line 71
    iget v9, v2, Lm0/d;->l:I

    .line 72
    .line 73
    invoke-direct {v6, v4, v8, v9}, Lm0/u;-><init>(LI1/q;Lb2/a;I)V

    .line 74
    .line 75
    .line 76
    check-cast v7, Lcom/google/android/gms/internal/play_billing/b;

    .line 77
    .line 78
    invoke-virtual {v7, v0, v10, v6}, Lcom/google/android/gms/internal/play_billing/b;->m(Ljava/lang/String;Landroid/os/Bundle;Lm0/u;)V
    :try_end_2
    .catch Landroid/os/DeadObjectException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 79
    .line 80
    .line 81
    goto :goto_2

    .line 82
    :catchall_0
    move-exception v0

    .line 83
    :try_start_3
    monitor-exit v6
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 84
    :try_start_4
    throw v0
    :try_end_4
    .catch Landroid/os/DeadObjectException; {:try_start_4 .. :try_end_4} :catch_1
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 85
    :goto_0
    sget-object v6, Lm0/H;->i:Lm0/h;

    .line 86
    .line 87
    invoke-virtual {v2, v4, v6, v5, v0}, Lm0/d;->C(LI1/q;Lm0/h;ILjava/lang/Exception;)V

    .line 88
    .line 89
    .line 90
    goto :goto_2

    .line 91
    :goto_1
    sget-object v6, Lm0/H;->k:Lm0/h;

    .line 92
    .line 93
    invoke-virtual {v2, v4, v6, v5, v0}, Lm0/d;->C(LI1/q;Lm0/h;ILjava/lang/Exception;)V

    .line 94
    .line 95
    .line 96
    :goto_2
    return-object v3

    .line 97
    :pswitch_0
    iget-object v4, v1, LV1/c;->b:Ljava/lang/Object;

    .line 98
    .line 99
    check-cast v4, Lm0/d;

    .line 100
    .line 101
    iget-object v5, v1, LV1/c;->c:Ljava/lang/Object;

    .line 102
    .line 103
    check-cast v5, LI1/q;

    .line 104
    .line 105
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 106
    .line 107
    .line 108
    const/16 v6, 0x3e

    .line 109
    .line 110
    :try_start_5
    iget-object v7, v4, Lm0/d;->a:Ljava/lang/Object;

    .line 111
    .line 112
    monitor-enter v7
    :try_end_5
    .catch Landroid/os/DeadObjectException; {:try_start_5 .. :try_end_5} :catch_3
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_2

    .line 113
    :try_start_6
    iget-object v8, v4, Lm0/d;->h:Lcom/google/android/gms/internal/play_billing/d;

    .line 114
    .line 115
    monitor-exit v7
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 116
    if-nez v8, :cond_1

    .line 117
    .line 118
    :try_start_7
    sget-object v2, Lm0/H;->k:Lm0/h;

    .line 119
    .line 120
    invoke-virtual {v4, v5, v2, v0, v3}, Lm0/d;->F(LI1/q;Lm0/h;ILjava/lang/Exception;)V

    .line 121
    .line 122
    .line 123
    goto :goto_5

    .line 124
    :catch_2
    move-exception v0

    .line 125
    goto :goto_3

    .line 126
    :catch_3
    move-exception v0

    .line 127
    goto :goto_4

    .line 128
    :cond_1
    iget-object v0, v4, Lm0/d;->f:Landroid/content/Context;

    .line 129
    .line 130
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    iget-object v7, v4, Lm0/d;->c:Ljava/lang/String;

    .line 135
    .line 136
    iget-object v9, v4, Lm0/d;->E:Ljava/lang/Long;

    .line 137
    .line 138
    invoke-virtual {v9}, Ljava/lang/Long;->longValue()J

    .line 139
    .line 140
    .line 141
    move-result-wide v9

    .line 142
    new-instance v11, Landroid/os/Bundle;

    .line 143
    .line 144
    invoke-direct {v11}, Landroid/os/Bundle;-><init>()V

    .line 145
    .line 146
    .line 147
    invoke-static {v11, v7, v9, v10}, Lcom/google/android/gms/internal/play_billing/q0;->b(Landroid/os/Bundle;Ljava/lang/String;J)V

    .line 148
    .line 149
    .line 150
    new-instance v7, Lm0/u;

    .line 151
    .line 152
    iget-object v9, v4, Lm0/d;->g:Lb2/a;

    .line 153
    .line 154
    iget v10, v4, Lm0/d;->l:I

    .line 155
    .line 156
    invoke-direct {v7, v5, v9, v10, v2}, Lm0/u;-><init>(LI1/q;Lb2/a;IB)V

    .line 157
    .line 158
    .line 159
    check-cast v8, Lcom/google/android/gms/internal/play_billing/b;

    .line 160
    .line 161
    invoke-virtual {v8, v0, v11, v7}, Lcom/google/android/gms/internal/play_billing/b;->o(Ljava/lang/String;Landroid/os/Bundle;Lm0/u;)V
    :try_end_7
    .catch Landroid/os/DeadObjectException; {:try_start_7 .. :try_end_7} :catch_3
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_2

    .line 162
    .line 163
    .line 164
    goto :goto_5

    .line 165
    :catchall_1
    move-exception v0

    .line 166
    :try_start_8
    monitor-exit v7
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_1

    .line 167
    :try_start_9
    throw v0
    :try_end_9
    .catch Landroid/os/DeadObjectException; {:try_start_9 .. :try_end_9} :catch_3
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_2

    .line 168
    :goto_3
    sget-object v2, Lm0/H;->i:Lm0/h;

    .line 169
    .line 170
    invoke-virtual {v4, v5, v2, v6, v0}, Lm0/d;->F(LI1/q;Lm0/h;ILjava/lang/Exception;)V

    .line 171
    .line 172
    .line 173
    goto :goto_5

    .line 174
    :goto_4
    sget-object v2, Lm0/H;->k:Lm0/h;

    .line 175
    .line 176
    invoke-virtual {v4, v5, v2, v6, v0}, Lm0/d;->F(LI1/q;Lm0/h;ILjava/lang/Exception;)V

    .line 177
    .line 178
    .line 179
    :goto_5
    return-object v3

    .line 180
    :pswitch_1
    iget-object v4, v1, LV1/c;->b:Ljava/lang/Object;

    .line 181
    .line 182
    check-cast v4, Lm0/d;

    .line 183
    .line 184
    iget-object v5, v1, LV1/c;->c:Ljava/lang/Object;

    .line 185
    .line 186
    check-cast v5, LI1/q;

    .line 187
    .line 188
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 189
    .line 190
    .line 191
    const/16 v6, 0x45

    .line 192
    .line 193
    :try_start_a
    iget-object v7, v4, Lm0/d;->a:Ljava/lang/Object;

    .line 194
    .line 195
    monitor-enter v7
    :try_end_a
    .catch Landroid/os/DeadObjectException; {:try_start_a .. :try_end_a} :catch_5
    .catch Ljava/lang/Exception; {:try_start_a .. :try_end_a} :catch_4

    .line 196
    :try_start_b
    iget-object v8, v4, Lm0/d;->h:Lcom/google/android/gms/internal/play_billing/d;

    .line 197
    .line 198
    monitor-exit v7
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_2

    .line 199
    if-nez v8, :cond_2

    .line 200
    .line 201
    :try_start_c
    sget-object v2, Lm0/H;->k:Lm0/h;

    .line 202
    .line 203
    invoke-virtual {v4, v5, v2, v0, v3}, Lm0/d;->A(LI1/q;Lm0/h;ILjava/lang/Exception;)V

    .line 204
    .line 205
    .line 206
    goto :goto_8

    .line 207
    :catch_4
    move-exception v0

    .line 208
    goto :goto_6

    .line 209
    :catch_5
    move-exception v0

    .line 210
    goto :goto_7

    .line 211
    :cond_2
    iget-object v0, v4, Lm0/d;->f:Landroid/content/Context;

    .line 212
    .line 213
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 214
    .line 215
    .line 216
    move-result-object v0

    .line 217
    iget-object v7, v4, Lm0/d;->c:Ljava/lang/String;

    .line 218
    .line 219
    iget-object v9, v4, Lm0/d;->E:Ljava/lang/Long;

    .line 220
    .line 221
    invoke-virtual {v9}, Ljava/lang/Long;->longValue()J

    .line 222
    .line 223
    .line 224
    move-result-wide v9

    .line 225
    sget v11, Lcom/google/android/gms/internal/play_billing/q0;->a:I

    .line 226
    .line 227
    new-instance v11, Landroid/os/Bundle;

    .line 228
    .line 229
    invoke-direct {v11}, Landroid/os/Bundle;-><init>()V

    .line 230
    .line 231
    .line 232
    invoke-static {v11, v7, v9, v10}, Lcom/google/android/gms/internal/play_billing/q0;->b(Landroid/os/Bundle;Ljava/lang/String;J)V

    .line 233
    .line 234
    .line 235
    new-instance v7, Lm0/u;

    .line 236
    .line 237
    iget-object v9, v4, Lm0/d;->g:Lb2/a;

    .line 238
    .line 239
    iget v10, v4, Lm0/d;->l:I

    .line 240
    .line 241
    invoke-direct {v7, v5, v9, v10, v2}, Lm0/u;-><init>(LI1/q;Lb2/a;IC)V

    .line 242
    .line 243
    .line 244
    check-cast v8, Lcom/google/android/gms/internal/play_billing/b;

    .line 245
    .line 246
    invoke-virtual {v8, v0, v11, v7}, Lcom/google/android/gms/internal/play_billing/b;->p(Ljava/lang/String;Landroid/os/Bundle;Lm0/u;)V
    :try_end_c
    .catch Landroid/os/DeadObjectException; {:try_start_c .. :try_end_c} :catch_5
    .catch Ljava/lang/Exception; {:try_start_c .. :try_end_c} :catch_4

    .line 247
    .line 248
    .line 249
    goto :goto_8

    .line 250
    :catchall_2
    move-exception v0

    .line 251
    :try_start_d
    monitor-exit v7
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_2

    .line 252
    :try_start_e
    throw v0
    :try_end_e
    .catch Landroid/os/DeadObjectException; {:try_start_e .. :try_end_e} :catch_5
    .catch Ljava/lang/Exception; {:try_start_e .. :try_end_e} :catch_4

    .line 253
    :goto_6
    sget-object v2, Lm0/H;->i:Lm0/h;

    .line 254
    .line 255
    invoke-virtual {v4, v5, v2, v6, v0}, Lm0/d;->A(LI1/q;Lm0/h;ILjava/lang/Exception;)V

    .line 256
    .line 257
    .line 258
    goto :goto_8

    .line 259
    :goto_7
    sget-object v2, Lm0/H;->k:Lm0/h;

    .line 260
    .line 261
    invoke-virtual {v4, v5, v2, v6, v0}, Lm0/d;->A(LI1/q;Lm0/h;ILjava/lang/Exception;)V

    .line 262
    .line 263
    .line 264
    :goto_8
    return-object v3

    .line 265
    :pswitch_2
    iget-object v0, v1, LV1/c;->c:Ljava/lang/Object;

    .line 266
    .line 267
    move-object v3, v0

    .line 268
    check-cast v3, LV1/e;

    .line 269
    .line 270
    iget-object v0, v1, LV1/c;->b:Ljava/lang/Object;

    .line 271
    .line 272
    move-object v4, v0

    .line 273
    check-cast v4, Landroid/content/Context;

    .line 274
    .line 275
    const-string v0, "FlutterLoader initTask"

    .line 276
    .line 277
    invoke-static {v0}, Ln2/a;->b(Ljava/lang/String;)V

    .line 278
    .line 279
    .line 280
    :try_start_f
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_3

    .line 281
    .line 282
    .line 283
    iget-object v0, v3, LV1/e;->e:Lio/flutter/embedding/engine/FlutterJNI;

    .line 284
    .line 285
    :try_start_10
    invoke-virtual {v0, v4}, Lio/flutter/embedding/engine/FlutterJNI;->loadLibrary(Landroid/content/Context;)V
    :try_end_10
    .catch Ljava/lang/UnsatisfiedLinkError; {:try_start_10 .. :try_end_10} :catch_6
    .catchall {:try_start_10 .. :try_end_10} :catchall_3

    .line 286
    .line 287
    .line 288
    :try_start_11
    invoke-virtual {v0}, Lio/flutter/embedding/engine/FlutterJNI;->updateRefreshRate()V

    .line 289
    .line 290
    .line 291
    iget-object v0, v3, LV1/e;->f:Ljava/util/concurrent/ExecutorService;

    .line 292
    .line 293
    new-instance v3, LI1/D;

    .line 294
    .line 295
    const/4 v5, 0x3

    .line 296
    invoke-direct {v3, v5, v1}, LI1/D;-><init>(ILjava/lang/Object;)V

    .line 297
    .line 298
    .line 299
    invoke-interface {v0, v3}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 300
    .line 301
    .line 302
    new-instance v0, LV1/d;

    .line 303
    .line 304
    invoke-virtual {v4}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    .line 305
    .line 306
    .line 307
    move-result-object v3

    .line 308
    if-nez v3, :cond_3

    .line 309
    .line 310
    new-instance v3, Ljava/io/File;

    .line 311
    .line 312
    invoke-virtual {v4}, Landroid/content/Context;->getDataDir()Ljava/io/File;

    .line 313
    .line 314
    .line 315
    move-result-object v5

    .line 316
    invoke-virtual {v5}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 317
    .line 318
    .line 319
    move-result-object v5

    .line 320
    const-string v6, "files"

    .line 321
    .line 322
    invoke-direct {v3, v5, v6}, Ljava/io/File;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 323
    .line 324
    .line 325
    :cond_3
    invoke-virtual {v3}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 326
    .line 327
    .line 328
    move-result-object v3

    .line 329
    invoke-virtual {v4}, Landroid/content/Context;->getCodeCacheDir()Ljava/io/File;

    .line 330
    .line 331
    .line 332
    move-result-object v5

    .line 333
    if-nez v5, :cond_4

    .line 334
    .line 335
    invoke-virtual {v4}, Landroid/content/Context;->getCacheDir()Ljava/io/File;

    .line 336
    .line 337
    .line 338
    move-result-object v5

    .line 339
    :cond_4
    if-nez v5, :cond_5

    .line 340
    .line 341
    new-instance v5, Ljava/io/File;

    .line 342
    .line 343
    invoke-virtual {v4}, Landroid/content/Context;->getDataDir()Ljava/io/File;

    .line 344
    .line 345
    .line 346
    move-result-object v6

    .line 347
    invoke-virtual {v6}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 348
    .line 349
    .line 350
    move-result-object v6

    .line 351
    const-string v7, "cache"

    .line 352
    .line 353
    invoke-direct {v5, v6, v7}, Ljava/io/File;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 354
    .line 355
    .line 356
    :cond_5
    invoke-virtual {v5}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 357
    .line 358
    .line 359
    move-result-object v5

    .line 360
    const-string v6, "flutter"

    .line 361
    .line 362
    invoke-virtual {v4, v6, v2}, Landroid/content/Context;->getDir(Ljava/lang/String;I)Ljava/io/File;

    .line 363
    .line 364
    .line 365
    move-result-object v2

    .line 366
    if-nez v2, :cond_6

    .line 367
    .line 368
    new-instance v2, Ljava/io/File;

    .line 369
    .line 370
    invoke-virtual {v4}, Landroid/content/Context;->getDataDir()Ljava/io/File;

    .line 371
    .line 372
    .line 373
    move-result-object v4

    .line 374
    invoke-virtual {v4}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 375
    .line 376
    .line 377
    move-result-object v4

    .line 378
    const-string v6, "app_flutter"

    .line 379
    .line 380
    invoke-direct {v2, v4, v6}, Ljava/io/File;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 381
    .line 382
    .line 383
    :cond_6
    invoke-virtual {v2}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 384
    .line 385
    .line 386
    invoke-direct {v0, v3, v5}, LV1/d;-><init>(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_3

    .line 387
    .line 388
    .line 389
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 390
    .line 391
    .line 392
    return-object v0

    .line 393
    :catchall_3
    move-exception v0

    .line 394
    move-object v1, v0

    .line 395
    goto/16 :goto_e

    .line 396
    .line 397
    :catch_6
    move-exception v0

    .line 398
    move-object v5, v0

    .line 399
    :try_start_12
    const-string v0, "couldn\'t find \"libflutter.so\""

    .line 400
    .line 401
    const-string v6, "dlopen failed: library \"libflutter.so\" not found"

    .line 402
    .line 403
    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 404
    .line 405
    .line 406
    move-result-object v7

    .line 407
    invoke-virtual {v7, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 408
    .line 409
    .line 410
    move-result v0

    .line 411
    if-nez v0, :cond_8

    .line 412
    .line 413
    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 414
    .line 415
    .line 416
    move-result-object v0

    .line 417
    invoke-virtual {v0, v6}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 418
    .line 419
    .line 420
    move-result v0

    .line 421
    if-eqz v0, :cond_7

    .line 422
    .line 423
    goto :goto_9

    .line 424
    :cond_7
    throw v5

    .line 425
    :cond_8
    :goto_9
    const-string v0, "os.arch"

    .line 426
    .line 427
    invoke-static {v0}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 428
    .line 429
    .line 430
    move-result-object v0

    .line 431
    iget-object v3, v3, LV1/e;->d:LI1/v;

    .line 432
    .line 433
    iget-object v3, v3, LI1/v;->e:Ljava/lang/Object;

    .line 434
    .line 435
    check-cast v3, Ljava/lang/String;

    .line 436
    .line 437
    new-instance v6, Ljava/io/File;

    .line 438
    .line 439
    invoke-direct {v6, v3}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 440
    .line 441
    .line 442
    invoke-virtual {v6}, Ljava/io/File;->list()[Ljava/lang/String;

    .line 443
    .line 444
    .line 445
    move-result-object v3

    .line 446
    new-instance v7, Ljava/util/ArrayList;

    .line 447
    .line 448
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 449
    .line 450
    .line 451
    sget-object v8, Landroid/os/Build;->SUPPORTED_ABIS:[Ljava/lang/String;

    .line 452
    .line 453
    array-length v9, v8

    .line 454
    move v10, v2

    .line 455
    :goto_a
    if-ge v10, v9, :cond_c

    .line 456
    .line 457
    aget-object v11, v8, v10

    .line 458
    .line 459
    new-instance v12, Ljava/lang/StringBuilder;

    .line 460
    .line 461
    invoke-direct {v12}, Ljava/lang/StringBuilder;-><init>()V

    .line 462
    .line 463
    .line 464
    const-string v13, "!"

    .line 465
    .line 466
    invoke-virtual {v12, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 467
    .line 468
    .line 469
    sget-object v13, Ljava/io/File;->separator:Ljava/lang/String;

    .line 470
    .line 471
    invoke-virtual {v12, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 472
    .line 473
    .line 474
    const-string v14, "lib"

    .line 475
    .line 476
    invoke-virtual {v12, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 477
    .line 478
    .line 479
    invoke-virtual {v12, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 480
    .line 481
    .line 482
    invoke-virtual {v12, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 483
    .line 484
    .line 485
    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 486
    .line 487
    .line 488
    move-result-object v11

    .line 489
    invoke-virtual {v4}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    .line 490
    .line 491
    .line 492
    move-result-object v12

    .line 493
    iget-object v12, v12, Landroid/content/pm/ApplicationInfo;->splitSourceDirs:[Ljava/lang/String;

    .line 494
    .line 495
    new-instance v13, Ljava/util/ArrayList;

    .line 496
    .line 497
    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    .line 498
    .line 499
    .line 500
    if-eqz v12, :cond_a

    .line 501
    .line 502
    array-length v14, v12

    .line 503
    move v15, v2

    .line 504
    :goto_b
    if-ge v15, v14, :cond_9

    .line 505
    .line 506
    aget-object v2, v12, v15

    .line 507
    .line 508
    new-instance v1, Ljava/lang/StringBuilder;

    .line 509
    .line 510
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 511
    .line 512
    .line 513
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 514
    .line 515
    .line 516
    invoke-virtual {v1, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 517
    .line 518
    .line 519
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 520
    .line 521
    .line 522
    move-result-object v1

    .line 523
    invoke-virtual {v13, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 524
    .line 525
    .line 526
    add-int/lit8 v15, v15, 0x1

    .line 527
    .line 528
    move-object/from16 v1, p0

    .line 529
    .line 530
    const/4 v2, 0x0

    .line 531
    goto :goto_b

    .line 532
    :cond_9
    invoke-virtual {v7, v13}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 533
    .line 534
    .line 535
    :cond_a
    invoke-virtual {v4}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    .line 536
    .line 537
    .line 538
    move-result-object v1

    .line 539
    iget-object v1, v1, Landroid/content/pm/ApplicationInfo;->sourceDir:Ljava/lang/String;

    .line 540
    .line 541
    if-eqz v1, :cond_b

    .line 542
    .line 543
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    .line 544
    .line 545
    .line 546
    move-result v2

    .line 547
    if-nez v2, :cond_b

    .line 548
    .line 549
    new-instance v2, Ljava/lang/StringBuilder;

    .line 550
    .line 551
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 552
    .line 553
    .line 554
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 555
    .line 556
    .line 557
    invoke-virtual {v2, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 558
    .line 559
    .line 560
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 561
    .line 562
    .line 563
    move-result-object v1

    .line 564
    invoke-virtual {v7, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 565
    .line 566
    .line 567
    :cond_b
    add-int/lit8 v10, v10, 0x1

    .line 568
    .line 569
    move-object/from16 v1, p0

    .line 570
    .line 571
    const/4 v2, 0x0

    .line 572
    goto :goto_a

    .line 573
    :cond_c
    new-instance v1, Ljava/lang/UnsupportedOperationException;

    .line 574
    .line 575
    new-instance v2, Ljava/lang/StringBuilder;

    .line 576
    .line 577
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 578
    .line 579
    .line 580
    const-string v4, "Could not load libflutter.so this is possibly because the application is running on an architecture that Flutter Android does not support (e.g. x86) see https://docs.flutter.dev/deployment/android#what-are-the-supported-target-architectures for more detail.\nApp is using cpu architecture: "

    .line 581
    .line 582
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 583
    .line 584
    .line 585
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 586
    .line 587
    .line 588
    const-string v0, ", and the native libraries directory (with path "

    .line 589
    .line 590
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 591
    .line 592
    .line 593
    invoke-virtual {v6}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 594
    .line 595
    .line 596
    move-result-object v0

    .line 597
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 598
    .line 599
    .line 600
    const-string v0, ") "

    .line 601
    .line 602
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 603
    .line 604
    .line 605
    invoke-virtual {v6}, Ljava/io/File;->exists()Z

    .line 606
    .line 607
    .line 608
    move-result v0

    .line 609
    if-eqz v0, :cond_d

    .line 610
    .line 611
    new-instance v0, Ljava/lang/StringBuilder;

    .line 612
    .line 613
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 614
    .line 615
    .line 616
    const-string v4, "contains the following files: "

    .line 617
    .line 618
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 619
    .line 620
    .line 621
    invoke-static {v3}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 622
    .line 623
    .line 624
    move-result-object v3

    .line 625
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 626
    .line 627
    .line 628
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 629
    .line 630
    .line 631
    move-result-object v0

    .line 632
    goto :goto_c

    .line 633
    :cond_d
    const-string v0, "does not exist"

    .line 634
    .line 635
    :goto_c
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 636
    .line 637
    .line 638
    invoke-virtual {v7}, Ljava/util/ArrayList;->isEmpty()Z

    .line 639
    .line 640
    .line 641
    move-result v0

    .line 642
    if-eqz v0, :cond_e

    .line 643
    .line 644
    const-string v0, ""

    .line 645
    .line 646
    goto :goto_d

    .line 647
    :cond_e
    new-instance v0, Ljava/lang/StringBuilder;

    .line 648
    .line 649
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 650
    .line 651
    .line 652
    const-string v3, ", and the split and source libraries directory (with path(s) "

    .line 653
    .line 654
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 655
    .line 656
    .line 657
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 658
    .line 659
    .line 660
    const-string v3, ")"

    .line 661
    .line 662
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 663
    .line 664
    .line 665
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 666
    .line 667
    .line 668
    move-result-object v0

    .line 669
    :goto_d
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 670
    .line 671
    .line 672
    const-string v0, "."

    .line 673
    .line 674
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 675
    .line 676
    .line 677
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 678
    .line 679
    .line 680
    move-result-object v0

    .line 681
    invoke-direct {v1, v0, v5}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 682
    .line 683
    .line 684
    throw v1
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_3

    .line 685
    :goto_e
    :try_start_13
    invoke-static {}, Landroid/os/Trace;->endSection()V
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_4

    .line 686
    .line 687
    .line 688
    goto :goto_f

    .line 689
    :catchall_4
    move-exception v0

    .line 690
    move-object v2, v0

    .line 691
    invoke-virtual {v1, v2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 692
    .line 693
    .line 694
    :goto_f
    throw v1

    .line 695
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
