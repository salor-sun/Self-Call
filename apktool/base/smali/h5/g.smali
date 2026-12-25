.class public final synthetic Lh5/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field public final synthetic b:Lh5/j;

.field public final synthetic c:Ld4/d;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Lh5/j;Ld4/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lh5/g;->a:Ljava/lang/Object;

    iput-object p2, p0, Lh5/g;->b:Lh5/j;

    iput-object p3, p0, Lh5/g;->c:Ld4/d;

    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, Lh5/g;->a:Ljava/lang/Object;

    iget-object v1, p0, Lh5/g;->b:Lh5/j;

    iget-object v2, p0, Lh5/g;->c:Ld4/d;

    invoke-static {v0, v1, v2}, Lh5/j;->b(Ljava/lang/Object;Lh5/j;Ld4/d;)Ljava/lang/Void;

    move-result-object v0

    return-object v0
.end method
