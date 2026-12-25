.class public final synthetic Lcom/facebook/react/views/virtualview/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/ViewTreeObserver$OnWindowFocusChangeListener;


# instance fields
.field public final synthetic a:Lcom/facebook/react/views/virtualview/c;


# direct methods
.method public synthetic constructor <init>(Lcom/facebook/react/views/virtualview/c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/facebook/react/views/virtualview/b;->a:Lcom/facebook/react/views/virtualview/c;

    return-void
.end method


# virtual methods
.method public final onWindowFocusChanged(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/views/virtualview/b;->a:Lcom/facebook/react/views/virtualview/c;

    invoke-static {v0, p1}, Lcom/facebook/react/views/virtualview/c;->L(Lcom/facebook/react/views/virtualview/c;Z)V

    return-void
.end method
