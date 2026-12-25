.class public final synthetic Lcom/facebook/react/K;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:Lcom/facebook/react/I$e;


# direct methods
.method public synthetic constructor <init>(Lcom/facebook/react/I$e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/facebook/react/K;->q:Lcom/facebook/react/I$e;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/K;->q:Lcom/facebook/react/I$e;

    invoke-static {v0}, Lcom/facebook/react/I$e;->a(Lcom/facebook/react/I$e;)V

    return-void
.end method
