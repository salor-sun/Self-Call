.class public final Lgc/c;
.super Lub/i;
.source "SourceFile"

# interfaces
.implements Lgc/b;


# instance fields
.field private final V:LLb/e;

.field private final W:LNb/d;

.field private final X:LNb/h;

.field private final Y:LNb/i;

.field private final Z:Lgc/s;


# direct methods
.method public constructor <init>(Lrb/e;Lrb/l;Lsb/h;ZLrb/b$a;LLb/e;LNb/d;LNb/h;LNb/i;Lgc/s;Lrb/h0;)V
    .locals 11

    move-object/from16 v7, p6

    move-object/from16 v8, p7

    move-object/from16 v9, p8

    move-object/from16 v10, p9

    const-string v0, "containingDeclaration"

    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "annotations"

    invoke-static {p3, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "kind"

    move-object/from16 v5, p5

    invoke-static {v5, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "proto"

    invoke-static {v7, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "nameResolver"

    invoke-static {v8, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "typeTable"

    invoke-static {v9, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "versionRequirementTable"

    invoke-static {v10, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    if-nez p11, :cond_0

    .line 2
    sget-object v0, Lrb/h0;->a:Lrb/h0;

    move-object v6, v0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move v4, p4

    move-object v0, p0

    goto :goto_0

    :cond_0
    move-object/from16 v6, p11

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move v4, p4

    :goto_0
    invoke-direct/range {v0 .. v6}, Lub/i;-><init>(Lrb/e;Lrb/l;Lsb/h;ZLrb/b$a;Lrb/h0;)V

    .line 3
    iput-object v7, p0, Lgc/c;->V:LLb/e;

    .line 4
    iput-object v8, p0, Lgc/c;->W:LNb/d;

    .line 5
    iput-object v9, p0, Lgc/c;->X:LNb/h;

    .line 6
    iput-object v10, p0, Lgc/c;->Y:LNb/i;

    move-object/from16 v1, p10

    .line 7
    iput-object v1, p0, Lgc/c;->Z:Lgc/s;

    return-void
.end method

.method public synthetic constructor <init>(Lrb/e;Lrb/l;Lsb/h;ZLrb/b$a;LLb/e;LNb/d;LNb/h;LNb/i;Lgc/s;Lrb/h0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 13

    move/from16 v0, p12

    and-int/lit16 v0, v0, 0x400

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    move-object v12, v0

    :goto_0
    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object/from16 v4, p3

    move/from16 v5, p4

    move-object/from16 v6, p5

    move-object/from16 v7, p6

    move-object/from16 v8, p7

    move-object/from16 v9, p8

    move-object/from16 v10, p9

    move-object/from16 v11, p10

    goto :goto_1

    :cond_0
    move-object/from16 v12, p11

    goto :goto_0

    .line 1
    :goto_1
    invoke-direct/range {v1 .. v12}, Lgc/c;-><init>(Lrb/e;Lrb/l;Lsb/h;ZLrb/b$a;LLb/e;LNb/d;LNb/h;LNb/i;Lgc/s;Lrb/h0;)V

    return-void
.end method


# virtual methods
.method public A1()LLb/e;
    .locals 1

    .line 1
    iget-object v0, p0, Lgc/c;->V:LLb/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public B1()LNb/i;
    .locals 1

    .line 1
    iget-object v0, p0, Lgc/c;->Y:LNb/i;

    .line 2
    .line 3
    return-object v0
.end method

.method public I()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public K()LNb/h;
    .locals 1

    .line 1
    iget-object v0, p0, Lgc/c;->X:LNb/h;

    .line 2
    .line 3
    return-object v0
.end method

.method public N()LNb/d;
    .locals 1

    .line 1
    iget-object v0, p0, Lgc/c;->W:LNb/d;

    .line 2
    .line 3
    return-object v0
.end method

.method public P()Lgc/s;
    .locals 1

    .line 1
    iget-object v0, p0, Lgc/c;->Z:Lgc/s;

    .line 2
    .line 3
    return-object v0
.end method

.method public bridge synthetic S0(Lrb/m;Lrb/z;Lrb/b$a;LQb/f;Lsb/h;Lrb/h0;)Lub/s;
    .locals 0

    .line 1
    invoke-virtual/range {p0 .. p6}, Lgc/c;->z1(Lrb/m;Lrb/z;Lrb/b$a;LQb/f;Lsb/h;Lrb/h0;)Lgc/c;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic k0()LSb/p;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lgc/c;->A1()LLb/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public s()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public v()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public bridge synthetic v1(Lrb/m;Lrb/z;Lrb/b$a;LQb/f;Lsb/h;Lrb/h0;)Lub/i;
    .locals 0

    .line 1
    invoke-virtual/range {p0 .. p6}, Lgc/c;->z1(Lrb/m;Lrb/z;Lrb/b$a;LQb/f;Lsb/h;Lrb/h0;)Lgc/c;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public z()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method protected z1(Lrb/m;Lrb/z;Lrb/b$a;LQb/f;Lsb/h;Lrb/h0;)Lgc/c;
    .locals 13

    .line 1
    const-string v0, "newOwner"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "kind"

    .line 7
    .line 8
    move-object/from16 v6, p3

    .line 9
    .line 10
    invoke-static {v6, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    const-string v0, "annotations"

    .line 14
    .line 15
    move-object/from16 v4, p5

    .line 16
    .line 17
    invoke-static {v4, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    const-string v0, "source"

    .line 21
    .line 22
    move-object/from16 v12, p6

    .line 23
    .line 24
    invoke-static {v12, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    new-instance v1, Lgc/c;

    .line 28
    .line 29
    move-object v2, p1

    .line 30
    check-cast v2, Lrb/e;

    .line 31
    .line 32
    move-object v3, p2

    .line 33
    check-cast v3, Lrb/l;

    .line 34
    .line 35
    iget-boolean v5, p0, Lub/i;->U:Z

    .line 36
    .line 37
    invoke-virtual {p0}, Lgc/c;->A1()LLb/e;

    .line 38
    .line 39
    .line 40
    move-result-object v7

    .line 41
    invoke-virtual {p0}, Lgc/c;->N()LNb/d;

    .line 42
    .line 43
    .line 44
    move-result-object v8

    .line 45
    invoke-virtual {p0}, Lgc/c;->K()LNb/h;

    .line 46
    .line 47
    .line 48
    move-result-object v9

    .line 49
    invoke-virtual {p0}, Lgc/c;->B1()LNb/i;

    .line 50
    .line 51
    .line 52
    move-result-object v10

    .line 53
    invoke-virtual {p0}, Lgc/c;->P()Lgc/s;

    .line 54
    .line 55
    .line 56
    move-result-object v11

    .line 57
    invoke-direct/range {v1 .. v12}, Lgc/c;-><init>(Lrb/e;Lrb/l;Lsb/h;ZLrb/b$a;LLb/e;LNb/d;LNb/h;LNb/i;Lgc/s;Lrb/h0;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p0}, Lub/s;->X0()Z

    .line 61
    .line 62
    .line 63
    move-result p1

    .line 64
    invoke-virtual {v1, p1}, Lub/s;->f1(Z)V

    .line 65
    .line 66
    .line 67
    return-object v1
.end method
