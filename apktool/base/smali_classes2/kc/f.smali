.class public final Lkc/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lrb/Z;


# instance fields
.field private final synthetic q:Lub/K;


# direct methods
.method public constructor <init>()V
    .locals 21

    .line 1
    invoke-direct/range {p0 .. p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lkc/l;->a:Lkc/l;

    .line 5
    .line 6
    invoke-virtual {v0}, Lkc/l;->h()Lkc/a;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    sget-object v2, Lsb/h;->m:Lsb/h$a;

    .line 11
    .line 12
    invoke-virtual {v2}, Lsb/h$a;->b()Lsb/h;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    sget-object v3, Lrb/E;->t:Lrb/E;

    .line 17
    .line 18
    sget-object v4, Lrb/t;->e:Lrb/u;

    .line 19
    .line 20
    sget-object v5, Lkc/b;->v:Lkc/b;

    .line 21
    .line 22
    invoke-virtual {v5}, Lkc/b;->f()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v5

    .line 26
    invoke-static {v5}, LQb/f;->o(Ljava/lang/String;)LQb/f;

    .line 27
    .line 28
    .line 29
    move-result-object v6

    .line 30
    sget-object v7, Lrb/b$a;->q:Lrb/b$a;

    .line 31
    .line 32
    sget-object v8, Lrb/h0;->a:Lrb/h0;

    .line 33
    .line 34
    const/4 v13, 0x0

    .line 35
    const/4 v14, 0x0

    .line 36
    const/4 v5, 0x1

    .line 37
    const/4 v9, 0x0

    .line 38
    const/4 v10, 0x0

    .line 39
    const/4 v11, 0x0

    .line 40
    const/4 v12, 0x0

    .line 41
    invoke-static/range {v1 .. v14}, Lub/K;->V0(Lrb/m;Lsb/h;Lrb/E;Lrb/u;ZLQb/f;Lrb/b$a;Lrb/h0;ZZZZZZ)Lub/K;

    .line 42
    .line 43
    .line 44
    move-result-object v15

    .line 45
    invoke-virtual {v0}, Lkc/l;->k()Lic/S;

    .line 46
    .line 47
    .line 48
    move-result-object v16

    .line 49
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 50
    .line 51
    .line 52
    move-result-object v17

    .line 53
    const/16 v19, 0x0

    .line 54
    .line 55
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 56
    .line 57
    .line 58
    move-result-object v20

    .line 59
    const/16 v18, 0x0

    .line 60
    .line 61
    invoke-virtual/range {v15 .. v20}, Lub/K;->i1(Lic/S;Ljava/util/List;Lrb/c0;Lrb/c0;Ljava/util/List;)V

    .line 62
    .line 63
    .line 64
    move-object/from16 v0, p0

    .line 65
    .line 66
    iput-object v15, v0, Lkc/f;->q:Lub/K;

    .line 67
    .line 68
    return-void
.end method


# virtual methods
.method public A0()Lrb/w;
    .locals 1

    .line 1
    iget-object v0, p0, Lkc/f;->q:Lub/K;

    .line 2
    .line 3
    invoke-virtual {v0}, Lub/K;->A0()Lrb/w;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public B()Ljava/util/List;
    .locals 2

    .line 1
    iget-object v0, p0, Lkc/f;->q:Lub/K;

    .line 2
    .line 3
    invoke-virtual {v0}, Lub/K;->B()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "getAccessors(...)"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public B0()Ljava/util/List;
    .locals 2

    .line 1
    iget-object v0, p0, Lkc/f;->q:Lub/K;

    .line 2
    .line 3
    invoke-virtual {v0}, Lub/K;->B0()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "getContextReceiverParameters(...)"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public C0()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lkc/f;->q:Lub/K;

    .line 2
    .line 3
    invoke-virtual {v0}, Lub/K;->C0()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public E0(Lrb/a$a;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lkc/f;->q:Lub/K;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lub/K;->E0(Lrb/a$a;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public H()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lkc/f;->q:Lub/K;

    .line 2
    .line 3
    invoke-virtual {v0}, Lub/K;->H()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public I0(Ljava/util/Collection;)V
    .locals 1

    .line 1
    const-string v0, "overriddenDescriptors"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lkc/f;->q:Lub/K;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lub/K;->I0(Ljava/util/Collection;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public O(Lrb/m;Lrb/E;Lrb/u;Lrb/b$a;Z)Lrb/b;
    .locals 6

    .line 1
    iget-object v0, p0, Lkc/f;->q:Lub/K;

    .line 2
    .line 3
    move-object v1, p1

    .line 4
    move-object v2, p2

    .line 5
    move-object v3, p3

    .line 6
    move-object v4, p4

    .line 7
    move v5, p5

    .line 8
    invoke-virtual/range {v0 .. v5}, Lub/K;->U0(Lrb/m;Lrb/E;Lrb/u;Lrb/b$a;Z)Lrb/Z;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    const-string p2, "copy(...)"

    .line 13
    .line 14
    invoke-static {p1, p2}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    return-object p1
.end method

.method public Q()Lrb/c0;
    .locals 1

    .line 1
    iget-object v0, p0, Lkc/f;->q:Lub/K;

    .line 2
    .line 3
    invoke-virtual {v0}, Lub/K;->Q()Lrb/c0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public S()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lkc/f;->q:Lub/K;

    .line 2
    .line 3
    invoke-virtual {v0}, Lub/Y;->S()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public T()Lrb/c0;
    .locals 1

    .line 1
    iget-object v0, p0, Lkc/f;->q:Lub/K;

    .line 2
    .line 3
    invoke-virtual {v0}, Lub/K;->T()Lrb/c0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public U(Lrb/o;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lkc/f;->q:Lub/K;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lub/K;->U(Lrb/o;Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public V()Lrb/w;
    .locals 1

    .line 1
    iget-object v0, p0, Lkc/f;->q:Lub/K;

    .line 2
    .line 3
    invoke-virtual {v0}, Lub/K;->V()Lrb/w;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public a()Lrb/Z;
    .locals 2

    .line 1
    iget-object v0, p0, Lkc/f;->q:Lub/K;

    invoke-virtual {v0}, Lub/K;->a()Lrb/Z;

    move-result-object v0

    const-string v1, "getOriginal(...)"

    invoke-static {v0, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method

.method public bridge synthetic a()Lrb/a;
    .locals 1

    .line 2
    invoke-virtual {p0}, Lkc/f;->a()Lrb/Z;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic a()Lrb/b;
    .locals 1

    .line 3
    invoke-virtual {p0}, Lkc/f;->a()Lrb/Z;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic a()Lrb/m;
    .locals 1

    .line 4
    invoke-virtual {p0}, Lkc/f;->a()Lrb/Z;

    move-result-object v0

    return-object v0
.end method

.method public b()Lrb/m;
    .locals 2

    .line 1
    iget-object v0, p0, Lkc/f;->q:Lub/K;

    .line 2
    .line 3
    invoke-virtual {v0}, Lub/n;->b()Lrb/m;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "getContainingDeclaration(...)"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public c(Lic/G0;)Lrb/Z;
    .locals 1

    .line 1
    const-string v0, "substitutor"

    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lkc/f;->q:Lub/K;

    invoke-virtual {v0, p1}, Lub/K;->c(Lic/G0;)Lrb/Z;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic c(Lic/G0;)Lrb/n;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lkc/f;->c(Lic/G0;)Lrb/Z;

    move-result-object p1

    return-object p1
.end method

.method public c0()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lkc/f;->q:Lub/K;

    .line 2
    .line 3
    invoke-virtual {v0}, Lub/K;->c0()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public d()Ljava/util/Collection;
    .locals 2

    .line 1
    iget-object v0, p0, Lkc/f;->q:Lub/K;

    .line 2
    .line 3
    invoke-virtual {v0}, Lub/K;->d()Ljava/util/Collection;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "getOverriddenDescriptors(...)"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public e()Lic/S;
    .locals 1

    .line 1
    iget-object v0, p0, Lkc/f;->q:Lub/K;

    .line 2
    .line 3
    invoke-virtual {v0}, Lub/K;->e()Lic/S;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public g()Lrb/u;
    .locals 2

    .line 1
    iget-object v0, p0, Lkc/f;->q:Lub/K;

    .line 2
    .line 3
    invoke-virtual {v0}, Lub/K;->g()Lrb/u;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "getVisibility(...)"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public g0()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lkc/f;->q:Lub/K;

    .line 2
    .line 3
    invoke-virtual {v0}, Lub/K;->g0()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getAnnotations()Lsb/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lkc/f;->q:Lub/K;

    .line 2
    .line 3
    invoke-virtual {v0}, Lsb/b;->getAnnotations()Lsb/h;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "<get-annotations>(...)"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public getName()LQb/f;
    .locals 2

    .line 1
    iget-object v0, p0, Lkc/f;->q:Lub/K;

    .line 2
    .line 3
    invoke-virtual {v0}, Lub/m;->getName()LQb/f;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "getName(...)"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public getType()Lic/S;
    .locals 2

    .line 1
    iget-object v0, p0, Lkc/f;->q:Lub/K;

    .line 2
    .line 3
    invoke-virtual {v0}, Lub/X;->getType()Lic/S;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "getType(...)"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public getTypeParameters()Ljava/util/List;
    .locals 2

    .line 1
    iget-object v0, p0, Lkc/f;->q:Lub/K;

    .line 2
    .line 3
    invoke-virtual {v0}, Lub/K;->getTypeParameters()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "getTypeParameters(...)"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public h()Lrb/a0;
    .locals 1

    .line 1
    iget-object v0, p0, Lkc/f;->q:Lub/K;

    .line 2
    .line 3
    invoke-virtual {v0}, Lub/K;->Y0()Lub/L;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public j()Lrb/b0;
    .locals 1

    .line 1
    iget-object v0, p0, Lkc/f;->q:Lub/K;

    .line 2
    .line 3
    invoke-virtual {v0}, Lub/K;->j()Lrb/b0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public k()Ljava/util/List;
    .locals 2

    .line 1
    iget-object v0, p0, Lkc/f;->q:Lub/K;

    .line 2
    .line 3
    invoke-virtual {v0}, Lub/X;->k()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "getValueParameters(...)"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public l()Lrb/b$a;
    .locals 2

    .line 1
    iget-object v0, p0, Lkc/f;->q:Lub/K;

    .line 2
    .line 3
    invoke-virtual {v0}, Lub/K;->l()Lrb/b$a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "getKind(...)"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public l0()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lkc/f;->q:Lub/K;

    .line 2
    .line 3
    invoke-virtual {v0}, Lub/X;->l0()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public m()Lrb/h0;
    .locals 2

    .line 1
    iget-object v0, p0, Lkc/f;->q:Lub/K;

    .line 2
    .line 3
    invoke-virtual {v0}, Lub/n;->m()Lrb/h0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "getSource(...)"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public o0()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lkc/f;->q:Lub/K;

    .line 2
    .line 3
    invoke-virtual {v0}, Lub/K;->o0()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public s0()LWb/g;
    .locals 1

    .line 1
    iget-object v0, p0, Lkc/f;->q:Lub/K;

    .line 2
    .line 3
    invoke-virtual {v0}, Lub/Y;->s0()LWb/g;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public v()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lkc/f;->q:Lub/K;

    .line 2
    .line 3
    invoke-virtual {v0}, Lub/K;->v()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public w()Lrb/E;
    .locals 2

    .line 1
    iget-object v0, p0, Lkc/f;->q:Lub/K;

    .line 2
    .line 3
    invoke-virtual {v0}, Lub/K;->w()Lrb/E;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "getModality(...)"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method
