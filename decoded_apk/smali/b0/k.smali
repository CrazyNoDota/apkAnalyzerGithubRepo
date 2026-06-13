.class public abstract Lb0/k;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lb0/o;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lb0/o;

    .line 2
    .line 3
    sget-object v1, Lb0/l;->a:Lb0/m;

    .line 4
    .line 5
    invoke-interface {v1}, Lb0/m;->getWebkitToCompatConverter()Lorg/chromium/support_lib_boundary/WebkitToCompatConverterBoundaryInterface;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-direct {v0, v2, v1}, Lb0/o;-><init>(ILjava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lb0/k;->a:Lb0/o;

    .line 14
    .line 15
    return-void
.end method
