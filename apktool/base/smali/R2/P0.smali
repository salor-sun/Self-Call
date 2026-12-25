.class public final synthetic LR2/P0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LR2/N1$d;


# instance fields
.field public final synthetic a:LR2/N1;

.field public final synthetic b:I

.field public final synthetic c:I

.field public final synthetic d:I


# direct methods
.method public synthetic constructor <init>(LR2/N1;III)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/P0;->a:LR2/N1;

    iput p2, p0, LR2/P0;->b:I

    iput p3, p0, LR2/P0;->c:I

    iput p4, p0, LR2/P0;->d:I

    return-void
.end method


# virtual methods
.method public final a(LR2/r;I)V
    .locals 6

    .line 1
    iget-object v0, p0, LR2/P0;->a:LR2/N1;

    iget v1, p0, LR2/P0;->b:I

    iget v2, p0, LR2/P0;->c:I

    iget v3, p0, LR2/P0;->d:I

    move-object v4, p1

    move v5, p2

    invoke-static/range {v0 .. v5}, LR2/N1;->P1(LR2/N1;IIILR2/r;I)V

    return-void
.end method
