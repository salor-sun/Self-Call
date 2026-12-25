.class public final Lm3/m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lh3/j;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lm3/m$a;
    }
.end annotation


# instance fields
.field private final a:Ljava/lang/String;

.field private final b:Lq3/o;

.field private final c:Lkotlin/Lazy;

.field private final d:Lkotlin/Lazy;

.field private final e:Lkotlin/Lazy;

.field private final f:Lm3/d;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lq3/o;Lkotlin/Lazy;Lkotlin/Lazy;Lkotlin/Lazy;Lm3/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lm3/m;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lm3/m;->b:Lq3/o;

    .line 7
    .line 8
    iput-object p3, p0, Lm3/m;->c:Lkotlin/Lazy;

    .line 9
    .line 10
    iput-object p4, p0, Lm3/m;->d:Lkotlin/Lazy;

    .line 11
    .line 12
    iput-object p5, p0, Lm3/m;->e:Lkotlin/Lazy;

    .line 13
    .line 14
    iput-object p6, p0, Lm3/m;->f:Lm3/d;

    .line 15
    .line 16
    return-void
.end method

.method public static final synthetic b(Lm3/m;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lm3/m;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic c(Lm3/m;LWc/h;)Lf3/w;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lm3/m;->n(LWc/h;)Lf3/w;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic d(Lm3/m;Lg3/a$c;)Lf3/w;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lm3/m;->o(Lg3/a$c;)Lf3/w;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic e(Lm3/m;Lm3/r;LQa/e;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lm3/m;->p(Lm3/r;LQa/e;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic f(Lm3/m;Lg3/a$c;)Lm3/q;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lm3/m;->q(Lg3/a$c;)Lm3/q;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic g(Lm3/m;Lg3/a$c;Lm3/q;Lm3/o;Lm3/q;LQa/e;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p5}, Lm3/m;->r(Lg3/a$c;Lm3/q;Lm3/o;Lm3/q;LQa/e;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final h(Lm3/o;Lkotlin/jvm/functions/Function2;LQa/e;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, Lm3/m;->b:Lq3/o;

    .line 2
    .line 3
    invoke-virtual {v0}, Lq3/o;->h()Lq3/c;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lq3/c;->f()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-static {}, Ln3/f;->a()V

    .line 14
    .line 15
    .line 16
    :cond_0
    iget-object v0, p0, Lm3/m;->c:Lkotlin/Lazy;

    .line 17
    .line 18
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Lm3/i;

    .line 23
    .line 24
    new-instance v1, Lm3/m$b;

    .line 25
    .line 26
    const/4 v2, 0x0

    .line 27
    invoke-direct {v1, p2, v2}, Lm3/m$b;-><init>(Lkotlin/jvm/functions/Function2;LQa/e;)V

    .line 28
    .line 29
    .line 30
    invoke-interface {v0, p1, v1, p3}, Lm3/i;->a(Lm3/o;Lkotlin/jvm/functions/Function2;LQa/e;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    return-object p1
.end method

.method private final i()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lm3/m;->b:Lq3/o;

    .line 2
    .line 3
    invoke-virtual {v0}, Lq3/o;->d()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lm3/m;->a:Ljava/lang/String;

    .line 10
    .line 11
    :cond_0
    return-object v0
.end method

.method private final j()LWc/o;
    .locals 1

    .line 1
    iget-object v0, p0, Lm3/m;->d:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lg3/a;

    .line 8
    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    invoke-interface {v0}, Lg3/a;->getFileSystem()LWc/o;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    return-object v0

    .line 19
    :cond_1
    :goto_0
    iget-object v0, p0, Lm3/m;->b:Lq3/o;

    .line 20
    .line 21
    invoke-virtual {v0}, Lq3/o;->g()LWc/o;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    return-object v0
.end method

.method private final l()Lm3/o;
    .locals 5

    .line 1
    iget-object v0, p0, Lm3/m;->b:Lq3/o;

    .line 2
    .line 3
    invoke-static {v0}, Lm3/h;->b(Lq3/o;)Lm3/n;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lm3/n;->d()Lm3/n$a;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, Lm3/m;->b:Lq3/o;

    .line 12
    .line 13
    invoke-virtual {v1}, Lq3/o;->e()Lq3/c;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v1}, Lq3/c;->f()Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    iget-object v2, p0, Lm3/m;->b:Lq3/o;

    .line 22
    .line 23
    invoke-virtual {v2}, Lq3/o;->h()Lq3/c;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-virtual {v2}, Lq3/c;->f()Z

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-eqz v2, :cond_0

    .line 32
    .line 33
    iget-object v2, p0, Lm3/m;->f:Lm3/d;

    .line 34
    .line 35
    invoke-interface {v2}, Lm3/d;->c()Z

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    if-eqz v2, :cond_0

    .line 40
    .line 41
    const/4 v2, 0x1

    .line 42
    goto :goto_0

    .line 43
    :cond_0
    const/4 v2, 0x0

    .line 44
    :goto_0
    const-string v3, "Cache-Control"

    .line 45
    .line 46
    if-nez v2, :cond_1

    .line 47
    .line 48
    if-eqz v1, :cond_1

    .line 49
    .line 50
    const-string v1, "only-if-cached, max-stale=2147483647"

    .line 51
    .line 52
    invoke-virtual {v0, v3, v1}, Lm3/n$a;->c(Ljava/lang/String;Ljava/lang/String;)Lm3/n$a;

    .line 53
    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_1
    if-eqz v2, :cond_3

    .line 57
    .line 58
    if-nez v1, :cond_3

    .line 59
    .line 60
    iget-object v1, p0, Lm3/m;->b:Lq3/o;

    .line 61
    .line 62
    invoke-virtual {v1}, Lq3/o;->e()Lq3/c;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    invoke-virtual {v1}, Lq3/c;->g()Z

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    if-eqz v1, :cond_2

    .line 71
    .line 72
    const-string v1, "no-cache"

    .line 73
    .line 74
    invoke-virtual {v0, v3, v1}, Lm3/n$a;->c(Ljava/lang/String;Ljava/lang/String;)Lm3/n$a;

    .line 75
    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_2
    const-string v1, "no-cache, no-store"

    .line 79
    .line 80
    invoke-virtual {v0, v3, v1}, Lm3/n$a;->c(Ljava/lang/String;Ljava/lang/String;)Lm3/n$a;

    .line 81
    .line 82
    .line 83
    goto :goto_1

    .line 84
    :cond_3
    if-nez v2, :cond_4

    .line 85
    .line 86
    if-nez v1, :cond_4

    .line 87
    .line 88
    const-string v1, "no-cache, only-if-cached"

    .line 89
    .line 90
    invoke-virtual {v0, v3, v1}, Lm3/n$a;->c(Ljava/lang/String;Ljava/lang/String;)Lm3/n$a;

    .line 91
    .line 92
    .line 93
    :cond_4
    :goto_1
    new-instance v1, Lm3/o;

    .line 94
    .line 95
    iget-object v2, p0, Lm3/m;->a:Ljava/lang/String;

    .line 96
    .line 97
    iget-object v3, p0, Lm3/m;->b:Lq3/o;

    .line 98
    .line 99
    invoke-static {v3}, Lm3/h;->c(Lq3/o;)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v3

    .line 103
    invoke-virtual {v0}, Lm3/n$a;->b()Lm3/n;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    iget-object v4, p0, Lm3/m;->b:Lq3/o;

    .line 108
    .line 109
    invoke-static {v4}, Lm3/h;->a(Lq3/o;)Lm3/p;

    .line 110
    .line 111
    .line 112
    const/4 v4, 0x0

    .line 113
    invoke-direct {v1, v2, v3, v0, v4}, Lm3/o;-><init>(Ljava/lang/String;Ljava/lang/String;Lm3/n;Lm3/p;)V

    .line 114
    .line 115
    .line 116
    return-object v1
.end method

.method private final m()Lg3/a$c;
    .locals 2

    .line 1
    iget-object v0, p0, Lm3/m;->b:Lq3/o;

    .line 2
    .line 3
    invoke-virtual {v0}, Lq3/o;->e()Lq3/c;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lq3/c;->f()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, Lm3/m;->d:Lkotlin/Lazy;

    .line 15
    .line 16
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Lg3/a;

    .line 21
    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    invoke-direct {p0}, Lm3/m;->i()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-interface {v0, v1}, Lg3/a;->b(Ljava/lang/String;)Lg3/a$c;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    return-object v0

    .line 33
    :cond_0
    return-object v1
.end method

.method private final n(LWc/h;)Lf3/w;
    .locals 3

    .line 1
    invoke-direct {p0}, Lm3/m;->j()LWc/o;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x4

    .line 7
    invoke-static {p1, v0, v1, v2, v1}, Lf3/x;->c(LWc/j;LWc/o;Lf3/w$a;ILjava/lang/Object;)Lf3/w;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method private final o(Lg3/a$c;)Lf3/w;
    .locals 7

    .line 1
    invoke-interface {p1}, Lg3/a$c;->c()LWc/Q;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0}, Lm3/m;->j()LWc/o;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-direct {p0}, Lm3/m;->i()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    const/16 v5, 0x10

    .line 14
    .line 15
    const/4 v6, 0x0

    .line 16
    const/4 v4, 0x0

    .line 17
    move-object v3, p1

    .line 18
    invoke-static/range {v0 .. v6}, Lf3/x;->d(LWc/Q;LWc/o;Ljava/lang/String;Ljava/lang/AutoCloseable;Lf3/w$a;ILjava/lang/Object;)Lf3/w;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method

.method private final p(Lm3/r;LQa/e;)Ljava/lang/Object;
    .locals 4

    .line 1
    instance-of v0, p2, Lm3/m$f;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lm3/m$f;

    .line 7
    .line 8
    iget v1, v0, Lm3/m$f;->x:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lm3/m$f;->x:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lm3/m$f;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lm3/m$f;-><init>(Lm3/m;LQa/e;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lm3/m$f;->v:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, Lm3/m$f;->x:I

    .line 32
    .line 33
    const/4 v3, 0x1

    .line 34
    if-eqz v2, :cond_2

    .line 35
    .line 36
    if-ne v2, v3, :cond_1

    .line 37
    .line 38
    iget-object p1, v0, Lm3/m$f;->u:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast p1, LWc/h;

    .line 41
    .line 42
    iget-object v0, v0, Lm3/m$f;->t:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast v0, Lm3/m;

    .line 45
    .line 46
    invoke-static {p2}, LMa/r;->b(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 51
    .line 52
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 53
    .line 54
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    throw p1

    .line 58
    :cond_2
    invoke-static {p2}, LMa/r;->b(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    new-instance p2, LWc/h;

    .line 62
    .line 63
    invoke-direct {p2}, LWc/h;-><init>()V

    .line 64
    .line 65
    .line 66
    iput-object p0, v0, Lm3/m$f;->t:Ljava/lang/Object;

    .line 67
    .line 68
    iput-object p2, v0, Lm3/m$f;->u:Ljava/lang/Object;

    .line 69
    .line 70
    iput v3, v0, Lm3/m$f;->x:I

    .line 71
    .line 72
    invoke-interface {p1, p2, v0}, Lm3/r;->y0(LWc/i;LQa/e;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    if-ne p1, v1, :cond_3

    .line 77
    .line 78
    return-object v1

    .line 79
    :cond_3
    move-object v0, p0

    .line 80
    move-object p1, p2

    .line 81
    :goto_1
    invoke-direct {v0, p1}, Lm3/m;->n(LWc/h;)Lf3/w;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    return-object p1
.end method

.method private final q(Lg3/a$c;)Lm3/q;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    invoke-direct {p0}, Lm3/m;->j()LWc/o;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    invoke-interface {p1}, Lg3/a$c;->getMetadata()LWc/Q;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {v1, p1}, LWc/o;->q(LWc/Q;)LWc/a0;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-static {p1}, LWc/K;->d(LWc/a0;)LWc/j;

    .line 15
    .line 16
    .line 17
    move-result-object p1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 18
    :try_start_1
    sget-object v1, Lm3/a;->a:Lm3/a;

    .line 19
    .line 20
    invoke-virtual {v1, p1}, Lm3/a;->a(LWc/j;)Lm3/q;

    .line 21
    .line 22
    .line 23
    move-result-object v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 24
    if-eqz p1, :cond_0

    .line 25
    .line 26
    :try_start_2
    invoke-interface {p1}, Ljava/io/Closeable;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :catchall_0
    move-exception p1

    .line 31
    goto :goto_2

    .line 32
    :cond_0
    :goto_0
    move-object p1, v0

    .line 33
    goto :goto_2

    .line 34
    :catchall_1
    move-exception v1

    .line 35
    if-eqz p1, :cond_1

    .line 36
    .line 37
    :try_start_3
    invoke-interface {p1}, Ljava/io/Closeable;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 38
    .line 39
    .line 40
    goto :goto_1

    .line 41
    :catchall_2
    move-exception p1

    .line 42
    :try_start_4
    invoke-static {v1, p1}, LMa/c;->a(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    .line 43
    .line 44
    .line 45
    :cond_1
    :goto_1
    move-object p1, v1

    .line 46
    move-object v1, v0

    .line 47
    :goto_2
    if-nez p1, :cond_2

    .line 48
    .line 49
    return-object v1

    .line 50
    :cond_2
    throw p1
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_0

    .line 51
    :catch_0
    return-object v0
.end method

.method private final r(Lg3/a$c;Lm3/q;Lm3/o;Lm3/q;LQa/e;)Ljava/lang/Object;
    .locals 11

    .line 1
    move-object/from16 v0, p5

    .line 2
    .line 3
    instance-of v1, v0, Lm3/m$g;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    move-object v1, v0

    .line 8
    check-cast v1, Lm3/m$g;

    .line 9
    .line 10
    iget v2, v1, Lm3/m$g;->y:I

    .line 11
    .line 12
    const/high16 v3, -0x80000000

    .line 13
    .line 14
    and-int v4, v2, v3

    .line 15
    .line 16
    if-eqz v4, :cond_0

    .line 17
    .line 18
    sub-int/2addr v2, v3

    .line 19
    iput v2, v1, Lm3/m$g;->y:I

    .line 20
    .line 21
    :goto_0
    move-object v7, v1

    .line 22
    goto :goto_1

    .line 23
    :cond_0
    new-instance v1, Lm3/m$g;

    .line 24
    .line 25
    invoke-direct {v1, p0, v0}, Lm3/m$g;-><init>(Lm3/m;LQa/e;)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :goto_1
    iget-object v0, v7, Lm3/m$g;->w:Ljava/lang/Object;

    .line 30
    .line 31
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    iget v2, v7, Lm3/m$g;->y:I

    .line 36
    .line 37
    const/4 v8, 0x2

    .line 38
    const/4 v3, 0x1

    .line 39
    const/4 v9, 0x0

    .line 40
    if-eqz v2, :cond_3

    .line 41
    .line 42
    if-eq v2, v3, :cond_2

    .line 43
    .line 44
    if-ne v2, v8, :cond_1

    .line 45
    .line 46
    iget-object p1, v7, Lm3/m$g;->v:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast p1, Lg3/a$b;

    .line 49
    .line 50
    iget-object p2, v7, Lm3/m$g;->u:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast p2, Lm3/q;

    .line 53
    .line 54
    iget-object p3, v7, Lm3/m$g;->t:Ljava/lang/Object;

    .line 55
    .line 56
    check-cast p3, Lm3/q;

    .line 57
    .line 58
    :try_start_0
    invoke-static {v0}, LMa/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 59
    .line 60
    .line 61
    goto/16 :goto_6

    .line 62
    .line 63
    :catch_0
    move-exception v0

    .line 64
    goto/16 :goto_7

    .line 65
    .line 66
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 67
    .line 68
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 69
    .line 70
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    throw p1

    .line 74
    :cond_2
    iget-object p1, v7, Lm3/m$g;->v:Ljava/lang/Object;

    .line 75
    .line 76
    check-cast p1, Lm3/q;

    .line 77
    .line 78
    iget-object p2, v7, Lm3/m$g;->u:Ljava/lang/Object;

    .line 79
    .line 80
    check-cast p2, Lg3/a$c;

    .line 81
    .line 82
    iget-object p3, v7, Lm3/m$g;->t:Ljava/lang/Object;

    .line 83
    .line 84
    check-cast p3, Lm3/m;

    .line 85
    .line 86
    invoke-static {v0}, LMa/r;->b(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    move-object v10, p2

    .line 90
    move-object p2, p1

    .line 91
    move-object p1, v10

    .line 92
    goto :goto_2

    .line 93
    :cond_3
    invoke-static {v0}, LMa/r;->b(Ljava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    iget-object v0, p0, Lm3/m;->b:Lq3/o;

    .line 97
    .line 98
    invoke-virtual {v0}, Lq3/o;->e()Lq3/c;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    invoke-virtual {v0}, Lq3/c;->g()Z

    .line 103
    .line 104
    .line 105
    move-result v0

    .line 106
    if-nez v0, :cond_5

    .line 107
    .line 108
    if-eqz p1, :cond_4

    .line 109
    .line 110
    invoke-static {p1}, Ln3/e;->c(Ljava/lang/AutoCloseable;)V

    .line 111
    .line 112
    .line 113
    :cond_4
    return-object v9

    .line 114
    :cond_5
    iget-object v0, p0, Lm3/m;->e:Lkotlin/Lazy;

    .line 115
    .line 116
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    move-object v2, v0

    .line 121
    check-cast v2, Lm3/b;

    .line 122
    .line 123
    iget-object v6, p0, Lm3/m;->b:Lq3/o;

    .line 124
    .line 125
    iput-object p0, v7, Lm3/m$g;->t:Ljava/lang/Object;

    .line 126
    .line 127
    iput-object p1, v7, Lm3/m$g;->u:Ljava/lang/Object;

    .line 128
    .line 129
    iput-object p4, v7, Lm3/m$g;->v:Ljava/lang/Object;

    .line 130
    .line 131
    iput v3, v7, Lm3/m$g;->y:I

    .line 132
    .line 133
    move-object v3, p2

    .line 134
    move-object v4, p3

    .line 135
    move-object v5, p4

    .line 136
    invoke-interface/range {v2 .. v7}, Lm3/b;->b(Lm3/q;Lm3/o;Lm3/q;Lq3/o;LQa/e;)Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    if-ne v0, v1, :cond_6

    .line 141
    .line 142
    goto/16 :goto_5

    .line 143
    .line 144
    :cond_6
    move-object p3, p0

    .line 145
    move-object p2, p4

    .line 146
    :goto_2
    check-cast v0, Lm3/b$c;

    .line 147
    .line 148
    invoke-virtual {v0}, Lm3/b$c;->a()Lm3/q;

    .line 149
    .line 150
    .line 151
    move-result-object v2

    .line 152
    if-nez v2, :cond_7

    .line 153
    .line 154
    return-object v9

    .line 155
    :cond_7
    if-eqz p1, :cond_8

    .line 156
    .line 157
    invoke-interface {p1}, Lg3/a$c;->z0()Lg3/a$b;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    goto :goto_3

    .line 162
    :cond_8
    iget-object p1, p3, Lm3/m;->d:Lkotlin/Lazy;

    .line 163
    .line 164
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object p1

    .line 168
    check-cast p1, Lg3/a;

    .line 169
    .line 170
    if-eqz p1, :cond_9

    .line 171
    .line 172
    invoke-direct {p3}, Lm3/m;->i()Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object v0

    .line 176
    invoke-interface {p1, v0}, Lg3/a;->a(Ljava/lang/String;)Lg3/a$b;

    .line 177
    .line 178
    .line 179
    move-result-object p1

    .line 180
    goto :goto_3

    .line 181
    :cond_9
    move-object p1, v9

    .line 182
    :goto_3
    if-nez p1, :cond_a

    .line 183
    .line 184
    return-object v9

    .line 185
    :cond_a
    :try_start_1
    invoke-direct {p3}, Lm3/m;->j()LWc/o;

    .line 186
    .line 187
    .line 188
    move-result-object v0

    .line 189
    invoke-interface {p1}, Lg3/a$b;->getMetadata()LWc/Q;

    .line 190
    .line 191
    .line 192
    move-result-object v3

    .line 193
    const/4 v4, 0x0

    .line 194
    invoke-virtual {v0, v3, v4}, LWc/o;->p(LWc/Q;Z)LWc/Y;

    .line 195
    .line 196
    .line 197
    move-result-object v0

    .line 198
    invoke-static {v0}, LWc/K;->c(LWc/Y;)LWc/i;

    .line 199
    .line 200
    .line 201
    move-result-object v3
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 202
    :try_start_2
    sget-object v0, Lm3/a;->a:Lm3/a;

    .line 203
    .line 204
    invoke-virtual {v0, v2, v3}, Lm3/a;->b(Lm3/q;LWc/i;)V

    .line 205
    .line 206
    .line 207
    sget-object v0, LMa/D;->a:LMa/D;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 208
    .line 209
    if-eqz v3, :cond_b

    .line 210
    .line 211
    :try_start_3
    invoke-interface {v3}, Ljava/io/Closeable;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 212
    .line 213
    .line 214
    goto :goto_4

    .line 215
    :catchall_0
    move-exception v0

    .line 216
    move-object v9, v0

    .line 217
    goto :goto_4

    .line 218
    :catchall_1
    move-exception v0

    .line 219
    move-object v9, v0

    .line 220
    if-eqz v3, :cond_b

    .line 221
    .line 222
    :try_start_4
    invoke-interface {v3}, Ljava/io/Closeable;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 223
    .line 224
    .line 225
    goto :goto_4

    .line 226
    :catchall_2
    move-exception v0

    .line 227
    :try_start_5
    invoke-static {v9, v0}, LMa/c;->a(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    .line 228
    .line 229
    .line 230
    goto :goto_4

    .line 231
    :catch_1
    move-exception v0

    .line 232
    move-object p3, p2

    .line 233
    move-object p2, v2

    .line 234
    goto :goto_7

    .line 235
    :cond_b
    :goto_4
    if-nez v9, :cond_d

    .line 236
    .line 237
    invoke-virtual {v2}, Lm3/q;->c()Lm3/r;

    .line 238
    .line 239
    .line 240
    move-result-object v0

    .line 241
    if-eqz v0, :cond_c

    .line 242
    .line 243
    invoke-direct {p3}, Lm3/m;->j()LWc/o;

    .line 244
    .line 245
    .line 246
    move-result-object p3

    .line 247
    invoke-interface {p1}, Lg3/a$b;->c()LWc/Q;

    .line 248
    .line 249
    .line 250
    move-result-object v3

    .line 251
    iput-object p2, v7, Lm3/m$g;->t:Ljava/lang/Object;

    .line 252
    .line 253
    iput-object v2, v7, Lm3/m$g;->u:Ljava/lang/Object;

    .line 254
    .line 255
    iput-object p1, v7, Lm3/m$g;->v:Ljava/lang/Object;

    .line 256
    .line 257
    iput v8, v7, Lm3/m$g;->y:I

    .line 258
    .line 259
    invoke-interface {v0, p3, v3, v7}, Lm3/r;->n0(LWc/o;LWc/Q;LQa/e;)Ljava/lang/Object;

    .line 260
    .line 261
    .line 262
    move-result-object p3
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_1

    .line 263
    if-ne p3, v1, :cond_c

    .line 264
    .line 265
    :goto_5
    return-object v1

    .line 266
    :cond_c
    move-object p3, p2

    .line 267
    move-object p2, v2

    .line 268
    :goto_6
    :try_start_6
    invoke-interface {p1}, Lg3/a$b;->b()Lg3/a$c;

    .line 269
    .line 270
    .line 271
    move-result-object p1
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_0

    .line 272
    return-object p1

    .line 273
    :cond_d
    :try_start_7
    throw v9
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_1

    .line 274
    :goto_7
    invoke-static {p1}, Ln3/e;->a(Lg3/a$b;)V

    .line 275
    .line 276
    .line 277
    invoke-virtual {p3}, Lm3/q;->c()Lm3/r;

    .line 278
    .line 279
    .line 280
    move-result-object p1

    .line 281
    if-eqz p1, :cond_e

    .line 282
    .line 283
    invoke-static {p1}, Ln3/e;->c(Ljava/lang/AutoCloseable;)V

    .line 284
    .line 285
    .line 286
    :cond_e
    invoke-virtual {p2}, Lm3/q;->c()Lm3/r;

    .line 287
    .line 288
    .line 289
    move-result-object p1

    .line 290
    if-eqz p1, :cond_f

    .line 291
    .line 292
    invoke-static {p1}, Ln3/e;->c(Ljava/lang/AutoCloseable;)V

    .line 293
    .line 294
    .line 295
    :cond_f
    throw v0
.end method


# virtual methods
.method public a(LQa/e;)Ljava/lang/Object;
    .locals 13

    .line 1
    instance-of v0, p1, Lm3/m$c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lm3/m$c;

    .line 7
    .line 8
    iget v1, v0, Lm3/m$c;->y:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lm3/m$c;->y:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lm3/m$c;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lm3/m$c;-><init>(Lm3/m;LQa/e;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lm3/m$c;->w:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, Lm3/m$c;->y:I

    .line 32
    .line 33
    const/4 v3, 0x3

    .line 34
    const/4 v4, 0x2

    .line 35
    const/4 v5, 0x1

    .line 36
    const/4 v6, 0x0

    .line 37
    if-eqz v2, :cond_4

    .line 38
    .line 39
    if-eq v2, v5, :cond_3

    .line 40
    .line 41
    if-eq v2, v4, :cond_2

    .line 42
    .line 43
    if-ne v2, v3, :cond_1

    .line 44
    .line 45
    iget-object v0, v0, Lm3/m$c;->t:Ljava/lang/Object;

    .line 46
    .line 47
    move-object v1, v0

    .line 48
    check-cast v1, Lbb/D;

    .line 49
    .line 50
    :try_start_0
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 51
    .line 52
    .line 53
    goto/16 :goto_b

    .line 54
    .line 55
    :catch_0
    move-exception v0

    .line 56
    :goto_1
    move-object p1, v0

    .line 57
    goto/16 :goto_c

    .line 58
    .line 59
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 60
    .line 61
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 62
    .line 63
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    throw p1

    .line 67
    :cond_2
    iget-object v2, v0, Lm3/m$c;->u:Ljava/lang/Object;

    .line 68
    .line 69
    check-cast v2, Lbb/D;

    .line 70
    .line 71
    iget-object v4, v0, Lm3/m$c;->t:Ljava/lang/Object;

    .line 72
    .line 73
    check-cast v4, Lm3/m;

    .line 74
    .line 75
    :try_start_1
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 76
    .line 77
    .line 78
    goto/16 :goto_9

    .line 79
    .line 80
    :catch_1
    move-exception v0

    .line 81
    move-object p1, v0

    .line 82
    move-object v1, v2

    .line 83
    goto/16 :goto_c

    .line 84
    .line 85
    :cond_3
    iget-object v2, v0, Lm3/m$c;->v:Ljava/lang/Object;

    .line 86
    .line 87
    check-cast v2, Lbb/D;

    .line 88
    .line 89
    iget-object v5, v0, Lm3/m$c;->u:Ljava/lang/Object;

    .line 90
    .line 91
    check-cast v5, Lbb/D;

    .line 92
    .line 93
    iget-object v7, v0, Lm3/m$c;->t:Ljava/lang/Object;

    .line 94
    .line 95
    check-cast v7, Lm3/m;

    .line 96
    .line 97
    :try_start_2
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    .line 98
    .line 99
    .line 100
    goto/16 :goto_3

    .line 101
    .line 102
    :catch_2
    move-exception v0

    .line 103
    move-object p1, v0

    .line 104
    move-object v1, v5

    .line 105
    goto/16 :goto_c

    .line 106
    .line 107
    :cond_4
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    new-instance p1, Lbb/D;

    .line 111
    .line 112
    invoke-direct {p1}, Lbb/D;-><init>()V

    .line 113
    .line 114
    .line 115
    invoke-direct {p0}, Lm3/m;->m()Lg3/a$c;

    .line 116
    .line 117
    .line 118
    move-result-object v2

    .line 119
    iput-object v2, p1, Lbb/D;->q:Ljava/lang/Object;

    .line 120
    .line 121
    :try_start_3
    new-instance v2, Lbb/D;

    .line 122
    .line 123
    invoke-direct {v2}, Lbb/D;-><init>()V

    .line 124
    .line 125
    .line 126
    iget-object v7, p1, Lbb/D;->q:Ljava/lang/Object;

    .line 127
    .line 128
    if-eqz v7, :cond_9

    .line 129
    .line 130
    invoke-direct {p0}, Lm3/m;->j()LWc/o;

    .line 131
    .line 132
    .line 133
    move-result-object v7

    .line 134
    iget-object v8, p1, Lbb/D;->q:Ljava/lang/Object;

    .line 135
    .line 136
    check-cast v8, Lg3/a$c;

    .line 137
    .line 138
    invoke-interface {v8}, Lg3/a$c;->getMetadata()LWc/Q;

    .line 139
    .line 140
    .line 141
    move-result-object v8

    .line 142
    invoke-virtual {v7, v8}, LWc/o;->l(LWc/Q;)LWc/n;

    .line 143
    .line 144
    .line 145
    move-result-object v7

    .line 146
    invoke-virtual {v7}, LWc/n;->d()Ljava/lang/Long;

    .line 147
    .line 148
    .line 149
    move-result-object v7

    .line 150
    if-nez v7, :cond_5

    .line 151
    .line 152
    goto :goto_2

    .line 153
    :cond_5
    invoke-virtual {v7}, Ljava/lang/Long;->longValue()J

    .line 154
    .line 155
    .line 156
    move-result-wide v7

    .line 157
    const-wide/16 v9, 0x0

    .line 158
    .line 159
    cmp-long v7, v7, v9

    .line 160
    .line 161
    if-nez v7, :cond_6

    .line 162
    .line 163
    new-instance v0, Lh3/o;

    .line 164
    .line 165
    iget-object v1, p1, Lbb/D;->q:Ljava/lang/Object;

    .line 166
    .line 167
    check-cast v1, Lg3/a$c;

    .line 168
    .line 169
    invoke-direct {p0, v1}, Lm3/m;->o(Lg3/a$c;)Lf3/w;

    .line 170
    .line 171
    .line 172
    move-result-object v1

    .line 173
    iget-object v2, p0, Lm3/m;->a:Ljava/lang/String;

    .line 174
    .line 175
    invoke-virtual {p0, v2, v6}, Lm3/m;->k(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v2

    .line 179
    sget-object v3, Lf3/j;->s:Lf3/j;

    .line 180
    .line 181
    invoke-direct {v0, v1, v2, v3}, Lh3/o;-><init>(Lf3/w;Ljava/lang/String;Lf3/j;)V

    .line 182
    .line 183
    .line 184
    return-object v0

    .line 185
    :catch_3
    move-exception v0

    .line 186
    move-object v1, p1

    .line 187
    goto/16 :goto_1

    .line 188
    .line 189
    :cond_6
    :goto_2
    iget-object v7, p1, Lbb/D;->q:Ljava/lang/Object;

    .line 190
    .line 191
    check-cast v7, Lg3/a$c;

    .line 192
    .line 193
    invoke-direct {p0, v7}, Lm3/m;->q(Lg3/a$c;)Lm3/q;

    .line 194
    .line 195
    .line 196
    move-result-object v7

    .line 197
    iput-object v7, v2, Lbb/D;->q:Ljava/lang/Object;

    .line 198
    .line 199
    if-eqz v7, :cond_9

    .line 200
    .line 201
    iget-object v7, p0, Lm3/m;->e:Lkotlin/Lazy;

    .line 202
    .line 203
    invoke-interface {v7}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 204
    .line 205
    .line 206
    move-result-object v7

    .line 207
    check-cast v7, Lm3/b;

    .line 208
    .line 209
    iget-object v8, v2, Lbb/D;->q:Ljava/lang/Object;

    .line 210
    .line 211
    check-cast v8, Lm3/q;

    .line 212
    .line 213
    invoke-direct {p0}, Lm3/m;->l()Lm3/o;

    .line 214
    .line 215
    .line 216
    move-result-object v9

    .line 217
    iget-object v10, p0, Lm3/m;->b:Lq3/o;

    .line 218
    .line 219
    iput-object p0, v0, Lm3/m$c;->t:Ljava/lang/Object;

    .line 220
    .line 221
    iput-object p1, v0, Lm3/m$c;->u:Ljava/lang/Object;

    .line 222
    .line 223
    iput-object v2, v0, Lm3/m$c;->v:Ljava/lang/Object;

    .line 224
    .line 225
    iput v5, v0, Lm3/m$c;->y:I

    .line 226
    .line 227
    invoke-interface {v7, v8, v9, v10, v0}, Lm3/b;->a(Lm3/q;Lm3/o;Lq3/o;LQa/e;)Ljava/lang/Object;

    .line 228
    .line 229
    .line 230
    move-result-object v5
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_3

    .line 231
    if-ne v5, v1, :cond_7

    .line 232
    .line 233
    goto/16 :goto_a

    .line 234
    .line 235
    :cond_7
    move-object v7, v5

    .line 236
    move-object v5, p1

    .line 237
    move-object p1, v7

    .line 238
    move-object v7, p0

    .line 239
    :goto_3
    :try_start_4
    check-cast p1, Lm3/b$b;

    .line 240
    .line 241
    invoke-virtual {p1}, Lm3/b$b;->b()Lm3/q;

    .line 242
    .line 243
    .line 244
    move-result-object v8

    .line 245
    if-eqz v8, :cond_8

    .line 246
    .line 247
    new-instance v0, Lh3/o;

    .line 248
    .line 249
    iget-object v1, v5, Lbb/D;->q:Ljava/lang/Object;

    .line 250
    .line 251
    check-cast v1, Lg3/a$c;

    .line 252
    .line 253
    invoke-direct {v7, v1}, Lm3/m;->o(Lg3/a$c;)Lf3/w;

    .line 254
    .line 255
    .line 256
    move-result-object v1

    .line 257
    iget-object v2, v7, Lm3/m;->a:Ljava/lang/String;

    .line 258
    .line 259
    invoke-virtual {p1}, Lm3/b$b;->b()Lm3/q;

    .line 260
    .line 261
    .line 262
    move-result-object p1

    .line 263
    invoke-virtual {p1}, Lm3/q;->e()Lm3/n;

    .line 264
    .line 265
    .line 266
    move-result-object p1

    .line 267
    const-string v3, "Content-Type"

    .line 268
    .line 269
    invoke-virtual {p1, v3}, Lm3/n;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 270
    .line 271
    .line 272
    move-result-object p1

    .line 273
    invoke-virtual {v7, v2, p1}, Lm3/m;->k(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 274
    .line 275
    .line 276
    move-result-object p1

    .line 277
    sget-object v2, Lf3/j;->s:Lf3/j;

    .line 278
    .line 279
    invoke-direct {v0, v1, p1, v2}, Lh3/o;-><init>(Lf3/w;Ljava/lang/String;Lf3/j;)V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_2

    .line 280
    .line 281
    .line 282
    return-object v0

    .line 283
    :cond_8
    move-object v8, v5

    .line 284
    move-object v9, v7

    .line 285
    :goto_4
    move-object v10, v2

    .line 286
    goto :goto_5

    .line 287
    :cond_9
    move-object v9, p0

    .line 288
    move-object v8, p1

    .line 289
    move-object p1, v6

    .line 290
    goto :goto_4

    .line 291
    :goto_5
    if-eqz p1, :cond_b

    .line 292
    .line 293
    :try_start_5
    invoke-virtual {p1}, Lm3/b$b;->a()Lm3/o;

    .line 294
    .line 295
    .line 296
    move-result-object p1

    .line 297
    if-nez p1, :cond_a

    .line 298
    .line 299
    goto :goto_7

    .line 300
    :cond_a
    :goto_6
    move-object v11, p1

    .line 301
    goto :goto_8

    .line 302
    :catch_4
    move-exception v0

    .line 303
    move-object p1, v0

    .line 304
    move-object v1, v8

    .line 305
    goto :goto_c

    .line 306
    :cond_b
    :goto_7
    invoke-direct {v9}, Lm3/m;->l()Lm3/o;

    .line 307
    .line 308
    .line 309
    move-result-object p1

    .line 310
    goto :goto_6

    .line 311
    :goto_8
    new-instance v7, Lm3/m$e;

    .line 312
    .line 313
    const/4 v12, 0x0

    .line 314
    invoke-direct/range {v7 .. v12}, Lm3/m$e;-><init>(Lbb/D;Lm3/m;Lbb/D;Lm3/o;LQa/e;)V

    .line 315
    .line 316
    .line 317
    iput-object v9, v0, Lm3/m$c;->t:Ljava/lang/Object;

    .line 318
    .line 319
    iput-object v8, v0, Lm3/m$c;->u:Ljava/lang/Object;

    .line 320
    .line 321
    iput-object v6, v0, Lm3/m$c;->v:Ljava/lang/Object;

    .line 322
    .line 323
    iput v4, v0, Lm3/m$c;->y:I

    .line 324
    .line 325
    invoke-direct {v9, v11, v7, v0}, Lm3/m;->h(Lm3/o;Lkotlin/jvm/functions/Function2;LQa/e;)Ljava/lang/Object;

    .line 326
    .line 327
    .line 328
    move-result-object p1
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_4

    .line 329
    if-ne p1, v1, :cond_c

    .line 330
    .line 331
    goto :goto_a

    .line 332
    :cond_c
    move-object v2, v8

    .line 333
    move-object v4, v9

    .line 334
    :goto_9
    :try_start_6
    check-cast p1, Lh3/o;

    .line 335
    .line 336
    if-nez p1, :cond_e

    .line 337
    .line 338
    invoke-direct {v4}, Lm3/m;->l()Lm3/o;

    .line 339
    .line 340
    .line 341
    move-result-object p1

    .line 342
    new-instance v5, Lm3/m$d;

    .line 343
    .line 344
    invoke-direct {v5, v4, v6}, Lm3/m$d;-><init>(Lm3/m;LQa/e;)V

    .line 345
    .line 346
    .line 347
    iput-object v2, v0, Lm3/m$c;->t:Ljava/lang/Object;

    .line 348
    .line 349
    iput-object v6, v0, Lm3/m$c;->u:Ljava/lang/Object;

    .line 350
    .line 351
    iput v3, v0, Lm3/m$c;->y:I

    .line 352
    .line 353
    invoke-direct {v4, p1, v5, v0}, Lm3/m;->h(Lm3/o;Lkotlin/jvm/functions/Function2;LQa/e;)Ljava/lang/Object;

    .line 354
    .line 355
    .line 356
    move-result-object p1
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_1

    .line 357
    if-ne p1, v1, :cond_d

    .line 358
    .line 359
    :goto_a
    return-object v1

    .line 360
    :cond_d
    move-object v1, v2

    .line 361
    :goto_b
    :try_start_7
    check-cast p1, Lh3/o;
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_0

    .line 362
    .line 363
    :cond_e
    return-object p1

    .line 364
    :goto_c
    iget-object v0, v1, Lbb/D;->q:Ljava/lang/Object;

    .line 365
    .line 366
    check-cast v0, Lg3/a$c;

    .line 367
    .line 368
    if-eqz v0, :cond_f

    .line 369
    .line 370
    invoke-static {v0}, Ln3/e;->c(Ljava/lang/AutoCloseable;)V

    .line 371
    .line 372
    .line 373
    :cond_f
    throw p1
.end method

.method public final k(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 4

    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x0

    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    const-string v2, "text/plain"

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-static {p2, v2, v3, v0, v1}, Lvc/q;->N(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    if-eqz v2, :cond_1

    .line 13
    .line 14
    :cond_0
    sget-object v2, Lw3/u;->a:Lw3/u;

    .line 15
    .line 16
    invoke-virtual {v2, p1}, Lw3/u;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    if-eqz p1, :cond_1

    .line 21
    .line 22
    return-object p1

    .line 23
    :cond_1
    if-eqz p2, :cond_2

    .line 24
    .line 25
    const/16 p1, 0x3b

    .line 26
    .line 27
    invoke-static {p2, p1, v1, v0, v1}, Lvc/q;->Z0(Ljava/lang/String;CLjava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    return-object p1

    .line 32
    :cond_2
    return-object v1
.end method
