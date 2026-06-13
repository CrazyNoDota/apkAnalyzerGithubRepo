.class public Lm2/b;
.super Lb2/r;
.source "SourceFile"


# virtual methods
.method public f(BLjava/nio/ByteBuffer;)Ljava/lang/Object;
    .locals 5

    .line 1
    const-string v0, "buffer"

    .line 2
    .line 3
    invoke-static {p2, v0}, LA2/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/16 v0, -0x7f

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    const/4 v2, 0x0

    .line 10
    if-ne p1, v0, :cond_2

    .line 11
    .line 12
    invoke-virtual {p0, p2}, Lb2/r;->e(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Ljava/lang/Long;

    .line 17
    .line 18
    if-eqz p1, :cond_1

    .line 19
    .line 20
    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    .line 21
    .line 22
    .line 23
    move-result-wide p1

    .line 24
    long-to-int p1, p1

    .line 25
    invoke-static {}, Lm2/s;->values()[Lm2/s;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    array-length v0, p2

    .line 30
    :goto_0
    if-ge v1, v0, :cond_1

    .line 31
    .line 32
    aget-object v3, p2, v1

    .line 33
    .line 34
    iget v4, v3, Lm2/s;->f:I

    .line 35
    .line 36
    if-ne v4, p1, :cond_0

    .line 37
    .line 38
    move-object v2, v3

    .line 39
    goto :goto_1

    .line 40
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    :goto_1
    return-object v2

    .line 44
    :cond_2
    const/16 v0, -0x7e

    .line 45
    .line 46
    if-ne p1, v0, :cond_5

    .line 47
    .line 48
    invoke-virtual {p0, p2}, Lb2/r;->e(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    check-cast p1, Ljava/lang/Long;

    .line 53
    .line 54
    if-eqz p1, :cond_4

    .line 55
    .line 56
    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    .line 57
    .line 58
    .line 59
    move-result-wide p1

    .line 60
    long-to-int p1, p1

    .line 61
    invoke-static {}, Lm2/l;->values()[Lm2/l;

    .line 62
    .line 63
    .line 64
    move-result-object p2

    .line 65
    array-length v0, p2

    .line 66
    :goto_2
    if-ge v1, v0, :cond_4

    .line 67
    .line 68
    aget-object v3, p2, v1

    .line 69
    .line 70
    iget v4, v3, Lm2/l;->f:I

    .line 71
    .line 72
    if-ne v4, p1, :cond_3

    .line 73
    .line 74
    move-object v2, v3

    .line 75
    goto :goto_3

    .line 76
    :cond_3
    add-int/lit8 v1, v1, 0x1

    .line 77
    .line 78
    goto :goto_2

    .line 79
    :cond_4
    :goto_3
    return-object v2

    .line 80
    :cond_5
    const/16 v0, -0x7d

    .line 81
    .line 82
    if-ne p1, v0, :cond_8

    .line 83
    .line 84
    invoke-virtual {p0, p2}, Lb2/r;->e(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    check-cast p1, Ljava/lang/Long;

    .line 89
    .line 90
    if-eqz p1, :cond_7

    .line 91
    .line 92
    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    .line 93
    .line 94
    .line 95
    move-result-wide p1

    .line 96
    long-to-int p1, p1

    .line 97
    invoke-static {}, Lm2/y;->values()[Lm2/y;

    .line 98
    .line 99
    .line 100
    move-result-object p2

    .line 101
    array-length v0, p2

    .line 102
    :goto_4
    if-ge v1, v0, :cond_7

    .line 103
    .line 104
    aget-object v3, p2, v1

    .line 105
    .line 106
    iget v4, v3, Lm2/y;->f:I

    .line 107
    .line 108
    if-ne v4, p1, :cond_6

    .line 109
    .line 110
    move-object v2, v3

    .line 111
    goto :goto_5

    .line 112
    :cond_6
    add-int/lit8 v1, v1, 0x1

    .line 113
    .line 114
    goto :goto_4

    .line 115
    :cond_7
    :goto_5
    return-object v2

    .line 116
    :cond_8
    const/16 v0, -0x7c

    .line 117
    .line 118
    if-ne p1, v0, :cond_b

    .line 119
    .line 120
    invoke-virtual {p0, p2}, Lb2/r;->e(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    check-cast p1, Ljava/lang/Long;

    .line 125
    .line 126
    if-eqz p1, :cond_a

    .line 127
    .line 128
    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    .line 129
    .line 130
    .line 131
    move-result-wide p1

    .line 132
    long-to-int p1, p1

    .line 133
    invoke-static {}, Lm2/P;->values()[Lm2/P;

    .line 134
    .line 135
    .line 136
    move-result-object p2

    .line 137
    array-length v0, p2

    .line 138
    :goto_6
    if-ge v1, v0, :cond_a

    .line 139
    .line 140
    aget-object v3, p2, v1

    .line 141
    .line 142
    iget v4, v3, Lm2/P;->f:I

    .line 143
    .line 144
    if-ne v4, p1, :cond_9

    .line 145
    .line 146
    move-object v2, v3

    .line 147
    goto :goto_7

    .line 148
    :cond_9
    add-int/lit8 v1, v1, 0x1

    .line 149
    .line 150
    goto :goto_6

    .line 151
    :cond_a
    :goto_7
    return-object v2

    .line 152
    :cond_b
    const/16 v0, -0x7b

    .line 153
    .line 154
    if-ne p1, v0, :cond_e

    .line 155
    .line 156
    invoke-virtual {p0, p2}, Lb2/r;->e(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    move-result-object p1

    .line 160
    check-cast p1, Ljava/lang/Long;

    .line 161
    .line 162
    if-eqz p1, :cond_d

    .line 163
    .line 164
    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    .line 165
    .line 166
    .line 167
    move-result-wide p1

    .line 168
    long-to-int p1, p1

    .line 169
    invoke-static {}, Lm2/x;->values()[Lm2/x;

    .line 170
    .line 171
    .line 172
    move-result-object p2

    .line 173
    array-length v0, p2

    .line 174
    :goto_8
    if-ge v1, v0, :cond_d

    .line 175
    .line 176
    aget-object v3, p2, v1

    .line 177
    .line 178
    iget v4, v3, Lm2/x;->f:I

    .line 179
    .line 180
    if-ne v4, p1, :cond_c

    .line 181
    .line 182
    move-object v2, v3

    .line 183
    goto :goto_9

    .line 184
    :cond_c
    add-int/lit8 v1, v1, 0x1

    .line 185
    .line 186
    goto :goto_8

    .line 187
    :cond_d
    :goto_9
    return-object v2

    .line 188
    :cond_e
    invoke-super {p0, p1, p2}, Lb2/r;->f(BLjava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    move-result-object p1

    .line 192
    return-object p1
.end method

.method public k(Lb2/q;Ljava/lang/Object;)V
    .locals 2

    .line 1
    instance-of v0, p2, Lm2/s;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/16 v0, 0x81

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 8
    .line 9
    .line 10
    check-cast p2, Lm2/s;

    .line 11
    .line 12
    iget p2, p2, Lm2/s;->f:I

    .line 13
    .line 14
    int-to-long v0, p2

    .line 15
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    invoke-virtual {p0, p1, p2}, Lm2/b;->k(Lb2/q;Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    instance-of v0, p2, Lm2/l;

    .line 24
    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    const/16 v0, 0x82

    .line 28
    .line 29
    invoke-virtual {p1, v0}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 30
    .line 31
    .line 32
    check-cast p2, Lm2/l;

    .line 33
    .line 34
    iget p2, p2, Lm2/l;->f:I

    .line 35
    .line 36
    int-to-long v0, p2

    .line 37
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    invoke-virtual {p0, p1, p2}, Lm2/b;->k(Lb2/q;Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    instance-of v0, p2, Lm2/y;

    .line 46
    .line 47
    if-eqz v0, :cond_2

    .line 48
    .line 49
    const/16 v0, 0x83

    .line 50
    .line 51
    invoke-virtual {p1, v0}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 52
    .line 53
    .line 54
    check-cast p2, Lm2/y;

    .line 55
    .line 56
    iget p2, p2, Lm2/y;->f:I

    .line 57
    .line 58
    int-to-long v0, p2

    .line 59
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    invoke-virtual {p0, p1, p2}, Lm2/b;->k(Lb2/q;Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_2
    instance-of v0, p2, Lm2/P;

    .line 68
    .line 69
    if-eqz v0, :cond_3

    .line 70
    .line 71
    const/16 v0, 0x84

    .line 72
    .line 73
    invoke-virtual {p1, v0}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 74
    .line 75
    .line 76
    check-cast p2, Lm2/P;

    .line 77
    .line 78
    iget p2, p2, Lm2/P;->f:I

    .line 79
    .line 80
    int-to-long v0, p2

    .line 81
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 82
    .line 83
    .line 84
    move-result-object p2

    .line 85
    invoke-virtual {p0, p1, p2}, Lm2/b;->k(Lb2/q;Ljava/lang/Object;)V

    .line 86
    .line 87
    .line 88
    goto :goto_0

    .line 89
    :cond_3
    instance-of v0, p2, Lm2/x;

    .line 90
    .line 91
    if-eqz v0, :cond_4

    .line 92
    .line 93
    const/16 v0, 0x85

    .line 94
    .line 95
    invoke-virtual {p1, v0}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 96
    .line 97
    .line 98
    check-cast p2, Lm2/x;

    .line 99
    .line 100
    iget p2, p2, Lm2/x;->f:I

    .line 101
    .line 102
    int-to-long v0, p2

    .line 103
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 104
    .line 105
    .line 106
    move-result-object p2

    .line 107
    invoke-virtual {p0, p1, p2}, Lm2/b;->k(Lb2/q;Ljava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    goto :goto_0

    .line 111
    :cond_4
    invoke-super {p0, p1, p2}, Lb2/r;->k(Lb2/q;Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    :goto_0
    return-void
.end method
