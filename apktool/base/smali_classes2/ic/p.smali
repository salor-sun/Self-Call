.class public abstract Lic/p;
.super Lic/v;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lic/p$a;,
        Lic/p$b;
    }
.end annotation


# instance fields
.field private final b:Lhc/i;

.field private final c:Z


# direct methods
.method public constructor <init>(Lhc/n;)V
    .locals 3

    .line 1
    const-string v0, "storageManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lic/v;-><init>()V

    .line 7
    .line 8
    .line 9
    new-instance v0, Lic/h;

    .line 10
    .line 11
    invoke-direct {v0, p0}, Lic/h;-><init>(Lic/p;)V

    .line 12
    .line 13
    .line 14
    sget-object v1, Lic/i;->q:Lic/i;

    .line 15
    .line 16
    new-instance v2, Lic/j;

    .line 17
    .line 18
    invoke-direct {v2, p0}, Lic/j;-><init>(Lic/p;)V

    .line 19
    .line 20
    .line 21
    invoke-interface {p1, v0, v1, v2}, Lhc/n;->b(Lab/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lhc/i;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    iput-object p1, p0, Lic/p;->b:Lhc/i;

    .line 26
    .line 27
    return-void
.end method

.method private static final B(Lic/p;)Lic/p$b;
    .locals 1

    .line 1
    new-instance v0, Lic/p$b;

    .line 2
    .line 3
    invoke-virtual {p0}, Lic/p;->o()Ljava/util/Collection;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-direct {v0, p0}, Lic/p$b;-><init>(Ljava/util/Collection;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method private static final C(Z)Lic/p$b;
    .locals 1

    .line 1
    new-instance p0, Lic/p$b;

    .line 2
    .line 3
    sget-object v0, Lkc/l;->a:Lkc/l;

    .line 4
    .line 5
    invoke-virtual {v0}, Lkc/l;->l()Lic/S;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, LNa/u;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-direct {p0, v0}, Lic/p$b;-><init>(Ljava/util/Collection;)V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method private static final D(Lic/p;Lic/p$b;)LMa/D;
    .locals 5

    .line 1
    const-string v0, "supertypes"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lic/p;->w()Lrb/k0;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p1}, Lic/p$b;->a()Ljava/util/Collection;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    new-instance v2, Lic/k;

    .line 15
    .line 16
    invoke-direct {v2, p0}, Lic/k;-><init>(Lic/p;)V

    .line 17
    .line 18
    .line 19
    new-instance v3, Lic/l;

    .line 20
    .line 21
    invoke-direct {v3, p0}, Lic/l;-><init>(Lic/p;)V

    .line 22
    .line 23
    .line 24
    invoke-interface {v0, p0, v1, v2, v3}, Lrb/k0;->a(Lic/v0;Ljava/util/Collection;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    const/4 v2, 0x0

    .line 33
    if-eqz v1, :cond_1

    .line 34
    .line 35
    invoke-virtual {p0}, Lic/p;->t()Lic/S;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    if-eqz v0, :cond_0

    .line 40
    .line 41
    invoke-static {v0}, LNa/u;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    goto :goto_0

    .line 46
    :cond_0
    move-object v0, v2

    .line 47
    :goto_0
    if-nez v0, :cond_1

    .line 48
    .line 49
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    :cond_1
    invoke-virtual {p0}, Lic/p;->v()Z

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    if-eqz v1, :cond_2

    .line 58
    .line 59
    invoke-virtual {p0}, Lic/p;->w()Lrb/k0;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    new-instance v3, Lic/m;

    .line 64
    .line 65
    invoke-direct {v3, p0}, Lic/m;-><init>(Lic/p;)V

    .line 66
    .line 67
    .line 68
    new-instance v4, Lic/n;

    .line 69
    .line 70
    invoke-direct {v4, p0}, Lic/n;-><init>(Lic/p;)V

    .line 71
    .line 72
    .line 73
    invoke-interface {v1, p0, v0, v3, v4}, Lrb/k0;->a(Lic/v0;Ljava/util/Collection;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection;

    .line 74
    .line 75
    .line 76
    :cond_2
    instance-of v1, v0, Ljava/util/List;

    .line 77
    .line 78
    if-eqz v1, :cond_3

    .line 79
    .line 80
    move-object v2, v0

    .line 81
    check-cast v2, Ljava/util/List;

    .line 82
    .line 83
    :cond_3
    if-nez v2, :cond_4

    .line 84
    .line 85
    check-cast v0, Ljava/lang/Iterable;

    .line 86
    .line 87
    invoke-static {v0}, LNa/u;->U0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    :cond_4
    invoke-virtual {p0, v2}, Lic/p;->y(Ljava/util/List;)Ljava/util/List;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    invoke-virtual {p1, p0}, Lic/p$b;->c(Ljava/util/List;)V

    .line 96
    .line 97
    .line 98
    sget-object p0, LMa/D;->a:LMa/D;

    .line 99
    .line 100
    return-object p0
.end method

.method private static final E(Lic/p;Lic/v0;)Ljava/lang/Iterable;
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-direct {p0, p1, v0}, Lic/p;->n(Lic/v0;Z)Ljava/util/Collection;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Ljava/lang/Iterable;

    .line 12
    .line 13
    return-object p0
.end method

.method private static final F(Lic/p;Lic/S;)LMa/D;
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, Lic/p;->A(Lic/S;)V

    .line 7
    .line 8
    .line 9
    sget-object p0, LMa/D;->a:LMa/D;

    .line 10
    .line 11
    return-object p0
.end method

.method private static final G(Lic/p;Lic/v0;)Ljava/lang/Iterable;
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    invoke-direct {p0, p1, v0}, Lic/p;->n(Lic/v0;Z)Ljava/util/Collection;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Ljava/lang/Iterable;

    .line 12
    .line 13
    return-object p0
.end method

.method private static final H(Lic/p;Lic/S;)LMa/D;
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, Lic/p;->z(Lic/S;)V

    .line 7
    .line 8
    .line 9
    sget-object p0, LMa/D;->a:LMa/D;

    .line 10
    .line 11
    return-object p0
.end method

.method static synthetic f(Lic/p;)Lic/p$b;
    .locals 0

    .line 1
    invoke-static {p0}, Lic/p;->B(Lic/p;)Lic/p$b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method static synthetic g(Z)Lic/p$b;
    .locals 0

    .line 1
    invoke-static {p0}, Lic/p;->C(Z)Lic/p$b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method static synthetic h(Lic/p;Lic/p$b;)LMa/D;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lic/p;->D(Lic/p;Lic/p$b;)LMa/D;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method static synthetic i(Lic/p;Lic/v0;)Ljava/lang/Iterable;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lic/p;->E(Lic/p;Lic/v0;)Ljava/lang/Iterable;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method static synthetic j(Lic/p;Lic/S;)LMa/D;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lic/p;->F(Lic/p;Lic/S;)LMa/D;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method static synthetic k(Lic/p;Lic/v0;)Ljava/lang/Iterable;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lic/p;->G(Lic/p;Lic/v0;)Ljava/lang/Iterable;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method static synthetic l(Lic/p;Lic/S;)LMa/D;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lic/p;->H(Lic/p;Lic/S;)LMa/D;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final n(Lic/v0;Z)Ljava/util/Collection;
    .locals 2

    .line 1
    instance-of v0, p1, Lic/p;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lic/p;

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    if-eqz v0, :cond_1

    .line 11
    .line 12
    iget-object v1, v0, Lic/p;->b:Lhc/i;

    .line 13
    .line 14
    invoke-interface {v1}, Lab/a;->invoke()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    check-cast v1, Lic/p$b;

    .line 19
    .line 20
    invoke-virtual {v1}, Lic/p$b;->a()Ljava/util/Collection;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v0, p2}, Lic/p;->u(Z)Ljava/util/Collection;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    check-cast p2, Ljava/lang/Iterable;

    .line 29
    .line 30
    invoke-static {v1, p2}, LNa/u;->F0(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    if-eqz p2, :cond_1

    .line 35
    .line 36
    return-object p2

    .line 37
    :cond_1
    invoke-interface {p1}, Lic/v0;->m()Ljava/util/Collection;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    const-string p2, "getSupertypes(...)"

    .line 42
    .line 43
    invoke-static {p1, p2}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    return-object p1
.end method


# virtual methods
.method protected A(Lic/S;)V
    .locals 1

    .line 1
    const-string v0, "type"

    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public bridge synthetic m()Ljava/util/Collection;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lic/p;->x()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method protected abstract o()Ljava/util/Collection;
.end method

.method public q(Ljc/g;)Lic/v0;
    .locals 1

    .line 1
    const-string v0, "kotlinTypeRefiner"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lic/p$a;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lic/p$a;-><init>(Lic/p;Ljc/g;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method protected abstract t()Lic/S;
.end method

.method protected u(Z)Ljava/util/Collection;
    .locals 0

    .line 1
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method protected v()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lic/p;->c:Z

    .line 2
    .line 3
    return v0
.end method

.method protected abstract w()Lrb/k0;
.end method

.method public x()Ljava/util/List;
    .locals 1

    .line 1
    iget-object v0, p0, Lic/p;->b:Lhc/i;

    .line 2
    .line 3
    invoke-interface {v0}, Lab/a;->invoke()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lic/p$b;

    .line 8
    .line 9
    invoke-virtual {v0}, Lic/p$b;->b()Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method protected y(Ljava/util/List;)Ljava/util/List;
    .locals 1

    .line 1
    const-string v0, "supertypes"

    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p1
.end method

.method protected z(Lic/S;)V
    .locals 1

    .line 1
    const-string v0, "type"

    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method
