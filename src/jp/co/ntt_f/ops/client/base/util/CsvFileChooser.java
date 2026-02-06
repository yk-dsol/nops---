package jp.co.ntt_f.ops.client.base.util;

import java.io.File;
import javax.swing.JFileChooser;
// CWK2-0086FC2 追加行
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileFilter;
// CWK2-0086FC2 追加行
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// CWK2-0086FC2 追加行
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
// CWK2-0086FC2 追加行
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;


/**
 * <p>[概 要] CSVファイル用ファイルチューザです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/08/17 CWK2-0086FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 * @author 2006/08/17 西村 正英 CWK2-0086FC2 対応
 */
public class CsvFileChooser extends JFileChooser {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CsvFileChooser.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 拡張子
     */
    public static final String EXTENSION = "csv";

    // CWK2-0086FC2 追加開始
    /**
     * 親画面です。
     */
    private AbstractFrame parentFrame;
    // CWK2-0086FC2 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0086FC2 対応により追加。</p>
     * @param newParentFrame 親画面
     */
    public CsvFileChooser(AbstractFrame newParentFrame) {
        super();
        this.parentFrame = newParentFrame;
    }


    /**
     * <p>[概 要] ファイルフィルタのリストにCSVファイル用フィルタを追加します。</p>
     * <p>[詳 細] ファイルリストのファイルはCSVファイルのみ表示されます。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void addCsvFileFilter() {
        addChoosableFileFilter(new FileFilter() {
            public boolean accept(File f) {
                // CSVファイルとフォルダ以外はフィルタリングする
                return f.getName().endsWith("." + EXTENSION) || f.isDirectory();
            }
            public String getDescription() {
                return "CSV (カンマ区切り) (*.csv)";
            }
        });

    }


    /**
     * <p>[概 要] オーバーライドしたメソッドです。</p>
     * <p>[詳 細] ボタン実行処理を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @see javax.swing.JFileChooser#approveSelection()
     */
    public void approveSelection() {

        if (getSelectedFile() == null) {
            return;
        }

        // ファイル名の形式を判定
        String path = getSelectedFile().getPath();
        if (0 < path.lastIndexOf('.')) {
            // 「.」が入力されている
            // 拡張子を取得
            String extension = path.substring(path.lastIndexOf('.') + 1).toLowerCase();
            if (!extension.equals("")) {
                if (!extension.equals(EXTENSION)) {
                    // 別の拡張子になっている
                    this.setSelectedFile(new File(path + "." + EXTENSION));
                }
            } else {
                // 「.」で終わっている
                this.setSelectedFile(new File(path + EXTENSION));
            }
        } else {
            // 拡張子が入力されていない
            this.setSelectedFile(new File(path + "." + EXTENSION));
        }

        // フォルダの存在チェック
        path = getSelectedFile().getAbsolutePath();
        File fileDirectry = new File(path.substring(0, path.lastIndexOf('\\') + 1));
        if (!fileDirectry.canWrite()) {
            // 書き込めない
            if (!fileDirectry.exists()) {
                // 存在しないので作成
                fileDirectry.mkdir();
            }
        }

        // CWK2-0086FC2 修正開始
//        super.approveSelection();
        if (this.getSelectedFile().exists()) {
            int answer = JOptionPane.showConfirmDialog(this,
                                                       MessageHandlerUtil.getMessage("CZ00126", new String[]{path}),
                                                       DialogConstants.TITLE_HEAD + " " + parentFrame.getTitle(),
                                                       JOptionPane.YES_NO_OPTION);
            if (answer == JOptionPane.YES_OPTION) {
                super.approveSelection();
            }
        } else {// CWK2-0086FC2 追加行
            super.approveSelection();
        }
        // CWK2-0086FC2 修正終了
    }


    /**
     * <p>[概 要] オーバーライドしたメソッドです。</p>
     * <p>[詳 細] 入力されたファイル名を保持します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param file ファイル
     * @see javax.swing.JFileChooser#setSelectedFile(java.io.File)
     */
    public void setSelectedFile(File file) {
        if (file != null && file.isDirectory()) {
            return;
        }
        super.setSelectedFile(file);
    }

}


/*
 * $Log: CsvFileChooser.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */