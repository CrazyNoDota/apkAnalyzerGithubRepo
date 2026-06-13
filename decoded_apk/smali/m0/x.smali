.class public final synthetic Lm0/x;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/function/Consumer;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lm0/x;->a:I

    iput-object p2, p0, Lm0/x;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(LI1/q;LN2/w;)V
    .locals 0

    const/4 p2, 0x1

    iput p2, p0, Lm0/x;->a:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lm0/x;->b:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget v0, p0, Lm0/x;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lm0/x;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, LI1/q;

    .line 9
    .line 10
    check-cast p1, Lm0/h;

    .line 11
    .line 12
    invoke-virtual {v0, p1}, LI1/q;->a(Lm0/h;)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :pswitch_0
    check-cast p1, Lm0/h;

    .line 17
    .line 18
    iget-object v0, p0, Lm0/x;->b:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v0, LI1/q;

    .line 21
    .line 22
    invoke-static {p1}, LM0/a;->s(Lm0/h;)Li2/l;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    iget-object v0, v0, LI1/q;->g:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast v0, Lg2/g;

    .line 29
    .line 30
    invoke-virtual {v0, p1}, Lg2/g;->a(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :pswitch_1
    check-cast p1, Lm0/h;

    .line 35
    .line 36
    new-instance v0, Ljava/util/ArrayList;

    .line 37
    .line 38
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 39
    .line 40
    .line 41
    iget-object v1, p0, Lm0/x;->b:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast v1, LI1/g;

    .line 44
    .line 45
    invoke-virtual {v1, p1, v0}, LI1/g;->a(Lm0/h;Ljava/util/ArrayList;)V

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
