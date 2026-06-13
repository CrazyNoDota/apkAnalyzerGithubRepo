.class public final LD0/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/Parcelable$Creator;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, LD0/j;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static a(LG0/c;Landroid/os/Parcel;I)V
    .locals 4

    .line 1
    const/16 v0, 0x4f45

    .line 2
    .line 3
    invoke-static {p1, v0}, La/a;->G0(Landroid/os/Parcel;I)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget v1, p0, LG0/c;->a:I

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    const/4 v3, 0x4

    .line 11
    invoke-static {p1, v2, v3}, La/a;->J0(Landroid/os/Parcel;II)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 15
    .line 16
    .line 17
    const/4 v1, 0x2

    .line 18
    invoke-static {p1, v1, v3}, La/a;->J0(Landroid/os/Parcel;II)V

    .line 19
    .line 20
    .line 21
    iget v1, p0, LG0/c;->b:I

    .line 22
    .line 23
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 24
    .line 25
    .line 26
    const/4 v1, 0x3

    .line 27
    invoke-static {p1, v1, v3}, La/a;->J0(Landroid/os/Parcel;II)V

    .line 28
    .line 29
    .line 30
    iget v1, p0, LG0/c;->c:I

    .line 31
    .line 32
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 33
    .line 34
    .line 35
    iget-object v1, p0, LG0/c;->d:Ljava/lang/String;

    .line 36
    .line 37
    invoke-static {p1, v3, v1}, La/a;->D0(Landroid/os/Parcel;ILjava/lang/String;)V

    .line 38
    .line 39
    .line 40
    iget-object v1, p0, LG0/c;->e:Landroid/os/IBinder;

    .line 41
    .line 42
    if-nez v1, :cond_0

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_0
    const/4 v2, 0x5

    .line 46
    invoke-static {p1, v2}, La/a;->G0(Landroid/os/Parcel;I)I

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeStrongBinder(Landroid/os/IBinder;)V

    .line 51
    .line 52
    .line 53
    invoke-static {p1, v2}, La/a;->I0(Landroid/os/Parcel;I)V

    .line 54
    .line 55
    .line 56
    :goto_0
    const/4 v1, 0x6

    .line 57
    iget-object v2, p0, LG0/c;->f:[Lcom/google/android/gms/common/api/Scope;

    .line 58
    .line 59
    invoke-static {p1, v1, v2, p2}, La/a;->E0(Landroid/os/Parcel;I[Landroid/os/Parcelable;I)V

    .line 60
    .line 61
    .line 62
    const/4 v1, 0x7

    .line 63
    iget-object v2, p0, LG0/c;->g:Landroid/os/Bundle;

    .line 64
    .line 65
    invoke-static {p1, v1, v2}, La/a;->A0(Landroid/os/Parcel;ILandroid/os/Bundle;)V

    .line 66
    .line 67
    .line 68
    const/16 v1, 0x8

    .line 69
    .line 70
    iget-object v2, p0, LG0/c;->h:Landroid/accounts/Account;

    .line 71
    .line 72
    invoke-static {p1, v1, v2, p2}, La/a;->C0(Landroid/os/Parcel;ILandroid/os/Parcelable;I)V

    .line 73
    .line 74
    .line 75
    const/16 v1, 0xa

    .line 76
    .line 77
    iget-object v2, p0, LG0/c;->i:[LD0/c;

    .line 78
    .line 79
    invoke-static {p1, v1, v2, p2}, La/a;->E0(Landroid/os/Parcel;I[Landroid/os/Parcelable;I)V

    .line 80
    .line 81
    .line 82
    const/16 v1, 0xb

    .line 83
    .line 84
    iget-object v2, p0, LG0/c;->j:[LD0/c;

    .line 85
    .line 86
    invoke-static {p1, v1, v2, p2}, La/a;->E0(Landroid/os/Parcel;I[Landroid/os/Parcelable;I)V

    .line 87
    .line 88
    .line 89
    const/16 p2, 0xc

    .line 90
    .line 91
    invoke-static {p1, p2, v3}, La/a;->J0(Landroid/os/Parcel;II)V

    .line 92
    .line 93
    .line 94
    iget-boolean p2, p0, LG0/c;->k:Z

    .line 95
    .line 96
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 97
    .line 98
    .line 99
    const/16 p2, 0xd

    .line 100
    .line 101
    invoke-static {p1, p2, v3}, La/a;->J0(Landroid/os/Parcel;II)V

    .line 102
    .line 103
    .line 104
    iget p2, p0, LG0/c;->l:I

    .line 105
    .line 106
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 107
    .line 108
    .line 109
    iget-boolean p2, p0, LG0/c;->m:Z

    .line 110
    .line 111
    const/16 v1, 0xe

    .line 112
    .line 113
    invoke-static {p1, v1, v3}, La/a;->J0(Landroid/os/Parcel;II)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 117
    .line 118
    .line 119
    const/16 p2, 0xf

    .line 120
    .line 121
    iget-object p0, p0, LG0/c;->n:Ljava/lang/String;

    .line 122
    .line 123
    invoke-static {p1, p2, p0}, La/a;->D0(Landroid/os/Parcel;ILjava/lang/String;)V

    .line 124
    .line 125
    .line 126
    invoke-static {p1, v0}, La/a;->I0(Landroid/os/Parcel;I)V

    .line 127
    .line 128
    .line 129
    return-void
.end method


# virtual methods
.method public final createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget v2, v0, LD0/j;->a:I

    .line 6
    .line 7
    packed-switch v2, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    const-string v2, "inParcel"

    .line 11
    .line 12
    invoke-static {v1, v2}, LA2/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    new-instance v2, Ld/f;

    .line 16
    .line 17
    const-class v3, Landroid/content/IntentSender;

    .line 18
    .line 19
    invoke-virtual {v3}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    invoke-virtual {v1, v3}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    invoke-static {v3}, LA2/i;->b(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    check-cast v3, Landroid/content/IntentSender;

    .line 31
    .line 32
    const-class v4, Landroid/content/Intent;

    .line 33
    .line 34
    invoke-virtual {v4}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 35
    .line 36
    .line 37
    move-result-object v4

    .line 38
    invoke-virtual {v1, v4}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    check-cast v4, Landroid/content/Intent;

    .line 43
    .line 44
    invoke-virtual/range {p1 .. p1}, Landroid/os/Parcel;->readInt()I

    .line 45
    .line 46
    .line 47
    move-result v5

    .line 48
    invoke-virtual/range {p1 .. p1}, Landroid/os/Parcel;->readInt()I

    .line 49
    .line 50
    .line 51
    move-result v1

    .line 52
    invoke-direct {v2, v3, v4, v5, v1}, Ld/f;-><init>(Landroid/content/IntentSender;Landroid/content/Intent;II)V

    .line 53
    .line 54
    .line 55
    return-object v2

    .line 56
    :pswitch_0
    new-instance v2, Ld/a;

    .line 57
    .line 58
    invoke-direct {v2, v1}, Ld/a;-><init>(Landroid/os/Parcel;)V

    .line 59
    .line 60
    .line 61
    return-object v2

    .line 62
    :pswitch_1
    new-instance v2, Landroidx/versionedparcelable/ParcelImpl;

    .line 63
    .line 64
    invoke-direct {v2, v1}, Landroidx/versionedparcelable/ParcelImpl;-><init>(Landroid/os/Parcel;)V

    .line 65
    .line 66
    .line 67
    return-object v2

    .line 68
    :pswitch_2
    new-instance v2, LT/K;

    .line 69
    .line 70
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 71
    .line 72
    .line 73
    invoke-virtual/range {p1 .. p1}, Landroid/os/Parcel;->readInt()I

    .line 74
    .line 75
    .line 76
    move-result v3

    .line 77
    iput v3, v2, LT/K;->a:I

    .line 78
    .line 79
    invoke-virtual/range {p1 .. p1}, Landroid/os/Parcel;->readInt()I

    .line 80
    .line 81
    .line 82
    move-result v3

    .line 83
    iput v3, v2, LT/K;->b:I

    .line 84
    .line 85
    invoke-virtual/range {p1 .. p1}, Landroid/os/Parcel;->readInt()I

    .line 86
    .line 87
    .line 88
    move-result v3

    .line 89
    iput v3, v2, LT/K;->c:I

    .line 90
    .line 91
    if-lez v3, :cond_0

    .line 92
    .line 93
    new-array v3, v3, [I

    .line 94
    .line 95
    iput-object v3, v2, LT/K;->d:[I

    .line 96
    .line 97
    invoke-virtual {v1, v3}, Landroid/os/Parcel;->readIntArray([I)V

    .line 98
    .line 99
    .line 100
    :cond_0
    invoke-virtual/range {p1 .. p1}, Landroid/os/Parcel;->readInt()I

    .line 101
    .line 102
    .line 103
    move-result v3

    .line 104
    iput v3, v2, LT/K;->e:I

    .line 105
    .line 106
    if-lez v3, :cond_1

    .line 107
    .line 108
    new-array v3, v3, [I

    .line 109
    .line 110
    iput-object v3, v2, LT/K;->f:[I

    .line 111
    .line 112
    invoke-virtual {v1, v3}, Landroid/os/Parcel;->readIntArray([I)V

    .line 113
    .line 114
    .line 115
    :cond_1
    invoke-virtual/range {p1 .. p1}, Landroid/os/Parcel;->readInt()I

    .line 116
    .line 117
    .line 118
    move-result v3

    .line 119
    const/4 v4, 0x0

    .line 120
    const/4 v5, 0x1

    .line 121
    if-ne v3, v5, :cond_2

    .line 122
    .line 123
    move v3, v5

    .line 124
    goto :goto_0

    .line 125
    :cond_2
    move v3, v4

    .line 126
    :goto_0
    iput-boolean v3, v2, LT/K;->h:Z

    .line 127
    .line 128
    invoke-virtual/range {p1 .. p1}, Landroid/os/Parcel;->readInt()I

    .line 129
    .line 130
    .line 131
    move-result v3

    .line 132
    if-ne v3, v5, :cond_3

    .line 133
    .line 134
    move v3, v5

    .line 135
    goto :goto_1

    .line 136
    :cond_3
    move v3, v4

    .line 137
    :goto_1
    iput-boolean v3, v2, LT/K;->i:Z

    .line 138
    .line 139
    invoke-virtual/range {p1 .. p1}, Landroid/os/Parcel;->readInt()I

    .line 140
    .line 141
    .line 142
    move-result v3

    .line 143
    if-ne v3, v5, :cond_4

    .line 144
    .line 145
    move v4, v5

    .line 146
    :cond_4
    iput-boolean v4, v2, LT/K;->j:Z

    .line 147
    .line 148
    const-class v3, LT/I;

    .line 149
    .line 150
    invoke-virtual {v3}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 151
    .line 152
    .line 153
    move-result-object v3

    .line 154
    invoke-virtual {v1, v3}, Landroid/os/Parcel;->readArrayList(Ljava/lang/ClassLoader;)Ljava/util/ArrayList;

    .line 155
    .line 156
    .line 157
    move-result-object v1

    .line 158
    iput-object v1, v2, LT/K;->g:Ljava/util/ArrayList;

    .line 159
    .line 160
    return-object v2

    .line 161
    :pswitch_3
    new-instance v2, LT/I;

    .line 162
    .line 163
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 164
    .line 165
    .line 166
    invoke-virtual/range {p1 .. p1}, Landroid/os/Parcel;->readInt()I

    .line 167
    .line 168
    .line 169
    move-result v3

    .line 170
    iput v3, v2, LT/I;->a:I

    .line 171
    .line 172
    invoke-virtual/range {p1 .. p1}, Landroid/os/Parcel;->readInt()I

    .line 173
    .line 174
    .line 175
    move-result v3

    .line 176
    iput v3, v2, LT/I;->b:I

    .line 177
    .line 178
    invoke-virtual/range {p1 .. p1}, Landroid/os/Parcel;->readInt()I

    .line 179
    .line 180
    .line 181
    move-result v3

    .line 182
    const/4 v4, 0x1

    .line 183
    if-ne v3, v4, :cond_5

    .line 184
    .line 185
    goto :goto_2

    .line 186
    :cond_5
    const/4 v4, 0x0

    .line 187
    :goto_2
    iput-boolean v4, v2, LT/I;->d:Z

    .line 188
    .line 189
    invoke-virtual/range {p1 .. p1}, Landroid/os/Parcel;->readInt()I

    .line 190
    .line 191
    .line 192
    move-result v3

    .line 193
    if-lez v3, :cond_6

    .line 194
    .line 195
    new-array v3, v3, [I

    .line 196
    .line 197
    iput-object v3, v2, LT/I;->c:[I

    .line 198
    .line 199
    invoke-virtual {v1, v3}, Landroid/os/Parcel;->readIntArray([I)V

    .line 200
    .line 201
    .line 202
    :cond_6
    return-object v2

    .line 203
    :pswitch_4
    new-instance v2, LT/m;

    .line 204
    .line 205
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 206
    .line 207
    .line 208
    invoke-virtual/range {p1 .. p1}, Landroid/os/Parcel;->readInt()I

    .line 209
    .line 210
    .line 211
    move-result v3

    .line 212
    iput v3, v2, LT/m;->a:I

    .line 213
    .line 214
    invoke-virtual/range {p1 .. p1}, Landroid/os/Parcel;->readInt()I

    .line 215
    .line 216
    .line 217
    move-result v3

    .line 218
    iput v3, v2, LT/m;->b:I

    .line 219
    .line 220
    invoke-virtual/range {p1 .. p1}, Landroid/os/Parcel;->readInt()I

    .line 221
    .line 222
    .line 223
    move-result v1

    .line 224
    const/4 v3, 0x1

    .line 225
    if-ne v1, v3, :cond_7

    .line 226
    .line 227
    goto :goto_3

    .line 228
    :cond_7
    const/4 v3, 0x0

    .line 229
    :goto_3
    iput-boolean v3, v2, LT/m;->c:Z

    .line 230
    .line 231
    return-object v2

    .line 232
    :pswitch_5
    invoke-static/range {p1 .. p1}, LT2/a;->U(Landroid/os/Parcel;)I

    .line 233
    .line 234
    .line 235
    move-result v2

    .line 236
    const/4 v3, 0x0

    .line 237
    :goto_4
    invoke-virtual/range {p1 .. p1}, Landroid/os/Parcel;->dataPosition()I

    .line 238
    .line 239
    .line 240
    move-result v4

    .line 241
    if-ge v4, v2, :cond_9

    .line 242
    .line 243
    invoke-virtual/range {p1 .. p1}, Landroid/os/Parcel;->readInt()I

    .line 244
    .line 245
    .line 246
    move-result v4

    .line 247
    int-to-char v5, v4

    .line 248
    const/4 v6, 0x2

    .line 249
    if-eq v5, v6, :cond_8

    .line 250
    .line 251
    invoke-static {v1, v4}, LT2/a;->P(Landroid/os/Parcel;I)V

    .line 252
    .line 253
    .line 254
    goto :goto_4

    .line 255
    :cond_8
    invoke-static {v1, v4}, LT2/a;->k(Landroid/os/Parcel;I)Landroid/os/Bundle;

    .line 256
    .line 257
    .line 258
    move-result-object v3

    .line 259
    goto :goto_4

    .line 260
    :cond_9
    invoke-static {v1, v2}, LT2/a;->r(Landroid/os/Parcel;I)V

    .line 261
    .line 262
    .line 263
    new-instance v1, LI1/B;

    .line 264
    .line 265
    invoke-direct {v1, v3}, LI1/B;-><init>(Landroid/os/Bundle;)V

    .line 266
    .line 267
    .line 268
    return-object v1

    .line 269
    :pswitch_6
    invoke-static/range {p1 .. p1}, LT2/a;->U(Landroid/os/Parcel;)I

    .line 270
    .line 271
    .line 272
    move-result v2

    .line 273
    sget-object v3, LG0/c;->o:[Lcom/google/android/gms/common/api/Scope;

    .line 274
    .line 275
    new-instance v4, Landroid/os/Bundle;

    .line 276
    .line 277
    invoke-direct {v4}, Landroid/os/Bundle;-><init>()V

    .line 278
    .line 279
    .line 280
    sget-object v5, LG0/c;->p:[LD0/c;

    .line 281
    .line 282
    const/4 v6, 0x0

    .line 283
    const/4 v7, 0x0

    .line 284
    move-object v14, v3

    .line 285
    move-object v15, v4

    .line 286
    move-object/from16 v17, v5

    .line 287
    .line 288
    move-object/from16 v18, v17

    .line 289
    .line 290
    move-object v12, v6

    .line 291
    move-object v13, v12

    .line 292
    move-object/from16 v16, v13

    .line 293
    .line 294
    move-object/from16 v22, v16

    .line 295
    .line 296
    move v9, v7

    .line 297
    move v10, v9

    .line 298
    move v11, v10

    .line 299
    move/from16 v19, v11

    .line 300
    .line 301
    move/from16 v20, v19

    .line 302
    .line 303
    move/from16 v21, v20

    .line 304
    .line 305
    :goto_5
    invoke-virtual/range {p1 .. p1}, Landroid/os/Parcel;->dataPosition()I

    .line 306
    .line 307
    .line 308
    move-result v3

    .line 309
    if-ge v3, v2, :cond_b

    .line 310
    .line 311
    invoke-virtual/range {p1 .. p1}, Landroid/os/Parcel;->readInt()I

    .line 312
    .line 313
    .line 314
    move-result v3

    .line 315
    int-to-char v4, v3

    .line 316
    packed-switch v4, :pswitch_data_1

    .line 317
    .line 318
    .line 319
    :pswitch_7
    invoke-static {v1, v3}, LT2/a;->P(Landroid/os/Parcel;I)V

    .line 320
    .line 321
    .line 322
    goto :goto_5

    .line 323
    :pswitch_8
    invoke-static {v1, v3}, LT2/a;->n(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 324
    .line 325
    .line 326
    move-result-object v22

    .line 327
    goto :goto_5

    .line 328
    :pswitch_9
    invoke-static {v1, v3}, LT2/a;->E(Landroid/os/Parcel;I)Z

    .line 329
    .line 330
    .line 331
    move-result v21

    .line 332
    goto :goto_5

    .line 333
    :pswitch_a
    invoke-static {v1, v3}, LT2/a;->G(Landroid/os/Parcel;I)I

    .line 334
    .line 335
    .line 336
    move-result v20

    .line 337
    goto :goto_5

    .line 338
    :pswitch_b
    invoke-static {v1, v3}, LT2/a;->E(Landroid/os/Parcel;I)Z

    .line 339
    .line 340
    .line 341
    move-result v19

    .line 342
    goto :goto_5

    .line 343
    :pswitch_c
    sget-object v4, LD0/c;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 344
    .line 345
    invoke-static {v1, v3, v4}, LT2/a;->o(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)[Ljava/lang/Object;

    .line 346
    .line 347
    .line 348
    move-result-object v3

    .line 349
    move-object/from16 v18, v3

    .line 350
    .line 351
    check-cast v18, [LD0/c;

    .line 352
    .line 353
    goto :goto_5

    .line 354
    :pswitch_d
    sget-object v4, LD0/c;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 355
    .line 356
    invoke-static {v1, v3, v4}, LT2/a;->o(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)[Ljava/lang/Object;

    .line 357
    .line 358
    .line 359
    move-result-object v3

    .line 360
    move-object/from16 v17, v3

    .line 361
    .line 362
    check-cast v17, [LD0/c;

    .line 363
    .line 364
    goto :goto_5

    .line 365
    :pswitch_e
    sget-object v4, Landroid/accounts/Account;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 366
    .line 367
    invoke-static {v1, v3, v4}, LT2/a;->m(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 368
    .line 369
    .line 370
    move-result-object v3

    .line 371
    move-object/from16 v16, v3

    .line 372
    .line 373
    check-cast v16, Landroid/accounts/Account;

    .line 374
    .line 375
    goto :goto_5

    .line 376
    :pswitch_f
    invoke-static {v1, v3}, LT2/a;->k(Landroid/os/Parcel;I)Landroid/os/Bundle;

    .line 377
    .line 378
    .line 379
    move-result-object v15

    .line 380
    goto :goto_5

    .line 381
    :pswitch_10
    sget-object v4, Lcom/google/android/gms/common/api/Scope;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 382
    .line 383
    invoke-static {v1, v3, v4}, LT2/a;->o(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)[Ljava/lang/Object;

    .line 384
    .line 385
    .line 386
    move-result-object v3

    .line 387
    move-object v14, v3

    .line 388
    check-cast v14, [Lcom/google/android/gms/common/api/Scope;

    .line 389
    .line 390
    goto :goto_5

    .line 391
    :pswitch_11
    invoke-static {v1, v3}, LT2/a;->H(Landroid/os/Parcel;I)I

    .line 392
    .line 393
    .line 394
    move-result v3

    .line 395
    invoke-virtual/range {p1 .. p1}, Landroid/os/Parcel;->dataPosition()I

    .line 396
    .line 397
    .line 398
    move-result v4

    .line 399
    if-nez v3, :cond_a

    .line 400
    .line 401
    move-object v13, v6

    .line 402
    goto :goto_5

    .line 403
    :cond_a
    invoke-virtual/range {p1 .. p1}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 404
    .line 405
    .line 406
    move-result-object v5

    .line 407
    add-int/2addr v4, v3

    .line 408
    invoke-virtual {v1, v4}, Landroid/os/Parcel;->setDataPosition(I)V

    .line 409
    .line 410
    .line 411
    move-object v13, v5

    .line 412
    goto :goto_5

    .line 413
    :pswitch_12
    invoke-static {v1, v3}, LT2/a;->n(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 414
    .line 415
    .line 416
    move-result-object v12

    .line 417
    goto :goto_5

    .line 418
    :pswitch_13
    invoke-static {v1, v3}, LT2/a;->G(Landroid/os/Parcel;I)I

    .line 419
    .line 420
    .line 421
    move-result v11

    .line 422
    goto :goto_5

    .line 423
    :pswitch_14
    invoke-static {v1, v3}, LT2/a;->G(Landroid/os/Parcel;I)I

    .line 424
    .line 425
    .line 426
    move-result v10

    .line 427
    goto :goto_5

    .line 428
    :pswitch_15
    invoke-static {v1, v3}, LT2/a;->G(Landroid/os/Parcel;I)I

    .line 429
    .line 430
    .line 431
    move-result v9

    .line 432
    goto :goto_5

    .line 433
    :cond_b
    invoke-static {v1, v2}, LT2/a;->r(Landroid/os/Parcel;I)V

    .line 434
    .line 435
    .line 436
    new-instance v1, LG0/c;

    .line 437
    .line 438
    move-object v8, v1

    .line 439
    invoke-direct/range {v8 .. v22}, LG0/c;-><init>(IIILjava/lang/String;Landroid/os/IBinder;[Lcom/google/android/gms/common/api/Scope;Landroid/os/Bundle;Landroid/accounts/Account;[LD0/c;[LD0/c;ZIZLjava/lang/String;)V

    .line 440
    .line 441
    .line 442
    return-object v1

    .line 443
    :pswitch_16
    invoke-static/range {p1 .. p1}, LT2/a;->U(Landroid/os/Parcel;)I

    .line 444
    .line 445
    .line 446
    move-result v2

    .line 447
    const/4 v3, 0x0

    .line 448
    const/4 v4, 0x0

    .line 449
    move-object v6, v3

    .line 450
    move-object v9, v6

    .line 451
    move-object v11, v9

    .line 452
    move v7, v4

    .line 453
    move v8, v7

    .line 454
    move v10, v8

    .line 455
    :goto_6
    invoke-virtual/range {p1 .. p1}, Landroid/os/Parcel;->dataPosition()I

    .line 456
    .line 457
    .line 458
    move-result v4

    .line 459
    if-ge v4, v2, :cond_e

    .line 460
    .line 461
    invoke-virtual/range {p1 .. p1}, Landroid/os/Parcel;->readInt()I

    .line 462
    .line 463
    .line 464
    move-result v4

    .line 465
    int-to-char v5, v4

    .line 466
    packed-switch v5, :pswitch_data_2

    .line 467
    .line 468
    .line 469
    invoke-static {v1, v4}, LT2/a;->P(Landroid/os/Parcel;I)V

    .line 470
    .line 471
    .line 472
    goto :goto_6

    .line 473
    :pswitch_17
    invoke-static {v1, v4}, LT2/a;->H(Landroid/os/Parcel;I)I

    .line 474
    .line 475
    .line 476
    move-result v4

    .line 477
    invoke-virtual/range {p1 .. p1}, Landroid/os/Parcel;->dataPosition()I

    .line 478
    .line 479
    .line 480
    move-result v5

    .line 481
    if-nez v4, :cond_c

    .line 482
    .line 483
    move-object v11, v3

    .line 484
    goto :goto_6

    .line 485
    :cond_c
    invoke-virtual/range {p1 .. p1}, Landroid/os/Parcel;->createIntArray()[I

    .line 486
    .line 487
    .line 488
    move-result-object v11

    .line 489
    add-int/2addr v5, v4

    .line 490
    invoke-virtual {v1, v5}, Landroid/os/Parcel;->setDataPosition(I)V

    .line 491
    .line 492
    .line 493
    goto :goto_6

    .line 494
    :pswitch_18
    invoke-static {v1, v4}, LT2/a;->G(Landroid/os/Parcel;I)I

    .line 495
    .line 496
    .line 497
    move-result v10

    .line 498
    goto :goto_6

    .line 499
    :pswitch_19
    invoke-static {v1, v4}, LT2/a;->H(Landroid/os/Parcel;I)I

    .line 500
    .line 501
    .line 502
    move-result v4

    .line 503
    invoke-virtual/range {p1 .. p1}, Landroid/os/Parcel;->dataPosition()I

    .line 504
    .line 505
    .line 506
    move-result v5

    .line 507
    if-nez v4, :cond_d

    .line 508
    .line 509
    move-object v9, v3

    .line 510
    goto :goto_6

    .line 511
    :cond_d
    invoke-virtual/range {p1 .. p1}, Landroid/os/Parcel;->createIntArray()[I

    .line 512
    .line 513
    .line 514
    move-result-object v9

    .line 515
    add-int/2addr v5, v4

    .line 516
    invoke-virtual {v1, v5}, Landroid/os/Parcel;->setDataPosition(I)V

    .line 517
    .line 518
    .line 519
    goto :goto_6

    .line 520
    :pswitch_1a
    invoke-static {v1, v4}, LT2/a;->E(Landroid/os/Parcel;I)Z

    .line 521
    .line 522
    .line 523
    move-result v8

    .line 524
    goto :goto_6

    .line 525
    :pswitch_1b
    invoke-static {v1, v4}, LT2/a;->E(Landroid/os/Parcel;I)Z

    .line 526
    .line 527
    .line 528
    move-result v7

    .line 529
    goto :goto_6

    .line 530
    :pswitch_1c
    sget-object v5, LG0/g;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 531
    .line 532
    invoke-static {v1, v4, v5}, LT2/a;->m(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 533
    .line 534
    .line 535
    move-result-object v4

    .line 536
    move-object v6, v4

    .line 537
    check-cast v6, LG0/g;

    .line 538
    .line 539
    goto :goto_6

    .line 540
    :cond_e
    invoke-static {v1, v2}, LT2/a;->r(Landroid/os/Parcel;I)V

    .line 541
    .line 542
    .line 543
    new-instance v1, LG0/b;

    .line 544
    .line 545
    move-object v5, v1

    .line 546
    invoke-direct/range {v5 .. v11}, LG0/b;-><init>(LG0/g;ZZ[II[I)V

    .line 547
    .line 548
    .line 549
    return-object v1

    .line 550
    :pswitch_1d
    invoke-static/range {p1 .. p1}, LT2/a;->U(Landroid/os/Parcel;)I

    .line 551
    .line 552
    .line 553
    move-result v2

    .line 554
    const/4 v3, 0x0

    .line 555
    const/4 v4, 0x0

    .line 556
    move-object v5, v3

    .line 557
    move v6, v4

    .line 558
    move-object v4, v5

    .line 559
    :goto_7
    invoke-virtual/range {p1 .. p1}, Landroid/os/Parcel;->dataPosition()I

    .line 560
    .line 561
    .line 562
    move-result v7

    .line 563
    if-ge v7, v2, :cond_13

    .line 564
    .line 565
    invoke-virtual/range {p1 .. p1}, Landroid/os/Parcel;->readInt()I

    .line 566
    .line 567
    .line 568
    move-result v7

    .line 569
    int-to-char v8, v7

    .line 570
    const/4 v9, 0x1

    .line 571
    if-eq v8, v9, :cond_12

    .line 572
    .line 573
    const/4 v9, 0x2

    .line 574
    if-eq v8, v9, :cond_11

    .line 575
    .line 576
    const/4 v9, 0x3

    .line 577
    if-eq v8, v9, :cond_10

    .line 578
    .line 579
    const/4 v9, 0x4

    .line 580
    if-eq v8, v9, :cond_f

    .line 581
    .line 582
    invoke-static {v1, v7}, LT2/a;->P(Landroid/os/Parcel;I)V

    .line 583
    .line 584
    .line 585
    goto :goto_7

    .line 586
    :cond_f
    sget-object v5, LG0/b;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 587
    .line 588
    invoke-static {v1, v7, v5}, LT2/a;->m(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 589
    .line 590
    .line 591
    move-result-object v5

    .line 592
    check-cast v5, LG0/b;

    .line 593
    .line 594
    goto :goto_7

    .line 595
    :cond_10
    invoke-static {v1, v7}, LT2/a;->G(Landroid/os/Parcel;I)I

    .line 596
    .line 597
    .line 598
    move-result v6

    .line 599
    goto :goto_7

    .line 600
    :cond_11
    sget-object v4, LD0/c;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 601
    .line 602
    invoke-static {v1, v7, v4}, LT2/a;->o(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)[Ljava/lang/Object;

    .line 603
    .line 604
    .line 605
    move-result-object v4

    .line 606
    check-cast v4, [LD0/c;

    .line 607
    .line 608
    goto :goto_7

    .line 609
    :cond_12
    invoke-static {v1, v7}, LT2/a;->k(Landroid/os/Parcel;I)Landroid/os/Bundle;

    .line 610
    .line 611
    .line 612
    move-result-object v3

    .line 613
    goto :goto_7

    .line 614
    :cond_13
    invoke-static {v1, v2}, LT2/a;->r(Landroid/os/Parcel;I)V

    .line 615
    .line 616
    .line 617
    new-instance v1, LG0/u;

    .line 618
    .line 619
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 620
    .line 621
    .line 622
    iput-object v3, v1, LG0/u;->a:Landroid/os/Bundle;

    .line 623
    .line 624
    iput-object v4, v1, LG0/u;->b:[LD0/c;

    .line 625
    .line 626
    iput v6, v1, LG0/u;->c:I

    .line 627
    .line 628
    iput-object v5, v1, LG0/u;->d:LG0/b;

    .line 629
    .line 630
    return-object v1

    .line 631
    :pswitch_1e
    invoke-static/range {p1 .. p1}, LT2/a;->U(Landroid/os/Parcel;)I

    .line 632
    .line 633
    .line 634
    move-result v2

    .line 635
    const/4 v3, 0x0

    .line 636
    move v5, v3

    .line 637
    move v6, v5

    .line 638
    move v7, v6

    .line 639
    move v8, v7

    .line 640
    move v9, v8

    .line 641
    :goto_8
    invoke-virtual/range {p1 .. p1}, Landroid/os/Parcel;->dataPosition()I

    .line 642
    .line 643
    .line 644
    move-result v3

    .line 645
    if-ge v3, v2, :cond_19

    .line 646
    .line 647
    invoke-virtual/range {p1 .. p1}, Landroid/os/Parcel;->readInt()I

    .line 648
    .line 649
    .line 650
    move-result v3

    .line 651
    int-to-char v4, v3

    .line 652
    const/4 v10, 0x1

    .line 653
    if-eq v4, v10, :cond_18

    .line 654
    .line 655
    const/4 v10, 0x2

    .line 656
    if-eq v4, v10, :cond_17

    .line 657
    .line 658
    const/4 v10, 0x3

    .line 659
    if-eq v4, v10, :cond_16

    .line 660
    .line 661
    const/4 v10, 0x4

    .line 662
    if-eq v4, v10, :cond_15

    .line 663
    .line 664
    const/4 v10, 0x5

    .line 665
    if-eq v4, v10, :cond_14

    .line 666
    .line 667
    invoke-static {v1, v3}, LT2/a;->P(Landroid/os/Parcel;I)V

    .line 668
    .line 669
    .line 670
    goto :goto_8

    .line 671
    :cond_14
    invoke-static {v1, v3}, LT2/a;->G(Landroid/os/Parcel;I)I

    .line 672
    .line 673
    .line 674
    move-result v9

    .line 675
    goto :goto_8

    .line 676
    :cond_15
    invoke-static {v1, v3}, LT2/a;->G(Landroid/os/Parcel;I)I

    .line 677
    .line 678
    .line 679
    move-result v8

    .line 680
    goto :goto_8

    .line 681
    :cond_16
    invoke-static {v1, v3}, LT2/a;->E(Landroid/os/Parcel;I)Z

    .line 682
    .line 683
    .line 684
    move-result v7

    .line 685
    goto :goto_8

    .line 686
    :cond_17
    invoke-static {v1, v3}, LT2/a;->E(Landroid/os/Parcel;I)Z

    .line 687
    .line 688
    .line 689
    move-result v6

    .line 690
    goto :goto_8

    .line 691
    :cond_18
    invoke-static {v1, v3}, LT2/a;->G(Landroid/os/Parcel;I)I

    .line 692
    .line 693
    .line 694
    move-result v5

    .line 695
    goto :goto_8

    .line 696
    :cond_19
    invoke-static {v1, v2}, LT2/a;->r(Landroid/os/Parcel;I)V

    .line 697
    .line 698
    .line 699
    new-instance v1, LG0/g;

    .line 700
    .line 701
    move-object v4, v1

    .line 702
    invoke-direct/range {v4 .. v9}, LG0/g;-><init>(IZZII)V

    .line 703
    .line 704
    .line 705
    return-object v1

    .line 706
    :pswitch_1f
    invoke-static/range {p1 .. p1}, LT2/a;->U(Landroid/os/Parcel;)I

    .line 707
    .line 708
    .line 709
    move-result v2

    .line 710
    const/4 v3, -0x1

    .line 711
    const/4 v4, 0x0

    .line 712
    const/4 v5, 0x0

    .line 713
    const-wide/16 v6, 0x0

    .line 714
    .line 715
    move/from16 v19, v3

    .line 716
    .line 717
    move v9, v4

    .line 718
    move v10, v9

    .line 719
    move v11, v10

    .line 720
    move/from16 v18, v11

    .line 721
    .line 722
    move-object/from16 v16, v5

    .line 723
    .line 724
    move-object/from16 v17, v16

    .line 725
    .line 726
    move-wide v12, v6

    .line 727
    move-wide v14, v12

    .line 728
    :goto_9
    invoke-virtual/range {p1 .. p1}, Landroid/os/Parcel;->dataPosition()I

    .line 729
    .line 730
    .line 731
    move-result v3

    .line 732
    if-ge v3, v2, :cond_1a

    .line 733
    .line 734
    invoke-virtual/range {p1 .. p1}, Landroid/os/Parcel;->readInt()I

    .line 735
    .line 736
    .line 737
    move-result v3

    .line 738
    int-to-char v4, v3

    .line 739
    const/16 v5, 0x8

    .line 740
    .line 741
    packed-switch v4, :pswitch_data_3

    .line 742
    .line 743
    .line 744
    invoke-static {v1, v3}, LT2/a;->P(Landroid/os/Parcel;I)V

    .line 745
    .line 746
    .line 747
    goto :goto_9

    .line 748
    :pswitch_20
    invoke-static {v1, v3}, LT2/a;->G(Landroid/os/Parcel;I)I

    .line 749
    .line 750
    .line 751
    move-result v3

    .line 752
    move/from16 v19, v3

    .line 753
    .line 754
    goto :goto_9

    .line 755
    :pswitch_21
    invoke-static {v1, v3}, LT2/a;->G(Landroid/os/Parcel;I)I

    .line 756
    .line 757
    .line 758
    move-result v3

    .line 759
    move/from16 v18, v3

    .line 760
    .line 761
    goto :goto_9

    .line 762
    :pswitch_22
    invoke-static {v1, v3}, LT2/a;->n(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 763
    .line 764
    .line 765
    move-result-object v3

    .line 766
    move-object/from16 v17, v3

    .line 767
    .line 768
    goto :goto_9

    .line 769
    :pswitch_23
    invoke-static {v1, v3}, LT2/a;->n(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 770
    .line 771
    .line 772
    move-result-object v3

    .line 773
    move-object/from16 v16, v3

    .line 774
    .line 775
    goto :goto_9

    .line 776
    :pswitch_24
    invoke-static {v1, v3, v5}, LT2/a;->c0(Landroid/os/Parcel;II)V

    .line 777
    .line 778
    .line 779
    invoke-virtual/range {p1 .. p1}, Landroid/os/Parcel;->readLong()J

    .line 780
    .line 781
    .line 782
    move-result-wide v3

    .line 783
    move-wide v14, v3

    .line 784
    goto :goto_9

    .line 785
    :pswitch_25
    invoke-static {v1, v3, v5}, LT2/a;->c0(Landroid/os/Parcel;II)V

    .line 786
    .line 787
    .line 788
    invoke-virtual/range {p1 .. p1}, Landroid/os/Parcel;->readLong()J

    .line 789
    .line 790
    .line 791
    move-result-wide v3

    .line 792
    move-wide v12, v3

    .line 793
    goto :goto_9

    .line 794
    :pswitch_26
    invoke-static {v1, v3}, LT2/a;->G(Landroid/os/Parcel;I)I

    .line 795
    .line 796
    .line 797
    move-result v3

    .line 798
    move v11, v3

    .line 799
    goto :goto_9

    .line 800
    :pswitch_27
    invoke-static {v1, v3}, LT2/a;->G(Landroid/os/Parcel;I)I

    .line 801
    .line 802
    .line 803
    move-result v3

    .line 804
    move v10, v3

    .line 805
    goto :goto_9

    .line 806
    :pswitch_28
    invoke-static {v1, v3}, LT2/a;->G(Landroid/os/Parcel;I)I

    .line 807
    .line 808
    .line 809
    move-result v3

    .line 810
    move v9, v3

    .line 811
    goto :goto_9

    .line 812
    :cond_1a
    invoke-static {v1, v2}, LT2/a;->r(Landroid/os/Parcel;I)V

    .line 813
    .line 814
    .line 815
    new-instance v1, LG0/e;

    .line 816
    .line 817
    move-object v8, v1

    .line 818
    invoke-direct/range {v8 .. v19}, LG0/e;-><init>(IIIJJLjava/lang/String;Ljava/lang/String;II)V

    .line 819
    .line 820
    .line 821
    return-object v1

    .line 822
    :pswitch_29
    invoke-static/range {p1 .. p1}, LT2/a;->U(Landroid/os/Parcel;)I

    .line 823
    .line 824
    .line 825
    move-result v2

    .line 826
    const/4 v3, 0x0

    .line 827
    const/4 v4, 0x0

    .line 828
    :goto_a
    move-object v5, v3

    .line 829
    :goto_b
    invoke-virtual/range {p1 .. p1}, Landroid/os/Parcel;->dataPosition()I

    .line 830
    .line 831
    .line 832
    move-result v6

    .line 833
    if-ge v6, v2, :cond_1e

    .line 834
    .line 835
    invoke-virtual/range {p1 .. p1}, Landroid/os/Parcel;->readInt()I

    .line 836
    .line 837
    .line 838
    move-result v6

    .line 839
    int-to-char v7, v6

    .line 840
    const/4 v8, 0x1

    .line 841
    if-eq v7, v8, :cond_1d

    .line 842
    .line 843
    const/4 v8, 0x2

    .line 844
    if-eq v7, v8, :cond_1b

    .line 845
    .line 846
    invoke-static {v1, v6}, LT2/a;->P(Landroid/os/Parcel;I)V

    .line 847
    .line 848
    .line 849
    goto :goto_b

    .line 850
    :cond_1b
    sget-object v5, LG0/e;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 851
    .line 852
    invoke-static {v1, v6}, LT2/a;->H(Landroid/os/Parcel;I)I

    .line 853
    .line 854
    .line 855
    move-result v6

    .line 856
    invoke-virtual/range {p1 .. p1}, Landroid/os/Parcel;->dataPosition()I

    .line 857
    .line 858
    .line 859
    move-result v7

    .line 860
    if-nez v6, :cond_1c

    .line 861
    .line 862
    goto :goto_a

    .line 863
    :cond_1c
    invoke-virtual {v1, v5}, Landroid/os/Parcel;->createTypedArrayList(Landroid/os/Parcelable$Creator;)Ljava/util/ArrayList;

    .line 864
    .line 865
    .line 866
    move-result-object v5

    .line 867
    add-int/2addr v7, v6

    .line 868
    invoke-virtual {v1, v7}, Landroid/os/Parcel;->setDataPosition(I)V

    .line 869
    .line 870
    .line 871
    goto :goto_b

    .line 872
    :cond_1d
    invoke-static {v1, v6}, LT2/a;->G(Landroid/os/Parcel;I)I

    .line 873
    .line 874
    .line 875
    move-result v4

    .line 876
    goto :goto_b

    .line 877
    :cond_1e
    invoke-static {v1, v2}, LT2/a;->r(Landroid/os/Parcel;I)V

    .line 878
    .line 879
    .line 880
    new-instance v1, LG0/h;

    .line 881
    .line 882
    invoke-direct {v1, v4, v5}, LG0/h;-><init>(ILjava/util/List;)V

    .line 883
    .line 884
    .line 885
    return-object v1

    .line 886
    :pswitch_2a
    new-instance v2, LG/j;

    .line 887
    .line 888
    invoke-direct {v2, v1}, Landroid/view/View$BaseSavedState;-><init>(Landroid/os/Parcel;)V

    .line 889
    .line 890
    .line 891
    invoke-virtual/range {p1 .. p1}, Landroid/os/Parcel;->readInt()I

    .line 892
    .line 893
    .line 894
    move-result v1

    .line 895
    iput v1, v2, LG/j;->a:I

    .line 896
    .line 897
    return-object v2

    .line 898
    :pswitch_2b
    invoke-static/range {p1 .. p1}, LT2/a;->U(Landroid/os/Parcel;)I

    .line 899
    .line 900
    .line 901
    move-result v2

    .line 902
    const/4 v3, 0x0

    .line 903
    const/4 v4, 0x0

    .line 904
    move-object v5, v3

    .line 905
    move v6, v4

    .line 906
    move-object v4, v5

    .line 907
    :goto_c
    invoke-virtual/range {p1 .. p1}, Landroid/os/Parcel;->dataPosition()I

    .line 908
    .line 909
    .line 910
    move-result v7

    .line 911
    if-ge v7, v2, :cond_23

    .line 912
    .line 913
    invoke-virtual/range {p1 .. p1}, Landroid/os/Parcel;->readInt()I

    .line 914
    .line 915
    .line 916
    move-result v7

    .line 917
    int-to-char v8, v7

    .line 918
    const/4 v9, 0x1

    .line 919
    if-eq v8, v9, :cond_22

    .line 920
    .line 921
    const/4 v9, 0x2

    .line 922
    if-eq v8, v9, :cond_21

    .line 923
    .line 924
    const/4 v9, 0x3

    .line 925
    if-eq v8, v9, :cond_20

    .line 926
    .line 927
    const/4 v9, 0x4

    .line 928
    if-eq v8, v9, :cond_1f

    .line 929
    .line 930
    invoke-static {v1, v7}, LT2/a;->P(Landroid/os/Parcel;I)V

    .line 931
    .line 932
    .line 933
    goto :goto_c

    .line 934
    :cond_1f
    sget-object v5, LD0/a;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 935
    .line 936
    invoke-static {v1, v7, v5}, LT2/a;->m(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 937
    .line 938
    .line 939
    move-result-object v5

    .line 940
    check-cast v5, LD0/a;

    .line 941
    .line 942
    goto :goto_c

    .line 943
    :cond_20
    sget-object v4, Landroid/app/PendingIntent;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 944
    .line 945
    invoke-static {v1, v7, v4}, LT2/a;->m(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 946
    .line 947
    .line 948
    move-result-object v4

    .line 949
    check-cast v4, Landroid/app/PendingIntent;

    .line 950
    .line 951
    goto :goto_c

    .line 952
    :cond_21
    invoke-static {v1, v7}, LT2/a;->n(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 953
    .line 954
    .line 955
    move-result-object v3

    .line 956
    goto :goto_c

    .line 957
    :cond_22
    invoke-static {v1, v7}, LT2/a;->G(Landroid/os/Parcel;I)I

    .line 958
    .line 959
    .line 960
    move-result v6

    .line 961
    goto :goto_c

    .line 962
    :cond_23
    invoke-static {v1, v2}, LT2/a;->r(Landroid/os/Parcel;I)V

    .line 963
    .line 964
    .line 965
    new-instance v1, Lcom/google/android/gms/common/api/Status;

    .line 966
    .line 967
    invoke-direct {v1, v6, v3, v4, v5}, Lcom/google/android/gms/common/api/Status;-><init>(ILjava/lang/String;Landroid/app/PendingIntent;LD0/a;)V

    .line 968
    .line 969
    .line 970
    return-object v1

    .line 971
    :pswitch_2c
    invoke-static/range {p1 .. p1}, LT2/a;->U(Landroid/os/Parcel;)I

    .line 972
    .line 973
    .line 974
    move-result v2

    .line 975
    const/4 v3, 0x0

    .line 976
    const/4 v4, 0x0

    .line 977
    :goto_d
    invoke-virtual/range {p1 .. p1}, Landroid/os/Parcel;->dataPosition()I

    .line 978
    .line 979
    .line 980
    move-result v5

    .line 981
    if-ge v5, v2, :cond_26

    .line 982
    .line 983
    invoke-virtual/range {p1 .. p1}, Landroid/os/Parcel;->readInt()I

    .line 984
    .line 985
    .line 986
    move-result v5

    .line 987
    int-to-char v6, v5

    .line 988
    const/4 v7, 0x1

    .line 989
    if-eq v6, v7, :cond_25

    .line 990
    .line 991
    const/4 v7, 0x2

    .line 992
    if-eq v6, v7, :cond_24

    .line 993
    .line 994
    invoke-static {v1, v5}, LT2/a;->P(Landroid/os/Parcel;I)V

    .line 995
    .line 996
    .line 997
    goto :goto_d

    .line 998
    :cond_24
    invoke-static {v1, v5}, LT2/a;->n(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 999
    .line 1000
    .line 1001
    move-result-object v3

    .line 1002
    goto :goto_d

    .line 1003
    :cond_25
    invoke-static {v1, v5}, LT2/a;->G(Landroid/os/Parcel;I)I

    .line 1004
    .line 1005
    .line 1006
    move-result v4

    .line 1007
    goto :goto_d

    .line 1008
    :cond_26
    invoke-static {v1, v2}, LT2/a;->r(Landroid/os/Parcel;I)V

    .line 1009
    .line 1010
    .line 1011
    new-instance v1, Lcom/google/android/gms/common/api/Scope;

    .line 1012
    .line 1013
    invoke-direct {v1, v3, v4}, Lcom/google/android/gms/common/api/Scope;-><init>(Ljava/lang/String;I)V

    .line 1014
    .line 1015
    .line 1016
    return-object v1

    .line 1017
    :pswitch_2d
    invoke-static/range {p1 .. p1}, LT2/a;->U(Landroid/os/Parcel;)I

    .line 1018
    .line 1019
    .line 1020
    move-result v2

    .line 1021
    const-wide/16 v3, -0x1

    .line 1022
    .line 1023
    const/4 v5, 0x0

    .line 1024
    const/4 v6, 0x0

    .line 1025
    :goto_e
    invoke-virtual/range {p1 .. p1}, Landroid/os/Parcel;->dataPosition()I

    .line 1026
    .line 1027
    .line 1028
    move-result v7

    .line 1029
    if-ge v7, v2, :cond_2a

    .line 1030
    .line 1031
    invoke-virtual/range {p1 .. p1}, Landroid/os/Parcel;->readInt()I

    .line 1032
    .line 1033
    .line 1034
    move-result v7

    .line 1035
    int-to-char v8, v7

    .line 1036
    const/4 v9, 0x1

    .line 1037
    if-eq v8, v9, :cond_29

    .line 1038
    .line 1039
    const/4 v9, 0x2

    .line 1040
    if-eq v8, v9, :cond_28

    .line 1041
    .line 1042
    const/4 v9, 0x3

    .line 1043
    if-eq v8, v9, :cond_27

    .line 1044
    .line 1045
    invoke-static {v1, v7}, LT2/a;->P(Landroid/os/Parcel;I)V

    .line 1046
    .line 1047
    .line 1048
    goto :goto_e

    .line 1049
    :cond_27
    const/16 v3, 0x8

    .line 1050
    .line 1051
    invoke-static {v1, v7, v3}, LT2/a;->c0(Landroid/os/Parcel;II)V

    .line 1052
    .line 1053
    .line 1054
    invoke-virtual/range {p1 .. p1}, Landroid/os/Parcel;->readLong()J

    .line 1055
    .line 1056
    .line 1057
    move-result-wide v3

    .line 1058
    goto :goto_e

    .line 1059
    :cond_28
    invoke-static {v1, v7}, LT2/a;->G(Landroid/os/Parcel;I)I

    .line 1060
    .line 1061
    .line 1062
    move-result v5

    .line 1063
    goto :goto_e

    .line 1064
    :cond_29
    invoke-static {v1, v7}, LT2/a;->n(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 1065
    .line 1066
    .line 1067
    move-result-object v6

    .line 1068
    goto :goto_e

    .line 1069
    :cond_2a
    invoke-static {v1, v2}, LT2/a;->r(Landroid/os/Parcel;I)V

    .line 1070
    .line 1071
    .line 1072
    new-instance v1, LD0/c;

    .line 1073
    .line 1074
    invoke-direct {v1, v3, v4, v6, v5}, LD0/c;-><init>(JLjava/lang/String;I)V

    .line 1075
    .line 1076
    .line 1077
    return-object v1

    .line 1078
    :pswitch_2e
    invoke-static/range {p1 .. p1}, LT2/a;->U(Landroid/os/Parcel;)I

    .line 1079
    .line 1080
    .line 1081
    move-result v2

    .line 1082
    const/4 v3, 0x0

    .line 1083
    const/4 v4, 0x0

    .line 1084
    move v5, v4

    .line 1085
    move v6, v5

    .line 1086
    move-object v4, v3

    .line 1087
    :goto_f
    invoke-virtual/range {p1 .. p1}, Landroid/os/Parcel;->dataPosition()I

    .line 1088
    .line 1089
    .line 1090
    move-result v7

    .line 1091
    if-ge v7, v2, :cond_2f

    .line 1092
    .line 1093
    invoke-virtual/range {p1 .. p1}, Landroid/os/Parcel;->readInt()I

    .line 1094
    .line 1095
    .line 1096
    move-result v7

    .line 1097
    int-to-char v8, v7

    .line 1098
    const/4 v9, 0x1

    .line 1099
    if-eq v8, v9, :cond_2e

    .line 1100
    .line 1101
    const/4 v9, 0x2

    .line 1102
    if-eq v8, v9, :cond_2d

    .line 1103
    .line 1104
    const/4 v9, 0x3

    .line 1105
    if-eq v8, v9, :cond_2c

    .line 1106
    .line 1107
    const/4 v9, 0x4

    .line 1108
    if-eq v8, v9, :cond_2b

    .line 1109
    .line 1110
    invoke-static {v1, v7}, LT2/a;->P(Landroid/os/Parcel;I)V

    .line 1111
    .line 1112
    .line 1113
    goto :goto_f

    .line 1114
    :cond_2b
    invoke-static {v1, v7}, LT2/a;->n(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 1115
    .line 1116
    .line 1117
    move-result-object v4

    .line 1118
    goto :goto_f

    .line 1119
    :cond_2c
    sget-object v3, Landroid/app/PendingIntent;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1120
    .line 1121
    invoke-static {v1, v7, v3}, LT2/a;->m(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 1122
    .line 1123
    .line 1124
    move-result-object v3

    .line 1125
    check-cast v3, Landroid/app/PendingIntent;

    .line 1126
    .line 1127
    goto :goto_f

    .line 1128
    :cond_2d
    invoke-static {v1, v7}, LT2/a;->G(Landroid/os/Parcel;I)I

    .line 1129
    .line 1130
    .line 1131
    move-result v6

    .line 1132
    goto :goto_f

    .line 1133
    :cond_2e
    invoke-static {v1, v7}, LT2/a;->G(Landroid/os/Parcel;I)I

    .line 1134
    .line 1135
    .line 1136
    move-result v5

    .line 1137
    goto :goto_f

    .line 1138
    :cond_2f
    invoke-static {v1, v2}, LT2/a;->r(Landroid/os/Parcel;I)V

    .line 1139
    .line 1140
    .line 1141
    new-instance v1, LD0/a;

    .line 1142
    .line 1143
    invoke-direct {v1, v5, v6, v3, v4}, LD0/a;-><init>(IILandroid/app/PendingIntent;Ljava/lang/String;)V

    .line 1144
    .line 1145
    .line 1146
    return-object v1

    .line 1147
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2e
        :pswitch_2d
        :pswitch_2c
        :pswitch_2b
        :pswitch_2a
        :pswitch_29
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_16
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    .line 1148
    .line 1149
    .line 1150
    .line 1151
    .line 1152
    .line 1153
    .line 1154
    .line 1155
    .line 1156
    .line 1157
    .line 1158
    .line 1159
    .line 1160
    .line 1161
    .line 1162
    .line 1163
    .line 1164
    .line 1165
    .line 1166
    .line 1167
    .line 1168
    .line 1169
    .line 1170
    .line 1171
    .line 1172
    .line 1173
    .line 1174
    .line 1175
    .line 1176
    .line 1177
    .line 1178
    .line 1179
    .line 1180
    .line 1181
    .line 1182
    .line 1183
    .line 1184
    .line 1185
    :pswitch_data_1
    .packed-switch 0x1
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_7
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
    .end packed-switch

    .line 1186
    .line 1187
    .line 1188
    .line 1189
    .line 1190
    .line 1191
    .line 1192
    .line 1193
    .line 1194
    .line 1195
    .line 1196
    .line 1197
    .line 1198
    .line 1199
    .line 1200
    .line 1201
    .line 1202
    .line 1203
    .line 1204
    .line 1205
    .line 1206
    .line 1207
    .line 1208
    .line 1209
    .line 1210
    .line 1211
    .line 1212
    .line 1213
    .line 1214
    .line 1215
    .line 1216
    .line 1217
    .line 1218
    .line 1219
    :pswitch_data_2
    .packed-switch 0x1
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
    .end packed-switch

    .line 1220
    .line 1221
    .line 1222
    .line 1223
    .line 1224
    .line 1225
    .line 1226
    .line 1227
    .line 1228
    .line 1229
    .line 1230
    .line 1231
    .line 1232
    .line 1233
    .line 1234
    .line 1235
    :pswitch_data_3
    .packed-switch 0x1
        :pswitch_28
        :pswitch_27
        :pswitch_26
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
    .end packed-switch
.end method

.method public final newArray(I)[Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, LD0/j;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-array p1, p1, [Ld/f;

    .line 7
    .line 8
    return-object p1

    .line 9
    :pswitch_0
    new-array p1, p1, [Ld/a;

    .line 10
    .line 11
    return-object p1

    .line 12
    :pswitch_1
    new-array p1, p1, [Landroidx/versionedparcelable/ParcelImpl;

    .line 13
    .line 14
    return-object p1

    .line 15
    :pswitch_2
    new-array p1, p1, [LT/K;

    .line 16
    .line 17
    return-object p1

    .line 18
    :pswitch_3
    new-array p1, p1, [LT/I;

    .line 19
    .line 20
    return-object p1

    .line 21
    :pswitch_4
    new-array p1, p1, [LT/m;

    .line 22
    .line 23
    return-object p1

    .line 24
    :pswitch_5
    new-array p1, p1, [LI1/B;

    .line 25
    .line 26
    return-object p1

    .line 27
    :pswitch_6
    new-array p1, p1, [LG0/c;

    .line 28
    .line 29
    return-object p1

    .line 30
    :pswitch_7
    new-array p1, p1, [LG0/b;

    .line 31
    .line 32
    return-object p1

    .line 33
    :pswitch_8
    new-array p1, p1, [LG0/u;

    .line 34
    .line 35
    return-object p1

    .line 36
    :pswitch_9
    new-array p1, p1, [LG0/g;

    .line 37
    .line 38
    return-object p1

    .line 39
    :pswitch_a
    new-array p1, p1, [LG0/e;

    .line 40
    .line 41
    return-object p1

    .line 42
    :pswitch_b
    new-array p1, p1, [LG0/h;

    .line 43
    .line 44
    return-object p1

    .line 45
    :pswitch_c
    new-array p1, p1, [LG/j;

    .line 46
    .line 47
    return-object p1

    .line 48
    :pswitch_d
    new-array p1, p1, [Lcom/google/android/gms/common/api/Status;

    .line 49
    .line 50
    return-object p1

    .line 51
    :pswitch_e
    new-array p1, p1, [Lcom/google/android/gms/common/api/Scope;

    .line 52
    .line 53
    return-object p1

    .line 54
    :pswitch_f
    new-array p1, p1, [LD0/c;

    .line 55
    .line 56
    return-object p1

    .line 57
    :pswitch_10
    new-array p1, p1, [LD0/a;

    .line 58
    .line 59
    return-object p1

    .line 60
    nop

    .line 61
    :pswitch_data_0
    .packed-switch 0x0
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
