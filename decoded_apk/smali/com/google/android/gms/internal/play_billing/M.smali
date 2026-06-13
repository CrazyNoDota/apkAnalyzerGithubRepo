.class public final enum Lcom/google/android/gms/internal/play_billing/M;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum g:Lcom/google/android/gms/internal/play_billing/M;

.field public static final h:Lcom/google/android/gms/internal/play_billing/Y;

.field public static final synthetic i:[Lcom/google/android/gms/internal/play_billing/M;


# instance fields
.field public final f:I


# direct methods
.method static constructor <clinit>()V
    .locals 18

    .line 1
    new-instance v0, Lcom/google/android/gms/internal/play_billing/M;

    .line 2
    .line 3
    const-string v1, "RESPONSE_CODE_UNSPECIFIED"

    .line 4
    .line 5
    const/4 v15, 0x0

    .line 6
    const/16 v2, -0x3e7

    .line 7
    .line 8
    invoke-direct {v0, v15, v1, v2}, Lcom/google/android/gms/internal/play_billing/M;-><init>(ILjava/lang/String;I)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Lcom/google/android/gms/internal/play_billing/M;->g:Lcom/google/android/gms/internal/play_billing/M;

    .line 12
    .line 13
    new-instance v1, Lcom/google/android/gms/internal/play_billing/M;

    .line 14
    .line 15
    const-string v2, "SERVICE_TIMEOUT"

    .line 16
    .line 17
    const/4 v14, 0x1

    .line 18
    const/4 v3, -0x3

    .line 19
    invoke-direct {v1, v14, v2, v3}, Lcom/google/android/gms/internal/play_billing/M;-><init>(ILjava/lang/String;I)V

    .line 20
    .line 21
    .line 22
    new-instance v2, Lcom/google/android/gms/internal/play_billing/M;

    .line 23
    .line 24
    const-string v3, "FEATURE_NOT_SUPPORTED"

    .line 25
    .line 26
    const/4 v4, 0x2

    .line 27
    const/4 v5, -0x2

    .line 28
    invoke-direct {v2, v4, v3, v5}, Lcom/google/android/gms/internal/play_billing/M;-><init>(ILjava/lang/String;I)V

    .line 29
    .line 30
    .line 31
    new-instance v3, Lcom/google/android/gms/internal/play_billing/M;

    .line 32
    .line 33
    const-string v5, "SERVICE_DISCONNECTED"

    .line 34
    .line 35
    const/4 v6, 0x3

    .line 36
    const/4 v7, -0x1

    .line 37
    invoke-direct {v3, v6, v5, v7}, Lcom/google/android/gms/internal/play_billing/M;-><init>(ILjava/lang/String;I)V

    .line 38
    .line 39
    .line 40
    new-instance v5, Lcom/google/android/gms/internal/play_billing/M;

    .line 41
    .line 42
    const-string v7, "OK"

    .line 43
    .line 44
    const/4 v8, 0x4

    .line 45
    invoke-direct {v5, v8, v7, v15}, Lcom/google/android/gms/internal/play_billing/M;-><init>(ILjava/lang/String;I)V

    .line 46
    .line 47
    .line 48
    new-instance v7, Lcom/google/android/gms/internal/play_billing/M;

    .line 49
    .line 50
    const-string v9, "USER_CANCELED"

    .line 51
    .line 52
    const/4 v10, 0x5

    .line 53
    invoke-direct {v7, v10, v9, v14}, Lcom/google/android/gms/internal/play_billing/M;-><init>(ILjava/lang/String;I)V

    .line 54
    .line 55
    .line 56
    new-instance v9, Lcom/google/android/gms/internal/play_billing/M;

    .line 57
    .line 58
    const-string v11, "SERVICE_UNAVAILABLE"

    .line 59
    .line 60
    const/4 v12, 0x6

    .line 61
    invoke-direct {v9, v12, v11, v4}, Lcom/google/android/gms/internal/play_billing/M;-><init>(ILjava/lang/String;I)V

    .line 62
    .line 63
    .line 64
    new-instance v11, Lcom/google/android/gms/internal/play_billing/M;

    .line 65
    .line 66
    const-string v4, "BILLING_UNAVAILABLE"

    .line 67
    .line 68
    const/4 v13, 0x7

    .line 69
    invoke-direct {v11, v13, v4, v6}, Lcom/google/android/gms/internal/play_billing/M;-><init>(ILjava/lang/String;I)V

    .line 70
    .line 71
    .line 72
    new-instance v6, Lcom/google/android/gms/internal/play_billing/M;

    .line 73
    .line 74
    const-string v4, "ITEM_UNAVAILABLE"

    .line 75
    .line 76
    const/16 v15, 0x8

    .line 77
    .line 78
    invoke-direct {v6, v15, v4, v8}, Lcom/google/android/gms/internal/play_billing/M;-><init>(ILjava/lang/String;I)V

    .line 79
    .line 80
    .line 81
    new-instance v8, Lcom/google/android/gms/internal/play_billing/M;

    .line 82
    .line 83
    const-string v4, "DEVELOPER_ERROR"

    .line 84
    .line 85
    const/16 v14, 0x9

    .line 86
    .line 87
    invoke-direct {v8, v14, v4, v10}, Lcom/google/android/gms/internal/play_billing/M;-><init>(ILjava/lang/String;I)V

    .line 88
    .line 89
    .line 90
    new-instance v10, Lcom/google/android/gms/internal/play_billing/M;

    .line 91
    .line 92
    const-string v4, "ERROR"

    .line 93
    .line 94
    const/16 v14, 0xa

    .line 95
    .line 96
    invoke-direct {v10, v14, v4, v12}, Lcom/google/android/gms/internal/play_billing/M;-><init>(ILjava/lang/String;I)V

    .line 97
    .line 98
    .line 99
    new-instance v12, Lcom/google/android/gms/internal/play_billing/M;

    .line 100
    .line 101
    const-string v4, "ITEM_ALREADY_OWNED"

    .line 102
    .line 103
    const/16 v14, 0xb

    .line 104
    .line 105
    invoke-direct {v12, v14, v4, v13}, Lcom/google/android/gms/internal/play_billing/M;-><init>(ILjava/lang/String;I)V

    .line 106
    .line 107
    .line 108
    new-instance v13, Lcom/google/android/gms/internal/play_billing/M;

    .line 109
    .line 110
    const-string v4, "ITEM_NOT_OWNED"

    .line 111
    .line 112
    const/16 v14, 0xc

    .line 113
    .line 114
    invoke-direct {v13, v14, v4, v15}, Lcom/google/android/gms/internal/play_billing/M;-><init>(ILjava/lang/String;I)V

    .line 115
    .line 116
    .line 117
    new-instance v4, Lcom/google/android/gms/internal/play_billing/M;

    .line 118
    .line 119
    const-string v15, "EXPIRED_OFFER_TOKEN"

    .line 120
    .line 121
    const/16 v14, 0xd

    .line 122
    .line 123
    move-object/from16 v17, v6

    .line 124
    .line 125
    const/16 v6, 0xb

    .line 126
    .line 127
    invoke-direct {v4, v14, v15, v6}, Lcom/google/android/gms/internal/play_billing/M;-><init>(ILjava/lang/String;I)V

    .line 128
    .line 129
    .line 130
    new-instance v14, Lcom/google/android/gms/internal/play_billing/M;

    .line 131
    .line 132
    const-string v6, "NETWORK_ERROR"

    .line 133
    .line 134
    const/16 v15, 0xe

    .line 135
    .line 136
    move-object/from16 v16, v4

    .line 137
    .line 138
    const/16 v4, 0xc

    .line 139
    .line 140
    invoke-direct {v14, v15, v6, v4}, Lcom/google/android/gms/internal/play_billing/M;-><init>(ILjava/lang/String;I)V

    .line 141
    .line 142
    .line 143
    move-object/from16 v15, v16

    .line 144
    .line 145
    move-object v4, v5

    .line 146
    move-object v5, v7

    .line 147
    move-object/from16 v16, v17

    .line 148
    .line 149
    move-object v6, v9

    .line 150
    move-object v7, v11

    .line 151
    move-object v9, v8

    .line 152
    move-object/from16 v8, v16

    .line 153
    .line 154
    move-object v11, v12

    .line 155
    move-object v12, v13

    .line 156
    move-object v13, v15

    .line 157
    const/4 v15, 0x1

    .line 158
    filled-new-array/range {v0 .. v14}, [Lcom/google/android/gms/internal/play_billing/M;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    sput-object v0, Lcom/google/android/gms/internal/play_billing/M;->i:[Lcom/google/android/gms/internal/play_billing/M;

    .line 163
    .line 164
    new-instance v0, LE1/b;

    .line 165
    .line 166
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 167
    .line 168
    .line 169
    const/16 v1, 0x8

    .line 170
    .line 171
    new-array v1, v1, [Ljava/lang/Object;

    .line 172
    .line 173
    iput-object v1, v0, LE1/b;->b:Ljava/lang/Object;

    .line 174
    .line 175
    const/4 v1, 0x0

    .line 176
    iput v1, v0, LE1/b;->a:I

    .line 177
    .line 178
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/M;->values()[Lcom/google/android/gms/internal/play_billing/M;

    .line 179
    .line 180
    .line 181
    move-result-object v2

    .line 182
    array-length v3, v2

    .line 183
    :goto_0
    if-ge v1, v3, :cond_1

    .line 184
    .line 185
    aget-object v4, v2, v1

    .line 186
    .line 187
    iget v5, v4, Lcom/google/android/gms/internal/play_billing/M;->f:I

    .line 188
    .line 189
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 190
    .line 191
    .line 192
    move-result-object v5

    .line 193
    iget v6, v0, LE1/b;->a:I

    .line 194
    .line 195
    add-int/2addr v6, v15

    .line 196
    iget-object v7, v0, LE1/b;->b:Ljava/lang/Object;

    .line 197
    .line 198
    check-cast v7, [Ljava/lang/Object;

    .line 199
    .line 200
    array-length v8, v7

    .line 201
    add-int/2addr v6, v6

    .line 202
    if-le v6, v8, :cond_0

    .line 203
    .line 204
    invoke-static {v8, v6}, Lcom/google/android/gms/internal/play_billing/x;->b(II)I

    .line 205
    .line 206
    .line 207
    move-result v6

    .line 208
    invoke-static {v7, v6}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 209
    .line 210
    .line 211
    move-result-object v6

    .line 212
    iput-object v6, v0, LE1/b;->b:Ljava/lang/Object;

    .line 213
    .line 214
    :cond_0
    iget-object v6, v0, LE1/b;->b:Ljava/lang/Object;

    .line 215
    .line 216
    check-cast v6, [Ljava/lang/Object;

    .line 217
    .line 218
    iget v7, v0, LE1/b;->a:I

    .line 219
    .line 220
    add-int v8, v7, v7

    .line 221
    .line 222
    aput-object v5, v6, v8

    .line 223
    .line 224
    add-int/2addr v8, v15

    .line 225
    aput-object v4, v6, v8

    .line 226
    .line 227
    add-int/2addr v7, v15

    .line 228
    iput v7, v0, LE1/b;->a:I

    .line 229
    .line 230
    add-int/lit8 v1, v1, 0x1

    .line 231
    .line 232
    goto :goto_0

    .line 233
    :cond_1
    iget-object v1, v0, LE1/b;->c:Ljava/lang/Object;

    .line 234
    .line 235
    check-cast v1, Lcom/google/android/gms/internal/play_billing/E;

    .line 236
    .line 237
    if-nez v1, :cond_3

    .line 238
    .line 239
    iget v1, v0, LE1/b;->a:I

    .line 240
    .line 241
    iget-object v2, v0, LE1/b;->b:Ljava/lang/Object;

    .line 242
    .line 243
    check-cast v2, [Ljava/lang/Object;

    .line 244
    .line 245
    invoke-static {v1, v2, v0}, Lcom/google/android/gms/internal/play_billing/Y;->a(I[Ljava/lang/Object;LE1/b;)Lcom/google/android/gms/internal/play_billing/Y;

    .line 246
    .line 247
    .line 248
    move-result-object v1

    .line 249
    iget-object v0, v0, LE1/b;->c:Ljava/lang/Object;

    .line 250
    .line 251
    check-cast v0, Lcom/google/android/gms/internal/play_billing/E;

    .line 252
    .line 253
    if-nez v0, :cond_2

    .line 254
    .line 255
    sput-object v1, Lcom/google/android/gms/internal/play_billing/M;->h:Lcom/google/android/gms/internal/play_billing/Y;

    .line 256
    .line 257
    return-void

    .line 258
    :cond_2
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/E;->a()Ljava/lang/IllegalArgumentException;

    .line 259
    .line 260
    .line 261
    move-result-object v0

    .line 262
    throw v0

    .line 263
    :cond_3
    invoke-virtual {v1}, Lcom/google/android/gms/internal/play_billing/E;->a()Ljava/lang/IllegalArgumentException;

    .line 264
    .line 265
    .line 266
    move-result-object v0

    .line 267
    throw v0
.end method

.method public constructor <init>(ILjava/lang/String;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p2, p1}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput p3, p0, Lcom/google/android/gms/internal/play_billing/M;->f:I

    .line 5
    .line 6
    return-void
.end method

.method public static values()[Lcom/google/android/gms/internal/play_billing/M;
    .locals 1

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/play_billing/M;->i:[Lcom/google/android/gms/internal/play_billing/M;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/google/android/gms/internal/play_billing/M;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/google/android/gms/internal/play_billing/M;

    .line 8
    .line 9
    return-object v0
.end method
