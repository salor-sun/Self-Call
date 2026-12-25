.class public final LN1/z$b;
.super Ljava/lang/Exception;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LN1/z;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field public final q:LD1/v;


# direct methods
.method public constructor <init>(Ljava/lang/String;LD1/v;)V
    .locals 0

    .line 3
    invoke-direct {p0, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 4
    iput-object p2, p0, LN1/z$b;->q:LD1/v;

    return-void
.end method

.method public constructor <init>(Ljava/lang/Throwable;LD1/v;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/Throwable;)V

    .line 2
    iput-object p2, p0, LN1/z$b;->q:LD1/v;

    return-void
.end method
