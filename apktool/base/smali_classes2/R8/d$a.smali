.class abstract LR8/d$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LR8/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "a"
.end annotation


# static fields
.field static final a:Ljava/util/List;

.field static final b:Ljava/util/List;


# direct methods
.method static constructor <clinit>()V
    .locals 30

    .line 1
    new-instance v0, Lexpo/modules/adapters/react/ReactAdapterPackage;

    .line 2
    .line 3
    invoke-direct {v0}, Lexpo/modules/adapters/react/ReactAdapterPackage;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lexpo/modules/constants/ConstantsPackage;

    .line 7
    .line 8
    invoke-direct {v1}, Lexpo/modules/constants/ConstantsPackage;-><init>()V

    .line 9
    .line 10
    .line 11
    new-instance v2, Lexpo/modules/core/BasePackage;

    .line 12
    .line 13
    invoke-direct {v2}, Lexpo/modules/core/BasePackage;-><init>()V

    .line 14
    .line 15
    .line 16
    new-instance v3, Lexpo/modules/devlauncher/DevLauncherPackage;

    .line 17
    .line 18
    invoke-direct {v3}, Lexpo/modules/devlauncher/DevLauncherPackage;-><init>()V

    .line 19
    .line 20
    .line 21
    new-instance v4, Lexpo/modules/devmenu/DevMenuPackage;

    .line 22
    .line 23
    invoke-direct {v4}, Lexpo/modules/devmenu/DevMenuPackage;-><init>()V

    .line 24
    .line 25
    .line 26
    new-instance v5, Lexpo/modules/filesystem/legacy/FileSystemPackage;

    .line 27
    .line 28
    invoke-direct {v5}, Lexpo/modules/filesystem/legacy/FileSystemPackage;-><init>()V

    .line 29
    .line 30
    .line 31
    new-instance v6, Lexpo/modules/keepawake/KeepAwakePackage;

    .line 32
    .line 33
    invoke-direct {v6}, Lexpo/modules/keepawake/KeepAwakePackage;-><init>()V

    .line 34
    .line 35
    .line 36
    new-instance v7, Lexpo/modules/kotlin/edgeToEdge/EdgeToEdgePackage;

    .line 37
    .line 38
    invoke-direct {v7}, Lexpo/modules/kotlin/edgeToEdge/EdgeToEdgePackage;-><init>()V

    .line 39
    .line 40
    .line 41
    new-instance v8, Lexpo/modules/linking/ExpoLinkingPackage;

    .line 42
    .line 43
    invoke-direct {v8}, Lexpo/modules/linking/ExpoLinkingPackage;-><init>()V

    .line 44
    .line 45
    .line 46
    new-instance v9, Lexpo/modules/localization/LocalizationPackage;

    .line 47
    .line 48
    invoke-direct {v9}, Lexpo/modules/localization/LocalizationPackage;-><init>()V

    .line 49
    .line 50
    .line 51
    new-instance v10, Lexpo/modules/quickactions/AppIconPackage;

    .line 52
    .line 53
    invoke-direct {v10}, Lexpo/modules/quickactions/AppIconPackage;-><init>()V

    .line 54
    .line 55
    .line 56
    new-instance v11, Lexpo/modules/quickactions/QuickActionsPackage;

    .line 57
    .line 58
    invoke-direct {v11}, Lexpo/modules/quickactions/QuickActionsPackage;-><init>()V

    .line 59
    .line 60
    .line 61
    new-instance v12, Lexpo/modules/systemui/SystemUIPackage;

    .line 62
    .line 63
    invoke-direct {v12}, Lexpo/modules/systemui/SystemUIPackage;-><init>()V

    .line 64
    .line 65
    .line 66
    const/16 v13, 0xd

    .line 67
    .line 68
    new-array v13, v13, [Le9/g;

    .line 69
    .line 70
    const/4 v14, 0x0

    .line 71
    aput-object v0, v13, v14

    .line 72
    .line 73
    const/4 v0, 0x1

    .line 74
    aput-object v1, v13, v0

    .line 75
    .line 76
    const/4 v0, 0x2

    .line 77
    aput-object v2, v13, v0

    .line 78
    .line 79
    const/4 v0, 0x3

    .line 80
    aput-object v3, v13, v0

    .line 81
    .line 82
    const/4 v0, 0x4

    .line 83
    aput-object v4, v13, v0

    .line 84
    .line 85
    const/4 v0, 0x5

    .line 86
    aput-object v5, v13, v0

    .line 87
    .line 88
    const/4 v0, 0x6

    .line 89
    aput-object v6, v13, v0

    .line 90
    .line 91
    const/4 v0, 0x7

    .line 92
    aput-object v7, v13, v0

    .line 93
    .line 94
    const/16 v0, 0x8

    .line 95
    .line 96
    aput-object v8, v13, v0

    .line 97
    .line 98
    const/16 v0, 0x9

    .line 99
    .line 100
    aput-object v9, v13, v0

    .line 101
    .line 102
    const/16 v0, 0xa

    .line 103
    .line 104
    aput-object v10, v13, v0

    .line 105
    .line 106
    const/16 v0, 0xb

    .line 107
    .line 108
    aput-object v11, v13, v0

    .line 109
    .line 110
    const/16 v0, 0xc

    .line 111
    .line 112
    aput-object v12, v13, v0

    .line 113
    .line 114
    invoke-static {v13}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    sput-object v0, LR8/d$a;->a:Ljava/util/List;

    .line 119
    .line 120
    const-class v28, LIa/b;

    .line 121
    .line 122
    const-class v29, Lcom/lalstef/selfcall/panicgesture/a;

    .line 123
    .line 124
    const-class v1, Lu8/e;

    .line 125
    .line 126
    const-class v2, Ln9/e;

    .line 127
    .line 128
    const-class v3, LU8/b;

    .line 129
    .line 130
    const-class v4, LV8/d;

    .line 131
    .line 132
    const-class v5, Lexpo/modules/battery/BatteryModule;

    .line 133
    .line 134
    const-class v6, LY8/a;

    .line 135
    .line 136
    const-class v7, LZ8/m;

    .line 137
    .line 138
    const-class v8, Lexpo/modules/crypto/a;

    .line 139
    .line 140
    const-class v9, Ll9/a;

    .line 141
    .line 142
    const-class v10, Lm9/c;

    .line 143
    .line 144
    const-class v11, Lo9/i;

    .line 145
    .line 146
    const-class v12, Lp9/m;

    .line 147
    .line 148
    const-class v13, Lr9/b;

    .line 149
    .line 150
    const-class v14, Lr9/c;

    .line 151
    .line 152
    const-class v15, Ls9/b;

    .line 153
    .line 154
    const-class v16, Lu9/j;

    .line 155
    .line 156
    const-class v17, Lv9/g;

    .line 157
    .line 158
    const-class v18, LE9/f;

    .line 159
    .line 160
    const-class v19, LK9/e;

    .line 161
    .line 162
    const-class v20, Lja/a;

    .line 163
    .line 164
    const-class v21, Lka/g;

    .line 165
    .line 166
    const-class v22, Lla/n;

    .line 167
    .line 168
    const-class v23, Lqa/e;

    .line 169
    .line 170
    const-class v24, Lexpo/modules/quickactions/a;

    .line 171
    .line 172
    const-class v25, LEa/a;

    .line 173
    .line 174
    const-class v26, LGa/e;

    .line 175
    .line 176
    const-class v27, LHa/e;

    .line 177
    .line 178
    filled-new-array/range {v1 .. v29}, [Ljava/lang/Class;

    .line 179
    .line 180
    .line 181
    move-result-object v0

    .line 182
    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 183
    .line 184
    .line 185
    move-result-object v0

    .line 186
    sput-object v0, LR8/d$a;->b:Ljava/util/List;

    .line 187
    .line 188
    return-void
.end method
