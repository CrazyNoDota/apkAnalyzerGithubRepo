.class public final synthetic Lm0/y;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:I

.field public final b:Ljava/lang/Object;


# direct methods
.method public constructor <init>(I)V
    .locals 1

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    if-lez p1, :cond_0

    .line 5
    new-array p1, p1, [Ljava/lang/Object;

    iput-object p1, p0, Lm0/y;->b:Ljava/lang/Object;

    return-void

    .line 6
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "The max pool size must be > 0"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lm0/y;->b:Ljava/lang/Object;

    iput p1, p0, Lm0/y;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(I[Ljava/lang/Object;)V
    .locals 0

    .line 2
    iput p1, p0, Lm0/y;->a:I

    iput-object p2, p0, Lm0/y;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(LD0/a;I)V
    .locals 0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {p1}, LG0/o;->f(Ljava/lang/Object;)V

    iput-object p1, p0, Lm0/y;->b:Ljava/lang/Object;

    iput p2, p0, Lm0/y;->a:I

    return-void
.end method


# virtual methods
.method public a(Lcom/google/android/gms/internal/play_billing/u2;)V
    .locals 8

    .line 1
    iget-object v0, p0, Lm0/y;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lm0/C;

    .line 4
    .line 5
    iget v1, p0, Lm0/y;->a:I

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    const/4 v3, 0x1

    .line 12
    :try_start_0
    iget-object v4, v0, Lm0/C;->H:Lcom/google/android/gms/internal/play_billing/i;

    .line 13
    .line 14
    if-eqz v4, :cond_0

    .line 15
    .line 16
    iget-object v4, v0, Lm0/C;->H:Lcom/google/android/gms/internal/play_billing/i;

    .line 17
    .line 18
    iget-object v5, v0, Lm0/C;->F:Landroid/content/Context;

    .line 19
    .line 20
    invoke-virtual {v5}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v5

    .line 24
    packed-switch v1, :pswitch_data_0

    .line 25
    .line 26
    .line 27
    const-string v1, "QUERY_SKU_DETAILS_ASYNC"

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :catch_0
    move-exception v1

    .line 31
    goto :goto_1

    .line 32
    :pswitch_0
    const-string v1, "QUERY_PRODUCT_DETAILS_ASYNC"

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :pswitch_1
    const-string v1, "START_CONNECTION"

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :pswitch_2
    const-string v1, "IS_FEATURE_SUPPORTED"

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :pswitch_3
    const-string v1, "CONSUME_ASYNC"

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :pswitch_4
    const-string v1, "ACKNOWLEDGE_PURCHASE"

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :pswitch_5
    const-string v1, "LAUNCH_BILLING_FLOW"

    .line 48
    .line 49
    :goto_0
    new-instance v6, Lm0/z;

    .line 50
    .line 51
    invoke-direct {v6, p1}, Lm0/z;-><init>(Lcom/google/android/gms/internal/play_billing/u2;)V

    .line 52
    .line 53
    .line 54
    check-cast v4, Lcom/google/android/gms/internal/play_billing/g;

    .line 55
    .line 56
    invoke-virtual {v4}, Lcom/google/android/gms/internal/play_billing/e;->a()Landroid/os/Parcel;

    .line 57
    .line 58
    .line 59
    move-result-object v7

    .line 60
    invoke-virtual {v7, v5}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v7, v1}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    sget v1, Lcom/google/android/gms/internal/play_billing/f;->a:I

    .line 67
    .line 68
    invoke-virtual {v7, v6}, Landroid/os/Parcel;->writeStrongBinder(Landroid/os/IBinder;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v4, v7, v3}, Lcom/google/android/gms/internal/play_billing/e;->c(Landroid/os/Parcel;I)V

    .line 72
    .line 73
    .line 74
    goto :goto_2

    .line 75
    :cond_0
    throw v2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 76
    :goto_1
    sget-object v4, Lm0/H;->E:Lm0/h;

    .line 77
    .line 78
    const/16 v5, 0x6b

    .line 79
    .line 80
    const/16 v6, 0x1c

    .line 81
    .line 82
    invoke-virtual {v0, v5, v6, v4}, Lm0/C;->Q(IILm0/h;)V

    .line 83
    .line 84
    .line 85
    const-string v0, "BillingClientTesting"

    .line 86
    .line 87
    const-string v4, "An error occurred while retrieving billing override."

    .line 88
    .line 89
    invoke-static {v0, v4, v1}, Lcom/google/android/gms/internal/play_billing/q0;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 90
    .line 91
    .line 92
    const/4 v0, 0x0

    .line 93
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    iput-boolean v3, p1, Lcom/google/android/gms/internal/play_billing/u2;->d:Z

    .line 98
    .line 99
    iget-object v1, p1, Lcom/google/android/gms/internal/play_billing/u2;->b:Lcom/google/android/gms/internal/play_billing/w2;

    .line 100
    .line 101
    if-eqz v1, :cond_1

    .line 102
    .line 103
    iget-object v1, v1, Lcom/google/android/gms/internal/play_billing/w2;->g:Lcom/google/android/gms/internal/play_billing/v2;

    .line 104
    .line 105
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 106
    .line 107
    .line 108
    sget-object v3, Lcom/google/android/gms/internal/play_billing/t2;->k:Lcom/google/android/gms/internal/play_billing/f1;

    .line 109
    .line 110
    invoke-virtual {v3, v1, v2, v0}, Lcom/google/android/gms/internal/play_billing/f1;->C(Lcom/google/android/gms/internal/play_billing/t2;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    move-result v0

    .line 114
    if-eqz v0, :cond_1

    .line 115
    .line 116
    invoke-static {v1}, Lcom/google/android/gms/internal/play_billing/t2;->c(Lcom/google/android/gms/internal/play_billing/t2;)V

    .line 117
    .line 118
    .line 119
    iput-object v2, p1, Lcom/google/android/gms/internal/play_billing/u2;->a:Ljava/io/Serializable;

    .line 120
    .line 121
    iput-object v2, p1, Lcom/google/android/gms/internal/play_billing/u2;->b:Lcom/google/android/gms/internal/play_billing/w2;

    .line 122
    .line 123
    iput-object v2, p1, Lcom/google/android/gms/internal/play_billing/u2;->c:Lcom/google/android/gms/internal/play_billing/x2;

    .line 124
    .line 125
    :cond_1
    :goto_2
    return-void

    .line 126
    nop

    .line 127
    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
