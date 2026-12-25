.class public final synthetic Lcom/swmansion/rnscreens/S;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/animation/ValueAnimator$AnimatorUpdateListener;


# instance fields
.field public final synthetic a:Lcom/swmansion/rnscreens/T;


# direct methods
.method public synthetic constructor <init>(Lcom/swmansion/rnscreens/T;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/swmansion/rnscreens/S;->a:Lcom/swmansion/rnscreens/T;

    return-void
.end method


# virtual methods
.method public final onAnimationUpdate(Landroid/animation/ValueAnimator;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/S;->a:Lcom/swmansion/rnscreens/T;

    invoke-static {v0, p1}, Lcom/swmansion/rnscreens/T;->n2(Lcom/swmansion/rnscreens/T;Landroid/animation/ValueAnimator;)V

    return-void
.end method
