# 画面専用：JClass→Swing変換カタログ（SetupAlarmConfirmMesrInfoCustTermCL用）

---

## 1. テーブル生成
- **該当有無**: あり（BaseTable, BaseTableRowGroup等でJClassテーブル生成）
- **Swingでの置き換え方針**: BaseJTable, BaseJTableDataModel等でJTable系に置換。テーブル生成直後にsetRowHeight等も明示的に追加。
- **変換テンプレ（骨格）**:
  ```java
  BaseJTableDataModel model = new BaseJTableDataModel();
  BaseJTable table = new BaseJTable(model, columnWidths);
  table.setRowHeight(21); // 用途に応じて値調整
  ```
- **検証ポイント**: テーブルの列・行構成、初期表示、行の高さ、データバインド
- **例外/派生**: テーブル種別ごとにカラム数や初期データが異なる場合は個別対応

---

## 2. スクロール機能
- **該当有無**: あり（JClass setVertSBDisplay, JCTableEnum等の利用）
- **Swingでの置き換え方針**: JScrollPaneでJTableをラップ。JClass独自APIは全て削除し、JScrollPaneの引数で制御。
- **変換テンプレ（骨格）**:
  ```java
  JScrollPane scrollPane = new JScrollPane(table, JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
  panel.add(scrollPane);
  // JClass由来のAPIはコメントアウトで残す
  ```
- **検証ポイント**: スクロールバーの表示/非表示、スクロール動作、ヘッダー固定
- **例外/派生**: ヘッダーと本体を分離したい場合はJScrollPaneを2つ生成

---

## 3. チェックボックス
- **該当有無**: あり（BaseCheckBox, テーブル内チェックボックス）
- **Swingでの置き換え方針**: JTableのセルレンダラー/エディタでJCheckBoxを利用
- **変換テンプレ（骨格）**:
  ```java
  table.getColumnModel().getColumn(idx).setCellRenderer(new DefaultTableCellRenderer() {
      // ...
  });
  table.getColumnModel().getColumn(idx).setCellEditor(new DefaultCellEditor(new JCheckBox()));
  ```
- **検証ポイント**: チェック状態の反映、編集可否、初期値
- **例外/派生**: 独自の有効/無効制御がある場合は個別実装

---

## 4. セル枠線・ボーダー
- **該当有無**: あり（JCCellBorder, BaseCellStyle等）
- **Swingでの置き換え方針**: JTableのsetShowGrid, setGridColor, TableCellRendererで枠線制御
- **変換テンプレ（骨格）**:
  ```java
  table.setShowGrid(true);
  table.setGridColor(Color.GRAY);
  // 必要に応じてセルレンダラーで個別装飾
  ```
- **検証ポイント**: 枠線の有無、色、太さ、セルごとの装飾
- **例外/派生**: 特殊なボーダーはカスタムレンダラーで対応

---

## 5. セルのツールチップ
- **該当有無**: なし（本画面ではセルツールチップの独自実装なし）
- **Swingでの置き換え方針**: JTableのgetToolTipText(MouseEvent)をオーバーライド
- **変換テンプレ（骨格）**:
  ```java
  table = new JTable(model) {
      public String getToolTipText(MouseEvent e) {
          // ...
      }
  };
  ```
- **検証ポイント**: ツールチップの表示内容、表示タイミング
- **例外/派生**: 複数行・HTML表示等は個別実装

---

## 6. セルのフォント設定
- **該当有無**: あり（BaseCellStyle等）
- **Swingでの置き換え方針**: TableCellRendererでフォント指定
- **変換テンプレ（骨格）**:
  ```java
  table.setFont(new Font("MS UI Gothic", Font.PLAIN, 12));
  ```
- **検証ポイント**: フォント種類・サイズ・太字等
- **例外/派生**: セルごとに異なる場合はカスタムレンダラー

---

## 7. データモデルの取得
- **該当有無**: あり（BaseTableDataModel, getDataSource等）
- **Swingでの置き換え方針**: TableModel経由でデータ取得・更新
- **変換テンプレ（骨格）**:
  ```java
  TableModel model = table.getModel();
  // model.getValueAt(row, col) 等
  ```
- **検証ポイント**: データ取得・編集・反映
- **例外/派生**: 独自データ構造はTableModel拡張で対応

---

## 8. 行の高さ調整
- **該当有無**: あり（setRowHeight等）
- **Swingでの置き換え方針**: JTableのsetRowHeightで明示的に指定
- **変換テンプレ（骨格）**:
  ```java
  table.setRowHeight(21); // 用途に応じて値調整
  ```
- **検証ポイント**: 行の高さ、画面仕様との一致
- **例外/派生**: テーブルごとに値が異なる場合は個別指定

---

## 9. 行の選択
- **該当有無**: あり（BaseTableRowGroup, 選択制御）
- **Swingでの置き換え方針**: JTableのsetRowSelectionAllowed, setSelectionMode等
- **変換テンプレ（骨格）**:
  ```java
  table.setRowSelectionAllowed(true);
  table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
  ```
- **検証ポイント**: 選択可否、複数選択、選択時の挙動
- **例外/派生**: 独自の選択制御はListSelectionListener等で対応

---

## 10. 行の非表示
- **該当有無**: なし（本画面では行の非表示制御なし）
- **Swingでの置き換え方針**: TableRowSorterやTableModelで非表示行を除外
- **変換テンプレ（骨格）**:
  ```java
  TableRowSorter<TableModel> sorter = new TableRowSorter<>(table.getModel());
  table.setRowSorter(sorter);
  // sorter.setRowFilter(...)
  ```
- **検証ポイント**: 非表示行の除外、再表示
- **例外/派生**: 完全削除ではなく論理非表示の場合はフラグ管理

---

## 11. マウスのポイント取得
- **該当有無**: あり（XYToCell等）
- **Swingでの置き換え方針**: JTableのrowAtPoint, columnAtPointで取得
- **変換テンプレ（骨格）**:
  ```java
  int row = table.rowAtPoint(e.getPoint());
  int col = table.columnAtPoint(e.getPoint());
  ```
- **検証ポイント**: マウスイベント時のセル特定
- **例外/派生**: 複雑な座標変換が必要な場合は個別対応

---

# 備考
- 変換時はJClass系importやAPIが一切残らないことを必ず確認すること
- 既存のコメントアウト箇所は履歴として残し、完全削除は禁止
- 画面固有の特殊処理がある場合は個別に記載・検証すること
