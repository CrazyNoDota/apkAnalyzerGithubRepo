.class public final synthetic Lm0/s;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:Lm0/t;


# direct methods
.method public synthetic constructor <init>(Lm0/t;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lm0/s;->a:Lm0/t;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 17

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget-object v2, v1, Lm0/s;->a:Lm0/t;

    .line 4
    .line 5
    iget-object v0, v2, Lm0/t;->b:Lm0/d;

    .line 6
    .line 7
    iget-object v3, v0, Lm0/d;->a:Ljava/lang/Object;

    .line 8
    .line 9
    monitor-enter v3

    .line 10
    :try_start_0
    iget-object v0, v2, Lm0/t;->b:Lm0/d;

    .line 11
    .line 12
    iget v0, v0, Lm0/d;->b:I

    .line 13
    .line 14
    const/4 v4, 0x0

    .line 15
    const/4 v5, 0x3

    .line 16
    if-ne v0, v5, :cond_0

    .line 17
    .line 18
    monitor-exit v3

    .line 19
    :goto_0
    move-object v2, v4

    .line 20
    goto/16 :goto_29

    .line 21
    .line 22
    :catchall_0
    move-exception v0

    .line 23
    goto/16 :goto_2a

    .line 24
    .line 25
    :cond_0
    iget-object v0, v2, Lm0/t;->b:Lm0/d;

    .line 26
    .line 27
    iget v6, v0, Lm0/d;->b:I

    .line 28
    .line 29
    monitor-exit v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-nez v0, :cond_1

    .line 35
    .line 36
    new-instance v0, Landroid/os/Bundle;

    .line 37
    .line 38
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 39
    .line 40
    .line 41
    const-string v3, "accountName"

    .line 42
    .line 43
    invoke-virtual {v0, v3, v4}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    iget-object v3, v2, Lm0/t;->b:Lm0/d;

    .line 47
    .line 48
    iget-object v7, v3, Lm0/d;->c:Ljava/lang/String;

    .line 49
    .line 50
    iget-object v3, v3, Lm0/d;->E:Ljava/lang/Long;

    .line 51
    .line 52
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 53
    .line 54
    .line 55
    move-result-wide v8

    .line 56
    invoke-static {v0, v7, v8, v9}, Lcom/google/android/gms/internal/play_billing/q0;->b(Landroid/os/Bundle;Ljava/lang/String;J)V

    .line 57
    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_1
    move-object v0, v4

    .line 61
    :goto_1
    const/4 v3, 0x6

    .line 62
    const/4 v7, 0x1

    .line 63
    const/4 v8, 0x0

    .line 64
    :try_start_1
    iget-object v9, v2, Lm0/t;->b:Lm0/d;

    .line 65
    .line 66
    iget-object v9, v9, Lm0/d;->a:Ljava/lang/Object;

    .line 67
    .line 68
    monitor-enter v9
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 69
    :try_start_2
    iget-object v10, v2, Lm0/t;->b:Lm0/d;

    .line 70
    .line 71
    iget-object v10, v10, Lm0/d;->h:Lcom/google/android/gms/internal/play_billing/d;

    .line 72
    .line 73
    monitor-exit v9
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 74
    if-nez v10, :cond_2

    .line 75
    .line 76
    :try_start_3
    iget-object v0, v2, Lm0/t;->b:Lm0/d;

    .line 77
    .line 78
    invoke-virtual {v0, v8}, Lm0/d;->t(I)V

    .line 79
    .line 80
    .line 81
    iget-object v0, v2, Lm0/t;->b:Lm0/d;

    .line 82
    .line 83
    sget-object v5, Lm0/H;->k:Lm0/h;

    .line 84
    .line 85
    const/16 v9, 0x77

    .line 86
    .line 87
    invoke-virtual {v0, v9, v3, v5}, Lm0/d;->H(IILm0/h;)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v2, v5}, Lm0/t;->a(Lm0/h;)V

    .line 91
    .line 92
    .line 93
    goto :goto_0

    .line 94
    :catch_0
    move-exception v0

    .line 95
    goto/16 :goto_1f

    .line 96
    .line 97
    :cond_2
    iget-object v9, v2, Lm0/t;->b:Lm0/d;

    .line 98
    .line 99
    iget-object v9, v9, Lm0/d;->f:Landroid/content/Context;

    .line 100
    .line 101
    invoke-virtual {v9}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v9

    .line 105
    const/16 v11, 0x17

    .line 106
    .line 107
    move v13, v5

    .line 108
    move v12, v11

    .line 109
    :goto_2
    if-lt v12, v5, :cond_5

    .line 110
    .line 111
    if-nez v0, :cond_3

    .line 112
    .line 113
    const-string v13, "subs"

    .line 114
    .line 115
    move-object v14, v10

    .line 116
    check-cast v14, Lcom/google/android/gms/internal/play_billing/b;

    .line 117
    .line 118
    invoke-virtual {v14}, Lcom/google/android/gms/internal/play_billing/e;->a()Landroid/os/Parcel;

    .line 119
    .line 120
    .line 121
    move-result-object v15

    .line 122
    invoke-virtual {v15, v12}, Landroid/os/Parcel;->writeInt(I)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {v15, v9}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {v15, v13}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {v14, v15, v7}, Lcom/google/android/gms/internal/play_billing/e;->b(Landroid/os/Parcel;I)Landroid/os/Parcel;

    .line 132
    .line 133
    .line 134
    move-result-object v13

    .line 135
    invoke-virtual {v13}, Landroid/os/Parcel;->readInt()I

    .line 136
    .line 137
    .line 138
    move-result v14

    .line 139
    invoke-virtual {v13}, Landroid/os/Parcel;->recycle()V

    .line 140
    .line 141
    .line 142
    move v13, v14

    .line 143
    goto :goto_3

    .line 144
    :cond_3
    const-string v13, "subs"

    .line 145
    .line 146
    move-object v14, v10

    .line 147
    check-cast v14, Lcom/google/android/gms/internal/play_billing/b;

    .line 148
    .line 149
    invoke-virtual {v14, v12, v9, v13, v0}, Lcom/google/android/gms/internal/play_billing/b;->d(ILjava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)I

    .line 150
    .line 151
    .line 152
    move-result v13

    .line 153
    :goto_3
    if-nez v13, :cond_4

    .line 154
    .line 155
    const-string v14, "BillingClient"

    .line 156
    .line 157
    new-instance v15, Ljava/lang/StringBuilder;

    .line 158
    .line 159
    invoke-direct {v15}, Ljava/lang/StringBuilder;-><init>()V

    .line 160
    .line 161
    .line 162
    const-string v4, "highestLevelSupportedForSubs: "

    .line 163
    .line 164
    invoke-virtual {v15, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 165
    .line 166
    .line 167
    invoke-virtual {v15, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 168
    .line 169
    .line 170
    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object v4

    .line 174
    invoke-static {v14, v4}, Lcom/google/android/gms/internal/play_billing/q0;->f(Ljava/lang/String;Ljava/lang/String;)V

    .line 175
    .line 176
    .line 177
    goto :goto_4

    .line 178
    :cond_4
    add-int/lit8 v12, v12, -0x1

    .line 179
    .line 180
    const/4 v4, 0x0

    .line 181
    goto :goto_2

    .line 182
    :cond_5
    move v12, v8

    .line 183
    :goto_4
    iget-object v4, v2, Lm0/t;->b:Lm0/d;

    .line 184
    .line 185
    const/4 v14, 0x5

    .line 186
    if-lt v12, v14, :cond_6

    .line 187
    .line 188
    move v14, v7

    .line 189
    goto :goto_5

    .line 190
    :cond_6
    move v14, v8

    .line 191
    :goto_5
    iput-boolean v14, v4, Lm0/d;->k:Z

    .line 192
    .line 193
    if-lt v12, v5, :cond_7

    .line 194
    .line 195
    move v14, v7

    .line 196
    goto :goto_6

    .line 197
    :cond_7
    move v14, v8

    .line 198
    :goto_6
    iput-boolean v14, v4, Lm0/d;->j:Z

    .line 199
    .line 200
    const/16 v4, 0x9

    .line 201
    .line 202
    if-ge v12, v5, :cond_8

    .line 203
    .line 204
    const-string v12, "BillingClient"

    .line 205
    .line 206
    const-string v14, "In-app billing API does not support subscription on this device."

    .line 207
    .line 208
    invoke-static {v12, v14}, Lcom/google/android/gms/internal/play_billing/q0;->f(Ljava/lang/String;Ljava/lang/String;)V

    .line 209
    .line 210
    .line 211
    move v12, v4

    .line 212
    goto :goto_7

    .line 213
    :cond_8
    move v12, v7

    .line 214
    :goto_7
    move v14, v11

    .line 215
    :goto_8
    if-lt v14, v5, :cond_b

    .line 216
    .line 217
    if-nez v0, :cond_9

    .line 218
    .line 219
    const-string v13, "inapp"

    .line 220
    .line 221
    move-object v15, v10

    .line 222
    check-cast v15, Lcom/google/android/gms/internal/play_billing/b;

    .line 223
    .line 224
    invoke-virtual {v15}, Lcom/google/android/gms/internal/play_billing/e;->a()Landroid/os/Parcel;

    .line 225
    .line 226
    .line 227
    move-result-object v8

    .line 228
    invoke-virtual {v8, v14}, Landroid/os/Parcel;->writeInt(I)V

    .line 229
    .line 230
    .line 231
    invoke-virtual {v8, v9}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 232
    .line 233
    .line 234
    invoke-virtual {v8, v13}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 235
    .line 236
    .line 237
    invoke-virtual {v15, v8, v7}, Lcom/google/android/gms/internal/play_billing/e;->b(Landroid/os/Parcel;I)Landroid/os/Parcel;

    .line 238
    .line 239
    .line 240
    move-result-object v8

    .line 241
    invoke-virtual {v8}, Landroid/os/Parcel;->readInt()I

    .line 242
    .line 243
    .line 244
    move-result v13

    .line 245
    invoke-virtual {v8}, Landroid/os/Parcel;->recycle()V

    .line 246
    .line 247
    .line 248
    goto :goto_9

    .line 249
    :cond_9
    const-string v8, "inapp"

    .line 250
    .line 251
    move-object v13, v10

    .line 252
    check-cast v13, Lcom/google/android/gms/internal/play_billing/b;

    .line 253
    .line 254
    invoke-virtual {v13, v14, v9, v8, v0}, Lcom/google/android/gms/internal/play_billing/b;->d(ILjava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)I

    .line 255
    .line 256
    .line 257
    move-result v8

    .line 258
    move v13, v8

    .line 259
    :goto_9
    if-nez v13, :cond_a

    .line 260
    .line 261
    iget-object v0, v2, Lm0/t;->b:Lm0/d;

    .line 262
    .line 263
    iput v14, v0, Lm0/d;->l:I

    .line 264
    .line 265
    const-string v0, "BillingClient"

    .line 266
    .line 267
    new-instance v8, Ljava/lang/StringBuilder;

    .line 268
    .line 269
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 270
    .line 271
    .line 272
    const-string v9, "mHighestLevelSupportedForInApp: "

    .line 273
    .line 274
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 275
    .line 276
    .line 277
    invoke-virtual {v8, v14}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 278
    .line 279
    .line 280
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 281
    .line 282
    .line 283
    move-result-object v8

    .line 284
    invoke-static {v0, v8}, Lcom/google/android/gms/internal/play_billing/q0;->f(Ljava/lang/String;Ljava/lang/String;)V

    .line 285
    .line 286
    .line 287
    goto :goto_a

    .line 288
    :cond_a
    add-int/lit8 v14, v14, -0x1

    .line 289
    .line 290
    const/4 v8, 0x0

    .line 291
    goto :goto_8

    .line 292
    :cond_b
    :goto_a
    iget-object v0, v2, Lm0/t;->b:Lm0/d;

    .line 293
    .line 294
    iget v8, v0, Lm0/d;->l:I

    .line 295
    .line 296
    if-lt v8, v11, :cond_c

    .line 297
    .line 298
    move v9, v7

    .line 299
    goto :goto_b

    .line 300
    :cond_c
    const/4 v9, 0x0

    .line 301
    :goto_b
    iput-boolean v9, v0, Lm0/d;->z:Z

    .line 302
    .line 303
    const/16 v9, 0x16

    .line 304
    .line 305
    if-lt v8, v9, :cond_d

    .line 306
    .line 307
    move v9, v7

    .line 308
    goto :goto_c

    .line 309
    :cond_d
    const/4 v9, 0x0

    .line 310
    :goto_c
    iput-boolean v9, v0, Lm0/d;->y:Z

    .line 311
    .line 312
    const/16 v9, 0x15

    .line 313
    .line 314
    if-lt v8, v9, :cond_e

    .line 315
    .line 316
    move v9, v7

    .line 317
    goto :goto_d

    .line 318
    :cond_e
    const/4 v9, 0x0

    .line 319
    :goto_d
    iput-boolean v9, v0, Lm0/d;->x:Z

    .line 320
    .line 321
    const/16 v9, 0x14

    .line 322
    .line 323
    if-lt v8, v9, :cond_f

    .line 324
    .line 325
    move v9, v7

    .line 326
    goto :goto_e

    .line 327
    :cond_f
    const/4 v9, 0x0

    .line 328
    :goto_e
    iput-boolean v9, v0, Lm0/d;->w:Z

    .line 329
    .line 330
    const/16 v9, 0x13

    .line 331
    .line 332
    if-lt v8, v9, :cond_10

    .line 333
    .line 334
    move v9, v7

    .line 335
    goto :goto_f

    .line 336
    :cond_10
    const/4 v9, 0x0

    .line 337
    :goto_f
    iput-boolean v9, v0, Lm0/d;->v:Z

    .line 338
    .line 339
    const/16 v9, 0x12

    .line 340
    .line 341
    if-lt v8, v9, :cond_11

    .line 342
    .line 343
    move v9, v7

    .line 344
    goto :goto_10

    .line 345
    :cond_11
    const/4 v9, 0x0

    .line 346
    :goto_10
    iput-boolean v9, v0, Lm0/d;->u:Z

    .line 347
    .line 348
    const/16 v9, 0x11

    .line 349
    .line 350
    if-lt v8, v9, :cond_12

    .line 351
    .line 352
    move v9, v7

    .line 353
    goto :goto_11

    .line 354
    :cond_12
    const/4 v9, 0x0

    .line 355
    :goto_11
    iput-boolean v9, v0, Lm0/d;->t:Z

    .line 356
    .line 357
    const/16 v9, 0x10

    .line 358
    .line 359
    if-lt v8, v9, :cond_13

    .line 360
    .line 361
    move v9, v7

    .line 362
    goto :goto_12

    .line 363
    :cond_13
    const/4 v9, 0x0

    .line 364
    :goto_12
    iput-boolean v9, v0, Lm0/d;->s:Z

    .line 365
    .line 366
    const/16 v9, 0xf

    .line 367
    .line 368
    if-lt v8, v9, :cond_14

    .line 369
    .line 370
    move v9, v7

    .line 371
    goto :goto_13

    .line 372
    :cond_14
    const/4 v9, 0x0

    .line 373
    :goto_13
    iput-boolean v9, v0, Lm0/d;->r:Z

    .line 374
    .line 375
    const/16 v9, 0xe

    .line 376
    .line 377
    if-lt v8, v9, :cond_15

    .line 378
    .line 379
    move v9, v7

    .line 380
    goto :goto_14

    .line 381
    :cond_15
    const/4 v9, 0x0

    .line 382
    :goto_14
    iput-boolean v9, v0, Lm0/d;->q:Z

    .line 383
    .line 384
    const/16 v9, 0xc

    .line 385
    .line 386
    if-lt v8, v9, :cond_16

    .line 387
    .line 388
    move v9, v7

    .line 389
    goto :goto_15

    .line 390
    :cond_16
    const/4 v9, 0x0

    .line 391
    :goto_15
    iput-boolean v9, v0, Lm0/d;->p:Z

    .line 392
    .line 393
    if-lt v8, v4, :cond_17

    .line 394
    .line 395
    move v4, v7

    .line 396
    goto :goto_16

    .line 397
    :cond_17
    const/4 v4, 0x0

    .line 398
    :goto_16
    iput-boolean v4, v0, Lm0/d;->o:Z

    .line 399
    .line 400
    const/16 v4, 0x8

    .line 401
    .line 402
    if-lt v8, v4, :cond_18

    .line 403
    .line 404
    move v4, v7

    .line 405
    goto :goto_17

    .line 406
    :cond_18
    const/4 v4, 0x0

    .line 407
    :goto_17
    iput-boolean v4, v0, Lm0/d;->n:Z

    .line 408
    .line 409
    if-lt v8, v3, :cond_19

    .line 410
    .line 411
    move v4, v7

    .line 412
    goto :goto_18

    .line 413
    :cond_19
    const/4 v4, 0x0

    .line 414
    :goto_18
    iput-boolean v4, v0, Lm0/d;->m:Z

    .line 415
    .line 416
    if-ge v8, v5, :cond_1a

    .line 417
    .line 418
    const-string v0, "BillingClient"

    .line 419
    .line 420
    const-string v4, "In-app billing API version 3 is not supported on this device."

    .line 421
    .line 422
    invoke-static {v0, v4}, Lcom/google/android/gms/internal/play_billing/q0;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 423
    .line 424
    .line 425
    const/16 v12, 0x24

    .line 426
    .line 427
    :cond_1a
    if-nez v13, :cond_1f

    .line 428
    .line 429
    iget-object v0, v2, Lm0/t;->b:Lm0/d;

    .line 430
    .line 431
    iget-object v4, v0, Lm0/d;->a:Ljava/lang/Object;

    .line 432
    .line 433
    monitor-enter v4
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    .line 434
    :try_start_4
    iget-object v0, v2, Lm0/t;->b:Lm0/d;

    .line 435
    .line 436
    iget v0, v0, Lm0/d;->b:I

    .line 437
    .line 438
    if-ne v0, v5, :cond_1b

    .line 439
    .line 440
    monitor-exit v4

    .line 441
    :goto_19
    const/4 v2, 0x0

    .line 442
    goto/16 :goto_29

    .line 443
    .line 444
    :catchall_1
    move-exception v0

    .line 445
    goto :goto_1d

    .line 446
    :cond_1b
    if-ne v6, v7, :cond_1c

    .line 447
    .line 448
    const/4 v0, 0x0

    .line 449
    goto :goto_1a

    .line 450
    :cond_1c
    move v0, v7

    .line 451
    :goto_1a
    iget-object v5, v2, Lm0/t;->b:Lm0/d;

    .line 452
    .line 453
    const/4 v8, 0x2

    .line 454
    invoke-virtual {v5, v8}, Lm0/d;->t(I)V

    .line 455
    .line 456
    .line 457
    iget-object v5, v2, Lm0/t;->b:Lm0/d;

    .line 458
    .line 459
    iget-object v5, v5, Lm0/d;->e:LS1/d;

    .line 460
    .line 461
    if-eqz v5, :cond_1d

    .line 462
    .line 463
    iget-object v5, v2, Lm0/t;->b:Lm0/d;

    .line 464
    .line 465
    iget-object v5, v5, Lm0/d;->e:LS1/d;

    .line 466
    .line 467
    goto :goto_1b

    .line 468
    :cond_1d
    const/4 v5, 0x0

    .line 469
    :goto_1b
    monitor-exit v4
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 470
    if-eqz v5, :cond_1e

    .line 471
    .line 472
    :try_start_5
    iget-object v4, v2, Lm0/t;->b:Lm0/d;

    .line 473
    .line 474
    iget-boolean v4, v4, Lm0/d;->x:Z

    .line 475
    .line 476
    invoke-virtual {v5, v4}, LS1/d;->g(Z)V
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_0

    .line 477
    .line 478
    .line 479
    :cond_1e
    :goto_1c
    const/4 v4, 0x0

    .line 480
    goto :goto_24

    .line 481
    :goto_1d
    :try_start_6
    monitor-exit v4
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 482
    :try_start_7
    throw v0

    .line 483
    :cond_1f
    if-ne v6, v7, :cond_20

    .line 484
    .line 485
    const/4 v0, 0x0

    .line 486
    goto :goto_1e

    .line 487
    :cond_20
    move v0, v7

    .line 488
    :goto_1e
    iget-object v4, v2, Lm0/t;->b:Lm0/d;

    .line 489
    .line 490
    const/4 v5, 0x0

    .line 491
    invoke-virtual {v4, v5}, Lm0/d;->t(I)V
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_0

    .line 492
    .line 493
    .line 494
    goto :goto_1c

    .line 495
    :catchall_2
    move-exception v0

    .line 496
    :try_start_8
    monitor-exit v9
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    .line 497
    :try_start_9
    throw v0
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_0

    .line 498
    :goto_1f
    if-ne v6, v7, :cond_21

    .line 499
    .line 500
    const/4 v4, 0x0

    .line 501
    goto :goto_20

    .line 502
    :cond_21
    move v4, v7

    .line 503
    :goto_20
    const-string v5, "BillingClient"

    .line 504
    .line 505
    const-string v6, "Exception while checking if billing is supported; try to reconnect"

    .line 506
    .line 507
    invoke-static {v5, v6, v0}, Lcom/google/android/gms/internal/play_billing/q0;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 508
    .line 509
    .line 510
    instance-of v5, v0, Landroid/os/DeadObjectException;

    .line 511
    .line 512
    const/16 v6, 0x2a

    .line 513
    .line 514
    if-eqz v5, :cond_22

    .line 515
    .line 516
    const/16 v5, 0x65

    .line 517
    .line 518
    :goto_21
    move v12, v5

    .line 519
    goto :goto_22

    .line 520
    :cond_22
    instance-of v5, v0, Landroid/os/RemoteException;

    .line 521
    .line 522
    if-eqz v5, :cond_23

    .line 523
    .line 524
    const/16 v5, 0x64

    .line 525
    .line 526
    goto :goto_21

    .line 527
    :cond_23
    instance-of v5, v0, Ljava/lang/SecurityException;

    .line 528
    .line 529
    if-eqz v5, :cond_24

    .line 530
    .line 531
    const/16 v5, 0x66

    .line 532
    .line 533
    goto :goto_21

    .line 534
    :cond_24
    move v12, v6

    .line 535
    :goto_22
    if-ne v12, v6, :cond_25

    .line 536
    .line 537
    invoke-static {v0}, Lm0/F;->a(Ljava/lang/Exception;)Ljava/lang/String;

    .line 538
    .line 539
    .line 540
    move-result-object v0

    .line 541
    goto :goto_23

    .line 542
    :cond_25
    const/4 v0, 0x0

    .line 543
    :goto_23
    iget-object v5, v2, Lm0/t;->b:Lm0/d;

    .line 544
    .line 545
    const/4 v6, 0x0

    .line 546
    invoke-virtual {v5, v6}, Lm0/d;->t(I)V

    .line 547
    .line 548
    .line 549
    move v13, v3

    .line 550
    move/from16 v16, v4

    .line 551
    .line 552
    move-object v4, v0

    .line 553
    move/from16 v0, v16

    .line 554
    .line 555
    :goto_24
    if-nez v13, :cond_27

    .line 556
    .line 557
    if-eq v7, v0, :cond_26

    .line 558
    .line 559
    :try_start_a
    iget-object v0, v2, Lm0/t;->b:Lm0/d;

    .line 560
    .line 561
    invoke-virtual {v0, v3}, Lm0/d;->J(I)V

    .line 562
    .line 563
    .line 564
    goto :goto_26

    .line 565
    :catchall_3
    move-exception v0

    .line 566
    goto :goto_25

    .line 567
    :cond_26
    iget-object v0, v2, Lm0/t;->b:Lm0/d;

    .line 568
    .line 569
    iget-object v0, v0, Lm0/d;->g:Lb2/a;

    .line 570
    .line 571
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/n2;->o()Lcom/google/android/gms/internal/play_billing/m2;

    .line 572
    .line 573
    .line 574
    move-result-object v3

    .line 575
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/W1;->r()Lcom/google/android/gms/internal/play_billing/V1;

    .line 576
    .line 577
    .line 578
    move-result-object v4

    .line 579
    const/4 v5, 0x0

    .line 580
    invoke-virtual {v4, v5}, Lcom/google/android/gms/internal/play_billing/V1;->e(I)V

    .line 581
    .line 582
    .line 583
    invoke-virtual {v3}, Lcom/google/android/gms/internal/play_billing/h1;->d()V

    .line 584
    .line 585
    .line 586
    iget-object v5, v3, Lcom/google/android/gms/internal/play_billing/h1;->g:Lcom/google/android/gms/internal/play_billing/i1;

    .line 587
    .line 588
    check-cast v5, Lcom/google/android/gms/internal/play_billing/n2;

    .line 589
    .line 590
    invoke-virtual {v4}, Lcom/google/android/gms/internal/play_billing/h1;->b()Lcom/google/android/gms/internal/play_billing/i1;

    .line 591
    .line 592
    .line 593
    move-result-object v4

    .line 594
    check-cast v4, Lcom/google/android/gms/internal/play_billing/W1;

    .line 595
    .line 596
    invoke-static {v5, v4}, Lcom/google/android/gms/internal/play_billing/n2;->n(Lcom/google/android/gms/internal/play_billing/n2;Lcom/google/android/gms/internal/play_billing/W1;)V

    .line 597
    .line 598
    .line 599
    invoke-virtual {v3}, Lcom/google/android/gms/internal/play_billing/h1;->b()Lcom/google/android/gms/internal/play_billing/i1;

    .line 600
    .line 601
    .line 602
    move-result-object v3

    .line 603
    check-cast v3, Lcom/google/android/gms/internal/play_billing/n2;

    .line 604
    .line 605
    invoke-virtual {v0, v3}, Lb2/a;->E(Lcom/google/android/gms/internal/play_billing/n2;)V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_3

    .line 606
    .line 607
    .line 608
    goto :goto_26

    .line 609
    :goto_25
    const-string v3, "BillingClient"

    .line 610
    .line 611
    const-string v4, "Unable to log."

    .line 612
    .line 613
    invoke-static {v3, v4, v0}, Lcom/google/android/gms/internal/play_billing/q0;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 614
    .line 615
    .line 616
    :goto_26
    sget-object v0, Lm0/H;->j:Lm0/h;

    .line 617
    .line 618
    invoke-virtual {v2, v0}, Lm0/t;->a(Lm0/h;)V

    .line 619
    .line 620
    .line 621
    goto/16 :goto_19

    .line 622
    .line 623
    :cond_27
    sget-object v5, Lm0/H;->a:Lm0/h;

    .line 624
    .line 625
    if-eq v7, v0, :cond_28

    .line 626
    .line 627
    :try_start_b
    iget-object v0, v2, Lm0/t;->b:Lm0/d;

    .line 628
    .line 629
    invoke-virtual {v0, v12, v3, v5, v4}, Lm0/d;->I(IILm0/h;Ljava/lang/String;)V

    .line 630
    .line 631
    .line 632
    goto :goto_28

    .line 633
    :catchall_4
    move-exception v0

    .line 634
    goto :goto_27

    .line 635
    :cond_28
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/W1;->r()Lcom/google/android/gms/internal/play_billing/V1;

    .line 636
    .line 637
    .line 638
    move-result-object v0

    .line 639
    iget v3, v5, Lm0/h;->a:I

    .line 640
    .line 641
    invoke-virtual {v0, v3}, Lcom/google/android/gms/internal/play_billing/V1;->e(I)V

    .line 642
    .line 643
    .line 644
    iget-object v3, v5, Lm0/h;->b:Ljava/lang/String;

    .line 645
    .line 646
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/h1;->d()V

    .line 647
    .line 648
    .line 649
    iget-object v5, v0, Lcom/google/android/gms/internal/play_billing/h1;->g:Lcom/google/android/gms/internal/play_billing/i1;

    .line 650
    .line 651
    check-cast v5, Lcom/google/android/gms/internal/play_billing/W1;

    .line 652
    .line 653
    invoke-static {v5, v3}, Lcom/google/android/gms/internal/play_billing/W1;->o(Lcom/google/android/gms/internal/play_billing/W1;Ljava/lang/String;)V

    .line 654
    .line 655
    .line 656
    invoke-virtual {v0, v12}, Lcom/google/android/gms/internal/play_billing/V1;->f(I)V

    .line 657
    .line 658
    .line 659
    if-eqz v4, :cond_29

    .line 660
    .line 661
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/h1;->d()V

    .line 662
    .line 663
    .line 664
    iget-object v3, v0, Lcom/google/android/gms/internal/play_billing/h1;->g:Lcom/google/android/gms/internal/play_billing/i1;

    .line 665
    .line 666
    check-cast v3, Lcom/google/android/gms/internal/play_billing/W1;

    .line 667
    .line 668
    invoke-static {v3, v4}, Lcom/google/android/gms/internal/play_billing/W1;->n(Lcom/google/android/gms/internal/play_billing/W1;Ljava/lang/String;)V

    .line 669
    .line 670
    .line 671
    :cond_29
    iget-object v3, v2, Lm0/t;->b:Lm0/d;

    .line 672
    .line 673
    iget-object v3, v3, Lm0/d;->g:Lb2/a;

    .line 674
    .line 675
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/n2;->o()Lcom/google/android/gms/internal/play_billing/m2;

    .line 676
    .line 677
    .line 678
    move-result-object v4

    .line 679
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/h1;->b()Lcom/google/android/gms/internal/play_billing/i1;

    .line 680
    .line 681
    .line 682
    move-result-object v0

    .line 683
    check-cast v0, Lcom/google/android/gms/internal/play_billing/W1;

    .line 684
    .line 685
    invoke-virtual {v4}, Lcom/google/android/gms/internal/play_billing/h1;->d()V

    .line 686
    .line 687
    .line 688
    iget-object v5, v4, Lcom/google/android/gms/internal/play_billing/h1;->g:Lcom/google/android/gms/internal/play_billing/i1;

    .line 689
    .line 690
    check-cast v5, Lcom/google/android/gms/internal/play_billing/n2;

    .line 691
    .line 692
    invoke-static {v5, v0}, Lcom/google/android/gms/internal/play_billing/n2;->n(Lcom/google/android/gms/internal/play_billing/n2;Lcom/google/android/gms/internal/play_billing/W1;)V

    .line 693
    .line 694
    .line 695
    invoke-virtual {v4}, Lcom/google/android/gms/internal/play_billing/h1;->b()Lcom/google/android/gms/internal/play_billing/i1;

    .line 696
    .line 697
    .line 698
    move-result-object v0

    .line 699
    check-cast v0, Lcom/google/android/gms/internal/play_billing/n2;

    .line 700
    .line 701
    invoke-virtual {v3, v0}, Lb2/a;->E(Lcom/google/android/gms/internal/play_billing/n2;)V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_4

    .line 702
    .line 703
    .line 704
    goto :goto_28

    .line 705
    :goto_27
    const-string v3, "BillingClient"

    .line 706
    .line 707
    const-string v4, "Unable to log."

    .line 708
    .line 709
    invoke-static {v3, v4, v0}, Lcom/google/android/gms/internal/play_billing/q0;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 710
    .line 711
    .line 712
    :goto_28
    sget-object v0, Lm0/H;->a:Lm0/h;

    .line 713
    .line 714
    invoke-virtual {v2, v0}, Lm0/t;->a(Lm0/h;)V

    .line 715
    .line 716
    .line 717
    goto/16 :goto_19

    .line 718
    .line 719
    :goto_29
    return-object v2

    .line 720
    :goto_2a
    :try_start_c
    monitor-exit v3
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_0

    .line 721
    throw v0
.end method
