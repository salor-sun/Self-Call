.class public final synthetic Lcom/swmansion/reanimated/layoutReanimation/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:Ljava/util/ArrayList;

.field public final synthetic r:Landroid/view/View;

.field public final synthetic s:Lcom/facebook/react/uimanager/ViewGroupManager;

.field public final synthetic t:Landroid/view/ViewGroup;


# direct methods
.method public synthetic constructor <init>(Ljava/util/ArrayList;Landroid/view/View;Lcom/facebook/react/uimanager/ViewGroupManager;Landroid/view/ViewGroup;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/swmansion/reanimated/layoutReanimation/c;->q:Ljava/util/ArrayList;

    iput-object p2, p0, Lcom/swmansion/reanimated/layoutReanimation/c;->r:Landroid/view/View;

    iput-object p3, p0, Lcom/swmansion/reanimated/layoutReanimation/c;->s:Lcom/facebook/react/uimanager/ViewGroupManager;

    iput-object p4, p0, Lcom/swmansion/reanimated/layoutReanimation/c;->t:Landroid/view/ViewGroup;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/swmansion/reanimated/layoutReanimation/c;->q:Ljava/util/ArrayList;

    iget-object v1, p0, Lcom/swmansion/reanimated/layoutReanimation/c;->r:Landroid/view/View;

    iget-object v2, p0, Lcom/swmansion/reanimated/layoutReanimation/c;->s:Lcom/facebook/react/uimanager/ViewGroupManager;

    iget-object v3, p0, Lcom/swmansion/reanimated/layoutReanimation/c;->t:Landroid/view/ViewGroup;

    invoke-static {v0, v1, v2, v3}, Lcom/swmansion/reanimated/layoutReanimation/ReanimatedNativeHierarchyManager;->j(Ljava/util/ArrayList;Landroid/view/View;Lcom/facebook/react/uimanager/ViewGroupManager;Landroid/view/ViewGroup;)V

    return-void
.end method
