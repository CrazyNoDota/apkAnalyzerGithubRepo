.class public final synthetic Lm0/p;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lm0/d;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lm0/d;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, Lm0/p;->a:I

    iput-object p1, p0, Lm0/p;->b:Lm0/d;

    iput-object p2, p0, Lm0/p;->c:Ljava/lang/Object;

    iput-object p3, p0, Lm0/p;->d:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private final a()Ljava/lang/Object;
    .locals 16

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget-object v2, v1, Lm0/p;->b:Lm0/d;

    .line 4
    .line 5
    iget-object v0, v1, Lm0/p;->c:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v0, Ljava/lang/String;

    .line 8
    .line 9
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    const-string v3, "Querying purchase history, item type: "

    .line 13
    .line 14
    const-string v4, "BillingClient"

    .line 15
    .line 16
    invoke-virtual {v3, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    invoke-static {v4, v3}, Lcom/google/android/gms/internal/play_billing/q0;->f(Ljava/lang/String;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    new-instance v3, Ljava/util/ArrayList;

    .line 24
    .line 25
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 26
    .line 27
    .line 28
    iget-boolean v4, v2, Lm0/d;->o:Z

    .line 29
    .line 30
    iget-boolean v5, v2, Lm0/d;->v:Z

    .line 31
    .line 32
    iget-object v6, v2, Lm0/d;->A:Lm0/i;

    .line 33
    .line 34
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    iget-object v6, v2, Lm0/d;->A:Lm0/i;

    .line 38
    .line 39
    iget-boolean v6, v6, Lm0/i;->a:Z

    .line 40
    .line 41
    iget-object v7, v2, Lm0/d;->E:Ljava/lang/Long;

    .line 42
    .line 43
    iget-object v8, v2, Lm0/d;->c:Ljava/lang/String;

    .line 44
    .line 45
    invoke-virtual {v7}, Ljava/lang/Long;->longValue()J

    .line 46
    .line 47
    .line 48
    move-result-wide v9

    .line 49
    move-object v7, v8

    .line 50
    move-wide v8, v9

    .line 51
    invoke-static/range {v4 .. v9}, Lcom/google/android/gms/internal/play_billing/q0;->c(ZZZLjava/lang/String;J)Landroid/os/Bundle;

    .line 52
    .line 53
    .line 54
    move-result-object v4

    .line 55
    const/4 v5, 0x0

    .line 56
    move-object v6, v5

    .line 57
    :goto_0
    iget-boolean v7, v2, Lm0/d;->m:Z

    .line 58
    .line 59
    if-nez v7, :cond_0

    .line 60
    .line 61
    const-string v0, "BillingClient"

    .line 62
    .line 63
    const-string v2, "getPurchaseHistory is not supported on current device"

    .line 64
    .line 65
    invoke-static {v0, v2}, Lcom/google/android/gms/internal/play_billing/q0;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    new-instance v0, Lm0/w;

    .line 69
    .line 70
    sget-object v2, Lm0/H;->o:Lm0/h;

    .line 71
    .line 72
    invoke-direct {v0, v2, v5}, Lm0/w;-><init>(Lm0/h;Ljava/util/ArrayList;)V

    .line 73
    .line 74
    .line 75
    goto/16 :goto_4

    .line 76
    .line 77
    :cond_0
    const/16 v7, 0x3b

    .line 78
    .line 79
    :try_start_0
    iget-object v8, v2, Lm0/d;->a:Ljava/lang/Object;

    .line 80
    .line 81
    monitor-enter v8
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 82
    :try_start_1
    iget-object v9, v2, Lm0/d;->h:Lcom/google/android/gms/internal/play_billing/d;

    .line 83
    .line 84
    monitor-exit v8
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 85
    if-nez v9, :cond_1

    .line 86
    .line 87
    :try_start_2
    sget-object v0, Lm0/H;->k:Lm0/h;

    .line 88
    .line 89
    const-string v3, "Service reset to null"

    .line 90
    .line 91
    const/16 v4, 0x77

    .line 92
    .line 93
    invoke-virtual {v2, v0, v4, v3, v5}, Lm0/d;->w(Lm0/h;ILjava/lang/String;Ljava/lang/Exception;)Lm0/w;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    goto/16 :goto_4

    .line 98
    .line 99
    :catch_0
    move-exception v0

    .line 100
    goto/16 :goto_2

    .line 101
    .line 102
    :catch_1
    move-exception v0

    .line 103
    goto/16 :goto_3

    .line 104
    .line 105
    :cond_1
    iget-object v8, v2, Lm0/d;->f:Landroid/content/Context;

    .line 106
    .line 107
    invoke-virtual {v8}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v8

    .line 111
    check-cast v9, Lcom/google/android/gms/internal/play_billing/b;

    .line 112
    .line 113
    invoke-virtual {v9, v8, v0, v6, v4}, Lcom/google/android/gms/internal/play_billing/b;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 114
    .line 115
    .line 116
    move-result-object v6
    :try_end_2
    .catch Landroid/os/DeadObjectException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 117
    const-string v7, "getPurchaseHistory()"

    .line 118
    .line 119
    invoke-static {v7, v6}, La/a;->H0(Ljava/lang/String;Landroid/os/Bundle;)Lm0/y;

    .line 120
    .line 121
    .line 122
    move-result-object v7

    .line 123
    iget-object v8, v7, Lm0/y;->b:Ljava/lang/Object;

    .line 124
    .line 125
    check-cast v8, Lm0/h;

    .line 126
    .line 127
    sget-object v9, Lm0/H;->j:Lm0/h;

    .line 128
    .line 129
    const/16 v10, 0xb

    .line 130
    .line 131
    if-eq v8, v9, :cond_2

    .line 132
    .line 133
    iget v0, v7, Lm0/y;->a:I

    .line 134
    .line 135
    invoke-virtual {v2, v0, v10, v8}, Lm0/d;->H(IILm0/h;)V

    .line 136
    .line 137
    .line 138
    new-instance v0, Lm0/w;

    .line 139
    .line 140
    invoke-direct {v0, v8, v5}, Lm0/w;-><init>(Lm0/h;Ljava/util/ArrayList;)V

    .line 141
    .line 142
    .line 143
    goto/16 :goto_4

    .line 144
    .line 145
    :cond_2
    const-string v7, "INAPP_PURCHASE_ITEM_LIST"

    .line 146
    .line 147
    invoke-virtual {v6, v7}, Landroid/os/Bundle;->getStringArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 148
    .line 149
    .line 150
    move-result-object v7

    .line 151
    const-string v8, "INAPP_PURCHASE_DATA_LIST"

    .line 152
    .line 153
    invoke-virtual {v6, v8}, Landroid/os/Bundle;->getStringArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 154
    .line 155
    .line 156
    move-result-object v8

    .line 157
    const-string v9, "INAPP_DATA_SIGNATURE_LIST"

    .line 158
    .line 159
    invoke-virtual {v6, v9}, Landroid/os/Bundle;->getStringArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 160
    .line 161
    .line 162
    move-result-object v9

    .line 163
    const/4 v11, 0x0

    .line 164
    move v12, v11

    .line 165
    :goto_1
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 166
    .line 167
    .line 168
    move-result v13

    .line 169
    if-ge v11, v13, :cond_4

    .line 170
    .line 171
    invoke-virtual {v8, v11}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    move-result-object v13

    .line 175
    check-cast v13, Ljava/lang/String;

    .line 176
    .line 177
    invoke-virtual {v9, v11}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 178
    .line 179
    .line 180
    move-result-object v14

    .line 181
    check-cast v14, Ljava/lang/String;

    .line 182
    .line 183
    invoke-virtual {v7, v11}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 184
    .line 185
    .line 186
    move-result-object v15

    .line 187
    check-cast v15, Ljava/lang/String;

    .line 188
    .line 189
    invoke-static {v15}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v15

    .line 193
    const-string v5, "Purchase record found for sku : "

    .line 194
    .line 195
    const-string v10, "BillingClient"

    .line 196
    .line 197
    invoke-virtual {v5, v15}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 198
    .line 199
    .line 200
    move-result-object v5

    .line 201
    invoke-static {v10, v5}, Lcom/google/android/gms/internal/play_billing/q0;->f(Ljava/lang/String;Ljava/lang/String;)V

    .line 202
    .line 203
    .line 204
    :try_start_3
    new-instance v5, Lcom/android/billingclient/api/PurchaseHistoryRecord;

    .line 205
    .line 206
    invoke-direct {v5, v13, v14}, Lcom/android/billingclient/api/PurchaseHistoryRecord;-><init>(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_3
    .catch Lorg/json/JSONException; {:try_start_3 .. :try_end_3} :catch_2

    .line 207
    .line 208
    .line 209
    iget-object v10, v5, Lcom/android/billingclient/api/PurchaseHistoryRecord;->c:Lorg/json/JSONObject;

    .line 210
    .line 211
    const-string v13, "purchaseToken"

    .line 212
    .line 213
    invoke-virtual {v10, v13}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 214
    .line 215
    .line 216
    move-result-object v13

    .line 217
    const-string v14, "token"

    .line 218
    .line 219
    invoke-virtual {v10, v14, v13}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    move-result-object v10

    .line 223
    invoke-static {v10}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 224
    .line 225
    .line 226
    move-result v10

    .line 227
    if-eqz v10, :cond_3

    .line 228
    .line 229
    const-string v10, "BillingClient"

    .line 230
    .line 231
    const-string v12, "BUG: empty/null token!"

    .line 232
    .line 233
    invoke-static {v10, v12}, Lcom/google/android/gms/internal/play_billing/q0;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 234
    .line 235
    .line 236
    const/4 v10, 0x1

    .line 237
    move v12, v10

    .line 238
    :cond_3
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 239
    .line 240
    .line 241
    add-int/lit8 v11, v11, 0x1

    .line 242
    .line 243
    const/4 v5, 0x0

    .line 244
    const/16 v10, 0xb

    .line 245
    .line 246
    goto :goto_1

    .line 247
    :catch_2
    move-exception v0

    .line 248
    const-string v3, "Got an exception trying to decode the purchase!"

    .line 249
    .line 250
    sget-object v4, Lm0/H;->i:Lm0/h;

    .line 251
    .line 252
    const/16 v5, 0x33

    .line 253
    .line 254
    invoke-virtual {v2, v4, v5, v3, v0}, Lm0/d;->w(Lm0/h;ILjava/lang/String;Ljava/lang/Exception;)Lm0/w;

    .line 255
    .line 256
    .line 257
    move-result-object v0

    .line 258
    goto :goto_4

    .line 259
    :cond_4
    if-eqz v12, :cond_5

    .line 260
    .line 261
    const/16 v5, 0x1a

    .line 262
    .line 263
    sget-object v7, Lm0/H;->i:Lm0/h;

    .line 264
    .line 265
    const/16 v8, 0xb

    .line 266
    .line 267
    invoke-virtual {v2, v5, v8, v7}, Lm0/d;->H(IILm0/h;)V

    .line 268
    .line 269
    .line 270
    :cond_5
    const-string v5, "INAPP_CONTINUATION_TOKEN"

    .line 271
    .line 272
    invoke-virtual {v6, v5}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 273
    .line 274
    .line 275
    move-result-object v6

    .line 276
    invoke-static {v6}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 277
    .line 278
    .line 279
    move-result-object v5

    .line 280
    const-string v7, "Continuation token: "

    .line 281
    .line 282
    const-string v8, "BillingClient"

    .line 283
    .line 284
    invoke-virtual {v7, v5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 285
    .line 286
    .line 287
    move-result-object v5

    .line 288
    invoke-static {v8, v5}, Lcom/google/android/gms/internal/play_billing/q0;->f(Ljava/lang/String;Ljava/lang/String;)V

    .line 289
    .line 290
    .line 291
    invoke-static {v6}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 292
    .line 293
    .line 294
    move-result v5

    .line 295
    if-eqz v5, :cond_6

    .line 296
    .line 297
    new-instance v0, Lm0/w;

    .line 298
    .line 299
    sget-object v2, Lm0/H;->j:Lm0/h;

    .line 300
    .line 301
    invoke-direct {v0, v2, v3}, Lm0/w;-><init>(Lm0/h;Ljava/util/ArrayList;)V

    .line 302
    .line 303
    .line 304
    goto :goto_4

    .line 305
    :cond_6
    const/4 v5, 0x0

    .line 306
    goto/16 :goto_0

    .line 307
    .line 308
    :catchall_0
    move-exception v0

    .line 309
    :try_start_4
    monitor-exit v8
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 310
    :try_start_5
    throw v0
    :try_end_5
    .catch Landroid/os/DeadObjectException; {:try_start_5 .. :try_end_5} :catch_1
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_0

    .line 311
    :goto_2
    const-string v3, "Got exception trying to get purchase history"

    .line 312
    .line 313
    sget-object v4, Lm0/H;->i:Lm0/h;

    .line 314
    .line 315
    invoke-virtual {v2, v4, v7, v3, v0}, Lm0/d;->w(Lm0/h;ILjava/lang/String;Ljava/lang/Exception;)Lm0/w;

    .line 316
    .line 317
    .line 318
    move-result-object v0

    .line 319
    goto :goto_4

    .line 320
    :goto_3
    const-string v3, "Got exception trying to get purchase history"

    .line 321
    .line 322
    sget-object v4, Lm0/H;->k:Lm0/h;

    .line 323
    .line 324
    invoke-virtual {v2, v4, v7, v3, v0}, Lm0/d;->w(Lm0/h;ILjava/lang/String;Ljava/lang/Exception;)Lm0/w;

    .line 325
    .line 326
    .line 327
    move-result-object v0

    .line 328
    :goto_4
    iget-object v2, v0, Lm0/w;->b:Lm0/h;

    .line 329
    .line 330
    iget-object v0, v0, Lm0/w;->a:Ljava/util/ArrayList;

    .line 331
    .line 332
    iget-object v3, v1, Lm0/p;->d:Ljava/lang/Object;

    .line 333
    .line 334
    check-cast v3, LI1/q;

    .line 335
    .line 336
    invoke-virtual {v3, v2, v0}, LI1/q;->g(Lm0/h;Ljava/util/ArrayList;)V

    .line 337
    .line 338
    .line 339
    const/4 v2, 0x0

    .line 340
    return-object v2
.end method

.method private final b()Ljava/lang/Object;
    .locals 6

    .line 1
    iget-object v0, p0, Lm0/p;->b:Lm0/d;

    .line 2
    .line 3
    iget-object v1, p0, Lm0/p;->c:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v1, Ljava/lang/String;

    .line 6
    .line 7
    iget-object v2, p0, Lm0/p;->d:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v2, Ljava/lang/String;

    .line 10
    .line 11
    const/4 v3, 0x5

    .line 12
    :try_start_0
    iget-object v4, v0, Lm0/d;->a:Ljava/lang/Object;

    .line 13
    .line 14
    monitor-enter v4
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 15
    :try_start_1
    iget-object v5, v0, Lm0/d;->h:Lcom/google/android/gms/internal/play_billing/d;

    .line 16
    .line 17
    monitor-exit v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 18
    if-nez v5, :cond_0

    .line 19
    .line 20
    :try_start_2
    sget-object v0, Lm0/H;->k:Lm0/h;

    .line 21
    .line 22
    const/16 v1, 0x77

    .line 23
    .line 24
    invoke-static {v0, v1}, Lcom/google/android/gms/internal/play_billing/q0;->i(Lm0/h;I)Landroid/os/Bundle;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    goto :goto_3

    .line 29
    :catch_0
    move-exception v0

    .line 30
    goto :goto_0

    .line 31
    :catch_1
    move-exception v0

    .line 32
    goto :goto_2

    .line 33
    :cond_0
    iget-object v0, v0, Lm0/d;->f:Landroid/content/Context;

    .line 34
    .line 35
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    check-cast v5, Lcom/google/android/gms/internal/play_billing/b;

    .line 40
    .line 41
    invoke-virtual {v5, v0, v1, v2}, Lcom/google/android/gms/internal/play_billing/b;->g(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;

    .line 42
    .line 43
    .line 44
    move-result-object v0
    :try_end_2
    .catch Landroid/os/DeadObjectException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 45
    goto :goto_3

    .line 46
    :catchall_0
    move-exception v0

    .line 47
    :try_start_3
    monitor-exit v4
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 48
    :try_start_4
    throw v0
    :try_end_4
    .catch Landroid/os/DeadObjectException; {:try_start_4 .. :try_end_4} :catch_1
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 49
    :goto_0
    sget-object v1, Lm0/H;->i:Lm0/h;

    .line 50
    .line 51
    invoke-static {v0}, Lm0/F;->a(Ljava/lang/Exception;)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-static {v1, v3}, Lcom/google/android/gms/internal/play_billing/q0;->i(Lm0/h;I)Landroid/os/Bundle;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    if-eqz v0, :cond_1

    .line 60
    .line 61
    const-string v2, "ADDITIONAL_LOG_DETAILS"

    .line 62
    .line 63
    invoke-virtual {v1, v2, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    :cond_1
    :goto_1
    move-object v0, v1

    .line 67
    goto :goto_3

    .line 68
    :goto_2
    sget-object v1, Lm0/H;->k:Lm0/h;

    .line 69
    .line 70
    invoke-static {v0}, Lm0/F;->a(Ljava/lang/Exception;)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    invoke-static {v1, v3}, Lcom/google/android/gms/internal/play_billing/q0;->i(Lm0/h;I)Landroid/os/Bundle;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    if-eqz v0, :cond_1

    .line 79
    .line 80
    const-string v2, "ADDITIONAL_LOG_DETAILS"

    .line 81
    .line 82
    invoke-virtual {v1, v2, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    goto :goto_1

    .line 86
    :goto_3
    return-object v0
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 23

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const/16 v0, 0x14

    .line 4
    .line 5
    const/16 v3, 0x77

    .line 6
    .line 7
    const/4 v4, 0x0

    .line 8
    const/4 v5, 0x1

    .line 9
    iget v6, v1, Lm0/p;->a:I

    .line 10
    .line 11
    packed-switch v6, :pswitch_data_0

    .line 12
    .line 13
    .line 14
    iget-object v2, v1, Lm0/p;->b:Lm0/d;

    .line 15
    .line 16
    iget-object v0, v1, Lm0/p;->c:Ljava/lang/Object;

    .line 17
    .line 18
    move-object v5, v0

    .line 19
    check-cast v5, LI1/q;

    .line 20
    .line 21
    iget-object v0, v1, Lm0/p;->d:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v0, Lm0/b;

    .line 24
    .line 25
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    .line 27
    .line 28
    const/16 v6, 0x1c

    .line 29
    .line 30
    :try_start_0
    iget-object v7, v2, Lm0/d;->a:Ljava/lang/Object;

    .line 31
    .line 32
    monitor-enter v7
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 33
    :try_start_1
    iget-object v8, v2, Lm0/d;->h:Lcom/google/android/gms/internal/play_billing/d;

    .line 34
    .line 35
    monitor-exit v7
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 36
    if-nez v8, :cond_0

    .line 37
    .line 38
    :try_start_2
    sget-object v0, Lm0/H;->k:Lm0/h;

    .line 39
    .line 40
    invoke-virtual {v2, v5, v0, v3, v4}, Lm0/d;->z(LI1/q;Lm0/h;ILjava/lang/Exception;)V

    .line 41
    .line 42
    .line 43
    goto :goto_2

    .line 44
    :catch_0
    move-exception v0

    .line 45
    goto :goto_0

    .line 46
    :catch_1
    move-exception v0

    .line 47
    goto :goto_1

    .line 48
    :cond_0
    iget-object v3, v2, Lm0/d;->f:Landroid/content/Context;

    .line 49
    .line 50
    invoke-virtual {v3}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    iget-object v0, v0, Lm0/b;->a:Ljava/lang/String;

    .line 55
    .line 56
    iget-object v7, v2, Lm0/d;->c:Ljava/lang/String;

    .line 57
    .line 58
    iget-object v9, v2, Lm0/d;->E:Ljava/lang/Long;

    .line 59
    .line 60
    invoke-virtual {v9}, Ljava/lang/Long;->longValue()J

    .line 61
    .line 62
    .line 63
    move-result-wide v9

    .line 64
    new-instance v11, Landroid/os/Bundle;

    .line 65
    .line 66
    invoke-direct {v11}, Landroid/os/Bundle;-><init>()V

    .line 67
    .line 68
    .line 69
    invoke-static {v11, v7, v9, v10}, Lcom/google/android/gms/internal/play_billing/q0;->b(Landroid/os/Bundle;Ljava/lang/String;J)V

    .line 70
    .line 71
    .line 72
    check-cast v8, Lcom/google/android/gms/internal/play_billing/b;

    .line 73
    .line 74
    invoke-virtual {v8, v3, v0, v11}, Lcom/google/android/gms/internal/play_billing/b;->e(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 75
    .line 76
    .line 77
    move-result-object v0
    :try_end_2
    .catch Landroid/os/DeadObjectException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 78
    const-string v2, "BillingClient"

    .line 79
    .line 80
    invoke-static {v2, v0}, Lcom/google/android/gms/internal/play_billing/q0;->a(Ljava/lang/String;Landroid/os/Bundle;)I

    .line 81
    .line 82
    .line 83
    move-result v2

    .line 84
    const-string v3, "BillingClient"

    .line 85
    .line 86
    invoke-static {v3, v0}, Lcom/google/android/gms/internal/play_billing/q0;->e(Ljava/lang/String;Landroid/os/Bundle;)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    invoke-static {v0, v2}, Lm0/H;->a(Ljava/lang/String;I)Lm0/h;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    invoke-static {v0}, LM0/a;->s(Lm0/h;)Li2/l;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    iget-object v2, v5, LI1/q;->g:Ljava/lang/Object;

    .line 99
    .line 100
    check-cast v2, Lg2/g;

    .line 101
    .line 102
    invoke-virtual {v2, v0}, Lg2/g;->a(Ljava/lang/Object;)V

    .line 103
    .line 104
    .line 105
    goto :goto_2

    .line 106
    :catchall_0
    move-exception v0

    .line 107
    :try_start_3
    monitor-exit v7
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 108
    :try_start_4
    throw v0
    :try_end_4
    .catch Landroid/os/DeadObjectException; {:try_start_4 .. :try_end_4} :catch_1
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 109
    :goto_0
    sget-object v3, Lm0/H;->i:Lm0/h;

    .line 110
    .line 111
    invoke-virtual {v2, v5, v3, v6, v0}, Lm0/d;->z(LI1/q;Lm0/h;ILjava/lang/Exception;)V

    .line 112
    .line 113
    .line 114
    goto :goto_2

    .line 115
    :goto_1
    sget-object v3, Lm0/H;->k:Lm0/h;

    .line 116
    .line 117
    invoke-virtual {v2, v5, v3, v6, v0}, Lm0/d;->z(LI1/q;Lm0/h;ILjava/lang/Exception;)V

    .line 118
    .line 119
    .line 120
    :goto_2
    return-object v4

    .line 121
    :pswitch_0
    invoke-direct/range {p0 .. p0}, Lm0/p;->b()Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    return-object v0

    .line 126
    :pswitch_1
    invoke-direct/range {p0 .. p0}, Lm0/p;->a()Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    return-object v0

    .line 131
    :pswitch_2
    iget-object v6, v1, Lm0/p;->b:Lm0/d;

    .line 132
    .line 133
    iget-object v0, v1, Lm0/p;->c:Ljava/lang/Object;

    .line 134
    .line 135
    check-cast v0, Ljava/lang/String;

    .line 136
    .line 137
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 138
    .line 139
    .line 140
    const-string v7, "Querying owned items, item type: "

    .line 141
    .line 142
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v8

    .line 146
    const-string v9, "BillingClient"

    .line 147
    .line 148
    invoke-virtual {v7, v8}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v7

    .line 152
    invoke-static {v9, v7}, Lcom/google/android/gms/internal/play_billing/q0;->f(Ljava/lang/String;Ljava/lang/String;)V

    .line 153
    .line 154
    .line 155
    new-instance v13, Ljava/util/ArrayList;

    .line 156
    .line 157
    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    .line 158
    .line 159
    .line 160
    iget-boolean v7, v6, Lm0/d;->o:Z

    .line 161
    .line 162
    iget-boolean v8, v6, Lm0/d;->v:Z

    .line 163
    .line 164
    iget-object v9, v6, Lm0/d;->A:Lm0/i;

    .line 165
    .line 166
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 167
    .line 168
    .line 169
    iget-object v9, v6, Lm0/d;->A:Lm0/i;

    .line 170
    .line 171
    iget-boolean v9, v9, Lm0/i;->a:Z

    .line 172
    .line 173
    iget-object v10, v6, Lm0/d;->E:Ljava/lang/Long;

    .line 174
    .line 175
    iget-object v11, v6, Lm0/d;->c:Ljava/lang/String;

    .line 176
    .line 177
    invoke-virtual {v10}, Ljava/lang/Long;->longValue()J

    .line 178
    .line 179
    .line 180
    move-result-wide v14

    .line 181
    move-object v10, v11

    .line 182
    move-wide v11, v14

    .line 183
    invoke-static/range {v7 .. v12}, Lcom/google/android/gms/internal/play_billing/q0;->c(ZZZLjava/lang/String;J)Landroid/os/Bundle;

    .line 184
    .line 185
    .line 186
    move-result-object v14

    .line 187
    move-object v11, v4

    .line 188
    :goto_3
    const/16 v15, 0x34

    .line 189
    .line 190
    :try_start_5
    iget-object v7, v6, Lm0/d;->a:Ljava/lang/Object;

    .line 191
    .line 192
    monitor-enter v7
    :try_end_5
    .catch Landroid/os/DeadObjectException; {:try_start_5 .. :try_end_5} :catch_3
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_2

    .line 193
    :try_start_6
    iget-object v8, v6, Lm0/d;->h:Lcom/google/android/gms/internal/play_billing/d;

    .line 194
    .line 195
    monitor-exit v7
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 196
    if-nez v8, :cond_1

    .line 197
    .line 198
    :try_start_7
    sget-object v0, Lm0/H;->k:Lm0/h;

    .line 199
    .line 200
    const-string v2, "Service has been reset to null"

    .line 201
    .line 202
    invoke-virtual {v6, v0, v3, v2, v4}, Lm0/d;->x(Lm0/h;ILjava/lang/String;Ljava/lang/Exception;)Lm0/w;

    .line 203
    .line 204
    .line 205
    move-result-object v0

    .line 206
    goto/16 :goto_9

    .line 207
    .line 208
    :catch_2
    move-exception v0

    .line 209
    goto/16 :goto_7

    .line 210
    .line 211
    :catch_3
    move-exception v0

    .line 212
    goto/16 :goto_8

    .line 213
    .line 214
    :cond_1
    iget-boolean v7, v6, Lm0/d;->o:Z

    .line 215
    .line 216
    const/16 v12, 0x9

    .line 217
    .line 218
    if-eqz v7, :cond_3

    .line 219
    .line 220
    iget-boolean v7, v6, Lm0/d;->v:Z

    .line 221
    .line 222
    if-eq v5, v7, :cond_2

    .line 223
    .line 224
    move v9, v12

    .line 225
    goto :goto_4

    .line 226
    :cond_2
    const/16 v7, 0x13

    .line 227
    .line 228
    move v9, v7

    .line 229
    :goto_4
    iget-object v7, v6, Lm0/d;->f:Landroid/content/Context;

    .line 230
    .line 231
    invoke-virtual {v7}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    move-result-object v10

    .line 235
    move-object v7, v8

    .line 236
    check-cast v7, Lcom/google/android/gms/internal/play_billing/b;

    .line 237
    .line 238
    move v8, v9

    .line 239
    move-object v9, v10

    .line 240
    move-object v10, v0

    .line 241
    move v3, v12

    .line 242
    move-object v12, v14

    .line 243
    invoke-virtual/range {v7 .. v12}, Lcom/google/android/gms/internal/play_billing/b;->k(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 244
    .line 245
    .line 246
    move-result-object v7

    .line 247
    goto :goto_5

    .line 248
    :cond_3
    move v3, v12

    .line 249
    iget-object v7, v6, Lm0/d;->f:Landroid/content/Context;

    .line 250
    .line 251
    invoke-virtual {v7}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 252
    .line 253
    .line 254
    move-result-object v7

    .line 255
    check-cast v8, Lcom/google/android/gms/internal/play_billing/b;

    .line 256
    .line 257
    invoke-virtual {v8, v7, v0, v11}, Lcom/google/android/gms/internal/play_billing/b;->j(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;

    .line 258
    .line 259
    .line 260
    move-result-object v7
    :try_end_7
    .catch Landroid/os/DeadObjectException; {:try_start_7 .. :try_end_7} :catch_3
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_2

    .line 261
    :goto_5
    const-string v8, "getPurchase()"

    .line 262
    .line 263
    invoke-static {v8, v7}, La/a;->H0(Ljava/lang/String;Landroid/os/Bundle;)Lm0/y;

    .line 264
    .line 265
    .line 266
    move-result-object v8

    .line 267
    iget-object v9, v8, Lm0/y;->b:Ljava/lang/Object;

    .line 268
    .line 269
    check-cast v9, Lm0/h;

    .line 270
    .line 271
    sget-object v10, Lm0/H;->j:Lm0/h;

    .line 272
    .line 273
    if-eq v9, v10, :cond_4

    .line 274
    .line 275
    iget v0, v8, Lm0/y;->a:I

    .line 276
    .line 277
    const-string v2, "Purchase bundle invalid"

    .line 278
    .line 279
    invoke-virtual {v6, v9, v0, v2, v4}, Lm0/d;->x(Lm0/h;ILjava/lang/String;Ljava/lang/Exception;)Lm0/w;

    .line 280
    .line 281
    .line 282
    move-result-object v0

    .line 283
    goto/16 :goto_9

    .line 284
    .line 285
    :cond_4
    const-string v8, "INAPP_PURCHASE_ITEM_LIST"

    .line 286
    .line 287
    invoke-virtual {v7, v8}, Landroid/os/Bundle;->getStringArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 288
    .line 289
    .line 290
    move-result-object v8

    .line 291
    const-string v9, "INAPP_PURCHASE_DATA_LIST"

    .line 292
    .line 293
    invoke-virtual {v7, v9}, Landroid/os/Bundle;->getStringArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 294
    .line 295
    .line 296
    move-result-object v9

    .line 297
    const-string v10, "INAPP_DATA_SIGNATURE_LIST"

    .line 298
    .line 299
    invoke-virtual {v7, v10}, Landroid/os/Bundle;->getStringArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 300
    .line 301
    .line 302
    move-result-object v10

    .line 303
    const/4 v11, 0x0

    .line 304
    const/4 v12, 0x0

    .line 305
    :goto_6
    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    .line 306
    .line 307
    .line 308
    move-result v15

    .line 309
    if-ge v11, v15, :cond_6

    .line 310
    .line 311
    invoke-virtual {v9, v11}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 312
    .line 313
    .line 314
    move-result-object v15

    .line 315
    check-cast v15, Ljava/lang/String;

    .line 316
    .line 317
    invoke-virtual {v10, v11}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 318
    .line 319
    .line 320
    move-result-object v16

    .line 321
    move-object/from16 v2, v16

    .line 322
    .line 323
    check-cast v2, Ljava/lang/String;

    .line 324
    .line 325
    invoke-virtual {v8, v11}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 326
    .line 327
    .line 328
    move-result-object v16

    .line 329
    check-cast v16, Ljava/lang/String;

    .line 330
    .line 331
    invoke-static/range {v16 .. v16}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 332
    .line 333
    .line 334
    move-result-object v4

    .line 335
    const-string v3, "Sku is owned: "

    .line 336
    .line 337
    const-string v5, "BillingClient"

    .line 338
    .line 339
    invoke-virtual {v3, v4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 340
    .line 341
    .line 342
    move-result-object v3

    .line 343
    invoke-static {v5, v3}, Lcom/google/android/gms/internal/play_billing/q0;->f(Ljava/lang/String;Ljava/lang/String;)V

    .line 344
    .line 345
    .line 346
    :try_start_8
    new-instance v3, Lcom/android/billingclient/api/Purchase;

    .line 347
    .line 348
    invoke-direct {v3, v15, v2}, Lcom/android/billingclient/api/Purchase;-><init>(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_8
    .catch Lorg/json/JSONException; {:try_start_8 .. :try_end_8} :catch_4

    .line 349
    .line 350
    .line 351
    iget-object v2, v3, Lcom/android/billingclient/api/Purchase;->c:Lorg/json/JSONObject;

    .line 352
    .line 353
    const-string v4, "purchaseToken"

    .line 354
    .line 355
    invoke-virtual {v2, v4}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 356
    .line 357
    .line 358
    move-result-object v4

    .line 359
    const-string v5, "token"

    .line 360
    .line 361
    invoke-virtual {v2, v5, v4}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 362
    .line 363
    .line 364
    move-result-object v2

    .line 365
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 366
    .line 367
    .line 368
    move-result v2

    .line 369
    if-eqz v2, :cond_5

    .line 370
    .line 371
    const-string v2, "BillingClient"

    .line 372
    .line 373
    const-string v4, "BUG: empty/null token!"

    .line 374
    .line 375
    invoke-static {v2, v4}, Lcom/google/android/gms/internal/play_billing/q0;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 376
    .line 377
    .line 378
    const/4 v12, 0x1

    .line 379
    :cond_5
    invoke-virtual {v13, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 380
    .line 381
    .line 382
    const/4 v2, 0x1

    .line 383
    add-int/2addr v11, v2

    .line 384
    move v5, v2

    .line 385
    const/16 v3, 0x9

    .line 386
    .line 387
    const/4 v4, 0x0

    .line 388
    goto :goto_6

    .line 389
    :catch_4
    move-exception v0

    .line 390
    const-string v2, "Got an exception trying to decode the purchase!"

    .line 391
    .line 392
    sget-object v3, Lm0/H;->i:Lm0/h;

    .line 393
    .line 394
    const/16 v4, 0x33

    .line 395
    .line 396
    invoke-virtual {v6, v3, v4, v2, v0}, Lm0/d;->x(Lm0/h;ILjava/lang/String;Ljava/lang/Exception;)Lm0/w;

    .line 397
    .line 398
    .line 399
    move-result-object v0

    .line 400
    goto :goto_9

    .line 401
    :cond_6
    if-eqz v12, :cond_7

    .line 402
    .line 403
    const/16 v2, 0x1a

    .line 404
    .line 405
    sget-object v3, Lm0/H;->i:Lm0/h;

    .line 406
    .line 407
    const/16 v4, 0x9

    .line 408
    .line 409
    invoke-virtual {v6, v2, v4, v3}, Lm0/d;->H(IILm0/h;)V

    .line 410
    .line 411
    .line 412
    :cond_7
    const-string v2, "INAPP_CONTINUATION_TOKEN"

    .line 413
    .line 414
    invoke-virtual {v7, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 415
    .line 416
    .line 417
    move-result-object v11

    .line 418
    invoke-static {v11}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 419
    .line 420
    .line 421
    move-result-object v2

    .line 422
    const-string v3, "Continuation token: "

    .line 423
    .line 424
    const-string v4, "BillingClient"

    .line 425
    .line 426
    invoke-virtual {v3, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 427
    .line 428
    .line 429
    move-result-object v2

    .line 430
    invoke-static {v4, v2}, Lcom/google/android/gms/internal/play_billing/q0;->f(Ljava/lang/String;Ljava/lang/String;)V

    .line 431
    .line 432
    .line 433
    invoke-static {v11}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 434
    .line 435
    .line 436
    move-result v2

    .line 437
    if-eqz v2, :cond_8

    .line 438
    .line 439
    new-instance v0, Lm0/w;

    .line 440
    .line 441
    sget-object v2, Lm0/H;->j:Lm0/h;

    .line 442
    .line 443
    invoke-direct {v0, v2, v13}, Lm0/w;-><init>(Lm0/h;Ljava/util/ArrayList;)V

    .line 444
    .line 445
    .line 446
    goto :goto_9

    .line 447
    :cond_8
    const/16 v3, 0x77

    .line 448
    .line 449
    const/4 v4, 0x0

    .line 450
    const/4 v5, 0x1

    .line 451
    goto/16 :goto_3

    .line 452
    .line 453
    :catchall_1
    move-exception v0

    .line 454
    :try_start_9
    monitor-exit v7
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_1

    .line 455
    :try_start_a
    throw v0
    :try_end_a
    .catch Landroid/os/DeadObjectException; {:try_start_a .. :try_end_a} :catch_3
    .catch Ljava/lang/Exception; {:try_start_a .. :try_end_a} :catch_2

    .line 456
    :goto_7
    const-string v2, "Got exception trying to get purchases try to reconnect"

    .line 457
    .line 458
    sget-object v3, Lm0/H;->i:Lm0/h;

    .line 459
    .line 460
    invoke-virtual {v6, v3, v15, v2, v0}, Lm0/d;->x(Lm0/h;ILjava/lang/String;Ljava/lang/Exception;)Lm0/w;

    .line 461
    .line 462
    .line 463
    move-result-object v0

    .line 464
    goto :goto_9

    .line 465
    :goto_8
    const-string v2, "Got exception trying to get purchases try to reconnect"

    .line 466
    .line 467
    sget-object v3, Lm0/H;->k:Lm0/h;

    .line 468
    .line 469
    invoke-virtual {v6, v3, v15, v2, v0}, Lm0/d;->x(Lm0/h;ILjava/lang/String;Ljava/lang/Exception;)Lm0/w;

    .line 470
    .line 471
    .line 472
    move-result-object v0

    .line 473
    :goto_9
    iget-object v2, v0, Lm0/w;->a:Ljava/util/ArrayList;

    .line 474
    .line 475
    if-eqz v2, :cond_9

    .line 476
    .line 477
    iget-object v3, v1, Lm0/p;->d:Ljava/lang/Object;

    .line 478
    .line 479
    check-cast v3, LI1/q;

    .line 480
    .line 481
    iget-object v0, v0, Lm0/w;->b:Lm0/h;

    .line 482
    .line 483
    invoke-virtual {v3, v0, v2}, LI1/q;->h(Lm0/h;Ljava/util/List;)V

    .line 484
    .line 485
    .line 486
    :goto_a
    const/4 v2, 0x0

    .line 487
    goto :goto_b

    .line 488
    :cond_9
    iget-object v2, v1, Lm0/p;->d:Ljava/lang/Object;

    .line 489
    .line 490
    check-cast v2, LI1/q;

    .line 491
    .line 492
    iget-object v0, v0, Lm0/w;->b:Lm0/h;

    .line 493
    .line 494
    sget-object v3, Lcom/google/android/gms/internal/play_billing/D;->g:Lcom/google/android/gms/internal/play_billing/A;

    .line 495
    .line 496
    sget-object v3, Lcom/google/android/gms/internal/play_billing/T;->j:Lcom/google/android/gms/internal/play_billing/T;

    .line 497
    .line 498
    invoke-virtual {v2, v0, v3}, LI1/q;->h(Lm0/h;Ljava/util/List;)V

    .line 499
    .line 500
    .line 501
    goto :goto_a

    .line 502
    :goto_b
    return-object v2

    .line 503
    :pswitch_3
    iget-object v2, v1, Lm0/p;->b:Lm0/d;

    .line 504
    .line 505
    iget-object v3, v1, Lm0/p;->c:Ljava/lang/Object;

    .line 506
    .line 507
    check-cast v3, Lb0/o;

    .line 508
    .line 509
    new-instance v4, Ljava/util/ArrayList;

    .line 510
    .line 511
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 512
    .line 513
    .line 514
    iget-object v5, v3, Lb0/o;->g:Ljava/lang/Object;

    .line 515
    .line 516
    check-cast v5, Lcom/google/android/gms/internal/play_billing/D;

    .line 517
    .line 518
    const/4 v6, 0x0

    .line 519
    invoke-interface {v5, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 520
    .line 521
    .line 522
    move-result-object v5

    .line 523
    check-cast v5, Lm0/n;

    .line 524
    .line 525
    iget-object v5, v5, Lm0/n;->b:Ljava/lang/String;

    .line 526
    .line 527
    iget-object v3, v3, Lb0/o;->g:Ljava/lang/Object;

    .line 528
    .line 529
    check-cast v3, Lcom/google/android/gms/internal/play_billing/D;

    .line 530
    .line 531
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 532
    .line 533
    .line 534
    move-result v12

    .line 535
    const/4 v6, 0x0

    .line 536
    :goto_c
    if-ge v6, v12, :cond_19

    .line 537
    .line 538
    add-int/lit8 v13, v6, 0x14

    .line 539
    .line 540
    if-le v13, v12, :cond_a

    .line 541
    .line 542
    move v7, v12

    .line 543
    goto :goto_d

    .line 544
    :cond_a
    move v7, v13

    .line 545
    :goto_d
    new-instance v8, Ljava/util/ArrayList;

    .line 546
    .line 547
    invoke-interface {v3, v6, v7}, Ljava/util/List;->subList(II)Ljava/util/List;

    .line 548
    .line 549
    .line 550
    move-result-object v6

    .line 551
    invoke-direct {v8, v6}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 552
    .line 553
    .line 554
    new-instance v6, Ljava/util/ArrayList;

    .line 555
    .line 556
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 557
    .line 558
    .line 559
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 560
    .line 561
    .line 562
    move-result v7

    .line 563
    const/4 v9, 0x0

    .line 564
    :goto_e
    if-ge v9, v7, :cond_b

    .line 565
    .line 566
    invoke-virtual {v8, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 567
    .line 568
    .line 569
    move-result-object v10

    .line 570
    check-cast v10, Lm0/n;

    .line 571
    .line 572
    iget-object v10, v10, Lm0/n;->a:Ljava/lang/String;

    .line 573
    .line 574
    invoke-virtual {v6, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 575
    .line 576
    .line 577
    const/4 v10, 0x1

    .line 578
    add-int/2addr v9, v10

    .line 579
    goto :goto_e

    .line 580
    :cond_b
    new-instance v10, Landroid/os/Bundle;

    .line 581
    .line 582
    invoke-direct {v10}, Landroid/os/Bundle;-><init>()V

    .line 583
    .line 584
    .line 585
    const-string v7, "ITEM_ID_LIST"

    .line 586
    .line 587
    invoke-virtual {v10, v7, v6}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 588
    .line 589
    .line 590
    iget-object v6, v2, Lm0/d;->c:Ljava/lang/String;

    .line 591
    .line 592
    const-string v7, "playBillingLibraryVersion"

    .line 593
    .line 594
    invoke-virtual {v10, v7, v6}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 595
    .line 596
    .line 597
    :try_start_b
    iget-object v6, v2, Lm0/d;->a:Ljava/lang/Object;

    .line 598
    .line 599
    monitor-enter v6
    :try_end_b
    .catch Landroid/os/DeadObjectException; {:try_start_b .. :try_end_b} :catch_6
    .catch Ljava/lang/Exception; {:try_start_b .. :try_end_b} :catch_5

    .line 600
    :try_start_c
    iget-object v7, v2, Lm0/d;->h:Lcom/google/android/gms/internal/play_billing/d;

    .line 601
    .line 602
    monitor-exit v6
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_2

    .line 603
    if-nez v7, :cond_c

    .line 604
    .line 605
    :try_start_d
    sget-object v0, Lm0/H;->k:Lm0/h;

    .line 606
    .line 607
    const-string v3, "Service has been reset to null."

    .line 608
    .line 609
    const/4 v4, 0x0

    .line 610
    const/16 v15, 0x77

    .line 611
    .line 612
    invoke-virtual {v2, v0, v15, v3, v4}, Lm0/d;->v(Lm0/h;ILjava/lang/String;Ljava/lang/Exception;)LE1/b;

    .line 613
    .line 614
    .line 615
    move-result-object v0

    .line 616
    goto/16 :goto_15

    .line 617
    .line 618
    :catch_5
    move-exception v0

    .line 619
    goto/16 :goto_13

    .line 620
    .line 621
    :catch_6
    move-exception v0

    .line 622
    const/16 v5, 0x2b

    .line 623
    .line 624
    goto/16 :goto_14

    .line 625
    .line 626
    :cond_c
    const/16 v15, 0x77

    .line 627
    .line 628
    iget-boolean v6, v2, Lm0/d;->w:Z

    .line 629
    .line 630
    const/4 v9, 0x1

    .line 631
    if-eq v9, v6, :cond_d

    .line 632
    .line 633
    const/16 v6, 0x11

    .line 634
    .line 635
    move v9, v6

    .line 636
    goto :goto_f

    .line 637
    :cond_d
    move v9, v0

    .line 638
    :goto_f
    iget-object v6, v2, Lm0/d;->f:Landroid/content/Context;

    .line 639
    .line 640
    invoke-virtual {v6}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 641
    .line 642
    .line 643
    move-result-object v11

    .line 644
    iget-boolean v6, v2, Lm0/d;->v:Z

    .line 645
    .line 646
    if-eqz v6, :cond_e

    .line 647
    .line 648
    iget-object v6, v2, Lm0/d;->A:Lm0/i;

    .line 649
    .line 650
    iget-boolean v6, v6, Lm0/i;->a:Z

    .line 651
    .line 652
    if-eqz v6, :cond_e

    .line 653
    .line 654
    const/4 v6, 0x1

    .line 655
    goto :goto_10

    .line 656
    :cond_e
    const/4 v6, 0x0

    .line 657
    :goto_10
    iget-object v0, v2, Lm0/d;->c:Ljava/lang/String;

    .line 658
    .line 659
    invoke-virtual {v2}, Lm0/d;->o()V

    .line 660
    .line 661
    .line 662
    invoke-virtual {v2}, Lm0/d;->o()V

    .line 663
    .line 664
    .line 665
    invoke-virtual {v2}, Lm0/d;->o()V

    .line 666
    .line 667
    .line 668
    invoke-virtual {v2}, Lm0/d;->o()V

    .line 669
    .line 670
    .line 671
    iget-object v15, v2, Lm0/d;->E:Ljava/lang/Long;

    .line 672
    .line 673
    invoke-virtual {v15}, Ljava/lang/Long;->longValue()J

    .line 674
    .line 675
    .line 676
    move-result-wide v14

    .line 677
    move-object/from16 v18, v3

    .line 678
    .line 679
    new-instance v3, Landroid/os/Bundle;

    .line 680
    .line 681
    invoke-direct {v3}, Landroid/os/Bundle;-><init>()V

    .line 682
    .line 683
    .line 684
    invoke-static {v3, v0, v14, v15}, Lcom/google/android/gms/internal/play_billing/q0;->b(Landroid/os/Bundle;Ljava/lang/String;J)V

    .line 685
    .line 686
    .line 687
    const-string v0, "enablePendingPurchases"

    .line 688
    .line 689
    const/4 v14, 0x1

    .line 690
    invoke-virtual {v3, v0, v14}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 691
    .line 692
    .line 693
    const-string v0, "SKU_DETAILS_RESPONSE_FORMAT"

    .line 694
    .line 695
    const-string v15, "PRODUCT_DETAILS"

    .line 696
    .line 697
    invoke-virtual {v3, v0, v15}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 698
    .line 699
    .line 700
    if-eqz v6, :cond_f

    .line 701
    .line 702
    const-string v0, "enablePendingPurchaseForSubscriptions"

    .line 703
    .line 704
    invoke-virtual {v3, v0, v14}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 705
    .line 706
    .line 707
    :cond_f
    new-instance v0, Ljava/util/ArrayList;

    .line 708
    .line 709
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 710
    .line 711
    .line 712
    new-instance v6, Ljava/util/ArrayList;

    .line 713
    .line 714
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 715
    .line 716
    .line 717
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 718
    .line 719
    .line 720
    move-result v14

    .line 721
    const/4 v15, 0x0

    .line 722
    const/16 v19, 0x0

    .line 723
    .line 724
    :goto_11
    if-ge v15, v14, :cond_11

    .line 725
    .line 726
    invoke-virtual {v8, v15}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 727
    .line 728
    .line 729
    move-result-object v20

    .line 730
    move-object/from16 v21, v8

    .line 731
    .line 732
    move-object/from16 v8, v20

    .line 733
    .line 734
    check-cast v8, Lm0/n;

    .line 735
    .line 736
    move/from16 v20, v12

    .line 737
    .line 738
    const/4 v12, 0x0

    .line 739
    invoke-virtual {v0, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 740
    .line 741
    .line 742
    invoke-static {v12}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 743
    .line 744
    .line 745
    move-result v22

    .line 746
    const/4 v12, 0x1

    .line 747
    xor-int/lit8 v17, v22, 0x1

    .line 748
    .line 749
    or-int v19, v19, v17

    .line 750
    .line 751
    iget-object v8, v8, Lm0/n;->b:Ljava/lang/String;

    .line 752
    .line 753
    const-string v12, "first_party"

    .line 754
    .line 755
    invoke-virtual {v8, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 756
    .line 757
    .line 758
    move-result v8

    .line 759
    if-nez v8, :cond_10

    .line 760
    .line 761
    const/4 v8, 0x1

    .line 762
    add-int/2addr v15, v8

    .line 763
    move/from16 v12, v20

    .line 764
    .line 765
    move-object/from16 v8, v21

    .line 766
    .line 767
    goto :goto_11

    .line 768
    :cond_10
    const-string v0, "Serialized DocId is required for constructing ExtraParams to query ProductDetails for all first party products."

    .line 769
    .line 770
    new-instance v3, Ljava/lang/NullPointerException;

    .line 771
    .line 772
    invoke-direct {v3, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 773
    .line 774
    .line 775
    throw v3

    .line 776
    :cond_11
    move/from16 v20, v12

    .line 777
    .line 778
    if-eqz v19, :cond_12

    .line 779
    .line 780
    const-string v8, "SKU_OFFER_ID_TOKEN_LIST"

    .line 781
    .line 782
    invoke-virtual {v3, v8, v0}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 783
    .line 784
    .line 785
    :cond_12
    invoke-virtual {v6}, Ljava/util/ArrayList;->isEmpty()Z

    .line 786
    .line 787
    .line 788
    move-result v0

    .line 789
    if-nez v0, :cond_13

    .line 790
    .line 791
    const-string v0, "SKU_SERIALIZED_DOCID_LIST"

    .line 792
    .line 793
    invoke-virtual {v3, v0, v6}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 794
    .line 795
    .line 796
    :cond_13
    move-object v6, v7

    .line 797
    check-cast v6, Lcom/google/android/gms/internal/play_billing/b;

    .line 798
    .line 799
    move v7, v9

    .line 800
    move-object v8, v11

    .line 801
    move-object v9, v5

    .line 802
    move-object v11, v3

    .line 803
    invoke-virtual/range {v6 .. v11}, Lcom/google/android/gms/internal/play_billing/b;->l(ILjava/lang/String;Ljava/lang/String;Landroid/os/Bundle;Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 804
    .line 805
    .line 806
    move-result-object v0
    :try_end_d
    .catch Landroid/os/DeadObjectException; {:try_start_d .. :try_end_d} :catch_6
    .catch Ljava/lang/Exception; {:try_start_d .. :try_end_d} :catch_5

    .line 807
    if-nez v0, :cond_14

    .line 808
    .line 809
    const-string v0, "queryProductDetailsAsync got empty product details response."

    .line 810
    .line 811
    sget-object v3, Lm0/H;->A:Lm0/h;

    .line 812
    .line 813
    const/16 v4, 0x2c

    .line 814
    .line 815
    const/4 v5, 0x0

    .line 816
    invoke-virtual {v2, v3, v4, v0, v5}, Lm0/d;->v(Lm0/h;ILjava/lang/String;Ljava/lang/Exception;)LE1/b;

    .line 817
    .line 818
    .line 819
    move-result-object v0

    .line 820
    goto/16 :goto_15

    .line 821
    .line 822
    :cond_14
    const-string v3, "DETAILS_LIST"

    .line 823
    .line 824
    invoke-virtual {v0, v3}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 825
    .line 826
    .line 827
    move-result v3

    .line 828
    const/4 v6, 0x6

    .line 829
    if-nez v3, :cond_16

    .line 830
    .line 831
    const-string v3, "BillingClient"

    .line 832
    .line 833
    invoke-static {v3, v0}, Lcom/google/android/gms/internal/play_billing/q0;->a(Ljava/lang/String;Landroid/os/Bundle;)I

    .line 834
    .line 835
    .line 836
    move-result v3

    .line 837
    const-string v4, "BillingClient"

    .line 838
    .line 839
    invoke-static {v4, v0}, Lcom/google/android/gms/internal/play_billing/q0;->e(Ljava/lang/String;Landroid/os/Bundle;)Ljava/lang/String;

    .line 840
    .line 841
    .line 842
    move-result-object v0

    .line 843
    if-eqz v3, :cond_15

    .line 844
    .line 845
    invoke-static {v0, v3}, Lm0/H;->a(Ljava/lang/String;I)Lm0/h;

    .line 846
    .line 847
    .line 848
    move-result-object v0

    .line 849
    const-string v4, "getSkuDetails() failed for queryProductDetailsAsync. Response code: "

    .line 850
    .line 851
    invoke-static {v4, v3}, LA2/h;->j(Ljava/lang/String;I)Ljava/lang/String;

    .line 852
    .line 853
    .line 854
    move-result-object v3

    .line 855
    const/16 v4, 0x17

    .line 856
    .line 857
    const/4 v5, 0x0

    .line 858
    invoke-virtual {v2, v0, v4, v3, v5}, Lm0/d;->v(Lm0/h;ILjava/lang/String;Ljava/lang/Exception;)LE1/b;

    .line 859
    .line 860
    .line 861
    move-result-object v0

    .line 862
    goto/16 :goto_15

    .line 863
    .line 864
    :cond_15
    const/4 v5, 0x0

    .line 865
    invoke-static {v0, v6}, Lm0/H;->a(Ljava/lang/String;I)Lm0/h;

    .line 866
    .line 867
    .line 868
    move-result-object v0

    .line 869
    const/16 v3, 0x2d

    .line 870
    .line 871
    const-string v4, "getSkuDetails() returned a bundle with neither an error nor a product detail list for queryProductDetailsAsync."

    .line 872
    .line 873
    invoke-virtual {v2, v0, v3, v4, v5}, Lm0/d;->v(Lm0/h;ILjava/lang/String;Ljava/lang/Exception;)LE1/b;

    .line 874
    .line 875
    .line 876
    move-result-object v0

    .line 877
    goto/16 :goto_15

    .line 878
    .line 879
    :cond_16
    const-string v3, "DETAILS_LIST"

    .line 880
    .line 881
    invoke-virtual {v0, v3}, Landroid/os/Bundle;->getStringArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 882
    .line 883
    .line 884
    move-result-object v0

    .line 885
    if-eqz v0, :cond_18

    .line 886
    .line 887
    const/4 v3, 0x0

    .line 888
    :goto_12
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 889
    .line 890
    .line 891
    move-result v7

    .line 892
    if-ge v3, v7, :cond_17

    .line 893
    .line 894
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 895
    .line 896
    .line 897
    move-result-object v7

    .line 898
    check-cast v7, Ljava/lang/String;

    .line 899
    .line 900
    :try_start_e
    new-instance v8, Lm0/m;

    .line 901
    .line 902
    invoke-direct {v8, v7}, Lm0/m;-><init>(Ljava/lang/String;)V
    :try_end_e
    .catch Lorg/json/JSONException; {:try_start_e .. :try_end_e} :catch_7

    .line 903
    .line 904
    .line 905
    invoke-virtual {v8}, Lm0/m;->toString()Ljava/lang/String;

    .line 906
    .line 907
    .line 908
    move-result-object v7

    .line 909
    const-string v9, "Got product details: "

    .line 910
    .line 911
    invoke-virtual {v9, v7}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 912
    .line 913
    .line 914
    move-result-object v7

    .line 915
    const-string v9, "BillingClient"

    .line 916
    .line 917
    invoke-static {v9, v7}, Lcom/google/android/gms/internal/play_billing/q0;->f(Ljava/lang/String;Ljava/lang/String;)V

    .line 918
    .line 919
    .line 920
    invoke-virtual {v4, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 921
    .line 922
    .line 923
    const/4 v7, 0x1

    .line 924
    add-int/2addr v3, v7

    .line 925
    goto :goto_12

    .line 926
    :catch_7
    move-exception v0

    .line 927
    const-string v3, "Error trying to decode SkuDetails."

    .line 928
    .line 929
    invoke-static {v3, v6}, Lm0/H;->a(Ljava/lang/String;I)Lm0/h;

    .line 930
    .line 931
    .line 932
    move-result-object v3

    .line 933
    const/16 v4, 0x2f

    .line 934
    .line 935
    const-string v5, "Got a JSON exception trying to decode ProductDetails. \n Exception: "

    .line 936
    .line 937
    invoke-virtual {v2, v3, v4, v5, v0}, Lm0/d;->v(Lm0/h;ILjava/lang/String;Ljava/lang/Exception;)LE1/b;

    .line 938
    .line 939
    .line 940
    move-result-object v0

    .line 941
    goto :goto_15

    .line 942
    :cond_17
    move v6, v13

    .line 943
    move-object/from16 v3, v18

    .line 944
    .line 945
    move/from16 v12, v20

    .line 946
    .line 947
    const/16 v0, 0x14

    .line 948
    .line 949
    goto/16 :goto_c

    .line 950
    .line 951
    :cond_18
    const-string v0, "queryProductDetailsAsync got null response list"

    .line 952
    .line 953
    sget-object v3, Lm0/H;->A:Lm0/h;

    .line 954
    .line 955
    const/16 v4, 0x2e

    .line 956
    .line 957
    const/4 v5, 0x0

    .line 958
    invoke-virtual {v2, v3, v4, v0, v5}, Lm0/d;->v(Lm0/h;ILjava/lang/String;Ljava/lang/Exception;)LE1/b;

    .line 959
    .line 960
    .line 961
    move-result-object v0

    .line 962
    goto :goto_15

    .line 963
    :catchall_2
    move-exception v0

    .line 964
    :try_start_f
    monitor-exit v6
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_2

    .line 965
    :try_start_10
    throw v0
    :try_end_10
    .catch Landroid/os/DeadObjectException; {:try_start_10 .. :try_end_10} :catch_6
    .catch Ljava/lang/Exception; {:try_start_10 .. :try_end_10} :catch_5

    .line 966
    :goto_13
    const-string v3, "queryProductDetailsAsync got a remote exception (try to reconnect)."

    .line 967
    .line 968
    sget-object v4, Lm0/H;->i:Lm0/h;

    .line 969
    .line 970
    const/16 v5, 0x2b

    .line 971
    .line 972
    invoke-virtual {v2, v4, v5, v3, v0}, Lm0/d;->v(Lm0/h;ILjava/lang/String;Ljava/lang/Exception;)LE1/b;

    .line 973
    .line 974
    .line 975
    move-result-object v0

    .line 976
    goto :goto_15

    .line 977
    :goto_14
    const-string v3, "queryProductDetailsAsync got a remote exception (try to reconnect)."

    .line 978
    .line 979
    sget-object v4, Lm0/H;->k:Lm0/h;

    .line 980
    .line 981
    invoke-virtual {v2, v4, v5, v3, v0}, Lm0/d;->v(Lm0/h;ILjava/lang/String;Ljava/lang/Exception;)LE1/b;

    .line 982
    .line 983
    .line 984
    move-result-object v0

    .line 985
    goto :goto_15

    .line 986
    :cond_19
    const-string v0, ""

    .line 987
    .line 988
    new-instance v2, LE1/b;

    .line 989
    .line 990
    const/4 v3, 0x0

    .line 991
    invoke-direct {v2, v3, v0, v4}, LE1/b;-><init>(ILjava/lang/String;Ljava/util/ArrayList;)V

    .line 992
    .line 993
    .line 994
    move-object v0, v2

    .line 995
    :goto_15
    iget v2, v0, LE1/b;->a:I

    .line 996
    .line 997
    iget-object v3, v0, LE1/b;->b:Ljava/lang/Object;

    .line 998
    .line 999
    check-cast v3, Ljava/lang/String;

    .line 1000
    .line 1001
    invoke-static {v3, v2}, Lm0/H;->a(Ljava/lang/String;I)Lm0/h;

    .line 1002
    .line 1003
    .line 1004
    move-result-object v2

    .line 1005
    iget-object v0, v0, LE1/b;->c:Ljava/lang/Object;

    .line 1006
    .line 1007
    check-cast v0, Ljava/util/ArrayList;

    .line 1008
    .line 1009
    iget-object v3, v1, Lm0/p;->d:Ljava/lang/Object;

    .line 1010
    .line 1011
    check-cast v3, LI1/g;

    .line 1012
    .line 1013
    invoke-virtual {v3, v2, v0}, LI1/g;->a(Lm0/h;Ljava/util/ArrayList;)V

    .line 1014
    .line 1015
    .line 1016
    const/4 v2, 0x0

    .line 1017
    return-object v2

    .line 1018
    :pswitch_4
    iget-object v2, v1, Lm0/p;->b:Lm0/d;

    .line 1019
    .line 1020
    iget-object v0, v1, Lm0/p;->c:Ljava/lang/Object;

    .line 1021
    .line 1022
    check-cast v0, LN2/w;

    .line 1023
    .line 1024
    iget-object v3, v1, Lm0/p;->d:Ljava/lang/Object;

    .line 1025
    .line 1026
    move-object v9, v3

    .line 1027
    check-cast v9, LI1/q;

    .line 1028
    .line 1029
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1030
    .line 1031
    .line 1032
    const-string v3, "Error consuming purchase with token. Response code: "

    .line 1033
    .line 1034
    const-string v4, "Consuming purchase with token: "

    .line 1035
    .line 1036
    iget-object v0, v0, LN2/w;->b:Ljava/lang/String;

    .line 1037
    .line 1038
    :try_start_11
    const-string v5, "BillingClient"

    .line 1039
    .line 1040
    new-instance v6, Ljava/lang/StringBuilder;

    .line 1041
    .line 1042
    invoke-direct {v6, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1043
    .line 1044
    .line 1045
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1046
    .line 1047
    .line 1048
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1049
    .line 1050
    .line 1051
    move-result-object v4

    .line 1052
    invoke-static {v5, v4}, Lcom/google/android/gms/internal/play_billing/q0;->f(Ljava/lang/String;Ljava/lang/String;)V

    .line 1053
    .line 1054
    .line 1055
    iget-object v4, v2, Lm0/d;->a:Ljava/lang/Object;

    .line 1056
    .line 1057
    monitor-enter v4
    :try_end_11
    .catch Landroid/os/DeadObjectException; {:try_start_11 .. :try_end_11} :catch_9
    .catch Ljava/lang/Exception; {:try_start_11 .. :try_end_11} :catch_8

    .line 1058
    :try_start_12
    iget-object v5, v2, Lm0/d;->h:Lcom/google/android/gms/internal/play_billing/d;

    .line 1059
    .line 1060
    monitor-exit v4
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_3

    .line 1061
    if-nez v5, :cond_1a

    .line 1062
    .line 1063
    :try_start_13
    sget-object v5, Lm0/H;->k:Lm0/h;

    .line 1064
    .line 1065
    const-string v7, "Service has been reset to null."

    .line 1066
    .line 1067
    const/4 v8, 0x0

    .line 1068
    const/16 v6, 0x77

    .line 1069
    .line 1070
    move-object v3, v2

    .line 1071
    move-object v4, v9

    .line 1072
    invoke-virtual/range {v3 .. v8}, Lm0/d;->B(LI1/q;Lm0/h;ILjava/lang/String;Ljava/lang/Exception;)V

    .line 1073
    .line 1074
    .line 1075
    :goto_16
    const/4 v2, 0x0

    .line 1076
    goto/16 :goto_1a

    .line 1077
    .line 1078
    :catch_8
    move-exception v0

    .line 1079
    move-object v8, v0

    .line 1080
    goto/16 :goto_18

    .line 1081
    .line 1082
    :catch_9
    move-exception v0

    .line 1083
    move-object v8, v0

    .line 1084
    goto/16 :goto_19

    .line 1085
    .line 1086
    :cond_1a
    iget-boolean v4, v2, Lm0/d;->o:Z

    .line 1087
    .line 1088
    if-eqz v4, :cond_1c

    .line 1089
    .line 1090
    iget-object v4, v2, Lm0/d;->f:Landroid/content/Context;

    .line 1091
    .line 1092
    invoke-virtual {v4}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 1093
    .line 1094
    .line 1095
    move-result-object v4

    .line 1096
    iget-boolean v6, v2, Lm0/d;->o:Z

    .line 1097
    .line 1098
    iget-object v7, v2, Lm0/d;->c:Ljava/lang/String;

    .line 1099
    .line 1100
    iget-object v8, v2, Lm0/d;->E:Ljava/lang/Long;

    .line 1101
    .line 1102
    invoke-virtual {v8}, Ljava/lang/Long;->longValue()J

    .line 1103
    .line 1104
    .line 1105
    move-result-wide v10

    .line 1106
    new-instance v8, Landroid/os/Bundle;

    .line 1107
    .line 1108
    invoke-direct {v8}, Landroid/os/Bundle;-><init>()V

    .line 1109
    .line 1110
    .line 1111
    if-eqz v6, :cond_1b

    .line 1112
    .line 1113
    invoke-static {v8, v7, v10, v11}, Lcom/google/android/gms/internal/play_billing/q0;->b(Landroid/os/Bundle;Ljava/lang/String;J)V

    .line 1114
    .line 1115
    .line 1116
    :cond_1b
    check-cast v5, Lcom/google/android/gms/internal/play_billing/b;

    .line 1117
    .line 1118
    invoke-virtual {v5, v4, v0, v8}, Lcom/google/android/gms/internal/play_billing/b;->f(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 1119
    .line 1120
    .line 1121
    move-result-object v0

    .line 1122
    const-string v4, "RESPONSE_CODE"

    .line 1123
    .line 1124
    invoke-virtual {v0, v4}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 1125
    .line 1126
    .line 1127
    move-result v4

    .line 1128
    const-string v5, "BillingClient"

    .line 1129
    .line 1130
    invoke-static {v5, v0}, Lcom/google/android/gms/internal/play_billing/q0;->e(Ljava/lang/String;Landroid/os/Bundle;)Ljava/lang/String;

    .line 1131
    .line 1132
    .line 1133
    move-result-object v0

    .line 1134
    goto :goto_17

    .line 1135
    :cond_1c
    iget-object v4, v2, Lm0/d;->f:Landroid/content/Context;

    .line 1136
    .line 1137
    invoke-virtual {v4}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 1138
    .line 1139
    .line 1140
    move-result-object v4

    .line 1141
    check-cast v5, Lcom/google/android/gms/internal/play_billing/b;

    .line 1142
    .line 1143
    invoke-virtual {v5}, Lcom/google/android/gms/internal/play_billing/e;->a()Landroid/os/Parcel;

    .line 1144
    .line 1145
    .line 1146
    move-result-object v6

    .line 1147
    const/4 v7, 0x3

    .line 1148
    invoke-virtual {v6, v7}, Landroid/os/Parcel;->writeInt(I)V

    .line 1149
    .line 1150
    .line 1151
    invoke-virtual {v6, v4}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 1152
    .line 1153
    .line 1154
    invoke-virtual {v6, v0}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 1155
    .line 1156
    .line 1157
    const/4 v0, 0x5

    .line 1158
    invoke-virtual {v5, v6, v0}, Lcom/google/android/gms/internal/play_billing/e;->b(Landroid/os/Parcel;I)Landroid/os/Parcel;

    .line 1159
    .line 1160
    .line 1161
    move-result-object v0

    .line 1162
    invoke-virtual {v0}, Landroid/os/Parcel;->readInt()I

    .line 1163
    .line 1164
    .line 1165
    move-result v4

    .line 1166
    invoke-virtual {v0}, Landroid/os/Parcel;->recycle()V

    .line 1167
    .line 1168
    .line 1169
    const-string v0, ""

    .line 1170
    .line 1171
    :goto_17
    invoke-static {v0, v4}, Lm0/H;->a(Ljava/lang/String;I)Lm0/h;

    .line 1172
    .line 1173
    .line 1174
    move-result-object v5

    .line 1175
    if-nez v4, :cond_1d

    .line 1176
    .line 1177
    const-string v0, "BillingClient"

    .line 1178
    .line 1179
    const-string v3, "Successfully consumed purchase."

    .line 1180
    .line 1181
    invoke-static {v0, v3}, Lcom/google/android/gms/internal/play_billing/q0;->f(Ljava/lang/String;Ljava/lang/String;)V

    .line 1182
    .line 1183
    .line 1184
    invoke-static {v5}, LM0/a;->s(Lm0/h;)Li2/l;

    .line 1185
    .line 1186
    .line 1187
    move-result-object v0

    .line 1188
    iget-object v3, v9, LI1/q;->g:Ljava/lang/Object;

    .line 1189
    .line 1190
    check-cast v3, Lg2/g;

    .line 1191
    .line 1192
    invoke-virtual {v3, v0}, Lg2/g;->a(Ljava/lang/Object;)V

    .line 1193
    .line 1194
    .line 1195
    goto :goto_16

    .line 1196
    :cond_1d
    new-instance v0, Ljava/lang/StringBuilder;

    .line 1197
    .line 1198
    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1199
    .line 1200
    .line 1201
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1202
    .line 1203
    .line 1204
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1205
    .line 1206
    .line 1207
    move-result-object v7

    .line 1208
    const/4 v8, 0x0

    .line 1209
    const/16 v6, 0x17

    .line 1210
    .line 1211
    move-object v3, v2

    .line 1212
    move-object v4, v9

    .line 1213
    invoke-virtual/range {v3 .. v8}, Lm0/d;->B(LI1/q;Lm0/h;ILjava/lang/String;Ljava/lang/Exception;)V
    :try_end_13
    .catch Landroid/os/DeadObjectException; {:try_start_13 .. :try_end_13} :catch_9
    .catch Ljava/lang/Exception; {:try_start_13 .. :try_end_13} :catch_8

    .line 1214
    .line 1215
    .line 1216
    goto/16 :goto_16

    .line 1217
    .line 1218
    :catchall_3
    move-exception v0

    .line 1219
    :try_start_14
    monitor-exit v4
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_3

    .line 1220
    :try_start_15
    throw v0
    :try_end_15
    .catch Landroid/os/DeadObjectException; {:try_start_15 .. :try_end_15} :catch_9
    .catch Ljava/lang/Exception; {:try_start_15 .. :try_end_15} :catch_8

    .line 1221
    :goto_18
    const-string v7, "Error consuming purchase!"

    .line 1222
    .line 1223
    sget-object v5, Lm0/H;->i:Lm0/h;

    .line 1224
    .line 1225
    const/16 v6, 0x1d

    .line 1226
    .line 1227
    move-object v3, v2

    .line 1228
    move-object v4, v9

    .line 1229
    invoke-virtual/range {v3 .. v8}, Lm0/d;->B(LI1/q;Lm0/h;ILjava/lang/String;Ljava/lang/Exception;)V

    .line 1230
    .line 1231
    .line 1232
    goto/16 :goto_16

    .line 1233
    .line 1234
    :goto_19
    const-string v7, "Error consuming purchase!"

    .line 1235
    .line 1236
    sget-object v5, Lm0/H;->k:Lm0/h;

    .line 1237
    .line 1238
    const/16 v6, 0x1d

    .line 1239
    .line 1240
    move-object v3, v2

    .line 1241
    move-object v4, v9

    .line 1242
    invoke-virtual/range {v3 .. v8}, Lm0/d;->B(LI1/q;Lm0/h;ILjava/lang/String;Ljava/lang/Exception;)V

    .line 1243
    .line 1244
    .line 1245
    goto/16 :goto_16

    .line 1246
    .line 1247
    :goto_1a
    return-object v2

    .line 1248
    nop

    .line 1249
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
