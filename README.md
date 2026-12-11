# Mori's Durability Alert

日本語 | [English](README.en.md)

装備が壊れる前に、画面左上のHUDで警告するクライアント用Modです。

- Minecraft **1.21.11** / Forge **61.2.4** / Java **21**
- 対象：頭・胴・脚・足の防具、メインハンド、オフハンド
- 残り耐久値 **10%以下で黄色**、**5%以下で赤色**
- 部位・アイテム名・残り耐久値／最大耐久値を表示
- 修理・持ち替え・装備解除に合わせて表示を更新
- 日本語・英語対応（ゲームの言語設定に連動）
- 耐久値のないアイテムや破壊不可のアイテムは対象外
- F1でHUDを隠すと警告も非表示。スペクテイター・死亡中は非表示

## スクリーンショット

![画面左上のHUDに、防具と手持ちアイテムの耐久値警告を黄色と赤色で表示](Screenshots/durability-warning.png)

## 導入

**[JARをダウンロード（v1.0.0）](https://github.com/Taiju33/Mori-s-Durability-Alert/releases/download/v1.0.0/moris-durability-alert-1.0.0.jar)**

ソースコードの取得やビルドは不要です。
すべてのバージョンは [Releases](https://github.com/Taiju33/Mori-s-Durability-Alert/releases) から取得できます。

1. Minecraft 1.21.11用Forge 61.2.4を導入します。
2. ダウンロードした `moris-durability-alert-1.0.0.jar` をゲームの `mods` フォルダへ入れます。
3. Forgeでゲームを起動します。サーバー側への導入は不要です。

Releasesの `Source code (zip)` / `Source code (tar.gz)` は開発者向けのソースです。
Modを使う場合は **`.jar` ファイル**を選んでください。

## 設定

初回起動後、ゲームフォルダ内の `config/moris_durability_alert-client.toml` を編集します。
ゲームを終了してから編集し、再起動すると確実に反映できます。

| 項目 | 初期値 | 内容 |
| --- | --- | --- |
| `enabled` | `true` | HUD警告の有効／無効 |
| `warningPercent` | `10` | 黄色の警告を出す残り耐久値の割合（0～100）。0ですべて無効 |
| `criticalPercent` | `5` | 赤色の警告を出す割合（0～100）。0で赤色のみ無効 |
| `horizontalOffset` | `8` | 左端からの距離（GUIピクセル） |
| `verticalOffset` | `8` | 上端からの距離（GUIピクセル） |

`criticalPercent` が `warningPercent` より大きい場合、実際の赤色のしきい値は
`warningPercent` までに制限します。HUD位置は画面内に収まるよう補正します。

## ビルド・テスト

```powershell
.\gradlew.bat build
```

生成したJARは `build/libs/moris-durability-alert-1.0.0.jar` に出力されます。

`build` は23ケースの耐久値判定チェックも実行します。数値判定だけを実行する場合：

```powershell
.\gradlew.bat durabilityChecks
```

## ゲーム内の確認手順

チートを許可したテストワールドで実行してください。以下のコマンドは手持ちアイテムや装備を置き換えます。

```mcfunction
/item replace entity @s weapon.mainhand with minecraft:diamond_pickaxe[minecraft:damage=1405]
/item replace entity @s weapon.offhand with minecraft:shield[minecraft:damage=320]
/item replace entity @s armor.head with minecraft:diamond_helmet[minecraft:damage=350]
```

1. ツルハシの残り156／1561が黄色、盾の残り16／336とヘルメットの残り13／363が赤色で表示されることを確認します。
2. 手持ちを変えたり防具を外したりすると、該当する行が消えることを確認します。
3. ツルハシを `minecraft:damage=1483`（残り78）に置き換えると赤色に変わることを確認します。
4. 新品に交換し、警告が消えることを確認します。修繕や金床による修理でも同様です。
5. F1で警告が消え、再度F1で戻ることを確認します。
6. 日本語／英語、GUIスケール、複数装備、長い名前のアイテムで表示を確認します。

警告は消耗を止める機能ではありません。赤色の警告が出たら、修理または交換してください。
