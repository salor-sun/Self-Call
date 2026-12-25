.class public final synthetic LGa/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:Ld1/s;

.field public final synthetic r:Landroid/view/View;


# direct methods
.method public synthetic constructor <init>(Ld1/s;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LGa/c;->q:Ld1/s;

    iput-object p2, p0, LGa/c;->r:Landroid/view/View;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, LGa/c;->q:Ld1/s;

    iget-object v1, p0, LGa/c;->r:Landroid/view/View;

    invoke-static {v0, v1}, LGa/d;->a(Ld1/s;Landroid/view/View;)V

    return-void
.end method
