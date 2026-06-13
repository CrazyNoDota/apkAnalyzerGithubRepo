.class public final Lcom/google/android/gms/internal/play_billing/G;
.super Lcom/google/android/gms/internal/play_billing/l;
.source "SourceFile"

# interfaces
.implements Ljava/io/Serializable;


# static fields
.field public static final g:Lcom/google/android/gms/internal/play_billing/G;

.field public static final h:Lcom/google/android/gms/internal/play_billing/G;


# instance fields
.field public final transient f:Lcom/google/android/gms/internal/play_billing/T;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    new-instance v1, Lcom/google/android/gms/internal/play_billing/G;

    .line 3
    .line 4
    sget-object v2, Lcom/google/android/gms/internal/play_billing/D;->g:Lcom/google/android/gms/internal/play_billing/A;

    .line 5
    .line 6
    sget-object v2, Lcom/google/android/gms/internal/play_billing/T;->j:Lcom/google/android/gms/internal/play_billing/T;

    .line 7
    .line 8
    invoke-direct {v1, v2}, Lcom/google/android/gms/internal/play_billing/G;-><init>(Lcom/google/android/gms/internal/play_billing/T;)V

    .line 9
    .line 10
    .line 11
    sput-object v1, Lcom/google/android/gms/internal/play_billing/G;->g:Lcom/google/android/gms/internal/play_billing/G;

    .line 12
    .line 13
    new-instance v1, Lcom/google/android/gms/internal/play_billing/G;

    .line 14
    .line 15
    sget-object v2, Lcom/google/android/gms/internal/play_billing/Q;->h:Lcom/google/android/gms/internal/play_billing/Q;

    .line 16
    .line 17
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    const/4 v3, 0x0

    .line 22
    :goto_0
    if-ge v3, v0, :cond_1

    .line 23
    .line 24
    aget-object v4, v2, v3

    .line 25
    .line 26
    if-eqz v4, :cond_0

    .line 27
    .line 28
    add-int/2addr v3, v0

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    new-instance v0, Ljava/lang/NullPointerException;

    .line 31
    .line 32
    const-string v1, "at index "

    .line 33
    .line 34
    invoke-static {v1, v3}, LA2/h;->j(Ljava/lang/String;I)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    throw v0

    .line 42
    :cond_1
    invoke-static {v0, v2}, Lcom/google/android/gms/internal/play_billing/D;->o(I[Ljava/lang/Object;)Lcom/google/android/gms/internal/play_billing/T;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-direct {v1, v0}, Lcom/google/android/gms/internal/play_billing/G;-><init>(Lcom/google/android/gms/internal/play_billing/T;)V

    .line 47
    .line 48
    .line 49
    sput-object v1, Lcom/google/android/gms/internal/play_billing/G;->h:Lcom/google/android/gms/internal/play_billing/G;

    .line 50
    .line 51
    return-void
.end method

.method public constructor <init>(Lcom/google/android/gms/internal/play_billing/T;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/google/android/gms/internal/play_billing/l;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/google/android/gms/internal/play_billing/G;->f:Lcom/google/android/gms/internal/play_billing/T;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final bridge synthetic a()Lcom/google/android/gms/internal/play_billing/I;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/play_billing/G;->f:Lcom/google/android/gms/internal/play_billing/T;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    sget-object v0, Lcom/google/android/gms/internal/play_billing/Z;->n:Lcom/google/android/gms/internal/play_billing/Z;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    new-instance v1, Lcom/google/android/gms/internal/play_billing/a0;

    .line 13
    .line 14
    sget-object v2, Lcom/google/android/gms/internal/play_billing/P;->f:Lcom/google/android/gms/internal/play_billing/P;

    .line 15
    .line 16
    invoke-direct {v1, v0, v2}, Lcom/google/android/gms/internal/play_billing/a0;-><init>(Lcom/google/android/gms/internal/play_billing/D;Ljava/util/Comparator;)V

    .line 17
    .line 18
    .line 19
    move-object v0, v1

    .line 20
    :goto_0
    return-object v0
.end method
