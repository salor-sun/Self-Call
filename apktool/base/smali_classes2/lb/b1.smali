.class public Llb/b1;
.super Lbb/F;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lbb/F;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static j(Lbb/d;)Llb/d0;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lbb/d;->F()Lib/f;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    instance-of v0, p0, Llb/d0;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    check-cast p0, Llb/d0;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    sget-object p0, Llb/k;->t:Llb/k;

    .line 13
    .line 14
    return-object p0
.end method


# virtual methods
.method public a(Lbb/k;)Lib/g;
    .locals 4

    .line 1
    new-instance v0, Llb/i0;

    .line 2
    .line 3
    invoke-static {p1}, Llb/b1;->j(Lbb/d;)Llb/d0;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {p1}, Lbb/d;->getName()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {p1}, Lbb/d;->H()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    invoke-virtual {p1}, Lbb/d;->E()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-direct {v0, v1, v2, v3, p1}, Llb/i0;-><init>(Llb/d0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    return-object v0
.end method

.method public b(Ljava/lang/Class;)Lib/d;
    .locals 0

    .line 1
    invoke-static {p1}, Llb/h;->m(Ljava/lang/Class;)Llb/X;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public c(Ljava/lang/Class;Ljava/lang/String;)Lib/f;
    .locals 0

    .line 1
    invoke-static {p1}, Llb/h;->n(Ljava/lang/Class;)Lib/f;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public d(Lbb/q;)Lib/i;
    .locals 4

    .line 1
    new-instance v0, Llb/m0;

    .line 2
    .line 3
    invoke-static {p1}, Llb/b1;->j(Lbb/d;)Llb/d0;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {p1}, Lbb/d;->getName()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {p1}, Lbb/d;->H()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    invoke-virtual {p1}, Lbb/d;->E()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-direct {v0, v1, v2, v3, p1}, Llb/m0;-><init>(Llb/d0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    return-object v0
.end method

.method public e(Lbb/u;)Lib/l;
    .locals 4

    .line 1
    new-instance v0, Llb/B0;

    .line 2
    .line 3
    invoke-static {p1}, Llb/b1;->j(Lbb/d;)Llb/d0;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {p1}, Lbb/d;->getName()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {p1}, Lbb/d;->H()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    invoke-virtual {p1}, Lbb/d;->E()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-direct {v0, v1, v2, v3, p1}, Llb/B0;-><init>(Llb/d0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    return-object v0
.end method

.method public f(Lbb/w;)Lib/m;
    .locals 4

    .line 1
    new-instance v0, Llb/E0;

    .line 2
    .line 3
    invoke-static {p1}, Llb/b1;->j(Lbb/d;)Llb/d0;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {p1}, Lbb/d;->getName()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {p1}, Lbb/d;->H()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    invoke-virtual {p1}, Lbb/d;->E()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-direct {v0, v1, v2, v3, p1}, Llb/E0;-><init>(Llb/d0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    return-object v0
.end method

.method public g(Lbb/j;)Ljava/lang/String;
    .locals 1

    .line 1
    invoke-static {p1}, Lkb/d;->a(LMa/e;)Lib/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {v0}, Llb/j1;->c(Ljava/lang/Object;)Llb/i0;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    sget-object p1, Llb/e1;->a:Llb/e1;

    .line 14
    .line 15
    invoke-virtual {v0}, Llb/i0;->u0()Lrb/z;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {p1, v0}, Llb/e1;->h(Lrb/z;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    return-object p1

    .line 24
    :cond_0
    invoke-super {p0, p1}, Lbb/F;->g(Lbb/j;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method

.method public h(Lbb/p;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Llb/b1;->g(Lbb/j;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public i(Lib/e;Ljava/util/List;Z)Lib/n;
    .locals 1

    .line 1
    instance-of v0, p1, Lbb/e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lbb/e;

    .line 6
    .line 7
    invoke-interface {p1}, Lbb/e;->c()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-static {p1, p2, p3}, Llb/h;->k(Ljava/lang/Class;Ljava/util/List;Z)Lib/n;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1

    .line 16
    :cond_0
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 17
    .line 18
    invoke-static {p1, p2, p3, v0}, Ljb/d;->b(Lib/e;Ljava/util/List;ZLjava/util/List;)Lib/n;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method
