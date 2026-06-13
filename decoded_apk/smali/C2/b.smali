.class public final LC2/b;
.super Ljava/lang/ThreadLocal;
.source "SourceFile"


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, LC2/b;->a:I

    invoke-direct {p0}, Ljava/lang/ThreadLocal;-><init>()V

    return-void
.end method


# virtual methods
.method public final initialValue()Ljava/lang/Object;
    .locals 2

    .line 1
    iget v0, p0, LC2/b;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-instance v0, Ljava/security/SecureRandom;

    .line 7
    .line 8
    invoke-direct {v0}, Ljava/security/SecureRandom;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/util/Random;->nextLong()J

    .line 12
    .line 13
    .line 14
    return-object v0

    .line 15
    :pswitch_0
    :try_start_0
    sget-object v0, Lk1/j;->b:Lk1/j;

    .line 16
    .line 17
    const-string v1, "AES/CTR/NOPADDING"

    .line 18
    .line 19
    iget-object v0, v0, Lk1/j;->a:Lk1/i;

    .line 20
    .line 21
    invoke-interface {v0, v1}, Lk1/i;->c(Ljava/lang/String;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Ljavax/crypto/Cipher;
    :try_end_0
    .catch Ljava/security/GeneralSecurityException; {:try_start_0 .. :try_end_0} :catch_0

    .line 26
    .line 27
    return-object v0

    .line 28
    :catch_0
    move-exception v0

    .line 29
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 30
    .line 31
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/Throwable;)V

    .line 32
    .line 33
    .line 34
    throw v1

    .line 35
    :pswitch_1
    :try_start_1
    sget-object v0, Lk1/j;->b:Lk1/j;

    .line 36
    .line 37
    const-string v1, "AES/ECB/NOPADDING"

    .line 38
    .line 39
    iget-object v0, v0, Lk1/j;->a:Lk1/i;

    .line 40
    .line 41
    invoke-interface {v0, v1}, Lk1/i;->c(Ljava/lang/String;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    check-cast v0, Ljavax/crypto/Cipher;
    :try_end_1
    .catch Ljava/security/GeneralSecurityException; {:try_start_1 .. :try_end_1} :catch_1

    .line 46
    .line 47
    return-object v0

    .line 48
    :catch_1
    move-exception v0

    .line 49
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 50
    .line 51
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/Throwable;)V

    .line 52
    .line 53
    .line 54
    throw v1

    .line 55
    :pswitch_2
    :try_start_2
    sget-object v0, Lk1/j;->b:Lk1/j;

    .line 56
    .line 57
    const-string v1, "AES/CTR/NoPadding"

    .line 58
    .line 59
    iget-object v0, v0, Lk1/j;->a:Lk1/i;

    .line 60
    .line 61
    invoke-interface {v0, v1}, Lk1/i;->c(Ljava/lang/String;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    check-cast v0, Ljavax/crypto/Cipher;
    :try_end_2
    .catch Ljava/security/GeneralSecurityException; {:try_start_2 .. :try_end_2} :catch_2

    .line 66
    .line 67
    return-object v0

    .line 68
    :catch_2
    move-exception v0

    .line 69
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 70
    .line 71
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/Throwable;)V

    .line 72
    .line 73
    .line 74
    throw v1

    .line 75
    :pswitch_3
    :try_start_3
    sget-object v0, Lk1/j;->b:Lk1/j;

    .line 76
    .line 77
    const-string v1, "AES/GCM-SIV/NoPadding"

    .line 78
    .line 79
    iget-object v0, v0, Lk1/j;->a:Lk1/i;

    .line 80
    .line 81
    invoke-interface {v0, v1}, Lk1/i;->c(Ljava/lang/String;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    check-cast v0, Ljavax/crypto/Cipher;
    :try_end_3
    .catch Ljava/security/GeneralSecurityException; {:try_start_3 .. :try_end_3} :catch_3

    .line 86
    .line 87
    return-object v0

    .line 88
    :catch_3
    move-exception v0

    .line 89
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 90
    .line 91
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/Throwable;)V

    .line 92
    .line 93
    .line 94
    throw v1

    .line 95
    :pswitch_4
    :try_start_4
    sget-object v0, Lk1/j;->b:Lk1/j;

    .line 96
    .line 97
    const-string v1, "AES/GCM/NoPadding"

    .line 98
    .line 99
    iget-object v0, v0, Lk1/j;->a:Lk1/i;

    .line 100
    .line 101
    invoke-interface {v0, v1}, Lk1/i;->c(Ljava/lang/String;)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    check-cast v0, Ljavax/crypto/Cipher;
    :try_end_4
    .catch Ljava/security/GeneralSecurityException; {:try_start_4 .. :try_end_4} :catch_4

    .line 106
    .line 107
    return-object v0

    .line 108
    :catch_4
    move-exception v0

    .line 109
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 110
    .line 111
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/Throwable;)V

    .line 112
    .line 113
    .line 114
    throw v1

    .line 115
    :pswitch_5
    new-instance v0, Ljava/util/Random;

    .line 116
    .line 117
    invoke-direct {v0}, Ljava/util/Random;-><init>()V

    .line 118
    .line 119
    .line 120
    return-object v0

    .line 121
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
