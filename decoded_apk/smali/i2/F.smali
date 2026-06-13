.class public final Li2/F;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:Z

.field public final synthetic b:Lg2/g;

.field public final synthetic c:Ljava/lang/Long;

.field public final synthetic d:Li2/G;


# direct methods
.method public constructor <init>(Li2/G;Lg2/g;Ljava/lang/Long;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Li2/F;->d:Li2/G;

    .line 5
    .line 6
    iput-object p2, p0, Li2/F;->b:Lg2/g;

    .line 7
    .line 8
    iput-object p3, p0, Li2/F;->c:Ljava/lang/Long;

    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    iput-boolean p1, p0, Li2/F;->a:Z

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 6

    .line 1
    iget-object v0, p0, Li2/F;->d:Li2/G;

    .line 2
    .line 3
    iget-object v0, v0, Li2/G;->j:Lb0/o;

    .line 4
    .line 5
    new-instance v1, LD0/g;

    .line 6
    .line 7
    const/16 v2, 0xd

    .line 8
    .line 9
    invoke-direct {v1, v2}, LD0/g;-><init>(I)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    new-instance v2, LI1/C;

    .line 16
    .line 17
    sget-object v3, Li2/d;->d:Li2/d;

    .line 18
    .line 19
    const/4 v4, 0x0

    .line 20
    iget-object v0, v0, Lb0/o;->g:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast v0, Lb2/g;

    .line 23
    .line 24
    const-string v5, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseCallbackApi.onBillingServiceDisconnected"

    .line 25
    .line 26
    invoke-direct {v2, v0, v5, v3, v4}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 27
    .line 28
    .line 29
    new-instance v0, Ljava/util/ArrayList;

    .line 30
    .line 31
    iget-object v3, p0, Li2/F;->c:Ljava/lang/Long;

    .line 32
    .line 33
    invoke-static {v3}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    invoke-direct {v0, v3}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 38
    .line 39
    .line 40
    new-instance v3, LI1/g;

    .line 41
    .line 42
    const/4 v4, 0x7

    .line 43
    invoke-direct {v3, v1, v4, v5}, LI1/g;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v2, v0, v3}, LI1/C;->o(Ljava/lang/Object;Lb2/d;)V

    .line 47
    .line 48
    .line 49
    return-void
.end method
