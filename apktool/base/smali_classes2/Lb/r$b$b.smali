.class public final LLb/r$b$b;
.super LSb/i$b;
.source "SourceFile"

# interfaces
.implements LSb/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LLb/r$b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field private r:I

.field private s:LLb/r$b$c;

.field private t:LLb/r;

.field private u:I


# direct methods
.method private constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, LSb/i$b;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, LLb/r$b$c;->t:LLb/r$b$c;

    .line 5
    .line 6
    iput-object v0, p0, LLb/r$b$b;->s:LLb/r$b$c;

    .line 7
    .line 8
    invoke-static {}, LLb/r;->X()LLb/r;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iput-object v0, p0, LLb/r$b$b;->t:LLb/r;

    .line 13
    .line 14
    invoke-direct {p0}, LLb/r$b$b;->r()V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method static synthetic m()LLb/r$b$b;
    .locals 1

    .line 1
    invoke-static {}, LLb/r$b$b;->q()LLb/r$b$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private static q()LLb/r$b$b;
    .locals 1

    .line 1
    new-instance v0, LLb/r$b$b;

    .line 2
    .line 3
    invoke-direct {v0}, LLb/r$b$b;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method private r()V
    .locals 0

    .line 1
    return-void
.end method


# virtual methods
.method public bridge synthetic build()LSb/p;
    .locals 1

    .line 1
    invoke-virtual {p0}, LLb/r$b$b;->n()LLb/r$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LLb/r$b$b;->p()LLb/r$b$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic k(LSb/i;)LSb/i$b;
    .locals 0

    .line 1
    check-cast p1, LLb/r$b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LLb/r$b$b;->t(LLb/r$b;)LLb/r$b$b;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public n()LLb/r$b;
    .locals 2

    .line 1
    invoke-virtual {p0}, LLb/r$b$b;->o()LLb/r$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LLb/r$b;->d()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    return-object v0

    .line 12
    :cond_0
    invoke-static {v0}, LSb/a$a;->i(LSb/p;)LSb/v;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    throw v0
.end method

.method public o()LLb/r$b;
    .locals 5

    .line 1
    new-instance v0, LLb/r$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, LLb/r$b;-><init>(LSb/i$b;LLb/a;)V

    .line 5
    .line 6
    .line 7
    iget v1, p0, LLb/r$b$b;->r:I

    .line 8
    .line 9
    and-int/lit8 v2, v1, 0x1

    .line 10
    .line 11
    const/4 v3, 0x1

    .line 12
    if-ne v2, v3, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v3, 0x0

    .line 16
    :goto_0
    iget-object v2, p0, LLb/r$b$b;->s:LLb/r$b$c;

    .line 17
    .line 18
    invoke-static {v0, v2}, LLb/r$b;->q(LLb/r$b;LLb/r$b$c;)LLb/r$b$c;

    .line 19
    .line 20
    .line 21
    and-int/lit8 v2, v1, 0x2

    .line 22
    .line 23
    const/4 v4, 0x2

    .line 24
    if-ne v2, v4, :cond_1

    .line 25
    .line 26
    or-int/lit8 v3, v3, 0x2

    .line 27
    .line 28
    :cond_1
    iget-object v2, p0, LLb/r$b$b;->t:LLb/r;

    .line 29
    .line 30
    invoke-static {v0, v2}, LLb/r$b;->r(LLb/r$b;LLb/r;)LLb/r;

    .line 31
    .line 32
    .line 33
    const/4 v2, 0x4

    .line 34
    and-int/2addr v1, v2

    .line 35
    if-ne v1, v2, :cond_2

    .line 36
    .line 37
    or-int/lit8 v3, v3, 0x4

    .line 38
    .line 39
    :cond_2
    iget v1, p0, LLb/r$b$b;->u:I

    .line 40
    .line 41
    invoke-static {v0, v1}, LLb/r$b;->t(LLb/r$b;I)I

    .line 42
    .line 43
    .line 44
    invoke-static {v0, v3}, LLb/r$b;->u(LLb/r$b;I)I

    .line 45
    .line 46
    .line 47
    return-object v0
.end method

