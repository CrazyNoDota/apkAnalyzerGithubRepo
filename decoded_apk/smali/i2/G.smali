.class public final Li2/G;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/app/Application$ActivityLifecycleCallbacks;


# instance fields
.field public f:Lm0/d;

.field public final g:Ly1/d;

.field public h:LR1/d;

.field public final i:Landroid/content/Context;

.field public final j:Lb0/o;

.field public final k:Ljava/util/HashMap;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lb0/o;Ly1/d;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/HashMap;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Li2/G;->k:Ljava/util/HashMap;

    .line 10
    .line 11
    iput-object p3, p0, Li2/G;->g:Ly1/d;

    .line 12
    .line 13
    iput-object p1, p0, Li2/G;->i:Landroid/content/Context;

    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    iput-object p1, p0, Li2/G;->h:LR1/d;

    .line 17
    .line 18
    iput-object p2, p0, Li2/G;->j:Lb0/o;

    .line 19
    .line 20
    return-void
.end method

.method public static a()Li2/b;
    .locals 4

    .line 1
    new-instance v0, Li2/b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "UNAVAILABLE"

    .line 5
    .line 6
    const-string v3, "BillingClient is unset. Try reconnecting."

    .line 7
    .line 8
    invoke-direct {v0, v2, v3, v1}, Li2/b;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public static d(Lb2/g;Li2/G;)V
    .locals 5

    .line 1
    new-instance v0, LI1/C;

    .line 2
    .line 3
    sget-object v1, Li2/d;->d:Li2/d;

    .line 4
    .line 5
    const-string v2, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseApi.isReady"

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-direct {v0, p0, v2, v1, v3}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 9
    .line 10
    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    new-instance v2, Li2/c;

    .line 14
    .line 15
    const/4 v4, 0x0

    .line 16
    invoke-direct {v2, p1, v4}, Li2/c;-><init>(Li2/G;I)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, v2}, LI1/C;->p(Lb2/c;)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-virtual {v0, v3}, LI1/C;->p(Lb2/c;)V

    .line 24
    .line 25
    .line 26
    :goto_0
    new-instance v0, LI1/C;

    .line 27
    .line 28
    const-string v2, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseApi.startConnection"

    .line 29
    .line 30
    invoke-direct {v0, p0, v2, v1, v3}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 31
    .line 32
    .line 33
    if-eqz p1, :cond_1

    .line 34
    .line 35
    new-instance v2, Li2/c;

    .line 36
    .line 37
    const/16 v4, 0x9

    .line 38
    .line 39
    invoke-direct {v2, p1, v4}, Li2/c;-><init>(Li2/G;I)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0, v2}, LI1/C;->p(Lb2/c;)V

    .line 43
    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_1
    invoke-virtual {v0, v3}, LI1/C;->p(Lb2/c;)V

    .line 47
    .line 48
    .line 49
    :goto_1
    new-instance v0, LI1/C;

    .line 50
    .line 51
    const-string v2, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseApi.endConnection"

    .line 52
    .line 53
    invoke-direct {v0, p0, v2, v1, v3}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 54
    .line 55
    .line 56
    if-eqz p1, :cond_2

    .line 57
    .line 58
    new-instance v2, Li2/c;

    .line 59
    .line 60
    const/16 v4, 0xa

    .line 61
    .line 62
    invoke-direct {v2, p1, v4}, Li2/c;-><init>(Li2/G;I)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v0, v2}, LI1/C;->p(Lb2/c;)V

    .line 66
    .line 67
    .line 68
    goto :goto_2

    .line 69
    :cond_2
    invoke-virtual {v0, v3}, LI1/C;->p(Lb2/c;)V

    .line 70
    .line 71
    .line 72
    :goto_2
    new-instance v0, LI1/C;

    .line 73
    .line 74
    const-string v2, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseApi.getBillingConfigAsync"

    .line 75
    .line 76
    invoke-direct {v0, p0, v2, v1, v3}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 77
    .line 78
    .line 79
    if-eqz p1, :cond_3

    .line 80
    .line 81
    new-instance v2, Li2/c;

    .line 82
    .line 83
    const/16 v4, 0xb

    .line 84
    .line 85
    invoke-direct {v2, p1, v4}, Li2/c;-><init>(Li2/G;I)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v0, v2}, LI1/C;->p(Lb2/c;)V

    .line 89
    .line 90
    .line 91
    goto :goto_3

    .line 92
    :cond_3
    invoke-virtual {v0, v3}, LI1/C;->p(Lb2/c;)V

    .line 93
    .line 94
    .line 95
    :goto_3
    new-instance v0, LI1/C;

    .line 96
    .line 97
    const-string v2, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseApi.launchBillingFlow"

    .line 98
    .line 99
    invoke-direct {v0, p0, v2, v1, v3}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 100
    .line 101
    .line 102
    if-eqz p1, :cond_4

    .line 103
    .line 104
    new-instance v2, Li2/c;

    .line 105
    .line 106
    const/16 v4, 0xc

    .line 107
    .line 108
    invoke-direct {v2, p1, v4}, Li2/c;-><init>(Li2/G;I)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v0, v2}, LI1/C;->p(Lb2/c;)V

    .line 112
    .line 113
    .line 114
    goto :goto_4

    .line 115
    :cond_4
    invoke-virtual {v0, v3}, LI1/C;->p(Lb2/c;)V

    .line 116
    .line 117
    .line 118
    :goto_4
    new-instance v0, LI1/C;

    .line 119
    .line 120
    const-string v2, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseApi.acknowledgePurchase"

    .line 121
    .line 122
    invoke-direct {v0, p0, v2, v1, v3}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 123
    .line 124
    .line 125
    if-eqz p1, :cond_5

    .line 126
    .line 127
    new-instance v2, Li2/c;

    .line 128
    .line 129
    const/16 v4, 0xd

    .line 130
    .line 131
    invoke-direct {v2, p1, v4}, Li2/c;-><init>(Li2/G;I)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {v0, v2}, LI1/C;->p(Lb2/c;)V

    .line 135
    .line 136
    .line 137
    goto :goto_5

    .line 138
    :cond_5
    invoke-virtual {v0, v3}, LI1/C;->p(Lb2/c;)V

    .line 139
    .line 140
    .line 141
    :goto_5
    new-instance v0, LI1/C;

    .line 142
    .line 143
    const-string v2, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseApi.consumeAsync"

    .line 144
    .line 145
    invoke-direct {v0, p0, v2, v1, v3}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 146
    .line 147
    .line 148
    if-eqz p1, :cond_6

    .line 149
    .line 150
    new-instance v2, Li2/c;

    .line 151
    .line 152
    const/4 v4, 0x1

    .line 153
    invoke-direct {v2, p1, v4}, Li2/c;-><init>(Li2/G;I)V

    .line 154
    .line 155
    .line 156
    invoke-virtual {v0, v2}, LI1/C;->p(Lb2/c;)V

    .line 157
    .line 158
    .line 159
    goto :goto_6

    .line 160
    :cond_6
    invoke-virtual {v0, v3}, LI1/C;->p(Lb2/c;)V

    .line 161
    .line 162
    .line 163
    :goto_6
    new-instance v0, LI1/C;

    .line 164
    .line 165
    const-string v2, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseApi.queryPurchasesAsync"

    .line 166
    .line 167
    invoke-direct {v0, p0, v2, v1, v3}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 168
    .line 169
    .line 170
    if-eqz p1, :cond_7

    .line 171
    .line 172
    new-instance v2, Li2/c;

    .line 173
    .line 174
    const/4 v4, 0x2

    .line 175
    invoke-direct {v2, p1, v4}, Li2/c;-><init>(Li2/G;I)V

    .line 176
    .line 177
    .line 178
    invoke-virtual {v0, v2}, LI1/C;->p(Lb2/c;)V

    .line 179
    .line 180
    .line 181
    goto :goto_7

    .line 182
    :cond_7
    invoke-virtual {v0, v3}, LI1/C;->p(Lb2/c;)V

    .line 183
    .line 184
    .line 185
    :goto_7
    new-instance v0, LI1/C;

    .line 186
    .line 187
    const-string v2, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseApi.queryPurchaseHistoryAsync"

    .line 188
    .line 189
    invoke-direct {v0, p0, v2, v1, v3}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 190
    .line 191
    .line 192
    if-eqz p1, :cond_8

    .line 193
    .line 194
    new-instance v2, Li2/c;

    .line 195
    .line 196
    const/4 v4, 0x3

    .line 197
    invoke-direct {v2, p1, v4}, Li2/c;-><init>(Li2/G;I)V

    .line 198
    .line 199
    .line 200
    invoke-virtual {v0, v2}, LI1/C;->p(Lb2/c;)V

    .line 201
    .line 202
    .line 203
    goto :goto_8

    .line 204
    :cond_8
    invoke-virtual {v0, v3}, LI1/C;->p(Lb2/c;)V

    .line 205
    .line 206
    .line 207
    :goto_8
    new-instance v0, LI1/C;

    .line 208
    .line 209
    const-string v2, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseApi.queryProductDetailsAsync"

    .line 210
    .line 211
    invoke-direct {v0, p0, v2, v1, v3}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 212
    .line 213
    .line 214
    if-eqz p1, :cond_9

    .line 215
    .line 216
    new-instance v2, Li2/c;

    .line 217
    .line 218
    const/4 v4, 0x4

    .line 219
    invoke-direct {v2, p1, v4}, Li2/c;-><init>(Li2/G;I)V

    .line 220
    .line 221
    .line 222
    invoke-virtual {v0, v2}, LI1/C;->p(Lb2/c;)V

    .line 223
    .line 224
    .line 225
    goto :goto_9

    .line 226
    :cond_9
    invoke-virtual {v0, v3}, LI1/C;->p(Lb2/c;)V

    .line 227
    .line 228
    .line 229
    :goto_9
    new-instance v0, LI1/C;

    .line 230
    .line 231
    const-string v2, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseApi.isFeatureSupported"

    .line 232
    .line 233
    invoke-direct {v0, p0, v2, v1, v3}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 234
    .line 235
    .line 236
    if-eqz p1, :cond_a

    .line 237
    .line 238
    new-instance v2, Li2/c;

    .line 239
    .line 240
    const/4 v4, 0x5

    .line 241
    invoke-direct {v2, p1, v4}, Li2/c;-><init>(Li2/G;I)V

    .line 242
    .line 243
    .line 244
    invoke-virtual {v0, v2}, LI1/C;->p(Lb2/c;)V

    .line 245
    .line 246
    .line 247
    goto :goto_a

    .line 248
    :cond_a
    invoke-virtual {v0, v3}, LI1/C;->p(Lb2/c;)V

    .line 249
    .line 250
    .line 251
    :goto_a
    new-instance v0, LI1/C;

    .line 252
    .line 253
    const-string v2, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseApi.isAlternativeBillingOnlyAvailableAsync"

    .line 254
    .line 255
    invoke-direct {v0, p0, v2, v1, v3}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 256
    .line 257
    .line 258
    if-eqz p1, :cond_b

    .line 259
    .line 260
    new-instance v2, Li2/c;

    .line 261
    .line 262
    const/4 v4, 0x6

    .line 263
    invoke-direct {v2, p1, v4}, Li2/c;-><init>(Li2/G;I)V

    .line 264
    .line 265
    .line 266
    invoke-virtual {v0, v2}, LI1/C;->p(Lb2/c;)V

    .line 267
    .line 268
    .line 269
    goto :goto_b

    .line 270
    :cond_b
    invoke-virtual {v0, v3}, LI1/C;->p(Lb2/c;)V

    .line 271
    .line 272
    .line 273
    :goto_b
    new-instance v0, LI1/C;

    .line 274
    .line 275
    const-string v2, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseApi.showAlternativeBillingOnlyInformationDialog"

    .line 276
    .line 277
    invoke-direct {v0, p0, v2, v1, v3}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 278
    .line 279
    .line 280
    if-eqz p1, :cond_c

    .line 281
    .line 282
    new-instance v2, Li2/c;

    .line 283
    .line 284
    const/4 v4, 0x7

    .line 285
    invoke-direct {v2, p1, v4}, Li2/c;-><init>(Li2/G;I)V

    .line 286
    .line 287
    .line 288
    invoke-virtual {v0, v2}, LI1/C;->p(Lb2/c;)V

    .line 289
    .line 290
    .line 291
    goto :goto_c

    .line 292
    :cond_c
    invoke-virtual {v0, v3}, LI1/C;->p(Lb2/c;)V

    .line 293
    .line 294
    .line 295
    :goto_c
    new-instance v0, LI1/C;

    .line 296
    .line 297
    const-string v2, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseApi.createAlternativeBillingOnlyReportingDetailsAsync"

    .line 298
    .line 299
    invoke-direct {v0, p0, v2, v1, v3}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 300
    .line 301
    .line 302
    if-eqz p1, :cond_d

    .line 303
    .line 304
    new-instance p0, Li2/c;

    .line 305
    .line 306
    const/16 v1, 0x8

    .line 307
    .line 308
    invoke-direct {p0, p1, v1}, Li2/c;-><init>(Li2/G;I)V

    .line 309
    .line 310
    .line 311
    invoke-virtual {v0, p0}, LI1/C;->p(Lb2/c;)V

    .line 312
    .line 313
    .line 314
    goto :goto_d

    .line 315
    :cond_d
    invoke-virtual {v0, v3}, LI1/C;->p(Lb2/c;)V

    .line 316
    .line 317
    .line 318
    :goto_d
    return-void
