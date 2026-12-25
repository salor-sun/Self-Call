.class public final Lgc/S;
.super Lub/b;
.source "SourceFile"


# instance fields
.field private final A:Lec/p;

.field private final B:LLb/t;

.field private final C:Lgc/a;


# direct methods
.method public constructor <init>(Lec/p;LLb/t;I)V
    .locals 11

    .line 1
    const-string v0, "c"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "proto"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Lec/p;->h()Lhc/n;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {p1}, Lec/p;->e()Lrb/m;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    sget-object v0, Lsb/h;->m:Lsb/h$a;

    .line 20
    .line 21
    invoke-virtual {v0}, Lsb/h$a;->b()Lsb/h;

    .line 22
    .line 23
    .line 24
    move-result-object v4

    .line 25
    invoke-virtual {p1}, Lec/p;->g()LNb/d;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {p2}, LLb/t;->N()I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    invoke-static {v0, v1}, Lec/L;->b(LNb/d;I)LQb/f;

    .line 34
    .line 35
    .line 36
    move-result-object v5

    .line 37
    sget-object v0, Lec/O;->a:Lec/O;

    .line 38
    .line 39
    invoke-virtual {p2}, LLb/t;->T()LLb/t$c;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    const-string v6, "getVariance(...)"

    .line 44
    .line 45
    invoke-static {v1, v6}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0, v1}, Lec/O;->d(LLb/t$c;)Lic/N0;

    .line 49
    .line 50
    .line 51
    move-result-object v6

    .line 52
    invoke-virtual {p2}, LLb/t;->O()Z

    .line 53
    .line 54
    .line 55
    move-result v7

    .line 56
    sget-object v9, Lrb/h0;->a:Lrb/h0;

    .line 57
    .line 58
    sget-object v10, Lrb/k0$a;->a:Lrb/k0$a;

    .line 59
    .line 60
    move-object v1, p0

    .line 61
    move v8, p3

    .line 62
    invoke-direct/range {v1 .. v10}, Lub/b;-><init>(Lhc/n;Lrb/m;Lsb/h;LQb/f;Lic/N0;ZILrb/h0;Lrb/k0;)V

    .line 63
    .line 64
    .line 65
    iput-object p1, v1, Lgc/S;->A:Lec/p;

    .line 66
    .line 67
    iput-object p2, v1, Lgc/S;->B:LLb/t;

    .line 68
    .line 69
    new-instance p2, Lgc/a;

    .line 70
    .line 71
    invoke-virtual {p1}, Lec/p;->h()Lhc/n;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    new-instance p3, Lgc/Q;

    .line 76
    .line 77
    invoke-direct {p3, p0}, Lgc/Q;-><init>(Lgc/S;)V

    .line 78
    .line 79
    .line 80
    invoke-direct {p2, p1, p3}, Lgc/a;-><init>(Lhc/n;Lab/a;)V

    .line 81
    .line 82
    .line 83
    iput-object p2, v1, Lgc/S;->C:Lgc/a;

    .line 84
    .line 85
    return-void
.end method

.method static synthetic T0(Lgc/S;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-static {p0}, Lgc/S;->U0(Lgc/S;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final U0(Lgc/S;)Ljava/util/List;
    .locals 2

    .line 1
    iget-object v0, p0, Lgc/S;->A:Lec/p;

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
    iget-object v1, p0, Lgc/S;->B:LLb/t;

    .line 12
    .line 13
    iget-object p0, p0, Lgc/S;->A:Lec/p;

    .line 14
    .line 15
    invoke-virtual {p0}, Lec/p;->g()LNb/d;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-interface {v0, v1, p0}, Lec/h;->b(LLb/t;LNb/d;)Ljava/util/List;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-static {p0}, LNa/u;->U0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    return-object p0
.end method


# virtual methods
.method public bridge synthetic R0(Lic/S;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lgc/S;->W0(Lic/S;)Ljava/lang/Void;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method protected S0()Ljava/util/List;
    .locals 4

    .line 1
    iget-object v0, p0, Lgc/S;->B:LLb/t;

    .line 2
    .line 3
    iget-object v1, p0, Lgc/S;->A:Lec/p;

    .line 4
    .line 5
    invoke-virtual {v1}, Lec/p;->j()LNb/h;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-static {v0, v1}, LNb/g;->s(LLb/t;LNb/h;)Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    invoke-static {p0}, LYb/e;->m(Lrb/m;)Lob/i;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Lob/i;->z()Lic/d0;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-static {v0}, LNa/u;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    return-object v0

    .line 32
    :cond_0
    iget-object v1, p0, Lgc/S;->A:Lec/p;

    .line 33
    .line 34
    invoke-virtual {v1}, Lec/p;->i()Lec/X;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    new-instance v2, Ljava/util/ArrayList;

    .line 39
    .line 40
    const/16 v3, 0xa

    .line 41
    .line 42
    invoke-static {v0, v3}, LNa/u;->w(Ljava/lang/Iterable;I)I

    .line 43
    .line 44
    .line 45
    move-result v3

    .line 46
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 47
    .line 48
    .line 49
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 54
    .line 55
    .line 56
    move-result v3

    .line 57
    if-eqz v3, :cond_1

    .line 58
    .line 59
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    check-cast v3, LLb/r;

    .line 64
    .line 65
    invoke-virtual {v1, v3}, Lec/X;->u(LLb/r;)Lic/S;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    invoke-interface {v2, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_1
    return-object v2
.end method

.method public V0()Lgc/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lgc/S;->C:Lgc/a;

    .line 2
    .line 3
    return-object v0
.end method

.method protected W0(Lic/S;)Ljava/lang/Void;
    .locals 2

    .line 1
    const-string v0, "type"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 7
    .line 8
    new-instance v0, Ljava/lang/StringBuilder;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 11
    .line 12
    .line 13
    const-string v1, "There should be no cycles for deserialized type parameters, but found for: "

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    throw p1
.end method

.method public bridge synthetic getAnnotations()Lsb/h;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lgc/S;->V0()Lgc/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
