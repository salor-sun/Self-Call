.class public final synthetic Lcom/swmansion/rnscreens/M;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/animation/ValueAnimator$AnimatorUpdateListener;


# instance fields
.field public final synthetic a:LC8/e;


# direct methods
.method public synthetic constructor <init>(LC8/e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/swmansion/rnscreens/M;->a:LC8/e;

    return-void
.end method


# virtual methods
.method public final onAnimationUpdate(Landroid/animation/ValueAnimator;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/M;->a:LC8/e;

    invoke-static {v0, p1}, Lcom/swmansion/rnscreens/T;->o2(LC8/e;Landroid/animation/ValueAnimator;)V

    return-void
.end method
