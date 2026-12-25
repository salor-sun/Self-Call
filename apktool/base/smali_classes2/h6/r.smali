.class public final synthetic Lh6/r;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic q:Lcom/facebook/react/runtime/ReactHostImpl;

.field public final synthetic r:Ljava/lang/String;

.field public final synthetic s:Lh6/a0;


# direct methods
.method public synthetic constructor <init>(Lcom/facebook/react/runtime/ReactHostImpl;Ljava/lang/String;Lh6/a0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lh6/r;->q:Lcom/facebook/react/runtime/ReactHostImpl;

    iput-object p2, p0, Lh6/r;->r:Ljava/lang/String;

    iput-object p3, p0, Lh6/r;->s:Lh6/a0;

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, Lh6/r;->q:Lcom/facebook/react/runtime/ReactHostImpl;

    iget-object v1, p0, Lh6/r;->r:Ljava/lang/String;

    iget-object v2, p0, Lh6/r;->s:Lh6/a0;

    check-cast p1, Lcom/facebook/react/runtime/ReactInstance;

    invoke-static {v0, v1, v2, p1}, Lcom/facebook/react/runtime/ReactHostImpl;->G(Lcom/facebook/react/runtime/ReactHostImpl;Ljava/lang/String;Lh6/a0;Lcom/facebook/react/runtime/ReactInstance;)LMa/D;

    move-result-object p1

    return-object p1
.end method
