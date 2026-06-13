.class public final LG0/z;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:Z

.field public b:Ljava/lang/Object;


# virtual methods
.method public a(Z)V
    .locals 3

    .line 1
    iget-boolean v0, p0, LG0/z;->a:Z

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, LG0/z;->a:Z

    .line 7
    .line 8
    iget-object v1, p0, LG0/z;->b:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v1, LR1/v;

    .line 11
    .line 12
    iget v2, v1, LR1/v;->b:I

    .line 13
    .line 14
    sub-int/2addr v2, v0

    .line 15
    iput v2, v1, LR1/v;->b:I

    .line 16
    .line 17
    iget-boolean v0, v1, LR1/v;->c:Z

    .line 18
    .line 19
    or-int/2addr p1, v0

    .line 20
    iput-boolean p1, v1, LR1/v;->c:Z

    .line 21
    .line 22
    if-nez v2, :cond_0

    .line 23
    .line 24
    if-nez p1, :cond_0

    .line 25
    .line 26
    iget-object p1, v1, LR1/v;->d:LC0/d;

    .line 27
    .line 28
    iget-object v0, v1, LR1/v;->a:Landroid/view/KeyEvent;

    .line 29
    .line 30
    invoke-virtual {p1, v0}, LC0/d;->J(Landroid/view/KeyEvent;)V

    .line 31
    .line 32
    .line 33
    :cond_0
    return-void

    .line 34
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 35
    .line 36
    const-string v0, "The onKeyEventHandledCallback should be called exactly once."

    .line 37
    .line 38
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    throw p1
.end method

.method public b(Lcom/google/android/gms/internal/play_billing/k2;)V
    .locals 4

    .line 1
    iget-boolean v0, p0, LG0/z;->a:Z

    .line 2
    .line 3
    const-string v1, "BillingLogger"

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const-string p1, "Skipping logging since initialization failed."

    .line 8
    .line 9
    invoke-static {v1, p1}, Lcom/google/android/gms/internal/play_billing/q0;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    :try_start_0
    iget-object v0, p0, LG0/z;->b:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v0, LI1/E;

    .line 16
    .line 17
    new-instance v2, Lo0/a;

    .line 18
    .line 19
    const/4 v3, 0x0

    .line 20
    invoke-direct {v2, p1, v3}, Lo0/a;-><init>(Ljava/lang/Object;Lo0/b;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, v2}, LI1/E;->g(Lo0/a;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :catchall_0
    const-string p1, "logging failed."

    .line 28
    .line 29
    invoke-static {v1, p1}, Lcom/google/android/gms/internal/play_billing/q0;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method
