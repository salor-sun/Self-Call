.class public final synthetic Lcom/facebook/react/J;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:Lcom/facebook/react/I$c;

.field public final synthetic r:Z


# direct methods
.method public synthetic constructor <init>(Lcom/facebook/react/I$c;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/facebook/react/J;->q:Lcom/facebook/react/I$c;

    iput-boolean p2, p0, Lcom/facebook/react/J;->r:Z

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/facebook/react/J;->q:Lcom/facebook/react/I$c;

    iget-boolean v1, p0, Lcom/facebook/react/J;->r:Z

    invoke-static {v0, v1}, Lcom/facebook/react/I$c;->b(Lcom/facebook/react/I$c;Z)V

    return-void
.end method
