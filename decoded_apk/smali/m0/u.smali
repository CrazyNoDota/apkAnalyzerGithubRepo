.class public final Lm0/u;
.super LO0/a;
.source "SourceFile"


# instance fields
.field public final synthetic b:I

.field public final c:Lb2/a;

.field public final d:I

.field public final e:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LI1/q;Lb2/a;I)V
    .locals 2

    const/4 v0, 0x0

    iput v0, p0, Lm0/u;->b:I

    .line 1
    const-string v0, "com.android.vending.billing.IInAppBillingCreateAlternativeBillingOnlyTokenCallback"

    const/4 v1, 0x2

    invoke-direct {p0, v0, v1}, LO0/a;-><init>(Ljava/lang/String;I)V

    .line 2
    iput-object p1, p0, Lm0/u;->e:Ljava/lang/Object;

    iput-object p2, p0, Lm0/u;->c:Lb2/a;

    iput p3, p0, Lm0/u;->d:I

    return-void
.end method

.method public constructor <init>(LI1/q;Lb2/a;IB)V
    .locals 1

    const/4 p4, 0x1

    iput p4, p0, Lm0/u;->b:I

    .line 3
    const-string p4, "com.android.vending.billing.IInAppBillingGetBillingConfigCallback"

    const/4 v0, 0x2

    invoke-direct {p0, p4, v0}, LO0/a;-><init>(Ljava/lang/String;I)V

    .line 4
    iput-object p1, p0, Lm0/u;->e:Ljava/lang/Object;

    iput-object p2, p0, Lm0/u;->c:Lb2/a;

    iput p3, p0, Lm0/u;->d:I

    return-void
.end method

.method public constructor <init>(LI1/q;Lb2/a;IC)V
    .locals 1

    const/4 p4, 0x2

    iput p4, p0, Lm0/u;->b:I

    .line 5
    const-string p4, "com.android.vending.billing.IInAppBillingIsAlternativeBillingOnlyAvailableCallback"

    const/4 v0, 0x2

    invoke-direct {p0, p4, v0}, LO0/a;-><init>(Ljava/lang/String;I)V

    .line 6
    iput-object p1, p0, Lm0/u;->e:Ljava/lang/Object;

    iput-object p2, p0, Lm0/u;->c:Lb2/a;

    iput p3, p0, Lm0/u;->d:I

    return-void
.end method


