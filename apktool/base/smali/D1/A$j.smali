.class public final LD1/A$j;
.super LD1/A$k;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LD1/A;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "j"
.end annotation


# direct methods
.method private constructor <init>(LD1/A$k$a;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, LD1/A$k;-><init>(LD1/A$k$a;LD1/A$a;)V

    return-void
.end method

.method synthetic constructor <init>(LD1/A$k$a;LD1/A$a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LD1/A$j;-><init>(LD1/A$k$a;)V

    return-void
.end method
