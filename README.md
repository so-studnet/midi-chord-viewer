# MIDIコード解析ビューア

MIDIキーボード(Roland Fantom-06等)から入力された演奏をリアルタイムに解析し、

- 現在押されている鍵盤
- 判定されたコード名(オンコード表記対応)

をSwing GUIで表示するJavaアプリケーションです。詳細な要件は [requirements.md](requirements.md) を参照してください。

## 主な機能

- MIDI入力デバイスの選択(起動時にダイアログで選択)
- グラフィカルな鍵盤表示(押鍵をハイライト)
- コード判定(三和音〜7th/9th/11th/13th、sus、add9、テンションまで対応)
- オンコード(分数コード)表記
- サステインペダル(CC64)対応。ペダルで伸びている音も鍵盤表示・コード判定・発音に反映
- アプリ内蔵ソフトウェア音源による発音(Java標準搭載のGervillシンセサイザーを使用。外部ドライバ不要)

## 動作環境

- Java (標準ライブラリのみ使用。外部ライブラリ・ビルドツール不要)
- Windows / MIDI入力デバイス(USB接続のMIDIキーボード等)

## ビルド・実行方法

```powershell
javac -d out (Get-ChildItem -Recurse -Filter *.java src | ForEach-Object { $_.FullName })
java -cp out Main
```

起動後、MIDI入力デバイスの選択ダイアログが表示されるので、使用するキーボードを選択してください。

## 配布用exeの作成(jpackage)

ダブルクリックだけで起動できる自己完結型のexe(Javaランタイム同梱)を作成できます。JDK標準搭載の`jpackage`のみを使用し、追加のツールは不要です。

```powershell
javac -d out (Get-ChildItem -Recurse -Filter *.java src | ForEach-Object { $_.FullName })
New-Item -ItemType Directory -Force -Path dist | Out-Null
jar --create --file dist\midi-chord-viewer.jar --main-class Main -C out .
jpackage --type app-image --input dist --name MidiChordViewer --main-jar midi-chord-viewer.jar --main-class Main --dest release --win-console
```

`release\MidiChordViewer\MidiChordViewer.exe` が生成されます。このフォルダごとコピー・配布すれば、Java未インストールのPCでも実行できます。

## ディレクトリ構成(MVC)

```
src/
  model/       状態とコード判定ロジック(Swing/MIDI非依存)
    KeyboardState.java / KeyboardStateListener.java   押鍵集合の保持と変更通知
    ChordAnalyzer.java / ChordTemplate.java / ChordTemplates.java   コード判定
    Chord.java / NoteNames.java / Intervals.java   表示用の値オブジェクト・変換
  view/        Swing描画(ロジックなし)
    MainFrame.java / KeyboardView.java / ChordDisplayView.java / DeviceSelectionDialog.java
  controller/  外部入出力とModel/Viewの配線
    MidiInputController.java   MIDI受信(Receiver実装)、Note On/Off・サステインペダル(CC64)をKeyboardStateへ反映
    InternalSynthController.java   KeyboardStateの変化に応じてアプリ内蔵音源で発音
    AppController.java   起動時のデバイス選択、Model/View/Controllerの生成・配線
  Main.java    エントリポイント
```

## 既知の制限

- 鍵盤表示はMIDIノート36〜96(Fantom-06の61鍵相当)の固定範囲。範囲外の音は表示上省略される
- 全MIDIチャンネルの入力をまとめて1つの音集合として扱う
- アプリ内蔵音源(Gervill)はデフォルト設定のバッファが大きく、押鍵から発音まで数百ms程度の遅延がある。演奏のリアルタイムなモニタリングはFantom-06自体の音出力を使い、アプリの発音は補助的な用途と割り切っている(低遅延化にはJDK非公開APIへのアクセスが必要になるため見送り)
