package jp.co.ntt_f.ops.client.base.util;

import java.awt.Component;
import java.awt.HeadlessException;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.List;
import javax.swing.JFileChooser;
import javax.swing.SwingUtilities;
// CWK2-0194PT2 削除行
//import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;
// CWK2-0194PT2 追加行
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
// CWK2-0194PT2 削除行
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
// CWK2-0194PT2 追加行
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseAnswerlessDialog;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
// CWK2-0194PT2 削除行
//import com.klg.jclass.table.TableDataModel;
import jp.co.ntt_f.ops.client.monitoring.monitoring.accominfodetail.accominfodetail.AccomInfoDetailCL;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] CSVファイルを出力するクラスです。</p>
 * <p>[詳 細] 引き渡された情報をCSV形式に変換して、保存ダイアログから保存します。
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/07/06 CWK2-0194PT2 対応。
 *            2006/08/15 CWK2-0086FC2 対応。
 *            2017/06/15 III-V1-4 対応。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.3 $</p>
 * @author 上田 友彦
 * @author 2006/07/06 西村 正英 CWK2-0194PT2 対応
 * @author 2006/08/15 西村 正英 CWK2-0086FC2 対応
 * @author 2017/06/15 小池 弘幸 III-V1-4 変更
 */
public final class CsvHelper {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CsvHelper.java,v 1.3 2017/07/06 07:55:42 t.tagashira Exp $";

    /**
     * 出力ファイルのエンコーディング
     */
    private static final String OUTPUT_ENCODING = "Windows-31J";


    /********************************************************************************************
     * Debug用
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(CsvHelper.class);


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 外部からのインスタンス化を禁止します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private CsvHelper() {
    }


    /**
     * <p>[概 要] 保存ダイアログを表示して、引数modelをCSVファイルとして出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0194PT2 対応により削除。</p>
     * @param model JClassのテーブルデータモデル
     * @throws IllegalArgumentException 引数dataがnullの場合
     * @throws CsvHelperException 処理中にエラーが発生した場合
     */
//    public static void saveFile(TableDataModel model) throws CsvHelperException {
//
//        // 引数チェック
//        if (model == null) {
//            throw new IllegalArgumentException();
//        }
//        saveFile(model, null, null);
//
//    }


    /**
     * <p>[概 要] 保存ダイアログを表示して、引数dataをCSVファイルとして出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0194PT2 対応により削除。</p>
     * @param data ２次元構造のデータ
     * @throws IllegalArgumentException 引数dataがnullの場合
     * @throws CsvHelperException 処理中にエラーが発生した場合
     */
//    public static void saveFile(List data) throws CsvHelperException {
//
//        // 引数チェック
//        if (data == null) {
//            throw new IllegalArgumentException();
//        }
//        saveFile(data, null, null);
//    }


    /**
     * <p>[概 要] 保存ダイアログを表示して、引数dataをCSVファイルとして出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0194PT2 対応により削除。</p>
     * @param model JClassのテーブルデータモデル
     * @param cmp 保存ダイアログの外側のフレーム(親となるウィンドウ）
     * @throws IllegalArgumentException 引数dataがnullの場合
     * @throws CsvHelperException 処理中にエラーが発生した場合
     */
//    public static void saveFile(TableDataModel model, Component cmp)
//                                                    throws CsvHelperException {
//        // 引数チェック
//        if (model == null) {
//            throw new IllegalArgumentException();
//        }
//        saveFile(model, cmp, null);
//    }


    /**
     * <p>[概 要] 保存ダイアログを表示して、引数dataをCSVファイルとして出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0194PT2 対応により削除。</p>
     * @param data ２次元構造のデータ
     * @param cmp 保存ダイアログの外側のフレーム(親となるウィンドウ）
     * @throws IllegalArgumentException 引数dataがnullの場合
     * @throws CsvHelperException 処理中にエラーが発生した場合
     */
//    public static void saveFile(List data, Component cmp) throws CsvHelperException {
//
//        // 引数チェック
//        if (data == null) {
//            throw new IllegalArgumentException();
//        }
//        saveFile(data, cmp, null);
//    }


