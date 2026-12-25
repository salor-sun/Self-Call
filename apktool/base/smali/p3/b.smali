.class public abstract Lp3/b;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final a(LHc/e;LQa/e;)Ljava/lang/Object;
    .locals 3

    .line 1
    new-instance v0, Lxc/o;

    .line 2
    .line 3
    invoke-static {p1}, LRa/b;->c(LQa/e;)LQa/e;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const/4 v2, 0x1

    .line 8
    invoke-direct {v0, v1, v2}, Lxc/o;-><init>(LQa/e;I)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Lxc/o;->D()V

    .line 12
    .line 13
    .line 14
    new-instance v1, Lp3/c;

    .line 15
    .line 16
    invoke-direct {v1, p0, v0}, Lp3/c;-><init>(LHc/e;Lxc/m;)V

    .line 17
    .line 18
    .line 19
    invoke-interface {p0, v1}, LHc/e;->P(LHc/f;)V

    .line 20
    .line 21
    .line 22
    invoke-interface {v0, v1}, Lxc/m;->L(Lkotlin/jvm/functions/Function1;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0}, Lxc/o;->w()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    if-ne p0, v0, :cond_0

    .line 34
    .line 35
    invoke-static {p1}, LSa/h;->c(LQa/e;)V

    .line 36
    .line 37
    .line 38
    :cond_0
    return-object p0
.end method
