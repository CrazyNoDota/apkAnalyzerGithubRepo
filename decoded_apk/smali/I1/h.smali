.class public final synthetic LI1/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic f:I

.field public final synthetic g:Ljava/lang/Object;

.field public final synthetic h:Ljava/lang/Object;

.field public final synthetic i:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, LI1/h;->f:I

    iput-object p1, p0, LI1/h;->h:Ljava/lang/Object;

    iput-object p2, p0, LI1/h;->i:Ljava/lang/Object;

    iput-object p3, p0, LI1/h;->g:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lw0/a;Lr0/i;Lm2/N;Lr0/h;)V
    .locals 0

    .line 2
    const/4 p3, 0x5

    iput p3, p0, LI1/h;->f:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LI1/h;->h:Ljava/lang/Object;

    iput-object p2, p0, LI1/h;->i:Ljava/lang/Object;

    iput-object p4, p0, LI1/h;->g:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 9

    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x0

    .line 3
    iget v2, p0, LI1/h;->f:I

    .line 4
    .line 5
    packed-switch v2, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, LI1/h;->i:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, Lr0/i;

    .line 11
    .line 12
    iget-object v1, v0, Lr0/i;->a:Ljava/lang/String;

    .line 13
    .line 14
    iget-object v2, p0, LI1/h;->g:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v2, Lr0/h;

    .line 17
    .line 18
    iget-object v3, p0, LI1/h;->h:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v3, Lw0/a;

    .line 21
    .line 22
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    .line 24
    .line 25
    sget-object v4, Lw0/a;->f:Ljava/util/logging/Logger;

    .line 26
    .line 27
    const-string v5, "Transport backend \'"

    .line 28
    .line 29
    :try_start_0
    iget-object v6, v3, Lw0/a;->c:Ls0/f;

    .line 30
    .line 31
    invoke-virtual {v6, v1}, Ls0/f;->a(Ljava/lang/String;)Ls0/g;

    .line 32
    .line 33
    .line 34
    move-result-object v6

    .line 35
    if-nez v6, :cond_0

    .line 36
    .line 37
    new-instance v0, Ljava/lang/StringBuilder;

    .line 38
    .line 39
    invoke-direct {v0, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    const-string v1, "\' is not registered"

    .line 46
    .line 47
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-virtual {v4, v0}, Ljava/util/logging/Logger;->warning(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 58
    .line 59
    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    goto :goto_1

    .line 63
    :catch_0
    move-exception v0

    .line 64
    goto :goto_0

    .line 65
    :cond_0
    check-cast v6, Lp0/c;

    .line 66
    .line 67
    invoke-virtual {v6, v2}, Lp0/c;->a(Lr0/h;)Lr0/h;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    iget-object v2, v3, Lw0/a;->e:Lz0/c;

    .line 72
    .line 73
    new-instance v5, LI1/r;

    .line 74
    .line 75
    const/4 v6, 0x1

    .line 76
    invoke-direct {v5, v3, v0, v1, v6}, LI1/r;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 77
    .line 78
    .line 79
    check-cast v2, Ly0/h;

    .line 80
    .line 81
    invoke-virtual {v2, v5}, Ly0/h;->g(Lz0/b;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 82
    .line 83
    .line 84
    goto :goto_1

    .line 85
    :goto_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 86
    .line 87
    const-string v2, "Error scheduling event "

    .line 88
    .line 89
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    invoke-virtual {v4, v0}, Ljava/util/logging/Logger;->warning(Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    :goto_1
    return-void

    .line 107
    :pswitch_0
    new-instance v2, Lm2/q;

    .line 108
    .line 109
    invoke-direct {v2, v0}, Lm2/q;-><init>(I)V

    .line 110
    .line 111
    .line 112
    iget-object v0, p0, LI1/h;->h:Ljava/lang/Object;

    .line 113
    .line 114
    check-cast v0, Lm2/a0;

    .line 115
    .line 116
    iget-object v3, v0, Lm2/a0;->a:Lm2/o;

    .line 117
    .line 118
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 119
    .line 120
    .line 121
    iget-object v4, p0, LI1/h;->i:Ljava/lang/Object;

    .line 122
    .line 123
    check-cast v4, Landroid/webkit/WebView;

    .line 124
    .line 125
    const-string v5, "webViewArg"

    .line 126
    .line 127
    invoke-static {v4, v5}, LA2/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    iget-object v5, p0, LI1/h;->g:Ljava/lang/Object;

    .line 131
    .line 132
    check-cast v5, Landroid/webkit/WebResourceRequest;

    .line 133
    .line 134
    const-string v6, "requestArg"

    .line 135
    .line 136
    invoke-static {v5, v6}, LA2/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    iget-object v3, v3, Lm2/o;->a:LI1/E;

    .line 140
    .line 141
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 142
    .line 143
    .line 144
    iget-object v6, v3, LI1/E;->h:Ljava/lang/Object;

    .line 145
    .line 146
    check-cast v6, Lm2/d;

    .line 147
    .line 148
    invoke-virtual {v6, v0}, Lm2/d;->d(Ljava/lang/Object;)Z

    .line 149
    .line 150
    .line 151
    move-result v6

    .line 152
    if-nez v6, :cond_1

    .line 153
    .line 154
    const-string v0, ""

    .line 155
    .line 156
    const-string v1, "missing-instance-error"

    .line 157
    .line 158
    const-string v2, "Callback to `WebViewClient.requestLoading` failed because native instance was not in the instance manager."

    .line 159
    .line 160
    invoke-static {v1, v2, v0}, Lk/d0;->g(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 161
    .line 162
    .line 163
    goto :goto_2

    .line 164
    :cond_1
    invoke-virtual {v3}, LI1/E;->d()Lb2/l;

    .line 165
    .line 166
    .line 167
    move-result-object v6

    .line 168
    new-instance v7, LI1/C;

    .line 169
    .line 170
    const-string v8, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.requestLoading"

    .line 171
    .line 172
    iget-object v3, v3, LI1/E;->g:Ljava/lang/Object;

    .line 173
    .line 174
    check-cast v3, Lb2/g;

    .line 175
    .line 176
    invoke-direct {v7, v3, v8, v6, v1}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 177
    .line 178
    .line 179
    filled-new-array {v0, v4, v5}, [Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-result-object v0

    .line 183
    invoke-static {v0}, Lq2/e;->N([Ljava/lang/Object;)Ljava/util/List;

    .line 184
    .line 185
    .line 186
    move-result-object v0

    .line 187
    new-instance v1, Lm2/C;

    .line 188
    .line 189
    const/16 v3, 0x18

    .line 190
    .line 191
    invoke-direct {v1, v3, v2}, Lm2/C;-><init>(ILjava/lang/Object;)V

    .line 192
    .line 193
    .line 194
    invoke-virtual {v7, v0, v1}, LI1/C;->o(Ljava/lang/Object;Lb2/d;)V

    .line 195
    .line 196
    .line 197
    :goto_2
    return-void

    .line 198
    :pswitch_1
    new-instance v2, Lm2/q;

    .line 199
    .line 200
    invoke-direct {v2, v0}, Lm2/q;-><init>(I)V

    .line 201
    .line 202
    .line 203
    iget-object v0, p0, LI1/h;->h:Ljava/lang/Object;

    .line 204
    .line 205
    check-cast v0, Lm2/a0;

    .line 206
    .line 207
    iget-object v3, v0, Lm2/a0;->a:Lm2/o;

    .line 208
    .line 209
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 210
    .line 211
    .line 212
    iget-object v4, p0, LI1/h;->i:Ljava/lang/Object;

    .line 213
    .line 214
    check-cast v4, Landroid/webkit/WebView;

    .line 215
    .line 216
    const-string v5, "viewArg"

    .line 217
    .line 218
    invoke-static {v4, v5}, LA2/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 219
    .line 220
    .line 221
    iget-object v5, p0, LI1/h;->g:Ljava/lang/Object;

    .line 222
    .line 223
    check-cast v5, Landroid/webkit/ClientCertRequest;

    .line 224
    .line 225
    const-string v6, "requestArg"

    .line 226
    .line 227
    invoke-static {v5, v6}, LA2/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 228
    .line 229
    .line 230
    iget-object v3, v3, Lm2/o;->a:LI1/E;

    .line 231
    .line 232
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 233
    .line 234
    .line 235
    iget-object v6, v3, LI1/E;->h:Ljava/lang/Object;

    .line 236
    .line 237
    check-cast v6, Lm2/d;

    .line 238
    .line 239
    invoke-virtual {v6, v0}, Lm2/d;->d(Ljava/lang/Object;)Z

    .line 240
    .line 241
    .line 242
    move-result v6

    .line 243
    if-nez v6, :cond_2

    .line 244
    .line 245
    const-string v0, ""

    .line 246
    .line 247
    const-string v1, "missing-instance-error"

    .line 248
    .line 249
    const-string v2, "Callback to `WebViewClient.onReceivedClientCertRequest` failed because native instance was not in the instance manager."

    .line 250
    .line 251
    invoke-static {v1, v2, v0}, Lk/d0;->g(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 252
    .line 253
    .line 254
    goto :goto_3

    .line 255
    :cond_2
    invoke-virtual {v3}, LI1/E;->d()Lb2/l;

    .line 256
    .line 257
    .line 258
    move-result-object v6

    .line 259
    new-instance v7, LI1/C;

    .line 260
    .line 261
    const-string v8, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedClientCertRequest"

    .line 262
    .line 263
    iget-object v3, v3, LI1/E;->g:Ljava/lang/Object;

    .line 264
    .line 265
    check-cast v3, Lb2/g;

    .line 266
    .line 267
    invoke-direct {v7, v3, v8, v6, v1}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 268
    .line 269
    .line 270
    filled-new-array {v0, v4, v5}, [Ljava/lang/Object;

    .line 271
    .line 272
    .line 273
    move-result-object v0

    .line 274
    invoke-static {v0}, Lq2/e;->N([Ljava/lang/Object;)Ljava/util/List;

    .line 275
    .line 276
    .line 277
    move-result-object v0

    .line 278
    new-instance v1, Lm2/C;

    .line 279
    .line 280
    const/16 v3, 0x17

    .line 281
    .line 282
    invoke-direct {v1, v3, v2}, Lm2/C;-><init>(ILjava/lang/Object;)V

    .line 283
    .line 284
    .line 285
    invoke-virtual {v7, v0, v1}, LI1/C;->o(Ljava/lang/Object;Lb2/d;)V

    .line 286
    .line 287
    .line 288
    :goto_3
    return-void

    .line 289
    :pswitch_2
    iget-object v0, p0, LI1/h;->i:Ljava/lang/Object;

    .line 290
    .line 291
    check-cast v0, Ljava/util/Map;

    .line 292
    .line 293
    iget-object v1, p0, LI1/h;->g:Ljava/lang/Object;

    .line 294
    .line 295
    check-cast v1, LW0/i;

    .line 296
    .line 297
    iget-object v2, p0, LI1/h;->h:Ljava/lang/Object;

    .line 298
    .line 299
    check-cast v2, Lh2/f;

    .line 300
    .line 301
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 302
    .line 303
    .line 304
    :try_start_1
    invoke-static {}, Lcom/google/firebase/messaging/FirebaseMessaging;->d()Lcom/google/firebase/messaging/FirebaseMessaging;

    .line 305
    .line 306
    .line 307
    move-result-object v2

    .line 308
    const-string v3, "enabled"

    .line 309
    .line 310
    invoke-interface {v0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 311
    .line 312
    .line 313
    move-result-object v0

    .line 314
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 315
    .line 316
    .line 317
    check-cast v0, Ljava/lang/Boolean;

    .line 318
    .line 319
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 320
    .line 321
    .line 322
    move-result v0

    .line 323
    invoke-virtual {v2, v0}, Lcom/google/firebase/messaging/FirebaseMessaging;->j(Z)V

    .line 324
    .line 325
    .line 326
    new-instance v0, LR1/y;

    .line 327
    .line 328
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 329
    .line 330
    .line 331
    iget-object v2, v2, Lcom/google/firebase/messaging/FirebaseMessaging;->f:LI1/v;

    .line 332
    .line 333
    invoke-virtual {v2}, LI1/v;->b()Z

    .line 334
    .line 335
    .line 336
    move-result v2

    .line 337
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 338
    .line 339
    .line 340
    move-result-object v2

    .line 341
    const-string v3, "isAutoInitEnabled"

    .line 342
    .line 343
    invoke-virtual {v0, v3, v2}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 344
    .line 345
    .line 346
    invoke-virtual {v1, v0}, LW0/i;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 347
    .line 348
    .line 349
    goto :goto_4

    .line 350
    :catch_1
    move-exception v0

    .line 351
    invoke-virtual {v1, v0}, LW0/i;->a(Ljava/lang/Exception;)V

    .line 352
    .line 353
    .line 354
    :goto_4
    return-void

    .line 355
    :pswitch_3
    iget-object v0, p0, LI1/h;->i:Ljava/lang/Object;

    .line 356
    .line 357
    check-cast v0, Lm1/g;

    .line 358
    .line 359
    iget-object v1, p0, LI1/h;->g:Ljava/lang/Object;

    .line 360
    .line 361
    check-cast v1, LW0/i;

    .line 362
    .line 363
    sget-object v2, Lg2/c;->h:Ljava/util/HashMap;

    .line 364
    .line 365
    iget-object v2, p0, LI1/h;->h:Ljava/lang/Object;

    .line 366
    .line 367
    check-cast v2, Lg2/c;

    .line 368
    .line 369
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 370
    .line 371
    .line 372
    :try_start_2
    invoke-virtual {v0}, Lm1/g;->a()V

    .line 373
    .line 374
    .line 375
    iget-object v2, v0, Lm1/g;->b:Ljava/lang/String;

    .line 376
    .line 377
    invoke-virtual {v0}, Lm1/g;->a()V

    .line 378
    .line 379
    .line 380
    iget-object v3, v0, Lm1/g;->c:Lm1/h;

    .line 381
    .line 382
    invoke-static {v3}, Lg2/c;->c(Lm1/h;)Lg2/k;

    .line 383
    .line 384
    .line 385
    move-result-object v3

    .line 386
    invoke-virtual {v0}, Lm1/g;->a()V

    .line 387
    .line 388
    .line 389
    iget-object v4, v0, Lm1/g;->g:Lp1/l;

    .line 390
    .line 391
    invoke-virtual {v4}, Lp1/l;->get()Ljava/lang/Object;

    .line 392
    .line 393
    .line 394
    move-result-object v4

    .line 395
    check-cast v4, LG1/a;

    .line 396
    .line 397
    monitor-enter v4
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    .line 398
    :try_start_3
    iget-boolean v5, v4, LG1/a;->d:Z
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 399
    .line 400
    :try_start_4
    monitor-exit v4

    .line 401
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 402
    .line 403
    .line 404
    move-result-object v4

    .line 405
    invoke-static {v0}, Lio/flutter/plugins/firebase/core/FlutterFirebasePluginRegistry;->getPluginConstantsForFirebaseApp(Lm1/g;)LW0/h;

    .line 406
    .line 407
    .line 408
    move-result-object v0

    .line 409
    invoke-static {v0}, LM0/a;->b(LW0/h;)Ljava/lang/Object;

    .line 410
    .line 411
    .line 412
    move-result-object v0

    .line 413
    check-cast v0, Ljava/util/Map;

    .line 414
    .line 415
    new-instance v5, Lg2/l;

    .line 416
    .line 417
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 418
    .line 419
    .line 420
    if-eqz v2, :cond_4

    .line 421
    .line 422
    iput-object v2, v5, Lg2/l;->a:Ljava/lang/String;

    .line 423
    .line 424
    iput-object v3, v5, Lg2/l;->b:Lg2/k;

    .line 425
    .line 426
    iput-object v4, v5, Lg2/l;->c:Ljava/lang/Boolean;

    .line 427
    .line 428
    if-eqz v0, :cond_3

    .line 429
    .line 430
    iput-object v0, v5, Lg2/l;->d:Ljava/util/Map;

    .line 431
    .line 432
    invoke-virtual {v1, v5}, LW0/i;->b(Ljava/lang/Object;)V

    .line 433
    .line 434
    .line 435
    goto :goto_6

    .line 436
    :catch_2
    move-exception v0

    .line 437
    goto :goto_5

    .line 438
    :cond_3
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 439
    .line 440
    const-string v2, "Nonnull field \"pluginConstants\" is null."

    .line 441
    .line 442
    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 443
    .line 444
    .line 445
    throw v0

    .line 446
    :cond_4
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 447
    .line 448
    const-string v2, "Nonnull field \"name\" is null."

    .line 449
    .line 450
    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 451
    .line 452
    .line 453
    throw v0
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_2

    .line 454
    :catchall_0
    move-exception v0

    .line 455
    :try_start_5
    monitor-exit v4
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 456
    :try_start_6
    throw v0
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_2

    .line 457
    :goto_5
    invoke-virtual {v1, v0}, LW0/i;->a(Ljava/lang/Exception;)V

    .line 458
    .line 459
    .line 460
    :goto_6
    return-void

    .line 461
    :pswitch_4
    iget-object v0, p0, LI1/h;->i:Ljava/lang/Object;

    .line 462
    .line 463
    check-cast v0, Landroid/content/Intent;

    .line 464
    .line 465
    iget-object v2, p0, LI1/h;->g:Ljava/lang/Object;

    .line 466
    .line 467
    check-cast v2, LW0/i;

    .line 468
    .line 469
    iget-object v3, p0, LI1/h;->h:Ljava/lang/Object;

    .line 470
    .line 471
    check-cast v3, LI1/i;

    .line 472
    .line 473
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 474
    .line 475
    .line 476
    :try_start_7
    invoke-virtual {v3, v0}, LI1/i;->b(Landroid/content/Intent;)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 477
    .line 478
    .line 479
    invoke-virtual {v2, v1}, LW0/i;->b(Ljava/lang/Object;)V

    .line 480
    .line 481
    .line 482
    return-void

    .line 483
    :catchall_1
    move-exception v0

    .line 484
    invoke-virtual {v2, v1}, LW0/i;->b(Ljava/lang/Object;)V

    .line 485
    .line 486
    .line 487
    throw v0

    .line 488
    nop

    .line 489
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
