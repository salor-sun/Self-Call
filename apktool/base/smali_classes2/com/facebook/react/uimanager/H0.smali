.class public final synthetic Lcom/facebook/react/uimanager/H0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:Lab/a;


# direct methods
.method public synthetic constructor <init>(Lab/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/facebook/react/uimanager/H0;->q:Lab/a;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/uimanager/H0;->q:Lab/a;

    invoke-static {v0}, Lcom/facebook/react/uimanager/K0;->f(Lab/a;)V

    return-void
.end method
