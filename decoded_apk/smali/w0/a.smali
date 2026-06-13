.class public final Lw0/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lw0/b;


# static fields
.field public static final f:Ljava/util/logging/Logger;


# instance fields
.field public final a:Lx0/d;

.field public final b:Ljava/util/concurrent/Executor;

.field public final c:Ls0/f;

.field public final d:Ly0/d;

.field public final e:Lz0/c;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lr0/o;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Ljava/util/logging/Logger;->getLogger(Ljava/lang/String;)Ljava/util/logging/Logger;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sput-object v0, Lw0/a;->f:Ljava/util/logging/Logger;

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>(Ljava/util/concurrent/Executor;Ls0/f;Lx0/d;Ly0/d;Lz0/c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/a;->b:Ljava/util/concurrent/Executor;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/a;->c:Ls0/f;

    .line 7
    .line 8
    iput-object p3, p0, Lw0/a;->a:Lx0/d;

    .line 9
    .line 10
    iput-object p4, p0, Lw0/a;->d:Ly0/d;

    .line 11
    .line 12
    iput-object p5, p0, Lw0/a;->e:Lz0/c;

    .line 13
    .line 14
    return-void
.end method
