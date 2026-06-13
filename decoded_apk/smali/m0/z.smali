.class public final Lm0/z;
.super LO0/a;
.source "SourceFile"


# instance fields
.field public final b:Lcom/google/android/gms/internal/play_billing/u2;


# direct methods
.method public constructor <init>(Lcom/google/android/gms/internal/play_billing/u2;)V
    .locals 2

    .line 1
    const-string v0, "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideServiceCallback"

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-direct {p0, v0, v1}, LO0/a;-><init>(Ljava/lang/String;I)V

    .line 5
    .line 6
    .line 7
    iput-object p1, p0, Lm0/z;->b:Lcom/google/android/gms/internal/play_billing/u2;

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final e(ILandroid/os/Parcel;Landroid/os/Parcel;)Z
    .locals 3

    .line 1
    const/4 p3, 0x1

    .line 2
    if-ne p1, p3, :cond_1

    .line 3
    .line 4
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    invoke-static {p2}, Lcom/google/android/gms/internal/play_billing/f;->b(Landroid/os/Parcel;)V

    .line 9
    .line 10
    .line 11
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iget-object p2, p0, Lm0/z;->b:Lcom/google/android/gms/internal/play_billing/u2;

    .line 16
    .line 17
    iput-boolean p3, p2, Lcom/google/android/gms/internal/play_billing/u2;->d:Z

    .line 18
    .line 19
    iget-object v0, p2, Lcom/google/android/gms/internal/play_billing/u2;->b:Lcom/google/android/gms/internal/play_billing/w2;

    .line 20
    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    iget-object v0, v0, Lcom/google/android/gms/internal/play_billing/w2;->g:Lcom/google/android/gms/internal/play_billing/v2;

    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    .line 27
    .line 28
    sget-object v1, Lcom/google/android/gms/internal/play_billing/t2;->k:Lcom/google/android/gms/internal/play_billing/f1;

    .line 29
    .line 30
    const/4 v2, 0x0

    .line 31
    invoke-virtual {v1, v0, v2, p1}, Lcom/google/android/gms/internal/play_billing/f1;->C(Lcom/google/android/gms/internal/play_billing/t2;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    if-eqz p1, :cond_0

    .line 36
    .line 37
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/t2;->c(Lcom/google/android/gms/internal/play_billing/t2;)V

    .line 38
    .line 39
    .line 40
    iput-object v2, p2, Lcom/google/android/gms/internal/play_billing/u2;->a:Ljava/io/Serializable;

    .line 41
    .line 42
    iput-object v2, p2, Lcom/google/android/gms/internal/play_billing/u2;->b:Lcom/google/android/gms/internal/play_billing/w2;

    .line 43
    .line 44
    iput-object v2, p2, Lcom/google/android/gms/internal/play_billing/u2;->c:Lcom/google/android/gms/internal/play_billing/x2;

    .line 45
    .line 46
    :cond_0
    return p3

    .line 47
    :cond_1
    const/4 p1, 0x0

    .line 48
    return p1
.end method
