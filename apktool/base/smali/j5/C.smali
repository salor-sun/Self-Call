.class public Lj5/C;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field protected a:Landroid/content/ContentResolver;

.field protected b:Landroid/content/res/Resources;

.field protected c:Landroid/content/res/AssetManager;

.field protected final d:Lm4/a;

.field protected final e:Lm5/c;

.field protected final f:Lm5/e;

.field protected final g:Lj5/n;

.field protected final h:Z

.field protected final i:Z

.field protected final j:Lj5/p;

.field protected final k:Lm4/i;

.field protected final l:Lj4/n;

.field protected final m:Lh5/x;

.field protected final n:Lh5/x;

.field protected final o:Lh5/k;

.field protected final p:Lh5/d;

.field protected final q:Lh5/d;

.field protected final r:Lg5/d;

.field protected final s:I

.field protected final t:I

.field protected u:Z

.field protected final v:Lj5/a;

.field protected final w:I

.field protected final x:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Lm4/a;Lm5/c;Lm5/e;Lj5/n;ZZLj5/p;Lm4/i;Lh5/x;Lh5/x;Lj4/n;Lh5/k;Lg5/d;IIZILj5/a;ZI)V
    .locals 2

    .line 1
    move/from16 v0, p21

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    iput-object v1, p0, Lj5/C;->a:Landroid/content/ContentResolver;

    .line 15
    .line 16
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    iput-object v1, p0, Lj5/C;->b:Landroid/content/res/Resources;

    .line 25
    .line 26
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {p1}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    iput-object p1, p0, Lj5/C;->c:Landroid/content/res/AssetManager;

    .line 35
    .line 36
    iput-object p2, p0, Lj5/C;->d:Lm4/a;

    .line 37
    .line 38
    iput-object p3, p0, Lj5/C;->e:Lm5/c;

    .line 39
    .line 40
    iput-object p4, p0, Lj5/C;->f:Lm5/e;

    .line 41
    .line 42
    iput-object p5, p0, Lj5/C;->g:Lj5/n;

    .line 43
    .line 44
    iput-boolean p6, p0, Lj5/C;->h:Z

    .line 45
    .line 46
    iput-boolean p7, p0, Lj5/C;->i:Z

    .line 47
    .line 48
    iput-object p8, p0, Lj5/C;->j:Lj5/p;

    .line 49
    .line 50
    iput-object p9, p0, Lj5/C;->k:Lm4/i;

    .line 51
    .line 52
    iput-object p10, p0, Lj5/C;->n:Lh5/x;

    .line 53
    .line 54
    iput-object p11, p0, Lj5/C;->m:Lh5/x;

    .line 55
    .line 56
    iput-object p12, p0, Lj5/C;->l:Lj4/n;

    .line 57
    .line 58
    iput-object p13, p0, Lj5/C;->o:Lh5/k;

    .line 59
    .line 60
    move-object/from16 p1, p14

    .line 61
    .line 62
    iput-object p1, p0, Lj5/C;->r:Lg5/d;

    .line 63
    .line 64
    new-instance p1, Lh5/d;

    .line 65
    .line 66
    invoke-direct {p1, v0}, Lh5/d;-><init>(I)V

    .line 67
    .line 68
    .line 69
    iput-object p1, p0, Lj5/C;->p:Lh5/d;

    .line 70
    .line 71
    new-instance p1, Lh5/d;

    .line 72
    .line 73
    invoke-direct {p1, v0}, Lh5/d;-><init>(I)V

    .line 74
    .line 75
    .line 76
    iput-object p1, p0, Lj5/C;->q:Lh5/d;

    .line 77
    .line 78
    move/from16 p1, p15

    .line 79
    .line 80
    iput p1, p0, Lj5/C;->s:I

    .line 81
    .line 82
    move/from16 p1, p16

    .line 83
    .line 84
    iput p1, p0, Lj5/C;->t:I

    .line 85
    .line 86
    move/from16 p1, p17

    .line 87
    .line 88
    iput-boolean p1, p0, Lj5/C;->u:Z

    .line 89
    .line 90
    move/from16 p1, p18

    .line 91
    .line 92
    iput p1, p0, Lj5/C;->w:I

    .line 93
    .line 94
    move-object/from16 p1, p19

    .line 95
    .line 96
    iput-object p1, p0, Lj5/C;->v:Lj5/a;

    .line 97
    .line 98
    move/from16 p1, p20

    .line 99
    .line 100
    iput-boolean p1, p0, Lj5/C;->x:Z

    .line 101
    .line 102
    return-void
