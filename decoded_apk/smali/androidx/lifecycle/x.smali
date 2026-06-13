.class public abstract Landroidx/lifecycle/x;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Landroidx/lifecycle/A;

.field public static final b:Landroidx/lifecycle/A;

.field public static final c:Landroidx/lifecycle/A;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Landroidx/lifecycle/A;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Landroidx/lifecycle/x;->a:Landroidx/lifecycle/A;

    .line 7
    .line 8
    new-instance v0, Landroidx/lifecycle/A;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Landroidx/lifecycle/x;->b:Landroidx/lifecycle/A;

    .line 14
    .line 15
    new-instance v0, Landroidx/lifecycle/A;

    .line 16
    .line 17
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 18
    .line 19
    .line 20
    sput-object v0, Landroidx/lifecycle/x;->c:Landroidx/lifecycle/A;

    .line 21
    .line 22
    return-void
.end method

.method public static final a(LU/f;)V
    .locals 5

    .line 1
    invoke-interface {p0}, Landroidx/lifecycle/k;->e()Landroidx/lifecycle/m;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v0, v0, Landroidx/lifecycle/m;->c:Landroidx/lifecycle/f;

    .line 6
    .line 7
    sget-object v1, Landroidx/lifecycle/f;->g:Landroidx/lifecycle/f;

    .line 8
    .line 9
    if-eq v0, v1, :cond_1

    .line 10
    .line 11
    sget-object v1, Landroidx/lifecycle/f;->h:Landroidx/lifecycle/f;

    .line 12
    .line 13
    if-ne v0, v1, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 17
    .line 18
    const-string v0, "Failed requirement."

    .line 19
    .line 20
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p0

    .line 24
    :cond_1
    :goto_0
    invoke-interface {p0}, LU/f;->c()LU/e;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    .line 30
    .line 31
    iget-object v0, v0, LU/e;->c:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast v0, Lm/f;

    .line 34
    .line 35
    invoke-virtual {v0}, Lm/f;->iterator()Ljava/util/Iterator;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    :cond_2
    move-object v1, v0

    .line 40
    check-cast v1, Lm/b;

    .line 41
    .line 42
    invoke-virtual {v1}, Lm/b;->hasNext()Z

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    const/4 v3, 0x0

    .line 47
    const-string v4, "androidx.lifecycle.internal.SavedStateHandlesProvider"

    .line 48
    .line 49
    if-eqz v2, :cond_3

    .line 50
    .line 51
    invoke-virtual {v1}, Lm/b;->next()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    check-cast v1, Ljava/util/Map$Entry;

    .line 56
    .line 57
    const-string v2, "components"

    .line 58
    .line 59
    invoke-static {v1, v2}, LA2/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    check-cast v2, Ljava/lang/String;

    .line 67
    .line 68
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    check-cast v1, LU/d;

    .line 73
    .line 74
    invoke-static {v2, v4}, LA2/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v2

    .line 78
    if-eqz v2, :cond_2

    .line 79
    .line 80
    goto :goto_1

    .line 81
    :cond_3
    move-object v1, v3

    .line 82
    :goto_1
    if-nez v1, :cond_7

    .line 83
    .line 84
    new-instance v0, Landroidx/lifecycle/y;

    .line 85
    .line 86
    invoke-interface {p0}, LU/f;->c()LU/e;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    move-object v2, p0

    .line 91
    check-cast v2, Landroidx/lifecycle/B;

    .line 92
    .line 93
    invoke-direct {v0, v1, v2}, Landroidx/lifecycle/y;-><init>(LU/e;Landroidx/lifecycle/B;)V

    .line 94
    .line 95
    .line 96
    invoke-interface {p0}, LU/f;->c()LU/e;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    iget-object v1, v1, LU/e;->c:Ljava/lang/Object;

    .line 101
    .line 102
    check-cast v1, Lm/f;

    .line 103
    .line 104
    invoke-virtual {v1, v4}, Lm/f;->g(Ljava/lang/Object;)Lm/c;

    .line 105
    .line 106
    .line 107
    move-result-object v2

    .line 108
    if-eqz v2, :cond_4

    .line 109
    .line 110
    iget-object v3, v2, Lm/c;->g:Ljava/lang/Object;

    .line 111
    .line 112
    goto :goto_2

    .line 113
    :cond_4
    new-instance v2, Lm/c;

    .line 114
    .line 115
    invoke-direct {v2, v4, v0}, Lm/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 116
    .line 117
    .line 118
    iget v4, v1, Lm/f;->i:I

    .line 119
    .line 120
    add-int/lit8 v4, v4, 0x1

    .line 121
    .line 122
    iput v4, v1, Lm/f;->i:I

    .line 123
    .line 124
    iget-object v4, v1, Lm/f;->g:Lm/c;

    .line 125
    .line 126
    if-nez v4, :cond_5

    .line 127
    .line 128
    iput-object v2, v1, Lm/f;->f:Lm/c;

    .line 129
    .line 130
    iput-object v2, v1, Lm/f;->g:Lm/c;

    .line 131
    .line 132
    goto :goto_2

    .line 133
    :cond_5
    iput-object v2, v4, Lm/c;->h:Lm/c;

    .line 134
    .line 135
    iput-object v4, v2, Lm/c;->i:Lm/c;

    .line 136
    .line 137
    iput-object v2, v1, Lm/f;->g:Lm/c;

    .line 138
    .line 139
    :goto_2
    check-cast v3, LU/d;

    .line 140
    .line 141
    if-nez v3, :cond_6

    .line 142
    .line 143
    invoke-interface {p0}, Landroidx/lifecycle/k;->e()Landroidx/lifecycle/m;

    .line 144
    .line 145
    .line 146
    move-result-object p0

    .line 147
    new-instance v1, LU/a;

    .line 148
    .line 149
    const/4 v2, 0x1

    .line 150
    invoke-direct {v1, v2, v0}, LU/a;-><init>(ILjava/lang/Object;)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {p0, v1}, Landroidx/lifecycle/m;->a(Landroidx/lifecycle/j;)V

    .line 154
    .line 155
    .line 156
    goto :goto_3

    .line 157
    :cond_6
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 158
    .line 159
    const-string v0, "SavedStateProvider with the given key is already registered"

    .line 160
    .line 161
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 162
    .line 163
    .line 164
    throw p0

    .line 165
    :cond_7
    :goto_3
    return-void
.end method
