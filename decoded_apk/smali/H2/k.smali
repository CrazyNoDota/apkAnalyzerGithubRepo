.class public final LH2/k;
.super LA2/j;
.source "SourceFile"

# interfaces
.implements Lz2/l;


# instance fields
.field public final synthetic g:I

.field public final synthetic h:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, LH2/k;->g:I

    iput-object p2, p0, LH2/k;->h:Ljava/lang/Object;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LA2/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final j(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget v0, p0, LH2/k;->g:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lp2/e;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    new-instance p1, Lm2/O;

    .line 13
    .line 14
    invoke-direct {p1, v0}, Lm2/O;-><init>(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, LH2/k;->h:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v0, Lz2/l;

    .line 20
    .line 21
    invoke-interface {v0, p1}, Lz2/l;->j(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    sget-object p1, Lp2/h;->a:Lp2/h;

    .line 25
    .line 26
    return-object p1

    .line 27
    :pswitch_0
    check-cast p1, Ljava/lang/Throwable;

    .line 28
    .line 29
    iget-object p1, p0, LH2/k;->h:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast p1, LQ2/h;

    .line 32
    .line 33
    invoke-virtual {p1}, LQ2/h;->b()V

    .line 34
    .line 35
    .line 36
    sget-object p1, Lp2/h;->a:Lp2/h;

    .line 37
    .line 38
    return-object p1

    .line 39
    :pswitch_1
    check-cast p1, Ljava/lang/Throwable;

    .line 40
    .line 41
    sget-object p1, Lp2/h;->a:Lp2/h;

    .line 42
    .line 43
    iget-object v0, p0, LH2/k;->h:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast v0, LI2/f;

    .line 46
    .line 47
    invoke-virtual {v0, p1}, LI2/f;->m(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    return-object p1

    .line 51
    :pswitch_2
    check-cast p1, Ljava/lang/Throwable;

    .line 52
    .line 53
    iget-object v0, p0, LH2/k;->h:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast v0, LJ/O;

    .line 56
    .line 57
    if-eqz p1, :cond_0

    .line 58
    .line 59
    iget-object v1, v0, LJ/O;->m:LC/k;

    .line 60
    .line 61
    new-instance v2, LJ/P;

    .line 62
    .line 63
    invoke-direct {v2, p1}, LJ/P;-><init>(Ljava/lang/Throwable;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v1, v2}, LC/k;->D(LJ/Z;)V

    .line 67
    .line 68
    .line 69
    :cond_0
    iget-object p1, v0, LJ/O;->o:Lp2/f;

    .line 70
    .line 71
    iget-object p1, p1, Lp2/f;->g:Ljava/lang/Object;

    .line 72
    .line 73
    sget-object v1, Lp2/g;->a:Lp2/g;

    .line 74
    .line 75
    if-eq p1, v1, :cond_1

    .line 76
    .line 77
    iget-object p1, v0, LJ/O;->o:Lp2/f;

    .line 78
    .line 79
    invoke-virtual {p1}, Lp2/f;->a()Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    check-cast p1, LL/h;

    .line 84
    .line 85
    invoke-virtual {p1}, LL/h;->close()V

    .line 86
    .line 87
    .line 88
    :cond_1
    sget-object p1, Lp2/h;->a:Lp2/h;

    .line 89
    .line 90
    return-object p1

    .line 91
    :pswitch_3
    check-cast p1, LE2/c;

    .line 92
    .line 93
    const-string v0, "it"

    .line 94
    .line 95
    invoke-static {p1, v0}, LA2/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    iget-object v0, p0, LH2/k;->h:Ljava/lang/Object;

    .line 99
    .line 100
    check-cast v0, Ljava/lang/String;

    .line 101
    .line 102
    iget v1, p1, LE2/a;->g:I

    .line 103
    .line 104
    add-int/lit8 v1, v1, 0x1

    .line 105
    .line 106
    iget p1, p1, LE2/a;->f:I

    .line 107
    .line 108
    invoke-virtual {v0, p1, v1}, Ljava/lang/String;->subSequence(II)Ljava/lang/CharSequence;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    return-object p1

    .line 117
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
