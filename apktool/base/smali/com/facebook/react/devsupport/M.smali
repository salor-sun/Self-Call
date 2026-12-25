.class public final synthetic Lcom/facebook/react/devsupport/M;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# instance fields
.field public final synthetic q:[LM5/d;

.field public final synthetic r:Lcom/facebook/react/devsupport/O;


# direct methods
.method public synthetic constructor <init>([LM5/d;Lcom/facebook/react/devsupport/O;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/facebook/react/devsupport/M;->q:[LM5/d;

    iput-object p2, p0, Lcom/facebook/react/devsupport/M;->r:Lcom/facebook/react/devsupport/O;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/content/DialogInterface;I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/facebook/react/devsupport/M;->q:[LM5/d;

    iget-object v1, p0, Lcom/facebook/react/devsupport/M;->r:Lcom/facebook/react/devsupport/O;

    invoke-static {v0, v1, p1, p2}, Lcom/facebook/react/devsupport/O;->V([LM5/d;Lcom/facebook/react/devsupport/O;Landroid/content/DialogInterface;I)V

    return-void
.end method