# virtual methods
.method public final e(ILandroid/os/Parcel;Landroid/os/Parcel;)Z
    .locals 8

    .line 1
    iget v0, p0, Lm0/u;->b:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const/4 p3, 0x1

    .line 7
    if-ne p1, p3, :cond_2

    .line 8
    .line 9
    sget-object p1, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 10
    .line 11
    invoke-static {p2, p1}, Lcom/google/android/gms/internal/play_billing/f;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Landroid/os/Bundle;

    .line 16
    .line 17
    invoke-static {p2}, Lcom/google/android/gms/internal/play_billing/f;->b(Landroid/os/Parcel;)V

    .line 18
    .line 19
    .line 20
    iget-object p2, p0, Lm0/u;->e:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast p2, LI1/q;

    .line 23
    .line 24
    iget v0, p0, Lm0/u;->d:I

    .line 25
    .line 26
    const/16 v1, 0xe

    .line 27
    .line 28
    iget-object v2, p0, Lm0/u;->c:Lb2/a;

    .line 29
    .line 30
    if-nez p1, :cond_0

    .line 31
    .line 32
    sget-object p1, Lm0/H;->i:Lm0/h;

    .line 33
    .line 34
    const/16 v3, 0x43

    .line 35
    .line 36
    invoke-static {v3, v1, p1}, Lm0/F;->b(IILm0/h;)Lcom/google/android/gms/internal/play_billing/S1;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-virtual {v2, v1, v0}, Lb2/a;->B(Lcom/google/android/gms/internal/play_billing/S1;I)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 44
    .line 45
    .line 46
    invoke-static {p1}, LM0/a;->s(Lm0/h;)Li2/l;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    iget-object p2, p2, LI1/q;->g:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast p2, Lg2/g;

    .line 53
    .line 54
    invoke-virtual {p2, p1}, Lg2/g;->a(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_0
    const-string v3, "BillingClient"

    .line 59
    .line 60
    invoke-static {v3, p1}, Lcom/google/android/gms/internal/play_billing/q0;->a(Ljava/lang/String;Landroid/os/Bundle;)I

    .line 61
    .line 62
    .line 63
    move-result v4

    .line 64
    invoke-static {v3, p1}, Lcom/google/android/gms/internal/play_billing/q0;->e(Ljava/lang/String;Landroid/os/Bundle;)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    invoke-static {p1, v4}, Lm0/H;->a(Ljava/lang/String;I)Lm0/h;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    if-eqz v4, :cond_1

    .line 73
    .line 74
    new-instance v5, Ljava/lang/StringBuilder;

    .line 75
    .line 76
    const-string v6, "isAlternativeBillingOnlyAvailableAsync() failed. Response code: "

    .line 77
    .line 78
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v4

    .line 88
    invoke-static {v3, v4}, Lcom/google/android/gms/internal/play_billing/q0;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    const/16 v3, 0x17

    .line 92
    .line 93
    invoke-static {v3, v1, p1}, Lm0/F;->b(IILm0/h;)Lcom/google/android/gms/internal/play_billing/S1;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    invoke-virtual {v2, v1, v0}, Lb2/a;->B(Lcom/google/android/gms/internal/play_billing/S1;I)V

    .line 98
    .line 99
    .line 100
    :cond_1
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 101
    .line 102
    .line 103
    invoke-static {p1}, LM0/a;->s(Lm0/h;)Li2/l;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    iget-object p2, p2, LI1/q;->g:Ljava/lang/Object;

    .line 108
    .line 109
    check-cast p2, Lg2/g;

    .line 110
    .line 111
    invoke-virtual {p2, p1}, Lg2/g;->a(Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    goto :goto_0

    .line 115
    :cond_2
    const/4 p3, 0x0

    .line 116
    :goto_0
    return p3

    .line 117
    :pswitch_0
    const/4 v0, 0x1

    .line 118
    if-ne p1, v0, :cond_7

    .line 119
    .line 120
    sget-object p1, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 121
    .line 122
    invoke-static {p2, p1}, Lcom/google/android/gms/internal/play_billing/f;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    check-cast p1, Landroid/os/Bundle;

    .line 127
    .line 128
    invoke-static {p2}, Lcom/google/android/gms/internal/play_billing/f;->b(Landroid/os/Parcel;)V

    .line 129
    .line 130
    .line 131
    iget p2, p0, Lm0/u;->d:I

    .line 132
    .line 133
    const/16 v1, 0xd

    .line 134
    .line 135
    iget-object v2, p0, Lm0/u;->c:Lb2/a;

    .line 136
    .line 137
    iget-object v3, p0, Lm0/u;->e:Ljava/lang/Object;

    .line 138
    .line 139
    check-cast v3, LI1/q;

    .line 140
    .line 141
    if-nez p1, :cond_3

    .line 142
    .line 143
    sget-object p1, Lm0/H;->i:Lm0/h;

    .line 144
    .line 145
    const/16 v4, 0x3f

    .line 146
    .line 147
    invoke-static {v4, v1, p1}, Lm0/F;->b(IILm0/h;)Lcom/google/android/gms/internal/play_billing/S1;

    .line 148
    .line 149
    .line 150
    move-result-object v1

    .line 151
    invoke-virtual {v2, v1, p2}, Lb2/a;->B(Lcom/google/android/gms/internal/play_billing/S1;I)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {v3, p1}, LI1/q;->e(Lm0/h;)V

    .line 155
    .line 156
    .line 157
    goto/16 :goto_1

    .line 158
    .line 159
    :cond_3
    const-string v4, "BillingClient"

    .line 160
    .line 161
    invoke-static {v4, p1}, Lcom/google/android/gms/internal/play_billing/q0;->a(Ljava/lang/String;Landroid/os/Bundle;)I

    .line 162
    .line 163
    .line 164
    move-result v5

    .line 165
    invoke-static {v4, p1}, Lcom/google/android/gms/internal/play_billing/q0;->e(Ljava/lang/String;Landroid/os/Bundle;)Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object v6

    .line 169
    invoke-static {}, Lm0/h;->a()Lm0/g;

    .line 170
    .line 171
    .line 172
    move-result-object v7

    .line 173
    iput v5, v7, Lm0/g;->a:I

    .line 174
    .line 175
    iput-object v6, v7, Lm0/g;->b:Ljava/lang/String;

    .line 176
    .line 177
    if-eqz v5, :cond_4

    .line 178
    .line 179
    new-instance p1, Ljava/lang/StringBuilder;

    .line 180
    .line 181
    const-string v6, "getBillingConfig() failed. Response code: "

    .line 182
    .line 183
    invoke-direct {p1, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 184
    .line 185
    .line 186
    invoke-virtual {p1, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 187
    .line 188
    .line 189
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object p1

    .line 193
    invoke-static {v4, p1}, Lcom/google/android/gms/internal/play_billing/q0;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 194
    .line 195
    .line 196
    invoke-virtual {v7}, Lm0/g;->a()Lm0/h;

    .line 197
    .line 198
    .line 199
    move-result-object p1

    .line 200
    const/16 v4, 0x17

    .line 201
    .line 202
    invoke-static {v4, v1, p1}, Lm0/F;->b(IILm0/h;)Lcom/google/android/gms/internal/play_billing/S1;

    .line 203
    .line 204
    .line 205
    move-result-object v1

    .line 206
    invoke-virtual {v2, v1, p2}, Lb2/a;->B(Lcom/google/android/gms/internal/play_billing/S1;I)V

    .line 207
    .line 208
    .line 209
    invoke-virtual {v3, p1}, LI1/q;->e(Lm0/h;)V

    .line 210
    .line 211
    .line 212
    goto :goto_1

    .line 213
    :cond_4
    const-string v5, "BILLING_CONFIG"

    .line 214
    .line 215
    invoke-virtual {p1, v5}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 216
    .line 217
    .line 218
    move-result v6

    .line 219
    if-nez v6, :cond_5

    .line 220
    .line 221
    const-string p1, "getBillingConfig() returned a bundle with neither an error nor a billing config response"

    .line 222
    .line 223
    invoke-static {v4, p1}, Lcom/google/android/gms/internal/play_billing/q0;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 224
    .line 225
    .line 226
    const/4 p1, 0x6

    .line 227
    iput p1, v7, Lm0/g;->a:I

    .line 228
    .line 229
    invoke-virtual {v7}, Lm0/g;->a()Lm0/h;

    .line 230
    .line 231
    .line 232
    move-result-object p1

    .line 233
    const/16 v4, 0x40

    .line 234
    .line 235
    invoke-static {v4, v1, p1}, Lm0/F;->b(IILm0/h;)Lcom/google/android/gms/internal/play_billing/S1;

    .line 236
    .line 237
    .line 238
    move-result-object v1

    .line 239
    invoke-virtual {v2, v1, p2}, Lb2/a;->B(Lcom/google/android/gms/internal/play_billing/S1;I)V

    .line 240
    .line 241
    .line 242
    invoke-virtual {v3, p1}, LI1/q;->e(Lm0/h;)V

    .line 243
    .line 244
    .line 245
    goto :goto_1

    .line 246
    :cond_5
    invoke-virtual {p1, v5}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 247
    .line 248
    .line 249
    move-result-object p1

    .line 250
    :try_start_0
    new-instance v5, Lorg/json/JSONObject;

    .line 251
    .line 252
    invoke-direct {v5, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 253
    .line 254
    .line 255
    const-string p1, "countryCode"

    .line 256
    .line 257
    invoke-virtual {v5, p1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 258
    .line 259
    .line 260
    move-result-object p1

    .line 261
    invoke-virtual {v7}, Lm0/g;->a()Lm0/h;

    .line 262
    .line 263
    .line 264
    move-result-object v5

    .line 265
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 266
    .line 267
    .line 268
    invoke-static {v5}, LM0/a;->s(Lm0/h;)Li2/l;

    .line 269
    .line 270
    .line 271
    move-result-object v5

    .line 272
    new-instance v6, Li2/i;

    .line 273
    .line 274
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 275
    .line 276
    .line 277
    iput-object v5, v6, Li2/i;->a:Li2/l;

    .line 278
    .line 279
    if-eqz p1, :cond_6

    .line 280
    .line 281
    iput-object p1, v6, Li2/i;->b:Ljava/lang/String;

    .line 282
    .line 283
    iget-object p1, v3, LI1/q;->g:Ljava/lang/Object;

    .line 284
    .line 285
    check-cast p1, Lg2/g;

    .line 286
    .line 287
    invoke-virtual {p1, v6}, Lg2/g;->a(Ljava/lang/Object;)V

    .line 288
    .line 289
    .line 290
    goto :goto_1

    .line 291
    :cond_6
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 292
    .line 293
    const-string v5, "Nonnull field \"countryCode\" is null."

    .line 294
    .line 295
    invoke-direct {p1, v5}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 296
    .line 297
    .line 298
    throw p1
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 299
    :catch_0
    move-exception p1

    .line 300
    const-string v5, "Got a JSON exception trying to decode BillingConfig. \n Exception: "

    .line 301
    .line 302
    invoke-static {v4, v5, p1}, Lcom/google/android/gms/internal/play_billing/q0;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 303
    .line 304
    .line 305
    sget-object p1, Lm0/H;->i:Lm0/h;

    .line 306
    .line 307
    const/16 v4, 0x41

    .line 308
    .line 309
    invoke-static {v4, v1, p1}, Lm0/F;->b(IILm0/h;)Lcom/google/android/gms/internal/play_billing/S1;

    .line 310
    .line 311
    .line 312
    move-result-object v1

    .line 313
    invoke-virtual {v2, v1, p2}, Lb2/a;->B(Lcom/google/android/gms/internal/play_billing/S1;I)V

    .line 314
    .line 315
    .line 316
    invoke-virtual {v3, p1}, LI1/q;->e(Lm0/h;)V

    .line 317
    .line 318
    .line 319
    :goto_1
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 320
    .line 321
    .line 322
    goto :goto_2

    .line 323
    :cond_7
    const/4 v0, 0x0

    .line 324
    :goto_2
    return v0

    .line 325
    :pswitch_1
    const/4 p3, 0x1

    .line 326
    if-ne p1, p3, :cond_b

    .line 327
    .line 328
    sget-object p1, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 329
    .line 330
    invoke-static {p2, p1}, Lcom/google/android/gms/internal/play_billing/f;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 331
    .line 332
    .line 333
    move-result-object p1

    .line 334
    check-cast p1, Landroid/os/Bundle;

    .line 335
    .line 336
    invoke-static {p2}, Lcom/google/android/gms/internal/play_billing/f;->b(Landroid/os/Parcel;)V

    .line 337
    .line 338
    .line 339
    iget p2, p0, Lm0/u;->d:I

    .line 340
    .line 341
    const/16 v0, 0xf

    .line 342
    .line 343
    iget-object v1, p0, Lm0/u;->c:Lb2/a;

    .line 344
    .line 345
    iget-object v2, p0, Lm0/u;->e:Ljava/lang/Object;

    .line 346
    .line 347
    check-cast v2, LI1/q;

    .line 348
    .line 349
    if-nez p1, :cond_8

    .line 350
    .line 351
    sget-object p1, Lm0/H;->i:Lm0/h;

    .line 352
    .line 353
    const/16 v3, 0x47

    .line 354
    .line 355
    invoke-static {v3, v0, p1}, Lm0/F;->b(IILm0/h;)Lcom/google/android/gms/internal/play_billing/S1;

    .line 356
    .line 357
    .line 358
    move-result-object v0

    .line 359
    invoke-virtual {v1, v0, p2}, Lb2/a;->B(Lcom/google/android/gms/internal/play_billing/S1;I)V

    .line 360
    .line 361
    .line 362
    invoke-virtual {v2, p1}, LI1/q;->d(Lm0/h;)V

    .line 363
    .line 364
    .line 365
    goto/16 :goto_3

    .line 366
    .line 367
    :cond_8
    const-string v3, "BillingClient"

    .line 368
    .line 369
    invoke-static {v3, p1}, Lcom/google/android/gms/internal/play_billing/q0;->a(Ljava/lang/String;Landroid/os/Bundle;)I

    .line 370
    .line 371
    .line 372
    move-result v4

    .line 373
    invoke-static {v3, p1}, Lcom/google/android/gms/internal/play_billing/q0;->e(Ljava/lang/String;Landroid/os/Bundle;)Ljava/lang/String;

    .line 374
    .line 375
    .line 376
    move-result-object v5

    .line 377
    invoke-static {v5, v4}, Lm0/H;->a(Ljava/lang/String;I)Lm0/h;

    .line 378
    .line 379
    .line 380
    move-result-object v5

    .line 381
    if-eqz v4, :cond_9

    .line 382
    .line 383
    new-instance p1, Ljava/lang/StringBuilder;

    .line 384
    .line 385
    const-string v6, "createAlternativeBillingOnlyReportingDetailsAsync() failed. Response code: "

    .line 386
    .line 387
    invoke-direct {p1, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 388
    .line 389
    .line 390
    invoke-virtual {p1, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 391
    .line 392
    .line 393
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 394
    .line 395
    .line 396
    move-result-object p1

    .line 397
    invoke-static {v3, p1}, Lcom/google/android/gms/internal/play_billing/q0;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 398
    .line 399
    .line 400
    const/16 p1, 0x17

    .line 401
    .line 402
    invoke-static {p1, v0, v5}, Lm0/F;->b(IILm0/h;)Lcom/google/android/gms/internal/play_billing/S1;

    .line 403
    .line 404
    .line 405
    move-result-object p1

    .line 406
    invoke-virtual {v1, p1, p2}, Lb2/a;->B(Lcom/google/android/gms/internal/play_billing/S1;I)V

    .line 407
    .line 408
    .line 409
    invoke-virtual {v2, v5}, LI1/q;->d(Lm0/h;)V

    .line 410
    .line 411
    .line 412
    goto :goto_3

    .line 413
    :cond_9
    const-string v4, "CREATE_ALTERNATIVE_BILLING_ONLY_REPORTING_DETAILS"

    .line 414
    .line 415
    invoke-virtual {p1, v4}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 416
    .line 417
    .line 418
    move-result-object p1

    .line 419
    :try_start_1
    new-instance v4, Lorg/json/JSONObject;

    .line 420
    .line 421
    invoke-direct {v4, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 422
    .line 423
    .line 424
    const-string p1, "externalTransactionToken"

    .line 425
    .line 426
    invoke-virtual {v4, p1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 427
    .line 428
    .line 429
    move-result-object p1
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_1

    .line 430
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 431
    .line 432
    .line 433
    invoke-static {v5}, LM0/a;->s(Lm0/h;)Li2/l;

    .line 434
    .line 435
    .line 436
    move-result-object p2

    .line 437
    new-instance v0, Li2/f;

    .line 438
    .line 439
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 440
    .line 441
    .line 442
    iput-object p2, v0, Li2/f;->a:Li2/l;

    .line 443
    .line 444
    if-eqz p1, :cond_a

    .line 445
    .line 446
    iput-object p1, v0, Li2/f;->b:Ljava/lang/String;

    .line 447
    .line 448
    iget-object p1, v2, LI1/q;->g:Ljava/lang/Object;

    .line 449
    .line 450
    check-cast p1, Lg2/g;

    .line 451
    .line 452
    invoke-virtual {p1, v0}, Lg2/g;->a(Ljava/lang/Object;)V

    .line 453
    .line 454
    .line 455
    goto :goto_3

    .line 456
    :cond_a
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 457
    .line 458
    const-string p2, "Nonnull field \"externalTransactionToken\" is null."

    .line 459
    .line 460
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 461
    .line 462
    .line 463
    throw p1

    .line 464
    :catch_1
    move-exception p1

    .line 465
    const-string v4, "Error when parsing invalid alternative billing only reporting details. \n Exception: "

    .line 466
    .line 467
    invoke-static {v3, v4, p1}, Lcom/google/android/gms/internal/play_billing/q0;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 468
    .line 469
    .line 470
    sget-object p1, Lm0/H;->i:Lm0/h;

    .line 471
    .line 472
    const/16 v3, 0x48

    .line 473
    .line 474
    invoke-static {v3, v0, p1}, Lm0/F;->b(IILm0/h;)Lcom/google/android/gms/internal/play_billing/S1;

    .line 475
    .line 476
    .line 477
    move-result-object v0

    .line 478
    invoke-virtual {v1, v0, p2}, Lb2/a;->B(Lcom/google/android/gms/internal/play_billing/S1;I)V

    .line 479
    .line 480
    .line 481
    invoke-virtual {v2, p1}, LI1/q;->d(Lm0/h;)V

    .line 482
    .line 483
    .line 484
    goto :goto_3

    .line 485
    :cond_b
    const/4 p3, 0x0

    .line 486
    :goto_3
    return p3

    .line 487
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
