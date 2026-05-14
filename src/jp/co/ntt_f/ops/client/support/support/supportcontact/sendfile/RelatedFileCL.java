package jp.co.ntt_f.ops.client.support.support.supportcontact.sendfile;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
// CWK2-0310 SI4 追加行
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
// CWK2-0310 SI4 追加行
import java.util.Iterator;
import java.util.List;

import javax.swing.JFileChooser;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;

// CWK2-0310 SI4 追加行
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// CWK2-0310 SI4 追加行
// CWK2-0123 PT2 削除行
//import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
// IV-V1-2-1 修正行
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCheckBox;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
// IV-V1-2-1 修正開始
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableCellInfo;
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRow;
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableCellInfo;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRowGroup;
// IV-V1-2-1 修正終了
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTextField;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
// CWK2-0310 SI4 追加行
import jp.co.ntt_f.ops.client.base.util.XsltHelperException;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.support.base.AbstractSupportFrame;
// CWK2-0310 SI4 追加行
import jp.co.ntt_f.ops.client.support.common.IMessageReceiver;
import jp.co.ntt_f.ops.client.support.common.IParameterReceiver;
// CWK2-0310 SI4 追加行
import jp.co.ntt_f.ops.client.support.common.SComEventThread;
import jp.co.ntt_f.ops.client.support.common.SComFomatter;
// CWK2-0310 SI4 追加行
import jp.co.ntt_f.ops.client.support.common.SComXsltHelper;
import jp.co.ntt_f.ops.client.support.support.supportbasic.supportinfo.SupportInfoCL;
// CWK2-0310 SI4 追加開始
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.support.common.AbstractSupportRequestMsgBO;
// CWK2-0310 SI4 追加終了
import jp.co.ntt_f.ops.message.cs.support.common.SComRelatedFileInfoBO;
// CWK2-0310 SI4 追加開始
import jp.co.ntt_f.ops.message.cs.support.supportcontact.sendfile.RelatedFileReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.sendfile.RelatedFileResBO;
// CWK2-0310 SI4 追加終了
import jp.co.nttcom.parts.io.MessageHandlingHelper;

// IV-V1-2-1 修正行
// import com.klg.jclass.table.JCTableEnum;

/**
 * <p>[概 要] 連絡系関連ファイル画面です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1, WebLogic 14.1.2</p>
 * <p>[履 歴] 2006/05/23 CWK2-0022 FC、CWK2-0023 FC  対応により追加。
 *            2006/6/5   CWK2-0310 SI4対応。
 *            2006/6/16  CWK2-0123 PT2対応。
 *            2026/03/26 IV-V1-2-1 削除。</p>
 * <p>Copyright(c) 2006,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 森 美也子 初版
 * @author 2006/6/5 和泉 龍 CWK2-0310 SI4 関連ファイル上限値対応
 * @author 2006/6/16 和泉 龍 CWK2-0123 PT2 対応
 * @author 2026/03/26 久保田 萌実 IV-V1-2-1 削除
 */
public class RelatedFileCL
        extends AbstractSupportFrame
