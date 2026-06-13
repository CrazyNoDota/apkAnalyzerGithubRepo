.class public final synthetic LI1/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LW0/c;
.implements LW0/a;
.implements Lp1/c;
.implements Lb2/d;
.implements Lz0/b;
.implements Ly0/f;


# instance fields
.field public final synthetic f:I

.field public final synthetic g:Ljava/lang/Object;

.field public final synthetic h:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LI1/g;->f:I

    iput-object p1, p0, LI1/g;->g:Ljava/lang/Object;

    iput-object p3, p0, LI1/g;->h:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Lm0/h;Ljava/util/ArrayList;)V
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, LI1/g;->g:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v1, Li2/G;

    .line 6
    .line 7
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    invoke-virtual/range {p2 .. p2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    if-eqz v3, :cond_0

    .line 19
    .line 20
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    check-cast v3, Lm0/m;

    .line 25
    .line 26
    iget-object v4, v1, Li2/G;->k:Ljava/util/HashMap;

    .line 27
    .line 28
    iget-object v5, v3, Lm0/m;->c:Ljava/lang/String;

    .line 29
    .line 30
    invoke-virtual {v4, v5, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    invoke-static/range {p1 .. p1}, LM0/a;->s(Lm0/h;)Li2/l;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    new-instance v2, Ljava/util/ArrayList;

    .line 39
    .line 40
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 41
    .line 42
    .line 43
    invoke-virtual/range {p2 .. p2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 48
    .line 49
    .line 50
    move-result v4

    .line 51
    if-eqz v4, :cond_14

    .line 52
    .line 53
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v4

    .line 57
    check-cast v4, Lm0/m;

    .line 58
    .line 59
    iget-object v5, v4, Lm0/m;->e:Ljava/lang/String;

    .line 60
    .line 61
    iget-object v6, v4, Lm0/m;->d:Ljava/lang/String;

    .line 62
    .line 63
    invoke-static {v6}, LM0/a;->H(Ljava/lang/String;)Li2/t;

    .line 64
    .line 65
    .line 66
    move-result-object v6

    .line 67
    invoke-virtual {v4}, Lm0/m;->a()Lm0/j;

    .line 68
    .line 69
    .line 70
    move-result-object v7

    .line 71
    const-string v8, "Nonnull field \"priceCurrencyCode\" is null."

    .line 72
    .line 73
    const-string v9, "Nonnull field \"formattedPrice\" is null."

    .line 74
    .line 75
    if-nez v7, :cond_1

    .line 76
    .line 77
    const/4 v12, 0x0

    .line 78
    goto :goto_2

    .line 79
    :cond_1
    iget-wide v11, v7, Lm0/j;->b:J

    .line 80
    .line 81
    invoke-static {v11, v12}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 82
    .line 83
    .line 84
    move-result-object v11

    .line 85
    new-instance v12, Li2/n;

    .line 86
    .line 87
    invoke-direct {v12}, Ljava/lang/Object;-><init>()V

    .line 88
    .line 89
    .line 90
    iput-object v11, v12, Li2/n;->a:Ljava/lang/Long;

    .line 91
    .line 92
    iget-object v11, v7, Lm0/j;->a:Ljava/lang/String;

    .line 93
    .line 94
    if-eqz v11, :cond_13

    .line 95
    .line 96
    iput-object v11, v12, Li2/n;->b:Ljava/lang/String;

    .line 97
    .line 98
    iget-object v7, v7, Lm0/j;->c:Ljava/lang/String;

    .line 99
    .line 100
    if-eqz v7, :cond_12

    .line 101
    .line 102
    iput-object v7, v12, Li2/n;->c:Ljava/lang/String;

    .line 103
    .line 104
    :goto_2
    iget-object v7, v4, Lm0/m;->j:Ljava/util/ArrayList;

    .line 105
    .line 106
    if-nez v7, :cond_2

    .line 107
    .line 108
    move-object/from16 v18, v1

    .line 109
    .line 110
    move-object/from16 v19, v2

    .line 111
    .line 112
    move-object/from16 p2, v3

    .line 113
    .line 114
    move-object/from16 v20, v12

    .line 115
    .line 116
    const/4 v10, 0x0

    .line 117
    goto/16 :goto_7

    .line 118
    .line 119
    :cond_2
    new-instance v11, Ljava/util/ArrayList;

    .line 120
    .line 121
    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    .line 122
    .line 123
    .line 124
    invoke-interface {v7}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 125
    .line 126
    .line 127
    move-result-object v7

    .line 128
    :goto_3
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 129
    .line 130
    .line 131
    move-result v13

    .line 132
    if-eqz v13, :cond_d

    .line 133
    .line 134
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object v13

    .line 138
    check-cast v13, Lm0/l;

    .line 139
    .line 140
    iget-object v14, v13, Lm0/l;->b:Ljava/lang/String;

    .line 141
    .line 142
    iget-object v15, v13, Lm0/l;->e:Ljava/util/ArrayList;

    .line 143
    .line 144
    new-instance v10, Ljava/util/ArrayList;

    .line 145
    .line 146
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 147
    .line 148
    .line 149
    move-object/from16 p2, v3

    .line 150
    .line 151
    iget-object v3, v13, Lm0/l;->d:LT/J;

    .line 152
    .line 153
    iget-object v3, v3, LT/J;->a:Ljava/util/ArrayList;

    .line 154
    .line 155
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 156
    .line 157
    .line 158
    move-result-object v3

    .line 159
    :goto_4
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 160
    .line 161
    .line 162
    move-result v16

    .line 163
    if-eqz v16, :cond_8

    .line 164
    .line 165
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object v16

    .line 169
    move-object/from16 v17, v3

    .line 170
    .line 171
    move-object/from16 v3, v16

    .line 172
    .line 173
    check-cast v3, Lm0/k;

    .line 174
    .line 175
    move-object/from16 v16, v7

    .line 176
    .line 177
    iget-object v7, v3, Lm0/k;->a:Ljava/lang/String;

    .line 178
    .line 179
    move-object/from16 v18, v1

    .line 180
    .line 181
    iget-wide v0, v3, Lm0/k;->b:J

    .line 182
    .line 183
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 184
    .line 185
    .line 186
    move-result-object v0

    .line 187
    iget v1, v3, Lm0/k;->e:I

    .line 188
    .line 189
    move-object/from16 v19, v2

    .line 190
    .line 191
    int-to-long v1, v1

    .line 192
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 193
    .line 194
    .line 195
    move-result-object v1

    .line 196
    const/4 v2, 0x1

    .line 197
    move-object/from16 v20, v12

    .line 198
    .line 199
    iget v12, v3, Lm0/k;->f:I

    .line 200
    .line 201
    if-eq v12, v2, :cond_4

    .line 202
    .line 203
    const/4 v2, 0x2

    .line 204
    if-eq v12, v2, :cond_3

    .line 205
    .line 206
    sget-object v2, Li2/A;->i:Li2/A;

    .line 207
    .line 208
    goto :goto_5

    .line 209
    :cond_3
    sget-object v2, Li2/A;->g:Li2/A;

    .line 210
    .line 211
    goto :goto_5

    .line 212
    :cond_4
    sget-object v2, Li2/A;->h:Li2/A;

    .line 213
    .line 214
    :goto_5
    new-instance v12, Li2/q;

    .line 215
    .line 216
    invoke-direct {v12}, Ljava/lang/Object;-><init>()V

    .line 217
    .line 218
    .line 219
    iput-object v1, v12, Li2/q;->a:Ljava/lang/Long;

    .line 220
    .line 221
    iput-object v2, v12, Li2/q;->b:Li2/A;

    .line 222
    .line 223
    iput-object v0, v12, Li2/q;->c:Ljava/lang/Long;

    .line 224
    .line 225
    iget-object v0, v3, Lm0/k;->d:Ljava/lang/String;

    .line 226
    .line 227
    if-eqz v0, :cond_7

    .line 228
    .line 229
    iput-object v0, v12, Li2/q;->d:Ljava/lang/String;

    .line 230
    .line 231
    if-eqz v7, :cond_6

    .line 232
    .line 233
    iput-object v7, v12, Li2/q;->e:Ljava/lang/String;

    .line 234
    .line 235
    iget-object v0, v3, Lm0/k;->c:Ljava/lang/String;

    .line 236
    .line 237
    if-eqz v0, :cond_5

    .line 238
    .line 239
    iput-object v0, v12, Li2/q;->f:Ljava/lang/String;

    .line 240
    .line 241
    invoke-virtual {v10, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 242
    .line 243
    .line 244
    move-object/from16 v0, p0

    .line 245
    .line 246
    move-object/from16 v7, v16

    .line 247
    .line 248
    move-object/from16 v3, v17

    .line 249
    .line 250
    move-object/from16 v1, v18

    .line 251
    .line 252
    move-object/from16 v2, v19

    .line 253
    .line 254
    move-object/from16 v12, v20

    .line 255
    .line 256
    goto :goto_4

    .line 257
    :cond_5
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 258
    .line 259
    invoke-direct {v0, v8}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 260
    .line 261
    .line 262
    throw v0

    .line 263
    :cond_6
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 264
    .line 265
    invoke-direct {v0, v9}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 266
    .line 267
    .line 268
    throw v0

    .line 269
    :cond_7
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 270
    .line 271
    const-string v1, "Nonnull field \"billingPeriod\" is null."

    .line 272
    .line 273
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 274
    .line 275
    .line 276
    throw v0

    .line 277
    :cond_8
    move-object/from16 v18, v1

    .line 278
    .line 279
    move-object/from16 v19, v2

    .line 280
    .line 281
    move-object/from16 v16, v7

    .line 282
    .line 283
    move-object/from16 v20, v12

    .line 284
    .line 285
    iget-object v0, v13, Lm0/l;->f:LB/l;

    .line 286
    .line 287
    if-nez v0, :cond_9

    .line 288
    .line 289
    const/4 v2, 0x0

    .line 290
    goto :goto_6

    .line 291
    :cond_9
    iget v1, v0, LB/l;->b:I

    .line 292
    .line 293
    int-to-long v1, v1

    .line 294
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 295
    .line 296
    .line 297
    move-result-object v1

    .line 298
    iget v0, v0, LB/l;->c:I

    .line 299
    .line 300
    int-to-long v2, v0

    .line 301
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 302
    .line 303
    .line 304
    move-result-object v0

    .line 305
    new-instance v2, Li2/m;

    .line 306
    .line 307
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 308
    .line 309
    .line 310
    iput-object v1, v2, Li2/m;->a:Ljava/lang/Long;

    .line 311
    .line 312
    iput-object v0, v2, Li2/m;->b:Ljava/lang/Long;

    .line 313
    .line 314
    :goto_6
    new-instance v0, Li2/C;

    .line 315
    .line 316
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 317
    .line 318
    .line 319
    iget-object v1, v13, Lm0/l;->a:Ljava/lang/String;

    .line 320
    .line 321
    if-eqz v1, :cond_c

    .line 322
    .line 323
    iput-object v1, v0, Li2/C;->a:Ljava/lang/String;

    .line 324
    .line 325
    iput-object v14, v0, Li2/C;->b:Ljava/lang/String;

    .line 326
    .line 327
    iget-object v1, v13, Lm0/l;->c:Ljava/lang/String;

    .line 328
    .line 329
    if-eqz v1, :cond_b

    .line 330
    .line 331
    iput-object v1, v0, Li2/C;->c:Ljava/lang/String;

    .line 332
    .line 333
    if-eqz v15, :cond_a

    .line 334
    .line 335
    iput-object v15, v0, Li2/C;->d:Ljava/util/List;

    .line 336
    .line 337
    iput-object v10, v0, Li2/C;->e:Ljava/util/List;

    .line 338
    .line 339
    iput-object v2, v0, Li2/C;->f:Li2/m;

    .line 340
    .line 341
    invoke-virtual {v11, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 342
    .line 343
    .line 344
    move-object/from16 v0, p0

    .line 345
    .line 346
    move-object/from16 v3, p2

    .line 347
    .line 348
    move-object/from16 v7, v16

    .line 349
    .line 350
    move-object/from16 v1, v18

    .line 351
    .line 352
    move-object/from16 v2, v19

    .line 353
    .line 354
    move-object/from16 v12, v20

    .line 355
    .line 356
    goto/16 :goto_3

    .line 357
    .line 358
    :cond_a
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 359
    .line 360
    const-string v1, "Nonnull field \"offerTags\" is null."

    .line 361
    .line 362
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 363
    .line 364
    .line 365
    throw v0

    .line 366
    :cond_b
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 367
    .line 368
    const-string v1, "Nonnull field \"offerToken\" is null."

    .line 369
    .line 370
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 371
    .line 372
    .line 373
    throw v0

    .line 374
    :cond_c
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 375
    .line 376
    const-string v1, "Nonnull field \"basePlanId\" is null."

    .line 377
    .line 378
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 379
    .line 380
    .line 381
    throw v0

    .line 382
    :cond_d
    move-object/from16 v18, v1

    .line 383
    .line 384
    move-object/from16 v19, v2

    .line 385
    .line 386
    move-object/from16 p2, v3

    .line 387
    .line 388
    move-object/from16 v20, v12

    .line 389
    .line 390
    move-object v10, v11

    .line 391
    :goto_7
    new-instance v0, Li2/r;

    .line 392
    .line 393
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 394
    .line 395
    .line 396
    iget-object v1, v4, Lm0/m;->g:Ljava/lang/String;

    .line 397
    .line 398
    if-eqz v1, :cond_11

    .line 399
    .line 400
    iput-object v1, v0, Li2/r;->a:Ljava/lang/String;

    .line 401
    .line 402
    iget-object v1, v4, Lm0/m;->f:Ljava/lang/String;

    .line 403
    .line 404
    if-eqz v1, :cond_10

    .line 405
    .line 406
    iput-object v1, v0, Li2/r;->b:Ljava/lang/String;

    .line 407
    .line 408
    iget-object v1, v4, Lm0/m;->c:Ljava/lang/String;

    .line 409
    .line 410
    if-eqz v1, :cond_f

    .line 411
    .line 412
    iput-object v1, v0, Li2/r;->c:Ljava/lang/String;

    .line 413
    .line 414
    iput-object v6, v0, Li2/r;->d:Li2/t;

    .line 415
    .line 416
    if-eqz v5, :cond_e

    .line 417
    .line 418
    iput-object v5, v0, Li2/r;->e:Ljava/lang/String;

    .line 419
    .line 420
    move-object/from16 v12, v20

    .line 421
    .line 422
    iput-object v12, v0, Li2/r;->f:Li2/n;

    .line 423
    .line 424
    iput-object v10, v0, Li2/r;->g:Ljava/util/List;

    .line 425
    .line 426
    move-object/from16 v1, v19

    .line 427
    .line 428
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 429
    .line 430
    .line 431
    move-object/from16 v0, p0

    .line 432
    .line 433
    move-object/from16 v3, p2

    .line 434
    .line 435
    move-object v2, v1

    .line 436
    move-object/from16 v1, v18

    .line 437
    .line 438
    goto/16 :goto_1

    .line 439
    .line 440
    :cond_e
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 441
    .line 442
    const-string v1, "Nonnull field \"title\" is null."

    .line 443
    .line 444
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 445
    .line 446
    .line 447
    throw v0

    .line 448
    :cond_f
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 449
    .line 450
    const-string v1, "Nonnull field \"productId\" is null."

    .line 451
    .line 452
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 453
    .line 454
    .line 455
    throw v0

    .line 456
    :cond_10
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 457
    .line 458
    const-string v1, "Nonnull field \"name\" is null."

    .line 459
    .line 460
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 461
    .line 462
    .line 463
    throw v0

    .line 464
    :cond_11
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 465
    .line 466
    const-string v1, "Nonnull field \"description\" is null."

    .line 467
    .line 468
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 469
    .line 470
    .line 471
    throw v0

    .line 472
    :cond_12
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 473
    .line 474
    invoke-direct {v0, v8}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 475
    .line 476
    .line 477
    throw v0

    .line 478
    :cond_13
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 479
    .line 480
    invoke-direct {v0, v9}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 481
    .line 482
    .line 483
    throw v0

    .line 484
    :cond_14
    move-object/from16 v18, v1

    .line 485
    .line 486
    move-object v1, v2

    .line 487
    new-instance v0, Li2/s;

    .line 488
    .line 489
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 490
    .line 491
    .line 492
    move-object/from16 v2, v18

    .line 493
    .line 494
    iput-object v2, v0, Li2/s;->a:Li2/l;

    .line 495
    .line 496
    iput-object v1, v0, Li2/s;->b:Ljava/util/List;

    .line 497
    .line 498
    move-object/from16 v1, p0

    .line 499
    .line 500
    iget-object v2, v1, LI1/g;->h:Ljava/lang/Object;

    .line 501
    .line 502
    check-cast v2, Lg2/g;

    .line 503
    .line 504
    invoke-virtual {v2, v0}, Lg2/g;->a(Ljava/lang/Object;)V

    .line 505
    .line 506
    .line 507
    return-void
.end method

.method public apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, Landroid/database/sqlite/SQLiteDatabase;

    .line 3
    .line 4
    iget-object p1, p0, LI1/g;->g:Ljava/lang/Object;

    .line 5
    .line 6
    check-cast p1, Ly0/h;

    .line 7
    .line 8
    iget-object v1, p1, Ly0/h;->i:Ly0/a;

    .line 9
    .line 10
    iget v2, v1, Ly0/a;->b:I

    .line 11
    .line 12
    iget-object v3, p0, LI1/g;->h:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v3, Lr0/i;

    .line 15
    .line 16
    invoke-virtual {p1, v0, v3, v2}, Ly0/h;->d(Landroid/database/sqlite/SQLiteDatabase;Lr0/i;I)Ljava/util/ArrayList;

    .line 17
    .line 18
    .line 19
    move-result-object v8

    .line 20
    invoke-static {}, Lo0/d;->values()[Lo0/d;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    array-length v4, v2

    .line 25
    const/4 v9, 0x0

    .line 26
    move v5, v9

    .line 27
    :goto_0
    if-ge v5, v4, :cond_3

    .line 28
    .line 29
    aget-object v6, v2, v5

    .line 30
    .line 31
    iget-object v7, v3, Lr0/i;->c:Lo0/d;

    .line 32
    .line 33
    if-ne v6, v7, :cond_0

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_0
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 37
    .line 38
    .line 39
    move-result v7

    .line 40
    iget v10, v1, Ly0/a;->b:I

    .line 41
    .line 42
    sub-int/2addr v10, v7

    .line 43
    if-gtz v10, :cond_1

    .line 44
    .line 45
    goto :goto_2

    .line 46
    :cond_1
    invoke-static {}, Lr0/i;->a()Lk2/h;

    .line 47
    .line 48
    .line 49
    move-result-object v7

    .line 50
    iget-object v11, v3, Lr0/i;->a:Ljava/lang/String;

    .line 51
    .line 52
    invoke-virtual {v7, v11}, Lk2/h;->x(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    if-eqz v6, :cond_2

    .line 56
    .line 57
    iput-object v6, v7, Lk2/h;->i:Ljava/lang/Object;

    .line 58
    .line 59
    iget-object v6, v3, Lr0/i;->b:[B

    .line 60
    .line 61
    iput-object v6, v7, Lk2/h;->h:Ljava/lang/Object;

    .line 62
    .line 63
    invoke-virtual {v7}, Lk2/h;->r()Lr0/i;

    .line 64
    .line 65
    .line 66
    move-result-object v6

    .line 67
    invoke-virtual {p1, v0, v6, v10}, Ly0/h;->d(Landroid/database/sqlite/SQLiteDatabase;Lr0/i;I)Ljava/util/ArrayList;

    .line 68
    .line 69
    .line 70
    move-result-object v6

    .line 71
    invoke-virtual {v8, v6}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 72
    .line 73
    .line 74
    :goto_1
    add-int/lit8 v5, v5, 0x1

    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_2
    new-instance p1, Ljava/lang/NullPointerException;

    .line 78
    .line 79
    const-string v0, "Null priority"

    .line 80
    .line 81
    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    throw p1

    .line 85
    :cond_3
    :goto_2
    new-instance p1, Ljava/util/HashMap;

    .line 86
    .line 87
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 88
    .line 89
    .line 90
    new-instance v1, Ljava/lang/StringBuilder;

    .line 91
    .line 92
    const-string v2, "event_id IN ("

    .line 93
    .line 94
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    move v2, v9

    .line 98
    :goto_3
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 99
    .line 100
    .line 101
    move-result v3

    .line 102
    const/4 v10, 0x1

    .line 103
    if-ge v2, v3, :cond_5

    .line 104
    .line 105
    invoke-virtual {v8, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v3

    .line 109
    check-cast v3, Ly0/b;

    .line 110
    .line 111
    iget-wide v3, v3, Ly0/b;->a:J

    .line 112
    .line 113
    invoke-virtual {v1, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 117
    .line 118
    .line 119
    move-result v3

    .line 120
    sub-int/2addr v3, v10

    .line 121
    if-ge v2, v3, :cond_4

    .line 122
    .line 123
    const/16 v3, 0x2c

    .line 124
    .line 125
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    :cond_4
    add-int/lit8 v2, v2, 0x1

    .line 129
    .line 130
    goto :goto_3

    .line 131
    :cond_5
    const/16 v2, 0x29

    .line 132
    .line 133
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    const-string v2, "value"

    .line 137
    .line 138
    const-string v3, "event_id"

    .line 139
    .line 140
    const-string v4, "name"

    .line 141
    .line 142
    filled-new-array {v3, v4, v2}, [Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v2

    .line 146
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v3

    .line 150
    const/4 v6, 0x0

    .line 151
    const/4 v7, 0x0

    .line 152
    const-string v1, "event_metadata"

    .line 153
    .line 154
    const/4 v4, 0x0

    .line 155
    const/4 v5, 0x0

    .line 156
    invoke-virtual/range {v0 .. v7}, Landroid/database/sqlite/SQLiteDatabase;->query(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 157
    .line 158
    .line 159
    move-result-object v0

    .line 160
    :goto_4
    :try_start_0
    invoke-interface {v0}, Landroid/database/Cursor;->moveToNext()Z

    .line 161
    .line 162
    .line 163
    move-result v1

    .line 164
    if-eqz v1, :cond_7

    .line 165
    .line 166
    invoke-interface {v0, v9}, Landroid/database/Cursor;->getLong(I)J

    .line 167
    .line 168
    .line 169
    move-result-wide v1

    .line 170
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 171
    .line 172
    .line 173
    move-result-object v3

    .line 174
    invoke-virtual {p1, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    move-result-object v3

    .line 178
    check-cast v3, Ljava/util/Set;

    .line 179
    .line 180
    if-nez v3, :cond_6

    .line 181
    .line 182
    new-instance v3, Ljava/util/HashSet;

    .line 183
    .line 184
    invoke-direct {v3}, Ljava/util/HashSet;-><init>()V

    .line 185
    .line 186
    .line 187
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 188
    .line 189
    .line 190
    move-result-object v1

    .line 191
    invoke-virtual {p1, v1, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    :cond_6
    new-instance v1, Ly0/g;

    .line 195
    .line 196
    invoke-interface {v0, v10}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    move-result-object v2

    .line 200
    const/4 v4, 0x2

    .line 201
    invoke-interface {v0, v4}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object v4

    .line 205
    invoke-direct {v1, v2, v4}, Ly0/g;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 206
    .line 207
    .line 208
    invoke-interface {v3, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 209
    .line 210
    .line 211
    goto :goto_4

    .line 212
    :cond_7
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    .line 213
    .line 214
    .line 215
    invoke-virtual {v8}, Ljava/util/ArrayList;->listIterator()Ljava/util/ListIterator;

    .line 216
    .line 217
    .line 218
    move-result-object v0

    .line 219
    :goto_5
    invoke-interface {v0}, Ljava/util/ListIterator;->hasNext()Z

    .line 220
    .line 221
    .line 222
    move-result v1

    .line 223
    if-eqz v1, :cond_a

    .line 224
    .line 225
    invoke-interface {v0}, Ljava/util/ListIterator;->next()Ljava/lang/Object;

    .line 226
    .line 227
    .line 228
    move-result-object v1

    .line 229
    check-cast v1, Ly0/b;

    .line 230
    .line 231
    iget-wide v2, v1, Ly0/b;->a:J

    .line 232
    .line 233
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 234
    .line 235
    .line 236
    move-result-object v2

    .line 237
    invoke-virtual {p1, v2}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 238
    .line 239
    .line 240
    move-result v2

    .line 241
    if-nez v2, :cond_8

    .line 242
    .line 243
    goto :goto_5

    .line 244
    :cond_8
    iget-object v2, v1, Ly0/b;->c:Lr0/h;

    .line 245
    .line 246
    invoke-virtual {v2}, Lr0/h;->c()Le1/n;

    .line 247
    .line 248
    .line 249
    move-result-object v2

    .line 250
    iget-wide v3, v1, Ly0/b;->a:J

    .line 251
    .line 252
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 253
    .line 254
    .line 255
    move-result-object v5

    .line 256
    invoke-virtual {p1, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 257
    .line 258
    .line 259
    move-result-object v5

    .line 260
    check-cast v5, Ljava/util/Set;

    .line 261
    .line 262
    invoke-interface {v5}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 263
    .line 264
    .line 265
    move-result-object v5

    .line 266
    :goto_6
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 267
    .line 268
    .line 269
    move-result v6

    .line 270
    if-eqz v6, :cond_9

    .line 271
    .line 272
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 273
    .line 274
    .line 275
    move-result-object v6

    .line 276
    check-cast v6, Ly0/g;

    .line 277
    .line 278
    iget-object v7, v6, Ly0/g;->a:Ljava/lang/String;

    .line 279
    .line 280
    iget-object v6, v6, Ly0/g;->b:Ljava/lang/String;

    .line 281
    .line 282
    invoke-virtual {v2, v7, v6}, Le1/n;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 283
    .line 284
    .line 285
    goto :goto_6

    .line 286
    :cond_9
    invoke-virtual {v2}, Le1/n;->i()Lr0/h;

    .line 287
    .line 288
    .line 289
    move-result-object v2

    .line 290
    new-instance v5, Ly0/b;

    .line 291
    .line 292
    iget-object v1, v1, Ly0/b;->b:Lr0/i;

    .line 293
    .line 294
    invoke-direct {v5, v3, v4, v1, v2}, Ly0/b;-><init>(JLr0/i;Lr0/h;)V

    .line 295
    .line 296
    .line 297
    invoke-interface {v0, v5}, Ljava/util/ListIterator;->set(Ljava/lang/Object;)V

    .line 298
    .line 299
    .line 300
    goto :goto_5

    .line 301
    :cond_a
    return-object v8

    .line 302
    :catchall_0
    move-exception p1

    .line 303
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    .line 304
    .line 305
    .line 306
    throw p1
.end method

.method public b(Lb2/a;)V
    .locals 8

    .line 1
    iget-object v0, p0, LI1/g;->g:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ly1/d;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    iget-object v0, p1, Lb2/a;->g:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, Lorg/json/JSONObject;

    .line 11
    .line 12
    const-string v1, "externalTransactionToken"

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    const-string v2, "originalExternalTransactionId"

    .line 19
    .line 20
    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    const/4 v3, 0x0

    .line 29
    if-eqz v2, :cond_0

    .line 30
    .line 31
    move-object v0, v3

    .line 32
    :cond_0
    iget-object p1, p1, Lb2/a;->h:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast p1, Ljava/util/ArrayList;

    .line 35
    .line 36
    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    if-eqz v2, :cond_1

    .line 41
    .line 42
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    goto :goto_1

    .line 47
    :cond_1
    new-instance v2, Ljava/util/ArrayList;

    .line 48
    .line 49
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 50
    .line 51
    .line 52
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 57
    .line 58
    .line 59
    move-result v4

    .line 60
    if-eqz v4, :cond_3

    .line 61
    .line 62
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v4

    .line 66
    check-cast v4, Lm0/o;

    .line 67
    .line 68
    iget-object v5, v4, Lm0/o;->a:Ljava/lang/String;

    .line 69
    .line 70
    iget-object v6, v4, Lm0/o;->b:Ljava/lang/String;

    .line 71
    .line 72
    invoke-static {v6}, LM0/a;->H(Ljava/lang/String;)Li2/t;

    .line 73
    .line 74
    .line 75
    move-result-object v6

    .line 76
    new-instance v7, Li2/E;

    .line 77
    .line 78
    invoke-direct {v7}, Ljava/lang/Object;-><init>()V

    .line 79
    .line 80
    .line 81
    if-eqz v5, :cond_2

    .line 82
    .line 83
    iput-object v5, v7, Li2/E;->a:Ljava/lang/String;

    .line 84
    .line 85
    iget-object v4, v4, Lm0/o;->c:Ljava/lang/String;

    .line 86
    .line 87
    iput-object v4, v7, Li2/E;->b:Ljava/lang/String;

    .line 88
    .line 89
    iput-object v6, v7, Li2/E;->c:Li2/t;

    .line 90
    .line 91
    invoke-virtual {v2, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    goto :goto_0

    .line 95
    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 96
    .line 97
    const-string v0, "Nonnull field \"id\" is null."

    .line 98
    .line 99
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    throw p1

    .line 103
    :cond_3
    move-object p1, v2

    .line 104
    :goto_1
    new-instance v2, Li2/D;

    .line 105
    .line 106
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 107
    .line 108
    .line 109
    iput-object v0, v2, Li2/D;->a:Ljava/lang/String;

    .line 110
    .line 111
    if-eqz v1, :cond_5

    .line 112
    .line 113
    iput-object v1, v2, Li2/D;->b:Ljava/lang/String;

    .line 114
    .line 115
    if-eqz p1, :cond_4

    .line 116
    .line 117
    iput-object p1, v2, Li2/D;->c:Ljava/util/List;

    .line 118
    .line 119
    new-instance p1, LG0/f;

    .line 120
    .line 121
    const/16 v0, 0xc

    .line 122
    .line 123
    invoke-direct {p1, v0}, LG0/f;-><init>(I)V

    .line 124
    .line 125
    .line 126
    iget-object v0, p0, LI1/g;->h:Ljava/lang/Object;

    .line 127
    .line 128
    check-cast v0, Lb0/o;

    .line 129
    .line 130
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 131
    .line 132
    .line 133
    new-instance v1, LI1/C;

    .line 134
    .line 135
    sget-object v4, Li2/d;->d:Li2/d;

    .line 136
    .line 137
    iget-object v0, v0, Lb0/o;->g:Ljava/lang/Object;

    .line 138
    .line 139
    check-cast v0, Lb2/g;

    .line 140
    .line 141
    const-string v5, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseCallbackApi.userSelectedalternativeBilling"

    .line 142
    .line 143
    invoke-direct {v1, v0, v5, v4, v3}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 144
    .line 145
    .line 146
    new-instance v0, Ljava/util/ArrayList;

    .line 147
    .line 148
    invoke-static {v2}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 149
    .line 150
    .line 151
    move-result-object v2

    .line 152
    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 153
    .line 154
    .line 155
    new-instance v2, LI1/g;

    .line 156
    .line 157
    const/16 v3, 0x9

    .line 158
    .line 159
    invoke-direct {v2, p1, v3, v5}, LI1/g;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 160
    .line 161
    .line 162
    invoke-virtual {v1, v0, v2}, LI1/C;->o(Ljava/lang/Object;Lb2/d;)V

    .line 163
    .line 164
    .line 165
    return-void

    .line 166
    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 167
    .line 168
    const-string v0, "Nonnull field \"products\" is null."

    .line 169
    .line 170
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 171
    .line 172
    .line 173
    throw p1

    .line 174
    :cond_5
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 175
    .line 176
    const-string v0, "Nonnull field \"externalTransactionToken\" is null."

    .line 177
    .line 178
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 179
    .line 180
    .line 181
    throw p1
.end method

.method public c(LW0/h;)V
    .locals 5

    .line 1
    iget v0, p0, LI1/g;->f:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LI1/g;->g:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lh2/f;

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1}, LW0/h;->f()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    iget-object v1, p0, LI1/g;->h:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v1, LM1/c;

    .line 20
    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    invoke-virtual {p1}, LW0/h;->c()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {v1, p1}, LM1/c;->b(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    goto :goto_2

    .line 31
    :cond_0
    invoke-virtual {p1}, LW0/h;->b()Ljava/lang/Exception;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    if-eqz p1, :cond_1

    .line 36
    .line 37
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    goto :goto_0

    .line 42
    :cond_1
    const/4 v0, 0x0

    .line 43
    :goto_0
    new-instance v2, Ljava/util/HashMap;

    .line 44
    .line 45
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 46
    .line 47
    .line 48
    const-string v3, "code"

    .line 49
    .line 50
    const-string v4, "unknown"

    .line 51
    .line 52
    invoke-virtual {v2, v3, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    const-string v3, "message"

    .line 56
    .line 57
    if-eqz p1, :cond_2

    .line 58
    .line 59
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    invoke-virtual {v2, v3, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_2
    const-string p1, "An unknown error has occurred."

    .line 68
    .line 69
    invoke-virtual {v2, v3, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    :goto_1
    const-string p1, "firebase_messaging"

    .line 73
    .line 74
    invoke-virtual {v1, p1, v0, v2}, LM1/c;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    :goto_2
    return-void

    .line 78
    :pswitch_0
    iget-object p1, p0, LI1/g;->g:Ljava/lang/Object;

    .line 79
    .line 80
    check-cast p1, LI1/i;

    .line 81
    .line 82
    iget-object v0, p0, LI1/g;->h:Ljava/lang/Object;

    .line 83
    .line 84
    check-cast v0, Landroid/content/Intent;

    .line 85
    .line 86
    invoke-virtual {p1, v0}, LI1/i;->a(Landroid/content/Intent;)V

    .line 87
    .line 88
    .line 89
    return-void

    .line 90
    nop

    .line 91
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public d(Le1/n;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget v0, p0, LI1/g;->f:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LI1/g;->g:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Ljava/lang/String;

    .line 9
    .line 10
    iget-object v1, p0, LI1/g;->h:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v1, Lp1/a;

    .line 13
    .line 14
    :try_start_0
    invoke-static {v0}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    iget-object v0, v1, Lp1/a;->f:Lp1/c;

    .line 18
    .line 19
    invoke-interface {v0, p1}, Lp1/c;->d(Le1/n;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 24
    .line 25
    .line 26
    return-object p1

    .line 27
    :catchall_0
    move-exception p1

    .line 28
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 29
    .line 30
    .line 31
    throw p1

    .line 32
    :pswitch_0
    const-class v0, Landroid/content/Context;

    .line 33
    .line 34
    invoke-virtual {p1, v0}, Le1/n;->a(Ljava/lang/Class;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    check-cast p1, Landroid/content/Context;

    .line 39
    .line 40
    iget-object v0, p0, LI1/g;->h:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast v0, LB/c;

    .line 43
    .line 44
    iget v0, v0, LB/c;->f:I

    .line 45
    .line 46
    packed-switch v0, :pswitch_data_1

    .line 47
    .line 48
    .line 49
    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-virtual {v0, p1}, Landroid/content/pm/PackageManager;->getInstallerPackageName(Ljava/lang/String;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    if-eqz p1, :cond_0

    .line 62
    .line 63
    invoke-static {p1}, Lcom/google/firebase/FirebaseCommonRegistrar;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    goto/16 :goto_0

    .line 68
    .line 69
    :cond_0
    const-string p1, ""

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :pswitch_1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 73
    .line 74
    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    const-string v2, "android.hardware.type.television"

    .line 79
    .line 80
    invoke-virtual {v1, v2}, Landroid/content/pm/PackageManager;->hasSystemFeature(Ljava/lang/String;)Z

    .line 81
    .line 82
    .line 83
    move-result v1

    .line 84
    if-eqz v1, :cond_1

    .line 85
    .line 86
    const-string p1, "tv"

    .line 87
    .line 88
    goto :goto_0

    .line 89
    :cond_1
    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    const-string v2, "android.hardware.type.watch"

    .line 94
    .line 95
    invoke-virtual {v1, v2}, Landroid/content/pm/PackageManager;->hasSystemFeature(Ljava/lang/String;)Z

    .line 96
    .line 97
    .line 98
    move-result v1

    .line 99
    if-eqz v1, :cond_2

    .line 100
    .line 101
    const-string p1, "watch"

    .line 102
    .line 103
    goto :goto_0

    .line 104
    :cond_2
    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    const-string v2, "android.hardware.type.automotive"

    .line 109
    .line 110
    invoke-virtual {v1, v2}, Landroid/content/pm/PackageManager;->hasSystemFeature(Ljava/lang/String;)Z

    .line 111
    .line 112
    .line 113
    move-result v1

    .line 114
    if-eqz v1, :cond_3

    .line 115
    .line 116
    const-string p1, "auto"

    .line 117
    .line 118
    goto :goto_0

    .line 119
    :cond_3
    const/16 v1, 0x1a

    .line 120
    .line 121
    if-lt v0, v1, :cond_4

    .line 122
    .line 123
    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    const-string v0, "android.hardware.type.embedded"

    .line 128
    .line 129
    invoke-virtual {p1, v0}, Landroid/content/pm/PackageManager;->hasSystemFeature(Ljava/lang/String;)Z

    .line 130
    .line 131
    .line 132
    move-result p1

    .line 133
    if-eqz p1, :cond_4

    .line 134
    .line 135
    const-string p1, "embedded"

    .line 136
    .line 137
    goto :goto_0

    .line 138
    :cond_4
    const-string p1, ""

    .line 139
    .line 140
    goto :goto_0

    .line 141
    :pswitch_2
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    if-eqz p1, :cond_5

    .line 146
    .line 147
    iget p1, p1, Landroid/content/pm/ApplicationInfo;->minSdkVersion:I

    .line 148
    .line 149
    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    goto :goto_0

    .line 154
    :cond_5
    const-string p1, ""

    .line 155
    .line 156
    goto :goto_0

    .line 157
    :pswitch_3
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    if-eqz p1, :cond_6

    .line 162
    .line 163
    iget p1, p1, Landroid/content/pm/ApplicationInfo;->targetSdkVersion:I

    .line 164
    .line 165
    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object p1

    .line 169
    goto :goto_0

    .line 170
    :cond_6
    const-string p1, ""

    .line 171
    .line 172
    :goto_0
    new-instance v0, LK1/a;

    .line 173
    .line 174
    iget-object v1, p0, LI1/g;->g:Ljava/lang/Object;

    .line 175
    .line 176
    check-cast v1, Ljava/lang/String;

    .line 177
    .line 178
    invoke-direct {v0, v1, p1}, LK1/a;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 179
    .line 180
    .line 181
    return-object v0

    .line 182
    nop

    .line 183
    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_0
    .end packed-switch

    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    :pswitch_data_1
    .packed-switch 0x18
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public e()Ljava/lang/Object;
    .locals 7

    .line 1
    iget v0, p0, LI1/g;->f:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LI1/g;->g:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lx0/j;

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    iget-object v1, p0, LI1/g;->h:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v1, Ljava/util/HashMap;

    .line 16
    .line 17
    invoke-virtual {v1}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-eqz v2, :cond_0

    .line 30
    .line 31
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    check-cast v2, Ljava/util/Map$Entry;

    .line 36
    .line 37
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    check-cast v3, Ljava/lang/Integer;

    .line 42
    .line 43
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 44
    .line 45
    .line 46
    move-result v3

    .line 47
    int-to-long v3, v3

    .line 48
    sget-object v5, Lu0/c;->l:Lu0/c;

    .line 49
    .line 50
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    check-cast v2, Ljava/lang/String;

    .line 55
    .line 56
    iget-object v6, v0, Lx0/j;->i:Ly0/c;

    .line 57
    .line 58
    check-cast v6, Ly0/h;

    .line 59
    .line 60
    invoke-virtual {v6, v3, v4, v5, v2}, Ly0/h;->e(JLu0/c;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_0
    const/4 v0, 0x0

    .line 65
    return-object v0

    .line 66
    :pswitch_0
    iget-object v0, p0, LI1/g;->g:Ljava/lang/Object;

    .line 67
    .line 68
    check-cast v0, Lx0/j;

    .line 69
    .line 70
    iget-object v0, v0, Lx0/j;->c:Ly0/d;

    .line 71
    .line 72
    check-cast v0, Ly0/h;

    .line 73
    .line 74
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 75
    .line 76
    .line 77
    iget-object v1, p0, LI1/g;->h:Ljava/lang/Object;

    .line 78
    .line 79
    check-cast v1, Ljava/lang/Iterable;

    .line 80
    .line 81
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 86
    .line 87
    .line 88
    move-result v2

    .line 89
    if-nez v2, :cond_1

    .line 90
    .line 91
    goto :goto_1

    .line 92
    :cond_1
    new-instance v2, Ljava/lang/StringBuilder;

    .line 93
    .line 94
    const-string v3, "DELETE FROM events WHERE _id in "

    .line 95
    .line 96
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    invoke-static {v1}, Ly0/h;->h(Ljava/lang/Iterable;)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    invoke-virtual {v0}, Ly0/h;->a()Landroid/database/sqlite/SQLiteDatabase;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    invoke-virtual {v0, v1}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteStatement;->execute()V

    .line 119
    .line 120
    .line 121
    :goto_1
    const/4 v0, 0x0

    .line 122
    return-object v0

    .line 123
    :pswitch_data_0
    .packed-switch 0xb
        :pswitch_0
    .end packed-switch
.end method

.method public f(Ljava/lang/Object;)V
    .locals 5

    .line 1
    iget v0, p0, LI1/g;->f:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    instance-of v0, p1, Ljava/util/List;

    .line 7
    .line 8
    iget-object v1, p0, LI1/g;->g:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v1, LG0/f;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    check-cast p1, Ljava/util/List;

    .line 15
    .line 16
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    const/4 v2, 0x1

    .line 21
    if-le v0, v2, :cond_1

    .line 22
    .line 23
    new-instance v0, Li2/b;

    .line 24
    .line 25
    const/4 v3, 0x0

    .line 26
    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    check-cast v3, Ljava/lang/String;

    .line 31
    .line 32
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    check-cast v2, Ljava/lang/String;

    .line 37
    .line 38
    const/4 v4, 0x2

    .line 39
    invoke-interface {p1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-direct {v0, v3, v2, p1}, Li2/b;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1, v0}, LG0/f;->i(Li2/b;)V

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_0
    iget-object p1, p0, LI1/g;->h:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast p1, Ljava/lang/String;

    .line 53
    .line 54
    invoke-static {p1}, La/a;->m(Ljava/lang/String;)Li2/b;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    invoke-virtual {v1, p1}, LG0/f;->i(Li2/b;)V

    .line 59
    .line 60
    .line 61
    :cond_1
    :goto_0
    return-void

    .line 62
    :pswitch_0
    instance-of v0, p1, Ljava/util/List;

    .line 63
    .line 64
    iget-object v1, p0, LI1/g;->g:Ljava/lang/Object;

    .line 65
    .line 66
    check-cast v1, LG0/f;

    .line 67
    .line 68
    if-eqz v0, :cond_2

    .line 69
    .line 70
    check-cast p1, Ljava/util/List;

    .line 71
    .line 72
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    const/4 v2, 0x1

    .line 77
    if-le v0, v2, :cond_3

    .line 78
    .line 79
    new-instance v0, Li2/b;

    .line 80
    .line 81
    const/4 v3, 0x0

    .line 82
    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    check-cast v3, Ljava/lang/String;

    .line 87
    .line 88
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    check-cast v2, Ljava/lang/String;

    .line 93
    .line 94
    const/4 v4, 0x2

    .line 95
    invoke-interface {p1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    invoke-direct {v0, v3, v2, p1}, Li2/b;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v1, v0}, LG0/f;->i(Li2/b;)V

    .line 103
    .line 104
    .line 105
    goto :goto_1

    .line 106
    :cond_2
    iget-object p1, p0, LI1/g;->h:Ljava/lang/Object;

    .line 107
    .line 108
    check-cast p1, Ljava/lang/String;

    .line 109
    .line 110
    invoke-static {p1}, La/a;->m(Ljava/lang/String;)Li2/b;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    invoke-virtual {v1, p1}, LG0/f;->i(Li2/b;)V

    .line 115
    .line 116
    .line 117
    :cond_3
    :goto_1
    return-void

    .line 118
    :pswitch_1
    instance-of v0, p1, Ljava/util/List;

    .line 119
    .line 120
    iget-object v1, p0, LI1/g;->g:Ljava/lang/Object;

    .line 121
    .line 122
    check-cast v1, LD0/g;

    .line 123
    .line 124
    if-eqz v0, :cond_4

    .line 125
    .line 126
    check-cast p1, Ljava/util/List;

    .line 127
    .line 128
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 129
    .line 130
    .line 131
    move-result v0

    .line 132
    const/4 v2, 0x1

    .line 133
    if-le v0, v2, :cond_5

    .line 134
    .line 135
    new-instance v0, Li2/b;

    .line 136
    .line 137
    const/4 v3, 0x0

    .line 138
    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object v3

    .line 142
    check-cast v3, Ljava/lang/String;

    .line 143
    .line 144
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object v2

    .line 148
    check-cast v2, Ljava/lang/String;

    .line 149
    .line 150
    const/4 v4, 0x2

    .line 151
    invoke-interface {p1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    move-result-object p1

    .line 155
    invoke-direct {v0, v3, v2, p1}, Li2/b;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 156
    .line 157
    .line 158
    invoke-virtual {v1, v0}, LD0/g;->e(Li2/b;)V

    .line 159
    .line 160
    .line 161
    goto :goto_2

    .line 162
    :cond_4
    iget-object p1, p0, LI1/g;->h:Ljava/lang/Object;

    .line 163
    .line 164
    check-cast p1, Ljava/lang/String;

    .line 165
    .line 166
    invoke-static {p1}, La/a;->m(Ljava/lang/String;)Li2/b;

    .line 167
    .line 168
    .line 169
    move-result-object p1

    .line 170
    invoke-virtual {v1, p1}, LD0/g;->e(Li2/b;)V

    .line 171
    .line 172
    .line 173
    :cond_5
    :goto_2
    return-void

    .line 174
    nop

    .line 175
    :pswitch_data_0
    .packed-switch 0x7
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public m(LW0/h;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, LI1/g;->g:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LI1/l;

    .line 4
    .line 5
    iget-object v1, p0, LI1/g;->h:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Ljava/lang/String;

    .line 8
    .line 9
    monitor-enter v0

    .line 10
    :try_start_0
    iget-object v2, v0, LI1/l;->b:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v2, Lo/b;

    .line 13
    .line 14
    invoke-virtual {v2, v1}, Lo/k;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    monitor-exit v0

    .line 18
    return-object p1

    .line 19
    :catchall_0
    move-exception p1

    .line 20
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    throw p1
.end method
