.class public final Lm0/r;
.super Landroid/os/ResultReceiver;
.source "SourceFile"


# instance fields
.field public final synthetic a:LI1/q;

.field public final synthetic b:Lm0/d;


# direct methods
.method public constructor <init>(Lm0/d;Landroid/os/Handler;LI1/q;)V
    .locals 0

    .line 1
    iput-object p3, p0, Lm0/r;->a:LI1/q;

    .line 2
    .line 3
    iput-object p1, p0, Lm0/r;->b:Lm0/d;

    .line 4
    .line 5
    invoke-direct {p0, p2}, Landroid/os/ResultReceiver;-><init>(Landroid/os/Handler;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onReceiveResult(ILandroid/os/Bundle;)V
    .locals 5

    .line 1
    invoke-static {}, Lm0/h;->a()Lm0/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iput p1, v0, Lm0/g;->a:I

    .line 6
    .line 7
    iget-object v1, p0, Lm0/r;->a:LI1/q;

    .line 8
    .line 9
    if-eqz p1, :cond_2

    .line 10
    .line 11
    iget-object p1, p0, Lm0/r;->b:Lm0/d;

    .line 12
    .line 13
    if-nez p2, :cond_0

    .line 14
    .line 15
    sget-object p2, Lm0/H;->i:Lm0/h;

    .line 16
    .line 17
    const/16 v0, 0x49

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    invoke-virtual {p1, v1, p2, v0, v2}, Lm0/d;->G(LI1/q;Lm0/h;ILjava/lang/Exception;)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    const-string v2, "BillingClient"

    .line 25
    .line 26
    invoke-static {v2, p2}, Lcom/google/android/gms/internal/play_billing/q0;->e(Ljava/lang/String;Landroid/os/Bundle;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    iput-object v2, v0, Lm0/g;->b:Ljava/lang/String;

    .line 31
    .line 32
    const-string v2, "INTERNAL_LOG_ERROR_REASON"

    .line 33
    .line 34
    invoke-virtual {p2, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    if-eqz v2, :cond_1

    .line 39
    .line 40
    invoke-static {v2}, Lcom/google/android/gms/internal/play_billing/f1;->n(I)I

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    goto :goto_0

    .line 45
    :cond_1
    const/16 v2, 0x17

    .line 46
    .line 47
    :goto_0
    invoke-virtual {v0}, Lm0/g;->a()Lm0/h;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    const-string v4, "INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS"

    .line 52
    .line 53
    invoke-virtual {p2, v4}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p2

    .line 57
    const/16 v4, 0x10

    .line 58
    .line 59
    invoke-static {v2, v4, v3, p2}, Lm0/F;->c(IILm0/h;Ljava/lang/String;)Lcom/google/android/gms/internal/play_billing/S1;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    invoke-virtual {p1, p2}, Lm0/d;->r(Lcom/google/android/gms/internal/play_billing/S1;)V

    .line 64
    .line 65
    .line 66
    :cond_2
    invoke-virtual {v0}, Lm0/g;->a()Lm0/h;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    invoke-static {p1}, LM0/a;->s(Lm0/h;)Li2/l;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    iget-object p2, v1, LI1/q;->g:Ljava/lang/Object;

    .line 75
    .line 76
    check-cast p2, Lg2/g;

    .line 77
    .line 78
    invoke-virtual {p2, p1}, Lg2/g;->a(Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    return-void
.end method
