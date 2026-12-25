.class final LZ1/b0$c;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LZ1/b0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "c"
.end annotation


# instance fields
.field public final a:LD1/v;

.field public final b:LQ1/u$b;


# direct methods
.method private constructor <init>(LD1/v;LQ1/u$b;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, LZ1/b0$c;->a:LD1/v;

    .line 4
    iput-object p2, p0, LZ1/b0$c;->b:LQ1/u$b;

    return-void
.end method

.method synthetic constructor <init>(LD1/v;LQ1/u$b;LZ1/b0$a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LZ1/b0$c;-><init>(LD1/v;LQ1/u$b;)V

    return-void
.end method
