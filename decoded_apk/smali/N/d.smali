.class public final LN/d;
.super LA2/j;
.source "SourceFile"

# interfaces
.implements Lz2/a;


# instance fields
.field public final synthetic g:I

.field public final synthetic h:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, LN/d;->g:I

    iput-object p2, p0, LN/d;->h:Ljava/lang/Object;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LA2/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 34

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const-string v0, ""

    .line 4
    .line 5
    const/4 v4, 0x0

    .line 6
    iget-object v5, v1, LN/d;->h:Ljava/lang/Object;

    .line 7
    .line 8
    iget v6, v1, LN/d;->g:I

    .line 9
    .line 10
    packed-switch v6, :pswitch_data_0

    .line 11
    .line 12
    .line 13
    check-cast v5, Ld0/i;

    .line 14
    .line 15
    iget v0, v5, Ld0/i;->f:I

    .line 16
    .line 17
    int-to-long v2, v0

    .line 18
    invoke-static {v2, v3}, Ljava/math/BigInteger;->valueOf(J)Ljava/math/BigInteger;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    const/16 v2, 0x20

    .line 23
    .line 24
    invoke-virtual {v0, v2}, Ljava/math/BigInteger;->shiftLeft(I)Ljava/math/BigInteger;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    iget v3, v5, Ld0/i;->g:I

    .line 29
    .line 30
    int-to-long v3, v3

    .line 31
    invoke-static {v3, v4}, Ljava/math/BigInteger;->valueOf(J)Ljava/math/BigInteger;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    invoke-virtual {v0, v3}, Ljava/math/BigInteger;->or(Ljava/math/BigInteger;)Ljava/math/BigInteger;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {v0, v2}, Ljava/math/BigInteger;->shiftLeft(I)Ljava/math/BigInteger;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    iget v2, v5, Ld0/i;->h:I

    .line 44
    .line 45
    int-to-long v2, v2

    .line 46
    invoke-static {v2, v3}, Ljava/math/BigInteger;->valueOf(J)Ljava/math/BigInteger;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    invoke-virtual {v0, v2}, Ljava/math/BigInteger;->or(Ljava/math/BigInteger;)Ljava/math/BigInteger;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    return-object v0

    .line 55
    :pswitch_0
    check-cast v5, Lc0/a;

    .line 56
    .line 57
    iget-object v0, v5, Lc0/a;->a:Ljava/lang/ClassLoader;

    .line 58
    .line 59
    const-string v6, "androidx.window.extensions.WindowExtensionsProvider"

    .line 60
    .line 61
    invoke-virtual {v0, v6}, Ljava/lang/ClassLoader;->loadClass(Ljava/lang/String;)Ljava/lang/Class;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    const-string v6, "loader.loadClass(WindowE\u2026XTENSIONS_PROVIDER_CLASS)"

    .line 66
    .line 67
    invoke-static {v0, v6}, LA2/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    const-string v6, "getWindowExtensions"

    .line 71
    .line 72
    invoke-virtual {v0, v6, v4}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    iget-object v4, v5, Lc0/a;->a:Ljava/lang/ClassLoader;

    .line 77
    .line 78
    const-string v5, "androidx.window.extensions.WindowExtensions"

    .line 79
    .line 80
    invoke-virtual {v4, v5}, Ljava/lang/ClassLoader;->loadClass(Ljava/lang/String;)Ljava/lang/Class;

    .line 81
    .line 82
    .line 83
    move-result-object v4

    .line 84
    const-string v5, "loader.loadClass(WindowE\u2026.WINDOW_EXTENSIONS_CLASS)"

    .line 85
    .line 86
    invoke-static {v4, v5}, LA2/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    const-string v5, "getWindowExtensionsMethod"

    .line 90
    .line 91
    invoke-static {v0, v5}, LA2/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {v0}, Ljava/lang/reflect/Method;->getReturnType()Ljava/lang/Class;

    .line 95
    .line 96
    .line 97
    move-result-object v5

    .line 98
    invoke-virtual {v5, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    move-result v4

    .line 102
    if-eqz v4, :cond_0

    .line 103
    .line 104
    invoke-virtual {v0}, Ljava/lang/reflect/Method;->getModifiers()I

    .line 105
    .line 106
    .line 107
    move-result v0

    .line 108
    invoke-static {v0}, Ljava/lang/reflect/Modifier;->isPublic(I)Z

    .line 109
    .line 110
    .line 111
    move-result v0

    .line 112
    if-eqz v0, :cond_0

    .line 113
    .line 114
    const/4 v2, 0x1

    .line 115
    goto :goto_0

    .line 116
    :cond_0
    const/4 v2, 0x0

    .line 117
    :goto_0
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    return-object v0

    .line 122
    :pswitch_1
    check-cast v5, Landroidx/lifecycle/B;

    .line 123
    .line 124
    invoke-interface {v5}, Landroidx/lifecycle/B;->d()LK1/c;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    instance-of v2, v5, Landroidx/lifecycle/b;

    .line 129
    .line 130
    if-eqz v2, :cond_1

    .line 131
    .line 132
    check-cast v5, Landroidx/lifecycle/b;

    .line 133
    .line 134
    invoke-interface {v5}, Landroidx/lifecycle/b;->a()LP/b;

    .line 135
    .line 136
    .line 137
    move-result-object v2

    .line 138
    goto :goto_1

    .line 139
    :cond_1
    sget-object v2, LP/a;->b:LP/a;

    .line 140
    .line 141
    :goto_1
    const-string v3, "store"

    .line 142
    .line 143
    invoke-static {v0, v3}, LA2/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    const-string v3, "defaultCreationExtras"

    .line 147
    .line 148
    invoke-static {v2, v3}, LA2/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    iget-object v0, v0, LK1/c;->g:Ljava/lang/Object;

    .line 152
    .line 153
    check-cast v0, Ljava/util/LinkedHashMap;

    .line 154
    .line 155
    const-string v3, "androidx.lifecycle.internal.SavedStateHandlesVM"

    .line 156
    .line 157
    invoke-virtual {v0, v3}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object v4

    .line 161
    check-cast v4, Landroidx/lifecycle/z;

    .line 162
    .line 163
    const-class v5, Landroidx/lifecycle/z;

    .line 164
    .line 165
    invoke-virtual {v5, v4}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    .line 166
    .line 167
    .line 168
    move-result v5

    .line 169
    if-eqz v5, :cond_2

    .line 170
    .line 171
    const-string v0, "null cannot be cast to non-null type T of androidx.lifecycle.ViewModelProvider.get"

    .line 172
    .line 173
    invoke-static {v4, v0}, LA2/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 174
    .line 175
    .line 176
    goto :goto_2

    .line 177
    :cond_2
    new-instance v4, LP/c;

    .line 178
    .line 179
    invoke-direct {v4, v2}, LP/c;-><init>(LP/b;)V

    .line 180
    .line 181
    .line 182
    sget-object v2, Landroidx/lifecycle/A;->b:Landroidx/lifecycle/A;

    .line 183
    .line 184
    iget-object v4, v4, LP/b;->a:Ljava/lang/Object;

    .line 185
    .line 186
    check-cast v4, Ljava/util/LinkedHashMap;

    .line 187
    .line 188
    invoke-interface {v4, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    :try_start_0
    new-instance v4, Landroidx/lifecycle/z;

    .line 192
    .line 193
    invoke-direct {v4}, Landroidx/lifecycle/z;-><init>()V
    :try_end_0
    .catch Ljava/lang/AbstractMethodError; {:try_start_0 .. :try_end_0} :catch_0

    .line 194
    .line 195
    .line 196
    invoke-interface {v0, v3, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    move-result-object v0

    .line 200
    check-cast v0, Landroidx/lifecycle/z;

    .line 201
    .line 202
    if-eqz v0, :cond_3

    .line 203
    .line 204
    invoke-virtual {v0}, Landroidx/lifecycle/z;->a()V

    .line 205
    .line 206
    .line 207
    :cond_3
    :goto_2
    return-object v4

    .line 208
    :catch_0
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 209
    .line 210
    const-string v2, "Factory.create(String) is unsupported.  This Factory requires `CreationExtras` to be passed into `create` method."

    .line 211
    .line 212
    invoke-direct {v0, v2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 213
    .line 214
    .line 215
    throw v0

    .line 216
    :pswitch_2
    sget-object v6, LS2/c;->c:LR2/l;

    .line 217
    .line 218
    check-cast v5, Ljava/lang/ClassLoader;

    .line 219
    .line 220
    invoke-virtual {v5, v0}, Ljava/lang/ClassLoader;->getResources(Ljava/lang/String;)Ljava/util/Enumeration;

    .line 221
    .line 222
    .line 223
    move-result-object v0

    .line 224
    const-string v6, "getResources(\"\")"

    .line 225
    .line 226
    invoke-static {v0, v6}, LA2/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 227
    .line 228
    .line 229
    invoke-static {v0}, Ljava/util/Collections;->list(Ljava/util/Enumeration;)Ljava/util/ArrayList;

    .line 230
    .line 231
    .line 232
    move-result-object v0

    .line 233
    const-string v6, "list(this)"

    .line 234
    .line 235
    invoke-static {v0, v6}, LA2/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 236
    .line 237
    .line 238
    new-instance v7, Ljava/util/ArrayList;

    .line 239
    .line 240
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 241
    .line 242
    .line 243
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 244
    .line 245
    .line 246
    move-result-object v0

    .line 247
    :cond_4
    :goto_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 248
    .line 249
    .line 250
    move-result v8

    .line 251
    const-string v9, "it"

    .line 252
    .line 253
    if-eqz v8, :cond_6

    .line 254
    .line 255
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 256
    .line 257
    .line 258
    move-result-object v8

    .line 259
    check-cast v8, Ljava/net/URL;

    .line 260
    .line 261
    sget-object v10, LS2/c;->c:LR2/l;

    .line 262
    .line 263
    invoke-static {v8, v9}, LA2/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 264
    .line 265
    .line 266
    invoke-virtual {v8}, Ljava/net/URL;->getProtocol()Ljava/lang/String;

    .line 267
    .line 268
    .line 269
    move-result-object v9

    .line 270
    const-string v10, "file"

    .line 271
    .line 272
    invoke-static {v9, v10}, LA2/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 273
    .line 274
    .line 275
    move-result v9

    .line 276
    if-nez v9, :cond_5

    .line 277
    .line 278
    move-object v10, v4

    .line 279
    goto :goto_4

    .line 280
    :cond_5
    sget-object v9, LR2/f;->a:LR2/i;

    .line 281
    .line 282
    sget-object v10, LR2/l;->g:Ljava/lang/String;

    .line 283
    .line 284
    new-instance v10, Ljava/io/File;

    .line 285
    .line 286
    invoke-virtual {v8}, Ljava/net/URL;->toURI()Ljava/net/URI;

    .line 287
    .line 288
    .line 289
    move-result-object v8

    .line 290
    invoke-direct {v10, v8}, Ljava/io/File;-><init>(Ljava/net/URI;)V

    .line 291
    .line 292
    .line 293
    invoke-static {v10}, LG0/f;->l(Ljava/io/File;)LR2/l;

    .line 294
    .line 295
    .line 296
    move-result-object v8

    .line 297
    new-instance v10, Lp2/c;

    .line 298
    .line 299
    invoke-direct {v10, v9, v8}, Lp2/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 300
    .line 301
    .line 302
    :goto_4
    if-eqz v10, :cond_4

    .line 303
    .line 304
    invoke-virtual {v7, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 305
    .line 306
    .line 307
    goto :goto_3

    .line 308
    :cond_6
    const-string v0, "META-INF/MANIFEST.MF"

    .line 309
    .line 310
    invoke-virtual {v5, v0}, Ljava/lang/ClassLoader;->getResources(Ljava/lang/String;)Ljava/util/Enumeration;

    .line 311
    .line 312
    .line 313
    move-result-object v0

    .line 314
    const-string v5, "getResources(\"META-INF/MANIFEST.MF\")"

    .line 315
    .line 316
    invoke-static {v0, v5}, LA2/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 317
    .line 318
    .line 319
    invoke-static {v0}, Ljava/util/Collections;->list(Ljava/util/Enumeration;)Ljava/util/ArrayList;

    .line 320
    .line 321
    .line 322
    move-result-object v0

    .line 323
    invoke-static {v0, v6}, LA2/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 324
    .line 325
    .line 326
    new-instance v5, Ljava/util/ArrayList;

    .line 327
    .line 328
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 329
    .line 330
    .line 331
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 332
    .line 333
    .line 334
    move-result-object v0

    .line 335
    :goto_5
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 336
    .line 337
    .line 338
    move-result v6

    .line 339
    if-eqz v6, :cond_17

    .line 340
    .line 341
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 342
    .line 343
    .line 344
    move-result-object v6

    .line 345
    check-cast v6, Ljava/net/URL;

    .line 346
    .line 347
    sget-object v8, LS2/c;->c:LR2/l;

    .line 348
    .line 349
    invoke-static {v6, v9}, LA2/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 350
    .line 351
    .line 352
    invoke-virtual {v6}, Ljava/net/URL;->toString()Ljava/lang/String;

    .line 353
    .line 354
    .line 355
    move-result-object v6

    .line 356
    const-string v8, "toString()"

    .line 357
    .line 358
    invoke-static {v6, v8}, LA2/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 359
    .line 360
    .line 361
    const-string v8, "jar:file:"

    .line 362
    .line 363
    invoke-virtual {v6, v8}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 364
    .line 365
    .line 366
    move-result v8

    .line 367
    if-nez v8, :cond_7

    .line 368
    .line 369
    :goto_6
    move-object v2, v4

    .line 370
    move-object v3, v2

    .line 371
    move-object/from16 v19, v5

    .line 372
    .line 373
    goto/16 :goto_11

    .line 374
    .line 375
    :cond_7
    const-string v8, "!"

    .line 376
    .line 377
    const/4 v10, 0x6

    .line 378
    and-int/lit8 v10, v10, 0x2

    .line 379
    .line 380
    if-eqz v10, :cond_8

    .line 381
    .line 382
    invoke-static {v6}, LH2/l;->d0(Ljava/lang/CharSequence;)I

    .line 383
    .line 384
    .line 385
    move-result v10

    .line 386
    goto :goto_7

    .line 387
    :cond_8
    const/4 v10, 0x0

    .line 388
    :goto_7
    const-string v11, "<this>"

    .line 389
    .line 390
    invoke-static {v6, v11}, LA2/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 391
    .line 392
    .line 393
    const-string v11, "string"

    .line 394
    .line 395
    invoke-static {v8, v11}, LA2/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 396
    .line 397
    .line 398
    invoke-virtual {v6, v8, v10}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;I)I

    .line 399
    .line 400
    .line 401
    move-result v8

    .line 402
    const/4 v10, -0x1

    .line 403
    if-ne v8, v10, :cond_9

    .line 404
    .line 405
    goto :goto_6

    .line 406
    :cond_9
    sget-object v10, LR2/l;->g:Ljava/lang/String;

    .line 407
    .line 408
    new-instance v10, Ljava/io/File;

    .line 409
    .line 410
    const/4 v11, 0x4

    .line 411
    invoke-virtual {v6, v11, v8}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 412
    .line 413
    .line 414
    move-result-object v6

    .line 415
    const-string v8, "this as java.lang.String\u2026ing(startIndex, endIndex)"

    .line 416
    .line 417
    invoke-static {v6, v8}, LA2/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 418
    .line 419
    .line 420
    invoke-static {v6}, Ljava/net/URI;->create(Ljava/lang/String;)Ljava/net/URI;

    .line 421
    .line 422
    .line 423
    move-result-object v6

    .line 424
    invoke-direct {v10, v6}, Ljava/io/File;-><init>(Ljava/net/URI;)V

    .line 425
    .line 426
    .line 427
    invoke-static {v10}, LG0/f;->l(Ljava/io/File;)LR2/l;

    .line 428
    .line 429
    .line 430
    move-result-object v6

    .line 431
    sget-object v8, LR2/f;->a:LR2/i;

    .line 432
    .line 433
    const-string v10, "not a zip: size="

    .line 434
    .line 435
    const-string v11, "fileSystem"

    .line 436
    .line 437
    invoke-static {v8, v11}, LA2/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 438
    .line 439
    .line 440
    invoke-virtual {v8, v6}, LR2/i;->e(LR2/l;)LR2/h;

    .line 441
    .line 442
    .line 443
    move-result-object v11

    .line 444
    :try_start_1
    invoke-virtual {v11}, LR2/h;->c()J

    .line 445
    .line 446
    .line 447
    move-result-wide v12

    .line 448
    const/16 v14, 0x16

    .line 449
    .line 450
    int-to-long v14, v14

    .line 451
    sub-long/2addr v12, v14

    .line 452
    const-wide/16 v14, 0x0

    .line 453
    .line 454
    cmp-long v16, v12, v14

    .line 455
    .line 456
    if-ltz v16, :cond_16

    .line 457
    .line 458
    const-wide/32 v16, 0x10000

    .line 459
    .line 460
    .line 461
    move-object/from16 v19, v5

    .line 462
    .line 463
    sub-long v4, v12, v16

    .line 464
    .line 465
    invoke-static {v4, v5, v14, v15}, Ljava/lang/Math;->max(JJ)J

    .line 466
    .line 467
    .line 468
    move-result-wide v4

    .line 469
    :goto_8
    invoke-virtual {v11, v12, v13}, LR2/h;->d(J)LR2/d;

    .line 470
    .line 471
    .line 472
    move-result-object v10

    .line 473
    invoke-static {v10}, LT2/a;->c(LR2/t;)LR2/p;

    .line 474
    .line 475
    .line 476
    move-result-object v10
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_3

    .line 477
    :try_start_2
    invoke-virtual {v10}, LR2/p;->a()I

    .line 478
    .line 479
    .line 480
    move-result v2

    .line 481
    const v3, 0x6054b50

    .line 482
    .line 483
    .line 484
    if-ne v2, v3, :cond_14

    .line 485
    .line 486
    invoke-virtual {v10}, LR2/p;->c()S

    .line 487
    .line 488
    .line 489
    move-result v2

    .line 490
    const v3, 0xffff

    .line 491
    .line 492
    .line 493
    and-int/2addr v2, v3

    .line 494
    invoke-virtual {v10}, LR2/p;->c()S

    .line 495
    .line 496
    .line 497
    move-result v4

    .line 498
    and-int/2addr v4, v3

    .line 499
    invoke-virtual {v10}, LR2/p;->c()S

    .line 500
    .line 501
    .line 502
    move-result v5

    .line 503
    and-int/2addr v5, v3

    .line 504
    int-to-long v14, v5

    .line 505
    invoke-virtual {v10}, LR2/p;->c()S

    .line 506
    .line 507
    .line 508
    move-result v5
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_7

    .line 509
    and-int/2addr v5, v3

    .line 510
    move/from16 v21, v4

    .line 511
    .line 512
    int-to-long v3, v5

    .line 513
    cmp-long v3, v14, v3

    .line 514
    .line 515
    const-string v4, "unsupported zip: spanned"

    .line 516
    .line 517
    if-nez v3, :cond_13

    .line 518
    .line 519
    if-nez v2, :cond_13

    .line 520
    .line 521
    if-nez v21, :cond_13

    .line 522
    .line 523
    const-wide/16 v2, 0x4

    .line 524
    .line 525
    :try_start_3
    invoke-virtual {v10, v2, v3}, LR2/p;->g(J)V

    .line 526
    .line 527
    .line 528
    invoke-virtual {v10}, LR2/p;->a()I

    .line 529
    .line 530
    .line 531
    move-result v2

    .line 532
    int-to-long v2, v2

    .line 533
    const-wide v21, 0xffffffffL

    .line 534
    .line 535
    .line 536
    .line 537
    .line 538
    and-long v23, v2, v21

    .line 539
    .line 540
    invoke-virtual {v10}, LR2/p;->c()S

    .line 541
    .line 542
    .line 543
    move-result v2

    .line 544
    const v3, 0xffff

    .line 545
    .line 546
    .line 547
    and-int/2addr v2, v3

    .line 548
    new-instance v3, LR1/z;

    .line 549
    .line 550
    move-object/from16 v20, v3

    .line 551
    .line 552
    move-wide/from16 v21, v14

    .line 553
    .line 554
    move/from16 v25, v2

    .line 555
    .line 556
    invoke-direct/range {v20 .. v25}, LR1/z;-><init>(JJI)V

    .line 557
    .line 558
    .line 559
    int-to-long v14, v2

    .line 560
    invoke-virtual {v10, v14, v15}, LR2/p;->d(J)Ljava/lang/String;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_7

    .line 561
    .line 562
    .line 563
    :try_start_4
    invoke-virtual {v10}, LR2/p;->close()V

    .line 564
    .line 565
    .line 566
    const/16 v5, 0x14

    .line 567
    .line 568
    int-to-long v14, v5

    .line 569
    sub-long/2addr v12, v14

    .line 570
    const-wide/16 v14, 0x0

    .line 571
    .line 572
    cmp-long v5, v12, v14

    .line 573
    .line 574
    if-lez v5, :cond_e

    .line 575
    .line 576
    invoke-virtual {v11, v12, v13}, LR2/h;->d(J)LR2/d;

    .line 577
    .line 578
    .line 579
    move-result-object v5

    .line 580
    invoke-static {v5}, LT2/a;->c(LR2/t;)LR2/p;

    .line 581
    .line 582
    .line 583
    move-result-object v5
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 584
    :try_start_5
    invoke-virtual {v5}, LR2/p;->a()I

    .line 585
    .line 586
    .line 587
    move-result v10

    .line 588
    const v12, 0x7064b50

    .line 589
    .line 590
    .line 591
    if-ne v10, v12, :cond_d

    .line 592
    .line 593
    invoke-virtual {v5}, LR2/p;->a()I

    .line 594
    .line 595
    .line 596
    move-result v3

    .line 597
    invoke-virtual {v5}, LR2/p;->b()J

    .line 598
    .line 599
    .line 600
    move-result-wide v12

    .line 601
    invoke-virtual {v5}, LR2/p;->a()I

    .line 602
    .line 603
    .line 604
    move-result v10

    .line 605
    const/4 v14, 0x1

    .line 606
    if-ne v10, v14, :cond_c

    .line 607
    .line 608
    if-nez v3, :cond_c

    .line 609
    .line 610
    invoke-virtual {v11, v12, v13}, LR2/h;->d(J)LR2/d;

    .line 611
    .line 612
    .line 613
    move-result-object v3

    .line 614
    invoke-static {v3}, LT2/a;->c(LR2/t;)LR2/p;

    .line 615
    .line 616
    .line 617
    move-result-object v3
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 618
    :try_start_6
    invoke-virtual {v3}, LR2/p;->a()I

    .line 619
    .line 620
    .line 621
    move-result v10

    .line 622
    const v12, 0x6064b50

    .line 623
    .line 624
    .line 625
    if-ne v10, v12, :cond_b

    .line 626
    .line 627
    const-wide/16 v12, 0xc

    .line 628
    .line 629
    invoke-virtual {v3, v12, v13}, LR2/p;->g(J)V

    .line 630
    .line 631
    .line 632
    invoke-virtual {v3}, LR2/p;->a()I

    .line 633
    .line 634
    .line 635
    move-result v10

    .line 636
    invoke-virtual {v3}, LR2/p;->a()I

    .line 637
    .line 638
    .line 639
    move-result v12

    .line 640
    invoke-virtual {v3}, LR2/p;->b()J

    .line 641
    .line 642
    .line 643
    move-result-wide v29

    .line 644
    invoke-virtual {v3}, LR2/p;->b()J

    .line 645
    .line 646
    .line 647
    move-result-wide v20

    .line 648
    cmp-long v13, v29, v20

    .line 649
    .line 650
    if-nez v13, :cond_a

    .line 651
    .line 652
    if-nez v10, :cond_a

    .line 653
    .line 654
    if-nez v12, :cond_a

    .line 655
    .line 656
    const-wide/16 v12, 0x8

    .line 657
    .line 658
    invoke-virtual {v3, v12, v13}, LR2/p;->g(J)V

    .line 659
    .line 660
    .line 661
    invoke-virtual {v3}, LR2/p;->b()J

    .line 662
    .line 663
    .line 664
    move-result-wide v31

    .line 665
    new-instance v4, LR1/z;

    .line 666
    .line 667
    move-object/from16 v28, v4

    .line 668
    .line 669
    move/from16 v33, v2

    .line 670
    .line 671
    invoke-direct/range {v28 .. v33}, LR1/z;-><init>(JJI)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 672
    .line 673
    .line 674
    const/4 v2, 0x0

    .line 675
    :try_start_7
    invoke-static {v3, v2}, LT2/a;->f(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 676
    .line 677
    .line 678
    move-object v3, v4

    .line 679
    :goto_9
    const/4 v2, 0x0

    .line 680
    goto :goto_c

    .line 681
    :catchall_0
    move-exception v0

    .line 682
    move-object v2, v0

    .line 683
    goto :goto_d

    .line 684
    :cond_a
    :try_start_8
    new-instance v0, Ljava/io/IOException;

    .line 685
    .line 686
    invoke-direct {v0, v4}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 687
    .line 688
    .line 689
    throw v0

    .line 690
    :goto_a
    move-object v2, v0

    .line 691
    goto :goto_b

    .line 692
    :cond_b
    new-instance v0, Ljava/io/IOException;

    .line 693
    .line 694
    new-instance v2, Ljava/lang/StringBuilder;

    .line 695
    .line 696
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 697
    .line 698
    .line 699
    const-string v4, "bad zip: expected "

    .line 700
    .line 701
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 702
    .line 703
    .line 704
    invoke-static {v12}, LS2/a;->b(I)Ljava/lang/String;

    .line 705
    .line 706
    .line 707
    move-result-object v4

    .line 708
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 709
    .line 710
    .line 711
    const-string v4, " but was "

    .line 712
    .line 713
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 714
    .line 715
    .line 716
    invoke-static {v10}, LS2/a;->b(I)Ljava/lang/String;

    .line 717
    .line 718
    .line 719
    move-result-object v4

    .line 720
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 721
    .line 722
    .line 723
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 724
    .line 725
    .line 726
    move-result-object v2

    .line 727
    invoke-direct {v0, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 728
    .line 729
    .line 730
    throw v0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_1

    .line 731
    :catchall_1
    move-exception v0

    .line 732
    goto :goto_a

    .line 733
    :goto_b
    :try_start_9
    throw v2
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_2

    .line 734
    :catchall_2
    move-exception v0

    .line 735
    move-object v4, v0

    .line 736
    :try_start_a
    invoke-static {v3, v2}, LT2/a;->f(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 737
    .line 738
    .line 739
    throw v4

    .line 740
    :cond_c
    new-instance v0, Ljava/io/IOException;

    .line 741
    .line 742
    invoke-direct {v0, v4}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 743
    .line 744
    .line 745
    throw v0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_0

    .line 746
    :cond_d
    const/4 v14, 0x1

    .line 747
    goto :goto_9

    .line 748
    :goto_c
    :try_start_b
    invoke-static {v5, v2}, LT2/a;->f(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_3

    .line 749
    .line 750
    .line 751
    goto :goto_e

    .line 752
    :catchall_3
    move-exception v0

    .line 753
    move-object v2, v0

    .line 754
    goto/16 :goto_14

    .line 755
    .line 756
    :goto_d
    :try_start_c
    throw v2
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_4

    .line 757
    :catchall_4
    move-exception v0

    .line 758
    move-object v3, v0

    .line 759
    :try_start_d
    invoke-static {v5, v2}, LT2/a;->f(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 760
    .line 761
    .line 762
    throw v3

    .line 763
    :cond_e
    const/4 v14, 0x1

    .line 764
    :goto_e
    iget-wide v4, v3, LR1/z;->b:J

    .line 765
    .line 766
    new-instance v2, Ljava/util/ArrayList;

    .line 767
    .line 768
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 769
    .line 770
    .line 771
    invoke-virtual {v11, v4, v5}, LR2/h;->d(J)LR2/d;

    .line 772
    .line 773
    .line 774
    move-result-object v10

    .line 775
    invoke-static {v10}, LT2/a;->c(LR2/t;)LR2/p;

    .line 776
    .line 777
    .line 778
    move-result-object v10
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_3

    .line 779
    :try_start_e
    iget-wide v12, v3, LR1/z;->a:J

    .line 780
    .line 781
    const-wide/16 v26, 0x0

    .line 782
    .line 783
    :goto_f
    cmp-long v3, v26, v12

    .line 784
    .line 785
    if-gez v3, :cond_11

    .line 786
    .line 787
    invoke-static {v10}, LS2/a;->c(LR2/p;)LS2/d;

    .line 788
    .line 789
    .line 790
    move-result-object v3

    .line 791
    iget-wide v14, v3, LS2/d;->e:J

    .line 792
    .line 793
    cmp-long v14, v14, v4

    .line 794
    .line 795
    if-gez v14, :cond_10

    .line 796
    .line 797
    sget-object v14, LS2/c;->c:LR2/l;

    .line 798
    .line 799
    iget-object v14, v3, LS2/d;->a:LR2/l;

    .line 800
    .line 801
    invoke-static {v14}, LD0/g;->d(LR2/l;)Z

    .line 802
    .line 803
    .line 804
    move-result v14

    .line 805
    if-eqz v14, :cond_f

    .line 806
    .line 807
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 808
    .line 809
    .line 810
    goto :goto_10

    .line 811
    :catchall_5
    move-exception v0

    .line 812
    move-object v2, v0

    .line 813
    goto :goto_12

    .line 814
    :cond_f
    :goto_10
    const-wide/16 v14, 0x1

    .line 815
    .line 816
    add-long v26, v26, v14

    .line 817
    .line 818
    const/4 v14, 0x1

    .line 819
    goto :goto_f

    .line 820
    :cond_10
    new-instance v0, Ljava/io/IOException;

    .line 821
    .line 822
    const-string v2, "bad zip: local file header offset >= central directory offset"

    .line 823
    .line 824
    invoke-direct {v0, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 825
    .line 826
    .line 827
    throw v0
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_5

    .line 828
    :cond_11
    const/4 v3, 0x0

    .line 829
    :try_start_f
    invoke-static {v10, v3}, LT2/a;->f(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 830
    .line 831
    .line 832
    invoke-static {v2}, LS2/a;->a(Ljava/util/ArrayList;)Ljava/util/LinkedHashMap;

    .line 833
    .line 834
    .line 835
    move-result-object v2

    .line 836
    new-instance v4, LR2/u;

    .line 837
    .line 838
    invoke-direct {v4, v6, v8, v2}, LR2/u;-><init>(LR2/l;LR2/i;Ljava/util/LinkedHashMap;)V
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_3

    .line 839
    .line 840
    .line 841
    invoke-static {v11, v3}, LT2/a;->f(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 842
    .line 843
    .line 844
    sget-object v2, LS2/c;->c:LR2/l;

    .line 845
    .line 846
    new-instance v5, Lp2/c;

    .line 847
    .line 848
    invoke-direct {v5, v4, v2}, Lp2/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 849
    .line 850
    .line 851
    move-object v2, v5

    .line 852
    :goto_11
    move-object/from16 v14, v19

    .line 853
    .line 854
    if-eqz v2, :cond_12

    .line 855
    .line 856
    invoke-virtual {v14, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 857
    .line 858
    .line 859
    :cond_12
    move-object v4, v3

    .line 860
    move-object v5, v14

    .line 861
    goto/16 :goto_5

    .line 862
    .line 863
    :goto_12
    :try_start_10
    throw v2
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_6

    .line 864
    :catchall_6
    move-exception v0

    .line 865
    move-object v3, v0

    .line 866
    :try_start_11
    invoke-static {v10, v2}, LT2/a;->f(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 867
    .line 868
    .line 869
    throw v3
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_3

    .line 870
    :catchall_7
    move-exception v0

    .line 871
    goto :goto_13

    .line 872
    :cond_13
    :try_start_12
    new-instance v0, Ljava/io/IOException;

    .line 873
    .line 874
    invoke-direct {v0, v4}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 875
    .line 876
    .line 877
    throw v0
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_7

    .line 878
    :cond_14
    move-object/from16 v14, v19

    .line 879
    .line 880
    const/4 v3, 0x0

    .line 881
    :try_start_13
    invoke-virtual {v10}, LR2/p;->close()V

    .line 882
    .line 883
    .line 884
    const-wide/16 v18, -0x1

    .line 885
    .line 886
    add-long v12, v12, v18

    .line 887
    .line 888
    cmp-long v2, v12, v4

    .line 889
    .line 890
    if-ltz v2, :cond_15

    .line 891
    .line 892
    move-object/from16 v19, v14

    .line 893
    .line 894
    const-wide/16 v14, 0x0

    .line 895
    .line 896
    goto/16 :goto_8

    .line 897
    .line 898
    :cond_15
    new-instance v0, Ljava/io/IOException;

    .line 899
    .line 900
    const-string v2, "not a zip: end of central directory signature not found"

    .line 901
    .line 902
    invoke-direct {v0, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 903
    .line 904
    .line 905
    throw v0

    .line 906
    :goto_13
    invoke-virtual {v10}, LR2/p;->close()V

    .line 907
    .line 908
    .line 909
    throw v0

    .line 910
    :cond_16
    new-instance v0, Ljava/io/IOException;

    .line 911
    .line 912
    new-instance v2, Ljava/lang/StringBuilder;

    .line 913
    .line 914
    invoke-direct {v2, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 915
    .line 916
    .line 917
    invoke-virtual {v11}, LR2/h;->c()J

    .line 918
    .line 919
    .line 920
    move-result-wide v3

    .line 921
    invoke-virtual {v2, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 922
    .line 923
    .line 924
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 925
    .line 926
    .line 927
    move-result-object v2

    .line 928
    invoke-direct {v0, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 929
    .line 930
    .line 931
    throw v0
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_3

    .line 932
    :goto_14
    :try_start_14
    throw v2
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_8

    .line 933
    :catchall_8
    move-exception v0

    .line 934
    move-object v3, v0

    .line 935
    invoke-static {v11, v2}, LT2/a;->f(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 936
    .line 937
    .line 938
    throw v3

    .line 939
    :cond_17
    move-object v14, v5

    .line 940
    new-instance v0, Ljava/util/ArrayList;

    .line 941
    .line 942
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 943
    .line 944
    .line 945
    move-result v2

    .line 946
    invoke-virtual {v14}, Ljava/util/ArrayList;->size()I

    .line 947
    .line 948
    .line 949
    move-result v3

    .line 950
    add-int/2addr v3, v2

    .line 951
    invoke-direct {v0, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 952
    .line 953
    .line 954
    invoke-virtual {v0, v7}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 955
    .line 956
    .line 957
    invoke-virtual {v0, v14}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 958
    .line 959
    .line 960
    return-object v0

    .line 961
    :pswitch_3
    check-cast v5, LM/b;

    .line 962
    .line 963
    invoke-virtual {v5}, LM/b;->a()Ljava/lang/Object;

    .line 964
    .line 965
    .line 966
    move-result-object v2

    .line 967
    check-cast v2, Ljava/io/File;

    .line 968
    .line 969
    invoke-virtual {v2}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 970
    .line 971
    .line 972
    move-result-object v3

    .line 973
    const-string v4, "getName(...)"

    .line 974
    .line 975
    invoke-static {v3, v4}, LA2/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 976
    .line 977
    .line 978
    invoke-static {v3, v0}, LH2/l;->m0(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 979
    .line 980
    .line 981
    move-result-object v0

    .line 982
    const-string v3, "preferences_pb"

    .line 983
    .line 984
    invoke-virtual {v0, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 985
    .line 986
    .line 987
    move-result v0

    .line 988
    if-eqz v0, :cond_18

    .line 989
    .line 990
    sget-object v0, LR2/l;->g:Ljava/lang/String;

    .line 991
    .line 992
    invoke-virtual {v2}, Ljava/io/File;->getAbsoluteFile()Ljava/io/File;

    .line 993
    .line 994
    .line 995
    move-result-object v0

    .line 996
    const-string v2, "file.absoluteFile"

    .line 997
    .line 998
    invoke-static {v0, v2}, LA2/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 999
    .line 1000
    .line 1001
    invoke-static {v0}, LG0/f;->l(Ljava/io/File;)LR2/l;

    .line 1002
    .line 1003
    .line 1004
    move-result-object v0

    .line 1005
    return-object v0

    .line 1006
    :cond_18
    new-instance v0, Ljava/lang/StringBuilder;

    .line 1007
    .line 1008
    const-string v3, "File extension for file: "

    .line 1009
    .line 1010
    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1011
    .line 1012
    .line 1013
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1014
    .line 1015
    .line 1016
    const-string v2, " does not match required extension for Preferences file: preferences_pb"

    .line 1017
    .line 1018
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1019
    .line 1020
    .line 1021
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1022
    .line 1023
    .line 1024
    move-result-object v0

    .line 1025
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 1026
    .line 1027
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 1028
    .line 1029
    .line 1030
    move-result-object v0

    .line 1031
    invoke-direct {v2, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1032
    .line 1033
    .line 1034
    throw v2

    .line 1035
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
