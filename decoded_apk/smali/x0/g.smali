.class public final synthetic Lx0/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lz0/b;


# instance fields
.field public final synthetic f:Lx0/j;

.field public final synthetic g:Lr0/i;

.field public final synthetic h:I


# direct methods
.method public synthetic constructor <init>(Lx0/j;Lr0/i;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lx0/g;->f:Lx0/j;

    iput-object p2, p0, Lx0/g;->g:Lr0/i;

    iput p3, p0, Lx0/g;->h:I

    return-void
.end method


# virtual methods
.method public final e()Ljava/lang/Object;
    .locals 4

    .line 1
    iget v0, p0, Lx0/g;->h:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    iget-object v1, p0, Lx0/g;->f:Lx0/j;

    .line 6
    .line 7
    iget-object v1, v1, Lx0/j;->d:Lx0/d;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    iget-object v3, p0, Lx0/g;->g:Lr0/i;

    .line 11
    .line 12
    invoke-virtual {v1, v3, v0, v2}, Lx0/d;->a(Lr0/i;IZ)V

    .line 13
    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    return-object v0
.end method
