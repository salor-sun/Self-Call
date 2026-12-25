.class public final LG/o0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG/q1;
.implements Lxc/K;


# instance fields
.field private final q:LQa/i;

.field private final r:Lkotlin/jvm/functions/Function2;

.field private final s:Lxc/N;

.field private t:Lxc/w0;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>(LQa/i;Lkotlin/jvm/functions/Function2;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LG/o0;->q:LQa/i;

    .line 5
    .line 6
    iput-object p2, p0, LG/o0;->r:Lkotlin/jvm/functions/Function2;

    .line 7
    .line 8
    sget-object p2, LS/h;->r:LS/h$a;

    .line 9
    .line 10
    invoke-interface {p1, p2}, LQa/i;->m(LQa/i$c;)LQa/i$b;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    if-eqz p2, :cond_0

    .line 15
    .line 16
    move-object p2, p0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    sget-object p2, LQa/j;->q:LQa/j;

    .line 19
    .line 20
    :goto_0
    invoke-interface {p1, p2}, LQa/i;->R0(LQa/i;)LQa/i;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-static {p1}, Lxc/O;->a(LQa/i;)Lxc/N;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    iput-object p1, p0, LG/o0;->s:Lxc/N;

    .line 29
    .line 30
    return-void
.end method


# virtual methods
.method public M0(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lxc/K$a;->a(Lxc/K;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public R0(LQa/i;)LQa/i;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lxc/K$a;->d(Lxc/K;LQa/i;)LQa/i;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public a()V
    .locals 10

    .line 1
    iget-object v0, p0, LG/o0;->t:Lxc/w0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const-string v1, "Old job was still running!"

    .line 6
    .line 7
    const/4 v2, 0x2

    .line 8
    const/4 v3, 0x0

    .line 9
    invoke-static {v0, v1, v3, v2, v3}, Lxc/z0;->f(Lxc/w0;Ljava/lang/String;Ljava/lang/Throwable;ILjava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object v4, p0, LG/o0;->s:Lxc/N;

    .line 13
    .line 14
    iget-object v7, p0, LG/o0;->r:Lkotlin/jvm/functions/Function2;

    .line 15
    .line 16
    const/4 v8, 0x3

    .line 17
    const/4 v9, 0x0

    .line 18
    const/4 v5, 0x0

    .line 19
    const/4 v6, 0x0

    .line 20
    invoke-static/range {v4 .. v9}, Lxc/i;->d(Lxc/N;LQa/i;Lxc/P;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lxc/w0;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    iput-object v0, p0, LG/o0;->t:Lxc/w0;

    .line 25
    .line 26
    return-void
.end method

.method public a0(LQa/i;Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    sget-object v0, LS/h;->r:LS/h$a;

    .line 2
    .line 3
    invoke-interface {p1, v0}, LQa/i;->m(LQa/i$c;)LQa/i$b;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LS/h;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0, p2, p0}, LS/h;->a(Ljava/lang/Throwable;Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    :cond_0
    iget-object v0, p0, LG/o0;->q:LQa/i;

    .line 15
    .line 16
    sget-object v1, Lxc/K;->n:Lxc/K$b;

    .line 17
    .line 18
    invoke-interface {v0, v1}, LQa/i;->m(LQa/i$c;)LQa/i$b;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Lxc/K;

    .line 23
    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    invoke-interface {v0, p1, p2}, Lxc/K;->a0(LQa/i;Ljava/lang/Throwable;)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_1
    throw p2
.end method

.method public c()V
    .locals 2

    .line 1
    iget-object v0, p0, LG/o0;->t:Lxc/w0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v1, LG/q0;

    .line 6
    .line 7
    invoke-direct {v1}, LG/q0;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-interface {v0, v1}, Lxc/w0;->j(Ljava/util/concurrent/CancellationException;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    iput-object v0, p0, LG/o0;->t:Lxc/w0;

    .line 15
    .line 16
    return-void
.end method

.method public d()V
    .locals 2

    .line 1
    iget-object v0, p0, LG/o0;->t:Lxc/w0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v1, LG/q0;

    .line 6
    .line 7
    invoke-direct {v1}, LG/q0;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-interface {v0, v1}, Lxc/w0;->j(Ljava/util/concurrent/CancellationException;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    iput-object v0, p0, LG/o0;->t:Lxc/w0;

    .line 15
    .line 16
    return-void
.end method

.method public getKey()LQa/i$c;
    .locals 1

    .line 1
    sget-object v0, Lxc/K;->n:Lxc/K$b;

    .line 2
    .line 3
    return-object v0
.end method

.method public m(LQa/i$c;)LQa/i$b;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lxc/K$a;->b(Lxc/K;LQa/i$c;)LQa/i$b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public p0(LQa/i$c;)LQa/i;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lxc/K$a;->c(Lxc/K;LQa/i$c;)LQa/i;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method
