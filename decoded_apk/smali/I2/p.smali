.class public final LI2/p;
.super LA2/j;
.source "SourceFile"

# interfaces
.implements Lz2/p;


# static fields
.field public static final h:LI2/p;

.field public static final i:LI2/p;


# instance fields
.field public final synthetic g:I


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LI2/p;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-direct {v0, v1, v2}, LI2/p;-><init>(II)V

    .line 6
    .line 7
    .line 8
    sput-object v0, LI2/p;->h:LI2/p;

    .line 9
    .line 10
    new-instance v0, LI2/p;

    .line 11
    .line 12
    const/4 v1, 0x2

    .line 13
    const/4 v2, 0x1

    .line 14
    invoke-direct {v0, v1, v2}, LI2/p;-><init>(II)V

    .line 15
    .line 16
    .line 17
    sput-object v0, LI2/p;->i:LI2/p;

    .line 18
    .line 19
    return-void
.end method

.method public synthetic constructor <init>(II)V
    .locals 0

    .line 1
    iput p2, p0, LI2/p;->g:I

    invoke-direct {p0, p1}, LA2/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final i(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, LI2/p;->g:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lr2/i;

    .line 7
    .line 8
    check-cast p2, Lr2/g;

    .line 9
    .line 10
    invoke-interface {p1, p2}, Lr2/i;->d(Lr2/i;)Lr2/i;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1

    .line 15
    :pswitch_0
    check-cast p1, Ljava/lang/Boolean;

    .line 16
    .line 17
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 18
    .line 19
    .line 20
    check-cast p2, Lr2/g;

    .line 21
    .line 22
    return-object p1

    .line 23
    :pswitch_1
    check-cast p1, Lr2/i;

    .line 24
    .line 25
    check-cast p2, Lr2/g;

    .line 26
    .line 27
    invoke-interface {p1, p2}, Lr2/i;->d(Lr2/i;)Lr2/i;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    return-object p1

    .line 32
    nop

    .line 33
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
