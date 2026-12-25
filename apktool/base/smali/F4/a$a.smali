.class LF4/a$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LF4/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LF4/a;->a(I)LF4/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic q:I

.field final synthetic r:LF4/a;


# direct methods
.method constructor <init>(LF4/a;I)V
    .locals 0

    .line 1
    iput-object p1, p0, LF4/a$a;->r:LF4/a;

    .line 2
    .line 3
    iput p2, p0, LF4/a$a;->q:I

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public g(Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;
    .locals 2

    .line 1
    iget-object v0, p0, LF4/a$a;->r:LF4/a;

    .line 2
    .line 3
    iget v1, p0, LF4/a$a;->q:I

    .line 4
    .line 5
    invoke-virtual {v0, v1, p1}, LF4/a;->f(ILandroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public s()Landroid/graphics/drawable/Drawable;
    .locals 2

    .line 1
    iget-object v0, p0, LF4/a$a;->r:LF4/a;

    .line 2
    .line 3
    iget v1, p0, LF4/a$a;->q:I

    .line 4
    .line 5
    invoke-virtual {v0, v1}, LF4/a;->b(I)Landroid/graphics/drawable/Drawable;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method
