package jp.co.ntt_f.ops.client.support.support.supportbasic.relatedfile;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
// CWK2-0163 SI4 追加開始
import java.util.Iterator;
// CWK2-0163 SI4 追加終了
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.swing.JFileChooser;
// IV-V1-2-1 削除行
//import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JViewport;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;
import javax.swing.border.BevelBorder;
import javax.swing.border.LineBorder;
// IV-V1-2-1 削除開始
//import javax.swing.table.DefaultTableCellRenderer;
//import javax.swing.table.JTableHeader;
// IV-V1-2-1 削除開始
//IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.base.util.GraphicsUtil;

import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
// CWK2-0068SP 追加開始
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
// CWK2-0068SP 追加終了
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
//CWK2-0089 SI3 リソース改善 対応により追加
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
// CWK2-0086FC2 追加行
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseAnswerlessDialog;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
// IV-V1-2-1 削除開始
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCellStyle;
// IV-V1-2-1 削除終了
// IV-V1-2-1 追加開始 
import javax.swing.JCheckBox;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseCellStyle;
// IV-V1-2-1 追加終了
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCheckBox;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
// IV-V1-2-1 削除開始
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
// IV-V1-2-1 削除終了
// IV-V1-2-1 追加開始 
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTable;
// IV-V1-2-1 追加終了
// IV-V1-2-1 削除開始
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableCellInfo;
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRow;
// IV-V1-2-1 削除終了
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRow;
// IV-V1-2-1 削除開始
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRowGroup;
// IV-V1-2-1 削除終了
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTextField;
// IV-V1-2-1 追加開始 
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.MyBevelBorder;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableDataModel;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRelatedCheckBoxRenderer;
import javax.swing.DefaultCellEditor;
// IV-V1-2-1 追加終了
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
// CWK2-0051 PT2 追加行
import jp.co.ntt_f.ops.client.common.transitioncontrol.FrameFactory;
import jp.co.ntt_f.ops.client.support.base.AbstractSupportFrame;
import jp.co.ntt_f.ops.client.support.common.IMessageReceiver;
import jp.co.ntt_f.ops.client.support.common.IParameterReceiver;
import jp.co.ntt_f.ops.client.support.common.SComEventThread;
import jp.co.ntt_f.ops.client.support.common.SComFomatter;
import jp.co.ntt_f.ops.client.support.support.supportbasic.supportinfo.SupportInfoCL;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.support.common.AbstractSupportRequestMsgBO;
import jp.co.ntt_f.ops.message.cs.support.common.SComRelatedFileInfoBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.relatedfile.RelatedFileReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.relatedfile.RelatedFileResBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
// IV-V1-2-1 削除開始
// import com.klg.jclass.table.JCTableEnum;
// IV-V1-2-1 削除終了

/**
 * <p>[概 要] 関連ファイル画面です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/02/16 CWK2-0089 SI3 リソース改善 対応。
 *            2006/03/29 CWK2-0122 SI4 対応。
 *            2006/03/29 CWK2-0124 SI4 対応。
 *            2006/04/17 CWK2-0068 SP  対応。
 *            2006/06/01 CWK2-0148 FC  対応。
 *            2006/06/02 CWK2-0163 SI4 対応。
 *            2006/06/16 CWK2-0123 PT2 対応。
 *            2006/07/10 CWK2-0051 PT2 対応。
 *            2006/08/17 CWK2-0086FC2 対応。
 *            2026/02/20 IV-V1-2-1 対応。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 宋 万発 初版
 * @author 2006/02/16 千葉 哲也 CWK2-0089 SI3 リソース改善対応
 * @author 2006/03/29 武正 貴嗣 CWK2-0122 SI4 対応
 * @author 2006/03/29 武正 貴嗣 CWK2-0124 SI4 対応
 * @author 2006/04/17 中村 哲也 CWK2-0068 SP  対応
 * @author 2006/06/01 山中 泉   CWK2-0148 FC  対応
 * @author 2006/06/02 和泉 龍   CWK2-0163 SI4 関連ファイル上限値対応
 * @author 2006/06/16 和泉 龍   CWK2-0123 PT2 対応
 * @author 2006/07/10 山口 優   CWK2-0051 PT2 二重起動防止対応
 * @author 2006/08/17 西村 正英 CWK2-0086FC2 対応
 * @author 2026/02/20 久保田 萌実 IV-V1-2-1 対応
 */
