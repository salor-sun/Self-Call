.class final LIb/o0;
.super LIb/d;
.source "SourceFile"


# instance fields
.field private final a:Lsb/a;

.field private final b:Z

.field private final c:LDb/k;

.field private final d:LAb/c;

.field private final e:Z


# direct methods
.method public constructor <init>(Lsb/a;ZLDb/k;LAb/c;Z)V
    .locals 1

    const-string v0, "containerContext"

    invoke-static {p3, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "containerApplicabilityType"

    invoke-static {p4, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, LIb/d;-><init>()V

    .line 3
    iput-object p1, p0, LIb/o0;->a:Lsb/a;

    .line 4
    iput-boolean p2, p0, LIb/o0;->b:Z

    .line 5
    iput-object p3, p0, LIb/o0;->c:LDb/k;

    .line 6
    iput-object p4, p0, LIb/o0;->d:LAb/c;

    .line 7
    iput-boolean p5, p0, LIb/o0;->e:Z

    return-void
.end method

.method public synthetic constructor <init>(Lsb/a;ZLDb/k;LAb/c;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 6

    and-int/lit8 p6, p6, 0x10

    if-eqz p6, :cond_0

    const/4 p5, 0x0

    :cond_0
    move-object v0, p0

    move-object v1, p1

    move v2, p2

    move-object v3, p3

    move-object v4, p4

    move v5, p5

    .line 1
    invoke-direct/range {v0 .. v5}, LIb/o0;-><init>(Lsb/a;ZLDb/k;LAb/c;Z)V

    return-void
.end method


# virtual methods
.method public bridge synthetic A()Lmc/r;
    .locals 1

    .line 1
    invoke-virtual {p0}, LIb/o0;->M()Lmc/t;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public B(Lmc/i;)Z
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    check-cast p1, Lic/S;

    .line 7
    .line 8
    invoke-static {p1}, Lob/i;->e0(Lic/S;)Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    return p1
.end method

.method public C()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LIb/o0;->b:Z

    .line 2
    .line 3
    return v0
.end method

.method public D(Lmc/i;Lmc/i;)Z
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "other"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LIb/o0;->c:LDb/k;

    .line 12
    .line 13
    invoke-virtual {v0}, LDb/k;->a()LDb/d;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, LDb/d;->k()Ljc/p;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast p1, Lic/S;

    .line 22
    .line 23
    check-cast p2, Lic/S;

    .line 24
    .line 25
    invoke-interface {v0, p1, p2}, Ljc/e;->b(Lic/S;Lic/S;)Z

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    return p1
.end method

.method public E(Lmc/q;)Z
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of p1, p1, LEb/c0;

    .line 7
    .line 8
    return p1
.end method

.method public F(Lmc/i;)Z
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    check-cast p1, Lic/S;

    .line 7
    .line 8
    invoke-virtual {p1}, Lic/S;->X0()Lic/M0;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    instance-of p1, p1, LIb/j;

    .line 13
    .line 14
    return p1
.end method

.method public J(Lsb/c;Lmc/i;)Z
    .locals 2

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p1, LCb/g;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    move-object v0, p1

    .line 11
    check-cast v0, LCb/g;

    .line 12
    .line 13
    invoke-interface {v0}, LCb/g;->c()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_2

    .line 18
    .line 19
    :cond_0
    instance-of v0, p1, LEb/j;

    .line 20
    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    invoke-virtual {p0}, LIb/o0;->u()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-nez v0, :cond_1

    .line 28
    .line 29
    move-object v0, p1

    .line 30
    check-cast v0, LEb/j;

    .line 31
    .line 32
    invoke-virtual {v0}, LEb/j;->l()Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-nez v0, :cond_2

    .line 37
    .line 38
    invoke-virtual {p0}, LIb/o0;->q()LAb/c;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    sget-object v1, LAb/c;->v:LAb/c;

    .line 43
    .line 44
    if-eq v0, v1, :cond_2

    .line 45
    .line 46
    :cond_1
    if-eqz p2, :cond_3

    .line 47
    .line 48
    check-cast p2, Lic/S;

    .line 49
    .line 50
    invoke-static {p2}, Lob/i;->r0(Lic/S;)Z

    .line 51
    .line 52
    .line 53
    move-result p2

    .line 54
    if-eqz p2, :cond_3

    .line 55
    .line 56
    invoke-virtual {p0}, LIb/o0;->K()LAb/d;

    .line 57
    .line 58
    .line 59
    move-result-object p2

    .line 60
    invoke-virtual {p2, p1}, LAb/b;->p(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result p1

    .line 64
    if-eqz p1, :cond_3

    .line 65
    .line 66
    iget-object p1, p0, LIb/o0;->c:LDb/k;

    .line 67
    .line 68
    invoke-virtual {p1}, LDb/k;->a()LDb/d;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    invoke-virtual {p1}, LDb/d;->q()LDb/e;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    invoke-interface {p1}, LDb/e;->d()Z

    .line 77
    .line 78
    .line 79
    move-result p1

    .line 80
    if-nez p1, :cond_3

    .line 81
    .line 82
    :cond_2
    const/4 p1, 0x1

    .line 83
    return p1

    .line 84
    :cond_3
    const/4 p1, 0x0

    .line 85
    return p1
.end method

.method public K()LAb/d;
    .locals 1

    .line 1
    iget-object v0, p0, LIb/o0;->c:LDb/k;

    .line 2
    .line 3
    invoke-virtual {v0}, LDb/k;->a()LDb/d;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, LDb/d;->a()LAb/d;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public L(Lmc/i;)Lic/S;
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    check-cast p1, Lic/S;

    .line 7
    .line 8
    invoke-static {p1}, Lic/L0;->a(Lic/S;)Lic/S;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public M()Lmc/t;
    .locals 1

    .line 1
    sget-object v0, Ljc/s;->a:Ljc/s;

    .line 2
    .line 3
    return-object v0
.end method

.method public bridge synthetic l(Ljava/lang/Object;Lmc/i;)Z
    .locals 0

    .line 1
    check-cast p1, Lsb/c;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, LIb/o0;->J(Lsb/c;Lmc/i;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public bridge synthetic m()LAb/b;
    .locals 1

    .line 1
    invoke-virtual {p0}, LIb/o0;->K()LAb/d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public n(Lmc/i;)Ljava/lang/Iterable;
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    check-cast p1, Lic/S;

    .line 7
    .line 8
    invoke-virtual {p1}, Lic/S;->getAnnotations()Lsb/h;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public p()Ljava/lang/Iterable;
    .locals 1

    .line 1
    iget-object v0, p0, LIb/o0;->a:Lsb/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lsb/a;->getAnnotations()Lsb/h;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    return-object v0

    .line 12
    :cond_0
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    return-object v0
.end method

.method public q()LAb/c;
    .locals 1

    .line 1
    iget-object v0, p0, LIb/o0;->d:LAb/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public r()LAb/E;
    .locals 1

    .line 1
    iget-object v0, p0, LIb/o0;->c:LDb/k;

    .line 2
    .line 3
    invoke-virtual {v0}, LDb/k;->b()LAb/E;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public s()Z
    .locals 2

    .line 1
    iget-object v0, p0, LIb/o0;->a:Lsb/a;

    .line 2
    .line 3
    instance-of v1, v0, Lrb/t0;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Lrb/t0;

    .line 8
    .line 9
    invoke-interface {v0}, Lrb/t0;->y0()Lic/S;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    return v0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    return v0
.end method

.method protected t(LIb/l;LAb/w;)LIb/l;
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_1

    .line 3
    .line 4
    sget-object v1, LIb/k;->s:LIb/k;

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    const/4 v3, 0x2

    .line 8
    invoke-static {p1, v1, v2, v3, v0}, LIb/l;->b(LIb/l;LIb/k;ZILjava/lang/Object;)LIb/l;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    if-nez p1, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    return-object p1

    .line 16
    :cond_1
    :goto_0
    if-eqz p2, :cond_2

    .line 17
    .line 18
    invoke-virtual {p2}, LAb/w;->d()LIb/l;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    return-object p1

    .line 23
    :cond_2
    return-object v0
.end method

.method public u()Z
    .locals 1

    .line 1
    iget-object v0, p0, LIb/o0;->c:LDb/k;

    .line 2
    .line 3
    invoke-virtual {v0}, LDb/k;->a()LDb/d;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, LDb/d;->q()LDb/e;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0}, LDb/e;->c()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    return v0
.end method

.method public bridge synthetic v(Lmc/i;)Lmc/i;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LIb/o0;->L(Lmc/i;)Lic/S;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public x(Lmc/i;)LQb/d;
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    check-cast p1, Lic/S;

    .line 7
    .line 8
    invoke-static {p1}, Lic/J0;->f(Lic/S;)Lrb/e;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    invoke-static {p1}, LUb/i;->m(Lrb/m;)LQb/d;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1

    .line 19
    :cond_0
    const/4 p1, 0x0

    .line 20
    return-object p1
.end method

.method public z()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LIb/o0;->e:Z

    .line 2
    .line 3
    return v0
.end method
