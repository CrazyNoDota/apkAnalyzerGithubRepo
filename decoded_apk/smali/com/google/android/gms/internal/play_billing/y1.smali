.class public final Lcom/google/android/gms/internal/play_billing/y1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/play_billing/F1;


# static fields
.field public static final j:[I

.field public static final k:Lsun/misc/Unsafe;


# instance fields
.field public final a:[I

.field public final b:[Ljava/lang/Object;

.field public final c:I

.field public final d:I

.field public final e:Lcom/google/android/gms/internal/play_billing/U0;

.field public final f:[I

.field public final g:I

.field public final h:I

.field public final i:Lcom/google/android/gms/internal/play_billing/g1;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [I

    .line 3
    .line 4
    sput-object v0, Lcom/google/android/gms/internal/play_billing/y1;->j:[I

    .line 5
    .line 6
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/O1;->j()Lsun/misc/Unsafe;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sput-object v0, Lcom/google/android/gms/internal/play_billing/y1;->k:Lsun/misc/Unsafe;

    .line 11
    .line 12
    return-void
.end method

.method public constructor <init>([I[Ljava/lang/Object;IILcom/google/android/gms/internal/play_billing/U0;[IIILcom/google/android/gms/internal/play_billing/g1;Lcom/google/android/gms/internal/play_billing/g1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/google/android/gms/internal/play_billing/y1;->a:[I

    .line 5
    .line 6
    iput-object p2, p0, Lcom/google/android/gms/internal/play_billing/y1;->b:[Ljava/lang/Object;

    .line 7
    .line 8
    iput p3, p0, Lcom/google/android/gms/internal/play_billing/y1;->c:I

    .line 9
    .line 10
    iput p4, p0, Lcom/google/android/gms/internal/play_billing/y1;->d:I

    .line 11
    .line 12
    iput-object p6, p0, Lcom/google/android/gms/internal/play_billing/y1;->f:[I

    .line 13
    .line 14
    iput p7, p0, Lcom/google/android/gms/internal/play_billing/y1;->g:I

    .line 15
    .line 16
    iput p8, p0, Lcom/google/android/gms/internal/play_billing/y1;->h:I

    .line 17
    .line 18
    iput-object p9, p0, Lcom/google/android/gms/internal/play_billing/y1;->i:Lcom/google/android/gms/internal/play_billing/g1;

    .line 19
    .line 20
    iput-object p5, p0, Lcom/google/android/gms/internal/play_billing/y1;->e:Lcom/google/android/gms/internal/play_billing/U0;

    .line 21
    .line 22
    return-void
.end method

.method public static E(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;
    .locals 5

    .line 1
    :try_start_0
    invoke-virtual {p0, p1}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 2
    .line 3
    .line 4
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/NoSuchFieldException; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    return-object p0

    .line 6
    :catch_0
    invoke-virtual {p0}, Ljava/lang/Class;->getDeclaredFields()[Ljava/lang/reflect/Field;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    array-length v1, v0

    .line 11
    const/4 v2, 0x0

    .line 12
    :goto_0
    if-ge v2, v1, :cond_1

    .line 13
    .line 14
    aget-object v3, v0, v2

    .line 15
    .line 16
    invoke-virtual {v3}, Ljava/lang/reflect/Field;->getName()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v4

    .line 20
    invoke-virtual {p1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v4

    .line 24
    if-eqz v4, :cond_0

    .line 25
    .line 26
    return-object v3

    .line 27
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    new-instance v1, Ljava/lang/RuntimeException;

    .line 31
    .line 32
    invoke-virtual {p0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    invoke-static {v0}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    new-instance v2, Ljava/lang/StringBuilder;

    .line 41
    .line 42
    const-string v3, "Field "

    .line 43
    .line 44
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    const-string p1, " for "

    .line 51
    .line 52
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    const-string p0, " not found. Known fields are "

    .line 59
    .line 60
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    invoke-direct {v1, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    throw v1
.end method

.method public static r(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return p0

    .line 5
    :cond_0
    instance-of v0, p0, Lcom/google/android/gms/internal/play_billing/i1;

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    check-cast p0, Lcom/google/android/gms/internal/play_billing/i1;

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/google/android/gms/internal/play_billing/i1;->c()Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0

    .line 16
    :cond_1
    const/4 p0, 0x1

    .line 17
    return p0
.end method

.method public static u(Lcom/google/android/gms/internal/play_billing/E1;Lcom/google/android/gms/internal/play_billing/g1;Lcom/google/android/gms/internal/play_billing/g1;)Lcom/google/android/gms/internal/play_billing/y1;
    .locals 33

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    instance-of v1, v0, Lcom/google/android/gms/internal/play_billing/E1;

    .line 4
    .line 5
    if-eqz v1, :cond_37

    .line 6
    .line 7
    invoke-virtual/range {p0 .. p0}, Lcom/google/android/gms/internal/play_billing/E1;->c()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    const/4 v3, 0x0

    .line 16
    invoke-virtual {v1, v3}, Ljava/lang/String;->charAt(I)C

    .line 17
    .line 18
    .line 19
    move-result v4

    .line 20
    const v6, 0xd800

    .line 21
    .line 22
    .line 23
    if-lt v4, v6, :cond_0

    .line 24
    .line 25
    const/4 v4, 0x1

    .line 26
    :goto_0
    add-int/lit8 v7, v4, 0x1

    .line 27
    .line 28
    invoke-virtual {v1, v4}, Ljava/lang/String;->charAt(I)C

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    if-lt v4, v6, :cond_1

    .line 33
    .line 34
    move v4, v7

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/4 v7, 0x1

    .line 37
    :cond_1
    add-int/lit8 v4, v7, 0x1

    .line 38
    .line 39
    invoke-virtual {v1, v7}, Ljava/lang/String;->charAt(I)C

    .line 40
    .line 41
    .line 42
    move-result v7

    .line 43
    if-lt v7, v6, :cond_3

    .line 44
    .line 45
    and-int/lit16 v7, v7, 0x1fff

    .line 46
    .line 47
    const/16 v9, 0xd

    .line 48
    .line 49
    :goto_1
    add-int/lit8 v10, v4, 0x1

    .line 50
    .line 51
    invoke-virtual {v1, v4}, Ljava/lang/String;->charAt(I)C

    .line 52
    .line 53
    .line 54
    move-result v4

    .line 55
    if-lt v4, v6, :cond_2

    .line 56
    .line 57
    and-int/lit16 v4, v4, 0x1fff

    .line 58
    .line 59
    shl-int/2addr v4, v9

    .line 60
    or-int/2addr v7, v4

    .line 61
    add-int/lit8 v9, v9, 0xd

    .line 62
    .line 63
    move v4, v10

    .line 64
    goto :goto_1

    .line 65
    :cond_2
    shl-int/2addr v4, v9

    .line 66
    or-int/2addr v7, v4

    .line 67
    move v4, v10

    .line 68
    :cond_3
    if-nez v7, :cond_4

    .line 69
    .line 70
    sget-object v7, Lcom/google/android/gms/internal/play_billing/y1;->j:[I

    .line 71
    .line 72
    move v9, v3

    .line 73
    move v11, v9

    .line 74
    move v12, v11

    .line 75
    move v13, v12

    .line 76
    move v14, v13

    .line 77
    move/from16 v16, v14

    .line 78
    .line 79
    move-object v15, v7

    .line 80
    move/from16 v7, v16

    .line 81
    .line 82
    goto/16 :goto_a

    .line 83
    .line 84
    :cond_4
    add-int/lit8 v7, v4, 0x1

    .line 85
    .line 86
    invoke-virtual {v1, v4}, Ljava/lang/String;->charAt(I)C

    .line 87
    .line 88
    .line 89
    move-result v4

    .line 90
    if-lt v4, v6, :cond_6

    .line 91
    .line 92
    and-int/lit16 v4, v4, 0x1fff

    .line 93
    .line 94
    const/16 v9, 0xd

    .line 95
    .line 96
    :goto_2
    add-int/lit8 v10, v7, 0x1

    .line 97
    .line 98
    invoke-virtual {v1, v7}, Ljava/lang/String;->charAt(I)C

    .line 99
    .line 100
    .line 101
    move-result v7

    .line 102
    if-lt v7, v6, :cond_5

    .line 103
    .line 104
    and-int/lit16 v7, v7, 0x1fff

    .line 105
    .line 106
    shl-int/2addr v7, v9

    .line 107
    or-int/2addr v4, v7

    .line 108
    add-int/lit8 v9, v9, 0xd

    .line 109
    .line 110
    move v7, v10

    .line 111
    goto :goto_2

    .line 112
    :cond_5
    shl-int/2addr v7, v9

    .line 113
    or-int/2addr v4, v7

    .line 114
    move v7, v10

    .line 115
    :cond_6
    add-int/lit8 v9, v7, 0x1

    .line 116
    .line 117
    invoke-virtual {v1, v7}, Ljava/lang/String;->charAt(I)C

    .line 118
    .line 119
    .line 120
    move-result v7

    .line 121
    if-lt v7, v6, :cond_8

    .line 122
    .line 123
    and-int/lit16 v7, v7, 0x1fff

    .line 124
    .line 125
    const/16 v10, 0xd

    .line 126
    .line 127
    :goto_3
    add-int/lit8 v11, v9, 0x1

    .line 128
    .line 129
    invoke-virtual {v1, v9}, Ljava/lang/String;->charAt(I)C

    .line 130
    .line 131
    .line 132
    move-result v9

    .line 133
    if-lt v9, v6, :cond_7

    .line 134
    .line 135
    and-int/lit16 v9, v9, 0x1fff

    .line 136
    .line 137
    shl-int/2addr v9, v10

    .line 138
    or-int/2addr v7, v9

    .line 139
    add-int/lit8 v10, v10, 0xd

    .line 140
    .line 141
    move v9, v11

    .line 142
    goto :goto_3

    .line 143
    :cond_7
    shl-int/2addr v9, v10

    .line 144
    or-int/2addr v7, v9

    .line 145
    move v9, v11

    .line 146
    :cond_8
    add-int/lit8 v10, v9, 0x1

    .line 147
    .line 148
    invoke-virtual {v1, v9}, Ljava/lang/String;->charAt(I)C

    .line 149
    .line 150
    .line 151
    move-result v9

    .line 152
    if-lt v9, v6, :cond_a

    .line 153
    .line 154
    and-int/lit16 v9, v9, 0x1fff

    .line 155
    .line 156
    const/16 v11, 0xd

    .line 157
    .line 158
    :goto_4
    add-int/lit8 v12, v10, 0x1

    .line 159
    .line 160
    invoke-virtual {v1, v10}, Ljava/lang/String;->charAt(I)C

    .line 161
    .line 162
    .line 163
    move-result v10

    .line 164
    if-lt v10, v6, :cond_9

    .line 165
    .line 166
    and-int/lit16 v10, v10, 0x1fff

    .line 167
    .line 168
    shl-int/2addr v10, v11

    .line 169
    or-int/2addr v9, v10

    .line 170
    add-int/lit8 v11, v11, 0xd

    .line 171
    .line 172
    move v10, v12

    .line 173
    goto :goto_4

    .line 174
    :cond_9
    shl-int/2addr v10, v11

    .line 175
    or-int/2addr v9, v10

    .line 176
    move v10, v12

    .line 177
    :cond_a
    add-int/lit8 v11, v10, 0x1

    .line 178
    .line 179
    invoke-virtual {v1, v10}, Ljava/lang/String;->charAt(I)C

    .line 180
    .line 181
    .line 182
    move-result v10

    .line 183
    if-lt v10, v6, :cond_c

    .line 184
    .line 185
    and-int/lit16 v10, v10, 0x1fff

    .line 186
    .line 187
    const/16 v12, 0xd

    .line 188
    .line 189
    :goto_5
    add-int/lit8 v13, v11, 0x1

    .line 190
    .line 191
    invoke-virtual {v1, v11}, Ljava/lang/String;->charAt(I)C

    .line 192
    .line 193
    .line 194
    move-result v11

    .line 195
    if-lt v11, v6, :cond_b

    .line 196
    .line 197
    and-int/lit16 v11, v11, 0x1fff

    .line 198
    .line 199
    shl-int/2addr v11, v12

    .line 200
    or-int/2addr v10, v11

    .line 201
    add-int/lit8 v12, v12, 0xd

    .line 202
    .line 203
    move v11, v13

    .line 204
    goto :goto_5

    .line 205
    :cond_b
    shl-int/2addr v11, v12

    .line 206
    or-int/2addr v10, v11

    .line 207
    move v11, v13

    .line 208
    :cond_c
    add-int/lit8 v12, v11, 0x1

    .line 209
    .line 210
    invoke-virtual {v1, v11}, Ljava/lang/String;->charAt(I)C

    .line 211
    .line 212
    .line 213
    move-result v11

    .line 214
    if-lt v11, v6, :cond_e

    .line 215
    .line 216
    and-int/lit16 v11, v11, 0x1fff

    .line 217
    .line 218
    const/16 v13, 0xd

    .line 219
    .line 220
    :goto_6
    add-int/lit8 v14, v12, 0x1

    .line 221
    .line 222
    invoke-virtual {v1, v12}, Ljava/lang/String;->charAt(I)C

    .line 223
    .line 224
    .line 225
    move-result v12

    .line 226
    if-lt v12, v6, :cond_d

    .line 227
    .line 228
    and-int/lit16 v12, v12, 0x1fff

    .line 229
    .line 230
    shl-int/2addr v12, v13

    .line 231
    or-int/2addr v11, v12

    .line 232
    add-int/lit8 v13, v13, 0xd

    .line 233
    .line 234
    move v12, v14

    .line 235
    goto :goto_6

    .line 236
    :cond_d
    shl-int/2addr v12, v13

    .line 237
    or-int/2addr v11, v12

    .line 238
    move v12, v14

    .line 239
    :cond_e
    add-int/lit8 v13, v12, 0x1

    .line 240
    .line 241
    invoke-virtual {v1, v12}, Ljava/lang/String;->charAt(I)C

    .line 242
    .line 243
    .line 244
    move-result v12

    .line 245
    if-lt v12, v6, :cond_10

    .line 246
    .line 247
    and-int/lit16 v12, v12, 0x1fff

    .line 248
    .line 249
    const/16 v14, 0xd

    .line 250
    .line 251
    :goto_7
    add-int/lit8 v15, v13, 0x1

    .line 252
    .line 253
    invoke-virtual {v1, v13}, Ljava/lang/String;->charAt(I)C

    .line 254
    .line 255
    .line 256
    move-result v13

    .line 257
    if-lt v13, v6, :cond_f

    .line 258
    .line 259
    and-int/lit16 v13, v13, 0x1fff

    .line 260
    .line 261
    shl-int/2addr v13, v14

    .line 262
    or-int/2addr v12, v13

    .line 263
    add-int/lit8 v14, v14, 0xd

    .line 264
    .line 265
    move v13, v15

    .line 266
    goto :goto_7

    .line 267
    :cond_f
    shl-int/2addr v13, v14

    .line 268
    or-int/2addr v12, v13

    .line 269
    move v13, v15

    .line 270
    :cond_10
    add-int/lit8 v14, v13, 0x1

    .line 271
    .line 272
    invoke-virtual {v1, v13}, Ljava/lang/String;->charAt(I)C

    .line 273
    .line 274
    .line 275
    move-result v13

    .line 276
    if-lt v13, v6, :cond_12

    .line 277
    .line 278
    and-int/lit16 v13, v13, 0x1fff

    .line 279
    .line 280
    const/16 v15, 0xd

    .line 281
    .line 282
    :goto_8
    add-int/lit8 v16, v14, 0x1

    .line 283
    .line 284
    invoke-virtual {v1, v14}, Ljava/lang/String;->charAt(I)C

    .line 285
    .line 286
    .line 287
    move-result v14

    .line 288
    if-lt v14, v6, :cond_11

    .line 289
    .line 290
    and-int/lit16 v14, v14, 0x1fff

    .line 291
    .line 292
    shl-int/2addr v14, v15

    .line 293
    or-int/2addr v13, v14

    .line 294
    add-int/lit8 v15, v15, 0xd

    .line 295
    .line 296
    move/from16 v14, v16

    .line 297
    .line 298
    goto :goto_8

    .line 299
    :cond_11
    shl-int/2addr v14, v15

    .line 300
    or-int/2addr v13, v14

    .line 301
    move/from16 v14, v16

    .line 302
    .line 303
    :cond_12
    add-int/lit8 v15, v14, 0x1

    .line 304
    .line 305
    invoke-virtual {v1, v14}, Ljava/lang/String;->charAt(I)C

    .line 306
    .line 307
    .line 308
    move-result v14

    .line 309
    if-lt v14, v6, :cond_14

    .line 310
    .line 311
    and-int/lit16 v14, v14, 0x1fff

    .line 312
    .line 313
    const/16 v16, 0xd

    .line 314
    .line 315
    :goto_9
    add-int/lit8 v17, v15, 0x1

    .line 316
    .line 317
    invoke-virtual {v1, v15}, Ljava/lang/String;->charAt(I)C

    .line 318
    .line 319
    .line 320
    move-result v15

    .line 321
    if-lt v15, v6, :cond_13

    .line 322
    .line 323
    and-int/lit16 v15, v15, 0x1fff

    .line 324
    .line 325
    shl-int v15, v15, v16

    .line 326
    .line 327
    or-int/2addr v14, v15

    .line 328
    add-int/lit8 v16, v16, 0xd

    .line 329
    .line 330
    move/from16 v15, v17

    .line 331
    .line 332
    goto :goto_9

    .line 333
    :cond_13
    shl-int v15, v15, v16

    .line 334
    .line 335
    or-int/2addr v14, v15

    .line 336
    move/from16 v15, v17

    .line 337
    .line 338
    :cond_14
    add-int v16, v14, v12

    .line 339
    .line 340
    add-int v13, v16, v13

    .line 341
    .line 342
    add-int v16, v4, v4

    .line 343
    .line 344
    add-int v16, v16, v7

    .line 345
    .line 346
    new-array v7, v13, [I

    .line 347
    .line 348
    move v13, v9

    .line 349
    move/from16 v9, v16

    .line 350
    .line 351
    move/from16 v16, v14

    .line 352
    .line 353
    move v14, v10

    .line 354
    move-object/from16 v32, v7

    .line 355
    .line 356
    move v7, v4

    .line 357
    move v4, v15

    .line 358
    move-object/from16 v15, v32

    .line 359
    .line 360
    :goto_a
    sget-object v10, Lcom/google/android/gms/internal/play_billing/y1;->k:Lsun/misc/Unsafe;

    .line 361
    .line 362
    invoke-virtual/range {p0 .. p0}, Lcom/google/android/gms/internal/play_billing/E1;->d()[Ljava/lang/Object;

    .line 363
    .line 364
    .line 365
    move-result-object v17

    .line 366
    invoke-virtual/range {p0 .. p0}, Lcom/google/android/gms/internal/play_billing/E1;->a()Lcom/google/android/gms/internal/play_billing/U0;

    .line 367
    .line 368
    .line 369
    move-result-object v18

    .line 370
    invoke-virtual/range {v18 .. v18}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 371
    .line 372
    .line 373
    move-result-object v3

    .line 374
    add-int v18, v16, v12

    .line 375
    .line 376
    add-int v12, v11, v11

    .line 377
    .line 378
    mul-int/lit8 v11, v11, 0x3

    .line 379
    .line 380
    new-array v11, v11, [I

    .line 381
    .line 382
    new-array v12, v12, [Ljava/lang/Object;

    .line 383
    .line 384
    move/from16 v22, v16

    .line 385
    .line 386
    move/from16 v23, v18

    .line 387
    .line 388
    const/16 v20, 0x0

    .line 389
    .line 390
    const/16 v21, 0x0

    .line 391
    .line 392
    :goto_b
    if-ge v4, v2, :cond_36

    .line 393
    .line 394
    add-int/lit8 v24, v4, 0x1

    .line 395
    .line 396
    invoke-virtual {v1, v4}, Ljava/lang/String;->charAt(I)C

    .line 397
    .line 398
    .line 399
    move-result v4

    .line 400
    if-lt v4, v6, :cond_16

    .line 401
    .line 402
    and-int/lit16 v4, v4, 0x1fff

    .line 403
    .line 404
    move/from16 v8, v24

    .line 405
    .line 406
    const/16 v24, 0xd

    .line 407
    .line 408
    :goto_c
    add-int/lit8 v25, v8, 0x1

    .line 409
    .line 410
    invoke-virtual {v1, v8}, Ljava/lang/String;->charAt(I)C

    .line 411
    .line 412
    .line 413
    move-result v8

    .line 414
    if-lt v8, v6, :cond_15

    .line 415
    .line 416
    and-int/lit16 v8, v8, 0x1fff

    .line 417
    .line 418
    shl-int v8, v8, v24

    .line 419
    .line 420
    or-int/2addr v4, v8

    .line 421
    add-int/lit8 v24, v24, 0xd

    .line 422
    .line 423
    move/from16 v8, v25

    .line 424
    .line 425
    goto :goto_c

    .line 426
    :cond_15
    shl-int v8, v8, v24

    .line 427
    .line 428
    or-int/2addr v4, v8

    .line 429
    move/from16 v8, v25

    .line 430
    .line 431
    goto :goto_d

    .line 432
    :cond_16
    move/from16 v8, v24

    .line 433
    .line 434
    :goto_d
    add-int/lit8 v24, v8, 0x1

    .line 435
    .line 436
    invoke-virtual {v1, v8}, Ljava/lang/String;->charAt(I)C

    .line 437
    .line 438
    .line 439
    move-result v8

    .line 440
    if-lt v8, v6, :cond_18

    .line 441
    .line 442
    and-int/lit16 v8, v8, 0x1fff

    .line 443
    .line 444
    move/from16 v5, v24

    .line 445
    .line 446
    const/16 v24, 0xd

    .line 447
    .line 448
    :goto_e
    add-int/lit8 v26, v5, 0x1

    .line 449
    .line 450
    invoke-virtual {v1, v5}, Ljava/lang/String;->charAt(I)C

    .line 451
    .line 452
    .line 453
    move-result v5

    .line 454
    if-lt v5, v6, :cond_17

    .line 455
    .line 456
    and-int/lit16 v5, v5, 0x1fff

    .line 457
    .line 458
    shl-int v5, v5, v24

    .line 459
    .line 460
    or-int/2addr v8, v5

    .line 461
    add-int/lit8 v24, v24, 0xd

    .line 462
    .line 463
    move/from16 v5, v26

    .line 464
    .line 465
    goto :goto_e

    .line 466
    :cond_17
    shl-int v5, v5, v24

    .line 467
    .line 468
    or-int/2addr v8, v5

    .line 469
    move/from16 v5, v26

    .line 470
    .line 471
    goto :goto_f

    .line 472
    :cond_18
    move/from16 v5, v24

    .line 473
    .line 474
    :goto_f
    and-int/lit16 v6, v8, 0x400

    .line 475
    .line 476
    if-eqz v6, :cond_19

    .line 477
    .line 478
    add-int/lit8 v6, v20, 0x1

    .line 479
    .line 480
    aput v21, v15, v20

    .line 481
    .line 482
    move/from16 v20, v6

    .line 483
    .line 484
    :cond_19
    and-int/lit16 v6, v8, 0xff

    .line 485
    .line 486
    and-int/lit16 v0, v8, 0x800

    .line 487
    .line 488
    move/from16 v26, v2

    .line 489
    .line 490
    const/16 v2, 0x33

    .line 491
    .line 492
    if-lt v6, v2, :cond_23

    .line 493
    .line 494
    add-int/lit8 v2, v5, 0x1

    .line 495
    .line 496
    invoke-virtual {v1, v5}, Ljava/lang/String;->charAt(I)C

    .line 497
    .line 498
    .line 499
    move-result v5

    .line 500
    move/from16 v27, v2

    .line 501
    .line 502
    const v2, 0xd800

    .line 503
    .line 504
    .line 505
    if-lt v5, v2, :cond_1b

    .line 506
    .line 507
    and-int/lit16 v5, v5, 0x1fff

    .line 508
    .line 509
    const/16 v30, 0xd

    .line 510
    .line 511
    move/from16 v32, v27

    .line 512
    .line 513
    move/from16 v27, v5

    .line 514
    .line 515
    move/from16 v5, v32

    .line 516
    .line 517
    :goto_10
    add-int/lit8 v31, v5, 0x1

    .line 518
    .line 519
    invoke-virtual {v1, v5}, Ljava/lang/String;->charAt(I)C

    .line 520
    .line 521
    .line 522
    move-result v5

    .line 523
    if-lt v5, v2, :cond_1a

    .line 524
    .line 525
    and-int/lit16 v2, v5, 0x1fff

    .line 526
    .line 527
    shl-int v2, v2, v30

    .line 528
    .line 529
    or-int v27, v27, v2

    .line 530
    .line 531
    add-int/lit8 v30, v30, 0xd

    .line 532
    .line 533
    move/from16 v5, v31

    .line 534
    .line 535
    const v2, 0xd800

    .line 536
    .line 537
    .line 538
    goto :goto_10

    .line 539
    :cond_1a
    shl-int v2, v5, v30

    .line 540
    .line 541
    or-int v5, v27, v2

    .line 542
    .line 543
    move/from16 v2, v31

    .line 544
    .line 545
    goto :goto_11

    .line 546
    :cond_1b
    move/from16 v2, v27

    .line 547
    .line 548
    :goto_11
    move/from16 v27, v2

    .line 549
    .line 550
    add-int/lit8 v2, v6, -0x33

    .line 551
    .line 552
    move/from16 v30, v14

    .line 553
    .line 554
    const/16 v14, 0x9

    .line 555
    .line 556
    if-eq v2, v14, :cond_1c

    .line 557
    .line 558
    const/16 v14, 0x11

    .line 559
    .line 560
    if-ne v2, v14, :cond_1d

    .line 561
    .line 562
    :cond_1c
    const/4 v14, 0x1

    .line 563
    goto :goto_14

    .line 564
    :cond_1d
    const/16 v14, 0xc

    .line 565
    .line 566
    if-ne v2, v14, :cond_20

    .line 567
    .line 568
    invoke-virtual/range {p0 .. p0}, Lcom/google/android/gms/internal/play_billing/E1;->b()I

    .line 569
    .line 570
    .line 571
    move-result v2

    .line 572
    const/4 v14, 0x1

    .line 573
    if-eq v2, v14, :cond_1f

    .line 574
    .line 575
    if-eqz v0, :cond_1e

    .line 576
    .line 577
    goto :goto_12

    .line 578
    :cond_1e
    const/4 v0, 0x0

    .line 579
    goto :goto_15

    .line 580
    :cond_1f
    :goto_12
    add-int/lit8 v2, v9, 0x1

    .line 581
    .line 582
    div-int/lit8 v25, v21, 0x3

    .line 583
    .line 584
    add-int v25, v25, v25

    .line 585
    .line 586
    add-int/lit8 v25, v25, 0x1

    .line 587
    .line 588
    aget-object v9, v17, v9

    .line 589
    .line 590
    aput-object v9, v12, v25

    .line 591
    .line 592
    :goto_13
    move v9, v2

    .line 593
    goto :goto_15

    .line 594
    :goto_14
    add-int/lit8 v2, v9, 0x1

    .line 595
    .line 596
    div-int/lit8 v25, v21, 0x3

    .line 597
    .line 598
    add-int v25, v25, v25

    .line 599
    .line 600
    add-int/lit8 v28, v25, 0x1

    .line 601
    .line 602
    aget-object v9, v17, v9

    .line 603
    .line 604
    aput-object v9, v12, v28

    .line 605
    .line 606
    goto :goto_13

    .line 607
    :cond_20
    :goto_15
    add-int/2addr v5, v5

    .line 608
    aget-object v2, v17, v5

    .line 609
    .line 610
    instance-of v14, v2, Ljava/lang/reflect/Field;

    .line 611
    .line 612
    if-eqz v14, :cond_21

    .line 613
    .line 614
    check-cast v2, Ljava/lang/reflect/Field;

    .line 615
    .line 616
    :goto_16
    move/from16 v31, v13

    .line 617
    .line 618
    goto :goto_17

    .line 619
    :cond_21
    check-cast v2, Ljava/lang/String;

    .line 620
    .line 621
    invoke-static {v3, v2}, Lcom/google/android/gms/internal/play_billing/y1;->E(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 622
    .line 623
    .line 624
    move-result-object v2

    .line 625
    aput-object v2, v17, v5

    .line 626
    .line 627
    goto :goto_16

    .line 628
    :goto_17
    invoke-virtual {v10, v2}, Lsun/misc/Unsafe;->objectFieldOffset(Ljava/lang/reflect/Field;)J

    .line 629
    .line 630
    .line 631
    move-result-wide v13

    .line 632
    long-to-int v2, v13

    .line 633
    add-int/lit8 v5, v5, 0x1

    .line 634
    .line 635
    aget-object v13, v17, v5

    .line 636
    .line 637
    instance-of v14, v13, Ljava/lang/reflect/Field;

    .line 638
    .line 639
    if-eqz v14, :cond_22

    .line 640
    .line 641
    check-cast v13, Ljava/lang/reflect/Field;

    .line 642
    .line 643
    goto :goto_18

    .line 644
    :cond_22
    check-cast v13, Ljava/lang/String;

    .line 645
    .line 646
    invoke-static {v3, v13}, Lcom/google/android/gms/internal/play_billing/y1;->E(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 647
    .line 648
    .line 649
    move-result-object v13

    .line 650
    aput-object v13, v17, v5

    .line 651
    .line 652
    :goto_18
    invoke-virtual {v10, v13}, Lsun/misc/Unsafe;->objectFieldOffset(Ljava/lang/reflect/Field;)J

    .line 653
    .line 654
    .line 655
    move-result-wide v13

    .line 656
    long-to-int v5, v13

    .line 657
    move/from16 v29, v0

    .line 658
    .line 659
    move-object/from16 v25, v1

    .line 660
    .line 661
    move/from16 v28, v4

    .line 662
    .line 663
    move v14, v5

    .line 664
    move/from16 v4, v27

    .line 665
    .line 666
    const v0, 0xd800

    .line 667
    .line 668
    .line 669
    const/4 v5, 0x0

    .line 670
    goto/16 :goto_24

    .line 671
    .line 672
    :cond_23
    move/from16 v31, v13

    .line 673
    .line 674
    move/from16 v30, v14

    .line 675
    .line 676
    add-int/lit8 v2, v9, 0x1

    .line 677
    .line 678
    aget-object v13, v17, v9

    .line 679
    .line 680
    check-cast v13, Ljava/lang/String;

    .line 681
    .line 682
    invoke-static {v3, v13}, Lcom/google/android/gms/internal/play_billing/y1;->E(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 683
    .line 684
    .line 685
    move-result-object v13

    .line 686
    const/16 v14, 0x9

    .line 687
    .line 688
    if-eq v6, v14, :cond_24

    .line 689
    .line 690
    const/16 v14, 0x11

    .line 691
    .line 692
    if-ne v6, v14, :cond_25

    .line 693
    .line 694
    :cond_24
    move/from16 v28, v4

    .line 695
    .line 696
    const/4 v4, 0x1

    .line 697
    goto/16 :goto_1e

    .line 698
    .line 699
    :cond_25
    const/16 v14, 0x1b

    .line 700
    .line 701
    if-eq v6, v14, :cond_2d

    .line 702
    .line 703
    const/16 v14, 0x31

    .line 704
    .line 705
    if-ne v6, v14, :cond_26

    .line 706
    .line 707
    add-int/lit8 v9, v9, 0x2

    .line 708
    .line 709
    move/from16 v28, v4

    .line 710
    .line 711
    const/4 v4, 0x1

    .line 712
    goto :goto_1d

    .line 713
    :cond_26
    const/16 v14, 0xc

    .line 714
    .line 715
    if-eq v6, v14, :cond_2a

    .line 716
    .line 717
    const/16 v14, 0x1e

    .line 718
    .line 719
    if-eq v6, v14, :cond_2a

    .line 720
    .line 721
    const/16 v14, 0x2c

    .line 722
    .line 723
    if-ne v6, v14, :cond_27

    .line 724
    .line 725
    goto :goto_1a

    .line 726
    :cond_27
    const/16 v14, 0x32

    .line 727
    .line 728
    if-ne v6, v14, :cond_28

    .line 729
    .line 730
    add-int/lit8 v14, v9, 0x2

    .line 731
    .line 732
    add-int/lit8 v28, v22, 0x1

    .line 733
    .line 734
    aput v21, v15, v22

    .line 735
    .line 736
    div-int/lit8 v22, v21, 0x3

    .line 737
    .line 738
    aget-object v2, v17, v2

    .line 739
    .line 740
    add-int v22, v22, v22

    .line 741
    .line 742
    aput-object v2, v12, v22

    .line 743
    .line 744
    if-eqz v0, :cond_29

    .line 745
    .line 746
    add-int/lit8 v22, v22, 0x1

    .line 747
    .line 748
    add-int/lit8 v2, v9, 0x3

    .line 749
    .line 750
    aget-object v9, v17, v14

    .line 751
    .line 752
    aput-object v9, v12, v22

    .line 753
    .line 754
    move/from16 v22, v28

    .line 755
    .line 756
    :cond_28
    :goto_19
    move/from16 v28, v4

    .line 757
    .line 758
    const/4 v4, 0x1

    .line 759
    goto :goto_1f

    .line 760
    :cond_29
    move v2, v14

    .line 761
    move/from16 v22, v28

    .line 762
    .line 763
    const/4 v0, 0x0

    .line 764
    goto :goto_19

    .line 765
    :cond_2a
    :goto_1a
    invoke-virtual/range {p0 .. p0}, Lcom/google/android/gms/internal/play_billing/E1;->b()I

    .line 766
    .line 767
    .line 768
    move-result v14

    .line 769
    move/from16 v28, v4

    .line 770
    .line 771
    const/4 v4, 0x1

    .line 772
    if-eq v14, v4, :cond_2c

    .line 773
    .line 774
    if-eqz v0, :cond_2b

    .line 775
    .line 776
    goto :goto_1b

    .line 777
    :cond_2b
    const/4 v0, 0x0

    .line 778
    goto :goto_1f

    .line 779
    :cond_2c
    :goto_1b
    add-int/lit8 v9, v9, 0x2

    .line 780
    .line 781
    div-int/lit8 v14, v21, 0x3

    .line 782
    .line 783
    add-int/2addr v14, v14

    .line 784
    add-int/2addr v14, v4

    .line 785
    aget-object v2, v17, v2

    .line 786
    .line 787
    aput-object v2, v12, v14

    .line 788
    .line 789
    :goto_1c
    move v2, v9

    .line 790
    goto :goto_1f

    .line 791
    :cond_2d
    move/from16 v28, v4

    .line 792
    .line 793
    const/4 v4, 0x1

    .line 794
    add-int/lit8 v9, v9, 0x2

    .line 795
    .line 796
    :goto_1d
    div-int/lit8 v14, v21, 0x3

    .line 797
    .line 798
    add-int/2addr v14, v14

    .line 799
    add-int/2addr v14, v4

    .line 800
    aget-object v2, v17, v2

    .line 801
    .line 802
    aput-object v2, v12, v14

    .line 803
    .line 804
    goto :goto_1c

    .line 805
    :goto_1e
    div-int/lit8 v9, v21, 0x3

    .line 806
    .line 807
    add-int/2addr v9, v9

    .line 808
    add-int/2addr v9, v4

    .line 809
    invoke-virtual {v13}, Ljava/lang/reflect/Field;->getType()Ljava/lang/Class;

    .line 810
    .line 811
    .line 812
    move-result-object v14

    .line 813
    aput-object v14, v12, v9

    .line 814
    .line 815
    :goto_1f
    invoke-virtual {v10, v13}, Lsun/misc/Unsafe;->objectFieldOffset(Ljava/lang/reflect/Field;)J

    .line 816
    .line 817
    .line 818
    move-result-wide v13

    .line 819
    long-to-int v9, v13

    .line 820
    and-int/lit16 v13, v8, 0x1000

    .line 821
    .line 822
    const v14, 0xfffff

    .line 823
    .line 824
    .line 825
    if-eqz v13, :cond_31

    .line 826
    .line 827
    const/16 v13, 0x11

    .line 828
    .line 829
    if-gt v6, v13, :cond_31

    .line 830
    .line 831
    add-int/lit8 v13, v5, 0x1

    .line 832
    .line 833
    invoke-virtual {v1, v5}, Ljava/lang/String;->charAt(I)C

    .line 834
    .line 835
    .line 836
    move-result v5

    .line 837
    const v14, 0xd800

    .line 838
    .line 839
    .line 840
    if-lt v5, v14, :cond_2f

    .line 841
    .line 842
    and-int/lit16 v5, v5, 0x1fff

    .line 843
    .line 844
    const/16 v24, 0xd

    .line 845
    .line 846
    :goto_20
    add-int/lit8 v25, v13, 0x1

    .line 847
    .line 848
    invoke-virtual {v1, v13}, Ljava/lang/String;->charAt(I)C

    .line 849
    .line 850
    .line 851
    move-result v13

    .line 852
    if-lt v13, v14, :cond_2e

    .line 853
    .line 854
    and-int/lit16 v13, v13, 0x1fff

    .line 855
    .line 856
    shl-int v13, v13, v24

    .line 857
    .line 858
    or-int/2addr v5, v13

    .line 859
    add-int/lit8 v24, v24, 0xd

    .line 860
    .line 861
    move/from16 v13, v25

    .line 862
    .line 863
    goto :goto_20

    .line 864
    :cond_2e
    shl-int v13, v13, v24

    .line 865
    .line 866
    or-int/2addr v5, v13

    .line 867
    move/from16 v13, v25

    .line 868
    .line 869
    :cond_2f
    add-int v24, v7, v7

    .line 870
    .line 871
    div-int/lit8 v25, v5, 0x20

    .line 872
    .line 873
    add-int v25, v25, v24

    .line 874
    .line 875
    aget-object v4, v17, v25

    .line 876
    .line 877
    instance-of v14, v4, Ljava/lang/reflect/Field;

    .line 878
    .line 879
    if-eqz v14, :cond_30

    .line 880
    .line 881
    check-cast v4, Ljava/lang/reflect/Field;

    .line 882
    .line 883
    :goto_21
    move/from16 v29, v0

    .line 884
    .line 885
    move-object/from16 v25, v1

    .line 886
    .line 887
    goto :goto_22

    .line 888
    :cond_30
    check-cast v4, Ljava/lang/String;

    .line 889
    .line 890
    invoke-static {v3, v4}, Lcom/google/android/gms/internal/play_billing/y1;->E(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 891
    .line 892
    .line 893
    move-result-object v4

    .line 894
    aput-object v4, v17, v25

    .line 895
    .line 896
    goto :goto_21

    .line 897
    :goto_22
    invoke-virtual {v10, v4}, Lsun/misc/Unsafe;->objectFieldOffset(Ljava/lang/reflect/Field;)J

    .line 898
    .line 899
    .line 900
    move-result-wide v0

    .line 901
    long-to-int v0, v0

    .line 902
    rem-int/lit8 v5, v5, 0x20

    .line 903
    .line 904
    move v14, v0

    .line 905
    const v0, 0xd800

    .line 906
    .line 907
    .line 908
    goto :goto_23

    .line 909
    :cond_31
    move/from16 v29, v0

    .line 910
    .line 911
    move-object/from16 v25, v1

    .line 912
    .line 913
    const v0, 0xd800

    .line 914
    .line 915
    .line 916
    move v13, v5

    .line 917
    const/4 v5, 0x0

    .line 918
    :goto_23
    const/16 v1, 0x12

    .line 919
    .line 920
    if-lt v6, v1, :cond_32

    .line 921
    .line 922
    const/16 v1, 0x31

    .line 923
    .line 924
    if-gt v6, v1, :cond_32

    .line 925
    .line 926
    add-int/lit8 v1, v23, 0x1

    .line 927
    .line 928
    aput v9, v15, v23

    .line 929
    .line 930
    move/from16 v23, v1

    .line 931
    .line 932
    :cond_32
    move v4, v13

    .line 933
    move/from16 v32, v9

    .line 934
    .line 935
    move v9, v2

    .line 936
    move/from16 v2, v32

    .line 937
    .line 938
    :goto_24
    add-int/lit8 v1, v21, 0x1

    .line 939
    .line 940
    aput v28, v11, v21

    .line 941
    .line 942
    add-int/lit8 v13, v21, 0x2

    .line 943
    .line 944
    and-int/lit16 v0, v8, 0x200

    .line 945
    .line 946
    if-eqz v0, :cond_33

    .line 947
    .line 948
    const/high16 v0, 0x20000000

    .line 949
    .line 950
    goto :goto_25

    .line 951
    :cond_33
    const/4 v0, 0x0

    .line 952
    :goto_25
    and-int/lit16 v8, v8, 0x100

    .line 953
    .line 954
    if-eqz v8, :cond_34

    .line 955
    .line 956
    const/high16 v8, 0x10000000

    .line 957
    .line 958
    goto :goto_26

    .line 959
    :cond_34
    const/4 v8, 0x0

    .line 960
    :goto_26
    if-eqz v29, :cond_35

    .line 961
    .line 962
    const/high16 v27, -0x80000000

    .line 963
    .line 964
    goto :goto_27

    .line 965
    :cond_35
    const/16 v27, 0x0

    .line 966
    .line 967
    :goto_27
    shl-int/lit8 v6, v6, 0x14

    .line 968
    .line 969
    or-int/2addr v0, v8

    .line 970
    or-int v0, v0, v27

    .line 971
    .line 972
    or-int/2addr v0, v6

    .line 973
    or-int/2addr v0, v2

    .line 974
    aput v0, v11, v1

    .line 975
    .line 976
    add-int/lit8 v21, v21, 0x3

    .line 977
    .line 978
    shl-int/lit8 v0, v5, 0x14

    .line 979
    .line 980
    or-int/2addr v0, v14

    .line 981
    aput v0, v11, v13

    .line 982
    .line 983
    move-object/from16 v0, p0

    .line 984
    .line 985
    move-object/from16 v1, v25

    .line 986
    .line 987
    move/from16 v2, v26

    .line 988
    .line 989
    move/from16 v14, v30

    .line 990
    .line 991
    move/from16 v13, v31

    .line 992
    .line 993
    const v6, 0xd800

    .line 994
    .line 995
    .line 996
    goto/16 :goto_b

    .line 997
    .line 998
    :cond_36
    move/from16 v31, v13

    .line 999
    .line 1000
    move/from16 v30, v14

    .line 1001
    .line 1002
    new-instance v0, Lcom/google/android/gms/internal/play_billing/y1;

    .line 1003
    .line 1004
    invoke-virtual/range {p0 .. p0}, Lcom/google/android/gms/internal/play_billing/E1;->a()Lcom/google/android/gms/internal/play_billing/U0;

    .line 1005
    .line 1006
    .line 1007
    move-result-object v14

    .line 1008
    move-object v9, v0

    .line 1009
    move-object v10, v11

    .line 1010
    move-object v11, v12

    .line 1011
    move/from16 v12, v31

    .line 1012
    .line 1013
    move/from16 v13, v30

    .line 1014
    .line 1015
    move/from16 v17, v18

    .line 1016
    .line 1017
    move-object/from16 v18, p1

    .line 1018
    .line 1019
    move-object/from16 v19, p2

    .line 1020
    .line 1021
    invoke-direct/range {v9 .. v19}, Lcom/google/android/gms/internal/play_billing/y1;-><init>([I[Ljava/lang/Object;IILcom/google/android/gms/internal/play_billing/U0;[IIILcom/google/android/gms/internal/play_billing/g1;Lcom/google/android/gms/internal/play_billing/g1;)V

    .line 1022
    .line 1023
    .line 1024
    return-object v0

    .line 1025
    :cond_37
    invoke-static/range {p0 .. p0}, LA2/h;->n(Lcom/google/android/gms/internal/play_billing/E1;)V

    .line 1026
    .line 1027
    .line 1028
    const/4 v0, 0x0

    .line 1029
    throw v0
.end method

.method public static v(JLjava/lang/Object;)I
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/google/android/gms/internal/play_billing/O1;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/lang/Integer;

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public static x(I)I
    .locals 0

    .line 1
    ushr-int/lit8 p0, p0, 0x14

    and-int/lit16 p0, p0, 0xff

    return p0
.end method

.method public static z(JLjava/lang/Object;)J
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/google/android/gms/internal/play_billing/O1;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/lang/Long;

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 8
    .line 9
    .line 10
    move-result-wide p0

    .line 11
    return-wide p0
.end method


# virtual methods
.method public final A(I)Lcom/google/android/gms/internal/play_billing/k1;
    .locals 1

    .line 1
    div-int/lit8 p1, p1, 0x3

    .line 2
    .line 3
    add-int/2addr p1, p1

    .line 4
    add-int/lit8 p1, p1, 0x1

    .line 5
    .line 6
    iget-object v0, p0, Lcom/google/android/gms/internal/play_billing/y1;->b:[Ljava/lang/Object;

    .line 7
    .line 8
    aget-object p1, v0, p1

    .line 9
    .line 10
    check-cast p1, Lcom/google/android/gms/internal/play_billing/k1;

    .line 11
    .line 12
    return-object p1
.end method

.method public final B(I)Lcom/google/android/gms/internal/play_billing/F1;
    .locals 3

    .line 1
    div-int/lit8 p1, p1, 0x3

    .line 2
    .line 3
    add-int/2addr p1, p1

    .line 4
    iget-object v0, p0, Lcom/google/android/gms/internal/play_billing/y1;->b:[Ljava/lang/Object;

    .line 5
    .line 6
    aget-object v1, v0, p1

    .line 7
    .line 8
    check-cast v1, Lcom/google/android/gms/internal/play_billing/F1;

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    return-object v1

    .line 13
    :cond_0
    add-int/lit8 v1, p1, 0x1

    .line 14
    .line 15
    sget-object v2, Lcom/google/android/gms/internal/play_billing/C1;->c:Lcom/google/android/gms/internal/play_billing/C1;

    .line 16
    .line 17
    aget-object v1, v0, v1

    .line 18
    .line 19
    check-cast v1, Ljava/lang/Class;

    .line 20
    .line 21
    invoke-virtual {v2, v1}, Lcom/google/android/gms/internal/play_billing/C1;->a(Ljava/lang/Class;)Lcom/google/android/gms/internal/play_billing/F1;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    aput-object v1, v0, p1

    .line 26
    .line 27
    return-object v1
.end method

.method public final C(ILjava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    invoke-virtual {p0, p1}, Lcom/google/android/gms/internal/play_billing/y1;->B(I)Lcom/google/android/gms/internal/play_billing/F1;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, p1}, Lcom/google/android/gms/internal/play_billing/y1;->y(I)I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const v2, 0xfffff

    .line 10
    .line 11
    .line 12
    and-int/2addr v1, v2

    .line 13
    invoke-virtual {p0, p1, p2}, Lcom/google/android/gms/internal/play_billing/y1;->p(ILjava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-nez p1, :cond_0

    .line 18
    .line 19
    invoke-interface {v0}, Lcom/google/android/gms/internal/play_billing/F1;->i()Lcom/google/android/gms/internal/play_billing/i1;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    return-object p1

    .line 24
    :cond_0
    int-to-long v1, v1

    .line 25
    sget-object p1, Lcom/google/android/gms/internal/play_billing/y1;->k:Lsun/misc/Unsafe;

    .line 26
    .line 27
    invoke-virtual {p1, p2, v1, v2}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-static {p1}, Lcom/google/android/gms/internal/play_billing/y1;->r(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result p2

    .line 35
    if-eqz p2, :cond_1

    .line 36
    .line 37
    return-object p1

    .line 38
    :cond_1
    invoke-interface {v0}, Lcom/google/android/gms/internal/play_billing/F1;->i()Lcom/google/android/gms/internal/play_billing/i1;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    if-eqz p1, :cond_2

    .line 43
    .line 44
    invoke-interface {v0, p2, p1}, Lcom/google/android/gms/internal/play_billing/F1;->f(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    :cond_2
    return-object p2
.end method

.method public final D(Ljava/lang/Object;II)Ljava/lang/Object;
    .locals 3

    .line 1
    invoke-virtual {p0, p3}, Lcom/google/android/gms/internal/play_billing/y1;->B(I)Lcom/google/android/gms/internal/play_billing/F1;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, p1, p2, p3}, Lcom/google/android/gms/internal/play_billing/y1;->s(Ljava/lang/Object;II)Z

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    if-nez p2, :cond_0

    .line 10
    .line 11
    invoke-interface {v0}, Lcom/google/android/gms/internal/play_billing/F1;->i()Lcom/google/android/gms/internal/play_billing/i1;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1

    .line 16
    :cond_0
    sget-object p2, Lcom/google/android/gms/internal/play_billing/y1;->k:Lsun/misc/Unsafe;

    .line 17
    .line 18
    invoke-virtual {p0, p3}, Lcom/google/android/gms/internal/play_billing/y1;->y(I)I

    .line 19
    .line 20
    .line 21
    move-result p3

    .line 22
    const v1, 0xfffff

    .line 23
    .line 24
    .line 25
    and-int/2addr p3, v1

    .line 26
    int-to-long v1, p3

    .line 27
    invoke-virtual {p2, p1, v1, v2}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-static {p1}, Lcom/google/android/gms/internal/play_billing/y1;->r(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result p2

    .line 35
    if-eqz p2, :cond_1

    .line 36
    .line 37
    return-object p1

    .line 38
    :cond_1
    invoke-interface {v0}, Lcom/google/android/gms/internal/play_billing/F1;->i()Lcom/google/android/gms/internal/play_billing/i1;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    if-eqz p1, :cond_2

    .line 43
    .line 44
    invoke-interface {v0, p2, p1}, Lcom/google/android/gms/internal/play_billing/F1;->f(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    :cond_2
    return-object p2
.end method

.method public final a(Lcom/google/android/gms/internal/play_billing/i1;Ljava/lang/Object;)Z
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    iget-object v2, p0, Lcom/google/android/gms/internal/play_billing/y1;->a:[I

    .line 4
    .line 5
    array-length v3, v2

    .line 6
    if-ge v1, v3, :cond_2

    .line 7
    .line 8
    invoke-virtual {p0, v1}, Lcom/google/android/gms/internal/play_billing/y1;->y(I)I

    .line 9
    .line 10
    .line 11
    move-result v3

    .line 12
    const v4, 0xfffff

    .line 13
    .line 14
    .line 15
    and-int v5, v3, v4

    .line 16
    .line 17
    invoke-static {v3}, Lcom/google/android/gms/internal/play_billing/y1;->x(I)I

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    int-to-long v5, v5

    .line 22
    packed-switch v3, :pswitch_data_0

    .line 23
    .line 24
    .line 25
    goto/16 :goto_2

    .line 26
    .line 27
    :pswitch_0
    add-int/lit8 v3, v1, 0x2

    .line 28
    .line 29
    aget v2, v2, v3

    .line 30
    .line 31
    and-int/2addr v2, v4

    .line 32
    int-to-long v2, v2

    .line 33
    invoke-static {v2, v3, p1}, Lcom/google/android/gms/internal/play_billing/O1;->f(JLjava/lang/Object;)I

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    invoke-static {v2, v3, p2}, Lcom/google/android/gms/internal/play_billing/O1;->f(JLjava/lang/Object;)I

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    if-ne v4, v2, :cond_1

    .line 42
    .line 43
    invoke-static {v5, v6, p1}, Lcom/google/android/gms/internal/play_billing/O1;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    invoke-static {v5, v6, p2}, Lcom/google/android/gms/internal/play_billing/O1;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    invoke-static {v2, v3}, Lcom/google/android/gms/internal/play_billing/G1;->e(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    if-nez v2, :cond_0

    .line 56
    .line 57
    goto/16 :goto_3

    .line 58
    .line 59
    :pswitch_1
    invoke-static {v5, v6, p1}, Lcom/google/android/gms/internal/play_billing/O1;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    invoke-static {v5, v6, p2}, Lcom/google/android/gms/internal/play_billing/O1;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    invoke-static {v2, v3}, Lcom/google/android/gms/internal/play_billing/G1;->e(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result v2

    .line 71
    goto :goto_1

    .line 72
    :pswitch_2
    invoke-static {v5, v6, p1}, Lcom/google/android/gms/internal/play_billing/O1;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    invoke-static {v5, v6, p2}, Lcom/google/android/gms/internal/play_billing/O1;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    invoke-static {v2, v3}, Lcom/google/android/gms/internal/play_billing/G1;->e(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result v2

    .line 84
    :goto_1
    if-nez v2, :cond_0

    .line 85
    .line 86
    goto/16 :goto_3

    .line 87
    .line 88
    :pswitch_3
    invoke-virtual {p0, p1, p2, v1}, Lcom/google/android/gms/internal/play_billing/y1;->o(Lcom/google/android/gms/internal/play_billing/i1;Ljava/lang/Object;I)Z

    .line 89
    .line 90
    .line 91
    move-result v2

    .line 92
    if-eqz v2, :cond_1

    .line 93
    .line 94
    invoke-static {v5, v6, p1}, Lcom/google/android/gms/internal/play_billing/O1;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    invoke-static {v5, v6, p2}, Lcom/google/android/gms/internal/play_billing/O1;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v3

    .line 102
    invoke-static {v2, v3}, Lcom/google/android/gms/internal/play_billing/G1;->e(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    move-result v2

    .line 106
    if-eqz v2, :cond_1

    .line 107
    .line 108
    goto/16 :goto_2

    .line 109
    .line 110
    :pswitch_4
    invoke-virtual {p0, p1, p2, v1}, Lcom/google/android/gms/internal/play_billing/y1;->o(Lcom/google/android/gms/internal/play_billing/i1;Ljava/lang/Object;I)Z

    .line 111
    .line 112
    .line 113
    move-result v2

    .line 114
    if-eqz v2, :cond_1

    .line 115
    .line 116
    invoke-static {v5, v6, p1}, Lcom/google/android/gms/internal/play_billing/O1;->g(JLjava/lang/Object;)J

    .line 117
    .line 118
    .line 119
    move-result-wide v2

    .line 120
    invoke-static {v5, v6, p2}, Lcom/google/android/gms/internal/play_billing/O1;->g(JLjava/lang/Object;)J

    .line 121
    .line 122
    .line 123
    move-result-wide v4

    .line 124
    cmp-long v2, v2, v4

    .line 125
    .line 126
    if-nez v2, :cond_1

    .line 127
    .line 128
    goto/16 :goto_2

    .line 129
    .line 130
    :pswitch_5
    invoke-virtual {p0, p1, p2, v1}, Lcom/google/android/gms/internal/play_billing/y1;->o(Lcom/google/android/gms/internal/play_billing/i1;Ljava/lang/Object;I)Z

    .line 131
    .line 132
    .line 133
    move-result v2

    .line 134
    if-eqz v2, :cond_1

    .line 135
    .line 136
    invoke-static {v5, v6, p1}, Lcom/google/android/gms/internal/play_billing/O1;->f(JLjava/lang/Object;)I

    .line 137
    .line 138
    .line 139
    move-result v2

    .line 140
    invoke-static {v5, v6, p2}, Lcom/google/android/gms/internal/play_billing/O1;->f(JLjava/lang/Object;)I

    .line 141
    .line 142
    .line 143
    move-result v3

    .line 144
    if-ne v2, v3, :cond_1

    .line 145
    .line 146
    goto/16 :goto_2

    .line 147
    .line 148
    :pswitch_6
    invoke-virtual {p0, p1, p2, v1}, Lcom/google/android/gms/internal/play_billing/y1;->o(Lcom/google/android/gms/internal/play_billing/i1;Ljava/lang/Object;I)Z

    .line 149
    .line 150
    .line 151
    move-result v2

    .line 152
    if-eqz v2, :cond_1

    .line 153
    .line 154
    invoke-static {v5, v6, p1}, Lcom/google/android/gms/internal/play_billing/O1;->g(JLjava/lang/Object;)J

    .line 155
    .line 156
    .line 157
    move-result-wide v2

    .line 158
    invoke-static {v5, v6, p2}, Lcom/google/android/gms/internal/play_billing/O1;->g(JLjava/lang/Object;)J

    .line 159
    .line 160
    .line 161
    move-result-wide v4

    .line 162
    cmp-long v2, v2, v4

    .line 163
    .line 164
    if-nez v2, :cond_1

    .line 165
    .line 166
    goto/16 :goto_2

    .line 167
    .line 168
    :pswitch_7
    invoke-virtual {p0, p1, p2, v1}, Lcom/google/android/gms/internal/play_billing/y1;->o(Lcom/google/android/gms/internal/play_billing/i1;Ljava/lang/Object;I)Z

    .line 169
    .line 170
    .line 171
    move-result v2

    .line 172
    if-eqz v2, :cond_1

    .line 173
    .line 174
    invoke-static {v5, v6, p1}, Lcom/google/android/gms/internal/play_billing/O1;->f(JLjava/lang/Object;)I

    .line 175
    .line 176
    .line 177
    move-result v2

    .line 178
    invoke-static {v5, v6, p2}, Lcom/google/android/gms/internal/play_billing/O1;->f(JLjava/lang/Object;)I

    .line 179
    .line 180
    .line 181
    move-result v3

    .line 182
    if-ne v2, v3, :cond_1

    .line 183
    .line 184
    goto/16 :goto_2

    .line 185
    .line 186
    :pswitch_8
    invoke-virtual {p0, p1, p2, v1}, Lcom/google/android/gms/internal/play_billing/y1;->o(Lcom/google/android/gms/internal/play_billing/i1;Ljava/lang/Object;I)Z

    .line 187
    .line 188
    .line 189
    move-result v2

    .line 190
    if-eqz v2, :cond_1

    .line 191
    .line 192
    invoke-static {v5, v6, p1}, Lcom/google/android/gms/internal/play_billing/O1;->f(JLjava/lang/Object;)I

    .line 193
    .line 194
    .line 195
    move-result v2

    .line 196
    invoke-static {v5, v6, p2}, Lcom/google/android/gms/internal/play_billing/O1;->f(JLjava/lang/Object;)I

    .line 197
    .line 198
    .line 199
    move-result v3

    .line 200
    if-ne v2, v3, :cond_1

    .line 201
    .line 202
    goto/16 :goto_2

    .line 203
    .line 204
    :pswitch_9
    invoke-virtual {p0, p1, p2, v1}, Lcom/google/android/gms/internal/play_billing/y1;->o(Lcom/google/android/gms/internal/play_billing/i1;Ljava/lang/Object;I)Z

    .line 205
    .line 206
    .line 207
    move-result v2

    .line 208
    if-eqz v2, :cond_1

    .line 209
    .line 210
    invoke-static {v5, v6, p1}, Lcom/google/android/gms/internal/play_billing/O1;->f(JLjava/lang/Object;)I

    .line 211
    .line 212
    .line 213
    move-result v2

    .line 214
    invoke-static {v5, v6, p2}, Lcom/google/android/gms/internal/play_billing/O1;->f(JLjava/lang/Object;)I

    .line 215
    .line 216
    .line 217
    move-result v3

    .line 218
    if-ne v2, v3, :cond_1

    .line 219
    .line 220
    goto/16 :goto_2

    .line 221
    .line 222
    :pswitch_a
    invoke-virtual {p0, p1, p2, v1}, Lcom/google/android/gms/internal/play_billing/y1;->o(Lcom/google/android/gms/internal/play_billing/i1;Ljava/lang/Object;I)Z

    .line 223
    .line 224
    .line 225
    move-result v2

    .line 226
    if-eqz v2, :cond_1

    .line 227
    .line 228
    invoke-static {v5, v6, p1}, Lcom/google/android/gms/internal/play_billing/O1;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 229
    .line 230
    .line 231
    move-result-object v2

    .line 232
    invoke-static {v5, v6, p2}, Lcom/google/android/gms/internal/play_billing/O1;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 233
    .line 234
    .line 235
    move-result-object v3

    .line 236
    invoke-static {v2, v3}, Lcom/google/android/gms/internal/play_billing/G1;->e(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 237
    .line 238
    .line 239
    move-result v2

    .line 240
    if-eqz v2, :cond_1

    .line 241
    .line 242
    goto/16 :goto_2

    .line 243
    .line 244
    :pswitch_b
    invoke-virtual {p0, p1, p2, v1}, Lcom/google/android/gms/internal/play_billing/y1;->o(Lcom/google/android/gms/internal/play_billing/i1;Ljava/lang/Object;I)Z

    .line 245
    .line 246
    .line 247
    move-result v2

    .line 248
    if-eqz v2, :cond_1

    .line 249
    .line 250
    invoke-static {v5, v6, p1}, Lcom/google/android/gms/internal/play_billing/O1;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 251
    .line 252
    .line 253
    move-result-object v2

    .line 254
    invoke-static {v5, v6, p2}, Lcom/google/android/gms/internal/play_billing/O1;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 255
    .line 256
    .line 257
    move-result-object v3

    .line 258
    invoke-static {v2, v3}, Lcom/google/android/gms/internal/play_billing/G1;->e(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 259
    .line 260
    .line 261
    move-result v2

    .line 262
    if-eqz v2, :cond_1

    .line 263
    .line 264
    goto/16 :goto_2

    .line 265
    .line 266
    :pswitch_c
    invoke-virtual {p0, p1, p2, v1}, Lcom/google/android/gms/internal/play_billing/y1;->o(Lcom/google/android/gms/internal/play_billing/i1;Ljava/lang/Object;I)Z

    .line 267
    .line 268
    .line 269
    move-result v2

    .line 270
    if-eqz v2, :cond_1

    .line 271
    .line 272
    invoke-static {v5, v6, p1}, Lcom/google/android/gms/internal/play_billing/O1;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 273
    .line 274
    .line 275
    move-result-object v2

    .line 276
    invoke-static {v5, v6, p2}, Lcom/google/android/gms/internal/play_billing/O1;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 277
    .line 278
    .line 279
    move-result-object v3

    .line 280
    invoke-static {v2, v3}, Lcom/google/android/gms/internal/play_billing/G1;->e(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 281
    .line 282
    .line 283
    move-result v2

    .line 284
    if-eqz v2, :cond_1

    .line 285
    .line 286
    goto/16 :goto_2

    .line 287
    .line 288
    :pswitch_d
    invoke-virtual {p0, p1, p2, v1}, Lcom/google/android/gms/internal/play_billing/y1;->o(Lcom/google/android/gms/internal/play_billing/i1;Ljava/lang/Object;I)Z

    .line 289
    .line 290
    .line 291
    move-result v2

    .line 292
    if-eqz v2, :cond_1

    .line 293
    .line 294
    sget-object v2, Lcom/google/android/gms/internal/play_billing/O1;->c:Lcom/google/android/gms/internal/play_billing/N1;

    .line 295
    .line 296
    invoke-virtual {v2, v5, v6, p1}, Lcom/google/android/gms/internal/play_billing/N1;->g(JLjava/lang/Object;)Z

    .line 297
    .line 298
    .line 299
    move-result v3

    .line 300
    invoke-virtual {v2, v5, v6, p2}, Lcom/google/android/gms/internal/play_billing/N1;->g(JLjava/lang/Object;)Z

    .line 301
    .line 302
    .line 303
    move-result v2

    .line 304
    if-ne v3, v2, :cond_1

    .line 305
    .line 306
    goto/16 :goto_2

    .line 307
    .line 308
    :pswitch_e
    invoke-virtual {p0, p1, p2, v1}, Lcom/google/android/gms/internal/play_billing/y1;->o(Lcom/google/android/gms/internal/play_billing/i1;Ljava/lang/Object;I)Z

    .line 309
    .line 310
    .line 311
    move-result v2

    .line 312
    if-eqz v2, :cond_1

    .line 313
    .line 314
    invoke-static {v5, v6, p1}, Lcom/google/android/gms/internal/play_billing/O1;->f(JLjava/lang/Object;)I

    .line 315
    .line 316
    .line 317
    move-result v2

    .line 318
    invoke-static {v5, v6, p2}, Lcom/google/android/gms/internal/play_billing/O1;->f(JLjava/lang/Object;)I

    .line 319
    .line 320
    .line 321
    move-result v3

    .line 322
    if-ne v2, v3, :cond_1

    .line 323
    .line 324
    goto/16 :goto_2

    .line 325
    .line 326
    :pswitch_f
    invoke-virtual {p0, p1, p2, v1}, Lcom/google/android/gms/internal/play_billing/y1;->o(Lcom/google/android/gms/internal/play_billing/i1;Ljava/lang/Object;I)Z

    .line 327
    .line 328
    .line 329
    move-result v2

    .line 330
    if-eqz v2, :cond_1

    .line 331
    .line 332
    invoke-static {v5, v6, p1}, Lcom/google/android/gms/internal/play_billing/O1;->g(JLjava/lang/Object;)J

    .line 333
    .line 334
    .line 335
    move-result-wide v2

    .line 336
    invoke-static {v5, v6, p2}, Lcom/google/android/gms/internal/play_billing/O1;->g(JLjava/lang/Object;)J

    .line 337
    .line 338
    .line 339
    move-result-wide v4

    .line 340
    cmp-long v2, v2, v4

    .line 341
    .line 342
    if-nez v2, :cond_1

    .line 343
    .line 344
    goto/16 :goto_2

    .line 345
    .line 346
    :pswitch_10
    invoke-virtual {p0, p1, p2, v1}, Lcom/google/android/gms/internal/play_billing/y1;->o(Lcom/google/android/gms/internal/play_billing/i1;Ljava/lang/Object;I)Z

    .line 347
    .line 348
    .line 349
    move-result v2

    .line 350
    if-eqz v2, :cond_1

    .line 351
    .line 352
    invoke-static {v5, v6, p1}, Lcom/google/android/gms/internal/play_billing/O1;->f(JLjava/lang/Object;)I

    .line 353
    .line 354
    .line 355
    move-result v2

    .line 356
    invoke-static {v5, v6, p2}, Lcom/google/android/gms/internal/play_billing/O1;->f(JLjava/lang/Object;)I

    .line 357
    .line 358
    .line 359
    move-result v3

    .line 360
    if-ne v2, v3, :cond_1

    .line 361
    .line 362
    goto :goto_2

    .line 363
    :pswitch_11
    invoke-virtual {p0, p1, p2, v1}, Lcom/google/android/gms/internal/play_billing/y1;->o(Lcom/google/android/gms/internal/play_billing/i1;Ljava/lang/Object;I)Z

    .line 364
    .line 365
    .line 366
    move-result v2

    .line 367
    if-eqz v2, :cond_1

    .line 368
    .line 369
    invoke-static {v5, v6, p1}, Lcom/google/android/gms/internal/play_billing/O1;->g(JLjava/lang/Object;)J

    .line 370
    .line 371
    .line 372
    move-result-wide v2

    .line 373
    invoke-static {v5, v6, p2}, Lcom/google/android/gms/internal/play_billing/O1;->g(JLjava/lang/Object;)J

    .line 374
    .line 375
    .line 376
    move-result-wide v4

    .line 377
    cmp-long v2, v2, v4

    .line 378
    .line 379
    if-nez v2, :cond_1

    .line 380
    .line 381
    goto :goto_2

    .line 382
    :pswitch_12
    invoke-virtual {p0, p1, p2, v1}, Lcom/google/android/gms/internal/play_billing/y1;->o(Lcom/google/android/gms/internal/play_billing/i1;Ljava/lang/Object;I)Z

    .line 383
    .line 384
    .line 385
    move-result v2

    .line 386
    if-eqz v2, :cond_1

    .line 387
    .line 388
    invoke-static {v5, v6, p1}, Lcom/google/android/gms/internal/play_billing/O1;->g(JLjava/lang/Object;)J

    .line 389
    .line 390
    .line 391
    move-result-wide v2

    .line 392
    invoke-static {v5, v6, p2}, Lcom/google/android/gms/internal/play_billing/O1;->g(JLjava/lang/Object;)J

    .line 393
    .line 394
    .line 395
    move-result-wide v4

    .line 396
    cmp-long v2, v2, v4

    .line 397
    .line 398
    if-nez v2, :cond_1

    .line 399
    .line 400
    goto :goto_2

    .line 401
    :pswitch_13
    invoke-virtual {p0, p1, p2, v1}, Lcom/google/android/gms/internal/play_billing/y1;->o(Lcom/google/android/gms/internal/play_billing/i1;Ljava/lang/Object;I)Z

    .line 402
    .line 403
    .line 404
    move-result v2

    .line 405
    if-eqz v2, :cond_1

    .line 406
    .line 407
    sget-object v2, Lcom/google/android/gms/internal/play_billing/O1;->c:Lcom/google/android/gms/internal/play_billing/N1;

    .line 408
    .line 409
    invoke-virtual {v2, v5, v6, p1}, Lcom/google/android/gms/internal/play_billing/N1;->b(JLjava/lang/Object;)F

    .line 410
    .line 411
    .line 412
    move-result v3

    .line 413
    invoke-static {v3}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 414
    .line 415
    .line 416
    move-result v3

    .line 417
    invoke-virtual {v2, v5, v6, p2}, Lcom/google/android/gms/internal/play_billing/N1;->b(JLjava/lang/Object;)F

    .line 418
    .line 419
    .line 420
    move-result v2

    .line 421
    invoke-static {v2}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 422
    .line 423
    .line 424
    move-result v2

    .line 425
    if-ne v3, v2, :cond_1

    .line 426
    .line 427
    goto :goto_2

    .line 428
    :pswitch_14
    invoke-virtual {p0, p1, p2, v1}, Lcom/google/android/gms/internal/play_billing/y1;->o(Lcom/google/android/gms/internal/play_billing/i1;Ljava/lang/Object;I)Z

    .line 429
    .line 430
    .line 431
    move-result v2

    .line 432
    if-eqz v2, :cond_1

    .line 433
    .line 434
    sget-object v2, Lcom/google/android/gms/internal/play_billing/O1;->c:Lcom/google/android/gms/internal/play_billing/N1;

    .line 435
    .line 436
    invoke-virtual {v2, v5, v6, p1}, Lcom/google/android/gms/internal/play_billing/N1;->a(JLjava/lang/Object;)D

    .line 437
    .line 438
    .line 439
    move-result-wide v3

    .line 440
    invoke-static {v3, v4}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 441
    .line 442
    .line 443
    move-result-wide v3

    .line 444
    invoke-virtual {v2, v5, v6, p2}, Lcom/google/android/gms/internal/play_billing/N1;->a(JLjava/lang/Object;)D

    .line 445
    .line 446
    .line 447
    move-result-wide v5

    .line 448
    invoke-static {v5, v6}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 449
    .line 450
    .line 451
    move-result-wide v5

    .line 452
    cmp-long v2, v3, v5

    .line 453
    .line 454
    if-nez v2, :cond_1

    .line 455
    .line 456
    :cond_0
    :goto_2
    add-int/lit8 v1, v1, 0x3

    .line 457
    .line 458
    goto/16 :goto_0

    .line 459
    .line 460
    :cond_1
    :goto_3
    return v0

    .line 461
    :cond_2
    iget-object p1, p1, Lcom/google/android/gms/internal/play_billing/i1;->zzc:Lcom/google/android/gms/internal/play_billing/J1;

    .line 462
    .line 463
    check-cast p2, Lcom/google/android/gms/internal/play_billing/i1;

    .line 464
    .line 465
    iget-object p2, p2, Lcom/google/android/gms/internal/play_billing/i1;->zzc:Lcom/google/android/gms/internal/play_billing/J1;

    .line 466
    .line 467
    invoke-virtual {p1, p2}, Lcom/google/android/gms/internal/play_billing/J1;->equals(Ljava/lang/Object;)Z

    .line 468
    .line 469
    .line 470
    move-result p1

    .line 471
    if-nez p1, :cond_3

    .line 472
    .line 473
    return v0

    .line 474
    :cond_3
    const/4 p1, 0x1

    .line 475
    return p1

    .line 476
    nop

    .line 477
    :pswitch_data_0
    .packed-switch 0x0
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
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public final b(Ljava/lang/Object;)V
    .locals 6

    .line 1
    invoke-static {p1}, Lcom/google/android/gms/internal/play_billing/y1;->r(Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto/16 :goto_2

    .line 8
    .line 9
    :cond_0
    instance-of v0, p1, Lcom/google/android/gms/internal/play_billing/i1;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    move-object v0, p1

    .line 15
    check-cast v0, Lcom/google/android/gms/internal/play_billing/i1;

    .line 16
    .line 17
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/i1;->l()V

    .line 18
    .line 19
    .line 20
    iput v1, v0, Lcom/google/android/gms/internal/play_billing/U0;->zza:I

    .line 21
    .line 22
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/i1;->j()V

    .line 23
    .line 24
    .line 25
    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/google/android/gms/internal/play_billing/y1;->a:[I

    .line 26
    .line 27
    array-length v2, v0

    .line 28
    if-ge v1, v2, :cond_5

    .line 29
    .line 30
    invoke-virtual {p0, v1}, Lcom/google/android/gms/internal/play_billing/y1;->y(I)I

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    const v3, 0xfffff

    .line 35
    .line 36
    .line 37
    and-int/2addr v3, v2

    .line 38
    invoke-static {v2}, Lcom/google/android/gms/internal/play_billing/y1;->x(I)I

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    int-to-long v3, v3

    .line 43
    const/16 v5, 0x9

    .line 44
    .line 45
    if-eq v2, v5, :cond_3

    .line 46
    .line 47
    const/16 v5, 0x3c

    .line 48
    .line 49
    if-eq v2, v5, :cond_2

    .line 50
    .line 51
    const/16 v5, 0x44

    .line 52
    .line 53
    if-eq v2, v5, :cond_2

    .line 54
    .line 55
    packed-switch v2, :pswitch_data_0

    .line 56
    .line 57
    .line 58
    goto :goto_1

    .line 59
    :pswitch_0
    sget-object v0, Lcom/google/android/gms/internal/play_billing/y1;->k:Lsun/misc/Unsafe;

    .line 60
    .line 61
    invoke-virtual {v0, p1, v3, v4}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    if-eqz v2, :cond_4

    .line 66
    .line 67
    move-object v5, v2

    .line 68
    check-cast v5, Lcom/google/android/gms/internal/play_billing/u1;

    .line 69
    .line 70
    invoke-virtual {v5}, Lcom/google/android/gms/internal/play_billing/u1;->c()V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v0, p1, v3, v4, v2}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    goto :goto_1

    .line 77
    :pswitch_1
    invoke-static {v3, v4, p1}, Lcom/google/android/gms/internal/play_billing/O1;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    check-cast v0, Lcom/google/android/gms/internal/play_billing/m1;

    .line 82
    .line 83
    check-cast v0, Lcom/google/android/gms/internal/play_billing/V0;

    .line 84
    .line 85
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/V0;->h()V

    .line 86
    .line 87
    .line 88
    goto :goto_1

    .line 89
    :cond_2
    aget v0, v0, v1

    .line 90
    .line 91
    invoke-virtual {p0, p1, v0, v1}, Lcom/google/android/gms/internal/play_billing/y1;->s(Ljava/lang/Object;II)Z

    .line 92
    .line 93
    .line 94
    move-result v0

    .line 95
    if-eqz v0, :cond_4

    .line 96
    .line 97
    invoke-virtual {p0, v1}, Lcom/google/android/gms/internal/play_billing/y1;->B(I)Lcom/google/android/gms/internal/play_billing/F1;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    sget-object v2, Lcom/google/android/gms/internal/play_billing/y1;->k:Lsun/misc/Unsafe;

    .line 102
    .line 103
    invoke-virtual {v2, p1, v3, v4}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v2

    .line 107
    invoke-interface {v0, v2}, Lcom/google/android/gms/internal/play_billing/F1;->b(Ljava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    goto :goto_1

    .line 111
    :cond_3
    :pswitch_2
    invoke-virtual {p0, v1, p1}, Lcom/google/android/gms/internal/play_billing/y1;->p(ILjava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    move-result v0

    .line 115
    if-eqz v0, :cond_4

    .line 116
    .line 117
    invoke-virtual {p0, v1}, Lcom/google/android/gms/internal/play_billing/y1;->B(I)Lcom/google/android/gms/internal/play_billing/F1;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    sget-object v2, Lcom/google/android/gms/internal/play_billing/y1;->k:Lsun/misc/Unsafe;

    .line 122
    .line 123
    invoke-virtual {v2, p1, v3, v4}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object v2

    .line 127
    invoke-interface {v0, v2}, Lcom/google/android/gms/internal/play_billing/F1;->b(Ljava/lang/Object;)V

    .line 128
    .line 129
    .line 130
    :cond_4
    :goto_1
    add-int/lit8 v1, v1, 0x3

    .line 131
    .line 132
    goto :goto_0

    .line 133
    :cond_5
    iget-object v0, p0, Lcom/google/android/gms/internal/play_billing/y1;->i:Lcom/google/android/gms/internal/play_billing/g1;

    .line 134
    .line 135
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 136
    .line 137
    .line 138
    invoke-static {p1}, Lcom/google/android/gms/internal/play_billing/g1;->d(Ljava/lang/Object;)V

    .line 139
    .line 140
    .line 141
    :goto_2
    return-void

    .line 142
    nop

    .line 143
    :pswitch_data_0
    .packed-switch 0x11
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final c(Ljava/lang/Object;[BIILcom/google/android/gms/internal/play_billing/X0;)V
    .locals 7

    .line 1
    const/4 v5, 0x0

    .line 2
    move-object v0, p0

    .line 3
    move-object v1, p1

    .line 4
    move-object v2, p2

    .line 5
    move v3, p3

    .line 6
    move v4, p4

    .line 7
    move-object v6, p5

    .line 8
    invoke-virtual/range {v0 .. v6}, Lcom/google/android/gms/internal/play_billing/y1;->t(Ljava/lang/Object;[BIIILcom/google/android/gms/internal/play_billing/X0;)I

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final d(Ljava/lang/Object;Lcom/google/android/gms/internal/play_billing/t1;)V
    .locals 17

    .line 1
    move-object/from16 v6, p0

    .line 2
    .line 3
    move-object/from16 v7, p1

    .line 4
    .line 5
    move-object/from16 v8, p2

    .line 6
    .line 7
    const/4 v9, 0x1

    .line 8
    sget-object v10, Lcom/google/android/gms/internal/play_billing/y1;->k:Lsun/misc/Unsafe;

    .line 9
    .line 10
    const v11, 0xfffff

    .line 11
    .line 12
    .line 13
    const/4 v12, 0x0

    .line 14
    move v0, v11

    .line 15
    move v1, v12

    .line 16
    move v13, v1

    .line 17
    :goto_0
    iget-object v2, v6, Lcom/google/android/gms/internal/play_billing/y1;->a:[I

    .line 18
    .line 19
    array-length v3, v2

    .line 20
    if-ge v13, v3, :cond_7

    .line 21
    .line 22
    invoke-virtual {v6, v13}, Lcom/google/android/gms/internal/play_billing/y1;->y(I)I

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    invoke-static {v3}, Lcom/google/android/gms/internal/play_billing/y1;->x(I)I

    .line 27
    .line 28
    .line 29
    move-result v4

    .line 30
    aget v14, v2, v13

    .line 31
    .line 32
    const/16 v5, 0x11

    .line 33
    .line 34
    if-gt v4, v5, :cond_2

    .line 35
    .line 36
    add-int/lit8 v5, v13, 0x2

    .line 37
    .line 38
    aget v5, v2, v5

    .line 39
    .line 40
    and-int v15, v5, v11

    .line 41
    .line 42
    if-eq v15, v0, :cond_1

    .line 43
    .line 44
    if-ne v15, v11, :cond_0

    .line 45
    .line 46
    move v1, v12

    .line 47
    goto :goto_1

    .line 48
    :cond_0
    int-to-long v0, v15

    .line 49
    invoke-virtual {v10, v7, v0, v1}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    move v1, v0

    .line 54
    :goto_1
    move v0, v15

    .line 55
    :cond_1
    ushr-int/lit8 v5, v5, 0x14

    .line 56
    .line 57
    shl-int v5, v9, v5

    .line 58
    .line 59
    move v15, v0

    .line 60
    move/from16 v16, v1

    .line 61
    .line 62
    goto :goto_2

    .line 63
    :cond_2
    move v15, v0

    .line 64
    move/from16 v16, v1

    .line 65
    .line 66
    move v5, v12

    .line 67
    :goto_2
    and-int v0, v3, v11

    .line 68
    .line 69
    int-to-long v0, v0

    .line 70
    packed-switch v4, :pswitch_data_0

    .line 71
    .line 72
    .line 73
    goto/16 :goto_5

    .line 74
    .line 75
    :pswitch_0
    invoke-virtual {v6, v7, v14, v13}, Lcom/google/android/gms/internal/play_billing/y1;->s(Ljava/lang/Object;II)Z

    .line 76
    .line 77
    .line 78
    move-result v2

    .line 79
    if-eqz v2, :cond_6

    .line 80
    .line 81
    invoke-virtual {v10, v7, v0, v1}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    invoke-virtual {v6, v13}, Lcom/google/android/gms/internal/play_billing/y1;->B(I)Lcom/google/android/gms/internal/play_billing/F1;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    invoke-virtual {v8, v14, v0, v1}, Lcom/google/android/gms/internal/play_billing/t1;->p(ILjava/lang/Object;Lcom/google/android/gms/internal/play_billing/F1;)V

    .line 90
    .line 91
    .line 92
    goto/16 :goto_5

    .line 93
    .line 94
    :pswitch_1
    invoke-virtual {v6, v7, v14, v13}, Lcom/google/android/gms/internal/play_billing/y1;->s(Ljava/lang/Object;II)Z

    .line 95
    .line 96
    .line 97
    move-result v2

    .line 98
    if-eqz v2, :cond_6

    .line 99
    .line 100
    invoke-static {v0, v1, v7}, Lcom/google/android/gms/internal/play_billing/y1;->z(JLjava/lang/Object;)J

    .line 101
    .line 102
    .line 103
    move-result-wide v0

    .line 104
    invoke-virtual {v8, v0, v1, v14}, Lcom/google/android/gms/internal/play_billing/t1;->d(JI)V

    .line 105
    .line 106
    .line 107
    goto/16 :goto_5

    .line 108
    .line 109
    :pswitch_2
    invoke-virtual {v6, v7, v14, v13}, Lcom/google/android/gms/internal/play_billing/y1;->s(Ljava/lang/Object;II)Z

    .line 110
    .line 111
    .line 112
    move-result v2

    .line 113
    if-eqz v2, :cond_6

    .line 114
    .line 115
    invoke-static {v0, v1, v7}, Lcom/google/android/gms/internal/play_billing/y1;->v(JLjava/lang/Object;)I

    .line 116
    .line 117
    .line 118
    move-result v0

    .line 119
    invoke-virtual {v8, v14, v0}, Lcom/google/android/gms/internal/play_billing/t1;->c(II)V

    .line 120
    .line 121
    .line 122
    goto/16 :goto_5

    .line 123
    .line 124
    :pswitch_3
    invoke-virtual {v6, v7, v14, v13}, Lcom/google/android/gms/internal/play_billing/y1;->s(Ljava/lang/Object;II)Z

    .line 125
    .line 126
    .line 127
    move-result v2

    .line 128
    if-eqz v2, :cond_6

    .line 129
    .line 130
    invoke-static {v0, v1, v7}, Lcom/google/android/gms/internal/play_billing/y1;->z(JLjava/lang/Object;)J

    .line 131
    .line 132
    .line 133
    move-result-wide v0

    .line 134
    invoke-virtual {v8, v0, v1, v14}, Lcom/google/android/gms/internal/play_billing/t1;->u(JI)V

    .line 135
    .line 136
    .line 137
    goto/16 :goto_5

    .line 138
    .line 139
    :pswitch_4
    invoke-virtual {v6, v7, v14, v13}, Lcom/google/android/gms/internal/play_billing/y1;->s(Ljava/lang/Object;II)Z

    .line 140
    .line 141
    .line 142
    move-result v2

    .line 143
    if-eqz v2, :cond_6

    .line 144
    .line 145
    invoke-static {v0, v1, v7}, Lcom/google/android/gms/internal/play_billing/y1;->v(JLjava/lang/Object;)I

    .line 146
    .line 147
    .line 148
    move-result v0

    .line 149
    invoke-virtual {v8, v14, v0}, Lcom/google/android/gms/internal/play_billing/t1;->t(II)V

    .line 150
    .line 151
    .line 152
    goto/16 :goto_5

    .line 153
    .line 154
    :pswitch_5
    invoke-virtual {v6, v7, v14, v13}, Lcom/google/android/gms/internal/play_billing/y1;->s(Ljava/lang/Object;II)Z

    .line 155
    .line 156
    .line 157
    move-result v2

    .line 158
    if-eqz v2, :cond_6

    .line 159
    .line 160
    invoke-static {v0, v1, v7}, Lcom/google/android/gms/internal/play_billing/y1;->v(JLjava/lang/Object;)I

    .line 161
    .line 162
    .line 163
    move-result v0

    .line 164
    invoke-virtual {v8, v14, v0}, Lcom/google/android/gms/internal/play_billing/t1;->l(II)V

    .line 165
    .line 166
    .line 167
    goto/16 :goto_5

    .line 168
    .line 169
    :pswitch_6
    invoke-virtual {v6, v7, v14, v13}, Lcom/google/android/gms/internal/play_billing/y1;->s(Ljava/lang/Object;II)Z

    .line 170
    .line 171
    .line 172
    move-result v2

    .line 173
    if-eqz v2, :cond_6

    .line 174
    .line 175
    invoke-static {v0, v1, v7}, Lcom/google/android/gms/internal/play_billing/y1;->v(JLjava/lang/Object;)I

    .line 176
    .line 177
    .line 178
    move-result v0

    .line 179
    invoke-virtual {v8, v14, v0}, Lcom/google/android/gms/internal/play_billing/t1;->f(II)V

    .line 180
    .line 181
    .line 182
    goto/16 :goto_5

    .line 183
    .line 184
    :pswitch_7
    invoke-virtual {v6, v7, v14, v13}, Lcom/google/android/gms/internal/play_billing/y1;->s(Ljava/lang/Object;II)Z

    .line 185
    .line 186
    .line 187
    move-result v2

    .line 188
    if-eqz v2, :cond_6

    .line 189
    .line 190
    invoke-virtual {v10, v7, v0, v1}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 191
    .line 192
    .line 193
    move-result-object v0

    .line 194
    check-cast v0, Lcom/google/android/gms/internal/play_billing/a1;

    .line 195
    .line 196
    invoke-virtual {v8, v14, v0}, Lcom/google/android/gms/internal/play_billing/t1;->i(ILcom/google/android/gms/internal/play_billing/a1;)V

    .line 197
    .line 198
    .line 199
    goto/16 :goto_5

    .line 200
    .line 201
    :pswitch_8
    invoke-virtual {v6, v7, v14, v13}, Lcom/google/android/gms/internal/play_billing/y1;->s(Ljava/lang/Object;II)Z

    .line 202
    .line 203
    .line 204
    move-result v2

    .line 205
    if-eqz v2, :cond_6

    .line 206
    .line 207
    invoke-virtual {v10, v7, v0, v1}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 208
    .line 209
    .line 210
    move-result-object v0

    .line 211
    invoke-virtual {v6, v13}, Lcom/google/android/gms/internal/play_billing/y1;->B(I)Lcom/google/android/gms/internal/play_billing/F1;

    .line 212
    .line 213
    .line 214
    move-result-object v1

    .line 215
    invoke-virtual {v8, v14, v0, v1}, Lcom/google/android/gms/internal/play_billing/t1;->s(ILjava/lang/Object;Lcom/google/android/gms/internal/play_billing/F1;)V

    .line 216
    .line 217
    .line 218
    goto/16 :goto_5

    .line 219
    .line 220
    :pswitch_9
    invoke-virtual {v6, v7, v14, v13}, Lcom/google/android/gms/internal/play_billing/y1;->s(Ljava/lang/Object;II)Z

    .line 221
    .line 222
    .line 223
    move-result v2

    .line 224
    if-eqz v2, :cond_6

    .line 225
    .line 226
    invoke-virtual {v10, v7, v0, v1}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 227
    .line 228
    .line 229
    move-result-object v0

    .line 230
    instance-of v1, v0, Ljava/lang/String;

    .line 231
    .line 232
    if-eqz v1, :cond_3

    .line 233
    .line 234
    check-cast v0, Ljava/lang/String;

    .line 235
    .line 236
    iget-object v1, v8, Lcom/google/android/gms/internal/play_billing/t1;->a:Ljava/lang/Object;

    .line 237
    .line 238
    check-cast v1, Lcom/google/android/gms/internal/play_billing/b1;

    .line 239
    .line 240
    invoke-virtual {v1, v0, v14}, Lcom/google/android/gms/internal/play_billing/b1;->d0(Ljava/lang/String;I)V

    .line 241
    .line 242
    .line 243
    goto/16 :goto_5

    .line 244
    .line 245
    :cond_3
    check-cast v0, Lcom/google/android/gms/internal/play_billing/a1;

    .line 246
    .line 247
    invoke-virtual {v8, v14, v0}, Lcom/google/android/gms/internal/play_billing/t1;->i(ILcom/google/android/gms/internal/play_billing/a1;)V

    .line 248
    .line 249
    .line 250
    goto/16 :goto_5

    .line 251
    .line 252
    :pswitch_a
    invoke-virtual {v6, v7, v14, v13}, Lcom/google/android/gms/internal/play_billing/y1;->s(Ljava/lang/Object;II)Z

    .line 253
    .line 254
    .line 255
    move-result v2

    .line 256
    if-eqz v2, :cond_6

    .line 257
    .line 258
    invoke-static {v0, v1, v7}, Lcom/google/android/gms/internal/play_billing/O1;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 259
    .line 260
    .line 261
    move-result-object v0

    .line 262
    check-cast v0, Ljava/lang/Boolean;

    .line 263
    .line 264
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 265
    .line 266
    .line 267
    move-result v0

    .line 268
    invoke-virtual {v8, v14, v0}, Lcom/google/android/gms/internal/play_billing/t1;->h(IZ)V

    .line 269
    .line 270
    .line 271
    goto/16 :goto_5

    .line 272
    .line 273
    :pswitch_b
    invoke-virtual {v6, v7, v14, v13}, Lcom/google/android/gms/internal/play_billing/y1;->s(Ljava/lang/Object;II)Z

    .line 274
    .line 275
    .line 276
    move-result v2

    .line 277
    if-eqz v2, :cond_6

    .line 278
    .line 279
    invoke-static {v0, v1, v7}, Lcom/google/android/gms/internal/play_billing/y1;->v(JLjava/lang/Object;)I

    .line 280
    .line 281
    .line 282
    move-result v0

    .line 283
    invoke-virtual {v8, v14, v0}, Lcom/google/android/gms/internal/play_billing/t1;->m(II)V

    .line 284
    .line 285
    .line 286
    goto/16 :goto_5

    .line 287
    .line 288
    :pswitch_c
    invoke-virtual {v6, v7, v14, v13}, Lcom/google/android/gms/internal/play_billing/y1;->s(Ljava/lang/Object;II)Z

    .line 289
    .line 290
    .line 291
    move-result v2

    .line 292
    if-eqz v2, :cond_6

    .line 293
    .line 294
    invoke-static {v0, v1, v7}, Lcom/google/android/gms/internal/play_billing/y1;->z(JLjava/lang/Object;)J

    .line 295
    .line 296
    .line 297
    move-result-wide v0

    .line 298
    invoke-virtual {v8, v0, v1, v14}, Lcom/google/android/gms/internal/play_billing/t1;->n(JI)V

    .line 299
    .line 300
    .line 301
    goto/16 :goto_5

    .line 302
    .line 303
    :pswitch_d
    invoke-virtual {v6, v7, v14, v13}, Lcom/google/android/gms/internal/play_billing/y1;->s(Ljava/lang/Object;II)Z

    .line 304
    .line 305
    .line 306
    move-result v2

    .line 307
    if-eqz v2, :cond_6

    .line 308
    .line 309
    invoke-static {v0, v1, v7}, Lcom/google/android/gms/internal/play_billing/y1;->v(JLjava/lang/Object;)I

    .line 310
    .line 311
    .line 312
    move-result v0

    .line 313
    invoke-virtual {v8, v14, v0}, Lcom/google/android/gms/internal/play_billing/t1;->q(II)V

    .line 314
    .line 315
    .line 316
    goto/16 :goto_5

    .line 317
    .line 318
    :pswitch_e
    invoke-virtual {v6, v7, v14, v13}, Lcom/google/android/gms/internal/play_billing/y1;->s(Ljava/lang/Object;II)Z

    .line 319
    .line 320
    .line 321
    move-result v2

    .line 322
    if-eqz v2, :cond_6

    .line 323
    .line 324
    invoke-static {v0, v1, v7}, Lcom/google/android/gms/internal/play_billing/y1;->z(JLjava/lang/Object;)J

    .line 325
    .line 326
    .line 327
    move-result-wide v0

    .line 328
    invoke-virtual {v8, v0, v1, v14}, Lcom/google/android/gms/internal/play_billing/t1;->g(JI)V

    .line 329
    .line 330
    .line 331
    goto/16 :goto_5

    .line 332
    .line 333
    :pswitch_f
    invoke-virtual {v6, v7, v14, v13}, Lcom/google/android/gms/internal/play_billing/y1;->s(Ljava/lang/Object;II)Z

    .line 334
    .line 335
    .line 336
    move-result v2

    .line 337
    if-eqz v2, :cond_6

    .line 338
    .line 339
    invoke-static {v0, v1, v7}, Lcom/google/android/gms/internal/play_billing/y1;->z(JLjava/lang/Object;)J

    .line 340
    .line 341
    .line 342
    move-result-wide v0

    .line 343
    invoke-virtual {v8, v0, v1, v14}, Lcom/google/android/gms/internal/play_billing/t1;->r(JI)V

    .line 344
    .line 345
    .line 346
    goto/16 :goto_5

    .line 347
    .line 348
    :pswitch_10
    invoke-virtual {v6, v7, v14, v13}, Lcom/google/android/gms/internal/play_billing/y1;->s(Ljava/lang/Object;II)Z

    .line 349
    .line 350
    .line 351
    move-result v2

    .line 352
    if-eqz v2, :cond_6

    .line 353
    .line 354
    invoke-static {v0, v1, v7}, Lcom/google/android/gms/internal/play_billing/O1;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 355
    .line 356
    .line 357
    move-result-object v0

    .line 358
    check-cast v0, Ljava/lang/Float;

    .line 359
    .line 360
    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    .line 361
    .line 362
    .line 363
    move-result v0

    .line 364
    invoke-virtual {v8, v14, v0}, Lcom/google/android/gms/internal/play_billing/t1;->o(IF)V

    .line 365
    .line 366
    .line 367
    goto/16 :goto_5

    .line 368
    .line 369
    :pswitch_11
    invoke-virtual {v6, v7, v14, v13}, Lcom/google/android/gms/internal/play_billing/y1;->s(Ljava/lang/Object;II)Z

    .line 370
    .line 371
    .line 372
    move-result v2

    .line 373
    if-eqz v2, :cond_6

    .line 374
    .line 375
    invoke-static {v0, v1, v7}, Lcom/google/android/gms/internal/play_billing/O1;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 376
    .line 377
    .line 378
    move-result-object v0

    .line 379
    check-cast v0, Ljava/lang/Double;

    .line 380
    .line 381
    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    .line 382
    .line 383
    .line 384
    move-result-wide v0

    .line 385
    invoke-virtual {v8, v14, v0, v1}, Lcom/google/android/gms/internal/play_billing/t1;->k(ID)V

    .line 386
    .line 387
    .line 388
    goto/16 :goto_5

    .line 389
    .line 390
    :pswitch_12
    invoke-virtual {v10, v7, v0, v1}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 391
    .line 392
    .line 393
    move-result-object v0

    .line 394
    if-nez v0, :cond_4

    .line 395
    .line 396
    goto/16 :goto_5

    .line 397
    .line 398
    :cond_4
    div-int/lit8 v13, v13, 0x3

    .line 399
    .line 400
    iget-object v0, v6, Lcom/google/android/gms/internal/play_billing/y1;->b:[Ljava/lang/Object;

    .line 401
    .line 402
    add-int/2addr v13, v13

    .line 403
    aget-object v0, v0, v13

    .line 404
    .line 405
    invoke-static {v0}, LA2/h;->o(Ljava/lang/Object;)V

    .line 406
    .line 407
    .line 408
    const/4 v0, 0x0

    .line 409
    throw v0

    .line 410
    :pswitch_13
    aget v2, v2, v13

    .line 411
    .line 412
    invoke-virtual {v10, v7, v0, v1}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 413
    .line 414
    .line 415
    move-result-object v0

    .line 416
    check-cast v0, Ljava/util/List;

    .line 417
    .line 418
    invoke-virtual {v6, v13}, Lcom/google/android/gms/internal/play_billing/y1;->B(I)Lcom/google/android/gms/internal/play_billing/F1;

    .line 419
    .line 420
    .line 421
    move-result-object v1

    .line 422
    sget-object v3, Lcom/google/android/gms/internal/play_billing/G1;->a:Lcom/google/android/gms/internal/play_billing/g1;

    .line 423
    .line 424
    if-eqz v0, :cond_6

    .line 425
    .line 426
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 427
    .line 428
    .line 429
    move-result v3

    .line 430
    if-nez v3, :cond_6

    .line 431
    .line 432
    move v3, v12

    .line 433
    :goto_3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 434
    .line 435
    .line 436
    move-result v4

    .line 437
    if-ge v3, v4, :cond_6

    .line 438
    .line 439
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 440
    .line 441
    .line 442
    move-result-object v4

    .line 443
    invoke-virtual {v8, v2, v4, v1}, Lcom/google/android/gms/internal/play_billing/t1;->p(ILjava/lang/Object;Lcom/google/android/gms/internal/play_billing/F1;)V

    .line 444
    .line 445
    .line 446
    add-int/2addr v3, v9

    .line 447
    goto :goto_3

    .line 448
    :pswitch_14
    aget v2, v2, v13

    .line 449
    .line 450
    invoke-virtual {v10, v7, v0, v1}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 451
    .line 452
    .line 453
    move-result-object v0

    .line 454
    check-cast v0, Ljava/util/List;

    .line 455
    .line 456
    invoke-static {v2, v0, v8, v9}, Lcom/google/android/gms/internal/play_billing/G1;->b(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/t1;Z)V

    .line 457
    .line 458
    .line 459
    goto/16 :goto_5

    .line 460
    .line 461
    :pswitch_15
    aget v2, v2, v13

    .line 462
    .line 463
    invoke-virtual {v10, v7, v0, v1}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 464
    .line 465
    .line 466
    move-result-object v0

    .line 467
    check-cast v0, Ljava/util/List;

    .line 468
    .line 469
    invoke-static {v2, v0, v8, v9}, Lcom/google/android/gms/internal/play_billing/G1;->a(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/t1;Z)V

    .line 470
    .line 471
    .line 472
    goto/16 :goto_5

    .line 473
    .line 474
    :pswitch_16
    aget v2, v2, v13

    .line 475
    .line 476
    invoke-virtual {v10, v7, v0, v1}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 477
    .line 478
    .line 479
    move-result-object v0

    .line 480
    check-cast v0, Ljava/util/List;

    .line 481
    .line 482
    invoke-static {v2, v0, v8, v9}, Lcom/google/android/gms/internal/play_billing/G1;->C(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/t1;Z)V

    .line 483
    .line 484
    .line 485
    goto/16 :goto_5

    .line 486
    .line 487
    :pswitch_17
    aget v2, v2, v13

    .line 488
    .line 489
    invoke-virtual {v10, v7, v0, v1}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 490
    .line 491
    .line 492
    move-result-object v0

    .line 493
    check-cast v0, Ljava/util/List;

    .line 494
    .line 495
    invoke-static {v2, v0, v8, v9}, Lcom/google/android/gms/internal/play_billing/G1;->B(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/t1;Z)V

    .line 496
    .line 497
    .line 498
    goto/16 :goto_5

    .line 499
    .line 500
    :pswitch_18
    aget v2, v2, v13

    .line 501
    .line 502
    invoke-virtual {v10, v7, v0, v1}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 503
    .line 504
    .line 505
    move-result-object v0

    .line 506
    check-cast v0, Ljava/util/List;

    .line 507
    .line 508
    invoke-static {v2, v0, v8, v9}, Lcom/google/android/gms/internal/play_billing/G1;->v(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/t1;Z)V

    .line 509
    .line 510
    .line 511
    goto/16 :goto_5

    .line 512
    .line 513
    :pswitch_19
    aget v2, v2, v13

    .line 514
    .line 515
    invoke-virtual {v10, v7, v0, v1}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 516
    .line 517
    .line 518
    move-result-object v0

    .line 519
    check-cast v0, Ljava/util/List;

    .line 520
    .line 521
    invoke-static {v2, v0, v8, v9}, Lcom/google/android/gms/internal/play_billing/G1;->c(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/t1;Z)V

    .line 522
    .line 523
    .line 524
    goto/16 :goto_5

    .line 525
    .line 526
    :pswitch_1a
    aget v2, v2, v13

    .line 527
    .line 528
    invoke-virtual {v10, v7, v0, v1}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 529
    .line 530
    .line 531
    move-result-object v0

    .line 532
    check-cast v0, Ljava/util/List;

    .line 533
    .line 534
    invoke-static {v2, v0, v8, v9}, Lcom/google/android/gms/internal/play_billing/G1;->t(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/t1;Z)V

    .line 535
    .line 536
    .line 537
    goto/16 :goto_5

    .line 538
    .line 539
    :pswitch_1b
    aget v2, v2, v13

    .line 540
    .line 541
    invoke-virtual {v10, v7, v0, v1}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 542
    .line 543
    .line 544
    move-result-object v0

    .line 545
    check-cast v0, Ljava/util/List;

    .line 546
    .line 547
    invoke-static {v2, v0, v8, v9}, Lcom/google/android/gms/internal/play_billing/G1;->w(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/t1;Z)V

    .line 548
    .line 549
    .line 550
    goto/16 :goto_5

    .line 551
    .line 552
    :pswitch_1c
    aget v2, v2, v13

    .line 553
    .line 554
    invoke-virtual {v10, v7, v0, v1}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 555
    .line 556
    .line 557
    move-result-object v0

    .line 558
    check-cast v0, Ljava/util/List;

    .line 559
    .line 560
    invoke-static {v2, v0, v8, v9}, Lcom/google/android/gms/internal/play_billing/G1;->x(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/t1;Z)V

    .line 561
    .line 562
    .line 563
    goto/16 :goto_5

    .line 564
    .line 565
    :pswitch_1d
    aget v2, v2, v13

    .line 566
    .line 567
    invoke-virtual {v10, v7, v0, v1}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 568
    .line 569
    .line 570
    move-result-object v0

    .line 571
    check-cast v0, Ljava/util/List;

    .line 572
    .line 573
    invoke-static {v2, v0, v8, v9}, Lcom/google/android/gms/internal/play_billing/G1;->z(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/t1;Z)V

    .line 574
    .line 575
    .line 576
    goto/16 :goto_5

    .line 577
    .line 578
    :pswitch_1e
    aget v2, v2, v13

    .line 579
    .line 580
    invoke-virtual {v10, v7, v0, v1}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 581
    .line 582
    .line 583
    move-result-object v0

    .line 584
    check-cast v0, Ljava/util/List;

    .line 585
    .line 586
    invoke-static {v2, v0, v8, v9}, Lcom/google/android/gms/internal/play_billing/G1;->d(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/t1;Z)V

    .line 587
    .line 588
    .line 589
    goto/16 :goto_5

    .line 590
    .line 591
    :pswitch_1f
    aget v2, v2, v13

    .line 592
    .line 593
    invoke-virtual {v10, v7, v0, v1}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 594
    .line 595
    .line 596
    move-result-object v0

    .line 597
    check-cast v0, Ljava/util/List;

    .line 598
    .line 599
    invoke-static {v2, v0, v8, v9}, Lcom/google/android/gms/internal/play_billing/G1;->A(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/t1;Z)V

    .line 600
    .line 601
    .line 602
    goto/16 :goto_5

    .line 603
    .line 604
    :pswitch_20
    aget v2, v2, v13

    .line 605
    .line 606
    invoke-virtual {v10, v7, v0, v1}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 607
    .line 608
    .line 609
    move-result-object v0

    .line 610
    check-cast v0, Ljava/util/List;

    .line 611
    .line 612
    invoke-static {v2, v0, v8, v9}, Lcom/google/android/gms/internal/play_billing/G1;->y(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/t1;Z)V

    .line 613
    .line 614
    .line 615
    goto/16 :goto_5

    .line 616
    .line 617
    :pswitch_21
    aget v2, v2, v13

    .line 618
    .line 619
    invoke-virtual {v10, v7, v0, v1}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 620
    .line 621
    .line 622
    move-result-object v0

    .line 623
    check-cast v0, Ljava/util/List;

    .line 624
    .line 625
    invoke-static {v2, v0, v8, v9}, Lcom/google/android/gms/internal/play_billing/G1;->u(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/t1;Z)V

    .line 626
    .line 627
    .line 628
    goto/16 :goto_5

    .line 629
    .line 630
    :pswitch_22
    aget v2, v2, v13

    .line 631
    .line 632
    invoke-virtual {v10, v7, v0, v1}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 633
    .line 634
    .line 635
    move-result-object v0

    .line 636
    check-cast v0, Ljava/util/List;

    .line 637
    .line 638
    invoke-static {v2, v0, v8, v12}, Lcom/google/android/gms/internal/play_billing/G1;->b(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/t1;Z)V

    .line 639
    .line 640
    .line 641
    goto/16 :goto_5

    .line 642
    .line 643
    :pswitch_23
    aget v2, v2, v13

    .line 644
    .line 645
    invoke-virtual {v10, v7, v0, v1}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 646
    .line 647
    .line 648
    move-result-object v0

    .line 649
    check-cast v0, Ljava/util/List;

    .line 650
    .line 651
    invoke-static {v2, v0, v8, v12}, Lcom/google/android/gms/internal/play_billing/G1;->a(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/t1;Z)V

    .line 652
    .line 653
    .line 654
    goto/16 :goto_5

    .line 655
    .line 656
    :pswitch_24
    aget v2, v2, v13

    .line 657
    .line 658
    invoke-virtual {v10, v7, v0, v1}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 659
    .line 660
    .line 661
    move-result-object v0

    .line 662
    check-cast v0, Ljava/util/List;

    .line 663
    .line 664
    invoke-static {v2, v0, v8, v12}, Lcom/google/android/gms/internal/play_billing/G1;->C(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/t1;Z)V

    .line 665
    .line 666
    .line 667
    goto/16 :goto_5

    .line 668
    .line 669
    :pswitch_25
    aget v2, v2, v13

    .line 670
    .line 671
    invoke-virtual {v10, v7, v0, v1}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 672
    .line 673
    .line 674
    move-result-object v0

    .line 675
    check-cast v0, Ljava/util/List;

    .line 676
    .line 677
    invoke-static {v2, v0, v8, v12}, Lcom/google/android/gms/internal/play_billing/G1;->B(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/t1;Z)V

    .line 678
    .line 679
    .line 680
    goto/16 :goto_5

    .line 681
    .line 682
    :pswitch_26
    aget v2, v2, v13

    .line 683
    .line 684
    invoke-virtual {v10, v7, v0, v1}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 685
    .line 686
    .line 687
    move-result-object v0

    .line 688
    check-cast v0, Ljava/util/List;

    .line 689
    .line 690
    invoke-static {v2, v0, v8, v12}, Lcom/google/android/gms/internal/play_billing/G1;->v(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/t1;Z)V

    .line 691
    .line 692
    .line 693
    goto/16 :goto_5

    .line 694
    .line 695
    :pswitch_27
    aget v2, v2, v13

    .line 696
    .line 697
    invoke-virtual {v10, v7, v0, v1}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 698
    .line 699
    .line 700
    move-result-object v0

    .line 701
    check-cast v0, Ljava/util/List;

    .line 702
    .line 703
    invoke-static {v2, v0, v8, v12}, Lcom/google/android/gms/internal/play_billing/G1;->c(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/t1;Z)V

    .line 704
    .line 705
    .line 706
    goto/16 :goto_5

    .line 707
    .line 708
    :pswitch_28
    aget v2, v2, v13

    .line 709
    .line 710
    invoke-virtual {v10, v7, v0, v1}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 711
    .line 712
    .line 713
    move-result-object v0

    .line 714
    check-cast v0, Ljava/util/List;

    .line 715
    .line 716
    sget-object v1, Lcom/google/android/gms/internal/play_billing/G1;->a:Lcom/google/android/gms/internal/play_billing/g1;

    .line 717
    .line 718
    if-eqz v0, :cond_6

    .line 719
    .line 720
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 721
    .line 722
    .line 723
    move-result v1

    .line 724
    if-nez v1, :cond_6

    .line 725
    .line 726
    invoke-virtual {v8, v2, v0}, Lcom/google/android/gms/internal/play_billing/t1;->j(ILjava/util/List;)V

    .line 727
    .line 728
    .line 729
    goto/16 :goto_5

    .line 730
    .line 731
    :pswitch_29
    aget v2, v2, v13

    .line 732
    .line 733
    invoke-virtual {v10, v7, v0, v1}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 734
    .line 735
    .line 736
    move-result-object v0

    .line 737
    check-cast v0, Ljava/util/List;

    .line 738
    .line 739
    invoke-virtual {v6, v13}, Lcom/google/android/gms/internal/play_billing/y1;->B(I)Lcom/google/android/gms/internal/play_billing/F1;

    .line 740
    .line 741
    .line 742
    move-result-object v1

    .line 743
    sget-object v3, Lcom/google/android/gms/internal/play_billing/G1;->a:Lcom/google/android/gms/internal/play_billing/g1;

    .line 744
    .line 745
    if-eqz v0, :cond_6

    .line 746
    .line 747
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 748
    .line 749
    .line 750
    move-result v3

    .line 751
    if-nez v3, :cond_6

    .line 752
    .line 753
    move v3, v12

    .line 754
    :goto_4
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 755
    .line 756
    .line 757
    move-result v4

    .line 758
    if-ge v3, v4, :cond_6

    .line 759
    .line 760
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 761
    .line 762
    .line 763
    move-result-object v4

    .line 764
    invoke-virtual {v8, v2, v4, v1}, Lcom/google/android/gms/internal/play_billing/t1;->s(ILjava/lang/Object;Lcom/google/android/gms/internal/play_billing/F1;)V

    .line 765
    .line 766
    .line 767
    add-int/2addr v3, v9

    .line 768
    goto :goto_4

    .line 769
    :pswitch_2a
    aget v2, v2, v13

    .line 770
    .line 771
    invoke-virtual {v10, v7, v0, v1}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 772
    .line 773
    .line 774
    move-result-object v0

    .line 775
    check-cast v0, Ljava/util/List;

    .line 776
    .line 777
    sget-object v1, Lcom/google/android/gms/internal/play_billing/G1;->a:Lcom/google/android/gms/internal/play_billing/g1;

    .line 778
    .line 779
    if-eqz v0, :cond_6

    .line 780
    .line 781
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 782
    .line 783
    .line 784
    move-result v1

    .line 785
    if-nez v1, :cond_6

    .line 786
    .line 787
    invoke-virtual {v8, v2, v0}, Lcom/google/android/gms/internal/play_billing/t1;->e(ILjava/util/List;)V

    .line 788
    .line 789
    .line 790
    goto/16 :goto_5

    .line 791
    .line 792
    :pswitch_2b
    aget v2, v2, v13

    .line 793
    .line 794
    invoke-virtual {v10, v7, v0, v1}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 795
    .line 796
    .line 797
    move-result-object v0

    .line 798
    check-cast v0, Ljava/util/List;

    .line 799
    .line 800
    invoke-static {v2, v0, v8, v12}, Lcom/google/android/gms/internal/play_billing/G1;->t(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/t1;Z)V

    .line 801
    .line 802
    .line 803
    goto/16 :goto_5

    .line 804
    .line 805
    :pswitch_2c
    aget v2, v2, v13

    .line 806
    .line 807
    invoke-virtual {v10, v7, v0, v1}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 808
    .line 809
    .line 810
    move-result-object v0

    .line 811
    check-cast v0, Ljava/util/List;

    .line 812
    .line 813
    invoke-static {v2, v0, v8, v12}, Lcom/google/android/gms/internal/play_billing/G1;->w(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/t1;Z)V

    .line 814
    .line 815
    .line 816
    goto/16 :goto_5

    .line 817
    .line 818
    :pswitch_2d
    aget v2, v2, v13

    .line 819
    .line 820
    invoke-virtual {v10, v7, v0, v1}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 821
    .line 822
    .line 823
    move-result-object v0

    .line 824
    check-cast v0, Ljava/util/List;

    .line 825
    .line 826
    invoke-static {v2, v0, v8, v12}, Lcom/google/android/gms/internal/play_billing/G1;->x(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/t1;Z)V

    .line 827
    .line 828
    .line 829
    goto/16 :goto_5

    .line 830
    .line 831
    :pswitch_2e
    aget v2, v2, v13

    .line 832
    .line 833
    invoke-virtual {v10, v7, v0, v1}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 834
    .line 835
    .line 836
    move-result-object v0

    .line 837
    check-cast v0, Ljava/util/List;

    .line 838
    .line 839
    invoke-static {v2, v0, v8, v12}, Lcom/google/android/gms/internal/play_billing/G1;->z(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/t1;Z)V

    .line 840
    .line 841
    .line 842
    goto/16 :goto_5

    .line 843
    .line 844
    :pswitch_2f
    aget v2, v2, v13

    .line 845
    .line 846
    invoke-virtual {v10, v7, v0, v1}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 847
    .line 848
    .line 849
    move-result-object v0

    .line 850
    check-cast v0, Ljava/util/List;

    .line 851
    .line 852
    invoke-static {v2, v0, v8, v12}, Lcom/google/android/gms/internal/play_billing/G1;->d(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/t1;Z)V

    .line 853
    .line 854
    .line 855
    goto/16 :goto_5

    .line 856
    .line 857
    :pswitch_30
    aget v2, v2, v13

    .line 858
    .line 859
    invoke-virtual {v10, v7, v0, v1}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 860
    .line 861
    .line 862
    move-result-object v0

    .line 863
    check-cast v0, Ljava/util/List;

    .line 864
    .line 865
    invoke-static {v2, v0, v8, v12}, Lcom/google/android/gms/internal/play_billing/G1;->A(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/t1;Z)V

    .line 866
    .line 867
    .line 868
    goto/16 :goto_5

    .line 869
    .line 870
    :pswitch_31
    aget v2, v2, v13

    .line 871
    .line 872
    invoke-virtual {v10, v7, v0, v1}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 873
    .line 874
    .line 875
    move-result-object v0

    .line 876
    check-cast v0, Ljava/util/List;

    .line 877
    .line 878
    invoke-static {v2, v0, v8, v12}, Lcom/google/android/gms/internal/play_billing/G1;->y(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/t1;Z)V

    .line 879
    .line 880
    .line 881
    goto/16 :goto_5

    .line 882
    .line 883
    :pswitch_32
    aget v2, v2, v13

    .line 884
    .line 885
    invoke-virtual {v10, v7, v0, v1}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 886
    .line 887
    .line 888
    move-result-object v0

    .line 889
    check-cast v0, Ljava/util/List;

    .line 890
    .line 891
    invoke-static {v2, v0, v8, v12}, Lcom/google/android/gms/internal/play_billing/G1;->u(ILjava/util/List;Lcom/google/android/gms/internal/play_billing/t1;Z)V

    .line 892
    .line 893
    .line 894
    goto/16 :goto_5

    .line 895
    .line 896
    :pswitch_33
    move-wide v3, v0

    .line 897
    move-object/from16 v0, p0

    .line 898
    .line 899
    move-object/from16 v1, p1

    .line 900
    .line 901
    move v2, v13

    .line 902
    move-wide v11, v3

    .line 903
    move v3, v15

    .line 904
    move/from16 v4, v16

    .line 905
    .line 906
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/y1;->q(Ljava/lang/Object;IIII)Z

    .line 907
    .line 908
    .line 909
    move-result v0

    .line 910
    if-eqz v0, :cond_6

    .line 911
    .line 912
    invoke-virtual {v10, v7, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 913
    .line 914
    .line 915
    move-result-object v0

    .line 916
    invoke-virtual {v6, v13}, Lcom/google/android/gms/internal/play_billing/y1;->B(I)Lcom/google/android/gms/internal/play_billing/F1;

    .line 917
    .line 918
    .line 919
    move-result-object v1

    .line 920
    invoke-virtual {v8, v14, v0, v1}, Lcom/google/android/gms/internal/play_billing/t1;->p(ILjava/lang/Object;Lcom/google/android/gms/internal/play_billing/F1;)V

    .line 921
    .line 922
    .line 923
    goto/16 :goto_5

    .line 924
    .line 925
    :pswitch_34
    move-wide v11, v0

    .line 926
    move-object/from16 v0, p0

    .line 927
    .line 928
    move-object/from16 v1, p1

    .line 929
    .line 930
    move v2, v13

    .line 931
    move v3, v15

    .line 932
    move/from16 v4, v16

    .line 933
    .line 934
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/y1;->q(Ljava/lang/Object;IIII)Z

    .line 935
    .line 936
    .line 937
    move-result v0

    .line 938
    if-eqz v0, :cond_6

    .line 939
    .line 940
    invoke-virtual {v10, v7, v11, v12}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 941
    .line 942
    .line 943
    move-result-wide v0

    .line 944
    invoke-virtual {v8, v0, v1, v14}, Lcom/google/android/gms/internal/play_billing/t1;->d(JI)V

    .line 945
    .line 946
    .line 947
    goto/16 :goto_5

    .line 948
    .line 949
    :pswitch_35
    move-wide v11, v0

    .line 950
    move-object/from16 v0, p0

    .line 951
    .line 952
    move-object/from16 v1, p1

    .line 953
    .line 954
    move v2, v13

    .line 955
    move v3, v15

    .line 956
    move/from16 v4, v16

    .line 957
    .line 958
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/y1;->q(Ljava/lang/Object;IIII)Z

    .line 959
    .line 960
    .line 961
    move-result v0

    .line 962
    if-eqz v0, :cond_6

    .line 963
    .line 964
    invoke-virtual {v10, v7, v11, v12}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 965
    .line 966
    .line 967
    move-result v0

    .line 968
    invoke-virtual {v8, v14, v0}, Lcom/google/android/gms/internal/play_billing/t1;->c(II)V

    .line 969
    .line 970
    .line 971
    goto/16 :goto_5

    .line 972
    .line 973
    :pswitch_36
    move-wide v11, v0

    .line 974
    move-object/from16 v0, p0

    .line 975
    .line 976
    move-object/from16 v1, p1

    .line 977
    .line 978
    move v2, v13

    .line 979
    move v3, v15

    .line 980
    move/from16 v4, v16

    .line 981
    .line 982
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/y1;->q(Ljava/lang/Object;IIII)Z

    .line 983
    .line 984
    .line 985
    move-result v0

    .line 986
    if-eqz v0, :cond_6

    .line 987
    .line 988
    invoke-virtual {v10, v7, v11, v12}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 989
    .line 990
    .line 991
    move-result-wide v0

    .line 992
    invoke-virtual {v8, v0, v1, v14}, Lcom/google/android/gms/internal/play_billing/t1;->u(JI)V

    .line 993
    .line 994
    .line 995
    goto/16 :goto_5

    .line 996
    .line 997
    :pswitch_37
    move-wide v11, v0

    .line 998
    move-object/from16 v0, p0

    .line 999
    .line 1000
    move-object/from16 v1, p1

    .line 1001
    .line 1002
    move v2, v13

    .line 1003
    move v3, v15

    .line 1004
    move/from16 v4, v16

    .line 1005
    .line 1006
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/y1;->q(Ljava/lang/Object;IIII)Z

    .line 1007
    .line 1008
    .line 1009
    move-result v0

    .line 1010
    if-eqz v0, :cond_6

    .line 1011
    .line 1012
    invoke-virtual {v10, v7, v11, v12}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1013
    .line 1014
    .line 1015
    move-result v0

    .line 1016
    invoke-virtual {v8, v14, v0}, Lcom/google/android/gms/internal/play_billing/t1;->t(II)V

    .line 1017
    .line 1018
    .line 1019
    goto/16 :goto_5

    .line 1020
    .line 1021
    :pswitch_38
    move-wide v11, v0

    .line 1022
    move-object/from16 v0, p0

    .line 1023
    .line 1024
    move-object/from16 v1, p1

    .line 1025
    .line 1026
    move v2, v13

    .line 1027
    move v3, v15

    .line 1028
    move/from16 v4, v16

    .line 1029
    .line 1030
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/y1;->q(Ljava/lang/Object;IIII)Z

    .line 1031
    .line 1032
    .line 1033
    move-result v0

    .line 1034
    if-eqz v0, :cond_6

    .line 1035
    .line 1036
    invoke-virtual {v10, v7, v11, v12}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1037
    .line 1038
    .line 1039
    move-result v0

    .line 1040
    invoke-virtual {v8, v14, v0}, Lcom/google/android/gms/internal/play_billing/t1;->l(II)V

    .line 1041
    .line 1042
    .line 1043
    goto/16 :goto_5

    .line 1044
    .line 1045
    :pswitch_39
    move-wide v11, v0

    .line 1046
    move-object/from16 v0, p0

    .line 1047
    .line 1048
    move-object/from16 v1, p1

    .line 1049
    .line 1050
    move v2, v13

    .line 1051
    move v3, v15

    .line 1052
    move/from16 v4, v16

    .line 1053
    .line 1054
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/y1;->q(Ljava/lang/Object;IIII)Z

    .line 1055
    .line 1056
    .line 1057
    move-result v0

    .line 1058
    if-eqz v0, :cond_6

    .line 1059
    .line 1060
    invoke-virtual {v10, v7, v11, v12}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1061
    .line 1062
    .line 1063
    move-result v0

    .line 1064
    invoke-virtual {v8, v14, v0}, Lcom/google/android/gms/internal/play_billing/t1;->f(II)V

    .line 1065
    .line 1066
    .line 1067
    goto/16 :goto_5

    .line 1068
    .line 1069
    :pswitch_3a
    move-wide v11, v0

    .line 1070
    move-object/from16 v0, p0

    .line 1071
    .line 1072
    move-object/from16 v1, p1

    .line 1073
    .line 1074
    move v2, v13

    .line 1075
    move v3, v15

    .line 1076
    move/from16 v4, v16

    .line 1077
    .line 1078
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/y1;->q(Ljava/lang/Object;IIII)Z

    .line 1079
    .line 1080
    .line 1081
    move-result v0

    .line 1082
    if-eqz v0, :cond_6

    .line 1083
    .line 1084
    invoke-virtual {v10, v7, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1085
    .line 1086
    .line 1087
    move-result-object v0

    .line 1088
    check-cast v0, Lcom/google/android/gms/internal/play_billing/a1;

    .line 1089
    .line 1090
    invoke-virtual {v8, v14, v0}, Lcom/google/android/gms/internal/play_billing/t1;->i(ILcom/google/android/gms/internal/play_billing/a1;)V

    .line 1091
    .line 1092
    .line 1093
    goto/16 :goto_5

    .line 1094
    .line 1095
    :pswitch_3b
    move-wide v11, v0

    .line 1096
    move-object/from16 v0, p0

    .line 1097
    .line 1098
    move-object/from16 v1, p1

    .line 1099
    .line 1100
    move v2, v13

    .line 1101
    move v3, v15

    .line 1102
    move/from16 v4, v16

    .line 1103
    .line 1104
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/y1;->q(Ljava/lang/Object;IIII)Z

    .line 1105
    .line 1106
    .line 1107
    move-result v0

    .line 1108
    if-eqz v0, :cond_6

    .line 1109
    .line 1110
    invoke-virtual {v10, v7, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1111
    .line 1112
    .line 1113
    move-result-object v0

    .line 1114
    invoke-virtual {v6, v13}, Lcom/google/android/gms/internal/play_billing/y1;->B(I)Lcom/google/android/gms/internal/play_billing/F1;

    .line 1115
    .line 1116
    .line 1117
    move-result-object v1

    .line 1118
    invoke-virtual {v8, v14, v0, v1}, Lcom/google/android/gms/internal/play_billing/t1;->s(ILjava/lang/Object;Lcom/google/android/gms/internal/play_billing/F1;)V

    .line 1119
    .line 1120
    .line 1121
    goto/16 :goto_5

    .line 1122
    .line 1123
    :pswitch_3c
    move-wide v11, v0

    .line 1124
    move-object/from16 v0, p0

    .line 1125
    .line 1126
    move-object/from16 v1, p1

    .line 1127
    .line 1128
    move v2, v13

    .line 1129
    move v3, v15

    .line 1130
    move/from16 v4, v16

    .line 1131
    .line 1132
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/y1;->q(Ljava/lang/Object;IIII)Z

    .line 1133
    .line 1134
    .line 1135
    move-result v0

    .line 1136
    if-eqz v0, :cond_6

    .line 1137
    .line 1138
    invoke-virtual {v10, v7, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1139
    .line 1140
    .line 1141
    move-result-object v0

    .line 1142
    instance-of v1, v0, Ljava/lang/String;

    .line 1143
    .line 1144
    if-eqz v1, :cond_5

    .line 1145
    .line 1146
    check-cast v0, Ljava/lang/String;

    .line 1147
    .line 1148
    iget-object v1, v8, Lcom/google/android/gms/internal/play_billing/t1;->a:Ljava/lang/Object;

    .line 1149
    .line 1150
    check-cast v1, Lcom/google/android/gms/internal/play_billing/b1;

    .line 1151
    .line 1152
    invoke-virtual {v1, v0, v14}, Lcom/google/android/gms/internal/play_billing/b1;->d0(Ljava/lang/String;I)V

    .line 1153
    .line 1154
    .line 1155
    goto/16 :goto_5

    .line 1156
    .line 1157
    :cond_5
    check-cast v0, Lcom/google/android/gms/internal/play_billing/a1;

    .line 1158
    .line 1159
    invoke-virtual {v8, v14, v0}, Lcom/google/android/gms/internal/play_billing/t1;->i(ILcom/google/android/gms/internal/play_billing/a1;)V

    .line 1160
    .line 1161
    .line 1162
    goto/16 :goto_5

    .line 1163
    .line 1164
    :pswitch_3d
    move-wide v11, v0

    .line 1165
    move-object/from16 v0, p0

    .line 1166
    .line 1167
    move-object/from16 v1, p1

    .line 1168
    .line 1169
    move v2, v13

    .line 1170
    move v3, v15

    .line 1171
    move/from16 v4, v16

    .line 1172
    .line 1173
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/y1;->q(Ljava/lang/Object;IIII)Z

    .line 1174
    .line 1175
    .line 1176
    move-result v0

    .line 1177
    if-eqz v0, :cond_6

    .line 1178
    .line 1179
    invoke-static {v11, v12, v7}, Lcom/google/android/gms/internal/play_billing/O1;->t(JLjava/lang/Object;)Z

    .line 1180
    .line 1181
    .line 1182
    move-result v0

    .line 1183
    invoke-virtual {v8, v14, v0}, Lcom/google/android/gms/internal/play_billing/t1;->h(IZ)V

    .line 1184
    .line 1185
    .line 1186
    goto/16 :goto_5

    .line 1187
    .line 1188
    :pswitch_3e
    move-wide v11, v0

    .line 1189
    move-object/from16 v0, p0

    .line 1190
    .line 1191
    move-object/from16 v1, p1

    .line 1192
    .line 1193
    move v2, v13

    .line 1194
    move v3, v15

    .line 1195
    move/from16 v4, v16

    .line 1196
    .line 1197
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/y1;->q(Ljava/lang/Object;IIII)Z

    .line 1198
    .line 1199
    .line 1200
    move-result v0

    .line 1201
    if-eqz v0, :cond_6

    .line 1202
    .line 1203
    invoke-virtual {v10, v7, v11, v12}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1204
    .line 1205
    .line 1206
    move-result v0

    .line 1207
    invoke-virtual {v8, v14, v0}, Lcom/google/android/gms/internal/play_billing/t1;->m(II)V

    .line 1208
    .line 1209
    .line 1210
    goto/16 :goto_5

    .line 1211
    .line 1212
    :pswitch_3f
    move-wide v11, v0

    .line 1213
    move-object/from16 v0, p0

    .line 1214
    .line 1215
    move-object/from16 v1, p1

    .line 1216
    .line 1217
    move v2, v13

    .line 1218
    move v3, v15

    .line 1219
    move/from16 v4, v16

    .line 1220
    .line 1221
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/y1;->q(Ljava/lang/Object;IIII)Z

    .line 1222
    .line 1223
    .line 1224
    move-result v0

    .line 1225
    if-eqz v0, :cond_6

    .line 1226
    .line 1227
    invoke-virtual {v10, v7, v11, v12}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1228
    .line 1229
    .line 1230
    move-result-wide v0

    .line 1231
    invoke-virtual {v8, v0, v1, v14}, Lcom/google/android/gms/internal/play_billing/t1;->n(JI)V

    .line 1232
    .line 1233
    .line 1234
    goto/16 :goto_5

    .line 1235
    .line 1236
    :pswitch_40
    move-wide v11, v0

    .line 1237
    move-object/from16 v0, p0

    .line 1238
    .line 1239
    move-object/from16 v1, p1

    .line 1240
    .line 1241
    move v2, v13

    .line 1242
    move v3, v15

    .line 1243
    move/from16 v4, v16

    .line 1244
    .line 1245
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/y1;->q(Ljava/lang/Object;IIII)Z

    .line 1246
    .line 1247
    .line 1248
    move-result v0

    .line 1249
    if-eqz v0, :cond_6

    .line 1250
    .line 1251
    invoke-virtual {v10, v7, v11, v12}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1252
    .line 1253
    .line 1254
    move-result v0

    .line 1255
    invoke-virtual {v8, v14, v0}, Lcom/google/android/gms/internal/play_billing/t1;->q(II)V

    .line 1256
    .line 1257
    .line 1258
    goto/16 :goto_5

    .line 1259
    .line 1260
    :pswitch_41
    move-wide v11, v0

    .line 1261
    move-object/from16 v0, p0

    .line 1262
    .line 1263
    move-object/from16 v1, p1

    .line 1264
    .line 1265
    move v2, v13

    .line 1266
    move v3, v15

    .line 1267
    move/from16 v4, v16

    .line 1268
    .line 1269
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/y1;->q(Ljava/lang/Object;IIII)Z

    .line 1270
    .line 1271
    .line 1272
    move-result v0

    .line 1273
    if-eqz v0, :cond_6

    .line 1274
    .line 1275
    invoke-virtual {v10, v7, v11, v12}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1276
    .line 1277
    .line 1278
    move-result-wide v0

    .line 1279
    invoke-virtual {v8, v0, v1, v14}, Lcom/google/android/gms/internal/play_billing/t1;->g(JI)V

    .line 1280
    .line 1281
    .line 1282
    goto :goto_5

    .line 1283
    :pswitch_42
    move-wide v11, v0

    .line 1284
    move-object/from16 v0, p0

    .line 1285
    .line 1286
    move-object/from16 v1, p1

    .line 1287
    .line 1288
    move v2, v13

    .line 1289
    move v3, v15

    .line 1290
    move/from16 v4, v16

    .line 1291
    .line 1292
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/y1;->q(Ljava/lang/Object;IIII)Z

    .line 1293
    .line 1294
    .line 1295
    move-result v0

    .line 1296
    if-eqz v0, :cond_6

    .line 1297
    .line 1298
    invoke-virtual {v10, v7, v11, v12}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1299
    .line 1300
    .line 1301
    move-result-wide v0

    .line 1302
    invoke-virtual {v8, v0, v1, v14}, Lcom/google/android/gms/internal/play_billing/t1;->r(JI)V

    .line 1303
    .line 1304
    .line 1305
    goto :goto_5

    .line 1306
    :pswitch_43
    move-wide v11, v0

    .line 1307
    move-object/from16 v0, p0

    .line 1308
    .line 1309
    move-object/from16 v1, p1

    .line 1310
    .line 1311
    move v2, v13

    .line 1312
    move v3, v15

    .line 1313
    move/from16 v4, v16

    .line 1314
    .line 1315
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/y1;->q(Ljava/lang/Object;IIII)Z

    .line 1316
    .line 1317
    .line 1318
    move-result v0

    .line 1319
    if-eqz v0, :cond_6

    .line 1320
    .line 1321
    invoke-static {v11, v12, v7}, Lcom/google/android/gms/internal/play_billing/O1;->e(JLjava/lang/Object;)F

    .line 1322
    .line 1323
    .line 1324
    move-result v0

    .line 1325
    invoke-virtual {v8, v14, v0}, Lcom/google/android/gms/internal/play_billing/t1;->o(IF)V

    .line 1326
    .line 1327
    .line 1328
    goto :goto_5

    .line 1329
    :pswitch_44
    move-wide v11, v0

    .line 1330
    move-object/from16 v0, p0

    .line 1331
    .line 1332
    move-object/from16 v1, p1

    .line 1333
    .line 1334
    move v2, v13

    .line 1335
    move v3, v15

    .line 1336
    move/from16 v4, v16

    .line 1337
    .line 1338
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/y1;->q(Ljava/lang/Object;IIII)Z

    .line 1339
    .line 1340
    .line 1341
    move-result v0

    .line 1342
    if-eqz v0, :cond_6

    .line 1343
    .line 1344
    invoke-static {v11, v12, v7}, Lcom/google/android/gms/internal/play_billing/O1;->d(JLjava/lang/Object;)D

    .line 1345
    .line 1346
    .line 1347
    move-result-wide v0

    .line 1348
    invoke-virtual {v8, v14, v0, v1}, Lcom/google/android/gms/internal/play_billing/t1;->k(ID)V

    .line 1349
    .line 1350
    .line 1351
    :cond_6
    :goto_5
    add-int/lit8 v13, v13, 0x3

    .line 1352
    .line 1353
    move v0, v15

    .line 1354
    move/from16 v1, v16

    .line 1355
    .line 1356
    const v11, 0xfffff

    .line 1357
    .line 1358
    .line 1359
    const/4 v12, 0x0

    .line 1360
    goto/16 :goto_0

    .line 1361
    .line 1362
    :cond_7
    move-object v0, v7

    .line 1363
    check-cast v0, Lcom/google/android/gms/internal/play_billing/i1;

    .line 1364
    .line 1365
    iget-object v0, v0, Lcom/google/android/gms/internal/play_billing/i1;->zzc:Lcom/google/android/gms/internal/play_billing/J1;

    .line 1366
    .line 1367
    invoke-virtual {v0, v8}, Lcom/google/android/gms/internal/play_billing/J1;->d(Lcom/google/android/gms/internal/play_billing/t1;)V

    .line 1368
    .line 1369
    .line 1370
    return-void

    .line 1371
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_44
        :pswitch_43
        :pswitch_42
        :pswitch_41
        :pswitch_40
        :pswitch_3f
        :pswitch_3e
        :pswitch_3d
        :pswitch_3c
        :pswitch_3b
        :pswitch_3a
        :pswitch_39
        :pswitch_38
        :pswitch_37
        :pswitch_36
        :pswitch_35
        :pswitch_34
        :pswitch_33
        :pswitch_32
        :pswitch_31
        :pswitch_30
        :pswitch_2f
        :pswitch_2e
        :pswitch_2d
        :pswitch_2c
        :pswitch_2b
        :pswitch_2a
        :pswitch_29
        :pswitch_28
        :pswitch_27
        :pswitch_26
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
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

.method public final e(Lcom/google/android/gms/internal/play_billing/i1;)I
    .locals 18

    .line 1
    move-object/from16 v6, p0

    .line 2
    .line 3
    move-object/from16 v7, p1

    .line 4
    .line 5
    const/4 v8, 0x1

    .line 6
    sget-object v9, Lcom/google/android/gms/internal/play_billing/y1;->k:Lsun/misc/Unsafe;

    .line 7
    .line 8
    const v11, 0xfffff

    .line 9
    .line 10
    .line 11
    move v0, v11

    .line 12
    const/4 v1, 0x0

    .line 13
    const/4 v12, 0x0

    .line 14
    const/4 v13, 0x0

    .line 15
    :goto_0
    iget-object v2, v6, Lcom/google/android/gms/internal/play_billing/y1;->a:[I

    .line 16
    .line 17
    array-length v3, v2

    .line 18
    if-ge v12, v3, :cond_18

    .line 19
    .line 20
    invoke-virtual {v6, v12}, Lcom/google/android/gms/internal/play_billing/y1;->y(I)I

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    invoke-static {v3}, Lcom/google/android/gms/internal/play_billing/y1;->x(I)I

    .line 25
    .line 26
    .line 27
    move-result v4

    .line 28
    add-int/lit8 v5, v12, 0x2

    .line 29
    .line 30
    aget v14, v2, v12

    .line 31
    .line 32
    aget v2, v2, v5

    .line 33
    .line 34
    and-int v5, v2, v11

    .line 35
    .line 36
    const/16 v15, 0x11

    .line 37
    .line 38
    if-gt v4, v15, :cond_2

    .line 39
    .line 40
    if-eq v5, v0, :cond_1

    .line 41
    .line 42
    if-ne v5, v11, :cond_0

    .line 43
    .line 44
    const/4 v1, 0x0

    .line 45
    goto :goto_1

    .line 46
    :cond_0
    int-to-long v0, v5

    .line 47
    invoke-virtual {v9, v7, v0, v1}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    move v1, v0

    .line 52
    :goto_1
    move v0, v5

    .line 53
    :cond_1
    ushr-int/lit8 v2, v2, 0x14

    .line 54
    .line 55
    shl-int v2, v8, v2

    .line 56
    .line 57
    move v15, v0

    .line 58
    move/from16 v16, v1

    .line 59
    .line 60
    move v5, v2

    .line 61
    goto :goto_2

    .line 62
    :cond_2
    move v15, v0

    .line 63
    move/from16 v16, v1

    .line 64
    .line 65
    const/4 v5, 0x0

    .line 66
    :goto_2
    and-int v0, v3, v11

    .line 67
    .line 68
    sget-object v1, Lcom/google/android/gms/internal/play_billing/e1;->g:Lcom/google/android/gms/internal/play_billing/e1;

    .line 69
    .line 70
    invoke-virtual {v1}, Lcom/google/android/gms/internal/play_billing/e1;->a()I

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    if-lt v4, v1, :cond_3

    .line 75
    .line 76
    sget-object v1, Lcom/google/android/gms/internal/play_billing/e1;->h:Lcom/google/android/gms/internal/play_billing/e1;

    .line 77
    .line 78
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 79
    .line 80
    .line 81
    :cond_3
    int-to-long v2, v0

    .line 82
    const/16 v17, 0x3f

    .line 83
    .line 84
    const/4 v1, 0x4

    .line 85
    const/16 v0, 0x8

    .line 86
    .line 87
    packed-switch v4, :pswitch_data_0

    .line 88
    .line 89
    .line 90
    goto/16 :goto_12

    .line 91
    .line 92
    :pswitch_0
    invoke-virtual {v6, v7, v14, v12}, Lcom/google/android/gms/internal/play_billing/y1;->s(Ljava/lang/Object;II)Z

    .line 93
    .line 94
    .line 95
    move-result v0

    .line 96
    if-eqz v0, :cond_17

    .line 97
    .line 98
    invoke-virtual {v9, v7, v2, v3}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    check-cast v0, Lcom/google/android/gms/internal/play_billing/U0;

    .line 103
    .line 104
    invoke-virtual {v6, v12}, Lcom/google/android/gms/internal/play_billing/y1;->B(I)Lcom/google/android/gms/internal/play_billing/F1;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    invoke-static {v14, v0, v1}, Lcom/google/android/gms/internal/play_billing/b1;->j0(ILcom/google/android/gms/internal/play_billing/U0;Lcom/google/android/gms/internal/play_billing/F1;)I

    .line 109
    .line 110
    .line 111
    move-result v0

    .line 112
    :goto_3
    add-int/2addr v13, v0

    .line 113
    goto/16 :goto_12

    .line 114
    .line 115
    :pswitch_1
    invoke-virtual {v6, v7, v14, v12}, Lcom/google/android/gms/internal/play_billing/y1;->s(Ljava/lang/Object;II)Z

    .line 116
    .line 117
    .line 118
    move-result v0

    .line 119
    if-eqz v0, :cond_17

    .line 120
    .line 121
    shl-int/lit8 v0, v14, 0x3

    .line 122
    .line 123
    invoke-static {v2, v3, v7}, Lcom/google/android/gms/internal/play_billing/y1;->z(JLjava/lang/Object;)J

    .line 124
    .line 125
    .line 126
    move-result-wide v1

    .line 127
    add-long v3, v1, v1

    .line 128
    .line 129
    shr-long v1, v1, v17

    .line 130
    .line 131
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/b1;->m0(I)I

    .line 132
    .line 133
    .line 134
    move-result v0

    .line 135
    xor-long/2addr v1, v3

    .line 136
    invoke-static {v1, v2}, Lcom/google/android/gms/internal/play_billing/b1;->U(J)I

    .line 137
    .line 138
    .line 139
    move-result v1

    .line 140
    :goto_4
    add-int/2addr v1, v0

    .line 141
    add-int/2addr v13, v1

    .line 142
    goto/16 :goto_12

    .line 143
    .line 144
    :pswitch_2
    invoke-virtual {v6, v7, v14, v12}, Lcom/google/android/gms/internal/play_billing/y1;->s(Ljava/lang/Object;II)Z

    .line 145
    .line 146
    .line 147
    move-result v0

    .line 148
    if-eqz v0, :cond_17

    .line 149
    .line 150
    shl-int/lit8 v0, v14, 0x3

    .line 151
    .line 152
    invoke-static {v2, v3, v7}, Lcom/google/android/gms/internal/play_billing/y1;->v(JLjava/lang/Object;)I

    .line 153
    .line 154
    .line 155
    move-result v1

    .line 156
    add-int v2, v1, v1

    .line 157
    .line 158
    shr-int/lit8 v1, v1, 0x1f

    .line 159
    .line 160
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/b1;->m0(I)I

    .line 161
    .line 162
    .line 163
    move-result v0

    .line 164
    xor-int/2addr v1, v2

    .line 165
    invoke-static {v1, v0, v13}, LA2/h;->g(III)I

    .line 166
    .line 167
    .line 168
    move-result v13

    .line 169
    goto/16 :goto_12

    .line 170
    .line 171
    :pswitch_3
    invoke-virtual {v6, v7, v14, v12}, Lcom/google/android/gms/internal/play_billing/y1;->s(Ljava/lang/Object;II)Z

    .line 172
    .line 173
    .line 174
    move-result v1

    .line 175
    if-eqz v1, :cond_17

    .line 176
    .line 177
    shl-int/lit8 v1, v14, 0x3

    .line 178
    .line 179
    invoke-static {v1, v0, v13}, LA2/h;->g(III)I

    .line 180
    .line 181
    .line 182
    move-result v13

    .line 183
    goto/16 :goto_12

    .line 184
    .line 185
    :pswitch_4
    invoke-virtual {v6, v7, v14, v12}, Lcom/google/android/gms/internal/play_billing/y1;->s(Ljava/lang/Object;II)Z

    .line 186
    .line 187
    .line 188
    move-result v0

    .line 189
    if-eqz v0, :cond_17

    .line 190
    .line 191
    shl-int/lit8 v0, v14, 0x3

    .line 192
    .line 193
    invoke-static {v0, v1, v13}, LA2/h;->g(III)I

    .line 194
    .line 195
    .line 196
    move-result v13

    .line 197
    goto/16 :goto_12

    .line 198
    .line 199
    :pswitch_5
    invoke-virtual {v6, v7, v14, v12}, Lcom/google/android/gms/internal/play_billing/y1;->s(Ljava/lang/Object;II)Z

    .line 200
    .line 201
    .line 202
    move-result v0

    .line 203
    if-eqz v0, :cond_17

    .line 204
    .line 205
    shl-int/lit8 v0, v14, 0x3

    .line 206
    .line 207
    invoke-static {v2, v3, v7}, Lcom/google/android/gms/internal/play_billing/y1;->v(JLjava/lang/Object;)I

    .line 208
    .line 209
    .line 210
    move-result v1

    .line 211
    int-to-long v1, v1

    .line 212
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/b1;->m0(I)I

    .line 213
    .line 214
    .line 215
    move-result v0

    .line 216
    invoke-static {v1, v2}, Lcom/google/android/gms/internal/play_billing/b1;->U(J)I

    .line 217
    .line 218
    .line 219
    move-result v1

    .line 220
    goto :goto_4

    .line 221
    :pswitch_6
    invoke-virtual {v6, v7, v14, v12}, Lcom/google/android/gms/internal/play_billing/y1;->s(Ljava/lang/Object;II)Z

    .line 222
    .line 223
    .line 224
    move-result v0

    .line 225
    if-eqz v0, :cond_17

    .line 226
    .line 227
    shl-int/lit8 v0, v14, 0x3

    .line 228
    .line 229
    invoke-static {v2, v3, v7}, Lcom/google/android/gms/internal/play_billing/y1;->v(JLjava/lang/Object;)I

    .line 230
    .line 231
    .line 232
    move-result v1

    .line 233
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/b1;->m0(I)I

    .line 234
    .line 235
    .line 236
    move-result v0

    .line 237
    invoke-static {v1, v0, v13}, LA2/h;->g(III)I

    .line 238
    .line 239
    .line 240
    move-result v13

    .line 241
    goto/16 :goto_12

    .line 242
    .line 243
    :pswitch_7
    invoke-virtual {v6, v7, v14, v12}, Lcom/google/android/gms/internal/play_billing/y1;->s(Ljava/lang/Object;II)Z

    .line 244
    .line 245
    .line 246
    move-result v0

    .line 247
    if-eqz v0, :cond_17

    .line 248
    .line 249
    shl-int/lit8 v0, v14, 0x3

    .line 250
    .line 251
    invoke-virtual {v9, v7, v2, v3}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 252
    .line 253
    .line 254
    move-result-object v1

    .line 255
    check-cast v1, Lcom/google/android/gms/internal/play_billing/a1;

    .line 256
    .line 257
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/b1;->m0(I)I

    .line 258
    .line 259
    .line 260
    move-result v0

    .line 261
    invoke-virtual {v1}, Lcom/google/android/gms/internal/play_billing/a1;->i()I

    .line 262
    .line 263
    .line 264
    move-result v1

    .line 265
    invoke-static {v1}, Lcom/google/android/gms/internal/play_billing/b1;->m0(I)I

    .line 266
    .line 267
    .line 268
    move-result v2

    .line 269
    :goto_5
    add-int/2addr v2, v1

    .line 270
    add-int/2addr v2, v0

    .line 271
    add-int/2addr v13, v2

    .line 272
    goto/16 :goto_12

    .line 273
    .line 274
    :pswitch_8
    invoke-virtual {v6, v7, v14, v12}, Lcom/google/android/gms/internal/play_billing/y1;->s(Ljava/lang/Object;II)Z

    .line 275
    .line 276
    .line 277
    move-result v0

    .line 278
    if-eqz v0, :cond_17

    .line 279
    .line 280
    invoke-virtual {v9, v7, v2, v3}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 281
    .line 282
    .line 283
    move-result-object v0

    .line 284
    invoke-virtual {v6, v12}, Lcom/google/android/gms/internal/play_billing/y1;->B(I)Lcom/google/android/gms/internal/play_billing/F1;

    .line 285
    .line 286
    .line 287
    move-result-object v1

    .line 288
    invoke-static {v14, v0, v1}, Lcom/google/android/gms/internal/play_billing/G1;->m(ILjava/lang/Object;Lcom/google/android/gms/internal/play_billing/F1;)I

    .line 289
    .line 290
    .line 291
    move-result v0

    .line 292
    goto/16 :goto_3

    .line 293
    .line 294
    :pswitch_9
    invoke-virtual {v6, v7, v14, v12}, Lcom/google/android/gms/internal/play_billing/y1;->s(Ljava/lang/Object;II)Z

    .line 295
    .line 296
    .line 297
    move-result v0

    .line 298
    if-eqz v0, :cond_17

    .line 299
    .line 300
    shl-int/lit8 v0, v14, 0x3

    .line 301
    .line 302
    invoke-virtual {v9, v7, v2, v3}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 303
    .line 304
    .line 305
    move-result-object v1

    .line 306
    instance-of v2, v1, Lcom/google/android/gms/internal/play_billing/a1;

    .line 307
    .line 308
    if-eqz v2, :cond_4

    .line 309
    .line 310
    check-cast v1, Lcom/google/android/gms/internal/play_billing/a1;

    .line 311
    .line 312
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/b1;->m0(I)I

    .line 313
    .line 314
    .line 315
    move-result v0

    .line 316
    invoke-virtual {v1}, Lcom/google/android/gms/internal/play_billing/a1;->i()I

    .line 317
    .line 318
    .line 319
    move-result v1

    .line 320
    invoke-static {v1}, Lcom/google/android/gms/internal/play_billing/b1;->m0(I)I

    .line 321
    .line 322
    .line 323
    move-result v2

    .line 324
    goto :goto_5

    .line 325
    :cond_4
    check-cast v1, Ljava/lang/String;

    .line 326
    .line 327
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/b1;->m0(I)I

    .line 328
    .line 329
    .line 330
    move-result v0

    .line 331
    invoke-static {v1}, Lcom/google/android/gms/internal/play_billing/b1;->l0(Ljava/lang/String;)I

    .line 332
    .line 333
    .line 334
    move-result v1

    .line 335
    goto/16 :goto_4

    .line 336
    .line 337
    :pswitch_a
    invoke-virtual {v6, v7, v14, v12}, Lcom/google/android/gms/internal/play_billing/y1;->s(Ljava/lang/Object;II)Z

    .line 338
    .line 339
    .line 340
    move-result v0

    .line 341
    if-eqz v0, :cond_17

    .line 342
    .line 343
    shl-int/lit8 v0, v14, 0x3

    .line 344
    .line 345
    invoke-static {v0, v8, v13}, LA2/h;->g(III)I

    .line 346
    .line 347
    .line 348
    move-result v13

    .line 349
    goto/16 :goto_12

    .line 350
    .line 351
    :pswitch_b
    invoke-virtual {v6, v7, v14, v12}, Lcom/google/android/gms/internal/play_billing/y1;->s(Ljava/lang/Object;II)Z

    .line 352
    .line 353
    .line 354
    move-result v0

    .line 355
    if-eqz v0, :cond_17

    .line 356
    .line 357
    shl-int/lit8 v0, v14, 0x3

    .line 358
    .line 359
    invoke-static {v0, v1, v13}, LA2/h;->g(III)I

    .line 360
    .line 361
    .line 362
    move-result v13

    .line 363
    goto/16 :goto_12

    .line 364
    .line 365
    :pswitch_c
    invoke-virtual {v6, v7, v14, v12}, Lcom/google/android/gms/internal/play_billing/y1;->s(Ljava/lang/Object;II)Z

    .line 366
    .line 367
    .line 368
    move-result v1

    .line 369
    if-eqz v1, :cond_17

    .line 370
    .line 371
    shl-int/lit8 v1, v14, 0x3

    .line 372
    .line 373
    invoke-static {v1, v0, v13}, LA2/h;->g(III)I

    .line 374
    .line 375
    .line 376
    move-result v13

    .line 377
    goto/16 :goto_12

    .line 378
    .line 379
    :pswitch_d
    invoke-virtual {v6, v7, v14, v12}, Lcom/google/android/gms/internal/play_billing/y1;->s(Ljava/lang/Object;II)Z

    .line 380
    .line 381
    .line 382
    move-result v0

    .line 383
    if-eqz v0, :cond_17

    .line 384
    .line 385
    shl-int/lit8 v0, v14, 0x3

    .line 386
    .line 387
    invoke-static {v2, v3, v7}, Lcom/google/android/gms/internal/play_billing/y1;->v(JLjava/lang/Object;)I

    .line 388
    .line 389
    .line 390
    move-result v1

    .line 391
    int-to-long v1, v1

    .line 392
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/b1;->m0(I)I

    .line 393
    .line 394
    .line 395
    move-result v0

    .line 396
    invoke-static {v1, v2}, Lcom/google/android/gms/internal/play_billing/b1;->U(J)I

    .line 397
    .line 398
    .line 399
    move-result v1

    .line 400
    goto/16 :goto_4

    .line 401
    .line 402
    :pswitch_e
    invoke-virtual {v6, v7, v14, v12}, Lcom/google/android/gms/internal/play_billing/y1;->s(Ljava/lang/Object;II)Z

    .line 403
    .line 404
    .line 405
    move-result v0

    .line 406
    if-eqz v0, :cond_17

    .line 407
    .line 408
    shl-int/lit8 v0, v14, 0x3

    .line 409
    .line 410
    invoke-static {v2, v3, v7}, Lcom/google/android/gms/internal/play_billing/y1;->z(JLjava/lang/Object;)J

    .line 411
    .line 412
    .line 413
    move-result-wide v1

    .line 414
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/b1;->m0(I)I

    .line 415
    .line 416
    .line 417
    move-result v0

    .line 418
    invoke-static {v1, v2}, Lcom/google/android/gms/internal/play_billing/b1;->U(J)I

    .line 419
    .line 420
    .line 421
    move-result v1

    .line 422
    goto/16 :goto_4

    .line 423
    .line 424
    :pswitch_f
    invoke-virtual {v6, v7, v14, v12}, Lcom/google/android/gms/internal/play_billing/y1;->s(Ljava/lang/Object;II)Z

    .line 425
    .line 426
    .line 427
    move-result v0

    .line 428
    if-eqz v0, :cond_17

    .line 429
    .line 430
    shl-int/lit8 v0, v14, 0x3

    .line 431
    .line 432
    invoke-static {v2, v3, v7}, Lcom/google/android/gms/internal/play_billing/y1;->z(JLjava/lang/Object;)J

    .line 433
    .line 434
    .line 435
    move-result-wide v1

    .line 436
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/b1;->m0(I)I

    .line 437
    .line 438
    .line 439
    move-result v0

    .line 440
    invoke-static {v1, v2}, Lcom/google/android/gms/internal/play_billing/b1;->U(J)I

    .line 441
    .line 442
    .line 443
    move-result v1

    .line 444
    goto/16 :goto_4

    .line 445
    .line 446
    :pswitch_10
    invoke-virtual {v6, v7, v14, v12}, Lcom/google/android/gms/internal/play_billing/y1;->s(Ljava/lang/Object;II)Z

    .line 447
    .line 448
    .line 449
    move-result v0

    .line 450
    if-eqz v0, :cond_17

    .line 451
    .line 452
    shl-int/lit8 v0, v14, 0x3

    .line 453
    .line 454
    invoke-static {v0, v1, v13}, LA2/h;->g(III)I

    .line 455
    .line 456
    .line 457
    move-result v13

    .line 458
    goto/16 :goto_12

    .line 459
    .line 460
    :pswitch_11
    invoke-virtual {v6, v7, v14, v12}, Lcom/google/android/gms/internal/play_billing/y1;->s(Ljava/lang/Object;II)Z

    .line 461
    .line 462
    .line 463
    move-result v1

    .line 464
    if-eqz v1, :cond_17

    .line 465
    .line 466
    shl-int/lit8 v1, v14, 0x3

    .line 467
    .line 468
    invoke-static {v1, v0, v13}, LA2/h;->g(III)I

    .line 469
    .line 470
    .line 471
    move-result v13

    .line 472
    goto/16 :goto_12

    .line 473
    .line 474
    :pswitch_12
    invoke-virtual {v9, v7, v2, v3}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 475
    .line 476
    .line 477
    move-result-object v0

    .line 478
    div-int/lit8 v1, v12, 0x3

    .line 479
    .line 480
    iget-object v2, v6, Lcom/google/android/gms/internal/play_billing/y1;->b:[Ljava/lang/Object;

    .line 481
    .line 482
    add-int/2addr v1, v1

    .line 483
    aget-object v1, v2, v1

    .line 484
    .line 485
    check-cast v0, Lcom/google/android/gms/internal/play_billing/u1;

    .line 486
    .line 487
    invoke-static {v1}, LA2/h;->o(Ljava/lang/Object;)V

    .line 488
    .line 489
    .line 490
    invoke-virtual {v0}, Ljava/util/AbstractMap;->isEmpty()Z

    .line 491
    .line 492
    .line 493
    move-result v1

    .line 494
    if-nez v1, :cond_17

    .line 495
    .line 496
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/u1;->entrySet()Ljava/util/Set;

    .line 497
    .line 498
    .line 499
    move-result-object v0

    .line 500
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 501
    .line 502
    .line 503
    move-result-object v0

    .line 504
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 505
    .line 506
    .line 507
    move-result v1

    .line 508
    if-nez v1, :cond_5

    .line 509
    .line 510
    goto/16 :goto_12

    .line 511
    .line 512
    :cond_5
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 513
    .line 514
    .line 515
    move-result-object v0

    .line 516
    check-cast v0, Ljava/util/Map$Entry;

    .line 517
    .line 518
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 519
    .line 520
    .line 521
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 522
    .line 523
    .line 524
    const/4 v0, 0x0

    .line 525
    throw v0

    .line 526
    :pswitch_13
    invoke-virtual {v9, v7, v2, v3}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 527
    .line 528
    .line 529
    move-result-object v0

    .line 530
    check-cast v0, Ljava/util/List;

    .line 531
    .line 532
    invoke-virtual {v6, v12}, Lcom/google/android/gms/internal/play_billing/y1;->B(I)Lcom/google/android/gms/internal/play_billing/F1;

    .line 533
    .line 534
    .line 535
    move-result-object v1

    .line 536
    sget-object v2, Lcom/google/android/gms/internal/play_billing/G1;->a:Lcom/google/android/gms/internal/play_billing/g1;

    .line 537
    .line 538
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 539
    .line 540
    .line 541
    move-result v2

    .line 542
    if-nez v2, :cond_6

    .line 543
    .line 544
    const/4 v4, 0x0

    .line 545
    goto :goto_7

    .line 546
    :cond_6
    const/4 v3, 0x0

    .line 547
    const/4 v4, 0x0

    .line 548
    :goto_6
    if-ge v3, v2, :cond_7

    .line 549
    .line 550
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 551
    .line 552
    .line 553
    move-result-object v5

    .line 554
    check-cast v5, Lcom/google/android/gms/internal/play_billing/U0;

    .line 555
    .line 556
    invoke-static {v14, v5, v1}, Lcom/google/android/gms/internal/play_billing/b1;->j0(ILcom/google/android/gms/internal/play_billing/U0;Lcom/google/android/gms/internal/play_billing/F1;)I

    .line 557
    .line 558
    .line 559
    move-result v5

    .line 560
    add-int/2addr v4, v5

    .line 561
    add-int/2addr v3, v8

    .line 562
    goto :goto_6

    .line 563
    :cond_7
    :goto_7
    add-int/2addr v13, v4

    .line 564
    goto/16 :goto_12

    .line 565
    .line 566
    :pswitch_14
    invoke-virtual {v9, v7, v2, v3}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 567
    .line 568
    .line 569
    move-result-object v0

    .line 570
    check-cast v0, Ljava/util/List;

    .line 571
    .line 572
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/G1;->o(Ljava/util/List;)I

    .line 573
    .line 574
    .line 575
    move-result v0

    .line 576
    if-lez v0, :cond_17

    .line 577
    .line 578
    shl-int/lit8 v1, v14, 0x3

    .line 579
    .line 580
    invoke-static {v1}, Lcom/google/android/gms/internal/play_billing/b1;->m0(I)I

    .line 581
    .line 582
    .line 583
    move-result v1

    .line 584
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/b1;->m0(I)I

    .line 585
    .line 586
    .line 587
    move-result v2

    .line 588
    goto/16 :goto_5

    .line 589
    .line 590
    :pswitch_15
    invoke-virtual {v9, v7, v2, v3}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 591
    .line 592
    .line 593
    move-result-object v0

    .line 594
    check-cast v0, Ljava/util/List;

    .line 595
    .line 596
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/G1;->n(Ljava/util/List;)I

    .line 597
    .line 598
    .line 599
    move-result v0

    .line 600
    if-lez v0, :cond_17

    .line 601
    .line 602
    shl-int/lit8 v1, v14, 0x3

    .line 603
    .line 604
    invoke-static {v1}, Lcom/google/android/gms/internal/play_billing/b1;->m0(I)I

    .line 605
    .line 606
    .line 607
    move-result v1

    .line 608
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/b1;->m0(I)I

    .line 609
    .line 610
    .line 611
    move-result v2

    .line 612
    goto/16 :goto_5

    .line 613
    .line 614
    :pswitch_16
    invoke-virtual {v9, v7, v2, v3}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 615
    .line 616
    .line 617
    move-result-object v0

    .line 618
    check-cast v0, Ljava/util/List;

    .line 619
    .line 620
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/G1;->j(Ljava/util/List;)I

    .line 621
    .line 622
    .line 623
    move-result v0

    .line 624
    if-lez v0, :cond_17

    .line 625
    .line 626
    shl-int/lit8 v1, v14, 0x3

    .line 627
    .line 628
    invoke-static {v1}, Lcom/google/android/gms/internal/play_billing/b1;->m0(I)I

    .line 629
    .line 630
    .line 631
    move-result v1

    .line 632
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/b1;->m0(I)I

    .line 633
    .line 634
    .line 635
    move-result v2

    .line 636
    goto/16 :goto_5

    .line 637
    .line 638
    :pswitch_17
    invoke-virtual {v9, v7, v2, v3}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 639
    .line 640
    .line 641
    move-result-object v0

    .line 642
    check-cast v0, Ljava/util/List;

    .line 643
    .line 644
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/G1;->h(Ljava/util/List;)I

    .line 645
    .line 646
    .line 647
    move-result v0

    .line 648
    if-lez v0, :cond_17

    .line 649
    .line 650
    shl-int/lit8 v1, v14, 0x3

    .line 651
    .line 652
    invoke-static {v1}, Lcom/google/android/gms/internal/play_billing/b1;->m0(I)I

    .line 653
    .line 654
    .line 655
    move-result v1

    .line 656
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/b1;->m0(I)I

    .line 657
    .line 658
    .line 659
    move-result v2

    .line 660
    goto/16 :goto_5

    .line 661
    .line 662
    :pswitch_18
    invoke-virtual {v9, v7, v2, v3}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 663
    .line 664
    .line 665
    move-result-object v0

    .line 666
    check-cast v0, Ljava/util/List;

    .line 667
    .line 668
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/G1;->f(Ljava/util/List;)I

    .line 669
    .line 670
    .line 671
    move-result v0

    .line 672
    if-lez v0, :cond_17

    .line 673
    .line 674
    shl-int/lit8 v1, v14, 0x3

    .line 675
    .line 676
    invoke-static {v1}, Lcom/google/android/gms/internal/play_billing/b1;->m0(I)I

    .line 677
    .line 678
    .line 679
    move-result v1

    .line 680
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/b1;->m0(I)I

    .line 681
    .line 682
    .line 683
    move-result v2

    .line 684
    goto/16 :goto_5

    .line 685
    .line 686
    :pswitch_19
    invoke-virtual {v9, v7, v2, v3}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 687
    .line 688
    .line 689
    move-result-object v0

    .line 690
    check-cast v0, Ljava/util/List;

    .line 691
    .line 692
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/G1;->p(Ljava/util/List;)I

    .line 693
    .line 694
    .line 695
    move-result v0

    .line 696
    if-lez v0, :cond_17

    .line 697
    .line 698
    shl-int/lit8 v1, v14, 0x3

    .line 699
    .line 700
    invoke-static {v1}, Lcom/google/android/gms/internal/play_billing/b1;->m0(I)I

    .line 701
    .line 702
    .line 703
    move-result v1

    .line 704
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/b1;->m0(I)I

    .line 705
    .line 706
    .line 707
    move-result v2

    .line 708
    goto/16 :goto_5

    .line 709
    .line 710
    :pswitch_1a
    invoke-virtual {v9, v7, v2, v3}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 711
    .line 712
    .line 713
    move-result-object v0

    .line 714
    check-cast v0, Ljava/util/List;

    .line 715
    .line 716
    sget-object v1, Lcom/google/android/gms/internal/play_billing/G1;->a:Lcom/google/android/gms/internal/play_billing/g1;

    .line 717
    .line 718
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 719
    .line 720
    .line 721
    move-result v0

    .line 722
    if-lez v0, :cond_17

    .line 723
    .line 724
    shl-int/lit8 v1, v14, 0x3

    .line 725
    .line 726
    invoke-static {v1}, Lcom/google/android/gms/internal/play_billing/b1;->m0(I)I

    .line 727
    .line 728
    .line 729
    move-result v1

    .line 730
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/b1;->m0(I)I

    .line 731
    .line 732
    .line 733
    move-result v2

    .line 734
    goto/16 :goto_5

    .line 735
    .line 736
    :pswitch_1b
    invoke-virtual {v9, v7, v2, v3}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 737
    .line 738
    .line 739
    move-result-object v0

    .line 740
    check-cast v0, Ljava/util/List;

    .line 741
    .line 742
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/G1;->h(Ljava/util/List;)I

    .line 743
    .line 744
    .line 745
    move-result v0

    .line 746
    if-lez v0, :cond_17

    .line 747
    .line 748
    shl-int/lit8 v1, v14, 0x3

    .line 749
    .line 750
    invoke-static {v1}, Lcom/google/android/gms/internal/play_billing/b1;->m0(I)I

    .line 751
    .line 752
    .line 753
    move-result v1

    .line 754
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/b1;->m0(I)I

    .line 755
    .line 756
    .line 757
    move-result v2

    .line 758
    goto/16 :goto_5

    .line 759
    .line 760
    :pswitch_1c
    invoke-virtual {v9, v7, v2, v3}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 761
    .line 762
    .line 763
    move-result-object v0

    .line 764
    check-cast v0, Ljava/util/List;

    .line 765
    .line 766
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/G1;->j(Ljava/util/List;)I

    .line 767
    .line 768
    .line 769
    move-result v0

    .line 770
    if-lez v0, :cond_17

    .line 771
    .line 772
    shl-int/lit8 v1, v14, 0x3

    .line 773
    .line 774
    invoke-static {v1}, Lcom/google/android/gms/internal/play_billing/b1;->m0(I)I

    .line 775
    .line 776
    .line 777
    move-result v1

    .line 778
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/b1;->m0(I)I

    .line 779
    .line 780
    .line 781
    move-result v2

    .line 782
    goto/16 :goto_5

    .line 783
    .line 784
    :pswitch_1d
    invoke-virtual {v9, v7, v2, v3}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 785
    .line 786
    .line 787
    move-result-object v0

    .line 788
    check-cast v0, Ljava/util/List;

    .line 789
    .line 790
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/G1;->k(Ljava/util/List;)I

    .line 791
    .line 792
    .line 793
    move-result v0

    .line 794
    if-lez v0, :cond_17

    .line 795
    .line 796
    shl-int/lit8 v1, v14, 0x3

    .line 797
    .line 798
    invoke-static {v1}, Lcom/google/android/gms/internal/play_billing/b1;->m0(I)I

    .line 799
    .line 800
    .line 801
    move-result v1

    .line 802
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/b1;->m0(I)I

    .line 803
    .line 804
    .line 805
    move-result v2

    .line 806
    goto/16 :goto_5

    .line 807
    .line 808
    :pswitch_1e
    invoke-virtual {v9, v7, v2, v3}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 809
    .line 810
    .line 811
    move-result-object v0

    .line 812
    check-cast v0, Ljava/util/List;

    .line 813
    .line 814
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/G1;->q(Ljava/util/List;)I

    .line 815
    .line 816
    .line 817
    move-result v0

    .line 818
    if-lez v0, :cond_17

    .line 819
    .line 820
    shl-int/lit8 v1, v14, 0x3

    .line 821
    .line 822
    invoke-static {v1}, Lcom/google/android/gms/internal/play_billing/b1;->m0(I)I

    .line 823
    .line 824
    .line 825
    move-result v1

    .line 826
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/b1;->m0(I)I

    .line 827
    .line 828
    .line 829
    move-result v2

    .line 830
    goto/16 :goto_5

    .line 831
    .line 832
    :pswitch_1f
    invoke-virtual {v9, v7, v2, v3}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 833
    .line 834
    .line 835
    move-result-object v0

    .line 836
    check-cast v0, Ljava/util/List;

    .line 837
    .line 838
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/G1;->l(Ljava/util/List;)I

    .line 839
    .line 840
    .line 841
    move-result v0

    .line 842
    if-lez v0, :cond_17

    .line 843
    .line 844
    shl-int/lit8 v1, v14, 0x3

    .line 845
    .line 846
    invoke-static {v1}, Lcom/google/android/gms/internal/play_billing/b1;->m0(I)I

    .line 847
    .line 848
    .line 849
    move-result v1

    .line 850
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/b1;->m0(I)I

    .line 851
    .line 852
    .line 853
    move-result v2

    .line 854
    goto/16 :goto_5

    .line 855
    .line 856
    :pswitch_20
    invoke-virtual {v9, v7, v2, v3}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 857
    .line 858
    .line 859
    move-result-object v0

    .line 860
    check-cast v0, Ljava/util/List;

    .line 861
    .line 862
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/G1;->h(Ljava/util/List;)I

    .line 863
    .line 864
    .line 865
    move-result v0

    .line 866
    if-lez v0, :cond_17

    .line 867
    .line 868
    shl-int/lit8 v1, v14, 0x3

    .line 869
    .line 870
    invoke-static {v1}, Lcom/google/android/gms/internal/play_billing/b1;->m0(I)I

    .line 871
    .line 872
    .line 873
    move-result v1

    .line 874
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/b1;->m0(I)I

    .line 875
    .line 876
    .line 877
    move-result v2

    .line 878
    goto/16 :goto_5

    .line 879
    .line 880
    :pswitch_21
    invoke-virtual {v9, v7, v2, v3}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 881
    .line 882
    .line 883
    move-result-object v0

    .line 884
    check-cast v0, Ljava/util/List;

    .line 885
    .line 886
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/G1;->j(Ljava/util/List;)I

    .line 887
    .line 888
    .line 889
    move-result v0

    .line 890
    if-lez v0, :cond_17

    .line 891
    .line 892
    shl-int/lit8 v1, v14, 0x3

    .line 893
    .line 894
    invoke-static {v1}, Lcom/google/android/gms/internal/play_billing/b1;->m0(I)I

    .line 895
    .line 896
    .line 897
    move-result v1

    .line 898
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/b1;->m0(I)I

    .line 899
    .line 900
    .line 901
    move-result v2

    .line 902
    goto/16 :goto_5

    .line 903
    .line 904
    :pswitch_22
    invoke-virtual {v9, v7, v2, v3}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 905
    .line 906
    .line 907
    move-result-object v0

    .line 908
    check-cast v0, Ljava/util/List;

    .line 909
    .line 910
    sget-object v1, Lcom/google/android/gms/internal/play_billing/G1;->a:Lcom/google/android/gms/internal/play_billing/g1;

    .line 911
    .line 912
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 913
    .line 914
    .line 915
    move-result v1

    .line 916
    if-nez v1, :cond_8

    .line 917
    .line 918
    :goto_8
    const/4 v2, 0x0

    .line 919
    goto :goto_a

    .line 920
    :cond_8
    shl-int/lit8 v2, v14, 0x3

    .line 921
    .line 922
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/G1;->o(Ljava/util/List;)I

    .line 923
    .line 924
    .line 925
    move-result v0

    .line 926
    invoke-static {v2}, Lcom/google/android/gms/internal/play_billing/b1;->m0(I)I

    .line 927
    .line 928
    .line 929
    move-result v2

    .line 930
    :goto_9
    mul-int/2addr v2, v1

    .line 931
    add-int/2addr v2, v0

    .line 932
    :cond_9
    :goto_a
    add-int/2addr v13, v2

    .line 933
    goto/16 :goto_12

    .line 934
    .line 935
    :pswitch_23
    invoke-virtual {v9, v7, v2, v3}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 936
    .line 937
    .line 938
    move-result-object v0

    .line 939
    check-cast v0, Ljava/util/List;

    .line 940
    .line 941
    sget-object v1, Lcom/google/android/gms/internal/play_billing/G1;->a:Lcom/google/android/gms/internal/play_billing/g1;

    .line 942
    .line 943
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 944
    .line 945
    .line 946
    move-result v1

    .line 947
    if-nez v1, :cond_a

    .line 948
    .line 949
    goto :goto_8

    .line 950
    :cond_a
    shl-int/lit8 v2, v14, 0x3

    .line 951
    .line 952
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/G1;->n(Ljava/util/List;)I

    .line 953
    .line 954
    .line 955
    move-result v0

    .line 956
    invoke-static {v2}, Lcom/google/android/gms/internal/play_billing/b1;->m0(I)I

    .line 957
    .line 958
    .line 959
    move-result v2

    .line 960
    goto :goto_9

    .line 961
    :pswitch_24
    invoke-virtual {v9, v7, v2, v3}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 962
    .line 963
    .line 964
    move-result-object v0

    .line 965
    check-cast v0, Ljava/util/List;

    .line 966
    .line 967
    invoke-static {v14, v0}, Lcom/google/android/gms/internal/play_billing/G1;->i(ILjava/util/List;)I

    .line 968
    .line 969
    .line 970
    move-result v0

    .line 971
    goto/16 :goto_3

    .line 972
    .line 973
    :pswitch_25
    invoke-virtual {v9, v7, v2, v3}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 974
    .line 975
    .line 976
    move-result-object v0

    .line 977
    check-cast v0, Ljava/util/List;

    .line 978
    .line 979
    invoke-static {v14, v0}, Lcom/google/android/gms/internal/play_billing/G1;->g(ILjava/util/List;)I

    .line 980
    .line 981
    .line 982
    move-result v0

    .line 983
    goto/16 :goto_3

    .line 984
    .line 985
    :pswitch_26
    invoke-virtual {v9, v7, v2, v3}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 986
    .line 987
    .line 988
    move-result-object v0

    .line 989
    check-cast v0, Ljava/util/List;

    .line 990
    .line 991
    sget-object v1, Lcom/google/android/gms/internal/play_billing/G1;->a:Lcom/google/android/gms/internal/play_billing/g1;

    .line 992
    .line 993
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 994
    .line 995
    .line 996
    move-result v1

    .line 997
    if-nez v1, :cond_b

    .line 998
    .line 999
    goto :goto_8

    .line 1000
    :cond_b
    shl-int/lit8 v2, v14, 0x3

    .line 1001
    .line 1002
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/G1;->f(Ljava/util/List;)I

    .line 1003
    .line 1004
    .line 1005
    move-result v0

    .line 1006
    invoke-static {v2}, Lcom/google/android/gms/internal/play_billing/b1;->m0(I)I

    .line 1007
    .line 1008
    .line 1009
    move-result v2

    .line 1010
    goto :goto_9

    .line 1011
    :pswitch_27
    invoke-virtual {v9, v7, v2, v3}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1012
    .line 1013
    .line 1014
    move-result-object v0

    .line 1015
    check-cast v0, Ljava/util/List;

    .line 1016
    .line 1017
    sget-object v1, Lcom/google/android/gms/internal/play_billing/G1;->a:Lcom/google/android/gms/internal/play_billing/g1;

    .line 1018
    .line 1019
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 1020
    .line 1021
    .line 1022
    move-result v1

    .line 1023
    if-nez v1, :cond_c

    .line 1024
    .line 1025
    goto :goto_8

    .line 1026
    :cond_c
    shl-int/lit8 v2, v14, 0x3

    .line 1027
    .line 1028
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/G1;->p(Ljava/util/List;)I

    .line 1029
    .line 1030
    .line 1031
    move-result v0

    .line 1032
    invoke-static {v2}, Lcom/google/android/gms/internal/play_billing/b1;->m0(I)I

    .line 1033
    .line 1034
    .line 1035
    move-result v2

    .line 1036
    goto :goto_9

    .line 1037
    :pswitch_28
    invoke-virtual {v9, v7, v2, v3}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1038
    .line 1039
    .line 1040
    move-result-object v0

    .line 1041
    check-cast v0, Ljava/util/List;

    .line 1042
    .line 1043
    sget-object v1, Lcom/google/android/gms/internal/play_billing/G1;->a:Lcom/google/android/gms/internal/play_billing/g1;

    .line 1044
    .line 1045
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 1046
    .line 1047
    .line 1048
    move-result v1

    .line 1049
    if-nez v1, :cond_d

    .line 1050
    .line 1051
    goto/16 :goto_8

    .line 1052
    .line 1053
    :cond_d
    shl-int/lit8 v2, v14, 0x3

    .line 1054
    .line 1055
    invoke-static {v2}, Lcom/google/android/gms/internal/play_billing/b1;->m0(I)I

    .line 1056
    .line 1057
    .line 1058
    move-result v2

    .line 1059
    mul-int/2addr v2, v1

    .line 1060
    const/4 v1, 0x0

    .line 1061
    :goto_b
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 1062
    .line 1063
    .line 1064
    move-result v3

    .line 1065
    if-ge v1, v3, :cond_9

    .line 1066
    .line 1067
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1068
    .line 1069
    .line 1070
    move-result-object v3

    .line 1071
    check-cast v3, Lcom/google/android/gms/internal/play_billing/a1;

    .line 1072
    .line 1073
    invoke-virtual {v3}, Lcom/google/android/gms/internal/play_billing/a1;->i()I

    .line 1074
    .line 1075
    .line 1076
    move-result v3

    .line 1077
    invoke-static {v3, v3, v2}, LA2/h;->g(III)I

    .line 1078
    .line 1079
    .line 1080
    move-result v2

    .line 1081
    add-int/2addr v1, v8

    .line 1082
    goto :goto_b

    .line 1083
    :pswitch_29
    invoke-virtual {v9, v7, v2, v3}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1084
    .line 1085
    .line 1086
    move-result-object v0

    .line 1087
    check-cast v0, Ljava/util/List;

    .line 1088
    .line 1089
    invoke-virtual {v6, v12}, Lcom/google/android/gms/internal/play_billing/y1;->B(I)Lcom/google/android/gms/internal/play_billing/F1;

    .line 1090
    .line 1091
    .line 1092
    move-result-object v1

    .line 1093
    sget-object v2, Lcom/google/android/gms/internal/play_billing/G1;->a:Lcom/google/android/gms/internal/play_billing/g1;

    .line 1094
    .line 1095
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 1096
    .line 1097
    .line 1098
    move-result v2

    .line 1099
    if-nez v2, :cond_e

    .line 1100
    .line 1101
    const/4 v3, 0x0

    .line 1102
    goto :goto_d

    .line 1103
    :cond_e
    shl-int/lit8 v3, v14, 0x3

    .line 1104
    .line 1105
    invoke-static {v3}, Lcom/google/android/gms/internal/play_billing/b1;->m0(I)I

    .line 1106
    .line 1107
    .line 1108
    move-result v3

    .line 1109
    mul-int/2addr v3, v2

    .line 1110
    const/4 v4, 0x0

    .line 1111
    :goto_c
    if-ge v4, v2, :cond_f

    .line 1112
    .line 1113
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1114
    .line 1115
    .line 1116
    move-result-object v5

    .line 1117
    check-cast v5, Lcom/google/android/gms/internal/play_billing/U0;

    .line 1118
    .line 1119
    invoke-static {v5, v1}, Lcom/google/android/gms/internal/play_billing/b1;->k0(Lcom/google/android/gms/internal/play_billing/U0;Lcom/google/android/gms/internal/play_billing/F1;)I

    .line 1120
    .line 1121
    .line 1122
    move-result v5

    .line 1123
    add-int/2addr v3, v5

    .line 1124
    add-int/2addr v4, v8

    .line 1125
    goto :goto_c

    .line 1126
    :cond_f
    :goto_d
    add-int/2addr v13, v3

    .line 1127
    goto/16 :goto_12

    .line 1128
    .line 1129
    :pswitch_2a
    invoke-virtual {v9, v7, v2, v3}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1130
    .line 1131
    .line 1132
    move-result-object v0

    .line 1133
    check-cast v0, Ljava/util/List;

    .line 1134
    .line 1135
    sget-object v1, Lcom/google/android/gms/internal/play_billing/G1;->a:Lcom/google/android/gms/internal/play_billing/g1;

    .line 1136
    .line 1137
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 1138
    .line 1139
    .line 1140
    move-result v1

    .line 1141
    if-nez v1, :cond_10

    .line 1142
    .line 1143
    goto/16 :goto_8

    .line 1144
    .line 1145
    :cond_10
    shl-int/lit8 v2, v14, 0x3

    .line 1146
    .line 1147
    invoke-static {v2}, Lcom/google/android/gms/internal/play_billing/b1;->m0(I)I

    .line 1148
    .line 1149
    .line 1150
    move-result v2

    .line 1151
    mul-int/2addr v2, v1

    .line 1152
    const/4 v3, 0x0

    .line 1153
    :goto_e
    if-ge v3, v1, :cond_9

    .line 1154
    .line 1155
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1156
    .line 1157
    .line 1158
    move-result-object v4

    .line 1159
    instance-of v5, v4, Lcom/google/android/gms/internal/play_billing/a1;

    .line 1160
    .line 1161
    if-eqz v5, :cond_11

    .line 1162
    .line 1163
    check-cast v4, Lcom/google/android/gms/internal/play_billing/a1;

    .line 1164
    .line 1165
    invoke-virtual {v4}, Lcom/google/android/gms/internal/play_billing/a1;->i()I

    .line 1166
    .line 1167
    .line 1168
    move-result v4

    .line 1169
    invoke-static {v4, v4, v2}, LA2/h;->g(III)I

    .line 1170
    .line 1171
    .line 1172
    move-result v2

    .line 1173
    goto :goto_f

    .line 1174
    :cond_11
    check-cast v4, Ljava/lang/String;

    .line 1175
    .line 1176
    invoke-static {v4}, Lcom/google/android/gms/internal/play_billing/b1;->l0(Ljava/lang/String;)I

    .line 1177
    .line 1178
    .line 1179
    move-result v4

    .line 1180
    add-int/2addr v4, v2

    .line 1181
    move v2, v4

    .line 1182
    :goto_f
    add-int/2addr v3, v8

    .line 1183
    goto :goto_e

    .line 1184
    :pswitch_2b
    invoke-virtual {v9, v7, v2, v3}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1185
    .line 1186
    .line 1187
    move-result-object v0

    .line 1188
    check-cast v0, Ljava/util/List;

    .line 1189
    .line 1190
    sget-object v1, Lcom/google/android/gms/internal/play_billing/G1;->a:Lcom/google/android/gms/internal/play_billing/g1;

    .line 1191
    .line 1192
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 1193
    .line 1194
    .line 1195
    move-result v0

    .line 1196
    if-nez v0, :cond_12

    .line 1197
    .line 1198
    :goto_10
    const/4 v1, 0x0

    .line 1199
    goto :goto_11

    .line 1200
    :cond_12
    shl-int/lit8 v1, v14, 0x3

    .line 1201
    .line 1202
    invoke-static {v1}, Lcom/google/android/gms/internal/play_billing/b1;->m0(I)I

    .line 1203
    .line 1204
    .line 1205
    move-result v1

    .line 1206
    add-int/2addr v1, v8

    .line 1207
    mul-int/2addr v1, v0

    .line 1208
    :goto_11
    add-int/2addr v13, v1

    .line 1209
    goto/16 :goto_12

    .line 1210
    .line 1211
    :pswitch_2c
    invoke-virtual {v9, v7, v2, v3}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1212
    .line 1213
    .line 1214
    move-result-object v0

    .line 1215
    check-cast v0, Ljava/util/List;

    .line 1216
    .line 1217
    invoke-static {v14, v0}, Lcom/google/android/gms/internal/play_billing/G1;->g(ILjava/util/List;)I

    .line 1218
    .line 1219
    .line 1220
    move-result v0

    .line 1221
    goto/16 :goto_3

    .line 1222
    .line 1223
    :pswitch_2d
    invoke-virtual {v9, v7, v2, v3}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1224
    .line 1225
    .line 1226
    move-result-object v0

    .line 1227
    check-cast v0, Ljava/util/List;

    .line 1228
    .line 1229
    invoke-static {v14, v0}, Lcom/google/android/gms/internal/play_billing/G1;->i(ILjava/util/List;)I

    .line 1230
    .line 1231
    .line 1232
    move-result v0

    .line 1233
    goto/16 :goto_3

    .line 1234
    .line 1235
    :pswitch_2e
    invoke-virtual {v9, v7, v2, v3}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1236
    .line 1237
    .line 1238
    move-result-object v0

    .line 1239
    check-cast v0, Ljava/util/List;

    .line 1240
    .line 1241
    sget-object v1, Lcom/google/android/gms/internal/play_billing/G1;->a:Lcom/google/android/gms/internal/play_billing/g1;

    .line 1242
    .line 1243
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 1244
    .line 1245
    .line 1246
    move-result v1

    .line 1247
    if-nez v1, :cond_13

    .line 1248
    .line 1249
    goto/16 :goto_8

    .line 1250
    .line 1251
    :cond_13
    shl-int/lit8 v2, v14, 0x3

    .line 1252
    .line 1253
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/G1;->k(Ljava/util/List;)I

    .line 1254
    .line 1255
    .line 1256
    move-result v0

    .line 1257
    invoke-static {v2}, Lcom/google/android/gms/internal/play_billing/b1;->m0(I)I

    .line 1258
    .line 1259
    .line 1260
    move-result v2

    .line 1261
    goto/16 :goto_9

    .line 1262
    .line 1263
    :pswitch_2f
    invoke-virtual {v9, v7, v2, v3}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1264
    .line 1265
    .line 1266
    move-result-object v0

    .line 1267
    check-cast v0, Ljava/util/List;

    .line 1268
    .line 1269
    sget-object v1, Lcom/google/android/gms/internal/play_billing/G1;->a:Lcom/google/android/gms/internal/play_billing/g1;

    .line 1270
    .line 1271
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 1272
    .line 1273
    .line 1274
    move-result v1

    .line 1275
    if-nez v1, :cond_14

    .line 1276
    .line 1277
    goto/16 :goto_8

    .line 1278
    .line 1279
    :cond_14
    shl-int/lit8 v2, v14, 0x3

    .line 1280
    .line 1281
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/G1;->q(Ljava/util/List;)I

    .line 1282
    .line 1283
    .line 1284
    move-result v0

    .line 1285
    invoke-static {v2}, Lcom/google/android/gms/internal/play_billing/b1;->m0(I)I

    .line 1286
    .line 1287
    .line 1288
    move-result v2

    .line 1289
    goto/16 :goto_9

    .line 1290
    .line 1291
    :pswitch_30
    invoke-virtual {v9, v7, v2, v3}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1292
    .line 1293
    .line 1294
    move-result-object v0

    .line 1295
    check-cast v0, Ljava/util/List;

    .line 1296
    .line 1297
    sget-object v1, Lcom/google/android/gms/internal/play_billing/G1;->a:Lcom/google/android/gms/internal/play_billing/g1;

    .line 1298
    .line 1299
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 1300
    .line 1301
    .line 1302
    move-result v1

    .line 1303
    if-nez v1, :cond_15

    .line 1304
    .line 1305
    goto :goto_10

    .line 1306
    :cond_15
    shl-int/lit8 v1, v14, 0x3

    .line 1307
    .line 1308
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/G1;->l(Ljava/util/List;)I

    .line 1309
    .line 1310
    .line 1311
    move-result v2

    .line 1312
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 1313
    .line 1314
    .line 1315
    move-result v0

    .line 1316
    invoke-static {v1}, Lcom/google/android/gms/internal/play_billing/b1;->m0(I)I

    .line 1317
    .line 1318
    .line 1319
    move-result v1

    .line 1320
    mul-int/2addr v1, v0

    .line 1321
    add-int/2addr v1, v2

    .line 1322
    goto :goto_11

    .line 1323
    :pswitch_31
    invoke-virtual {v9, v7, v2, v3}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1324
    .line 1325
    .line 1326
    move-result-object v0

    .line 1327
    check-cast v0, Ljava/util/List;

    .line 1328
    .line 1329
    invoke-static {v14, v0}, Lcom/google/android/gms/internal/play_billing/G1;->g(ILjava/util/List;)I

    .line 1330
    .line 1331
    .line 1332
    move-result v0

    .line 1333
    goto/16 :goto_3

    .line 1334
    .line 1335
    :pswitch_32
    invoke-virtual {v9, v7, v2, v3}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1336
    .line 1337
    .line 1338
    move-result-object v0

    .line 1339
    check-cast v0, Ljava/util/List;

    .line 1340
    .line 1341
    invoke-static {v14, v0}, Lcom/google/android/gms/internal/play_billing/G1;->i(ILjava/util/List;)I

    .line 1342
    .line 1343
    .line 1344
    move-result v0

    .line 1345
    goto/16 :goto_3

    .line 1346
    .line 1347
    :pswitch_33
    move-object/from16 v0, p0

    .line 1348
    .line 1349
    move-object/from16 v1, p1

    .line 1350
    .line 1351
    move-wide v3, v2

    .line 1352
    move v2, v12

    .line 1353
    move-wide v10, v3

    .line 1354
    move v3, v15

    .line 1355
    move/from16 v4, v16

    .line 1356
    .line 1357
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/y1;->q(Ljava/lang/Object;IIII)Z

    .line 1358
    .line 1359
    .line 1360
    move-result v0

    .line 1361
    if-eqz v0, :cond_17

    .line 1362
    .line 1363
    invoke-virtual {v9, v7, v10, v11}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1364
    .line 1365
    .line 1366
    move-result-object v0

    .line 1367
    check-cast v0, Lcom/google/android/gms/internal/play_billing/U0;

    .line 1368
    .line 1369
    invoke-virtual {v6, v12}, Lcom/google/android/gms/internal/play_billing/y1;->B(I)Lcom/google/android/gms/internal/play_billing/F1;

    .line 1370
    .line 1371
    .line 1372
    move-result-object v1

    .line 1373
    invoke-static {v14, v0, v1}, Lcom/google/android/gms/internal/play_billing/b1;->j0(ILcom/google/android/gms/internal/play_billing/U0;Lcom/google/android/gms/internal/play_billing/F1;)I

    .line 1374
    .line 1375
    .line 1376
    move-result v0

    .line 1377
    goto/16 :goto_3

    .line 1378
    .line 1379
    :pswitch_34
    move-wide v10, v2

    .line 1380
    move-object/from16 v0, p0

    .line 1381
    .line 1382
    move-object/from16 v1, p1

    .line 1383
    .line 1384
    move v2, v12

    .line 1385
    move v3, v15

    .line 1386
    move/from16 v4, v16

    .line 1387
    .line 1388
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/y1;->q(Ljava/lang/Object;IIII)Z

    .line 1389
    .line 1390
    .line 1391
    move-result v0

    .line 1392
    if-eqz v0, :cond_17

    .line 1393
    .line 1394
    shl-int/lit8 v0, v14, 0x3

    .line 1395
    .line 1396
    invoke-virtual {v9, v7, v10, v11}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1397
    .line 1398
    .line 1399
    move-result-wide v1

    .line 1400
    add-long v3, v1, v1

    .line 1401
    .line 1402
    shr-long v1, v1, v17

    .line 1403
    .line 1404
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/b1;->m0(I)I

    .line 1405
    .line 1406
    .line 1407
    move-result v0

    .line 1408
    xor-long/2addr v1, v3

    .line 1409
    invoke-static {v1, v2}, Lcom/google/android/gms/internal/play_billing/b1;->U(J)I

    .line 1410
    .line 1411
    .line 1412
    move-result v1

    .line 1413
    goto/16 :goto_4

    .line 1414
    .line 1415
    :pswitch_35
    move-wide v10, v2

    .line 1416
    move-object/from16 v0, p0

    .line 1417
    .line 1418
    move-object/from16 v1, p1

    .line 1419
    .line 1420
    move v2, v12

    .line 1421
    move v3, v15

    .line 1422
    move/from16 v4, v16

    .line 1423
    .line 1424
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/y1;->q(Ljava/lang/Object;IIII)Z

    .line 1425
    .line 1426
    .line 1427
    move-result v0

    .line 1428
    if-eqz v0, :cond_17

    .line 1429
    .line 1430
    shl-int/lit8 v0, v14, 0x3

    .line 1431
    .line 1432
    invoke-virtual {v9, v7, v10, v11}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1433
    .line 1434
    .line 1435
    move-result v1

    .line 1436
    add-int v2, v1, v1

    .line 1437
    .line 1438
    shr-int/lit8 v1, v1, 0x1f

    .line 1439
    .line 1440
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/b1;->m0(I)I

    .line 1441
    .line 1442
    .line 1443
    move-result v0

    .line 1444
    xor-int/2addr v1, v2

    .line 1445
    invoke-static {v1, v0, v13}, LA2/h;->g(III)I

    .line 1446
    .line 1447
    .line 1448
    move-result v13

    .line 1449
    goto/16 :goto_12

    .line 1450
    .line 1451
    :pswitch_36
    move v10, v0

    .line 1452
    move-object/from16 v0, p0

    .line 1453
    .line 1454
    move-object/from16 v1, p1

    .line 1455
    .line 1456
    move v2, v12

    .line 1457
    move v3, v15

    .line 1458
    move/from16 v4, v16

    .line 1459
    .line 1460
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/y1;->q(Ljava/lang/Object;IIII)Z

    .line 1461
    .line 1462
    .line 1463
    move-result v0

    .line 1464
    if-eqz v0, :cond_17

    .line 1465
    .line 1466
    shl-int/lit8 v0, v14, 0x3

    .line 1467
    .line 1468
    invoke-static {v0, v10, v13}, LA2/h;->g(III)I

    .line 1469
    .line 1470
    .line 1471
    move-result v13

    .line 1472
    goto/16 :goto_12

    .line 1473
    .line 1474
    :pswitch_37
    move-object/from16 v0, p0

    .line 1475
    .line 1476
    move v10, v1

    .line 1477
    move-object/from16 v1, p1

    .line 1478
    .line 1479
    move v2, v12

    .line 1480
    move v3, v15

    .line 1481
    move/from16 v4, v16

    .line 1482
    .line 1483
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/y1;->q(Ljava/lang/Object;IIII)Z

    .line 1484
    .line 1485
    .line 1486
    move-result v0

    .line 1487
    if-eqz v0, :cond_17

    .line 1488
    .line 1489
    shl-int/lit8 v0, v14, 0x3

    .line 1490
    .line 1491
    invoke-static {v0, v10, v13}, LA2/h;->g(III)I

    .line 1492
    .line 1493
    .line 1494
    move-result v13

    .line 1495
    goto/16 :goto_12

    .line 1496
    .line 1497
    :pswitch_38
    move-wide v10, v2

    .line 1498
    move-object/from16 v0, p0

    .line 1499
    .line 1500
    move-object/from16 v1, p1

    .line 1501
    .line 1502
    move v2, v12

    .line 1503
    move v3, v15

    .line 1504
    move/from16 v4, v16

    .line 1505
    .line 1506
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/y1;->q(Ljava/lang/Object;IIII)Z

    .line 1507
    .line 1508
    .line 1509
    move-result v0

    .line 1510
    if-eqz v0, :cond_17

    .line 1511
    .line 1512
    shl-int/lit8 v0, v14, 0x3

    .line 1513
    .line 1514
    invoke-virtual {v9, v7, v10, v11}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1515
    .line 1516
    .line 1517
    move-result v1

    .line 1518
    int-to-long v1, v1

    .line 1519
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/b1;->m0(I)I

    .line 1520
    .line 1521
    .line 1522
    move-result v0

    .line 1523
    invoke-static {v1, v2}, Lcom/google/android/gms/internal/play_billing/b1;->U(J)I

    .line 1524
    .line 1525
    .line 1526
    move-result v1

    .line 1527
    goto/16 :goto_4

    .line 1528
    .line 1529
    :pswitch_39
    move-wide v10, v2

    .line 1530
    move-object/from16 v0, p0

    .line 1531
    .line 1532
    move-object/from16 v1, p1

    .line 1533
    .line 1534
    move v2, v12

    .line 1535
    move v3, v15

    .line 1536
    move/from16 v4, v16

    .line 1537
    .line 1538
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/y1;->q(Ljava/lang/Object;IIII)Z

    .line 1539
    .line 1540
    .line 1541
    move-result v0

    .line 1542
    if-eqz v0, :cond_17

    .line 1543
    .line 1544
    shl-int/lit8 v0, v14, 0x3

    .line 1545
    .line 1546
    invoke-virtual {v9, v7, v10, v11}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1547
    .line 1548
    .line 1549
    move-result v1

    .line 1550
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/b1;->m0(I)I

    .line 1551
    .line 1552
    .line 1553
    move-result v0

    .line 1554
    invoke-static {v1, v0, v13}, LA2/h;->g(III)I

    .line 1555
    .line 1556
    .line 1557
    move-result v13

    .line 1558
    goto/16 :goto_12

    .line 1559
    .line 1560
    :pswitch_3a
    move-wide v10, v2

    .line 1561
    move-object/from16 v0, p0

    .line 1562
    .line 1563
    move-object/from16 v1, p1

    .line 1564
    .line 1565
    move v2, v12

    .line 1566
    move v3, v15

    .line 1567
    move/from16 v4, v16

    .line 1568
    .line 1569
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/y1;->q(Ljava/lang/Object;IIII)Z

    .line 1570
    .line 1571
    .line 1572
    move-result v0

    .line 1573
    if-eqz v0, :cond_17

    .line 1574
    .line 1575
    shl-int/lit8 v0, v14, 0x3

    .line 1576
    .line 1577
    invoke-virtual {v9, v7, v10, v11}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1578
    .line 1579
    .line 1580
    move-result-object v1

    .line 1581
    check-cast v1, Lcom/google/android/gms/internal/play_billing/a1;

    .line 1582
    .line 1583
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/b1;->m0(I)I

    .line 1584
    .line 1585
    .line 1586
    move-result v0

    .line 1587
    invoke-virtual {v1}, Lcom/google/android/gms/internal/play_billing/a1;->i()I

    .line 1588
    .line 1589
    .line 1590
    move-result v1

    .line 1591
    invoke-static {v1}, Lcom/google/android/gms/internal/play_billing/b1;->m0(I)I

    .line 1592
    .line 1593
    .line 1594
    move-result v2

    .line 1595
    goto/16 :goto_5

    .line 1596
    .line 1597
    :pswitch_3b
    move-wide v10, v2

    .line 1598
    move-object/from16 v0, p0

    .line 1599
    .line 1600
    move-object/from16 v1, p1

    .line 1601
    .line 1602
    move v2, v12

    .line 1603
    move v3, v15

    .line 1604
    move/from16 v4, v16

    .line 1605
    .line 1606
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/y1;->q(Ljava/lang/Object;IIII)Z

    .line 1607
    .line 1608
    .line 1609
    move-result v0

    .line 1610
    if-eqz v0, :cond_17

    .line 1611
    .line 1612
    invoke-virtual {v9, v7, v10, v11}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1613
    .line 1614
    .line 1615
    move-result-object v0

    .line 1616
    invoke-virtual {v6, v12}, Lcom/google/android/gms/internal/play_billing/y1;->B(I)Lcom/google/android/gms/internal/play_billing/F1;

    .line 1617
    .line 1618
    .line 1619
    move-result-object v1

    .line 1620
    invoke-static {v14, v0, v1}, Lcom/google/android/gms/internal/play_billing/G1;->m(ILjava/lang/Object;Lcom/google/android/gms/internal/play_billing/F1;)I

    .line 1621
    .line 1622
    .line 1623
    move-result v0

    .line 1624
    goto/16 :goto_3

    .line 1625
    .line 1626
    :pswitch_3c
    move-wide v10, v2

    .line 1627
    move-object/from16 v0, p0

    .line 1628
    .line 1629
    move-object/from16 v1, p1

    .line 1630
    .line 1631
    move v2, v12

    .line 1632
    move v3, v15

    .line 1633
    move/from16 v4, v16

    .line 1634
    .line 1635
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/y1;->q(Ljava/lang/Object;IIII)Z

    .line 1636
    .line 1637
    .line 1638
    move-result v0

    .line 1639
    if-eqz v0, :cond_17

    .line 1640
    .line 1641
    shl-int/lit8 v0, v14, 0x3

    .line 1642
    .line 1643
    invoke-virtual {v9, v7, v10, v11}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1644
    .line 1645
    .line 1646
    move-result-object v1

    .line 1647
    instance-of v2, v1, Lcom/google/android/gms/internal/play_billing/a1;

    .line 1648
    .line 1649
    if-eqz v2, :cond_16

    .line 1650
    .line 1651
    check-cast v1, Lcom/google/android/gms/internal/play_billing/a1;

    .line 1652
    .line 1653
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/b1;->m0(I)I

    .line 1654
    .line 1655
    .line 1656
    move-result v0

    .line 1657
    invoke-virtual {v1}, Lcom/google/android/gms/internal/play_billing/a1;->i()I

    .line 1658
    .line 1659
    .line 1660
    move-result v1

    .line 1661
    invoke-static {v1}, Lcom/google/android/gms/internal/play_billing/b1;->m0(I)I

    .line 1662
    .line 1663
    .line 1664
    move-result v2

    .line 1665
    goto/16 :goto_5

    .line 1666
    .line 1667
    :cond_16
    check-cast v1, Ljava/lang/String;

    .line 1668
    .line 1669
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/b1;->m0(I)I

    .line 1670
    .line 1671
    .line 1672
    move-result v0

    .line 1673
    invoke-static {v1}, Lcom/google/android/gms/internal/play_billing/b1;->l0(Ljava/lang/String;)I

    .line 1674
    .line 1675
    .line 1676
    move-result v1

    .line 1677
    goto/16 :goto_4

    .line 1678
    .line 1679
    :pswitch_3d
    move-object/from16 v0, p0

    .line 1680
    .line 1681
    move-object/from16 v1, p1

    .line 1682
    .line 1683
    move v2, v12

    .line 1684
    move v3, v15

    .line 1685
    move/from16 v4, v16

    .line 1686
    .line 1687
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/y1;->q(Ljava/lang/Object;IIII)Z

    .line 1688
    .line 1689
    .line 1690
    move-result v0

    .line 1691
    if-eqz v0, :cond_17

    .line 1692
    .line 1693
    shl-int/lit8 v0, v14, 0x3

    .line 1694
    .line 1695
    invoke-static {v0, v8, v13}, LA2/h;->g(III)I

    .line 1696
    .line 1697
    .line 1698
    move-result v13

    .line 1699
    goto/16 :goto_12

    .line 1700
    .line 1701
    :pswitch_3e
    move v10, v1

    .line 1702
    move-object/from16 v0, p0

    .line 1703
    .line 1704
    move-object/from16 v1, p1

    .line 1705
    .line 1706
    move v2, v12

    .line 1707
    move v3, v15

    .line 1708
    move/from16 v4, v16

    .line 1709
    .line 1710
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/y1;->q(Ljava/lang/Object;IIII)Z

    .line 1711
    .line 1712
    .line 1713
    move-result v0

    .line 1714
    if-eqz v0, :cond_17

    .line 1715
    .line 1716
    shl-int/lit8 v0, v14, 0x3

    .line 1717
    .line 1718
    invoke-static {v0, v10, v13}, LA2/h;->g(III)I

    .line 1719
    .line 1720
    .line 1721
    move-result v13

    .line 1722
    goto/16 :goto_12

    .line 1723
    .line 1724
    :pswitch_3f
    move v10, v0

    .line 1725
    move-object/from16 v0, p0

    .line 1726
    .line 1727
    move-object/from16 v1, p1

    .line 1728
    .line 1729
    move v2, v12

    .line 1730
    move v3, v15

    .line 1731
    move/from16 v4, v16

    .line 1732
    .line 1733
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/y1;->q(Ljava/lang/Object;IIII)Z

    .line 1734
    .line 1735
    .line 1736
    move-result v0

    .line 1737
    if-eqz v0, :cond_17

    .line 1738
    .line 1739
    shl-int/lit8 v0, v14, 0x3

    .line 1740
    .line 1741
    invoke-static {v0, v10, v13}, LA2/h;->g(III)I

    .line 1742
    .line 1743
    .line 1744
    move-result v13

    .line 1745
    goto/16 :goto_12

    .line 1746
    .line 1747
    :pswitch_40
    move-wide v10, v2

    .line 1748
    move-object/from16 v0, p0

    .line 1749
    .line 1750
    move-object/from16 v1, p1

    .line 1751
    .line 1752
    move v2, v12

    .line 1753
    move v3, v15

    .line 1754
    move/from16 v4, v16

    .line 1755
    .line 1756
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/y1;->q(Ljava/lang/Object;IIII)Z

    .line 1757
    .line 1758
    .line 1759
    move-result v0

    .line 1760
    if-eqz v0, :cond_17

    .line 1761
    .line 1762
    shl-int/lit8 v0, v14, 0x3

    .line 1763
    .line 1764
    invoke-virtual {v9, v7, v10, v11}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1765
    .line 1766
    .line 1767
    move-result v1

    .line 1768
    int-to-long v1, v1

    .line 1769
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/b1;->m0(I)I

    .line 1770
    .line 1771
    .line 1772
    move-result v0

    .line 1773
    invoke-static {v1, v2}, Lcom/google/android/gms/internal/play_billing/b1;->U(J)I

    .line 1774
    .line 1775
    .line 1776
    move-result v1

    .line 1777
    goto/16 :goto_4

    .line 1778
    .line 1779
    :pswitch_41
    move-wide v10, v2

    .line 1780
    move-object/from16 v0, p0

    .line 1781
    .line 1782
    move-object/from16 v1, p1

    .line 1783
    .line 1784
    move v2, v12

    .line 1785
    move v3, v15

    .line 1786
    move/from16 v4, v16

    .line 1787
    .line 1788
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/y1;->q(Ljava/lang/Object;IIII)Z

    .line 1789
    .line 1790
    .line 1791
    move-result v0

    .line 1792
    if-eqz v0, :cond_17

    .line 1793
    .line 1794
    shl-int/lit8 v0, v14, 0x3

    .line 1795
    .line 1796
    invoke-virtual {v9, v7, v10, v11}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1797
    .line 1798
    .line 1799
    move-result-wide v1

    .line 1800
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/b1;->m0(I)I

    .line 1801
    .line 1802
    .line 1803
    move-result v0

    .line 1804
    invoke-static {v1, v2}, Lcom/google/android/gms/internal/play_billing/b1;->U(J)I

    .line 1805
    .line 1806
    .line 1807
    move-result v1

    .line 1808
    goto/16 :goto_4

    .line 1809
    .line 1810
    :pswitch_42
    move-wide v10, v2

    .line 1811
    move-object/from16 v0, p0

    .line 1812
    .line 1813
    move-object/from16 v1, p1

    .line 1814
    .line 1815
    move v2, v12

    .line 1816
    move v3, v15

    .line 1817
    move/from16 v4, v16

    .line 1818
    .line 1819
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/y1;->q(Ljava/lang/Object;IIII)Z

    .line 1820
    .line 1821
    .line 1822
    move-result v0

    .line 1823
    if-eqz v0, :cond_17

    .line 1824
    .line 1825
    shl-int/lit8 v0, v14, 0x3

    .line 1826
    .line 1827
    invoke-virtual {v9, v7, v10, v11}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1828
    .line 1829
    .line 1830
    move-result-wide v1

    .line 1831
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/b1;->m0(I)I

    .line 1832
    .line 1833
    .line 1834
    move-result v0

    .line 1835
    invoke-static {v1, v2}, Lcom/google/android/gms/internal/play_billing/b1;->U(J)I

    .line 1836
    .line 1837
    .line 1838
    move-result v1

    .line 1839
    goto/16 :goto_4

    .line 1840
    .line 1841
    :pswitch_43
    move v10, v1

    .line 1842
    move-object/from16 v0, p0

    .line 1843
    .line 1844
    move-object/from16 v1, p1

    .line 1845
    .line 1846
    move v2, v12

    .line 1847
    move v3, v15

    .line 1848
    move/from16 v4, v16

    .line 1849
    .line 1850
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/y1;->q(Ljava/lang/Object;IIII)Z

    .line 1851
    .line 1852
    .line 1853
    move-result v0

    .line 1854
    if-eqz v0, :cond_17

    .line 1855
    .line 1856
    shl-int/lit8 v0, v14, 0x3

    .line 1857
    .line 1858
    invoke-static {v0, v10, v13}, LA2/h;->g(III)I

    .line 1859
    .line 1860
    .line 1861
    move-result v13

    .line 1862
    goto :goto_12

    .line 1863
    :pswitch_44
    move v10, v0

    .line 1864
    move-object/from16 v0, p0

    .line 1865
    .line 1866
    move-object/from16 v1, p1

    .line 1867
    .line 1868
    move v2, v12

    .line 1869
    move v3, v15

    .line 1870
    move/from16 v4, v16

    .line 1871
    .line 1872
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/y1;->q(Ljava/lang/Object;IIII)Z

    .line 1873
    .line 1874
    .line 1875
    move-result v0

    .line 1876
    if-eqz v0, :cond_17

    .line 1877
    .line 1878
    shl-int/lit8 v0, v14, 0x3

    .line 1879
    .line 1880
    invoke-static {v0, v10, v13}, LA2/h;->g(III)I

    .line 1881
    .line 1882
    .line 1883
    move-result v13

    .line 1884
    :cond_17
    :goto_12
    add-int/lit8 v12, v12, 0x3

    .line 1885
    .line 1886
    move v0, v15

    .line 1887
    move/from16 v1, v16

    .line 1888
    .line 1889
    const v11, 0xfffff

    .line 1890
    .line 1891
    .line 1892
    goto/16 :goto_0

    .line 1893
    .line 1894
    :cond_18
    iget-object v0, v7, Lcom/google/android/gms/internal/play_billing/i1;->zzc:Lcom/google/android/gms/internal/play_billing/J1;

    .line 1895
    .line 1896
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/J1;->a()I

    .line 1897
    .line 1898
    .line 1899
    move-result v0

    .line 1900
    add-int/2addr v0, v13

    .line 1901
    return v0

    .line 1902
    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_44
        :pswitch_43
        :pswitch_42
        :pswitch_41
        :pswitch_40
        :pswitch_3f
        :pswitch_3e
        :pswitch_3d
        :pswitch_3c
        :pswitch_3b
        :pswitch_3a
        :pswitch_39
        :pswitch_38
        :pswitch_37
        :pswitch_36
        :pswitch_35
        :pswitch_34
        :pswitch_33
        :pswitch_32
        :pswitch_31
        :pswitch_30
        :pswitch_2f
        :pswitch_2e
        :pswitch_2d
        :pswitch_2c
        :pswitch_2b
        :pswitch_2a
        :pswitch_29
        :pswitch_28
        :pswitch_27
        :pswitch_26
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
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

.method public final f(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 8

    .line 1
    invoke-static {p1}, Lcom/google/android/gms/internal/play_billing/y1;->r(Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_5

    .line 6
    .line 7
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    :goto_0
    iget-object v1, p0, Lcom/google/android/gms/internal/play_billing/y1;->a:[I

    .line 12
    .line 13
    array-length v2, v1

    .line 14
    if-ge v0, v2, :cond_4

    .line 15
    .line 16
    invoke-virtual {p0, v0}, Lcom/google/android/gms/internal/play_billing/y1;->y(I)I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    const v3, 0xfffff

    .line 21
    .line 22
    .line 23
    and-int v4, v2, v3

    .line 24
    .line 25
    invoke-static {v2}, Lcom/google/android/gms/internal/play_billing/y1;->x(I)I

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    aget v5, v1, v0

    .line 30
    .line 31
    int-to-long v6, v4

    .line 32
    packed-switch v2, :pswitch_data_0

    .line 33
    .line 34
    .line 35
    goto/16 :goto_2

    .line 36
    .line 37
    :pswitch_0
    invoke-virtual {p0, p1, v0, p2}, Lcom/google/android/gms/internal/play_billing/y1;->k(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    goto/16 :goto_2

    .line 41
    .line 42
    :pswitch_1
    invoke-virtual {p0, p2, v5, v0}, Lcom/google/android/gms/internal/play_billing/y1;->s(Ljava/lang/Object;II)Z

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    if-eqz v2, :cond_3

    .line 47
    .line 48
    invoke-static {v6, v7, p2}, Lcom/google/android/gms/internal/play_billing/O1;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    invoke-static {v6, v7, p1, v2}, Lcom/google/android/gms/internal/play_billing/O1;->p(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    add-int/lit8 v2, v0, 0x2

    .line 56
    .line 57
    aget v1, v1, v2

    .line 58
    .line 59
    and-int/2addr v1, v3

    .line 60
    int-to-long v1, v1

    .line 61
    invoke-static {v5, v1, v2, p1}, Lcom/google/android/gms/internal/play_billing/O1;->n(IJLjava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    goto/16 :goto_2

    .line 65
    .line 66
    :pswitch_2
    invoke-virtual {p0, p1, v0, p2}, Lcom/google/android/gms/internal/play_billing/y1;->k(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    goto/16 :goto_2

    .line 70
    .line 71
    :pswitch_3
    invoke-virtual {p0, p2, v5, v0}, Lcom/google/android/gms/internal/play_billing/y1;->s(Ljava/lang/Object;II)Z

    .line 72
    .line 73
    .line 74
    move-result v2

    .line 75
    if-eqz v2, :cond_3

    .line 76
    .line 77
    invoke-static {v6, v7, p2}, Lcom/google/android/gms/internal/play_billing/O1;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    invoke-static {v6, v7, p1, v2}, Lcom/google/android/gms/internal/play_billing/O1;->p(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    add-int/lit8 v2, v0, 0x2

    .line 85
    .line 86
    aget v1, v1, v2

    .line 87
    .line 88
    and-int/2addr v1, v3

    .line 89
    int-to-long v1, v1

    .line 90
    invoke-static {v5, v1, v2, p1}, Lcom/google/android/gms/internal/play_billing/O1;->n(IJLjava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    goto/16 :goto_2

    .line 94
    .line 95
    :pswitch_4
    sget-object v1, Lcom/google/android/gms/internal/play_billing/G1;->a:Lcom/google/android/gms/internal/play_billing/g1;

    .line 96
    .line 97
    invoke-static {v6, v7, p1}, Lcom/google/android/gms/internal/play_billing/O1;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    invoke-static {v6, v7, p2}, Lcom/google/android/gms/internal/play_billing/O1;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object v2

    .line 105
    invoke-static {v1, v2}, Lcom/google/android/gms/internal/play_billing/g1;->c(Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/android/gms/internal/play_billing/u1;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    invoke-static {v6, v7, p1, v1}, Lcom/google/android/gms/internal/play_billing/O1;->p(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 110
    .line 111
    .line 112
    goto/16 :goto_2

    .line 113
    .line 114
    :pswitch_5
    invoke-static {v6, v7, p1}, Lcom/google/android/gms/internal/play_billing/O1;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    check-cast v1, Lcom/google/android/gms/internal/play_billing/m1;

    .line 119
    .line 120
    invoke-static {v6, v7, p2}, Lcom/google/android/gms/internal/play_billing/O1;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object v2

    .line 124
    check-cast v2, Lcom/google/android/gms/internal/play_billing/m1;

    .line 125
    .line 126
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 127
    .line 128
    .line 129
    move-result v3

    .line 130
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 131
    .line 132
    .line 133
    move-result v4

    .line 134
    if-lez v3, :cond_1

    .line 135
    .line 136
    if-lez v4, :cond_1

    .line 137
    .line 138
    move-object v5, v1

    .line 139
    check-cast v5, Lcom/google/android/gms/internal/play_billing/V0;

    .line 140
    .line 141
    iget-boolean v5, v5, Lcom/google/android/gms/internal/play_billing/V0;->f:Z

    .line 142
    .line 143
    if-nez v5, :cond_0

    .line 144
    .line 145
    add-int/2addr v4, v3

    .line 146
    invoke-interface {v1, v4}, Lcom/google/android/gms/internal/play_billing/m1;->b(I)Lcom/google/android/gms/internal/play_billing/m1;

    .line 147
    .line 148
    .line 149
    move-result-object v1

    .line 150
    :cond_0
    invoke-interface {v1, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 151
    .line 152
    .line 153
    :cond_1
    if-gtz v3, :cond_2

    .line 154
    .line 155
    goto :goto_1

    .line 156
    :cond_2
    move-object v2, v1

    .line 157
    :goto_1
    invoke-static {v6, v7, p1, v2}, Lcom/google/android/gms/internal/play_billing/O1;->p(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 158
    .line 159
    .line 160
    goto/16 :goto_2

    .line 161
    .line 162
    :pswitch_6
    invoke-virtual {p0, p1, v0, p2}, Lcom/google/android/gms/internal/play_billing/y1;->j(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 163
    .line 164
    .line 165
    goto/16 :goto_2

    .line 166
    .line 167
    :pswitch_7
    invoke-virtual {p0, v0, p2}, Lcom/google/android/gms/internal/play_billing/y1;->p(ILjava/lang/Object;)Z

    .line 168
    .line 169
    .line 170
    move-result v1

    .line 171
    if-eqz v1, :cond_3

    .line 172
    .line 173
    invoke-static {v6, v7, p2}, Lcom/google/android/gms/internal/play_billing/O1;->g(JLjava/lang/Object;)J

    .line 174
    .line 175
    .line 176
    move-result-wide v1

    .line 177
    invoke-static {p1, v6, v7, v1, v2}, Lcom/google/android/gms/internal/play_billing/O1;->o(Ljava/lang/Object;JJ)V

    .line 178
    .line 179
    .line 180
    invoke-virtual {p0, v0, p1}, Lcom/google/android/gms/internal/play_billing/y1;->l(ILjava/lang/Object;)V

    .line 181
    .line 182
    .line 183
    goto/16 :goto_2

    .line 184
    .line 185
    :pswitch_8
    invoke-virtual {p0, v0, p2}, Lcom/google/android/gms/internal/play_billing/y1;->p(ILjava/lang/Object;)Z

    .line 186
    .line 187
    .line 188
    move-result v1

    .line 189
    if-eqz v1, :cond_3

    .line 190
    .line 191
    invoke-static {v6, v7, p2}, Lcom/google/android/gms/internal/play_billing/O1;->f(JLjava/lang/Object;)I

    .line 192
    .line 193
    .line 194
    move-result v1

    .line 195
    invoke-static {v1, v6, v7, p1}, Lcom/google/android/gms/internal/play_billing/O1;->n(IJLjava/lang/Object;)V

    .line 196
    .line 197
    .line 198
    invoke-virtual {p0, v0, p1}, Lcom/google/android/gms/internal/play_billing/y1;->l(ILjava/lang/Object;)V

    .line 199
    .line 200
    .line 201
    goto/16 :goto_2

    .line 202
    .line 203
    :pswitch_9
    invoke-virtual {p0, v0, p2}, Lcom/google/android/gms/internal/play_billing/y1;->p(ILjava/lang/Object;)Z

    .line 204
    .line 205
    .line 206
    move-result v1

    .line 207
    if-eqz v1, :cond_3

    .line 208
    .line 209
    invoke-static {v6, v7, p2}, Lcom/google/android/gms/internal/play_billing/O1;->g(JLjava/lang/Object;)J

    .line 210
    .line 211
    .line 212
    move-result-wide v1

    .line 213
    invoke-static {p1, v6, v7, v1, v2}, Lcom/google/android/gms/internal/play_billing/O1;->o(Ljava/lang/Object;JJ)V

    .line 214
    .line 215
    .line 216
    invoke-virtual {p0, v0, p1}, Lcom/google/android/gms/internal/play_billing/y1;->l(ILjava/lang/Object;)V

    .line 217
    .line 218
    .line 219
    goto/16 :goto_2

    .line 220
    .line 221
    :pswitch_a
    invoke-virtual {p0, v0, p2}, Lcom/google/android/gms/internal/play_billing/y1;->p(ILjava/lang/Object;)Z

    .line 222
    .line 223
    .line 224
    move-result v1

    .line 225
    if-eqz v1, :cond_3

    .line 226
    .line 227
    invoke-static {v6, v7, p2}, Lcom/google/android/gms/internal/play_billing/O1;->f(JLjava/lang/Object;)I

    .line 228
    .line 229
    .line 230
    move-result v1

    .line 231
    invoke-static {v1, v6, v7, p1}, Lcom/google/android/gms/internal/play_billing/O1;->n(IJLjava/lang/Object;)V

    .line 232
    .line 233
    .line 234
    invoke-virtual {p0, v0, p1}, Lcom/google/android/gms/internal/play_billing/y1;->l(ILjava/lang/Object;)V

    .line 235
    .line 236
    .line 237
    goto/16 :goto_2

    .line 238
    .line 239
    :pswitch_b
    invoke-virtual {p0, v0, p2}, Lcom/google/android/gms/internal/play_billing/y1;->p(ILjava/lang/Object;)Z

    .line 240
    .line 241
    .line 242
    move-result v1

    .line 243
    if-eqz v1, :cond_3

    .line 244
    .line 245
    invoke-static {v6, v7, p2}, Lcom/google/android/gms/internal/play_billing/O1;->f(JLjava/lang/Object;)I

    .line 246
    .line 247
    .line 248
    move-result v1

    .line 249
    invoke-static {v1, v6, v7, p1}, Lcom/google/android/gms/internal/play_billing/O1;->n(IJLjava/lang/Object;)V

    .line 250
    .line 251
    .line 252
    invoke-virtual {p0, v0, p1}, Lcom/google/android/gms/internal/play_billing/y1;->l(ILjava/lang/Object;)V

    .line 253
    .line 254
    .line 255
    goto/16 :goto_2

    .line 256
    .line 257
    :pswitch_c
    invoke-virtual {p0, v0, p2}, Lcom/google/android/gms/internal/play_billing/y1;->p(ILjava/lang/Object;)Z

    .line 258
    .line 259
    .line 260
    move-result v1

    .line 261
    if-eqz v1, :cond_3

    .line 262
    .line 263
    invoke-static {v6, v7, p2}, Lcom/google/android/gms/internal/play_billing/O1;->f(JLjava/lang/Object;)I

    .line 264
    .line 265
    .line 266
    move-result v1

    .line 267
    invoke-static {v1, v6, v7, p1}, Lcom/google/android/gms/internal/play_billing/O1;->n(IJLjava/lang/Object;)V

    .line 268
    .line 269
    .line 270
    invoke-virtual {p0, v0, p1}, Lcom/google/android/gms/internal/play_billing/y1;->l(ILjava/lang/Object;)V

    .line 271
    .line 272
    .line 273
    goto/16 :goto_2

    .line 274
    .line 275
    :pswitch_d
    invoke-virtual {p0, v0, p2}, Lcom/google/android/gms/internal/play_billing/y1;->p(ILjava/lang/Object;)Z

    .line 276
    .line 277
    .line 278
    move-result v1

    .line 279
    if-eqz v1, :cond_3

    .line 280
    .line 281
    invoke-static {v6, v7, p2}, Lcom/google/android/gms/internal/play_billing/O1;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 282
    .line 283
    .line 284
    move-result-object v1

    .line 285
    invoke-static {v6, v7, p1, v1}, Lcom/google/android/gms/internal/play_billing/O1;->p(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 286
    .line 287
    .line 288
    invoke-virtual {p0, v0, p1}, Lcom/google/android/gms/internal/play_billing/y1;->l(ILjava/lang/Object;)V

    .line 289
    .line 290
    .line 291
    goto/16 :goto_2

    .line 292
    .line 293
    :pswitch_e
    invoke-virtual {p0, p1, v0, p2}, Lcom/google/android/gms/internal/play_billing/y1;->j(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 294
    .line 295
    .line 296
    goto/16 :goto_2

    .line 297
    .line 298
    :pswitch_f
    invoke-virtual {p0, v0, p2}, Lcom/google/android/gms/internal/play_billing/y1;->p(ILjava/lang/Object;)Z

    .line 299
    .line 300
    .line 301
    move-result v1

    .line 302
    if-eqz v1, :cond_3

    .line 303
    .line 304
    invoke-static {v6, v7, p2}, Lcom/google/android/gms/internal/play_billing/O1;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 305
    .line 306
    .line 307
    move-result-object v1

    .line 308
    invoke-static {v6, v7, p1, v1}, Lcom/google/android/gms/internal/play_billing/O1;->p(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 309
    .line 310
    .line 311
    invoke-virtual {p0, v0, p1}, Lcom/google/android/gms/internal/play_billing/y1;->l(ILjava/lang/Object;)V

    .line 312
    .line 313
    .line 314
    goto/16 :goto_2

    .line 315
    .line 316
    :pswitch_10
    invoke-virtual {p0, v0, p2}, Lcom/google/android/gms/internal/play_billing/y1;->p(ILjava/lang/Object;)Z

    .line 317
    .line 318
    .line 319
    move-result v1

    .line 320
    if-eqz v1, :cond_3

    .line 321
    .line 322
    sget-object v1, Lcom/google/android/gms/internal/play_billing/O1;->c:Lcom/google/android/gms/internal/play_billing/N1;

    .line 323
    .line 324
    invoke-virtual {v1, v6, v7, p2}, Lcom/google/android/gms/internal/play_billing/N1;->g(JLjava/lang/Object;)Z

    .line 325
    .line 326
    .line 327
    move-result v1

    .line 328
    invoke-static {p1, v6, v7, v1}, Lcom/google/android/gms/internal/play_billing/O1;->k(Ljava/lang/Object;JZ)V

    .line 329
    .line 330
    .line 331
    invoke-virtual {p0, v0, p1}, Lcom/google/android/gms/internal/play_billing/y1;->l(ILjava/lang/Object;)V

    .line 332
    .line 333
    .line 334
    goto/16 :goto_2

    .line 335
    .line 336
    :pswitch_11
    invoke-virtual {p0, v0, p2}, Lcom/google/android/gms/internal/play_billing/y1;->p(ILjava/lang/Object;)Z

    .line 337
    .line 338
    .line 339
    move-result v1

    .line 340
    if-eqz v1, :cond_3

    .line 341
    .line 342
    invoke-static {v6, v7, p2}, Lcom/google/android/gms/internal/play_billing/O1;->f(JLjava/lang/Object;)I

    .line 343
    .line 344
    .line 345
    move-result v1

    .line 346
    invoke-static {v1, v6, v7, p1}, Lcom/google/android/gms/internal/play_billing/O1;->n(IJLjava/lang/Object;)V

    .line 347
    .line 348
    .line 349
    invoke-virtual {p0, v0, p1}, Lcom/google/android/gms/internal/play_billing/y1;->l(ILjava/lang/Object;)V

    .line 350
    .line 351
    .line 352
    goto :goto_2

    .line 353
    :pswitch_12
    invoke-virtual {p0, v0, p2}, Lcom/google/android/gms/internal/play_billing/y1;->p(ILjava/lang/Object;)Z

    .line 354
    .line 355
    .line 356
    move-result v1

    .line 357
    if-eqz v1, :cond_3

    .line 358
    .line 359
    invoke-static {v6, v7, p2}, Lcom/google/android/gms/internal/play_billing/O1;->g(JLjava/lang/Object;)J

    .line 360
    .line 361
    .line 362
    move-result-wide v1

    .line 363
    invoke-static {p1, v6, v7, v1, v2}, Lcom/google/android/gms/internal/play_billing/O1;->o(Ljava/lang/Object;JJ)V

    .line 364
    .line 365
    .line 366
    invoke-virtual {p0, v0, p1}, Lcom/google/android/gms/internal/play_billing/y1;->l(ILjava/lang/Object;)V

    .line 367
    .line 368
    .line 369
    goto :goto_2

    .line 370
    :pswitch_13
    invoke-virtual {p0, v0, p2}, Lcom/google/android/gms/internal/play_billing/y1;->p(ILjava/lang/Object;)Z

    .line 371
    .line 372
    .line 373
    move-result v1

    .line 374
    if-eqz v1, :cond_3

    .line 375
    .line 376
    invoke-static {v6, v7, p2}, Lcom/google/android/gms/internal/play_billing/O1;->f(JLjava/lang/Object;)I

    .line 377
    .line 378
    .line 379
    move-result v1

    .line 380
    invoke-static {v1, v6, v7, p1}, Lcom/google/android/gms/internal/play_billing/O1;->n(IJLjava/lang/Object;)V

    .line 381
    .line 382
    .line 383
    invoke-virtual {p0, v0, p1}, Lcom/google/android/gms/internal/play_billing/y1;->l(ILjava/lang/Object;)V

    .line 384
    .line 385
    .line 386
    goto :goto_2

    .line 387
    :pswitch_14
    invoke-virtual {p0, v0, p2}, Lcom/google/android/gms/internal/play_billing/y1;->p(ILjava/lang/Object;)Z

    .line 388
    .line 389
    .line 390
    move-result v1

    .line 391
    if-eqz v1, :cond_3

    .line 392
    .line 393
    invoke-static {v6, v7, p2}, Lcom/google/android/gms/internal/play_billing/O1;->g(JLjava/lang/Object;)J

    .line 394
    .line 395
    .line 396
    move-result-wide v1

    .line 397
    invoke-static {p1, v6, v7, v1, v2}, Lcom/google/android/gms/internal/play_billing/O1;->o(Ljava/lang/Object;JJ)V

    .line 398
    .line 399
    .line 400
    invoke-virtual {p0, v0, p1}, Lcom/google/android/gms/internal/play_billing/y1;->l(ILjava/lang/Object;)V

    .line 401
    .line 402
    .line 403
    goto :goto_2

    .line 404
    :pswitch_15
    invoke-virtual {p0, v0, p2}, Lcom/google/android/gms/internal/play_billing/y1;->p(ILjava/lang/Object;)Z

    .line 405
    .line 406
    .line 407
    move-result v1

    .line 408
    if-eqz v1, :cond_3

    .line 409
    .line 410
    invoke-static {v6, v7, p2}, Lcom/google/android/gms/internal/play_billing/O1;->g(JLjava/lang/Object;)J

    .line 411
    .line 412
    .line 413
    move-result-wide v1

    .line 414
    invoke-static {p1, v6, v7, v1, v2}, Lcom/google/android/gms/internal/play_billing/O1;->o(Ljava/lang/Object;JJ)V

    .line 415
    .line 416
    .line 417
    invoke-virtual {p0, v0, p1}, Lcom/google/android/gms/internal/play_billing/y1;->l(ILjava/lang/Object;)V

    .line 418
    .line 419
    .line 420
    goto :goto_2

    .line 421
    :pswitch_16
    invoke-virtual {p0, v0, p2}, Lcom/google/android/gms/internal/play_billing/y1;->p(ILjava/lang/Object;)Z

    .line 422
    .line 423
    .line 424
    move-result v1

    .line 425
    if-eqz v1, :cond_3

    .line 426
    .line 427
    sget-object v1, Lcom/google/android/gms/internal/play_billing/O1;->c:Lcom/google/android/gms/internal/play_billing/N1;

    .line 428
    .line 429
    invoke-virtual {v1, v6, v7, p2}, Lcom/google/android/gms/internal/play_billing/N1;->b(JLjava/lang/Object;)F

    .line 430
    .line 431
    .line 432
    move-result v1

    .line 433
    invoke-static {p1, v6, v7, v1}, Lcom/google/android/gms/internal/play_billing/O1;->m(Ljava/lang/Object;JF)V

    .line 434
    .line 435
    .line 436
    invoke-virtual {p0, v0, p1}, Lcom/google/android/gms/internal/play_billing/y1;->l(ILjava/lang/Object;)V

    .line 437
    .line 438
    .line 439
    goto :goto_2

    .line 440
    :pswitch_17
    invoke-virtual {p0, v0, p2}, Lcom/google/android/gms/internal/play_billing/y1;->p(ILjava/lang/Object;)Z

    .line 441
    .line 442
    .line 443
    move-result v1

    .line 444
    if-eqz v1, :cond_3

    .line 445
    .line 446
    sget-object v1, Lcom/google/android/gms/internal/play_billing/O1;->c:Lcom/google/android/gms/internal/play_billing/N1;

    .line 447
    .line 448
    invoke-virtual {v1, v6, v7, p2}, Lcom/google/android/gms/internal/play_billing/N1;->a(JLjava/lang/Object;)D

    .line 449
    .line 450
    .line 451
    move-result-wide v1

    .line 452
    invoke-static {p1, v6, v7, v1, v2}, Lcom/google/android/gms/internal/play_billing/O1;->l(Ljava/lang/Object;JD)V

    .line 453
    .line 454
    .line 455
    invoke-virtual {p0, v0, p1}, Lcom/google/android/gms/internal/play_billing/y1;->l(ILjava/lang/Object;)V

    .line 456
    .line 457
    .line 458
    :cond_3
    :goto_2
    add-int/lit8 v0, v0, 0x3

    .line 459
    .line 460
    goto/16 :goto_0

    .line 461
    .line 462
    :cond_4
    invoke-static {p1, p2}, Lcom/google/android/gms/internal/play_billing/G1;->s(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 463
    .line 464
    .line 465
    return-void

    .line 466
    :cond_5
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 467
    .line 468
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 469
    .line 470
    .line 471
    move-result-object p1

    .line 472
    const-string v0, "Mutating immutable message: "

    .line 473
    .line 474
    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 475
    .line 476
    .line 477
    move-result-object p1

    .line 478
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 479
    .line 480
    .line 481
    throw p2

    .line 482
    nop

    .line 483
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_17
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
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final g(Ljava/lang/Object;)Z
    .locals 17

    .line 1
    move-object/from16 v6, p0

    .line 2
    .line 3
    move-object/from16 v7, p1

    .line 4
    .line 5
    const/4 v8, 0x0

    .line 6
    const v9, 0xfffff

    .line 7
    .line 8
    .line 9
    move v1, v8

    .line 10
    move v10, v1

    .line 11
    move v0, v9

    .line 12
    :goto_0
    iget v2, v6, Lcom/google/android/gms/internal/play_billing/y1;->g:I

    .line 13
    .line 14
    const/4 v3, 0x1

    .line 15
    if-ge v10, v2, :cond_b

    .line 16
    .line 17
    iget-object v2, v6, Lcom/google/android/gms/internal/play_billing/y1;->f:[I

    .line 18
    .line 19
    aget v11, v2, v10

    .line 20
    .line 21
    iget-object v2, v6, Lcom/google/android/gms/internal/play_billing/y1;->a:[I

    .line 22
    .line 23
    aget v12, v2, v11

    .line 24
    .line 25
    invoke-virtual {v6, v11}, Lcom/google/android/gms/internal/play_billing/y1;->y(I)I

    .line 26
    .line 27
    .line 28
    move-result v13

    .line 29
    add-int/lit8 v4, v11, 0x2

    .line 30
    .line 31
    aget v2, v2, v4

    .line 32
    .line 33
    and-int v4, v2, v9

    .line 34
    .line 35
    ushr-int/lit8 v2, v2, 0x14

    .line 36
    .line 37
    shl-int v14, v3, v2

    .line 38
    .line 39
    if-eq v4, v0, :cond_1

    .line 40
    .line 41
    if-eq v4, v9, :cond_0

    .line 42
    .line 43
    int-to-long v0, v4

    .line 44
    sget-object v2, Lcom/google/android/gms/internal/play_billing/y1;->k:Lsun/misc/Unsafe;

    .line 45
    .line 46
    invoke-virtual {v2, v7, v0, v1}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    :cond_0
    move/from16 v16, v1

    .line 51
    .line 52
    move v15, v4

    .line 53
    goto :goto_1

    .line 54
    :cond_1
    move v15, v0

    .line 55
    move/from16 v16, v1

    .line 56
    .line 57
    :goto_1
    const/high16 v0, 0x10000000

    .line 58
    .line 59
    and-int/2addr v0, v13

    .line 60
    if-eqz v0, :cond_3

    .line 61
    .line 62
    move-object/from16 v0, p0

    .line 63
    .line 64
    move-object/from16 v1, p1

    .line 65
    .line 66
    move v2, v11

    .line 67
    move v3, v15

    .line 68
    move/from16 v4, v16

    .line 69
    .line 70
    move v5, v14

    .line 71
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/y1;->q(Ljava/lang/Object;IIII)Z

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    if-eqz v0, :cond_2

    .line 76
    .line 77
    goto :goto_2

    .line 78
    :cond_2
    return v8

    .line 79
    :cond_3
    :goto_2
    invoke-static {v13}, Lcom/google/android/gms/internal/play_billing/y1;->x(I)I

    .line 80
    .line 81
    .line 82
    move-result v0

    .line 83
    const/16 v1, 0x9

    .line 84
    .line 85
    if-eq v0, v1, :cond_9

    .line 86
    .line 87
    const/16 v1, 0x11

    .line 88
    .line 89
    if-eq v0, v1, :cond_9

    .line 90
    .line 91
    const/16 v1, 0x1b

    .line 92
    .line 93
    if-eq v0, v1, :cond_7

    .line 94
    .line 95
    const/16 v1, 0x3c

    .line 96
    .line 97
    if-eq v0, v1, :cond_6

    .line 98
    .line 99
    const/16 v1, 0x44

    .line 100
    .line 101
    if-eq v0, v1, :cond_6

    .line 102
    .line 103
    const/16 v1, 0x31

    .line 104
    .line 105
    if-eq v0, v1, :cond_7

    .line 106
    .line 107
    const/16 v1, 0x32

    .line 108
    .line 109
    if-eq v0, v1, :cond_4

    .line 110
    .line 111
    goto/16 :goto_4

    .line 112
    .line 113
    :cond_4
    and-int v0, v13, v9

    .line 114
    .line 115
    int-to-long v0, v0

    .line 116
    invoke-static {v0, v1, v7}, Lcom/google/android/gms/internal/play_billing/O1;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    check-cast v0, Lcom/google/android/gms/internal/play_billing/u1;

    .line 121
    .line 122
    invoke-virtual {v0}, Ljava/util/HashMap;->isEmpty()Z

    .line 123
    .line 124
    .line 125
    move-result v0

    .line 126
    if-eqz v0, :cond_5

    .line 127
    .line 128
    goto/16 :goto_4

    .line 129
    .line 130
    :cond_5
    div-int/lit8 v11, v11, 0x3

    .line 131
    .line 132
    iget-object v0, v6, Lcom/google/android/gms/internal/play_billing/y1;->b:[Ljava/lang/Object;

    .line 133
    .line 134
    add-int/2addr v11, v11

    .line 135
    aget-object v0, v0, v11

    .line 136
    .line 137
    invoke-static {v0}, LA2/h;->o(Ljava/lang/Object;)V

    .line 138
    .line 139
    .line 140
    const/4 v0, 0x0

    .line 141
    throw v0

    .line 142
    :cond_6
    invoke-virtual {v6, v7, v12, v11}, Lcom/google/android/gms/internal/play_billing/y1;->s(Ljava/lang/Object;II)Z

    .line 143
    .line 144
    .line 145
    move-result v0

    .line 146
    if-eqz v0, :cond_a

    .line 147
    .line 148
    invoke-virtual {v6, v11}, Lcom/google/android/gms/internal/play_billing/y1;->B(I)Lcom/google/android/gms/internal/play_billing/F1;

    .line 149
    .line 150
    .line 151
    move-result-object v0

    .line 152
    and-int v1, v13, v9

    .line 153
    .line 154
    int-to-long v1, v1

    .line 155
    invoke-static {v1, v2, v7}, Lcom/google/android/gms/internal/play_billing/O1;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    move-result-object v1

    .line 159
    invoke-interface {v0, v1}, Lcom/google/android/gms/internal/play_billing/F1;->g(Ljava/lang/Object;)Z

    .line 160
    .line 161
    .line 162
    move-result v0

    .line 163
    if-nez v0, :cond_a

    .line 164
    .line 165
    return v8

    .line 166
    :cond_7
    and-int v0, v13, v9

    .line 167
    .line 168
    int-to-long v0, v0

    .line 169
    invoke-static {v0, v1, v7}, Lcom/google/android/gms/internal/play_billing/O1;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object v0

    .line 173
    check-cast v0, Ljava/util/List;

    .line 174
    .line 175
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 176
    .line 177
    .line 178
    move-result v1

    .line 179
    if-nez v1, :cond_a

    .line 180
    .line 181
    invoke-virtual {v6, v11}, Lcom/google/android/gms/internal/play_billing/y1;->B(I)Lcom/google/android/gms/internal/play_billing/F1;

    .line 182
    .line 183
    .line 184
    move-result-object v1

    .line 185
    move v2, v8

    .line 186
    :goto_3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 187
    .line 188
    .line 189
    move-result v3

    .line 190
    if-ge v2, v3, :cond_a

    .line 191
    .line 192
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 193
    .line 194
    .line 195
    move-result-object v3

    .line 196
    invoke-interface {v1, v3}, Lcom/google/android/gms/internal/play_billing/F1;->g(Ljava/lang/Object;)Z

    .line 197
    .line 198
    .line 199
    move-result v3

    .line 200
    if-nez v3, :cond_8

    .line 201
    .line 202
    return v8

    .line 203
    :cond_8
    add-int/lit8 v2, v2, 0x1

    .line 204
    .line 205
    goto :goto_3

    .line 206
    :cond_9
    move-object/from16 v0, p0

    .line 207
    .line 208
    move-object/from16 v1, p1

    .line 209
    .line 210
    move v2, v11

    .line 211
    move v3, v15

    .line 212
    move/from16 v4, v16

    .line 213
    .line 214
    move v5, v14

    .line 215
    invoke-virtual/range {v0 .. v5}, Lcom/google/android/gms/internal/play_billing/y1;->q(Ljava/lang/Object;IIII)Z

    .line 216
    .line 217
    .line 218
    move-result v0

    .line 219
    if-eqz v0, :cond_a

    .line 220
    .line 221
    invoke-virtual {v6, v11}, Lcom/google/android/gms/internal/play_billing/y1;->B(I)Lcom/google/android/gms/internal/play_billing/F1;

    .line 222
    .line 223
    .line 224
    move-result-object v0

    .line 225
    and-int v1, v13, v9

    .line 226
    .line 227
    int-to-long v1, v1

    .line 228
    invoke-static {v1, v2, v7}, Lcom/google/android/gms/internal/play_billing/O1;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 229
    .line 230
    .line 231
    move-result-object v1

    .line 232
    invoke-interface {v0, v1}, Lcom/google/android/gms/internal/play_billing/F1;->g(Ljava/lang/Object;)Z

    .line 233
    .line 234
    .line 235
    move-result v0

    .line 236
    if-nez v0, :cond_a

    .line 237
    .line 238
    return v8

    .line 239
    :cond_a
    :goto_4
    add-int/lit8 v10, v10, 0x1

    .line 240
    .line 241
    move v0, v15

    .line 242
    move/from16 v1, v16

    .line 243
    .line 244
    goto/16 :goto_0

    .line 245
    .line 246
    :cond_b
    return v3
.end method

.method public final h(Lcom/google/android/gms/internal/play_billing/i1;)I
    .locals 10

    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    iget-object v2, p0, Lcom/google/android/gms/internal/play_billing/y1;->a:[I

    .line 4
    .line 5
    array-length v3, v2

    .line 6
    if-ge v0, v3, :cond_3

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Lcom/google/android/gms/internal/play_billing/y1;->y(I)I

    .line 9
    .line 10
    .line 11
    move-result v3

    .line 12
    const v4, 0xfffff

    .line 13
    .line 14
    .line 15
    and-int/2addr v4, v3

    .line 16
    invoke-static {v3}, Lcom/google/android/gms/internal/play_billing/y1;->x(I)I

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    aget v2, v2, v0

    .line 21
    .line 22
    int-to-long v4, v4

    .line 23
    const/16 v6, 0x4d5

    .line 24
    .line 25
    const/16 v7, 0x4cf

    .line 26
    .line 27
    const/16 v8, 0x25

    .line 28
    .line 29
    const/16 v9, 0x20

    .line 30
    .line 31
    packed-switch v3, :pswitch_data_0

    .line 32
    .line 33
    .line 34
    goto/16 :goto_5

    .line 35
    .line 36
    :pswitch_0
    invoke-virtual {p0, p1, v2, v0}, Lcom/google/android/gms/internal/play_billing/y1;->s(Ljava/lang/Object;II)Z

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    if-eqz v2, :cond_2

    .line 41
    .line 42
    mul-int/lit8 v1, v1, 0x35

    .line 43
    .line 44
    invoke-static {v4, v5, p1}, Lcom/google/android/gms/internal/play_billing/O1;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    :goto_1
    add-int/2addr v2, v1

    .line 53
    move v1, v2

    .line 54
    goto/16 :goto_5

    .line 55
    .line 56
    :pswitch_1
    invoke-virtual {p0, p1, v2, v0}, Lcom/google/android/gms/internal/play_billing/y1;->s(Ljava/lang/Object;II)Z

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    if-eqz v2, :cond_2

    .line 61
    .line 62
    mul-int/lit8 v1, v1, 0x35

    .line 63
    .line 64
    invoke-static {v4, v5, p1}, Lcom/google/android/gms/internal/play_billing/y1;->z(JLjava/lang/Object;)J

    .line 65
    .line 66
    .line 67
    move-result-wide v2

    .line 68
    sget-object v4, Lcom/google/android/gms/internal/play_billing/n1;->a:Ljava/nio/charset/Charset;

    .line 69
    .line 70
    :goto_2
    ushr-long v4, v2, v9

    .line 71
    .line 72
    xor-long/2addr v2, v4

    .line 73
    long-to-int v2, v2

    .line 74
    add-int/2addr v1, v2

    .line 75
    goto/16 :goto_5

    .line 76
    .line 77
    :pswitch_2
    invoke-virtual {p0, p1, v2, v0}, Lcom/google/android/gms/internal/play_billing/y1;->s(Ljava/lang/Object;II)Z

    .line 78
    .line 79
    .line 80
    move-result v2

    .line 81
    if-eqz v2, :cond_2

    .line 82
    .line 83
    mul-int/lit8 v1, v1, 0x35

    .line 84
    .line 85
    invoke-static {v4, v5, p1}, Lcom/google/android/gms/internal/play_billing/y1;->v(JLjava/lang/Object;)I

    .line 86
    .line 87
    .line 88
    move-result v2

    .line 89
    goto :goto_1

    .line 90
    :pswitch_3
    invoke-virtual {p0, p1, v2, v0}, Lcom/google/android/gms/internal/play_billing/y1;->s(Ljava/lang/Object;II)Z

    .line 91
    .line 92
    .line 93
    move-result v2

    .line 94
    if-eqz v2, :cond_2

    .line 95
    .line 96
    mul-int/lit8 v1, v1, 0x35

    .line 97
    .line 98
    invoke-static {v4, v5, p1}, Lcom/google/android/gms/internal/play_billing/y1;->z(JLjava/lang/Object;)J

    .line 99
    .line 100
    .line 101
    move-result-wide v2

    .line 102
    sget-object v4, Lcom/google/android/gms/internal/play_billing/n1;->a:Ljava/nio/charset/Charset;

    .line 103
    .line 104
    goto :goto_2

    .line 105
    :pswitch_4
    invoke-virtual {p0, p1, v2, v0}, Lcom/google/android/gms/internal/play_billing/y1;->s(Ljava/lang/Object;II)Z

    .line 106
    .line 107
    .line 108
    move-result v2

    .line 109
    if-eqz v2, :cond_2

    .line 110
    .line 111
    mul-int/lit8 v1, v1, 0x35

    .line 112
    .line 113
    invoke-static {v4, v5, p1}, Lcom/google/android/gms/internal/play_billing/y1;->v(JLjava/lang/Object;)I

    .line 114
    .line 115
    .line 116
    move-result v2

    .line 117
    goto :goto_1

    .line 118
    :pswitch_5
    invoke-virtual {p0, p1, v2, v0}, Lcom/google/android/gms/internal/play_billing/y1;->s(Ljava/lang/Object;II)Z

    .line 119
    .line 120
    .line 121
    move-result v2

    .line 122
    if-eqz v2, :cond_2

    .line 123
    .line 124
    mul-int/lit8 v1, v1, 0x35

    .line 125
    .line 126
    invoke-static {v4, v5, p1}, Lcom/google/android/gms/internal/play_billing/y1;->v(JLjava/lang/Object;)I

    .line 127
    .line 128
    .line 129
    move-result v2

    .line 130
    goto :goto_1

    .line 131
    :pswitch_6
    invoke-virtual {p0, p1, v2, v0}, Lcom/google/android/gms/internal/play_billing/y1;->s(Ljava/lang/Object;II)Z

    .line 132
    .line 133
    .line 134
    move-result v2

    .line 135
    if-eqz v2, :cond_2

    .line 136
    .line 137
    mul-int/lit8 v1, v1, 0x35

    .line 138
    .line 139
    invoke-static {v4, v5, p1}, Lcom/google/android/gms/internal/play_billing/y1;->v(JLjava/lang/Object;)I

    .line 140
    .line 141
    .line 142
    move-result v2

    .line 143
    goto :goto_1

    .line 144
    :pswitch_7
    invoke-virtual {p0, p1, v2, v0}, Lcom/google/android/gms/internal/play_billing/y1;->s(Ljava/lang/Object;II)Z

    .line 145
    .line 146
    .line 147
    move-result v2

    .line 148
    if-eqz v2, :cond_2

    .line 149
    .line 150
    mul-int/lit8 v1, v1, 0x35

    .line 151
    .line 152
    invoke-static {v4, v5, p1}, Lcom/google/android/gms/internal/play_billing/O1;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    move-result-object v2

    .line 156
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 157
    .line 158
    .line 159
    move-result v2

    .line 160
    goto :goto_1

    .line 161
    :pswitch_8
    invoke-virtual {p0, p1, v2, v0}, Lcom/google/android/gms/internal/play_billing/y1;->s(Ljava/lang/Object;II)Z

    .line 162
    .line 163
    .line 164
    move-result v2

    .line 165
    if-eqz v2, :cond_2

    .line 166
    .line 167
    mul-int/lit8 v1, v1, 0x35

    .line 168
    .line 169
    invoke-static {v4, v5, p1}, Lcom/google/android/gms/internal/play_billing/O1;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object v2

    .line 173
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 174
    .line 175
    .line 176
    move-result v2

    .line 177
    goto :goto_1

    .line 178
    :pswitch_9
    invoke-virtual {p0, p1, v2, v0}, Lcom/google/android/gms/internal/play_billing/y1;->s(Ljava/lang/Object;II)Z

    .line 179
    .line 180
    .line 181
    move-result v2

    .line 182
    if-eqz v2, :cond_2

    .line 183
    .line 184
    mul-int/lit8 v1, v1, 0x35

    .line 185
    .line 186
    invoke-static {v4, v5, p1}, Lcom/google/android/gms/internal/play_billing/O1;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 187
    .line 188
    .line 189
    move-result-object v2

    .line 190
    check-cast v2, Ljava/lang/String;

    .line 191
    .line 192
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 193
    .line 194
    .line 195
    move-result v2

    .line 196
    goto/16 :goto_1

    .line 197
    .line 198
    :pswitch_a
    invoke-virtual {p0, p1, v2, v0}, Lcom/google/android/gms/internal/play_billing/y1;->s(Ljava/lang/Object;II)Z

    .line 199
    .line 200
    .line 201
    move-result v2

    .line 202
    if-eqz v2, :cond_2

    .line 203
    .line 204
    mul-int/lit8 v1, v1, 0x35

    .line 205
    .line 206
    invoke-static {v4, v5, p1}, Lcom/google/android/gms/internal/play_billing/O1;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 207
    .line 208
    .line 209
    move-result-object v2

    .line 210
    check-cast v2, Ljava/lang/Boolean;

    .line 211
    .line 212
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 213
    .line 214
    .line 215
    move-result v2

    .line 216
    sget-object v3, Lcom/google/android/gms/internal/play_billing/n1;->a:Ljava/nio/charset/Charset;

    .line 217
    .line 218
    if-eqz v2, :cond_0

    .line 219
    .line 220
    :goto_3
    move v6, v7

    .line 221
    :cond_0
    add-int/2addr v6, v1

    .line 222
    move v1, v6

    .line 223
    goto/16 :goto_5

    .line 224
    .line 225
    :pswitch_b
    invoke-virtual {p0, p1, v2, v0}, Lcom/google/android/gms/internal/play_billing/y1;->s(Ljava/lang/Object;II)Z

    .line 226
    .line 227
    .line 228
    move-result v2

    .line 229
    if-eqz v2, :cond_2

    .line 230
    .line 231
    mul-int/lit8 v1, v1, 0x35

    .line 232
    .line 233
    invoke-static {v4, v5, p1}, Lcom/google/android/gms/internal/play_billing/y1;->v(JLjava/lang/Object;)I

    .line 234
    .line 235
    .line 236
    move-result v2

    .line 237
    goto/16 :goto_1

    .line 238
    .line 239
    :pswitch_c
    invoke-virtual {p0, p1, v2, v0}, Lcom/google/android/gms/internal/play_billing/y1;->s(Ljava/lang/Object;II)Z

    .line 240
    .line 241
    .line 242
    move-result v2

    .line 243
    if-eqz v2, :cond_2

    .line 244
    .line 245
    mul-int/lit8 v1, v1, 0x35

    .line 246
    .line 247
    invoke-static {v4, v5, p1}, Lcom/google/android/gms/internal/play_billing/y1;->z(JLjava/lang/Object;)J

    .line 248
    .line 249
    .line 250
    move-result-wide v2

    .line 251
    sget-object v4, Lcom/google/android/gms/internal/play_billing/n1;->a:Ljava/nio/charset/Charset;

    .line 252
    .line 253
    goto/16 :goto_2

    .line 254
    .line 255
    :pswitch_d
    invoke-virtual {p0, p1, v2, v0}, Lcom/google/android/gms/internal/play_billing/y1;->s(Ljava/lang/Object;II)Z

    .line 256
    .line 257
    .line 258
    move-result v2

    .line 259
    if-eqz v2, :cond_2

    .line 260
    .line 261
    mul-int/lit8 v1, v1, 0x35

    .line 262
    .line 263
    invoke-static {v4, v5, p1}, Lcom/google/android/gms/internal/play_billing/y1;->v(JLjava/lang/Object;)I

    .line 264
    .line 265
    .line 266
    move-result v2

    .line 267
    goto/16 :goto_1

    .line 268
    .line 269
    :pswitch_e
    invoke-virtual {p0, p1, v2, v0}, Lcom/google/android/gms/internal/play_billing/y1;->s(Ljava/lang/Object;II)Z

    .line 270
    .line 271
    .line 272
    move-result v2

    .line 273
    if-eqz v2, :cond_2

    .line 274
    .line 275
    mul-int/lit8 v1, v1, 0x35

    .line 276
    .line 277
    invoke-static {v4, v5, p1}, Lcom/google/android/gms/internal/play_billing/y1;->z(JLjava/lang/Object;)J

    .line 278
    .line 279
    .line 280
    move-result-wide v2

    .line 281
    sget-object v4, Lcom/google/android/gms/internal/play_billing/n1;->a:Ljava/nio/charset/Charset;

    .line 282
    .line 283
    goto/16 :goto_2

    .line 284
    .line 285
    :pswitch_f
    invoke-virtual {p0, p1, v2, v0}, Lcom/google/android/gms/internal/play_billing/y1;->s(Ljava/lang/Object;II)Z

    .line 286
    .line 287
    .line 288
    move-result v2

    .line 289
    if-eqz v2, :cond_2

    .line 290
    .line 291
    mul-int/lit8 v1, v1, 0x35

    .line 292
    .line 293
    invoke-static {v4, v5, p1}, Lcom/google/android/gms/internal/play_billing/y1;->z(JLjava/lang/Object;)J

    .line 294
    .line 295
    .line 296
    move-result-wide v2

    .line 297
    sget-object v4, Lcom/google/android/gms/internal/play_billing/n1;->a:Ljava/nio/charset/Charset;

    .line 298
    .line 299
    goto/16 :goto_2

    .line 300
    .line 301
    :pswitch_10
    invoke-virtual {p0, p1, v2, v0}, Lcom/google/android/gms/internal/play_billing/y1;->s(Ljava/lang/Object;II)Z

    .line 302
    .line 303
    .line 304
    move-result v2

    .line 305
    if-eqz v2, :cond_2

    .line 306
    .line 307
    mul-int/lit8 v1, v1, 0x35

    .line 308
    .line 309
    invoke-static {v4, v5, p1}, Lcom/google/android/gms/internal/play_billing/O1;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 310
    .line 311
    .line 312
    move-result-object v2

    .line 313
    check-cast v2, Ljava/lang/Float;

    .line 314
    .line 315
    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    .line 316
    .line 317
    .line 318
    move-result v2

    .line 319
    invoke-static {v2}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 320
    .line 321
    .line 322
    move-result v2

    .line 323
    goto/16 :goto_1

    .line 324
    .line 325
    :pswitch_11
    invoke-virtual {p0, p1, v2, v0}, Lcom/google/android/gms/internal/play_billing/y1;->s(Ljava/lang/Object;II)Z

    .line 326
    .line 327
    .line 328
    move-result v2

    .line 329
    if-eqz v2, :cond_2

    .line 330
    .line 331
    mul-int/lit8 v1, v1, 0x35

    .line 332
    .line 333
    invoke-static {v4, v5, p1}, Lcom/google/android/gms/internal/play_billing/O1;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 334
    .line 335
    .line 336
    move-result-object v2

    .line 337
    check-cast v2, Ljava/lang/Double;

    .line 338
    .line 339
    invoke-virtual {v2}, Ljava/lang/Double;->doubleValue()D

    .line 340
    .line 341
    .line 342
    move-result-wide v2

    .line 343
    invoke-static {v2, v3}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 344
    .line 345
    .line 346
    move-result-wide v2

    .line 347
    sget-object v4, Lcom/google/android/gms/internal/play_billing/n1;->a:Ljava/nio/charset/Charset;

    .line 348
    .line 349
    goto/16 :goto_2

    .line 350
    .line 351
    :pswitch_12
    mul-int/lit8 v1, v1, 0x35

    .line 352
    .line 353
    invoke-static {v4, v5, p1}, Lcom/google/android/gms/internal/play_billing/O1;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 354
    .line 355
    .line 356
    move-result-object v2

    .line 357
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 358
    .line 359
    .line 360
    move-result v2

    .line 361
    goto/16 :goto_1

    .line 362
    .line 363
    :pswitch_13
    mul-int/lit8 v1, v1, 0x35

    .line 364
    .line 365
    invoke-static {v4, v5, p1}, Lcom/google/android/gms/internal/play_billing/O1;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 366
    .line 367
    .line 368
    move-result-object v2

    .line 369
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 370
    .line 371
    .line 372
    move-result v2

    .line 373
    goto/16 :goto_1

    .line 374
    .line 375
    :pswitch_14
    mul-int/lit8 v1, v1, 0x35

    .line 376
    .line 377
    invoke-static {v4, v5, p1}, Lcom/google/android/gms/internal/play_billing/O1;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 378
    .line 379
    .line 380
    move-result-object v2

    .line 381
    if-eqz v2, :cond_1

    .line 382
    .line 383
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 384
    .line 385
    .line 386
    move-result v8

    .line 387
    :cond_1
    :goto_4
    add-int/2addr v1, v8

    .line 388
    goto/16 :goto_5

    .line 389
    .line 390
    :pswitch_15
    mul-int/lit8 v1, v1, 0x35

    .line 391
    .line 392
    invoke-static {v4, v5, p1}, Lcom/google/android/gms/internal/play_billing/O1;->g(JLjava/lang/Object;)J

    .line 393
    .line 394
    .line 395
    move-result-wide v2

    .line 396
    sget-object v4, Lcom/google/android/gms/internal/play_billing/n1;->a:Ljava/nio/charset/Charset;

    .line 397
    .line 398
    goto/16 :goto_2

    .line 399
    .line 400
    :pswitch_16
    mul-int/lit8 v1, v1, 0x35

    .line 401
    .line 402
    invoke-static {v4, v5, p1}, Lcom/google/android/gms/internal/play_billing/O1;->f(JLjava/lang/Object;)I

    .line 403
    .line 404
    .line 405
    move-result v2

    .line 406
    goto/16 :goto_1

    .line 407
    .line 408
    :pswitch_17
    mul-int/lit8 v1, v1, 0x35

    .line 409
    .line 410
    invoke-static {v4, v5, p1}, Lcom/google/android/gms/internal/play_billing/O1;->g(JLjava/lang/Object;)J

    .line 411
    .line 412
    .line 413
    move-result-wide v2

    .line 414
    sget-object v4, Lcom/google/android/gms/internal/play_billing/n1;->a:Ljava/nio/charset/Charset;

    .line 415
    .line 416
    goto/16 :goto_2

    .line 417
    .line 418
    :pswitch_18
    mul-int/lit8 v1, v1, 0x35

    .line 419
    .line 420
    invoke-static {v4, v5, p1}, Lcom/google/android/gms/internal/play_billing/O1;->f(JLjava/lang/Object;)I

    .line 421
    .line 422
    .line 423
    move-result v2

    .line 424
    goto/16 :goto_1

    .line 425
    .line 426
    :pswitch_19
    mul-int/lit8 v1, v1, 0x35

    .line 427
    .line 428
    invoke-static {v4, v5, p1}, Lcom/google/android/gms/internal/play_billing/O1;->f(JLjava/lang/Object;)I

    .line 429
    .line 430
    .line 431
    move-result v2

    .line 432
    goto/16 :goto_1

    .line 433
    .line 434
    :pswitch_1a
    mul-int/lit8 v1, v1, 0x35

    .line 435
    .line 436
    invoke-static {v4, v5, p1}, Lcom/google/android/gms/internal/play_billing/O1;->f(JLjava/lang/Object;)I

    .line 437
    .line 438
    .line 439
    move-result v2

    .line 440
    goto/16 :goto_1

    .line 441
    .line 442
    :pswitch_1b
    mul-int/lit8 v1, v1, 0x35

    .line 443
    .line 444
    invoke-static {v4, v5, p1}, Lcom/google/android/gms/internal/play_billing/O1;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 445
    .line 446
    .line 447
    move-result-object v2

    .line 448
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 449
    .line 450
    .line 451
    move-result v2

    .line 452
    goto/16 :goto_1

    .line 453
    .line 454
    :pswitch_1c
    mul-int/lit8 v1, v1, 0x35

    .line 455
    .line 456
    invoke-static {v4, v5, p1}, Lcom/google/android/gms/internal/play_billing/O1;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 457
    .line 458
    .line 459
    move-result-object v2

    .line 460
    if-eqz v2, :cond_1

    .line 461
    .line 462
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 463
    .line 464
    .line 465
    move-result v8

    .line 466
    goto :goto_4

    .line 467
    :pswitch_1d
    mul-int/lit8 v1, v1, 0x35

    .line 468
    .line 469
    invoke-static {v4, v5, p1}, Lcom/google/android/gms/internal/play_billing/O1;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 470
    .line 471
    .line 472
    move-result-object v2

    .line 473
    check-cast v2, Ljava/lang/String;

    .line 474
    .line 475
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 476
    .line 477
    .line 478
    move-result v2

    .line 479
    goto/16 :goto_1

    .line 480
    .line 481
    :pswitch_1e
    mul-int/lit8 v1, v1, 0x35

    .line 482
    .line 483
    sget-object v2, Lcom/google/android/gms/internal/play_billing/O1;->c:Lcom/google/android/gms/internal/play_billing/N1;

    .line 484
    .line 485
    invoke-virtual {v2, v4, v5, p1}, Lcom/google/android/gms/internal/play_billing/N1;->g(JLjava/lang/Object;)Z

    .line 486
    .line 487
    .line 488
    move-result v2

    .line 489
    sget-object v3, Lcom/google/android/gms/internal/play_billing/n1;->a:Ljava/nio/charset/Charset;

    .line 490
    .line 491
    if-eqz v2, :cond_0

    .line 492
    .line 493
    goto/16 :goto_3

    .line 494
    .line 495
    :pswitch_1f
    mul-int/lit8 v1, v1, 0x35

    .line 496
    .line 497
    invoke-static {v4, v5, p1}, Lcom/google/android/gms/internal/play_billing/O1;->f(JLjava/lang/Object;)I

    .line 498
    .line 499
    .line 500
    move-result v2

    .line 501
    goto/16 :goto_1

    .line 502
    .line 503
    :pswitch_20
    mul-int/lit8 v1, v1, 0x35

    .line 504
    .line 505
    invoke-static {v4, v5, p1}, Lcom/google/android/gms/internal/play_billing/O1;->g(JLjava/lang/Object;)J

    .line 506
    .line 507
    .line 508
    move-result-wide v2

    .line 509
    sget-object v4, Lcom/google/android/gms/internal/play_billing/n1;->a:Ljava/nio/charset/Charset;

    .line 510
    .line 511
    goto/16 :goto_2

    .line 512
    .line 513
    :pswitch_21
    mul-int/lit8 v1, v1, 0x35

    .line 514
    .line 515
    invoke-static {v4, v5, p1}, Lcom/google/android/gms/internal/play_billing/O1;->f(JLjava/lang/Object;)I

    .line 516
    .line 517
    .line 518
    move-result v2

    .line 519
    goto/16 :goto_1

    .line 520
    .line 521
    :pswitch_22
    mul-int/lit8 v1, v1, 0x35

    .line 522
    .line 523
    invoke-static {v4, v5, p1}, Lcom/google/android/gms/internal/play_billing/O1;->g(JLjava/lang/Object;)J

    .line 524
    .line 525
    .line 526
    move-result-wide v2

    .line 527
    sget-object v4, Lcom/google/android/gms/internal/play_billing/n1;->a:Ljava/nio/charset/Charset;

    .line 528
    .line 529
    goto/16 :goto_2

    .line 530
    .line 531
    :pswitch_23
    mul-int/lit8 v1, v1, 0x35

    .line 532
    .line 533
    invoke-static {v4, v5, p1}, Lcom/google/android/gms/internal/play_billing/O1;->g(JLjava/lang/Object;)J

    .line 534
    .line 535
    .line 536
    move-result-wide v2

    .line 537
    sget-object v4, Lcom/google/android/gms/internal/play_billing/n1;->a:Ljava/nio/charset/Charset;

    .line 538
    .line 539
    goto/16 :goto_2

    .line 540
    .line 541
    :pswitch_24
    mul-int/lit8 v1, v1, 0x35

    .line 542
    .line 543
    sget-object v2, Lcom/google/android/gms/internal/play_billing/O1;->c:Lcom/google/android/gms/internal/play_billing/N1;

    .line 544
    .line 545
    invoke-virtual {v2, v4, v5, p1}, Lcom/google/android/gms/internal/play_billing/N1;->b(JLjava/lang/Object;)F

    .line 546
    .line 547
    .line 548
    move-result v2

    .line 549
    invoke-static {v2}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 550
    .line 551
    .line 552
    move-result v2

    .line 553
    goto/16 :goto_1

    .line 554
    .line 555
    :pswitch_25
    mul-int/lit8 v1, v1, 0x35

    .line 556
    .line 557
    sget-object v2, Lcom/google/android/gms/internal/play_billing/O1;->c:Lcom/google/android/gms/internal/play_billing/N1;

    .line 558
    .line 559
    invoke-virtual {v2, v4, v5, p1}, Lcom/google/android/gms/internal/play_billing/N1;->a(JLjava/lang/Object;)D

    .line 560
    .line 561
    .line 562
    move-result-wide v2

    .line 563
    invoke-static {v2, v3}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 564
    .line 565
    .line 566
    move-result-wide v2

    .line 567
    sget-object v4, Lcom/google/android/gms/internal/play_billing/n1;->a:Ljava/nio/charset/Charset;

    .line 568
    .line 569
    goto/16 :goto_2

    .line 570
    .line 571
    :cond_2
    :goto_5
    add-int/lit8 v0, v0, 0x3

    .line 572
    .line 573
    goto/16 :goto_0

    .line 574
    .line 575
    :cond_3
    mul-int/lit8 v1, v1, 0x35

    .line 576
    .line 577
    iget-object p1, p1, Lcom/google/android/gms/internal/play_billing/i1;->zzc:Lcom/google/android/gms/internal/play_billing/J1;

    .line 578
    .line 579
    invoke-virtual {p1}, Lcom/google/android/gms/internal/play_billing/J1;->hashCode()I

    .line 580
    .line 581
    .line 582
    move-result p1

    .line 583
    add-int/2addr p1, v1

    .line 584
    return p1

    .line 585
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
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

.method public final i()Lcom/google/android/gms/internal/play_billing/i1;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/play_billing/y1;->e:Lcom/google/android/gms/internal/play_billing/U0;

    .line 2
    .line 3
    check-cast v0, Lcom/google/android/gms/internal/play_billing/i1;

    .line 4
    .line 5
    const/4 v1, 0x4

    .line 6
    invoke-virtual {v0, v1}, Lcom/google/android/gms/internal/play_billing/i1;->d(I)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Lcom/google/android/gms/internal/play_billing/i1;

    .line 11
    .line 12
    return-object v0
.end method

.method public final j(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 5

    .line 1
    invoke-virtual {p0, p2, p3}, Lcom/google/android/gms/internal/play_billing/y1;->p(ILjava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual {p0, p2}, Lcom/google/android/gms/internal/play_billing/y1;->y(I)I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const v1, 0xfffff

    .line 13
    .line 14
    .line 15
    and-int/2addr v0, v1

    .line 16
    sget-object v1, Lcom/google/android/gms/internal/play_billing/y1;->k:Lsun/misc/Unsafe;

    .line 17
    .line 18
    int-to-long v2, v0

    .line 19
    invoke-virtual {v1, p3, v2, v3}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    if-eqz v0, :cond_4

    .line 24
    .line 25
    invoke-virtual {p0, p2}, Lcom/google/android/gms/internal/play_billing/y1;->B(I)Lcom/google/android/gms/internal/play_billing/F1;

    .line 26
    .line 27
    .line 28
    move-result-object p3

    .line 29
    invoke-virtual {p0, p2, p1}, Lcom/google/android/gms/internal/play_billing/y1;->p(ILjava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v4

    .line 33
    if-nez v4, :cond_2

    .line 34
    .line 35
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/y1;->r(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v4

    .line 39
    if-nez v4, :cond_1

    .line 40
    .line 41
    invoke-virtual {v1, p1, v2, v3, v0}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    invoke-interface {p3}, Lcom/google/android/gms/internal/play_billing/F1;->i()Lcom/google/android/gms/internal/play_billing/i1;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    invoke-interface {p3, v4, v0}, Lcom/google/android/gms/internal/play_billing/F1;->f(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v1, p1, v2, v3, v4}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    :goto_0
    invoke-virtual {p0, p2, p1}, Lcom/google/android/gms/internal/play_billing/y1;->l(ILjava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    return-void

    .line 59
    :cond_2
    invoke-virtual {v1, p1, v2, v3}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    invoke-static {p2}, Lcom/google/android/gms/internal/play_billing/y1;->r(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v4

    .line 67
    if-nez v4, :cond_3

    .line 68
    .line 69
    invoke-interface {p3}, Lcom/google/android/gms/internal/play_billing/F1;->i()Lcom/google/android/gms/internal/play_billing/i1;

    .line 70
    .line 71
    .line 72
    move-result-object v4

    .line 73
    invoke-interface {p3, v4, p2}, Lcom/google/android/gms/internal/play_billing/F1;->f(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v1, p1, v2, v3, v4}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    move-object p2, v4

    .line 80
    :cond_3
    invoke-interface {p3, p2, v0}, Lcom/google/android/gms/internal/play_billing/F1;->f(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    return-void

    .line 84
    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 85
    .line 86
    iget-object v0, p0, Lcom/google/android/gms/internal/play_billing/y1;->a:[I

    .line 87
    .line 88
    aget p2, v0, p2

    .line 89
    .line 90
    invoke-virtual {p3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object p3

    .line 94
    new-instance v0, Ljava/lang/StringBuilder;

    .line 95
    .line 96
    const-string v1, "Source subfield "

    .line 97
    .line 98
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    const-string p2, " is present but null: "

    .line 105
    .line 106
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object p2

    .line 116
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    throw p1
.end method

.method public final k(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/play_billing/y1;->a:[I

    .line 2
    .line 3
    aget v1, v0, p2

    .line 4
    .line 5
    invoke-virtual {p0, p3, v1, p2}, Lcom/google/android/gms/internal/play_billing/y1;->s(Ljava/lang/Object;II)Z

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-nez v2, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-virtual {p0, p2}, Lcom/google/android/gms/internal/play_billing/y1;->y(I)I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    const v3, 0xfffff

    .line 17
    .line 18
    .line 19
    and-int/2addr v2, v3

    .line 20
    sget-object v4, Lcom/google/android/gms/internal/play_billing/y1;->k:Lsun/misc/Unsafe;

    .line 21
    .line 22
    int-to-long v5, v2

    .line 23
    invoke-virtual {v4, p3, v5, v6}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    if-eqz v2, :cond_4

    .line 28
    .line 29
    invoke-virtual {p0, p2}, Lcom/google/android/gms/internal/play_billing/y1;->B(I)Lcom/google/android/gms/internal/play_billing/F1;

    .line 30
    .line 31
    .line 32
    move-result-object p3

    .line 33
    invoke-virtual {p0, p1, v1, p2}, Lcom/google/android/gms/internal/play_billing/y1;->s(Ljava/lang/Object;II)Z

    .line 34
    .line 35
    .line 36
    move-result v7

    .line 37
    if-nez v7, :cond_2

    .line 38
    .line 39
    invoke-static {v2}, Lcom/google/android/gms/internal/play_billing/y1;->r(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v7

    .line 43
    if-nez v7, :cond_1

    .line 44
    .line 45
    invoke-virtual {v4, p1, v5, v6, v2}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_1
    invoke-interface {p3}, Lcom/google/android/gms/internal/play_billing/F1;->i()Lcom/google/android/gms/internal/play_billing/i1;

    .line 50
    .line 51
    .line 52
    move-result-object v7

    .line 53
    invoke-interface {p3, v7, v2}, Lcom/google/android/gms/internal/play_billing/F1;->f(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v4, p1, v5, v6, v7}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    :goto_0
    add-int/lit8 p2, p2, 0x2

    .line 60
    .line 61
    aget p2, v0, p2

    .line 62
    .line 63
    and-int/2addr p2, v3

    .line 64
    int-to-long p2, p2

    .line 65
    invoke-static {v1, p2, p3, p1}, Lcom/google/android/gms/internal/play_billing/O1;->n(IJLjava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :cond_2
    invoke-virtual {v4, p1, v5, v6}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object p2

    .line 73
    invoke-static {p2}, Lcom/google/android/gms/internal/play_billing/y1;->r(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    if-nez v0, :cond_3

    .line 78
    .line 79
    invoke-interface {p3}, Lcom/google/android/gms/internal/play_billing/F1;->i()Lcom/google/android/gms/internal/play_billing/i1;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-interface {p3, v0, p2}, Lcom/google/android/gms/internal/play_billing/F1;->f(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v4, p1, v5, v6, v0}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    move-object p2, v0

    .line 90
    :cond_3
    invoke-interface {p3, p2, v2}, Lcom/google/android/gms/internal/play_billing/F1;->f(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    return-void

    .line 94
    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 95
    .line 96
    aget p2, v0, p2

    .line 97
    .line 98
    invoke-virtual {p3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object p3

    .line 102
    new-instance v0, Ljava/lang/StringBuilder;

    .line 103
    .line 104
    const-string v1, "Source subfield "

    .line 105
    .line 106
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    const-string p2, " is present but null: "

    .line 113
    .line 114
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object p2

    .line 124
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    throw p1
.end method

.method public final l(ILjava/lang/Object;)V
    .locals 4

    .line 1
    add-int/lit8 p1, p1, 0x2

    .line 2
    .line 3
    iget-object v0, p0, Lcom/google/android/gms/internal/play_billing/y1;->a:[I

    .line 4
    .line 5
    aget p1, v0, p1

    .line 6
    .line 7
    const v0, 0xfffff

    .line 8
    .line 9
    .line 10
    and-int/2addr v0, p1

    .line 11
    int-to-long v0, v0

    .line 12
    const-wide/32 v2, 0xfffff

    .line 13
    .line 14
    .line 15
    cmp-long v2, v0, v2

    .line 16
    .line 17
    if-nez v2, :cond_0

    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    ushr-int/lit8 p1, p1, 0x14

    .line 21
    .line 22
    invoke-static {v0, v1, p2}, Lcom/google/android/gms/internal/play_billing/O1;->f(JLjava/lang/Object;)I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    const/4 v3, 0x1

    .line 27
    shl-int p1, v3, p1

    .line 28
    .line 29
    or-int/2addr p1, v2

    .line 30
    invoke-static {p1, v0, v1, p2}, Lcom/google/android/gms/internal/play_billing/O1;->n(IJLjava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public final m(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 3

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/play_billing/y1;->k:Lsun/misc/Unsafe;

    .line 2
    .line 3
    invoke-virtual {p0, p2}, Lcom/google/android/gms/internal/play_billing/y1;->y(I)I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const v2, 0xfffff

    .line 8
    .line 9
    .line 10
    and-int/2addr v1, v2

    .line 11
    int-to-long v1, v1

    .line 12
    invoke-virtual {v0, p1, v1, v2, p3}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, p2, p1}, Lcom/google/android/gms/internal/play_billing/y1;->l(ILjava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final n(Ljava/lang/Object;IILjava/lang/Object;)V
    .locals 5

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/play_billing/y1;->k:Lsun/misc/Unsafe;

    .line 2
    .line 3
    invoke-virtual {p0, p3}, Lcom/google/android/gms/internal/play_billing/y1;->y(I)I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const v2, 0xfffff

    .line 8
    .line 9
    .line 10
    and-int/2addr v1, v2

    .line 11
    int-to-long v3, v1

    .line 12
    invoke-virtual {v0, p1, v3, v4, p4}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    add-int/lit8 p3, p3, 0x2

    .line 16
    .line 17
    iget-object p4, p0, Lcom/google/android/gms/internal/play_billing/y1;->a:[I

    .line 18
    .line 19
    aget p3, p4, p3

    .line 20
    .line 21
    and-int/2addr p3, v2

    .line 22
    int-to-long p3, p3

    .line 23
    invoke-static {p2, p3, p4, p1}, Lcom/google/android/gms/internal/play_billing/O1;->n(IJLjava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final o(Lcom/google/android/gms/internal/play_billing/i1;Ljava/lang/Object;I)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p3, p1}, Lcom/google/android/gms/internal/play_billing/y1;->p(ILjava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    invoke-virtual {p0, p3, p2}, Lcom/google/android/gms/internal/play_billing/y1;->p(ILjava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    if-ne p1, p2, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    return p1

    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    return p1
.end method

.method public final p(ILjava/lang/Object;)Z
    .locals 7

    .line 1
    add-int/lit8 v0, p1, 0x2

    .line 2
    .line 3
    iget-object v1, p0, Lcom/google/android/gms/internal/play_billing/y1;->a:[I

    .line 4
    .line 5
    aget v0, v1, v0

    .line 6
    .line 7
    const v1, 0xfffff

    .line 8
    .line 9
    .line 10
    and-int v2, v0, v1

    .line 11
    .line 12
    int-to-long v2, v2

    .line 13
    const-wide/32 v4, 0xfffff

    .line 14
    .line 15
    .line 16
    cmp-long v4, v2, v4

    .line 17
    .line 18
    const/4 v5, 0x0

    .line 19
    const/4 v6, 0x1

    .line 20
    if-nez v4, :cond_14

    .line 21
    .line 22
    invoke-virtual {p0, p1}, Lcom/google/android/gms/internal/play_billing/y1;->y(I)I

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    and-int v0, p1, v1

    .line 27
    .line 28
    invoke-static {p1}, Lcom/google/android/gms/internal/play_billing/y1;->x(I)I

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    int-to-long v0, v0

    .line 33
    const-wide/16 v2, 0x0

    .line 34
    .line 35
    packed-switch p1, :pswitch_data_0

    .line 36
    .line 37
    .line 38
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 39
    .line 40
    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 41
    .line 42
    .line 43
    throw p1

    .line 44
    :pswitch_0
    invoke-static {v0, v1, p2}, Lcom/google/android/gms/internal/play_billing/O1;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    if-eqz p1, :cond_0

    .line 49
    .line 50
    return v6

    .line 51
    :cond_0
    return v5

    .line 52
    :pswitch_1
    invoke-static {v0, v1, p2}, Lcom/google/android/gms/internal/play_billing/O1;->g(JLjava/lang/Object;)J

    .line 53
    .line 54
    .line 55
    move-result-wide p1

    .line 56
    cmp-long p1, p1, v2

    .line 57
    .line 58
    if-eqz p1, :cond_1

    .line 59
    .line 60
    return v6

    .line 61
    :cond_1
    return v5

    .line 62
    :pswitch_2
    invoke-static {v0, v1, p2}, Lcom/google/android/gms/internal/play_billing/O1;->f(JLjava/lang/Object;)I

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    if-eqz p1, :cond_2

    .line 67
    .line 68
    return v6

    .line 69
    :cond_2
    return v5

    .line 70
    :pswitch_3
    invoke-static {v0, v1, p2}, Lcom/google/android/gms/internal/play_billing/O1;->g(JLjava/lang/Object;)J

    .line 71
    .line 72
    .line 73
    move-result-wide p1

    .line 74
    cmp-long p1, p1, v2

    .line 75
    .line 76
    if-eqz p1, :cond_3

    .line 77
    .line 78
    return v6

    .line 79
    :cond_3
    return v5

    .line 80
    :pswitch_4
    invoke-static {v0, v1, p2}, Lcom/google/android/gms/internal/play_billing/O1;->f(JLjava/lang/Object;)I

    .line 81
    .line 82
    .line 83
    move-result p1

    .line 84
    if-eqz p1, :cond_4

    .line 85
    .line 86
    return v6

    .line 87
    :cond_4
    return v5

    .line 88
    :pswitch_5
    invoke-static {v0, v1, p2}, Lcom/google/android/gms/internal/play_billing/O1;->f(JLjava/lang/Object;)I

    .line 89
    .line 90
    .line 91
    move-result p1

    .line 92
    if-eqz p1, :cond_5

    .line 93
    .line 94
    return v6

    .line 95
    :cond_5
    return v5

    .line 96
    :pswitch_6
    invoke-static {v0, v1, p2}, Lcom/google/android/gms/internal/play_billing/O1;->f(JLjava/lang/Object;)I

    .line 97
    .line 98
    .line 99
    move-result p1

    .line 100
    if-eqz p1, :cond_6

    .line 101
    .line 102
    return v6

    .line 103
    :cond_6
    return v5

    .line 104
    :pswitch_7
    sget-object p1, Lcom/google/android/gms/internal/play_billing/a1;->h:Lcom/google/android/gms/internal/play_billing/a1;

    .line 105
    .line 106
    invoke-static {v0, v1, p2}, Lcom/google/android/gms/internal/play_billing/O1;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object p2

    .line 110
    invoke-virtual {p1, p2}, Lcom/google/android/gms/internal/play_billing/a1;->equals(Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    move-result p1

    .line 114
    if-nez p1, :cond_7

    .line 115
    .line 116
    return v6

    .line 117
    :cond_7
    return v5

    .line 118
    :pswitch_8
    invoke-static {v0, v1, p2}, Lcom/google/android/gms/internal/play_billing/O1;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    if-eqz p1, :cond_8

    .line 123
    .line 124
    return v6

    .line 125
    :cond_8
    return v5

    .line 126
    :pswitch_9
    invoke-static {v0, v1, p2}, Lcom/google/android/gms/internal/play_billing/O1;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    instance-of p2, p1, Ljava/lang/String;

    .line 131
    .line 132
    if-eqz p2, :cond_a

    .line 133
    .line 134
    check-cast p1, Ljava/lang/String;

    .line 135
    .line 136
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 137
    .line 138
    .line 139
    move-result p1

    .line 140
    if-nez p1, :cond_9

    .line 141
    .line 142
    return v6

    .line 143
    :cond_9
    return v5

    .line 144
    :cond_a
    instance-of p2, p1, Lcom/google/android/gms/internal/play_billing/a1;

    .line 145
    .line 146
    if-eqz p2, :cond_c

    .line 147
    .line 148
    sget-object p2, Lcom/google/android/gms/internal/play_billing/a1;->h:Lcom/google/android/gms/internal/play_billing/a1;

    .line 149
    .line 150
    invoke-virtual {p2, p1}, Lcom/google/android/gms/internal/play_billing/a1;->equals(Ljava/lang/Object;)Z

    .line 151
    .line 152
    .line 153
    move-result p1

    .line 154
    if-nez p1, :cond_b

    .line 155
    .line 156
    return v6

    .line 157
    :cond_b
    return v5

    .line 158
    :cond_c
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 159
    .line 160
    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 161
    .line 162
    .line 163
    throw p1

    .line 164
    :pswitch_a
    sget-object p1, Lcom/google/android/gms/internal/play_billing/O1;->c:Lcom/google/android/gms/internal/play_billing/N1;

    .line 165
    .line 166
    invoke-virtual {p1, v0, v1, p2}, Lcom/google/android/gms/internal/play_billing/N1;->g(JLjava/lang/Object;)Z

    .line 167
    .line 168
    .line 169
    move-result p1

    .line 170
    return p1

    .line 171
    :pswitch_b
    invoke-static {v0, v1, p2}, Lcom/google/android/gms/internal/play_billing/O1;->f(JLjava/lang/Object;)I

    .line 172
    .line 173
    .line 174
    move-result p1

    .line 175
    if-eqz p1, :cond_d

    .line 176
    .line 177
    return v6

    .line 178
    :cond_d
    return v5

    .line 179
    :pswitch_c
    invoke-static {v0, v1, p2}, Lcom/google/android/gms/internal/play_billing/O1;->g(JLjava/lang/Object;)J

    .line 180
    .line 181
    .line 182
    move-result-wide p1

    .line 183
    cmp-long p1, p1, v2

    .line 184
    .line 185
    if-eqz p1, :cond_e

    .line 186
    .line 187
    return v6

    .line 188
    :cond_e
    return v5

    .line 189
    :pswitch_d
    invoke-static {v0, v1, p2}, Lcom/google/android/gms/internal/play_billing/O1;->f(JLjava/lang/Object;)I

    .line 190
    .line 191
    .line 192
    move-result p1

    .line 193
    if-eqz p1, :cond_f

    .line 194
    .line 195
    return v6

    .line 196
    :cond_f
    return v5

    .line 197
    :pswitch_e
    invoke-static {v0, v1, p2}, Lcom/google/android/gms/internal/play_billing/O1;->g(JLjava/lang/Object;)J

    .line 198
    .line 199
    .line 200
    move-result-wide p1

    .line 201
    cmp-long p1, p1, v2

    .line 202
    .line 203
    if-eqz p1, :cond_10

    .line 204
    .line 205
    return v6

    .line 206
    :cond_10
    return v5

    .line 207
    :pswitch_f
    invoke-static {v0, v1, p2}, Lcom/google/android/gms/internal/play_billing/O1;->g(JLjava/lang/Object;)J

    .line 208
    .line 209
    .line 210
    move-result-wide p1

    .line 211
    cmp-long p1, p1, v2

    .line 212
    .line 213
    if-eqz p1, :cond_11

    .line 214
    .line 215
    return v6

    .line 216
    :cond_11
    return v5

    .line 217
    :pswitch_10
    sget-object p1, Lcom/google/android/gms/internal/play_billing/O1;->c:Lcom/google/android/gms/internal/play_billing/N1;

    .line 218
    .line 219
    invoke-virtual {p1, v0, v1, p2}, Lcom/google/android/gms/internal/play_billing/N1;->b(JLjava/lang/Object;)F

    .line 220
    .line 221
    .line 222
    move-result p1

    .line 223
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 224
    .line 225
    .line 226
    move-result p1

    .line 227
    if-eqz p1, :cond_12

    .line 228
    .line 229
    return v6

    .line 230
    :cond_12
    return v5

    .line 231
    :pswitch_11
    sget-object p1, Lcom/google/android/gms/internal/play_billing/O1;->c:Lcom/google/android/gms/internal/play_billing/N1;

    .line 232
    .line 233
    invoke-virtual {p1, v0, v1, p2}, Lcom/google/android/gms/internal/play_billing/N1;->a(JLjava/lang/Object;)D

    .line 234
    .line 235
    .line 236
    move-result-wide p1

    .line 237
    invoke-static {p1, p2}, Ljava/lang/Double;->doubleToRawLongBits(D)J

    .line 238
    .line 239
    .line 240
    move-result-wide p1

    .line 241
    cmp-long p1, p1, v2

    .line 242
    .line 243
    if-eqz p1, :cond_13

    .line 244
    .line 245
    return v6

    .line 246
    :cond_13
    return v5

    .line 247
    :cond_14
    ushr-int/lit8 p1, v0, 0x14

    .line 248
    .line 249
    shl-int p1, v6, p1

    .line 250
    .line 251
    invoke-static {v2, v3, p2}, Lcom/google/android/gms/internal/play_billing/O1;->f(JLjava/lang/Object;)I

    .line 252
    .line 253
    .line 254
    move-result p2

    .line 255
    and-int/2addr p1, p2

    .line 256
    if-eqz p1, :cond_15

    .line 257
    .line 258
    return v6

    .line 259
    :cond_15
    return v5

    .line 260
    nop

    .line 261
    :pswitch_data_0
    .packed-switch 0x0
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

.method public final q(Ljava/lang/Object;IIII)Z
    .locals 1

    .line 1
    const v0, 0xfffff

    .line 2
    .line 3
    .line 4
    if-ne p3, v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0, p2, p1}, Lcom/google/android/gms/internal/play_billing/y1;->p(ILjava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    return p1

    .line 11
    :cond_0
    and-int p1, p4, p5

    .line 12
    .line 13
    if-eqz p1, :cond_1

    .line 14
    .line 15
    const/4 p1, 0x1

    .line 16
    return p1

    .line 17
    :cond_1
    const/4 p1, 0x0

    .line 18
    return p1
.end method

.method public final s(Ljava/lang/Object;II)Z
    .locals 2

    .line 1
    add-int/lit8 p3, p3, 0x2

    .line 2
    .line 3
    iget-object v0, p0, Lcom/google/android/gms/internal/play_billing/y1;->a:[I

    .line 4
    .line 5
    aget p3, v0, p3

    .line 6
    .line 7
    const v0, 0xfffff

    .line 8
    .line 9
    .line 10
    and-int/2addr p3, v0

    .line 11
    int-to-long v0, p3

    .line 12
    invoke-static {v0, v1, p1}, Lcom/google/android/gms/internal/play_billing/O1;->f(JLjava/lang/Object;)I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    if-ne p1, p2, :cond_0

    .line 17
    .line 18
    const/4 p1, 0x1

    .line 19
    return p1

    .line 20
    :cond_0
    const/4 p1, 0x0

    .line 21
    return p1
.end method

.method public final t(Ljava/lang/Object;[BIIILcom/google/android/gms/internal/play_billing/X0;)I
    .locals 49

    move-object/from16 v0, p0

    move-object/from16 v7, p1

    move-object/from16 v15, p2

    move/from16 v5, p4

    move/from16 v6, p5

    move-object/from16 v3, p6

    const/4 v2, 0x3

    const/4 v14, 0x1

    .line 1
    invoke-static/range {p1 .. p1}, Lcom/google/android/gms/internal/play_billing/y1;->r(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_88

    .line 2
    sget-object v13, Lcom/google/android/gms/internal/play_billing/y1;->k:Lsun/misc/Unsafe;

    move/from16 v8, p3

    const/4 v9, -0x1

    const/4 v10, 0x0

    const v16, 0xfffff

    const/16 v17, 0x0

    const/16 v18, 0x0

    :goto_0
    iget-object v1, v0, Lcom/google/android/gms/internal/play_billing/y1;->a:[I

    iget-object v11, v0, Lcom/google/android/gms/internal/play_billing/y1;->b:[Ljava/lang/Object;

    const/16 v21, 0x0

    if-ge v8, v5, :cond_80

    add-int/lit8 v4, v8, 0x1

    .line 3
    aget-byte v8, v15, v8

    if-gez v8, :cond_0

    .line 4
    invoke-static {v8, v15, v4, v3}, Lcom/google/android/gms/internal/play_billing/f1;->O(I[BILcom/google/android/gms/internal/play_billing/X0;)I

    move-result v4

    iget v8, v3, Lcom/google/android/gms/internal/play_billing/X0;->a:I

    :cond_0
    ushr-int/lit8 v14, v8, 0x3

    iget v12, v0, Lcom/google/android/gms/internal/play_billing/y1;->d:I

    iget v5, v0, Lcom/google/android/gms/internal/play_billing/y1;->c:I

    if-le v14, v9, :cond_2

    div-int/2addr v10, v2

    if-lt v14, v5, :cond_1

    if-gt v14, v12, :cond_1

    .line 5
    invoke-virtual {v0, v14, v10}, Lcom/google/android/gms/internal/play_billing/y1;->w(II)I

    move-result v5

    goto :goto_1

    :cond_1
    const/4 v5, -0x1

    :goto_1
    move v12, v5

    const/4 v5, 0x0

    goto :goto_2

    :cond_2
    if-lt v14, v5, :cond_3

    if-gt v14, v12, :cond_3

    const/4 v5, 0x0

    .line 6
    invoke-virtual {v0, v14, v5}, Lcom/google/android/gms/internal/play_billing/y1;->w(II)I

    move-result v9

    move v12, v9

    goto :goto_2

    :cond_3
    const/4 v5, 0x0

    const/4 v12, -0x1

    .line 7
    :goto_2
    sget-object v10, Lcom/google/android/gms/internal/play_billing/J1;->f:Lcom/google/android/gms/internal/play_billing/J1;

    const/4 v9, -0x1

    if-ne v12, v9, :cond_4

    move-object/from16 v20, v1

    move/from16 v24, v5

    move/from16 v22, v9

    move-object/from16 v45, v10

    move-object/from16 v23, v11

    move-object/from16 v38, v13

    move/from16 v19, v16

    const/4 v9, 0x1

    move/from16 v16, v2

    move-object v13, v3

    move/from16 v10, v24

    move v11, v6

    move v3, v14

    goto/16 :goto_4d

    :cond_4
    and-int/lit8 v5, v8, 0x7

    const/16 v18, 0x1

    add-int/lit8 v22, v12, 0x1

    .line 8
    aget v9, v1, v22

    invoke-static {v9}, Lcom/google/android/gms/internal/play_billing/y1;->x(I)I

    move-result v2

    const v20, 0xfffff

    and-int v6, v9, v20

    move-object/from16 v25, v10

    move-object/from16 p3, v11

    int-to-long v10, v6

    const/high16 v26, 0x20000000

    const-wide/16 v27, 0x0

    const-string v6, "Protocol message had invalid UTF-8."

    move/from16 v31, v8

    const-string v8, ""

    move-object/from16 v32, v6

    const-string v6, "CodedInputStream encountered an embedded string or message which claimed to have negative size."

    move-object/from16 v33, v6

    const/16 v6, 0x11

    if-gt v2, v6, :cond_22

    const/4 v6, 0x2

    add-int/lit8 v19, v12, 0x2

    .line 9
    aget v19, v1, v19

    ushr-int/lit8 v29, v19, 0x14

    const/16 v23, 0x1

    shl-int v29, v23, v29

    move-object/from16 v20, v1

    const v6, 0xfffff

    and-int v1, v19, v6

    move-object/from16 v19, v8

    move/from16 v8, v16

    move/from16 v16, v9

    if-eq v1, v8, :cond_7

    if-eq v8, v6, :cond_5

    int-to-long v8, v8

    move/from16 v6, v17

    .line 10
    invoke-virtual {v13, v7, v8, v9, v6}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    const v9, 0xfffff

    goto :goto_3

    :cond_5
    move v9, v6

    :goto_3
    if-ne v1, v9, :cond_6

    move-wide/from16 v34, v10

    const/4 v6, 0x0

    goto :goto_4

    :cond_6
    move-wide/from16 v34, v10

    int-to-long v9, v1

    .line 11
    invoke-virtual {v13, v7, v9, v10}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    move-result v6

    :goto_4
    move/from16 v17, v1

    goto :goto_5

    :cond_7
    move-wide/from16 v34, v10

    move/from16 v6, v17

    move/from16 v17, v8

    :goto_5
    packed-switch v2, :pswitch_data_0

    const/4 v2, 0x3

    if-ne v5, v2, :cond_8

    or-int v1, v6, v29

    .line 12
    invoke-virtual {v0, v12, v7}, Lcom/google/android/gms/internal/play_billing/y1;->C(ILjava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    shl-int/lit8 v6, v14, 0x3

    or-int/lit8 v6, v6, 0x4

    .line 13
    invoke-virtual {v0, v12}, Lcom/google/android/gms/internal/play_billing/y1;->B(I)Lcom/google/android/gms/internal/play_billing/F1;

    move-result-object v9

    move/from16 v10, v31

    move-object v8, v5

    const v11, 0xfffff

    const/16 v16, -0x1

    move/from16 v36, v10

    move-object/from16 v10, p2

    move v11, v4

    move v2, v12

    const/4 v4, 0x0

    move/from16 v12, p4

    move-object/from16 v24, v13

    move v13, v6

    move v6, v14

    move-object/from16 v14, p6

    .line 14
    invoke-static/range {v8 .. v14}, Lcom/google/android/gms/internal/play_billing/f1;->R(Ljava/lang/Object;Lcom/google/android/gms/internal/play_billing/F1;[BIIILcom/google/android/gms/internal/play_billing/X0;)I

    move-result v8

    .line 15
    invoke-virtual {v0, v7, v2, v5}, Lcom/google/android/gms/internal/play_billing/y1;->m(Ljava/lang/Object;ILjava/lang/Object;)V

    move/from16 v5, p4

    move v10, v2

    move v9, v6

    move/from16 v16, v17

    move-object/from16 v13, v24

    move/from16 v18, v36

    const/4 v2, 0x3

    const/4 v14, 0x1

    move/from16 v6, p5

    :goto_6
    move/from16 v17, v1

    goto/16 :goto_0

    :cond_8
    move-object/from16 v24, v13

    move v13, v14

    const/4 v14, 0x0

    move v11, v12

    move-object/from16 v9, v24

    move-object/from16 v23, v25

    move/from16 v36, v31

    const/4 v12, 0x3

    const/16 v22, -0x1

    move/from16 v31, v13

    move v13, v14

    move-object v14, v3

    goto/16 :goto_17

    :pswitch_0
    move v2, v12

    move-object/from16 v24, v13

    move v13, v14

    move/from16 v36, v31

    const/4 v14, 0x0

    const/16 v16, -0x1

    if-nez v5, :cond_9

    or-int v8, v6, v29

    .line 16
    invoke-static {v15, v4, v3}, Lcom/google/android/gms/internal/play_billing/f1;->Q([BILcom/google/android/gms/internal/play_billing/X0;)I

    move-result v9

    iget-wide v4, v3, Lcom/google/android/gms/internal/play_billing/X0;->b:J

    .line 17
    invoke-static {v4, v5}, Lcom/google/android/gms/internal/play_billing/f1;->w(J)J

    move-result-wide v5

    const/4 v12, 0x2

    move-object/from16 v1, v24

    move v11, v2

    const/4 v10, 0x3

    move-object/from16 v2, p1

    move-object v14, v3

    move/from16 v22, v16

    move-wide/from16 v3, v34

    .line 18
    invoke-virtual/range {v1 .. v6}, Lsun/misc/Unsafe;->putLong(Ljava/lang/Object;JJ)V

    move/from16 v5, p4

    move/from16 v6, p5

    move v2, v10

    move v10, v11

    move-object v3, v14

    move/from16 v16, v17

    move/from16 v18, v36

    const/4 v14, 0x1

    move/from16 v17, v8

    move v8, v9

    move v9, v13

    move-object/from16 v13, v24

    goto/16 :goto_0

    :cond_9
    move v11, v2

    move-object v14, v3

    move/from16 v22, v16

    const/4 v10, 0x3

    move v12, v10

    move/from16 v31, v13

    move-object/from16 v9, v24

    :goto_7
    move-object/from16 v23, v25

    :goto_8
    const/4 v13, 0x0

    goto/16 :goto_17

    :pswitch_1
    move v11, v12

    move-object/from16 v24, v13

    move v13, v14

    move/from16 v36, v31

    const/4 v10, 0x3

    const/4 v12, 0x2

    const/16 v22, -0x1

    move-object v14, v3

    if-nez v5, :cond_a

    or-int v1, v6, v29

    .line 19
    invoke-static {v15, v4, v14}, Lcom/google/android/gms/internal/play_billing/f1;->N([BILcom/google/android/gms/internal/play_billing/X0;)I

    move-result v8

    iget v2, v14, Lcom/google/android/gms/internal/play_billing/X0;->a:I

    .line 20
    invoke-static {v2}, Lcom/google/android/gms/internal/play_billing/f1;->o(I)I

    move-result v2

    move-object/from16 v9, v24

    move-wide/from16 v3, v34

    .line 21
    invoke-virtual {v9, v7, v3, v4, v2}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    move/from16 v5, p4

    move/from16 v6, p5

    move v2, v10

    move v10, v11

    move-object v3, v14

    move/from16 v16, v17

    move/from16 v18, v36

    const/4 v14, 0x1

    move/from16 v17, v1

    :goto_9
    move/from16 v46, v13

    move-object v13, v9

    move/from16 v9, v46

    goto/16 :goto_0

    :cond_a
    move-object/from16 v9, v24

    :cond_b
    move v12, v10

    move/from16 v31, v13

    goto :goto_7

    :pswitch_2
    move v11, v12

    move-object v9, v13

    move v13, v14

    move/from16 v36, v31

    const/4 v10, 0x3

    const/4 v12, 0x2

    const/16 v22, -0x1

    move-object v14, v3

    move-wide/from16 v2, v34

    if-nez v5, :cond_b

    .line 22
    invoke-static {v15, v4, v14}, Lcom/google/android/gms/internal/play_billing/f1;->N([BILcom/google/android/gms/internal/play_billing/X0;)I

    move-result v8

    iget v1, v14, Lcom/google/android/gms/internal/play_billing/X0;->a:I

    .line 23
    invoke-virtual {v0, v11}, Lcom/google/android/gms/internal/play_billing/y1;->A(I)Lcom/google/android/gms/internal/play_billing/k1;

    move-result-object v4

    const/high16 v5, -0x80000000

    and-int v5, v16, v5

    if-eqz v5, :cond_c

    if-eqz v4, :cond_c

    invoke-interface {v4, v1}, Lcom/google/android/gms/internal/play_billing/k1;->a(I)Z

    move-result v4

    if-eqz v4, :cond_d

    :cond_c
    move/from16 v4, v36

    goto :goto_a

    .line 24
    :cond_d
    move-object v2, v7

    check-cast v2, Lcom/google/android/gms/internal/play_billing/i1;

    iget-object v3, v2, Lcom/google/android/gms/internal/play_billing/i1;->zzc:Lcom/google/android/gms/internal/play_billing/J1;

    move-object/from16 v5, v25

    if-ne v3, v5, :cond_e

    invoke-static {}, Lcom/google/android/gms/internal/play_billing/J1;->b()Lcom/google/android/gms/internal/play_billing/J1;

    move-result-object v3

    .line 25
    iput-object v3, v2, Lcom/google/android/gms/internal/play_billing/i1;->zzc:Lcom/google/android/gms/internal/play_billing/J1;

    :cond_e
    int-to-long v1, v1

    .line 26
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    move/from16 v4, v36

    invoke-virtual {v3, v4, v1}, Lcom/google/android/gms/internal/play_billing/J1;->c(ILjava/lang/Object;)V

    move/from16 v5, p4

    move/from16 v18, v4

    move v2, v10

    move v10, v11

    move-object v3, v14

    move/from16 v16, v17

    const/4 v14, 0x1

    move/from16 v17, v6

    move/from16 v6, p5

    goto :goto_9

    :goto_a
    or-int v5, v6, v29

    .line 27
    invoke-virtual {v9, v7, v2, v3, v1}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    move/from16 v6, p5

    move/from16 v18, v4

    move v2, v10

    move v10, v11

    move-object v3, v14

    move/from16 v16, v17

    const/4 v14, 0x1

    move/from16 v17, v5

    move/from16 v5, p4

    goto :goto_9

    :pswitch_3
    move v11, v12

    move-object v9, v13

    move v13, v14

    move-object/from16 v23, v25

    move/from16 v8, v31

    const/4 v10, 0x3

    const/4 v12, 0x2

    const/16 v22, -0x1

    move-object v14, v3

    move-wide/from16 v2, v34

    if-ne v5, v12, :cond_f

    or-int v1, v6, v29

    .line 28
    invoke-static {v15, v4, v14}, Lcom/google/android/gms/internal/play_billing/f1;->c([BILcom/google/android/gms/internal/play_billing/X0;)I

    move-result v4

    iget-object v5, v14, Lcom/google/android/gms/internal/play_billing/X0;->c:Ljava/lang/Object;

    .line 29
    invoke-virtual {v9, v7, v2, v3, v5}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    move/from16 v5, p4

    move/from16 v6, p5

    move/from16 v18, v8

    move v2, v10

    move v10, v11

    move-object v3, v14

    move/from16 v16, v17

    const/4 v14, 0x1

    move/from16 v17, v1

    move v8, v4

    goto/16 :goto_9

    :cond_f
    move/from16 v36, v8

    move v12, v10

    move/from16 v31, v13

    goto/16 :goto_8

    :pswitch_4
    move v11, v12

    move-object v9, v13

    move v13, v14

    move-object/from16 v23, v25

    move/from16 v8, v31

    const/4 v10, 0x3

    const/4 v12, 0x2

    const/16 v22, -0x1

    move-object v14, v3

    if-ne v5, v12, :cond_f

    or-int v16, v6, v29

    .line 30
    invoke-virtual {v0, v11, v7}, Lcom/google/android/gms/internal/play_billing/y1;->C(ILjava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    .line 31
    invoke-virtual {v0, v11}, Lcom/google/android/gms/internal/play_billing/y1;->B(I)Lcom/google/android/gms/internal/play_billing/F1;

    move-result-object v2

    move-object v1, v6

    move-object/from16 v3, p2

    move/from16 v5, p4

    move-object v10, v6

    move-object/from16 v6, p6

    .line 32
    invoke-static/range {v1 .. v6}, Lcom/google/android/gms/internal/play_billing/f1;->S(Ljava/lang/Object;Lcom/google/android/gms/internal/play_billing/F1;[BIILcom/google/android/gms/internal/play_billing/X0;)I

    move-result v1

    .line 33
    invoke-virtual {v0, v7, v11, v10}, Lcom/google/android/gms/internal/play_billing/y1;->m(Ljava/lang/Object;ILjava/lang/Object;)V

    move/from16 v6, p5

    move/from16 v18, v8

    move v10, v11

    move-object v3, v14

    const/4 v2, 0x3

    const/4 v14, 0x1

    move v8, v1

    move/from16 v46, v13

    move-object v13, v9

    move/from16 v9, v46

    move/from16 v47, v17

    move/from16 v17, v16

    move/from16 v16, v47

    goto/16 :goto_0

    :pswitch_5
    move v11, v12

    move-object v9, v13

    move v13, v14

    move-object/from16 v23, v25

    move/from16 v8, v31

    const/4 v12, 0x2

    const/16 v22, -0x1

    move-object v14, v3

    move-wide/from16 v2, v34

    if-ne v5, v12, :cond_1f

    and-int v1, v16, v26

    if-eqz v1, :cond_1c

    or-int v1, v6, v29

    .line 34
    invoke-static {v15, v4, v14}, Lcom/google/android/gms/internal/play_billing/f1;->N([BILcom/google/android/gms/internal/play_billing/X0;)I

    move-result v4

    iget v5, v14, Lcom/google/android/gms/internal/play_billing/X0;->a:I

    if-ltz v5, :cond_1b

    if-nez v5, :cond_10

    move-object/from16 v10, v19

    .line 35
    iput-object v10, v14, Lcom/google/android/gms/internal/play_billing/X0;->c:Ljava/lang/Object;

    move/from16 p3, v1

    move/from16 v36, v8

    move/from16 v31, v13

    const/4 v12, 0x3

    const/4 v13, 0x0

    goto/16 :goto_10

    .line 36
    :cond_10
    sget v6, Lcom/google/android/gms/internal/play_billing/Q1;->a:I

    .line 37
    array-length v6, v15

    sub-int v10, v6, v4

    or-int v16, v4, v5

    sub-int/2addr v10, v5

    or-int v10, v16, v10

    if-ltz v10, :cond_1a

    add-int v6, v4, v5

    .line 38
    new-array v5, v5, [C

    const/4 v10, 0x0

    :goto_b
    if-ge v4, v6, :cond_11

    .line 39
    aget-byte v12, v15, v4

    invoke-static {v12}, Lcom/google/android/gms/internal/play_billing/f1;->B(B)Z

    move-result v16

    if-eqz v16, :cond_11

    move/from16 v31, v13

    const/4 v13, 0x1

    add-int/2addr v4, v13

    add-int/lit8 v16, v10, 0x1

    int-to-char v12, v12

    .line 40
    aput-char v12, v5, v10

    move/from16 v10, v16

    move/from16 v13, v31

    const/4 v12, 0x2

    goto :goto_b

    :cond_11
    move/from16 v31, v13

    const/4 v13, 0x1

    :goto_c
    if-ge v4, v6, :cond_19

    add-int/lit8 v12, v4, 0x1

    .line 41
    aget-byte v13, v15, v4

    invoke-static {v13}, Lcom/google/android/gms/internal/play_billing/f1;->B(B)Z

    move-result v16

    if-eqz v16, :cond_13

    const/16 v16, 0x1

    add-int/lit8 v4, v10, 0x1

    int-to-char v13, v13

    .line 42
    aput-char v13, v5, v10

    move v10, v4

    move v4, v12

    :goto_d
    if-ge v4, v6, :cond_12

    .line 43
    aget-byte v12, v15, v4

    invoke-static {v12}, Lcom/google/android/gms/internal/play_billing/f1;->B(B)Z

    move-result v13

    if-eqz v13, :cond_12

    add-int/lit8 v4, v4, 0x1

    add-int/lit8 v13, v10, 0x1

    int-to-char v12, v12

    .line 44
    aput-char v12, v5, v10

    move v10, v13

    goto :goto_d

    :cond_12
    move/from16 v13, v16

    goto :goto_c

    :cond_13
    move/from16 p3, v1

    const/16 v16, 0x1

    const/16 v1, -0x20

    if-ge v13, v1, :cond_15

    if-ge v12, v6, :cond_14

    add-int/lit8 v1, v10, 0x1

    const/16 v16, 0x2

    add-int/lit8 v4, v4, 0x2

    .line 45
    aget-byte v12, v15, v12

    invoke-static {v13, v12, v5, v10}, Lcom/google/android/gms/internal/play_billing/f1;->x(BB[CI)V

    move v10, v1

    :goto_e
    const/4 v13, 0x1

    move/from16 v1, p3

    goto :goto_c

    .line 46
    :cond_14
    new-instance v1, Lcom/google/android/gms/internal/play_billing/p1;

    move-object/from16 v2, v32

    .line 47
    invoke-direct {v1, v2}, Lcom/google/android/gms/internal/play_billing/p1;-><init>(Ljava/lang/String;)V

    .line 48
    throw v1

    :cond_15
    move/from16 v36, v8

    move-object/from16 v1, v32

    const/16 v8, -0x10

    if-ge v13, v8, :cond_17

    add-int/lit8 v8, v6, -0x1

    if-ge v12, v8, :cond_16

    const/4 v8, 0x1

    add-int/lit8 v16, v10, 0x1

    const/4 v8, 0x2

    add-int/lit8 v20, v4, 0x2

    .line 49
    aget-byte v8, v15, v12

    const/4 v12, 0x3

    add-int/2addr v4, v12

    aget-byte v12, v15, v20

    invoke-static {v13, v8, v12, v5, v10}, Lcom/google/android/gms/internal/play_billing/f1;->s(BBB[CI)V

    move-object/from16 v32, v1

    move/from16 v10, v16

    :goto_f
    move/from16 v8, v36

    goto :goto_e

    .line 50
    :cond_16
    new-instance v2, Lcom/google/android/gms/internal/play_billing/p1;

    .line 51
    invoke-direct {v2, v1}, Lcom/google/android/gms/internal/play_billing/p1;-><init>(Ljava/lang/String;)V

    .line 52
    throw v2

    :cond_17
    add-int/lit8 v8, v6, -0x2

    if-ge v12, v8, :cond_18

    const/4 v8, 0x2

    add-int/lit8 v16, v4, 0x2

    .line 53
    aget-byte v26, v15, v12

    const/4 v12, 0x3

    add-int/lit8 v8, v4, 0x3

    aget-byte v27, v15, v16

    add-int/lit8 v4, v4, 0x4

    aget-byte v28, v15, v8

    move/from16 v25, v13

    move-object/from16 v29, v5

    move/from16 v30, v10

    invoke-static/range {v25 .. v30}, Lcom/google/android/gms/internal/play_billing/f1;->g(BBBB[CI)V

    const/4 v8, 0x2

    add-int/2addr v10, v8

    move-object/from16 v32, v1

    goto :goto_f

    .line 54
    :cond_18
    new-instance v2, Lcom/google/android/gms/internal/play_billing/p1;

    .line 55
    invoke-direct {v2, v1}, Lcom/google/android/gms/internal/play_billing/p1;-><init>(Ljava/lang/String;)V

    .line 56
    throw v2

    :cond_19
    move/from16 p3, v1

    move/from16 v36, v8

    const/4 v12, 0x3

    .line 57
    new-instance v1, Ljava/lang/String;

    const/4 v13, 0x0

    invoke-direct {v1, v5, v13, v10}, Ljava/lang/String;-><init>([CII)V

    iput-object v1, v14, Lcom/google/android/gms/internal/play_billing/X0;->c:Ljava/lang/Object;

    move v4, v6

    :goto_10
    move/from16 v5, p3

    move v8, v4

    goto :goto_12

    .line 58
    :cond_1a
    new-instance v1, Ljava/lang/ArrayIndexOutOfBoundsException;

    .line 59
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    filled-new-array {v2, v3, v4}, [Ljava/lang/Object;

    move-result-object v2

    const-string v3, "buffer length=%d, index=%d, size=%d"

    invoke-static {v3, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/ArrayIndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    throw v1

    .line 60
    :cond_1b
    new-instance v1, Lcom/google/android/gms/internal/play_billing/p1;

    move-object/from16 v5, v33

    .line 61
    invoke-direct {v1, v5}, Lcom/google/android/gms/internal/play_billing/p1;-><init>(Ljava/lang/String;)V

    .line 62
    throw v1

    :cond_1c
    move/from16 v36, v8

    move/from16 v31, v13

    move-object/from16 v10, v19

    move-object/from16 v5, v33

    const/4 v12, 0x3

    const/4 v13, 0x0

    .line 63
    invoke-static {v15, v4, v14}, Lcom/google/android/gms/internal/play_billing/f1;->N([BILcom/google/android/gms/internal/play_billing/X0;)I

    move-result v1

    iget v4, v14, Lcom/google/android/gms/internal/play_billing/X0;->a:I

    if-ltz v4, :cond_1e

    or-int v5, v6, v29

    if-nez v4, :cond_1d

    .line 64
    iput-object v10, v14, Lcom/google/android/gms/internal/play_billing/X0;->c:Ljava/lang/Object;

    :goto_11
    move v8, v1

    goto :goto_12

    :cond_1d
    new-instance v6, Ljava/lang/String;

    .line 65
    sget-object v8, Lcom/google/android/gms/internal/play_billing/n1;->a:Ljava/nio/charset/Charset;

    invoke-direct {v6, v15, v1, v4, v8}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    iput-object v6, v14, Lcom/google/android/gms/internal/play_billing/X0;->c:Ljava/lang/Object;

    add-int/2addr v1, v4

    goto :goto_11

    .line 66
    :goto_12
    iget-object v1, v14, Lcom/google/android/gms/internal/play_billing/X0;->c:Ljava/lang/Object;

    .line 67
    invoke-virtual {v9, v7, v2, v3, v1}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    :goto_13
    move/from16 v6, p5

    move-object v13, v9

    move v10, v11

    move v2, v12

    move-object v3, v14

    move/from16 v16, v17

    move/from16 v9, v31

    move/from16 v18, v36

    const/4 v14, 0x1

    move/from16 v17, v5

    move/from16 v5, p4

    goto/16 :goto_0

    .line 68
    :cond_1e
    new-instance v1, Lcom/google/android/gms/internal/play_billing/p1;

    .line 69
    invoke-direct {v1, v5}, Lcom/google/android/gms/internal/play_billing/p1;-><init>(Ljava/lang/String;)V

    .line 70
    throw v1

    :cond_1f
    move/from16 v36, v8

    move/from16 v31, v13

    const/4 v12, 0x3

    goto/16 :goto_8

    :pswitch_6
    move v11, v12

    move-object v9, v13

    move-object/from16 v23, v25

    move/from16 v36, v31

    const/4 v12, 0x3

    const/4 v13, 0x0

    const/16 v22, -0x1

    move/from16 v31, v14

    move-object v14, v3

    move-wide/from16 v2, v34

    if-nez v5, :cond_21

    or-int v1, v6, v29

    .line 71
    invoke-static {v15, v4, v14}, Lcom/google/android/gms/internal/play_billing/f1;->Q([BILcom/google/android/gms/internal/play_billing/X0;)I

    move-result v8

    iget-wide v4, v14, Lcom/google/android/gms/internal/play_billing/X0;->b:J

    cmp-long v4, v4, v27

    if-eqz v4, :cond_20

    const/4 v4, 0x1

    goto :goto_14

    :cond_20
    move v4, v13

    .line 72
    :goto_14
    invoke-static {v7, v2, v3, v4}, Lcom/google/android/gms/internal/play_billing/O1;->k(Ljava/lang/Object;JZ)V

    :goto_15
    move/from16 v5, p4

    move/from16 v6, p5

    move-object v13, v9

    move v10, v11

    move v2, v12

    move-object v3, v14

    move/from16 v16, v17

    move/from16 v9, v31

    move/from16 v18, v36

    const/4 v14, 0x1

    goto/16 :goto_6

    :pswitch_7
    move v11, v12

    move-object v9, v13

    move-object/from16 v23, v25

    move/from16 v36, v31

    const/4 v1, 0x5

    const/4 v12, 0x3

    const/4 v13, 0x0

    const/16 v22, -0x1

    move/from16 v31, v14

    move-object v14, v3

    move-wide/from16 v2, v34

    if-ne v5, v1, :cond_21

    add-int/lit8 v8, v4, 0x4

    or-int v1, v6, v29

    .line 73
    invoke-static {v15, v4}, Lcom/google/android/gms/internal/play_billing/f1;->p([BI)I

    move-result v4

    invoke-virtual {v9, v7, v2, v3, v4}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    goto :goto_15

    :pswitch_8
    move v11, v12

    move-object v9, v13

    move/from16 v1, v23

    move-object/from16 v23, v25

    move/from16 v36, v31

    const/4 v12, 0x3

    const/4 v13, 0x0

    const/16 v22, -0x1

    move/from16 v31, v14

    move-object v14, v3

    move-wide/from16 v2, v34

    if-ne v5, v1, :cond_21

    add-int/lit8 v8, v4, 0x8

    or-int v10, v6, v29

    .line 74
    invoke-static {v15, v4}, Lcom/google/android/gms/internal/play_billing/f1;->T([BI)J

    move-result-wide v5

    move-object v1, v9

    move-wide v3, v2

    move-object/from16 v2, p1

    invoke-virtual/range {v1 .. v6}, Lsun/misc/Unsafe;->putLong(Ljava/lang/Object;JJ)V

    move/from16 v5, p4

    move/from16 v6, p5

    move-object v13, v9

    move v2, v12

    move-object v3, v14

    move/from16 v16, v17

    move/from16 v9, v31

    move/from16 v18, v36

    const/4 v14, 0x1

    move/from16 v17, v10

    :goto_16
    move v10, v11

    goto/16 :goto_0

    :pswitch_9
    move v11, v12

    move-object v9, v13

    move-object/from16 v23, v25

    move/from16 v36, v31

    const/4 v12, 0x3

    const/4 v13, 0x0

    const/16 v22, -0x1

    move/from16 v31, v14

    move-object v14, v3

    move-wide/from16 v2, v34

    if-nez v5, :cond_21

    or-int v1, v6, v29

    .line 75
    invoke-static {v15, v4, v14}, Lcom/google/android/gms/internal/play_billing/f1;->N([BILcom/google/android/gms/internal/play_billing/X0;)I

    move-result v8

    iget v4, v14, Lcom/google/android/gms/internal/play_billing/X0;->a:I

    .line 76
    invoke-virtual {v9, v7, v2, v3, v4}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    goto/16 :goto_15

    :pswitch_a
    move v11, v12

    move-object v9, v13

    move-object/from16 v23, v25

    move/from16 v36, v31

    const/4 v12, 0x3

    const/4 v13, 0x0

    const/16 v22, -0x1

    move/from16 v31, v14

    move-object v14, v3

    move-wide/from16 v2, v34

    if-nez v5, :cond_21

    or-int v8, v6, v29

    .line 77
    invoke-static {v15, v4, v14}, Lcom/google/android/gms/internal/play_billing/f1;->Q([BILcom/google/android/gms/internal/play_billing/X0;)I

    move-result v10

    iget-wide v5, v14, Lcom/google/android/gms/internal/play_billing/X0;->b:J

    move-object v1, v9

    move-wide v3, v2

    move-object/from16 v2, p1

    .line 78
    invoke-virtual/range {v1 .. v6}, Lsun/misc/Unsafe;->putLong(Ljava/lang/Object;JJ)V

    move/from16 v5, p4

    move/from16 v6, p5

    move-object v13, v9

    move v2, v12

    move-object v3, v14

    move/from16 v16, v17

    move/from16 v9, v31

    move/from16 v18, v36

    const/4 v14, 0x1

    move/from16 v17, v8

    move v8, v10

    goto :goto_16

    :pswitch_b
    move v11, v12

    move-object v9, v13

    move-object/from16 v23, v25

    move/from16 v36, v31

    move-wide/from16 v1, v34

    const/4 v12, 0x3

    const/4 v13, 0x0

    const/16 v22, -0x1

    move/from16 v31, v14

    move-object v14, v3

    const/4 v3, 0x5

    if-ne v5, v3, :cond_21

    add-int/lit8 v8, v4, 0x4

    or-int v3, v6, v29

    .line 79
    invoke-static {v15, v4}, Lcom/google/android/gms/internal/play_billing/f1;->p([BI)I

    move-result v4

    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v4

    .line 80
    invoke-static {v7, v1, v2, v4}, Lcom/google/android/gms/internal/play_billing/O1;->m(Ljava/lang/Object;JF)V

    move/from16 v5, p4

    move/from16 v6, p5

    move-object v13, v9

    move v10, v11

    move v2, v12

    move/from16 v16, v17

    move/from16 v9, v31

    move/from16 v18, v36

    move/from16 v17, v3

    move-object v3, v14

    const/4 v14, 0x1

    goto/16 :goto_0

    :pswitch_c
    move v11, v12

    move-object v9, v13

    move/from16 v36, v31

    move-wide/from16 v1, v34

    const/4 v12, 0x3

    const/4 v13, 0x0

    const/16 v22, -0x1

    move/from16 v31, v14

    move-object v14, v3

    move/from16 v3, v23

    move-object/from16 v23, v25

    if-ne v5, v3, :cond_21

    add-int/lit8 v8, v4, 0x8

    or-int v5, v6, v29

    .line 81
    invoke-static {v15, v4}, Lcom/google/android/gms/internal/play_billing/f1;->T([BI)J

    move-result-wide v20

    invoke-static/range {v20 .. v21}, Ljava/lang/Double;->longBitsToDouble(J)D

    move-result-wide v3

    .line 82
    invoke-static {v7, v1, v2, v3, v4}, Lcom/google/android/gms/internal/play_billing/O1;->l(Ljava/lang/Object;JD)V

    goto/16 :goto_13

    :cond_21
    :goto_17
    move-object/from16 v38, v9

    move v10, v11

    move/from16 v16, v12

    move/from16 v24, v13

    move-object v13, v14

    move/from16 v19, v17

    move-object/from16 v45, v23

    move/from16 v3, v31

    move/from16 v8, v36

    const/4 v9, 0x1

    move-object/from16 v23, p3

    move/from16 v11, p5

    move/from16 v17, v6

    goto/16 :goto_4d

    :cond_22
    move-object/from16 v20, v1

    move-object/from16 v23, v25

    move-object/from16 v1, v32

    move-object/from16 v6, v33

    const/16 v22, -0x1

    move/from16 v25, v16

    move/from16 v16, v9

    move-object v9, v13

    move/from16 v46, v14

    move-object v14, v3

    move/from16 v3, v31

    move/from16 v31, v46

    move-wide/from16 v47, v10

    move-object v10, v8

    move v11, v12

    move-wide/from16 v12, v47

    const/16 v8, 0x1b

    if-ne v2, v8, :cond_26

    const/4 v8, 0x2

    if-ne v5, v8, :cond_25

    .line 83
    invoke-virtual {v9, v7, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/google/android/gms/internal/play_billing/m1;

    .line 84
    check-cast v1, Lcom/google/android/gms/internal/play_billing/V0;

    invoke-virtual {v1}, Lcom/google/android/gms/internal/play_billing/V0;->i()Z

    move-result v2

    if-nez v2, :cond_24

    .line 85
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v2

    if-nez v2, :cond_23

    const/16 v2, 0xa

    goto :goto_18

    :cond_23
    add-int/2addr v2, v2

    .line 86
    :goto_18
    invoke-interface {v1, v2}, Lcom/google/android/gms/internal/play_billing/m1;->b(I)Lcom/google/android/gms/internal/play_billing/m1;

    move-result-object v1

    .line 87
    invoke-virtual {v9, v7, v12, v13, v1}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    :cond_24
    move-object v13, v1

    .line 88
    invoke-virtual {v0, v11}, Lcom/google/android/gms/internal/play_billing/y1;->B(I)Lcom/google/android/gms/internal/play_billing/F1;

    move-result-object v1

    move v2, v8

    move/from16 v19, v25

    move-object v8, v1

    move-object v1, v9

    move v9, v3

    const/4 v5, 0x3

    move-object/from16 v10, p2

    move v6, v11

    move v11, v4

    move/from16 v12, p4

    move/from16 v37, v31

    const/4 v4, 0x0

    move/from16 v24, v4

    move-object v4, v14

    move-object/from16 v14, p6

    .line 89
    invoke-static/range {v8 .. v14}, Lcom/google/android/gms/internal/play_billing/f1;->D(Lcom/google/android/gms/internal/play_billing/F1;I[BIILcom/google/android/gms/internal/play_billing/m1;Lcom/google/android/gms/internal/play_billing/X0;)I

    move-result v8

    move-object v13, v1

    move/from16 v18, v3

    move-object v3, v4

    move v2, v5

    move v10, v6

    move/from16 v16, v19

    move/from16 v9, v37

    const/4 v14, 0x1

    move/from16 v5, p4

    move/from16 v6, p5

    goto/16 :goto_0

    :cond_25
    move/from16 v19, v25

    const/4 v5, 0x3

    const/16 v24, 0x0

    move/from16 v1, p4

    move v2, v5

    move v12, v8

    move-object/from16 v38, v9

    move v13, v11

    move-object v10, v14

    move-object/from16 v11, v23

    move/from16 v14, v31

    move-object/from16 v23, p3

    move/from16 v46, v4

    move v4, v3

    move/from16 v3, v46

    goto/16 :goto_3b

    :cond_26
    move/from16 v19, v25

    move/from16 v37, v31

    const/16 v24, 0x0

    move/from16 v46, v11

    move-object v11, v9

    move/from16 v9, v46

    const/16 v8, 0x31

    if-gt v2, v8, :cond_6b

    move-object/from16 v25, v11

    move/from16 v8, v16

    move-object/from16 v16, v10

    int-to-long v10, v8

    sget-object v8, Lcom/google/android/gms/internal/play_billing/y1;->k:Lsun/misc/Unsafe;

    .line 90
    invoke-virtual {v8, v7, v12, v13}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v26

    check-cast v26, Lcom/google/android/gms/internal/play_billing/m1;

    move-object/from16 v32, v1

    .line 91
    move-object/from16 v1, v26

    check-cast v1, Lcom/google/android/gms/internal/play_billing/V0;

    invoke-virtual {v1}, Lcom/google/android/gms/internal/play_billing/V0;->i()Z

    move-result v26

    if-nez v26, :cond_27

    .line 92
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v26

    move-wide/from16 v34, v10

    add-int v10, v26, v26

    .line 93
    invoke-interface {v1, v10}, Lcom/google/android/gms/internal/play_billing/m1;->b(I)Lcom/google/android/gms/internal/play_billing/m1;

    move-result-object v1

    .line 94
    invoke-virtual {v8, v7, v12, v13, v1}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    :goto_19
    move-object v13, v1

    goto :goto_1a

    :cond_27
    move-wide/from16 v34, v10

    goto :goto_19

    :goto_1a
    const-string v1, "While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length."

    packed-switch v2, :pswitch_data_1

    const/4 v8, 0x3

    if-ne v5, v8, :cond_2a

    and-int/lit8 v1, v3, -0x8

    or-int/lit8 v10, v1, 0x4

    .line 95
    invoke-virtual {v0, v9}, Lcom/google/android/gms/internal/play_billing/y1;->B(I)Lcom/google/android/gms/internal/play_billing/F1;

    move-result-object v11

    move-object v1, v11

    move-object/from16 v2, p2

    move v12, v3

    move v3, v4

    move v6, v4

    move/from16 v4, p4

    move v5, v10

    move v8, v6

    move-object/from16 v6, p6

    .line 96
    invoke-static/range {v1 .. v6}, Lcom/google/android/gms/internal/play_billing/f1;->v(Lcom/google/android/gms/internal/play_billing/F1;[BIIILcom/google/android/gms/internal/play_billing/X0;)I

    move-result v1

    iget-object v2, v14, Lcom/google/android/gms/internal/play_billing/X0;->c:Ljava/lang/Object;

    .line 97
    invoke-interface {v13, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    move/from16 v6, p4

    :goto_1b
    if-ge v1, v6, :cond_28

    .line 98
    invoke-static {v15, v1, v14}, Lcom/google/android/gms/internal/play_billing/f1;->N([BILcom/google/android/gms/internal/play_billing/X0;)I

    move-result v3

    iget v2, v14, Lcom/google/android/gms/internal/play_billing/X0;->a:I

    if-ne v12, v2, :cond_28

    move-object v1, v11

    move-object/from16 v2, p2

    move/from16 v4, p4

    move v5, v10

    move-object/from16 v16, v11

    move v11, v6

    move-object/from16 v6, p6

    .line 99
    invoke-static/range {v1 .. v6}, Lcom/google/android/gms/internal/play_billing/f1;->v(Lcom/google/android/gms/internal/play_billing/F1;[BIIILcom/google/android/gms/internal/play_billing/X0;)I

    move-result v1

    iget-object v2, v14, Lcom/google/android/gms/internal/play_billing/X0;->c:Ljava/lang/Object;

    .line 100
    invoke-interface {v13, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    move v6, v11

    move-object/from16 v11, v16

    goto :goto_1b

    :cond_28
    move v11, v6

    :cond_29
    move v2, v1

    :goto_1c
    move v3, v8

    move/from16 v41, v9

    move v8, v11

    move v4, v12

    move-object v10, v14

    move-object/from16 v11, v23

    move-object/from16 v38, v25

    move/from16 v14, v37

    const/4 v1, 0x1

    const/4 v9, 0x3

    const/4 v12, 0x2

    move-object/from16 v23, p3

    goto/16 :goto_3a

    :cond_2a
    move/from16 v8, p4

    move/from16 v41, v9

    move-object v10, v14

    move-object/from16 v11, v23

    move-object/from16 v38, v25

    move/from16 v14, v37

    const/4 v1, 0x1

    const/4 v9, 0x3

    const/4 v12, 0x2

    move-object/from16 v23, p3

    :goto_1d
    move/from16 v46, v4

    move v4, v3

    move/from16 v3, v46

    goto/16 :goto_39

    :pswitch_d
    move/from16 v11, p4

    move v12, v3

    move v8, v4

    const/4 v2, 0x2

    if-ne v5, v2, :cond_2d

    .line 101
    invoke-static {v13}, LA2/h;->m(Lcom/google/android/gms/internal/play_billing/m1;)V

    .line 102
    invoke-static {v15, v8, v14}, Lcom/google/android/gms/internal/play_billing/f1;->N([BILcom/google/android/gms/internal/play_billing/X0;)I

    move-result v2

    iget v3, v14, Lcom/google/android/gms/internal/play_billing/X0;->a:I

    add-int/2addr v3, v2

    if-lt v2, v3, :cond_2c

    if-ne v2, v3, :cond_2b

    :goto_1e
    goto :goto_1c

    .line 103
    :cond_2b
    new-instance v2, Lcom/google/android/gms/internal/play_billing/p1;

    .line 104
    invoke-direct {v2, v1}, Lcom/google/android/gms/internal/play_billing/p1;-><init>(Ljava/lang/String;)V

    .line 105
    throw v2

    .line 106
    :cond_2c
    invoke-static {v15, v2, v14}, Lcom/google/android/gms/internal/play_billing/f1;->Q([BILcom/google/android/gms/internal/play_billing/X0;)I

    .line 107
    throw v21

    :cond_2d
    if-eqz v5, :cond_2f

    :cond_2e
    move v3, v8

    move/from16 v41, v9

    move v8, v11

    move v4, v12

    move-object v10, v14

    move-object/from16 v11, v23

    move-object/from16 v38, v25

    move/from16 v14, v37

    const/4 v1, 0x1

    const/4 v9, 0x3

    const/4 v12, 0x2

    move-object/from16 v23, p3

    goto/16 :goto_39

    .line 108
    :cond_2f
    invoke-static {v13}, LA2/h;->m(Lcom/google/android/gms/internal/play_billing/m1;)V

    .line 109
    invoke-static {v15, v8, v14}, Lcom/google/android/gms/internal/play_billing/f1;->Q([BILcom/google/android/gms/internal/play_billing/X0;)I

    .line 110
    throw v21

    :pswitch_e
    move/from16 v11, p4

    move v12, v3

    move v8, v4

    const/4 v2, 0x2

    if-ne v5, v2, :cond_32

    .line 111
    check-cast v13, Lcom/google/android/gms/internal/play_billing/j1;

    .line 112
    invoke-static {v15, v8, v14}, Lcom/google/android/gms/internal/play_billing/f1;->N([BILcom/google/android/gms/internal/play_billing/X0;)I

    move-result v2

    iget v3, v14, Lcom/google/android/gms/internal/play_billing/X0;->a:I

    add-int/2addr v3, v2

    :goto_1f
    if-ge v2, v3, :cond_30

    .line 113
    invoke-static {v15, v2, v14}, Lcom/google/android/gms/internal/play_billing/f1;->N([BILcom/google/android/gms/internal/play_billing/X0;)I

    move-result v2

    iget v4, v14, Lcom/google/android/gms/internal/play_billing/X0;->a:I

    .line 114
    invoke-static {v4}, Lcom/google/android/gms/internal/play_billing/f1;->o(I)I

    move-result v4

    invoke-virtual {v13, v4}, Lcom/google/android/gms/internal/play_billing/j1;->k(I)V

    goto :goto_1f

    :cond_30
    if-ne v2, v3, :cond_31

    goto :goto_1e

    .line 115
    :cond_31
    new-instance v2, Lcom/google/android/gms/internal/play_billing/p1;

    .line 116
    invoke-direct {v2, v1}, Lcom/google/android/gms/internal/play_billing/p1;-><init>(Ljava/lang/String;)V

    .line 117
    throw v2

    :cond_32
    if-nez v5, :cond_2e

    .line 118
    check-cast v13, Lcom/google/android/gms/internal/play_billing/j1;

    .line 119
    invoke-static {v15, v8, v14}, Lcom/google/android/gms/internal/play_billing/f1;->N([BILcom/google/android/gms/internal/play_billing/X0;)I

    move-result v1

    iget v2, v14, Lcom/google/android/gms/internal/play_billing/X0;->a:I

    .line 120
    invoke-static {v2}, Lcom/google/android/gms/internal/play_billing/f1;->o(I)I

    move-result v2

    invoke-virtual {v13, v2}, Lcom/google/android/gms/internal/play_billing/j1;->k(I)V

    :goto_20
    if-ge v1, v11, :cond_29

    .line 121
    invoke-static {v15, v1, v14}, Lcom/google/android/gms/internal/play_billing/f1;->N([BILcom/google/android/gms/internal/play_billing/X0;)I

    move-result v2

    iget v3, v14, Lcom/google/android/gms/internal/play_billing/X0;->a:I

    if-ne v12, v3, :cond_29

    .line 122
    invoke-static {v15, v2, v14}, Lcom/google/android/gms/internal/play_billing/f1;->N([BILcom/google/android/gms/internal/play_billing/X0;)I

    move-result v1

    iget v2, v14, Lcom/google/android/gms/internal/play_billing/X0;->a:I

    invoke-static {v2}, Lcom/google/android/gms/internal/play_billing/f1;->o(I)I

    move-result v2

    .line 123
    invoke-virtual {v13, v2}, Lcom/google/android/gms/internal/play_billing/j1;->k(I)V

    goto :goto_20

    :pswitch_f
    move/from16 v11, p4

    move v12, v3

    move v8, v4

    const/4 v1, 0x2

    if-ne v5, v1, :cond_33

    .line 124
    invoke-static {v15, v8, v13, v14}, Lcom/google/android/gms/internal/play_billing/f1;->I([BILcom/google/android/gms/internal/play_billing/m1;Lcom/google/android/gms/internal/play_billing/X0;)I

    move-result v1

    goto :goto_21

    :cond_33
    if-nez v5, :cond_2e

    move v1, v12

    move-object/from16 v2, p2

    move v3, v8

    move/from16 v4, p4

    move-object v5, v13

    move-object/from16 v6, p6

    .line 125
    invoke-static/range {v1 .. v6}, Lcom/google/android/gms/internal/play_billing/f1;->P(I[BIILcom/google/android/gms/internal/play_billing/m1;Lcom/google/android/gms/internal/play_billing/X0;)I

    move-result v1

    .line 126
    :goto_21
    invoke-virtual {v0, v9}, Lcom/google/android/gms/internal/play_billing/y1;->A(I)Lcom/google/android/gms/internal/play_billing/k1;

    move-result-object v2

    .line 127
    sget-object v3, Lcom/google/android/gms/internal/play_billing/G1;->a:Lcom/google/android/gms/internal/play_billing/g1;

    if-eqz v2, :cond_37

    .line 128
    invoke-interface {v13}, Ljava/util/List;->size()I

    move-result v3

    move-object/from16 v6, v21

    move/from16 v4, v24

    move v5, v4

    :goto_22
    if-ge v4, v3, :cond_36

    .line 129
    invoke-interface {v13, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/Integer;

    move/from16 v16, v1

    invoke-virtual {v10}, Ljava/lang/Integer;->intValue()I

    move-result v1

    invoke-interface {v2, v1}, Lcom/google/android/gms/internal/play_billing/k1;->a(I)Z

    move-result v26

    if-eqz v26, :cond_35

    if-eq v4, v5, :cond_34

    .line 130
    invoke-interface {v13, v5, v10}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    :cond_34
    const/4 v10, 0x1

    add-int/2addr v5, v10

    move/from16 v26, v10

    move/from16 v10, v37

    goto :goto_23

    :cond_35
    move/from16 v10, v37

    .line 131
    invoke-static {v7, v10, v1, v6}, Lcom/google/android/gms/internal/play_billing/G1;->r(Ljava/lang/Object;IILjava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    const/16 v26, 0x1

    :goto_23
    add-int/lit8 v4, v4, 0x1

    move/from16 v37, v10

    move/from16 v1, v16

    goto :goto_22

    :cond_36
    move/from16 v16, v1

    move/from16 v10, v37

    const/16 v26, 0x1

    if-eq v5, v3, :cond_38

    .line 132
    invoke-interface {v13, v5, v3}, Ljava/util/List;->subList(II)Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->clear()V

    goto :goto_24

    :cond_37
    move/from16 v16, v1

    move/from16 v10, v37

    const/16 v26, 0x1

    :cond_38
    :goto_24
    move v3, v8

    move/from16 v41, v9

    move v8, v11

    move v4, v12

    move/from16 v2, v16

    :goto_25
    move-object/from16 v11, v23

    move-object/from16 v38, v25

    move/from16 v1, v26

    const/4 v9, 0x3

    const/4 v12, 0x2

    move-object/from16 v23, p3

    move-object/from16 v46, v14

    move v14, v10

    move-object/from16 v10, v46

    goto/16 :goto_3a

    :pswitch_10
    move/from16 v11, p4

    move v12, v3

    move v8, v4

    move/from16 v10, v37

    const/4 v2, 0x2

    const/16 v26, 0x1

    if-ne v5, v2, :cond_40

    .line 133
    invoke-static {v15, v8, v14}, Lcom/google/android/gms/internal/play_billing/f1;->N([BILcom/google/android/gms/internal/play_billing/X0;)I

    move-result v2

    iget v3, v14, Lcom/google/android/gms/internal/play_billing/X0;->a:I

    if-ltz v3, :cond_3f

    .line 134
    array-length v4, v15

    sub-int/2addr v4, v2

    if-gt v3, v4, :cond_3e

    if-nez v3, :cond_39

    .line 135
    sget-object v3, Lcom/google/android/gms/internal/play_billing/a1;->h:Lcom/google/android/gms/internal/play_billing/a1;

    invoke-interface {v13, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_27

    .line 136
    :cond_39
    invoke-static {v15, v2, v3}, Lcom/google/android/gms/internal/play_billing/a1;->k([BII)Lcom/google/android/gms/internal/play_billing/a1;

    move-result-object v4

    invoke-interface {v13, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :goto_26
    add-int/2addr v2, v3

    :goto_27
    if-ge v2, v11, :cond_3d

    .line 137
    invoke-static {v15, v2, v14}, Lcom/google/android/gms/internal/play_billing/f1;->N([BILcom/google/android/gms/internal/play_billing/X0;)I

    move-result v3

    iget v4, v14, Lcom/google/android/gms/internal/play_billing/X0;->a:I

    if-ne v12, v4, :cond_3d

    .line 138
    invoke-static {v15, v3, v14}, Lcom/google/android/gms/internal/play_billing/f1;->N([BILcom/google/android/gms/internal/play_billing/X0;)I

    move-result v2

    iget v3, v14, Lcom/google/android/gms/internal/play_billing/X0;->a:I

    if-ltz v3, :cond_3c

    .line 139
    array-length v4, v15

    sub-int/2addr v4, v2

    if-gt v3, v4, :cond_3b

    if-nez v3, :cond_3a

    .line 140
    sget-object v3, Lcom/google/android/gms/internal/play_billing/a1;->h:Lcom/google/android/gms/internal/play_billing/a1;

    .line 141
    invoke-interface {v13, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_27

    .line 142
    :cond_3a
    invoke-static {v15, v2, v3}, Lcom/google/android/gms/internal/play_billing/a1;->k([BII)Lcom/google/android/gms/internal/play_billing/a1;

    move-result-object v4

    invoke-interface {v13, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_26

    .line 143
    :cond_3b
    new-instance v2, Lcom/google/android/gms/internal/play_billing/p1;

    .line 144
    invoke-direct {v2, v1}, Lcom/google/android/gms/internal/play_billing/p1;-><init>(Ljava/lang/String;)V

    .line 145
    throw v2

    .line 146
    :cond_3c
    new-instance v1, Lcom/google/android/gms/internal/play_billing/p1;

    .line 147
    invoke-direct {v1, v6}, Lcom/google/android/gms/internal/play_billing/p1;-><init>(Ljava/lang/String;)V

    .line 148
    throw v1

    :cond_3d
    move v3, v8

    move/from16 v41, v9

    move v8, v11

    move v4, v12

    goto :goto_25

    .line 149
    :cond_3e
    new-instance v2, Lcom/google/android/gms/internal/play_billing/p1;

    .line 150
    invoke-direct {v2, v1}, Lcom/google/android/gms/internal/play_billing/p1;-><init>(Ljava/lang/String;)V

    .line 151
    throw v2

    .line 152
    :cond_3f
    new-instance v1, Lcom/google/android/gms/internal/play_billing/p1;

    .line 153
    invoke-direct {v1, v6}, Lcom/google/android/gms/internal/play_billing/p1;-><init>(Ljava/lang/String;)V

    .line 154
    throw v1

    :cond_40
    move v3, v8

    move/from16 v41, v9

    move v8, v11

    move v4, v12

    move-object/from16 v11, v23

    move-object/from16 v38, v25

    move/from16 v1, v26

    const/4 v9, 0x3

    move-object/from16 v23, p3

    move v12, v2

    move-object/from16 v46, v14

    move v14, v10

    move-object/from16 v10, v46

    goto/16 :goto_39

    :pswitch_11
    move/from16 v11, p4

    move v12, v3

    move v8, v4

    move/from16 v10, v37

    const/4 v1, 0x2

    const/16 v26, 0x1

    if-ne v5, v1, :cond_41

    .line 155
    invoke-virtual {v0, v9}, Lcom/google/android/gms/internal/play_billing/y1;->B(I)Lcom/google/android/gms/internal/play_billing/F1;

    move-result-object v2

    move v3, v1

    move v4, v8

    const/4 v1, 0x3

    move-object v8, v2

    move v2, v9

    move v9, v12

    move v5, v10

    move-object/from16 v6, v23

    move-object/from16 v10, p2

    move-object/from16 v23, p3

    move-object/from16 v38, v25

    move v11, v4

    move/from16 v39, v12

    move/from16 v12, p4

    move-object/from16 v14, p6

    .line 156
    invoke-static/range {v8 .. v14}, Lcom/google/android/gms/internal/play_billing/f1;->D(Lcom/google/android/gms/internal/play_billing/F1;I[BIILcom/google/android/gms/internal/play_billing/m1;Lcom/google/android/gms/internal/play_billing/X0;)I

    move-result v8

    move-object/from16 v10, p6

    move v9, v1

    move/from16 v41, v2

    move v12, v3

    move v3, v4

    move v14, v5

    move-object v11, v6

    move v2, v8

    move/from16 v4, v39

    const/4 v1, 0x1

    move/from16 v8, p4

    goto/16 :goto_3a

    :cond_41
    move-object/from16 v6, v23

    move-object/from16 v38, v25

    move-object/from16 v23, p3

    move-object v11, v6

    move v3, v8

    move/from16 v41, v9

    move v14, v10

    move v4, v12

    const/4 v9, 0x3

    move/from16 v8, p4

    move-object/from16 v10, p6

    move v12, v1

    move/from16 v1, v26

    goto/16 :goto_39

    :pswitch_12
    move/from16 v39, v3

    move v2, v9

    move-object/from16 v11, v23

    move-object/from16 v38, v25

    move/from16 v14, v37

    const/4 v1, 0x3

    const/4 v3, 0x2

    move-object/from16 v23, p3

    if-ne v5, v3, :cond_50

    const-wide/32 v8, 0x20000000

    and-long v8, v34, v8

    cmp-long v5, v8, v27

    if-nez v5, :cond_48

    move-object/from16 v10, p6

    .line 157
    invoke-static {v15, v4, v10}, Lcom/google/android/gms/internal/play_billing/f1;->N([BILcom/google/android/gms/internal/play_billing/X0;)I

    move-result v5

    iget v8, v10, Lcom/google/android/gms/internal/play_billing/X0;->a:I

    if-ltz v8, :cond_47

    if-nez v8, :cond_42

    move-object/from16 v9, v16

    .line 158
    invoke-interface {v13, v9}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :goto_28
    move/from16 v8, p4

    goto :goto_29

    :cond_42
    move-object/from16 v9, v16

    .line 159
    new-instance v12, Ljava/lang/String;

    .line 160
    sget-object v1, Lcom/google/android/gms/internal/play_billing/n1;->a:Ljava/nio/charset/Charset;

    invoke-direct {v12, v15, v5, v8, v1}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    .line 161
    invoke-interface {v13, v12}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int/2addr v5, v8

    goto :goto_28

    :goto_29
    if-ge v5, v8, :cond_46

    .line 162
    invoke-static {v15, v5, v10}, Lcom/google/android/gms/internal/play_billing/f1;->N([BILcom/google/android/gms/internal/play_billing/X0;)I

    move-result v1

    iget v12, v10, Lcom/google/android/gms/internal/play_billing/X0;->a:I

    move/from16 v3, v39

    if-ne v3, v12, :cond_45

    .line 163
    invoke-static {v15, v1, v10}, Lcom/google/android/gms/internal/play_billing/f1;->N([BILcom/google/android/gms/internal/play_billing/X0;)I

    move-result v5

    iget v1, v10, Lcom/google/android/gms/internal/play_billing/X0;->a:I

    if-ltz v1, :cond_44

    if-nez v1, :cond_43

    .line 164
    invoke-interface {v13, v9}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :goto_2a
    move/from16 v39, v3

    const/4 v3, 0x2

    goto :goto_29

    :cond_43
    new-instance v12, Ljava/lang/String;

    move/from16 p3, v2

    .line 165
    sget-object v2, Lcom/google/android/gms/internal/play_billing/n1;->a:Ljava/nio/charset/Charset;

    invoke-direct {v12, v15, v5, v1, v2}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    .line 166
    invoke-interface {v13, v12}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int/2addr v5, v1

    move/from16 v2, p3

    goto :goto_2a

    .line 167
    :cond_44
    new-instance v1, Lcom/google/android/gms/internal/play_billing/p1;

    .line 168
    invoke-direct {v1, v6}, Lcom/google/android/gms/internal/play_billing/p1;-><init>(Ljava/lang/String;)V

    .line 169
    throw v1

    :cond_45
    move/from16 p3, v2

    goto :goto_2b

    :cond_46
    move/from16 p3, v2

    move/from16 v3, v39

    :goto_2b
    move/from16 v41, p3

    move v2, v5

    :goto_2c
    const/4 v1, 0x1

    const/4 v9, 0x3

    :goto_2d
    const/4 v12, 0x2

    :goto_2e
    move/from16 v46, v4

    move v4, v3

    move/from16 v3, v46

    goto/16 :goto_3a

    .line 170
    :cond_47
    new-instance v1, Lcom/google/android/gms/internal/play_billing/p1;

    .line 171
    invoke-direct {v1, v6}, Lcom/google/android/gms/internal/play_billing/p1;-><init>(Ljava/lang/String;)V

    .line 172
    throw v1

    :cond_48
    move/from16 v8, p4

    move-object/from16 v10, p6

    move/from16 p3, v2

    move-object/from16 v9, v16

    move/from16 v3, v39

    .line 173
    invoke-static {v15, v4, v10}, Lcom/google/android/gms/internal/play_billing/f1;->N([BILcom/google/android/gms/internal/play_billing/X0;)I

    move-result v1

    iget v2, v10, Lcom/google/android/gms/internal/play_billing/X0;->a:I

    if-ltz v2, :cond_4f

    if-nez v2, :cond_49

    .line 174
    invoke-interface {v13, v9}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_30

    :cond_49
    add-int v5, v1, v2

    .line 175
    invoke-static {v15, v1, v5}, Lcom/google/android/gms/internal/play_billing/Q1;->d([BII)Z

    move-result v12

    if-eqz v12, :cond_4e

    .line 176
    new-instance v12, Ljava/lang/String;

    move/from16 v16, v5

    .line 177
    sget-object v5, Lcom/google/android/gms/internal/play_billing/n1;->a:Ljava/nio/charset/Charset;

    invoke-direct {v12, v15, v1, v2, v5}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    .line 178
    invoke-interface {v13, v12}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :goto_2f
    move/from16 v1, v16

    :goto_30
    if-ge v1, v8, :cond_4d

    .line 179
    invoke-static {v15, v1, v10}, Lcom/google/android/gms/internal/play_billing/f1;->N([BILcom/google/android/gms/internal/play_billing/X0;)I

    move-result v2

    iget v5, v10, Lcom/google/android/gms/internal/play_billing/X0;->a:I

    if-ne v3, v5, :cond_4d

    .line 180
    invoke-static {v15, v2, v10}, Lcom/google/android/gms/internal/play_billing/f1;->N([BILcom/google/android/gms/internal/play_billing/X0;)I

    move-result v1

    iget v2, v10, Lcom/google/android/gms/internal/play_billing/X0;->a:I

    if-ltz v2, :cond_4c

    if-nez v2, :cond_4a

    .line 181
    invoke-interface {v13, v9}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_30

    :cond_4a
    add-int v5, v1, v2

    .line 182
    invoke-static {v15, v1, v5}, Lcom/google/android/gms/internal/play_billing/Q1;->d([BII)Z

    move-result v12

    if-eqz v12, :cond_4b

    .line 183
    new-instance v12, Ljava/lang/String;

    move/from16 v16, v5

    .line 184
    sget-object v5, Lcom/google/android/gms/internal/play_billing/n1;->a:Ljava/nio/charset/Charset;

    invoke-direct {v12, v15, v1, v2, v5}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    .line 185
    invoke-interface {v13, v12}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_2f

    .line 186
    :cond_4b
    new-instance v1, Lcom/google/android/gms/internal/play_billing/p1;

    move-object/from16 v6, v32

    .line 187
    invoke-direct {v1, v6}, Lcom/google/android/gms/internal/play_billing/p1;-><init>(Ljava/lang/String;)V

    .line 188
    throw v1

    .line 189
    :cond_4c
    new-instance v1, Lcom/google/android/gms/internal/play_billing/p1;

    .line 190
    invoke-direct {v1, v6}, Lcom/google/android/gms/internal/play_billing/p1;-><init>(Ljava/lang/String;)V

    .line 191
    throw v1

    :cond_4d
    move/from16 v41, p3

    move v2, v1

    goto :goto_2c

    :cond_4e
    move-object/from16 v6, v32

    .line 192
    new-instance v1, Lcom/google/android/gms/internal/play_billing/p1;

    .line 193
    invoke-direct {v1, v6}, Lcom/google/android/gms/internal/play_billing/p1;-><init>(Ljava/lang/String;)V

    .line 194
    throw v1

    .line 195
    :cond_4f
    new-instance v1, Lcom/google/android/gms/internal/play_billing/p1;

    .line 196
    invoke-direct {v1, v6}, Lcom/google/android/gms/internal/play_billing/p1;-><init>(Ljava/lang/String;)V

    .line 197
    throw v1

    :cond_50
    move/from16 v8, p4

    move-object/from16 v10, p6

    move v9, v1

    move/from16 v41, v2

    move v12, v3

    move v3, v4

    move/from16 v4, v39

    :goto_31
    const/4 v1, 0x1

    goto/16 :goto_39

    :pswitch_13
    move/from16 v8, p4

    move-object v10, v14

    move-object/from16 v11, v23

    move-object/from16 v38, v25

    move/from16 v14, v37

    const/4 v2, 0x2

    move-object/from16 v23, p3

    move/from16 p3, v9

    const/4 v9, 0x3

    if-ne v5, v2, :cond_53

    .line 198
    invoke-static {v13}, LA2/h;->m(Lcom/google/android/gms/internal/play_billing/m1;)V

    .line 199
    invoke-static {v15, v4, v10}, Lcom/google/android/gms/internal/play_billing/f1;->N([BILcom/google/android/gms/internal/play_billing/X0;)I

    move-result v2

    iget v5, v10, Lcom/google/android/gms/internal/play_billing/X0;->a:I

    add-int/2addr v5, v2

    if-lt v2, v5, :cond_52

    if-ne v2, v5, :cond_51

    :goto_32
    move/from16 v41, p3

    :goto_33
    const/4 v1, 0x1

    goto/16 :goto_2d

    .line 200
    :cond_51
    new-instance v2, Lcom/google/android/gms/internal/play_billing/p1;

    .line 201
    invoke-direct {v2, v1}, Lcom/google/android/gms/internal/play_billing/p1;-><init>(Ljava/lang/String;)V

    .line 202
    throw v2

    .line 203
    :cond_52
    invoke-static {v15, v2, v10}, Lcom/google/android/gms/internal/play_billing/f1;->Q([BILcom/google/android/gms/internal/play_billing/X0;)I

    .line 204
    throw v21

    :cond_53
    if-eqz v5, :cond_55

    :cond_54
    move/from16 v41, p3

    const/4 v1, 0x1

    :goto_34
    const/4 v12, 0x2

    goto/16 :goto_1d

    .line 205
    :cond_55
    invoke-static {v13}, LA2/h;->m(Lcom/google/android/gms/internal/play_billing/m1;)V

    .line 206
    invoke-static {v15, v4, v10}, Lcom/google/android/gms/internal/play_billing/f1;->Q([BILcom/google/android/gms/internal/play_billing/X0;)I

    .line 207
    throw v21

    :pswitch_14
    move/from16 v8, p4

    move-object v10, v14

    move-object/from16 v11, v23

    move-object/from16 v38, v25

    move/from16 v14, v37

    const/4 v2, 0x2

    move-object/from16 v23, p3

    move/from16 p3, v9

    const/4 v9, 0x3

    if-ne v5, v2, :cond_59

    .line 208
    check-cast v13, Lcom/google/android/gms/internal/play_billing/j1;

    .line 209
    invoke-static {v15, v4, v10}, Lcom/google/android/gms/internal/play_billing/f1;->N([BILcom/google/android/gms/internal/play_billing/X0;)I

    move-result v2

    iget v5, v10, Lcom/google/android/gms/internal/play_billing/X0;->a:I

    add-int v6, v2, v5

    .line 210
    array-length v12, v15

    if-gt v6, v12, :cond_58

    .line 211
    invoke-virtual {v13}, Lcom/google/android/gms/internal/play_billing/j1;->size()I

    move-result v12

    div-int/lit8 v5, v5, 0x4

    add-int/2addr v5, v12

    invoke-virtual {v13, v5}, Lcom/google/android/gms/internal/play_billing/j1;->l(I)V

    :goto_35
    if-ge v2, v6, :cond_56

    .line 212
    invoke-static {v15, v2}, Lcom/google/android/gms/internal/play_billing/f1;->p([BI)I

    move-result v5

    invoke-virtual {v13, v5}, Lcom/google/android/gms/internal/play_billing/j1;->k(I)V

    add-int/lit8 v2, v2, 0x4

    goto :goto_35

    :cond_56
    if-ne v2, v6, :cond_57

    goto :goto_32

    .line 213
    :cond_57
    new-instance v2, Lcom/google/android/gms/internal/play_billing/p1;

    .line 214
    invoke-direct {v2, v1}, Lcom/google/android/gms/internal/play_billing/p1;-><init>(Ljava/lang/String;)V

    .line 215
    throw v2

    .line 216
    :cond_58
    new-instance v2, Lcom/google/android/gms/internal/play_billing/p1;

    .line 217
    invoke-direct {v2, v1}, Lcom/google/android/gms/internal/play_billing/p1;-><init>(Ljava/lang/String;)V

    .line 218
    throw v2

    :cond_59
    const/4 v1, 0x5

    if-ne v5, v1, :cond_54

    add-int/lit8 v1, v4, 0x4

    .line 219
    check-cast v13, Lcom/google/android/gms/internal/play_billing/j1;

    .line 220
    invoke-static {v15, v4}, Lcom/google/android/gms/internal/play_billing/f1;->p([BI)I

    move-result v2

    invoke-virtual {v13, v2}, Lcom/google/android/gms/internal/play_billing/j1;->k(I)V

    :goto_36
    if-ge v1, v8, :cond_5a

    .line 221
    invoke-static {v15, v1, v10}, Lcom/google/android/gms/internal/play_billing/f1;->N([BILcom/google/android/gms/internal/play_billing/X0;)I

    move-result v2

    iget v5, v10, Lcom/google/android/gms/internal/play_billing/X0;->a:I

    if-ne v3, v5, :cond_5a

    .line 222
    invoke-static {v15, v2}, Lcom/google/android/gms/internal/play_billing/f1;->p([BI)I

    move-result v1

    invoke-virtual {v13, v1}, Lcom/google/android/gms/internal/play_billing/j1;->k(I)V

    add-int/lit8 v1, v2, 0x4

    goto :goto_36

    :cond_5a
    move/from16 v41, p3

    move v2, v1

    goto/16 :goto_33

    :pswitch_15
    move/from16 v8, p4

    move-object v10, v14

    move-object/from16 v11, v23

    move-object/from16 v38, v25

    move/from16 v14, v37

    const/4 v2, 0x2

    move-object/from16 v23, p3

    move/from16 p3, v9

    const/4 v9, 0x3

    if-ne v5, v2, :cond_5c

    .line 223
    invoke-static {v13}, LA2/h;->m(Lcom/google/android/gms/internal/play_billing/m1;)V

    .line 224
    invoke-static {v15, v4, v10}, Lcom/google/android/gms/internal/play_billing/f1;->N([BILcom/google/android/gms/internal/play_billing/X0;)I

    move-result v2

    iget v3, v10, Lcom/google/android/gms/internal/play_billing/X0;->a:I

    add-int/2addr v2, v3

    .line 225
    array-length v3, v15

    if-le v2, v3, :cond_5b

    new-instance v2, Lcom/google/android/gms/internal/play_billing/p1;

    .line 226
    invoke-direct {v2, v1}, Lcom/google/android/gms/internal/play_billing/p1;-><init>(Ljava/lang/String;)V

    .line 227
    throw v2

    .line 228
    :cond_5b
    throw v21

    :cond_5c
    const/4 v12, 0x1

    if-eq v5, v12, :cond_5d

    move/from16 v41, p3

    move v1, v12

    goto/16 :goto_34

    .line 229
    :cond_5d
    invoke-static {v13}, LA2/h;->m(Lcom/google/android/gms/internal/play_billing/m1;)V

    .line 230
    invoke-static {v15, v4}, Lcom/google/android/gms/internal/play_billing/f1;->T([BI)J

    throw v21

    :pswitch_16
    move/from16 v8, p4

    move-object v10, v14

    move-object/from16 v11, v23

    move-object/from16 v38, v25

    move/from16 v14, v37

    const/4 v6, 0x2

    const/4 v12, 0x1

    move-object/from16 v23, p3

    move/from16 p3, v9

    const/4 v9, 0x3

    if-ne v5, v6, :cond_5e

    .line 231
    invoke-static {v15, v4, v13, v10}, Lcom/google/android/gms/internal/play_billing/f1;->I([BILcom/google/android/gms/internal/play_billing/m1;Lcom/google/android/gms/internal/play_billing/X0;)I

    move-result v1

    move/from16 v41, p3

    move v2, v1

    move v1, v12

    move v12, v6

    goto/16 :goto_2e

    :cond_5e
    if-nez v5, :cond_5f

    move v1, v3

    move/from16 v5, p3

    move-object/from16 v2, p2

    move v12, v6

    move v6, v3

    move v3, v4

    move/from16 v40, v4

    move/from16 v4, p4

    move/from16 v41, v5

    move-object v5, v13

    move v13, v6

    move-object/from16 v6, p6

    .line 232
    invoke-static/range {v1 .. v6}, Lcom/google/android/gms/internal/play_billing/f1;->P(I[BIILcom/google/android/gms/internal/play_billing/m1;Lcom/google/android/gms/internal/play_billing/X0;)I

    move-result v1

    move v2, v1

    move v4, v13

    move/from16 v3, v40

    :goto_37
    const/4 v1, 0x1

    goto/16 :goto_3a

    :cond_5f
    move/from16 v41, p3

    move v12, v6

    const/4 v1, 0x1

    goto/16 :goto_1d

    :pswitch_17
    move/from16 v8, p4

    move/from16 v40, v4

    move/from16 v41, v9

    move-object v10, v14

    move-object/from16 v11, v23

    move-object/from16 v38, v25

    move/from16 v14, v37

    const/4 v9, 0x3

    const/4 v12, 0x2

    move-object/from16 v23, p3

    move v4, v3

    if-ne v5, v12, :cond_62

    .line 233
    invoke-static {v13}, LA2/h;->m(Lcom/google/android/gms/internal/play_billing/m1;)V

    move/from16 v3, v40

    .line 234
    invoke-static {v15, v3, v10}, Lcom/google/android/gms/internal/play_billing/f1;->N([BILcom/google/android/gms/internal/play_billing/X0;)I

    move-result v2

    iget v5, v10, Lcom/google/android/gms/internal/play_billing/X0;->a:I

    add-int/2addr v5, v2

    if-lt v2, v5, :cond_61

    if-ne v2, v5, :cond_60

    goto :goto_37

    .line 235
    :cond_60
    new-instance v2, Lcom/google/android/gms/internal/play_billing/p1;

    .line 236
    invoke-direct {v2, v1}, Lcom/google/android/gms/internal/play_billing/p1;-><init>(Ljava/lang/String;)V

    .line 237
    throw v2

    .line 238
    :cond_61
    invoke-static {v15, v2, v10}, Lcom/google/android/gms/internal/play_billing/f1;->Q([BILcom/google/android/gms/internal/play_billing/X0;)I

    .line 239
    throw v21

    :cond_62
    move/from16 v3, v40

    if-eqz v5, :cond_63

    :goto_38
    goto/16 :goto_31

    .line 240
    :cond_63
    invoke-static {v13}, LA2/h;->m(Lcom/google/android/gms/internal/play_billing/m1;)V

    .line 241
    invoke-static {v15, v3, v10}, Lcom/google/android/gms/internal/play_billing/f1;->Q([BILcom/google/android/gms/internal/play_billing/X0;)I

    .line 242
    throw v21

    :pswitch_18
    move/from16 v8, p4

    move/from16 v41, v9

    move-object v10, v14

    move-object/from16 v11, v23

    move-object/from16 v38, v25

    move/from16 v14, v37

    const/4 v9, 0x3

    const/4 v12, 0x2

    move-object/from16 v23, p3

    move/from16 v46, v4

    move v4, v3

    move/from16 v3, v46

    if-ne v5, v12, :cond_65

    .line 243
    invoke-static {v13}, LA2/h;->m(Lcom/google/android/gms/internal/play_billing/m1;)V

    .line 244
    invoke-static {v15, v3, v10}, Lcom/google/android/gms/internal/play_billing/f1;->N([BILcom/google/android/gms/internal/play_billing/X0;)I

    move-result v2

    iget v3, v10, Lcom/google/android/gms/internal/play_billing/X0;->a:I

    add-int/2addr v2, v3

    .line 245
    array-length v3, v15

    if-le v2, v3, :cond_64

    new-instance v2, Lcom/google/android/gms/internal/play_billing/p1;

    .line 246
    invoke-direct {v2, v1}, Lcom/google/android/gms/internal/play_billing/p1;-><init>(Ljava/lang/String;)V

    .line 247
    throw v2

    .line 248
    :cond_64
    throw v21

    :cond_65
    const/4 v1, 0x5

    if-eq v5, v1, :cond_66

    goto :goto_38

    .line 249
    :cond_66
    invoke-static {v13}, LA2/h;->m(Lcom/google/android/gms/internal/play_billing/m1;)V

    .line 250
    invoke-static {v15, v3}, Lcom/google/android/gms/internal/play_billing/f1;->p([BI)I

    move-result v1

    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 251
    throw v21

    :pswitch_19
    move/from16 v8, p4

    move/from16 v41, v9

    move-object v10, v14

    move-object/from16 v11, v23

    move-object/from16 v38, v25

    move/from16 v14, v37

    const/4 v9, 0x3

    const/4 v12, 0x2

    move-object/from16 v23, p3

    move/from16 v46, v4

    move v4, v3

    move/from16 v3, v46

    if-ne v5, v12, :cond_68

    .line 252
    invoke-static {v13}, LA2/h;->m(Lcom/google/android/gms/internal/play_billing/m1;)V

    .line 253
    invoke-static {v15, v3, v10}, Lcom/google/android/gms/internal/play_billing/f1;->N([BILcom/google/android/gms/internal/play_billing/X0;)I

    move-result v2

    iget v3, v10, Lcom/google/android/gms/internal/play_billing/X0;->a:I

    add-int/2addr v2, v3

    .line 254
    array-length v3, v15

    if-le v2, v3, :cond_67

    new-instance v2, Lcom/google/android/gms/internal/play_billing/p1;

    .line 255
    invoke-direct {v2, v1}, Lcom/google/android/gms/internal/play_billing/p1;-><init>(Ljava/lang/String;)V

    .line 256
    throw v2

    .line 257
    :cond_67
    throw v21

    :cond_68
    const/4 v1, 0x1

    if-eq v5, v1, :cond_6a

    :goto_39
    move v2, v3

    :goto_3a
    if-eq v2, v3, :cond_69

    move/from16 v6, p5

    move/from16 v18, v4

    move v5, v8

    move-object v3, v10

    move/from16 v16, v19

    move-object/from16 v13, v38

    move/from16 v10, v41

    move v8, v2

    move v2, v9

    move v9, v14

    move v14, v1

    goto/16 :goto_0

    :cond_69
    move v8, v4

    move/from16 v16, v9

    move-object v13, v10

    move-object/from16 v45, v11

    move v3, v14

    move/from16 v10, v41

    move/from16 v11, p5

    move v9, v1

    move v4, v2

    goto/16 :goto_4d

    .line 258
    :cond_6a
    invoke-static {v13}, LA2/h;->m(Lcom/google/android/gms/internal/play_billing/m1;)V

    .line 259
    invoke-static {v15, v3}, Lcom/google/android/gms/internal/play_billing/f1;->T([BI)J

    move-result-wide v1

    invoke-static {v1, v2}, Ljava/lang/Double;->longBitsToDouble(J)D

    .line 260
    throw v21

    :cond_6b
    move-object v6, v1

    move/from16 v41, v9

    move-object v9, v10

    move-object/from16 v38, v11

    move-wide/from16 v42, v12

    move-object v10, v14

    move/from16 v8, v16

    move-object/from16 v11, v23

    move/from16 v14, v37

    const/4 v12, 0x2

    move-object/from16 v23, p3

    move/from16 v1, p4

    move/from16 v46, v4

    move v4, v3

    move/from16 v3, v46

    const/16 v13, 0x32

    if-ne v2, v13, :cond_6e

    if-ne v5, v12, :cond_6d

    .line 261
    sget-object v1, Lcom/google/android/gms/internal/play_billing/y1;->k:Lsun/misc/Unsafe;

    move/from16 v13, v41

    const/4 v2, 0x3

    .line 262
    div-int/lit8 v12, v13, 0x3

    add-int/2addr v12, v12

    aget-object v2, v23, v12

    move-wide/from16 v5, v42

    .line 263
    invoke-virtual {v1, v7, v5, v6}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v3

    .line 264
    move-object v4, v3

    check-cast v4, Lcom/google/android/gms/internal/play_billing/u1;

    invoke-virtual {v4}, Lcom/google/android/gms/internal/play_billing/u1;->d()Z

    move-result v4

    if-nez v4, :cond_6c

    invoke-static {}, Lcom/google/android/gms/internal/play_billing/u1;->a()Lcom/google/android/gms/internal/play_billing/u1;

    move-result-object v4

    .line 265
    invoke-virtual {v4}, Lcom/google/android/gms/internal/play_billing/u1;->b()Lcom/google/android/gms/internal/play_billing/u1;

    move-result-object v4

    .line 266
    invoke-static {v4, v3}, Lcom/google/android/gms/internal/play_billing/g1;->c(Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/android/gms/internal/play_billing/u1;

    .line 267
    invoke-virtual {v1, v7, v5, v6, v4}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 268
    :cond_6c
    invoke-static {v2}, LA2/h;->o(Ljava/lang/Object;)V

    .line 269
    throw v21

    :cond_6d
    move/from16 v13, v41

    const/4 v2, 0x3

    :goto_3b
    move/from16 v16, v2

    move v8, v4

    move-object/from16 v45, v11

    const/4 v9, 0x1

    move/from16 v11, p5

    move v4, v3

    move v3, v14

    move/from16 v46, v13

    move-object v13, v10

    move/from16 v10, v46

    goto/16 :goto_4d

    :cond_6e
    move-object/from16 v32, v6

    move-object/from16 v25, v11

    move/from16 v13, v41

    move-wide/from16 v10, v42

    const/4 v6, 0x3

    add-int/lit8 v16, v13, 0x2

    sget-object v12, Lcom/google/android/gms/internal/play_billing/y1;->k:Lsun/misc/Unsafe;

    .line 270
    aget v16, v20, v16

    const v6, 0xfffff

    and-int v1, v16, v6

    int-to-long v6, v1

    packed-switch v2, :pswitch_data_2

    move-object/from16 v7, p1

    move/from16 v44, v4

    move/from16 p3, v13

    move-object/from16 v45, v25

    const/4 v9, 0x1

    const/16 v16, 0x3

    move-object/from16 v13, p6

    move v4, v3

    move v3, v14

    goto/16 :goto_4b

    :pswitch_1a
    const/4 v6, 0x3

    if-ne v5, v6, :cond_6f

    and-int/lit8 v1, v4, -0x8

    or-int/lit8 v1, v1, 0x4

    move-object/from16 v7, p1

    .line 271
    invoke-virtual {v0, v7, v14, v13}, Lcom/google/android/gms/internal/play_billing/y1;->D(Ljava/lang/Object;II)Ljava/lang/Object;

    move-result-object v2

    .line 272
    invoke-virtual {v0, v13}, Lcom/google/android/gms/internal/play_billing/y1;->B(I)Lcom/google/android/gms/internal/play_billing/F1;

    move-result-object v9

    move-object v8, v2

    move-object/from16 v5, p6

    move-object/from16 v10, p2

    move-object/from16 v12, v25

    move v11, v3

    move-object v6, v12

    move/from16 v12, p4

    move/from16 v31, v4

    move v4, v13

    move v13, v1

    move v1, v14

    move-object/from16 v14, p6

    .line 273
    invoke-static/range {v8 .. v14}, Lcom/google/android/gms/internal/play_billing/f1;->R(Ljava/lang/Object;Lcom/google/android/gms/internal/play_billing/F1;[BIIILcom/google/android/gms/internal/play_billing/X0;)I

    move-result v8

    .line 274
    invoke-virtual {v0, v7, v1, v4, v2}, Lcom/google/android/gms/internal/play_billing/y1;->n(Ljava/lang/Object;IILjava/lang/Object;)V

    move/from16 p3, v4

    move-object v13, v5

    move-object/from16 v45, v6

    :goto_3c
    move/from16 v44, v31

    :goto_3d
    const/4 v9, 0x1

    const/16 v16, 0x3

    move v4, v3

    move v3, v1

    goto/16 :goto_4c

    :cond_6f
    move-object/from16 v7, p1

    move/from16 v31, v4

    move v4, v3

    move/from16 v16, v6

    move/from16 p3, v13

    move v3, v14

    move-object/from16 v45, v25

    move/from16 v44, v31

    const/4 v9, 0x1

    move-object/from16 v13, p6

    goto/16 :goto_4b

    :pswitch_1b
    move/from16 v31, v4

    move-wide v8, v6

    move v4, v13

    move v1, v14

    move-object/from16 v6, v25

    move-object/from16 v7, p1

    move-object/from16 v13, p6

    if-nez v5, :cond_70

    .line 275
    invoke-static {v15, v3, v13}, Lcom/google/android/gms/internal/play_billing/f1;->Q([BILcom/google/android/gms/internal/play_billing/X0;)I

    move-result v2

    move-object/from16 v25, v6

    iget-wide v5, v13, Lcom/google/android/gms/internal/play_billing/X0;->b:J

    .line 276
    invoke-static {v5, v6}, Lcom/google/android/gms/internal/play_billing/f1;->w(J)J

    move-result-wide v5

    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v5

    invoke-virtual {v12, v7, v10, v11, v5}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 277
    invoke-virtual {v12, v7, v8, v9, v1}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    :goto_3e
    move v8, v2

    move/from16 p3, v4

    move-object/from16 v45, v25

    goto :goto_3c

    :cond_70
    move/from16 p3, v4

    move-object/from16 v45, v6

    :goto_3f
    move/from16 v44, v31

    :goto_40
    const/4 v9, 0x1

    const/16 v16, 0x3

    :goto_41
    move v4, v3

    move v3, v1

    goto/16 :goto_4b

    :pswitch_1c
    move/from16 v31, v4

    move-wide v8, v6

    move v4, v13

    move v1, v14

    move-object/from16 v7, p1

    move-object/from16 v13, p6

    if-nez v5, :cond_71

    .line 278
    invoke-static {v15, v3, v13}, Lcom/google/android/gms/internal/play_billing/f1;->N([BILcom/google/android/gms/internal/play_billing/X0;)I

    move-result v2

    iget v5, v13, Lcom/google/android/gms/internal/play_billing/X0;->a:I

    .line 279
    invoke-static {v5}, Lcom/google/android/gms/internal/play_billing/f1;->o(I)I

    move-result v5

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v12, v7, v10, v11, v5}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 280
    invoke-virtual {v12, v7, v8, v9, v1}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    goto :goto_3e

    :cond_71
    move/from16 p3, v4

    move-object/from16 v45, v25

    goto :goto_3f

    :pswitch_1d
    move/from16 v31, v4

    move-wide v8, v6

    move v4, v13

    move v1, v14

    move-object/from16 v7, p1

    move-object/from16 v13, p6

    if-nez v5, :cond_71

    .line 281
    invoke-static {v15, v3, v13}, Lcom/google/android/gms/internal/play_billing/f1;->N([BILcom/google/android/gms/internal/play_billing/X0;)I

    move-result v2

    iget v5, v13, Lcom/google/android/gms/internal/play_billing/X0;->a:I

    .line 282
    invoke-virtual {v0, v4}, Lcom/google/android/gms/internal/play_billing/y1;->A(I)Lcom/google/android/gms/internal/play_billing/k1;

    move-result-object v6

    if-eqz v6, :cond_72

    invoke-interface {v6, v5}, Lcom/google/android/gms/internal/play_billing/k1;->a(I)Z

    move-result v6

    if-eqz v6, :cond_73

    :cond_72
    move-object/from16 v14, v25

    move/from16 v6, v31

    goto :goto_42

    .line 283
    :cond_73
    move-object v6, v7

    check-cast v6, Lcom/google/android/gms/internal/play_billing/i1;

    iget-object v8, v6, Lcom/google/android/gms/internal/play_billing/i1;->zzc:Lcom/google/android/gms/internal/play_billing/J1;

    move-object/from16 v14, v25

    if-ne v8, v14, :cond_74

    invoke-static {}, Lcom/google/android/gms/internal/play_billing/J1;->b()Lcom/google/android/gms/internal/play_billing/J1;

    move-result-object v8

    .line 284
    iput-object v8, v6, Lcom/google/android/gms/internal/play_billing/i1;->zzc:Lcom/google/android/gms/internal/play_billing/J1;

    :cond_74
    int-to-long v5, v5

    .line 285
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v5

    move/from16 v6, v31

    invoke-virtual {v8, v6, v5}, Lcom/google/android/gms/internal/play_billing/J1;->c(ILjava/lang/Object;)V

    goto :goto_43

    .line 286
    :goto_42
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v12, v7, v10, v11, v5}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 287
    invoke-virtual {v12, v7, v8, v9, v1}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    :goto_43
    move v8, v2

    move/from16 p3, v4

    :goto_44
    move/from16 v44, v6

    move-object/from16 v45, v14

    goto/16 :goto_3d

    :pswitch_1e
    move-wide v8, v6

    move v1, v14

    move-object/from16 v14, v25

    const/4 v2, 0x2

    move-object/from16 v7, p1

    move v6, v4

    move v4, v13

    move-object/from16 v13, p6

    if-ne v5, v2, :cond_75

    .line 288
    invoke-static {v15, v3, v13}, Lcom/google/android/gms/internal/play_billing/f1;->c([BILcom/google/android/gms/internal/play_billing/X0;)I

    move-result v5

    iget-object v2, v13, Lcom/google/android/gms/internal/play_billing/X0;->c:Ljava/lang/Object;

    .line 289
    invoke-virtual {v12, v7, v10, v11, v2}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 290
    invoke-virtual {v12, v7, v8, v9, v1}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    move/from16 p3, v4

    move v8, v5

    goto :goto_44

    :cond_75
    move/from16 p3, v4

    move/from16 v44, v6

    move-object/from16 v45, v14

    goto/16 :goto_40

    :pswitch_1f
    move-object/from16 v7, p1

    move v6, v4

    move v4, v13

    move v1, v14

    move-object/from16 v14, v25

    const/4 v2, 0x2

    move-object/from16 v13, p6

    if-ne v5, v2, :cond_76

    .line 291
    invoke-virtual {v0, v7, v1, v4}, Lcom/google/android/gms/internal/play_billing/y1;->D(Ljava/lang/Object;II)Ljava/lang/Object;

    move-result-object v8

    .line 292
    invoke-virtual {v0, v4}, Lcom/google/android/gms/internal/play_billing/y1;->B(I)Lcom/google/android/gms/internal/play_billing/F1;

    move-result-object v5

    move/from16 v9, p4

    move v10, v1

    move-object v1, v8

    move v11, v2

    move-object v2, v5

    move v12, v3

    move-object/from16 v3, p2

    move v5, v4

    move v4, v12

    move-object/from16 v25, v14

    move v14, v5

    move/from16 v5, p4

    move/from16 v44, v6

    move-object/from16 v45, v25

    const/16 v16, 0x3

    move-object/from16 v6, p6

    .line 293
    invoke-static/range {v1 .. v6}, Lcom/google/android/gms/internal/play_billing/f1;->S(Ljava/lang/Object;Lcom/google/android/gms/internal/play_billing/F1;[BIILcom/google/android/gms/internal/play_billing/X0;)I

    move-result v1

    .line 294
    invoke-virtual {v0, v7, v10, v14, v8}, Lcom/google/android/gms/internal/play_billing/y1;->n(Ljava/lang/Object;IILjava/lang/Object;)V

    move v8, v1

    move v3, v10

    move/from16 p3, v14

    :goto_45
    const/4 v9, 0x1

    goto/16 :goto_4c

    :cond_76
    move/from16 v9, p4

    move/from16 v44, v6

    move-object/from16 v45, v14

    const/16 v16, 0x3

    move/from16 p3, v4

    const/4 v9, 0x1

    goto/16 :goto_41

    :pswitch_20
    move/from16 v44, v4

    move-wide v1, v6

    move/from16 p3, v13

    move-object/from16 v45, v25

    const/16 v16, 0x3

    move-object/from16 v7, p1

    move/from16 v6, p4

    move-object/from16 v13, p6

    move v4, v3

    move v3, v14

    const/4 v14, 0x2

    if-ne v5, v14, :cond_7a

    .line 295
    invoke-static {v15, v4, v13}, Lcom/google/android/gms/internal/play_billing/f1;->N([BILcom/google/android/gms/internal/play_billing/X0;)I

    move-result v5

    iget v14, v13, Lcom/google/android/gms/internal/play_billing/X0;->a:I

    if-nez v14, :cond_77

    .line 296
    invoke-virtual {v12, v7, v10, v11, v9}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    goto :goto_47

    :cond_77
    and-int v8, v8, v26

    add-int v9, v5, v14

    if-eqz v8, :cond_79

    .line 297
    invoke-static {v15, v5, v9}, Lcom/google/android/gms/internal/play_billing/Q1;->d([BII)Z

    move-result v8

    if-eqz v8, :cond_78

    goto :goto_46

    .line 298
    :cond_78
    new-instance v1, Lcom/google/android/gms/internal/play_billing/p1;

    move-object/from16 v2, v32

    .line 299
    invoke-direct {v1, v2}, Lcom/google/android/gms/internal/play_billing/p1;-><init>(Ljava/lang/String;)V

    .line 300
    throw v1

    .line 301
    :cond_79
    :goto_46
    new-instance v8, Ljava/lang/String;

    .line 302
    sget-object v6, Lcom/google/android/gms/internal/play_billing/n1;->a:Ljava/nio/charset/Charset;

    invoke-direct {v8, v15, v5, v14, v6}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    .line 303
    invoke-virtual {v12, v7, v10, v11, v8}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    move v5, v9

    .line 304
    :goto_47
    invoke-virtual {v12, v7, v1, v2, v3}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    :goto_48
    move v8, v5

    goto :goto_45

    :cond_7a
    const/4 v9, 0x1

    goto/16 :goto_4b

    :pswitch_21
    move/from16 v44, v4

    move-wide v1, v6

    move/from16 p3, v13

    move-object/from16 v45, v25

    const/16 v16, 0x3

    move-object/from16 v7, p1

    move-object/from16 v13, p6

    move v4, v3

    move v3, v14

    if-nez v5, :cond_7a

    .line 305
    invoke-static {v15, v4, v13}, Lcom/google/android/gms/internal/play_billing/f1;->Q([BILcom/google/android/gms/internal/play_billing/X0;)I

    move-result v5

    iget-wide v8, v13, Lcom/google/android/gms/internal/play_billing/X0;->b:J

    cmp-long v6, v8, v27

    if-eqz v6, :cond_7b

    const/4 v14, 0x1

    goto :goto_49

    :cond_7b
    move/from16 v14, v24

    .line 306
    :goto_49
    invoke-static {v14}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v6

    invoke-virtual {v12, v7, v10, v11, v6}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 307
    invoke-virtual {v12, v7, v1, v2, v3}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    goto :goto_48

    :pswitch_22
    move/from16 v44, v4

    move-wide v1, v6

    move/from16 p3, v13

    move-object/from16 v45, v25

    const/4 v6, 0x5

    const/16 v16, 0x3

    move-object/from16 v7, p1

    move-object/from16 v13, p6

    move v4, v3

    move v3, v14

    if-ne v5, v6, :cond_7a

    add-int/lit8 v5, v4, 0x4

    .line 308
    invoke-static {v15, v4}, Lcom/google/android/gms/internal/play_billing/f1;->p([BI)I

    move-result v6

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v12, v7, v10, v11, v6}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 309
    invoke-virtual {v12, v7, v1, v2, v3}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    goto :goto_48

    :pswitch_23
    move/from16 v44, v4

    move-wide v1, v6

    move/from16 p3, v13

    move-object/from16 v45, v25

    const/4 v9, 0x1

    const/16 v16, 0x3

    move-object/from16 v7, p1

    move-object/from16 v13, p6

    move v4, v3

    move v3, v14

    if-ne v5, v9, :cond_7c

    add-int/lit8 v5, v4, 0x8

    .line 310
    invoke-static {v15, v4}, Lcom/google/android/gms/internal/play_billing/f1;->T([BI)J

    move-result-wide v25

    invoke-static/range {v25 .. v26}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v6

    invoke-virtual {v12, v7, v10, v11, v6}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 311
    invoke-virtual {v12, v7, v1, v2, v3}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    :goto_4a
    move v8, v5

    goto/16 :goto_4c

    :pswitch_24
    move/from16 v44, v4

    move-wide v1, v6

    move/from16 p3, v13

    move-object/from16 v45, v25

    const/4 v9, 0x1

    const/16 v16, 0x3

    move-object/from16 v7, p1

    move-object/from16 v13, p6

    move v4, v3

    move v3, v14

    if-nez v5, :cond_7c

    .line 312
    invoke-static {v15, v4, v13}, Lcom/google/android/gms/internal/play_billing/f1;->N([BILcom/google/android/gms/internal/play_billing/X0;)I

    move-result v5

    iget v6, v13, Lcom/google/android/gms/internal/play_billing/X0;->a:I

    .line 313
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v12, v7, v10, v11, v6}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 314
    invoke-virtual {v12, v7, v1, v2, v3}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    goto :goto_4a

    :pswitch_25
    move/from16 v44, v4

    move-wide v1, v6

    move/from16 p3, v13

    move-object/from16 v45, v25

    const/4 v9, 0x1

    const/16 v16, 0x3

    move-object/from16 v7, p1

    move-object/from16 v13, p6

    move v4, v3

    move v3, v14

    if-nez v5, :cond_7c

    .line 315
    invoke-static {v15, v4, v13}, Lcom/google/android/gms/internal/play_billing/f1;->Q([BILcom/google/android/gms/internal/play_billing/X0;)I

    move-result v5

    move v8, v5

    iget-wide v5, v13, Lcom/google/android/gms/internal/play_billing/X0;->b:J

    .line 316
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v5

    invoke-virtual {v12, v7, v10, v11, v5}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 317
    invoke-virtual {v12, v7, v1, v2, v3}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    goto :goto_4c

    :pswitch_26
    move/from16 v44, v4

    move-wide v1, v6

    move/from16 p3, v13

    move-object/from16 v45, v25

    const/4 v6, 0x5

    const/4 v9, 0x1

    const/16 v16, 0x3

    move-object/from16 v7, p1

    move-object/from16 v13, p6

    move v4, v3

    move v3, v14

    if-ne v5, v6, :cond_7c

    add-int/lit8 v5, v4, 0x4

    .line 318
    invoke-static {v15, v4}, Lcom/google/android/gms/internal/play_billing/f1;->p([BI)I

    move-result v6

    invoke-static {v6}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v6

    .line 319
    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v6

    invoke-virtual {v12, v7, v10, v11, v6}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 320
    invoke-virtual {v12, v7, v1, v2, v3}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    goto :goto_4a

    :pswitch_27
    move/from16 v44, v4

    move-wide v1, v6

    move/from16 p3, v13

    move-object/from16 v45, v25

    const/4 v9, 0x1

    const/16 v16, 0x3

    move-object/from16 v7, p1

    move-object/from16 v13, p6

    move v4, v3

    move v3, v14

    if-ne v5, v9, :cond_7c

    add-int/lit8 v5, v4, 0x8

    .line 321
    invoke-static {v15, v4}, Lcom/google/android/gms/internal/play_billing/f1;->T([BI)J

    move-result-wide v25

    invoke-static/range {v25 .. v26}, Ljava/lang/Double;->longBitsToDouble(J)D

    move-result-wide v25

    .line 322
    invoke-static/range {v25 .. v26}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v6

    invoke-virtual {v12, v7, v10, v11, v6}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 323
    invoke-virtual {v12, v7, v1, v2, v3}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    goto/16 :goto_4a

    :cond_7c
    :goto_4b
    move v8, v4

    :goto_4c
    move/from16 v10, p3

    if-eq v8, v4, :cond_7d

    move/from16 v5, p4

    move/from16 v6, p5

    move v14, v9

    move/from16 v2, v16

    move/from16 v16, v19

    move/from16 v18, v44

    move v9, v3

    move-object v3, v13

    move-object/from16 v13, v38

    goto/16 :goto_0

    :cond_7d
    move/from16 v11, p5

    move v4, v8

    move/from16 v8, v44

    :goto_4d
    if-ne v8, v11, :cond_7e

    if-eqz v11, :cond_7e

    move/from16 v14, p4

    move v3, v8

    move/from16 v2, v17

    move/from16 v1, v19

    move v8, v4

    :goto_4e
    const v4, 0xfffff

    goto :goto_4f

    .line 324
    :cond_7e
    move-object v1, v7

    check-cast v1, Lcom/google/android/gms/internal/play_billing/i1;

    iget-object v2, v1, Lcom/google/android/gms/internal/play_billing/i1;->zzc:Lcom/google/android/gms/internal/play_billing/J1;

    move-object/from16 v5, v45

    if-ne v2, v5, :cond_7f

    invoke-static {}, Lcom/google/android/gms/internal/play_billing/J1;->b()Lcom/google/android/gms/internal/play_billing/J1;

    move-result-object v2

    .line 325
    iput-object v2, v1, Lcom/google/android/gms/internal/play_billing/i1;->zzc:Lcom/google/android/gms/internal/play_billing/J1;

    :cond_7f
    move-object v5, v2

    move v1, v8

    move-object/from16 v2, p2

    move v12, v3

    move v3, v4

    move/from16 v4, p4

    move/from16 v14, p4

    move-object/from16 v6, p6

    .line 326
    invoke-static/range {v1 .. v6}, Lcom/google/android/gms/internal/play_billing/f1;->L(I[BIILcom/google/android/gms/internal/play_billing/J1;Lcom/google/android/gms/internal/play_billing/X0;)I

    move-result v1

    move/from16 v18, v8

    move v6, v11

    move-object v3, v13

    move v5, v14

    move/from16 v2, v16

    move/from16 v16, v19

    move-object/from16 v13, v38

    move v8, v1

    move v14, v9

    move v9, v12

    goto/16 :goto_0

    :cond_80
    move-object/from16 v20, v1

    move-object/from16 v23, v11

    move-object/from16 v38, v13

    move v9, v14

    move/from16 v19, v16

    move/from16 v16, v2

    move v14, v5

    move v11, v6

    move/from16 v2, v17

    move/from16 v3, v18

    move/from16 v1, v19

    goto :goto_4e

    :goto_4f
    if-eq v1, v4, :cond_81

    int-to-long v5, v1

    move-object/from16 v1, v38

    .line 327
    invoke-virtual {v1, v7, v5, v6, v2}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    :cond_81
    iget v1, v0, Lcom/google/android/gms/internal/play_billing/y1;->g:I

    :goto_50
    iget v2, v0, Lcom/google/android/gms/internal/play_billing/y1;->h:I

    if-ge v1, v2, :cond_84

    iget-object v2, v0, Lcom/google/android/gms/internal/play_billing/y1;->f:[I

    .line 328
    aget v2, v2, v1

    .line 329
    aget v5, v20, v2

    .line 330
    invoke-virtual {v0, v2}, Lcom/google/android/gms/internal/play_billing/y1;->y(I)I

    move-result v5

    and-int/2addr v5, v4

    int-to-long v5, v5

    .line 331
    invoke-static {v5, v6, v7}, Lcom/google/android/gms/internal/play_billing/O1;->i(JLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    if-nez v5, :cond_82

    goto :goto_51

    .line 332
    :cond_82
    invoke-virtual {v0, v2}, Lcom/google/android/gms/internal/play_billing/y1;->A(I)Lcom/google/android/gms/internal/play_billing/k1;

    move-result-object v6

    if-nez v6, :cond_83

    :goto_51
    add-int/2addr v1, v9

    goto :goto_50

    .line 333
    :cond_83
    check-cast v5, Lcom/google/android/gms/internal/play_billing/u1;

    .line 334
    div-int/lit8 v2, v2, 0x3

    add-int/2addr v2, v2

    aget-object v1, v23, v2

    .line 335
    invoke-static {v1}, LA2/h;->o(Ljava/lang/Object;)V

    .line 336
    throw v21

    .line 337
    :cond_84
    const-string v1, "Failed to parse the message."

    if-nez v11, :cond_86

    if-ne v8, v14, :cond_85

    goto :goto_52

    :cond_85
    new-instance v2, Lcom/google/android/gms/internal/play_billing/p1;

    .line 338
    invoke-direct {v2, v1}, Lcom/google/android/gms/internal/play_billing/p1;-><init>(Ljava/lang/String;)V

    .line 339
    throw v2

    :cond_86
    if-gt v8, v14, :cond_87

    if-ne v3, v11, :cond_87

    :goto_52
    return v8

    :cond_87
    new-instance v2, Lcom/google/android/gms/internal/play_billing/p1;

    .line 340
    invoke-direct {v2, v1}, Lcom/google/android/gms/internal/play_billing/p1;-><init>(Ljava/lang/String;)V

    .line 341
    throw v2

    .line 342
    :cond_88
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 343
    invoke-static/range {p1 .. p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    const-string v3, "Mutating immutable message: "

    invoke-virtual {v3, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_9
        :pswitch_2
        :pswitch_7
        :pswitch_8
        :pswitch_1
        :pswitch_0
    .end packed-switch

    :pswitch_data_1
    .packed-switch 0x12
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_16
        :pswitch_f
        :pswitch_14
        :pswitch_15
        :pswitch_e
        :pswitch_d
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_16
        :pswitch_f
        :pswitch_14
        :pswitch_15
        :pswitch_e
        :pswitch_d
    .end packed-switch

    :pswitch_data_2
    .packed-switch 0x33
        :pswitch_27
        :pswitch_26
        :pswitch_25
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_24
        :pswitch_1d
        :pswitch_22
        :pswitch_23
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
    .end packed-switch
.end method

.method public final w(II)I
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/play_billing/y1;->a:[I

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    div-int/lit8 v1, v1, 0x3

    .line 5
    .line 6
    const/4 v2, -0x1

    .line 7
    add-int/2addr v1, v2

    .line 8
    :goto_0
    if-gt p2, v1, :cond_2

    .line 9
    .line 10
    add-int v3, v1, p2

    .line 11
    .line 12
    ushr-int/lit8 v3, v3, 0x1

    .line 13
    .line 14
    mul-int/lit8 v4, v3, 0x3

    .line 15
    .line 16
    aget v5, v0, v4

    .line 17
    .line 18
    if-ne p1, v5, :cond_0

    .line 19
    .line 20
    return v4

    .line 21
    :cond_0
    if-ge p1, v5, :cond_1

    .line 22
    .line 23
    add-int/lit8 v1, v3, -0x1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    add-int/lit8 p2, v3, 0x1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_2
    return v2
.end method

.method public final y(I)I
    .locals 1

    .line 1
    add-int/lit8 p1, p1, 0x1

    .line 2
    .line 3
    iget-object v0, p0, Lcom/google/android/gms/internal/play_billing/y1;->a:[I

    .line 4
    .line 5
    aget p1, v0, p1

    .line 6
    .line 7
    return p1
.end method
