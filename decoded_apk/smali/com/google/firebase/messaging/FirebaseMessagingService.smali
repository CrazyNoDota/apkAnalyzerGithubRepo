.class public Lcom/google/firebase/messaging/FirebaseMessagingService;
.super LI1/i;
.source "SourceFile"


# static fields
.field public static final l:Ljava/util/ArrayDeque;


# instance fields
.field public k:LC0/a;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ljava/util/ArrayDeque;

    .line 2
    .line 3
    const/16 v1, 0xa

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/util/ArrayDeque;-><init>(I)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lcom/google/firebase/messaging/FirebaseMessagingService;->l:Ljava/util/ArrayDeque;

    .line 9
    .line 10
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LI1/i;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final b(Landroid/content/Intent;)V
    .locals 28

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    const/4 v3, 0x2

    .line 6
    const/4 v4, 0x3

    .line 7
    const/4 v5, 0x1

    .line 8
    const/4 v6, 0x0

    .line 9
    invoke-virtual/range {p1 .. p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v7, "com.google.android.c2dm.intent.RECEIVE"

    .line 14
    .line 15
    invoke-virtual {v7, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v7

    .line 19
    const-string v8, "FirebaseMessaging"

    .line 20
    .line 21
    const-string v9, "com.google.firebase.messaging.RECEIVE_DIRECT_BOOT"

    .line 22
    .line 23
    if-nez v7, :cond_2

    .line 24
    .line 25
    invoke-virtual {v9, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v7

    .line 29
    if-eqz v7, :cond_0

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const-string v3, "com.google.firebase.messaging.NEW_TOKEN"

    .line 33
    .line 34
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-eqz v0, :cond_1

    .line 39
    .line 40
    const-string v0, "token"

    .line 41
    .line 42
    invoke-virtual {v2, v0}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-virtual {v1, v0}, Lcom/google/firebase/messaging/FirebaseMessagingService;->c(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    goto/16 :goto_18

    .line 50
    .line 51
    :cond_1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 52
    .line 53
    const-string v3, "Unknown intent action: "

    .line 54
    .line 55
    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual/range {p1 .. p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    invoke-static {v8, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 70
    .line 71
    .line 72
    goto/16 :goto_18

    .line 73
    .line 74
    :cond_2
    :goto_0
    const-string v7, "google.message_id"

    .line 75
    .line 76
    invoke-virtual {v2, v7}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 81
    .line 82
    .line 83
    move-result v10

    .line 84
    const-string v11, "message_id"

    .line 85
    .line 86
    const-string v12, "google.product_id"

    .line 87
    .line 88
    if-eqz v10, :cond_3

    .line 89
    .line 90
    goto :goto_1

    .line 91
    :cond_3
    sget-object v10, Lcom/google/firebase/messaging/FirebaseMessagingService;->l:Ljava/util/ArrayDeque;

    .line 92
    .line 93
    invoke-virtual {v10, v0}, Ljava/util/ArrayDeque;->contains(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result v14

    .line 97
    if-eqz v14, :cond_4

    .line 98
    .line 99
    invoke-static {v8, v4}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 100
    .line 101
    .line 102
    move-result v3

    .line 103
    if-eqz v3, :cond_27

    .line 104
    .line 105
    new-instance v3, Ljava/lang/StringBuilder;

    .line 106
    .line 107
    const-string v9, "Received duplicate message: "

    .line 108
    .line 109
    invoke-direct {v3, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    invoke-static {v8, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 120
    .line 121
    .line 122
    goto/16 :goto_16

    .line 123
    .line 124
    :cond_4
    invoke-virtual {v10}, Ljava/util/ArrayDeque;->size()I

    .line 125
    .line 126
    .line 127
    move-result v14

    .line 128
    const/16 v15, 0xa

    .line 129
    .line 130
    if-lt v14, v15, :cond_5

    .line 131
    .line 132
    invoke-virtual {v10}, Ljava/util/ArrayDeque;->remove()Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    :cond_5
    invoke-virtual {v10, v0}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    .line 136
    .line 137
    .line 138
    :goto_1
    const-string v0, "message_type"

    .line 139
    .line 140
    invoke-virtual {v2, v0}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    if-nez v0, :cond_6

    .line 145
    .line 146
    const-string v0, "gcm"

    .line 147
    .line 148
    :cond_6
    const/4 v10, -0x1

    .line 149
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 150
    .line 151
    .line 152
    move-result v14

    .line 153
    sparse-switch v14, :sswitch_data_0

    .line 154
    .line 155
    .line 156
    goto :goto_2

    .line 157
    :sswitch_0
    const-string v14, "send_event"

    .line 158
    .line 159
    invoke-virtual {v0, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 160
    .line 161
    .line 162
    move-result v14

    .line 163
    if-nez v14, :cond_7

    .line 164
    .line 165
    goto :goto_2

    .line 166
    :cond_7
    move v10, v4

    .line 167
    goto :goto_2

    .line 168
    :sswitch_1
    const-string v14, "send_error"

    .line 169
    .line 170
    invoke-virtual {v0, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 171
    .line 172
    .line 173
    move-result v14

    .line 174
    if-nez v14, :cond_8

    .line 175
    .line 176
    goto :goto_2

    .line 177
    :cond_8
    move v10, v3

    .line 178
    goto :goto_2

    .line 179
    :sswitch_2
    const-string v14, "gcm"

    .line 180
    .line 181
    invoke-virtual {v0, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 182
    .line 183
    .line 184
    move-result v14

    .line 185
    if-nez v14, :cond_9

    .line 186
    .line 187
    goto :goto_2

    .line 188
    :cond_9
    move v10, v5

    .line 189
    goto :goto_2

    .line 190
    :sswitch_3
    const-string v14, "deleted_messages"

    .line 191
    .line 192
    invoke-virtual {v0, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 193
    .line 194
    .line 195
    move-result v14

    .line 196
    if-nez v14, :cond_a

    .line 197
    .line 198
    goto :goto_2

    .line 199
    :cond_a
    move v10, v6

    .line 200
    :goto_2
    packed-switch v10, :pswitch_data_0

    .line 201
    .line 202
    .line 203
    const-string v3, "Received message with unknown type: "

    .line 204
    .line 205
    invoke-virtual {v3, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object v0

    .line 209
    invoke-static {v8, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 210
    .line 211
    .line 212
    goto/16 :goto_16

    .line 213
    .line 214
    :pswitch_0
    invoke-virtual {v2, v7}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    goto/16 :goto_16

    .line 218
    .line 219
    :pswitch_1
    invoke-virtual {v2, v7}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    move-result-object v0

    .line 223
    if-nez v0, :cond_b

    .line 224
    .line 225
    invoke-virtual {v2, v11}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    :cond_b
    new-instance v0, LC0/o;

    .line 229
    .line 230
    const-string v3, "error"

    .line 231
    .line 232
    invoke-virtual {v2, v3}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 233
    .line 234
    .line 235
    move-result-object v3

    .line 236
    invoke-direct {v0, v3}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 237
    .line 238
    .line 239
    if-nez v3, :cond_c

    .line 240
    .line 241
    goto/16 :goto_16

    .line 242
    .line 243
    :cond_c
    sget-object v0, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 244
    .line 245
    invoke-virtual {v3, v0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    move-result-object v0

    .line 249
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 250
    .line 251
    .line 252
    goto/16 :goto_16

    .line 253
    .line 254
    :pswitch_2
    invoke-static/range {p1 .. p1}, LM0/a;->F(Landroid/content/Intent;)Z

    .line 255
    .line 256
    .line 257
    move-result v0

    .line 258
    if-eqz v0, :cond_d

    .line 259
    .line 260
    const-string v0, "_nr"

    .line 261
    .line 262
    invoke-virtual/range {p1 .. p1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 263
    .line 264
    .line 265
    move-result-object v10

    .line 266
    invoke-static {v0, v10}, LM0/a;->w(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 267
    .line 268
    .line 269
    :cond_d
    invoke-virtual/range {p1 .. p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 270
    .line 271
    .line 272
    move-result-object v0

    .line 273
    invoke-virtual {v9, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 274
    .line 275
    .line 276
    move-result v0

    .line 277
    if-eqz v0, :cond_f

    .line 278
    .line 279
    :catch_0
    :cond_e
    :goto_3
    move v0, v6

    .line 280
    goto :goto_4

    .line 281
    :cond_f
    const-string v0, "delivery_metrics_exported_to_big_query_enabled"

    .line 282
    .line 283
    :try_start_0
    invoke-static {}, Lm1/g;->d()Lm1/g;
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_1

    .line 284
    .line 285
    .line 286
    invoke-static {}, Lm1/g;->d()Lm1/g;

    .line 287
    .line 288
    .line 289
    move-result-object v9

    .line 290
    invoke-virtual {v9}, Lm1/g;->a()V

    .line 291
    .line 292
    .line 293
    iget-object v9, v9, Lm1/g;->a:Landroid/content/Context;

    .line 294
    .line 295
    const-string v10, "com.google.firebase.messaging"

    .line 296
    .line 297
    invoke-virtual {v9, v10, v6}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 298
    .line 299
    .line 300
    move-result-object v10

    .line 301
    const-string v14, "export_to_big_query"

    .line 302
    .line 303
    invoke-interface {v10, v14}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    .line 304
    .line 305
    .line 306
    move-result v15

    .line 307
    if-eqz v15, :cond_10

    .line 308
    .line 309
    invoke-interface {v10, v14, v6}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 310
    .line 311
    .line 312
    move-result v0

    .line 313
    goto :goto_4

    .line 314
    :cond_10
    :try_start_1
    invoke-virtual {v9}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 315
    .line 316
    .line 317
    move-result-object v10

    .line 318
    if-eqz v10, :cond_e

    .line 319
    .line 320
    invoke-virtual {v9}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 321
    .line 322
    .line 323
    move-result-object v9

    .line 324
    const/16 v14, 0x80

    .line 325
    .line 326
    invoke-virtual {v10, v9, v14}, Landroid/content/pm/PackageManager;->getApplicationInfo(Ljava/lang/String;I)Landroid/content/pm/ApplicationInfo;

    .line 327
    .line 328
    .line 329
    move-result-object v9

    .line 330
    if-eqz v9, :cond_e

    .line 331
    .line 332
    iget-object v10, v9, Landroid/content/pm/ApplicationInfo;->metaData:Landroid/os/Bundle;

    .line 333
    .line 334
    if-eqz v10, :cond_e

    .line 335
    .line 336
    invoke-virtual {v10, v0}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 337
    .line 338
    .line 339
    move-result v10

    .line 340
    if-eqz v10, :cond_e

    .line 341
    .line 342
    iget-object v9, v9, Landroid/content/pm/ApplicationInfo;->metaData:Landroid/os/Bundle;

    .line 343
    .line 344
    invoke-virtual {v9, v0, v6}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 345
    .line 346
    .line 347
    move-result v0
    :try_end_1
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_1 .. :try_end_1} :catch_0

    .line 348
    goto :goto_4

    .line 349
    :catch_1
    const-string v0, "FirebaseApp has not being initialized. Device might be in direct boot mode. Skip exporting delivery metrics to Big Query"

    .line 350
    .line 351
    invoke-static {v8, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 352
    .line 353
    .line 354
    goto :goto_3

    .line 355
    :goto_4
    if-eqz v0, :cond_24

    .line 356
    .line 357
    sget-object v9, Lcom/google/firebase/messaging/FirebaseMessaging;->n:Lo0/f;

    .line 358
    .line 359
    if-nez v9, :cond_11

    .line 360
    .line 361
    const-string v0, "TransportFactory is null. Skip exporting message delivery metrics to Big Query"

    .line 362
    .line 363
    invoke-static {v8, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 364
    .line 365
    .line 366
    goto/16 :goto_15

    .line 367
    .line 368
    :cond_11
    invoke-virtual/range {p1 .. p1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 369
    .line 370
    .line 371
    move-result-object v0

    .line 372
    if-nez v0, :cond_12

    .line 373
    .line 374
    sget-object v0, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 375
    .line 376
    :cond_12
    const-string v10, "google.ttl"

    .line 377
    .line 378
    invoke-virtual {v0, v10}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 379
    .line 380
    .line 381
    move-result-object v10

    .line 382
    instance-of v14, v10, Ljava/lang/Integer;

    .line 383
    .line 384
    if-eqz v14, :cond_13

    .line 385
    .line 386
    check-cast v10, Ljava/lang/Integer;

    .line 387
    .line 388
    invoke-virtual {v10}, Ljava/lang/Integer;->intValue()I

    .line 389
    .line 390
    .line 391
    move-result v10

    .line 392
    :goto_5
    move/from16 v22, v10

    .line 393
    .line 394
    goto :goto_6

    .line 395
    :cond_13
    instance-of v14, v10, Ljava/lang/String;

    .line 396
    .line 397
    if-eqz v14, :cond_14

    .line 398
    .line 399
    :try_start_2
    move-object v14, v10

    .line 400
    check-cast v14, Ljava/lang/String;

    .line 401
    .line 402
    invoke-static {v14}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 403
    .line 404
    .line 405
    move-result v10
    :try_end_2
    .catch Ljava/lang/NumberFormatException; {:try_start_2 .. :try_end_2} :catch_2

    .line 406
    goto :goto_5

    .line 407
    :catch_2
    new-instance v14, Ljava/lang/StringBuilder;

    .line 408
    .line 409
    const-string v15, "Invalid TTL: "

    .line 410
    .line 411
    invoke-direct {v14, v15}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 412
    .line 413
    .line 414
    invoke-virtual {v14, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 415
    .line 416
    .line 417
    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 418
    .line 419
    .line 420
    move-result-object v10

    .line 421
    invoke-static {v8, v10}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 422
    .line 423
    .line 424
    :cond_14
    move/from16 v22, v6

    .line 425
    .line 426
    :goto_6
    const-string v10, "google.to"

    .line 427
    .line 428
    invoke-virtual {v0, v10}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 429
    .line 430
    .line 431
    move-result-object v10

    .line 432
    invoke-static {v10}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 433
    .line 434
    .line 435
    move-result v14

    .line 436
    if-nez v14, :cond_15

    .line 437
    .line 438
    :goto_7
    move-object/from16 v18, v10

    .line 439
    .line 440
    goto :goto_8

    .line 441
    :cond_15
    :try_start_3
    invoke-static {}, Lm1/g;->d()Lm1/g;

    .line 442
    .line 443
    .line 444
    move-result-object v10

    .line 445
    sget-object v14, LC1/d;->m:Ljava/lang/Object;

    .line 446
    .line 447
    const-class v14, LC1/e;

    .line 448
    .line 449
    invoke-virtual {v10}, Lm1/g;->a()V

    .line 450
    .line 451
    .line 452
    iget-object v10, v10, Lm1/g;->d:Lp1/e;

    .line 453
    .line 454
    invoke-interface {v10, v14}, Lp1/b;->a(Ljava/lang/Class;)Ljava/lang/Object;

    .line 455
    .line 456
    .line 457
    move-result-object v10

    .line 458
    check-cast v10, LC1/d;

    .line 459
    .line 460
    invoke-virtual {v10}, LC1/d;->c()LW0/q;

    .line 461
    .line 462
    .line 463
    move-result-object v10

    .line 464
    invoke-static {v10}, LM0/a;->b(LW0/h;)Ljava/lang/Object;

    .line 465
    .line 466
    .line 467
    move-result-object v10

    .line 468
    check-cast v10, Ljava/lang/String;
    :try_end_3
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_3 .. :try_end_3} :catch_9
    .catch Ljava/lang/InterruptedException; {:try_start_3 .. :try_end_3} :catch_8

    .line 469
    .line 470
    goto :goto_7

    .line 471
    :goto_8
    invoke-static {}, Lm1/g;->d()Lm1/g;

    .line 472
    .line 473
    .line 474
    move-result-object v10

    .line 475
    invoke-virtual {v10}, Lm1/g;->a()V

    .line 476
    .line 477
    .line 478
    iget-object v10, v10, Lm1/g;->a:Landroid/content/Context;

    .line 479
    .line 480
    invoke-virtual {v10}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 481
    .line 482
    .line 483
    move-result-object v20

    .line 484
    invoke-static {v0}, LC/k;->z(Landroid/os/Bundle;)Z

    .line 485
    .line 486
    .line 487
    move-result v10

    .line 488
    if-eqz v10, :cond_16

    .line 489
    .line 490
    sget-object v10, LJ1/b;->h:LJ1/b;

    .line 491
    .line 492
    :goto_9
    move-object/from16 v19, v10

    .line 493
    .line 494
    goto :goto_a

    .line 495
    :cond_16
    sget-object v10, LJ1/b;->g:LJ1/b;

    .line 496
    .line 497
    goto :goto_9

    .line 498
    :goto_a
    invoke-virtual {v0, v7}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 499
    .line 500
    .line 501
    move-result-object v10

    .line 502
    if-nez v10, :cond_17

    .line 503
    .line 504
    invoke-virtual {v0, v11}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 505
    .line 506
    .line 507
    move-result-object v10

    .line 508
    :cond_17
    const-string v14, ""

    .line 509
    .line 510
    if-eqz v10, :cond_18

    .line 511
    .line 512
    move-object/from16 v17, v10

    .line 513
    .line 514
    goto :goto_b

    .line 515
    :cond_18
    move-object/from16 v17, v14

    .line 516
    .line 517
    :goto_b
    const-string v10, "from"

    .line 518
    .line 519
    invoke-virtual {v0, v10}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 520
    .line 521
    .line 522
    move-result-object v10

    .line 523
    if-eqz v10, :cond_19

    .line 524
    .line 525
    const-string v15, "/topics/"

    .line 526
    .line 527
    invoke-virtual {v10, v15}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 528
    .line 529
    .line 530
    move-result v15

    .line 531
    if-eqz v15, :cond_19

    .line 532
    .line 533
    goto :goto_c

    .line 534
    :cond_19
    const/4 v10, 0x0

    .line 535
    :goto_c
    if-eqz v10, :cond_1a

    .line 536
    .line 537
    move-object/from16 v23, v10

    .line 538
    .line 539
    goto :goto_d

    .line 540
    :cond_1a
    move-object/from16 v23, v14

    .line 541
    .line 542
    :goto_d
    const-string v10, "collapse_key"

    .line 543
    .line 544
    invoke-virtual {v0, v10}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 545
    .line 546
    .line 547
    move-result-object v10

    .line 548
    if-eqz v10, :cond_1b

    .line 549
    .line 550
    move-object/from16 v21, v10

    .line 551
    .line 552
    goto :goto_e

    .line 553
    :cond_1b
    move-object/from16 v21, v14

    .line 554
    .line 555
    :goto_e
    const-string v10, "google.c.a.m_l"

    .line 556
    .line 557
    invoke-virtual {v0, v10}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 558
    .line 559
    .line 560
    move-result-object v10

    .line 561
    if-eqz v10, :cond_1c

    .line 562
    .line 563
    move-object/from16 v24, v10

    .line 564
    .line 565
    goto :goto_f

    .line 566
    :cond_1c
    move-object/from16 v24, v14

    .line 567
    .line 568
    :goto_f
    const-string v10, "google.c.a.c_l"

    .line 569
    .line 570
    invoke-virtual {v0, v10}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 571
    .line 572
    .line 573
    move-result-object v10

    .line 574
    if-eqz v10, :cond_1d

    .line 575
    .line 576
    move-object/from16 v25, v10

    .line 577
    .line 578
    goto :goto_10

    .line 579
    :cond_1d
    move-object/from16 v25, v14

    .line 580
    .line 581
    :goto_10
    const-string v10, "google.c.sender.id"

    .line 582
    .line 583
    invoke-virtual {v0, v10}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 584
    .line 585
    .line 586
    move-result v14

    .line 587
    const-wide/16 v15, 0x0

    .line 588
    .line 589
    if-eqz v14, :cond_1e

    .line 590
    .line 591
    :try_start_4
    invoke-virtual {v0, v10}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 592
    .line 593
    .line 594
    move-result-object v0

    .line 595
    invoke-static {v0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 596
    .line 597
    .line 598
    move-result-wide v26
    :try_end_4
    .catch Ljava/lang/NumberFormatException; {:try_start_4 .. :try_end_4} :catch_3

    .line 599
    :goto_11
    move-wide/from16 v13, v26

    .line 600
    .line 601
    goto :goto_13

    .line 602
    :catch_3
    move-exception v0

    .line 603
    const-string v10, "error parsing project number"

    .line 604
    .line 605
    invoke-static {v8, v10, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 606
    .line 607
    .line 608
    :cond_1e
    invoke-static {}, Lm1/g;->d()Lm1/g;

    .line 609
    .line 610
    .line 611
    move-result-object v10

    .line 612
    invoke-virtual {v10}, Lm1/g;->a()V

    .line 613
    .line 614
    .line 615
    iget-object v14, v10, Lm1/g;->c:Lm1/h;

    .line 616
    .line 617
    iget-object v0, v14, Lm1/h;->e:Ljava/lang/String;

    .line 618
    .line 619
    if-eqz v0, :cond_1f

    .line 620
    .line 621
    :try_start_5
    invoke-static {v0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 622
    .line 623
    .line 624
    move-result-wide v26
    :try_end_5
    .catch Ljava/lang/NumberFormatException; {:try_start_5 .. :try_end_5} :catch_4

    .line 625
    goto :goto_11

    .line 626
    :catch_4
    move-exception v0

    .line 627
    move-object v13, v0

    .line 628
    const-string v0, "error parsing sender ID"

    .line 629
    .line 630
    invoke-static {v8, v0, v13}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 631
    .line 632
    .line 633
    :cond_1f
    invoke-virtual {v10}, Lm1/g;->a()V

    .line 634
    .line 635
    .line 636
    iget-object v0, v14, Lm1/h;->b:Ljava/lang/String;

    .line 637
    .line 638
    const-string v10, "1:"

    .line 639
    .line 640
    invoke-virtual {v0, v10}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 641
    .line 642
    .line 643
    move-result v10

    .line 644
    const-string v13, "error parsing app ID"

    .line 645
    .line 646
    if-nez v10, :cond_20

    .line 647
    .line 648
    :try_start_6
    invoke-static {v0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 649
    .line 650
    .line 651
    move-result-wide v13
    :try_end_6
    .catch Ljava/lang/NumberFormatException; {:try_start_6 .. :try_end_6} :catch_5

    .line 652
    goto :goto_13

    .line 653
    :catch_5
    move-exception v0

    .line 654
    move-object v3, v0

    .line 655
    invoke-static {v8, v13, v3}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 656
    .line 657
    .line 658
    goto :goto_12

    .line 659
    :cond_20
    const-string v10, ":"

    .line 660
    .line 661
    invoke-virtual {v0, v10}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 662
    .line 663
    .line 664
    move-result-object v0

    .line 665
    array-length v10, v0

    .line 666
    if-ge v10, v3, :cond_21

    .line 667
    .line 668
    :goto_12
    move-wide v13, v15

    .line 669
    goto :goto_13

    .line 670
    :cond_21
    aget-object v0, v0, v5

    .line 671
    .line 672
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 673
    .line 674
    .line 675
    move-result v3

    .line 676
    if-eqz v3, :cond_22

    .line 677
    .line 678
    goto :goto_12

    .line 679
    :cond_22
    :try_start_7
    invoke-static {v0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 680
    .line 681
    .line 682
    move-result-wide v13
    :try_end_7
    .catch Ljava/lang/NumberFormatException; {:try_start_7 .. :try_end_7} :catch_6

    .line 683
    goto :goto_13

    .line 684
    :catch_6
    move-exception v0

    .line 685
    move-object v3, v0

    .line 686
    invoke-static {v8, v13, v3}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 687
    .line 688
    .line 689
    goto :goto_12

    .line 690
    :goto_13
    cmp-long v0, v13, v15

    .line 691
    .line 692
    if-lez v0, :cond_23

    .line 693
    .line 694
    move-wide v15, v13

    .line 695
    :cond_23
    new-instance v0, LJ1/d;

    .line 696
    .line 697
    move-object v14, v0

    .line 698
    invoke-direct/range {v14 .. v25}, LJ1/d;-><init>(JLjava/lang/String;Ljava/lang/String;LJ1/b;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 699
    .line 700
    .line 701
    const v3, 0x6ab2d1f

    .line 702
    .line 703
    .line 704
    :try_start_8
    invoke-virtual {v2, v12, v3}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 705
    .line 706
    .line 707
    move-result v3

    .line 708
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 709
    .line 710
    .line 711
    move-result-object v3

    .line 712
    new-instance v10, Lo0/b;

    .line 713
    .line 714
    invoke-direct {v10, v3}, Lo0/b;-><init>(Ljava/lang/Integer;)V

    .line 715
    .line 716
    .line 717
    const-string v3, "FCM_CLIENT_EVENT_LOGGING"

    .line 718
    .line 719
    const-string v13, "proto"

    .line 720
    .line 721
    new-instance v14, Lo0/c;

    .line 722
    .line 723
    invoke-direct {v14, v13}, Lo0/c;-><init>(Ljava/lang/String;)V

    .line 724
    .line 725
    .line 726
    new-instance v13, LB/c;

    .line 727
    .line 728
    const/4 v15, 0x6

    .line 729
    invoke-direct {v13, v15}, LB/c;-><init>(I)V

    .line 730
    .line 731
    .line 732
    check-cast v9, Lr0/n;

    .line 733
    .line 734
    invoke-virtual {v9, v3, v14, v13}, Lr0/n;->a(Ljava/lang/String;Lo0/c;Lo0/e;)LI1/E;

    .line 735
    .line 736
    .line 737
    move-result-object v3

    .line 738
    new-instance v9, LJ1/e;

    .line 739
    .line 740
    invoke-direct {v9, v0}, LJ1/e;-><init>(LJ1/d;)V

    .line 741
    .line 742
    .line 743
    new-instance v0, Lo0/a;

    .line 744
    .line 745
    invoke-direct {v0, v9, v10}, Lo0/a;-><init>(Ljava/lang/Object;Lo0/b;)V

    .line 746
    .line 747
    .line 748
    invoke-virtual {v3, v0}, LI1/E;->g(Lo0/a;)V
    :try_end_8
    .catch Ljava/lang/RuntimeException; {:try_start_8 .. :try_end_8} :catch_7

    .line 749
    .line 750
    .line 751
    goto :goto_15

    .line 752
    :catch_7
    move-exception v0

    .line 753
    const-string v3, "Failed to send big query analytics payload."

    .line 754
    .line 755
    invoke-static {v8, v3, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 756
    .line 757
    .line 758
    goto :goto_15

    .line 759
    :catch_8
    move-exception v0

    .line 760
    goto :goto_14

    .line 761
    :catch_9
    move-exception v0

    .line 762
    :goto_14
    new-instance v2, Ljava/lang/RuntimeException;

    .line 763
    .line 764
    invoke-direct {v2, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 765
    .line 766
    .line 767
    throw v2

    .line 768
    :cond_24
    :goto_15
    invoke-virtual/range {p1 .. p1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 769
    .line 770
    .line 771
    move-result-object v0

    .line 772
    if-nez v0, :cond_25

    .line 773
    .line 774
    new-instance v0, Landroid/os/Bundle;

    .line 775
    .line 776
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 777
    .line 778
    .line 779
    :cond_25
    const-string v3, "androidx.content.wakelockid"

    .line 780
    .line 781
    invoke-virtual {v0, v3}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 782
    .line 783
    .line 784
    invoke-static {v0}, LC/k;->z(Landroid/os/Bundle;)Z

    .line 785
    .line 786
    .line 787
    move-result v3

    .line 788
    if-eqz v3, :cond_27

    .line 789
    .line 790
    new-instance v3, LC/k;

    .line 791
    .line 792
    invoke-direct {v3, v0}, LC/k;-><init>(Landroid/os/Bundle;)V

    .line 793
    .line 794
    .line 795
    new-instance v0, LL0/a;

    .line 796
    .line 797
    const-string v8, "Firebase-Messaging-Network-Io"

    .line 798
    .line 799
    invoke-direct {v0, v8}, LL0/a;-><init>(Ljava/lang/String;)V

    .line 800
    .line 801
    .line 802
    invoke-static {v0}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor(Ljava/util/concurrent/ThreadFactory;)Ljava/util/concurrent/ExecutorService;

    .line 803
    .line 804
    .line 805
    move-result-object v8

    .line 806
    new-instance v0, LC0/d;

    .line 807
    .line 808
    invoke-direct {v0, v1, v3, v8}, LC0/d;-><init>(Lcom/google/firebase/messaging/FirebaseMessagingService;LC/k;Ljava/util/concurrent/ExecutorService;)V

    .line 809
    .line 810
    .line 811
    :try_start_9
    invoke-virtual {v0}, LC0/d;->E()Z

    .line 812
    .line 813
    .line 814
    move-result v0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    .line 815
    if-eqz v0, :cond_26

    .line 816
    .line 817
    invoke-interface {v8}, Ljava/util/concurrent/ExecutorService;->shutdown()V

    .line 818
    .line 819
    .line 820
    goto :goto_16

    .line 821
    :cond_26
    invoke-interface {v8}, Ljava/util/concurrent/ExecutorService;->shutdown()V

    .line 822
    .line 823
    .line 824
    invoke-static/range {p1 .. p1}, LM0/a;->F(Landroid/content/Intent;)Z

    .line 825
    .line 826
    .line 827
    move-result v0

    .line 828
    if-eqz v0, :cond_27

    .line 829
    .line 830
    const-string v0, "_nf"

    .line 831
    .line 832
    invoke-virtual/range {p1 .. p1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 833
    .line 834
    .line 835
    move-result-object v3

    .line 836
    invoke-static {v0, v3}, LM0/a;->w(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 837
    .line 838
    .line 839
    goto :goto_16

    .line 840
    :catchall_0
    move-exception v0

    .line 841
    move-object v2, v0

    .line 842
    invoke-interface {v8}, Ljava/util/concurrent/ExecutorService;->shutdown()V

    .line 843
    .line 844
    .line 845
    throw v2

    .line 846
    :cond_27
    :goto_16
    :pswitch_3
    iget-object v0, v1, Lcom/google/firebase/messaging/FirebaseMessagingService;->k:LC0/a;

    .line 847
    .line 848
    if-nez v0, :cond_28

    .line 849
    .line 850
    new-instance v0, LC0/a;

    .line 851
    .line 852
    invoke-virtual/range {p0 .. p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 853
    .line 854
    .line 855
    move-result-object v3

    .line 856
    invoke-direct {v0, v3}, LC0/a;-><init>(Landroid/content/Context;)V

    .line 857
    .line 858
    .line 859
    iput-object v0, v1, Lcom/google/firebase/messaging/FirebaseMessagingService;->k:LC0/a;

    .line 860
    .line 861
    :cond_28
    iget-object v0, v1, Lcom/google/firebase/messaging/FirebaseMessagingService;->k:LC0/a;

    .line 862
    .line 863
    iget-object v3, v0, LC0/a;->c:LC0/q;

    .line 864
    .line 865
    invoke-virtual {v3}, LC0/q;->c()I

    .line 866
    .line 867
    .line 868
    move-result v3

    .line 869
    const v8, 0xdedfaa0

    .line 870
    .line 871
    .line 872
    if-lt v3, v8, :cond_2c

    .line 873
    .line 874
    new-instance v3, Landroid/os/Bundle;

    .line 875
    .line 876
    invoke-direct {v3}, Landroid/os/Bundle;-><init>()V

    .line 877
    .line 878
    .line 879
    invoke-virtual {v2, v7}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 880
    .line 881
    .line 882
    move-result-object v8

    .line 883
    if-nez v8, :cond_29

    .line 884
    .line 885
    invoke-virtual {v2, v11}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 886
    .line 887
    .line 888
    move-result-object v8

    .line 889
    :cond_29
    invoke-virtual {v3, v7, v8}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 890
    .line 891
    .line 892
    invoke-virtual {v2, v12}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 893
    .line 894
    .line 895
    move-result v7

    .line 896
    if-eqz v7, :cond_2a

    .line 897
    .line 898
    invoke-virtual {v2, v12, v6}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 899
    .line 900
    .line 901
    move-result v2

    .line 902
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 903
    .line 904
    .line 905
    move-result-object v13

    .line 906
    goto :goto_17

    .line 907
    :cond_2a
    const/4 v13, 0x0

    .line 908
    :goto_17
    if-eqz v13, :cond_2b

    .line 909
    .line 910
    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    .line 911
    .line 912
    .line 913
    move-result v2

    .line 914
    invoke-virtual {v3, v12, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 915
    .line 916
    .line 917
    :cond_2b
    iget-object v0, v0, LC0/a;->b:Landroid/content/Context;

    .line 918
    .line 919
    invoke-static {v0}, LC0/p;->c(Landroid/content/Context;)LC0/p;

    .line 920
    .line 921
    .line 922
    move-result-object v2

    .line 923
    new-instance v0, LC0/n;

    .line 924
    .line 925
    monitor-enter v2

    .line 926
    :try_start_a
    iget v7, v2, LC0/p;->f:I

    .line 927
    .line 928
    add-int/2addr v5, v7

    .line 929
    iput v5, v2, LC0/p;->f:I
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_1

    .line 930
    .line 931
    monitor-exit v2

    .line 932
    invoke-direct {v0, v7, v4, v3, v6}, LC0/n;-><init>(IILandroid/os/Bundle;I)V

    .line 933
    .line 934
    .line 935
    invoke-virtual {v2, v0}, LC0/p;->d(LC0/n;)LW0/q;

    .line 936
    .line 937
    .line 938
    goto :goto_18

    .line 939
    :catchall_1
    move-exception v0

    .line 940
    :try_start_b
    monitor-exit v2
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_1

    .line 941
    throw v0

    .line 942
    :cond_2c
    new-instance v0, Ljava/io/IOException;

    .line 943
    .line 944
    const-string v2, "SERVICE_NOT_AVAILABLE"

    .line 945
    .line 946
    invoke-direct {v0, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 947
    .line 948
    .line 949
    new-instance v2, LW0/q;

    .line 950
    .line 951
    invoke-direct {v2}, LW0/q;-><init>()V

    .line 952
    .line 953
    .line 954
    invoke-virtual {v2, v0}, LW0/q;->l(Ljava/lang/Exception;)V

    .line 955
    .line 956
    .line 957
    :goto_18
    return-void

    .line 958
    nop

    .line 959
    :sswitch_data_0
    .sparse-switch
        -0x7aedf14e -> :sswitch_3
        0x18f11 -> :sswitch_2
        0x308f3e91 -> :sswitch_1
        0x3090df23 -> :sswitch_0
    .end sparse-switch

    .line 960
    .line 961
    .line 962
    .line 963
    .line 964
    .line 965
    .line 966
    .line 967
    .line 968
    .line 969
    .line 970
    .line 971
    .line 972
    .line 973
    .line 974
    .line 975
    .line 976
    .line 977
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public c(Ljava/lang/String;)V
    .locals 0

    .line 1
    return-void
.end method
