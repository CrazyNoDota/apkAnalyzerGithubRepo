.class public final Lcom/google/android/gms/internal/play_billing/Q0;
.super Lcom/google/android/gms/internal/play_billing/i1;
.source "SourceFile"


# static fields
.field private static final zzb:Lcom/google/android/gms/internal/play_billing/Q0;


# instance fields
.field private zzd:Lcom/google/android/gms/internal/play_billing/m1;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/google/android/gms/internal/play_billing/Q0;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/google/android/gms/internal/play_billing/Q0;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/google/android/gms/internal/play_billing/Q0;->zzb:Lcom/google/android/gms/internal/play_billing/Q0;

    .line 7
    .line 8
    const-class v1, Lcom/google/android/gms/internal/play_billing/Q0;

    .line 9
    .line 10
    invoke-static {v1, v0}, Lcom/google/android/gms/internal/play_billing/i1;->k(Ljava/lang/Class;Lcom/google/android/gms/internal/play_billing/i1;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/google/android/gms/internal/play_billing/i1;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/google/android/gms/internal/play_billing/D1;->j:Lcom/google/android/gms/internal/play_billing/D1;

    .line 5
    .line 6
    iput-object v0, p0, Lcom/google/android/gms/internal/play_billing/Q0;->zzd:Lcom/google/android/gms/internal/play_billing/m1;

    .line 7
    .line 8
    return-void
.end method

.method public static n()Lcom/google/android/gms/internal/play_billing/P0;
    .locals 1

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/play_billing/Q0;->zzb:Lcom/google/android/gms/internal/play_billing/Q0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/i1;->f()Lcom/google/android/gms/internal/play_billing/h1;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/google/android/gms/internal/play_billing/P0;

    .line 8
    .line 9
    return-object v0
.end method

.method public static o(Lcom/google/android/gms/internal/play_billing/Q0;Ljava/lang/Iterable;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/play_billing/Q0;->zzd:Lcom/google/android/gms/internal/play_billing/m1;

    .line 2
    .line 3
    move-object v1, v0

    .line 4
    check-cast v1, Lcom/google/android/gms/internal/play_billing/V0;

    .line 5
    .line 6
    iget-boolean v1, v1, Lcom/google/android/gms/internal/play_billing/V0;->f:Z

    .line 7
    .line 8
    if-nez v1, :cond_0

    .line 9
    .line 10
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    add-int/2addr v1, v1

    .line 15
    invoke-interface {v0, v1}, Lcom/google/android/gms/internal/play_billing/m1;->b(I)Lcom/google/android/gms/internal/play_billing/m1;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iput-object v0, p0, Lcom/google/android/gms/internal/play_billing/Q0;->zzd:Lcom/google/android/gms/internal/play_billing/m1;

    .line 20
    .line 21
    :cond_0
    iget-object p0, p0, Lcom/google/android/gms/internal/play_billing/Q0;->zzd:Lcom/google/android/gms/internal/play_billing/m1;

    .line 22
    .line 23
    sget-object v0, Lcom/google/android/gms/internal/play_billing/n1;->a:Ljava/nio/charset/Charset;

    .line 24
    .line 25
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    .line 27
    .line 28
    instance-of v0, p1, Lcom/google/android/gms/internal/play_billing/B1;

    .line 29
    .line 30
    if-nez v0, :cond_9

    .line 31
    .line 32
    instance-of v0, p1, Ljava/util/Collection;

    .line 33
    .line 34
    if-eqz v0, :cond_5

    .line 35
    .line 36
    move-object v0, p1

    .line 37
    check-cast v0, Ljava/util/Collection;

    .line 38
    .line 39
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    instance-of v1, p0, Ljava/util/ArrayList;

    .line 44
    .line 45
    if-eqz v1, :cond_1

    .line 46
    .line 47
    move-object v1, p0

    .line 48
    check-cast v1, Ljava/util/ArrayList;

    .line 49
    .line 50
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    add-int/2addr v2, v0

    .line 55
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->ensureCapacity(I)V

    .line 56
    .line 57
    .line 58
    :cond_1
    instance-of v1, p0, Lcom/google/android/gms/internal/play_billing/D1;

    .line 59
    .line 60
    if-eqz v1, :cond_5

    .line 61
    .line 62
    move-object v1, p0

    .line 63
    check-cast v1, Lcom/google/android/gms/internal/play_billing/D1;

    .line 64
    .line 65
    move-object v2, p0

    .line 66
    check-cast v2, Lcom/google/android/gms/internal/play_billing/D1;

    .line 67
    .line 68
    iget v2, v2, Lcom/google/android/gms/internal/play_billing/D1;->h:I

    .line 69
    .line 70
    add-int/2addr v2, v0

    .line 71
    iget-object v0, v1, Lcom/google/android/gms/internal/play_billing/D1;->g:[Ljava/lang/Object;

    .line 72
    .line 73
    array-length v0, v0

    .line 74
    if-gt v2, v0, :cond_2

    .line 75
    .line 76
    goto :goto_1

    .line 77
    :cond_2
    const/16 v3, 0xa

    .line 78
    .line 79
    if-eqz v0, :cond_4

    .line 80
    .line 81
    :goto_0
    if-ge v0, v2, :cond_3

    .line 82
    .line 83
    mul-int/lit8 v0, v0, 0x3

    .line 84
    .line 85
    div-int/lit8 v0, v0, 0x2

    .line 86
    .line 87
    add-int/lit8 v0, v0, 0x1

    .line 88
    .line 89
    invoke-static {v0, v3}, Ljava/lang/Math;->max(II)I

    .line 90
    .line 91
    .line 92
    move-result v0

    .line 93
    goto :goto_0

    .line 94
    :cond_3
    iget-object v2, v1, Lcom/google/android/gms/internal/play_billing/D1;->g:[Ljava/lang/Object;

    .line 95
    .line 96
    invoke-static {v2, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    iput-object v0, v1, Lcom/google/android/gms/internal/play_billing/D1;->g:[Ljava/lang/Object;

    .line 101
    .line 102
    goto :goto_1

    .line 103
    :cond_4
    invoke-static {v2, v3}, Ljava/lang/Math;->max(II)I

    .line 104
    .line 105
    .line 106
    move-result v0

    .line 107
    new-array v0, v0, [Ljava/lang/Object;

    .line 108
    .line 109
    iput-object v0, v1, Lcom/google/android/gms/internal/play_billing/D1;->g:[Ljava/lang/Object;

    .line 110
    .line 111
    :cond_5
    :goto_1
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 112
    .line 113
    .line 114
    move-result v0

    .line 115
    instance-of v1, p1, Ljava/util/List;

    .line 116
    .line 117
    const/4 v2, 0x0

    .line 118
    if-eqz v1, :cond_7

    .line 119
    .line 120
    instance-of v1, p1, Ljava/util/RandomAccess;

    .line 121
    .line 122
    if-eqz v1, :cond_7

    .line 123
    .line 124
    check-cast p1, Ljava/util/List;

    .line 125
    .line 126
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 127
    .line 128
    .line 129
    move-result v1

    .line 130
    const/4 v3, 0x0

    .line 131
    :goto_2
    if-ge v3, v1, :cond_a

    .line 132
    .line 133
    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object v4

    .line 137
    if-eqz v4, :cond_6

    .line 138
    .line 139
    invoke-interface {p0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    add-int/lit8 v3, v3, 0x1

    .line 143
    .line 144
    goto :goto_2

    .line 145
    :cond_6
    invoke-static {v0, p0}, Lcom/google/android/gms/internal/play_billing/h1;->a(ILjava/util/List;)V

    .line 146
    .line 147
    .line 148
    throw v2

    .line 149
    :cond_7
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    :goto_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 154
    .line 155
    .line 156
    move-result v1

    .line 157
    if-eqz v1, :cond_a

    .line 158
    .line 159
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object v1

    .line 163
    if-eqz v1, :cond_8

    .line 164
    .line 165
    invoke-interface {p0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 166
    .line 167
    .line 168
    goto :goto_3

    .line 169
    :cond_8
    invoke-static {v0, p0}, Lcom/google/android/gms/internal/play_billing/h1;->a(ILjava/util/List;)V

    .line 170
    .line 171
    .line 172
    throw v2

    .line 173
    :cond_9
    check-cast p1, Ljava/util/Collection;

    .line 174
    .line 175
    invoke-interface {p0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 176
    .line 177
    .line 178
    :cond_a
    return-void
.end method


# virtual methods
.method public final d(I)Ljava/lang/Object;
    .locals 3

    .line 1
    add-int/lit8 p1, p1, -0x1

    .line 2
    .line 3
    if-eqz p1, :cond_4

    .line 4
    .line 5
    const/4 v0, 0x2

    .line 6
    if-eq p1, v0, :cond_3

    .line 7
    .line 8
    const/4 v0, 0x3

    .line 9
    if-eq p1, v0, :cond_2

    .line 10
    .line 11
    const/4 v0, 0x4

    .line 12
    if-eq p1, v0, :cond_1

    .line 13
    .line 14
    const/4 v0, 0x5

    .line 15
    if-eq p1, v0, :cond_0

    .line 16
    .line 17
    const/4 p1, 0x0

    .line 18
    return-object p1

    .line 19
    :cond_0
    sget-object p1, Lcom/google/android/gms/internal/play_billing/Q0;->zzb:Lcom/google/android/gms/internal/play_billing/Q0;

    .line 20
    .line 21
    return-object p1

    .line 22
    :cond_1
    new-instance p1, Lcom/google/android/gms/internal/play_billing/P0;

    .line 23
    .line 24
    sget-object v0, Lcom/google/android/gms/internal/play_billing/Q0;->zzb:Lcom/google/android/gms/internal/play_billing/Q0;

    .line 25
    .line 26
    invoke-direct {p1, v0}, Lcom/google/android/gms/internal/play_billing/h1;-><init>(Lcom/google/android/gms/internal/play_billing/i1;)V

    .line 27
    .line 28
    .line 29
    return-object p1

    .line 30
    :cond_2
    new-instance p1, Lcom/google/android/gms/internal/play_billing/Q0;

    .line 31
    .line 32
    invoke-direct {p1}, Lcom/google/android/gms/internal/play_billing/Q0;-><init>()V

    .line 33
    .line 34
    .line 35
    return-object p1

    .line 36
    :cond_3
    const-string p1, "zzd"

    .line 37
    .line 38
    const-class v0, Lcom/google/android/gms/internal/play_billing/O0;

    .line 39
    .line 40
    filled-new-array {p1, v0}, [Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    sget-object v0, Lcom/google/android/gms/internal/play_billing/Q0;->zzb:Lcom/google/android/gms/internal/play_billing/Q0;

    .line 45
    .line 46
    new-instance v1, Lcom/google/android/gms/internal/play_billing/E1;

    .line 47
    .line 48
    const-string v2, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b"

    .line 49
    .line 50
    invoke-direct {v1, v0, v2, p1}, Lcom/google/android/gms/internal/play_billing/E1;-><init>(Lcom/google/android/gms/internal/play_billing/U0;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    return-object v1

    .line 54
    :cond_4
    const/4 p1, 0x1

    .line 55
    invoke-static {p1}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    return-object p1
.end method
