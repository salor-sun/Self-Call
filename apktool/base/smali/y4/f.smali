.class public Ly4/f;
.super LC4/b;
.source "SourceFile"


# instance fields
.field private final t:Lj5/t;

.field private final u:Ly4/h;

.field private v:Lj4/f;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ly4/h;Lj5/t;Ljava/util/Set;Ljava/util/Set;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p4, p5}, LC4/b;-><init>(Landroid/content/Context;Ljava/util/Set;Ljava/util/Set;)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Ly4/f;->t:Lj5/t;

    .line 5
    .line 6
    iput-object p2, p0, Ly4/f;->u:Ly4/h;

    .line 7
    .line 8
    return-void
.end method

.method public static F(LC4/b$c;)Lu5/b$c;
    .locals 3

    .line 1
    sget-object v0, Ly4/f$a;->a:[I

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    aget v0, v0, v1

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    if-eq v0, v1, :cond_2

    .line 11
    .line 12
    const/4 v1, 0x2

    .line 13
    if-eq v0, v1, :cond_1

    .line 14
    .line 15
    const/4 v1, 0x3

    .line 16
    if-ne v0, v1, :cond_0

    .line 17
    .line 18
    sget-object p0, Lu5/b$c;->u:Lu5/b$c;

    .line 19
    .line 20
    return-object p0

    .line 21
    :cond_0
    new-instance v0, Ljava/lang/RuntimeException;

    .line 22
    .line 23
    new-instance v1, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 26
    .line 27
    .line 28
    const-string v2, "Cache level"

    .line 29
    .line 30
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    const-string p0, "is not supported. "

    .line 37
    .line 38
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    invoke-direct {v0, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    throw v0

    .line 49
    :cond_1
    sget-object p0, Lu5/b$c;->s:Lu5/b$c;

    .line 50
    .line 51
    return-object p0

    .line 52
    :cond_2
    sget-object p0, Lu5/b$c;->r:Lu5/b$c;

    .line 53
    .line 54
    return-object p0
.end method

.method private G()Ld4/d;
    .locals 3

    .line 1
    invoke-virtual {p0}, LC4/b;->l()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lu5/b;

    .line 6
    .line 7
    iget-object v1, p0, Ly4/f;->t:Lj5/t;

    .line 8
    .line 9
    invoke-virtual {v1}, Lj5/t;->p()Lh5/k;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    invoke-virtual {v0}, Lu5/b;->l()Lu5/d;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    if-eqz v2, :cond_0

    .line 22
    .line 23
    invoke-virtual {p0}, LC4/b;->d()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-interface {v1, v0, v2}, Lh5/k;->c(Lu5/b;Ljava/lang/Object;)Ld4/d;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    return-object v0

    .line 32
    :cond_0
    invoke-virtual {p0}, LC4/b;->d()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    invoke-interface {v1, v0, v2}, Lh5/k;->b(Lu5/b;Ljava/lang/Object;)Ld4/d;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    return-object v0

    .line 41
    :cond_1
    const/4 v0, 0x0

    .line 42
    return-object v0
.end method


# virtual methods
.method protected H(LI4/a;Ljava/lang/String;Lu5/b;Ljava/lang/Object;LC4/b$c;)Lt4/c;
    .locals 6

    .line 1
    iget-object v0, p0, Ly4/f;->t:Lj5/t;

    .line 2
    .line 3
    invoke-static {p5}, Ly4/f;->F(LC4/b$c;)Lu5/b$c;

    .line 4
    .line 5
    .line 6
    move-result-object v3

    .line 7
    invoke-virtual {p0, p1}, Ly4/f;->I(LI4/a;)Lq5/e;

    .line 8
    .line 9
    .line 10
    move-result-object v4

    .line 11
    move-object v5, p2

    .line 12
    move-object v1, p3

    .line 13
    move-object v2, p4

    .line 14
    invoke-virtual/range {v0 .. v5}, Lj5/t;->l(Lu5/b;Ljava/lang/Object;Lu5/b$c;Lq5/e;Ljava/lang/String;)Lt4/c;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method protected I(LI4/a;)Lq5/e;
    .locals 1

    .line 1
    instance-of v0, p1, Ly4/e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Ly4/e;

    .line 6
    .line 7
    invoke-virtual {p1}, Ly4/e;->q0()Lq5/e;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    return-object p1
.end method

.method protected J()Ly4/e;
    .locals 7

    .line 1
    invoke-static {}, Lv5/b;->d()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const-string v0, "PipelineDraweeControllerBuilder#obtainController"

    .line 8
    .line 9
    invoke-static {v0}, Lv5/b;->a(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    :try_start_0
    invoke-virtual {p0}, LC4/b;->n()LI4/a;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-static {}, LC4/b;->c()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    instance-of v1, v0, Ly4/e;

    .line 21
    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    check-cast v0, Ly4/e;

    .line 25
    .line 26
    :goto_0
    move-object v1, v0

    .line 27
    goto :goto_1

    .line 28
    :catchall_0
    move-exception v0

    .line 29
    goto :goto_2

    .line 30
    :cond_1
    iget-object v0, p0, Ly4/f;->u:Ly4/h;

    .line 31
    .line 32
    invoke-virtual {v0}, Ly4/h;->c()Ly4/e;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    goto :goto_0

    .line 37
    :goto_1
    invoke-virtual {p0, v1, v3}, LC4/b;->w(LI4/a;Ljava/lang/String;)Lj4/n;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    invoke-direct {p0}, Ly4/f;->G()Ld4/d;

    .line 42
    .line 43
    .line 44
    move-result-object v4

    .line 45
    invoke-virtual {p0}, LC4/b;->d()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v5

    .line 49
    iget-object v6, p0, Ly4/f;->v:Lj4/f;

    .line 50
    .line 51
    invoke-virtual/range {v1 .. v6}, Ly4/e;->s0(Lj4/n;Ljava/lang/String;Ld4/d;Ljava/lang/Object;Lj4/f;)V

    .line 52
    .line 53
    .line 54
    const/4 v0, 0x0

    .line 55
    invoke-virtual {v1, v0, p0}, Ly4/e;->t0(LV4/g;LC4/b;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 56
    .line 57
    .line 58
    invoke-static {}, Lv5/b;->d()Z

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    if-eqz v0, :cond_2

    .line 63
    .line 64
    invoke-static {}, Lv5/b;->b()V

    .line 65
    .line 66
    .line 67
    :cond_2
    return-object v1

    .line 68
    :goto_2
    invoke-static {}, Lv5/b;->d()Z

    .line 69
    .line 70
    .line 71
    move-result v1

    .line 72
    if-eqz v1, :cond_3

    .line 73
    .line 74
    invoke-static {}, Lv5/b;->b()V

    .line 75
    .line 76
    .line 77
    :cond_3
    throw v0
.end method

.method public K(LV4/g;)Ly4/f;
    .locals 0

    .line 1
    invoke-virtual {p0}, LC4/b;->p()LC4/b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Ly4/f;

    .line 6
    .line 7
    return-object p1
.end method

.method protected bridge synthetic g(LI4/a;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;LC4/b$c;)Lt4/c;
    .locals 0

    .line 1
    check-cast p3, Lu5/b;

    .line 2
    .line 3
    invoke-virtual/range {p0 .. p5}, Ly4/f;->H(LI4/a;Ljava/lang/String;Lu5/b;Ljava/lang/Object;LC4/b$c;)Lt4/c;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method protected bridge synthetic v()LC4/a;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ly4/f;->J()Ly4/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
