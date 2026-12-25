.class public final LLb/h$b;
.super LSb/i$c;
.source "SourceFile"

# interfaces
.implements LSb/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LLb/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field private t:I

.field private u:I


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LSb/i$c;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, LLb/h$b;->w()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method static synthetic q()LLb/h$b;
    .locals 1

    .line 1
    invoke-static {}, LLb/h$b;->v()LLb/h$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private static v()LLb/h$b;
    .locals 1

    .line 1
    new-instance v0, LLb/h$b;

    .line 2
    .line 3
    invoke-direct {v0}, LLb/h$b;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method private w()V
    .locals 0

    .line 1
    return-void
.end method


# virtual methods
.method public A(I)LLb/h$b;
    .locals 1

    .line 1
    iget v0, p0, LLb/h$b;->t:I

    .line 2
    .line 3
    or-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    iput v0, p0, LLb/h$b;->t:I

    .line 6
    .line 7
    iput p1, p0, LLb/h$b;->u:I

    .line 8
    .line 9
    return-object p0
.end method

.method public bridge synthetic build()LSb/p;
    .locals 1

    .line 1
    invoke-virtual {p0}, LLb/h$b;->r()LLb/h;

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
    invoke-virtual {p0}, LLb/h$b;->u()LLb/h$b;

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
    check-cast p1, LLb/h;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LLb/h$b;->x(LLb/h;)LLb/h$b;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public r()LLb/h;
    .locals 2

    .line 1
    invoke-virtual {p0}, LLb/h$b;->t()LLb/h;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LLb/h;->d()Z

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

.method public bridge synthetic s(LSb/e;LSb/g;)LSb/p$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LLb/h$b;->y(LSb/e;LSb/g;)LLb/h$b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public t()LLb/h;
    .locals 3

    .line 1
    new-instance v0, LLb/h;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, LLb/h;-><init>(LSb/i$c;LLb/a;)V

    .line 5
    .line 6
    .line 7
    iget v1, p0, LLb/h$b;->t:I

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    and-int/2addr v1, v2

    .line 11
    if-ne v1, v2, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v2, 0x0

    .line 15
    :goto_0
    iget v1, p0, LLb/h$b;->u:I

    .line 16
    .line 17
    invoke-static {v0, v1}, LLb/h;->A(LLb/h;I)I

    .line 18
    .line 19
    .line 20
    invoke-static {v0, v2}, LLb/h;->B(LLb/h;I)I

    .line 21
    .line 22
    .line 23
    return-object v0
.end method

.method public u()LLb/h$b;
    .locals 2

    .line 1
    invoke-static {}, LLb/h$b;->v()LLb/h$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, LLb/h$b;->t()LLb/h;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0, v1}, LLb/h$b;->x(LLb/h;)LLb/h$b;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method public x(LLb/h;)LLb/h$b;
    .locals 1

    .line 1
    invoke-static {}, LLb/h;->D()LLb/h;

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
    invoke-virtual {p1}, LLb/h;->G()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    invoke-virtual {p1}, LLb/h;->F()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    invoke-virtual {p0, v0}, LLb/h$b;->A(I)LLb/h$b;

    .line 19
    .line 20
    .line 21
    :cond_1
    invoke-virtual {p0, p1}, LSb/i$c;->p(LSb/i$d;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0}, LSb/i$b;->j()LSb/d;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-static {p1}, LLb/h;->C(LLb/h;)LSb/d;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {v0, p1}, LSb/d;->b(LSb/d;)LSb/d;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-virtual {p0, p1}, LSb/i$b;->l(LSb/d;)LSb/i$b;

    .line 37
    .line 38
    .line 39
    return-object p0
.end method

.method public y(LSb/e;LSb/g;)LLb/h$b;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    sget-object v1, LLb/h;->y:LSb/r;

    .line 3
    .line 4
    invoke-interface {v1, p1, p2}, LSb/r;->c(LSb/e;LSb/g;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    check-cast p1, LLb/h;
    :try_end_0
    .catch LSb/k; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0, p1}, LLb/h$b;->x(LLb/h;)LLb/h$b;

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
    check-cast p2, LLb/h;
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
    invoke-virtual {p0, v0}, LLb/h$b;->x(LLb/h;)LLb/h$b;

    .line 31
    .line 32
    .line 33
    :cond_1
    throw p1
.end method
