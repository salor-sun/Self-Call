.class public final Lgc/m;
.super Lub/a;
.source "SourceFile"

# interfaces
.implements Lrb/m;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lgc/m$a;,
        Lgc/m$b;,
        Lgc/m$c;
    }
.end annotation


# instance fields
.field private final A:Lrb/u;

.field private final B:Lrb/f;

.field private final C:Lec/p;

.field private final D:Z

.field private final E:Lbc/l;

.field private final F:Lgc/m$b;

.field private final G:Lrb/f0;

.field private final H:Lgc/m$c;

.field private final I:Lrb/m;

.field private final J:Lhc/j;

.field private final K:Lhc/i;

.field private final L:Lhc/j;

.field private final M:Lhc/i;

.field private final N:Lhc/j;

.field private final O:Lec/N$a;

.field private final P:Lsb/h;

.field private final v:LLb/c;

.field private final w:LNb/a;

.field private final x:Lrb/h0;

.field private final y:LQb/b;

.field private final z:Lrb/E;


# direct methods
.method public constructor <init>(Lec/p;LLb/c;LNb/d;LNb/a;Lrb/h0;)V
    .locals 9

    const-string v0, "outerContext"

    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "classProto"

    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "nameResolver"

    invoke-static {p3, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "metadataVersion"

    invoke-static {p4, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "sourceElement"

    invoke-static {p5, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p1}, Lec/p;->h()Lhc/n;

    move-result-object v0

    .line 2
    invoke-virtual {p2}, LLb/c;->I0()I

    move-result v1

    invoke-static {p3, v1}, Lec/L;->a(LNb/d;I)LQb/b;

    move-result-object v1

    invoke-virtual {v1}, LQb/b;->h()LQb/f;

    move-result-object v1

    .line 3
    invoke-direct {p0, v0, v1}, Lub/a;-><init>(Lhc/n;LQb/f;)V

    .line 4
    iput-object p2, p0, Lgc/m;->v:LLb/c;

    .line 5
    iput-object p4, p0, Lgc/m;->w:LNb/a;

    .line 6
    iput-object p5, p0, Lgc/m;->x:Lrb/h0;

    .line 7
    invoke-virtual {p2}, LLb/c;->I0()I

    move-result v0

    invoke-static {p3, v0}, Lec/L;->a(LNb/d;I)LQb/b;

    move-result-object v0

    iput-object v0, p0, Lgc/m;->y:LQb/b;

    .line 8
    sget-object v0, Lec/O;->a:Lec/O;

    sget-object v1, LNb/b;->e:LNb/b$d;

    invoke-virtual {p2}, LLb/c;->H0()I

    move-result v2

    invoke-virtual {v1, v2}, LNb/b$d;->d(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LLb/l;

    invoke-virtual {v0, v1}, Lec/O;->b(LLb/l;)Lrb/E;

    move-result-object v1

    iput-object v1, p0, Lgc/m;->z:Lrb/E;

    .line 9
    sget-object v1, LNb/b;->d:LNb/b$d;

    invoke-virtual {p2}, LLb/c;->H0()I

    move-result v2

    invoke-virtual {v1, v2}, LNb/b$d;->d(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LLb/y;

    invoke-static {v0, v1}, Lec/P;->a(Lec/O;LLb/y;)Lrb/u;

    move-result-object v1

    iput-object v1, p0, Lgc/m;->A:Lrb/u;

    .line 10
    sget-object v1, LNb/b;->f:LNb/b$d;

    invoke-virtual {p2}, LLb/c;->H0()I

    move-result v2

    invoke-virtual {v1, v2}, LNb/b$d;->d(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LLb/c$c;

    invoke-virtual {v0, v1}, Lec/O;->a(LLb/c$c;)Lrb/f;

    move-result-object v0

    iput-object v0, p0, Lgc/m;->B:Lrb/f;

    .line 11
    invoke-virtual {p2}, LLb/c;->k1()Ljava/util/List;

    move-result-object v3

    const-string v1, "getTypeParameterList(...)"

    invoke-static {v3, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v5, LNb/h;

    invoke-virtual {p2}, LLb/c;->l1()LLb/u;

    move-result-object v1

    const-string v2, "getTypeTable(...)"

    invoke-static {v1, v2}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v5, v1}, LNb/h;-><init>(LLb/u;)V

    .line 12
    sget-object v1, LNb/i;->b:LNb/i$a;

    invoke-virtual {p2}, LLb/c;->n1()LLb/x;

    move-result-object v2

    const-string v4, "getVersionRequirementTable(...)"

    invoke-static {v2, v4}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v1, v2}, LNb/i$a;->a(LLb/x;)LNb/i;

    move-result-object v6

    move-object v2, p0

    move-object v1, p1

    move-object v4, p3

    move-object v7, p4

    .line 13
    invoke-virtual/range {v1 .. v7}, Lec/p;->a(Lrb/m;Ljava/util/List;LNb/d;LNb/h;LNb/i;LNb/a;)Lec/p;

    move-result-object p1

    iput-object p1, v2, Lgc/m;->C:Lec/p;

    .line 14
    sget-object p3, LNb/b;->m:LNb/b$b;

    invoke-virtual {p2}, LLb/c;->H0()I

    move-result p4

    invoke-virtual {p3, p4}, LNb/b$b;->f(I)Ljava/lang/Boolean;

    move-result-object p3

    const-string p4, "get(...)"

    invoke-static {p3, p4}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p3

    iput-boolean p3, v2, Lgc/m;->D:Z

    .line 15
    sget-object p4, Lrb/f;->t:Lrb/f;

    if-ne v0, p4, :cond_2

    if-nez p3, :cond_1

    .line 16
    invoke-virtual {p1}, Lec/p;->c()Lec/n;

    move-result-object p3

    invoke-virtual {p3}, Lec/n;->i()Lec/v;

    move-result-object p3

    invoke-interface {p3}, Lec/v;->a()Ljava/lang/Boolean;

    move-result-object p3

    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {p3, v3}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p3

    if-eqz p3, :cond_0

    goto :goto_0

    :cond_0
    const/4 p3, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 p3, 0x1

    .line 17
    :goto_1
    new-instance v3, Lbc/q;

    invoke-virtual {p1}, Lec/p;->h()Lhc/n;

    move-result-object v4

    invoke-direct {v3, v4, p0, p3}, Lbc/q;-><init>(Lhc/n;Lrb/e;Z)V

    goto :goto_2

    .line 18
    :cond_2
    sget-object v3, Lbc/k$b;->b:Lbc/k$b;

    .line 19
    :goto_2
    iput-object v3, v2, Lgc/m;->E:Lbc/l;

    .line 20
    new-instance p3, Lgc/m$b;

    invoke-direct {p3, p0}, Lgc/m$b;-><init>(Lgc/m;)V

    iput-object p3, v2, Lgc/m;->F:Lgc/m$b;

    .line 21
    sget-object p3, Lrb/f0;->e:Lrb/f0$a;

    .line 22
    invoke-virtual {p1}, Lec/p;->h()Lhc/n;

    move-result-object v3

    .line 23
    invoke-virtual {p1}, Lec/p;->c()Lec/n;

    move-result-object v4

    invoke-virtual {v4}, Lec/n;->n()Ljc/p;

    move-result-object v4

    invoke-interface {v4}, Ljc/p;->d()Ljc/g;

    move-result-object v4

    .line 24
    new-instance v5, Lgc/m$f;

    invoke-direct {v5, p0}, Lgc/m$f;-><init>(Ljava/lang/Object;)V

    .line 25
    invoke-virtual {p3, p0, v3, v4, v5}, Lrb/f0$a;->a(Lrb/e;Lhc/n;Ljc/g;Lkotlin/jvm/functions/Function1;)Lrb/f0;

    move-result-object p3

    iput-object p3, v2, Lgc/m;->G:Lrb/f0;

    const/4 p3, 0x0

    if-ne v0, p4, :cond_3

    .line 26
    new-instance p4, Lgc/m$c;

    invoke-direct {p4, p0}, Lgc/m$c;-><init>(Lgc/m;)V

    goto :goto_3

    :cond_3
    move-object p4, p3

    :goto_3
    iput-object p4, v2, Lgc/m;->H:Lgc/m$c;

    .line 27
    invoke-virtual {v1}, Lec/p;->e()Lrb/m;

    move-result-object p4

    iput-object p4, v2, Lgc/m;->I:Lrb/m;

    .line 28
    invoke-virtual {p1}, Lec/p;->h()Lhc/n;

    move-result-object v0

    new-instance v1, Lgc/d;

    invoke-direct {v1, p0}, Lgc/d;-><init>(Lgc/m;)V

    invoke-interface {v0, v1}, Lhc/n;->h(Lab/a;)Lhc/j;

    move-result-object v0

    iput-object v0, v2, Lgc/m;->J:Lhc/j;

    .line 29
    invoke-virtual {p1}, Lec/p;->h()Lhc/n;

    move-result-object v0

    new-instance v1, Lgc/e;

    invoke-direct {v1, p0}, Lgc/e;-><init>(Lgc/m;)V

    invoke-interface {v0, v1}, Lhc/n;->c(Lab/a;)Lhc/i;

    move-result-object v0

    iput-object v0, v2, Lgc/m;->K:Lhc/i;

    .line 30
    invoke-virtual {p1}, Lec/p;->h()Lhc/n;

    move-result-object v0

    new-instance v1, Lgc/f;

    invoke-direct {v1, p0}, Lgc/f;-><init>(Lgc/m;)V

    invoke-interface {v0, v1}, Lhc/n;->h(Lab/a;)Lhc/j;

    move-result-object v0

    iput-object v0, v2, Lgc/m;->L:Lhc/j;

    .line 31
    invoke-virtual {p1}, Lec/p;->h()Lhc/n;

    move-result-object v0

    new-instance v1, Lgc/g;

    invoke-direct {v1, p0}, Lgc/g;-><init>(Lgc/m;)V

    invoke-interface {v0, v1}, Lhc/n;->c(Lab/a;)Lhc/i;

    move-result-object v0

    iput-object v0, v2, Lgc/m;->M:Lhc/i;

    .line 32
    invoke-virtual {p1}, Lec/p;->h()Lhc/n;

    move-result-object v0

    new-instance v1, Lgc/h;

    invoke-direct {v1, p0}, Lgc/h;-><init>(Lgc/m;)V

    invoke-interface {v0, v1}, Lhc/n;->h(Lab/a;)Lhc/j;

    move-result-object v0

    iput-object v0, v2, Lgc/m;->N:Lhc/j;

    .line 33
    new-instance v3, Lec/N$a;

    .line 34
    invoke-virtual {p1}, Lec/p;->g()LNb/d;

    move-result-object v5

    invoke-virtual {p1}, Lec/p;->j()LNb/h;

    move-result-object v6

    .line 35
    instance-of v0, p4, Lgc/m;

    if-eqz v0, :cond_4

    check-cast p4, Lgc/m;

    goto :goto_4

    :cond_4
    move-object p4, p3

    :goto_4
    if-eqz p4, :cond_5

    iget-object p3, p4, Lgc/m;->O:Lec/N$a;

    :cond_5
    move-object v4, p2

    move-object v8, p3

    move-object v7, p5

    .line 36
    invoke-direct/range {v3 .. v8}, Lec/N$a;-><init>(LLb/c;LNb/d;LNb/h;Lrb/h0;Lec/N$a;)V

    iput-object v3, v2, Lgc/m;->O:Lec/N$a;

    .line 37
    sget-object p2, LNb/b;->c:LNb/b$b;

    invoke-virtual {v4}, LLb/c;->H0()I

    move-result p3

    invoke-virtual {p2, p3}, LNb/b$b;->f(I)Ljava/lang/Boolean;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    if-nez p2, :cond_6

    .line 38
    sget-object p1, Lsb/h;->m:Lsb/h$a;

    invoke-virtual {p1}, Lsb/h$a;->b()Lsb/h;

    move-result-object p1

    goto :goto_5

    .line 39
    :cond_6
    new-instance p2, Lgc/T;

    invoke-virtual {p1}, Lec/p;->h()Lhc/n;

    move-result-object p1

    new-instance p3, Lgc/i;

    invoke-direct {p3, p0}, Lgc/i;-><init>(Lgc/m;)V

    invoke-direct {p2, p1, p3}, Lgc/T;-><init>(Lhc/n;Lab/a;)V

    move-object p1, p2

    .line 40
    :goto_5
    iput-object p1, v2, Lgc/m;->P:Lsb/h;

    return-void
.end method

.method public static final synthetic R0(Lgc/m;)LQb/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lgc/m;->y:LQb/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic S0(Lgc/m;)Lgc/m$c;
    .locals 0

    .line 1
    iget-object p0, p0, Lgc/m;->H:Lgc/m$c;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic T0(Lgc/m;)Lgc/m$b;
    .locals 0

    .line 1
    iget-object p0, p0, Lgc/m;->F:Lgc/m$b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic U0(Lgc/m;LQb/f;)Lic/d0;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lgc/m;->q1(LQb/f;)Lic/d0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method static synthetic V0(Lgc/m;)Lrb/d;
    .locals 0

    .line 1
    invoke-static {p0}, Lgc/m;->s1(Lgc/m;)Lrb/d;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method static synthetic W0(Lgc/m;)Ljava/util/Collection;
    .locals 0

    .line 1
    invoke-static {p0}, Lgc/m;->j1(Lgc/m;)Ljava/util/Collection;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method static synthetic X0(Lgc/m;)Lrb/e;
    .locals 0

    .line 1
    invoke-static {p0}, Lgc/m;->c1(Lgc/m;)Lrb/e;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method static synthetic Y0(Lgc/m;)Ljava/util/Collection;
    .locals 0

    .line 1
    invoke-static {p0}, Lgc/m;->t1(Lgc/m;)Ljava/util/Collection;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method static synthetic Z0(Lgc/m;)Lrb/r0;
    .locals 0

    .line 1
    invoke-static {p0}, Lgc/m;->u1(Lgc/m;)Lrb/r0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method static synthetic a1(Lgc/m;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-static {p0}, Lgc/m;->b1(Lgc/m;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final b1(Lgc/m;)Ljava/util/List;
    .locals 1

    .line 1
    iget-object v0, p0, Lgc/m;->C:Lec/p;

    .line 2
    .line 3
    invoke-virtual {v0}, Lec/p;->c()Lec/n;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lec/n;->d()Lec/e;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object p0, p0, Lgc/m;->O:Lec/N$a;

    .line 12
    .line 13
    invoke-interface {v0, p0}, Lec/h;->j(Lec/N$a;)Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-static {p0}, LNa/u;->U0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method

.method private static final c1(Lgc/m;)Lrb/e;
    .locals 0

    .line 1
    invoke-direct {p0}, Lgc/m;->d1()Lrb/e;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final d1()Lrb/e;
    .locals 4

    .line 1
    iget-object v0, p0, Lgc/m;->v:LLb/c;

    .line 2
    .line 3
    invoke-virtual {v0}, LLb/c;->o1()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    return-object v1

    .line 11
    :cond_0
    iget-object v0, p0, Lgc/m;->C:Lec/p;

    .line 12
    .line 13
    invoke-virtual {v0}, Lec/p;->g()LNb/d;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object v2, p0, Lgc/m;->v:LLb/c;

    .line 18
    .line 19
    invoke-virtual {v2}, LLb/c;->s0()I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    invoke-static {v0, v2}, Lec/L;->b(LNb/d;I)LQb/f;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-direct {p0}, Lgc/m;->m1()Lgc/m$a;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    sget-object v3, Lzb/d;->H:Lzb/d;

    .line 32
    .line 33
    invoke-virtual {v2, v0, v3}, Lgc/m$a;->f(LQb/f;Lzb/b;)Lrb/h;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    instance-of v2, v0, Lrb/e;

    .line 38
    .line 39
    if-eqz v2, :cond_1

    .line 40
    .line 41
    check-cast v0, Lrb/e;

    .line 42
    .line 43
    return-object v0

    .line 44
    :cond_1
    return-object v1
.end method

.method private final e1()Ljava/util/Collection;
    .locals 2

    .line 1
    invoke-direct {p0}, Lgc/m;->g1()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Lgc/m;->J()Lrb/d;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-static {v1}, LNa/u;->p(Ljava/lang/Object;)Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-static {v0, v1}, LNa/u;->F0(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object v1, p0, Lgc/m;->C:Lec/p;

    .line 18
    .line 19
    invoke-virtual {v1}, Lec/p;->c()Lec/n;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v1}, Lec/n;->c()Ltb/a;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-interface {v1, p0}, Ltb/a;->e(Lrb/e;)Ljava/util/Collection;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    check-cast v1, Ljava/lang/Iterable;

    .line 32
    .line 33
    invoke-static {v0, v1}, LNa/u;->F0(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    return-object v0
.end method

.method private final f1()Lrb/d;
    .locals 5

    .line 1
    iget-object v0, p0, Lgc/m;->B:Lrb/f;

    .line 2
    .line 3
    invoke-virtual {v0}, Lrb/f;->f()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    sget-object v0, Lrb/h0;->a:Lrb/h0;

    .line 10
    .line 11
    invoke-static {p0, v0}, LUb/h;->l(Lrb/e;Lrb/h0;)Lub/i;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {p0}, Lub/a;->r()Lic/d0;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v0, v1}, Lub/s;->n1(Lic/S;)V

    .line 20
    .line 21
    .line 22
    return-object v0

    .line 23
    :cond_0
    iget-object v0, p0, Lgc/m;->v:LLb/c;

    .line 24
    .line 25
    invoke-virtual {v0}, LLb/c;->x0()Ljava/util/List;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const-string v1, "getConstructorList(...)"

    .line 30
    .line 31
    invoke-static {v0, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    const/4 v2, 0x0

    .line 43
    if-eqz v1, :cond_2

    .line 44
    .line 45
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    move-object v3, v1

    .line 50
    check-cast v3, LLb/e;

    .line 51
    .line 52
    sget-object v4, LNb/b;->n:LNb/b$b;

    .line 53
    .line 54
    invoke-virtual {v3}, LLb/e;->N()I

    .line 55
    .line 56
    .line 57
    move-result v3

    .line 58
    invoke-virtual {v4, v3}, LNb/b$b;->f(I)Ljava/lang/Boolean;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 63
    .line 64
    .line 65
    move-result v3

    .line 66
    if-nez v3, :cond_1

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_2
    move-object v1, v2

    .line 70
    :goto_0
    check-cast v1, LLb/e;

    .line 71
    .line 72
    if-eqz v1, :cond_3

    .line 73
    .line 74
    iget-object v0, p0, Lgc/m;->C:Lec/p;

    .line 75
    .line 76
    invoke-virtual {v0}, Lec/p;->f()Lec/K;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    const/4 v2, 0x1

    .line 81
    invoke-virtual {v0, v1, v2}, Lec/K;->r(LLb/e;Z)Lrb/d;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    return-object v0

    .line 86
    :cond_3
    return-object v2
.end method

.method private final g1()Ljava/util/List;
    .locals 5

    .line 1
    iget-object v0, p0, Lgc/m;->v:LLb/c;

    .line 2
    .line 3
    invoke-virtual {v0}, LLb/c;->x0()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "getConstructorList(...)"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    new-instance v1, Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 15
    .line 16
    .line 17
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    if-eqz v2, :cond_1

    .line 26
    .line 27
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    move-object v3, v2

    .line 32
    check-cast v3, LLb/e;

    .line 33
    .line 34
    sget-object v4, LNb/b;->n:LNb/b$b;

    .line 35
    .line 36
    invoke-virtual {v3}, LLb/e;->N()I

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    invoke-virtual {v4, v3}, LNb/b$b;->f(I)Ljava/lang/Boolean;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    const-string v4, "get(...)"

    .line 45
    .line 46
    invoke-static {v3, v4}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    if-eqz v3, :cond_0

    .line 54
    .line 55
    invoke-interface {v1, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_1
    new-instance v0, Ljava/util/ArrayList;

    .line 60
    .line 61
    const/16 v2, 0xa

    .line 62
    .line 63
    invoke-static {v1, v2}, LNa/u;->w(Ljava/lang/Iterable;I)I

    .line 64
    .line 65
    .line 66
    move-result v2

    .line 67
    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 68
    .line 69
    .line 70
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 75
    .line 76
    .line 77
    move-result v2

    .line 78
    if-eqz v2, :cond_2

    .line 79
    .line 80
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    check-cast v2, LLb/e;

    .line 85
    .line 86
    iget-object v3, p0, Lgc/m;->C:Lec/p;

    .line 87
    .line 88
    invoke-virtual {v3}, Lec/p;->f()Lec/K;

    .line 89
    .line 90
    .line 91
    move-result-object v3

    .line 92
    invoke-static {v2}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    const/4 v4, 0x0

    .line 96
    invoke-virtual {v3, v2, v4}, Lec/K;->r(LLb/e;Z)Lrb/d;

    .line 97
    .line 98
    .line 99
    move-result-object v2

    .line 100
    invoke-interface {v0, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    goto :goto_1

    .line 104
    :cond_2
    return-object v0
.end method

.method private final h1()Ljava/util/Collection;
    .locals 5

    .line 1
    iget-object v0, p0, Lgc/m;->z:Lrb/E;

    .line 2
    .line 3
    sget-object v1, Lrb/E;->s:Lrb/E;

    .line 4
    .line 5
    if-eq v0, v1, :cond_0

    .line 6
    .line 7
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0

    .line 12
    :cond_0
    iget-object v0, p0, Lgc/m;->v:LLb/c;

    .line 13
    .line 14
    invoke-virtual {v0}, LLb/c;->a1()Ljava/util/List;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-static {v0}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-nez v1, :cond_3

    .line 26
    .line 27
    new-instance v1, Ljava/util/ArrayList;

    .line 28
    .line 29
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 30
    .line 31
    .line 32
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    :cond_1
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    if-eqz v2, :cond_2

    .line 41
    .line 42
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    check-cast v2, Ljava/lang/Integer;

    .line 47
    .line 48
    iget-object v3, p0, Lgc/m;->C:Lec/p;

    .line 49
    .line 50
    invoke-virtual {v3}, Lec/p;->c()Lec/n;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    iget-object v4, p0, Lgc/m;->C:Lec/p;

    .line 55
    .line 56
    invoke-virtual {v4}, Lec/p;->g()LNb/d;

    .line 57
    .line 58
    .line 59
    move-result-object v4

    .line 60
    invoke-static {v2}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 64
    .line 65
    .line 66
    move-result v2

    .line 67
    invoke-static {v4, v2}, Lec/L;->a(LNb/d;I)LQb/b;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    invoke-virtual {v3, v2}, Lec/n;->b(LQb/b;)Lrb/e;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    if-eqz v2, :cond_1

    .line 76
    .line 77
    invoke-interface {v1, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_2
    return-object v1

    .line 82
    :cond_3
    sget-object v0, LUb/a;->a:LUb/a;

    .line 83
    .line 84
    const/4 v1, 0x0

    .line 85
    invoke-virtual {v0, p0, v1}, LUb/a;->a(Lrb/e;Z)Ljava/util/Collection;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    return-object v0
.end method

.method private final i1()Lrb/r0;
    .locals 6

    .line 1
    invoke-virtual {p0}, Lgc/m;->z()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Lgc/m;->x()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    return-object v1

    .line 15
    :cond_0
    iget-object v0, p0, Lgc/m;->v:LLb/c;

    .line 16
    .line 17
    iget-object v2, p0, Lgc/m;->C:Lec/p;

    .line 18
    .line 19
    invoke-virtual {v2}, Lec/p;->g()LNb/d;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    iget-object v3, p0, Lgc/m;->C:Lec/p;

    .line 24
    .line 25
    invoke-virtual {v3}, Lec/p;->j()LNb/h;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    new-instance v4, Lgc/m$d;

    .line 30
    .line 31
    iget-object v5, p0, Lgc/m;->C:Lec/p;

    .line 32
    .line 33
    invoke-virtual {v5}, Lec/p;->i()Lec/X;

    .line 34
    .line 35
    .line 36
    move-result-object v5

    .line 37
    invoke-direct {v4, v5}, Lgc/m$d;-><init>(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    new-instance v5, Lgc/m$e;

    .line 41
    .line 42
    invoke-direct {v5, p0}, Lgc/m$e;-><init>(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    invoke-static {v0, v2, v3, v4, v5}, Lec/Z;->b(LLb/c;LNb/d;LNb/h;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lrb/r0;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    if-eqz v0, :cond_1

    .line 50
    .line 51
    return-object v0

    .line 52
    :cond_1
    iget-object v0, p0, Lgc/m;->w:LNb/a;

    .line 53
    .line 54
    const/4 v2, 0x5

    .line 55
    const/4 v3, 0x1

    .line 56
    invoke-virtual {v0, v3, v2, v3}, LNb/a;->c(III)Z

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    if-nez v0, :cond_4

    .line 61
    .line 62
    invoke-virtual {p0}, Lgc/m;->J()Lrb/d;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    if-eqz v0, :cond_3

    .line 67
    .line 68
    invoke-interface {v0}, Lrb/a;->k()Ljava/util/List;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    const-string v1, "getValueParameters(...)"

    .line 73
    .line 74
    invoke-static {v0, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    invoke-static {v0}, LNa/u;->j0(Ljava/util/List;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    check-cast v0, Lrb/t0;

    .line 82
    .line 83
    invoke-interface {v0}, Lrb/J;->getName()LQb/f;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    const-string v1, "getName(...)"

    .line 88
    .line 89
    invoke-static {v0, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    invoke-direct {p0, v0}, Lgc/m;->q1(LQb/f;)Lic/d0;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    if-eqz v1, :cond_2

    .line 97
    .line 98
    new-instance v2, Lrb/A;

    .line 99
    .line 100
    invoke-direct {v2, v0, v1}, Lrb/A;-><init>(LQb/f;Lmc/j;)V

    .line 101
    .line 102
    .line 103
    return-object v2

    .line 104
    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 105
    .line 106
    new-instance v1, Ljava/lang/StringBuilder;

    .line 107
    .line 108
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 109
    .line 110
    .line 111
    const-string v2, "Value class has no underlying property: "

    .line 112
    .line 113
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 117
    .line 118
    .line 119
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v1

    .line 123
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    throw v0

    .line 131
    :cond_3
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 132
    .line 133
    new-instance v1, Ljava/lang/StringBuilder;

    .line 134
    .line 135
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 136
    .line 137
    .line 138
    const-string v2, "Inline class has no primary constructor: "

    .line 139
    .line 140
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 144
    .line 145
    .line 146
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v1

    .line 150
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v1

    .line 154
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 155
    .line 156
    .line 157
    throw v0

    .line 158
    :cond_4
    return-object v1
.end method

.method private static final j1(Lgc/m;)Ljava/util/Collection;
    .locals 0

    .line 1
    invoke-direct {p0}, Lgc/m;->e1()Ljava/util/Collection;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final m1()Lgc/m$a;
    .locals 2

    .line 1
    iget-object v0, p0, Lgc/m;->G:Lrb/f0;

    .line 2
    .line 3
    iget-object v1, p0, Lgc/m;->C:Lec/p;

    .line 4
    .line 5
    invoke-virtual {v1}, Lec/p;->c()Lec/n;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, Lec/n;->n()Ljc/p;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-interface {v1}, Ljc/p;->d()Ljc/g;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, Lrb/f0;->c(Ljc/g;)Lbc/k;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Lgc/m$a;

    .line 22
    .line 23
    return-object v0
.end method

.method private final q1(LQb/f;)Lic/d0;
    .locals 5

    .line 1
    invoke-direct {p0}, Lgc/m;->m1()Lgc/m$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lzb/d;->H:Lzb/d;

    .line 6
    .line 7
    invoke-virtual {v0, p1, v1}, Lgc/m$a;->c(LQb/f;Lzb/b;)Ljava/util/Collection;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Ljava/lang/Iterable;

    .line 12
    .line 13
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    const/4 v0, 0x0

    .line 18
    const/4 v1, 0x0

    .line 19
    move-object v2, v0

    .line 20
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    if-eqz v3, :cond_2

    .line 25
    .line 26
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    move-object v4, v3

    .line 31
    check-cast v4, Lrb/Z;

    .line 32
    .line 33
    invoke-interface {v4}, Lrb/a;->T()Lrb/c0;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    if-nez v4, :cond_0

    .line 38
    .line 39
    if-eqz v1, :cond_1

    .line 40
    .line 41
    :goto_1
    move-object v2, v0

    .line 42
    goto :goto_2

    .line 43
    :cond_1
    const/4 v1, 0x1

    .line 44
    move-object v2, v3

    .line 45
    goto :goto_0

    .line 46
    :cond_2
    if-nez v1, :cond_3

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_3
    :goto_2
    check-cast v2, Lrb/Z;

    .line 50
    .line 51
    if-eqz v2, :cond_4

    .line 52
    .line 53
    invoke-interface {v2}, Lrb/s0;->getType()Lic/S;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    :cond_4
    check-cast v0, Lic/d0;

    .line 58
    .line 59
    return-object v0
.end method

.method private static final s1(Lgc/m;)Lrb/d;
    .locals 0

    .line 1
    invoke-direct {p0}, Lgc/m;->f1()Lrb/d;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final t1(Lgc/m;)Ljava/util/Collection;
    .locals 0

    .line 1
    invoke-direct {p0}, Lgc/m;->h1()Ljava/util/Collection;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final u1(Lgc/m;)Lrb/r0;
    .locals 0

    .line 1
    invoke-direct {p0}, Lgc/m;->i1()Lrb/r0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public E()Ljava/util/Collection;
    .locals 1

    .line 1
    iget-object v0, p0, Lgc/m;->M:Lhc/i;

    .line 2
    .line 3
    invoke-interface {v0}, Lab/a;->invoke()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/util/Collection;

    .line 8
    .line 9
    return-object v0
.end method

.method public F()Z
    .locals 2

    .line 1
    sget-object v0, LNb/b;->g:LNb/b$b;

    .line 2
    .line 3
    iget-object v1, p0, Lgc/m;->v:LLb/c;

    .line 4
    .line 5
    invoke-virtual {v1}, LLb/c;->H0()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {v0, v1}, LNb/b$b;->f(I)Ljava/lang/Boolean;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v1, "get(...)"

    .line 14
    .line 15
    invoke-static {v0, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    return v0
.end method

.method public J()Lrb/d;
    .locals 1

    .line 1
    iget-object v0, p0, Lgc/m;->J:Lhc/j;

    .line 2
    .line 3
    invoke-interface {v0}, Lab/a;->invoke()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lrb/d;

    .line 8
    .line 9
    return-object v0
.end method

.method public P0()Z
    .locals 2

    .line 1
    sget-object v0, LNb/b;->h:LNb/b$b;

    .line 2
    .line 3
    iget-object v1, p0, Lgc/m;->v:LLb/c;

    .line 4
    .line 5
    invoke-virtual {v1}, LLb/c;->H0()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {v0, v1}, LNb/b$b;->f(I)Ljava/lang/Boolean;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v1, "get(...)"

    .line 14
    .line 15
    invoke-static {v0, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    return v0
.end method

.method public Z()Lrb/r0;
    .locals 1

    .line 1
    iget-object v0, p0, Lgc/m;->N:Lhc/j;

    .line 2
    .line 3
    invoke-interface {v0}, Lab/a;->invoke()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lrb/r0;

    .line 8
    .line 9
    return-object v0
.end method

.method public b()Lrb/m;
    .locals 1

    .line 1
    iget-object v0, p0, Lgc/m;->I:Lrb/m;

    .line 2
    .line 3
    return-object v0
.end method

.method public c0()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public d0()Ljava/util/List;
    .locals 7

    .line 1
    iget-object v0, p0, Lgc/m;->v:LLb/c;

    .line 2
    .line 3
    iget-object v1, p0, Lgc/m;->C:Lec/p;

    .line 4
    .line 5
    invoke-virtual {v1}, Lec/p;->j()LNb/h;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-static {v0, v1}, LNb/g;->b(LLb/c;LNb/h;)Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    new-instance v1, Ljava/util/ArrayList;

    .line 14
    .line 15
    const/16 v2, 0xa

    .line 16
    .line 17
    invoke-static {v0, v2}, LNa/u;->w(Ljava/lang/Iterable;I)I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 22
    .line 23
    .line 24
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    if-eqz v2, :cond_0

    .line 33
    .line 34
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    check-cast v2, LLb/r;

    .line 39
    .line 40
    iget-object v3, p0, Lgc/m;->C:Lec/p;

    .line 41
    .line 42
    invoke-virtual {v3}, Lec/p;->i()Lec/X;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    invoke-virtual {v3, v2}, Lec/X;->u(LLb/r;)Lic/S;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    new-instance v3, Lub/N;

    .line 51
    .line 52
    invoke-virtual {p0}, Lub/a;->Q0()Lrb/c0;

    .line 53
    .line 54
    .line 55
    move-result-object v4

    .line 56
    new-instance v5, Lcc/b;

    .line 57
    .line 58
    const/4 v6, 0x0

    .line 59
    invoke-direct {v5, p0, v2, v6, v6}, Lcc/b;-><init>(Lrb/e;Lic/S;LQb/f;Lcc/g;)V

    .line 60
    .line 61
    .line 62
    sget-object v2, Lsb/h;->m:Lsb/h$a;

    .line 63
    .line 64
    invoke-virtual {v2}, Lsb/h$a;->b()Lsb/h;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    invoke-direct {v3, v4, v5, v2}, Lub/N;-><init>(Lrb/m;Lcc/g;Lsb/h;)V

    .line 69
    .line 70
    .line 71
    invoke-interface {v1, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_0
    return-object v1
.end method

.method public f0()Z
    .locals 2

    .line 1
    sget-object v0, LNb/b;->f:LNb/b$d;

    .line 2
    .line 3
    iget-object v1, p0, Lgc/m;->v:LLb/c;

    .line 4
    .line 5
    invoke-virtual {v1}, LLb/c;->H0()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {v0, v1}, LNb/b$d;->d(I)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sget-object v1, LLb/c$c;->x:LLb/c$c;

    .line 14
    .line 15
    if-ne v0, v1, :cond_0

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    return v0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    return v0
.end method

.method public g()Lrb/u;
    .locals 1

    .line 1
    iget-object v0, p0, Lgc/m;->A:Lrb/u;

    .line 2
    .line 3
    return-object v0
.end method

.method public getAnnotations()Lsb/h;
    .locals 1

    .line 1
    iget-object v0, p0, Lgc/m;->P:Lsb/h;

    .line 2
    .line 3
    return-object v0
.end method

.method public i()Ljava/util/Collection;
    .locals 1

    .line 1
    iget-object v0, p0, Lgc/m;->K:Lhc/i;

    .line 2
    .line 3
    invoke-interface {v0}, Lab/a;->invoke()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/util/Collection;

    .line 8
    .line 9
    return-object v0
.end method

.method public j0()Z
    .locals 2

    .line 1
    sget-object v0, LNb/b;->l:LNb/b$b;

    .line 2
    .line 3
    iget-object v1, p0, Lgc/m;->v:LLb/c;

    .line 4
    .line 5
    invoke-virtual {v1}, LLb/c;->H0()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {v0, v1}, LNb/b$b;->f(I)Ljava/lang/Boolean;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v1, "get(...)"

    .line 14
    .line 15
    invoke-static {v0, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    return v0
.end method

.method public final k1()Lec/p;
    .locals 1

    .line 1
    iget-object v0, p0, Lgc/m;->C:Lec/p;

    .line 2
    .line 3
    return-object v0
.end method

.method public l()Lrb/f;
    .locals 1

    .line 1
    iget-object v0, p0, Lgc/m;->B:Lrb/f;

    .line 2
    .line 3
    return-object v0
.end method

.method public final l1()LLb/c;
    .locals 1

    .line 1
    iget-object v0, p0, Lgc/m;->v:LLb/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public m()Lrb/h0;
    .locals 1

    .line 1
    iget-object v0, p0, Lgc/m;->x:Lrb/h0;

    .line 2
    .line 3
    return-object v0
.end method

.method public n()Lic/v0;
    .locals 1

    .line 1
    iget-object v0, p0, Lgc/m;->F:Lgc/m$b;

    .line 2
    .line 3
    return-object v0
.end method

.method public final n1()LNb/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lgc/m;->w:LNb/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public o0()Z
    .locals 2

    .line 1
    sget-object v0, LNb/b;->j:LNb/b$b;

    .line 2
    .line 3
    iget-object v1, p0, Lgc/m;->v:LLb/c;

    .line 4
    .line 5
    invoke-virtual {v1}, LLb/c;->H0()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {v0, v1}, LNb/b$b;->f(I)Ljava/lang/Boolean;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v1, "get(...)"

    .line 14
    .line 15
    invoke-static {v0, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    return v0
.end method

.method public o1()Lbc/l;
    .locals 1

    .line 1
    iget-object v0, p0, Lgc/m;->E:Lbc/l;

    .line 2
    .line 3
    return-object v0
.end method

.method public final p1()Lec/N$a;
    .locals 1

    .line 1
    iget-object v0, p0, Lgc/m;->O:Lec/N$a;

    .line 2
    .line 3
    return-object v0
.end method

.method public bridge synthetic q0()Lbc/k;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lgc/m;->o1()Lbc/l;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public r0()Lrb/e;
    .locals 1

    .line 1
    iget-object v0, p0, Lgc/m;->L:Lhc/j;

    .line 2
    .line 3
    invoke-interface {v0}, Lab/a;->invoke()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lrb/e;

    .line 8
    .line 9
    return-object v0
.end method

.method public final r1(LQb/f;)Z
    .locals 1

    .line 1
    const-string v0, "name"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lgc/m;->m1()Lgc/m$a;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Lgc/w;->t()Ljava/util/Set;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-interface {v0, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    return p1
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "deserialized "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lgc/m;->o0()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    const-string v1, "expect "

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const-string v1, ""

    .line 21
    .line 22
    :goto_0
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    const-string v1, "class "

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0}, Lub/a;->getName()LQb/f;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    return-object v0
.end method

.method public u()Ljava/util/List;
    .locals 1

    .line 1
    iget-object v0, p0, Lgc/m;->C:Lec/p;

    .line 2
    .line 3
    invoke-virtual {v0}, Lec/p;->i()Lec/X;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lec/X;->m()Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public v()Z
    .locals 2

    .line 1
    sget-object v0, LNb/b;->i:LNb/b$b;

    .line 2
    .line 3
    iget-object v1, p0, Lgc/m;->v:LLb/c;

    .line 4
    .line 5
    invoke-virtual {v1}, LLb/c;->H0()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {v0, v1}, LNb/b$b;->f(I)Ljava/lang/Boolean;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v1, "get(...)"

    .line 14
    .line 15
    invoke-static {v0, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    return v0
.end method

.method public w()Lrb/E;
    .locals 1

    .line 1
    iget-object v0, p0, Lgc/m;->z:Lrb/E;

    .line 2
    .line 3
    return-object v0
.end method

.method public x()Z
    .locals 4

    .line 1
    sget-object v0, LNb/b;->k:LNb/b$b;

    .line 2
    .line 3
    iget-object v1, p0, Lgc/m;->v:LLb/c;

    .line 4
    .line 5
    invoke-virtual {v1}, LLb/c;->H0()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {v0, v1}, LNb/b$b;->f(I)Ljava/lang/Boolean;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    iget-object v0, p0, Lgc/m;->w:LNb/a;

    .line 20
    .line 21
    const/4 v1, 0x4

    .line 22
    const/4 v2, 0x2

    .line 23
    const/4 v3, 0x1

    .line 24
    invoke-virtual {v0, v3, v1, v2}, LNb/a;->c(III)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    return v3

    .line 31
    :cond_0
    const/4 v0, 0x0

    .line 32
    return v0
.end method

.method protected x0(Ljc/g;)Lbc/k;
    .locals 1

    .line 1
    const-string v0, "kotlinTypeRefiner"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lgc/m;->G:Lrb/f0;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lrb/f0;->c(Ljc/g;)Lbc/k;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public z()Z
    .locals 3

    .line 1
    sget-object v0, LNb/b;->k:LNb/b$b;

    .line 2
    .line 3
    iget-object v1, p0, Lgc/m;->v:LLb/c;

    .line 4
    .line 5
    invoke-virtual {v1}, LLb/c;->H0()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {v0, v1}, LNb/b$b;->f(I)Ljava/lang/Boolean;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    iget-object v0, p0, Lgc/m;->w:LNb/a;

    .line 20
    .line 21
    const/4 v1, 0x4

    .line 22
    const/4 v2, 0x1

    .line 23
    invoke-virtual {v0, v2, v1, v2}, LNb/a;->e(III)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    return v2

    .line 30
    :cond_0
    const/4 v0, 0x0

    .line 31
    return v0
.end method
