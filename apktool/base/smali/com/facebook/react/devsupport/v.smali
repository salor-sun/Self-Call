.class public final synthetic Lcom/facebook/react/devsupport/v;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:Lcom/facebook/react/devsupport/O;

.field public final synthetic r:Ljava/lang/String;

.field public final synthetic s:[LM5/j;

.field public final synthetic t:I

.field public final synthetic u:LM5/f;


# direct methods
.method public synthetic constructor <init>(Lcom/facebook/react/devsupport/O;Ljava/lang/String;[LM5/j;ILM5/f;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/facebook/react/devsupport/v;->q:Lcom/facebook/react/devsupport/O;

    iput-object p2, p0, Lcom/facebook/react/devsupport/v;->r:Ljava/lang/String;

    iput-object p3, p0, Lcom/facebook/react/devsupport/v;->s:[LM5/j;

    iput p4, p0, Lcom/facebook/react/devsupport/v;->t:I

    iput-object p5, p0, Lcom/facebook/react/devsupport/v;->u:LM5/f;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/facebook/react/devsupport/v;->q:Lcom/facebook/react/devsupport/O;

    iget-object v1, p0, Lcom/facebook/react/devsupport/v;->r:Ljava/lang/String;

    iget-object v2, p0, Lcom/facebook/react/devsupport/v;->s:[LM5/j;

    iget v3, p0, Lcom/facebook/react/devsupport/v;->t:I

    iget-object v4, p0, Lcom/facebook/react/devsupport/v;->u:LM5/f;

    invoke-static {v0, v1, v2, v3, v4}, Lcom/facebook/react/devsupport/O;->G(Lcom/facebook/react/devsupport/O;Ljava/lang/String;[LM5/j;ILM5/f;)V

    return-void
.end method