.end method


# virtual methods
.method public final b(Li2/h;)Ljava/lang/Boolean;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Li2/G;->f:Lm0/d;

    .line 4
    .line 5
    if-eqz v1, :cond_13

    .line 6
    .line 7
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Enum;->ordinal()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    const-string v3, "jjj"

    .line 12
    .line 13
    const-string v4, "ggg"

    .line 14
    .line 15
    const-string v5, "kkk"

    .line 16
    .line 17
    const-string v6, "bbb"

    .line 18
    .line 19
    const-string v7, "priceChangeConfirmation"

    .line 20
    .line 21
    const-string v8, "fff"

    .line 22
    .line 23
    const-string v9, "subscriptions"

    .line 24
    .line 25
    const-string v10, "subscriptionsUpdate"

    .line 26
    .line 27
    packed-switch v2, :pswitch_data_0

    .line 28
    .line 29
    .line 30
    new-instance v1, Li2/b;

    .line 31
    .line 32
    new-instance v2, Ljava/lang/StringBuilder;

    .line 33
    .line 34
    const-string v3, "Unknown client feature: "

    .line 35
    .line 36
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    move-object/from16 v3, p1

    .line 40
    .line 41
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    const/4 v3, 0x0

    .line 49
    const-string v4, "UNKNOWN_FEATURE"

    .line 50
    .line 51
    invoke-direct {v1, v4, v2, v3}, Li2/b;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    throw v1

    .line 55
    :pswitch_0
    move-object v2, v10

    .line 56
    goto :goto_0

    .line 57
    :pswitch_1
    move-object v2, v9

    .line 58
    goto :goto_0

    .line 59
    :pswitch_2
    move-object v2, v8

    .line 60
    goto :goto_0

    .line 61
    :pswitch_3
    move-object v2, v7

    .line 62
    goto :goto_0

    .line 63
    :pswitch_4
    move-object v2, v6

    .line 64
    goto :goto_0

    .line 65
    :pswitch_5
    move-object v2, v5

    .line 66
    goto :goto_0

    .line 67
    :pswitch_6
    move-object v2, v4

    .line 68
    goto :goto_0

    .line 69
    :pswitch_7
    move-object v2, v3

    .line 70
    :goto_0
    invoke-virtual {v1}, Lm0/d;->g()Z

    .line 71
    .line 72
    .line 73
    move-result v11

    .line 74
    const/4 v13, 0x1

    .line 75
    const/4 v14, 0x2

    .line 76
    const/4 v15, 0x5

    .line 77
    if-nez v11, :cond_1

    .line 78
    .line 79
    sget-object v2, Lm0/H;->k:Lm0/h;

    .line 80
    .line 81
    iget v3, v2, Lm0/h;->a:I

    .line 82
    .line 83
    if-eqz v3, :cond_0

    .line 84
    .line 85
    invoke-virtual {v1, v14, v15, v2}, Lm0/d;->H(IILm0/h;)V

    .line 86
    .line 87
    .line 88
    goto/16 :goto_15

    .line 89
    .line 90
    :cond_0
    invoke-virtual {v1, v15}, Lm0/d;->J(I)V

    .line 91
    .line 92
    .line 93
    goto/16 :goto_15

    .line 94
    .line 95
    :cond_1
    sget-object v11, Lm0/H;->a:Lm0/h;

    .line 96
    .line 97
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 98
    .line 99
    .line 100
    move-result v11

    .line 101
    const/16 v15, 0xd

    .line 102
    .line 103
    const/16 v14, 0xe

    .line 104
    .line 105
    const/16 v12, 0xa

    .line 106
    .line 107
    sparse-switch v11, :sswitch_data_0

    .line 108
    .line 109
    .line 110
    goto/16 :goto_1

    .line 111
    .line 112
    :sswitch_0
    invoke-virtual {v2, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    move-result v3

    .line 116
    if-eqz v3, :cond_2

    .line 117
    .line 118
    const/4 v3, 0x0

    .line 119
    goto/16 :goto_2

    .line 120
    .line 121
    :sswitch_1
    invoke-virtual {v2, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 122
    .line 123
    .line 124
    move-result v3

    .line 125
    if-eqz v3, :cond_2

    .line 126
    .line 127
    const/4 v3, 0x2

    .line 128
    goto/16 :goto_2

    .line 129
    .line 130
    :sswitch_2
    const-string v3, "lll"

    .line 131
    .line 132
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    move-result v3

    .line 136
    if-eqz v3, :cond_2

    .line 137
    .line 138
    move v3, v14

    .line 139
    goto/16 :goto_2

    .line 140
    .line 141
    :sswitch_3
    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 142
    .line 143
    .line 144
    move-result v3

    .line 145
    if-eqz v3, :cond_2

    .line 146
    .line 147
    move v3, v15

    .line 148
    goto/16 :goto_2

    .line 149
    .line 150
    :sswitch_4
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 151
    .line 152
    .line 153
    move-result v3

    .line 154
    if-eqz v3, :cond_2

    .line 155
    .line 156
    const/16 v3, 0xc

    .line 157
    .line 158
    goto/16 :goto_2

    .line 159
    .line 160
    :sswitch_5
    const-string v3, "iii"

    .line 161
    .line 162
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 163
    .line 164
    .line 165
    move-result v3

    .line 166
    if-eqz v3, :cond_2

    .line 167
    .line 168
    const/16 v3, 0xb

    .line 169
    .line 170
    goto :goto_2

    .line 171
    :sswitch_6
    const-string v3, "hhh"

    .line 172
    .line 173
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 174
    .line 175
    .line 176
    move-result v3

    .line 177
    if-eqz v3, :cond_2

    .line 178
    .line 179
    move v3, v12

    .line 180
    goto :goto_2

    .line 181
    :sswitch_7
    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 182
    .line 183
    .line 184
    move-result v3

    .line 185
    if-eqz v3, :cond_2

    .line 186
    .line 187
    const/16 v3, 0x9

    .line 188
    .line 189
    goto :goto_2

    .line 190
    :sswitch_8
    invoke-virtual {v2, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 191
    .line 192
    .line 193
    move-result v3

    .line 194
    if-eqz v3, :cond_2

    .line 195
    .line 196
    const/16 v3, 0x8

    .line 197
    .line 198
    goto :goto_2

    .line 199
    :sswitch_9
    const-string v3, "eee"

    .line 200
    .line 201
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 202
    .line 203
    .line 204
    move-result v3

    .line 205
    if-eqz v3, :cond_2

    .line 206
    .line 207
    const/4 v3, 0x7

    .line 208
    goto :goto_2

    .line 209
    :sswitch_a
    const-string v3, "ddd"

    .line 210
    .line 211
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 212
    .line 213
    .line 214
    move-result v3

    .line 215
    if-eqz v3, :cond_2

    .line 216
    .line 217
    const/4 v3, 0x5

    .line 218
    goto :goto_2

    .line 219
    :sswitch_b
    const-string v3, "ccc"

    .line 220
    .line 221
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 222
    .line 223
    .line 224
    move-result v3

    .line 225
    if-eqz v3, :cond_2

    .line 226
    .line 227
    const/4 v3, 0x6

    .line 228
    goto :goto_2

    .line 229
    :sswitch_c
    invoke-virtual {v2, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 230
    .line 231
    .line 232
    move-result v3

    .line 233
    if-eqz v3, :cond_2

    .line 234
    .line 235
    const/4 v3, 0x3

    .line 236
    goto :goto_2

    .line 237
    :sswitch_d
    const-string v3, "aaa"

    .line 238
    .line 239
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 240
    .line 241
    .line 242
    move-result v3

    .line 243
    if-eqz v3, :cond_2

    .line 244
    .line 245
    const/4 v3, 0x4

    .line 246
    goto :goto_2

    .line 247
    :sswitch_e
    invoke-virtual {v2, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 248
    .line 249
    .line 250
    move-result v3

    .line 251
    if-eqz v3, :cond_2

    .line 252
    .line 253
    move v3, v13

    .line 254
    goto :goto_2

    .line 255
    :cond_2
    :goto_1
    const/4 v3, -0x1

    .line 256
    :goto_2
    const/16 v4, 0x13

    .line 257
    .line 258
    packed-switch v3, :pswitch_data_1

    .line 259
    .line 260
    .line 261
    const-string v3, "Unsupported feature: "

    .line 262
    .line 263
    invoke-virtual {v3, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 264
    .line 265
    .line 266
    move-result-object v2

    .line 267
    const-string v3, "BillingClient"

    .line 268
    .line 269
    invoke-static {v3, v2}, Lcom/google/android/gms/internal/play_billing/q0;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 270
    .line 271
    .line 272
    sget-object v2, Lm0/H;->x:Lm0/h;

    .line 273
    .line 274
    const/16 v3, 0x22

    .line 275
    .line 276
    invoke-virtual {v1, v3, v13, v2}, Lm0/d;->y(IILm0/h;)V

    .line 277
    .line 278
    .line 279
    goto/16 :goto_15

    .line 280
    .line 281
    :pswitch_8
    iget-boolean v2, v1, Lm0/d;->z:Z

    .line 282
    .line 283
    if-eqz v2, :cond_3

    .line 284
    .line 285
    sget-object v2, Lm0/H;->j:Lm0/h;

    .line 286
    .line 287
    goto :goto_3

    .line 288
    :cond_3
    sget-object v2, Lm0/H;->w:Lm0/h;

    .line 289
    .line 290
    :goto_3
    const/16 v3, 0x74

    .line 291
    .line 292
    invoke-virtual {v1, v3, v4, v2}, Lm0/d;->y(IILm0/h;)V

    .line 293
    .line 294
    .line 295
    goto/16 :goto_15

    .line 296
    .line 297
    :pswitch_9
    iget-boolean v2, v1, Lm0/d;->y:Z

    .line 298
    .line 299
    if-eqz v2, :cond_4

    .line 300
    .line 301
    sget-object v2, Lm0/H;->j:Lm0/h;

    .line 302
    .line 303
    goto :goto_4

    .line 304
    :cond_4
    sget-object v2, Lm0/H;->v:Lm0/h;

    .line 305
    .line 306
    :goto_4
    const/16 v3, 0x67

    .line 307
    .line 308
    const/16 v4, 0x12

    .line 309
    .line 310
    invoke-virtual {v1, v3, v4, v2}, Lm0/d;->y(IILm0/h;)V

    .line 311
    .line 312
    .line 313
    goto/16 :goto_15

    .line 314
    .line 315
    :pswitch_a
    iget-boolean v2, v1, Lm0/d;->x:Z

    .line 316
    .line 317
    if-eqz v2, :cond_5

    .line 318
    .line 319
    sget-object v2, Lm0/H;->j:Lm0/h;

    .line 320
    .line 321
    goto :goto_5

    .line 322
    :cond_5
    sget-object v2, Lm0/H;->C:Lm0/h;

    .line 323
    .line 324
    :goto_5
    const/16 v3, 0x42

    .line 325
    .line 326
    invoke-virtual {v1, v3, v14, v2}, Lm0/d;->y(IILm0/h;)V

    .line 327
    .line 328
    .line 329
    goto/16 :goto_15

    .line 330
    .line 331
    :pswitch_b
    iget-boolean v2, v1, Lm0/d;->w:Z

    .line 332
    .line 333
    if-eqz v2, :cond_6

    .line 334
    .line 335
    sget-object v2, Lm0/H;->j:Lm0/h;

    .line 336
    .line 337
    goto :goto_6

    .line 338
    :cond_6
    sget-object v2, Lm0/H;->B:Lm0/h;

    .line 339
    .line 340
    :goto_6
    const/16 v3, 0x3c

    .line 341
    .line 342
    invoke-virtual {v1, v3, v15, v2}, Lm0/d;->y(IILm0/h;)V

    .line 343
    .line 344
    .line 345
    goto/16 :goto_15

    .line 346
    .line 347
    :pswitch_c
    iget-boolean v2, v1, Lm0/d;->u:Z

    .line 348
    .line 349
    if-eqz v2, :cond_7

    .line 350
    .line 351
    sget-object v2, Lm0/H;->j:Lm0/h;

    .line 352
    .line 353
    goto :goto_7

    .line 354
    :cond_7
    sget-object v2, Lm0/H;->z:Lm0/h;

    .line 355
    .line 356
    :goto_7
    const/16 v3, 0x21

    .line 357
    .line 358
    const/16 v4, 0xc

    .line 359
    .line 360
    invoke-virtual {v1, v3, v4, v2}, Lm0/d;->y(IILm0/h;)V

    .line 361
    .line 362
    .line 363
    goto/16 :goto_15

    .line 364
    .line 365
    :pswitch_d
    iget-boolean v2, v1, Lm0/d;->u:Z

    .line 366
    .line 367
    if-eqz v2, :cond_8

    .line 368
    .line 369
    sget-object v2, Lm0/H;->j:Lm0/h;

    .line 370
    .line 371
    goto :goto_8

    .line 372
    :cond_8
    sget-object v2, Lm0/H;->y:Lm0/h;

    .line 373
    .line 374
    :goto_8
    const/16 v3, 0x20

    .line 375
    .line 376
    const/16 v4, 0xb

    .line 377
    .line 378
    invoke-virtual {v1, v3, v4, v2}, Lm0/d;->y(IILm0/h;)V

    .line 379
    .line 380
    .line 381
    goto/16 :goto_15

    .line 382
    .line 383
    :pswitch_e
    iget-boolean v2, v1, Lm0/d;->t:Z

    .line 384
    .line 385
    if-eqz v2, :cond_9

    .line 386
    .line 387
    sget-object v2, Lm0/H;->j:Lm0/h;

    .line 388
    .line 389
    goto :goto_9

    .line 390
    :cond_9
    sget-object v2, Lm0/H;->t:Lm0/h;

    .line 391
    .line 392
    :goto_9
    const/16 v3, 0x14

    .line 393
    .line 394
    invoke-virtual {v1, v3, v12, v2}, Lm0/d;->y(IILm0/h;)V

    .line 395
    .line 396
    .line 397
    goto/16 :goto_15

    .line 398
    .line 399
    :pswitch_f
    iget-boolean v2, v1, Lm0/d;->s:Z

    .line 400
    .line 401
    if-eqz v2, :cond_a

    .line 402
    .line 403
    sget-object v2, Lm0/H;->j:Lm0/h;

    .line 404
    .line 405
    goto :goto_a

    .line 406
    :cond_a
    sget-object v2, Lm0/H;->r:Lm0/h;

    .line 407
    .line 408
    :goto_a
    const/16 v3, 0x3d

    .line 409
    .line 410
    const/16 v4, 0x9

    .line 411
    .line 412
    invoke-virtual {v1, v3, v4, v2}, Lm0/d;->y(IILm0/h;)V

    .line 413
    .line 414
    .line 415
    goto/16 :goto_15

    .line 416
    .line 417
    :pswitch_10
    iget-boolean v2, v1, Lm0/d;->s:Z

    .line 418
    .line 419
    if-eqz v2, :cond_b

    .line 420
    .line 421
    sget-object v2, Lm0/H;->j:Lm0/h;

    .line 422
    .line 423
    :goto_b
    const/16 v3, 0x8

    .line 424
    .line 425
    goto :goto_c

    .line 426
    :cond_b
    sget-object v2, Lm0/H;->r:Lm0/h;

    .line 427
    .line 428
    goto :goto_b

    .line 429
    :goto_c
    invoke-virtual {v1, v4, v3, v2}, Lm0/d;->y(IILm0/h;)V

    .line 430
    .line 431
    .line 432
    goto/16 :goto_15

    .line 433
    .line 434
    :pswitch_11
    iget-boolean v2, v1, Lm0/d;->q:Z

    .line 435
    .line 436
    if-eqz v2, :cond_c

    .line 437
    .line 438
    sget-object v2, Lm0/H;->j:Lm0/h;

    .line 439
    .line 440
    goto :goto_d

    .line 441
    :cond_c
    sget-object v2, Lm0/H;->s:Lm0/h;

    .line 442
    .line 443
    :goto_d
    const/16 v3, 0x15

    .line 444
    .line 445
    const/4 v4, 0x7

    .line 446
    invoke-virtual {v1, v3, v4, v2}, Lm0/d;->y(IILm0/h;)V

    .line 447
    .line 448
    .line 449
    goto :goto_15

    .line 450
    :pswitch_12
    iget-boolean v2, v1, Lm0/d;->r:Z

    .line 451
    .line 452
    if-eqz v2, :cond_d

    .line 453
    .line 454
    sget-object v2, Lm0/H;->j:Lm0/h;

    .line 455
    .line 456
    goto :goto_e

    .line 457
    :cond_d
    sget-object v2, Lm0/H;->q:Lm0/h;

    .line 458
    .line 459
    :goto_e
    const/16 v3, 0x1f

    .line 460
    .line 461
    const/4 v4, 0x6

    .line 462
    invoke-virtual {v1, v3, v4, v2}, Lm0/d;->y(IILm0/h;)V

    .line 463
    .line 464
    .line 465
    goto :goto_15

    .line 466
    :pswitch_13
    iget-boolean v2, v1, Lm0/d;->p:Z

    .line 467
    .line 468
    if-eqz v2, :cond_e

    .line 469
    .line 470
    sget-object v2, Lm0/H;->j:Lm0/h;

    .line 471
    .line 472
    goto :goto_f

    .line 473
    :cond_e
    sget-object v2, Lm0/H;->u:Lm0/h;

    .line 474
    .line 475
    :goto_f
    const/16 v3, 0x1e

    .line 476
    .line 477
    const/4 v4, 0x5

    .line 478
    invoke-virtual {v1, v3, v4, v2}, Lm0/d;->y(IILm0/h;)V

    .line 479
    .line 480
    .line 481
    goto :goto_15

    .line 482
    :pswitch_14
    iget-boolean v2, v1, Lm0/d;->n:Z

    .line 483
    .line 484
    if-eqz v2, :cond_f

    .line 485
    .line 486
    sget-object v2, Lm0/H;->j:Lm0/h;

    .line 487
    .line 488
    goto :goto_10

    .line 489
    :cond_f
    sget-object v2, Lm0/H;->p:Lm0/h;

    .line 490
    .line 491
    :goto_10
    const/16 v3, 0x23

    .line 492
    .line 493
    const/4 v4, 0x4

    .line 494
    invoke-virtual {v1, v3, v4, v2}, Lm0/d;->y(IILm0/h;)V

    .line 495
    .line 496
    .line 497
    goto :goto_15

    .line 498
    :pswitch_15
    iget-boolean v2, v1, Lm0/d;->k:Z

    .line 499
    .line 500
    if-eqz v2, :cond_10

    .line 501
    .line 502
    sget-object v2, Lm0/H;->j:Lm0/h;

    .line 503
    .line 504
    :goto_11
    const/4 v3, 0x3

    .line 505
    goto :goto_12

    .line 506
    :cond_10
    sget-object v2, Lm0/H;->n:Lm0/h;

    .line 507
    .line 508
    goto :goto_11

    .line 509
    :goto_12
    invoke-virtual {v1, v12, v3, v2}, Lm0/d;->y(IILm0/h;)V

    .line 510
    .line 511
    .line 512
    goto :goto_15

    .line 513
    :pswitch_16
    iget-boolean v2, v1, Lm0/d;->j:Z

    .line 514
    .line 515
    if-eqz v2, :cond_11

    .line 516
    .line 517
    sget-object v2, Lm0/H;->j:Lm0/h;

    .line 518
    .line 519
    :goto_13
    const/4 v3, 0x2

    .line 520
    const/16 v4, 0x9

    .line 521
    .line 522
    goto :goto_14

    .line 523
    :cond_11
    sget-object v2, Lm0/H;->m:Lm0/h;

    .line 524
    .line 525
    goto :goto_13

    .line 526
    :goto_14
    invoke-virtual {v1, v4, v3, v2}, Lm0/d;->y(IILm0/h;)V

    .line 527
    .line 528
    .line 529
    :goto_15
    iget v1, v2, Lm0/h;->a:I

    .line 530
    .line 531
    if-nez v1, :cond_12

    .line 532
    .line 533
    move v12, v13

    .line 534
    goto :goto_16

    .line 535
    :cond_12
    const/4 v12, 0x0

    .line 536
    :goto_16
    invoke-static {v12}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 537
    .line 538
    .line 539
    move-result-object v1

    .line 540
    return-object v1

    .line 541
    :cond_13
    invoke-static {}, Li2/G;->a()Li2/b;

    .line 542
    .line 543
    .line 544
    move-result-object v1

    .line 545
    throw v1

    .line 546
    nop

    .line 547
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    .line 548
    .line 549
    .line 550
    .line 551
    .line 552
    .line 553
    .line 554
    .line 555
    .line 556
    .line 557
    .line 558
    .line 559
    .line 560
    .line 561
    .line 562
    .line 563
    .line 564
    .line 565
    .line 566
    .line 567
    :sswitch_data_0
    .sparse-switch
        -0x1928a0a1 -> :sswitch_e
        0x17841 -> :sswitch_d
        0x17c22 -> :sswitch_c
        0x18003 -> :sswitch_b
        0x183e4 -> :sswitch_a
        0x187c5 -> :sswitch_9
        0x18ba6 -> :sswitch_8
        0x18f87 -> :sswitch_7
        0x19368 -> :sswitch_6
        0x19749 -> :sswitch_5
        0x19b2a -> :sswitch_4
        0x19f0b -> :sswitch_3
        0x1a2ec -> :sswitch_2
        0xc5ff92e -> :sswitch_1
        0x7674caf6 -> :sswitch_0
    .end sparse-switch

    .line 568
    .line 569
    .line 570
    .line 571
    .line 572
    .line 573
    .line 574
    .line 575
    .line 576
    .line 577
    .line 578
    .line 579
    .line 580
    .line 581
    .line 582
    .line 583
    .line 584
    .line 585
    .line 586
    .line 587
    .line 588
    .line 589
    :pswitch_data_1
    .packed-switch 0x0
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
    .end packed-switch
.end method

.method public final c(Li2/j;)Li2/l;
    .locals 9

    .line 1
    iget-object v0, p0, Li2/G;->f:Lm0/d;

    .line 2
    .line 3
    if-eqz v0, :cond_23

    .line 4
    .line 5
    iget-object v0, p0, Li2/G;->k:Ljava/util/HashMap;

    .line 6
    .line 7
    iget-object v1, p1, Li2/j;->a:Ljava/lang/String;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    check-cast v1, Lm0/m;

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    const-string v3, " are not available. It might because products were not fetched prior to the call. Please fetch the products first. An example of how to fetch the products could be found here: https://github.com/flutter/packages/blob/main/packages/in_app_purchase/in_app_purchase/README.md#loading-products-for-sale"

    .line 17
    .line 18
    const-string v4, "Details for product "

    .line 19
    .line 20
    if-eqz v1, :cond_22

    .line 21
    .line 22
    iget-object v5, v1, Lm0/m;->j:Ljava/util/ArrayList;

    .line 23
    .line 24
    if-eqz v5, :cond_2

    .line 25
    .line 26
    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 27
    .line 28
    .line 29
    move-result-object v5

    .line 30
    :cond_0
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 31
    .line 32
    .line 33
    move-result v6

    .line 34
    if-eqz v6, :cond_1

    .line 35
    .line 36
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v6

    .line 40
    check-cast v6, Lm0/l;

    .line 41
    .line 42
    iget-object v7, p1, Li2/j;->c:Ljava/lang/String;

    .line 43
    .line 44
    if-eqz v7, :cond_0

    .line 45
    .line 46
    iget-object v6, v6, Lm0/l;->c:Ljava/lang/String;

    .line 47
    .line 48
    invoke-virtual {v7, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v6

    .line 52
    if-eqz v6, :cond_0

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_1
    new-instance v0, Li2/b;

    .line 56
    .line 57
    new-instance v1, Ljava/lang/StringBuilder;

    .line 58
    .line 59
    const-string v3, "Offer token "

    .line 60
    .line 61
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    iget-object v3, p1, Li2/j;->c:Ljava/lang/String;

    .line 65
    .line 66
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    const-string v3, " for product "

    .line 70
    .line 71
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    iget-object p1, p1, Li2/j;->a:Ljava/lang/String;

    .line 75
    .line 76
    const-string v3, " is not valid. Make sure to only pass offer tokens that belong to the product. To obtain offer tokens for a product, fetch the products. An example of how to fetch the products could be found here: https://github.com/flutter/packages/blob/main/packages/in_app_purchase/in_app_purchase/README.md#loading-products-for-sale"

    .line 77
    .line 78
    invoke-static {v1, p1, v3}, Lk/d0;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    const-string v1, "INVALID_OFFER_TOKEN"

    .line 83
    .line 84
    invoke-direct {v0, v1, p1, v2}, Li2/b;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    throw v0

    .line 88
    :cond_2
    :goto_0
    iget-object v5, p1, Li2/j;->f:Ljava/lang/String;

    .line 89
    .line 90
    sget-object v6, Li2/B;->g:Li2/B;

    .line 91
    .line 92
    if-nez v5, :cond_4

    .line 93
    .line 94
    iget-object v7, p1, Li2/j;->b:Li2/B;

    .line 95
    .line 96
    if-ne v7, v6, :cond_3

    .line 97
    .line 98
    goto :goto_1

    .line 99
    :cond_3
    new-instance p1, Li2/b;

    .line 100
    .line 101
    const-string v0, "IN_APP_PURCHASE_REQUIRE_OLD_PRODUCT"

    .line 102
    .line 103
    const-string v1, "launchBillingFlow failed because oldProduct is null. You must provide a valid oldProduct in order to use a replacement mode."

    .line 104
    .line 105
    invoke-direct {p1, v0, v1, v2}, Li2/b;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    throw p1

    .line 109
    :cond_4
    :goto_1
    if-eqz v5, :cond_6

    .line 110
    .line 111
    invoke-virtual {v0, v5}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    move-result v0

    .line 115
    if-eqz v0, :cond_5

    .line 116
    .line 117
    goto :goto_2

    .line 118
    :cond_5
    new-instance v0, Li2/b;

    .line 119
    .line 120
    new-instance v1, Ljava/lang/StringBuilder;

    .line 121
    .line 122
    invoke-direct {v1, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    iget-object p1, p1, Li2/j;->f:Ljava/lang/String;

    .line 126
    .line 127
    invoke-static {v1, p1, v3}, Lk/d0;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object p1

    .line 131
    const-string v1, "IN_APP_PURCHASE_INVALID_OLD_PRODUCT"

    .line 132
    .line 133
    invoke-direct {v0, v1, p1, v2}, Li2/b;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 134
    .line 135
    .line 136
    throw v0

    .line 137
    :cond_6
    :goto_2
    iget-object v0, p0, Li2/G;->h:LR1/d;

    .line 138
    .line 139
    if-eqz v0, :cond_21

    .line 140
    .line 141
    new-instance v0, Lb2/a;

    .line 142
    .line 143
    const/16 v3, 0xb

    .line 144
    .line 145
    const/4 v4, 0x0

    .line 146
    invoke-direct {v0, v3, v4}, Lb2/a;-><init>(IZ)V

    .line 147
    .line 148
    .line 149
    iput-object v1, v0, Lb2/a;->g:Ljava/lang/Object;

    .line 150
    .line 151
    invoke-virtual {v1}, Lm0/m;->a()Lm0/j;

    .line 152
    .line 153
    .line 154
    move-result-object v3

    .line 155
    if-eqz v3, :cond_7

    .line 156
    .line 157
    invoke-virtual {v1}, Lm0/m;->a()Lm0/j;

    .line 158
    .line 159
    .line 160
    move-result-object v3

    .line 161
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 162
    .line 163
    .line 164
    invoke-virtual {v1}, Lm0/m;->a()Lm0/j;

    .line 165
    .line 166
    .line 167
    move-result-object v1

    .line 168
    iget-object v1, v1, Lm0/j;->d:Ljava/lang/String;

    .line 169
    .line 170
    if-eqz v1, :cond_7

    .line 171
    .line 172
    iput-object v1, v0, Lb2/a;->h:Ljava/lang/Object;

    .line 173
    .line 174
    :cond_7
    iget-object v1, p1, Li2/j;->c:Ljava/lang/String;

    .line 175
    .line 176
    if-eqz v1, :cond_9

    .line 177
    .line 178
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 179
    .line 180
    .line 181
    move-result v3

    .line 182
    if-nez v3, :cond_8

    .line 183
    .line 184
    iput-object v1, v0, Lb2/a;->h:Ljava/lang/Object;

    .line 185
    .line 186
    goto :goto_3

    .line 187
    :cond_8
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 188
    .line 189
    const-string v0, "offerToken can not be empty"

    .line 190
    .line 191
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 192
    .line 193
    .line 194
    throw p1

    .line 195
    :cond_9
    :goto_3
    new-instance v1, Ljava/util/ArrayList;

    .line 196
    .line 197
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 198
    .line 199
    .line 200
    iget-object v3, v0, Lb2/a;->g:Ljava/lang/Object;

    .line 201
    .line 202
    check-cast v3, Lm0/m;

    .line 203
    .line 204
    iget-object v3, v3, Lm0/m;->j:Ljava/util/ArrayList;

    .line 205
    .line 206
    if-eqz v3, :cond_b

    .line 207
    .line 208
    iget-object v3, v0, Lb2/a;->h:Ljava/lang/Object;

    .line 209
    .line 210
    check-cast v3, Ljava/lang/String;

    .line 211
    .line 212
    if-eqz v3, :cond_a

    .line 213
    .line 214
    goto :goto_4

    .line 215
    :cond_a
    new-instance p1, Ljava/lang/NullPointerException;

    .line 216
    .line 217
    const-string v0, "offerToken is required for constructing ProductDetailsParams for subscriptions."

    .line 218
    .line 219
    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 220
    .line 221
    .line 222
    throw p1

    .line 223
    :cond_b
    :goto_4
    new-instance v3, Lm0/e;

    .line 224
    .line 225
    invoke-direct {v3, v0}, Lm0/e;-><init>(Lb2/a;)V

    .line 226
    .line 227
    .line 228
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 229
    .line 230
    .line 231
    new-instance v0, Lm0/f;

    .line 232
    .line 233
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 234
    .line 235
    .line 236
    const/4 v3, 0x0

    .line 237
    iput v3, v0, Lm0/f;->c:I

    .line 238
    .line 239
    const/4 v4, 0x1

    .line 240
    iput-boolean v4, v0, Lm0/f;->b:Z

    .line 241
    .line 242
    new-instance v5, Ljava/util/ArrayList;

    .line 243
    .line 244
    invoke-direct {v5, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 245
    .line 246
    .line 247
    iget-object v1, p1, Li2/j;->d:Ljava/lang/String;

    .line 248
    .line 249
    if-eqz v1, :cond_c

    .line 250
    .line 251
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    .line 252
    .line 253
    .line 254
    move-result v1

    .line 255
    if-nez v1, :cond_c

    .line 256
    .line 257
    iget-object v1, p1, Li2/j;->d:Ljava/lang/String;

    .line 258
    .line 259
    goto :goto_5

    .line 260
    :cond_c
    move-object v1, v2

    .line 261
    :goto_5
    iget-object v7, p1, Li2/j;->e:Ljava/lang/String;

    .line 262
    .line 263
    if-eqz v7, :cond_d

    .line 264
    .line 265
    invoke-virtual {v7}, Ljava/lang/String;->isEmpty()Z

    .line 266
    .line 267
    .line 268
    move-result v7

    .line 269
    if-nez v7, :cond_d

    .line 270
    .line 271
    iget-object v7, p1, Li2/j;->e:Ljava/lang/String;

    .line 272
    .line 273
    goto :goto_6

    .line 274
    :cond_d
    move-object v7, v2

    .line 275
    :goto_6
    iget-object v8, p1, Li2/j;->f:Ljava/lang/String;

    .line 276
    .line 277
    if-eqz v8, :cond_18

    .line 278
    .line 279
    invoke-virtual {v8}, Ljava/lang/String;->isEmpty()Z

    .line 280
    .line 281
    .line 282
    move-result v8

    .line 283
    if-nez v8, :cond_18

    .line 284
    .line 285
    iget-object v8, p1, Li2/j;->g:Ljava/lang/String;

    .line 286
    .line 287
    if-eqz v8, :cond_18

    .line 288
    .line 289
    iget-object p1, p1, Li2/j;->b:Li2/B;

    .line 290
    .line 291
    if-eq p1, v6, :cond_10

    .line 292
    .line 293
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 294
    .line 295
    .line 296
    move-result p1

    .line 297
    if-eq p1, v4, :cond_f

    .line 298
    .line 299
    const/4 v0, 0x2

    .line 300
    if-eq p1, v0, :cond_11

    .line 301
    .line 302
    const/4 v0, 0x3

    .line 303
    if-eq p1, v0, :cond_11

    .line 304
    .line 305
    const/4 v0, 0x4

    .line 306
    if-eq p1, v0, :cond_e

    .line 307
    .line 308
    const/4 v0, 0x5

    .line 309
    if-eq p1, v0, :cond_11

    .line 310
    .line 311
    goto :goto_7

    .line 312
    :cond_e
    const/4 v0, 0x6

    .line 313
    goto :goto_8

    .line 314
    :cond_f
    move v0, v4

    .line 315
    goto :goto_8

    .line 316
    :cond_10
    :goto_7
    move v0, v3

    .line 317
    :cond_11
    :goto_8
    invoke-static {v8}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 318
    .line 319
    .line 320
    move-result p1

    .line 321
    if-eqz p1, :cond_12

    .line 322
    .line 323
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 324
    .line 325
    .line 326
    move-result p1

    .line 327
    if-nez p1, :cond_13

    .line 328
    .line 329
    :cond_12
    move p1, v4

    .line 330
    goto :goto_9

    .line 331
    :cond_13
    move p1, v3

    .line 332
    :goto_9
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 333
    .line 334
    .line 335
    move-result v2

    .line 336
    if-eqz p1, :cond_15

    .line 337
    .line 338
    if-eqz v2, :cond_14

    .line 339
    .line 340
    goto :goto_a

    .line 341
    :cond_14
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 342
    .line 343
    const-string v0, "Please provide Old SKU purchase information(token/id) or original external transaction id, not both."

    .line 344
    .line 345
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 346
    .line 347
    .line 348
    throw p1

    .line 349
    :cond_15
    :goto_a
    if-nez p1, :cond_17

    .line 350
    .line 351
    if-nez v2, :cond_16

    .line 352
    .line 353
    goto :goto_b

    .line 354
    :cond_16
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 355
    .line 356
    const-string v0, "Old SKU purchase information(token/id) or original external transaction id must be provided."

    .line 357
    .line 358
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 359
    .line 360
    .line 361
    throw p1

    .line 362
    :cond_17
    :goto_b
    new-instance p1, Lm0/g;

    .line 363
    .line 364
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 365
    .line 366
    .line 367
    iput-object v8, p1, Lm0/g;->b:Ljava/lang/String;

    .line 368
    .line 369
    iput v0, p1, Lm0/g;->a:I

    .line 370
    .line 371
    new-instance v0, Lm0/f;

    .line 372
    .line 373
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 374
    .line 375
    .line 376
    iget-object v2, p1, Lm0/g;->b:Ljava/lang/String;

    .line 377
    .line 378
    iput-object v2, v0, Lm0/f;->a:Ljava/lang/String;

    .line 379
    .line 380
    iget p1, p1, Lm0/g;->a:I

    .line 381
    .line 382
    iput p1, v0, Lm0/f;->c:I

    .line 383
    .line 384
    :cond_18
    iget-object p1, p0, Li2/G;->f:Lm0/d;

    .line 385
    .line 386
    iget-object v2, p0, Li2/G;->h:LR1/d;

    .line 387
    .line 388
    invoke-virtual {v5}, Ljava/util/ArrayList;->isEmpty()Z

    .line 389
    .line 390
    .line 391
    move-result v6

    .line 392
    if-nez v6, :cond_20

    .line 393
    .line 394
    new-instance v8, Lm0/E;

    .line 395
    .line 396
    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    .line 397
    .line 398
    .line 399
    invoke-virtual {v5, v8}, Ljava/util/ArrayList;->forEach(Ljava/util/function/Consumer;)V

    .line 400
    .line 401
    .line 402
    new-instance v8, LF0/m;

    .line 403
    .line 404
    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    .line 405
    .line 406
    .line 407
    if-nez v6, :cond_19

    .line 408
    .line 409
    invoke-virtual {v5, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 410
    .line 411
    .line 412
    move-result-object v6

    .line 413
    check-cast v6, Lm0/e;

    .line 414
    .line 415
    iget-object v6, v6, Lm0/e;->a:Lm0/m;

    .line 416
    .line 417
    invoke-virtual {v6}, Lm0/m;->d()Ljava/lang/String;

    .line 418
    .line 419
    .line 420
    move-result-object v6

    .line 421
    invoke-virtual {v6}, Ljava/lang/String;->isEmpty()Z

    .line 422
    .line 423
    .line 424
    move-result v6

    .line 425
    if-nez v6, :cond_19

    .line 426
    .line 427
    move v3, v4

    .line 428
    :cond_19
    iput-boolean v3, v8, LF0/m;->a:Z

    .line 429
    .line 430
    iput-object v1, v8, LF0/m;->b:Ljava/lang/Object;

    .line 431
    .line 432
    iput-object v7, v8, LF0/m;->c:Ljava/lang/Object;

    .line 433
    .line 434
    iget-object v1, v0, Lm0/f;->a:Ljava/lang/String;

    .line 435
    .line 436
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 437
    .line 438
    .line 439
    move-result v1

    .line 440
    const/4 v3, 0x0

    .line 441
    const/4 v4, 0x1

    .line 442
    if-eqz v1, :cond_1b

    .line 443
    .line 444
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 445
    .line 446
    .line 447
    move-result v1

    .line 448
    if-nez v1, :cond_1a

    .line 449
    .line 450
    goto :goto_c

    .line 451
    :cond_1a
    const/4 v4, 0x0

    .line 452
    :cond_1b
    :goto_c
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 453
    .line 454
    .line 455
    move-result v1

    .line 456
    if-eqz v4, :cond_1d

    .line 457
    .line 458
    if-eqz v1, :cond_1c

    .line 459
    .line 460
    goto :goto_d

    .line 461
    :cond_1c
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 462
    .line 463
    const-string v0, "Please provide Old SKU purchase information(token/id) or original external transaction id, not both."

    .line 464
    .line 465
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 466
    .line 467
    .line 468
    throw p1

    .line 469
    :cond_1d
    :goto_d
    iget-boolean v3, v0, Lm0/f;->b:Z

    .line 470
    .line 471
    if-nez v3, :cond_1f

    .line 472
    .line 473
    if-nez v4, :cond_1f

    .line 474
    .line 475
    if-nez v1, :cond_1e

    .line 476
    .line 477
    goto :goto_e

    .line 478
    :cond_1e
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 479
    .line 480
    const-string v0, "Old SKU purchase information(token/id) or original external transaction id must be provided."

    .line 481
    .line 482
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 483
    .line 484
    .line 485
    throw p1

    .line 486
    :cond_1f
    :goto_e
    new-instance v1, Lm0/g;

    .line 487
    .line 488
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 489
    .line 490
    .line 491
    iget-object v3, v0, Lm0/f;->a:Ljava/lang/String;

    .line 492
    .line 493
    iput-object v3, v1, Lm0/g;->b:Ljava/lang/String;

    .line 494
    .line 495
    iget v0, v0, Lm0/f;->c:I

    .line 496
    .line 497
    iput v0, v1, Lm0/g;->a:I

    .line 498
    .line 499
    iput-object v1, v8, LF0/m;->d:Ljava/lang/Object;

    .line 500
    .line 501
    new-instance v0, Ljava/util/ArrayList;

    .line 502
    .line 503
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 504
    .line 505
    .line 506
    iput-object v0, v8, LF0/m;->f:Ljava/lang/Object;

    .line 507
    .line 508
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/D;->p(Ljava/util/List;)Lcom/google/android/gms/internal/play_billing/D;

    .line 509
    .line 510
    .line 511
    move-result-object v0

    .line 512
    iput-object v0, v8, LF0/m;->e:Ljava/lang/Object;

    .line 513
    .line 514
    invoke-virtual {p1, v2, v8}, Lm0/d;->h(LR1/d;LF0/m;)Lm0/h;

    .line 515
    .line 516
    .line 517
    move-result-object p1

    .line 518
    invoke-static {p1}, LM0/a;->s(Lm0/h;)Li2/l;

    .line 519
    .line 520
    .line 521
    move-result-object p1

    .line 522
    return-object p1

    .line 523
    :cond_20
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 524
    .line 525
    const-string v0, "Details of the products must be provided."

    .line 526
    .line 527
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 528
    .line 529
    .line 530
    throw p1

    .line 531
    :cond_21
    new-instance v0, Li2/b;

    .line 532
    .line 533
    new-instance v1, Ljava/lang/StringBuilder;

    .line 534
    .line 535
    invoke-direct {v1, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 536
    .line 537
    .line 538
    iget-object p1, p1, Li2/j;->a:Ljava/lang/String;

    .line 539
    .line 540
    const-string v3, " are not available. This method must be run with the app in foreground."

    .line 541
    .line 542
    invoke-static {v1, p1, v3}, Lk/d0;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 543
    .line 544
    .line 545
    move-result-object p1

    .line 546
    const-string v1, "ACTIVITY_UNAVAILABLE"

    .line 547
    .line 548
    invoke-direct {v0, v1, p1, v2}, Li2/b;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 549
    .line 550
    .line 551
    throw v0

    .line 552
    :cond_22
    new-instance v0, Li2/b;

    .line 553
    .line 554
    new-instance v1, Ljava/lang/StringBuilder;

    .line 555
    .line 556
    invoke-direct {v1, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 557
    .line 558
    .line 559
    iget-object p1, p1, Li2/j;->a:Ljava/lang/String;

    .line 560
    .line 561
    invoke-static {v1, p1, v3}, Lk/d0;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 562
    .line 563
    .line 564
    move-result-object p1

    .line 565
    const-string v1, "NOT_FOUND"

    .line 566
    .line 567
    invoke-direct {v0, v1, p1, v2}, Li2/b;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 568
    .line 569
    .line 570
    throw v0

    .line 571
    :cond_23
    invoke-static {}, Li2/G;->a()Li2/b;

    .line 572
    .line 573
    .line 574
    move-result-object p1

    .line 575
    throw p1
.end method

.method public final onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onActivityDestroyed(Landroid/app/Activity;)V
    .locals 1

    .line 1
    iget-object v0, p0, Li2/G;->h:LR1/d;

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Li2/G;->i:Landroid/content/Context;

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    check-cast p1, Landroid/app/Application;

    .line 10
    .line 11
    invoke-virtual {p1, p0}, Landroid/app/Application;->unregisterActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V

    .line 12
    .line 13
    .line 14
    iget-object p1, p0, Li2/G;->f:Lm0/d;

    .line 15
    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    invoke-virtual {p1}, Lm0/d;->d()V

    .line 19
    .line 20
    .line 21
    const/4 p1, 0x0

    .line 22
    iput-object p1, p0, Li2/G;->f:Lm0/d;

    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method public final onActivityPaused(Landroid/app/Activity;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onActivityResumed(Landroid/app/Activity;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onActivityStarted(Landroid/app/Activity;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onActivityStopped(Landroid/app/Activity;)V
    .locals 0

    .line 1
    return-void
.end method
