.class public final Lr6/m;
.super Landroid/view/animation/Animation;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lr6/m$a;
    }
.end annotation


# instance fields
.field private final q:F

.field private final r:Ljava/lang/ref/WeakReference;

.field private final s:F


# direct methods
.method public constructor <init>(Landroid/view/View;FF)V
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
    iput p2, p0, Lr6/m;->q:F

    .line 10
    .line 11
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 12
    .line 13
    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lr6/m;->r:Ljava/lang/ref/WeakReference;

    .line 17
    .line 18
    sub-float/2addr p3, p2

    .line 19
    iput p3, p0, Lr6/m;->s:F

    .line 20
    .line 21
    new-instance p2, Lr6/m$a;

    .line 22
    .line 23
    invoke-direct {p2, p1}, Lr6/m$a;-><init>(Landroid/view/View;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, p2}, Landroid/view/animation/Animation;->setAnimationListener(Landroid/view/animation/Animation$AnimationListener;)V

    .line 27
    .line 28
    .line 29
    const-string p1, "OpacityAnimation"

    .line 30
    .line 31
    sget-object p2, LG5/a;->r:LG5/a;

    .line 32
    .line 33
    invoke-static {p1, p2}, LG5/b;->a(Ljava/lang/String;LG5/a;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method


# virtual methods
.method public applyTransformation(FLandroid/view/animation/Transformation;)V
    .locals 2

    .line 1
    const-string v0, "t"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p2, p0, Lr6/m;->r:Ljava/lang/ref/WeakReference;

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
    iget v0, p0, Lr6/m;->q:F

    .line 17
    .line 18
    iget v1, p0, Lr6/m;->s:F

    .line 19
    .line 20
    mul-float/2addr v1, p1

    .line 21
    add-float/2addr v0, v1

    .line 22
    invoke-virtual {p2, v0}, Landroid/view/View;->setAlpha(F)V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method

.method public willChangeBounds()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method
