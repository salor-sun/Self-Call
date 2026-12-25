.class public final Lj5/u$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lj5/u;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field private A:Z

.field private B:Le4/d;

.field private C:Lj5/q;

.field private D:Lj4/n;

.field private E:I

.field private final F:Lj5/x$a;

.field private G:Z

.field private H:Ll5/a;

.field private I:Lh5/x;

.field private J:Lh5/x;

.field private K:Lh4/g;

.field private L:Lh5/a;

.field private M:Ljava/util/Map;

.field private a:Landroid/graphics/Bitmap$Config;

.field private b:Lj4/n;

.field private c:Lh5/n$b;

.field private d:Lh5/x$a;

.field private e:Lh5/x$a;

.field private f:Lh5/k;

.field private final g:Landroid/content/Context;

.field private h:Lj5/n;

.field private i:Lj4/n;

.field private j:Lj5/p;

.field private k:Lh5/t;

.field private l:Lm5/c;

.field private m:Lj4/n;

.field private n:Lw5/d;

.field private o:Ljava/lang/Integer;

.field private p:Lj4/n;

.field private q:Le4/d;

.field private r:Lm4/d;

.field private s:Ljava/lang/Integer;

.field private t:Lcom/facebook/imagepipeline/producers/X;

.field private u:Lg5/d;

.field private v:Lr5/D;

.field private w:Lm5/e;

.field private x:Ljava/util/Set;

.field private y:Ljava/util/Set;

.field private z:Ljava/util/Set;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    sget-object v0, Lj5/n;->r:Lj5/n;

    .line 10
    .line 11
    iput-object v0, p0, Lj5/u$a;->h:Lj5/n;

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    iput-boolean v0, p0, Lj5/u$a;->A:Z

    .line 15
    .line 16
    const/4 v1, -0x1

    .line 17
    iput v1, p0, Lj5/u$a;->E:I

    .line 18
    .line 19
    new-instance v1, Lj5/x$a;

    .line 20
    .line 21
    invoke-direct {v1, p0}, Lj5/x$a;-><init>(Lj5/u$a;)V

    .line 22
    .line 23
    .line 24
    iput-object v1, p0, Lj5/u$a;->F:Lj5/x$a;

    .line 25
    .line 26
    iput-boolean v0, p0, Lj5/u$a;->G:Z

    .line 27
    .line 28
    new-instance v0, Ll5/b;

    .line 29
    .line 30
    invoke-direct {v0}, Ll5/b;-><init>()V

    .line 31
    .line 32
    .line 33
    iput-object v0, p0, Lj5/u$a;->H:Ll5/a;

    .line 34
    .line 35
    iput-object p1, p0, Lj5/u$a;->g:Landroid/content/Context;

    .line 36
    .line 37
    return-void
.end method


# virtual methods
.method public final A()Lm5/c;
    .locals 1

    .line 1
    iget-object v0, p0, Lj5/u$a;->l:Lm5/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public final B()Lm5/d;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public final C()Lw5/d;
    .locals 1

    .line 1
    iget-object v0, p0, Lj5/u$a;->n:Lw5/d;

    .line 2
    .line 3
    return-object v0
.end method

.method public final D()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lj5/u$a;->o:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public final E()Le4/d;
    .locals 1

    .line 1
    iget-object v0, p0, Lj5/u$a;->q:Le4/d;

    .line 2
    .line 3
    return-object v0
.end method

.method public final F()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lj5/u$a;->s:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public final G()Lm4/d;
    .locals 1

    .line 1
    iget-object v0, p0, Lj5/u$a;->r:Lm4/d;

    .line 2
    .line 3
    return-object v0
.end method

.method public final H()Lcom/facebook/imagepipeline/producers/X;
    .locals 1

    .line 1
    iget-object v0, p0, Lj5/u$a;->t:Lcom/facebook/imagepipeline/producers/X;

    .line 2
    .line 3
    return-object v0
.end method

.method public final I()Lg5/d;
    .locals 1

    .line 1
    iget-object v0, p0, Lj5/u$a;->u:Lg5/d;

    .line 2
    .line 3
    return-object v0
.end method

.method public final J()Lr5/D;
    .locals 1

    .line 1
    iget-object v0, p0, Lj5/u$a;->v:Lr5/D;

    .line 2
    .line 3
    return-object v0
.end method

.method public final K()Lm5/e;
    .locals 1

    .line 1
    iget-object v0, p0, Lj5/u$a;->w:Lm5/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public final L()Ljava/util/Set;
    .locals 1

    .line 1
    iget-object v0, p0, Lj5/u$a;->y:Ljava/util/Set;

    .line 2
    .line 3
    return-object v0
.end method

.method public final M()Ljava/util/Set;
    .locals 1

    .line 1
    iget-object v0, p0, Lj5/u$a;->x:Ljava/util/Set;

    .line 2
    .line 3
    return-object v0
.end method

.method public final N()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lj5/u$a;->A:Z

    .line 2
    .line 3
    return v0
.end method

.method public final O()Lh4/g;
    .locals 1

    .line 1
    iget-object v0, p0, Lj5/u$a;->K:Lh4/g;

    .line 2
    .line 3
    return-object v0
.end method

.method public final P()Le4/d;
    .locals 1

    .line 1
    iget-object v0, p0, Lj5/u$a;->B:Le4/d;

    .line 2
    .line 3
    return-object v0
.end method

.method public final Q()Lj4/n;
    .locals 1

    .line 1
    iget-object v0, p0, Lj5/u$a;->p:Lj4/n;

    .line 2
    .line 3
    return-object v0
.end method

