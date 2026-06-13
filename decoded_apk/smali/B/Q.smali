.class public LB/Q;
.super LB/P;
.source "SourceFile"


# instance fields
.field public n:Lu/c;

.field public o:Lu/c;

.field public p:Lu/c;


# direct methods
.method public constructor <init>(LB/W;Landroid/view/WindowInsets;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LB/P;-><init>(LB/W;Landroid/view/WindowInsets;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    iput-object p1, p0, LB/Q;->n:Lu/c;

    .line 6
    .line 7
    iput-object p1, p0, LB/Q;->o:Lu/c;

    .line 8
    .line 9
    iput-object p1, p0, LB/Q;->p:Lu/c;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public f()Lu/c;
    .locals 1

    .line 1
    iget-object v0, p0, LB/Q;->o:Lu/c;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LB/N;->c:Landroid/view/WindowInsets;

    .line 6
    .line 7
    invoke-static {v0}, LB/J;->t(Landroid/view/WindowInsets;)Landroid/graphics/Insets;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, Lu/c;->b(Landroid/graphics/Insets;)Lu/c;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, LB/Q;->o:Lu/c;

    .line 16
    .line 17
    :cond_0
    iget-object v0, p0, LB/Q;->o:Lu/c;

    .line 18
    .line 19
    return-object v0
.end method

.method public h()Lu/c;
    .locals 1

    .line 1
    iget-object v0, p0, LB/Q;->n:Lu/c;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LB/N;->c:Landroid/view/WindowInsets;

    .line 6
    .line 7
    invoke-static {v0}, LB/J;->A(Landroid/view/WindowInsets;)Landroid/graphics/Insets;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, Lu/c;->b(Landroid/graphics/Insets;)Lu/c;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, LB/Q;->n:Lu/c;

    .line 16
    .line 17
    :cond_0
    iget-object v0, p0, LB/Q;->n:Lu/c;

    .line 18
    .line 19
    return-object v0
.end method

.method public j()Lu/c;
    .locals 1

    .line 1
    iget-object v0, p0, LB/Q;->p:Lu/c;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LB/N;->c:Landroid/view/WindowInsets;

    .line 6
    .line 7
    invoke-static {v0}, LB/J;->c(Landroid/view/WindowInsets;)Landroid/graphics/Insets;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, Lu/c;->b(Landroid/graphics/Insets;)Lu/c;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, LB/Q;->p:Lu/c;

    .line 16
    .line 17
    :cond_0
    iget-object v0, p0, LB/Q;->p:Lu/c;

    .line 18
    .line 19
    return-object v0
.end method

.method public p(Lu/c;)V
    .locals 0

    .line 1
    return-void
.end method
