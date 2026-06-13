.class public final synthetic Lg2/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic f:I

.field public final synthetic g:Ljava/lang/String;

.field public final synthetic h:Ljava/lang/Boolean;

.field public final synthetic i:LW0/i;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/Boolean;LW0/i;I)V
    .locals 0

    .line 1
    iput p4, p0, Lg2/b;->f:I

    iput-object p1, p0, Lg2/b;->g:Ljava/lang/String;

    iput-object p2, p0, Lg2/b;->h:Ljava/lang/Boolean;

    iput-object p3, p0, Lg2/b;->i:LW0/i;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    iget-object v2, p0, Lg2/b;->i:LW0/i;

    .line 4
    .line 5
    iget-object v3, p0, Lg2/b;->h:Ljava/lang/Boolean;

    .line 6
    .line 7
    iget-object v4, p0, Lg2/b;->g:Ljava/lang/String;

    .line 8
    .line 9
    iget v5, p0, Lg2/b;->f:I

    .line 10
    .line 11
    packed-switch v5, :pswitch_data_0

    .line 12
    .line 13
    .line 14
    sget-object v5, Lg2/c;->h:Ljava/util/HashMap;

    .line 15
    .line 16
    :try_start_0
    invoke-static {v4}, Lm1/g;->e(Ljava/lang/String;)Lm1/g;

    .line 17
    .line 18
    .line 19
    move-result-object v4

    .line 20
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    invoke-virtual {v4}, Lm1/g;->a()V

    .line 25
    .line 26
    .line 27
    iget-object v5, v4, Lm1/g;->e:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 28
    .line 29
    xor-int/lit8 v6, v3, 0x1

    .line 30
    .line 31
    invoke-virtual {v5, v6, v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 32
    .line 33
    .line 34
    move-result v5

    .line 35
    if-eqz v5, :cond_1

    .line 36
    .line 37
    sget-object v5, LF0/c;->j:LF0/c;

    .line 38
    .line 39
    iget-object v5, v5, LF0/c;->f:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 40
    .line 41
    invoke-virtual {v5}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 42
    .line 43
    .line 44
    move-result v5

    .line 45
    if-eqz v3, :cond_0

    .line 46
    .line 47
    if-eqz v5, :cond_0

    .line 48
    .line 49
    invoke-virtual {v4, v1}, Lm1/g;->j(Z)V

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_0
    if-nez v3, :cond_1

    .line 54
    .line 55
    if-eqz v5, :cond_1

    .line 56
    .line 57
    const/4 v1, 0x0

    .line 58
    invoke-virtual {v4, v1}, Lm1/g;->j(Z)V

    .line 59
    .line 60
    .line 61
    :cond_1
    :goto_0
    invoke-virtual {v2, v0}, LW0/i;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 62
    .line 63
    .line 64
    goto :goto_1

    .line 65
    :catch_0
    move-exception v0

    .line 66
    invoke-virtual {v2, v0}, LW0/i;->a(Ljava/lang/Exception;)V

    .line 67
    .line 68
    .line 69
    :goto_1
    return-void

    .line 70
    :pswitch_0
    sget-object v1, Lg2/c;->h:Ljava/util/HashMap;

    .line 71
    .line 72
    :try_start_1
    invoke-static {v4}, Lm1/g;->e(Ljava/lang/String;)Lm1/g;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    invoke-virtual {v1, v3}, Lm1/g;->k(Ljava/lang/Boolean;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v2, v0}, LW0/i;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 80
    .line 81
    .line 82
    goto :goto_2

    .line 83
    :catch_1
    move-exception v0

    .line 84
    invoke-virtual {v2, v0}, LW0/i;->a(Ljava/lang/Exception;)V

    .line 85
    .line 86
    .line 87
    :goto_2
    return-void

    .line 88
    nop

    .line 89
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
