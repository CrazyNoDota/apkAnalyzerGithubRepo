.class public final synthetic LB/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp1/c;
.implements LW0/a;
.implements Lo0/e;
.implements Lb2/c;


# instance fields
.field public final synthetic f:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, LB/c;->f:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 2
    iput p1, p0, LB/c;->f:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private final f(Le1/n;)LX0/b;
    .locals 5

    .line 1
    sget-object v0, LX0/o;->a:LX0/o;

    .line 2
    .line 3
    const-string v1, "type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key"

    .line 4
    .line 5
    iget-object v2, p1, Le1/n;->a:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v2, Ljava/lang/String;

    .line 8
    .line 9
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_5

    .line 14
    .line 15
    :try_start_0
    iget-object v1, p1, Le1/n;->c:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v1, Lcom/google/crypto/tink/shaded/protobuf/i;

    .line 18
    .line 19
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/o;->a()Lcom/google/crypto/tink/shaded/protobuf/o;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-static {v1, v2}, Lj1/u0;->D(Lcom/google/crypto/tink/shaded/protobuf/i;Lcom/google/crypto/tink/shaded/protobuf/o;)Lj1/u0;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v1}, Lj1/u0;->B()I

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-nez v2, :cond_4

    .line 32
    .line 33
    iget-object v2, p1, Le1/n;->e:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast v2, Lj1/r0;

    .line 36
    .line 37
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    const/4 v4, 0x1

    .line 42
    if-eq v3, v4, :cond_3

    .line 43
    .line 44
    const/4 v4, 0x2

    .line 45
    if-eq v3, v4, :cond_2

    .line 46
    .line 47
    const/4 v4, 0x3

    .line 48
    if-eq v3, v4, :cond_1

    .line 49
    .line 50
    const/4 v4, 0x4

    .line 51
    if-ne v3, v4, :cond_0

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_0
    new-instance p1, Ljava/security/GeneralSecurityException;

    .line 55
    .line 56
    new-instance v0, Ljava/lang/StringBuilder;

    .line 57
    .line 58
    const-string v1, "Unable to parse OutputPrefixType: "

    .line 59
    .line 60
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v2}, Lj1/r0;->b()I

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    throw p1

    .line 78
    :cond_1
    sget-object v2, LY0/j;->y:LY0/j;

    .line 79
    .line 80
    goto :goto_1

    .line 81
    :cond_2
    :goto_0
    sget-object v2, LY0/j;->x:LY0/j;

    .line 82
    .line 83
    goto :goto_1

    .line 84
    :cond_3
    sget-object v2, LY0/j;->w:LY0/j;

    .line 85
    .line 86
    :goto_1
    invoke-virtual {v1}, Lj1/u0;->A()Lcom/google/crypto/tink/shaded/protobuf/i;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/i;->k()[B

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    invoke-static {v1, v0}, Lb0/o;->c([BLX0/o;)Lb0/o;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    iget-object p1, p1, Le1/n;->f:Ljava/lang/Object;

    .line 99
    .line 100
    check-cast p1, Ljava/lang/Integer;

    .line 101
    .line 102
    invoke-static {v2, v0, p1}, LY0/z;->b(LY0/j;Lb0/o;Ljava/lang/Integer;)LY0/z;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    return-object p1

    .line 107
    :cond_4
    new-instance p1, Ljava/security/GeneralSecurityException;

    .line 108
    .line 109
    const-string v0, "Only version 0 keys are accepted"

    .line 110
    .line 111
    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    throw p1
    :try_end_0
    .catch Lcom/google/crypto/tink/shaded/protobuf/C; {:try_start_0 .. :try_end_0} :catch_0

    .line 115
    :catch_0
    new-instance p1, Ljava/security/GeneralSecurityException;

    .line 116
    .line 117
    const-string v0, "Parsing XChaCha20Poly1305Key failed"

    .line 118
    .line 119
    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    throw p1

    .line 123
    :cond_5
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 124
    .line 125
    const-string v0, "Wrong type URL in call to XChaCha20Poly1305Parameters.parseParameters"

    .line 126
    .line 127
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    throw p1
.end method

.method private final g(Le1/n;)LX0/b;
    .locals 6

    .line 1
    sget-object v0, LX0/o;->a:LX0/o;

    .line 2
    .line 3
    const-string v1, "type.googleapis.com/google.crypto.tink.AesSivKey"

    .line 4
    .line 5
    iget-object v2, p1, Le1/n;->a:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v2, Ljava/lang/String;

    .line 8
    .line 9
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_5

    .line 14
    .line 15
    :try_start_0
    iget-object v1, p1, Le1/n;->c:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v1, Lcom/google/crypto/tink/shaded/protobuf/i;

    .line 18
    .line 19
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/o;->a()Lcom/google/crypto/tink/shaded/protobuf/o;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-static {v1, v2}, Lj1/F;->D(Lcom/google/crypto/tink/shaded/protobuf/i;Lcom/google/crypto/tink/shaded/protobuf/o;)Lj1/F;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v1}, Lj1/F;->B()I

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-nez v2, :cond_4

    .line 32
    .line 33
    invoke-virtual {v1}, Lj1/F;->A()Lcom/google/crypto/tink/shaded/protobuf/i;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    invoke-virtual {v2}, Lcom/google/crypto/tink/shaded/protobuf/i;->size()I

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    const/16 v3, 0x20

    .line 42
    .line 43
    if-eq v2, v3, :cond_1

    .line 44
    .line 45
    const/16 v3, 0x30

    .line 46
    .line 47
    if-eq v2, v3, :cond_1

    .line 48
    .line 49
    const/16 v3, 0x40

    .line 50
    .line 51
    if-ne v2, v3, :cond_0

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_0
    new-instance p1, Ljava/security/InvalidAlgorithmParameterException;

    .line 55
    .line 56
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    const-string v1, "Invalid key size %d; only 32-byte, 48-byte and 64-byte AES-SIV keys are supported"

    .line 65
    .line 66
    invoke-static {v1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    invoke-direct {p1, v0}, Ljava/security/InvalidAlgorithmParameterException;-><init>(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    throw p1

    .line 74
    :cond_1
    :goto_0
    iget-object v3, p1, Le1/n;->e:Ljava/lang/Object;

    .line 75
    .line 76
    check-cast v3, Lj1/r0;

    .line 77
    .line 78
    sget-object v4, Lc1/d;->e:Ljava/util/Map;

    .line 79
    .line 80
    invoke-interface {v4, v3}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result v5

    .line 84
    if-eqz v5, :cond_3

    .line 85
    .line 86
    invoke-interface {v4, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v3

    .line 90
    check-cast v3, Lc1/b;

    .line 91
    .line 92
    if-eqz v3, :cond_2

    .line 93
    .line 94
    new-instance v4, Lc1/c;

    .line 95
    .line 96
    invoke-direct {v4, v2, v3}, Lc1/c;-><init>(ILc1/b;)V

    .line 97
    .line 98
    .line 99
    new-instance v2, LC0/d;

    .line 100
    .line 101
    const/16 v3, 0x14

    .line 102
    .line 103
    const/4 v5, 0x0

    .line 104
    invoke-direct {v2, v3, v5}, LC0/d;-><init>(IZ)V

    .line 105
    .line 106
    .line 107
    const/4 v3, 0x0

    .line 108
    iput-object v3, v2, LC0/d;->g:Ljava/lang/Object;

    .line 109
    .line 110
    iput-object v3, v2, LC0/d;->i:Ljava/lang/Object;

    .line 111
    .line 112
    iput-object v4, v2, LC0/d;->h:Ljava/lang/Object;

    .line 113
    .line 114
    invoke-virtual {v1}, Lj1/F;->A()Lcom/google/crypto/tink/shaded/protobuf/i;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/i;->k()[B

    .line 119
    .line 120
    .line 121
    move-result-object v1

    .line 122
    invoke-static {v1, v0}, Lb0/o;->c([BLX0/o;)Lb0/o;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    iput-object v0, v2, LC0/d;->g:Ljava/lang/Object;

    .line 127
    .line 128
    iget-object p1, p1, Le1/n;->f:Ljava/lang/Object;

    .line 129
    .line 130
    check-cast p1, Ljava/lang/Integer;

    .line 131
    .line 132
    iput-object p1, v2, LC0/d;->i:Ljava/lang/Object;

    .line 133
    .line 134
    invoke-virtual {v2}, LC0/d;->g()Lc1/a;

    .line 135
    .line 136
    .line 137
    move-result-object p1

    .line 138
    return-object p1

    .line 139
    :cond_2
    new-instance p1, Ljava/security/GeneralSecurityException;

    .line 140
    .line 141
    const-string v0, "Variant is not set"

    .line 142
    .line 143
    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    throw p1

    .line 147
    :cond_3
    new-instance p1, Ljava/security/GeneralSecurityException;

    .line 148
    .line 149
    new-instance v0, Ljava/lang/StringBuilder;

    .line 150
    .line 151
    const-string v1, "Unable to parse OutputPrefixType: "

    .line 152
    .line 153
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 154
    .line 155
    .line 156
    invoke-virtual {v3}, Lj1/r0;->b()I

    .line 157
    .line 158
    .line 159
    move-result v1

    .line 160
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 161
    .line 162
    .line 163
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 168
    .line 169
    .line 170
    throw p1

    .line 171
    :cond_4
    new-instance p1, Ljava/security/GeneralSecurityException;

    .line 172
    .line 173
    const-string v0, "Only version 0 keys are accepted"

    .line 174
    .line 175
    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 176
    .line 177
    .line 178
    throw p1
    :try_end_0
    .catch Lcom/google/crypto/tink/shaded/protobuf/C; {:try_start_0 .. :try_end_0} :catch_0

    .line 179
    :catch_0
    new-instance p1, Ljava/security/GeneralSecurityException;

    .line 180
    .line 181
    const-string v0, "Parsing AesSivKey failed"

    .line 182
    .line 183
    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 184
    .line 185
    .line 186
    throw p1

    .line 187
    :cond_5
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 188
    .line 189
    const-string v0, "Wrong type URL in call to AesSivParameters.parseParameters"

    .line 190
    .line 191
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 192
    .line 193
    .line 194
    throw p1
.end method

.method private final h(Le1/n;)LX0/b;
    .locals 7

    .line 1
    sget-object v0, LX0/o;->a:LX0/o;

    .line 2
    .line 3
    const-string v1, "type.googleapis.com/google.crypto.tink.AesCmacKey"

    .line 4
    .line 5
    iget-object v2, p1, Le1/n;->a:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v2, Ljava/lang/String;

    .line 8
    .line 9
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_2

    .line 14
    .line 15
    :try_start_0
    iget-object v1, p1, Le1/n;->c:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v1, Lcom/google/crypto/tink/shaded/protobuf/i;

    .line 18
    .line 19
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/o;->a()Lcom/google/crypto/tink/shaded/protobuf/o;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-static {v1, v2}, Lj1/b;->F(Lcom/google/crypto/tink/shaded/protobuf/i;Lcom/google/crypto/tink/shaded/protobuf/o;)Lj1/b;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v1}, Lj1/b;->D()I

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-nez v2, :cond_1

    .line 32
    .line 33
    new-instance v2, LC0/d;

    .line 34
    .line 35
    const/16 v3, 0x18

    .line 36
    .line 37
    const/4 v4, 0x0

    .line 38
    invoke-direct {v2, v3, v4}, LC0/d;-><init>(IZ)V

    .line 39
    .line 40
    .line 41
    const/4 v3, 0x0

    .line 42
    iput-object v3, v2, LC0/d;->h:Ljava/lang/Object;

    .line 43
    .line 44
    iput-object v3, v2, LC0/d;->g:Ljava/lang/Object;

    .line 45
    .line 46
    sget-object v4, Lf1/d;->f:Lf1/d;

    .line 47
    .line 48
    iput-object v4, v2, LC0/d;->i:Ljava/lang/Object;

    .line 49
    .line 50
    invoke-virtual {v1}, Lj1/b;->B()Lcom/google/crypto/tink/shaded/protobuf/i;

    .line 51
    .line 52
    .line 53
    move-result-object v4

    .line 54
    invoke-virtual {v4}, Lcom/google/crypto/tink/shaded/protobuf/i;->size()I

    .line 55
    .line 56
    .line 57
    move-result v4

    .line 58
    invoke-virtual {v2, v4}, LC0/d;->O(I)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v1}, Lj1/b;->C()Lj1/f;

    .line 62
    .line 63
    .line 64
    move-result-object v4

    .line 65
    invoke-virtual {v4}, Lj1/f;->A()I

    .line 66
    .line 67
    .line 68
    move-result v4

    .line 69
    const/16 v5, 0xa

    .line 70
    .line 71
    if-lt v4, v5, :cond_0

    .line 72
    .line 73
    const/16 v5, 0x10

    .line 74
    .line 75
    if-lt v5, v4, :cond_0

    .line 76
    .line 77
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 78
    .line 79
    .line 80
    move-result-object v4

    .line 81
    iput-object v4, v2, LC0/d;->g:Ljava/lang/Object;

    .line 82
    .line 83
    iget-object v4, p1, Le1/n;->e:Ljava/lang/Object;

    .line 84
    .line 85
    check-cast v4, Lj1/r0;

    .line 86
    .line 87
    invoke-static {v4}, Lf1/f;->a(Lj1/r0;)Lf1/d;

    .line 88
    .line 89
    .line 90
    move-result-object v4

    .line 91
    iput-object v4, v2, LC0/d;->i:Ljava/lang/Object;

    .line 92
    .line 93
    invoke-virtual {v2}, LC0/d;->j()Lf1/e;

    .line 94
    .line 95
    .line 96
    move-result-object v2

    .line 97
    new-instance v4, LC0/d;

    .line 98
    .line 99
    const/16 v5, 0x17

    .line 100
    .line 101
    const/4 v6, 0x0

    .line 102
    invoke-direct {v4, v5, v6}, LC0/d;-><init>(IZ)V

    .line 103
    .line 104
    .line 105
    iput-object v3, v4, LC0/d;->g:Ljava/lang/Object;

    .line 106
    .line 107
    iput-object v3, v4, LC0/d;->i:Ljava/lang/Object;

    .line 108
    .line 109
    iput-object v2, v4, LC0/d;->h:Ljava/lang/Object;

    .line 110
    .line 111
    invoke-virtual {v1}, Lj1/b;->B()Lcom/google/crypto/tink/shaded/protobuf/i;

    .line 112
    .line 113
    .line 114
    move-result-object v1

    .line 115
    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/i;->k()[B

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    invoke-static {v1, v0}, Lb0/o;->c([BLX0/o;)Lb0/o;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    iput-object v0, v4, LC0/d;->g:Ljava/lang/Object;

    .line 124
    .line 125
    iget-object p1, p1, Le1/n;->f:Ljava/lang/Object;

    .line 126
    .line 127
    check-cast p1, Ljava/lang/Integer;

    .line 128
    .line 129
    iput-object p1, v4, LC0/d;->i:Ljava/lang/Object;

    .line 130
    .line 131
    invoke-virtual {v4}, LC0/d;->i()Lf1/a;

    .line 132
    .line 133
    .line 134
    move-result-object p1

    .line 135
    return-object p1

    .line 136
    :cond_0
    new-instance p1, Ljava/security/GeneralSecurityException;

    .line 137
    .line 138
    const-string v0, "Invalid tag size for AesCmacParameters: "

    .line 139
    .line 140
    invoke-static {v0, v4}, LA2/h;->j(Ljava/lang/String;I)Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    throw p1

    .line 148
    :cond_1
    new-instance p1, Ljava/security/GeneralSecurityException;

    .line 149
    .line 150
    const-string v0, "Only version 0 keys are accepted"

    .line 151
    .line 152
    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 153
    .line 154
    .line 155
    throw p1
    :try_end_0
    .catch Lcom/google/crypto/tink/shaded/protobuf/C; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 156
    :catch_0
    new-instance p1, Ljava/security/GeneralSecurityException;

    .line 157
    .line 158
    const-string v0, "Parsing AesCmacKey failed"

    .line 159
    .line 160
    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 161
    .line 162
    .line 163
    throw p1

    .line 164
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 165
    .line 166
    const-string v0, "Wrong type URL in call to AesCmacParameters.parseParameters"

    .line 167
    .line 168
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 169
    .line 170
    .line 171
    throw p1
.end method


# virtual methods
.method public a(Landroid/content/Context;Lz1/g;)LC0/d;
    .locals 1

    .line 1
    iget v0, p0, LB/c;->f:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-instance v0, LN1/d;

    .line 7
    .line 8
    invoke-direct {v0, p1, p2}, LC0/d;-><init>(Landroid/content/Context;Lz1/g;)V

    .line 9
    .line 10
    .line 11
    return-object v0

    .line 12
    :pswitch_0
    new-instance v0, LC0/d;

    .line 13
    .line 14
    invoke-direct {v0, p1, p2}, LC0/d;-><init>(Landroid/content/Context;Lz1/g;)V

    .line 15
    .line 16
    .line 17
    return-object v0

    .line 18
    nop

    .line 19
    :pswitch_data_0
    .packed-switch 0xa
        :pswitch_0
    .end packed-switch
.end method

.method public apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, LJ1/e;

    .line 2
    .line 3
    sget-object v0, LI1/y;->a:Lk2/h;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    new-instance v1, Ljava/io/ByteArrayOutputStream;

    .line 9
    .line 10
    invoke-direct {v1}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 11
    .line 12
    .line 13
    :try_start_0
    invoke-virtual {v0, p1, v1}, Lk2/h;->u(Ljava/lang/Object;Ljava/io/ByteArrayOutputStream;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 14
    .line 15
    .line 16
    :catch_0
    invoke-virtual {v1}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public b(Ljava/lang/Object;Lz1/g;)V
    .locals 1

    .line 1
    iget v0, p0, LB/c;->f:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const-string v0, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>"

    .line 7
    .line 8
    invoke-static {p1, v0}, LA2/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    check-cast p1, Ljava/util/List;

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    const-string v0, "null cannot be cast to non-null type java.security.cert.Certificate"

    .line 19
    .line 20
    invoke-static {p1, v0}, LA2/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    check-cast p1, Ljava/security/cert/Certificate;

    .line 24
    .line 25
    :try_start_0
    invoke-virtual {p1}, Ljava/security/cert/Certificate;->getEncoded()[B

    .line 26
    .line 27
    .line 28
    move-result-object p1
    :try_end_0
    .catch Ljava/security/cert/CertificateEncodingException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 29
    :try_start_1
    invoke-static {p1}, LM0/a;->v(Ljava/lang/Object;)Ljava/util/List;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    goto :goto_1

    .line 34
    :catchall_0
    move-exception p1

    .line 35
    goto :goto_0

    .line 36
    :catch_0
    move-exception p1

    .line 37
    new-instance v0, Ljava/lang/RuntimeException;

    .line 38
    .line 39
    invoke-direct {v0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 40
    .line 41
    .line 42
    throw v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 43
    :goto_0
    invoke-static {p1}, LT2/a;->X(Ljava/lang/Throwable;)Ljava/util/List;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    :goto_1
    invoke-virtual {p2, p1}, Lz1/g;->f(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :pswitch_0
    const-string v0, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>"

    .line 52
    .line 53
    invoke-static {p1, v0}, LA2/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    check-cast p1, Ljava/util/List;

    .line 57
    .line 58
    const/4 v0, 0x0

    .line 59
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    const-string v0, "null cannot be cast to non-null type android.os.Message"

    .line 64
    .line 65
    invoke-static {p1, v0}, LA2/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    check-cast p1, Landroid/os/Message;

    .line 69
    .line 70
    :try_start_2
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 71
    .line 72
    .line 73
    const/4 p1, 0x0

    .line 74
    invoke-static {p1}, LM0/a;->v(Ljava/lang/Object;)Ljava/util/List;

    .line 75
    .line 76
    .line 77
    move-result-object p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 78
    goto :goto_2

    .line 79
    :catchall_1
    move-exception p1

    .line 80
    invoke-static {p1}, LT2/a;->X(Ljava/lang/Throwable;)Ljava/util/List;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    :goto_2
    invoke-virtual {p2, p1}, Lz1/g;->f(Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    return-void

    .line 88
    nop

    .line 89
    :pswitch_data_0
    .packed-switch 0x1c
        :pswitch_0
    .end packed-switch
.end method

.method public c(Landroid/content/Context;)Lz1/g;
    .locals 2

    .line 1
    iget v0, p0, LB/c;->f:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-instance v0, LN1/b;

    .line 7
    .line 8
    const/16 v1, 0xf

    .line 9
    .line 10
    invoke-direct {v0, p1, v1}, Lz1/g;-><init>(Landroid/content/Context;I)V

    .line 11
    .line 12
    .line 13
    return-object v0

    .line 14
    :pswitch_0
    new-instance v0, Lz1/g;

    .line 15
    .line 16
    const/16 v1, 0xf

    .line 17
    .line 18
    invoke-direct {v0, p1, v1}, Lz1/g;-><init>(Landroid/content/Context;I)V

    .line 19
    .line 20
    .line 21
    return-object v0

    .line 22
    nop

    .line 23
    :pswitch_data_0
    .packed-switch 0x8
        :pswitch_0
    .end packed-switch
.end method

.method public d(Le1/n;)Ljava/lang/Object;
    .locals 4

    .line 1
    iget v0, p0, LB/c;->f:I

    .line 2
    .line 3
    sparse-switch v0, :sswitch_data_0

    .line 4
    .line 5
    .line 6
    new-instance v0, LK1/b;

    .line 7
    .line 8
    const-class v1, LK1/a;

    .line 9
    .line 10
    invoke-static {v1}, Lp1/p;->a(Ljava/lang/Class;)Lp1/p;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {p1, v1}, Le1/n;->b(Lp1/p;)Ljava/util/Set;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    sget-object v1, LK1/c;->h:LK1/c;

    .line 19
    .line 20
    if-nez v1, :cond_1

    .line 21
    .line 22
    const-class v2, LK1/c;

    .line 23
    .line 24
    monitor-enter v2

    .line 25
    :try_start_0
    sget-object v1, LK1/c;->h:LK1/c;

    .line 26
    .line 27
    if-nez v1, :cond_0

    .line 28
    .line 29
    new-instance v1, LK1/c;

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    invoke-direct {v1, v3}, LK1/c;-><init>(I)V

    .line 33
    .line 34
    .line 35
    sput-object v1, LK1/c;->h:LK1/c;

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :catchall_0
    move-exception p1

    .line 39
    goto :goto_1

    .line 40
    :cond_0
    :goto_0
    monitor-exit v2

    .line 41
    goto :goto_2

    .line 42
    :goto_1
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 43
    throw p1

    .line 44
    :cond_1
    :goto_2
    invoke-direct {v0, p1, v1}, LK1/b;-><init>(Ljava/util/Set;LK1/c;)V

    .line 45
    .line 46
    .line 47
    return-object v0

    .line 48
    :sswitch_0
    invoke-static {p1}, Lcom/google/firebase/messaging/FirebaseMessagingRegistrar;->a(Le1/n;)Lcom/google/firebase/messaging/FirebaseMessaging;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    return-object p1

    .line 53
    :sswitch_1
    invoke-static {p1}, Lcom/google/firebase/installations/FirebaseInstallationsRegistrar;->a(Le1/n;)LC1/e;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    return-object p1

    .line 58
    nop

    .line 59
    :sswitch_data_0
    .sparse-switch
        0x2 -> :sswitch_1
        0x5 -> :sswitch_0
    .end sparse-switch
.end method

.method public e(Le1/n;)LX0/b;
    .locals 9

    .line 1
    iget v0, p0, LB/c;->f:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    :pswitch_0
    sget-object v0, LX0/o;->a:LX0/o;

    .line 7
    .line 8
    const-string v1, "type.googleapis.com/google.crypto.tink.HmacKey"

    .line 9
    .line 10
    iget-object v2, p1, Le1/n;->a:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v2, Ljava/lang/String;

    .line 13
    .line 14
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_1

    .line 19
    .line 20
    :try_start_0
    iget-object v1, p1, Le1/n;->c:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast v1, Lcom/google/crypto/tink/shaded/protobuf/i;

    .line 23
    .line 24
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/o;->a()Lcom/google/crypto/tink/shaded/protobuf/o;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-static {v1, v2}, Lj1/Q;->G(Lcom/google/crypto/tink/shaded/protobuf/i;Lcom/google/crypto/tink/shaded/protobuf/o;)Lj1/Q;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-virtual {v1}, Lj1/Q;->E()I

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    if-nez v2, :cond_0

    .line 37
    .line 38
    new-instance v2, LI1/C;

    .line 39
    .line 40
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 41
    .line 42
    .line 43
    const/4 v3, 0x0

    .line 44
    iput-object v3, v2, LI1/C;->f:Ljava/lang/Object;

    .line 45
    .line 46
    iput-object v3, v2, LI1/C;->g:Ljava/lang/Object;

    .line 47
    .line 48
    iput-object v3, v2, LI1/C;->h:Ljava/lang/Object;

    .line 49
    .line 50
    sget-object v4, Lf1/d;->o:Lf1/d;

    .line 51
    .line 52
    iput-object v4, v2, LI1/C;->i:Ljava/lang/Object;

    .line 53
    .line 54
    invoke-virtual {v1}, Lj1/Q;->C()Lcom/google/crypto/tink/shaded/protobuf/i;

    .line 55
    .line 56
    .line 57
    move-result-object v4

    .line 58
    invoke-virtual {v4}, Lcom/google/crypto/tink/shaded/protobuf/i;->size()I

    .line 59
    .line 60
    .line 61
    move-result v4

    .line 62
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 63
    .line 64
    .line 65
    move-result-object v4

    .line 66
    iput-object v4, v2, LI1/C;->f:Ljava/lang/Object;

    .line 67
    .line 68
    invoke-virtual {v1}, Lj1/Q;->D()Lj1/V;

    .line 69
    .line 70
    .line 71
    move-result-object v4

    .line 72
    invoke-virtual {v4}, Lj1/V;->C()I

    .line 73
    .line 74
    .line 75
    move-result v4

    .line 76
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 77
    .line 78
    .line 79
    move-result-object v4

    .line 80
    iput-object v4, v2, LI1/C;->g:Ljava/lang/Object;

    .line 81
    .line 82
    invoke-virtual {v1}, Lj1/Q;->D()Lj1/V;

    .line 83
    .line 84
    .line 85
    move-result-object v4

    .line 86
    invoke-virtual {v4}, Lj1/V;->B()Lj1/O;

    .line 87
    .line 88
    .line 89
    move-result-object v4

    .line 90
    invoke-static {v4}, Lf1/l;->a(Lj1/O;)Lf1/d;

    .line 91
    .line 92
    .line 93
    move-result-object v4

    .line 94
    iput-object v4, v2, LI1/C;->h:Ljava/lang/Object;

    .line 95
    .line 96
    iget-object v4, p1, Le1/n;->e:Ljava/lang/Object;

    .line 97
    .line 98
    check-cast v4, Lj1/r0;

    .line 99
    .line 100
    invoke-static {v4}, Lf1/l;->b(Lj1/r0;)Lf1/d;

    .line 101
    .line 102
    .line 103
    move-result-object v4

    .line 104
    iput-object v4, v2, LI1/C;->i:Ljava/lang/Object;

    .line 105
    .line 106
    invoke-virtual {v2}, LI1/C;->c()Lf1/k;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    new-instance v4, LC0/d;

    .line 111
    .line 112
    const/16 v5, 0x19

    .line 113
    .line 114
    const/4 v6, 0x0

    .line 115
    invoke-direct {v4, v5, v6}, LC0/d;-><init>(IZ)V

    .line 116
    .line 117
    .line 118
    iput-object v3, v4, LC0/d;->g:Ljava/lang/Object;

    .line 119
    .line 120
    iput-object v3, v4, LC0/d;->i:Ljava/lang/Object;

    .line 121
    .line 122
    iput-object v2, v4, LC0/d;->h:Ljava/lang/Object;

    .line 123
    .line 124
    invoke-virtual {v1}, Lj1/Q;->C()Lcom/google/crypto/tink/shaded/protobuf/i;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/i;->k()[B

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    invoke-static {v1, v0}, Lb0/o;->c([BLX0/o;)Lb0/o;

    .line 133
    .line 134
    .line 135
    move-result-object v0

    .line 136
    iput-object v0, v4, LC0/d;->g:Ljava/lang/Object;

    .line 137
    .line 138
    iget-object p1, p1, Le1/n;->f:Ljava/lang/Object;

    .line 139
    .line 140
    check-cast p1, Ljava/lang/Integer;

    .line 141
    .line 142
    iput-object p1, v4, LC0/d;->i:Ljava/lang/Object;

    .line 143
    .line 144
    invoke-virtual {v4}, LC0/d;->k()Lf1/j;

    .line 145
    .line 146
    .line 147
    move-result-object p1

    .line 148
    return-object p1

    .line 149
    :cond_0
    new-instance p1, Ljava/security/GeneralSecurityException;

    .line 150
    .line 151
    const-string v0, "Only version 0 keys are accepted"

    .line 152
    .line 153
    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 154
    .line 155
    .line 156
    throw p1
    :try_end_0
    .catch Lcom/google/crypto/tink/shaded/protobuf/C; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 157
    :catch_0
    new-instance p1, Ljava/security/GeneralSecurityException;

    .line 158
    .line 159
    const-string v0, "Parsing HmacKey failed"

    .line 160
    .line 161
    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 162
    .line 163
    .line 164
    throw p1

    .line 165
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 166
    .line 167
    const-string v0, "Wrong type URL in call to HmacProtoSerialization.parseKey"

    .line 168
    .line 169
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 170
    .line 171
    .line 172
    throw p1

    .line 173
    :pswitch_1
    invoke-direct {p0, p1}, LB/c;->h(Le1/n;)LX0/b;

    .line 174
    .line 175
    .line 176
    move-result-object p1

    .line 177
    return-object p1

    .line 178
    :pswitch_2
    invoke-direct {p0, p1}, LB/c;->g(Le1/n;)LX0/b;

    .line 179
    .line 180
    .line 181
    move-result-object p1

    .line 182
    return-object p1

    .line 183
    :pswitch_3
    invoke-direct {p0, p1}, LB/c;->f(Le1/n;)LX0/b;

    .line 184
    .line 185
    .line 186
    move-result-object p1

    .line 187
    return-object p1

    .line 188
    :pswitch_4
    sget-object v0, LX0/o;->a:LX0/o;

    .line 189
    .line 190
    const-string v1, "type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key"

    .line 191
    .line 192
    iget-object v2, p1, Le1/n;->a:Ljava/lang/Object;

    .line 193
    .line 194
    check-cast v2, Ljava/lang/String;

    .line 195
    .line 196
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 197
    .line 198
    .line 199
    move-result v1

    .line 200
    if-eqz v1, :cond_7

    .line 201
    .line 202
    :try_start_1
    iget-object v1, p1, Le1/n;->c:Ljava/lang/Object;

    .line 203
    .line 204
    check-cast v1, Lcom/google/crypto/tink/shaded/protobuf/i;

    .line 205
    .line 206
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/o;->a()Lcom/google/crypto/tink/shaded/protobuf/o;

    .line 207
    .line 208
    .line 209
    move-result-object v2

    .line 210
    invoke-static {v1, v2}, Lj1/J;->D(Lcom/google/crypto/tink/shaded/protobuf/i;Lcom/google/crypto/tink/shaded/protobuf/o;)Lj1/J;

    .line 211
    .line 212
    .line 213
    move-result-object v1

    .line 214
    invoke-virtual {v1}, Lj1/J;->B()I

    .line 215
    .line 216
    .line 217
    move-result v2

    .line 218
    if-nez v2, :cond_6

    .line 219
    .line 220
    iget-object v2, p1, Le1/n;->e:Ljava/lang/Object;

    .line 221
    .line 222
    check-cast v2, Lj1/r0;

    .line 223
    .line 224
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 225
    .line 226
    .line 227
    move-result v3

    .line 228
    const/4 v4, 0x1

    .line 229
    if-eq v3, v4, :cond_5

    .line 230
    .line 231
    const/4 v4, 0x2

    .line 232
    if-eq v3, v4, :cond_4

    .line 233
    .line 234
    const/4 v4, 0x3

    .line 235
    if-eq v3, v4, :cond_3

    .line 236
    .line 237
    const/4 v4, 0x4

    .line 238
    if-ne v3, v4, :cond_2

    .line 239
    .line 240
    goto :goto_0

    .line 241
    :cond_2
    new-instance p1, Ljava/security/GeneralSecurityException;

    .line 242
    .line 243
    new-instance v0, Ljava/lang/StringBuilder;

    .line 244
    .line 245
    const-string v1, "Unable to parse OutputPrefixType: "

    .line 246
    .line 247
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 248
    .line 249
    .line 250
    invoke-virtual {v2}, Lj1/r0;->b()I

    .line 251
    .line 252
    .line 253
    move-result v1

    .line 254
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 255
    .line 256
    .line 257
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 258
    .line 259
    .line 260
    move-result-object v0

    .line 261
    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 262
    .line 263
    .line 264
    throw p1

    .line 265
    :cond_3
    sget-object v2, LY0/j;->v:LY0/j;

    .line 266
    .line 267
    goto :goto_1

    .line 268
    :cond_4
    :goto_0
    sget-object v2, LY0/j;->u:LY0/j;

    .line 269
    .line 270
    goto :goto_1

    .line 271
    :cond_5
    sget-object v2, LY0/j;->t:LY0/j;

    .line 272
    .line 273
    :goto_1
    invoke-virtual {v1}, Lj1/J;->A()Lcom/google/crypto/tink/shaded/protobuf/i;

    .line 274
    .line 275
    .line 276
    move-result-object v1

    .line 277
    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/i;->k()[B

    .line 278
    .line 279
    .line 280
    move-result-object v1

    .line 281
    invoke-static {v1, v0}, Lb0/o;->c([BLX0/o;)Lb0/o;

    .line 282
    .line 283
    .line 284
    move-result-object v0

    .line 285
    iget-object p1, p1, Le1/n;->f:Ljava/lang/Object;

    .line 286
    .line 287
    check-cast p1, Ljava/lang/Integer;

    .line 288
    .line 289
    invoke-static {v2, v0, p1}, LY0/v;->b(LY0/j;Lb0/o;Ljava/lang/Integer;)LY0/v;

    .line 290
    .line 291
    .line 292
    move-result-object p1

    .line 293
    return-object p1

    .line 294
    :cond_6
    new-instance p1, Ljava/security/GeneralSecurityException;

    .line 295
    .line 296
    const-string v0, "Only version 0 keys are accepted"

    .line 297
    .line 298
    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 299
    .line 300
    .line 301
    throw p1
    :try_end_1
    .catch Lcom/google/crypto/tink/shaded/protobuf/C; {:try_start_1 .. :try_end_1} :catch_1

    .line 302
    :catch_1
    new-instance p1, Ljava/security/GeneralSecurityException;

    .line 303
    .line 304
    const-string v0, "Parsing ChaCha20Poly1305Key failed"

    .line 305
    .line 306
    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 307
    .line 308
    .line 309
    throw p1

    .line 310
    :cond_7
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 311
    .line 312
    const-string v0, "Wrong type URL in call to ChaCha20Poly1305Parameters.parseParameters"

    .line 313
    .line 314
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 315
    .line 316
    .line 317
    throw p1

    .line 318
    :pswitch_5
    sget-object v0, LX0/o;->a:LX0/o;

    .line 319
    .line 320
    const-string v1, "type.googleapis.com/google.crypto.tink.AesGcmSivKey"

    .line 321
    .line 322
    iget-object v2, p1, Le1/n;->a:Ljava/lang/Object;

    .line 323
    .line 324
    check-cast v2, Ljava/lang/String;

    .line 325
    .line 326
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 327
    .line 328
    .line 329
    move-result v1

    .line 330
    if-eqz v1, :cond_f

    .line 331
    .line 332
    :try_start_2
    iget-object v1, p1, Le1/n;->c:Ljava/lang/Object;

    .line 333
    .line 334
    check-cast v1, Lcom/google/crypto/tink/shaded/protobuf/i;

    .line 335
    .line 336
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/o;->a()Lcom/google/crypto/tink/shaded/protobuf/o;

    .line 337
    .line 338
    .line 339
    move-result-object v2

    .line 340
    invoke-static {v1, v2}, Lj1/B;->D(Lcom/google/crypto/tink/shaded/protobuf/i;Lcom/google/crypto/tink/shaded/protobuf/o;)Lj1/B;

    .line 341
    .line 342
    .line 343
    move-result-object v1

    .line 344
    invoke-virtual {v1}, Lj1/B;->B()I

    .line 345
    .line 346
    .line 347
    move-result v2

    .line 348
    if-nez v2, :cond_e

    .line 349
    .line 350
    sget-object v2, LY0/j;->s:LY0/j;

    .line 351
    .line 352
    invoke-virtual {v1}, Lj1/B;->A()Lcom/google/crypto/tink/shaded/protobuf/i;

    .line 353
    .line 354
    .line 355
    move-result-object v3

    .line 356
    invoke-virtual {v3}, Lcom/google/crypto/tink/shaded/protobuf/i;->size()I

    .line 357
    .line 358
    .line 359
    move-result v3

    .line 360
    const/16 v4, 0x10

    .line 361
    .line 362
    if-eq v3, v4, :cond_9

    .line 363
    .line 364
    const/16 v4, 0x20

    .line 365
    .line 366
    if-ne v3, v4, :cond_8

    .line 367
    .line 368
    goto :goto_2

    .line 369
    :cond_8
    new-instance p1, Ljava/security/InvalidAlgorithmParameterException;

    .line 370
    .line 371
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 372
    .line 373
    .line 374
    move-result-object v0

    .line 375
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 376
    .line 377
    .line 378
    move-result-object v0

    .line 379
    const-string v1, "Invalid key size %d; only 16-byte and 32-byte AES keys are supported"

    .line 380
    .line 381
    invoke-static {v1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 382
    .line 383
    .line 384
    move-result-object v0

    .line 385
    invoke-direct {p1, v0}, Ljava/security/InvalidAlgorithmParameterException;-><init>(Ljava/lang/String;)V

    .line 386
    .line 387
    .line 388
    throw p1

    .line 389
    :cond_9
    :goto_2
    iget-object v4, p1, Le1/n;->e:Ljava/lang/Object;

    .line 390
    .line 391
    check-cast v4, Lj1/r0;

    .line 392
    .line 393
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    .line 394
    .line 395
    .line 396
    move-result v5

    .line 397
    const/4 v6, 0x1

    .line 398
    if-eq v5, v6, :cond_c

    .line 399
    .line 400
    const/4 v6, 0x2

    .line 401
    if-eq v5, v6, :cond_b

    .line 402
    .line 403
    const/4 v6, 0x3

    .line 404
    if-eq v5, v6, :cond_d

    .line 405
    .line 406
    const/4 v2, 0x4

    .line 407
    if-ne v5, v2, :cond_a

    .line 408
    .line 409
    goto :goto_3

    .line 410
    :cond_a
    new-instance p1, Ljava/security/GeneralSecurityException;

    .line 411
    .line 412
    new-instance v0, Ljava/lang/StringBuilder;

    .line 413
    .line 414
    const-string v1, "Unable to parse OutputPrefixType: "

    .line 415
    .line 416
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 417
    .line 418
    .line 419
    invoke-virtual {v4}, Lj1/r0;->b()I

    .line 420
    .line 421
    .line 422
    move-result v1

    .line 423
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 424
    .line 425
    .line 426
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 427
    .line 428
    .line 429
    move-result-object v0

    .line 430
    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 431
    .line 432
    .line 433
    throw p1

    .line 434
    :cond_b
    :goto_3
    sget-object v2, LY0/j;->r:LY0/j;

    .line 435
    .line 436
    goto :goto_4

    .line 437
    :cond_c
    sget-object v2, LY0/j;->q:LY0/j;

    .line 438
    .line 439
    :cond_d
    :goto_4
    new-instance v4, LY0/t;

    .line 440
    .line 441
    invoke-direct {v4, v3, v2}, LY0/t;-><init>(ILY0/j;)V

    .line 442
    .line 443
    .line 444
    new-instance v2, LC0/d;

    .line 445
    .line 446
    const/16 v3, 0xe

    .line 447
    .line 448
    const/4 v5, 0x0

    .line 449
    invoke-direct {v2, v3, v5}, LC0/d;-><init>(IZ)V

    .line 450
    .line 451
    .line 452
    const/4 v3, 0x0

    .line 453
    iput-object v3, v2, LC0/d;->g:Ljava/lang/Object;

    .line 454
    .line 455
    iput-object v3, v2, LC0/d;->i:Ljava/lang/Object;

    .line 456
    .line 457
    iput-object v4, v2, LC0/d;->h:Ljava/lang/Object;

    .line 458
    .line 459
    invoke-virtual {v1}, Lj1/B;->A()Lcom/google/crypto/tink/shaded/protobuf/i;

    .line 460
    .line 461
    .line 462
    move-result-object v1

    .line 463
    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/i;->k()[B

    .line 464
    .line 465
    .line 466
    move-result-object v1

    .line 467
    invoke-static {v1, v0}, Lb0/o;->c([BLX0/o;)Lb0/o;

    .line 468
    .line 469
    .line 470
    move-result-object v0

    .line 471
    iput-object v0, v2, LC0/d;->g:Ljava/lang/Object;

    .line 472
    .line 473
    iget-object p1, p1, Le1/n;->f:Ljava/lang/Object;

    .line 474
    .line 475
    check-cast p1, Ljava/lang/Integer;

    .line 476
    .line 477
    iput-object p1, v2, LC0/d;->i:Ljava/lang/Object;

    .line 478
    .line 479
    invoke-virtual {v2}, LC0/d;->e()LY0/s;

    .line 480
    .line 481
    .line 482
    move-result-object p1

    .line 483
    return-object p1

    .line 484
    :cond_e
    new-instance p1, Ljava/security/GeneralSecurityException;

    .line 485
    .line 486
    const-string v0, "Only version 0 keys are accepted"

    .line 487
    .line 488
    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 489
    .line 490
    .line 491
    throw p1
    :try_end_2
    .catch Lcom/google/crypto/tink/shaded/protobuf/C; {:try_start_2 .. :try_end_2} :catch_2

    .line 492
    :catch_2
    new-instance p1, Ljava/security/GeneralSecurityException;

    .line 493
    .line 494
    const-string v0, "Parsing AesGcmSivKey failed"

    .line 495
    .line 496
    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 497
    .line 498
    .line 499
    throw p1

    .line 500
    :cond_f
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 501
    .line 502
    const-string v0, "Wrong type URL in call to AesGcmSivParameters.parseParameters"

    .line 503
    .line 504
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 505
    .line 506
    .line 507
    throw p1

    .line 508
    :pswitch_6
    sget-object v0, LX0/o;->a:LX0/o;

    .line 509
    .line 510
    const-string v1, "type.googleapis.com/google.crypto.tink.AesGcmKey"

    .line 511
    .line 512
    iget-object v2, p1, Le1/n;->a:Ljava/lang/Object;

    .line 513
    .line 514
    check-cast v2, Ljava/lang/String;

    .line 515
    .line 516
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 517
    .line 518
    .line 519
    move-result v1

    .line 520
    if-eqz v1, :cond_17

    .line 521
    .line 522
    :try_start_3
    iget-object v1, p1, Le1/n;->c:Ljava/lang/Object;

    .line 523
    .line 524
    check-cast v1, Lcom/google/crypto/tink/shaded/protobuf/i;

    .line 525
    .line 526
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/o;->a()Lcom/google/crypto/tink/shaded/protobuf/o;

    .line 527
    .line 528
    .line 529
    move-result-object v2

    .line 530
    invoke-static {v1, v2}, Lj1/x;->D(Lcom/google/crypto/tink/shaded/protobuf/i;Lcom/google/crypto/tink/shaded/protobuf/o;)Lj1/x;

    .line 531
    .line 532
    .line 533
    move-result-object v1

    .line 534
    invoke-virtual {v1}, Lj1/x;->B()I

    .line 535
    .line 536
    .line 537
    move-result v2

    .line 538
    if-nez v2, :cond_16

    .line 539
    .line 540
    sget-object v2, LY0/j;->p:LY0/j;

    .line 541
    .line 542
    invoke-virtual {v1}, Lj1/x;->A()Lcom/google/crypto/tink/shaded/protobuf/i;

    .line 543
    .line 544
    .line 545
    move-result-object v3

    .line 546
    invoke-virtual {v3}, Lcom/google/crypto/tink/shaded/protobuf/i;->size()I

    .line 547
    .line 548
    .line 549
    move-result v3

    .line 550
    const/16 v4, 0x10

    .line 551
    .line 552
    if-eq v3, v4, :cond_11

    .line 553
    .line 554
    const/16 v5, 0x18

    .line 555
    .line 556
    if-eq v3, v5, :cond_11

    .line 557
    .line 558
    const/16 v5, 0x20

    .line 559
    .line 560
    if-ne v3, v5, :cond_10

    .line 561
    .line 562
    goto :goto_5

    .line 563
    :cond_10
    new-instance p1, Ljava/security/InvalidAlgorithmParameterException;

    .line 564
    .line 565
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 566
    .line 567
    .line 568
    move-result-object v0

    .line 569
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 570
    .line 571
    .line 572
    move-result-object v0

    .line 573
    const-string v1, "Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported"

    .line 574
    .line 575
    invoke-static {v1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 576
    .line 577
    .line 578
    move-result-object v0

    .line 579
    invoke-direct {p1, v0}, Ljava/security/InvalidAlgorithmParameterException;-><init>(Ljava/lang/String;)V

    .line 580
    .line 581
    .line 582
    throw p1

    .line 583
    :cond_11
    :goto_5
    iget-object v5, p1, Le1/n;->e:Ljava/lang/Object;

    .line 584
    .line 585
    check-cast v5, Lj1/r0;

    .line 586
    .line 587
    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    .line 588
    .line 589
    .line 590
    move-result v6

    .line 591
    const/4 v7, 0x1

    .line 592
    if-eq v6, v7, :cond_14

    .line 593
    .line 594
    const/4 v7, 0x2

    .line 595
    if-eq v6, v7, :cond_13

    .line 596
    .line 597
    const/4 v7, 0x3

    .line 598
    if-eq v6, v7, :cond_15

    .line 599
    .line 600
    const/4 v2, 0x4

    .line 601
    if-ne v6, v2, :cond_12

    .line 602
    .line 603
    goto :goto_6

    .line 604
    :cond_12
    new-instance p1, Ljava/security/GeneralSecurityException;

    .line 605
    .line 606
    new-instance v0, Ljava/lang/StringBuilder;

    .line 607
    .line 608
    const-string v1, "Unable to parse OutputPrefixType: "

    .line 609
    .line 610
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 611
    .line 612
    .line 613
    invoke-virtual {v5}, Lj1/r0;->b()I

    .line 614
    .line 615
    .line 616
    move-result v1

    .line 617
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 618
    .line 619
    .line 620
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 621
    .line 622
    .line 623
    move-result-object v0

    .line 624
    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 625
    .line 626
    .line 627
    throw p1

    .line 628
    :cond_13
    :goto_6
    sget-object v2, LY0/j;->o:LY0/j;

    .line 629
    .line 630
    goto :goto_7

    .line 631
    :cond_14
    sget-object v2, LY0/j;->n:LY0/j;

    .line 632
    .line 633
    :cond_15
    :goto_7
    new-instance v5, LY0/q;

    .line 634
    .line 635
    const/16 v6, 0xc

    .line 636
    .line 637
    invoke-direct {v5, v3, v6, v4, v2}, LY0/q;-><init>(IIILY0/j;)V

    .line 638
    .line 639
    .line 640
    new-instance v2, LC0/d;

    .line 641
    .line 642
    const/16 v3, 0xd

    .line 643
    .line 644
    const/4 v4, 0x0

    .line 645
    invoke-direct {v2, v3, v4}, LC0/d;-><init>(IZ)V

    .line 646
    .line 647
    .line 648
    const/4 v3, 0x0

    .line 649
    iput-object v3, v2, LC0/d;->g:Ljava/lang/Object;

    .line 650
    .line 651
    iput-object v3, v2, LC0/d;->i:Ljava/lang/Object;

    .line 652
    .line 653
    iput-object v5, v2, LC0/d;->h:Ljava/lang/Object;

    .line 654
    .line 655
    invoke-virtual {v1}, Lj1/x;->A()Lcom/google/crypto/tink/shaded/protobuf/i;

    .line 656
    .line 657
    .line 658
    move-result-object v1

    .line 659
    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/i;->k()[B

    .line 660
    .line 661
    .line 662
    move-result-object v1

    .line 663
    invoke-static {v1, v0}, Lb0/o;->c([BLX0/o;)Lb0/o;

    .line 664
    .line 665
    .line 666
    move-result-object v0

    .line 667
    iput-object v0, v2, LC0/d;->g:Ljava/lang/Object;

    .line 668
    .line 669
    iget-object p1, p1, Le1/n;->f:Ljava/lang/Object;

    .line 670
    .line 671
    check-cast p1, Ljava/lang/Integer;

    .line 672
    .line 673
    iput-object p1, v2, LC0/d;->i:Ljava/lang/Object;

    .line 674
    .line 675
    invoke-virtual {v2}, LC0/d;->d()LY0/p;

    .line 676
    .line 677
    .line 678
    move-result-object p1

    .line 679
    return-object p1

    .line 680
    :cond_16
    new-instance p1, Ljava/security/GeneralSecurityException;

    .line 681
    .line 682
    const-string v0, "Only version 0 keys are accepted"

    .line 683
    .line 684
    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 685
    .line 686
    .line 687
    throw p1
    :try_end_3
    .catch Lcom/google/crypto/tink/shaded/protobuf/C; {:try_start_3 .. :try_end_3} :catch_3

    .line 688
    :catch_3
    new-instance p1, Ljava/security/GeneralSecurityException;

    .line 689
    .line 690
    const-string v0, "Parsing AesGcmKey failed"

    .line 691
    .line 692
    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 693
    .line 694
    .line 695
    throw p1

    .line 696
    :cond_17
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 697
    .line 698
    const-string v0, "Wrong type URL in call to AesGcmParameters.parseParameters"

    .line 699
    .line 700
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 701
    .line 702
    .line 703
    throw p1

    .line 704
    :pswitch_7
    sget-object v0, LX0/o;->a:LX0/o;

    .line 705
    .line 706
    const-string v1, "type.googleapis.com/google.crypto.tink.AesEaxKey"

    .line 707
    .line 708
    iget-object v2, p1, Le1/n;->a:Ljava/lang/Object;

    .line 709
    .line 710
    check-cast v2, Ljava/lang/String;

    .line 711
    .line 712
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 713
    .line 714
    .line 715
    move-result v1

    .line 716
    if-eqz v1, :cond_21

    .line 717
    .line 718
    :try_start_4
    iget-object v1, p1, Le1/n;->c:Ljava/lang/Object;

    .line 719
    .line 720
    check-cast v1, Lcom/google/crypto/tink/shaded/protobuf/i;

    .line 721
    .line 722
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/o;->a()Lcom/google/crypto/tink/shaded/protobuf/o;

    .line 723
    .line 724
    .line 725
    move-result-object v2

    .line 726
    invoke-static {v1, v2}, Lj1/r;->F(Lcom/google/crypto/tink/shaded/protobuf/i;Lcom/google/crypto/tink/shaded/protobuf/o;)Lj1/r;

    .line 727
    .line 728
    .line 729
    move-result-object v1

    .line 730
    invoke-virtual {v1}, Lj1/r;->D()I

    .line 731
    .line 732
    .line 733
    move-result v2

    .line 734
    if-nez v2, :cond_20

    .line 735
    .line 736
    sget-object v2, LY0/j;->m:LY0/j;

    .line 737
    .line 738
    invoke-virtual {v1}, Lj1/r;->B()Lcom/google/crypto/tink/shaded/protobuf/i;

    .line 739
    .line 740
    .line 741
    move-result-object v3

    .line 742
    invoke-virtual {v3}, Lcom/google/crypto/tink/shaded/protobuf/i;->size()I

    .line 743
    .line 744
    .line 745
    move-result v3

    .line 746
    const/16 v4, 0x10

    .line 747
    .line 748
    if-eq v3, v4, :cond_19

    .line 749
    .line 750
    const/16 v5, 0x18

    .line 751
    .line 752
    if-eq v3, v5, :cond_19

    .line 753
    .line 754
    const/16 v5, 0x20

    .line 755
    .line 756
    if-ne v3, v5, :cond_18

    .line 757
    .line 758
    goto :goto_8

    .line 759
    :cond_18
    new-instance p1, Ljava/security/InvalidAlgorithmParameterException;

    .line 760
    .line 761
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 762
    .line 763
    .line 764
    move-result-object v0

    .line 765
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 766
    .line 767
    .line 768
    move-result-object v0

    .line 769
    const-string v1, "Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported"

    .line 770
    .line 771
    invoke-static {v1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 772
    .line 773
    .line 774
    move-result-object v0

    .line 775
    invoke-direct {p1, v0}, Ljava/security/InvalidAlgorithmParameterException;-><init>(Ljava/lang/String;)V

    .line 776
    .line 777
    .line 778
    throw p1

    .line 779
    :cond_19
    :goto_8
    invoke-virtual {v1}, Lj1/r;->C()Lj1/v;

    .line 780
    .line 781
    .line 782
    move-result-object v5

    .line 783
    invoke-virtual {v5}, Lj1/v;->A()I

    .line 784
    .line 785
    .line 786
    move-result v5

    .line 787
    const/16 v6, 0xc

    .line 788
    .line 789
    if-eq v5, v6, :cond_1b

    .line 790
    .line 791
    if-ne v5, v4, :cond_1a

    .line 792
    .line 793
    goto :goto_9

    .line 794
    :cond_1a
    new-instance p1, Ljava/security/GeneralSecurityException;

    .line 795
    .line 796
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 797
    .line 798
    .line 799
    move-result-object v0

    .line 800
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 801
    .line 802
    .line 803
    move-result-object v0

    .line 804
    const-string v1, "Invalid IV size in bytes %d; acceptable values have 12 or 16 bytes"

    .line 805
    .line 806
    invoke-static {v1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 807
    .line 808
    .line 809
    move-result-object v0

    .line 810
    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 811
    .line 812
    .line 813
    throw p1

    .line 814
    :cond_1b
    :goto_9
    iget-object v6, p1, Le1/n;->e:Ljava/lang/Object;

    .line 815
    .line 816
    check-cast v6, Lj1/r0;

    .line 817
    .line 818
    invoke-virtual {v6}, Ljava/lang/Enum;->ordinal()I

    .line 819
    .line 820
    .line 821
    move-result v7

    .line 822
    const/4 v8, 0x1

    .line 823
    if-eq v7, v8, :cond_1e

    .line 824
    .line 825
    const/4 v8, 0x2

    .line 826
    if-eq v7, v8, :cond_1d

    .line 827
    .line 828
    const/4 v8, 0x3

    .line 829
    if-eq v7, v8, :cond_1f

    .line 830
    .line 831
    const/4 v2, 0x4

    .line 832
    if-ne v7, v2, :cond_1c

    .line 833
    .line 834
    goto :goto_a

    .line 835
    :cond_1c
    new-instance p1, Ljava/security/GeneralSecurityException;

    .line 836
    .line 837
    new-instance v0, Ljava/lang/StringBuilder;

    .line 838
    .line 839
    const-string v1, "Unable to parse OutputPrefixType: "

    .line 840
    .line 841
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 842
    .line 843
    .line 844
    invoke-virtual {v6}, Lj1/r0;->b()I

    .line 845
    .line 846
    .line 847
    move-result v1

    .line 848
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 849
    .line 850
    .line 851
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 852
    .line 853
    .line 854
    move-result-object v0

    .line 855
    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 856
    .line 857
    .line 858
    throw p1

    .line 859
    :cond_1d
    :goto_a
    sget-object v2, LY0/j;->l:LY0/j;

    .line 860
    .line 861
    goto :goto_b

    .line 862
    :cond_1e
    sget-object v2, LY0/j;->k:LY0/j;

    .line 863
    .line 864
    :cond_1f
    :goto_b
    new-instance v6, LY0/n;

    .line 865
    .line 866
    invoke-direct {v6, v3, v5, v4, v2}, LY0/n;-><init>(IIILY0/j;)V

    .line 867
    .line 868
    .line 869
    new-instance v2, LC0/d;

    .line 870
    .line 871
    const/16 v3, 0xc

    .line 872
    .line 873
    const/4 v4, 0x0

    .line 874
    invoke-direct {v2, v3, v4}, LC0/d;-><init>(IZ)V

    .line 875
    .line 876
    .line 877
    const/4 v3, 0x0

    .line 878
    iput-object v3, v2, LC0/d;->g:Ljava/lang/Object;

    .line 879
    .line 880
    iput-object v3, v2, LC0/d;->i:Ljava/lang/Object;

    .line 881
    .line 882
    iput-object v6, v2, LC0/d;->h:Ljava/lang/Object;

    .line 883
    .line 884
    invoke-virtual {v1}, Lj1/r;->B()Lcom/google/crypto/tink/shaded/protobuf/i;

    .line 885
    .line 886
    .line 887
    move-result-object v1

    .line 888
    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/i;->k()[B

    .line 889
    .line 890
    .line 891
    move-result-object v1

    .line 892
    invoke-static {v1, v0}, Lb0/o;->c([BLX0/o;)Lb0/o;

    .line 893
    .line 894
    .line 895
    move-result-object v0

    .line 896
    iput-object v0, v2, LC0/d;->g:Ljava/lang/Object;

    .line 897
    .line 898
    iget-object p1, p1, Le1/n;->f:Ljava/lang/Object;

    .line 899
    .line 900
    check-cast p1, Ljava/lang/Integer;

    .line 901
    .line 902
    iput-object p1, v2, LC0/d;->i:Ljava/lang/Object;

    .line 903
    .line 904
    invoke-virtual {v2}, LC0/d;->b()LY0/m;

    .line 905
    .line 906
    .line 907
    move-result-object p1

    .line 908
    return-object p1

    .line 909
    :cond_20
    new-instance p1, Ljava/security/GeneralSecurityException;

    .line 910
    .line 911
    const-string v0, "Only version 0 keys are accepted"

    .line 912
    .line 913
    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 914
    .line 915
    .line 916
    throw p1
    :try_end_4
    .catch Lcom/google/crypto/tink/shaded/protobuf/C; {:try_start_4 .. :try_end_4} :catch_4

    .line 917
    :catch_4
    new-instance p1, Ljava/security/GeneralSecurityException;

    .line 918
    .line 919
    const-string v0, "Parsing AesEaxcKey failed"

    .line 920
    .line 921
    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 922
    .line 923
    .line 924
    throw p1

    .line 925
    :cond_21
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 926
    .line 927
    const-string v0, "Wrong type URL in call to AesEaxParameters.parseParameters"

    .line 928
    .line 929
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 930
    .line 931
    .line 932
    throw p1

    .line 933
    :pswitch_8
    sget-object v0, LX0/o;->a:LX0/o;

    .line 934
    .line 935
    const-string v1, "type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey"

    .line 936
    .line 937
    iget-object v2, p1, Le1/n;->a:Ljava/lang/Object;

    .line 938
    .line 939
    check-cast v2, Ljava/lang/String;

    .line 940
    .line 941
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 942
    .line 943
    .line 944
    move-result v1

    .line 945
    if-eqz v1, :cond_2b

    .line 946
    .line 947
    :try_start_5
    iget-object v1, p1, Le1/n;->c:Ljava/lang/Object;

    .line 948
    .line 949
    check-cast v1, Lcom/google/crypto/tink/shaded/protobuf/i;

    .line 950
    .line 951
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/o;->a()Lcom/google/crypto/tink/shaded/protobuf/o;

    .line 952
    .line 953
    .line 954
    move-result-object v2

    .line 955
    invoke-static {v1, v2}, Lj1/h;->F(Lcom/google/crypto/tink/shaded/protobuf/i;Lcom/google/crypto/tink/shaded/protobuf/o;)Lj1/h;

    .line 956
    .line 957
    .line 958
    move-result-object v1

    .line 959
    invoke-virtual {v1}, Lj1/h;->D()I

    .line 960
    .line 961
    .line 962
    move-result v2

    .line 963
    if-nez v2, :cond_2a

    .line 964
    .line 965
    new-instance v2, LI1/E;

    .line 966
    .line 967
    invoke-direct {v2}, LI1/E;-><init>()V

    .line 968
    .line 969
    .line 970
    const/4 v3, 0x0

    .line 971
    iput-object v3, v2, LI1/E;->g:Ljava/lang/Object;

    .line 972
    .line 973
    iput-object v3, v2, LI1/E;->h:Ljava/lang/Object;

    .line 974
    .line 975
    iput-object v3, v2, LI1/E;->i:Ljava/lang/Object;

    .line 976
    .line 977
    iput-object v3, v2, LI1/E;->j:Ljava/lang/Object;

    .line 978
    .line 979
    sget-object v4, LY0/j;->j:LY0/j;

    .line 980
    .line 981
    iput-object v4, v2, LI1/E;->k:Ljava/lang/Object;

    .line 982
    .line 983
    invoke-virtual {v1}, Lj1/h;->B()Lj1/l;

    .line 984
    .line 985
    .line 986
    move-result-object v5

    .line 987
    invoke-virtual {v5}, Lj1/l;->C()Lcom/google/crypto/tink/shaded/protobuf/i;

    .line 988
    .line 989
    .line 990
    move-result-object v5

    .line 991
    invoke-virtual {v5}, Lcom/google/crypto/tink/shaded/protobuf/i;->size()I

    .line 992
    .line 993
    .line 994
    move-result v5

    .line 995
    const/16 v6, 0x10

    .line 996
    .line 997
    if-eq v5, v6, :cond_23

    .line 998
    .line 999
    const/16 v7, 0x18

    .line 1000
    .line 1001
    if-eq v5, v7, :cond_23

    .line 1002
    .line 1003
    const/16 v7, 0x20

    .line 1004
    .line 1005
    if-ne v5, v7, :cond_22

    .line 1006
    .line 1007
    goto :goto_c

    .line 1008
    :cond_22
    new-instance p1, Ljava/security/InvalidAlgorithmParameterException;

    .line 1009
    .line 1010
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1011
    .line 1012
    .line 1013
    move-result-object v0

    .line 1014
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 1015
    .line 1016
    .line 1017
    move-result-object v0

    .line 1018
    const-string v1, "Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported"

    .line 1019
    .line 1020
    invoke-static {v1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 1021
    .line 1022
    .line 1023
    move-result-object v0

    .line 1024
    invoke-direct {p1, v0}, Ljava/security/InvalidAlgorithmParameterException;-><init>(Ljava/lang/String;)V

    .line 1025
    .line 1026
    .line 1027
    throw p1

    .line 1028
    :cond_23
    :goto_c
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1029
    .line 1030
    .line 1031
    move-result-object v5

    .line 1032
    iput-object v5, v2, LI1/E;->g:Ljava/lang/Object;

    .line 1033
    .line 1034
    invoke-virtual {v1}, Lj1/h;->C()Lj1/Q;

    .line 1035
    .line 1036
    .line 1037
    move-result-object v5

    .line 1038
    invoke-virtual {v5}, Lj1/Q;->C()Lcom/google/crypto/tink/shaded/protobuf/i;

    .line 1039
    .line 1040
    .line 1041
    move-result-object v5

    .line 1042
    invoke-virtual {v5}, Lcom/google/crypto/tink/shaded/protobuf/i;->size()I

    .line 1043
    .line 1044
    .line 1045
    move-result v5

    .line 1046
    if-lt v5, v6, :cond_29

    .line 1047
    .line 1048
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1049
    .line 1050
    .line 1051
    move-result-object v5

    .line 1052
    iput-object v5, v2, LI1/E;->h:Ljava/lang/Object;

    .line 1053
    .line 1054
    invoke-virtual {v1}, Lj1/h;->C()Lj1/Q;

    .line 1055
    .line 1056
    .line 1057
    move-result-object v5

    .line 1058
    invoke-virtual {v5}, Lj1/Q;->D()Lj1/V;

    .line 1059
    .line 1060
    .line 1061
    move-result-object v5

    .line 1062
    invoke-virtual {v5}, Lj1/V;->C()I

    .line 1063
    .line 1064
    .line 1065
    move-result v5

    .line 1066
    const/16 v6, 0xa

    .line 1067
    .line 1068
    if-lt v5, v6, :cond_28

    .line 1069
    .line 1070
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1071
    .line 1072
    .line 1073
    move-result-object v5

    .line 1074
    iput-object v5, v2, LI1/E;->i:Ljava/lang/Object;

    .line 1075
    .line 1076
    invoke-virtual {v1}, Lj1/h;->C()Lj1/Q;

    .line 1077
    .line 1078
    .line 1079
    move-result-object v5

    .line 1080
    invoke-virtual {v5}, Lj1/Q;->D()Lj1/V;

    .line 1081
    .line 1082
    .line 1083
    move-result-object v5

    .line 1084
    invoke-virtual {v5}, Lj1/V;->B()Lj1/O;

    .line 1085
    .line 1086
    .line 1087
    move-result-object v5

    .line 1088
    invoke-static {v5}, LY0/l;->a(Lj1/O;)LY0/j;

    .line 1089
    .line 1090
    .line 1091
    move-result-object v5

    .line 1092
    iput-object v5, v2, LI1/E;->j:Ljava/lang/Object;

    .line 1093
    .line 1094
    iget-object v5, p1, Le1/n;->e:Ljava/lang/Object;

    .line 1095
    .line 1096
    check-cast v5, Lj1/r0;

    .line 1097
    .line 1098
    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    .line 1099
    .line 1100
    .line 1101
    move-result v6

    .line 1102
    const/4 v7, 0x1

    .line 1103
    if-eq v6, v7, :cond_26

    .line 1104
    .line 1105
    const/4 v7, 0x2

    .line 1106
    if-eq v6, v7, :cond_25

    .line 1107
    .line 1108
    const/4 v7, 0x3

    .line 1109
    if-eq v6, v7, :cond_27

    .line 1110
    .line 1111
    const/4 v4, 0x4

    .line 1112
    if-ne v6, v4, :cond_24

    .line 1113
    .line 1114
    goto :goto_d

    .line 1115
    :cond_24
    new-instance p1, Ljava/security/GeneralSecurityException;

    .line 1116
    .line 1117
    new-instance v0, Ljava/lang/StringBuilder;

    .line 1118
    .line 1119
    const-string v1, "Unable to parse OutputPrefixType: "

    .line 1120
    .line 1121
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1122
    .line 1123
    .line 1124
    invoke-virtual {v5}, Lj1/r0;->b()I

    .line 1125
    .line 1126
    .line 1127
    move-result v1

    .line 1128
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1129
    .line 1130
    .line 1131
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1132
    .line 1133
    .line 1134
    move-result-object v0

    .line 1135
    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 1136
    .line 1137
    .line 1138
    throw p1

    .line 1139
    :cond_25
    :goto_d
    sget-object v4, LY0/j;->i:LY0/j;

    .line 1140
    .line 1141
    goto :goto_e

    .line 1142
    :cond_26
    sget-object v4, LY0/j;->h:LY0/j;

    .line 1143
    .line 1144
    :cond_27
    :goto_e
    iput-object v4, v2, LI1/E;->k:Ljava/lang/Object;

    .line 1145
    .line 1146
    invoke-virtual {v2}, LI1/E;->b()LY0/k;

    .line 1147
    .line 1148
    .line 1149
    move-result-object v2

    .line 1150
    new-instance v4, LI1/C;

    .line 1151
    .line 1152
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 1153
    .line 1154
    .line 1155
    iput-object v3, v4, LI1/C;->g:Ljava/lang/Object;

    .line 1156
    .line 1157
    iput-object v3, v4, LI1/C;->h:Ljava/lang/Object;

    .line 1158
    .line 1159
    iput-object v3, v4, LI1/C;->i:Ljava/lang/Object;

    .line 1160
    .line 1161
    iput-object v2, v4, LI1/C;->f:Ljava/lang/Object;

    .line 1162
    .line 1163
    invoke-virtual {v1}, Lj1/h;->B()Lj1/l;

    .line 1164
    .line 1165
    .line 1166
    move-result-object v2

    .line 1167
    invoke-virtual {v2}, Lj1/l;->C()Lcom/google/crypto/tink/shaded/protobuf/i;

    .line 1168
    .line 1169
    .line 1170
    move-result-object v2

    .line 1171
    invoke-virtual {v2}, Lcom/google/crypto/tink/shaded/protobuf/i;->k()[B

    .line 1172
    .line 1173
    .line 1174
    move-result-object v2

    .line 1175
    invoke-static {v2, v0}, Lb0/o;->c([BLX0/o;)Lb0/o;

    .line 1176
    .line 1177
    .line 1178
    move-result-object v2

    .line 1179
    iput-object v2, v4, LI1/C;->g:Ljava/lang/Object;

    .line 1180
    .line 1181
    invoke-virtual {v1}, Lj1/h;->C()Lj1/Q;

    .line 1182
    .line 1183
    .line 1184
    move-result-object v1

    .line 1185
    invoke-virtual {v1}, Lj1/Q;->C()Lcom/google/crypto/tink/shaded/protobuf/i;

    .line 1186
    .line 1187
    .line 1188
    move-result-object v1

    .line 1189
    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/i;->k()[B

    .line 1190
    .line 1191
    .line 1192
    move-result-object v1

    .line 1193
    invoke-static {v1, v0}, Lb0/o;->c([BLX0/o;)Lb0/o;

    .line 1194
    .line 1195
    .line 1196
    move-result-object v0

    .line 1197
    iput-object v0, v4, LI1/C;->h:Ljava/lang/Object;

    .line 1198
    .line 1199
    iget-object p1, p1, Le1/n;->f:Ljava/lang/Object;

    .line 1200
    .line 1201
    check-cast p1, Ljava/lang/Integer;

    .line 1202
    .line 1203
    iput-object p1, v4, LI1/C;->i:Ljava/lang/Object;

    .line 1204
    .line 1205
    invoke-virtual {v4}, LI1/C;->a()LY0/f;

    .line 1206
    .line 1207
    .line 1208
    move-result-object p1

    .line 1209
    return-object p1

    .line 1210
    :cond_28
    new-instance p1, Ljava/security/GeneralSecurityException;

    .line 1211
    .line 1212
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1213
    .line 1214
    .line 1215
    move-result-object v0

    .line 1216
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 1217
    .line 1218
    .line 1219
    move-result-object v0

    .line 1220
    const-string v1, "Invalid tag size in bytes %d; must be at least 10 bytes"

    .line 1221
    .line 1222
    invoke-static {v1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 1223
    .line 1224
    .line 1225
    move-result-object v0

    .line 1226
    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 1227
    .line 1228
    .line 1229
    throw p1

    .line 1230
    :cond_29
    new-instance p1, Ljava/security/InvalidAlgorithmParameterException;

    .line 1231
    .line 1232
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1233
    .line 1234
    .line 1235
    move-result-object v0

    .line 1236
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 1237
    .line 1238
    .line 1239
    move-result-object v0

    .line 1240
    const-string v1, "Invalid key size in bytes %d; HMAC key must be at least 16 bytes"

    .line 1241
    .line 1242
    invoke-static {v1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 1243
    .line 1244
    .line 1245
    move-result-object v0

    .line 1246
    invoke-direct {p1, v0}, Ljava/security/InvalidAlgorithmParameterException;-><init>(Ljava/lang/String;)V

    .line 1247
    .line 1248
    .line 1249
    throw p1

    .line 1250
    :cond_2a
    new-instance p1, Ljava/security/GeneralSecurityException;

    .line 1251
    .line 1252
    const-string v0, "Only version 0 keys are accepted"

    .line 1253
    .line 1254
    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 1255
    .line 1256
    .line 1257
    throw p1
    :try_end_5
    .catch Lcom/google/crypto/tink/shaded/protobuf/C; {:try_start_5 .. :try_end_5} :catch_5

    .line 1258
    :catch_5
    new-instance p1, Ljava/security/GeneralSecurityException;

    .line 1259
    .line 1260
    const-string v0, "Parsing AesCtrHmacAeadKey failed"

    .line 1261
    .line 1262
    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 1263
    .line 1264
    .line 1265
    throw p1

    .line 1266
    :cond_2b
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 1267
    .line 1268
    const-string v0, "Wrong type URL in call to AesCtrHmacAeadProtoSerialization.parseKey"

    .line 1269
    .line 1270
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 1271
    .line 1272
    .line 1273
    throw p1

    .line 1274
    nop

    .line 1275
    :pswitch_data_0
    .packed-switch 0xd
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_0
        :pswitch_1
    .end packed-switch
.end method

.method public m(LW0/h;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget p1, p0, LB/c;->f:I

    packed-switch p1, :pswitch_data_0

    const/4 p1, -0x1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1

    :pswitch_0
    const/16 p1, 0x193

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1

    :pswitch_data_0
    .packed-switch 0x3
        :pswitch_0
    .end packed-switch
.end method
