.class public final synthetic LEa/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:LEa/c;

.field public final synthetic r:Landroid/app/Activity;


# direct methods
.method public synthetic constructor <init>(LEa/c;Landroid/app/Activity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LEa/b;->q:LEa/c;

    iput-object p2, p0, LEa/b;->r:Landroid/app/Activity;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, LEa/b;->q:LEa/c;

    iget-object v1, p0, LEa/b;->r:Landroid/app/Activity;

    invoke-static {v0, v1}, LEa/c;->g(LEa/c;Landroid/app/Activity;)V

    return-void
.end method
