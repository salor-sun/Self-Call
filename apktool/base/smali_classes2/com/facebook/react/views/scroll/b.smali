.class public final synthetic Lcom/facebook/react/views/scroll/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:Lcom/facebook/react/views/scroll/c;


# direct methods
.method public synthetic constructor <init>(Lcom/facebook/react/views/scroll/c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/facebook/react/views/scroll/b;->q:Lcom/facebook/react/views/scroll/c;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/views/scroll/b;->q:Lcom/facebook/react/views/scroll/c;

    invoke-static {v0}, Lcom/facebook/react/views/scroll/c;->a(Lcom/facebook/react/views/scroll/c;)V

    return-void
.end method
