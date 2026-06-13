.class public final enum LN1/a;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum h:LN1/a;

.field public static final synthetic i:[LN1/a;


# instance fields
.field public final f:LB/c;

.field public final g:I


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    new-instance v0, LN1/a;

    .line 2
    .line 3
    new-instance v1, LB/c;

    .line 4
    .line 5
    const/16 v2, 0x8

    .line 6
    .line 7
    invoke-direct {v1, v2}, LB/c;-><init>(I)V

    .line 8
    .line 9
    .line 10
    const-string v2, "RSA_ECB_PKCS1Padding"

    .line 11
    .line 12
    const/4 v3, 0x0

    .line 13
    const/4 v4, 0x1

    .line 14
    invoke-direct {v0, v2, v3, v1, v4}, LN1/a;-><init>(Ljava/lang/String;ILB/c;I)V

    .line 15
    .line 16
    .line 17
    sput-object v0, LN1/a;->h:LN1/a;

    .line 18
    .line 19
    new-instance v1, LN1/a;

    .line 20
    .line 21
    new-instance v2, LB/c;

    .line 22
    .line 23
    const/16 v3, 0x9

    .line 24
    .line 25
    invoke-direct {v2, v3}, LB/c;-><init>(I)V

    .line 26
    .line 27
    .line 28
    const/16 v3, 0x17

    .line 29
    .line 30
    const-string v5, "RSA_ECB_OAEPwithSHA_256andMGF1Padding"

    .line 31
    .line 32
    invoke-direct {v1, v5, v4, v2, v3}, LN1/a;-><init>(Ljava/lang/String;ILB/c;I)V

    .line 33
    .line 34
    .line 35
    filled-new-array {v0, v1}, [LN1/a;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    sput-object v0, LN1/a;->i:[LN1/a;

    .line 40
    .line 41
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ILB/c;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, LN1/a;->f:LB/c;

    .line 5
    .line 6
    iput p4, p0, LN1/a;->g:I

    .line 7
    .line 8
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LN1/a;
    .locals 1

    .line 1
    const-class v0, LN1/a;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LN1/a;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LN1/a;
    .locals 1

    .line 1
    sget-object v0, LN1/a;->i:[LN1/a;

    .line 2
    .line 3
    invoke-virtual {v0}, [LN1/a;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LN1/a;

    .line 8
    .line 9
    return-object v0
.end method
