.class public final LR2/m;
.super Ljava/io/OutputStream;
.source "SourceFile"


# instance fields
.field public final synthetic f:LR2/n;


# direct methods
.method public constructor <init>(LR2/n;)V
    .locals 0

    .line 1
    iput-object p1, p0, LR2/m;->f:LR2/n;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/io/OutputStream;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final close()V
    .locals 1

    .line 1
    iget-object v0, p0, LR2/m;->f:LR2/n;

    .line 2
    .line 3
    invoke-virtual {v0}, LR2/n;->close()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final flush()V
    .locals 2

    .line 1
    iget-object v0, p0, LR2/m;->f:LR2/n;

    .line 2
    .line 3
    iget-boolean v1, v0, LR2/n;->h:Z

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, LR2/n;->flush()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, LR2/m;->f:LR2/n;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    const-string v1, ".outputStream()"

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    return-object v0
.end method

.method public final write(I)V
    .locals 2

    .line 1
    iget-object v0, p0, LR2/m;->f:LR2/n;

    iget-boolean v1, v0, LR2/n;->h:Z

    if-nez v1, :cond_0

    .line 2
    iget-object v1, v0, LR2/n;->g:LR2/a;

    int-to-byte p1, p1

    .line 3
    invoke-virtual {v1, p1}, LR2/a;->o(I)V

    .line 4
    invoke-virtual {v0}, LR2/n;->a()V

    return-void

    .line 5
    :cond_0
    new-instance p1, Ljava/io/IOException;

    const-string v0, "closed"

    invoke-direct {p1, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final write([BII)V
    .locals 2

    const-string v0, "data"

    invoke-static {p1, v0}, LA2/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, LR2/m;->f:LR2/n;

    iget-boolean v1, v0, LR2/n;->h:Z

    if-nez v1, :cond_0

    .line 7
    iget-object v1, v0, LR2/n;->g:LR2/a;

    .line 8
    invoke-virtual {v1, p1, p2, p3}, LR2/a;->n([BII)V

    .line 9
    invoke-virtual {v0}, LR2/n;->a()V

    return-void

    .line 10
    :cond_0
    new-instance p1, Ljava/io/IOException;

    const-string p2, "closed"

    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
