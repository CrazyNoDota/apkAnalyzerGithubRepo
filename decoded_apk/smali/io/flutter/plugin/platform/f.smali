.class public final Lio/flutter/plugin/platform/f;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LR1/d;

.field public final b:Lz1/g;

.field public final c:LR1/d;

.field public d:La2/d;

.field public e:I


# direct methods
.method public constructor <init>(LR1/d;Lz1/g;LR1/d;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lio/flutter/plugin/platform/n;

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    invoke-direct {v0, v1, p0}, Lio/flutter/plugin/platform/n;-><init>(ILjava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, p0, Lio/flutter/plugin/platform/f;->a:LR1/d;

    .line 11
    .line 12
    iput-object p2, p0, Lio/flutter/plugin/platform/f;->b:Lz1/g;

    .line 13
    .line 14
    iput-object v0, p2, Lz1/g;->h:Ljava/lang/Object;

    .line 15
    .line 16
    iput-object p3, p0, Lio/flutter/plugin/platform/f;->c:LR1/d;

    .line 17
    .line 18
    const/16 p1, 0x500

    .line 19
    .line 20
    iput p1, p0, Lio/flutter/plugin/platform/f;->e:I

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final a(La2/d;)V
    .locals 8

    .line 1
    iget-object v0, p0, Lio/flutter/plugin/platform/f;->a:LR1/d;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 8
    .line 9
    .line 10
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 11
    .line 12
    const/16 v2, 0x1a

    .line 13
    .line 14
    const/16 v3, 0x1e

    .line 15
    .line 16
    if-lt v1, v3, :cond_0

    .line 17
    .line 18
    new-instance v1, LB/Z;

    .line 19
    .line 20
    invoke-direct {v1, v0}, LB/Z;-><init>(Landroid/view/Window;)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    if-lt v1, v2, :cond_1

    .line 25
    .line 26
    new-instance v1, LB/Y;

    .line 27
    .line 28
    invoke-direct {v1, v0}, LB/X;-><init>(Landroid/view/Window;)V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    new-instance v1, LB/X;

    .line 33
    .line 34
    invoke-direct {v1, v0}, LB/X;-><init>(Landroid/view/Window;)V

    .line 35
    .line 36
    .line 37
    :goto_0
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 38
    .line 39
    if-ge v4, v3, :cond_2

    .line 40
    .line 41
    const/high16 v3, -0x80000000

    .line 42
    .line 43
    invoke-virtual {v0, v3}, Landroid/view/Window;->addFlags(I)V

    .line 44
    .line 45
    .line 46
    const/high16 v3, 0xc000000

    .line 47
    .line 48
    invoke-virtual {v0, v3}, Landroid/view/Window;->clearFlags(I)V

    .line 49
    .line 50
    .line 51
    :cond_2
    iget v3, p1, La2/d;->a:I

    .line 52
    .line 53
    const/4 v5, 0x0

    .line 54
    const/4 v6, 0x1

    .line 55
    if-eqz v3, :cond_5

    .line 56
    .line 57
    invoke-static {v3}, LM/j;->b(I)I

    .line 58
    .line 59
    .line 60
    move-result v3

    .line 61
    if-eqz v3, :cond_4

    .line 62
    .line 63
    if-eq v3, v6, :cond_3

    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_3
    invoke-virtual {v1, v6}, LT2/a;->K(Z)V

    .line 67
    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_4
    invoke-virtual {v1, v5}, LT2/a;->K(Z)V

    .line 71
    .line 72
    .line 73
    :cond_5
    :goto_1
    iget-object v3, p1, La2/d;->c:Ljava/lang/Object;

    .line 74
    .line 75
    check-cast v3, Ljava/lang/Integer;

    .line 76
    .line 77
    if-eqz v3, :cond_6

    .line 78
    .line 79
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 80
    .line 81
    .line 82
    move-result v3

    .line 83
    invoke-virtual {v0, v3}, Landroid/view/Window;->setStatusBarColor(I)V

    .line 84
    .line 85
    .line 86
    :cond_6
    iget-object v3, p1, La2/d;->f:Ljava/lang/Object;

    .line 87
    .line 88
    check-cast v3, Ljava/lang/Boolean;

    .line 89
    .line 90
    const/16 v7, 0x1d

    .line 91
    .line 92
    if-eqz v3, :cond_7

    .line 93
    .line 94
    if-lt v4, v7, :cond_7

    .line 95
    .line 96
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 97
    .line 98
    .line 99
    move-result v3

    .line 100
    invoke-static {v0, v3}, LB/J;->q(Landroid/view/Window;Z)V

    .line 101
    .line 102
    .line 103
    :cond_7
    if-lt v4, v2, :cond_b

    .line 104
    .line 105
    iget v2, p1, La2/d;->b:I

    .line 106
    .line 107
    if-eqz v2, :cond_a

    .line 108
    .line 109
    invoke-static {v2}, LM/j;->b(I)I

    .line 110
    .line 111
    .line 112
    move-result v2

    .line 113
    if-eqz v2, :cond_9

    .line 114
    .line 115
    if-eq v2, v6, :cond_8

    .line 116
    .line 117
    goto :goto_2

    .line 118
    :cond_8
    invoke-virtual {v1, v6}, LT2/a;->J(Z)V

    .line 119
    .line 120
    .line 121
    goto :goto_2

    .line 122
    :cond_9
    invoke-virtual {v1, v5}, LT2/a;->J(Z)V

    .line 123
    .line 124
    .line 125
    :cond_a
    :goto_2
    iget-object v1, p1, La2/d;->d:Ljava/io/Serializable;

    .line 126
    .line 127
    check-cast v1, Ljava/lang/Integer;

    .line 128
    .line 129
    if-eqz v1, :cond_b

    .line 130
    .line 131
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 132
    .line 133
    .line 134
    move-result v1

    .line 135
    invoke-virtual {v0, v1}, Landroid/view/Window;->setNavigationBarColor(I)V

    .line 136
    .line 137
    .line 138
    :cond_b
    iget-object v1, p1, La2/d;->e:Ljava/io/Serializable;

    .line 139
    .line 140
    check-cast v1, Ljava/lang/Integer;

    .line 141
    .line 142
    if-eqz v1, :cond_c

    .line 143
    .line 144
    const/16 v2, 0x1c

    .line 145
    .line 146
    if-lt v4, v2, :cond_c

    .line 147
    .line 148
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 149
    .line 150
    .line 151
    move-result v1

    .line 152
    invoke-static {v0, v1}, LB/e;->t(Landroid/view/Window;I)V

    .line 153
    .line 154
    .line 155
    :cond_c
    iget-object v1, p1, La2/d;->g:Ljava/io/Serializable;

    .line 156
    .line 157
    check-cast v1, Ljava/lang/Boolean;

    .line 158
    .line 159
    if-eqz v1, :cond_d

    .line 160
    .line 161
    if-lt v4, v7, :cond_d

    .line 162
    .line 163
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 164
    .line 165
    .line 166
    move-result v1

    .line 167
    invoke-static {v0, v1}, LB/J;->y(Landroid/view/Window;Z)V

    .line 168
    .line 169
    .line 170
    :cond_d
    iput-object p1, p0, Lio/flutter/plugin/platform/f;->d:La2/d;

    .line 171
    .line 172
    return-void
.end method

.method public final b()V
    .locals 2

    .line 1
    iget-object v0, p0, Lio/flutter/plugin/platform/f;->a:LR1/d;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget v1, p0, Lio/flutter/plugin/platform/f;->e:I

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Landroid/view/View;->setSystemUiVisibility(I)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lio/flutter/plugin/platform/f;->d:La2/d;

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-virtual {p0, v0}, Lio/flutter/plugin/platform/f;->a(La2/d;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method