// CWK2-0310 SI4 修正開始
//        implements IParameterReceiver {
        implements IMessageReceiver, IParameterReceiver {
// CWK2-0310 SI4 修正終了

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RelatedFileCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 機能IDに画面IDを設定します。
     */
    private static final String FUNCTION_ID = "F010501";

    /**
     * 機能名に画面名を設定します。
     */
    private static final String FUNCTION_NAME = "関連ファイル";

    /**
     * 削除確認ダイアログのメッセージＩＤです。
     */
    private static final String FILE_DEL_CONFIRM = "CZ00016";

    // CWK2-0310 SI4 修正開始
//    /**
//     * ファイルサイズ確認メッセージＩＤです。
//     */
//    private static final String FILE_SIZE_CONFIRM_MESSAGE = "CF15003";

    /**
     * メッセージIDです。
     */
    private static final String MESSAGE_ID = "BF2120";
    // CWK2-0310 SI4 修正終了

    /**
     * ファイル名の長さエラーのメッセージIDです。
     */
    private static final String FILENAME_LEN_EXCEPTION = "CF15004";

    /**
     * システム異常エラーのメッセージＩＤです。
     */
    private static final String SYSTEM_ERROR_MESSAGE = "LZ00104";

    /**
     * 選択数上限値エラーのメッセージＩＤです。
     */
    private static final String SELECT_UPPER_LIMIT_ERROR = "CF00001";

    // CWK2-0310 SI4 修正開始
    /**
     * 関連ファイル上限サイズ超えのメッセージＩＤです。
     */
    private static final String RELATED_FILE_SIZE_LIMIT_INFORMATION = "CF15002";

    /**
     * ファイル読み込みエラーのメッセージＩＤです。
     */
    private static final String FILE_READ_ERROR_MESSAGE = "CZ00021";

    // CWK2-0123 PT2 追加開始
    /**
     * 追加ファイルのサイズが0の場合のメッセージＩＤです。
     */
    private static final String ADD_FILE_SIZE_ZERO_INFORMATION = "CF15009";
    // CWK2-0123 PT2 追加終了

//    /**
//     * 添付ファイルの最大バイト数です。(100MB);
//     */
//    private static final int MAX_FILE_LEN = 100000000;
    // CWK2-0310 SI4 修正終了

    /**
     * 選択できる上限値のデフォルト値です。
     */
    private static final int DEFAULT_SELECT_UPPER_LIMIT = 500;

//  CWK2-0310 SI4 削除開始
//    /**
//     * 添付ファイルの最大バイト数表示です。(１００Ｍ);
//     */
//    private static final String MAX_FILE_LEN_TEXT = "１００Ｍ";
//  CWK2-0310 SI4 削除終了

    /**
     * テーブルカラムヘッダ名称です。
     */
    private static final String[] TABLE_COLUMN_HEDAER = {"選択", "ファイル名"};

    /**
     * テーブルカラムヘッダの数です。
     */
    private static final int TABLE_COLUMN_SIZE = 2;

    /**
     * データ行のHEIGHTです。
     */
    private static final int TABLE_DATA_ROW_HEIGHT = 21;

    /**
     * 添付ファイル名の最大バイト数です。（100バイト)
     */
    private static final int MAX_FILE_NAME_LEN = 100;

    /**
     * 親画面です。
     */
    private AbstractFrame parentFrame = null;

    /**
     * 追加ファイルリストです。
     */
    private List addFileList = new ArrayList();

    /**
     * 追加ファイル名です。
     */
    private List addFileSet = new ArrayList();

    /**
     * 削除ファイルリストです。
     */
    private List delFileList = new ArrayList();

    // CWK2-0310 SI4 削除開始
//    /**
//     * 削除ファイル名です。
//     */
//    private List delFileSet = new ArrayList();
    // CWK2-0310 SI4 削除終了

    /**
     * 登録済みファイルリストです。
     */
    private List serverFileList = new ArrayList();

    /**
     * メインパネルです。
     */
    private BasePanel mainPanel = null;

    /**
     * パネル１です。
     */
    private BasePanel panel1 = null;

    /**
     * 対応番号ラベルです。
     */
    private BaseLabel label1 = null;

    /**
     * 対応番号テキストフィールドです。
     */
    private BaseTextField text1 = null;

    /**
     * エリアラベルです。
     */
    private BaseLabel label2 = null;

    /**
     * エリアテキストフィールドです。
     */
    private BaseTextField text2 = null;

    /**
     * 県域ラベルです。
     */
    private BaseLabel label3 = null;

    /**
     * 県域テキストフィールドです。
     */
    private BaseTextField text3 = null;

    /**
     * サービスセンタラベルです。
     */
    private BaseLabel label4 = null;

    /**
     * サービスセンタテキストフィールドです。
     */
    private BaseTextField text4 = null;

    /**
     * ビルラベルです。
     */
    private BaseLabel label5 = null;

    /**
     * ビルテキストフィールドです。
     */
    private BaseTextField text5 = null;

    /**
     * フロアラベルです。
     */
    private BaseLabel label6 = null;

    /**
     * フロアテキストフィールドです。
     */
    private BaseTextField text6 = null;

    /**
     * 設備・号器ラベルです。
     */
    private BaseLabel label7 = null;

    /**
     * 設備・号器テキストフィールドです。
     */
    private BaseTextField text7 = null;

    /**
     * パネル２です。
     */
    private BasePanel panel2 = null;

    /**
     * 確定ボタンです。
     */
    private BaseButton button1a = null;

    /**
     * 追加ボタンです。
     */
    private BaseButton button2 = null;

    /**
     * 保存ボタンです。
     */
    private BaseButton button3 = null;

    /**
     * 削除ボタンです。
     */
    private BaseButton button4 = null;

    /**
     * 閉じるボタンです。
     */
    private BaseButton button5 = null;

    /**
     * 画面テーブルです。
     */
    private BaseTable table;

    /**
     * 画面間パラメータを渡すためのインターフェースです。
     */
    private IRelatedFileCallBack callBack = null;

    /**
     * 画面受取情報です。
     */
    private RelatedFileCP cp;

    /**
     * ダイアログです。
     */
    private BaseDialog dialog;

    // CWK2-0310 SI4 削除開始
//    /**
//     * ダイアログ回答です。
//     */
//    private int dialogAnswer;
    // CWK2-0310 SI4 削除終了

    /**
     * ダイアログの操作種別です。
     */
    private int dialogKind = 0;

    /**
     * ダイアログの操作種別（削除）です。
     */
    private static final int DIALOG_KIND_DEL = 1;

    /**
     * ダイアログの操作種別（追加ファイル確認）です。
     */
    private static final int DIALOG_KIND_ADD_CONFIRM = 2;

    /**
     * 終了フラグです。
     */
    private boolean endFlg = false;

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
            = MessageHandlerUtil.getMessageHandlingHelper(RelatedFileCL.class);

    /**
     * 選択されている行数です。
     */
    private int checkCount = 0;

    /**
     * 選択ファイルリストです。
     */
    private List selFileList = null;

    /**
     * 状態変更フラグです。
     */
    private boolean statusFlg = true;

    /**
     * 追加ファイル名称です。
     */
    private String strFileName = null;

    /**
     * 追加ファイルパースです。
     */
    private String strFilePath = null;

    /**
     * チェックボックス格納リストです。
     */
    private List checkBoxList = new ArrayList();

    // CWK2-0310 SI4 追加開始
    /**
     * 東西端末区分です。
     */
    private int opcKbn;

    /**
     * 関連ファイル容量上限値です。
     */
    private int relatedFileMaxSize;

    /**
     * 添付するXMLファイルです。
     */
    private String xmlFile;

    /**
     * KByteからByteへ変換するための定数です。
     */
    private static final long TO_BYTE_UNIT = 1000L;
    // CWK2-0310 SI4 追加終了

    /**
     * <p>[概 要] ダイアログのボタン押下結果を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param answer ボタン押下結果
     */
    public void receiveDialogAnswer(int answer) {
        // IV-V1-2-1 削除開始
//        // CWK2-0310 SI4 削除行
////        dialogAnswer = answer;
//        if (dialogKind != 0) {
//            if (dialogKind == DIALOG_KIND_DEL && answer == DialogConstants.YES_OPTION) {
//                // ファイルの削除を行います。
//                doDelFiles();
//            } else if (dialogKind == DIALOG_KIND_ADD_CONFIRM && answer == DialogConstants.YES_OPTION) {
//                doAddFile();
//            }
//        } else {
//            if ((answer == DialogConstants.YES_OPTION || answer == DialogConstants.OK_OPTION)
//                    && endFlg) {
//                //画面を閉じます。
//                closeActionPerformed();
//            }
//        }
//        dialogKind = 0;
//        endFlg = false;
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 画面終了時に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void closeActionPerformed() {
       // IV-V1-2-1 削除開始
//        // 親画面活性化
//        if (parentFrame != null) {
//            parentFrame.setEnabled(true);
//            if (!statusFlg) {
//                if (parentFrame instanceof SupportInfoCL) {
//                    ((SupportInfoCL) parentFrame).doRefreshAction();
//                }
//            }
//        }
//        // フレームを破棄
//        dispose();
        // IV-V1-2-1 削除開始
    }

    /**
     * <p>[概 要] 対応番号ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応番号ラベル
     */
    private BaseLabel getLabel1() {
        // IV-V1-2-1 削除開始
//        if (label1 == null) {
//            label1 = new BaseLabel();
//            label1.setBounds(10, 10, 65, 25);
//            label1.setText("対応番号：");
//        }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return label1;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 対応番号テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応番号テキストフィールド
     */
    private BaseTextField getText1() {
        // IV-V1-2-1 削除開始
//        if (text1 == null) {
//            text1 = new BaseTextField();
//            text1.setBounds(85, 10, 80, 25);
//            text1.setEditable(false);
//            text1.setLimitLen(11, false);
//        }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return text1;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] エリアラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エリアラベル
     */
    private BaseLabel getLabel2() {
        // IV-V1-2-1 削除開始
//        if (label2 == null) {
//            label2 = new BaseLabel();
//            label2.setBounds(10, 45, 65, 25);
//            label2.setText("エリア：");
//        }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return label2;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] エリアテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エリアテキストフィールド
     */
    private BaseTextField getText2() {
        // IV-V1-2-1 削除開始
//        if (text2 == null) {
//            text2 = new BaseTextField();
//            text2.setBounds(85, 45, 70, 25);
//            text2.setEditable(false);
//            text2.setLimitLen(10, false);
//        }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return text2;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 県域ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域ラベル
     */
    private BaseLabel getLabel3() {
        // IV-V1-2-1 削除開始
//        if (label3 == null) {
//            label3 = new BaseLabel();
//            label3.setBounds(165, 45, 45, 25);
//            label3.setText("県域:");
//        }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return label3;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 県域テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域テキストフィールド
     */
    private BaseTextField getText3() {
        // IV-V1-2-1 削除開始
//        if (text3 == null) {
//            text3 = new BaseTextField();
//            text3.setBounds(215, 45, 80, 25);
//            text3.setEditable(false);
//            text3.setLimitLen(10, false);
//        }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return text3;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] サービスセンタラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタラベル
     */
    private BaseLabel getLabel4() {
        // IV-V1-2-1 削除開始
//        if (label4 == null) {
//            label4 = new BaseLabel();
//            label4.setBounds(310, 45, 100, 25);
//            label4.setText("サービスセンタ:");
//        }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return label4;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] サービスセンタテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタテキストフィールド
     */
    private BaseTextField getText4() {
        // IV-V1-2-1 削除開始
//        if (text4 == null) {
//            text4 = new BaseTextField();
//            text4.setBounds(415, 45, 140, 25);
//            text4.setEditable(false);
//            text4.setLimitLen(20, false);
//        }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return text4;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] ビルラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルラベル
     */
    private BaseLabel getLabel5() {
        // IV-V1-2-1 削除開始
//        if (label5 == null) {
//            label5 = new BaseLabel();
//            label5.setBounds(10, 80, 45, 25);
//            label5.setText("ビル:");
//        }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return label5;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] ビルテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルテキストフィールド
     */
    private BaseTextField getText5() {
        // IV-V1-2-1 削除開始
//        if (text5 == null) {
//            text5 = new BaseTextField();
//            text5.setBounds(85, 80, 184, 25);
//            text5.setEditable(false);
//            text5.setLimitLen(26, false);
//        }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return text5;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] フロアラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フロアラベル
     */
    private BaseLabel getLabel6() {
        // IV-V1-2-1 削除開始
//        if (label6 == null) {
//            label6 = new BaseLabel();
//            label6.setBounds(355, 80, 55, 25);
//            label6.setText("フロア:");
//        }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return label6;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] フロアテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フロアテキストフィールド
     */
    private BaseTextField getText6() {
        // IV-V1-2-1 削除開始
//        if (text6 == null) {
//            text6 = new BaseTextField();
//            text6.setBounds(415, 80, 250, 25);
//            text6.setEditable(false);
//            text6.setLimitLen(10, false);
//        }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return text6;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 設備・号器ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備・号器ラベル
     */
    private BaseLabel getLabel7() {
        // IV-V1-2-1 削除開始
//        if (label7 == null) {
//            label7 = new BaseLabel();
//            label7.setBounds(10, 115, 80, 25);
//            label7.setText("設備・号器:");
//        }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return label7;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 設備・号器テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備・号器テキストフィールド
     */
    private BaseTextField getText7() {
        // IV-V1-2-1 削除開始
//        if (text7 == null) {
//            text7 = new BaseTextField();
//            text7.setBounds(85, 115, 525, 25);
//            text7.setEditable(false);
//            text7.setLimitLen(85, false);
//        }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return text7;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 確定ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseButton 確定ボタン
     */
    private BaseButton getButton1a() {
        // IV-V1-2-1 削除開始
//        if (button1a == null) {
//            button1a = new BaseButton();
//            button1a.setLocation(5, 10);
//            button1a.setText("確定");
//            button1a.addActionListener(new ActionListener() {
//                public void actionPerformed(ActionEvent e) {
//                    okBtnActnPerformed(e);
//                }
//            });
//        }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return button1a;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 追加ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseButton 追加ボタン
     */
    private BaseButton getButton2() {
        // IV-V1-2-1 削除開始
//        if (button2 == null) {
//            button2 = new BaseButton();
//            button2.setLocation(165, 10);
//            button2.setText("追加");
//            button2.addActionListener(new ActionListener() {
//                public void actionPerformed(ActionEvent e) {
//                    addFileBtnActnPerformed(e);
//                }
//            });
//        }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return button2;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 保存ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseButton 保存ボタン
     */
    private BaseButton getButton3() {
        // IV-V1-2-1 削除開始
//        if (button3 == null) {
//            button3 = new BaseButton();
//            button3.setLocation(285, 10);
//            button3.setText("保存");
//            button3.addActionListener(new ActionListener() {
//                public void actionPerformed(ActionEvent e) {
//                    saveFileBtnActnPerformed(e);
//                }
//            });
//        }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return button3;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 削除ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseButton 削除ボタン
     */
    private BaseButton getButton4() {
        // IV-V1-2-1 削除開始
//        if (button4 == null) {
//            button4 = new BaseButton();
//            button4.setLocation(405, 10);
//            button4.setText("削除");
//            button4.addActionListener(new ActionListener() {
//                public void actionPerformed(ActionEvent e) {
//                    delFileBtnActnPerformed(e);
//                }
//            });
//        }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return button4;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 閉じるボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseButton 閉じるボタン
     */
    private BaseButton getButton5() {
        // IV-V1-2-1 削除開始
//        if (button5 == null) {
//            button5 = new BaseButton();
//            button5.setLocation(600, 10);
//            button5.setText("閉じる");
//            button5.addActionListener(new CloseButtonActionAdapter(this));
//
//        }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return button5;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] ファイル追加ボタン押下時の処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    protected void addFileBtnActnPerformed(ActionEvent e) {
      // IV-V1-2-1 変更開始
//        int result = 0;
//        strFileName = null;
//        strFilePath = null;
//
//        if (!checkSelectedCnt()) {
//            // 上限値エラーダイアログを表示します。
//            showLimitErrorDialog();
//            return;
//        }
//
//        JFileChooser fileChooser = new JFileChooser();
//        try {
//            // WindowsLook&Feel
//            UIManager.setLookAndFeel("com.sun.java.swing.plaf.windows.WindowsLookAndFeel");
//
//            SwingUtilities.updateComponentTreeUI(fileChooser);
//            // 複数選択不可にします。
//            fileChooser.setMultiSelectionEnabled(false);
//
//            result = fileChooser.showOpenDialog(RelatedFileCL.this);
//
//            if (result == JFileChooser.APPROVE_OPTION) {
//                // ファイル名を取得します。
//                strFileName = fileChooser.getSelectedFile().getName();
//                //選択したファイル名を取得します。
//                strFilePath = fileChooser.getSelectedFile().getAbsolutePath();
//            }
//            if (strFileName == null || strFilePath == null) {
//                return;
//            }
//            // CWK2-0123 PT2 追加開始
//            long fileSize = new File(strFilePath).length();
//            if (MHH.isDebug()) {
//                MHH.debug("fileSize : " + fileSize + " byte");
//            }
//
//            // ファイルサイズが0の場合、ダイアログを表示し処理を終了する。
//            if (fileSize == 0) {
//                SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
//                dialog = BaseDialog.createDialog(this,
//                        this.getTitle(),
//                        sdf.format(new Date()),
//                        DialogConstants.BUTTON_KIND_OK,
//                        DialogConstants.MESSAGE_KIND_INFORMATION,
//                        ADD_FILE_SIZE_ZERO_INFORMATION);
//                endFlg = false;
//
//                // ダイアログを表示します。
//                dialog.showDialog();
//                return;
//            }
//            // CWK2-0123 PT2 追加終了
//
//            if (strFileName.getBytes().length > MAX_FILE_NAME_LEN) {
//                // ダイアログを生成
//                dialog = BaseDialog.createDialog(this,
//                        FUNCTION_NAME,
//                        null,
//                        DialogConstants.BUTTON_KIND_OK,
//                        DialogConstants.MESSAGE_KIND_ERROR,
//                        FILENAME_LEN_EXCEPTION);
//                // ダイアログを表示
//                dialog.showDialog();
//                return;
//            }
//            // CWK2-0310 SI4 修正開始
////            if (fileChooser.getSelectedFile().length() > MAX_FILE_LEN) {
////                // ダイアログを生成
////                dialog = BaseDialog.createDialog(this,
////                        FUNCTION_NAME,
////                        null,
////                        DialogConstants.BUTTON_KIND_YESNO,
////                        DialogConstants.MESSAGE_KIND_QUESTION,
////                        FILE_SIZE_CONFIRM_MESSAGE,
////                        new String[]{MAX_FILE_LEN_TEXT, strFileName});
////                // ダイアログを表示
////                dialogKind = DIALOG_KIND_ADD_CONFIRM;
////                dialog.showDialog();
////                return;
////            } else {
////                doAddFile();
////            }
//            doAddFile();
//            // CWK2-0310 SI4 修正終了
//        } catch (ClassNotFoundException ex) {
//            // エラーログを出力します。
//            writeErrorLog(ex, SYSTEM_ERROR_MESSAGE);
//        } catch (InstantiationException ex) {
//            // エラーログを出力します。
//            writeErrorLog(ex, SYSTEM_ERROR_MESSAGE);
//        } catch (IllegalAccessException ex) {
//            // エラーログを出力します。
//            writeErrorLog(ex, SYSTEM_ERROR_MESSAGE);
//        } catch (UnsupportedLookAndFeelException ex) {
//            // エラーログを出力します。
//            writeErrorLog(ex, SYSTEM_ERROR_MESSAGE);
//        }
      // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] ファイル追加して、画面の再表示を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void doAddFile() {
      // IV-V1-2-1 削除開始
//        SComRelatedFileInfoBO upLoadFile = new SComRelatedFileInfoBO();
//
//        boolean matchFlg = false;
//
//        // 画面での追加ファイルリスト内のファイルと同一ファイル名が存在するか確認します。
//        if (addFileList != null) {
//            for (int i = 0; i < addFileList.size(); i++) {
//                if (addFileList.get(i) instanceof SComRelatedFileInfoBO) {
//                    // 現在画面に表示されているファイル名を抽出します。
//                    SComRelatedFileInfoBO tempLoadFile = (SComRelatedFileInfoBO) addFileList.get(i);
//                    String listFilePath = tempLoadFile.getTempFilePath();
//
//                    // ファイル名（絶対パス）を比較して同じ場合は画面に追加しません。
//                    if (!matchFlg) {
//                        matchFlg = compareFile(listFilePath, strFilePath);
//                    }
//                    if (MHH.isDebug()) {
//                        MHH.debug("画面listFilePath:" + listFilePath);
//                        MHH.debug("画面strFilePath:" + strFilePath);
//                    }
//                }
//            }
//        }
//
//        // カッコ内の数値に１足して、新しいファイル名とします。
//        if (!matchFlg) {
//            upLoadFile.setAddDelFlg(SComRelatedFileInfoBO.ADD_FLG);
//            upLoadFile.setTempFileNm(strFileName);
//            upLoadFile.setTempFilePath(strFilePath);
//
//            addFileList.add(upLoadFile);
//            addFileSet.add(strFilePath);
//        }
//
//        if (MHH.isDebug()) {
//            MHH.debug("strFileName:" + strFileName);
//            MHH.debug("strFilePath:" + strFilePath);
//        }
//
//        showInitData();
     // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 画面上のファイルとローカルのファイルのフルパスが等しいか判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param listFilePath 画面にあるファイルのフルパス
     * @param strFilePath 追加するファイルのフルパス
     * @return 一致フラグ true:一致 false:不一致
     */
    private boolean compareFile(String listFilePath, String strFilePath) {
      // IV-V1-2-1 削除開始
//        if (listFilePath.equals(strFilePath)) {
//            return true;
//        }
      // IV-V1-2-1 削除終了
        return false;
    }

    /**
     * <p>[概 要] 上限値チェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return チェック結果
     */
    private boolean checkUpperLimitValue() {
        // IV-V1-2-1 削除開始
//        int selection1 = 0;
//        int selection2 = 0;
//        int selection3 = 0;
//        int chkCount = 0;
//        int totalSelection = 0;
//        boolean[] idx = getSelectedIndex();
//        // チェック選択行数をカウント
//        for (int i = 0; i < idx.length - addFileList.size(); i++) {
//            if (idx[i]) {
//                SComRelatedFileInfoBO file =
//                    (SComRelatedFileInfoBO) serverFileList.get(i);
//                // 登録済みの行及び既に削除行で無い行のみ対象とします。
//                if (file.getAddDelFlg() == null
//                        && !SComRelatedFileInfoBO.DEL_FLG.equals(file.getAddDelFlg())) {
//                    selection1++;
//                }
//            }
//        }
//        // 削除済み行をカウント
//        selection2 = delFileList.size();
//        // 追加済み行をカウント
//        for (int i = idx.length - addFileList.size(); i < idx.length; i++) {
//            if (idx[i]) {
//                // 追加行の内、チェックされている行をカウントします。
//                chkCount++;
//            }
//        }
//        // チェックされている行を省いた行数を追加行とします。
//        selection3 = addFileList.size() - chkCount;
//
//        // 全対象行
//        totalSelection = selection1 + selection2 + selection3;
//        if (MHH.isDebug()) {
//            MHH.debug("選択数 = " + totalSelection);
//        }
//
//        // 上限値のデフォルト値
//        int limit = DEFAULT_SELECT_UPPER_LIMIT;
//        // 選択数の上限値を取得
//        String str = AdhocConfigMap.get(AdhocConfigMapKeys.SELECT_UPPER_LIMIT_VALUE);
//        if (str != null) {
//            limit = Integer.parseInt(str);
//        }
//
//        if (MHH.isDebug()) {
//            MHH.debug("選択数の上限値 = " + limit);
//        }
//
//        // 選択数が上限値を超えた場合
//        if ((selection1 != 0 || selection2 != 0) && totalSelection > limit) {
//            return false;
//        }
        // IV-V1-2-1 削除終了
        return true;
    }

    /**
     * <p>[概 要] 上限値エラーダイアログの表示を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void showLimitErrorDialog() {
      // IV-V1-2-1 削除開始
//        SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
//
//        // 選択数の上限値を取得
//        String limit = AdhocConfigMap.get(AdhocConfigMapKeys.SELECT_UPPER_LIMIT_VALUE);
//        if (limit == null) {
//            limit = String.valueOf(DEFAULT_SELECT_UPPER_LIMIT);
//        }
//
//        BaseDialog errorDialog = BaseDialog.createDialog(this,
//                this.getTitle(),
//                sdf.format(new Date()),
//                DialogConstants.BUTTON_KIND_OK,
//                DialogConstants.MESSAGE_KIND_ERROR,
//                SELECT_UPPER_LIMIT_ERROR,
//                new String[]{limit});
//
//        errorDialog.showDialog();
     // IV-V1-2-1 削除開始
    }

    /**
     * <p>[概 要] ファイル保存ボタン押下時の処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    protected void saveFileBtnActnPerformed(ActionEvent e) {
    }

    /**
     * <p>[概 要] ファイル削除ボタン押下時の処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    protected void delFileBtnActnPerformed(ActionEvent e) {
      // IV-V1-2-1 削除開始
//        if (!checkUpperLimitValue()) {
//            showLimitErrorDialog();
//            return;
//        }
//
//        //確認メッセージを表示します。
//        SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
//        dialog = BaseDialog.createDialog(this,
//                this.getTitle(),
//                sdf.format(new Date()),
//                DialogConstants.BUTTON_KIND_YESNO,
//                DialogConstants.MESSAGE_KIND_QUESTION,
//                FILE_DEL_CONFIRM,
//                new String[] {"ファイルの削除"});
//        endFlg = false;
//
//        // ダイアログを表示します。
//        dialogKind = DIALOG_KIND_DEL;
//        dialog.showDialog();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 確定ボタン押下時の処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void doDelFiles() {
      // IV-V1-2-1 削除開始
//        for (int i = 0; i < selFileList.size(); i++) {
//            for (int j = checkBoxList.size() - 1; j >= 0; j--) {
//                BaseCheckBox checkbox = (BaseCheckBox) checkBoxList.get(j);
//                if (checkbox.isSelected()) {
//                  checkBoxList.remove(j);
//                  addFileSet.remove(j);
//                  addFileList.remove(j);
//                }
//            }
//        }
//
//        // 画面の再表示です。
//        showInitData();
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 確定ボタン押下時の処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    protected void okBtnActnPerformed(ActionEvent e) {
      // IV-V1-2-1 削除開始
//        // CWK2-0310 SI4 修正開始
////        // ファイル数更新
////        int count = addFileList.size();
////        count -= delFileList.size();
//
//        // 削除リストにXMLファイルが含まれている場合、XSLTファイルを削除します。
//        boolean deleteXML = delFileList.contains(xmlFile);
//        if (deleteXML) {
//            cp.setXsltFile(null);
//        }
//
//        // 追加対象のファイル総量を計算する。
//        long allSize = 0;
//        Iterator it = addFileSet.iterator();
//        while (it.hasNext()) {
//            String path = (String)it.next();
//            // pathがXMLファイルの場合、XSLTファイルを使用して変換する
//            if (path.equals(xmlFile)) {
//                // 対応の共通クラスを呼び出します。
//                String htmlTextTemp = null;
//                try {
//                    htmlTextTemp = SComXsltHelper.transform(path,
//                            cp.getXsltFile(), SComXsltHelper.OUT_ENCODE_MS932);
//                } catch (XsltHelperException e1) {
//                    transformError(path, e1);
//                    return;
//                } catch (IllegalArgumentException e1) {
//                    transformError(path, e1);
//                    return;
//                }
//
//                // 半角全角変換を行います。
//                String htmlText = toHalf(htmlTextTemp);
//                allSize += htmlText.getBytes().length;
//            } else {
//                File file = new File(path);
//                allSize += file.length();
//                if (MHH.isDebug()) {
//                    MHH.debug("allSize : " + allSize + " byte");
//                }
//            }
//        }
//
//        if (MHH.isDebug()) {
//            MHH.debug("allSize : " + allSize + " byte , relatedFileMaxSize : "
//                    + relatedFileMaxSize * TO_BYTE_UNIT + " bytes");
//        }
//        // ファイル総量が規定値を超える場合、メッセージを表示し処理を終了する。
//        if (allSize > relatedFileMaxSize * TO_BYTE_UNIT) {
//            SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
//            dialog = BaseDialog.createDialog(this,
//                    this.getTitle(),
//                    sdf.format(new Date()),
//                    DialogConstants.BUTTON_KIND_OK,
//                    DialogConstants.MESSAGE_KIND_INFORMATION,
//                    RELATED_FILE_SIZE_LIMIT_INFORMATION,
//                    new String[]{String.valueOf(relatedFileMaxSize)});
//            endFlg = false;
//
//            // ダイアログを表示します。
//            dialog.showDialog();
//            return;
//        }
//        // CWK2-0310 SI4 修正終了
//
//        // ファイルリスト再構築
//        String[] aryFileList = new String[addFileList.size()];
//        String[] aryFileSet = new String[addFileSet.size()];
//        for (int i = 0; i < addFileList.size(); i++) {
//            SComRelatedFileInfoBO wkMap = (SComRelatedFileInfoBO) addFileList.get(i);
//            aryFileList[i] = wkMap.getTempFileNm();
//            aryFileSet[i] = (String) addFileSet.get(i);
//        }
//        cp.setTempFileName(aryFileList);
//        cp.setTempFilePath(aryFileSet);
//        if (MHH.isDebug()) {
//            MHH.debug("関連ファイル→呼び元画面（FAX送信orメール送信）:" + cp.toString());
//        }
//
//        // 呼出元画面へ情報を返します。
//        callBack.relatedFileCallBack(cp);
//
//        // 画面消去
//        closeActionPerformed();
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0310 SI4対応により追加。</p>
     * @param path エラーが発生したファイル
     * @param e 発生した例外
     */
    private void transformError(String path, Exception e) {
      // IV-V1-2-1 削除開始
//        int index = addFileSet.indexOf(path);
//        SComRelatedFileInfoBO wkMap = (SComRelatedFileInfoBO)addFileList.get(index);
//        String sendFilePath = wkMap.getTempFileNm();
//
//        // 引数不正の場合です。
//        // エラーログを出力します。
//        writeErrorLog(e , FILE_READ_ERROR_MESSAGE , new String[]{sendFilePath});
//        // エラーダイアログを表示します。
//        String entryErrMsg = MessageHandlerUtil.getMessage(
//                FILE_READ_ERROR_MESSAGE, new String[]{sendFilePath});
//        if (!this.isVisible()) {
//            this.setVisible(true);
//        }
//        // ダイアログを生成します。
//        SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
//        dialog = BaseDialog.createDialog(this, this.getTitle(),
//                sdf.format(new Date()), DialogConstants.BUTTON_KIND_OK,
//                DialogConstants.MESSAGE_KIND_WARNING, FILE_READ_ERROR_MESSAGE, entryErrMsg);
//        endFlg = false;
//
//        // ダイアログを表示します。
//        dialog.showDialog();
//        return;
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] テーブルを返します。</p>
     * <p>[詳 細] カラムヘッダの設定まで行ってください。</p>
     * <p>[備 考] 特にありません。</p>
     * @return テーブル
     */
    private BaseTable getTable() {

        // IV-V1-2-1 削除開始
//        if (table == null) {
//            table = new BaseTable();
//            createTableHeader();
//            table.setEnabled(true);
//            table.setBounds(20, 160, 710, 240);
//        }
//
//        table.repaint();
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return table;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] テーブルヘッダ情報を設定します。</p>
     * <p>[詳 細] カラムヘッダの設定まで行ってください。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void createTableHeader() {
      // IV-V1-2-1 削除開始
//        table.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());
//
//        // ヘッダ行(複数行のヘッダをグループ化するためにBaseTableRowGroupを用いる)
//        BaseTableRowGroup columnHeader = new BaseTableRowGroup(TABLE_COLUMN_SIZE);
//
//        // ボーダーサイド。
//        int cellBorderSide;
//
//        // セルスタイル
//        BaseCellStyle cellStyle;
//
//        // データ行
//        BaseTableRow tablerow;
//
//        // カラム数を指定して、行のインスタンスを作成
//        tablerow = new BaseTableRow(TABLE_COLUMN_SIZE);
//
//        for (int j = 0; j < TABLE_COLUMN_SIZE; j++) {
//            tablerow.setHeight(TABLE_DATA_ROW_HEIGHT);
//
//            // データをセット
//            tablerow.setValueAt(TABLE_COLUMN_HEDAER[j], j);
//
//            // セルスタイルを作成し以下設定する。
//            cellStyle = new BaseCellStyle();
//
//            // カラムのボーダー設定変数
//            cellBorderSide = 0;
//
//            // 左右のボーダー有り。
//            cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_RIGHT | JCTableEnum.BORDERSIDE_LEFT;
//
//            // 上下のボーダー有り。
//            cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_TOP
//                    | JCTableEnum.BORDERSIDE_BOTTOM;
//
//            // カラムヘッダセルのボーダーサイド設定
//            cellStyle.setCellBorderSides(cellBorderSide);
//
//            // セルの編集不可に設定。
//            cellStyle.setEditable(false);
//
//            // タイトルの位置を中央に設定。
//            cellStyle.setHorizontalAlignment(JCTableEnum.CENTER);
//            cellStyle.setVerticalAlignment(JCTableEnum.CENTER);
//
//            // スタイルをセット
//            tablerow.setCellStyleAt(cellStyle, j);
//        }
//
//        // 作成した行をヘッダーに設定
//        columnHeader.addTableRow(tablerow);
//
//        // カラムの幅を作成。
//        int[] columnWidth = {70, 620};
//
//        // テーブルにヘッダを追加。
//        table.setColumnHeader(columnHeader, columnWidth);
//        table.setSelectionPolicy(JCTableEnum.SELECT_NONE);
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] テーブル詳細データを設定します。</p>
     * <p>[詳 細] 詳細データの設定を行ってください。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void createTableData() {
      // IV-V1-2-1 削除開始
//        List dataList = new ArrayList();
//
//        if (addFileList != null && addFileList.size() > 0) {
//            dataList.addAll(addFileList);
//        }
//
//        table.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());
//
//        // ボーダーサイド。
//        int cellBorderSide;
//
//        // セルスタイル
//        BaseCellStyle cellStyle;
//
//        // データ行
//        BaseTableRow tablerow;
//
//        // テーブルデータ行をクリアする
//        table.removeAllData();
//        // チェックボックスリストを初期化します。
//        checkBoxList.clear();
//        if (dataList == null || dataList.size() == 0) {
//            return;
//        }
//
//        for (int i = 0; i < dataList.size(); i++) {
//            final SComRelatedFileInfoBO rowdata = (SComRelatedFileInfoBO) dataList.get(i);
//            String fileNm = rowdata.getTempFileNm();
//
//            // カラム数を指定して、行のインスタンスを作成
//            tablerow = new BaseTableRow(TABLE_COLUMN_SIZE);
//            tablerow.setHeight(TABLE_DATA_ROW_HEIGHT);
//
//            //チェックボックスを作成
//            final BaseCheckBox checkBox = new BaseCheckBox();
//            // チェックボックスを非選択状態に設定
//            checkBox.setSelected(false);
//            // チェックボックスを透明化に設定
//            checkBox.setOpaque(false);
//
//            // サイズを設定
//            checkBox.setSize(20, 15);
//
//            // チェックボックスにアクションを追加
//            checkBox.addActionListener(new ActionListener() {
//                public void actionPerformed(ActionEvent e) {
//                    //チェック有無判断
//                    if (checkBox.isSelected()) {
//                        //選択の場合
//                        checkCount++;
//                        if (MHH.isDebug()) {
//                            MHH.debug("チェックしたファイル" + rowdata.getTempFileNm());
//                        }
//                    } else {
//                        //非選択の場合
//                        checkCount--;
//                    }
//                    //ボタン制御を行う
//                    buttonController(rowdata, checkBox.isSelected());
//                }
//            });
//            // チェックボックスをリストに格納
//            checkBoxList.add(checkBox);
//
//            // チェックボックスをアイテムに設置
//            tablerow.setValueAt(checkBox, 0);
//
//            // ファイル名称をセットします。
//            if (fileNm != null && fileNm.length() > 0) {
//                tablerow.setValueAt(fileNm, 1);
//            }
//
//            for (int j = 0; j < TABLE_COLUMN_SIZE; j++) {
//                // セルスタイルを作成し以下設定する。
//                cellStyle = new BaseCellStyle();
//
//                // カラムのボーダー設定変数
//                cellBorderSide = 0;
//
//                cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_RIGHT | JCTableEnum.BORDERSIDE_LEFT;
//                if (i == 0) {
//                    cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_BOTTOM;
//                } else {
//                    cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_BOTTOM | JCTableEnum.BORDERSIDE_TOP;
//                }
//
//                // カラムヘッダセルのボーダーサイド設定
//                cellStyle.setCellBorderSides(cellBorderSide);
//
//                // セルの編集不可に設定。
//                if (j == 0) {
//                    cellStyle.setEditable(true);
//                    checkBox.setEnabled(true);
//                } else {
//                    cellStyle.setEditable(false);
//                }
//
//                // 背景色
//                cellStyle.setBackground(Color.GREEN);
//
//                // 前景色(文字色)を黒に設定。
//                cellStyle.setForeground(Color.BLACK);
//
//                // タイトルの位置を中央に設定。
//                cellStyle.setVerticalAlignment(JCTableEnum.CENTER);
//
//                // スタイルをセット
//                tablerow.setCellStyleAt(cellStyle, j);
//            }
//            // テーブルに追加。
//            table.addTableRowGroup(tablerow);
//        }
     // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 選択状態リストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 選択状態
     */
    private boolean[] getSelectedIndex() {
        // IV-V1-2-1 削除開始
//        boolean[] selList = new boolean[checkBoxList.size()];
//        for (int i = 0; i < checkBoxList.size(); i++) {
//            BaseCheckBox checkBox = (BaseCheckBox) checkBoxList.get(i);
//            selList[i] = checkBox.isSelected();
//        }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return selList;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] ボタンの有効・無効の制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowData 行データ
     * @param addOrDelFlg 追加削除フラグ
     */
    private void buttonController(SComRelatedFileInfoBO rowData, boolean addOrDelFlg) {
      // IV-V1-2-1 削除開始
//        // 削除ボタンを不活性にします。
//        button4.setEnabled(false);
//
//        // 削除ボタンの有効・無効の制御
//        if (checkCount > 0) {
//
//            // 削除ボタンが活性化します。
//            button4.setEnabled(button2.isEnabled());
//            if (selFileList == null) {
//                selFileList = new ArrayList();
//            }
//            String newFileId = null;
//            if (rowData.getTaiouTenpRid() > 0) {
//                newFileId = Long.toString(rowData.getTaiouTenpRid());
//            }
//            String newFilePath = rowData.getTempFilePath();
//            if (addOrDelFlg) {
//                // 選択ファイルの設定
//                selFileList.add(rowData);
//            } else {
//                List newSelFileList = new ArrayList();
//                for (int i = 0; i < selFileList.size(); i++) {
//                    SComRelatedFileInfoBO wkMap = (SComRelatedFileInfoBO) selFileList.get(i);
//                    String fileId = null;
//                    if (wkMap.getTaiouTenpRid() > 0) {
//                        fileId = Long.toString(wkMap.getTaiouTenpRid());
//                    }
//                    String filePath = wkMap.getTempFilePath();
//                    if (newFileId != null && !newFileId.equals(fileId)) {
//                        newSelFileList.add(wkMap);
//                    } else if (newFilePath != null
//                            && !newFilePath.equals(filePath)) {
//                        newSelFileList.add(wkMap);
//                    }
//                }
//                selFileList = newSelFileList;
//            }
//        }
     // IV-V1-2-1 削除開始
    }

    /**
     * <p>[概 要] メインパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メインパネル
     */
    private BasePanel getMainPanel() {
        // IV-V1-2-1 削除開始
//        if (mainPanel == null) {
//            mainPanel = new BasePanel();
//            mainPanel.setLayout(null);
//            mainPanel.setSize(720, 465);
//
//            mainPanel.add(getPanel1(), null);
//            mainPanel.add(getPanel2(), null);
//            mainPanel.add(getTable(), null);
//        }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return mainPanel;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] パネル１を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return パネル１
     */
    private BasePanel getPanel1() {
        // IV-V1-2-1 削除開始
//        if (panel1 == null) {
//            panel1 = new BasePanel();
//            panel1.setLayout(null);
//
//            panel1.setBounds(10, 0, 700, 140);
//
//            panel1.add(getLabel1(), null);
//            panel1.add(getText1(), null);
//
//            panel1.add(getLabel2(), null);
//            panel1.add(getText2(), null);
//
//            panel1.add(getLabel3(), null);
//            panel1.add(getText3(), null);
//
//            panel1.add(getLabel4(), null);
//            panel1.add(getText4(), null);
//
//            panel1.add(getLabel5(), null);
//            panel1.add(getText5(), null);
//
//            panel1.add(getLabel6(), null);
//            panel1.add(getText6(), null);
//
//            panel1.add(getLabel7(), null);
//            panel1.add(getText7(), null);
//
//        }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return panel1;
        return null;
        // IV-V1-2-1 変更開始
    }

    /**
     * <p>[概 要] パネル２を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return パネル２
     */
    private BasePanel getPanel2() {
        // IV-V1-2-1 削除開始
//        if (panel2 == null) {
//            panel2 = new BasePanel();
//            panel2.setLayout(null);
//
//            panel2.setBounds(10, 410, 710, 47);
//
//            panel2.add(getButton1a(), null);
//            panel2.add(getButton2(), null);
//            panel2.add(getButton3(), null);
//            panel2.add(getButton4(), null);
//            panel2.add(getButton5(), null);
//
//        }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return panel2;
        return null;
        // IV-V1-2-1 変更開始
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param iconifiedFlag フラグ
     */
    protected RelatedFileCL(boolean iconifiedFlag) {
        super(iconifiedFlag);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public RelatedFileCL() {
        super(true);
        initialize();
    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initialize() {
        // IV-V1-2-1 削除開始
//        // 機能IDを設定
//        setFunctionId(FUNCTION_ID);
//        this.setContentPane(getMainPanel());
//        this.setTitle("関連ファイル");
//
//        // 実行時及び商用環境ではコメント解除(実行時及び商用環境用)
//        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 740, 485));
//        // フォーカストラヴァーサルポリシーを生成
//        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
//
//        // 「登録ボタン」をフォーカスオーダーの最初に設定
//        order.addOrderComponent(button5);
//        order.addOrderComponent(button1a);
//        order.addOrderComponent(button2);
//        order.addOrderComponent(button3);
//        order.addOrderComponent(button4);
//
//        // フォーカストラヴァーサルポリシーをダイアログに設定
//        this.setFocusTraversalPolicy(order);
//        // 確定ボタンを不活性にします。
//        button1a.setEnabled(false);
//        button1a.setVisible(false);
//        // 追加ボタンを不活性にします。
//        button2.setEnabled(false);
//        // 保存ボタンを不活性にします。
//        button3.setEnabled(false);
//        // 削除ボタンを不活性にします。
//        button4.setEnabled(false);
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 画面間パラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParameter 画面間パラメータ
     */
    public void receiveParameter(Object newParameter) {
        // IV-V1-2-1 削除開始
        //receiveParameter(null, newParameter);
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 画面間パラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParentFrame 親画面
     * @param newParameter 画面間パラメータ
     */
    public void receiveParameter(AbstractFrame newParentFrame,
            Object newParameter) {
        // IV-V1-2-1 削除開始
//        //画面間パラメータを格納
//        this.parentFrame = newParentFrame;
//        if (newParentFrame != null
//                && newParentFrame instanceof IRelatedFileCallBack) {
//            this.callBack = (IRelatedFileCallBack) newParentFrame;
//        } else {
//            this.callBack = null;
//        }
//
//        this.cp = (RelatedFileCP) newParameter;
//
//        // 親画面を非活性に変更
//        if (parentFrame != null) {
//            parentFrame.setEnabled(false);
//        }
//
//        addFileList.clear();
//        addFileSet.clear();
//        delFileList.clear();
//        // CWK2-0310 SI4 修正開始
////        delFileSet.clear();
//
//        // 東西OPC識別コードのセット
//        opcKbn = cp.getOpcKbn();
//        // CWK2-0310 SI4 修正終了
//
//        String[] tempFilePath = cp.getTempFilePath();
//        if (tempFilePath != null) {
//            for (int i = 0; i < tempFilePath.length; i++) {
//                SComRelatedFileInfoBO map = new SComRelatedFileInfoBO();
//                map.setAddDelFlg(SComRelatedFileInfoBO.ADD_FLG);
//                map.setTempFilePath(tempFilePath[i]);
//                map.setTempFileNm(cp.getTempFileName()[i]);
//                addFileList.add(map);
//                addFileSet.add(tempFilePath[i]);
//            }
//        }
//
//        // 対応番号
//        text1.setText(cp.getTaiouNo());
//        // エリア
//        text2.setText(cp.getSitenNm());
//        // 県域
//        text3.setText(cp.getEigyoNm());
//        // サービスセンタ
//        text4.setText(cp.getScNm());
//
//        // 設備・号器
//        String setubi = SComFomatter.padding(cp.getTaiouSotNm(),
//                80,
//                " ",
//                true);
//        if (cp.getTaiouSotNm() != null && cp.getSotNm2() != null) {
//            setubi = SComFomatter.padding(cp.getTaiouSotNm() + " "
//                    + cp.getSotNm2(), 80, " ", true);
//        }
//        text7.setText(setubi + " "
//                + SComFomatter.padding(cp.getGoki(), 4, " ", false));
//
//        // ビル名称
//        text5.setText(cp.getBillNm());
//        // フロア
//        text6.setText(cp.getFloorNm());
//
//        // CWK2-0310 SI4 追加開始
//        // XMLファイル、XSLTファイルが存在する場合、XMLファイルを保存します。
//        String[] xml = cp.getTempFilePath();
////        if (xml != null && xml[0] != null && cp.getXsltFile() != null) {
////            xmlFile = xml[0];
////        }
//        if (cp.getXsltFile() != null) {
//            xmlFile = xml[0];
//        }
//
//        getInitData();
//        // CWK2-0310 SI4 追加終了
//
//        // 確定ボタンを活性にします。
//        button1a.setEnabled(true);
//        button1a.setVisible(true);
//        // 追加ボタンを活性にします。
//        button2.setEnabled(true);
//
//        showInitData();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 初期データ表示を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void showInitData() {
        // IV-V1-2-1 削除開始
//        // 削除ボタンを不活性にします。
//        button4.setEnabled(false);
//
//        // 一時変数の初期化
//        checkCount = 0;
//        selFileList = null;
//
//        // テーブルデータを追加します。
//        createTableData();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 選択行数をチェックします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return チェック結果
     */
    public boolean checkSelectedCnt() {
        // IV-V1-2-1 削除開始
//        // 上限値のデフォルト値
//        int limit = DEFAULT_SELECT_UPPER_LIMIT;
//        // 選択数の上限値を取得
//        String str = AdhocConfigMap.get(AdhocConfigMapKeys.SELECT_UPPER_LIMIT_VALUE);
//        if (str != null) {
//            limit = Integer.parseInt(str);
//        }
//        if (MHH.isDebug()) {
//            MHH.debug("選択数 = " + (addFileList.size() + delFileList.size()));
//            MHH.debug("選択数の上限値 = " + limit);
//        }
//        // 追加した行+削除対象行が上限値に達しているかチェックします。
//        if (addFileList.size() + delFileList.size() >= limit) {
//            return false;
//        }
        // IV-V1-2-1 削除終了
        return true;
    }

    /**
     * <p>[概 要] Errorログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e エラーログの出力原因となった例外
     * @param messageId メッセージID
     */
    public void writeErrorLog(Exception e, String messageId) {
        // IV-V1-2-1 削除開始
//        ErrorLogHelper logHelper = new ErrorLogHelper();
//        logHelper.setExecutorName(this.getTitle());
//        logHelper.setMessageId(messageId);
//        logHelper.setException(e);
//        logHelper.writeLog();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] Errorログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e エラーログの出力原因となった例外
     * @param messageId メッセージID
     * @param massage メッセージに埋め込む文字列
     */
    public void writeErrorLog(Exception e, String messageId, String[] massage) {
        // IV-V1-2-1 削除開始
//        ErrorLogHelper logHelper = new ErrorLogHelper();
//        logHelper.setExecutorName(this.getTitle());
//        logHelper.setMessageId(messageId);
//        logHelper.setException(e);
//        logHelper.setMessageValues(massage);
//        logHelper.writeLog();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 初期データの取得をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0310 SI4対応により追加。</p>
     */
    private void getInitData() {
        // IV-V1-2-1 削除開始
//        // リクエストＢＯを作成
//        RelatedFileReqBO reqBO = new RelatedFileReqBO();
//
//        // メッセージIDをセットする
//        reqBO.setMessageId(MESSAGE_ID);
//
//        // 端末東西区分
//        reqBO.setOpcSbtCd(opcKbn);
//
//        // 送信元機能名をセット
//        reqBO.setSenderFunctionName(FUNCTION_ID);
//
//        // 分岐タイプをセット
//        reqBO.setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_1);
//
//        // 初期表示処理を非同期で行うスレッド
//        endFlg = true;
//        SComEventThread thrd = new SComEventThread(this, reqBO, true);
//        thrd.start();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] サーバからのメッセージ受信通知を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0310 SI4対応により追加。</p>
     * @param message メッセージ。
     */
    public void receiveMessage(ICsMessage message) {
      
        // IV-V1-2-1 削除開始
//        if (message != null && message.getMessageId().equals(MESSAGE_ID)) {
//
//            RelatedFileResBO res = (RelatedFileResBO)message;
//            String errCd = res.getProcessResult();
//            if (!ProcessResultConstants.NORMAL.equals(errCd)) {
//                endFlg = true;
//                return;
//            }
//
//            int desType = res.getDesisionType();
//            // 画面の初期表示
//            if (desType == AbstractSupportRequestMsgBO.DESISION_TYPE_P_1) {
//                // 初期化
//                relatedFileMaxSize = res.getRelatedFileMaxSize();
//                showInitData();
//            }
//        }        
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 英数字列を半角文字に変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0310 SI4対応により追加。</p>
     * @param strXml 変換文字列
     * @return 変換結果を返します。
     */
    private String toHalf(String strXml) {
        // IV-V1-2-1 削除開始
//        StringBuffer strBuf = new StringBuffer();
//        char ch;
//        for (int i = 0; i < strXml.length(); i++) {
//            ch = strXml.charAt(i);
//            if (ch >= 'ａ' && ch <= 'ｚ') {
//                ch += 'a' - 'ａ';
//            } else if (ch >= 'Ａ' && ch <= 'Ｚ') {
//                ch += 'A' - 'Ａ';
//            } else if (ch >= '０' && ch <= '９') {
//                ch += '0' - '０';
//            }
//            strBuf.append(ch);
//        }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
        //return strBuf.toString();
        return null;
        // IV-V1-2-1 変更終了
    }
}

/*
 * $Log: RelatedFileCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */