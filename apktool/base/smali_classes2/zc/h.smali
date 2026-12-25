.class public abstract Lzc/h;
.super Lxc/a;
.source "SourceFile"

# interfaces
.implements Lzc/g;


# instance fields
.field private final t:Lzc/g;


# direct methods
.method public constructor <init>(LQa/i;Lzc/g;ZZ)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p3, p4}, Lxc/a;-><init>(LQa/i;ZZ)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lzc/h;->t:Lzc/g;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method protected final b1()Lzc/g;
    .locals 1

    .line 1
    iget-object v0, p0, Lzc/h;->t:Lzc/g;

    .line 2
    .line 3
    return-object v0
.end method

.method public c(Ljava/lang/Object;LQa/e;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lzc/h;->t:Lzc/g;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Lzc/w;->c(Ljava/lang/Object;LQa/e;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public d(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lzc/h;->t:Lzc/g;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lzc/w;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public g(LQa/e;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lzc/h;->t:Lzc/g;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lzc/v;->g(LQa/e;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public h()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lzc/h;->t:Lzc/g;

    .line 2
    .line 3
    invoke-interface {v0}, Lzc/v;->h()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public i(Ljava/lang/Throwable;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lzc/h;->t:Lzc/g;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lzc/w;->i(Ljava/lang/Throwable;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public iterator()Lzc/i;
    .locals 1

    .line 1
    iget-object v0, p0, Lzc/h;->t:Lzc/g;

    .line 2
    .line 3
    invoke-interface {v0}, Lzc/v;->iterator()Lzc/i;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final j(Ljava/util/concurrent/CancellationException;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lxc/C0;->isCancelled()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    if-nez p1, :cond_1

    .line 9
    .line 10
    new-instance p1, Lxc/x0;

    .line 11
    .line 12
    invoke-static {p0}, Lxc/C0;->k(Lxc/C0;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const/4 v1, 0x0

    .line 17
    invoke-direct {p1, v0, v1, p0}, Lxc/x0;-><init>(Ljava/lang/String;Ljava/lang/Throwable;Lxc/w0;)V

    .line 18
    .line 19
    .line 20
    :cond_1
    invoke-virtual {p0, p1}, Lzc/h;->v(Ljava/lang/Throwable;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public v(Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    invoke-static {p0, p1, v0, v1, v0}, Lxc/C0;->O0(Lxc/C0;Ljava/lang/Throwable;Ljava/lang/String;ILjava/lang/Object;)Ljava/util/concurrent/CancellationException;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object v0, p0, Lzc/h;->t:Lzc/g;

    .line 8
    .line 9
    invoke-interface {v0, p1}, Lzc/v;->j(Ljava/util/concurrent/CancellationException;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, p1}, Lxc/C0;->s(Ljava/lang/Throwable;)Z

    .line 13
    .line 14
    .line 15
    return-void
.end method
