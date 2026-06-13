.class public final enum Li2/A;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum g:Li2/A;

.field public static final enum h:Li2/A;

.field public static final enum i:Li2/A;

.field public static final synthetic j:[Li2/A;


# instance fields
.field public final f:I


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Li2/A;

    .line 2
    .line 3
    const-string v1, "FINITE_RECURRING"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v2, v1, v2}, Li2/A;-><init>(ILjava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Li2/A;->g:Li2/A;

    .line 10
    .line 11
    new-instance v1, Li2/A;

    .line 12
    .line 13
    const-string v2, "INFINITE_RECURRING"

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v3, v2, v3}, Li2/A;-><init>(ILjava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v1, Li2/A;->h:Li2/A;

    .line 20
    .line 21
    new-instance v2, Li2/A;

    .line 22
    .line 23
    const-string v3, "NON_RECURRING"

    .line 24
    .line 25
    const/4 v4, 0x2

    .line 26
    invoke-direct {v2, v4, v3, v4}, Li2/A;-><init>(ILjava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    sput-object v2, Li2/A;->i:Li2/A;

    .line 30
    .line 31
    filled-new-array {v0, v1, v2}, [Li2/A;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    sput-object v0, Li2/A;->j:[Li2/A;

    .line 36
    .line 37
    return-void
.end method

.method public constructor <init>(ILjava/lang/String;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p2, p1}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput p3, p0, Li2/A;->f:I

    .line 5
    .line 6
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Li2/A;
    .locals 1

    .line 1
    const-class v0, Li2/A;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Li2/A;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Li2/A;
    .locals 1

    .line 1
    sget-object v0, Li2/A;->j:[Li2/A;

    .line 2
    .line 3
    invoke-virtual {v0}, [Li2/A;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Li2/A;

    .line 8
    .line 9
    return-object v0
.end method
