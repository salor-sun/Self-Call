.class public final LMc/c;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LMc/c$a;,
        LMc/c$b;
    }
.end annotation


# instance fields
.field private final a:LMc/e;

.field private final b:LHc/r;

.field private final c:LMc/d;

.field private final d:LNc/d;

.field private e:Z

.field private f:Z

.field private final g:LMc/f;


# direct methods
.method public constructor <init>(LMc/e;LHc/r;LMc/d;LNc/d;)V
    .locals 1

    .line 1
    const-string v0, "call"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "eventListener"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "finder"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "codec"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 22
    .line 23
    .line 24
    iput-object p1, p0, LMc/c;->a:LMc/e;

    .line 25
    .line 26
    iput-object p2, p0, LMc/c;->b:LHc/r;

    .line 27
    .line 28
    iput-object p3, p0, LMc/c;->c:LMc/d;

    .line 29
    .line 30
    iput-object p4, p0, LMc/c;->d:LNc/d;

    .line 31
    .line 32
    invoke-interface {p4}, LNc/d;->c()LMc/f;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    iput-object p1, p0, LMc/c;->g:LMc/f;

    .line 37
    .line 38
    return-void
.end method

.method private final u(Ljava/io/IOException;)V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LMc/c;->f:Z

    .line 3
    .line 4
    iget-object v0, p0, LMc/c;->c:LMc/d;

    .line 5
    .line 6
    invoke-virtual {v0, p1}, LMc/d;->h(Ljava/io/IOException;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, LMc/c;->d:LNc/d;

    .line 10
    .line 11
    invoke-interface {v0}, LNc/d;->c()LMc/f;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-object v1, p0, LMc/c;->a:LMc/e;

    .line 16
    .line 17
    invoke-virtual {v0, v1, p1}, LMc/f;->H(LMc/e;Ljava/io/IOException;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final a(JZZLjava/io/IOException;)Ljava/io/IOException;
    .locals 2

    .line 1
    if-eqz p5, :cond_0

    .line 2
    .line 3
    invoke-direct {p0, p5}, LMc/c;->u(Ljava/io/IOException;)V

    .line 4
    .line 5
    .line 6
    :cond_0
    if-eqz p4, :cond_2

    .line 7
    .line 8
    if-eqz p5, :cond_1

    .line 9
    .line 10
    iget-object v0, p0, LMc/c;->b:LHc/r;

    .line 11
    .line 12
    iget-object v1, p0, LMc/c;->a:LMc/e;

    .line 13
    .line 14
    invoke-virtual {v0, v1, p5}, LHc/r;->s(LHc/e;Ljava/io/IOException;)V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_1
    iget-object v0, p0, LMc/c;->b:LHc/r;

    .line 19
    .line 20
    iget-object v1, p0, LMc/c;->a:LMc/e;

    .line 21
    .line 22
    invoke-virtual {v0, v1, p1, p2}, LHc/r;->q(LHc/e;J)V

    .line 23
    .line 24
    .line 25
    :cond_2
    :goto_0
    if-eqz p3, :cond_4

    .line 26
    .line 27
    if-eqz p5, :cond_3

    .line 28
    .line 29
    iget-object p1, p0, LMc/c;->b:LHc/r;

    .line 30
    .line 31
    iget-object p2, p0, LMc/c;->a:LMc/e;

    .line 32
    .line 33
    invoke-virtual {p1, p2, p5}, LHc/r;->x(LHc/e;Ljava/io/IOException;)V

    .line 34
    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_3
    iget-object v0, p0, LMc/c;->b:LHc/r;

    .line 38
    .line 39
    iget-object v1, p0, LMc/c;->a:LMc/e;

    .line 40
    .line 41
    invoke-virtual {v0, v1, p1, p2}, LHc/r;->v(LHc/e;J)V

    .line 42
    .line 43
    .line 44
    :cond_4
    :goto_1
    iget-object p1, p0, LMc/c;->a:LMc/e;

    .line 45
    .line 46
    invoke-virtual {p1, p0, p4, p3, p5}, LMc/e;->u(LMc/c;ZZLjava/io/IOException;)Ljava/io/IOException;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    return-object p1
.end method

.method public final b()V
    .locals 1

    .line 1
    iget-object v0, p0, LMc/c;->d:LNc/d;

    .line 2
    .line 3
    invoke-interface {v0}, LNc/d;->cancel()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final c(LHc/B;Z)LWc/Y;
    .locals 3

    .line 1
    const-string v0, "request"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-boolean p2, p0, LMc/c;->e:Z

    .line 7
    .line 8
    invoke-virtual {p1}, LHc/B;->c()LHc/C;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    invoke-static {p2}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p2}, LHc/C;->a()J

    .line 16
    .line 17
    .line 18
    move-result-wide v0

    .line 19
    iget-object p2, p0, LMc/c;->b:LHc/r;

    .line 20
    .line 21
    iget-object v2, p0, LMc/c;->a:LMc/e;

    .line 22
    .line 23
    invoke-virtual {p2, v2}, LHc/r;->r(LHc/e;)V

    .line 24
    .line 25
    .line 26
    iget-object p2, p0, LMc/c;->d:LNc/d;

    .line 27
    .line 28
    invoke-interface {p2, p1, v0, v1}, LNc/d;->g(LHc/B;J)LWc/Y;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    new-instance p2, LMc/c$a;

    .line 33
    .line 34
    invoke-direct {p2, p0, p1, v0, v1}, LMc/c$a;-><init>(LMc/c;LWc/Y;J)V

    .line 35
    .line 36
    .line 37
    return-object p2
.end method

.method public final d()V
    .locals 3

    .line 1
    iget-object v0, p0, LMc/c;->d:LNc/d;

    .line 2
    .line 3
    invoke-interface {v0}, LNc/d;->cancel()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LMc/c;->a:LMc/e;

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-virtual {v0, p0, v1, v1, v2}, LMc/e;->u(LMc/c;ZZLjava/io/IOException;)Ljava/io/IOException;

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final e()V
    .locals 3

    .line 1
    :try_start_0
    iget-object v0, p0, LMc/c;->d:LNc/d;

    .line 2
    .line 3
    invoke-interface {v0}, LNc/d;->a()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    .line 5
    .line 6
    return-void

    .line 7
    :catch_0
    move-exception v0

    .line 8
    iget-object v1, p0, LMc/c;->b:LHc/r;

    .line 9
    .line 10
    iget-object v2, p0, LMc/c;->a:LMc/e;

    .line 11
    .line 12
    invoke-virtual {v1, v2, v0}, LHc/r;->s(LHc/e;Ljava/io/IOException;)V

    .line 13
    .line 14
    .line 15
    invoke-direct {p0, v0}, LMc/c;->u(Ljava/io/IOException;)V

    .line 16
    .line 17
    .line 18
    throw v0
.end method

.method public final f()V
    .locals 3

    .line 1
    :try_start_0
    iget-object v0, p0, LMc/c;->d:LNc/d;

    .line 2
    .line 3
    invoke-interface {v0}, LNc/d;->f()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    .line 5
    .line 6
    return-void

    .line 7
    :catch_0
    move-exception v0

    .line 8
    iget-object v1, p0, LMc/c;->b:LHc/r;

    .line 9
    .line 10
    iget-object v2, p0, LMc/c;->a:LMc/e;

    .line 11
    .line 12
    invoke-virtual {v1, v2, v0}, LHc/r;->s(LHc/e;Ljava/io/IOException;)V

    .line 13
    .line 14
    .line 15
    invoke-direct {p0, v0}, LMc/c;->u(Ljava/io/IOException;)V

    .line 16
    .line 17
    .line 18
    throw v0
.end method

.method public final g()LMc/e;
    .locals 1

    .line 1
    iget-object v0, p0, LMc/c;->a:LMc/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public final h()LMc/f;
    .locals 1

    .line 1
    iget-object v0, p0, LMc/c;->g:LMc/f;

    .line 2
    .line 3
    return-object v0
.end method

.method public final i()LHc/r;
    .locals 1

    .line 1
    iget-object v0, p0, LMc/c;->b:LHc/r;

    .line 2
    .line 3
    return-object v0
.end method

.method public final j()LMc/d;
    .locals 1

    .line 1
    iget-object v0, p0, LMc/c;->c:LMc/d;

    .line 2
    .line 3
    return-object v0
.end method

.method public final k()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LMc/c;->f:Z

    .line 2
    .line 3
    return v0
.end method

.method public final l()Z
    .locals 2

    .line 1
    iget-object v0, p0, LMc/c;->c:LMc/d;

    .line 2
    .line 3
    invoke-virtual {v0}, LMc/d;->d()LHc/a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, LHc/a;->l()LHc/u;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, LHc/u;->h()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-object v1, p0, LMc/c;->g:LMc/f;

    .line 16
    .line 17
    invoke-virtual {v1}, LMc/f;->A()LHc/F;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v1}, LHc/F;->a()LHc/a;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v1}, LHc/a;->l()LHc/u;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v1}, LHc/u;->h()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-static {v0, v1}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    xor-int/lit8 v0, v0, 0x1

    .line 38
    .line 39
    return v0
