.class public final LLb/d$b;
.super LSb/i$b;
.source "SourceFile"

# interfaces
.implements LSb/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LLb/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field private r:I

.field private s:I

.field private t:LSb/d;


# direct methods
.method private constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, LSb/i$b;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, LSb/d;->q:LSb/d;

    .line 5
    .line 6
    iput-object v0, p0, LLb/d$b;->t:LSb/d;

    .line 7
    .line 8
    invoke-direct {p0}, LLb/d$b;->r()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method static synthetic m()LLb/d$b;
    .locals 1

    .line 1
    invoke-static {}, LLb/d$b;->q()LLb/d$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private static q()LLb/d$b;
    .locals 1

    .line 1
    new-instance v0, LLb/d$b;

    .line 2
    .line 3
    invoke-direct {v0}, LLb/d$b;-><init>()V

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
    invoke-virtual {p0}, LLb/d$b;->n()LLb/d;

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
    invoke-virtual {p0}, LLb/d$b;->p()LLb/d$b;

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
    check-cast p1, LLb/d;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LLb/d$b;->t(LLb/d;)LLb/d$b;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public n()LLb/d;
    .locals 2

    .line 1
    invoke-virtual {p0}, LLb/d$b;->o()LLb/d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LLb/d;->d()Z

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

.method public o()LLb/d;
    .locals 4

    .line 1
    new-instance v0, LLb/d;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, LLb/d;-><init>(LSb/i$b;LLb/a;)V

    .line 5
    .line 6
    .line 7
    iget v1, p0, LLb/d$b;->r:I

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
    iget v2, p0, LLb/d$b;->s:I

    .line 17
    .line 18
    invoke-static {v0, v2}, LLb/d;->q(LLb/d;I)I

    .line 19
    .line 20
    .line 21
    const/4 v2, 0x2

    .line 22
    and-int/2addr v1, v2

    .line 23
    if-ne v1, v2, :cond_1

    .line 24
    .line 25
    or-int/lit8 v3, v3, 0x2

    .line 26
    .line 27
    :cond_1
    iget-object v1, p0, LLb/d$b;->t:LSb/d;

    .line 28
    .line 29
    invoke-static {v0, v1}, LLb/d;->r(LLb/d;LSb/d;)LSb/d;

    .line 30
    .line 31
    .line 32
    invoke-static {v0, v3}, LLb/d;->t(LLb/d;I)I

    .line 33
    .line 34
    .line 35
    return-object v0
.end method

.method public p()LLb/d$b;
    .locals 2

    .line 1
    invoke-static {}, LLb/d$b;->q()LLb/d$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, LLb/d$b;->o()LLb/d;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0, v1}, LLb/d$b;->t(LLb/d;)LLb/d$b;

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
    invoke-virtual {p0, p1, p2}, LLb/d$b;->u(LSb/e;LSb/g;)LLb/d$b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public t(LLb/d;)LLb/d$b;
    .locals 1

    .line 1
    invoke-static {}, LLb/d;->w()LLb/d;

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
    invoke-virtual {p1}, LLb/d;->z()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    invoke-virtual {p1}, LLb/d;->x()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    invoke-virtual {p0, v0}, LLb/d$b;->w(I)LLb/d$b;

    .line 19
    .line 20
    .line 21
    :cond_1
    invoke-virtual {p1}, LLb/d;->y()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_2

    .line 26
    .line 27
    invoke-virtual {p1}, LLb/d;->v()LSb/d;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {p0, v0}, LLb/d$b;->v(LSb/d;)LLb/d$b;

    .line 32
    .line 33
    .line 34
    :cond_2
    invoke-virtual {p0}, LSb/i$b;->j()LSb/d;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-static {p1}, LLb/d;->u(LLb/d;)LSb/d;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-virtual {v0, p1}, LSb/d;->b(LSb/d;)LSb/d;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-virtual {p0, p1}, LSb/i$b;->l(LSb/d;)LSb/i$b;

    .line 47
    .line 48
    .line 49
    return-object p0
.end method

.method public u(LSb/e;LSb/g;)LLb/d$b;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    sget-object v1, LLb/d;->y:LSb/r;

    .line 3
    .line 4
    invoke-interface {v1, p1, p2}, LSb/r;->c(LSb/e;LSb/g;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    check-cast p1, LLb/d;
    :try_end_0
    .catch LSb/k; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0, p1}, LLb/d$b;->t(LLb/d;)LLb/d$b;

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
    check-cast p2, LLb/d;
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
    invoke-virtual {p0, v0}, LLb/d$b;->t(LLb/d;)LLb/d$b;

    .line 31
    .line 32
    .line 33
    :cond_1
    throw p1
.end method

.method public v(LSb/d;)LLb/d$b;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget v0, p0, LLb/d$b;->r:I

    .line 5
    .line 6
    or-int/lit8 v0, v0, 0x2

    .line 7
    .line 8
    iput v0, p0, LLb/d$b;->r:I

    .line 9
    .line 10
    iput-object p1, p0, LLb/d$b;->t:LSb/d;

    .line 11
    .line 12
    return-object p0
.end method

.method public w(I)LLb/d$b;
    .locals 1

    .line 1
    iget v0, p0, LLb/d$b;->r:I

    .line 2
    .line 3
    or-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    iput v0, p0, LLb/d$b;->r:I

    .line 6
    .line 7
    iput p1, p0, LLb/d$b;->s:I

    .line 8
    .line 9
    return-object p0
.end method