    /**
     * <p>[概 要] 保存ダイアログを表示して、引数dataをCSVファイルとして出力します。</p>
     * <p>[詳 細] ファイル入力欄に引数fileNameをデフォルト表示します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0194PT2 対応により削除。</p>
     * @param model JClassのテーブルデータモデル
     * @param fileName デフォルトのファイル名
     * @throws IllegalArgumentException 引数dataがnullの場合
     * @throws CsvHelperException 処理中にエラーが発生した場合
     */
//    public static void saveFile(TableDataModel model, String fileName)
//                                                        throws CsvHelperException {
//        // 引数チェック
//        if (model == null) {
//            throw new IllegalArgumentException();
//        }
//        saveFile(model, null, fileName);
//    }


    /**
     * <p>[概 要] 保存ダイアログを表示して、引数dataをCSVファイルとして出力します。</p>
     * <p>[詳 細] ファイル入力欄に引数fileNameをデフォルト表示します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0194PT2 対応により削除。</p>
     * @param data ２次元構造のデータ
     * @param fileName デフォルトのファイル名
     * @throws IllegalArgumentException 引数dataがnullの場合
     * @throws CsvHelperException 処理中にエラーが発生した場合
     */
//    public static void saveFile(List data, String fileName) throws CsvHelperException {
//
//        // 引数チェック
//        if (data == null) {
//            throw new IllegalArgumentException();
//        }
//        saveFile(data, null, fileName);
//    }


    /**
     * <p>[概 要] 保存ダイアログを表示して、引数dataをCSVファイルとして出力します。</p>
     * <p>[詳 細] ファイル入力欄に引数fileNameをデフォルト表示します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/15 III-V1-4 変更</p>
     * @param data ２次元構造のデータ
     * @param cmp 保存ダイアログの外側のフレーム(親となるウィンドウ）
     * @param fileName デフォルトのファイル名
     * @throws IllegalArgumentException 引数dataがnullの場合
     * @throws CsvHelperException 処理中にエラーが発生した場合
     */
    public static void saveFile(List data, Component cmp, String fileName)
                                                    throws CsvHelperException {

        // 引数チェック（cmp、fileNameはチェックしない）
        if (data == null) {
            throw new IllegalArgumentException();
        }

        BufferedWriter bw = null;
        //III-V1-4 対応 追加開始
        FileOutputStream fileOutputStream = null;
        OutputStreamWriter outputStreamWriter = null;
        //III-V1-4 対応 追加終了

        try {
            // 保存ダイアログを表示
            // CWK2-0086FC2 修正開始
//            CsvFileChooser fileChooser = createCsvFileChooser(fileName);
            CsvFileChooser fileChooser = createCsvFileChooser((AbstractFrame)cmp, fileName);
            // CWK2-0086FC2 修正終了
            int state = fileChooser.showSaveDialog(cmp);

            // 保存ボタンが押下された場合
            if (state == JFileChooser.APPROVE_OPTION) {

                //保存ダイアログで指定されたFileオブジェクトにCSV出力
                File f = fileChooser.getSelectedFile();
                // エンコーディング指定
                //III-V1-4 対応 変更開始
                //bw = new BufferedWriter(new OutputStreamWriter
                //        (new FileOutputStream(f), OUTPUT_ENCODING));
                fileOutputStream = new FileOutputStream(f);
                outputStreamWriter = new OutputStreamWriter(fileOutputStream, OUTPUT_ENCODING);
                bw = new BufferedWriter(outputStreamWriter);
                //III-V1-4 対応 変更終了
                StringBuffer sb = new StringBuffer();
                int len = 0;
                for (int i = 0; i != data.size(); i++) {
                    List vctElm = (List) data.get(i);
                    for (int j = 0; j != vctElm.size(); j++) {
                        sb.append("\"");
                        Object item = vctElm.get(j);
                        if (item != null && item instanceof String) {
                            // 要素中の「"」は「""」に変換
                            sb.append(((String)item).replaceAll("\"", "\"\""));
                        }
                        sb.append("\"");
                        sb.append(",");
                    }
                    len = sb.length();
                    sb.delete(len - 1, len);
                    bw.write(new String(sb));
                    bw.newLine();
                    sb.delete(0, len - 1);
                }
            }

        } catch (HeadlessException e) {
            // キーボード、ディスプレイ、またはマウスをサポートしない環境
            throw new CsvHelperException(e.getMessage(), e);
        } catch (ClassNotFoundException e) {
            // LookAndFeel設定失敗
            throw new CsvHelperException(e.getMessage(), e);
        } catch (InstantiationException e) {
            // LookAndFeel設定失敗
            throw new CsvHelperException(e.getMessage(), e);
        } catch (IllegalAccessException e) {
            // LookAndFeel設定失敗
            throw new CsvHelperException(e.getMessage(), e);
        } catch (UnsupportedLookAndFeelException e) {
            // LookAndFeel設定失敗
            throw new CsvHelperException(e.getMessage(), e);
        } catch (IOException e) {
            // ファイル出力失敗
            throw new CsvHelperException(e.getMessage(), e);
        // CWK2-0194PT2 追加開始
        } catch (ArrayIndexOutOfBoundsException e) {

            // 親となるウィンドウを取得
            AbstractFrame frame = (AbstractFrame)cmp;

            /* *********************    DEBUG用  ****************************** */
            MHH.error(e);
            MHH.debug(e.getMessage());
            MHH.debug("DEBUG ERROR : " + "ArrayIndexOutOfBoundsException  |" +
                    "Data size :" + data.size() +  " | " +
                    "Title :" + frame.getTitle() + " | " +
                    "Filename : " + fileName  + " | "
                   );
            /* *********************    DEBUG用  ****************************** */


            // ボタン押下結果を返さない案内ダイアログを表示
            BaseAnswerlessDialog.showDialog(frame,
                                            frame.getTitle(),
                                            null,
                                            DialogConstants.BUTTON_KIND_OK,
                                            DialogConstants.MESSAGE_KIND_INFORMATION,
                                            "CZ00130");
        } catch (NullPointerException e) {

            // 親となるウィンドウを取得
            AbstractFrame frame = (AbstractFrame)cmp;

            /* *********************    DEBUG用  ****************************** */
            MHH.error(e);
            MHH.debug(e.getMessage());
            MHH.debug("DEBUG ERROR : " + "NullPointerException  |" +
                      "Data size :" + data.size() +  " | " +
                      "Title :" + frame.getTitle() + " | " +
                      "Filename : " + fileName  + " | "
                     );
            /* *********************    DEBUG用  ****************************** */

            // ボタン押下結果を返さない案内ダイアログを表示
            BaseAnswerlessDialog.showDialog(frame,
                                            frame.getTitle(),
                                            null,
                                            DialogConstants.BUTTON_KIND_OK,
                                            DialogConstants.MESSAGE_KIND_INFORMATION,
                                            "CZ00130");
        // CWK2-0194PT2 追加終了
        } finally {
            try {
                if (bw != null) {
                    bw.close();
                }
                //III-V1-4 対応 追加開始
                if(outputStreamWriter != null) {
                    outputStreamWriter.close();
                }
                if(fileOutputStream != null) {
                    fileOutputStream.close();
                }
                //III-V1-4 対応 追加終了
            } catch (IOException e) {
                // ファイルクローズ失敗
                throw new CsvHelperException(e.getMessage(), e);
            }
        }
    }


