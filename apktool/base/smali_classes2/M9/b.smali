.class public final synthetic LM9/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:LM9/e;

.field public final synthetic r:Landroidx/appcompat/app/c;


# direct methods
.method public synthetic constructor <init>(LM9/e;Landroidx/appcompat/app/c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LM9/b;->q:LM9/e;

    iput-object p2, p0, LM9/b;->r:Landroidx/appcompat/app/c;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, LM9/b;->q:LM9/e;

    iget-object v1, p0, LM9/b;->r:Landroidx/appcompat/app/c;

    invoke-static {v0, v1}, LM9/d;->d(LM9/e;Landroidx/appcompat/app/c;)V

    return-void
.end method
