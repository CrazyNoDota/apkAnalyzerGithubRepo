.class public final synthetic LM1/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic f:I

.field public final synthetic g:Ljava/lang/Object;

.field public final synthetic h:Ljava/lang/Object;

.field public final synthetic i:Ljava/lang/Object;

.field public final synthetic j:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lg2/c;Lg2/k;Ljava/lang/String;LW0/i;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    iput v0, p0, LM1/b;->f:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LM1/b;->h:Ljava/lang/Object;

    iput-object p2, p0, LM1/b;->i:Ljava/lang/Object;

    iput-object p3, p0, LM1/b;->g:Ljava/lang/Object;

    iput-object p4, p0, LM1/b;->j:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p5, p0, LM1/b;->f:I

    iput-object p1, p0, LM1/b;->h:Ljava/lang/Object;

    iput-object p2, p0, LM1/b;->g:Ljava/lang/Object;

    iput-object p3, p0, LM1/b;->i:Ljava/lang/Object;

    iput-object p4, p0, LM1/b;->j:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 13

    .line 1
    const-string v0, "viewArg"

    .line 2
    .line 3
    const-string v1, "errorArg"

    .line 4
    .line 5
    const-string v2, "requestArg"

    .line 6
    .line 7
    const-string v3, "webViewArg"

    .line 8
    .line 9
    const/4 v4, 0x0

    .line 10
    const-string v5, "missing-instance-error"

    .line 11
    .line 12
    const-string v6, ""

    .line 13
    .line 14
    const/4 v7, 0x2

    .line 15
    iget-object v8, p0, LM1/b;->j:Ljava/lang/Object;

    .line 16
    .line 17
    iget-object v9, p0, LM1/b;->i:Ljava/lang/Object;

    .line 18
    .line 19
    iget-object v10, p0, LM1/b;->g:Ljava/lang/Object;

    .line 20
    .line 21
    iget-object v11, p0, LM1/b;->h:Ljava/lang/Object;

    .line 22
    .line 23
    iget v12, p0, LM1/b;->f:I

    .line 24
    .line 25
    packed-switch v12, :pswitch_data_0

    .line 26
    .line 27
    .line 28
    new-instance v0, Lm2/q;

    .line 29
    .line 30
    invoke-direct {v0, v7}, Lm2/q;-><init>(I)V

    .line 31
    .line 32
    .line 33
    check-cast v11, Lm2/a0;

    .line 34
    .line 35
    iget-object v1, v11, Lm2/a0;->a:Lm2/o;

    .line 36
    .line 37
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    .line 39
    .line 40
    check-cast v10, Landroid/webkit/WebView;

    .line 41
    .line 42
    invoke-static {v10, v3}, LA2/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    check-cast v9, Landroid/webkit/WebResourceRequest;

    .line 46
    .line 47
    invoke-static {v9, v2}, LA2/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    check-cast v8, Landroid/webkit/WebResourceResponse;

    .line 51
    .line 52
    const-string v2, "responseArg"

    .line 53
    .line 54
    invoke-static {v8, v2}, LA2/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    iget-object v1, v1, Lm2/o;->a:LI1/E;

    .line 58
    .line 59
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 60
    .line 61
    .line 62
    iget-object v2, v1, LI1/E;->h:Ljava/lang/Object;

    .line 63
    .line 64
    check-cast v2, Lm2/d;

    .line 65
    .line 66
    invoke-virtual {v2, v11}, Lm2/d;->d(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result v2

    .line 70
    if-nez v2, :cond_0

    .line 71
    .line 72
    const-string v0, "Callback to `WebViewClient.onReceivedHttpError` failed because native instance was not in the instance manager."

    .line 73
    .line 74
    invoke-static {v5, v0, v6}, Lk/d0;->g(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_0
    invoke-virtual {v1}, LI1/E;->d()Lb2/l;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    new-instance v3, LI1/C;

    .line 83
    .line 84
    const-string v5, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedHttpError"

    .line 85
    .line 86
    iget-object v1, v1, LI1/E;->g:Ljava/lang/Object;

    .line 87
    .line 88
    check-cast v1, Lb2/g;

    .line 89
    .line 90
    invoke-direct {v3, v1, v5, v2, v4}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 91
    .line 92
    .line 93
    filled-new-array {v11, v10, v9, v8}, [Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    invoke-static {v1}, Lq2/e;->N([Ljava/lang/Object;)Ljava/util/List;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    new-instance v2, Lm2/C;

    .line 102
    .line 103
    const/16 v4, 0x13

    .line 104
    .line 105
    invoke-direct {v2, v4, v0}, Lm2/C;-><init>(ILjava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {v3, v1, v2}, LI1/C;->o(Ljava/lang/Object;Lb2/d;)V

    .line 109
    .line 110
    .line 111
    :goto_0
    return-void

    .line 112
    :pswitch_0
    new-instance v0, Lm2/q;

    .line 113
    .line 114
    invoke-direct {v0, v7}, Lm2/q;-><init>(I)V

    .line 115
    .line 116
    .line 117
    check-cast v11, Lm2/a0;

    .line 118
    .line 119
    iget-object v7, v11, Lm2/a0;->a:Lm2/o;

    .line 120
    .line 121
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 122
    .line 123
    .line 124
    check-cast v10, Landroid/webkit/WebView;

    .line 125
    .line 126
    invoke-static {v10, v3}, LA2/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    check-cast v9, Landroid/webkit/WebResourceRequest;

    .line 130
    .line 131
    invoke-static {v9, v2}, LA2/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    check-cast v8, Landroid/webkit/WebResourceError;

    .line 135
    .line 136
    invoke-static {v8, v1}, LA2/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    iget-object v1, v7, Lm2/o;->a:LI1/E;

    .line 140
    .line 141
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 142
    .line 143
    .line 144
    iget-object v2, v1, LI1/E;->h:Ljava/lang/Object;

    .line 145
    .line 146
    check-cast v2, Lm2/d;

    .line 147
    .line 148
    invoke-virtual {v2, v11}, Lm2/d;->d(Ljava/lang/Object;)Z

    .line 149
    .line 150
    .line 151
    move-result v2

    .line 152
    if-nez v2, :cond_1

    .line 153
    .line 154
    const-string v0, "Callback to `WebViewClient.onReceivedRequestError` failed because native instance was not in the instance manager."

    .line 155
    .line 156
    invoke-static {v5, v0, v6}, Lk/d0;->g(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    goto :goto_1

    .line 160
    :cond_1
    invoke-virtual {v1}, LI1/E;->d()Lb2/l;

    .line 161
    .line 162
    .line 163
    move-result-object v2

    .line 164
    new-instance v3, LI1/C;

    .line 165
    .line 166
    const-string v5, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedRequestError"

    .line 167
    .line 168
    iget-object v1, v1, LI1/E;->g:Ljava/lang/Object;

    .line 169
    .line 170
    check-cast v1, Lb2/g;

    .line 171
    .line 172
    invoke-direct {v3, v1, v5, v2, v4}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 173
    .line 174
    .line 175
    filled-new-array {v11, v10, v9, v8}, [Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    move-result-object v1

    .line 179
    invoke-static {v1}, Lq2/e;->N([Ljava/lang/Object;)Ljava/util/List;

    .line 180
    .line 181
    .line 182
    move-result-object v1

    .line 183
    new-instance v2, Lm2/C;

    .line 184
    .line 185
    const/16 v4, 0x1a

    .line 186
    .line 187
    invoke-direct {v2, v4, v0}, Lm2/C;-><init>(ILjava/lang/Object;)V

    .line 188
    .line 189
    .line 190
    invoke-virtual {v3, v1, v2}, LI1/C;->o(Ljava/lang/Object;Lb2/d;)V

    .line 191
    .line 192
    .line 193
    :goto_1
    return-void

    .line 194
    :pswitch_1
    new-instance v2, Lm2/q;

    .line 195
    .line 196
    invoke-direct {v2, v7}, Lm2/q;-><init>(I)V

    .line 197
    .line 198
    .line 199
    check-cast v11, Lm2/a0;

    .line 200
    .line 201
    iget-object v3, v11, Lm2/a0;->a:Lm2/o;

    .line 202
    .line 203
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 204
    .line 205
    .line 206
    check-cast v10, Landroid/webkit/WebView;

    .line 207
    .line 208
    invoke-static {v10, v0}, LA2/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 209
    .line 210
    .line 211
    check-cast v9, Landroid/webkit/SslErrorHandler;

    .line 212
    .line 213
    const-string v0, "handlerArg"

    .line 214
    .line 215
    invoke-static {v9, v0}, LA2/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 216
    .line 217
    .line 218
    check-cast v8, Landroid/net/http/SslError;

    .line 219
    .line 220
    invoke-static {v8, v1}, LA2/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 221
    .line 222
    .line 223
    iget-object v0, v3, Lm2/o;->a:LI1/E;

    .line 224
    .line 225
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 226
    .line 227
    .line 228
    iget-object v1, v0, LI1/E;->h:Ljava/lang/Object;

    .line 229
    .line 230
    check-cast v1, Lm2/d;

    .line 231
    .line 232
    invoke-virtual {v1, v11}, Lm2/d;->d(Ljava/lang/Object;)Z

    .line 233
    .line 234
    .line 235
    move-result v1

    .line 236
    if-nez v1, :cond_2

    .line 237
    .line 238
    const-string v0, "Callback to `WebViewClient.onReceivedSslError` failed because native instance was not in the instance manager."

    .line 239
    .line 240
    invoke-static {v5, v0, v6}, Lk/d0;->g(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 241
    .line 242
    .line 243
    goto :goto_2

    .line 244
    :cond_2
    invoke-virtual {v0}, LI1/E;->d()Lb2/l;

    .line 245
    .line 246
    .line 247
    move-result-object v1

    .line 248
    new-instance v3, LI1/C;

    .line 249
    .line 250
    const-string v5, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedSslError"

    .line 251
    .line 252
    iget-object v0, v0, LI1/E;->g:Ljava/lang/Object;

    .line 253
    .line 254
    check-cast v0, Lb2/g;

    .line 255
    .line 256
    invoke-direct {v3, v0, v5, v1, v4}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 257
    .line 258
    .line 259
    filled-new-array {v11, v10, v9, v8}, [Ljava/lang/Object;

    .line 260
    .line 261
    .line 262
    move-result-object v0

    .line 263
    invoke-static {v0}, Lq2/e;->N([Ljava/lang/Object;)Ljava/util/List;

    .line 264
    .line 265
    .line 266
    move-result-object v0

    .line 267
    new-instance v1, Lm2/N;

    .line 268
    .line 269
    const/4 v4, 0x0

    .line 270
    invoke-direct {v1, v4, v2}, Lm2/N;-><init>(ILjava/lang/Object;)V

    .line 271
    .line 272
    .line 273
    invoke-virtual {v3, v0, v1}, LI1/C;->o(Ljava/lang/Object;Lb2/d;)V

    .line 274
    .line 275
    .line 276
    :goto_2
    return-void

    .line 277
    :pswitch_2
    new-instance v1, Lm2/q;

    .line 278
    .line 279
    invoke-direct {v1, v7}, Lm2/q;-><init>(I)V

    .line 280
    .line 281
    .line 282
    check-cast v11, Lm2/a0;

    .line 283
    .line 284
    iget-object v2, v11, Lm2/a0;->a:Lm2/o;

    .line 285
    .line 286
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 287
    .line 288
    .line 289
    check-cast v10, Landroid/webkit/WebView;

    .line 290
    .line 291
    invoke-static {v10, v0}, LA2/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 292
    .line 293
    .line 294
    check-cast v9, Landroid/os/Message;

    .line 295
    .line 296
    const-string v0, "dontResendArg"

    .line 297
    .line 298
    invoke-static {v9, v0}, LA2/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 299
    .line 300
    .line 301
    check-cast v8, Landroid/os/Message;

    .line 302
    .line 303
    const-string v0, "resendArg"

    .line 304
    .line 305
    invoke-static {v8, v0}, LA2/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 306
    .line 307
    .line 308
    iget-object v0, v2, Lm2/o;->a:LI1/E;

    .line 309
    .line 310
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 311
    .line 312
    .line 313
    iget-object v2, v0, LI1/E;->h:Ljava/lang/Object;

    .line 314
    .line 315
    check-cast v2, Lm2/d;

    .line 316
    .line 317
    invoke-virtual {v2, v11}, Lm2/d;->d(Ljava/lang/Object;)Z

    .line 318
    .line 319
    .line 320
    move-result v2

    .line 321
    if-nez v2, :cond_3

    .line 322
    .line 323
    const-string v0, "Callback to `WebViewClient.onFormResubmission` failed because native instance was not in the instance manager."

    .line 324
    .line 325
    invoke-static {v5, v0, v6}, Lk/d0;->g(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 326
    .line 327
    .line 328
    goto :goto_3

    .line 329
    :cond_3
    invoke-virtual {v0}, LI1/E;->d()Lb2/l;

    .line 330
    .line 331
    .line 332
    move-result-object v2

    .line 333
    new-instance v3, LI1/C;

    .line 334
    .line 335
    const-string v5, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onFormResubmission"

    .line 336
    .line 337
    iget-object v0, v0, LI1/E;->g:Ljava/lang/Object;

    .line 338
    .line 339
    check-cast v0, Lb2/g;

    .line 340
    .line 341
    invoke-direct {v3, v0, v5, v2, v4}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 342
    .line 343
    .line 344
    filled-new-array {v11, v10, v9, v8}, [Ljava/lang/Object;

    .line 345
    .line 346
    .line 347
    move-result-object v0

    .line 348
    invoke-static {v0}, Lq2/e;->N([Ljava/lang/Object;)Ljava/util/List;

    .line 349
    .line 350
    .line 351
    move-result-object v0

    .line 352
    new-instance v2, Lm2/C;

    .line 353
    .line 354
    const/16 v4, 0x1d

    .line 355
    .line 356
    invoke-direct {v2, v4, v1}, Lm2/C;-><init>(ILjava/lang/Object;)V

    .line 357
    .line 358
    .line 359
    invoke-virtual {v3, v0, v2}, LI1/C;->o(Ljava/lang/Object;Lb2/d;)V

    .line 360
    .line 361
    .line 362
    :goto_3
    return-void

    .line 363
    :pswitch_3
    check-cast v9, Lg2/k;

    .line 364
    .line 365
    check-cast v8, LW0/i;

    .line 366
    .line 367
    sget-object v0, Lg2/c;->h:Ljava/util/HashMap;

    .line 368
    .line 369
    check-cast v11, Lg2/c;

    .line 370
    .line 371
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 372
    .line 373
    .line 374
    :try_start_0
    iget-object v2, v9, Lg2/k;->a:Ljava/lang/String;

    .line 375
    .line 376
    const-string v0, "ApiKey must be set."

    .line 377
    .line 378
    invoke-static {v2, v0}, LG0/o;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 379
    .line 380
    .line 381
    iget-object v1, v9, Lg2/k;->b:Ljava/lang/String;

    .line 382
    .line 383
    const-string v0, "ApplicationId must be set."

    .line 384
    .line 385
    invoke-static {v1, v0}, LG0/o;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 386
    .line 387
    .line 388
    iget-object v3, v9, Lg2/k;->f:Ljava/lang/String;

    .line 389
    .line 390
    iget-object v5, v9, Lg2/k;->c:Ljava/lang/String;

    .line 391
    .line 392
    iget-object v7, v9, Lg2/k;->d:Ljava/lang/String;

    .line 393
    .line 394
    iget-object v6, v9, Lg2/k;->g:Ljava/lang/String;

    .line 395
    .line 396
    iget-object v4, v9, Lg2/k;->i:Ljava/lang/String;

    .line 397
    .line 398
    new-instance v12, Lm1/h;

    .line 399
    .line 400
    move-object v0, v12

    .line 401
    invoke-direct/range {v0 .. v7}, Lm1/h;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 402
    .line 403
    .line 404
    :try_start_1
    invoke-static {}, Landroid/os/Looper;->prepare()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 405
    .line 406
    .line 407
    :catch_0
    :try_start_2
    iget-object v0, v9, Lg2/k;->e:Ljava/lang/String;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    .line 408
    .line 409
    check-cast v10, Ljava/lang/String;

    .line 410
    .line 411
    if-eqz v0, :cond_4

    .line 412
    .line 413
    :try_start_3
    sget-object v1, Lg2/c;->h:Ljava/util/HashMap;

    .line 414
    .line 415
    invoke-virtual {v1, v10, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 416
    .line 417
    .line 418
    goto :goto_4

    .line 419
    :catch_1
    move-exception v0

    .line 420
    goto :goto_5

    .line 421
    :cond_4
    :goto_4
    iget-object v0, v11, Lg2/c;->f:Landroid/content/Context;

    .line 422
    .line 423
    invoke-static {v0, v10, v12}, Lm1/g;->i(Landroid/content/Context;Ljava/lang/String;Lm1/h;)Lm1/g;

    .line 424
    .line 425
    .line 426
    move-result-object v0

    .line 427
    new-instance v1, LW0/i;

    .line 428
    .line 429
    invoke-direct {v1}, LW0/i;-><init>()V

    .line 430
    .line 431
    .line 432
    sget-object v2, Lio/flutter/plugins/firebase/core/FlutterFirebasePlugin;->cachedThreadPool:Ljava/util/concurrent/ExecutorService;

    .line 433
    .line 434
    new-instance v3, LI1/h;

    .line 435
    .line 436
    const/4 v4, 0x1

    .line 437
    invoke-direct {v3, v11, v0, v1, v4}, LI1/h;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 438
    .line 439
    .line 440
    invoke-interface {v2, v3}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 441
    .line 442
    .line 443
    iget-object v0, v1, LW0/i;->a:LW0/q;

    .line 444
    .line 445
    invoke-static {v0}, LM0/a;->b(LW0/h;)Ljava/lang/Object;

    .line 446
    .line 447
    .line 448
    move-result-object v0

    .line 449
    check-cast v0, Lg2/l;

    .line 450
    .line 451
    invoke-virtual {v8, v0}, LW0/i;->b(Ljava/lang/Object;)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_1

    .line 452
    .line 453
    .line 454
    goto :goto_6

    .line 455
    :goto_5
    invoke-virtual {v8, v0}, LW0/i;->a(Ljava/lang/Exception;)V

    .line 456
    .line 457
    .line 458
    :goto_6
    return-void

    .line 459
    :pswitch_4
    check-cast v11, LM1/c;

    .line 460
    .line 461
    iget-object v0, v11, LM1/c;->b:Ljava/lang/Object;

    .line 462
    .line 463
    check-cast v0, LM1/c;

    .line 464
    .line 465
    check-cast v9, Ljava/lang/String;

    .line 466
    .line 467
    check-cast v10, Ljava/lang/String;

    .line 468
    .line 469
    invoke-virtual {v0, v10, v9, v8}, LM1/c;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 470
    .line 471
    .line 472
    return-void

    .line 473
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