public class RelatedFileCL
        extends AbstractSupportFrame
        implements IMessageReceiver, IParameterReceiver {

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
     * メッセージIDです。
     */
    private static final String MESSAGE_ID = "BF0401";

    /**
     * 削除確認ダイアログのメッセージＩＤです。
     */
    private static final String FILE_DEL_CONFIRM = "CZ00016";

    // CWK2-0163 SI4 削除開始
//    /**
//     * ファイルサイズエラーメッセージＩＤです。
//     */
//    private static final String FILE_SIZE_ERROR_MESSAGE = "CF15002";
//
//    /**
//     * ファイルサイズ確認メッセージＩＤです。
//     */
//    private static final String FILE_SIZE_CONFIRM_MESSAGE = "CF15003";
    // CWK2-0163 SI4 削除終了

    /**
     * ファイル名の長さエラーのメッセージIDです。
     */
    private static final String FILENAME_LEN_EXCEPTION = "CF15004";

    // CWK2-0163 SI4 削除開始
//    /**
//     * ファイル保存エラーメッセージＩＤです。
//     */
//    private static final String FILE_SAVE_ERROR_MESSAGE = "CZ00112";
    // CWK2-0163 SI4 削除終了

    /**
     * ファイル読み込みエラーのメッセージＩＤです。
     */
    private static final String FILE_READ_ERROR_MESSAGE = "CZ00021";
    // IV-V1-2-1 削除開始
    ///**
    // * ファイル保存確認メッセージＩＤです。
    // */
    //private static final String FILE_SAVE_CONFIRM_MESSAGE = "CZ00126";
    // IV-V1-2-1 削除終了
    /**
     * システム異常エラーのメッセージＩＤです。
     */
    private static final String SYSTEM_ERROR_MESSAGE = "LZ00104";

    // CWK2-0068SP 追加開始
    /**
     * 選択数上限値エラーのメッセージＩＤです。
     */
    private static final String SELECT_UPPER_LIMIT_ERROR = "CF00001";
    // CWK2-0068SP 追加終了

    // CWK2-0163 SI4 修正開始
    /**
     * 関連ファイル上限サイズ超えのメッセージＩＤです。
     */
    private static final String RELATED_FILE_SIZE_LIMIT_INFORMATION = "CF15002";

    // CWK2-0123 PT2 修正開始
    /**
     * 関連ファイル保存失敗時のメッセージIDです。
     */
    private static final String FILE_SAVE_ERROR_MESSAGE = "CF15008";

    /**
     * 追加ファイルのサイズが0の場合のメッセージＩＤです。
     */
    private static final String ADD_FILE_SIZE_ZERO_INFORMATION = "CF15009";
    // CWK2-0123 PT2 修正終了

//    /**
//     * 添付ファイルの最大バイト数です。(100MB);
//     */
//    private static final int MAX_FILE_LEN = 100000000;
    // CWK2-0163 SI4 修正終了

    // CWK2-0068SP 追加開始
    /**
     * 選択できる上限値のデフォルト値です。
     */
    private static final int DEFAULT_SELECT_UPPER_LIMIT = 500;
    // CWK2-0068SP 追加終了

    // CWK2-0163 SI4 削除開始
//    /**
//     * 添付ファイルの最大バイト数表示です。(１００Ｍ);
//     */
//    private static final String MAX_FILE_LEN_TEXT = "１００Ｍ";
    // CWK2-0163 SI4 削除終了

    /**
     * テーブルカラムヘッダ名称です。
     */
    private static final String[] TABLE_COLUMN_HEDAER = {"選択", "ファイル名"};

    /**
     * テーブルカラムヘッダの数です。
     */
    private static final int TABLE_COLUMN_SIZE = 2;

    // CWK2-0163 SI4 削除開始
//    /**
//     * 表示可能最大行数です。
//     */
//    private static final int MAX_TABLE_ROW = 100;
    // CWK2-0163 SI4 削除終了

    /**
     * データ行のHEIGHTです。
     */
    private static final int TABLE_DATA_ROW_HEIGHT = 21;

    // CWK2-0163 SI4 削除開始
//    /**
//     * データ追加時の改行数です。
//     */
//    private static final int INCREMENT_GAP = 1;
    // CWK2-0163 SI4 削除終了

    /**
     * 添付ファイル名の最大バイト数です。（100バイト)
     */
    private static final int MAX_FILE_NAME_LEN = 100;

    /**
     * ダウンロードファイルです。
     */
    private SComRelatedFileInfoBO downLoadFile = null;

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

    /**
     * 削除ファイル名です。
     */
    private List delFileSet = new ArrayList();

    /**
     * 登録済みファイルリストです。
     */
    private List serverFileList = new ArrayList();

    /**
     * 登録済みファイル名をです。
     */
    private List serverFileSet = new ArrayList();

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
     * 実行ボタンです。
     */
    private BaseButton button1 = null;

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
     * 関連ファイルリクエストBOです。
     */
    private RelatedFileReqBO reqBO;

    /**
     * 関連ファイルレスポンスBOです。
     */
    private RelatedFileResBO resBO;

    /**
     * ダイアログです。
     */
    private BaseDialog dialog;

    // CWK2-0163 SI4 削除開始
//    /**
//     * ダイアログ回答です。
//     */
//    private int dialogAnswer;
    // CWK2-0163 SI4 削除終了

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
     * ダイアログの操作種別（保存ファイル確認）です。
     */
    private static final int DIALOG_KIND_SAVE_CONFIRM = 3;

    /**
     * 終了フラグです。
     */
    private boolean endFlg = false;

    /**
     * 東西端末区分です。
     */
    private int opcKbn;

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
     * 保存ファイル名セットです。
     */
    private Set saveFileSet = new HashSet();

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
     * ピリオド（ファイル拡張子）です。
     */
    private static final String PERIOD = ".";

    /**
     * 右括弧です。
     */
    private static final String OPENED_ARC = "(";

    /**
     * 左括弧です。
     */
    private static final String CLOSED_ARC = ")";

    // CWK2-0124SI4 修正開始
    /**
     * チェックボックス格納リストです。
     */
    private List checkBoxList = new ArrayList();
    // CWK2-0124SI4 修正終了

    // CWK2-0163 SI4 追加開始
    /**
     * 関連ファイルの上限値です。
     */
    private int relatedFileMaxSize;

    /**
     * KByteからByteへ変換するための定数です。
     */
    private static final long TO_BYTE_UNIT = 1000L;
    // CWK2-0163 SI4 追加終了

    // IV-V1-2-1 追加開始
    /**
     * 中央揃えの定数です。
     */
    private static final int CENTER = 0;
    /**
    * スクロールペインです。
    */
    private JScrollPane sPane;
    
    /**
     * ヘッダ部分テーブルです。
     */
    private BaseTable tableheader;
    // IV-V1-2-1 追加終了
    
    /**
     * <p>[概 要] ダイアログのボタン押下結果を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param answer ボタン押下結果
     */
    public void receiveDialogAnswer(int answer) {
        // CWK2-0163 SI4 削除行
//        dialogAnswer = answer;
        if (dialogKind != 0) {
            if (dialogKind == DIALOG_KIND_DEL && answer == DialogConstants.YES_OPTION) {
                // ファイルの削除を行います。
                doDelFiles();
            } else if (dialogKind == DIALOG_KIND_ADD_CONFIRM && answer == DialogConstants.YES_OPTION) {
                doAddFile();
            } else if (dialogKind == DIALOG_KIND_SAVE_CONFIRM && answer == DialogConstants.YES_OPTION) {
                doSaveFile();
            }
        } else {
            if ((answer == DialogConstants.YES_OPTION || answer == DialogConstants.OK_OPTION)
                    && endFlg) {
                //画面を閉じます。
                closeActionPerformed();
            }
        }
        dialogKind = 0;
        endFlg = false;
    }

    /**
     * <p>[概 要] 画面終了時に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void closeActionPerformed() {
        // 親画面活性化
        if (parentFrame != null) {
            parentFrame.setEnabled(true);
            if (!statusFlg) {
                if (parentFrame instanceof SupportInfoCL) {
                    ((SupportInfoCL) parentFrame).doRefreshAction();
                }
            }
        }
        // フレームを破棄
        dispose();
        // CWK2-0051 PT2 追加開始
        // 画面を閉じたことを通知する
        FrameFactory.close(this);
        // CWK2-0051 PT2 追加終了
    }

    /**
     * <p>[概 要] 対応番号ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応番号ラベル
     */
    private BaseLabel getLabel1() {
        if (label1 == null) {
            label1 = new BaseLabel();
            label1.setBounds(10, 10, 65, 25);
            label1.setText("対応番号：");
        }
        return label1;
    }

    /**
     * <p>[概 要] 対応番号テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応番号テキストフィールド
     */
    private BaseTextField getText1() {
        if (text1 == null) {
            text1 = new BaseTextField();
            text1.setBounds(85, 10, 80, 25);
            text1.setEditable(false);
            text1.setLimitLen(11, false);
        }
        return text1;

    }

    /**
     * <p>[概 要] エリアラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エリアラベル
     */
    private BaseLabel getLabel2() {
        if (label2 == null) {
            label2 = new BaseLabel();
            label2.setBounds(10, 45, 65, 25);
            label2.setText("エリア：");
        }
        return label2;
    }

    /**
     * <p>[概 要] エリアテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エリアテキストフィールド
     */
    private BaseTextField getText2() {
        if (text2 == null) {
            text2 = new BaseTextField();
            text2.setBounds(85, 45, 70, 25);
            text2.setEditable(false);
            text2.setLimitLen(10, false);
        }
        return text2;
    }

    /**
     * <p>[概 要] 県域ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域ラベル
     */
    private BaseLabel getLabel3() {
        if (label3 == null) {
            label3 = new BaseLabel();
            label3.setBounds(165, 45, 45, 25);
            label3.setText("県域:");
        }
        return label3;
    }

    /**
     * <p>[概 要] 県域テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域テキストフィールド
     */
    private BaseTextField getText3() {
        if (text3 == null) {
            text3 = new BaseTextField();
            text3.setBounds(215, 45, 80, 25);
            text3.setEditable(false);
            text3.setLimitLen(10, false);
        }
        return text3;
    }

    /**
     * <p>[概 要] サービスセンタラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタラベル
     */
    private BaseLabel getLabel4() {
        if (label4 == null) {
            label4 = new BaseLabel();
            label4.setBounds(310, 45, 100, 25);
            label4.setText("サービスセンタ:");
        }
        return label4;
    }

    /**
     * <p>[概 要] サービスセンタテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタテキストフィールド
     */
    private BaseTextField getText4() {
        if (text4 == null) {
            text4 = new BaseTextField();
            text4.setBounds(415, 45, 140, 25);
            text4.setEditable(false);
            text4.setLimitLen(20, false);
        }
        return text4;
    }

    /**
     * <p>[概 要] ビルラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルラベル
     */
    private BaseLabel getLabel5() {
        if (label5 == null) {
            label5 = new BaseLabel();
            label5.setBounds(10, 80, 45, 25);
            label5.setText("ビル:");
        }
        return label5;
    }

    /**
     * <p>[概 要] ビルテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルテキストフィールド
     */
    private BaseTextField getText5() {
        if (text5 == null) {
            text5 = new BaseTextField();
            // CWK2-0148 FC 修正開始
//            text5.setBounds(85, 80, 184, 25);
            text5.setBounds(85, 80, 252, 25);
            // CWK2-0148 FC 修正終了
            text5.setEditable(false);
            // CWK2-0148 FC 修正開始
//            text5.setLimitLen(26, false);
            text5.setLimitLen(40, false);
            // CWK2-0148 FC 修正終了
        }
        return text5;
    }

    /**
     * <p>[概 要] フロアラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フロアラベル
     */
    private BaseLabel getLabel6() {
        if (label6 == null) {
            label6 = new BaseLabel();
            label6.setBounds(355, 80, 55, 25);
            label6.setText("フロア:");
        }
        return label6;
    }

    /**
     * <p>[概 要] フロアテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フロアテキストフィールド
     */
    private BaseTextField getText6() {
        if (text6 == null) {
            text6 = new BaseTextField();
            text6.setBounds(415, 80, 250, 25);
            text6.setEditable(false);
            // CWK2-0148 FC 修正開始
//            text6.setLimitLen(10, false);
            text6.setLimitLen(40, false);
            // CWK2-0148 FC 修正終了
        }
        return text6;
    }

    /**
     * <p>[概 要] 設備・号器ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備・号器ラベル
     */
    private BaseLabel getLabel7() {
        if (label7 == null) {
            label7 = new BaseLabel();
            label7.setBounds(10, 115, 80, 25);
            label7.setText("設備・号器:");
        }
        return label7;
    }

    /**
     * <p>[概 要] 設備・号器テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備・号器テキストフィールド
     */
    private BaseTextField getText7() {
        if (text7 == null) {
            text7 = new BaseTextField();
            // CWK2-0148 FC 修正開始
//            text7.setBounds(85, 115, 525, 25);
            text7.setBounds(85, 115, 522, 25);
            // CWK2-0148 FC 修正終了
            text7.setEditable(false);
            text7.setLimitLen(85, false);
        }
        return text7;
    }

    /**
     * <p>[概 要] 実行ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseButton 実行ボタン
     */
    private BaseButton getButton1() {
        if (button1 == null) {
            button1 = new BaseButton();
            button1.setLocation(5, 10);
            button1.setText("実行");
            button1.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // 激甚フラグチェック
                    if (isGekijin(opcKbn)) {
                        return;
                    }
                    executeBtnActnPerformed(e);
                }
            });
        }
        return button1;
    }

    /**
     * <p>[概 要] 確定ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseButton 確定ボタン
     */
    private BaseButton getButton1a() {
        if (button1a == null) {
            button1a = new BaseButton();
            button1a.setLocation(5, 10);
            button1a.setText("確定");
            button1a.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    okBtnActnPerformed(e);
                }
            });
        }
        return button1a;
    }

    /**
     * <p>[概 要] 追加ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseButton 追加ボタン
     */
    private BaseButton getButton2() {
        if (button2 == null) {
            button2 = new BaseButton();
            button2.setLocation(165, 10);
            button2.setText("追加");
            button2.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    addFileBtnActnPerformed(e);
                }
            });
        }
        return button2;
    }

    /**
     * <p>[概 要] 保存ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseButton 保存ボタン
     */
    private BaseButton getButton3() {
        if (button3 == null) {
            button3 = new BaseButton();
            button3.setLocation(285, 10);
            button3.setText("保存");
            button3.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    saveFileBtnActnPerformed(e);
                }
            });
        }
        return button3;
    }

    /**
     * <p>[概 要] 削除ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseButton 削除ボタン
     */
    private BaseButton getButton4() {
        if (button4 == null) {
            button4 = new BaseButton();
            button4.setLocation(405, 10);
            button4.setText("削除");
            button4.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    delFileBtnActnPerformed(e);
                }
            });
        }
        return button4;
    }

    /**
     * <p>[概 要] 閉じるボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseButton 閉じるボタン
     */
    private BaseButton getButton5() {
        if (button5 == null) {
            button5 = new BaseButton();
            button5.setLocation(600, 10);
            button5.setText("閉じる");
            button5.addActionListener(new CloseButtonActionAdapter(this));

        }
        return button5;
    }

    /**
     * <p>[概 要] ファイル追加ボタン押下時の処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    protected void addFileBtnActnPerformed(ActionEvent e) {
        int result = 0;
        strFileName = null;
        strFilePath = null;

        // CWK2-0068SP 追加開始
        // 上限値のデフォルト値
        int limit = DEFAULT_SELECT_UPPER_LIMIT;
        // 選択数の上限値を取得
        String str = AdhocConfigMap.get(AdhocConfigMapKeys.SELECT_UPPER_LIMIT_VALUE);
        if (str != null) {
            limit = Integer.parseInt(str);
        }
        if (MHH.isDebug()) {
            MHH.debug("選択数 = " + (addFileList.size() + delFileList.size()));
            MHH.debug("選択数の上限値 = " + limit);
        }
        // 追加した行+削除対象行が上限値に達しているかチェックします。
        if (addFileList.size() + delFileList.size() >= limit) {
            // 上限値エラーダイアログを表示します。
            showLimitErrorDialog();
            return;
        }
        // CWK2-0068SP 追加終了

        JFileChooser fileChooser = new JFileChooser();
        try {
            // WindowsLook&Feel
            UIManager.setLookAndFeel("com.sun.java.swing.plaf.windows.WindowsLookAndFeel");

            SwingUtilities.updateComponentTreeUI(fileChooser);
            // 複数選択不可にします。
            fileChooser.setMultiSelectionEnabled(false);

            result = fileChooser.showOpenDialog(RelatedFileCL.this);

            if (result == JFileChooser.APPROVE_OPTION) {
                // ファイル名を取得します。
                strFileName = fileChooser.getSelectedFile().getName();
                //選択したファイル名を取得します。
                strFilePath = fileChooser.getSelectedFile().getAbsolutePath();
            }
            if (strFileName == null || strFilePath == null) {
                return;
            }
            // CWK2-0123 PT2 追加開始
            long fileSize = new File(strFilePath).length();
            if (MHH.isDebug()) {
                MHH.debug("fileSize : " + fileSize + " byte");
            }

            // ファイルサイズが0の場合、ダイアログを表示し処理を終了する。
            if (fileSize == 0) {
                SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
                dialog = BaseDialog.createDialog(this,
                        this.getTitle(),
                        sdf.format(new Date()),
                        DialogConstants.BUTTON_KIND_OK,
                        DialogConstants.MESSAGE_KIND_INFORMATION,
                        ADD_FILE_SIZE_ZERO_INFORMATION);
                endFlg = false;

                // ダイアログを表示します。
                dialog.showDialog();
                return;
            }
            // CWK2-0123 PT2 追加終了

            if (strFileName.getBytes().length > MAX_FILE_NAME_LEN) {
                // ダイアログを生成
                dialog = BaseDialog.createDialog(this,
                        FUNCTION_NAME,
                        null,
                        DialogConstants.BUTTON_KIND_OK,
                        DialogConstants.MESSAGE_KIND_ERROR,
                        FILENAME_LEN_EXCEPTION);
                // ダイアログを表示
                dialog.showDialog();
                return;
            }
            // CWK2-0163 SI4 修正開始
//            if (fileChooser.getSelectedFile().length() > MAX_FILE_LEN) {
//                // ダイアログを生成
//                dialog = BaseDialog.createDialog(this,
//                        FUNCTION_NAME,
//                        null,
//                        DialogConstants.BUTTON_KIND_YESNO,
//                        DialogConstants.MESSAGE_KIND_QUESTION,
//                        FILE_SIZE_CONFIRM_MESSAGE,
//                        new String[]{MAX_FILE_LEN_TEXT, strFileName});
//                // ダイアログを表示
//                dialogKind = DIALOG_KIND_ADD_CONFIRM;
//                dialog.showDialog();
//                return;
//            } else {
//                doAddFile();
//            }
            doAddFile();
            // CWK2-0163 SI4 修正終了
        } catch (ClassNotFoundException ex) {
            // エラーログを出力します。
            writeErrorLog(ex, SYSTEM_ERROR_MESSAGE);
        } catch (InstantiationException ex) {
            // エラーログを出力します。
            writeErrorLog(ex, SYSTEM_ERROR_MESSAGE);
        } catch (IllegalAccessException ex) {
            // エラーログを出力します。
            writeErrorLog(ex, SYSTEM_ERROR_MESSAGE);
        } catch (UnsupportedLookAndFeelException ex) {
            // エラーログを出力します。
            writeErrorLog(ex, SYSTEM_ERROR_MESSAGE);
        }
    }

    /**
     * <p>[概 要] ファイル追加して、画面の再表示を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void doAddFile() {
        SComRelatedFileInfoBO upLoadFile = new SComRelatedFileInfoBO();

        String shortFileNm = "";
        // CWK2-0124SI4 修正開始
//        int seqNum = 0;
        int seqNum = -1;
        // CWK2-0124SI4 修正終了

        // メール送信画面の添付ボタンから遷移してきた場合
        if (RelatedFileCP.FUNCMODE_CHOOSE.equals(cp.getFuncMode())) {

            boolean matchFlg = false;

            // サーバからの追加ファイルリスト内のファイルと同一ファイル名が存在するか確認します。
            if (serverFileList != null) {
                for (int i = 0; i < serverFileList.size(); i++) {
                    if (serverFileList.get(i) instanceof SComRelatedFileInfoBO) {

                        // 現在画面に表示されているファイル名を抽出します。
                        SComRelatedFileInfoBO tempSrvFile = (SComRelatedFileInfoBO) serverFileList.get(i);
                        String listFilePath = tempSrvFile.getTempFilePath();

                        // ファイル名（絶対パス）を比較して同じ場合は画面に追加しません。
                        if (!matchFlg) {
                            matchFlg = compareFile(listFilePath, strFilePath);
                        }

                        if (MHH.isDebug()) {
                            MHH.debug("サーバlistFilePath:" + listFilePath);
                            MHH.debug("サーバstrFilePath:" + strFilePath);
                        }
                    }
                }
            }
            // 画面での追加ファイルリスト内のファイルと同一ファイル名が存在するか確認します。
            if (addFileList != null) {
                for (int i = 0; i < addFileList.size(); i++) {
                    if (addFileList.get(i) instanceof SComRelatedFileInfoBO) {
                        // 現在画面に表示されているファイル名を抽出します。
                        SComRelatedFileInfoBO tempLoadFile = (SComRelatedFileInfoBO) addFileList.get(i);
                        String listFilePath = tempLoadFile.getTempFilePath();

                        // ファイル名（絶対パス）を比較して同じ場合は画面に追加しません。
                        if (!matchFlg) {
                            matchFlg = compareFile(listFilePath, strFilePath);
                        }
                        if (MHH.isDebug()) {
                            MHH.debug("画面listFilePath:" + listFilePath);
                            MHH.debug("画面strFilePath:" + strFilePath);
                        }
                    }
                }
            }

            // カッコ内の数値に１足して、新しいファイル名とします。
            if (!matchFlg) {
                upLoadFile.setAddDelFlg(SComRelatedFileInfoBO.ADD_FLG);
                upLoadFile.setTempFileNm(strFileName);
                upLoadFile.setTempFilePath(strFilePath);

                addFileList.add(upLoadFile);
                addFileSet.add(strFilePath);
            }

        } else {
            // サーバからの追加ファイルリスト内のファイルと同一ファイル名が存在するか確認します。
            if (serverFileList != null) {
                for (int i = 0; i < serverFileList.size(); i++) {
                    if (serverFileList.get(i) instanceof SComRelatedFileInfoBO) {

                        // 現在画面に表示されているファイル名を抽出します。
                        SComRelatedFileInfoBO tempSrvFile = (SComRelatedFileInfoBO) serverFileList.get(i);
                        String listFileNm = tempSrvFile.getTempFileNm();

                        // 拡張子を外したファイル名を取得します。
                        shortFileNm = getShortFileNm(strFileName);

                        // ファイル名の比較をして、採番を取得します。
                        // CWK2-0124SI4 修正開始
//                        seqNum = getSeqNum(listFileNm, shortFileNm, seqNum);
                        seqNum = getSeqNum(listFileNm, strFileName, seqNum);
                        // CWK2-0124SI4 修正終了
                    }
                }
            }

            // 画面での追加ファイルリスト内のファイルと同一ファイル名が存在するか確認します。
            if (addFileList != null) {
                for (int i = 0; i < addFileList.size(); i++) {
                    if (addFileList.get(i) instanceof SComRelatedFileInfoBO) {

                        // 現在画面に表示されているファイル名を抽出します。
                        SComRelatedFileInfoBO tempLoadFile = (SComRelatedFileInfoBO) addFileList.get(i);
                        String listFileNm = tempLoadFile.getTempFileNm();

                        // 拡張子を外したファイル名を取得します。
                        shortFileNm = getShortFileNm(strFileName);

                        // ファイル名の比較をして、採番を取得します。
                        // CWK2-0124SI4 修正開始
//                        seqNum = getSeqNum(listFileNm, shortFileNm, seqNum);
                        seqNum = getSeqNum(listFileNm, strFileName, seqNum);
                        // CWK2-0124SI4 修正終了
                    }
                }
            }
            // カッコ内の数値に１足して、新しいファイル名とします。
            // CWK2-0124SI4 修正開始
//            if (seqNum != 0) {
//                strFileName = shortFileNm + OPENED_ARC + seqNum + CLOSED_ARC + strFileName.substring(shortFileNm.length());
//            }
            if (seqNum != -1) {
                if (strFileName.indexOf(PERIOD) > -1) {
                    strFileName = shortFileNm + OPENED_ARC + (seqNum + 1) + CLOSED_ARC
                        + strFileName.substring(shortFileNm.length());
                } else {
                    strFileName = shortFileNm + OPENED_ARC + (seqNum + 1) + CLOSED_ARC;
                }
            }
            if (strFileName.getBytes().length > MAX_FILE_NAME_LEN) {
                // ダイアログを生成
                dialog = BaseDialog.createDialog(this,
                        FUNCTION_NAME,
                        null,
                        DialogConstants.BUTTON_KIND_OK,
                        DialogConstants.MESSAGE_KIND_ERROR,
                        FILENAME_LEN_EXCEPTION);
                // ダイアログを表示
                dialog.showDialog();
                return;
            }
            // CWK2-0124SI4 修正終了

            upLoadFile.setAddDelFlg(SComRelatedFileInfoBO.ADD_FLG);
            upLoadFile.setTempFileNm(strFileName);
            upLoadFile.setTempFilePath(strFilePath);

            addFileList.add(upLoadFile);
            addFileSet.add(strFilePath);

        }
        if (MHH.isDebug()) {
            MHH.debug("strFileName:" + strFileName);
            MHH.debug("strFilePath:" + strFilePath);
        }

        showInitData();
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

        if (listFilePath.equals(strFilePath)) {
            return true;
        }
        return false;
    }

    // CWK2-0068SP 追加開始
    /**
     * <p>[概 要] 上限値チェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return チェック結果
     */
    private boolean checkUpperLimitValue() {

        int selection1 = 0;
        int selection2 = 0;
        int selection3 = 0;
        int chkCount = 0;
        int totalSelection = 0;
        boolean[] idx = getSelectedIndex();
        // チェック選択行数をカウント
        for (int i = 0; i < idx.length - addFileList.size(); i++) {
            if (idx[i]) {
                SComRelatedFileInfoBO file =
                    (SComRelatedFileInfoBO) serverFileList.get(i);
                // 登録済みの行及び既に削除行で無い行のみ対象とします。
                if (file.getAddDelFlg() == null
                        && !SComRelatedFileInfoBO.DEL_FLG.equals(file.getAddDelFlg())) {
                    selection1++;
                }
            }
        }
        // 削除済み行をカウント
        selection2 = delFileList.size();
        // 追加済み行をカウント
        for (int i = idx.length - addFileList.size(); i < idx.length; i++) {
            if (idx[i]) {
                // 追加行の内、チェックされている行をカウントします。
                chkCount++;
            }
        }
        // チェックされている行を省いた行数を追加行とします。
        selection3 = addFileList.size() - chkCount;

        // 全対象行
        totalSelection = selection1 + selection2 + selection3;
        if (MHH.isDebug()) {
            MHH.debug("選択数 = " + totalSelection);
        }

        // 上限値のデフォルト値
        int limit = DEFAULT_SELECT_UPPER_LIMIT;
        // 選択数の上限値を取得
        String str = AdhocConfigMap.get(AdhocConfigMapKeys.SELECT_UPPER_LIMIT_VALUE);
        if (str != null) {
            limit = Integer.parseInt(str);
        }

        if (MHH.isDebug()) {
            MHH.debug("選択数の上限値 = " + limit);
        }

        // 選択数が上限値を超えた場合
        if ((selection1 != 0 || selection2 != 0) && totalSelection > limit) {
            return false;
        }
        return true;
    }

    /**
     * <p>[概 要] 上限値エラーダイアログの表示を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void showLimitErrorDialog() {

        SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");

        // 選択数の上限値を取得
        String limit = AdhocConfigMap.get(AdhocConfigMapKeys.SELECT_UPPER_LIMIT_VALUE);
        if (limit == null) {
            limit = String.valueOf(DEFAULT_SELECT_UPPER_LIMIT);
        }

        BaseDialog errorDialog = BaseDialog.createDialog(this,
                this.getTitle(),
                sdf.format(new Date()),
                DialogConstants.BUTTON_KIND_OK,
                DialogConstants.MESSAGE_KIND_ERROR,
                SELECT_UPPER_LIMIT_ERROR,
                new String[]{limit});

        errorDialog.showDialog();
    }
    // CWK2-0068SP 追加終了

    /**
     * <p>[概 要] ファイル名を編集して、拡張子を外します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param fileNm 追加ファイル名
     * @return 拡張子を外したファイル名
     */
    private String getShortFileNm(String fileNm) {

        // ファイル名で最も左にあるピリオド
        int periodPoint = fileNm.indexOf(PERIOD);

        // CWK2-0124SI4 修正開始
        // 編集したファイル名
//        String shortFileNm = fileNm.substring(0, periodPoint);
        String shortFileNm = fileNm;

        // 拡張子つきのファイル名の場合
        if (periodPoint > -1) {
             shortFileNm = fileNm.substring(0, periodPoint);
        }

        if (MHH.isDebug()) {
            MHH.debug("拡張子を外した追加ファイル名:" + shortFileNm);
        }
        // CWK2-0124SI4 修正終了

        return shortFileNm;
    }

    /**
     * <p>[概 要] ファイル名を比較して、付与番号を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param listFileNm 画面にあるファイル名
     * @param shortFileNm 追加ファイル名
     * @param seqNum 付与番号
     * @return 付与番号
     */
    private int getSeqNum(String listFileNm, String shortFileNm, int seqNum) {

        int wkNum = 0;                  // 画面にあるファイル名の付与番号
        boolean matchFlg = false;      // 一致するファイルが存在するか判定するフラグ

        // CWK2-0124SI4 修正開始
//        // ファイル名が一致している場合
//        if (listFileNm.length() >= shortFileNm.length()
//                && listFileNm.substring(0, shortFileNm.length()).equals(shortFileNm)) {
//
//            // 画面にあるファイル名が既に採番されている場合
//            // ファイル名(N)の括弧部が存在するかチェックし、存在する場合に付与番号Nを取得する。
//            if (listFileNm.indexOf(PERIOD) == (shortFileNm.length() + 3)
//                    && listFileNm.substring(shortFileNm.length(), shortFileNm.length() + 1).equals(OPENED_ARC)
//                    && listFileNm.substring(shortFileNm.length() + 2, shortFileNm.length() + 3).equals(CLOSED_ARC)) {
//
//                // Ｎの文字列が数値の場合、採番を設定する。
//                if (isNumeric(listFileNm.substring(shortFileNm.length() + 1, shortFileNm.length() + 2))) {
//                    wkNum = Integer.parseInt(listFileNm.substring(shortFileNm.length() + 1, shortFileNm.length() + 2));
//                }
//
//                if (MHH.isDebug()) {
//                    MHH.debug("seqNum:" + seqNum);
//                    MHH.debug("wkNum:" + wkNum);
//                }
//            }
//            matchFlg = true;
//        }
        boolean arcFlg = false;         // 括弧つきのファイル名かを判定するフラグ

        // ファイル名で最も左にあるピリオド
        int periodPoint = listFileNm.indexOf(PERIOD);
        String workFileNm = listFileNm;

        // ファイルの添え字が存在しているかを判定します。
        int closedArcIndex = listFileNm.lastIndexOf(CLOSED_ARC);
        int openedArcIndex = listFileNm.lastIndexOf(OPENED_ARC);

        // ファイル名に細工をせず、そのまま比較します。
        if (listFileNm.equals(shortFileNm)) {
            matchFlg = true;
        } else {
            // 拡張子つきのファイル名の場合
            if (periodPoint > -1) {

                // 拡張子の存在するインデックスの一つ前に閉じ括弧があり、
                // 閉じ括弧の前に開き括弧があり、
                // その括弧の間にある文字列が数値の場合は添え字つきとみなす。
                if (periodPoint - 1 == closedArcIndex
                 && closedArcIndex > openedArcIndex) {
                    if (isNumeric(listFileNm.substring(openedArcIndex + 1 , closedArcIndex))) {
                        workFileNm = listFileNm.substring(0, openedArcIndex) + listFileNm.substring(periodPoint);
                        arcFlg = true;
                    }
                }
            } else {
                // 拡張子の存在するインデックスの一つ前に閉じ括弧があり、
                // 閉じ括弧の前に開き括弧があり、
                // その括弧の間にある文字列が数値の場合は添え字つきとみなす。
                if (closedArcIndex > openedArcIndex) {
                    if (isNumeric(listFileNm.substring(openedArcIndex + 1 , closedArcIndex))) {
                        workFileNm = listFileNm.substring(0, openedArcIndex);
                        arcFlg = true;
                    }
                }
            }

            // 添え字のみを取り外したファイル名が一致するかを判定します。
            if (workFileNm.equals(shortFileNm)) {
                if (arcFlg) {
                    wkNum = Integer.parseInt(listFileNm.substring(openedArcIndex + 1, closedArcIndex));
                }
                matchFlg = true;
            }
        }
        // 新規付与番号を設定する。
        if (seqNum > wkNum && matchFlg) {
            return seqNum;
        } else if (matchFlg) {
            return wkNum;
        } else {
            return seqNum;
        }
        // CWK2-0124SI4 修正終了
    }

    /**
     * <p>[概 要] 指定文字列が数値型判定。</p>
     * <p>[詳 細] 指定文字列が数値型に変換可能かを判定する。</p>
     * <p>[備 考] true:変更可
     *            false:変更不可</p>
     * @return 判定結果
     * @param strValue 指定文字列
     */
    private static boolean isNumeric(String strValue) {

        if (strValue == null ||  strValue.equals("")) {
            return false;
        }
        Pattern pattern = Pattern.compile("\\d+");
        Matcher matcher = pattern.matcher(strValue);
        return matcher.matches();
    }

    /**
     * <p>[概 要] ファイル保存ボタン押下時の処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    protected void saveFileBtnActnPerformed(ActionEvent e) {
        // CWK2-0086FC2 修正開始
//        int result = 0;
//        strFilePath = null;
//
//        JFileChooser fileChooser = new JFileChooser();
//        try {
//            // WindowsLook&Feel
//            UIManager.setLookAndFeel("com.sun.java.swing.plaf.windows.WindowsLookAndFeel");
//
//            SwingUtilities.updateComponentTreeUI(fileChooser);
//            // 複数選択不可にします。
//            fileChooser.setMultiSelectionEnabled(false);
//            SComRelatedFileInfoBO delFile = (SComRelatedFileInfoBO) selFileList.get(0);
//            fileChooser.setSelectedFile(new File(delFile.getTempFileNm()));
//
//            result = fileChooser.showSaveDialog(RelatedFileCL.this);
//
//            if (result == JFileChooser.APPROVE_OPTION) {
//                // ファイル名を取得します。
//                strFilePath = fileChooser.getSelectedFile().getAbsolutePath();
//            }
//
//            if (strFilePath == null || strFilePath.trim().length() < 1) {
//                return;
//            }
//
//            if (fileChooser.getSelectedFile().isFile()) {
//                // ダイアログを生成
//                dialog = BaseDialog.createDialog(this,
//                        FUNCTION_NAME,
//                        null,
//                        DialogConstants.BUTTON_KIND_YESNO,
//                        DialogConstants.MESSAGE_KIND_QUESTION,
//                        FILE_SAVE_CONFIRM_MESSAGE,
//                        new String[]{strFilePath});
//                // ダイアログを表示
//                dialogKind = DIALOG_KIND_SAVE_CONFIRM;
//                dialog.showDialog();
//                return;
//            } else {
//                doSaveFile();
//            }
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
        strFilePath = null;
        try {

            RelatedFileChooser fileChooser = new RelatedFileChooser(this);

            SwingUtilities.updateComponentTreeUI(fileChooser);
            fileChooser.setMultiSelectionEnabled(false);
            SComRelatedFileInfoBO delFile = (SComRelatedFileInfoBO) selFileList.get(0);
            fileChooser.setSelectedFile(new File(delFile.getTempFileNm()));

            int state = fileChooser.showSaveDialog(this);

            if (state == JFileChooser.APPROVE_OPTION) {
                strFilePath = fileChooser.getSelectedFile().getAbsolutePath();
                if (strFilePath == null || strFilePath.trim().length() < 1) {
                    return;
                }
                doSaveFile();
            }

        } catch (ArrayIndexOutOfBoundsException exception) {

            // ボタン押下結果を返さない案内ダイアログを表示
            BaseAnswerlessDialog.showDialog(this,
                                            this.getTitle(),
                                            null,
                                            DialogConstants.BUTTON_KIND_OK,
                                            DialogConstants.MESSAGE_KIND_INFORMATION,
                                            "CZ00130");

        } catch (NullPointerException exception) {

            // ボタン押下結果を返さない案内ダイアログを表示
            BaseAnswerlessDialog.showDialog(this,
                                            this.getTitle(),
                                            null,
                                            DialogConstants.BUTTON_KIND_OK,
                                            DialogConstants.MESSAGE_KIND_INFORMATION,
                                            "CZ00130");

        } catch (Exception exception) {

            // 処理異常ログを出力
            writeErrorLog(exception, SYSTEM_ERROR_MESSAGE);

        }
        // CWK2-0086FC2 修正終了
    }

    /**
     * <p>[概 要] ファイルのダウンロードを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void doSaveFile() {
        // リクエストＢＯを作成
        reqBO = new RelatedFileReqBO();

        // メッセージIDをセットする
        reqBO.setMessageId(MESSAGE_ID);

        // 端末東西区分
        reqBO.setOpcSbtCd(opcKbn);

        // 処理区分をセット
        reqBO.setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_2);

        // 送信元機能名をセット
        reqBO.setSenderFunctionName(FUNCTION_ID);

        reqBO.setOpSbt(RelatedFileReqBO.OPSBT_DOWNLOAD);
        reqBO.setTaiouRId(cp.getTaiouRId());
        reqBO.setRenHaisnSId(cp.getRenHaisnSId());

        List downLoadFileList = new ArrayList();

        if (downLoadFile == null) {
            downLoadFile = new SComRelatedFileInfoBO();
        }

        if (saveFileSet.size() > 0) {
            downLoadFile.setTaiouTenpRid(Long.parseLong((String)saveFileSet.iterator().next()));
        }
        downLoadFile.setTempFilePath(strFilePath);

        downLoadFileList.add(downLoadFile);
        reqBO.setRelatedFileList(downLoadFileList);

        // 初期表示処理を非同期で行うスレッド
        endFlg = true;
        SComEventThread thrd = new SComEventThread(this, reqBO, true);
        thrd.start();
    }

    /**
     * <p>[概 要] ファイル削除ボタン押下時の処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    protected void delFileBtnActnPerformed(ActionEvent e) {
        // CWK2-0068SP 追加開始
        if (!checkUpperLimitValue()) {
            showLimitErrorDialog();
            return;
        }
        // CWK2-0068SP 追加終了

        //確認メッセージを表示します。
        SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
        dialog = BaseDialog.createDialog(this,
                this.getTitle(),
                sdf.format(new Date()),
                DialogConstants.BUTTON_KIND_YESNO,
                DialogConstants.MESSAGE_KIND_QUESTION,
                FILE_DEL_CONFIRM,
                new String[] {"ファイルの削除"});
        endFlg = false;

        // ダイアログを表示します。
        dialogKind = DIALOG_KIND_DEL;
        dialog.showDialog();
    }

    /**
     * <p>[概 要] 確定ボタン押下時の処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void doDelFiles() {

        for (int i = 0; i < selFileList.size(); i++) {
            SComRelatedFileInfoBO delFile = (SComRelatedFileInfoBO) selFileList.get(i);
            String fileID = null;
            if (delFile.getTaiouTenpRid() > 0) {
                fileID = Long.toString(delFile.getTaiouTenpRid());
            }
            // CWK2-0124SI4 修正開始
//            String filePath = delFile.getTempFilePath();
            // CWK2-0124SI4 修正終了

            if (fileID != null && !delFileSet.contains(fileID)) {

                delFile.setAddDelFlg(SComRelatedFileInfoBO.DEL_FLG);
                delFileList.add(delFile);
                delFileSet.add(fileID);
            }

            // CWK2-0124SI4 修正開始
//            if (filePath != null && addFileSet.contains(filePath)) {
//
//                List newAddFileList = new ArrayList();
//                for (int j = 0; j < addFileList.size(); j++) {
//                    SComRelatedFileInfoBO wkMap = (SComRelatedFileInfoBO) addFileList.get(j);
//                    String newFilePath = wkMap.getTempFilePath();
//                    if (!newFilePath.equals(filePath)) {
//                        newAddFileList.add(wkMap);
//                    }
//                }
//                addFileSet.remove(filePath);
//                addFileList = newAddFileList;
//            }

            // CWK2-0163 SI4 修正開始
            // ファイル数更新
            int srvSize = 0;
            if (serverFileList != null) {
                srvSize = serverFileList.size();
            }
//            int srvSize = serverFileList.size();
            // CWK2-0163 SI4 修正開始
            for (int j = checkBoxList.size() - 1; j >= 0; j--) {
                BaseCheckBox checkbox = (BaseCheckBox) checkBoxList.get(j);
                if (checkbox.isSelected()) {
                    if (j >= srvSize) {
                        checkBoxList.remove(j);
                        addFileSet.remove(j - srvSize);
                        addFileList.remove(j - srvSize);
                    }
                }
            }
            // CWK2-0124SI4 修正終了
        }

        // 画面の再表示です。
        showInitData();
    }

    /**
     * <p>[概 要] 確定ボタン押下時の処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    protected void okBtnActnPerformed(ActionEvent e) {
        // CWK2-0163 SI4 修正開始
        // ファイル総量が規定値を超えるか、判定する。
        if (isFileSize()) {
            return;
        }

        // ファイル数更新
        int count = 0;
        if (serverFileList != null) {
            count = serverFileList.size();
        }
//        int count = serverFileList.size();
        // CWK2-0163 SI4 修正終了
        count += addFileList.size();
        count -= delFileList.size();

        // ファイルリスト再構築
        String[] aryFileList = new String[addFileList.size()];
        String[] aryFileSet = new String[addFileSet.size()];
        String[] aryDelFileSet = new String[delFileSet.size()];
        for (int i = 0; i < addFileList.size(); i++) {
            SComRelatedFileInfoBO wkMap = (SComRelatedFileInfoBO) addFileList.get(i);
            aryFileList[i] = wkMap.getTempFileNm();
            aryFileSet[i] = (String) addFileSet.get(i);
        }
        for (int j = 0; j < delFileSet.size(); j++) {
            aryDelFileSet[j] = (String) delFileSet.get(j);
        }
        cp.setTempFileName(aryFileList);
        cp.setTempFilePath(aryFileSet);
        cp.setDelFileRId(aryDelFileSet);
//        cp.setTempFilePath((String[]) addFileSet.toArray(new String[0]));
//        cp.setDelFileRId((String[]) delFileSet.toArray(new String[0]));
        cp.setFileCount(count);

        // 呼出元画面へ情報を返します。
        if (callBack != null) {
            callBack.relatedFileCallBack(cp);
        }

        // 画面消去
        closeActionPerformed();
    }

    /**
     * <p>[概 要] 実行ボタン押下時の処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    protected void executeBtnActnPerformed(ActionEvent e) {

        // CWK2-0163 SI4 修正開始
//        if (cp.getTaiouRId() == NullValueConstants.LONG_NULL
//                && cp.getRenHaisnSId() == NullValueConstants.LONG_NULL) {
//            return;
//        }
//
//        // 更新チェック
//        int count = addFileList.size();
//        count += delFileList.size();
//
//        if (count < 1) {
//            return;
//        }

        // ファイル総量が規定値を超えるか、判定する。
        if (isFileSize()) {
            return;
        }
        // 追加対象のファイル総量を計算する。
//        long allSize = 0;
//        Iterator it = addFileSet.iterator();
//        while (it.hasNext()) {
//            String path = (String)it.next();
//            File file = new File(path);
//            allSize += file.length();
//            if (MHH.isDebug()) {
//                MHH.debug("allSize : " + allSize + " byte");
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
        // CWK2-0163 SI4 修正終了

        // リクエストＢＯを作成
        reqBO = new RelatedFileReqBO();

        // ファイルリスト再構築
        String[] aryFileList = new String[addFileList.size()];
        String[] aryFileSet = new String[addFileSet.size()];
        String[] aryDelFileSet = new String[delFileSet.size()];
        for (int i = 0; i < addFileList.size(); i++) {
            SComRelatedFileInfoBO wkMap = (SComRelatedFileInfoBO) addFileList.get(i);
            aryFileList[i] = wkMap.getTempFileNm();
            aryFileSet[i] = (String) addFileSet.get(i);
            if (MHH.isDebug()) {
                MHH.debug(aryFileList[i]);
                MHH.debug(aryFileSet[i]);
            }
        }
        for (int j = 0; j < delFileSet.size(); j++) {
            aryDelFileSet[j] = (String) delFileSet.get(j);
        }
        cp.setTempFileName(aryFileList);
        cp.setTempFilePath(aryFileSet);
        cp.setDelFileRId(aryDelFileSet);

        try {
            reqBO.setRelatedFileList(cp.getRelatedFileListToSend());
        } catch (IOException ex) {
            SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
            dialog = BaseDialog.createDialog(this,
                    this.getTitle(),
                    sdf.format(new Date()),
                    DialogConstants.BUTTON_KIND_OK,
                    DialogConstants.MESSAGE_KIND_ERROR,
                    FILE_READ_ERROR_MESSAGE,
                    ex.getMessage());
            endFlg = false;

            // ダイアログを表示します。
            dialog.showDialog();
            // エラーログを出力します。
            writeErrorLog(ex, FILE_READ_ERROR_MESSAGE);
            return;
        }

        // メッセージIDをセットする
        reqBO.setMessageId(MESSAGE_ID);

        // 端末東西区分
        reqBO.setOpcSbtCd(opcKbn);

        // 処理区分をセット
        reqBO.setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_3);

        // 送信元機能名をセット
        reqBO.setSenderFunctionName(FUNCTION_ID);

        reqBO.setOpSbt(RelatedFileReqBO.OPSBT_ADD_AND_DEL);
        reqBO.setTaiouRId(cp.getTaiouRId());
        reqBO.setRenHaisnSId(cp.getRenHaisnSId());

        // 初期表示処理を非同期で行うスレッド
        endFlg = true;
        SComEventThread thrd = new SComEventThread(this, reqBO, true);
        thrd.start();
    }

    /**
     * <p>[概 要] テーブルを返します。</p>
     * <p>[詳 細] カラムヘッダの設定まで行ってください。</p>
     * <p>[備 考] 特にありません。</p>
     * @return テーブル
     */
    private BaseTable getTable() {

        if (table == null) {
            // IV-V1-2-1 削除開始
            //table = new BaseTable();
            // IV-V1-2-1 削除終了
            // IV-V1-2-1 追加開始
            BaseTableDataModel model = new BaseTableDataModel();
            int[] columnWidth = {70, 620};
            table = new BaseTable(model, columnWidth);
            // IV-V1-2-1 追加終了
            createTableHeader();
            // IV-V1-2-1 追加開始
            // チェックボックス列のレンダラー・エディタ設定
            BaseTableRelatedCheckBoxRenderer renderer = new BaseTableRelatedCheckBoxRenderer();
            renderer.setHorizontalAlignment(javax.swing.JLabel.CENTER);
            table.getColumnModel().getColumn(0).setCellRenderer(renderer);
            table.getColumnModel().getColumn(0).setCellEditor(new DefaultCellEditor(new JCheckBox()));
            // IV-V1-2-1 追加終了
            table.setEnabled(true);
            table.setBounds(20, 160, 710, 240);
        }

        table.repaint();
        return table;
    }

    /**
     * <p>[概 要] テーブルヘッダ情報を設定します。</p>
     * <p>[詳 細] カラムヘッダの設定まで行ってください。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void createTableHeader() {
        // IV-V1-2-1 削除開始
//        table.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());
        // IV-V1-2-1 削除終了
        // ヘッダ行(複数行のヘッダをグループ化するためにBaseTableRowGroupを用いる)
        BaseTableRowGroup columnHeader = new BaseTableRowGroup(TABLE_COLUMN_SIZE);

        // ボーダーサイド。
        // IV-V1-2-1 削除行
        //int cellBorderSide;

        // セルスタイル
        BaseCellStyle cellStyle;
        // IV-V1-2-1 追加開始
        MyBevelBorder cellBorder = null;
        // IV-V1-2-1 追加終了
        // データ行
        BaseTableRow tablerow;

        // カラム数を指定して、行のインスタンスを作成
        tablerow = new BaseTableRow(TABLE_COLUMN_SIZE);

        for (int j = 0; j < TABLE_COLUMN_SIZE; j++) {
            tablerow.setHeight(TABLE_DATA_ROW_HEIGHT);

            // データをセット
            tablerow.setValueAt(TABLE_COLUMN_HEDAER[j], j);

            // セルスタイルを作成し以下設定する。
            cellStyle = new BaseCellStyle();

            // カラムのボーダー設定変数
            // IV-V1-2-1 削除行
            //cellBorderSide = 0;
            
            // IV-V1-2-1 削除開始
            // 左右のボーダー有り。
//            cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_RIGHT | JCTableEnum.BORDERSIDE_LEFT;
//
//            // 上下のボーダー有り。
//            cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_TOP
//                    | JCTableEnum.BORDERSIDE_BOTTOM;
//            // カラムヘッダセルのボーダーサイド設定
//            cellStyle.setCellBorderSides(cellBorderSide);
            // IV-V1-2-1 削除終了
            // IV-V1-2-1 追加開始
            cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, true, true, true);
            cellStyle.setBorder(cellBorder); 
            cellStyle.setBackground(new Color(205, 205, 205));
            // IV-V1-2-1 追加終了

            // セルの編集不可に設定。
            cellStyle.setEditable(false);

            // タイトルの位置を中央に設定。
            // IV-V1-2-1 変更開始
//            cellStyle.setHorizontalAlignment(JCTableEnum.CENTER);
            cellStyle.setHorizontalAlignment(CENTER);
//            cellStyle.setVerticalAlignment(JCTableEnum.CENTER);
            cellStyle.setVerticalAlignment(CENTER);
            // IV-V1-2-1 変更終了

            // スタイルをセット
            tablerow.setCellStyleAt(cellStyle, j);
        }

        // 作成した行をヘッダーに設定
        columnHeader.addTableRow(tablerow);

        // IV-V1-2-1 追加開始
        BaseTableDataModel model = new BaseTableDataModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 0;
            }
        };
        model.setColumnIdentifiers(TABLE_COLUMN_HEDAER);
        // IV-V1-2-1 追加終了
        // カラムの幅を作成。
        int[] columnWidth = {70, 620};
        // IV-V1-2-1 追加開始
        //table = new BaseTable(model, columnWidth);
        // IV-V1-2-1 追加削除
        // IV-V1-2-1 変更開始
        // テーブルにヘッダを追加。
//        table.setColumnHeader(columnHeader, columnWidth);
        tableheader.setColumnHeader(columnHeader);
        for (int i = 0; i < columnWidth.length; i++) {
          tableheader.getColumnModel().getColumn(i).setPreferredWidth(columnWidth[i]);
        }
//        table.setSelectionPolicy(JCTableEnum.SELECT_NONE);
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] テーブル詳細データを設定します。</p>
     * <p>[詳 細] 詳細データの設定を行ってください。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void createTableData() {

        List dataList = new ArrayList();
        int serverCount = 0;

        if (serverFileList != null && serverFileList.size() > 0) {
            serverCount = serverFileList.size();
            dataList.addAll(serverFileList);
        }

        if (addFileList != null && addFileList.size() > 0) {
            dataList.addAll(addFileList);
        }

        if (addFileList.size() == 0 && delFileList.size() == 0) {
            button1.setEnabled(false);
        } else {
            button1.setEnabled(true);
        }
        // IV-V1-2-1 削除開始
//        table.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());
        // IV-V1-2-1 削除終了
        
        // ボーダーサイド。
        // IV-V1-2-1 削除行
        //int cellBorderSide;
        // IV-V1-2-1 追加開始
        MyBevelBorder cellBorder = null;
        // IV-V1-2-1 追加終了
        // セルスタイル
        BaseCellStyle cellStyle;

        // データ行
        BaseTableRow tablerow;
        
        // テーブルデータ行をクリアする
        table.removeAllData();
        // チェックボックスリストを初期化します。
        checkBoxList.clear();
        if (dataList == null || dataList.size() == 0) {
            return;
        }
        for (int i = 0; i < dataList.size(); i++) {
            final SComRelatedFileInfoBO rowdata = (SComRelatedFileInfoBO) dataList.get(i);
            String fileNm = rowdata.getTempFileNm();

            boolean delFlag = false;
            boolean addFlag = false;

            if (i < serverCount) {
                SComRelatedFileInfoBO wkMap = (SComRelatedFileInfoBO) serverFileList.get(i);
                String fileId = Long.toString(wkMap.getTaiouTenpRid());
                if (delFileSet.contains(fileId)) {
                    delFlag = true;
                }

            } else {
                addFlag = true;
            }

            // カラム数を指定して、行のインスタンスを作成
            tablerow = new BaseTableRow(TABLE_COLUMN_SIZE);
            tablerow.setHeight(TABLE_DATA_ROW_HEIGHT);

            //チェックボックスを作成
            final BaseCheckBox checkBox = new BaseCheckBox();
            // チェックボックスを非選択状態に設定
            checkBox.setSelected(delFlag);
            // チェックボックスを透明化に設定
            checkBox.setOpaque(false);

            // サイズを設定
            checkBox.setSize(20, 15);

            // チェックボックスにアクションを追加
            checkBox.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    //チェック有無判断
                    if (checkBox.isSelected()) {
                        //選択の場合
                        checkCount++;
                        if (MHH.isDebug()) {
                            MHH.debug("おらおらおらお" + rowdata.getTempFileNm());
                        }
                    } else {
                        //非選択の場合
                        checkCount--;
                    }
                    //ボタン制御を行う
                    buttonController(rowdata, checkBox.isSelected());
                }
            });
            // CWK2-0124SI4 修正開始
            // チェックボックスをリストに格納
            checkBoxList.add(checkBox);
            // CWK2-0124SI4 修正終了

            // チェックボックスをアイテムに設置
            // IV-V1-2-1 変更開始
            tablerow.setValueAt(checkBox, 0);
            // IV-V1-2-1 変更終了
            // ファイル名称をセットします。
            if (fileNm != null && fileNm.length() > 0) {
                tablerow.setValueAt(fileNm, 1);
            }

            for (int j = 0; j < TABLE_COLUMN_SIZE; j++) {
                // セルスタイルを作成し以下設定する。
                cellStyle = new BaseCellStyle();

                // カラムのボーダー設定変数
                // IV-V1-2-1 削除行
                //cellBorderSide = 0;
                
                // IV-V1-2-1 変更開始
                if (i == 0) {
                      cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, true, true);
                } else {
                      cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, true, true, true);
                }
                cellStyle.setBorder(cellBorder);

                //cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_RIGHT | JCTableEnum.BORDERSIDE_LEFT;
                if (i == 0) {
                    //cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_BOTTOM;
                    cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, true, true);
                } else {
                    //cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_BOTTOM | JCTableEnum.BORDERSIDE_TOP;
                    cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, true, true, true);
                }

                // カラムヘッダセルのボーダーサイド設定
                //cellStyle.setCellBorderSides(cellBorderSide);
                // IV-V1-2-1 変更終了

                // セルの編集不可に設定。
                if (j == 0) {
                    cellStyle.setEditable(!delFlag);
                    checkBox.setEnabled(!delFlag);
                } else {
                    cellStyle.setEditable(false);
                }

                if (addFlag) {
                    // 背景色
                    cellStyle.setBackground(Color.GREEN);

                    // 前景色(文字色)を黒に設定。
                    cellStyle.setForeground(Color.BLACK);
                } else if (delFlag) {
                    // 背景色
                    cellStyle.setBackground(Color.GRAY);

                    // 前景色(文字色)を黒に設定。
                    cellStyle.setForeground(Color.BLACK);
                }

                // タイトルの位置を中央に設定。
                // IV-V1-2-1 変更開始
//                cellStyle.setVerticalAlignment(JCTableEnum.CENTER);
                cellStyle.setVerticalAlignment(CENTER);
                // IV-V1-2-1 変更終了

                // スタイルをセット
                tablerow.setCellStyleAt(cellStyle, j);
            }
            // テーブルに追加。
            table.addTableRowGroup(tablerow);
        }
    }

    // CWK2-0068SP 追加開始
    /**
     * <p>[概 要] 選択状態リストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 選択状態
     */
    private boolean[] getSelectedIndex() {
        boolean[] selList = new boolean[checkBoxList.size()];
        for (int i = 0; i < checkBoxList.size(); i++) {
            BaseCheckBox checkBox = (BaseCheckBox) checkBoxList.get(i);
            selList[i] = checkBox.isSelected();
        }
        return selList;
    }
    // CWK2-0068SP 追加終了

    /**
     * <p>[概 要] ボタンの有効・無効の制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowData 行データ
     * @param addOrDelFlg 追加削除フラグ
     */
    private void buttonController(SComRelatedFileInfoBO rowData, boolean addOrDelFlg) {
        // 保存ボタンを不活性にします。
        button3.setEnabled(false);
        // 削除ボタンを不活性にします。
        button4.setEnabled(false);

        // 保存ボタンの有効・無効の制御
        if (checkCount == 0) {
            selFileList = null;
            saveFileSet = new HashSet();
        }

        // 削除ボタンの有効・無効の制御
        if (checkCount > 0) {

            // 削除ボタンが活性化します。
            button4.setEnabled(button2.isEnabled());
            if (selFileList == null) {
                selFileList = new ArrayList();
            }
            String newFileId = null;
            if (rowData.getTaiouTenpRid() > 0) {
                newFileId = Long.toString(rowData.getTaiouTenpRid());
            }
            String newFilePath = rowData.getTempFilePath();
            if (addOrDelFlg) {
                // 選択ファイルの設定
                selFileList.add(rowData);
                // 保存対象ファイルの設定
                if (newFileId != null) {
                    saveFileSet.add(newFileId);
                }
            } else {
                List newSelFileList = new ArrayList();
                for (int i = 0; i < selFileList.size(); i++) {
                    SComRelatedFileInfoBO wkMap = (SComRelatedFileInfoBO) selFileList.get(i);
                    String fileId = null;
                    if (wkMap.getTaiouTenpRid() > 0) {
                        fileId = Long.toString(wkMap.getTaiouTenpRid());
                    }
                    String filePath = wkMap.getTempFilePath();
                    if (newFileId != null && !newFileId.equals(fileId)) {
                        newSelFileList.add(wkMap);
                    } else if (newFilePath != null
                            && !newFilePath.equals(filePath)) {
                        newSelFileList.add(wkMap);
                    }
                }
                selFileList = newSelFileList;

                // 保存対象ファイルの削除
                if (newFileId != null) {
                    saveFileSet.remove(newFileId);
                }
            }

            if (checkCount == 1 && saveFileSet.size() > 0) {
                // 保存ボタンを活性にします。
                button3.setEnabled(true);
            }
        }

    }

    /**
     * <p>[概 要] メインパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メインパネル
     */
    private BasePanel getMainPanel() {
        if (mainPanel == null) {
            mainPanel = new BasePanel();
            mainPanel.setLayout(null);
            mainPanel.setSize(720, 465);
            // IV-V1-2-1 追加開始
            BaseTableDataModel model = new BaseTableDataModel();
            int[] columnWidth = {70, 620};
            tableheader = new BaseTable(model, columnWidth);
            // IV-V1-2-1 追加終了
            mainPanel.add(getPanel1(), null);
            mainPanel.add(getPanel2(), null);
            // IV-V1-2-1 追加開始
            // スクロールバーの表示設定を垂直は必要になったら表示、水平も必要になったら表示に設定して生成
            sPane = new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
            sPane.setLocation(20, 181);
            sPane.setSize(710, 240);
            sPane.setVisible(true);
            sPane.setViewport(new JViewport());
            sPane.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
            sPane.setBorder(new LineBorder(Color.BLACK, 0));
            sPane.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
            sPane.setViewportView(getTable());
            
            // ヘッダーテーブル用のスクロールペインを生成
            JScrollPane sPaneHeader = new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_NEVER, JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
            sPaneHeader.setLocation(20, 160);
            sPaneHeader.setSize(710, 21);
            sPaneHeader.setViewportView(tableheader);
            sPaneHeader.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
            sPaneHeader.setBorder(new LineBorder(Color.BLACK,0));
            sPaneHeader.setVisible(true);
            mainPanel.add(sPaneHeader,null);
            
            mainPanel.add(sPane, null);           
            // IV-V1-2-1 追加終了
            // IV-V1-2-1 削除開始
            //mainPanel.add(getTable(), null);
            // IV-V1-2-1 削除終了
        }
        return mainPanel;
    }

    /**
     * <p>[概 要] パネル１を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return パネル１
     */
    private BasePanel getPanel1() {
        if (panel1 == null) {
            panel1 = new BasePanel();
            panel1.setLayout(null);

            panel1.setBounds(10, 0, 700, 140);

            panel1.add(getLabel1(), null);
            panel1.add(getText1(), null);

            panel1.add(getLabel2(), null);
            panel1.add(getText2(), null);

            panel1.add(getLabel3(), null);
            panel1.add(getText3(), null);

            panel1.add(getLabel4(), null);
            panel1.add(getText4(), null);

            panel1.add(getLabel5(), null);
            panel1.add(getText5(), null);

            panel1.add(getLabel6(), null);
            panel1.add(getText6(), null);

            panel1.add(getLabel7(), null);
            panel1.add(getText7(), null);

        }
        return panel1;
    }

    /**
     * <p>[概 要] パネル２を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return パネル２
     */
    private BasePanel getPanel2() {
        if (panel2 == null) {
            panel2 = new BasePanel();
            panel2.setLayout(null);

            panel2.setBounds(10, 410, 710, 47);

            panel2.add(getButton1(), null);
            panel2.add(getButton1a(), null);
            panel2.add(getButton2(), null);
            panel2.add(getButton3(), null);
            panel2.add(getButton4(), null);
            panel2.add(getButton5(), null);

        }
        return panel2;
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
        // 機能IDを設定
        setFunctionId(FUNCTION_ID);
        this.setContentPane(getMainPanel());
        this.setTitle("関連ファイル");

        // 実行時及び商用環境ではコメント解除(実行時及び商用環境用)
        // IV-V1-2-1 変更行
        // this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 740, 485));
        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 740 + GraphicsUtil.WINDOW_MARGIN_RIGHT + GraphicsUtil.WINDOW_MARGIN_LEFT, 485 + GraphicsUtil.WINDOW_MARGIN_TOP + GraphicsUtil.WINDOW_MARGIN_BOTTOM));

        // フォーカストラヴァーサルポリシーを生成
        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();

        // 「登録ボタン」をフォーカスオーダーの最初に設定
        order.addOrderComponent(button5);
        order.addOrderComponent(button1);
        order.addOrderComponent(button1a);
        order.addOrderComponent(button2);
        order.addOrderComponent(button3);
        order.addOrderComponent(button4);

        // フォーカストラヴァーサルポリシーをダイアログに設定
        this.setFocusTraversalPolicy(order);
        // 実行ボタンを不活性にします。
        button1.setEnabled(false);
        button1.setVisible(false);
        // 確定ボタンを不活性にします。
        button1a.setEnabled(false);
        button1a.setVisible(false);
        // 追加ボタンを不活性にします。
        button2.setEnabled(false);
        // 保存ボタンを不活性にします。
        button3.setEnabled(false);
        // 削除ボタンを不活性にします。
        button4.setEnabled(false);

    }

    /**
     * <p>[概 要] 画面間パラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParameter 画面間パラメータ
     */
    public void receiveParameter(Object newParameter) {
        receiveParameter(null, newParameter);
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
        //画面間パラメータを格納
        this.parentFrame = newParentFrame;
        if (newParentFrame != null
                && newParentFrame instanceof IRelatedFileCallBack) {
            this.callBack = (IRelatedFileCallBack) newParentFrame;
        } else {
            this.callBack = null;
        }

        // 東西OPC識別コードのセット
        opcKbn = Integer.parseInt(ClientCommonInfo.getInstance().getConnOpcKbn());
        if (newParameter != null) {
            this.cp = (RelatedFileCP) newParameter;
            if (cp.getOpcSbtCd() != NullValueConstants.INT_NULL) {
                opcKbn = cp.getOpcSbtCd();
            }
        } else {
            this.cp = new RelatedFileCP();
        }

        // 親画面を非活性に変更
        if (parentFrame != null) {
            parentFrame.setEnabled(false);
        }

        addFileList.clear();
        addFileSet.clear();
        delFileList.clear();
        delFileSet.clear();
        serverFileList.clear();
        serverFileSet.clear();

        String[] delFileRId = cp.getDelFileRId();
        if (delFileRId != null) {
            for (int i = 0; i < delFileRId.length; i++) {
                SComRelatedFileInfoBO map = new SComRelatedFileInfoBO();
                map.setAddDelFlg(SComRelatedFileInfoBO.DEL_FLG);
                map.setTaiouTenpRid(Long.parseLong(delFileRId[i]));
                delFileList.add(map);
                delFileSet.add(delFileRId[i]);
            }
        }

        String[] tempFilePath = cp.getTempFilePath();
        if (tempFilePath != null) {
            for (int i = 0; i < tempFilePath.length; i++) {
                SComRelatedFileInfoBO map = new SComRelatedFileInfoBO();
                map.setAddDelFlg(SComRelatedFileInfoBO.ADD_FLG);
                map.setTempFilePath(tempFilePath[i]);

                // CWK2-0122SI4 修正開始
//                int idx = tempFilePath[i].lastIndexOf("\\");
//                if (idx >= 0) {
//                    map.setTempFileNm(
//                            tempFilePath[i].substring(idx + 1));
//                } else {
//                    map.setTempFileNm(tempFilePath[i]);
//                }
                map.setTempFileNm(cp.getTempFileName()[i]);
                // CWK2-0122SI4 修正終了
                addFileList.add(map);
                addFileSet.add(tempFilePath[i]);
            }
        }

        // 対応番号
        text1.setText(cp.getTaiouNo());
        // エリア
        text2.setText(cp.getSitenNm());
        // 県域
        text3.setText(cp.getEigyoNm());
        // サービスセンタ
        text4.setText(cp.getScNm());

        // 設備・号器
        String setubi = SComFomatter.padding(cp.getTaiouSotNm(),
                80,
                " ",
                true);
        // CWK2-0148 FC 修正開始
//        if (cp.getTaiouSotNm() != null && cp.getSotNm2() != null) {
//            setubi = SComFomatter.padding(cp.getTaiouSotNm() + " "
//                    + cp.getSotNm2(), 80, " ", true);
//        }
        if (cp.getTaiouSotNm() != null && cp.getSotNm2() != null
                && !cp.getSotNm2().equals("")) {
            setubi = SComFomatter.padding(cp.getTaiouSotNm() + " "
                    + cp.getSotNm2(), 80, " ", true);
        }
        // CWK2-0148 FC 修正終了
        text7.setText(setubi + " "
                + SComFomatter.padding(cp.getGoki(), 4, " ", false));

        // ビル名称
        text5.setText(cp.getBillNm());
        // フロア
        text6.setText(cp.getFloorNm());

        getInitData();

        if (RelatedFileCP.FUNCMODE_CHOOSE.equals(cp.getFuncMode())) {
            // 確定ボタンを活性にします。
            button1a.setEnabled(true);
            button1a.setVisible(true);
            // 追加ボタンを活性にします。
            button2.setEnabled(true);

        } else if (RelatedFileCP.FUNCMODE_UPDATE.equals(cp.getFuncMode())) {
            // 実行ボタンを活性にします。
            button1.setEnabled(true);
            button1.setVisible(true);
            // 追加ボタンを活性にします。
            button2.setEnabled(true);

        } else if (RelatedFileCP.FUNCMODE_REFER.equals(cp.getFuncMode())) {
            // 確定ボタンを活性にします。
            button1a.setVisible(true);

        } else if (callBack != null) {
            // 確定ボタンを活性にします。
            button1a.setEnabled(true);
            button1a.setVisible(true);
            // 追加ボタンを活性にします。
            button2.setEnabled(true);

        } else if (cp.getTaiouRId() != NullValueConstants.LONG_NULL
                || cp.getRenHaisnSId() != NullValueConstants.LONG_NULL) {
            // 実行ボタンを活性にします。
            button1.setEnabled(true);
            button1.setVisible(true);
            // 追加ボタンを活性にします。
            button2.setEnabled(true);
        } else {
            // 確定ボタンを活性にします。
            button1a.setVisible(true);
        }

    }

    /**
     * <p>[概 要] 初期データの取得をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void getInitData() {

        // CWK2-0163 SI4 削除開始
//        if (cp.getTaiouRId() == NullValueConstants.LONG_NULL
//                && cp.getRenHaisnSId() == NullValueConstants.LONG_NULL) {
//            showInitData();
//            return;
//        }
        // CWK2-0163 SI4 削除終了

        // リクエストＢＯを作成
        reqBO = new RelatedFileReqBO();

        // メッセージIDをセットする
        reqBO.setMessageId(MESSAGE_ID);

        // 端末東西区分
        reqBO.setOpcSbtCd(opcKbn);

        // 処理区分をセット
        reqBO.setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_1);

        // 送信元機能名をセット
        reqBO.setSenderFunctionName(FUNCTION_ID);

        reqBO.setOpSbt(RelatedFileReqBO.OPSBT_LIST);
        reqBO.setTaiouRId(cp.getTaiouRId());
        reqBO.setRenHaisnSId(cp.getRenHaisnSId());

        // 初期表示処理を非同期で行うスレッド
        endFlg = true;
        SComEventThread thrd = new SComEventThread(this, reqBO, true);
        thrd.start();
    }

        /**
         * <p>[概要]サーバからのメッセージ受信通知を受けます。</p>
         * <p>[詳細]特にありません。</p>
         * <p>[備考]特にありません。</p>
         * @param message メッセージ。
         */
        public void receiveMessage(ICsMessage message) {
            if (message != null && message.getMessageId().equals(MESSAGE_ID)) {

                int desType = reqBO.getDesisionType();

                RelatedFileResBO res = (RelatedFileResBO) message;

                String errCd = res.getProcessResult();
                if (errCd != null) {
                    if (errCd.equals(ProcessResultConstants.ERROR)) {
                        endFlg = true;
                        return;
                    }
                }

                // 画面の初期表示
                if (desType == AbstractSupportRequestMsgBO.DESISION_TYPE_P_1) {
                    // 初期化
                    endFlg = false;
                    checkCount = 0;
                    buttonController(null, false);

                    resBO = res;
                    serverFileList = resBO.getRelatedFileList();
                    // CWK2-0163 SI4 追加開始
                    relatedFileMaxSize = resBO.getRelatedFileMaxSize();
                    // CWK2-0163 SI4 追加終了
                    showInitData();

                } else if (desType == AbstractSupportRequestMsgBO.DESISION_TYPE_P_2) {
                    String saveFilepath = downLoadFile.getTempFilePath();
                    downLoadFile = (SComRelatedFileInfoBO) res.getRelatedFileList().get(0);

                    // CWK2-0089 SI3 リソース改善 修正開始
//                    try {
//                        // ダウンロードファイルを保存します。
//                        FileOutputStream writer = new FileOutputStream(saveFilepath);
//                        writer.write(downLoadFile.getTempFile());
//                        writer.close();
//
//                    } catch (FileNotFoundException ex) {
//                        // ディレクトリ存在しないエラー
//                        writeErrorLog(ex, SYSTEM_ERROR_MESSAGE);
//                    } catch (IOException ex) {
//                        // I/Oエラー
//                        writeErrorLog(ex, SYSTEM_ERROR_MESSAGE);
//                    }

                    FileOutputStream writer = null;

                    try {
                        // ダウンロードファイルを保存します。
                        writer = new FileOutputStream(saveFilepath);
                        writer.write(downLoadFile.getTempFile());
                        writer.close();

                    } catch (FileNotFoundException ex) {
                        // ディレクトリ存在しないエラー
                        // CWK2-0123 PT2 修正開始
//                        writeErrorLog(ex, SYSTEM_ERROR_MESSAGE);
                        errorSaveFile(saveFilepath, ex);
                        return;
                        // CWK2-0123 PT2 修正終了
                    } catch (IOException ex) {
                        // I/Oエラー
                        // CWK2-0123 PT2 修正開始
//                        writeErrorLog(ex, SYSTEM_ERROR_MESSAGE);
                        errorSaveFile(saveFilepath, ex);
                        return;
                        // CWK2-0123 PT2 修正終了
                    } finally {

                        // 出力ストリームがある場合
                        if (writer != null) {

                            try {

                                // 出力ストリームを閉じる
                                writer.close();
                            } catch (IOException e) {

                                // 警告ログを出力
                                WarningLogHelper warningLogHelper = new WarningLogHelper();
                                warningLogHelper.setExecutorName(FUNCTION_NAME);
                                warningLogHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
                                warningLogHelper.setMessageId("LZ00110");
                                warningLogHelper.setException(e);
                                warningLogHelper.writeLog();
                            }
                        }
                    }
                    // CWK2-0089 SI3 リソース改善 修正終了

                } else if (desType == AbstractSupportRequestMsgBO.DESISION_TYPE_P_3) {
                    statusFlg = false;
                    // 初期化
                    endFlg = false;
                    checkCount = 0;
                    buttonController(null, false);

                    addFileList.clear();
                    addFileSet.clear();
                    delFileList.clear();
                    delFileSet.clear();

                    resBO = res;
                    serverFileList = resBO.getRelatedFileList();
                    showInitData();
                }
            }
        }

    /**
     * <p>[概 要] ファイル保存時に例外が発生した場合起動されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0123 PT2対応により追加。</p>
     * @param fileName 保存を試みたファイル名
     * @param ex 発生した例外
     */
    private void errorSaveFile(String fileName, Exception ex) {
        writeErrorLog(ex, SYSTEM_ERROR_MESSAGE);
        SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
        dialog = BaseDialog.createDialog(this,
                this.getTitle(),
                sdf.format(new Date()),
                DialogConstants.BUTTON_KIND_OK,
                DialogConstants.MESSAGE_KIND_WARNING,
                FILE_SAVE_ERROR_MESSAGE,
                new String[]{fileName});
        endFlg = false;
        // ダイアログを表示します。
        dialog.showDialog();
    }

    /**
     * <p>[概 要] 初期データ表示を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void showInitData() {
        // 保存ボタンを不活性にします。
        button3.setEnabled(false);
        // 削除ボタンを不活性にします。
        button4.setEnabled(false);

        // 一時変数の初期化
        checkCount = 0;
        saveFileSet = new HashSet();
        selFileList = null;
        // テーブルデータを追加します。
        createTableData();
        //IV-V1-2-1 追加開始
        table.addMouseListener(new RelatedFileTableMouseListener());
        //IV-V1-2-1 追加開始
    }

    /**
     * <p>[概 要] 激甚フラグチェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param opcSbtCd 東西OPC識別コード
     * @return チェック結果
     */
    private boolean isGekijin(int opcSbtCd) {
        if ((opcSbtCd == OpsSbtCdConstants.EAST
            && ClientCommonInfo.getInstance().getEastOpcSvreFlag() == GekijinFlgConstants.CHANGE_DELIVERY)
            || (opcSbtCd == OpsSbtCdConstants.WEST
                && ClientCommonInfo.getInstance().getWestOpcSvreFlag() == GekijinFlgConstants.CHANGE_DELIVERY)) {
            SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
            dialog = BaseDialog.createDialog(this,
                    this.getTitle(),
                    sdf.format(new Date()),
                    DialogConstants.BUTTON_KIND_OK,
                    DialogConstants.MESSAGE_KIND_ERROR,
                    "CZ00116");
            endFlg = false;
            // ダイアログを表示します。
            dialog.showDialog();
            return true;
        }
        return false;
    }

    /**
     * <p>[概 要] Errorログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e エラーログの出力原因となった例外
     * @param messageId メッセージID
     */
    public void writeErrorLog(Exception e, String messageId) {
        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(this.getTitle());
        logHelper.setMessageId(messageId);
        logHelper.setException(e);
        logHelper.writeLog();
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
        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(this.getTitle());
        logHelper.setMessageId(messageId);
        logHelper.setException(e);
        logHelper.setMessageValues(massage);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] ファイル総量が規定値を超えるか、判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0163 SI4 対応により追加。</p>
     * @return チェック結果
     */
    private boolean isFileSize() {
        // 追加対象のファイル総量を計算する。
        long allSize = 0;
        Iterator it = addFileSet.iterator();
        while (it.hasNext()) {
            String path = (String)it.next();
            File file = new File(path);
            allSize += file.length();
            if (MHH.isDebug()) {
                MHH.debug("allSize : " + allSize + " byte");
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("allSize : " + allSize + " byte , relatedFileMaxSize : "
                    + relatedFileMaxSize * TO_BYTE_UNIT + " bytes");
        }
        // ファイル総量が規定値を超える場合、メッセージを表示し処理を終了する。
        if (allSize > relatedFileMaxSize * TO_BYTE_UNIT) {
            SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
            dialog = BaseDialog.createDialog(this,
                    this.getTitle(),
                    sdf.format(new Date()),
                    DialogConstants.BUTTON_KIND_OK,
                    DialogConstants.MESSAGE_KIND_INFORMATION,
                    RELATED_FILE_SIZE_LIMIT_INFORMATION,
                    new String[]{String.valueOf(relatedFileMaxSize)});
            endFlg = false;

            // ダイアログを表示します。
            dialog.showDialog();
            return true;
        }
        return false;
    }
    //IV-V1-2-1 追加開始
    /**
     * <p>[概 要] データ画面のマウスリスナークラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
     *           使用するためには外部での同期が必要になります。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision$</p>
     * @author 2026/02/20 久保田 萌実 IV-V1-2-1 対応
     */
    protected final class RelatedFileTableMouseListener extends java.awt.event.MouseAdapter {
      @Override
      public void mouseClicked(java.awt.event.MouseEvent event) {

          int row = table.rowAtPoint(event.getPoint());
          int col = table.columnAtPoint(event.getPoint());

          if (row < 0 || col != 0) {
              return;
          }

          if (row >= table.getRowCount()) {
              return;
          }
          
          Object value = table.getValueAt(row, col);
         
          if (value instanceof javax.swing.JCheckBox) {
              javax.swing.JCheckBox cb = (javax.swing.JCheckBox) value;
              if (cb.isEnabled()) {
                cb.setSelected(!cb.isSelected());
                  if (cb.isSelected()) {
                    //選択の場合
                    checkCount++;
                    if (MHH.isDebug()) {
                        //MHH.debug("おらおらおらお" + rowdata.getTempFileNm());
                    }
                } else {
                    //非選択の場合
                    checkCount--;
                }
                //ボタン制御を行う
                  List dataList = new ArrayList();

                  if (serverFileList != null && serverFileList.size() > 0) {
                      dataList.addAll(serverFileList);
                  }

                  if (addFileList != null && addFileList.size() > 0) {
                      dataList.addAll(addFileList);
                  }

                final SComRelatedFileInfoBO rowdata = (SComRelatedFileInfoBO) dataList.get(row);
                buttonController(rowdata, cb.isSelected());
                  }
            }
            table.repaint();
          }
      }
     //IV-V1-2-1 追加開始
  }
/*
 * $Log: RelatedFileCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */