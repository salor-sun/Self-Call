.class public final Lkc/a;
.super Lub/k;
.source "SourceFile"


# direct methods
.method public constructor <init>(LQb/f;)V
    .locals 13

    .line 1
    const-string v0, "name"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lkc/l;->a:Lkc/l;

    .line 7
    .line 8
    invoke-virtual {v0}, Lkc/l;->i()Lrb/H;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    sget-object v4, Lrb/E;->t:Lrb/E;

    .line 13
    .line 14
    sget-object v5, Lrb/f;->r:Lrb/f;

    .line 15
    .line 16
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 17
    .line 18
    .line 19
    move-result-object v6

    .line 20
    sget-object v7, Lrb/h0;->a:Lrb/h0;

    .line 21
    .line 22
    const/4 v8, 0x0

    .line 23
    sget-object v9, Lhc/f;->e:Lhc/n;

    .line 24
    .line 25
    move-object v1, p0

    .line 26
    move-object v3, p1

    .line 27
    invoke-direct/range {v1 .. v9}, Lub/k;-><init>(Lrb/m;LQb/f;Lrb/E;Lrb/f;Ljava/util/Collection;Lrb/h0;ZLhc/n;)V

    .line 28
    .line 29
    .line 30
    sget-object p1, Lsb/h;->m:Lsb/h$a;

    .line 31
    .line 32
    invoke-virtual {p1}, Lsb/h$a;->b()Lsb/h;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    const/4 v2, 0x1

    .line 37
    invoke-static {p0, p1, v2, v7}, Lub/i;->u1(Lrb/e;Lsb/h;ZLrb/h0;)Lub/i;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    sget-object v3, Lrb/t;->d:Lrb/u;

    .line 46
    .line 47
    invoke-virtual {p1, v2, v3}, Lub/i;->x1(Ljava/util/List;Lrb/u;)Lub/i;

    .line 48
    .line 49
    .line 50
    const-string v2, "apply(...)"

    .line 51
    .line 52
    invoke-static {p1, v2}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    sget-object v2, Lkc/h;->z:Lkc/h;

    .line 56
    .line 57
    invoke-virtual {p1}, Lub/m;->getName()LQb/f;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    invoke-virtual {v3}, LQb/f;->toString()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    const-string v4, ""

    .line 66
    .line 67
    filled-new-array {v3, v4}, [Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    invoke-static {v2, v3}, Lkc/l;->b(Lkc/h;[Ljava/lang/String;)Lkc/g;

    .line 72
    .line 73
    .line 74
    move-result-object v6

    .line 75
    new-instance v4, Lkc/i;

    .line 76
    .line 77
    sget-object v7, Lkc/k;->I0:Lkc/k;

    .line 78
    .line 79
    const/4 v2, 0x0

    .line 80
    new-array v3, v2, [Ljava/lang/String;

    .line 81
    .line 82
    invoke-virtual {v0, v7, v3}, Lkc/l;->e(Lkc/k;[Ljava/lang/String;)Lkc/j;

    .line 83
    .line 84
    .line 85
    move-result-object v5

    .line 86
    new-array v10, v2, [Ljava/lang/String;

    .line 87
    .line 88
    const/16 v11, 0x18

    .line 89
    .line 90
    const/4 v12, 0x0

    .line 91
    const/4 v8, 0x0

    .line 92
    const/4 v9, 0x0

    .line 93
    invoke-direct/range {v4 .. v12}, Lkc/i;-><init>(Lic/v0;Lbc/k;Lkc/k;Ljava/util/List;Z[Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {p1, v4}, Lub/s;->n1(Lic/S;)V

    .line 97
    .line 98
    .line 99
    invoke-static {p1}, LNa/X;->c(Ljava/lang/Object;)Ljava/util/Set;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    invoke-virtual {p0, v6, v0, p1}, Lub/k;->R0(Lbc/k;Ljava/util/Set;Lrb/d;)V

    .line 104
    .line 105
    .line 106
    return-void
.end method


# virtual methods
.method public M0(Lic/G0;)Lrb/e;
    .locals 1

    .line 1
    const-string v0, "substitutor"

    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0
.end method

.method public bridge synthetic c(Lic/G0;)Lrb/n;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lkc/a;->M0(Lic/G0;)Lrb/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public m0(Lic/E0;Ljc/g;)Lbc/k;
    .locals 1

    .line 1
    const-string v0, "typeSubstitution"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "kotlinTypeRefiner"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object p2, Lkc/h;->z:Lkc/h;

    .line 12
    .line 13
    invoke-virtual {p0}, Lub/a;->getName()LQb/f;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, LQb/f;->toString()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    filled-new-array {v0, p1}, [Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-static {p2, p1}, Lkc/l;->b(Lkc/h;[Ljava/lang/String;)Lkc/g;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    return-object p1
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lub/a;->getName()LQb/f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LQb/f;->f()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "asString(...)"

    .line 10
    .line 11
    invoke-static {v0, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method
