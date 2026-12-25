.class public final synthetic Lcom/swmansion/reanimated/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:Landroid/view/View;

.field public final synthetic r:I

.field public final synthetic s:I


# direct methods
.method public synthetic constructor <init>(Landroid/view/View;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/swmansion/reanimated/b;->q:Landroid/view/View;

    iput p2, p0, Lcom/swmansion/reanimated/b;->r:I

    iput p3, p0, Lcom/swmansion/reanimated/b;->s:I

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/swmansion/reanimated/b;->q:Landroid/view/View;

    iget v1, p0, Lcom/swmansion/reanimated/b;->r:I

    iget v2, p0, Lcom/swmansion/reanimated/b;->s:I

    invoke-static {v0, v1, v2}, Lcom/swmansion/reanimated/NativeMethodsHelper;->b(Landroid/view/View;II)V

    return-void
.end method
