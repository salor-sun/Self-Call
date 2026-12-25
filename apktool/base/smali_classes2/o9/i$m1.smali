.class public final Lo9/i$m1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LHc/f;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo9/i;->d()LW9/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic q:Lxc/m;


# direct methods
.method public constructor <init>(Lxc/m;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo9/i$m1;->q:Lxc/m;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public e(LHc/e;Ljava/io/IOException;)V
    .locals 1

    .line 1
    const-string v0, "call"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "e"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lo9/i$m1;->q:Lxc/m;

    .line 12
    .line 13
    invoke-interface {p1}, Lxc/m;->isCancelled()Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    iget-object p1, p0, Lo9/i$m1;->q:Lxc/m;

    .line 21
    .line 22
    sget-object v0, LMa/q;->r:LMa/q$a;

    .line 23
    .line 24
    invoke-static {p2}, LMa/r;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    invoke-static {p2}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    invoke-interface {p1, p2}, LQa/e;->H(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public m(LHc/e;LHc/D;)V
    .locals 1

    .line 1
    const-string v0, "call"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "response"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lo9/i$m1;->q:Lxc/m;

    .line 12
    .line 13
    invoke-static {p2}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    invoke-interface {p1, p2}, LQa/e;->H(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method
