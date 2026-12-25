.class final LZ1/P$d;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LZ1/P;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "d"
.end annotation


# instance fields
.field private final a:LZ1/D$b;

.field private final b:LZ1/C;


# direct methods
.method private constructor <init>(LZ1/D$b;LZ1/C;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, LZ1/P$d;->a:LZ1/D$b;

    .line 4
    iput-object p2, p0, LZ1/P$d;->b:LZ1/C;

    return-void
.end method

.method synthetic constructor <init>(LZ1/D$b;LZ1/C;LZ1/P$a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LZ1/P$d;-><init>(LZ1/D$b;LZ1/C;)V

    return-void
.end method

.method static synthetic a(LZ1/P$d;)LZ1/C;
    .locals 0

    .line 1
    iget-object p0, p0, LZ1/P$d;->b:LZ1/C;

    .line 2
    .line 3
    return-object p0
.end method

.method static synthetic b(LZ1/P$d;)LZ1/D$b;
    .locals 0

    .line 1
    iget-object p0, p0, LZ1/P$d;->a:LZ1/D$b;

    .line 2
    .line 3
    return-object p0
.end method
