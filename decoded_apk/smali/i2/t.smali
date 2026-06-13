.class public final enum Li2/t;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum g:Li2/t;

.field public static final enum h:Li2/t;

.field public static final synthetic i:[Li2/t;


# instance fields
.field public final f:I


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Li2/t;

    .line 2
    .line 3
    const-string v1, "INAPP"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v2, v1, v2}, Li2/t;-><init>(ILjava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Li2/t;->g:Li2/t;

    .line 10
    .line 11
    new-instance v1, Li2/t;

    .line 12
    .line 13
    const-string v2, "SUBS"

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v3, v2, v3}, Li2/t;-><init>(ILjava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v1, Li2/t;->h:Li2/t;

    .line 20
    .line 21
    filled-new-array {v0, v1}, [Li2/t;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    sput-object v0, Li2/t;->i:[Li2/t;

    .line 26
    .line 27
    return-void
.end method

.method public constructor <init>(ILjava/lang/String;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p2, p1}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput p3, p0, Li2/t;->f:I

    .line 5
    .line 6
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Li2/t;
    .locals 1

    .line 1
    const-class v0, Li2/t;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Li2/t;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Li2/t;
    .locals 1

    .line 1
    sget-object v0, Li2/t;->i:[Li2/t;

    .line 2
    .line 3
    invoke-virtual {v0}, [Li2/t;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Li2/t;

    .line 8
    .line 9
    return-object v0
.end method