.end method

.method public final m()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LMc/c;->e:Z

    .line 2
    .line 3
    return v0
.end method

.method public final n()LVc/d$d;
    .locals 1

    .line 1
    iget-object v0, p0, LMc/c;->a:LMc/e;

    .line 2
    .line 3
    invoke-virtual {v0}, LMc/e;->B()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LMc/c;->d:LNc/d;

    .line 7
    .line 8
    invoke-interface {v0}, LNc/d;->c()LMc/f;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0, p0}, LMc/f;->x(LMc/c;)LVc/d$d;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    return-object v0
.end method

.method public final o()V
    .locals 1

    .line 1
    iget-object v0, p0, LMc/c;->d:LNc/d;

    .line 2
    .line 3
    invoke-interface {v0}, LNc/d;->c()LMc/f;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, LMc/f;->z()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final p()V
    .locals 4

    .line 1
    iget-object v0, p0, LMc/c;->a:LMc/e;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x1

    .line 6
    invoke-virtual {v0, p0, v3, v1, v2}, LMc/e;->u(LMc/c;ZZLjava/io/IOException;)Ljava/io/IOException;

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final q(LHc/D;)LHc/E;
    .locals 4

    .line 1
    const-string v0, "response"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    :try_start_0
    const-string v0, "Content-Type"

    .line 7
    .line 8
    const/4 v1, 0x2

    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-static {p1, v0, v2, v1, v2}, LHc/D;->P(LHc/D;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget-object v1, p0, LMc/c;->d:LNc/d;

    .line 15
    .line 16
    invoke-interface {v1, p1}, LNc/d;->d(LHc/D;)J

    .line 17
    .line 18
    .line 19
    move-result-wide v1

    .line 20
    iget-object v3, p0, LMc/c;->d:LNc/d;

    .line 21
    .line 22
    invoke-interface {v3, p1}, LNc/d;->b(LHc/D;)LWc/a0;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    new-instance v3, LMc/c$b;

    .line 27
    .line 28
    invoke-direct {v3, p0, p1, v1, v2}, LMc/c$b;-><init>(LMc/c;LWc/a0;J)V

    .line 29
    .line 30
    .line 31
    new-instance p1, LNc/h;

    .line 32
    .line 33
    invoke-static {v3}, LWc/K;->d(LWc/a0;)LWc/j;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    invoke-direct {p1, v0, v1, v2, v3}, LNc/h;-><init>(Ljava/lang/String;JLWc/j;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 38
    .line 39
    .line 40
    return-object p1

    .line 41
    :catch_0
    move-exception p1

    .line 42
    iget-object v0, p0, LMc/c;->b:LHc/r;

    .line 43
    .line 44
    iget-object v1, p0, LMc/c;->a:LMc/e;

    .line 45
    .line 46
    invoke-virtual {v0, v1, p1}, LHc/r;->x(LHc/e;Ljava/io/IOException;)V

    .line 47
    .line 48
    .line 49
    invoke-direct {p0, p1}, LMc/c;->u(Ljava/io/IOException;)V

    .line 50
    .line 51
    .line 52
    throw p1
.end method

.method public final r(Z)LHc/D$a;
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, LMc/c;->d:LNc/d;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LNc/d;->e(Z)LHc/D$a;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1, p0}, LHc/D$a;->l(LMc/c;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    .line 11
    .line 12
    return-object p1

    .line 13
    :catch_0
    move-exception p1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    return-object p1

    .line 16
    :goto_0
    iget-object v0, p0, LMc/c;->b:LHc/r;

    .line 17
    .line 18
    iget-object v1, p0, LMc/c;->a:LMc/e;

    .line 19
    .line 20
    invoke-virtual {v0, v1, p1}, LHc/r;->x(LHc/e;Ljava/io/IOException;)V

    .line 21
    .line 22
    .line 23
    invoke-direct {p0, p1}, LMc/c;->u(Ljava/io/IOException;)V

    .line 24
    .line 25
    .line 26
    throw p1
.end method

.method public final s(LHc/D;)V
    .locals 2

    .line 1
    const-string v0, "response"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LMc/c;->b:LHc/r;

    .line 7
    .line 8
    iget-object v1, p0, LMc/c;->a:LMc/e;

    .line 9
    .line 10
    invoke-virtual {v0, v1, p1}, LHc/r;->y(LHc/e;LHc/D;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final t()V
    .locals 2

    .line 1
    iget-object v0, p0, LMc/c;->b:LHc/r;

    .line 2
    .line 3
    iget-object v1, p0, LMc/c;->a:LMc/e;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, LHc/r;->z(LHc/e;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final v()V
    .locals 6

    .line 1
    const/4 v4, 0x1

    .line 2
    const/4 v5, 0x0

    .line 3
    const-wide/16 v1, -0x1

    .line 4
    .line 5
    const/4 v3, 0x1

    .line 6
    move-object v0, p0

    .line 7
    invoke-virtual/range {v0 .. v5}, LMc/c;->a(JZZLjava/io/IOException;)Ljava/io/IOException;

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final w(LHc/B;)V
    .locals 2

    .line 1
    const-string v0, "request"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    :try_start_0
    iget-object v0, p0, LMc/c;->b:LHc/r;

    .line 7
    .line 8
    iget-object v1, p0, LMc/c;->a:LMc/e;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, LHc/r;->u(LHc/e;)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, LMc/c;->d:LNc/d;

    .line 14
    .line 15
    invoke-interface {v0, p1}, LNc/d;->h(LHc/B;)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, LMc/c;->b:LHc/r;

    .line 19
    .line 20
    iget-object v1, p0, LMc/c;->a:LMc/e;

    .line 21
    .line 22
    invoke-virtual {v0, v1, p1}, LHc/r;->t(LHc/e;LHc/B;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :catch_0
    move-exception p1

    .line 27
    iget-object v0, p0, LMc/c;->b:LHc/r;

    .line 28
    .line 29
    iget-object v1, p0, LMc/c;->a:LMc/e;

    .line 30
    .line 31
    invoke-virtual {v0, v1, p1}, LHc/r;->s(LHc/e;Ljava/io/IOException;)V

    .line 32
    .line 33
    .line 34
    invoke-direct {p0, p1}, LMc/c;->u(Ljava/io/IOException;)V

    .line 35
    .line 36
    .line 37
    throw p1
.end method