.method public p()LLb/r$b$b;
    .locals 2

    .line 1
    invoke-static {}, LLb/r$b$b;->q()LLb/r$b$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, LLb/r$b$b;->o()LLb/r$b;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0, v1}, LLb/r$b$b;->t(LLb/r$b;)LLb/r$b$b;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method public bridge synthetic s(LSb/e;LSb/g;)LSb/p$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LLb/r$b$b;->u(LSb/e;LSb/g;)LLb/r$b$b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public t(LLb/r$b;)LLb/r$b$b;
    .locals 1

    .line 1
    invoke-static {}, LLb/r$b;->w()LLb/r$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-ne p1, v0, :cond_0

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    invoke-virtual {p1}, LLb/r$b;->A()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    invoke-virtual {p1}, LLb/r$b;->x()LLb/r$b$c;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {p0, v0}, LLb/r$b$b;->w(LLb/r$b$c;)LLb/r$b$b;

    .line 19
    .line 20
    .line 21
    :cond_1
    invoke-virtual {p1}, LLb/r$b;->B()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_2

    .line 26
    .line 27
    invoke-virtual {p1}, LLb/r$b;->y()LLb/r;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {p0, v0}, LLb/r$b$b;->v(LLb/r;)LLb/r$b$b;

    .line 32
    .line 33
    .line 34
    :cond_2
    invoke-virtual {p1}, LLb/r$b;->C()Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-eqz v0, :cond_3

    .line 39
    .line 40
    invoke-virtual {p1}, LLb/r$b;->z()I

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    invoke-virtual {p0, v0}, LLb/r$b$b;->x(I)LLb/r$b$b;

    .line 45
    .line 46
    .line 47
    :cond_3
    invoke-virtual {p0}, LSb/i$b;->j()LSb/d;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-static {p1}, LLb/r$b;->v(LLb/r$b;)LSb/d;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    invoke-virtual {v0, p1}, LSb/d;->b(LSb/d;)LSb/d;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-virtual {p0, p1}, LSb/i$b;->l(LSb/d;)LSb/i$b;

    .line 60
    .line 61
    .line 62
    return-object p0
.end method

.method public u(LSb/e;LSb/g;)LLb/r$b$b;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    sget-object v1, LLb/r$b;->z:LSb/r;

    .line 3
    .line 4
    invoke-interface {v1, p1, p2}, LSb/r;->c(LSb/e;LSb/g;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    check-cast p1, LLb/r$b;
    :try_end_0
    .catch LSb/k; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0, p1}, LLb/r$b$b;->t(LLb/r$b;)LLb/r$b$b;

    .line 13
    .line 14
    .line 15
    :cond_0
    return-object p0

    .line 16
    :catchall_0
    move-exception p1

    .line 17
    goto :goto_0

    .line 18
    :catch_0
    move-exception p1

    .line 19
    :try_start_1
    invoke-virtual {p1}, LSb/k;->a()LSb/p;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    check-cast p2, LLb/r$b;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 24
    .line 25
    :try_start_2
    throw p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 26
    :catchall_1
    move-exception p1

    .line 27
    move-object v0, p2

    .line 28
    :goto_0
    if-eqz v0, :cond_1

    .line 29
    .line 30
    invoke-virtual {p0, v0}, LLb/r$b$b;->t(LLb/r$b;)LLb/r$b$b;

    .line 31
    .line 32
    .line 33
    :cond_1
    throw p1
.end method

.method public v(LLb/r;)LLb/r$b$b;
    .locals 3

    .line 1
    iget v0, p0, LLb/r$b$b;->r:I

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    and-int/2addr v0, v1

    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, LLb/r$b$b;->t:LLb/r;

    .line 8
    .line 9
    invoke-static {}, LLb/r;->X()LLb/r;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    if-eq v0, v2, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, LLb/r$b$b;->t:LLb/r;

    .line 16
    .line 17
    invoke-static {v0}, LLb/r;->y0(LLb/r;)LLb/r$c;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0, p1}, LLb/r$c;->B(LLb/r;)LLb/r$c;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p1}, LLb/r$c;->t()LLb/r;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    iput-object p1, p0, LLb/r$b$b;->t:LLb/r;

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    iput-object p1, p0, LLb/r$b$b;->t:LLb/r;

    .line 33
    .line 34
    :goto_0
    iget p1, p0, LLb/r$b$b;->r:I

    .line 35
    .line 36
    or-int/2addr p1, v1

    .line 37
    iput p1, p0, LLb/r$b$b;->r:I

    .line 38
    .line 39
    return-object p0
.end method

.method public w(LLb/r$b$c;)LLb/r$b$b;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget v0, p0, LLb/r$b$b;->r:I

    .line 5
    .line 6
    or-int/lit8 v0, v0, 0x1

    .line 7
    .line 8
    iput v0, p0, LLb/r$b$b;->r:I

    .line 9
    .line 10
    iput-object p1, p0, LLb/r$b$b;->s:LLb/r$b$c;

    .line 11
    .line 12
    return-object p0
.end method

.method public x(I)LLb/r$b$b;
    .locals 1

    .line 1
    iget v0, p0, LLb/r$b$b;->r:I

    .line 2
    .line 3
    or-int/lit8 v0, v0, 0x4

    .line 4
    .line 5
    iput v0, p0, LLb/r$b$b;->r:I

    .line 6
    .line 7
    iput p1, p0, LLb/r$b$b;->u:I

    .line 8
    .line 9
    return-object p0
.end method
