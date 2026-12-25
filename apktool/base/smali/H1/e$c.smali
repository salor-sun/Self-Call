.class public final LH1/e$c;
.super LH1/e;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LH1/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation


# instance fields
.field public final b:LG1/H;


# direct methods
.method public constructor <init>(ILG1/H;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, LH1/e;-><init>(ILH1/e$a;)V

    .line 3
    .line 4
    .line 5
    iput-object p2, p0, LH1/e$c;->b:LG1/H;

    .line 6
    .line 7
    return-void
.end method
