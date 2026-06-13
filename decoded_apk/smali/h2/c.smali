.class public final synthetic Lh2/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic f:I

.field public final synthetic g:Lh2/f;

.field public final synthetic h:LW0/i;


# direct methods
.method public synthetic constructor <init>(Lh2/f;LW0/i;I)V
    .locals 0

    .line 1
    iput p3, p0, Lh2/c;->f:I

    iput-object p1, p0, Lh2/c;->g:Lh2/f;

    iput-object p2, p0, Lh2/c;->h:LW0/i;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 9

    .line 1
    iget v0, p0, Lh2/c;->f:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lh2/c;->h:LW0/i;

    .line 7
    .line 8
    iget-object v1, p0, Lh2/c;->g:Lh2/f;

    .line 9
    .line 10
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    :try_start_0
    new-instance v2, Ljava/util/HashMap;

    .line 14
    .line 15
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 16
    .line 17
    .line 18
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 19
    .line 20
    const/16 v4, 0x21

    .line 21
    .line 22
    if-lt v3, v4, :cond_1

    .line 23
    .line 24
    sget-object v1, LM0/a;->e:Landroid/content/Context;

    .line 25
    .line 26
    const-string v3, "android.permission.POST_NOTIFICATIONS"

    .line 27
    .line 28
    invoke-virtual {v1, v3}, Landroid/content/Context;->checkSelfPermission(Ljava/lang/String;)I

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-nez v1, :cond_0

    .line 33
    .line 34
    const/4 v1, 0x1

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/4 v1, 0x0

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    iget-object v1, v1, Lh2/f;->h:LR1/d;

    .line 39
    .line 40
    new-instance v3, Lr/w;

    .line 41
    .line 42
    invoke-direct {v3, v1}, Lr/w;-><init>(Landroid/content/Context;)V

    .line 43
    .line 44
    .line 45
    iget-object v1, v3, Lr/w;->a:Landroid/app/NotificationManager;

    .line 46
    .line 47
    invoke-static {v1}, Lr/v;->a(Landroid/app/NotificationManager;)Z

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    :goto_0
    const-string v3, "authorizationStatus"

    .line 52
    .line 53
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-virtual {v2, v3, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0, v2}, LW0/i;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 61
    .line 62
    .line 63
    goto :goto_1

    .line 64
    :catch_0
    move-exception v1

    .line 65
    invoke-virtual {v0, v1}, LW0/i;->a(Ljava/lang/Exception;)V

    .line 66
    .line 67
    .line 68
    :goto_1
    return-void

    .line 69
    :pswitch_0
    iget-object v0, p0, Lh2/c;->h:LW0/i;

    .line 70
    .line 71
    iget-object v1, p0, Lh2/c;->g:Lh2/f;

    .line 72
    .line 73
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 74
    .line 75
    .line 76
    :try_start_1
    invoke-static {}, Lcom/google/firebase/messaging/FirebaseMessaging;->d()Lcom/google/firebase/messaging/FirebaseMessaging;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    iget-object v2, v1, Lcom/google/firebase/messaging/FirebaseMessaging;->b:LA1/a;

    .line 81
    .line 82
    if-eqz v2, :cond_2

    .line 83
    .line 84
    check-cast v2, Lz1/f;

    .line 85
    .line 86
    invoke-virtual {v2}, Lz1/f;->b()LW0/q;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    goto :goto_2

    .line 91
    :cond_2
    new-instance v2, LW0/i;

    .line 92
    .line 93
    invoke-direct {v2}, LW0/i;-><init>()V

    .line 94
    .line 95
    .line 96
    new-instance v3, LI1/t;

    .line 97
    .line 98
    const/4 v4, 0x0

    .line 99
    invoke-direct {v3, v1, v2, v4}, LI1/t;-><init>(Lcom/google/firebase/messaging/FirebaseMessaging;LW0/i;I)V

    .line 100
    .line 101
    .line 102
    iget-object v1, v1, Lcom/google/firebase/messaging/FirebaseMessaging;->g:Ljava/util/concurrent/ScheduledThreadPoolExecutor;

    .line 103
    .line 104
    invoke-virtual {v1, v3}, Ljava/util/concurrent/ScheduledThreadPoolExecutor;->execute(Ljava/lang/Runnable;)V

    .line 105
    .line 106
    .line 107
    iget-object v1, v2, LW0/i;->a:LW0/q;

    .line 108
    .line 109
    :goto_2
    invoke-static {v1}, LM0/a;->b(LW0/h;)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    check-cast v1, Ljava/lang/String;

    .line 114
    .line 115
    new-instance v2, LR1/y;

    .line 116
    .line 117
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 118
    .line 119
    .line 120
    const-string v3, "token"

    .line 121
    .line 122
    invoke-virtual {v2, v3, v1}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    invoke-virtual {v0, v2}, LW0/i;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 126
    .line 127
    .line 128
    goto :goto_3

    .line 129
    :catch_1
    move-exception v1

    .line 130
    invoke-virtual {v0, v1}, LW0/i;->a(Ljava/lang/Exception;)V

    .line 131
    .line 132
    .line 133
    :goto_3
    return-void

    .line 134
    :pswitch_1
    const-string v0, "android.permission.POST_NOTIFICATIONS"

    .line 135
    .line 136
    iget-object v1, p0, Lh2/c;->h:LW0/i;

    .line 137
    .line 138
    iget-object v2, p0, Lh2/c;->g:Lh2/f;

    .line 139
    .line 140
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 141
    .line 142
    .line 143
    new-instance v3, Ljava/util/HashMap;

    .line 144
    .line 145
    invoke-direct {v3}, Ljava/util/HashMap;-><init>()V

    .line 146
    .line 147
    .line 148
    :try_start_2
    sget-object v4, LM0/a;->e:Landroid/content/Context;

    .line 149
    .line 150
    invoke-virtual {v4, v0}, Landroid/content/Context;->checkSelfPermission(Ljava/lang/String;)I

    .line 151
    .line 152
    .line 153
    move-result v4

    .line 154
    const/4 v5, 0x0

    .line 155
    const/4 v6, 0x1

    .line 156
    if-nez v4, :cond_3

    .line 157
    .line 158
    move v4, v6

    .line 159
    goto :goto_4

    .line 160
    :cond_3
    move v4, v5

    .line 161
    :goto_4
    if-nez v4, :cond_6

    .line 162
    .line 163
    iget-object v4, v2, Lh2/f;->o:Lh2/g;

    .line 164
    .line 165
    iget-object v2, v2, Lh2/f;->h:LR1/d;

    .line 166
    .line 167
    new-instance v7, LI1/g;

    .line 168
    .line 169
    const/4 v8, 0x4

    .line 170
    invoke-direct {v7, v3, v8, v1}, LI1/g;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 171
    .line 172
    .line 173
    iget-boolean v3, v4, Lh2/g;->b:Z

    .line 174
    .line 175
    if-eqz v3, :cond_4

    .line 176
    .line 177
    new-instance v0, Ljava/lang/Exception;

    .line 178
    .line 179
    const-string v2, "A request for permissions is already running, please wait for it to finish before doing another request."

    .line 180
    .line 181
    invoke-direct {v0, v2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 182
    .line 183
    .line 184
    invoke-virtual {v1, v0}, LW0/i;->a(Ljava/lang/Exception;)V

    .line 185
    .line 186
    .line 187
    goto :goto_6

    .line 188
    :cond_4
    if-nez v2, :cond_5

    .line 189
    .line 190
    new-instance v0, Ljava/lang/Exception;

    .line 191
    .line 192
    const-string v2, "Unable to detect current Android Activity."

    .line 193
    .line 194
    invoke-direct {v0, v2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 195
    .line 196
    .line 197
    invoke-virtual {v1, v0}, LW0/i;->a(Ljava/lang/Exception;)V

    .line 198
    .line 199
    .line 200
    goto :goto_6

    .line 201
    :cond_5
    iput-object v7, v4, Lh2/g;->a:LI1/g;

    .line 202
    .line 203
    new-instance v3, Ljava/util/ArrayList;

    .line 204
    .line 205
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 206
    .line 207
    .line 208
    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 209
    .line 210
    .line 211
    new-array v0, v5, [Ljava/lang/String;

    .line 212
    .line 213
    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 214
    .line 215
    .line 216
    move-result-object v0

    .line 217
    check-cast v0, [Ljava/lang/String;

    .line 218
    .line 219
    iget-boolean v3, v4, Lh2/g;->b:Z

    .line 220
    .line 221
    if-nez v3, :cond_7

    .line 222
    .line 223
    const/16 v3, 0xf0

    .line 224
    .line 225
    invoke-static {v2, v0, v3}, Lr/b;->a(Landroid/app/Activity;[Ljava/lang/String;I)V

    .line 226
    .line 227
    .line 228
    iput-boolean v6, v4, Lh2/g;->b:Z

    .line 229
    .line 230
    goto :goto_6

    .line 231
    :catch_2
    move-exception v0

    .line 232
    goto :goto_5

    .line 233
    :cond_6
    const-string v0, "authorizationStatus"

    .line 234
    .line 235
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 236
    .line 237
    .line 238
    move-result-object v2

    .line 239
    invoke-virtual {v3, v0, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 240
    .line 241
    .line 242
    invoke-virtual {v1, v3}, LW0/i;->b(Ljava/lang/Object;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    .line 243
    .line 244
    .line 245
    goto :goto_6

    .line 246
    :goto_5
    invoke-virtual {v1, v0}, LW0/i;->a(Ljava/lang/Exception;)V

    .line 247
    .line 248
    .line 249
    :cond_7
    :goto_6
    return-void

    .line 250
    :pswitch_2
    iget-object v0, p0, Lh2/c;->h:LW0/i;

    .line 251
    .line 252
    iget-object v1, p0, Lh2/c;->g:Lh2/f;

    .line 253
    .line 254
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 255
    .line 256
    .line 257
    :try_start_3
    iget-object v2, v1, Lh2/f;->m:LI1/B;
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_3

    .line 258
    .line 259
    const-string v3, "notification"

    .line 260
    .line 261
    const/4 v4, 0x0

    .line 262
    if-eqz v2, :cond_9

    .line 263
    .line 264
    :try_start_4
    invoke-static {v2}, LT2/a;->I(LI1/B;)Ljava/util/HashMap;

    .line 265
    .line 266
    .line 267
    move-result-object v2

    .line 268
    iget-object v5, v1, Lh2/f;->n:Ljava/util/Map;

    .line 269
    .line 270
    if-eqz v5, :cond_8

    .line 271
    .line 272
    invoke-virtual {v2, v3, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 273
    .line 274
    .line 275
    :cond_8
    invoke-virtual {v0, v2}, LW0/i;->b(Ljava/lang/Object;)V

    .line 276
    .line 277
    .line 278
    iput-object v4, v1, Lh2/f;->m:LI1/B;

    .line 279
    .line 280
    iput-object v4, v1, Lh2/f;->n:Ljava/util/Map;

    .line 281
    .line 282
    goto/16 :goto_c

    .line 283
    .line 284
    :catch_3
    move-exception v1

    .line 285
    goto/16 :goto_b

    .line 286
    .line 287
    :cond_9
    iget-object v2, v1, Lh2/f;->h:LR1/d;

    .line 288
    .line 289
    if-nez v2, :cond_a

    .line 290
    .line 291
    invoke-virtual {v0, v4}, LW0/i;->b(Ljava/lang/Object;)V

    .line 292
    .line 293
    .line 294
    goto/16 :goto_c

    .line 295
    .line 296
    :cond_a
    invoke-virtual {v2}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 297
    .line 298
    .line 299
    move-result-object v2

    .line 300
    if-eqz v2, :cond_13

    .line 301
    .line 302
    invoke-virtual {v2}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 303
    .line 304
    .line 305
    move-result-object v5

    .line 306
    if-nez v5, :cond_b

    .line 307
    .line 308
    goto/16 :goto_a

    .line 309
    .line 310
    :cond_b
    invoke-virtual {v2}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 311
    .line 312
    .line 313
    move-result-object v5

    .line 314
    const-string v6, "google.message_id"

    .line 315
    .line 316
    invoke-virtual {v5, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 317
    .line 318
    .line 319
    move-result-object v5

    .line 320
    if-nez v5, :cond_c

    .line 321
    .line 322
    invoke-virtual {v2}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 323
    .line 324
    .line 325
    move-result-object v2

    .line 326
    const-string v5, "message_id"

    .line 327
    .line 328
    invoke-virtual {v2, v5}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 329
    .line 330
    .line 331
    move-result-object v5
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_3

    .line 332
    :cond_c
    if-eqz v5, :cond_12

    .line 333
    .line 334
    iget-object v1, v1, Lh2/f;->f:Ljava/util/HashMap;

    .line 335
    .line 336
    :try_start_5
    invoke-virtual {v1, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 337
    .line 338
    .line 339
    move-result-object v2

    .line 340
    if-eqz v2, :cond_d

    .line 341
    .line 342
    goto :goto_9

    .line 343
    :cond_d
    sget-object v2, Lio/flutter/plugins/firebase/messaging/FlutterFirebaseMessagingReceiver;->a:Ljava/util/HashMap;

    .line 344
    .line 345
    invoke-virtual {v2, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 346
    .line 347
    .line 348
    move-result-object v2

    .line 349
    check-cast v2, LI1/B;

    .line 350
    .line 351
    if-nez v2, :cond_f

    .line 352
    .line 353
    invoke-static {}, LI1/G;->c()LI1/G;

    .line 354
    .line 355
    .line 356
    move-result-object v6

    .line 357
    invoke-virtual {v6, v5}, LI1/G;->b(Ljava/lang/String;)Ljava/util/HashMap;

    .line 358
    .line 359
    .line 360
    move-result-object v6

    .line 361
    if-eqz v6, :cond_e

    .line 362
    .line 363
    invoke-static {v6}, LT2/a;->v(Ljava/util/Map;)LI1/B;

    .line 364
    .line 365
    .line 366
    move-result-object v2

    .line 367
    invoke-virtual {v6, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 368
    .line 369
    .line 370
    move-result-object v7

    .line 371
    if-eqz v7, :cond_e

    .line 372
    .line 373
    invoke-virtual {v6, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 374
    .line 375
    .line 376
    move-result-object v6

    .line 377
    check-cast v6, Ljava/util/Map;

    .line 378
    .line 379
    goto :goto_7

    .line 380
    :cond_e
    move-object v6, v4

    .line 381
    :goto_7
    invoke-static {}, LI1/G;->c()LI1/G;

    .line 382
    .line 383
    .line 384
    move-result-object v7

    .line 385
    invoke-virtual {v7, v5}, LI1/G;->g(Ljava/lang/String;)V

    .line 386
    .line 387
    .line 388
    goto :goto_8

    .line 389
    :cond_f
    move-object v6, v4

    .line 390
    :goto_8
    if-nez v2, :cond_10

    .line 391
    .line 392
    invoke-virtual {v0, v4}, LW0/i;->b(Ljava/lang/Object;)V

    .line 393
    .line 394
    .line 395
    goto :goto_c

    .line 396
    :cond_10
    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 397
    .line 398
    invoke-virtual {v1, v5, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 399
    .line 400
    .line 401
    invoke-static {v2}, LT2/a;->I(LI1/B;)Ljava/util/HashMap;

    .line 402
    .line 403
    .line 404
    move-result-object v1

    .line 405
    invoke-virtual {v2}, LI1/B;->c()LI1/A;

    .line 406
    .line 407
    .line 408
    move-result-object v2

    .line 409
    if-nez v2, :cond_11

    .line 410
    .line 411
    if-eqz v6, :cond_11

    .line 412
    .line 413
    invoke-virtual {v1, v3, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 414
    .line 415
    .line 416
    :cond_11
    invoke-virtual {v0, v1}, LW0/i;->b(Ljava/lang/Object;)V

    .line 417
    .line 418
    .line 419
    goto :goto_c

    .line 420
    :cond_12
    :goto_9
    invoke-virtual {v0, v4}, LW0/i;->b(Ljava/lang/Object;)V

    .line 421
    .line 422
    .line 423
    goto :goto_c

    .line 424
    :cond_13
    :goto_a
    invoke-virtual {v0, v4}, LW0/i;->b(Ljava/lang/Object;)V
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_3

    .line 425
    .line 426
    .line 427
    goto :goto_c

    .line 428
    :goto_b
    invoke-virtual {v0, v1}, LW0/i;->a(Ljava/lang/Exception;)V

    .line 429
    .line 430
    .line 431
    :goto_c
    return-void

    .line 432
    nop

    .line 433
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
