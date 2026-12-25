.class public final synthetic LG1/t;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:Ljava/util/concurrent/CopyOnWriteArraySet;

.field public final synthetic r:I

.field public final synthetic s:LG1/u$a;


# direct methods
.method public synthetic constructor <init>(Ljava/util/concurrent/CopyOnWriteArraySet;ILG1/u$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LG1/t;->q:Ljava/util/concurrent/CopyOnWriteArraySet;

    iput p2, p0, LG1/t;->r:I

    iput-object p3, p0, LG1/t;->s:LG1/u$a;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, LG1/t;->q:Ljava/util/concurrent/CopyOnWriteArraySet;

    iget v1, p0, LG1/t;->r:I

    iget-object v2, p0, LG1/t;->s:LG1/u$a;

    invoke-static {v0, v1, v2}, LG1/u;->a(Ljava/util/concurrent/CopyOnWriteArraySet;ILG1/u$a;)V

    return-void
.end method
