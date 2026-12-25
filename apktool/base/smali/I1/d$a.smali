.class public LI1/d$a;
.super LI1/k;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LI1/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# direct methods
.method public constructor <init>(Ljava/io/IOException;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LI1/k;-><init>(Ljava/lang/Throwable;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method
