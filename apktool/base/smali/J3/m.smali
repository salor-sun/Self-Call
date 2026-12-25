.class public LJ3/m;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LJ3/m$b;
    }
.end annotation


# instance fields
.field private final a:LZ3/h;


# direct methods
.method public constructor <init>(J)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LJ3/m$a;

    .line 5
    .line 6
    invoke-direct {v0, p0, p1, p2}, LJ3/m$a;-><init>(LJ3/m;J)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LJ3/m;->a:LZ3/h;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;II)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-static {p1, p2, p3}, LJ3/m$b;->a(Ljava/lang/Object;II)LJ3/m$b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object p2, p0, LJ3/m;->a:LZ3/h;

    .line 6
    .line 7
    invoke-virtual {p2, p1}, LZ3/h;->g(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    invoke-virtual {p1}, LJ3/m$b;->c()V

    .line 12
    .line 13
    .line 14
    return-object p2
.end method

.method public b(Ljava/lang/Object;IILjava/lang/Object;)V
    .locals 0

    .line 1
    invoke-static {p1, p2, p3}, LJ3/m$b;->a(Ljava/lang/Object;II)LJ3/m$b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object p2, p0, LJ3/m;->a:LZ3/h;

    .line 6
    .line 7
    invoke-virtual {p2, p1, p4}, LZ3/h;->k(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    return-void
.end method
