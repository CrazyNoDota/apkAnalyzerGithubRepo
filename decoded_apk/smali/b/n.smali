.class public final Lb/n;
.super LA2/j;
.source "SourceFile"

# interfaces
.implements Lz2/a;


# instance fields
.field public final synthetic g:I

.field public final synthetic h:LF0/m;


# direct methods
.method public synthetic constructor <init>(LF0/m;I)V
    .locals 0

    .line 1
    iput p2, p0, Lb/n;->g:I

    iput-object p1, p0, Lb/n;->h:LF0/m;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LA2/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 5

    .line 1
    iget v0, p0, Lb/n;->g:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lb/n;->h:LF0/m;

    .line 7
    .line 8
    invoke-virtual {v0}, LF0/m;->a()V

    .line 9
    .line 10
    .line 11
    sget-object v0, Lp2/h;->a:Lp2/h;

    .line 12
    .line 13
    return-object v0

    .line 14
    :pswitch_0
    iget-object v0, p0, Lb/n;->h:LF0/m;

    .line 15
    .line 16
    iget-object v1, v0, LF0/m;->d:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v1, LO/h;

    .line 19
    .line 20
    const/4 v2, 0x0

    .line 21
    if-nez v1, :cond_2

    .line 22
    .line 23
    iget-object v1, v0, LF0/m;->c:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast v1, Lq2/b;

    .line 26
    .line 27
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    .line 29
    .line 30
    iget v3, v1, Lq2/b;->h:I

    .line 31
    .line 32
    invoke-virtual {v1, v3}, Ljava/util/AbstractList;->listIterator(I)Ljava/util/ListIterator;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    :cond_0
    invoke-interface {v1}, Ljava/util/ListIterator;->hasPrevious()Z

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    if-eqz v3, :cond_1

    .line 41
    .line 42
    invoke-interface {v1}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    move-object v4, v3

    .line 47
    check-cast v4, LO/h;

    .line 48
    .line 49
    iget-boolean v4, v4, LO/h;->a:Z

    .line 50
    .line 51
    if-eqz v4, :cond_0

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_1
    move-object v3, v2

    .line 55
    :goto_0
    move-object v1, v3

    .line 56
    check-cast v1, LO/h;

    .line 57
    .line 58
    :cond_2
    iput-object v2, v0, LF0/m;->d:Ljava/lang/Object;

    .line 59
    .line 60
    if-eqz v1, :cond_5

    .line 61
    .line 62
    const-string v0, "FragmentManager"

    .line 63
    .line 64
    const/4 v3, 0x3

    .line 65
    invoke-static {v0, v3}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 66
    .line 67
    .line 68
    move-result v3

    .line 69
    iget-object v1, v1, LO/h;->b:LO/k;

    .line 70
    .line 71
    if-eqz v3, :cond_3

    .line 72
    .line 73
    new-instance v3, Ljava/lang/StringBuilder;

    .line 74
    .line 75
    const-string v4, "handleOnBackCancelled. PREDICTIVE_BACK = true fragment manager "

    .line 76
    .line 77
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v3

    .line 87
    invoke-static {v0, v3}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 88
    .line 89
    .line 90
    :cond_3
    iget-object v0, v1, LO/k;->d:LO/a;

    .line 91
    .line 92
    if-nez v0, :cond_4

    .line 93
    .line 94
    iput-object v2, v1, LO/k;->d:LO/a;

    .line 95
    .line 96
    goto :goto_1

    .line 97
    :cond_4
    const/4 v3, 0x0

    .line 98
    iput-boolean v3, v0, LO/a;->c:Z

    .line 99
    .line 100
    invoke-virtual {v0, v3}, LO/a;->a(Z)I

    .line 101
    .line 102
    .line 103
    invoke-virtual {v1}, LO/k;->i()V

    .line 104
    .line 105
    .line 106
    throw v2

    .line 107
    :cond_5
    :goto_1
    sget-object v0, Lp2/h;->a:Lp2/h;

    .line 108
    .line 109
    return-object v0

    .line 110
    :pswitch_1
    iget-object v0, p0, Lb/n;->h:LF0/m;

    .line 111
    .line 112
    invoke-virtual {v0}, LF0/m;->a()V

    .line 113
    .line 114
    .line 115
    sget-object v0, Lp2/h;->a:Lp2/h;

    .line 116
    .line 117
    return-object v0

    .line 118
    nop

    .line 119
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