    /**
     * <p>[概 要] 保存ダイアログを表示して、引数dataをCSVファイルとして出力します。</p>
     * <p>[詳 細] ファイル入力欄に引数fileNameをデフォルト表示します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0194PT2 対応により削除。</p>
     * @param model JClassのテーブルデータモデル
     * @param cmp 保存ダイアログの外側のフレーム(親となるウィンドウ）
     * @param fileName デフォルトのファイル名
     * @throws IllegalArgumentException 引数dataがnullの場合
     * @throws CsvHelperException 処理中にエラーが発生した場合
     */
//    public static void saveFile(TableDataModel model, Component cmp, String fileName)
//                                                    throws CsvHelperException {
//
//        // 引数チェック（cmp、fileNameはチェックしない）
//        if (model == null) {
//            throw new IllegalArgumentException();
//        }
//        int rowCount = model.getNumRows();
//        int columnCount = model.getNumColumns();
//
//        BufferedWriter bw = null;
//
//        try {
//            // 保存ダイアログを表示
//            CsvFileChooser fileChooser = createCsvFileChooser(fileName);
//            int state = fileChooser.showSaveDialog(cmp);
//
//            // 保存ボタンが押下された場合
//            if (state == JFileChooser.APPROVE_OPTION) {
//                //保存ダイアログで指定されたFileオブジェクトにCSV出力
//                File f = fileChooser.getSelectedFile();
//                // エンコーディング指定
//                bw = new BufferedWriter(new OutputStreamWriter
//                                    (new FileOutputStream(f), OUTPUT_ENCODING));
//                StringBuffer sb = new StringBuffer();
//                int len = 0;
//                for (int i = 0; i != rowCount; i++) {
//                    for (int j = 0; j != columnCount; j++) {
//                        sb.append("\"");
//                        Object item = model.getTableDataItem(i, j);
//                        if (item != null && item instanceof String) {
//                            // 要素中の「"」は「""」に変換
//                            sb.append(((String)item).replaceAll("\"", "\"\""));
//                        }
//                        sb.append("\"");
//                        sb.append(",");
//                    }
//                    len = sb.length();
//                    sb.delete(len - 1, len);
//                    bw.write(new String(sb));
//                    bw.newLine();
//                    sb.delete(0, len - 1);
//                }
//            }
//
//        } catch (HeadlessException e) {
//            // キーボード、ディスプレイ、またはマウスをサポートしない環境
//            throw new CsvHelperException(e.getMessage(), e);
//        } catch (ClassNotFoundException e) {
//            // LookAndFeel設定失敗
//            throw new CsvHelperException(e.getMessage(), e);
//        } catch (InstantiationException e) {
//            // LookAndFeel設定失敗
//            throw new CsvHelperException(e.getMessage(), e);
//        } catch (IllegalAccessException e) {
//            // LookAndFeel設定失敗
//            throw new CsvHelperException(e.getMessage(), e);
//        } catch (UnsupportedLookAndFeelException e) {
//            // LookAndFeel設定失敗
//            throw new CsvHelperException(e.getMessage(), e);
//        } catch (IOException e) {
//            // ファイル出力失敗
//            throw new CsvHelperException(e.getMessage(), e);
//
//        } finally {
//            try {
//                if (bw != null) {
//                    bw.close();
//                }
//            } catch (IOException e) {
//                // ファイルクローズ失敗
//                throw new CsvHelperException(e.getMessage(), e);
//            }
//        }
//    }


