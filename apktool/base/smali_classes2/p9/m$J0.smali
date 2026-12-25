.class public final Lp9/m$J0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LHc/v;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lp9/m;->d()LW9/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:Lp9/m$c;


# direct methods
.method public constructor <init>(Lp9/m$c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lp9/m$J0;->a:Lp9/m$c;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(LHc/v$a;)LHc/D;
    .locals 3

    .line 1
    const-string v0, "chain"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, LHc/v$a;->b()LHc/B;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-interface {p1, v0}, LHc/v$a;->a(LHc/B;)LHc/D;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p1}, LHc/D;->a0()LHc/D$a;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    new-instance v1, Lp9/m$d;

    .line 19
    .line 20
    invoke-virtual {p1}, LHc/D;->m()LHc/E;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    iget-object v2, p0, Lp9/m$J0;->a:Lp9/m$c;

    .line 25
    .line 26
    invoke-direct {v1, p1, v2}, Lp9/m$d;-><init>(LHc/E;Lp9/m$c;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v1}, LHc/D$a;->b(LHc/E;)LHc/D$a;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {p1}, LHc/D$a;->c()LHc/D;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    return-object p1
.end method
