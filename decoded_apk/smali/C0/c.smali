.class public final synthetic LC0/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic f:I

.field public final g:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, LC0/c;->f:I

    iput-object p2, p0, LC0/c;->g:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(LF0/h;Lm0/y;)V
    .locals 0

    const/4 p1, 0x3

    iput p1, p0, LC0/c;->f:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LC0/c;->g:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lb0/n;I)V
    .locals 0

    const/16 p2, 0xf

    iput p2, p0, LC0/c;->f:I

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LC0/c;->g:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 15

    .line 1
    const/4 v0, 0x2

    .line 2
    const-wide/16 v1, 0x0

    .line 3
    .line 4
    const/4 v3, 0x1

    .line 5
    const/4 v4, 0x0

    .line 6
    const/4 v5, 0x0

    .line 7
    iget v6, p0, LC0/c;->f:I

    .line 8
    .line 9
    packed-switch v6, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, LC0/c;->g:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v0, Lb0/n;

    .line 15
    .line 16
    iget-object v0, v0, Lb0/n;->f:Ljava/lang/Object;

    .line 17
    .line 18
    return-void

    .line 19
    :pswitch_0
    iget-object v0, p0, LC0/c;->g:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v0, Lm0/t;

    .line 22
    .line 23
    iget-object v1, v0, Lm0/t;->b:Lm0/d;

    .line 24
    .line 25
    invoke-virtual {v1, v4}, Lm0/d;->t(I)V

    .line 26
    .line 27
    .line 28
    sget-object v2, Lm0/H;->l:Lm0/h;

    .line 29
    .line 30
    const/4 v3, 0x6

    .line 31
    const/16 v4, 0x18

    .line 32
    .line 33
    invoke-virtual {v1, v4, v3, v2}, Lm0/d;->H(IILm0/h;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0, v2}, Lm0/t;->a(Lm0/h;)V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :pswitch_1
    iget-object v0, p0, LC0/c;->g:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast v0, Landroidx/appcompat/widget/Toolbar;

    .line 43
    .line 44
    iget-object v0, v0, Landroidx/appcompat/widget/Toolbar;->f:Landroidx/appcompat/widget/ActionMenuView;

    .line 45
    .line 46
    if-eqz v0, :cond_0

    .line 47
    .line 48
    iget-object v0, v0, Landroidx/appcompat/widget/ActionMenuView;->x:Lk/i;

    .line 49
    .line 50
    if-eqz v0, :cond_0

    .line 51
    .line 52
    invoke-virtual {v0}, Lk/i;->h()Z

    .line 53
    .line 54
    .line 55
    :cond_0
    return-void

    .line 56
    :pswitch_2
    iget-object v0, p0, LC0/c;->g:Ljava/lang/Object;

    .line 57
    .line 58
    check-cast v0, Lk/z;

    .line 59
    .line 60
    iput-object v5, v0, Lk/z;->r:LC0/c;

    .line 61
    .line 62
    invoke-virtual {v0}, Lk/z;->drawableStateChanged()V

    .line 63
    .line 64
    .line 65
    return-void

    .line 66
    :pswitch_3
    :try_start_0
    iget-object v0, p0, LC0/c;->g:Ljava/lang/Object;

    .line 67
    .line 68
    check-cast v0, Lb/l;

    .line 69
    .line 70
    invoke-static {v0}, Lb/l;->f(Lb/l;)V
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0

    .line 71
    .line 72
    .line 73
    goto :goto_2

    .line 74
    :catch_0
    move-exception v0

    .line 75
    goto :goto_0

    .line 76
    :catch_1
    move-exception v0

    .line 77
    goto :goto_1

    .line 78
    :goto_0
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    const-string v2, "Attempt to invoke virtual method \'android.os.Handler android.app.FragmentHostCallback.getHandler()\' on a null object reference"

    .line 83
    .line 84
    invoke-static {v1, v2}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 85
    .line 86
    .line 87
    move-result v1

    .line 88
    if-eqz v1, :cond_1

    .line 89
    .line 90
    goto :goto_2

    .line 91
    :cond_1
    throw v0

    .line 92
    :goto_1
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    const-string v2, "Can not perform this action after onSaveInstanceState"

    .line 97
    .line 98
    invoke-static {v1, v2}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 99
    .line 100
    .line 101
    move-result v1

    .line 102
    if-eqz v1, :cond_2

    .line 103
    .line 104
    :goto_2
    return-void

    .line 105
    :cond_2
    throw v0

    .line 106
    :pswitch_4
    iget-object v0, p0, LC0/c;->g:Ljava/lang/Object;

    .line 107
    .line 108
    check-cast v0, Landroidx/lifecycle/p;

    .line 109
    .line 110
    iget-object v0, v0, Landroidx/lifecycle/p;->a:Ljava/lang/Object;

    .line 111
    .line 112
    monitor-enter v0

    .line 113
    :try_start_1
    iget-object v1, p0, LC0/c;->g:Ljava/lang/Object;

    .line 114
    .line 115
    check-cast v1, Landroidx/lifecycle/p;

    .line 116
    .line 117
    iget-object v1, v1, Landroidx/lifecycle/p;->f:Ljava/lang/Object;

    .line 118
    .line 119
    iget-object v2, p0, LC0/c;->g:Ljava/lang/Object;

    .line 120
    .line 121
    check-cast v2, Landroidx/lifecycle/p;

    .line 122
    .line 123
    sget-object v4, Landroidx/lifecycle/p;->k:Ljava/lang/Object;

    .line 124
    .line 125
    iput-object v4, v2, Landroidx/lifecycle/p;->f:Ljava/lang/Object;

    .line 126
    .line 127
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 128
    iget-object v0, p0, LC0/c;->g:Ljava/lang/Object;

    .line 129
    .line 130
    check-cast v0, Landroidx/lifecycle/p;

    .line 131
    .line 132
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 133
    .line 134
    .line 135
    const-string v2, "setValue"

    .line 136
    .line 137
    invoke-static {v2}, Landroidx/lifecycle/p;->a(Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    iget v2, v0, Landroidx/lifecycle/p;->g:I

    .line 141
    .line 142
    add-int/2addr v2, v3

    .line 143
    iput v2, v0, Landroidx/lifecycle/p;->g:I

    .line 144
    .line 145
    iput-object v1, v0, Landroidx/lifecycle/p;->e:Ljava/lang/Object;

    .line 146
    .line 147
    invoke-virtual {v0, v5}, Landroidx/lifecycle/p;->b(Landroidx/lifecycle/o;)V

    .line 148
    .line 149
    .line 150
    return-void

    .line 151
    :catchall_0
    move-exception v1

    .line 152
    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 153
    throw v1

    .line 154
    :pswitch_5
    iget-object v0, p0, LC0/c;->g:Ljava/lang/Object;

    .line 155
    .line 156
    check-cast v0, LV0/a;

    .line 157
    .line 158
    iget-object v1, v0, LV0/a;->a:Ljava/lang/Object;

    .line 159
    .line 160
    monitor-enter v1

    .line 161
    :try_start_3
    invoke-virtual {v0}, LV0/a;->b()Z

    .line 162
    .line 163
    .line 164
    move-result v2

    .line 165
    if-nez v2, :cond_3

    .line 166
    .line 167
    monitor-exit v1

    .line 168
    goto :goto_3

    .line 169
    :catchall_1
    move-exception v0

    .line 170
    goto :goto_4

    .line 171
    :cond_3
    const-string v2, "WakeLock"

    .line 172
    .line 173
    iget-object v4, v0, LV0/a;->j:Ljava/lang/String;

    .line 174
    .line 175
    invoke-static {v4}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v4

    .line 179
    const-string v5, " ** IS FORCE-RELEASED ON TIMEOUT **"

    .line 180
    .line 181
    invoke-virtual {v4, v5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v4

    .line 185
    invoke-static {v2, v4}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 186
    .line 187
    .line 188
    invoke-virtual {v0}, LV0/a;->d()V

    .line 189
    .line 190
    .line 191
    invoke-virtual {v0}, LV0/a;->b()Z

    .line 192
    .line 193
    .line 194
    move-result v2

    .line 195
    if-nez v2, :cond_4

    .line 196
    .line 197
    monitor-exit v1

    .line 198
    goto :goto_3

    .line 199
    :cond_4
    iput v3, v0, LV0/a;->c:I

    .line 200
    .line 201
    invoke-virtual {v0}, LV0/a;->e()V

    .line 202
    .line 203
    .line 204
    monitor-exit v1

    .line 205
    :goto_3
    return-void

    .line 206
    :goto_4
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 207
    throw v0

    .line 208
    :pswitch_6
    iget-object v0, p0, LC0/c;->g:Ljava/lang/Object;

    .line 209
    .line 210
    check-cast v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;

    .line 211
    .line 212
    invoke-virtual {v0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->J()Z

    .line 213
    .line 214
    .line 215
    return-void

    .line 216
    :pswitch_7
    iget-object v0, p0, LC0/c;->g:Ljava/lang/Object;

    .line 217
    .line 218
    check-cast v0, Landroidx/recyclerview/widget/RecyclerView;

    .line 219
    .line 220
    iget-object v0, v0, Landroidx/recyclerview/widget/RecyclerView;->I:LT/s;

    .line 221
    .line 222
    if-eqz v0, :cond_12

    .line 223
    .line 224
    check-cast v0, LT/c;

    .line 225
    .line 226
    iget-object v3, v0, LT/c;->e:Ljava/util/ArrayList;

    .line 227
    .line 228
    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    .line 229
    .line 230
    .line 231
    move-result v6

    .line 232
    iget-object v7, v0, LT/c;->g:Ljava/util/ArrayList;

    .line 233
    .line 234
    invoke-virtual {v7}, Ljava/util/ArrayList;->isEmpty()Z

    .line 235
    .line 236
    .line 237
    move-result v8

    .line 238
    iget-object v9, v0, LT/c;->h:Ljava/util/ArrayList;

    .line 239
    .line 240
    invoke-virtual {v9}, Ljava/util/ArrayList;->isEmpty()Z

    .line 241
    .line 242
    .line 243
    move-result v10

    .line 244
    iget-object v11, v0, LT/c;->f:Ljava/util/ArrayList;

    .line 245
    .line 246
    invoke-virtual {v11}, Ljava/util/ArrayList;->isEmpty()Z

    .line 247
    .line 248
    .line 249
    move-result v12

    .line 250
    if-eqz v6, :cond_5

    .line 251
    .line 252
    if-eqz v8, :cond_5

    .line 253
    .line 254
    if-eqz v12, :cond_5

    .line 255
    .line 256
    if-eqz v10, :cond_5

    .line 257
    .line 258
    goto/16 :goto_9

    .line 259
    .line 260
    :cond_5
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 261
    .line 262
    .line 263
    move-result-object v13

    .line 264
    invoke-interface {v13}, Ljava/util/Iterator;->hasNext()Z

    .line 265
    .line 266
    .line 267
    move-result v14

    .line 268
    if-nez v14, :cond_11

    .line 269
    .line 270
    invoke-virtual {v3}, Ljava/util/ArrayList;->clear()V

    .line 271
    .line 272
    .line 273
    if-nez v8, :cond_8

    .line 274
    .line 275
    new-instance v3, Ljava/util/ArrayList;

    .line 276
    .line 277
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 278
    .line 279
    .line 280
    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 281
    .line 282
    .line 283
    iget-object v13, v0, LT/c;->j:Ljava/util/ArrayList;

    .line 284
    .line 285
    invoke-virtual {v13, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 286
    .line 287
    .line 288
    invoke-virtual {v7}, Ljava/util/ArrayList;->clear()V

    .line 289
    .line 290
    .line 291
    if-eqz v6, :cond_7

    .line 292
    .line 293
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 294
    .line 295
    .line 296
    move-result-object v7

    .line 297
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 298
    .line 299
    .line 300
    move-result v14

    .line 301
    if-nez v14, :cond_6

    .line 302
    .line 303
    invoke-virtual {v3}, Ljava/util/ArrayList;->clear()V

    .line 304
    .line 305
    .line 306
    invoke-virtual {v13, v3}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 307
    .line 308
    .line 309
    goto :goto_5

    .line 310
    :cond_6
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 311
    .line 312
    .line 313
    move-result-object v0

    .line 314
    invoke-static {v0}, LA2/h;->o(Ljava/lang/Object;)V

    .line 315
    .line 316
    .line 317
    throw v5

    .line 318
    :cond_7
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 319
    .line 320
    .line 321
    move-result-object v0

    .line 322
    invoke-static {v0}, LA2/h;->o(Ljava/lang/Object;)V

    .line 323
    .line 324
    .line 325
    throw v5

    .line 326
    :cond_8
    :goto_5
    if-nez v10, :cond_b

    .line 327
    .line 328
    new-instance v3, Ljava/util/ArrayList;

    .line 329
    .line 330
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 331
    .line 332
    .line 333
    invoke-virtual {v3, v9}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 334
    .line 335
    .line 336
    iget-object v7, v0, LT/c;->k:Ljava/util/ArrayList;

    .line 337
    .line 338
    invoke-virtual {v7, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 339
    .line 340
    .line 341
    invoke-virtual {v9}, Ljava/util/ArrayList;->clear()V

    .line 342
    .line 343
    .line 344
    if-eqz v6, :cond_a

    .line 345
    .line 346
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 347
    .line 348
    .line 349
    move-result-object v9

    .line 350
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    .line 351
    .line 352
    .line 353
    move-result v13

    .line 354
    if-nez v13, :cond_9

    .line 355
    .line 356
    invoke-virtual {v3}, Ljava/util/ArrayList;->clear()V

    .line 357
    .line 358
    .line 359
    invoke-virtual {v7, v3}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 360
    .line 361
    .line 362
    goto :goto_6

    .line 363
    :cond_9
    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 364
    .line 365
    .line 366
    move-result-object v0

    .line 367
    invoke-static {v0}, LA2/h;->o(Ljava/lang/Object;)V

    .line 368
    .line 369
    .line 370
    throw v5

    .line 371
    :cond_a
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 372
    .line 373
    .line 374
    move-result-object v0

    .line 375
    invoke-static {v0}, LA2/h;->o(Ljava/lang/Object;)V

    .line 376
    .line 377
    .line 378
    throw v5

    .line 379
    :cond_b
    :goto_6
    if-nez v12, :cond_12

    .line 380
    .line 381
    new-instance v3, Ljava/util/ArrayList;

    .line 382
    .line 383
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 384
    .line 385
    .line 386
    invoke-virtual {v3, v11}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 387
    .line 388
    .line 389
    iget-object v5, v0, LT/c;->i:Ljava/util/ArrayList;

    .line 390
    .line 391
    invoke-virtual {v5, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 392
    .line 393
    .line 394
    invoke-virtual {v11}, Ljava/util/ArrayList;->clear()V

    .line 395
    .line 396
    .line 397
    if-eqz v6, :cond_e

    .line 398
    .line 399
    if-eqz v8, :cond_e

    .line 400
    .line 401
    if-nez v10, :cond_c

    .line 402
    .line 403
    goto :goto_7

    .line 404
    :cond_c
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 405
    .line 406
    .line 407
    move-result-object v0

    .line 408
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 409
    .line 410
    .line 411
    move-result v1

    .line 412
    if-nez v1, :cond_d

    .line 413
    .line 414
    invoke-virtual {v3}, Ljava/util/ArrayList;->clear()V

    .line 415
    .line 416
    .line 417
    invoke-virtual {v5, v3}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 418
    .line 419
    .line 420
    goto :goto_9

    .line 421
    :cond_d
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 422
    .line 423
    .line 424
    move-result-object v0

    .line 425
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 426
    .line 427
    .line 428
    new-instance v0, Ljava/lang/ClassCastException;

    .line 429
    .line 430
    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    .line 431
    .line 432
    .line 433
    throw v0

    .line 434
    :cond_e
    :goto_7
    if-nez v8, :cond_f

    .line 435
    .line 436
    iget-wide v5, v0, LT/s;->c:J

    .line 437
    .line 438
    goto :goto_8

    .line 439
    :cond_f
    move-wide v5, v1

    .line 440
    :goto_8
    if-nez v10, :cond_10

    .line 441
    .line 442
    iget-wide v1, v0, LT/s;->d:J

    .line 443
    .line 444
    :cond_10
    invoke-static {v5, v6, v1, v2}, Ljava/lang/Math;->max(JJ)J

    .line 445
    .line 446
    .line 447
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 448
    .line 449
    .line 450
    move-result-object v0

    .line 451
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 452
    .line 453
    .line 454
    new-instance v0, Ljava/lang/ClassCastException;

    .line 455
    .line 456
    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    .line 457
    .line 458
    .line 459
    throw v0

    .line 460
    :cond_11
    invoke-interface {v13}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 461
    .line 462
    .line 463
    move-result-object v0

    .line 464
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 465
    .line 466
    .line 467
    new-instance v0, Ljava/lang/ClassCastException;

    .line 468
    .line 469
    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    .line 470
    .line 471
    .line 472
    throw v0

    .line 473
    :cond_12
    :goto_9
    return-void

    .line 474
    :pswitch_8
    iget-object v1, p0, LC0/c;->g:Ljava/lang/Object;

    .line 475
    .line 476
    check-cast v1, LT/g;

    .line 477
    .line 478
    iget v2, v1, LT/g;->v:I

    .line 479
    .line 480
    iget-object v5, v1, LT/g;->u:Landroid/animation/ValueAnimator;

    .line 481
    .line 482
    if-eq v2, v3, :cond_13

    .line 483
    .line 484
    if-eq v2, v0, :cond_14

    .line 485
    .line 486
    goto :goto_a

    .line 487
    :cond_13
    invoke-virtual {v5}, Landroid/animation/ValueAnimator;->cancel()V

    .line 488
    .line 489
    .line 490
    :cond_14
    const/4 v2, 0x3

    .line 491
    iput v2, v1, LT/g;->v:I

    .line 492
    .line 493
    invoke-virtual {v5}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 494
    .line 495
    .line 496
    move-result-object v1

    .line 497
    check-cast v1, Ljava/lang/Float;

    .line 498
    .line 499
    invoke-virtual {v1}, Ljava/lang/Float;->floatValue()F

    .line 500
    .line 501
    .line 502
    move-result v1

    .line 503
    new-array v0, v0, [F

    .line 504
    .line 505
    aput v1, v0, v4

    .line 506
    .line 507
    const/4 v1, 0x0

    .line 508
    aput v1, v0, v3

    .line 509
    .line 510
    invoke-virtual {v5, v0}, Landroid/animation/ValueAnimator;->setFloatValues([F)V

    .line 511
    .line 512
    .line 513
    const/16 v0, 0x1f4

    .line 514
    .line 515
    int-to-long v0, v0

    .line 516
    invoke-virtual {v5, v0, v1}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 517
    .line 518
    .line 519
    invoke-virtual {v5}, Landroid/animation/ValueAnimator;->start()V

    .line 520
    .line 521
    .line 522
    :goto_a
    return-void

    .line 523
    :pswitch_9
    iget-object v0, p0, LC0/c;->g:Ljava/lang/Object;

    .line 524
    .line 525
    check-cast v0, LO/k;

    .line 526
    .line 527
    invoke-virtual {v0}, LO/k;->i()V

    .line 528
    .line 529
    .line 530
    throw v5

    .line 531
    :pswitch_a
    iget-object v0, p0, LC0/c;->g:Ljava/lang/Object;

    .line 532
    .line 533
    check-cast v0, LG/f;

    .line 534
    .line 535
    iget-boolean v3, v0, LG/f;->o:Z

    .line 536
    .line 537
    if-nez v3, :cond_15

    .line 538
    .line 539
    goto/16 :goto_c

    .line 540
    .line 541
    :cond_15
    iget-boolean v3, v0, LG/f;->m:Z

    .line 542
    .line 543
    iget-object v5, v0, LG/f;->a:LG/a;

    .line 544
    .line 545
    if-eqz v3, :cond_16

    .line 546
    .line 547
    iput-boolean v4, v0, LG/f;->m:Z

    .line 548
    .line 549
    invoke-static {}, Landroid/view/animation/AnimationUtils;->currentAnimationTimeMillis()J

    .line 550
    .line 551
    .line 552
    move-result-wide v6

    .line 553
    iput-wide v6, v5, LG/a;->e:J

    .line 554
    .line 555
    const-wide/16 v8, -0x1

    .line 556
    .line 557
    iput-wide v8, v5, LG/a;->g:J

    .line 558
    .line 559
    iput-wide v6, v5, LG/a;->f:J

    .line 560
    .line 561
    const/high16 v3, 0x3f000000    # 0.5f

    .line 562
    .line 563
    iput v3, v5, LG/a;->h:F

    .line 564
    .line 565
    :cond_16
    iget-wide v6, v5, LG/a;->g:J

    .line 566
    .line 567
    cmp-long v3, v6, v1

    .line 568
    .line 569
    if-lez v3, :cond_17

    .line 570
    .line 571
    invoke-static {}, Landroid/view/animation/AnimationUtils;->currentAnimationTimeMillis()J

    .line 572
    .line 573
    .line 574
    move-result-wide v6

    .line 575
    iget-wide v8, v5, LG/a;->g:J

    .line 576
    .line 577
    iget v3, v5, LG/a;->i:I

    .line 578
    .line 579
    int-to-long v10, v3

    .line 580
    add-long/2addr v8, v10

    .line 581
    cmp-long v3, v6, v8

    .line 582
    .line 583
    if-lez v3, :cond_17

    .line 584
    .line 585
    goto :goto_b

    .line 586
    :cond_17
    invoke-virtual {v0}, LG/f;->e()Z

    .line 587
    .line 588
    .line 589
    move-result v3

    .line 590
    if-nez v3, :cond_18

    .line 591
    .line 592
    :goto_b
    iput-boolean v4, v0, LG/f;->o:Z

    .line 593
    .line 594
    goto :goto_c

    .line 595
    :cond_18
    iget-boolean v3, v0, LG/f;->n:Z

    .line 596
    .line 597
    iget-object v6, v0, LG/f;->c:Landroid/widget/ListView;

    .line 598
    .line 599
    if-eqz v3, :cond_19

    .line 600
    .line 601
    iput-boolean v4, v0, LG/f;->n:Z

    .line 602
    .line 603
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 604
    .line 605
    .line 606
    move-result-wide v9

    .line 607
    const/4 v13, 0x0

    .line 608
    const/4 v14, 0x0

    .line 609
    const/4 v11, 0x3

    .line 610
    const/4 v12, 0x0

    .line 611
    move-wide v7, v9

    .line 612
    invoke-static/range {v7 .. v14}, Landroid/view/MotionEvent;->obtain(JJIFFI)Landroid/view/MotionEvent;

    .line 613
    .line 614
    .line 615
    move-result-object v3

    .line 616
    invoke-virtual {v6, v3}, Landroid/view/View;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 617
    .line 618
    .line 619
    invoke-virtual {v3}, Landroid/view/MotionEvent;->recycle()V

    .line 620
    .line 621
    .line 622
    :cond_19
    iget-wide v3, v5, LG/a;->f:J

    .line 623
    .line 624
    cmp-long v1, v3, v1

    .line 625
    .line 626
    if-eqz v1, :cond_1a

    .line 627
    .line 628
    invoke-static {}, Landroid/view/animation/AnimationUtils;->currentAnimationTimeMillis()J

    .line 629
    .line 630
    .line 631
    move-result-wide v1

    .line 632
    invoke-virtual {v5, v1, v2}, LG/a;->a(J)F

    .line 633
    .line 634
    .line 635
    move-result v3

    .line 636
    const/high16 v4, -0x3f800000    # -4.0f

    .line 637
    .line 638
    mul-float/2addr v4, v3

    .line 639
    mul-float/2addr v4, v3

    .line 640
    const/high16 v7, 0x40800000    # 4.0f

    .line 641
    .line 642
    mul-float/2addr v3, v7

    .line 643
    add-float/2addr v3, v4

    .line 644
    iget-wide v7, v5, LG/a;->f:J

    .line 645
    .line 646
    sub-long v7, v1, v7

    .line 647
    .line 648
    iput-wide v1, v5, LG/a;->f:J

    .line 649
    .line 650
    long-to-float v1, v7

    .line 651
    mul-float/2addr v1, v3

    .line 652
    iget v2, v5, LG/a;->d:F

    .line 653
    .line 654
    mul-float/2addr v1, v2

    .line 655
    float-to-int v1, v1

    .line 656
    iget-object v0, v0, LG/f;->q:Lk/z;

    .line 657
    .line 658
    invoke-virtual {v0, v1}, Landroid/widget/AbsListView;->scrollListBy(I)V

    .line 659
    .line 660
    .line 661
    sget-object v0, LB/B;->a:Ljava/lang/reflect/Field;

    .line 662
    .line 663
    invoke-virtual {v6, p0}, Landroid/view/View;->postOnAnimation(Ljava/lang/Runnable;)V

    .line 664
    .line 665
    .line 666
    :goto_c
    return-void

    .line 667
    :cond_1a
    new-instance v0, Ljava/lang/RuntimeException;

    .line 668
    .line 669
    const-string v1, "Cannot compute scroll delta before calling start()"

    .line 670
    .line 671
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 672
    .line 673
    .line 674
    throw v0

    .line 675
    :pswitch_b
    throw v5

    .line 676
    :pswitch_c
    iget-object v0, p0, LC0/c;->g:Ljava/lang/Object;

    .line 677
    .line 678
    check-cast v0, LC/k;

    .line 679
    .line 680
    iget-object v0, v0, LC/k;->g:Ljava/lang/Object;

    .line 681
    .line 682
    check-cast v0, LF0/k;

    .line 683
    .line 684
    iget-object v0, v0, LF0/k;->b:LE0/a;

    .line 685
    .line 686
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 687
    .line 688
    .line 689
    move-result-object v1

    .line 690
    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 691
    .line 692
    .line 693
    move-result-object v1

    .line 694
    const-string v2, " disconnecting because it was signed out."

    .line 695
    .line 696
    invoke-virtual {v1, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 697
    .line 698
    .line 699
    move-result-object v1

    .line 700
    invoke-interface {v0, v1}, LE0/a;->k(Ljava/lang/String;)V

    .line 701
    .line 702
    .line 703
    return-void

    .line 704
    :pswitch_d
    iget-object v0, p0, LC0/c;->g:Ljava/lang/Object;

    .line 705
    .line 706
    check-cast v0, LF0/k;

    .line 707
    .line 708
    invoke-virtual {v0}, LF0/k;->h()V

    .line 709
    .line 710
    .line 711
    return-void

    .line 712
    :pswitch_e
    new-instance v0, Ljava/io/IOException;

    .line 713
    .line 714
    const-string v1, "TIMEOUT"

    .line 715
    .line 716
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 717
    .line 718
    .line 719
    iget-object v1, p0, LC0/c;->g:Ljava/lang/Object;

    .line 720
    .line 721
    check-cast v1, LW0/i;

    .line 722
    .line 723
    invoke-virtual {v1, v0}, LW0/i;->c(Ljava/lang/Exception;)Z

    .line 724
    .line 725
    .line 726
    move-result v0

    .line 727
    if-eqz v0, :cond_1b

    .line 728
    .line 729
    const-string v0, "Rpc"

    .line 730
    .line 731
    const-string v1, "No response"

    .line 732
    .line 733
    invoke-static {v0, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 734
    .line 735
    .line 736
    :cond_1b
    return-void

    .line 737
    :pswitch_data_0
    .packed-switch 0x0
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
