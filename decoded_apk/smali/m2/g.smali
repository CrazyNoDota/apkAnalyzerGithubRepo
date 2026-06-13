.class public final Lm2/g;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final b:Lp2/f;


# instance fields
.field public final a:Lb2/g;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget-object v0, Lm2/f;->g:Lm2/f;

    .line 2
    .line 3
    new-instance v1, Lp2/f;

    .line 4
    .line 5
    invoke-direct {v1, v0}, Lp2/f;-><init>(Lz2/a;)V

    .line 6
    .line 7
    .line 8
    sput-object v1, Lm2/g;->b:Lp2/f;

    .line 9
    .line 10
    return-void
.end method

.method public constructor <init>(Lb2/g;)V
    .locals 1

    .line 1
    const-string v0, "binaryMessenger"

    .line 2
    .line 3
    invoke-static {p1, v0}, LA2/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lm2/g;->a:Lb2/g;

    .line 10
    .line 11
    return-void
.end method
