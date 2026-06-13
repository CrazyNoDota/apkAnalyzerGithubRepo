.class public abstract Lu/d;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LM0/a;

.field public static final b:Lo/f;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1d

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    new-instance v0, Lu/i;

    .line 8
    .line 9
    invoke-direct {v0}, LM0/a;-><init>()V

    .line 10
    .line 11
    .line 12
    sput-object v0, Lu/d;->a:LM0/a;

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/16 v1, 0x1c

    .line 16
    .line 17
    if-lt v0, v1, :cond_1

    .line 18
    .line 19
    new-instance v0, Lu/h;

    .line 20
    .line 21
    invoke-direct {v0}, Lu/g;-><init>()V

    .line 22
    .line 23
    .line 24
    sput-object v0, Lu/d;->a:LM0/a;

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    const/16 v1, 0x1a

    .line 28
    .line 29
    if-lt v0, v1, :cond_2

    .line 30
    .line 31
    new-instance v0, Lu/g;

    .line 32
    .line 33
    invoke-direct {v0}, Lu/g;-><init>()V

    .line 34
    .line 35
    .line 36
    sput-object v0, Lu/d;->a:LM0/a;

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_2
    sget-object v0, Lu/f;->h:Ljava/lang/reflect/Method;

    .line 40
    .line 41
    if-nez v0, :cond_3

    .line 42
    .line 43
    const-string v1, "TypefaceCompatApi24Impl"

    .line 44
    .line 45
    const-string v2, "Unable to collect necessary private methods.Fallback to legacy implementation."

    .line 46
    .line 47
    invoke-static {v1, v2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 48
    .line 49
    .line 50
    :cond_3
    if-eqz v0, :cond_4

    .line 51
    .line 52
    new-instance v0, Lu/f;

    .line 53
    .line 54
    invoke-direct {v0}, LM0/a;-><init>()V

    .line 55
    .line 56
    .line 57
    sput-object v0, Lu/d;->a:LM0/a;

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_4
    new-instance v0, Lu/e;

    .line 61
    .line 62
    invoke-direct {v0}, LM0/a;-><init>()V

    .line 63
    .line 64
    .line 65
    sput-object v0, Lu/d;->a:LM0/a;

    .line 66
    .line 67
    :goto_0
    new-instance v0, Lo/f;

    .line 68
    .line 69
    const/16 v1, 0x10

    .line 70
    .line 71
    invoke-direct {v0, v1}, Lo/f;-><init>(I)V

    .line 72
    .line 73
    .line 74
    sput-object v0, Lu/d;->b:Lo/f;

    .line 75
    .line 76
    return-void
.end method

.method public static a(Landroid/content/Context;Lt/b;Landroid/content/res/Resources;ILjava/lang/String;IILC0/q;)Landroid/graphics/Typeface;
    .locals 14

    .line 1
    move-object v0, p0

    .line 2
    move-object v1, p1

    .line 3
    move/from16 v7, p6

    .line 4
    .line 5
    move-object/from16 v2, p7

    .line 6
    .line 7
    const/16 v3, 0x18

    .line 8
    .line 9
    const/4 v8, 0x1

    .line 10
    const/16 v4, 0xb

    .line 11
    .line 12
    const/4 v5, 0x0

    .line 13
    instance-of v6, v1, Lt/e;

    .line 14
    .line 15
    if-eqz v6, :cond_a

    .line 16
    .line 17
    check-cast v1, Lt/e;

    .line 18
    .line 19
    iget-object v6, v1, Lt/e;->d:Ljava/lang/String;

    .line 20
    .line 21
    const/4 v9, 0x0

    .line 22
    if-eqz v6, :cond_1

    .line 23
    .line 24
    invoke-virtual {v6}, Ljava/lang/String;->isEmpty()Z

    .line 25
    .line 26
    .line 27
    move-result v10

    .line 28
    if-eqz v10, :cond_0

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    invoke-static {v6, v5}, Landroid/graphics/Typeface;->create(Ljava/lang/String;I)Landroid/graphics/Typeface;

    .line 32
    .line 33
    .line 34
    move-result-object v6

    .line 35
    sget-object v10, Landroid/graphics/Typeface;->DEFAULT:Landroid/graphics/Typeface;

    .line 36
    .line 37
    invoke-static {v10, v5}, Landroid/graphics/Typeface;->create(Landroid/graphics/Typeface;I)Landroid/graphics/Typeface;

    .line 38
    .line 39
    .line 40
    move-result-object v10

    .line 41
    if-eqz v6, :cond_1

    .line 42
    .line 43
    invoke-virtual {v6, v10}, Landroid/graphics/Typeface;->equals(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v10

    .line 47
    if-nez v10, :cond_1

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_1
    :goto_0
    move-object v6, v9

    .line 51
    :goto_1
    if-eqz v6, :cond_2

    .line 52
    .line 53
    new-instance v0, Landroid/os/Handler;

    .line 54
    .line 55
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 60
    .line 61
    .line 62
    new-instance v1, LI1/m;

    .line 63
    .line 64
    invoke-direct {v1, v2, v4, v6}, LI1/m;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 68
    .line 69
    .line 70
    return-object v6

    .line 71
    :cond_2
    iget v4, v1, Lt/e;->c:I

    .line 72
    .line 73
    if-nez v4, :cond_3

    .line 74
    .line 75
    move v4, v8

    .line 76
    goto :goto_2

    .line 77
    :cond_3
    move v4, v5

    .line 78
    :goto_2
    iget v10, v1, Lt/e;->b:I

    .line 79
    .line 80
    new-instance v6, Landroid/os/Handler;

    .line 81
    .line 82
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 83
    .line 84
    .line 85
    move-result-object v11

    .line 86
    invoke-direct {v6, v11}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 87
    .line 88
    .line 89
    new-instance v11, Lb0/n;

    .line 90
    .line 91
    invoke-direct {v11}, Ljava/lang/Object;-><init>()V

    .line 92
    .line 93
    .line 94
    iput-object v2, v11, Lb0/n;->f:Ljava/lang/Object;

    .line 95
    .line 96
    iget-object v12, v1, Lt/e;->a:LI1/E;

    .line 97
    .line 98
    new-instance v13, Lb2/a;

    .line 99
    .line 100
    const/16 v1, 0x11

    .line 101
    .line 102
    invoke-direct {v13, v11, v6, v1, v5}, Lb2/a;-><init>(Ljava/lang/Object;Ljava/lang/Object;IZ)V

    .line 103
    .line 104
    .line 105
    if-eqz v4, :cond_6

    .line 106
    .line 107
    sget-object v1, Ly/f;->a:Lo/f;

    .line 108
    .line 109
    new-instance v1, Ljava/lang/StringBuilder;

    .line 110
    .line 111
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 112
    .line 113
    .line 114
    iget-object v2, v12, LI1/E;->k:Ljava/lang/Object;

    .line 115
    .line 116
    check-cast v2, Ljava/lang/String;

    .line 117
    .line 118
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    const-string v2, "-"

    .line 122
    .line 123
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 124
    .line 125
    .line 126
    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 127
    .line 128
    .line 129
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v2

    .line 133
    sget-object v1, Ly/f;->a:Lo/f;

    .line 134
    .line 135
    invoke-virtual {v1, v2}, Lo/f;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object v1

    .line 139
    check-cast v1, Landroid/graphics/Typeface;

    .line 140
    .line 141
    if-eqz v1, :cond_4

    .line 142
    .line 143
    new-instance v0, LC0/j;

    .line 144
    .line 145
    invoke-direct {v0, v11, v3, v1}, LC0/j;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 146
    .line 147
    .line 148
    invoke-virtual {v6, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 149
    .line 150
    .line 151
    :goto_3
    move-object v9, v1

    .line 152
    goto/16 :goto_7

    .line 153
    .line 154
    :cond_4
    const/4 v1, -0x1

    .line 155
    if-ne v10, v1, :cond_5

    .line 156
    .line 157
    invoke-static {v2, p0, v12, v7}, Ly/f;->a(Ljava/lang/String;Landroid/content/Context;LI1/E;I)Ly/e;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    invoke-virtual {v13, v0}, Lb2/a;->w(Ly/e;)V

    .line 162
    .line 163
    .line 164
    iget-object v9, v0, Ly/e;->a:Landroid/graphics/Typeface;

    .line 165
    .line 166
    goto/16 :goto_7

    .line 167
    .line 168
    :cond_5
    new-instance v8, Ly/c;

    .line 169
    .line 170
    const/4 v6, 0x0

    .line 171
    move-object v1, v8

    .line 172
    move-object v3, p0

    .line 173
    move-object v4, v12

    .line 174
    move/from16 v5, p6

    .line 175
    .line 176
    invoke-direct/range {v1 .. v6}, Ly/c;-><init>(Ljava/lang/String;Landroid/content/Context;LI1/E;II)V

    .line 177
    .line 178
    .line 179
    :try_start_0
    sget-object v0, Ly/f;->b:Ljava/util/concurrent/ThreadPoolExecutor;

    .line 180
    .line 181
    invoke-interface {v0, v8}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/util/concurrent/Callable;)Ljava/util/concurrent/Future;

    .line 182
    .line 183
    .line 184
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_3

    .line 185
    int-to-long v1, v10

    .line 186
    :try_start_1
    sget-object v3, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 187
    .line 188
    invoke-interface {v0, v1, v2, v3}, Ljava/util/concurrent/Future;->get(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    move-result-object v0
    :try_end_1
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/util/concurrent/TimeoutException; {:try_start_1 .. :try_end_1} :catch_2

    .line 192
    :try_start_2
    check-cast v0, Ly/e;

    .line 193
    .line 194
    invoke-virtual {v13, v0}, Lb2/a;->w(Ly/e;)V

    .line 195
    .line 196
    .line 197
    iget-object v9, v0, Ly/e;->a:Landroid/graphics/Typeface;

    .line 198
    .line 199
    goto/16 :goto_7

    .line 200
    .line 201
    :catch_0
    move-exception v0

    .line 202
    goto :goto_4

    .line 203
    :catch_1
    move-exception v0

    .line 204
    goto :goto_5

    .line 205
    :catch_2
    new-instance v0, Ljava/lang/InterruptedException;

    .line 206
    .line 207
    const-string v1, "timeout"

    .line 208
    .line 209
    invoke-direct {v0, v1}, Ljava/lang/InterruptedException;-><init>(Ljava/lang/String;)V

    .line 210
    .line 211
    .line 212
    throw v0

    .line 213
    :goto_4
    throw v0

    .line 214
    :goto_5
    new-instance v1, Ljava/lang/RuntimeException;

    .line 215
    .line 216
    invoke-direct {v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 217
    .line 218
    .line 219
    throw v1
    :try_end_2
    .catch Ljava/lang/InterruptedException; {:try_start_2 .. :try_end_2} :catch_3

    .line 220
    :catch_3
    new-instance v0, LC0/c;

    .line 221
    .line 222
    iget-object v1, v13, Lb2/a;->g:Ljava/lang/Object;

    .line 223
    .line 224
    check-cast v1, Lb0/n;

    .line 225
    .line 226
    const/4 v2, -0x3

    .line 227
    invoke-direct {v0, v1, v2}, LC0/c;-><init>(Lb0/n;I)V

    .line 228
    .line 229
    .line 230
    iget-object v1, v13, Lb2/a;->h:Ljava/lang/Object;

    .line 231
    .line 232
    check-cast v1, Landroid/os/Handler;

    .line 233
    .line 234
    invoke-virtual {v1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 235
    .line 236
    .line 237
    goto/16 :goto_7

    .line 238
    .line 239
    :cond_6
    sget-object v1, Ly/f;->a:Lo/f;

    .line 240
    .line 241
    new-instance v1, Ljava/lang/StringBuilder;

    .line 242
    .line 243
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 244
    .line 245
    .line 246
    iget-object v2, v12, LI1/E;->k:Ljava/lang/Object;

    .line 247
    .line 248
    check-cast v2, Ljava/lang/String;

    .line 249
    .line 250
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 251
    .line 252
    .line 253
    const-string v2, "-"

    .line 254
    .line 255
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 256
    .line 257
    .line 258
    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 259
    .line 260
    .line 261
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 262
    .line 263
    .line 264
    move-result-object v10

    .line 265
    sget-object v1, Ly/f;->a:Lo/f;

    .line 266
    .line 267
    invoke-virtual {v1, v10}, Lo/f;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 268
    .line 269
    .line 270
    move-result-object v1

    .line 271
    check-cast v1, Landroid/graphics/Typeface;

    .line 272
    .line 273
    if-eqz v1, :cond_7

    .line 274
    .line 275
    new-instance v0, LC0/j;

    .line 276
    .line 277
    invoke-direct {v0, v11, v3, v1}, LC0/j;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 278
    .line 279
    .line 280
    invoke-virtual {v6, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 281
    .line 282
    .line 283
    goto/16 :goto_3

    .line 284
    .line 285
    :cond_7
    new-instance v1, Ly/d;

    .line 286
    .line 287
    invoke-direct {v1, v5, v13}, Ly/d;-><init>(ILjava/lang/Object;)V

    .line 288
    .line 289
    .line 290
    sget-object v3, Ly/f;->c:Ljava/lang/Object;

    .line 291
    .line 292
    monitor-enter v3

    .line 293
    :try_start_3
    sget-object v2, Ly/f;->d:Lo/k;

    .line 294
    .line 295
    invoke-virtual {v2, v10, v9}, Lo/k;->getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 296
    .line 297
    .line 298
    move-result-object v4

    .line 299
    check-cast v4, Ljava/util/ArrayList;

    .line 300
    .line 301
    if-eqz v4, :cond_8

    .line 302
    .line 303
    invoke-virtual {v4, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 304
    .line 305
    .line 306
    monitor-exit v3

    .line 307
    goto :goto_7

    .line 308
    :catchall_0
    move-exception v0

    .line 309
    goto :goto_8

    .line 310
    :cond_8
    new-instance v4, Ljava/util/ArrayList;

    .line 311
    .line 312
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 313
    .line 314
    .line 315
    invoke-virtual {v4, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 316
    .line 317
    .line 318
    invoke-virtual {v2, v10, v4}, Lo/k;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 319
    .line 320
    .line 321
    monitor-exit v3
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 322
    new-instance v11, Ly/c;

    .line 323
    .line 324
    const/4 v6, 0x1

    .line 325
    move-object v1, v11

    .line 326
    move-object v2, v10

    .line 327
    move-object v3, p0

    .line 328
    move-object v4, v12

    .line 329
    move/from16 v5, p6

    .line 330
    .line 331
    invoke-direct/range {v1 .. v6}, Ly/c;-><init>(Ljava/lang/String;Landroid/content/Context;LI1/E;II)V

    .line 332
    .line 333
    .line 334
    sget-object v0, Ly/f;->b:Ljava/util/concurrent/ThreadPoolExecutor;

    .line 335
    .line 336
    new-instance v1, Ly/d;

    .line 337
    .line 338
    invoke-direct {v1, v8, v10}, Ly/d;-><init>(ILjava/lang/Object;)V

    .line 339
    .line 340
    .line 341
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 342
    .line 343
    .line 344
    move-result-object v2

    .line 345
    if-nez v2, :cond_9

    .line 346
    .line 347
    new-instance v2, Landroid/os/Handler;

    .line 348
    .line 349
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 350
    .line 351
    .line 352
    move-result-object v3

    .line 353
    invoke-direct {v2, v3}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 354
    .line 355
    .line 356
    goto :goto_6

    .line 357
    :cond_9
    new-instance v2, Landroid/os/Handler;

    .line 358
    .line 359
    invoke-direct {v2}, Landroid/os/Handler;-><init>()V

    .line 360
    .line 361
    .line 362
    :goto_6
    new-instance v3, LM1/d;

    .line 363
    .line 364
    invoke-direct {v3}, LM1/d;-><init>()V

    .line 365
    .line 366
    .line 367
    iput-object v11, v3, LM1/d;->g:Ljava/lang/Object;

    .line 368
    .line 369
    iput-object v1, v3, LM1/d;->h:Ljava/lang/Object;

    .line 370
    .line 371
    iput-object v2, v3, LM1/d;->i:Ljava/lang/Object;

    .line 372
    .line 373
    invoke-virtual {v0, v3}, Ljava/util/concurrent/ThreadPoolExecutor;->execute(Ljava/lang/Runnable;)V

    .line 374
    .line 375
    .line 376
    :goto_7
    move-object/from16 v5, p2

    .line 377
    .line 378
    goto :goto_9

    .line 379
    :goto_8
    :try_start_4
    monitor-exit v3
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 380
    throw v0

    .line 381
    :cond_a
    sget-object v3, Lu/d;->a:LM0/a;

    .line 382
    .line 383
    check-cast v1, Lt/c;

    .line 384
    .line 385
    move-object/from16 v5, p2

    .line 386
    .line 387
    invoke-virtual {v3, p0, v1, v5, v7}, LM0/a;->f(Landroid/content/Context;Lt/c;Landroid/content/res/Resources;I)Landroid/graphics/Typeface;

    .line 388
    .line 389
    .line 390
    move-result-object v9

    .line 391
    if-eqz v9, :cond_b

    .line 392
    .line 393
    new-instance v0, Landroid/os/Handler;

    .line 394
    .line 395
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 396
    .line 397
    .line 398
    move-result-object v1

    .line 399
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 400
    .line 401
    .line 402
    new-instance v1, LI1/m;

    .line 403
    .line 404
    invoke-direct {v1, v2, v4, v9}, LI1/m;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 405
    .line 406
    .line 407
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 408
    .line 409
    .line 410
    goto :goto_9

    .line 411
    :cond_b
    invoke-virtual/range {p7 .. p7}, LC0/q;->a()V

    .line 412
    .line 413
    .line 414
    :goto_9
    if-eqz v9, :cond_c

    .line 415
    .line 416
    sget-object v0, Lu/d;->b:Lo/f;

    .line 417
    .line 418
    invoke-static/range {p2 .. p6}, Lu/d;->b(Landroid/content/res/Resources;ILjava/lang/String;II)Ljava/lang/String;

    .line 419
    .line 420
    .line 421
    move-result-object v1

    .line 422
    invoke-virtual {v0, v1, v9}, Lo/f;->b(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 423
    .line 424
    .line 425
    :cond_c
    return-object v9
.end method

.method public static b(Landroid/content/res/Resources;ILjava/lang/String;II)Ljava/lang/String;
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, Landroid/content/res/Resources;->getResourcePackageName(I)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const/16 p0, 0x2d

    .line 14
    .line 15
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0, p4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    return-object p0
.end method
