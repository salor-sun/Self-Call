.class public final Lr6/n;
.super Landroid/view/animation/Animation;
.source "SourceFile"

# interfaces
.implements Lr6/k;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lr6/n$a;
    }
.end annotation


# static fields
.field private static final z:Lr6/n$a;


# instance fields
.field private final q:Ljava/lang/ref/WeakReference;

.field private r:F

.field private s:F

.field private t:F

.field private u:F

.field private v:I

.field private w:I

.field private x:I

.field private y:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lr6/n$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lr6/n$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lr6/n;->z:Lr6/n$a;

    .line 8
    .line 9
    const-string v0, "PositionAndSizeAnimation"

    .line 10
    .line 11
    sget-object v1, LG5/a;->r:LG5/a;

    .line 12
    .line 13
    invoke-static {v0, v1}, LG5/b;->a(Ljava/lang/String;LG5/a;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public constructor <init>(Landroid/view/View;IIII)V
    .locals 1

    .line 1
    const-string v0, "view"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Landroid/view/animation/Animation;-><init>()V

    .line 7
    .line 8
    .line 9
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 10
    .line 11
    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lr6/n;->q:Ljava/lang/ref/WeakReference;

    .line 15
    .line 16
    invoke-direct {p0, p2, p3, p4, p5}, Lr6/n;->d(IIII)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method private final d(IIII)V
    .locals 3

    .line 1
    iget-object v0, p0, Lr6/n;->q:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/view/View;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/view/View;->getX()F

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    invoke-virtual {v0}, Landroid/view/View;->getTranslationX()F

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    sub-float/2addr v1, v2

    .line 20
    iput v1, p0, Lr6/n;->r:F

    .line 21
    .line 22
    invoke-virtual {v0}, Landroid/view/View;->getY()F

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    invoke-virtual {v0}, Landroid/view/View;->getTranslationY()F

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    sub-float/2addr v1, v2

    .line 31
    iput v1, p0, Lr6/n;->s:F

    .line 32
    .line 33
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    iput v1, p0, Lr6/n;->v:I

    .line 38
    .line 39
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    iput v0, p0, Lr6/n;->w:I

    .line 44
    .line 45
    int-to-float p1, p1

    .line 46
    iget v1, p0, Lr6/n;->r:F

    .line 47
    .line 48
    sub-float/2addr p1, v1

    .line 49
    iput p1, p0, Lr6/n;->t:F

    .line 50
    .line 51
    int-to-float p1, p2

    .line 52
    iget p2, p0, Lr6/n;->s:F

    .line 53
    .line 54
    sub-float/2addr p1, p2

    .line 55
    iput p1, p0, Lr6/n;->u:F

    .line 56
    .line 57
    iget p1, p0, Lr6/n;->v:I

    .line 58
    .line 59
    sub-int/2addr p3, p1

    .line 60
    iput p3, p0, Lr6/n;->x:I

    .line 61
    .line 62
    sub-int/2addr p4, v0

    .line 63
    iput p4, p0, Lr6/n;->y:I

    .line 64
    .line 65
    :cond_0
    return-void
.end method


# virtual methods
.method protected applyTransformation(FLandroid/view/animation/Transformation;)V
    .locals 5

    .line 1
    const-string v0, "t"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p2, p0, Lr6/n;->q:Ljava/lang/ref/WeakReference;

    .line 7
    .line 8
    invoke-virtual {p2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    check-cast p2, Landroid/view/View;

    .line 13
    .line 14
    if-eqz p2, :cond_0

    .line 15
    .line 16
    iget v0, p0, Lr6/n;->r:F

    .line 17
    .line 18
    iget v1, p0, Lr6/n;->t:F

    .line 19
    .line 20
    mul-float/2addr v1, p1

    .line 21
    add-float/2addr v0, v1

    .line 22
    iget v1, p0, Lr6/n;->s:F

    .line 23
    .line 24
    iget v2, p0, Lr6/n;->u:F

    .line 25
    .line 26
    mul-float/2addr v2, p1

    .line 27
    add-float/2addr v1, v2

    .line 28
    iget v2, p0, Lr6/n;->v:I

    .line 29
    .line 30
    int-to-float v2, v2

    .line 31
    iget v3, p0, Lr6/n;->x:I

    .line 32
    .line 33
    int-to-float v3, v3

    .line 34
    mul-float/2addr v3, p1

    .line 35
    add-float/2addr v2, v3

    .line 36
    iget v3, p0, Lr6/n;->w:I

    .line 37
    .line 38
    int-to-float v3, v3

    .line 39
    iget v4, p0, Lr6/n;->y:I

    .line 40
    .line 41
    int-to-float v4, v4

    .line 42
    mul-float/2addr v4, p1

    .line 43
    add-float/2addr v3, v4

    .line 44
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    .line 49
    .line 50
    .line 51
    move-result v4

    .line 52
    add-float/2addr v0, v2

    .line 53
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    add-float/2addr v1, v3

    .line 58
    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    .line 59
    .line 60
    .line 61
    move-result v1

    .line 62
    invoke-virtual {p2, p1, v4, v0, v1}, Landroid/view/View;->layout(IIII)V

    .line 63
    .line 64
    .line 65
    :cond_0
    return-void
.end method

.method public c(IIII)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lr6/n;->d(IIII)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public isValid()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lr6/n;->q:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    return v0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    return v0
.end method

.method public willChangeBounds()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method
