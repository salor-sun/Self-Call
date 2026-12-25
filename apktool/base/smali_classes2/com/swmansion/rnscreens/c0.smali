.class public final synthetic Lcom/swmansion/rnscreens/c0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:Landroid/view/Window;

.field public final synthetic r:I


# direct methods
.method public synthetic constructor <init>(Landroid/view/Window;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/swmansion/rnscreens/c0;->q:Landroid/view/Window;

    iput p2, p0, Lcom/swmansion/rnscreens/c0;->r:I

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/c0;->q:Landroid/view/Window;

    iget v1, p0, Lcom/swmansion/rnscreens/c0;->r:I

    invoke-static {v0, v1}, Lcom/swmansion/rnscreens/d0;->c(Landroid/view/Window;I)V

    return-void
.end method
