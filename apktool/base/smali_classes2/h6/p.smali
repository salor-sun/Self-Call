.class public final synthetic Lh6/p;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Li6/a;


# instance fields
.field public final synthetic a:Lcom/facebook/react/runtime/ReactHostImpl;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lcom/facebook/react/runtime/ReactHostImpl;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lh6/p;->a:Lcom/facebook/react/runtime/ReactHostImpl;

    iput-object p2, p0, Lh6/p;->b:Ljava/lang/String;

    iput-object p3, p0, Lh6/p;->c:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final a(Li6/n;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, Lh6/p;->a:Lcom/facebook/react/runtime/ReactHostImpl;

    iget-object v1, p0, Lh6/p;->b:Ljava/lang/String;

    iget-object v2, p0, Lh6/p;->c:Ljava/lang/String;

    invoke-static {v0, v1, v2, p1}, Lcom/facebook/react/runtime/ReactHostImpl;->a(Lcom/facebook/react/runtime/ReactHostImpl;Ljava/lang/String;Ljava/lang/String;Li6/n;)Ljava/lang/Void;

    move-result-object p1

    return-object p1
.end method
