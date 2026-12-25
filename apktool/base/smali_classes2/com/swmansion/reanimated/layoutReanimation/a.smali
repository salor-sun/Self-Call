.class public final synthetic Lcom/swmansion/reanimated/layoutReanimation/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp6/i;


# instance fields
.field public final synthetic a:Lcom/swmansion/reanimated/layoutReanimation/ReaLayoutAnimator;


# direct methods
.method public synthetic constructor <init>(Lcom/swmansion/reanimated/layoutReanimation/ReaLayoutAnimator;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/swmansion/reanimated/layoutReanimation/a;->a:Lcom/swmansion/reanimated/layoutReanimation/ReaLayoutAnimator;

    return-void
.end method


# virtual methods
.method public final onEventDispatch(Lp6/d;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/swmansion/reanimated/layoutReanimation/a;->a:Lcom/swmansion/reanimated/layoutReanimation/ReaLayoutAnimator;

    invoke-static {v0, p1}, Lcom/swmansion/reanimated/layoutReanimation/ReaLayoutAnimator;->e(Lcom/swmansion/reanimated/layoutReanimation/ReaLayoutAnimator;Lp6/d;)V

    return-void
.end method
