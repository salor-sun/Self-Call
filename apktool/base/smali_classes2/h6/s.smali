.class public final synthetic Lh6/s;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Li6/a;


# instance fields
.field public final synthetic a:Lcom/facebook/react/runtime/ReactHostImpl;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Ljava/lang/Exception;


# direct methods
.method public synthetic constructor <init>(Lcom/facebook/react/runtime/ReactHostImpl;Ljava/lang/String;Ljava/lang/Exception;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lh6/s;->a:Lcom/facebook/react/runtime/ReactHostImpl;

    iput-object p2, p0, Lh6/s;->b:Ljava/lang/String;

    iput-object p3, p0, Lh6/s;->c:Ljava/lang/Exception;

    return-void
.end method


# virtual methods
.method public final a(Li6/n;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, Lh6/s;->a:Lcom/facebook/react/runtime/ReactHostImpl;

    iget-object v1, p0, Lh6/s;->b:Ljava/lang/String;

    iget-object v2, p0, Lh6/s;->c:Ljava/lang/Exception;

    invoke-static {v0, v1, v2, p1}, Lcom/facebook/react/runtime/ReactHostImpl;->R(Lcom/facebook/react/runtime/ReactHostImpl;Ljava/lang/String;Ljava/lang/Exception;Li6/n;)Li6/n;

    move-result-object p1

    return-object p1
.end method
