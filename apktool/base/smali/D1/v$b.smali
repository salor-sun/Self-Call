.class public final LD1/v$b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LD1/v;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field private A:F

.field private B:[B

.field private C:I

.field private D:LD1/k;

.field private E:I

.field private F:I

.field private G:I

.field private H:I

.field private I:I

.field private J:I

.field private K:I

.field private L:I

.field private M:I

.field private N:I

.field private O:I

.field private a:Ljava/lang/String;

.field private b:Ljava/lang/String;

.field private c:Ljava/util/List;

.field private d:Ljava/lang/String;

.field private e:I

.field private f:I

.field private g:I

.field private h:I

.field private i:I

.field private j:Ljava/lang/String;

.field private k:LD1/H;

.field private l:Ljava/lang/Object;

.field private m:Ljava/lang/String;

.field private n:Ljava/lang/String;

.field private o:I

.field private p:I

.field private q:Ljava/util/List;

.field private r:LD1/p;

.field private s:J

.field private t:Z

.field private u:I

.field private v:I

.field private w:I

.field private x:I

.field private y:F

.field private z:I


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    invoke-static {}, Lb8/u;->F()Lb8/u;

    move-result-object v0

    iput-object v0, p0, LD1/v$b;->c:Ljava/util/List;

    const/4 v0, -0x1

    .line 4
    iput v0, p0, LD1/v$b;->h:I

    .line 5
    iput v0, p0, LD1/v$b;->i:I

    .line 6
    iput v0, p0, LD1/v$b;->o:I

    .line 7
    iput v0, p0, LD1/v$b;->p:I

    const-wide v1, 0x7fffffffffffffffL

    .line 8
    iput-wide v1, p0, LD1/v$b;->s:J

    .line 9
    iput v0, p0, LD1/v$b;->u:I

    .line 10
    iput v0, p0, LD1/v$b;->v:I

    .line 11
    iput v0, p0, LD1/v$b;->w:I

    .line 12
    iput v0, p0, LD1/v$b;->x:I

    const/high16 v1, -0x40800000    # -1.0f

    .line 13
    iput v1, p0, LD1/v$b;->y:F

    const/high16 v1, 0x3f800000    # 1.0f

    .line 14
    iput v1, p0, LD1/v$b;->A:F

    .line 15
    iput v0, p0, LD1/v$b;->C:I

    .line 16
    iput v0, p0, LD1/v$b;->E:I

    .line 17
    iput v0, p0, LD1/v$b;->F:I

    .line 18
    iput v0, p0, LD1/v$b;->G:I

    .line 19
    iput v0, p0, LD1/v$b;->H:I

    .line 20
    iput v0, p0, LD1/v$b;->K:I

    const/4 v1, 0x1

    .line 21
    iput v1, p0, LD1/v$b;->L:I

    .line 22
    iput v0, p0, LD1/v$b;->M:I

    .line 23
    iput v0, p0, LD1/v$b;->N:I

    const/4 v0, 0x0

    .line 24
    iput v0, p0, LD1/v$b;->O:I

    .line 25
    iput v0, p0, LD1/v$b;->g:I

    return-void
.end method

.method private constructor <init>(LD1/v;)V
    .locals 2

    .line 26
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 27
    iget-object v0, p1, LD1/v;->a:Ljava/lang/String;

    iput-object v0, p0, LD1/v$b;->a:Ljava/lang/String;

    .line 28
    iget-object v0, p1, LD1/v;->b:Ljava/lang/String;

    iput-object v0, p0, LD1/v$b;->b:Ljava/lang/String;

    .line 29
    iget-object v0, p1, LD1/v;->c:Ljava/util/List;

    iput-object v0, p0, LD1/v$b;->c:Ljava/util/List;

    .line 30
    iget-object v0, p1, LD1/v;->d:Ljava/lang/String;

    iput-object v0, p0, LD1/v$b;->d:Ljava/lang/String;

    .line 31
    iget v0, p1, LD1/v;->e:I

    iput v0, p0, LD1/v$b;->e:I

    .line 32
    iget v0, p1, LD1/v;->f:I

    iput v0, p0, LD1/v$b;->f:I

    .line 33
    iget v0, p1, LD1/v;->h:I

    iput v0, p0, LD1/v$b;->h:I

    .line 34
    iget v0, p1, LD1/v;->i:I

    iput v0, p0, LD1/v$b;->i:I

    .line 35
    iget-object v0, p1, LD1/v;->k:Ljava/lang/String;

    iput-object v0, p0, LD1/v$b;->j:Ljava/lang/String;

    .line 36
    iget-object v0, p1, LD1/v;->l:LD1/H;

    iput-object v0, p0, LD1/v$b;->k:LD1/H;

    .line 37
    iget-object v0, p1, LD1/v;->m:Ljava/lang/Object;

    iput-object v0, p0, LD1/v$b;->l:Ljava/lang/Object;

    .line 38
    iget-object v0, p1, LD1/v;->n:Ljava/lang/String;

    iput-object v0, p0, LD1/v$b;->m:Ljava/lang/String;

    .line 39
    iget-object v0, p1, LD1/v;->o:Ljava/lang/String;

    iput-object v0, p0, LD1/v$b;->n:Ljava/lang/String;

    .line 40
    iget v0, p1, LD1/v;->p:I

    iput v0, p0, LD1/v$b;->o:I

    .line 41
    iget v0, p1, LD1/v;->q:I

    iput v0, p0, LD1/v$b;->p:I

    .line 42
    iget-object v0, p1, LD1/v;->r:Ljava/util/List;

    iput-object v0, p0, LD1/v$b;->q:Ljava/util/List;

    .line 43
    iget-object v0, p1, LD1/v;->s:LD1/p;

    iput-object v0, p0, LD1/v$b;->r:LD1/p;

    .line 44
    iget-wide v0, p1, LD1/v;->t:J

    iput-wide v0, p0, LD1/v$b;->s:J

    .line 45
    iget-boolean v0, p1, LD1/v;->u:Z

    iput-boolean v0, p0, LD1/v$b;->t:Z

    .line 46
    iget v0, p1, LD1/v;->v:I

    iput v0, p0, LD1/v$b;->u:I

    .line 47
    iget v0, p1, LD1/v;->w:I

    iput v0, p0, LD1/v$b;->v:I

    .line 48
    iget v0, p1, LD1/v;->x:I

    iput v0, p0, LD1/v$b;->w:I

    .line 49
    iget v0, p1, LD1/v;->y:I

    iput v0, p0, LD1/v$b;->x:I

    .line 50
    iget v0, p1, LD1/v;->z:F

    iput v0, p0, LD1/v$b;->y:F

    .line 51
    iget v0, p1, LD1/v;->A:I

    iput v0, p0, LD1/v$b;->z:I

    .line 52
    iget v0, p1, LD1/v;->B:F

    iput v0, p0, LD1/v$b;->A:F

    .line 53
    iget-object v0, p1, LD1/v;->C:[B

    iput-object v0, p0, LD1/v$b;->B:[B

    .line 54
    iget v0, p1, LD1/v;->D:I

    iput v0, p0, LD1/v$b;->C:I

    .line 55
    iget-object v0, p1, LD1/v;->E:LD1/k;

    iput-object v0, p0, LD1/v$b;->D:LD1/k;

    .line 56
    iget v0, p1, LD1/v;->F:I

    iput v0, p0, LD1/v$b;->E:I

    .line 57
    iget v0, p1, LD1/v;->G:I

    iput v0, p0, LD1/v$b;->F:I

    .line 58
    iget v0, p1, LD1/v;->H:I

    iput v0, p0, LD1/v$b;->G:I

    .line 59
    iget v0, p1, LD1/v;->I:I

    iput v0, p0, LD1/v$b;->H:I

    .line 60
    iget v0, p1, LD1/v;->J:I

    iput v0, p0, LD1/v$b;->I:I

    .line 61
    iget v0, p1, LD1/v;->K:I

    iput v0, p0, LD1/v$b;->J:I

    .line 62
    iget v0, p1, LD1/v;->L:I

    iput v0, p0, LD1/v$b;->K:I

    .line 63
    iget v0, p1, LD1/v;->M:I

    iput v0, p0, LD1/v$b;->L:I

    .line 64
    iget v0, p1, LD1/v;->N:I

    iput v0, p0, LD1/v$b;->M:I

    .line 65
    iget v0, p1, LD1/v;->O:I

    iput v0, p0, LD1/v$b;->N:I

    .line 66
    iget p1, p1, LD1/v;->P:I

    iput p1, p0, LD1/v$b;->O:I

    return-void
.end method

.method synthetic constructor <init>(LD1/v;LD1/v$a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LD1/v$b;-><init>(LD1/v;)V

    return-void
.end method

.method static synthetic A(LD1/v$b;)I
    .locals 0

    .line 1
    iget p0, p0, LD1/v$b;->G:I

    .line 2
    .line 3
    return p0
.end method

.method static synthetic B(LD1/v$b;)I
    .locals 0

    .line 1
    iget p0, p0, LD1/v$b;->H:I

    .line 2
    .line 3
    return p0
.end method

.method static synthetic C(LD1/v$b;)I
    .locals 0

    .line 1
    iget p0, p0, LD1/v$b;->I:I

    .line 2
    .line 3
    return p0
.end method

.method static synthetic D(LD1/v$b;)I
    .locals 0

    .line 1
    iget p0, p0, LD1/v$b;->J:I

    .line 2
    .line 3
    return p0
.end method

.method static synthetic E(LD1/v$b;)I
    .locals 0

    .line 1
    iget p0, p0, LD1/v$b;->K:I

    .line 2
    .line 3
    return p0
.end method

.method static synthetic F(LD1/v$b;)I
    .locals 0

    .line 1
    iget p0, p0, LD1/v$b;->L:I

    .line 2
    .line 3
    return p0
.end method

.method static synthetic G(LD1/v$b;)I
    .locals 0

    .line 1
    iget p0, p0, LD1/v$b;->M:I

    .line 2
    .line 3
    return p0
.end method

.method static synthetic H(LD1/v$b;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LD1/v$b;->d:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method static synthetic I(LD1/v$b;)I
    .locals 0

    .line 1
    iget p0, p0, LD1/v$b;->N:I

    .line 2
    .line 3
    return p0
.end method

.method static synthetic J(LD1/v$b;)I
    .locals 0

    .line 1
    iget p0, p0, LD1/v$b;->O:I

    .line 2
    .line 3
    return p0
.end method

.method static synthetic K(LD1/v$b;)I
    .locals 0

    .line 1
    iget p0, p0, LD1/v$b;->e:I

    .line 2
    .line 3
    return p0
.end method

.method static synthetic L(LD1/v$b;)I
    .locals 0

    .line 1
    iget p0, p0, LD1/v$b;->g:I

    .line 2
    .line 3
    return p0
.end method

.method static synthetic M(LD1/v$b;)I
    .locals 0

    .line 1
    iget p0, p0, LD1/v$b;->f:I

    .line 2
    .line 3
    return p0
.end method

.method static synthetic N(LD1/v$b;)I
    .locals 0

    .line 1
    iget p0, p0, LD1/v$b;->h:I

    .line 2
    .line 3
    return p0
.end method

.method static synthetic O(LD1/v$b;)I
    .locals 0

    .line 1
    iget p0, p0, LD1/v$b;->i:I

    .line 2
    .line 3
    return p0
.end method

.method static synthetic a(LD1/v$b;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, LD1/v$b;->c:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method static synthetic b(LD1/v$b;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LD1/v$b;->j:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method static synthetic c(LD1/v$b;)LD1/H;
    .locals 0

    .line 1
    iget-object p0, p0, LD1/v$b;->k:LD1/H;

    .line 2
    .line 3
    return-object p0
.end method

.method static synthetic d(LD1/v$b;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LD1/v$b;->l:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method static synthetic e(LD1/v$b;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LD1/v$b;->m:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method static synthetic f(LD1/v$b;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LD1/v$b;->n:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method static synthetic g(LD1/v$b;)I
    .locals 0

    .line 1
    iget p0, p0, LD1/v$b;->o:I

    .line 2
    .line 3
    return p0
.end method

.method static synthetic h(LD1/v$b;)I
    .locals 0

    .line 1
    iget p0, p0, LD1/v$b;->p:I

    .line 2
    .line 3
    return p0
.end method

.method static synthetic i(LD1/v$b;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, LD1/v$b;->q:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method static synthetic j(LD1/v$b;)LD1/p;
    .locals 0

    .line 1
    iget-object p0, p0, LD1/v$b;->r:LD1/p;

    .line 2
    .line 3
    return-object p0
.end method

.method static synthetic k(LD1/v$b;)J
    .locals 2

    .line 1
    iget-wide v0, p0, LD1/v$b;->s:J

    .line 2
    .line 3
    return-wide v0
.end method

.method static synthetic l(LD1/v$b;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LD1/v$b;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method static synthetic m(LD1/v$b;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LD1/v$b;->t:Z

    .line 2
    .line 3
    return p0
.end method

.method static synthetic n(LD1/v$b;)I
    .locals 0

    .line 1
    iget p0, p0, LD1/v$b;->u:I

    .line 2
    .line 3
    return p0
.end method

.method static synthetic o(LD1/v$b;)I
    .locals 0

    .line 1
    iget p0, p0, LD1/v$b;->v:I

    .line 2
    .line 3
    return p0
.end method

.method static synthetic p(LD1/v$b;)I
    .locals 0

    .line 1
    iget p0, p0, LD1/v$b;->w:I

    .line 2
    .line 3
    return p0
.end method

.method static synthetic q(LD1/v$b;)I
    .locals 0

    .line 1
    iget p0, p0, LD1/v$b;->x:I

    .line 2
    .line 3
    return p0
.end method

.method static synthetic r(LD1/v$b;)F
    .locals 0

    .line 1
    iget p0, p0, LD1/v$b;->y:F

    .line 2
    .line 3
    return p0
.end method

.method static synthetic s(LD1/v$b;)I
    .locals 0

    .line 1
    iget p0, p0, LD1/v$b;->z:I

    .line 2
    .line 3
    return p0
.end method

.method static synthetic t(LD1/v$b;)F
    .locals 0

    .line 1
    iget p0, p0, LD1/v$b;->A:F

    .line 2
    .line 3
    return p0
.end method

.method static synthetic u(LD1/v$b;)[B
    .locals 0

    .line 1
    iget-object p0, p0, LD1/v$b;->B:[B

    .line 2
    .line 3
    return-object p0
.end method

.method static synthetic v(LD1/v$b;)I
    .locals 0

    .line 1
    iget p0, p0, LD1/v$b;->C:I

    .line 2
    .line 3
    return p0
.end method

.method static synthetic w(LD1/v$b;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LD1/v$b;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method static synthetic x(LD1/v$b;)LD1/k;
    .locals 0

    .line 1
    iget-object p0, p0, LD1/v$b;->D:LD1/k;

    .line 2
    .line 3
    return-object p0
.end method

.method static synthetic y(LD1/v$b;)I
    .locals 0

    .line 1
    iget p0, p0, LD1/v$b;->E:I

    .line 2
    .line 3
    return p0
.end method

.method static synthetic z(LD1/v$b;)I
    .locals 0

    .line 1
    iget p0, p0, LD1/v$b;->F:I

    .line 2
    .line 3
    return p0
.end method


# virtual methods
.method public A0(I)LD1/v$b;
    .locals 0

    .line 1
    iput p1, p0, LD1/v$b;->e:I

    .line 2
    .line 3
    return-object p0
.end method

.method public B0(I)LD1/v$b;
    .locals 0

    .line 1
    iput p1, p0, LD1/v$b;->C:I

    .line 2
    .line 3
    return-object p0
.end method

.method public C0(J)LD1/v$b;
    .locals 0

    .line 1
    iput-wide p1, p0, LD1/v$b;->s:J

    .line 2
    .line 3
    return-object p0
.end method

.method public D0(I)LD1/v$b;
    .locals 0

    .line 1
    iput p1, p0, LD1/v$b;->M:I

    .line 2
    .line 3
    return-object p0
.end method

.method public E0(I)LD1/v$b;
    .locals 0

    .line 1
    iput p1, p0, LD1/v$b;->N:I

    .line 2
    .line 3
    return-object p0
.end method

.method public F0(I)LD1/v$b;
    .locals 0

    .line 1
    iput p1, p0, LD1/v$b;->u:I

    .line 2
    .line 3
    return-object p0
.end method

.method public P()LD1/v;
    .locals 2

    .line 1
    new-instance v0, LD1/v;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, LD1/v;-><init>(LD1/v$b;LD1/v$a;)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method

.method public Q(I)LD1/v$b;
    .locals 0

    .line 1
    iput p1, p0, LD1/v$b;->K:I

    .line 2
    .line 3
    return-object p0
.end method

.method public R(I)LD1/v$b;
    .locals 0

    .line 1
    iput p1, p0, LD1/v$b;->g:I

    .line 2
    .line 3
    return-object p0
.end method

.method public S(I)LD1/v$b;
    .locals 0

    .line 1
    iput p1, p0, LD1/v$b;->h:I

    .line 2
    .line 3
    return-object p0
.end method

.method public T(I)LD1/v$b;
    .locals 0

    .line 1
    iput p1, p0, LD1/v$b;->F:I

    .line 2
    .line 3
    return-object p0
.end method

.method public U(Ljava/lang/String;)LD1/v$b;
    .locals 0

    .line 1
    iput-object p1, p0, LD1/v$b;->j:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public V(LD1/k;)LD1/v$b;
    .locals 0

    .line 1
    iput-object p1, p0, LD1/v$b;->D:LD1/k;

    .line 2
    .line 3
    return-object p0
.end method

.method public W(Ljava/lang/String;)LD1/v$b;
    .locals 0

    .line 1
    invoke-static {p1}, LD1/I;->u(Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, LD1/v$b;->m:Ljava/lang/String;

    .line 6
    .line 7
    return-object p0
.end method

.method public X(I)LD1/v$b;
    .locals 0

    .line 1
    iput p1, p0, LD1/v$b;->O:I

    .line 2
    .line 3
    return-object p0
.end method

.method public Y(I)LD1/v$b;
    .locals 0

    .line 1
    iput p1, p0, LD1/v$b;->L:I

    .line 2
    .line 3
    return-object p0
.end method

.method public Z(Ljava/lang/Object;)LD1/v$b;
    .locals 0

    .line 1
    iput-object p1, p0, LD1/v$b;->l:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public a0(I)LD1/v$b;
    .locals 0

    .line 1
    iput p1, p0, LD1/v$b;->x:I

    .line 2
    .line 3
    return-object p0
.end method

.method public b0(I)LD1/v$b;
    .locals 0

    .line 1
    iput p1, p0, LD1/v$b;->w:I

    .line 2
    .line 3
    return-object p0
.end method

.method public c0(LD1/p;)LD1/v$b;
    .locals 0

    .line 1
    iput-object p1, p0, LD1/v$b;->r:LD1/p;

    .line 2
    .line 3
    return-object p0
.end method

.method public d0(I)LD1/v$b;
    .locals 0

    .line 1
    iput p1, p0, LD1/v$b;->I:I

    .line 2
    .line 3
    return-object p0
.end method

.method public e0(I)LD1/v$b;
    .locals 0

    .line 1
    iput p1, p0, LD1/v$b;->J:I

    .line 2
    .line 3
    return-object p0
.end method

.method public f0(F)LD1/v$b;
    .locals 0

    .line 1
    iput p1, p0, LD1/v$b;->y:F

    .line 2
    .line 3
    return-object p0
.end method

.method public g0(Z)LD1/v$b;
    .locals 0

    .line 1
    iput-boolean p1, p0, LD1/v$b;->t:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public h0(I)LD1/v$b;
    .locals 0

    .line 1
    iput p1, p0, LD1/v$b;->v:I

    .line 2
    .line 3
    return-object p0
.end method

.method public i0(I)LD1/v$b;
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, LD1/v$b;->a:Ljava/lang/String;

    .line 6
    .line 7
    return-object p0
.end method

.method public j0(Ljava/lang/String;)LD1/v$b;
    .locals 0

    .line 1
    iput-object p1, p0, LD1/v$b;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public k0(Ljava/util/List;)LD1/v$b;
    .locals 0

    .line 1
    iput-object p1, p0, LD1/v$b;->q:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public l0(Ljava/lang/String;)LD1/v$b;
    .locals 0

    .line 1
    iput-object p1, p0, LD1/v$b;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public m0(Ljava/util/List;)LD1/v$b;
    .locals 0

    .line 1
    invoke-static {p1}, Lb8/u;->z(Ljava/util/Collection;)Lb8/u;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, LD1/v$b;->c:Ljava/util/List;

    .line 6
    .line 7
    return-object p0
.end method

.method public n0(Ljava/lang/String;)LD1/v$b;
    .locals 0

    .line 1
    iput-object p1, p0, LD1/v$b;->d:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public o0(I)LD1/v$b;
    .locals 0

    .line 1
    iput p1, p0, LD1/v$b;->o:I

    .line 2
    .line 3
    return-object p0
.end method

.method public p0(I)LD1/v$b;
    .locals 0

    .line 1
    iput p1, p0, LD1/v$b;->p:I

    .line 2
    .line 3
    return-object p0
.end method

.method public q0(I)LD1/v$b;
    .locals 0

    .line 1
    iput p1, p0, LD1/v$b;->E:I

    .line 2
    .line 3
    return-object p0
.end method

.method public r0(LD1/H;)LD1/v$b;
    .locals 0

    .line 1
    iput-object p1, p0, LD1/v$b;->k:LD1/H;

    .line 2
    .line 3
    return-object p0
.end method

.method public s0(I)LD1/v$b;
    .locals 0

    .line 1
    iput p1, p0, LD1/v$b;->H:I

    .line 2
    .line 3
    return-object p0
.end method

.method public t0(I)LD1/v$b;
    .locals 0

    .line 1
    iput p1, p0, LD1/v$b;->i:I

    .line 2
    .line 3
    return-object p0
.end method

.method public u0(F)LD1/v$b;
    .locals 0

    .line 1
    iput p1, p0, LD1/v$b;->A:F

    .line 2
    .line 3
    return-object p0
.end method

.method public v0([B)LD1/v$b;
    .locals 0

    .line 1
    iput-object p1, p0, LD1/v$b;->B:[B

    .line 2
    .line 3
    return-object p0
.end method

.method public w0(I)LD1/v$b;
    .locals 0

    .line 1
    iput p1, p0, LD1/v$b;->f:I

    .line 2
    .line 3
    return-object p0
.end method

.method public x0(I)LD1/v$b;
    .locals 0

    .line 1
    iput p1, p0, LD1/v$b;->z:I

    .line 2
    .line 3
    return-object p0
.end method

.method public y0(Ljava/lang/String;)LD1/v$b;
    .locals 0

    .line 1
    invoke-static {p1}, LD1/I;->u(Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, LD1/v$b;->n:Ljava/lang/String;

    .line 6
    .line 7
    return-object p0
.end method

.method public z0(I)LD1/v$b;
    .locals 0

    .line 1
    iput p1, p0, LD1/v$b;->G:I

    .line 2
    .line 3
    return-object p0
.end method
