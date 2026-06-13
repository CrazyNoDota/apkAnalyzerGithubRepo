.class public final Lk2/p;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LL2/d;


# instance fields
.field public final synthetic f:I

.field public final synthetic g:LL2/d;

.field public final synthetic h:LN/e;


# direct methods
.method public synthetic constructor <init>(LL2/d;LN/e;I)V
    .locals 0

    .line 1
    iput p3, p0, Lk2/p;->f:I

    iput-object p1, p0, Lk2/p;->g:LL2/d;

    iput-object p2, p0, Lk2/p;->h:LN/e;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final g(LL2/e;Lr2/d;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget v0, p0, Lk2/p;->f:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-instance v0, Lk2/o;

    .line 7
    .line 8
    iget-object v1, p0, Lk2/p;->h:LN/e;

    .line 9
    .line 10
    const/4 v2, 0x3

    .line 11
    invoke-direct {v0, p1, v1, v2}, Lk2/o;-><init>(LL2/e;LN/e;I)V

    .line 12
    .line 13
    .line 14
    iget-object p1, p0, Lk2/p;->g:LL2/d;

    .line 15
    .line 16
    invoke-interface {p1, v0, p2}, LL2/d;->g(LL2/e;Lr2/d;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    sget-object p2, Ls2/a;->f:Ls2/a;

    .line 21
    .line 22
    if-ne p1, p2, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    sget-object p1, Lp2/h;->a:Lp2/h;

    .line 26
    .line 27
    :goto_0
    return-object p1

    .line 28
    :pswitch_0
    new-instance v0, Lk2/o;

    .line 29
    .line 30
    iget-object v1, p0, Lk2/p;->h:LN/e;

    .line 31
    .line 32
    const/4 v2, 0x2

    .line 33
    invoke-direct {v0, p1, v1, v2}, Lk2/o;-><init>(LL2/e;LN/e;I)V

    .line 34
    .line 35
    .line 36
    iget-object p1, p0, Lk2/p;->g:LL2/d;

    .line 37
    .line 38
    invoke-interface {p1, v0, p2}, LL2/d;->g(LL2/e;Lr2/d;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    sget-object p2, Ls2/a;->f:Ls2/a;

    .line 43
    .line 44
    if-ne p1, p2, :cond_1

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_1
    sget-object p1, Lp2/h;->a:Lp2/h;

    .line 48
    .line 49
    :goto_1
    return-object p1

    .line 50
    :pswitch_1
    new-instance v0, Lk2/o;

    .line 51
    .line 52
    iget-object v1, p0, Lk2/p;->h:LN/e;

    .line 53
    .line 54
    const/4 v2, 0x1

    .line 55
    invoke-direct {v0, p1, v1, v2}, Lk2/o;-><init>(LL2/e;LN/e;I)V

    .line 56
    .line 57
    .line 58
    iget-object p1, p0, Lk2/p;->g:LL2/d;

    .line 59
    .line 60
    invoke-interface {p1, v0, p2}, LL2/d;->g(LL2/e;Lr2/d;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    sget-object p2, Ls2/a;->f:Ls2/a;

    .line 65
    .line 66
    if-ne p1, p2, :cond_2

    .line 67
    .line 68
    goto :goto_2

    .line 69
    :cond_2
    sget-object p1, Lp2/h;->a:Lp2/h;

    .line 70
    .line 71
    :goto_2
    return-object p1

    .line 72
    :pswitch_2
    new-instance v0, Lk2/o;

    .line 73
    .line 74
    iget-object v1, p0, Lk2/p;->h:LN/e;

    .line 75
    .line 76
    const/4 v2, 0x0

    .line 77
    invoke-direct {v0, p1, v1, v2}, Lk2/o;-><init>(LL2/e;LN/e;I)V

    .line 78
    .line 79
    .line 80
    iget-object p1, p0, Lk2/p;->g:LL2/d;

    .line 81
    .line 82
    invoke-interface {p1, v0, p2}, LL2/d;->g(LL2/e;Lr2/d;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    sget-object p2, Ls2/a;->f:Ls2/a;

    .line 87
    .line 88
    if-ne p1, p2, :cond_3

    .line 89
    .line 90
    goto :goto_3

    .line 91
    :cond_3
    sget-object p1, Lp2/h;->a:Lp2/h;

    .line 92
    .line 93
    :goto_3
    return-object p1

    .line 94
    nop

    .line 95
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
