package jp.co.ntt_f.ops.client.support.support.supportbasic.relatedfile;

import java.io.File;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;

/**
 * <p>[概 要] 関連ファイル機能で使用する JFileChooser を構築します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/08/17 CWK2-0086FC2 対応により追加。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/08/17 西村 正英 初版
 */
class RelatedFileChooser extends JFileChooser {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RelatedFileChooser.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 親画面です。
     */
    private AbstractFrame parentFrame;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] パッケージ外からのインスタンス生成を禁止します。</p>
     * @param newParentFrame 親画面
     */
    RelatedFileChooser(AbstractFrame newParentFrame) {
        super();
        this.parentFrame = newParentFrame;
    }

    /**
     * <p>[概 要] ユーザが「Approve」ボタンを押したときに UI によって呼び出されます。</p>
     * <p>[詳 細] ボタン実行処理を行います。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void approveSelection() {

        // 選択されたファイルが無い場合
        if (getSelectedFile() == null) {
            return;
        }

        // 選択されたファイルの絶対パス名文字列を取得
        String path = getSelectedFile().getAbsolutePath();

        // ディレクトリの存在確認
        File fileDirectry = new File(path.substring(0, path.lastIndexOf('\\') + 1));
        if (!fileDirectry.canWrite()) {
            // ディレクトリが存在しない場合
            if (!fileDirectry.exists()) {
                // ディレクトリを作成
                fileDirectry.mkdir();
            }
        }

        // 上書き確認
        if (this.getSelectedFile().exists()) {
            int answer = JOptionPane.showConfirmDialog(this,
                                                       MessageHandlerUtil.getMessage("CZ00126", new String[]{path}),
                                                       DialogConstants.TITLE_HEAD + " " + parentFrame.getTitle(),
                                                       JOptionPane.YES_NO_OPTION);
            if (answer == JOptionPane.YES_OPTION) {
                super.approveSelection();
            }
        } else {
            super.approveSelection();
        }
    }

    /**
     * <p>[概 要] 選択されたファイルを設定します。</p>
     * <p>[詳 細] 入力されたファイル名を保持します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFile 選択されたファイル
     */
    public void setSelectedFile(File newFile) {
        if (newFile != null && newFile.isDirectory()) {
            return;
        }
        super.setSelectedFile(newFile);
    }

}

/*
 * $Log: RelatedFileChooser.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */