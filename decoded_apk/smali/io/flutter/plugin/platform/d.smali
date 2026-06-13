.class public final synthetic Lio/flutter/plugin/platform/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic f:Lio/flutter/plugin/platform/e;

.field public final synthetic g:I


# direct methods
.method public synthetic constructor <init>(Lio/flutter/plugin/platform/e;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/flutter/plugin/platform/d;->f:Lio/flutter/plugin/platform/e;

    iput p2, p0, Lio/flutter/plugin/platform/d;->g:I

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget v0, p0, Lio/flutter/plugin/platform/d;->g:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, 0x4

    .line 4
    .line 5
    iget-object v1, p0, Lio/flutter/plugin/platform/d;->f:Lio/flutter/plugin/platform/e;

    .line 6
    .line 7
    iget-object v1, v1, Lio/flutter/plugin/platform/e;->b:Lio/flutter/plugin/platform/f;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    const-string v3, "SystemChrome.systemUIChange"

    .line 11
    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    iget-object v0, v1, Lio/flutter/plugin/platform/f;->b:Lz1/g;

    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 20
    .line 21
    filled-new-array {v1}, [Ljava/lang/Boolean;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    iget-object v0, v0, Lz1/g;->g:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast v0, LC0/d;

    .line 32
    .line 33
    invoke-virtual {v0, v3, v1, v2}, LC0/d;->G(Ljava/lang/String;Ljava/lang/Object;Lb2/n;)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    iget-object v0, v1, Lio/flutter/plugin/platform/f;->b:Lz1/g;

    .line 38
    .line 39
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    .line 41
    .line 42
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 43
    .line 44
    filled-new-array {v1}, [Ljava/lang/Boolean;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    iget-object v0, v0, Lz1/g;->g:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast v0, LC0/d;

    .line 55
    .line 56
    invoke-virtual {v0, v3, v1, v2}, LC0/d;->G(Ljava/lang/String;Ljava/lang/Object;Lb2/n;)V

    .line 57
    .line 58
    .line 59
    :goto_0
    return-void
.end method