.method public final R(Lj5/n;)Lj5/u$a;
    .locals 1

    .line 1
    const-string v0, "downsampleMode"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lj5/u$a;->h:Lj5/n;

    .line 7
    .line 8
    return-object p0
.end method

.method public final S(Lcom/facebook/imagepipeline/producers/X;)Lj5/u$a;
    .locals 0

    .line 1
    iput-object p1, p0, Lj5/u$a;->t:Lcom/facebook/imagepipeline/producers/X;

    .line 2
    .line 3
    return-object p0
.end method

.method public final T(Ljava/util/Set;)Lj5/u$a;
    .locals 0

    .line 1
    iput-object p1, p0, Lj5/u$a;->x:Ljava/util/Set;

    .line 2
    .line 3
    return-object p0
.end method

.method public final a()Lj5/u;
    .locals 2

    .line 1
    new-instance v0, Lj5/u;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Lj5/u;-><init>(Lj5/u$a;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method

.method public final b()Lj5/x$a;
    .locals 1

    .line 1
    iget-object v0, p0, Lj5/u$a;->F:Lj5/x$a;

    .line 2
    .line 3
    return-object v0
.end method

.method public final c()Landroid/graphics/Bitmap$Config;
    .locals 1

    .line 1
    iget-object v0, p0, Lj5/u$a;->a:Landroid/graphics/Bitmap$Config;

    .line 2
    .line 3
    return-object v0
.end method

.method public final d()Lh5/x;
    .locals 1

    .line 1
    iget-object v0, p0, Lj5/u$a;->I:Lh5/x;

    .line 2
    .line 3
    return-object v0
.end method

.method public final e()Lh5/n$b;
    .locals 1

    .line 1
    iget-object v0, p0, Lj5/u$a;->c:Lh5/n$b;

    .line 2
    .line 3
    return-object v0
.end method

.method public final f()Lh5/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lj5/u$a;->L:Lh5/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public final g()Lj4/n;
    .locals 1

    .line 1
    iget-object v0, p0, Lj5/u$a;->b:Lj4/n;

    .line 2
    .line 3
    return-object v0
.end method

.method public final h()Lh5/x$a;
    .locals 1

    .line 1
    iget-object v0, p0, Lj5/u$a;->d:Lh5/x$a;

    .line 2
    .line 3
    return-object v0
.end method

.method public final i()Lh5/k;
    .locals 1

    .line 1
    iget-object v0, p0, Lj5/u$a;->f:Lh5/k;

    .line 2
    .line 3
    return-object v0
.end method

.method public final j()Lf4/a;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public final k()Ll5/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lj5/u$a;->H:Ll5/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public final l()Landroid/content/Context;
    .locals 1

    .line 1
    iget-object v0, p0, Lj5/u$a;->g:Landroid/content/Context;

    .line 2
    .line 3
    return-object v0
.end method

.method public final m()Ljava/util/Set;
    .locals 1

    .line 1
    iget-object v0, p0, Lj5/u$a;->z:Ljava/util/Set;

    .line 2
    .line 3
    return-object v0
.end method

.method public final n()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lj5/u$a;->G:Z

    .line 2
    .line 3
    return v0
.end method

.method public final o()Lj4/n;
    .locals 1

    .line 1
    iget-object v0, p0, Lj5/u$a;->D:Lj4/n;

    .line 2
    .line 3
    return-object v0
.end method

.method public final p()Lj5/n;
    .locals 1

    .line 1
    iget-object v0, p0, Lj5/u$a;->h:Lj5/n;

    .line 2
    .line 3
    return-object v0
.end method

.method public final q()Ljava/util/Map;
    .locals 1

    .line 1
    iget-object v0, p0, Lj5/u$a;->M:Ljava/util/Map;

    .line 2
    .line 3
    return-object v0
.end method

.method public final r()Lj4/n;
    .locals 1

    .line 1
    iget-object v0, p0, Lj5/u$a;->m:Lj4/n;

    .line 2
    .line 3
    return-object v0
.end method

.method public final s()Lh5/x;
    .locals 1

    .line 1
    iget-object v0, p0, Lj5/u$a;->J:Lh5/x;

    .line 2
    .line 3
    return-object v0
.end method

.method public final t()Lj4/n;
    .locals 1

    .line 1
    iget-object v0, p0, Lj5/u$a;->i:Lj4/n;

    .line 2
    .line 3
    return-object v0
.end method

.method public final u()Lh5/x$a;
    .locals 1

    .line 1
    iget-object v0, p0, Lj5/u$a;->e:Lh5/x$a;

    .line 2
    .line 3
    return-object v0
.end method

.method public final v()Lj5/p;
    .locals 1

    .line 1
    iget-object v0, p0, Lj5/u$a;->j:Lj5/p;

    .line 2
    .line 3
    return-object v0
.end method

.method public final w()Lj5/x$a;
    .locals 1

    .line 1
    iget-object v0, p0, Lj5/u$a;->F:Lj5/x$a;

    .line 2
    .line 3
    return-object v0
.end method

.method public final x()Lj5/q;
    .locals 1

    .line 1
    iget-object v0, p0, Lj5/u$a;->C:Lj5/q;

    .line 2
    .line 3
    return-object v0
.end method

.method public final y()I
    .locals 1

    .line 1
    iget v0, p0, Lj5/u$a;->E:I

    .line 2
    .line 3
    return v0
.end method

.method public final z()Lh5/t;
    .locals 1

    .line 1
    iget-object v0, p0, Lj5/u$a;->k:Lh5/t;

    .line 2
    .line 3
    return-object v0
.end method
