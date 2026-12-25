.class final LAc/D;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LAc/C;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a(LAc/G;)LAc/c;
    .locals 0

    .line 1
    sget-object p1, LAc/A;->q:LAc/A;

    .line 2
    .line 3
    invoke-static {p1}, LAc/e;->l(Ljava/lang/Object;)LAc/c;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "SharingStarted.Eagerly"

    .line 2
    .line 3
    return-object v0
.end method