    /**
     * <p>[概 要] CSVファイル用ファイルチューザを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParentFrame 親画面
     * @param fileName ファイル名入力欄に表示されるファイル名
     * @return ファイルチューザ
     * @throws ClassNotFoundException クラスの定義が見つからなかった場合
     * @throws InstantiationException インタフェースまたは抽象クラスのnewInstance
     * @throws IllegalAccessException 例外的な呼び出しの場合
     * @throws UnsupportedLookAndFeelException Look & Feel の管理クラスがない場合
     */
    // CWK2-0086FC2 修正開始
//    private static CsvFileChooser createCsvFileChooser(String fileName)
//                                        throws ClassNotFoundException,
//                                                InstantiationException,
//                                                IllegalAccessException,
//                                                UnsupportedLookAndFeelException {
//
//        CsvFileChooser fileChooser = new CsvFileChooser();
    private static CsvFileChooser createCsvFileChooser(AbstractFrame newParentFrame, String fileName) throws ClassNotFoundException,
                                                                                                             InstantiationException,
                                                                                                             IllegalAccessException,
                                                                                                             UnsupportedLookAndFeelException {

        CsvFileChooser fileChooser = new CsvFileChooser(newParentFrame);
    // CWK2-0086FC2 修正終了
        // CWK2-0194PT2 削除開始
//        //WindowsLook&Feel
//        UIManager.setLookAndFeel("com.sun.java.swing.plaf.windows.WindowsLookAndFeel");
        // CWK2-0194PT2 削除終了
        SwingUtilities.updateComponentTreeUI(fileChooser);

        // 複数選択不可
        fileChooser.setMultiSelectionEnabled(false);
        // ファイル選択をCSVファイルのみにフィルタ
        fileChooser.addCsvFileFilter();
        // III-V1-4 追加行
        fileChooser.setFileFilter(fileChooser.getChoosableFileFilters()[1]);
        // ファイル名入力欄のファイル名を設定
        if (fileName != null && !fileName.trim().equals("")) {
            fileChooser.setSelectedFile(new File(fileName));
        }

        return fileChooser;
    }

}


/*
 * $Log: CsvHelper.java,v $
 * Revision 1.3  2017/07/06 07:55:42  t.tagashira
 * フィルタタイプの選択状態を変更
 *
 */