.class public final synthetic Lcom/swmansion/rnscreens/V;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic q:Lcom/swmansion/rnscreens/W;


# direct methods
.method public synthetic constructor <init>(Lcom/swmansion/rnscreens/W;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/swmansion/rnscreens/V;->q:Lcom/swmansion/rnscreens/W;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/V;->q:Lcom/swmansion/rnscreens/W;

    invoke-static {v0, p1}, Lcom/swmansion/rnscreens/W;->c(Lcom/swmansion/rnscreens/W;Landroid/view/View;)V

    return-void
.end method
