.class public final synthetic LI1/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:LI1/j;

.field public final synthetic b:[B


# direct methods
.method public synthetic constructor <init>(LI1/j;[B)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LI1/h;->a:LI1/j;

    iput-object p2, p0, LI1/h;->b:[B

    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, LI1/h;->a:LI1/j;

    iget-object v1, p0, LI1/h;->b:[B

    invoke-static {v0, v1}, LI1/j;->d(LI1/j;[B)Landroid/graphics/Bitmap;

    move-result-object v0

    return-object v0
.end method
