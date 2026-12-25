.class public final Ld0/J;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ld0/d;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ld0/J$b;
    }
.end annotation


# static fields
.field public static final K:Ld0/J$b;

.field private static final L:Z

.field private static final M:Landroid/graphics/Canvas;


# instance fields
.field private A:F

.field private B:F

.field private C:F

.field private D:F

.field private E:J

.field private F:J

.field private G:F

.field private H:F

.field private I:F

.field private final J:Z

.field private final b:Landroidx/compose/ui/graphics/layer/view/a;

.field private final c:J

.field private final d:La0/T;

.field private final e:Ld0/X;

.field private final f:Landroid/content/res/Resources;

.field private final g:Landroid/graphics/Rect;

.field private h:Landroid/graphics/Paint;

.field private final i:Landroid/graphics/Picture;

.field private final j:Lc0/a;

.field private final k:La0/T;

.field private l:I

.field private m:I

.field private n:J

.field private o:Z

.field private p:Z

.field private q:Z

.field private r:Z

.field private final s:J

.field private t:I

.field private u:La0/a0;

.field private v:I

.field private w:F

.field private x:Z

.field private y:J

.field private z:F


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ld0/J$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Ld0/J$b;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Ld0/J;->K:Ld0/J$b;

    .line 8
    .line 9
    sget-object v0, Ld0/W;->a:Ld0/W;

    .line 10
    .line 11
    invoke-virtual {v0}, Ld0/W;->a()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    xor-int/lit8 v0, v0, 0x1

    .line 16
    .line 17
    sput-boolean v0, Ld0/J;->L:Z

    .line 18
    .line 19
    new-instance v0, Ld0/J$a;

    .line 20
    .line 21
    invoke-direct {v0}, Ld0/J$a;-><init>()V

    .line 22
    .line 23
    .line 24
    sput-object v0, Ld0/J;->M:Landroid/graphics/Canvas;

    .line 25
    .line 26
    return-void
.end method

