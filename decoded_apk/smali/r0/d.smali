.class public final Lr0/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lt1/d;


# static fields
.field public static final a:Lr0/d;

.field public static final b:Lt1/c;

.field public static final c:Lt1/c;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lr0/d;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lr0/d;->a:Lr0/d;

    .line 7
    .line 8
    new-instance v0, Lw1/a;

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    invoke-direct {v0, v1}, Lw1/a;-><init>(I)V

    .line 12
    .line 13
    .line 14
    const-class v1, Lw1/e;

    .line 15
    .line 16
    invoke-static {v1, v0}, Lk/d0;->e(Ljava/lang/Class;Lw1/a;)Ljava/util/HashMap;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    new-instance v2, Lt1/c;

    .line 21
    .line 22
    invoke-static {v0}, Lk/d0;->f(Ljava/util/HashMap;)Ljava/util/Map;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    const-string v3, "logSource"

    .line 27
    .line 28
    invoke-direct {v2, v3, v0}, Lt1/c;-><init>(Ljava/lang/String;Ljava/util/Map;)V

    .line 29
    .line 30
    .line 31
    sput-object v2, Lr0/d;->b:Lt1/c;

    .line 32
    .line 33
    new-instance v0, Lw1/a;

    .line 34
    .line 35
    const/4 v2, 0x2

    .line 36
    invoke-direct {v0, v2}, Lw1/a;-><init>(I)V

    .line 37
    .line 38
    .line 39
    invoke-static {v1, v0}, Lk/d0;->e(Ljava/lang/Class;Lw1/a;)Ljava/util/HashMap;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    new-instance v1, Lt1/c;

    .line 44
    .line 45
    invoke-static {v0}, Lk/d0;->f(Ljava/util/HashMap;)Ljava/util/Map;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    const-string v2, "logEventDropped"

    .line 50
    .line 51
    invoke-direct {v1, v2, v0}, Lt1/c;-><init>(Ljava/lang/String;Ljava/util/Map;)V

    .line 52
    .line 53
    .line 54
    sput-object v1, Lr0/d;->c:Lt1/c;

    .line 55
    .line 56
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 2

    .line 1
    check-cast p1, Lu0/e;

    .line 2
    .line 3
    check-cast p2, Lt1/e;

    .line 4
    .line 5
    iget-object v0, p1, Lu0/e;->a:Ljava/lang/String;

    .line 6
    .line 7
    sget-object v1, Lr0/d;->b:Lt1/c;

    .line 8
    .line 9
    invoke-interface {p2, v1, v0}, Lt1/e;->c(Lt1/c;Ljava/lang/Object;)Lt1/e;

    .line 10
    .line 11
    .line 12
    sget-object v0, Lr0/d;->c:Lt1/c;

    .line 13
    .line 14
    iget-object p1, p1, Lu0/e;->b:Ljava/util/List;

    .line 15
    .line 16
    invoke-interface {p2, v0, p1}, Lt1/e;->c(Lt1/c;Ljava/lang/Object;)Lt1/e;

    .line 17
    .line 18
    .line 19
    return-void
.end method
