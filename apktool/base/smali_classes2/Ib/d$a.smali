.class final LIb/d$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LIb/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "a"
.end annotation


# instance fields
.field private final a:Lmc/i;

.field private final b:LAb/E;

.field private final c:Lmc/q;


# direct methods
.method public constructor <init>(Lmc/i;LAb/E;Lmc/q;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LIb/d$a;->a:Lmc/i;

    .line 5
    .line 6
    iput-object p2, p0, LIb/d$a;->b:LAb/E;

    .line 7
    .line 8
    iput-object p3, p0, LIb/d$a;->c:Lmc/q;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a()LAb/E;
    .locals 1

    .line 1
    iget-object v0, p0, LIb/d$a;->b:LAb/E;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b()Lmc/i;
    .locals 1

    .line 1
    iget-object v0, p0, LIb/d$a;->a:Lmc/i;

    .line 2
    .line 3
    return-object v0
.end method

.method public final c()Lmc/q;
    .locals 1

    .line 1
    iget-object v0, p0, LIb/d$a;->c:Lmc/q;

    .line 2
    .line 3
    return-object v0
.end method
