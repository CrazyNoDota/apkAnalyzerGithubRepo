.class public final Lx0/j;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Ls0/f;

.field public final c:Ly0/d;

.field public final d:Lx0/d;

.field public final e:Ljava/util/concurrent/Executor;

.field public final f:Lz0/c;

.field public final g:LA0/a;

.field public final h:LA0/a;

.field public final i:Ly0/c;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ls0/f;Ly0/d;Lx0/d;Ljava/util/concurrent/Executor;Lz0/c;LA0/a;LA0/a;Ly0/c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lx0/j;->a:Landroid/content/Context;

    .line 5
    .line 6
    iput-object p2, p0, Lx0/j;->b:Ls0/f;

    .line 7
    .line 8
    iput-object p3, p0, Lx0/j;->c:Ly0/d;

    .line 9
    .line 10
    iput-object p4, p0, Lx0/j;->d:Lx0/d;

    .line 11
    .line 12
    iput-object p5, p0, Lx0/j;->e:Ljava/util/concurrent/Executor;

    .line 13
    .line 14
    iput-object p6, p0, Lx0/j;->f:Lz0/c;

    .line 15
    .line 16
    iput-object p7, p0, Lx0/j;->g:LA0/a;

    .line 17
    .line 18
    iput-object p8, p0, Lx0/j;->h:LA0/a;

    .line 19
    .line 20
    iput-object p9, p0, Lx0/j;->i:Ly0/c;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final a(Lr0/i;I)V
    .locals 45

    .line 1
    move-object/from16 v7, p0

    .line 2
    .line 3
    move-object/from16 v8, p1

    .line 4
    .line 5
    const/4 v9, 0x1

    .line 6
    const/4 v1, 0x0

    .line 7
    iget-object v0, v7, Lx0/j;->b:Ls0/f;

    .line 8
    .line 9
    iget-object v2, v8, Lr0/i;->a:Ljava/lang/String;

    .line 10
    .line 11
    invoke-virtual {v0, v2}, Ls0/f;->a(Ljava/lang/String;)Ls0/g;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    const-wide/16 v5, 0x0

    .line 16
    .line 17
    :goto_0
    new-instance v0, Lx0/h;

    .line 18
    .line 19
    invoke-direct {v0, v7, v8, v1}, Lx0/h;-><init>(Lx0/j;Lr0/i;I)V

    .line 20
    .line 21
    .line 22
    iget-object v10, v7, Lx0/j;->f:Lz0/c;

    .line 23
    .line 24
    check-cast v10, Ly0/h;

    .line 25
    .line 26
    invoke-virtual {v10, v0}, Ly0/h;->g(Lz0/b;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, Ljava/lang/Boolean;

    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_21

    .line 37
    .line 38
    new-instance v0, Lx0/h;

    .line 39
    .line 40
    invoke-direct {v0, v7, v8, v9}, Lx0/h;-><init>(Lx0/j;Lr0/i;I)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v10, v0}, Ly0/h;->g(Lz0/b;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    move-object v11, v0

    .line 48
    check-cast v11, Ljava/lang/Iterable;

    .line 49
    .line 50
    invoke-interface {v11}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    if-nez v0, :cond_0

    .line 59
    .line 60
    return-void

    .line 61
    :cond_0
    const/4 v0, 0x3

    .line 62
    const-wide/16 v13, -0x1

    .line 63
    .line 64
    iget-object v15, v8, Lr0/i;->b:[B

    .line 65
    .line 66
    if-nez v2, :cond_1

    .line 67
    .line 68
    const-string v4, "Uploader"

    .line 69
    .line 70
    const-string v12, "Unknown backend for %s, deleting event batch for it..."

    .line 71
    .line 72
    invoke-static {v4, v12, v8}, La/a;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    new-instance v4, Ls0/a;

    .line 76
    .line 77
    invoke-direct {v4, v13, v14, v0}, Ls0/a;-><init>(JI)V

    .line 78
    .line 79
    .line 80
    move-object/from16 v32, v2

    .line 81
    .line 82
    :goto_1
    const/4 v1, 0x2

    .line 83
    goto/16 :goto_12

    .line 84
    .line 85
    :cond_1
    new-instance v4, Ljava/util/ArrayList;

    .line 86
    .line 87
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 88
    .line 89
    .line 90
    invoke-interface {v11}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 91
    .line 92
    .line 93
    move-result-object v12

    .line 94
    :goto_2
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    .line 95
    .line 96
    .line 97
    move-result v16

    .line 98
    if-eqz v16, :cond_2

    .line 99
    .line 100
    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v16

    .line 104
    move-object/from16 v3, v16

    .line 105
    .line 106
    check-cast v3, Ly0/b;

    .line 107
    .line 108
    iget-object v3, v3, Ly0/b;->c:Lr0/h;

    .line 109
    .line 110
    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    goto :goto_2

    .line 114
    :cond_2
    if-eqz v15, :cond_3

    .line 115
    .line 116
    move v3, v9

    .line 117
    goto :goto_3

    .line 118
    :cond_3
    move v3, v1

    .line 119
    :goto_3
    const-string v12, "proto"

    .line 120
    .line 121
    if-eqz v3, :cond_4

    .line 122
    .line 123
    iget-object v3, v7, Lx0/j;->i:Ly0/c;

    .line 124
    .line 125
    invoke-static {v3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    new-instance v9, Lm2/F;

    .line 129
    .line 130
    const/16 v0, 0x17

    .line 131
    .line 132
    invoke-direct {v9, v0, v3}, Lm2/F;-><init>(ILjava/lang/Object;)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {v10, v9}, Ly0/h;->g(Lz0/b;)Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    check-cast v0, Lu0/a;

    .line 140
    .line 141
    new-instance v3, Le1/n;

    .line 142
    .line 143
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 144
    .line 145
    .line 146
    new-instance v9, Ljava/util/HashMap;

    .line 147
    .line 148
    invoke-direct {v9}, Ljava/util/HashMap;-><init>()V

    .line 149
    .line 150
    .line 151
    iput-object v9, v3, Le1/n;->e:Ljava/lang/Object;

    .line 152
    .line 153
    iget-object v9, v7, Lx0/j;->g:LA0/a;

    .line 154
    .line 155
    invoke-interface {v9}, LA0/a;->a()J

    .line 156
    .line 157
    .line 158
    move-result-wide v17

    .line 159
    invoke-static/range {v17 .. v18}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 160
    .line 161
    .line 162
    move-result-object v9

    .line 163
    iput-object v9, v3, Le1/n;->c:Ljava/lang/Object;

    .line 164
    .line 165
    iget-object v9, v7, Lx0/j;->h:LA0/a;

    .line 166
    .line 167
    invoke-interface {v9}, LA0/a;->a()J

    .line 168
    .line 169
    .line 170
    move-result-wide v17

    .line 171
    invoke-static/range {v17 .. v18}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 172
    .line 173
    .line 174
    move-result-object v9

    .line 175
    iput-object v9, v3, Le1/n;->d:Ljava/lang/Object;

    .line 176
    .line 177
    const-string v9, "GDT_CLIENT_METRICS"

    .line 178
    .line 179
    iput-object v9, v3, Le1/n;->a:Ljava/lang/Object;

    .line 180
    .line 181
    new-instance v9, Lr0/k;

    .line 182
    .line 183
    new-instance v13, Lo0/c;

    .line 184
    .line 185
    invoke-direct {v13, v12}, Lo0/c;-><init>(Ljava/lang/String;)V

    .line 186
    .line 187
    .line 188
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 189
    .line 190
    .line 191
    sget-object v14, Lr0/m;->a:Lk2/h;

    .line 192
    .line 193
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 194
    .line 195
    .line 196
    new-instance v1, Ljava/io/ByteArrayOutputStream;

    .line 197
    .line 198
    invoke-direct {v1}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 199
    .line 200
    .line 201
    :try_start_0
    invoke-virtual {v14, v0, v1}, Lk2/h;->u(Ljava/lang/Object;Ljava/io/ByteArrayOutputStream;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 202
    .line 203
    .line 204
    :catch_0
    invoke-virtual {v1}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 205
    .line 206
    .line 207
    move-result-object v0

    .line 208
    invoke-direct {v9, v13, v0}, Lr0/k;-><init>(Lo0/c;[B)V

    .line 209
    .line 210
    .line 211
    iput-object v9, v3, Le1/n;->b:Ljava/lang/Object;

    .line 212
    .line 213
    invoke-virtual {v3}, Le1/n;->i()Lr0/h;

    .line 214
    .line 215
    .line 216
    move-result-object v0

    .line 217
    move-object v1, v2

    .line 218
    check-cast v1, Lp0/c;

    .line 219
    .line 220
    invoke-virtual {v1, v0}, Lp0/c;->a(Lr0/h;)Lr0/h;

    .line 221
    .line 222
    .line 223
    move-result-object v0

    .line 224
    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 225
    .line 226
    .line 227
    :cond_4
    move-object v0, v2

    .line 228
    check-cast v0, Lp0/c;

    .line 229
    .line 230
    new-instance v1, Ljava/util/HashMap;

    .line 231
    .line 232
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 233
    .line 234
    .line 235
    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 236
    .line 237
    .line 238
    move-result-object v3

    .line 239
    :goto_4
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 240
    .line 241
    .line 242
    move-result v4

    .line 243
    if-eqz v4, :cond_6

    .line 244
    .line 245
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 246
    .line 247
    .line 248
    move-result-object v4

    .line 249
    check-cast v4, Lr0/h;

    .line 250
    .line 251
    iget-object v9, v4, Lr0/h;->a:Ljava/lang/String;

    .line 252
    .line 253
    invoke-virtual {v1, v9}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 254
    .line 255
    .line 256
    move-result v13

    .line 257
    if-nez v13, :cond_5

    .line 258
    .line 259
    new-instance v13, Ljava/util/ArrayList;

    .line 260
    .line 261
    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    .line 262
    .line 263
    .line 264
    invoke-virtual {v13, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 265
    .line 266
    .line 267
    invoke-virtual {v1, v9, v13}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 268
    .line 269
    .line 270
    goto :goto_4

    .line 271
    :cond_5
    invoke-virtual {v1, v9}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 272
    .line 273
    .line 274
    move-result-object v9

    .line 275
    check-cast v9, Ljava/util/List;

    .line 276
    .line 277
    invoke-interface {v9, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 278
    .line 279
    .line 280
    goto :goto_4

    .line 281
    :cond_6
    new-instance v3, Ljava/util/ArrayList;

    .line 282
    .line 283
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 284
    .line 285
    .line 286
    invoke-virtual {v1}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    .line 287
    .line 288
    .line 289
    move-result-object v1

    .line 290
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 291
    .line 292
    .line 293
    move-result-object v1

    .line 294
    :goto_5
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 295
    .line 296
    .line 297
    move-result v4

    .line 298
    const-string v14, "CctTransportBackend"

    .line 299
    .line 300
    if-eqz v4, :cond_11

    .line 301
    .line 302
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 303
    .line 304
    .line 305
    move-result-object v4

    .line 306
    check-cast v4, Ljava/util/Map$Entry;

    .line 307
    .line 308
    invoke-interface {v4}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 309
    .line 310
    .line 311
    move-result-object v20

    .line 312
    move-object/from16 v9, v20

    .line 313
    .line 314
    check-cast v9, Ljava/util/List;

    .line 315
    .line 316
    const/4 v13, 0x0

    .line 317
    invoke-interface {v9, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 318
    .line 319
    .line 320
    move-result-object v9

    .line 321
    check-cast v9, Lr0/h;

    .line 322
    .line 323
    sget-object v19, Lq0/w;->f:Lq0/w;

    .line 324
    .line 325
    iget-object v13, v0, Lp0/c;->f:LA0/a;

    .line 326
    .line 327
    invoke-interface {v13}, LA0/a;->a()J

    .line 328
    .line 329
    .line 330
    move-result-wide v23

    .line 331
    iget-object v13, v0, Lp0/c;->e:LA0/a;

    .line 332
    .line 333
    invoke-interface {v13}, LA0/a;->a()J

    .line 334
    .line 335
    .line 336
    move-result-wide v25

    .line 337
    const-string v13, "sdk-version"

    .line 338
    .line 339
    invoke-virtual {v9, v13}, Lr0/h;->b(Ljava/lang/String;)I

    .line 340
    .line 341
    .line 342
    move-result v13

    .line 343
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 344
    .line 345
    .line 346
    move-result-object v28

    .line 347
    const-string v13, "model"

    .line 348
    .line 349
    invoke-virtual {v9, v13}, Lr0/h;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 350
    .line 351
    .line 352
    move-result-object v29

    .line 353
    const-string v13, "hardware"

    .line 354
    .line 355
    invoke-virtual {v9, v13}, Lr0/h;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 356
    .line 357
    .line 358
    move-result-object v30

    .line 359
    const-string v13, "device"

    .line 360
    .line 361
    invoke-virtual {v9, v13}, Lr0/h;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 362
    .line 363
    .line 364
    move-result-object v31

    .line 365
    const-string v13, "product"

    .line 366
    .line 367
    invoke-virtual {v9, v13}, Lr0/h;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 368
    .line 369
    .line 370
    move-result-object v32

    .line 371
    const-string v13, "os-uild"

    .line 372
    .line 373
    invoke-virtual {v9, v13}, Lr0/h;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 374
    .line 375
    .line 376
    move-result-object v33

    .line 377
    const-string v13, "manufacturer"

    .line 378
    .line 379
    invoke-virtual {v9, v13}, Lr0/h;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 380
    .line 381
    .line 382
    move-result-object v34

    .line 383
    const-string v13, "fingerprint"

    .line 384
    .line 385
    invoke-virtual {v9, v13}, Lr0/h;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 386
    .line 387
    .line 388
    move-result-object v35

    .line 389
    const-string v13, "country"

    .line 390
    .line 391
    invoke-virtual {v9, v13}, Lr0/h;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 392
    .line 393
    .line 394
    move-result-object v37

    .line 395
    const-string v13, "locale"

    .line 396
    .line 397
    invoke-virtual {v9, v13}, Lr0/h;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 398
    .line 399
    .line 400
    move-result-object v36

    .line 401
    const-string v13, "mcc_mnc"

    .line 402
    .line 403
    invoke-virtual {v9, v13}, Lr0/h;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 404
    .line 405
    .line 406
    move-result-object v38

    .line 407
    const-string v13, "application_build"

    .line 408
    .line 409
    invoke-virtual {v9, v13}, Lr0/h;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 410
    .line 411
    .line 412
    move-result-object v39

    .line 413
    new-instance v9, Lq0/h;

    .line 414
    .line 415
    move-object/from16 v27, v9

    .line 416
    .line 417
    invoke-direct/range {v27 .. v39}, Lq0/h;-><init>(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 418
    .line 419
    .line 420
    new-instance v13, Lq0/j;

    .line 421
    .line 422
    invoke-direct {v13, v9}, Lq0/j;-><init>(Lq0/h;)V

    .line 423
    .line 424
    .line 425
    :try_start_1
    invoke-interface {v4}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 426
    .line 427
    .line 428
    move-result-object v9

    .line 429
    check-cast v9, Ljava/lang/String;

    .line 430
    .line 431
    invoke-static {v9}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 432
    .line 433
    .line 434
    move-result v9

    .line 435
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 436
    .line 437
    .line 438
    move-result-object v9
    :try_end_1
    .catch Ljava/lang/NumberFormatException; {:try_start_1 .. :try_end_1} :catch_1

    .line 439
    move-object/from16 v28, v9

    .line 440
    .line 441
    const/16 v29, 0x0

    .line 442
    .line 443
    goto :goto_6

    .line 444
    :catch_1
    invoke-interface {v4}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 445
    .line 446
    .line 447
    move-result-object v9

    .line 448
    check-cast v9, Ljava/lang/String;

    .line 449
    .line 450
    move-object/from16 v29, v9

    .line 451
    .line 452
    const/16 v28, 0x0

    .line 453
    .line 454
    :goto_6
    new-instance v9, Ljava/util/ArrayList;

    .line 455
    .line 456
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 457
    .line 458
    .line 459
    invoke-interface {v4}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 460
    .line 461
    .line 462
    move-result-object v4

    .line 463
    check-cast v4, Ljava/util/List;

    .line 464
    .line 465
    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 466
    .line 467
    .line 468
    move-result-object v4

    .line 469
    :goto_7
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 470
    .line 471
    .line 472
    move-result v21

    .line 473
    if-eqz v21, :cond_10

    .line 474
    .line 475
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 476
    .line 477
    .line 478
    move-result-object v21

    .line 479
    move-object/from16 v31, v1

    .line 480
    .line 481
    move-object/from16 v1, v21

    .line 482
    .line 483
    check-cast v1, Lr0/h;

    .line 484
    .line 485
    move-object/from16 v32, v2

    .line 486
    .line 487
    iget-object v2, v1, Lr0/h;->c:Lr0/k;

    .line 488
    .line 489
    move-object/from16 v21, v4

    .line 490
    .line 491
    iget-object v4, v2, Lr0/k;->a:Lo0/c;

    .line 492
    .line 493
    new-instance v8, Lo0/c;

    .line 494
    .line 495
    invoke-direct {v8, v12}, Lo0/c;-><init>(Ljava/lang/String;)V

    .line 496
    .line 497
    .line 498
    invoke-virtual {v4, v8}, Lo0/c;->equals(Ljava/lang/Object;)Z

    .line 499
    .line 500
    .line 501
    move-result v8

    .line 502
    iget-object v2, v2, Lr0/k;->b:[B

    .line 503
    .line 504
    if-eqz v8, :cond_7

    .line 505
    .line 506
    new-instance v4, Lk/s0;

    .line 507
    .line 508
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 509
    .line 510
    .line 511
    iput-object v2, v4, Lk/s0;->i:Ljava/lang/Object;

    .line 512
    .line 513
    move-object/from16 v33, v12

    .line 514
    .line 515
    goto :goto_8

    .line 516
    :cond_7
    new-instance v8, Lo0/c;

    .line 517
    .line 518
    move-object/from16 v33, v12

    .line 519
    .line 520
    const-string v12, "json"

    .line 521
    .line 522
    invoke-direct {v8, v12}, Lo0/c;-><init>(Ljava/lang/String;)V

    .line 523
    .line 524
    .line 525
    invoke-virtual {v4, v8}, Lo0/c;->equals(Ljava/lang/Object;)Z

    .line 526
    .line 527
    .line 528
    move-result v8

    .line 529
    if-eqz v8, :cond_f

    .line 530
    .line 531
    new-instance v4, Ljava/lang/String;

    .line 532
    .line 533
    const-string v8, "UTF-8"

    .line 534
    .line 535
    invoke-static {v8}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    .line 536
    .line 537
    .line 538
    move-result-object v8

    .line 539
    invoke-direct {v4, v2, v8}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    .line 540
    .line 541
    .line 542
    new-instance v2, Lk/s0;

    .line 543
    .line 544
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 545
    .line 546
    .line 547
    iput-object v4, v2, Lk/s0;->j:Ljava/lang/Object;

    .line 548
    .line 549
    move-object v4, v2

    .line 550
    :goto_8
    iget-wide v7, v1, Lr0/h;->d:J

    .line 551
    .line 552
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 553
    .line 554
    .line 555
    move-result-object v2

    .line 556
    iput-object v2, v4, Lk/s0;->f:Ljava/lang/Object;

    .line 557
    .line 558
    iget-wide v7, v1, Lr0/h;->e:J

    .line 559
    .line 560
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 561
    .line 562
    .line 563
    move-result-object v2

    .line 564
    iput-object v2, v4, Lk/s0;->h:Ljava/lang/Object;

    .line 565
    .line 566
    iget-object v2, v1, Lr0/h;->f:Ljava/util/HashMap;

    .line 567
    .line 568
    const-string v7, "tz-offset"

    .line 569
    .line 570
    invoke-virtual {v2, v7}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 571
    .line 572
    .line 573
    move-result-object v2

    .line 574
    check-cast v2, Ljava/lang/String;

    .line 575
    .line 576
    if-nez v2, :cond_8

    .line 577
    .line 578
    const-wide/16 v7, 0x0

    .line 579
    .line 580
    goto :goto_9

    .line 581
    :cond_8
    invoke-static {v2}, Ljava/lang/Long;->valueOf(Ljava/lang/String;)Ljava/lang/Long;

    .line 582
    .line 583
    .line 584
    move-result-object v2

    .line 585
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 586
    .line 587
    .line 588
    move-result-wide v7

    .line 589
    :goto_9
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 590
    .line 591
    .line 592
    move-result-object v2

    .line 593
    iput-object v2, v4, Lk/s0;->k:Ljava/lang/Object;

    .line 594
    .line 595
    const-string v2, "net-type"

    .line 596
    .line 597
    invoke-virtual {v1, v2}, Lr0/h;->b(Ljava/lang/String;)I

    .line 598
    .line 599
    .line 600
    move-result v2

    .line 601
    sget-object v7, Lq0/u;->f:Landroid/util/SparseArray;

    .line 602
    .line 603
    invoke-virtual {v7, v2}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 604
    .line 605
    .line 606
    move-result-object v2

    .line 607
    check-cast v2, Lq0/u;

    .line 608
    .line 609
    const-string v7, "mobile-subtype"

    .line 610
    .line 611
    invoke-virtual {v1, v7}, Lr0/h;->b(Ljava/lang/String;)I

    .line 612
    .line 613
    .line 614
    move-result v7

    .line 615
    sget-object v8, Lq0/t;->f:Landroid/util/SparseArray;

    .line 616
    .line 617
    invoke-virtual {v8, v7}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 618
    .line 619
    .line 620
    move-result-object v7

    .line 621
    check-cast v7, Lq0/t;

    .line 622
    .line 623
    new-instance v8, Lq0/n;

    .line 624
    .line 625
    invoke-direct {v8, v2, v7}, Lq0/n;-><init>(Lq0/u;Lq0/t;)V

    .line 626
    .line 627
    .line 628
    iput-object v8, v4, Lk/s0;->l:Ljava/lang/Object;

    .line 629
    .line 630
    iget-object v1, v1, Lr0/h;->b:Ljava/lang/Integer;

    .line 631
    .line 632
    if-eqz v1, :cond_9

    .line 633
    .line 634
    iput-object v1, v4, Lk/s0;->g:Ljava/lang/Object;

    .line 635
    .line 636
    :cond_9
    iget-object v1, v4, Lk/s0;->f:Ljava/lang/Object;

    .line 637
    .line 638
    check-cast v1, Ljava/lang/Long;

    .line 639
    .line 640
    if-nez v1, :cond_a

    .line 641
    .line 642
    const-string v1, " eventTimeMs"

    .line 643
    .line 644
    goto :goto_a

    .line 645
    :cond_a
    const-string v1, ""

    .line 646
    .line 647
    :goto_a
    iget-object v2, v4, Lk/s0;->h:Ljava/lang/Object;

    .line 648
    .line 649
    check-cast v2, Ljava/lang/Long;

    .line 650
    .line 651
    if-nez v2, :cond_b

    .line 652
    .line 653
    const-string v2, " eventUptimeMs"

    .line 654
    .line 655
    invoke-virtual {v1, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 656
    .line 657
    .line 658
    move-result-object v1

    .line 659
    :cond_b
    iget-object v2, v4, Lk/s0;->k:Ljava/lang/Object;

    .line 660
    .line 661
    check-cast v2, Ljava/lang/Long;

    .line 662
    .line 663
    if-nez v2, :cond_c

    .line 664
    .line 665
    const-string v2, " timezoneOffsetSeconds"

    .line 666
    .line 667
    invoke-static {v1, v2}, Lk/d0;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 668
    .line 669
    .line 670
    move-result-object v1

    .line 671
    :cond_c
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    .line 672
    .line 673
    .line 674
    move-result v2

    .line 675
    if-eqz v2, :cond_e

    .line 676
    .line 677
    new-instance v1, Lq0/k;

    .line 678
    .line 679
    iget-object v2, v4, Lk/s0;->f:Ljava/lang/Object;

    .line 680
    .line 681
    check-cast v2, Ljava/lang/Long;

    .line 682
    .line 683
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 684
    .line 685
    .line 686
    move-result-wide v35

    .line 687
    iget-object v2, v4, Lk/s0;->g:Ljava/lang/Object;

    .line 688
    .line 689
    move-object/from16 v37, v2

    .line 690
    .line 691
    check-cast v37, Ljava/lang/Integer;

    .line 692
    .line 693
    iget-object v2, v4, Lk/s0;->h:Ljava/lang/Object;

    .line 694
    .line 695
    check-cast v2, Ljava/lang/Long;

    .line 696
    .line 697
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 698
    .line 699
    .line 700
    move-result-wide v38

    .line 701
    iget-object v2, v4, Lk/s0;->i:Ljava/lang/Object;

    .line 702
    .line 703
    move-object/from16 v40, v2

    .line 704
    .line 705
    check-cast v40, [B

    .line 706
    .line 707
    iget-object v2, v4, Lk/s0;->j:Ljava/lang/Object;

    .line 708
    .line 709
    move-object/from16 v41, v2

    .line 710
    .line 711
    check-cast v41, Ljava/lang/String;

    .line 712
    .line 713
    iget-object v2, v4, Lk/s0;->k:Ljava/lang/Object;

    .line 714
    .line 715
    check-cast v2, Ljava/lang/Long;

    .line 716
    .line 717
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 718
    .line 719
    .line 720
    move-result-wide v42

    .line 721
    iget-object v2, v4, Lk/s0;->l:Ljava/lang/Object;

    .line 722
    .line 723
    move-object/from16 v44, v2

    .line 724
    .line 725
    check-cast v44, Lq0/n;

    .line 726
    .line 727
    move-object/from16 v34, v1

    .line 728
    .line 729
    invoke-direct/range {v34 .. v44}, Lq0/k;-><init>(JLjava/lang/Integer;J[BLjava/lang/String;JLq0/n;)V

    .line 730
    .line 731
    .line 732
    invoke-virtual {v9, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 733
    .line 734
    .line 735
    :cond_d
    :goto_b
    move-object/from16 v7, p0

    .line 736
    .line 737
    move-object/from16 v8, p1

    .line 738
    .line 739
    move-object/from16 v4, v21

    .line 740
    .line 741
    move-object/from16 v1, v31

    .line 742
    .line 743
    move-object/from16 v2, v32

    .line 744
    .line 745
    move-object/from16 v12, v33

    .line 746
    .line 747
    goto/16 :goto_7

    .line 748
    .line 749
    :cond_e
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 750
    .line 751
    const-string v2, "Missing required properties:"

    .line 752
    .line 753
    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 754
    .line 755
    .line 756
    move-result-object v1

    .line 757
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 758
    .line 759
    .line 760
    throw v0

    .line 761
    :cond_f
    invoke-static {v14}, La/a;->g0(Ljava/lang/String;)Ljava/lang/String;

    .line 762
    .line 763
    .line 764
    move-result-object v1

    .line 765
    const/4 v2, 0x5

    .line 766
    invoke-static {v1, v2}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 767
    .line 768
    .line 769
    move-result v7

    .line 770
    if-eqz v7, :cond_d

    .line 771
    .line 772
    new-instance v7, Ljava/lang/StringBuilder;

    .line 773
    .line 774
    const-string v8, "Received event of unsupported encoding "

    .line 775
    .line 776
    invoke-direct {v7, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 777
    .line 778
    .line 779
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 780
    .line 781
    .line 782
    const-string v4, ". Skipping..."

    .line 783
    .line 784
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 785
    .line 786
    .line 787
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 788
    .line 789
    .line 790
    move-result-object v4

    .line 791
    invoke-static {v1, v4}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 792
    .line 793
    .line 794
    goto :goto_b

    .line 795
    :cond_10
    move-object/from16 v31, v1

    .line 796
    .line 797
    move-object/from16 v32, v2

    .line 798
    .line 799
    move-object/from16 v33, v12

    .line 800
    .line 801
    new-instance v1, Lq0/l;

    .line 802
    .line 803
    move-object/from16 v22, v1

    .line 804
    .line 805
    move-object/from16 v27, v13

    .line 806
    .line 807
    move-object/from16 v30, v9

    .line 808
    .line 809
    invoke-direct/range {v22 .. v30}, Lq0/l;-><init>(JJLq0/j;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 810
    .line 811
    .line 812
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 813
    .line 814
    .line 815
    move-object/from16 v7, p0

    .line 816
    .line 817
    move-object/from16 v8, p1

    .line 818
    .line 819
    move-object/from16 v1, v31

    .line 820
    .line 821
    move-object/from16 v2, v32

    .line 822
    .line 823
    move-object/from16 v12, v33

    .line 824
    .line 825
    goto/16 :goto_5

    .line 826
    .line 827
    :cond_11
    move-object/from16 v32, v2

    .line 828
    .line 829
    const/4 v2, 0x5

    .line 830
    new-instance v1, Lq0/i;

    .line 831
    .line 832
    invoke-direct {v1, v3}, Lq0/i;-><init>(Ljava/util/ArrayList;)V

    .line 833
    .line 834
    .line 835
    iget-object v3, v0, Lp0/c;->d:Ljava/net/URL;

    .line 836
    .line 837
    if-eqz v15, :cond_13

    .line 838
    .line 839
    :try_start_2
    invoke-static {v15}, Lp0/a;->a([B)Lp0/a;

    .line 840
    .line 841
    .line 842
    move-result-object v4

    .line 843
    iget-object v7, v4, Lp0/a;->b:Ljava/lang/String;

    .line 844
    .line 845
    if-eqz v7, :cond_12

    .line 846
    .line 847
    goto :goto_c

    .line 848
    :cond_12
    const/4 v7, 0x0

    .line 849
    :goto_c
    iget-object v4, v4, Lp0/a;->a:Ljava/lang/String;

    .line 850
    .line 851
    if-eqz v4, :cond_14

    .line 852
    .line 853
    invoke-static {v4}, Lp0/c;->b(Ljava/lang/String;)Ljava/net/URL;

    .line 854
    .line 855
    .line 856
    move-result-object v3
    :try_end_2
    .catch Ljava/lang/IllegalArgumentException; {:try_start_2 .. :try_end_2} :catch_2

    .line 857
    goto :goto_e

    .line 858
    :catch_2
    new-instance v0, Ls0/a;

    .line 859
    .line 860
    const/4 v1, 0x3

    .line 861
    const-wide/16 v2, -0x1

    .line 862
    .line 863
    invoke-direct {v0, v2, v3, v1}, Ls0/a;-><init>(JI)V

    .line 864
    .line 865
    .line 866
    :goto_d
    move-object v4, v0

    .line 867
    goto/16 :goto_1

    .line 868
    .line 869
    :cond_13
    const/4 v7, 0x0

    .line 870
    :cond_14
    :goto_e
    :try_start_3
    new-instance v4, Lp0/b;

    .line 871
    .line 872
    invoke-direct {v4, v3, v1, v7}, Lp0/b;-><init>(Ljava/net/URL;Lq0/i;Ljava/lang/String;)V

    .line 873
    .line 874
    .line 875
    new-instance v1, Lm2/F;

    .line 876
    .line 877
    const/16 v3, 0x15

    .line 878
    .line 879
    invoke-direct {v1, v3, v0}, Lm2/F;-><init>(ILjava/lang/Object;)V

    .line 880
    .line 881
    .line 882
    move v13, v2

    .line 883
    :cond_15
    invoke-virtual {v1, v4}, Lm2/F;->c(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/d;

    .line 884
    .line 885
    .line 886
    move-result-object v0

    .line 887
    iget-object v2, v0, Lcom/google/crypto/tink/shaded/protobuf/d;->c:Ljava/lang/Object;

    .line 888
    .line 889
    check-cast v2, Ljava/net/URL;

    .line 890
    .line 891
    if-eqz v2, :cond_16

    .line 892
    .line 893
    const-string v3, "Following redirect to: %s"

    .line 894
    .line 895
    invoke-static {v14, v3, v2}, La/a;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 896
    .line 897
    .line 898
    new-instance v3, Lp0/b;

    .line 899
    .line 900
    iget-object v7, v4, Lp0/b;->b:Lq0/i;

    .line 901
    .line 902
    iget-object v4, v4, Lp0/b;->c:Ljava/lang/String;

    .line 903
    .line 904
    invoke-direct {v3, v2, v7, v4}, Lp0/b;-><init>(Ljava/net/URL;Lq0/i;Ljava/lang/String;)V

    .line 905
    .line 906
    .line 907
    move-object v4, v3

    .line 908
    goto :goto_f

    .line 909
    :cond_16
    const/4 v4, 0x0

    .line 910
    :goto_f
    if-eqz v4, :cond_17

    .line 911
    .line 912
    add-int/lit8 v13, v13, -0x1

    .line 913
    .line 914
    const/4 v2, 0x1

    .line 915
    if-ge v13, v2, :cond_15

    .line 916
    .line 917
    :cond_17
    iget v1, v0, Lcom/google/crypto/tink/shaded/protobuf/d;->a:I

    .line 918
    .line 919
    const/16 v2, 0xc8

    .line 920
    .line 921
    if-ne v1, v2, :cond_18

    .line 922
    .line 923
    iget-wide v0, v0, Lcom/google/crypto/tink/shaded/protobuf/d;->b:J

    .line 924
    .line 925
    new-instance v2, Ls0/a;

    .line 926
    .line 927
    const/4 v3, 0x1

    .line 928
    invoke-direct {v2, v0, v1, v3}, Ls0/a;-><init>(JI)V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_3

    .line 929
    .line 930
    .line 931
    move-object v4, v2

    .line 932
    goto/16 :goto_1

    .line 933
    .line 934
    :catch_3
    move-exception v0

    .line 935
    goto :goto_11

    .line 936
    :cond_18
    const/16 v0, 0x1f4

    .line 937
    .line 938
    if-ge v1, v0, :cond_1b

    .line 939
    .line 940
    const/16 v0, 0x194

    .line 941
    .line 942
    if-ne v1, v0, :cond_19

    .line 943
    .line 944
    goto :goto_10

    .line 945
    :cond_19
    const/16 v0, 0x190

    .line 946
    .line 947
    if-ne v1, v0, :cond_1a

    .line 948
    .line 949
    :try_start_4
    new-instance v0, Ls0/a;
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_4

    .line 950
    .line 951
    const-wide/16 v1, -0x1

    .line 952
    .line 953
    const/4 v3, 0x4

    .line 954
    :try_start_5
    invoke-direct {v0, v1, v2, v3}, Ls0/a;-><init>(JI)V

    .line 955
    .line 956
    .line 957
    goto :goto_d

    .line 958
    :catch_4
    move-exception v0

    .line 959
    const-wide/16 v1, -0x1

    .line 960
    .line 961
    goto :goto_11

    .line 962
    :cond_1a
    const-wide/16 v1, -0x1

    .line 963
    .line 964
    new-instance v0, Ls0/a;

    .line 965
    .line 966
    const/4 v3, 0x3

    .line 967
    invoke-direct {v0, v1, v2, v3}, Ls0/a;-><init>(JI)V

    .line 968
    .line 969
    .line 970
    goto :goto_d

    .line 971
    :cond_1b
    :goto_10
    new-instance v0, Ls0/a;

    .line 972
    .line 973
    const/4 v1, 0x2

    .line 974
    const-wide/16 v2, -0x1

    .line 975
    .line 976
    invoke-direct {v0, v2, v3, v1}, Ls0/a;-><init>(JI)V
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_3

    .line 977
    .line 978
    .line 979
    goto :goto_d

    .line 980
    :goto_11
    const-string v1, "Could not make request to the backend"

    .line 981
    .line 982
    invoke-static {v14, v1, v0}, La/a;->Y(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    .line 983
    .line 984
    .line 985
    new-instance v0, Ls0/a;

    .line 986
    .line 987
    const/4 v1, 0x2

    .line 988
    const-wide/16 v2, -0x1

    .line 989
    .line 990
    invoke-direct {v0, v2, v3, v1}, Ls0/a;-><init>(JI)V

    .line 991
    .line 992
    .line 993
    move-object v4, v0

    .line 994
    :goto_12
    iget v0, v4, Ls0/a;->a:I

    .line 995
    .line 996
    if-ne v0, v1, :cond_1c

    .line 997
    .line 998
    new-instance v0, Lq1/b;

    .line 999
    .line 1000
    move-object v1, v0

    .line 1001
    move-object/from16 v2, p0

    .line 1002
    .line 1003
    move-object v3, v11

    .line 1004
    move-object/from16 v4, p1

    .line 1005
    .line 1006
    invoke-direct/range {v1 .. v6}, Lq1/b;-><init>(Lx0/j;Ljava/lang/Iterable;Lr0/i;J)V

    .line 1007
    .line 1008
    .line 1009
    invoke-virtual {v10, v0}, Ly0/h;->g(Lz0/b;)Ljava/lang/Object;

    .line 1010
    .line 1011
    .line 1012
    const/4 v1, 0x1

    .line 1013
    add-int/lit8 v0, p2, 0x1

    .line 1014
    .line 1015
    iget-object v3, v2, Lx0/j;->d:Lx0/d;

    .line 1016
    .line 1017
    move-object/from16 v7, p1

    .line 1018
    .line 1019
    invoke-virtual {v3, v7, v0, v1}, Lx0/d;->a(Lr0/i;IZ)V

    .line 1020
    .line 1021
    .line 1022
    return-void

    .line 1023
    :cond_1c
    const/4 v1, 0x1

    .line 1024
    move-object/from16 v2, p0

    .line 1025
    .line 1026
    move-object/from16 v7, p1

    .line 1027
    .line 1028
    new-instance v3, LI1/g;

    .line 1029
    .line 1030
    const/16 v8, 0xb

    .line 1031
    .line 1032
    invoke-direct {v3, v2, v8, v11}, LI1/g;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 1033
    .line 1034
    .line 1035
    invoke-virtual {v10, v3}, Ly0/h;->g(Lz0/b;)Ljava/lang/Object;

    .line 1036
    .line 1037
    .line 1038
    if-ne v0, v1, :cond_1e

    .line 1039
    .line 1040
    iget-wide v0, v4, Ls0/a;->b:J

    .line 1041
    .line 1042
    invoke-static {v5, v6, v0, v1}, Ljava/lang/Math;->max(JJ)J

    .line 1043
    .line 1044
    .line 1045
    move-result-wide v5

    .line 1046
    if-eqz v15, :cond_1d

    .line 1047
    .line 1048
    new-instance v0, Lm2/F;

    .line 1049
    .line 1050
    const/16 v1, 0x19

    .line 1051
    .line 1052
    invoke-direct {v0, v1, v2}, Lm2/F;-><init>(ILjava/lang/Object;)V

    .line 1053
    .line 1054
    .line 1055
    invoke-virtual {v10, v0}, Ly0/h;->g(Lz0/b;)Ljava/lang/Object;

    .line 1056
    .line 1057
    .line 1058
    :cond_1d
    const/4 v4, 0x1

    .line 1059
    goto :goto_14

    .line 1060
    :cond_1e
    const/4 v1, 0x4

    .line 1061
    if-ne v0, v1, :cond_1d

    .line 1062
    .line 1063
    new-instance v0, Ljava/util/HashMap;

    .line 1064
    .line 1065
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 1066
    .line 1067
    .line 1068
    invoke-interface {v11}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 1069
    .line 1070
    .line 1071
    move-result-object v1

    .line 1072
    :goto_13
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 1073
    .line 1074
    .line 1075
    move-result v3

    .line 1076
    if-eqz v3, :cond_20

    .line 1077
    .line 1078
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1079
    .line 1080
    .line 1081
    move-result-object v3

    .line 1082
    check-cast v3, Ly0/b;

    .line 1083
    .line 1084
    iget-object v3, v3, Ly0/b;->c:Lr0/h;

    .line 1085
    .line 1086
    iget-object v3, v3, Lr0/h;->a:Ljava/lang/String;

    .line 1087
    .line 1088
    invoke-virtual {v0, v3}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 1089
    .line 1090
    .line 1091
    move-result v4

    .line 1092
    if-nez v4, :cond_1f

    .line 1093
    .line 1094
    const/4 v4, 0x1

    .line 1095
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1096
    .line 1097
    .line 1098
    move-result-object v8

    .line 1099
    invoke-virtual {v0, v3, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1100
    .line 1101
    .line 1102
    goto :goto_13

    .line 1103
    :cond_1f
    const/4 v4, 0x1

    .line 1104
    invoke-virtual {v0, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1105
    .line 1106
    .line 1107
    move-result-object v8

    .line 1108
    check-cast v8, Ljava/lang/Integer;

    .line 1109
    .line 1110
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    .line 1111
    .line 1112
    .line 1113
    move-result v8

    .line 1114
    add-int/2addr v8, v4

    .line 1115
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1116
    .line 1117
    .line 1118
    move-result-object v8

    .line 1119
    invoke-virtual {v0, v3, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1120
    .line 1121
    .line 1122
    goto :goto_13

    .line 1123
    :cond_20
    const/4 v4, 0x1

    .line 1124
    new-instance v1, LI1/g;

    .line 1125
    .line 1126
    const/16 v3, 0xc

    .line 1127
    .line 1128
    invoke-direct {v1, v2, v3, v0}, LI1/g;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 1129
    .line 1130
    .line 1131
    invoke-virtual {v10, v1}, Ly0/h;->g(Lz0/b;)Ljava/lang/Object;

    .line 1132
    .line 1133
    .line 1134
    :goto_14
    move v9, v4

    .line 1135
    move-object v8, v7

    .line 1136
    const/4 v1, 0x0

    .line 1137
    move-object v7, v2

    .line 1138
    move-object/from16 v2, v32

    .line 1139
    .line 1140
    goto/16 :goto_0

    .line 1141
    .line 1142
    :cond_21
    move-object v2, v7

    .line 1143
    move-object v7, v8

    .line 1144
    new-instance v0, Lx0/i;

    .line 1145
    .line 1146
    invoke-direct {v0, v5, v6, v2, v7}, Lx0/i;-><init>(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 1147
    .line 1148
    .line 1149
    invoke-virtual {v10, v0}, Ly0/h;->g(Lz0/b;)Ljava/lang/Object;

    .line 1150
    .line 1151
    .line 1152
    return-void
.end method
