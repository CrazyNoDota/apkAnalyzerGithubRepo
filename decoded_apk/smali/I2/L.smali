.class public final LI2/L;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LI2/M;


# instance fields
.field public final f:LI2/b0;


# direct methods
.method public constructor <init>(LI2/b0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LI2/L;->f:LI2/b0;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final b()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final f()LI2/b0;
    .locals 1

    .line 1
    iget-object v0, p0, LI2/L;->f:LI2/b0;

    .line 2
    .line 3
    return-object v0
.end method
