.class public final Lkc/c;
.super Lub/O;
.source "SourceFile"


# direct methods
.method public constructor <init>(Lrb/e;)V
    .locals 17

    .line 1
    const-string v0, "containingDeclaration"

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    invoke-static {v2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sget-object v0, Lsb/h;->m:Lsb/h$a;

    .line 9
    .line 10
    invoke-virtual {v0}, Lsb/h$a;->b()Lsb/h;

    .line 11
    .line 12
    .line 13
    move-result-object v4

    .line 14
    sget-object v0, Lkc/b;->s:Lkc/b;

    .line 15
    .line 16
    invoke-virtual {v0}, Lkc/b;->f()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-static {v0}, LQb/f;->o(Ljava/lang/String;)LQb/f;

    .line 21
    .line 22
    .line 23
    move-result-object v5

    .line 24
    sget-object v6, Lrb/b$a;->q:Lrb/b$a;

    .line 25
    .line 26
    sget-object v7, Lrb/h0;->a:Lrb/h0;

    .line 27
    .line 28
    const/4 v3, 0x0

    .line 29
    move-object/from16 v1, p0

    .line 30
    .line 31
    invoke-direct/range {v1 .. v7}, Lub/O;-><init>(Lrb/m;Lrb/g0;Lsb/h;LQb/f;Lrb/b$a;Lrb/h0;)V

    .line 32
    .line 33
    .line 34
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 35
    .line 36
    .line 37
    move-result-object v11

    .line 38
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 39
    .line 40
    .line 41
    move-result-object v12

    .line 42
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 43
    .line 44
    .line 45
    move-result-object v13

    .line 46
    sget-object v0, Lkc/k;->A:Lkc/k;

    .line 47
    .line 48
    const/4 v1, 0x0

    .line 49
    new-array v1, v1, [Ljava/lang/String;

    .line 50
    .line 51
    invoke-static {v0, v1}, Lkc/l;->d(Lkc/k;[Ljava/lang/String;)Lkc/i;

    .line 52
    .line 53
    .line 54
    move-result-object v14

    .line 55
    sget-object v15, Lrb/E;->t:Lrb/E;

    .line 56
    .line 57
    sget-object v16, Lrb/t;->e:Lrb/u;

    .line 58
    .line 59
    const/4 v9, 0x0

    .line 60
    const/4 v10, 0x0

    .line 61
    move-object/from16 v8, p0

    .line 62
    .line 63
    invoke-virtual/range {v8 .. v16}, Lub/O;->u1(Lrb/c0;Lrb/c0;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lic/S;Lrb/E;Lrb/u;)Lub/O;

    .line 64
    .line 65
    .line 66
    return-void
.end method


# virtual methods
.method public A()Lrb/z$a;
    .locals 1

    .line 1
    new-instance v0, Lkc/c$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lkc/c$a;-><init>(Lkc/c;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public E0(Lrb/a$a;)Ljava/lang/Object;
    .locals 1

    .line 1
    const-string v0, "key"

    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 p1, 0x0

    return-object p1
.end method

.method public I0(Ljava/util/Collection;)V
    .locals 1

    .line 1
    const-string v0, "overriddenDescriptors"

    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public bridge synthetic O(Lrb/m;Lrb/E;Lrb/u;Lrb/b$a;Z)Lrb/b;
    .locals 0

    .line 1
    invoke-virtual/range {p0 .. p5}, Lkc/c;->r1(Lrb/m;Lrb/E;Lrb/u;Lrb/b$a;Z)Lrb/g0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method protected S0(Lrb/m;Lrb/z;Lrb/b$a;LQb/f;Lsb/h;Lrb/h0;)Lub/s;
    .locals 0

    .line 1
    const-string p2, "newOwner"

    invoke-static {p1, p2}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "kind"

    invoke-static {p3, p1}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "annotations"

    invoke-static {p5, p1}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "source"

    invoke-static {p6, p1}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0
.end method

.method public r1(Lrb/m;Lrb/E;Lrb/u;Lrb/b$a;Z)Lrb/g0;
    .locals 0

    .line 1
    const-string p5, "newOwner"

    invoke-static {p1, p5}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "modality"

    invoke-static {p2, p1}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "visibility"

    invoke-static {p3, p1}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "kind"

    invoke-static {p4, p1}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0
.end method

.method public s()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method