.method public constructor <init>(Landroidx/compose/ui/graphics/layer/view/a;JLa0/T;Lc0/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Ld0/J;->b:Landroidx/compose/ui/graphics/layer/view/a;

    .line 3
    iput-wide p2, p0, Ld0/J;->c:J

    .line 4
    iput-object p4, p0, Ld0/J;->d:La0/T;

    .line 5
    new-instance p2, Ld0/X;

    invoke-direct {p2, p1, p4, p5}, Ld0/X;-><init>(Landroid/view/View;La0/T;Lc0/a;)V

    iput-object p2, p0, Ld0/J;->e:Ld0/X;

    .line 6
    invoke-virtual {p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p3

    iput-object p3, p0, Ld0/J;->f:Landroid/content/res/Resources;

    .line 7
    new-instance p3, Landroid/graphics/Rect;

    invoke-direct {p3}, Landroid/graphics/Rect;-><init>()V

    iput-object p3, p0, Ld0/J;->g:Landroid/graphics/Rect;

    .line 8
    sget-boolean p3, Ld0/J;->L:Z

    const/4 p4, 0x0

    if-eqz p3, :cond_0

    .line 9
    new-instance p5, Landroid/graphics/Picture;

    invoke-direct {p5}, Landroid/graphics/Picture;-><init>()V

    goto :goto_0

    :cond_0
    move-object p5, p4

    .line 10
    :goto_0
    iput-object p5, p0, Ld0/J;->i:Landroid/graphics/Picture;

    if-eqz p3, :cond_1

    .line 11
    new-instance p5, Lc0/a;

    invoke-direct {p5}, Lc0/a;-><init>()V

    goto :goto_1

    :cond_1
    move-object p5, p4

    .line 12
    :goto_1
    iput-object p5, p0, Ld0/J;->j:Lc0/a;

    if-eqz p3, :cond_2

    .line 13
    new-instance p5, La0/T;

    invoke-direct {p5}, La0/T;-><init>()V

    goto :goto_2

    :cond_2
    move-object p5, p4

    .line 14
    :goto_2
    iput-object p5, p0, Ld0/J;->k:La0/T;

    .line 15
    invoke-virtual {p1, p2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 16
    invoke-virtual {p2, p4}, Landroid/view/View;->setClipBounds(Landroid/graphics/Rect;)V

    .line 17
    sget-object p1, LK0/r;->b:LK0/r$a;

    invoke-virtual {p1}, LK0/r$a;->a()J

    move-result-wide p1

    iput-wide p1, p0, Ld0/J;->n:J

    const/4 p1, 0x1

    .line 18
    iput-boolean p1, p0, Ld0/J;->p:Z

    .line 19
    invoke-static {}, Landroid/view/View;->generateViewId()I

    move-result p1

    int-to-long p1, p1

    iput-wide p1, p0, Ld0/J;->s:J

    .line 20
    sget-object p1, Landroidx/compose/ui/graphics/c;->a:Landroidx/compose/ui/graphics/c$a;

    invoke-virtual {p1}, Landroidx/compose/ui/graphics/c$a;->B()I

    move-result p1

    iput p1, p0, Ld0/J;->t:I

    .line 21
    sget-object p1, Ld0/b;->a:Ld0/b$a;

    invoke-virtual {p1}, Ld0/b$a;->a()I

    move-result p1

    iput p1, p0, Ld0/J;->v:I

    const/high16 p1, 0x3f800000    # 1.0f

    .line 22
    iput p1, p0, Ld0/J;->w:F

    .line 23
    sget-object p2, LZ/e;->b:LZ/e$a;

    invoke-virtual {p2}, LZ/e$a;->c()J

    move-result-wide p4

    iput-wide p4, p0, Ld0/J;->y:J

    .line 24
    iput p1, p0, Ld0/J;->z:F

    .line 25
    iput p1, p0, Ld0/J;->A:F

    .line 26
    sget-object p1, La0/Z;->b:La0/Z$a;

    invoke-virtual {p1}, La0/Z$a;->a()J

    move-result-wide p4

    iput-wide p4, p0, Ld0/J;->E:J

    .line 27
    invoke-virtual {p1}, La0/Z$a;->a()J

    move-result-wide p1

    iput-wide p1, p0, Ld0/J;->F:J

    .line 28
    iput-boolean p3, p0, Ld0/J;->J:Z

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/compose/ui/graphics/layer/view/a;JLa0/T;Lc0/a;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 6

    and-int/lit8 p7, p6, 0x4

    if-eqz p7, :cond_0

    .line 29
    new-instance p4, La0/T;

    invoke-direct {p4}, La0/T;-><init>()V

    :cond_0
    move-object v4, p4

    and-int/lit8 p4, p6, 0x8

    if-eqz p4, :cond_1

    .line 30
    new-instance p5, Lc0/a;

    invoke-direct {p5}, Lc0/a;-><init>()V

    :cond_1
    move-object v0, p0

    move-object v1, p1

    move-wide v2, p2

    move-object v5, p5

    .line 31
    invoke-direct/range {v0 .. v5}, Ld0/J;-><init>(Landroidx/compose/ui/graphics/layer/view/a;JLa0/T;Lc0/a;)V

    return-void
.end method

.method private final R(I)V
    .locals 4

    .line 1
    iget-object v0, p0, Ld0/J;->e:Ld0/X;

    .line 2
    .line 3
    sget-object v1, Ld0/b;->a:Ld0/b$a;

    .line 4
    .line 5
    invoke-virtual {v1}, Ld0/b$a;->c()I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    invoke-static {p1, v2}, Ld0/b;->e(II)Z

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    const/4 v3, 0x1

    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    iget-object p1, p0, Ld0/J;->e:Ld0/X;

    .line 17
    .line 18
    const/4 v1, 0x2

    .line 19
    iget-object v2, p0, Ld0/J;->h:Landroid/graphics/Paint;

    .line 20
    .line 21
    invoke-virtual {p1, v1, v2}, Landroid/view/View;->setLayerType(ILandroid/graphics/Paint;)V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    invoke-virtual {v1}, Ld0/b$a;->b()I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    invoke-static {p1, v1}, Ld0/b;->e(II)Z

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    const/4 v1, 0x0

    .line 34
    if-eqz p1, :cond_1

    .line 35
    .line 36
    iget-object p1, p0, Ld0/J;->e:Ld0/X;

    .line 37
    .line 38
    iget-object v2, p0, Ld0/J;->h:Landroid/graphics/Paint;

    .line 39
    .line 40
    invoke-virtual {p1, v1, v2}, Landroid/view/View;->setLayerType(ILandroid/graphics/Paint;)V

    .line 41
    .line 42
    .line 43
    move v3, v1

    .line 44
    goto :goto_0

    .line 45
    :cond_1
    iget-object p1, p0, Ld0/J;->e:Ld0/X;

    .line 46
    .line 47
    iget-object v2, p0, Ld0/J;->h:Landroid/graphics/Paint;

    .line 48
    .line 49
    invoke-virtual {p1, v1, v2}, Landroid/view/View;->setLayerType(ILandroid/graphics/Paint;)V

    .line 50
    .line 51
    .line 52
    :goto_0
    invoke-virtual {v0, v3}, Ld0/X;->setCanUseCompositingLayer$ui_graphics_release(Z)V

    .line 53
    .line 54
    .line 55
    return-void
.end method

.method private final T()Landroid/graphics/Paint;
    .locals 1

    .line 1
    iget-object v0, p0, Ld0/J;->h:Landroid/graphics/Paint;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Landroid/graphics/Paint;

    .line 6
    .line 7
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Ld0/J;->h:Landroid/graphics/Paint;

    .line 11
    .line 12
    :cond_0
    return-object v0
.end method

.method private final U()V
    .locals 7

    .line 1
    :try_start_0
    iget-object v0, p0, Ld0/J;->d:La0/T;

    .line 2
    .line 3
    sget-object v1, Ld0/J;->M:Landroid/graphics/Canvas;

    .line 4
    .line 5
    invoke-virtual {v0}, La0/T;->a()La0/D;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    invoke-virtual {v2}, La0/D;->o()Landroid/graphics/Canvas;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {v0}, La0/T;->a()La0/D;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    invoke-virtual {v3, v1}, La0/D;->p(Landroid/graphics/Canvas;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0}, La0/T;->a()La0/D;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    iget-object v3, p0, Ld0/J;->b:Landroidx/compose/ui/graphics/layer/view/a;

    .line 25
    .line 26
    iget-object v4, p0, Ld0/J;->e:Ld0/X;

    .line 27
    .line 28
    invoke-virtual {v4}, Landroid/view/View;->getDrawingTime()J

    .line 29
    .line 30
    .line 31
    move-result-wide v5

    .line 32
    invoke-virtual {v3, v1, v4, v5, v6}, Landroidx/compose/ui/graphics/layer/view/a;->a(La0/S;Landroid/view/View;J)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0}, La0/T;->a()La0/D;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {v0, v2}, La0/D;->p(Landroid/graphics/Canvas;)V
    :try_end_0
    .catch Ljava/lang/ClassCastException; {:try_start_0 .. :try_end_0} :catch_0

    .line 40
    .line 41
    .line 42
    :catch_0
    return-void
.end method

.method private final V()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Ld0/J;->y()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    sget-object v1, Ld0/b;->a:Ld0/b$a;

    .line 6
    .line 7
    invoke-virtual {v1}, Ld0/b$a;->c()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    invoke-static {v0, v1}, Ld0/b;->e(II)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    invoke-direct {p0}, Ld0/J;->W()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 v0, 0x0

    .line 25
    return v0

    .line 26
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 27
    return v0
.end method

.method private final W()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Ld0/J;->o()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    sget-object v1, Landroidx/compose/ui/graphics/c;->a:Landroidx/compose/ui/graphics/c$a;

    .line 6
    .line 7
    invoke-virtual {v1}, Landroidx/compose/ui/graphics/c$a;->B()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    invoke-static {v0, v1}, Landroidx/compose/ui/graphics/c;->E(II)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0}, Ld0/J;->g()La0/a0;

    .line 18
    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    return v0

    .line 22
    :cond_0
    const/4 v0, 0x1

    .line 23
    return v0
.end method

.method private final X()V
    .locals 3

    .line 1
    iget-boolean v0, p0, Ld0/J;->o:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Ld0/J;->e:Ld0/X;

    .line 6
    .line 7
    invoke-virtual {p0}, Ld0/J;->S()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    iget-boolean v1, p0, Ld0/J;->q:Z

    .line 14
    .line 15
    if-nez v1, :cond_0

    .line 16
    .line 17
    iget-object v1, p0, Ld0/J;->g:Landroid/graphics/Rect;

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    iput v2, v1, Landroid/graphics/Rect;->left:I

    .line 21
    .line 22
    iput v2, v1, Landroid/graphics/Rect;->top:I

    .line 23
    .line 24
    iget-object v2, p0, Ld0/J;->e:Ld0/X;

    .line 25
    .line 26
    invoke-virtual {v2}, Landroid/view/View;->getWidth()I

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    iput v2, v1, Landroid/graphics/Rect;->right:I

    .line 31
    .line 32
    iget-object v2, p0, Ld0/J;->e:Ld0/X;

    .line 33
    .line 34
    invoke-virtual {v2}, Landroid/view/View;->getHeight()I

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    iput v2, v1, Landroid/graphics/Rect;->bottom:I

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    const/4 v1, 0x0

    .line 42
    :goto_0
    invoke-virtual {v0, v1}, Landroid/view/View;->setClipBounds(Landroid/graphics/Rect;)V

    .line 43
    .line 44
    .line 45
    :cond_1
    return-void
.end method

.method private final Y()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ld0/J;->V()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    sget-object v0, Ld0/b;->a:Ld0/b$a;

    .line 8
    .line 9
    invoke-virtual {v0}, Ld0/b$a;->c()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-direct {p0, v0}, Ld0/J;->R(I)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    invoke-virtual {p0}, Ld0/J;->y()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    invoke-direct {p0, v0}, Ld0/J;->R(I)V

    .line 22
    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public A()F
    .locals 1

    .line 1
    iget v0, p0, Ld0/J;->C:F

    .line 2
    .line 3
    return v0
.end method

.method public C()F
    .locals 1

    .line 1
    iget v0, p0, Ld0/J;->B:F

    .line 2
    .line 3
    return v0
.end method

.method public D()F
    .locals 1

    .line 1
    iget v0, p0, Ld0/J;->G:F

    .line 2
    .line 3
    return v0
.end method

.method public E(F)V
    .locals 1

    .line 1
    iput p1, p0, Ld0/J;->B:F

    .line 2
    .line 3
    iget-object v0, p0, Ld0/J;->e:Ld0/X;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroid/view/View;->setTranslationX(F)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public F()F
    .locals 1

    .line 1
    iget v0, p0, Ld0/J;->A:F

    .line 2
    .line 3
    return v0
.end method

.method public G(La0/S;)V
    .locals 4

    .line 1
    invoke-direct {p0}, Ld0/J;->X()V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, La0/E;->c(La0/S;)Landroid/graphics/Canvas;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Landroid/graphics/Canvas;->isHardwareAccelerated()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, Ld0/J;->b:Landroidx/compose/ui/graphics/layer/view/a;

    .line 15
    .line 16
    iget-object v1, p0, Ld0/J;->e:Ld0/X;

    .line 17
    .line 18
    invoke-virtual {v1}, Landroid/view/View;->getDrawingTime()J

    .line 19
    .line 20
    .line 21
    move-result-wide v2

    .line 22
    invoke-virtual {v0, p1, v1, v2, v3}, Landroidx/compose/ui/graphics/layer/view/a;->a(La0/S;Landroid/view/View;J)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    iget-object p1, p0, Ld0/J;->i:Landroid/graphics/Picture;

    .line 27
    .line 28
    if-eqz p1, :cond_1

    .line 29
    .line 30
    invoke-virtual {v0, p1}, Landroid/graphics/Canvas;->drawPicture(Landroid/graphics/Picture;)V

    .line 31
    .line 32
    .line 33
    :cond_1
    return-void
.end method

.method public H()J
    .locals 2

    .line 1
    iget-wide v0, p0, Ld0/J;->E:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public I()J
    .locals 2

    .line 1
    iget-wide v0, p0, Ld0/J;->F:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public J()Landroid/graphics/Matrix;
    .locals 1

    .line 1
    iget-object v0, p0, Ld0/J;->e:Ld0/X;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getMatrix()Landroid/graphics/Matrix;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public K()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Ld0/J;->J:Z

    .line 2
    .line 3
    return v0
.end method

.method public L(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Ld0/J;->p:Z

    .line 2
    .line 3
    return-void
.end method

.method public M(Landroid/graphics/Outline;J)V
    .locals 2

    .line 1
    iget-object p2, p0, Ld0/J;->e:Ld0/X;

    .line 2
    .line 3
    invoke-virtual {p2, p1}, Ld0/X;->c(Landroid/graphics/Outline;)Z

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    invoke-virtual {p0}, Ld0/J;->S()Z

    .line 8
    .line 9
    .line 10
    move-result p3

    .line 11
    const/4 v0, 0x0

    .line 12
    const/4 v1, 0x1

    .line 13
    if-eqz p3, :cond_0

    .line 14
    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    iget-object p3, p0, Ld0/J;->e:Ld0/X;

    .line 18
    .line 19
    invoke-virtual {p3, v1}, Landroid/view/View;->setClipToOutline(Z)V

    .line 20
    .line 21
    .line 22
    iget-boolean p3, p0, Ld0/J;->r:Z

    .line 23
    .line 24
    if-eqz p3, :cond_0

    .line 25
    .line 26
    iput-boolean v0, p0, Ld0/J;->r:Z

    .line 27
    .line 28
    iput-boolean v1, p0, Ld0/J;->o:Z

    .line 29
    .line 30
    :cond_0
    if-eqz p1, :cond_1

    .line 31
    .line 32
    move v0, v1

    .line 33
    :cond_1
    iput-boolean v0, p0, Ld0/J;->q:Z

    .line 34
    .line 35
    if-nez p2, :cond_2

    .line 36
    .line 37
    iget-object p1, p0, Ld0/J;->e:Ld0/X;

    .line 38
    .line 39
    invoke-virtual {p1}, Ld0/X;->invalidate()V

    .line 40
    .line 41
    .line 42
    invoke-direct {p0}, Ld0/J;->U()V

    .line 43
    .line 44
    .line 45
    :cond_2
    return-void
.end method

.method public N(J)V
    .locals 6

    .line 1
    iput-wide p1, p0, Ld0/J;->y:J

    .line 2
    .line 3
    const-wide v0, 0x7fffffff7fffffffL

    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    and-long/2addr v0, p1

    .line 9
    const-wide v2, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    cmp-long v0, v0, v2

    .line 15
    .line 16
    const-wide v1, 0xffffffffL

    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    const/16 v3, 0x20

    .line 22
    .line 23
    if-nez v0, :cond_1

    .line 24
    .line 25
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 26
    .line 27
    const/16 p2, 0x1c

    .line 28
    .line 29
    if-lt p1, p2, :cond_0

    .line 30
    .line 31
    sget-object p1, Ld0/b0;->a:Ld0/b0;

    .line 32
    .line 33
    iget-object p2, p0, Ld0/J;->e:Ld0/X;

    .line 34
    .line 35
    invoke-virtual {p1, p2}, Ld0/b0;->a(Landroid/view/View;)V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :cond_0
    const/4 p1, 0x1

    .line 40
    iput-boolean p1, p0, Ld0/J;->x:Z

    .line 41
    .line 42
    iget-object p1, p0, Ld0/J;->e:Ld0/X;

    .line 43
    .line 44
    iget-wide v4, p0, Ld0/J;->n:J

    .line 45
    .line 46
    shr-long v3, v4, v3

    .line 47
    .line 48
    long-to-int p2, v3

    .line 49
    int-to-float p2, p2

    .line 50
    const/high16 v0, 0x40000000    # 2.0f

    .line 51
    .line 52
    div-float/2addr p2, v0

    .line 53
    invoke-virtual {p1, p2}, Landroid/view/View;->setPivotX(F)V

    .line 54
    .line 55
    .line 56
    iget-object p1, p0, Ld0/J;->e:Ld0/X;

    .line 57
    .line 58
    iget-wide v3, p0, Ld0/J;->n:J

    .line 59
    .line 60
    and-long/2addr v1, v3

    .line 61
    long-to-int p2, v1

    .line 62
    int-to-float p2, p2

    .line 63
    div-float/2addr p2, v0

    .line 64
    invoke-virtual {p1, p2}, Landroid/view/View;->setPivotY(F)V

    .line 65
    .line 66
    .line 67
    return-void

    .line 68
    :cond_1
    const/4 v0, 0x0

    .line 69
    iput-boolean v0, p0, Ld0/J;->x:Z

    .line 70
    .line 71
    iget-object v0, p0, Ld0/J;->e:Ld0/X;

    .line 72
    .line 73
    shr-long v3, p1, v3

    .line 74
    .line 75
    long-to-int v3, v3

    .line 76
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 77
    .line 78
    .line 79
    move-result v3

    .line 80
    invoke-virtual {v0, v3}, Landroid/view/View;->setPivotX(F)V

    .line 81
    .line 82
    .line 83
    iget-object v0, p0, Ld0/J;->e:Ld0/X;

    .line 84
    .line 85
    and-long/2addr p1, v1

    .line 86
    long-to-int p1, p1

    .line 87
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 88
    .line 89
    .line 90
    move-result p1

    .line 91
    invoke-virtual {v0, p1}, Landroid/view/View;->setPivotY(F)V

    .line 92
    .line 93
    .line 94
    return-void
.end method

.method public O(LK0/d;LK0/t;Ld0/c;Lkotlin/jvm/functions/Function1;)V
    .locals 18

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    move-object/from16 v4, p4

    .line 10
    .line 11
    iget-object v5, v1, Ld0/J;->e:Ld0/X;

    .line 12
    .line 13
    invoke-virtual {v5}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 14
    .line 15
    .line 16
    move-result-object v5

    .line 17
    if-nez v5, :cond_0

    .line 18
    .line 19
    iget-object v5, v1, Ld0/J;->b:Landroidx/compose/ui/graphics/layer/view/a;

    .line 20
    .line 21
    iget-object v6, v1, Ld0/J;->e:Ld0/X;

    .line 22
    .line 23
    invoke-virtual {v5, v6}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 24
    .line 25
    .line 26
    :cond_0
    iget-object v5, v1, Ld0/J;->e:Ld0/X;

    .line 27
    .line 28
    invoke-virtual {v5, v0, v2, v3, v4}, Ld0/X;->b(LK0/d;LK0/t;Ld0/c;Lkotlin/jvm/functions/Function1;)V

    .line 29
    .line 30
    .line 31
    iget-object v5, v1, Ld0/J;->e:Ld0/X;

    .line 32
    .line 33
    invoke-virtual {v5}, Landroid/view/View;->isAttachedToWindow()Z

    .line 34
    .line 35
    .line 36
    move-result v5

    .line 37
    if-eqz v5, :cond_3

    .line 38
    .line 39
    iget-object v5, v1, Ld0/J;->e:Ld0/X;

    .line 40
    .line 41
    const/4 v6, 0x4

    .line 42
    invoke-virtual {v5, v6}, Landroid/view/View;->setVisibility(I)V

    .line 43
    .line 44
    .line 45
    iget-object v5, v1, Ld0/J;->e:Ld0/X;

    .line 46
    .line 47
    const/4 v6, 0x0

    .line 48
    invoke-virtual {v5, v6}, Landroid/view/View;->setVisibility(I)V

    .line 49
    .line 50
    .line 51
    invoke-direct {v1}, Ld0/J;->U()V

    .line 52
    .line 53
    .line 54
    iget-object v5, v1, Ld0/J;->i:Landroid/graphics/Picture;

    .line 55
    .line 56
    if-eqz v5, :cond_3

    .line 57
    .line 58
    iget-wide v6, v1, Ld0/J;->n:J

    .line 59
    .line 60
    const/16 v8, 0x20

    .line 61
    .line 62
    shr-long v8, v6, v8

    .line 63
    .line 64
    long-to-int v8, v8

    .line 65
    const-wide v9, 0xffffffffL

    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    and-long/2addr v6, v9

    .line 71
    long-to-int v6, v6

    .line 72
    invoke-virtual {v5, v8, v6}, Landroid/graphics/Picture;->beginRecording(II)Landroid/graphics/Canvas;

    .line 73
    .line 74
    .line 75
    move-result-object v6

    .line 76
    :try_start_0
    iget-object v7, v1, Ld0/J;->k:La0/T;

    .line 77
    .line 78
    if-eqz v7, :cond_2

    .line 79
    .line 80
    invoke-virtual {v7}, La0/T;->a()La0/D;

    .line 81
    .line 82
    .line 83
    move-result-object v8

    .line 84
    invoke-virtual {v8}, La0/D;->o()Landroid/graphics/Canvas;

    .line 85
    .line 86
    .line 87
    move-result-object v8

    .line 88
    invoke-virtual {v7}, La0/T;->a()La0/D;

    .line 89
    .line 90
    .line 91
    move-result-object v9

    .line 92
    invoke-virtual {v9, v6}, La0/D;->p(Landroid/graphics/Canvas;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v7}, La0/T;->a()La0/D;

    .line 96
    .line 97
    .line 98
    move-result-object v6

    .line 99
    iget-object v9, v1, Ld0/J;->j:Lc0/a;

    .line 100
    .line 101
    if-eqz v9, :cond_1

    .line 102
    .line 103
    iget-wide v10, v1, Ld0/J;->n:J

    .line 104
    .line 105
    invoke-static {v10, v11}, LK0/s;->c(J)J

    .line 106
    .line 107
    .line 108
    move-result-wide v10

    .line 109
    invoke-interface {v9}, Lc0/f;->T0()Lc0/d;

    .line 110
    .line 111
    .line 112
    move-result-object v12

    .line 113
    invoke-interface {v12}, Lc0/d;->getDensity()LK0/d;

    .line 114
    .line 115
    .line 116
    move-result-object v12

    .line 117
    invoke-interface {v9}, Lc0/f;->T0()Lc0/d;

    .line 118
    .line 119
    .line 120
    move-result-object v13

    .line 121
    invoke-interface {v13}, Lc0/d;->getLayoutDirection()LK0/t;

    .line 122
    .line 123
    .line 124
    move-result-object v13

    .line 125
    invoke-interface {v9}, Lc0/f;->T0()Lc0/d;

    .line 126
    .line 127
    .line 128
    move-result-object v14

    .line 129
    invoke-interface {v14}, Lc0/d;->F()La0/S;

    .line 130
    .line 131
    .line 132
    move-result-object v14

    .line 133
    invoke-interface {v9}, Lc0/f;->T0()Lc0/d;

    .line 134
    .line 135
    .line 136
    move-result-object v15

    .line 137
    move-object/from16 v16, v7

    .line 138
    .line 139
    move-object/from16 v17, v8

    .line 140
    .line 141
    invoke-interface {v15}, Lc0/d;->B()J

    .line 142
    .line 143
    .line 144
    move-result-wide v7

    .line 145
    invoke-interface {v9}, Lc0/f;->T0()Lc0/d;

    .line 146
    .line 147
    .line 148
    move-result-object v15

    .line 149
    invoke-interface {v15}, Lc0/d;->H()Ld0/c;

    .line 150
    .line 151
    .line 152
    move-result-object v15

    .line 153
    invoke-interface {v9}, Lc0/f;->T0()Lc0/d;

    .line 154
    .line 155
    .line 156
    move-result-object v1

    .line 157
    invoke-interface {v1, v0}, Lc0/d;->b(LK0/d;)V

    .line 158
    .line 159
    .line 160
    invoke-interface {v1, v2}, Lc0/d;->C(LK0/t;)V

    .line 161
    .line 162
    .line 163
    invoke-interface {v1, v6}, Lc0/d;->I(La0/S;)V

    .line 164
    .line 165
    .line 166
    invoke-interface {v1, v10, v11}, Lc0/d;->G(J)V

    .line 167
    .line 168
    .line 169
    invoke-interface {v1, v3}, Lc0/d;->E(Ld0/c;)V

    .line 170
    .line 171
    .line 172
    invoke-interface {v6}, La0/S;->l()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 173
    .line 174
    .line 175
    :try_start_1
    invoke-interface {v4, v9}, Lkotlin/jvm/functions/Function1;->c(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 176
    .line 177
    .line 178
    :try_start_2
    invoke-interface {v6}, La0/S;->g()V

    .line 179
    .line 180
    .line 181
    invoke-interface {v9}, Lc0/f;->T0()Lc0/d;

    .line 182
    .line 183
    .line 184
    move-result-object v0

    .line 185
    invoke-interface {v0, v12}, Lc0/d;->b(LK0/d;)V

    .line 186
    .line 187
    .line 188
    invoke-interface {v0, v13}, Lc0/d;->C(LK0/t;)V

    .line 189
    .line 190
    .line 191
    invoke-interface {v0, v14}, Lc0/d;->I(La0/S;)V

    .line 192
    .line 193
    .line 194
    invoke-interface {v0, v7, v8}, Lc0/d;->G(J)V

    .line 195
    .line 196
    .line 197
    invoke-interface {v0, v15}, Lc0/d;->E(Ld0/c;)V

    .line 198
    .line 199
    .line 200
    goto :goto_0

    .line 201
    :catchall_0
    move-exception v0

    .line 202
    goto :goto_1

    .line 203
    :catchall_1
    move-exception v0

    .line 204
    invoke-interface {v6}, La0/S;->g()V

    .line 205
    .line 206
    .line 207
    invoke-interface {v9}, Lc0/f;->T0()Lc0/d;

    .line 208
    .line 209
    .line 210
    move-result-object v1

    .line 211
    invoke-interface {v1, v12}, Lc0/d;->b(LK0/d;)V

    .line 212
    .line 213
    .line 214
    invoke-interface {v1, v13}, Lc0/d;->C(LK0/t;)V

    .line 215
    .line 216
    .line 217
    invoke-interface {v1, v14}, Lc0/d;->I(La0/S;)V

    .line 218
    .line 219
    .line 220
    invoke-interface {v1, v7, v8}, Lc0/d;->G(J)V

    .line 221
    .line 222
    .line 223
    invoke-interface {v1, v15}, Lc0/d;->E(Ld0/c;)V

    .line 224
    .line 225
    .line 226
    throw v0

    .line 227
    :cond_1
    move-object/from16 v16, v7

    .line 228
    .line 229
    move-object/from16 v17, v8

    .line 230
    .line 231
    :goto_0
    invoke-virtual/range {v16 .. v16}, La0/T;->a()La0/D;

    .line 232
    .line 233
    .line 234
    move-result-object v0

    .line 235
    move-object/from16 v1, v17

    .line 236
    .line 237
    invoke-virtual {v0, v1}, La0/D;->p(Landroid/graphics/Canvas;)V

    .line 238
    .line 239
    .line 240
    sget-object v0, LMa/D;->a:LMa/D;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 241
    .line 242
    :cond_2
    invoke-virtual {v5}, Landroid/graphics/Picture;->endRecording()V

    .line 243
    .line 244
    .line 245
    return-void

    .line 246
    :goto_1
    invoke-virtual {v5}, Landroid/graphics/Picture;->endRecording()V

    .line 247
    .line 248
    .line 249
    throw v0

    .line 250
    :cond_3
    return-void
.end method

.method public P(I)V
    .locals 0

    .line 1
    iput p1, p0, Ld0/J;->v:I

    .line 2
    .line 3
    invoke-direct {p0}, Ld0/J;->Y()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public Q()F
    .locals 1

    .line 1
    iget v0, p0, Ld0/J;->D:F

    .line 2
    .line 3
    return v0
.end method

.method public S()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Ld0/J;->r:Z

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Ld0/J;->e:Ld0/X;

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/view/View;->getClipToOutline()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    return v0

    .line 16
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 17
    return v0
.end method

.method public a()F
    .locals 1

    .line 1
    iget v0, p0, Ld0/J;->w:F

    .line 2
    .line 3
    return v0
.end method

.method public b()La0/u0;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public c(La0/a0;)V
    .locals 1

    .line 1
    iput-object p1, p0, Ld0/J;->u:La0/a0;

    .line 2
    .line 3
    invoke-direct {p0}, Ld0/J;->T()Landroid/graphics/Paint;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ld0/J;->Y()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public d(I)V
    .locals 2

    .line 1
    iput p1, p0, Ld0/J;->t:I

    .line 2
    .line 3
    invoke-direct {p0}, Ld0/J;->T()Landroid/graphics/Paint;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Landroid/graphics/PorterDuffXfermode;

    .line 8
    .line 9
    invoke-static {p1}, Landroidx/compose/ui/graphics/a;->b(I)Landroid/graphics/PorterDuff$Mode;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-direct {v1, p1}, Landroid/graphics/PorterDuffXfermode;-><init>(Landroid/graphics/PorterDuff$Mode;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setXfermode(Landroid/graphics/Xfermode;)Landroid/graphics/Xfermode;

    .line 17
    .line 18
    .line 19
    invoke-direct {p0}, Ld0/J;->Y()V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public e(F)V
    .locals 1

    .line 1
    iput p1, p0, Ld0/J;->w:F

    .line 2
    .line 3
    iget-object v0, p0, Ld0/J;->e:Ld0/X;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroid/view/View;->setAlpha(F)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public f(F)V
    .locals 1

    .line 1
    iput p1, p0, Ld0/J;->C:F

    .line 2
    .line 3
    iget-object v0, p0, Ld0/J;->e:Ld0/X;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroid/view/View;->setTranslationY(F)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public g()La0/a0;
    .locals 1

    .line 1
    iget-object v0, p0, Ld0/J;->u:La0/a0;

    .line 2
    .line 3
    return-object v0
.end method

.method public h()F
    .locals 1

    .line 1
    iget v0, p0, Ld0/J;->H:F

    .line 2
    .line 3
    return v0
.end method

.method public i()F
    .locals 1

    .line 1
    iget v0, p0, Ld0/J;->I:F

    .line 2
    .line 3
    return v0
.end method

.method public j(J)V
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1c

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    iput-wide p1, p0, Ld0/J;->E:J

    .line 8
    .line 9
    sget-object v0, Ld0/b0;->a:Ld0/b0;

    .line 10
    .line 11
    iget-object v1, p0, Ld0/J;->e:Ld0/X;

    .line 12
    .line 13
    invoke-static {p1, p2}, La0/b0;->g(J)I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    invoke-virtual {v0, v1, p1}, Ld0/b0;->b(Landroid/view/View;I)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public k(F)V
    .locals 1

    .line 1
    iput p1, p0, Ld0/J;->z:F

    .line 2
    .line 3
    iget-object v0, p0, Ld0/J;->e:Ld0/X;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroid/view/View;->setScaleX(F)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public l()F
    .locals 2

    .line 1
    iget-object v0, p0, Ld0/J;->e:Ld0/X;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getCameraDistance()F

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Ld0/J;->f:Landroid/content/res/Resources;

    .line 8
    .line 9
    invoke-virtual {v1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    iget v1, v1, Landroid/util/DisplayMetrics;->densityDpi:I

    .line 14
    .line 15
    int-to-float v1, v1

    .line 16
    div-float/2addr v0, v1

    .line 17
    return v0
.end method

.method public m(Z)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    iget-boolean v2, p0, Ld0/J;->q:Z

    .line 6
    .line 7
    if-nez v2, :cond_0

    .line 8
    .line 9
    move v2, v1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move v2, v0

    .line 12
    :goto_0
    iput-boolean v2, p0, Ld0/J;->r:Z

    .line 13
    .line 14
    iput-boolean v1, p0, Ld0/J;->o:Z

    .line 15
    .line 16
    iget-object v2, p0, Ld0/J;->e:Ld0/X;

    .line 17
    .line 18
    if-eqz p1, :cond_1

    .line 19
    .line 20
    iget-boolean p1, p0, Ld0/J;->q:Z

    .line 21
    .line 22
    if-eqz p1, :cond_1

    .line 23
    .line 24
    move v0, v1

    .line 25
    :cond_1
    invoke-virtual {v2, v0}, Landroid/view/View;->setClipToOutline(Z)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public n(J)V
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1c

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    iput-wide p1, p0, Ld0/J;->F:J

    .line 8
    .line 9
    sget-object v0, Ld0/b0;->a:Ld0/b0;

    .line 10
    .line 11
    iget-object v1, p0, Ld0/J;->e:Ld0/X;

    .line 12
    .line 13
    invoke-static {p1, p2}, La0/b0;->g(J)I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    invoke-virtual {v0, v1, p1}, Ld0/b0;->c(Landroid/view/View;I)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public o()I
    .locals 1

    .line 1
    iget v0, p0, Ld0/J;->t:I

    .line 2
    .line 3
    return v0
.end method

.method public p(F)V
    .locals 2

    .line 1
    iget-object v0, p0, Ld0/J;->e:Ld0/X;

    .line 2
    .line 3
    iget-object v1, p0, Ld0/J;->f:Landroid/content/res/Resources;

    .line 4
    .line 5
    invoke-virtual {v1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget v1, v1, Landroid/util/DisplayMetrics;->densityDpi:I

    .line 10
    .line 11
    int-to-float v1, v1

    .line 12
    mul-float/2addr p1, v1

    .line 13
    invoke-virtual {v0, p1}, Landroid/view/View;->setCameraDistance(F)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public q(F)V
    .locals 1

    .line 1
    iput p1, p0, Ld0/J;->G:F

    .line 2
    .line 3
    iget-object v0, p0, Ld0/J;->e:Ld0/X;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroid/view/View;->setRotationX(F)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public r(F)V
    .locals 1

    .line 1
    iput p1, p0, Ld0/J;->H:F

    .line 2
    .line 3
    iget-object v0, p0, Ld0/J;->e:Ld0/X;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroid/view/View;->setRotationY(F)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public s()F
    .locals 1

    .line 1
    iget v0, p0, Ld0/J;->z:F

    .line 2
    .line 3
    return v0
.end method

.method public t(F)V
    .locals 1

    .line 1
    iput p1, p0, Ld0/J;->D:F

    .line 2
    .line 3
    iget-object v0, p0, Ld0/J;->e:Ld0/X;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroid/view/View;->setElevation(F)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public u(F)V
    .locals 1

    .line 1
    iput p1, p0, Ld0/J;->I:F

    .line 2
    .line 3
    iget-object v0, p0, Ld0/J;->e:Ld0/X;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroid/view/View;->setRotation(F)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public v()V
    .locals 2

    .line 1
    iget-object v0, p0, Ld0/J;->b:Landroidx/compose/ui/graphics/layer/view/a;

    .line 2
    .line 3
    iget-object v1, p0, Ld0/J;->e:Ld0/X;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->removeViewInLayout(Landroid/view/View;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public w(F)V
    .locals 1

    .line 1
    iput p1, p0, Ld0/J;->A:F

    .line 2
    .line 3
    iget-object v0, p0, Ld0/J;->e:Ld0/X;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroid/view/View;->setScaleY(F)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public x(La0/u0;)V
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1f

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    sget-object v0, Ld0/d0;->a:Ld0/d0;

    .line 8
    .line 9
    iget-object v1, p0, Ld0/J;->e:Ld0/X;

    .line 10
    .line 11
    invoke-virtual {v0, v1, p1}, Ld0/d0;->a(Landroid/view/View;La0/u0;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public y()I
    .locals 1

    .line 1
    iget v0, p0, Ld0/J;->v:I

    .line 2
    .line 3
    return v0
.end method

.method public z(IIJ)V
    .locals 5

    .line 1
    iget-wide v0, p0, Ld0/J;->n:J

    .line 2
    .line 3
    invoke-static {v0, v1, p3, p4}, LK0/r;->e(JJ)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    invoke-virtual {p0}, Ld0/J;->S()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    iput-boolean v0, p0, Ld0/J;->o:Z

    .line 17
    .line 18
    :cond_0
    iget-object v0, p0, Ld0/J;->e:Ld0/X;

    .line 19
    .line 20
    const/16 v1, 0x20

    .line 21
    .line 22
    shr-long v1, p3, v1

    .line 23
    .line 24
    long-to-int v1, v1

    .line 25
    add-int v2, p1, v1

    .line 26
    .line 27
    const-wide v3, 0xffffffffL

    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    and-long/2addr v3, p3

    .line 33
    long-to-int v3, v3

    .line 34
    add-int v4, p2, v3

    .line 35
    .line 36
    invoke-virtual {v0, p1, p2, v2, v4}, Landroid/view/View;->layout(IIII)V

    .line 37
    .line 38
    .line 39
    iput-wide p3, p0, Ld0/J;->n:J

    .line 40
    .line 41
    iget-boolean p3, p0, Ld0/J;->x:Z

    .line 42
    .line 43
    if-eqz p3, :cond_3

    .line 44
    .line 45
    iget-object p3, p0, Ld0/J;->e:Ld0/X;

    .line 46
    .line 47
    int-to-float p4, v1

    .line 48
    const/high16 v0, 0x40000000    # 2.0f

    .line 49
    .line 50
    div-float/2addr p4, v0

    .line 51
    invoke-virtual {p3, p4}, Landroid/view/View;->setPivotX(F)V

    .line 52
    .line 53
    .line 54
    iget-object p3, p0, Ld0/J;->e:Ld0/X;

    .line 55
    .line 56
    int-to-float p4, v3

    .line 57
    div-float/2addr p4, v0

    .line 58
    invoke-virtual {p3, p4}, Landroid/view/View;->setPivotY(F)V

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_1
    iget p3, p0, Ld0/J;->l:I

    .line 63
    .line 64
    if-eq p3, p1, :cond_2

    .line 65
    .line 66
    iget-object p4, p0, Ld0/J;->e:Ld0/X;

    .line 67
    .line 68
    sub-int p3, p1, p3

    .line 69
    .line 70
    invoke-virtual {p4, p3}, Landroid/view/View;->offsetLeftAndRight(I)V

    .line 71
    .line 72
    .line 73
    :cond_2
    iget p3, p0, Ld0/J;->m:I

    .line 74
    .line 75
    if-eq p3, p2, :cond_3

    .line 76
    .line 77
    iget-object p4, p0, Ld0/J;->e:Ld0/X;

    .line 78
    .line 79
    sub-int p3, p2, p3

    .line 80
    .line 81
    invoke-virtual {p4, p3}, Landroid/view/View;->offsetTopAndBottom(I)V

    .line 82
    .line 83
    .line 84
    :cond_3
    :goto_0
    iput p1, p0, Ld0/J;->l:I

    .line 85
    .line 86
    iput p2, p0, Ld0/J;->m:I

    .line 87
    .line 88
    return-void
.end method
