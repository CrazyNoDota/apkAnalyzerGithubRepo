.class public final Lp1/n;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LB1/a;


# static fields
.field public static final c:Lm2/N;

.field public static final d:Lp1/d;


# instance fields
.field public a:Lm2/N;

.field public volatile b:LB1/a;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lm2/N;

    .line 2
    .line 3
    const/4 v1, 0x6

    .line 4
    invoke-direct {v0, v1}, Lm2/N;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lp1/n;->c:Lm2/N;

    .line 8
    .line 9
    new-instance v0, Lp1/d;

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    invoke-direct {v0, v1}, Lp1/d;-><init>(I)V

    .line 13
    .line 14
    .line 15
    sput-object v0, Lp1/n;->d:Lp1/d;

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final get()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lp1/n;->b:LB1/a;

    .line 2
    .line 3
    invoke-interface {v0}, LB1/a;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
