.class public final LL/e;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final e:Ljava/util/LinkedHashSet;

.field public static final f:LD0/g;


# instance fields
.field public final a:LR2/i;

.field public final b:Lz2/p;

.field public final c:LN/d;

.field public final d:Lp2/f;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ljava/util/LinkedHashSet;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LL/e;->e:Ljava/util/LinkedHashSet;

    .line 7
    .line 8
    new-instance v0, LD0/g;

    .line 9
    .line 10
    const/4 v1, 0x3

    .line 11
    invoke-direct {v0, v1}, LD0/g;-><init>(I)V

    .line 12
    .line 13
    .line 14
    sput-object v0, LL/e;->f:LD0/g;

    .line 15
    .line 16
    return-void
.end method

.method public constructor <init>(LR2/i;LN/d;)V
    .locals 2

    .line 1
    sget-object v0, LL/c;->g:LL/c;

    .line 2
    .line 3
    const-string v1, "fileSystem"

    .line 4
    .line 5
    invoke-static {p1, v1}, LA2/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, LL/e;->a:LR2/i;

    .line 12
    .line 13
    iput-object v0, p0, LL/e;->b:Lz2/p;

    .line 14
    .line 15
    iput-object p2, p0, LL/e;->c:LN/d;

    .line 16
    .line 17
    new-instance p1, LL/d;

    .line 18
    .line 19
    const/4 p2, 0x0

    .line 20
    invoke-direct {p1, p0, p2}, LL/d;-><init>(LL/e;I)V

    .line 21
    .line 22
    .line 23
    new-instance p2, Lp2/f;

    .line 24
    .line 25
    invoke-direct {p2, p1}, Lp2/f;-><init>(Lz2/a;)V

    .line 26
    .line 27
    .line 28
    iput-object p2, p0, LL/e;->d:Lp2/f;

    .line 29
    .line 30
    return-void
.end method
