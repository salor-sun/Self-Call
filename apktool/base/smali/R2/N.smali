.class public final synthetic LR2/N;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LR2/N1$d;


# instance fields
.field public final synthetic a:LR2/N1;

.field public final synthetic b:Ljava/util/List;

.field public final synthetic c:I

.field public final synthetic d:I


# direct methods
.method public synthetic constructor <init>(LR2/N1;Ljava/util/List;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/N;->a:LR2/N1;

    iput-object p2, p0, LR2/N;->b:Ljava/util/List;

    iput p3, p0, LR2/N;->c:I

    iput p4, p0, LR2/N;->d:I

    return-void
.end method


# virtual methods
.method public final a(LR2/r;I)V
    .locals 6

    .line 1
    iget-object v0, p0, LR2/N;->a:LR2/N1;

    iget-object v1, p0, LR2/N;->b:Ljava/util/List;

    iget v2, p0, LR2/N;->c:I

    iget v3, p0, LR2/N;->d:I

    move-object v4, p1

    move v5, p2

    invoke-static/range {v0 .. v5}, LR2/N1;->E1(LR2/N1;Ljava/util/List;IILR2/r;I)V

    return-void
.end method
