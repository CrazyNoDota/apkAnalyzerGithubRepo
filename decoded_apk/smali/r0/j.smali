.class public final Lr0/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/io/Closeable;


# instance fields
.field public f:Lo2/a;

.field public g:Lb0/o;

.field public h:Lo2/a;

.field public i:Lb0/o;

.field public j:Lo2/a;

.field public k:Lo2/a;


# virtual methods
.method public final close()V
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/j;->j:Lo2/a;

    .line 2
    .line 3
    invoke-interface {v0}, Lo2/a;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ly0/d;

    .line 8
    .line 9
    check-cast v0, Ly0/h;

    .line 10
    .line 11
    invoke-virtual {v0}, Ly0/h;->close()V

    .line 12
    .line 13
    .line 14
    return-void
.end method