.end method

.method public static a(Lcom/facebook/imagepipeline/producers/d0;)Lcom/facebook/imagepipeline/producers/a;
    .locals 1

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/facebook/imagepipeline/producers/a;-><init>(Lcom/facebook/imagepipeline/producers/d0;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static h(Lcom/facebook/imagepipeline/producers/d0;Lcom/facebook/imagepipeline/producers/d0;)Lcom/facebook/imagepipeline/producers/l;
    .locals 1

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/l;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/facebook/imagepipeline/producers/l;-><init>(Lcom/facebook/imagepipeline/producers/d0;Lcom/facebook/imagepipeline/producers/d0;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method


# virtual methods
.method public A(Lcom/facebook/imagepipeline/producers/d0;)Lcom/facebook/imagepipeline/producers/a0;
    .locals 3

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/a0;

    .line 2
    .line 3
    iget-object v1, p0, Lj5/C;->n:Lh5/x;

    .line 4
    .line 5
    iget-object v2, p0, Lj5/C;->o:Lh5/k;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2, p1}, Lcom/facebook/imagepipeline/producers/a0;-><init>(Lh5/x;Lh5/k;Lcom/facebook/imagepipeline/producers/d0;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public B(Lcom/facebook/imagepipeline/producers/d0;)Lcom/facebook/imagepipeline/producers/b0;
    .locals 3

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/b0;

    .line 2
    .line 3
    iget-object v1, p0, Lj5/C;->r:Lg5/d;

    .line 4
    .line 5
    iget-object v2, p0, Lj5/C;->j:Lj5/p;

    .line 6
    .line 7
    invoke-interface {v2}, Lj5/p;->e()Ljava/util/concurrent/Executor;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-direct {v0, p1, v1, v2}, Lcom/facebook/imagepipeline/producers/b0;-><init>(Lcom/facebook/imagepipeline/producers/d0;Lg5/d;Ljava/util/concurrent/Executor;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method

.method public C()Lcom/facebook/imagepipeline/producers/i0;
    .locals 4

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/i0;

    .line 2
    .line 3
    iget-object v1, p0, Lj5/C;->j:Lj5/p;

    .line 4
    .line 5
    invoke-interface {v1}, Lj5/p;->f()Ljava/util/concurrent/Executor;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object v2, p0, Lj5/C;->k:Lm4/i;

    .line 10
    .line 11
    iget-object v3, p0, Lj5/C;->a:Landroid/content/ContentResolver;

    .line 12
    .line 13
    invoke-direct {v0, v1, v2, v3}, Lcom/facebook/imagepipeline/producers/i0;-><init>(Ljava/util/concurrent/Executor;Lm4/i;Landroid/content/ContentResolver;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method public D(Lcom/facebook/imagepipeline/producers/d0;ZLw5/d;)Lcom/facebook/imagepipeline/producers/k0;
    .locals 6

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/k0;

    .line 2
    .line 3
    iget-object v1, p0, Lj5/C;->j:Lj5/p;

    .line 4
    .line 5
    invoke-interface {v1}, Lj5/p;->e()Ljava/util/concurrent/Executor;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object v2, p0, Lj5/C;->k:Lm4/i;

    .line 10
    .line 11
    move-object v3, p1

    .line 12
    move v4, p2

    .line 13
    move-object v5, p3

    .line 14
    invoke-direct/range {v0 .. v5}, Lcom/facebook/imagepipeline/producers/k0;-><init>(Ljava/util/concurrent/Executor;Lm4/i;Lcom/facebook/imagepipeline/producers/d0;ZLw5/d;)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public E(Lcom/facebook/imagepipeline/producers/d0;)Lcom/facebook/imagepipeline/producers/n0;
    .locals 1

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/n0;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lcom/facebook/imagepipeline/producers/n0;-><init>(Lcom/facebook/imagepipeline/producers/d0;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public F(Lcom/facebook/imagepipeline/producers/d0;)Lcom/facebook/imagepipeline/producers/r0;
    .locals 3

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/r0;

    .line 2
    .line 3
    iget-object v1, p0, Lj5/C;->j:Lj5/p;

    .line 4
    .line 5
    invoke-interface {v1}, Lj5/p;->a()Ljava/util/concurrent/Executor;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const/4 v2, 0x5

    .line 10
    invoke-direct {v0, v2, v1, p1}, Lcom/facebook/imagepipeline/producers/r0;-><init>(ILjava/util/concurrent/Executor;Lcom/facebook/imagepipeline/producers/d0;)V

    .line 11
    .line 12
    .line 13
    return-object v0
.end method

.method public G([Lcom/facebook/imagepipeline/producers/u0;)Lcom/facebook/imagepipeline/producers/t0;
    .locals 1

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/t0;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lcom/facebook/imagepipeline/producers/t0;-><init>([Lcom/facebook/imagepipeline/producers/u0;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public b(Lcom/facebook/imagepipeline/producers/d0;Lcom/facebook/imagepipeline/producers/p0;)Lcom/facebook/imagepipeline/producers/d0;
    .locals 1

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/o0;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, Lcom/facebook/imagepipeline/producers/o0;-><init>(Lcom/facebook/imagepipeline/producers/d0;Lcom/facebook/imagepipeline/producers/p0;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public c(Lcom/facebook/imagepipeline/producers/d0;)Lcom/facebook/imagepipeline/producers/g;
    .locals 3

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/g;

    .line 2
    .line 3
    iget-object v1, p0, Lj5/C;->n:Lh5/x;

    .line 4
    .line 5
    iget-object v2, p0, Lj5/C;->o:Lh5/k;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2, p1}, Lcom/facebook/imagepipeline/producers/g;-><init>(Lh5/x;Lh5/k;Lcom/facebook/imagepipeline/producers/d0;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public d(Lcom/facebook/imagepipeline/producers/d0;)Lcom/facebook/imagepipeline/producers/h;
    .locals 2

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/h;

    .line 2
    .line 3
    iget-object v1, p0, Lj5/C;->o:Lh5/k;

    .line 4
    .line 5
    invoke-direct {v0, v1, p1}, Lcom/facebook/imagepipeline/producers/h;-><init>(Lh5/k;Lcom/facebook/imagepipeline/producers/d0;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public e(Lcom/facebook/imagepipeline/producers/d0;)Lcom/facebook/imagepipeline/producers/i;
    .locals 3

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/i;

    .line 2
    .line 3
    iget-object v1, p0, Lj5/C;->n:Lh5/x;

    .line 4
    .line 5
    iget-object v2, p0, Lj5/C;->o:Lh5/k;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2, p1}, Lcom/facebook/imagepipeline/producers/i;-><init>(Lh5/x;Lh5/k;Lcom/facebook/imagepipeline/producers/d0;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public f(Lcom/facebook/imagepipeline/producers/d0;)Lcom/facebook/imagepipeline/producers/j;
    .locals 4

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/j;

    .line 2
    .line 3
    iget v1, p0, Lj5/C;->s:I

    .line 4
    .line 5
    iget v2, p0, Lj5/C;->t:I

    .line 6
    .line 7
    iget-boolean v3, p0, Lj5/C;->u:Z

    .line 8
    .line 9
    invoke-direct {v0, p1, v1, v2, v3}, Lcom/facebook/imagepipeline/producers/j;-><init>(Lcom/facebook/imagepipeline/producers/d0;IIZ)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public g(Lcom/facebook/imagepipeline/producers/d0;)Lcom/facebook/imagepipeline/producers/k;
    .locals 7

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/k;

    .line 2
    .line 3
    iget-object v1, p0, Lj5/C;->m:Lh5/x;

    .line 4
    .line 5
    iget-object v2, p0, Lj5/C;->l:Lj4/n;

    .line 6
    .line 7
    iget-object v3, p0, Lj5/C;->o:Lh5/k;

    .line 8
    .line 9
    iget-object v4, p0, Lj5/C;->p:Lh5/d;

    .line 10
    .line 11
    iget-object v5, p0, Lj5/C;->q:Lh5/d;

    .line 12
    .line 13
    move-object v6, p1

    .line 14
    invoke-direct/range {v0 .. v6}, Lcom/facebook/imagepipeline/producers/k;-><init>(Lh5/x;Lj4/n;Lh5/k;Lh5/d;Lh5/d;Lcom/facebook/imagepipeline/producers/d0;)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public i()Lcom/facebook/imagepipeline/producers/o;
    .locals 2

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/o;

    .line 2
    .line 3
    iget-object v1, p0, Lj5/C;->k:Lm4/i;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lcom/facebook/imagepipeline/producers/o;-><init>(Lm4/i;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public j(Lcom/facebook/imagepipeline/producers/d0;)Lcom/facebook/imagepipeline/producers/p;
    .locals 13

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/p;

    .line 2
    .line 3
    iget-object v1, p0, Lj5/C;->d:Lm4/a;

    .line 4
    .line 5
    iget-object v2, p0, Lj5/C;->j:Lj5/p;

    .line 6
    .line 7
    invoke-interface {v2}, Lj5/p;->d()Ljava/util/concurrent/Executor;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    iget-object v3, p0, Lj5/C;->e:Lm5/c;

    .line 12
    .line 13
    iget-object v4, p0, Lj5/C;->f:Lm5/e;

    .line 14
    .line 15
    iget-object v5, p0, Lj5/C;->g:Lj5/n;

    .line 16
    .line 17
    iget-boolean v6, p0, Lj5/C;->h:Z

    .line 18
    .line 19
    iget-boolean v7, p0, Lj5/C;->i:Z

    .line 20
    .line 21
    iget v9, p0, Lj5/C;->w:I

    .line 22
    .line 23
    iget-object v10, p0, Lj5/C;->v:Lj5/a;

    .line 24
    .line 25
    const/4 v11, 0x0

    .line 26
    sget-object v12, Lj4/o;->b:Lj4/n;

    .line 27
    .line 28
    move-object v8, p1

    .line 29
    invoke-direct/range {v0 .. v12}, Lcom/facebook/imagepipeline/producers/p;-><init>(Lm4/a;Ljava/util/concurrent/Executor;Lm5/c;Lm5/e;Lj5/n;ZZLcom/facebook/imagepipeline/producers/d0;ILj5/a;Ljava/lang/Runnable;Lj4/n;)V

    .line 30
    .line 31
    .line 32
    return-object v0
.end method

.method public k(Lcom/facebook/imagepipeline/producers/d0;)Lcom/facebook/imagepipeline/producers/s;
    .locals 2

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/s;

    .line 2
    .line 3
    iget-object v1, p0, Lj5/C;->j:Lj5/p;

    .line 4
    .line 5
    invoke-interface {v1}, Lj5/p;->c()Ljava/util/concurrent/ScheduledExecutorService;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-direct {v0, p1, v1}, Lcom/facebook/imagepipeline/producers/s;-><init>(Lcom/facebook/imagepipeline/producers/d0;Ljava/util/concurrent/ScheduledExecutorService;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public l(Lcom/facebook/imagepipeline/producers/d0;)Lcom/facebook/imagepipeline/producers/v;
    .locals 3

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/v;

    .line 2
    .line 3
    iget-object v1, p0, Lj5/C;->l:Lj4/n;

    .line 4
    .line 5
    iget-object v2, p0, Lj5/C;->o:Lh5/k;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2, p1}, Lcom/facebook/imagepipeline/producers/v;-><init>(Lj4/n;Lh5/k;Lcom/facebook/imagepipeline/producers/d0;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public m(Lcom/facebook/imagepipeline/producers/d0;)Lcom/facebook/imagepipeline/producers/w;
    .locals 3

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/w;

    .line 2
    .line 3
    iget-object v1, p0, Lj5/C;->l:Lj4/n;

    .line 4
    .line 5
    iget-object v2, p0, Lj5/C;->o:Lh5/k;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2, p1}, Lcom/facebook/imagepipeline/producers/w;-><init>(Lj4/n;Lh5/k;Lcom/facebook/imagepipeline/producers/d0;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public n(Lcom/facebook/imagepipeline/producers/d0;)Lcom/facebook/imagepipeline/producers/y;
    .locals 3

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/y;

    .line 2
    .line 3
    iget-object v1, p0, Lj5/C;->o:Lh5/k;

    .line 4
    .line 5
    iget-boolean v2, p0, Lj5/C;->x:Z

    .line 6
    .line 7
    invoke-direct {v0, v1, v2, p1}, Lcom/facebook/imagepipeline/producers/y;-><init>(Lh5/k;ZLcom/facebook/imagepipeline/producers/d0;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public o(Lcom/facebook/imagepipeline/producers/d0;)Lcom/facebook/imagepipeline/producers/d0;
    .locals 3

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/z;

    .line 2
    .line 3
    iget-object v1, p0, Lj5/C;->m:Lh5/x;

    .line 4
    .line 5
    iget-object v2, p0, Lj5/C;->o:Lh5/k;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2, p1}, Lcom/facebook/imagepipeline/producers/z;-><init>(Lh5/x;Lh5/k;Lcom/facebook/imagepipeline/producers/d0;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public p(Lcom/facebook/imagepipeline/producers/d0;)Lcom/facebook/imagepipeline/producers/A;
    .locals 6

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/A;

    .line 2
    .line 3
    iget-object v1, p0, Lj5/C;->l:Lj4/n;

    .line 4
    .line 5
    iget-object v2, p0, Lj5/C;->o:Lh5/k;

    .line 6
    .line 7
    iget-object v3, p0, Lj5/C;->p:Lh5/d;

    .line 8
    .line 9
    iget-object v4, p0, Lj5/C;->q:Lh5/d;

    .line 10
    .line 11
    move-object v5, p1

    .line 12
    invoke-direct/range {v0 .. v5}, Lcom/facebook/imagepipeline/producers/A;-><init>(Lj4/n;Lh5/k;Lh5/d;Lh5/d;Lcom/facebook/imagepipeline/producers/d0;)V

    .line 13
    .line 14
    .line 15
    return-object v0
.end method

.method public q()Lcom/facebook/imagepipeline/producers/H;
    .locals 4

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/H;

    .line 2
    .line 3
    iget-object v1, p0, Lj5/C;->j:Lj5/p;

    .line 4
    .line 5
    invoke-interface {v1}, Lj5/p;->f()Ljava/util/concurrent/Executor;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object v2, p0, Lj5/C;->k:Lm4/i;

    .line 10
    .line 11
    iget-object v3, p0, Lj5/C;->c:Landroid/content/res/AssetManager;

    .line 12
    .line 13
    invoke-direct {v0, v1, v2, v3}, Lcom/facebook/imagepipeline/producers/H;-><init>(Ljava/util/concurrent/Executor;Lm4/i;Landroid/content/res/AssetManager;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method public r()Lcom/facebook/imagepipeline/producers/I;
    .locals 4

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/I;

    .line 2
    .line 3
    iget-object v1, p0, Lj5/C;->j:Lj5/p;

    .line 4
    .line 5
    invoke-interface {v1}, Lj5/p;->f()Ljava/util/concurrent/Executor;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object v2, p0, Lj5/C;->k:Lm4/i;

    .line 10
    .line 11
    iget-object v3, p0, Lj5/C;->a:Landroid/content/ContentResolver;

    .line 12
    .line 13
    invoke-direct {v0, v1, v2, v3}, Lcom/facebook/imagepipeline/producers/I;-><init>(Ljava/util/concurrent/Executor;Lm4/i;Landroid/content/ContentResolver;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method public s()Lcom/facebook/imagepipeline/producers/J;
    .locals 4

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/J;

    .line 2
    .line 3
    iget-object v1, p0, Lj5/C;->j:Lj5/p;

    .line 4
    .line 5
    invoke-interface {v1}, Lj5/p;->f()Ljava/util/concurrent/Executor;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object v2, p0, Lj5/C;->k:Lm4/i;

    .line 10
    .line 11
    iget-object v3, p0, Lj5/C;->a:Landroid/content/ContentResolver;

    .line 12
    .line 13
    invoke-direct {v0, v1, v2, v3}, Lcom/facebook/imagepipeline/producers/J;-><init>(Ljava/util/concurrent/Executor;Lm4/i;Landroid/content/ContentResolver;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method public t()Lcom/facebook/imagepipeline/producers/LocalExifThumbnailProducer;
    .locals 4

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/LocalExifThumbnailProducer;

    .line 2
    .line 3
    iget-object v1, p0, Lj5/C;->j:Lj5/p;

    .line 4
    .line 5
    invoke-interface {v1}, Lj5/p;->g()Ljava/util/concurrent/Executor;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object v2, p0, Lj5/C;->k:Lm4/i;

    .line 10
    .line 11
    iget-object v3, p0, Lj5/C;->a:Landroid/content/ContentResolver;

    .line 12
    .line 13
    invoke-direct {v0, v1, v2, v3}, Lcom/facebook/imagepipeline/producers/LocalExifThumbnailProducer;-><init>(Ljava/util/concurrent/Executor;Lm4/i;Landroid/content/ContentResolver;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method public u()Lcom/facebook/imagepipeline/producers/M;
    .locals 3

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/M;

    .line 2
    .line 3
    iget-object v1, p0, Lj5/C;->j:Lj5/p;

    .line 4
    .line 5
    invoke-interface {v1}, Lj5/p;->f()Ljava/util/concurrent/Executor;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object v2, p0, Lj5/C;->k:Lm4/i;

    .line 10
    .line 11
    invoke-direct {v0, v1, v2}, Lcom/facebook/imagepipeline/producers/M;-><init>(Ljava/util/concurrent/Executor;Lm4/i;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method

.method public v()Lcom/facebook/imagepipeline/producers/N;
    .locals 4

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/N;

    .line 2
    .line 3
    iget-object v1, p0, Lj5/C;->j:Lj5/p;

    .line 4
    .line 5
    invoke-interface {v1}, Lj5/p;->f()Ljava/util/concurrent/Executor;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object v2, p0, Lj5/C;->k:Lm4/i;

    .line 10
    .line 11
    iget-object v3, p0, Lj5/C;->b:Landroid/content/res/Resources;

    .line 12
    .line 13
    invoke-direct {v0, v1, v2, v3}, Lcom/facebook/imagepipeline/producers/N;-><init>(Ljava/util/concurrent/Executor;Lm4/i;Landroid/content/res/Resources;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method public w()Lcom/facebook/imagepipeline/producers/S;
    .locals 3

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/S;

    .line 2
    .line 3
    iget-object v1, p0, Lj5/C;->j:Lj5/p;

    .line 4
    .line 5
    invoke-interface {v1}, Lj5/p;->e()Ljava/util/concurrent/Executor;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object v2, p0, Lj5/C;->a:Landroid/content/ContentResolver;

    .line 10
    .line 11
    invoke-direct {v0, v1, v2}, Lcom/facebook/imagepipeline/producers/S;-><init>(Ljava/util/concurrent/Executor;Landroid/content/ContentResolver;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method

.method public x()Lcom/facebook/imagepipeline/producers/T;
    .locals 3

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/T;

    .line 2
    .line 3
    iget-object v1, p0, Lj5/C;->j:Lj5/p;

    .line 4
    .line 5
    invoke-interface {v1}, Lj5/p;->f()Ljava/util/concurrent/Executor;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object v2, p0, Lj5/C;->a:Landroid/content/ContentResolver;

    .line 10
    .line 11
    invoke-direct {v0, v1, v2}, Lcom/facebook/imagepipeline/producers/T;-><init>(Ljava/util/concurrent/Executor;Landroid/content/ContentResolver;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method

.method public y(Lcom/facebook/imagepipeline/producers/X;)Lcom/facebook/imagepipeline/producers/d0;
    .locals 3

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/W;

    .line 2
    .line 3
    iget-object v1, p0, Lj5/C;->k:Lm4/i;

    .line 4
    .line 5
    iget-object v2, p0, Lj5/C;->d:Lm4/a;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2, p1}, Lcom/facebook/imagepipeline/producers/W;-><init>(Lm4/i;Lm4/a;Lcom/facebook/imagepipeline/producers/X;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public z(Lcom/facebook/imagepipeline/producers/d0;)Lcom/facebook/imagepipeline/producers/Y;
    .locals 6

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/Y;

    .line 2
    .line 3
    iget-object v1, p0, Lj5/C;->l:Lj4/n;

    .line 4
    .line 5
    iget-object v2, p0, Lj5/C;->o:Lh5/k;

    .line 6
    .line 7
    iget-object v3, p0, Lj5/C;->k:Lm4/i;

    .line 8
    .line 9
    iget-object v4, p0, Lj5/C;->d:Lm4/a;

    .line 10
    .line 11
    move-object v5, p1

    .line 12
    invoke-direct/range {v0 .. v5}, Lcom/facebook/imagepipeline/producers/Y;-><init>(Lj4/n;Lh5/k;Lm4/i;Lm4/a;Lcom/facebook/imagepipeline/producers/d0;)V

    .line 13
    .line 14
    .line 15
    return-object v0
.end method
