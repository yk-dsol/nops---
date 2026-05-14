package jp.co.ntt_f.ops.client.support.support.supportbasic.supporthistoryentry;

import java.awt.Component;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
// IV-V1-2-1 削除行
//import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
// IV-V1-2-1 修正行
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCalendarPanel;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseCalendarPanel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBox;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBoxItem;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseSpinner;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTextArea;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTextField;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTitledBorder;
import jp.co.ntt_f.ops.client.base.util.CacheObject;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.base.util.FontFactory;
//IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.base.util.GraphicsUtil;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.support.base.AbstractSupportFrame;
import jp.co.ntt_f.ops.client.support.common.IMessageReceiver;
import jp.co.ntt_f.ops.client.support.common.IMsgDialogCallBack;
import jp.co.ntt_f.ops.client.support.common.IParameterReceiver;
import jp.co.ntt_f.ops.client.support.common.ReadComboValueManager;
import jp.co.ntt_f.ops.client.support.common.SComEventThread;
import jp.co.ntt_f.ops.client.support.support.supportbasic.common.SupportEndCP;
import jp.co.ntt_f.ops.client.support.support.supportbasic.common.SupportEntryCP;
// IV-V1-2-1 削除行
//import jp.co.ntt_f.ops.client.support.support.supportbasic.coresssharesrch.CoressShareSrchCL;
// IV-V1-2-1 削除行
//import jp.co.ntt_f.ops.client.support.support.supportbasic.coresssharesrch.CoressShareSrchCP;
import jp.co.ntt_f.ops.client.support.support.supportbasic.coresssharesrch.ICoressShareSrchCallBack;
import jp.co.ntt_f.ops.client.support.support.supportbasic.relatedfile.IRelatedFileCallBack;
import jp.co.ntt_f.ops.client.support.support.supportbasic.relatedfile.RelatedFileCL;
import jp.co.ntt_f.ops.client.support.support.supportbasic.relatedfile.RelatedFileCP;
import jp.co.ntt_f.ops.client.support.support.supportbasic.supportinfo.SupportInfoCL;
import jp.co.ntt_f.ops.client.support.support.supportbasic.supportinfolist.SupportInfoListCL;
import jp.co.ntt_f.ops.client.support.support.supportbasic.supportinfosrchlist.SupportInfoSrchListCL;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.RenrakuDomConstants;
import jp.co.ntt_f.ops.common.constants.RenrakuKekaConstants;
import jp.co.ntt_f.ops.common.constants.RenrakusCdConstants;
import jp.co.ntt_f.ops.common.constants.SupportInfoReqSbtCdConstants;
import jp.co.ntt_f.ops.message.cs.support.common.AbstractSupportRequestMsgBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportEntryBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportEntryComboBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportEntryReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportEntryResBO;
import jp.co.nttcom.parts.io.ComwareConfigAccessException;
// IV-V1-2-1 削除行
//import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttf.sso.wrapper.SSOFacade;

/**
 * <p>[概 要] 対応履歴登録画面です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1, WebLogic 14.1.2</p>
 * <p>[履 歴] 2006/02/22 CWK2-0089 SI3 リソース改善 対応。
 *            2006/03/29 CWK2-0122 SI4 対応。
 *            2006/05/18 CWK2-0015 FC  対応。
 *            2006/05/25 CWK2-0075 PT2 対応。
 *            2006/06/09 CWK2-0123 PT2 対応。
 *            2006/08/08 CWK2-0082 MA  対応。
 *            2017/1/13 連絡票235 修正。
 *            2026/03/09 IV-V1-2-1 削除</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 宋 万発 初版
 * @author 2006/02/22 千葉 哲也 CWK2-0089 SI3 リソース改善対応
 * @author 2006/03/29 武正 貴嗣 CWK2-0122 SI4 対応
 * @author 2006/05/18 相原 淳二 CWK2-0015 FC  対応
 * @author 2006/05/25 相原 淳二 CWK2-0075 PT2 対応
 * @author 2006/06/09 相原 淳二 CWK2-0123 PT2 対応
 * @author 2006/08/08 山口 優   CWK2-0082 MA  コード変換異常処理対応
 * @author 2017/1/13 小柳 光平 連絡票235 修正
 * @author 2026/03/09 西川 徹   IV-V1-2-1 削除
 */
public class SupportHistoryEntryCL
        extends AbstractSupportFrame
        implements IMessageReceiver, IParameterReceiver, IRelatedFileCallBack,
                    ICoressShareSrchCallBack, IMsgDialogCallBack {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SupportHistoryEntryCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 機能IDに画面IDを設定します。
     */
    private static final String FUNCTION_ID = "F010700";

    /**
     * 機能名に画面名を設定します。
     */
    private static final String FUNCTION_NAME = "対応履歴登録";

    /**
     * メッセージIDです。
     */
    private static final String MESSAGE_ID = "BF0600";

    /**
     * 必須チェックダイアログのメッセージＩＤです。
     */
    private static final String INPUT_REQUIRED_ERROR = "CZ00001";

    /**
     * ファイル読み込みエラーダイアログのメッセージＩＤです。
     */
    private static final String FILE_READ_ERROR = "CZ00021";

    /**
     * 基本登録完了のダイアログのメッセージＩＤです。
     */
    private static final String TOUROKU_BASIC_DIALOG = "CF16009";

    /**
     * 履歴登録完了のダイアログのメッセージＩＤです。
     */
    private static final String TOUROKU_HISTORY_DIALOG = "CF16010";

    /**
     * 未来日時警告メッセージＩＤです。
     */
    private static final String IS_FUTURETIME_ERROR = "CZ00118";

    /**
     * 検索結果がゼロ件だった場合のメッセージIDです。
     */
    private static final String SEARCH_RESULT_ZERO = "CZ00013";

    /**
     * データが削除されました場合のメッセージIDです。
     */
    private static final String SEARCH_RESULT_DELETED = "CZ00121";

    /**
     * 指定されたデータ存在しない場合のメッセージIDです。
     */
    private static final String SEARCH_RESULT_NOTEXIST = "CZ00014";

    // CWK2-0082 MA 追加開始
    /**
     * 認証APIでユーザ情報取得失敗したときに出力するメッセージIDです。
     */
    private static final String API_GETINFOMATION_ERROR = "CI01001";
    // CWK2-0082 MA 追加終了

    // CWK2-0015 FC 追加開始
    /**
     * 複数画面が起動された時の警告メッセージＩＤです。
     */
    private static final String DIFFERENT_ERROR = "CF17002";

    /**
     * このクラスの唯一のインスタンスを格納する変数です。
     */
//    private static SupportHistoryEntryCL thisInstance = null;

    //  CWK2-0015 FC 追加終了
    //  CWK2-0075 PT2　追加開始
    /**
     * 起動している画面の対応番号を格納する変数です。
     */
    private static ArrayList taiouNoList  = new ArrayList();
    //  CWK2-0075 PT2　追加開始

    // CWK2-0082 MA 追加開始
    /**
     * 対応番号を格納する変数です。
     */
    private String taiouNo = null;
    // CWK2-0082 MA 追加終了

    /**
     * 親画面です。
     */
    private AbstractFrame parentFrame = null;

    /**
     * メインパネルです。
     */
    private BasePanel mainPanel = null;

    /**
     * 対応番号パネルです。
     */
    private BasePanel panel1 = null;

    /**
     * 対応日時パネルです。
     */
    private BasePanel panel2 = null;

    /**
     * 対応先パネルです。
     */
    private BasePanel panel3 = null;

    /**
     * 対応元パネルです。
     */
    private BasePanel panel4 = null;

    /**
     * 対応番号ラベルです。
     */
    private BaseLabel label1 = null;

    /**
     * 対応番号テキストフィールドです。
     */
    private BaseTextField text1 = null;

    /**
     * 対応区分ラベルです。
     */
    private BaseLabel label2 = null;

    /**
     * 対応区分コンボボックスです。
     */
    private BaseComboBox supportTypeComboBox = null;

    /**
     * 対応日時ラベルです。
     */
    private BaseLabel label3 = null;

    /**
     * 対応時ラベルです。
     */
    private BaseLabel label4 = null;

    /**
     * 対応日時（時）スピンボタンです。
     */
    protected BaseSpinner taioDateHHSpinner = null;

    /**
     * 対応日時（分）ラベルです。
     */
    private BaseLabel label5 = null;

    /**
     * 対応日時（分）スピンボタンです。
     */
    protected BaseSpinner taioDateMMSpinner = null;

    /**
     * YYYY/MM/DDラベルです。
     */
    private BaseLabel label6 = null;

    /**
     * カレンダのパネルです。
     */
    private BaseCalendarPanel calendarDialog = null;

    /**
     * ユーザコードラベルです。
     */
    private BaseLabel label7 = null;

    /**
     * ユーザコードテキストフィールドです。
     */
    private BaseTextField text3 = null;

    /**
     * 会社名ラベルです。
     */
    private BaseLabel label8 = null;

    /**
     * 会社名テキストフィールドです。
     */
    private BaseTextField text4 = null;

    /**
     * 部署名ラベルです。
     */
    private BaseLabel label9 = null;

    /**
     * 部署名テキストフィールドです。
     */
    private BaseTextField text5 = null;

    /**
     * 担当者名ラベルです。
     */
    private BaseLabel label10 = null;

    /**
     * 担当者名テキストフィールドです。
     */
    private BaseTextField text6 = null;

    /**
     * 連絡番号ラベルです。
     */
    private BaseLabel label11 = null;

    /**
     * 連絡番号テキストフィールドです。
     */
    private BaseTextField text7 = null;

    /**
     * 対応先コード変換ボタンです。
     */
    private BaseButton button2 = null;

    // IV-V1-2-1 削除開始
    /**
     * 対応先検索ボタンです。
     */
    // private BaseButton button3 = null;
    // IV-V1-2-1 削除開始
    
    /**
     * 連絡方向ラベルです。
     */
    private BaseLabel label12 = null;

    /**
     * 連絡方向コンボボックスです。
     */
    private BaseComboBox contactDirectionComboBox = null;

    /**
     * 連絡手段ラベルです。
     */
    private BaseLabel label13 = null;

    /**
     * 連絡手段コンボボックスです。
     */
    private BaseComboBox contactMethodComboBox = null;

    /**
     * 連絡結果ラベルです。
     */
    private BaseLabel label14 = null;

    /**
     * 連絡結果コンボボックスです。
     */
    private BaseComboBox contactResultComboBox = null;

    /**
     * ＮＧ原因ラベルです。
     */
    private BaseLabel label15 = null;

    /**
     * ＮＧ原因コンボボックスです。
     */
    private BaseComboBox nGFactorComboBox = null;

    /**
     * 対応元ユーザコードラベルです。
     */
    private BaseLabel label16 = null;

    /**
     * 対応元ユーザコードテキストフィールドです。
     */
    private BaseTextField text8 = null;

    /**
     * 対応元会社名ラベルです。
     */
    private BaseLabel label17 = null;

    /**
     * 対応元会社名テキストフィールドです。
     */
    private BaseTextField text9 = null;

    /**
     * 対応元部署名ラベルです。
     */
    private BaseLabel label18 = null;

    /**
     * 対応元部署名テキストフィールドです。
     */
    private BaseTextField text10 = null;

    /**
     * 対応元担当者名ラベルです。
     */
    private BaseLabel label19 = null;

    /**
     * 対応元担当者名テキストフィールドです。
     */
    private BaseTextField text11 = null;

    /**
     * 対応先コード変換ボタンです。
     */
    private BaseButton button4 = null;

    /**
     * 対応内容ラベルです。
     */

    private BaseLabel label20 = null;

    /**
     * 対応内容テキストエリアです。
     */
    protected BaseTextArea naiyouTextArea = null;

    /**
     * 関連ファイルボタンです。
     */
    private BaseButton button6 = null;

    /**
     * 関連ファイルのテキストフィールドです。
     */
    private BaseTextField text13 = null;

    /**
     * 登録ボタンです。
     */
    private BaseButton button7 = null;

    /**
     * 閉じるボタンです。
     */
    private BaseButton button8 = null;

    /**
     * ダイアログ表示フラグです。
     */
    private boolean dialogShowFlag = false;

    /**
     * ダイアログです。
     */
    private BaseDialog dialog;

    /**
     * ダイアログ回答です。
     */
    private int dialogAnswer;

    /**
     * 終了フラグです。
     */
    private boolean endFlg = false;

    /**
     * 受取情報です。
     */
    private SupportEntryCP paramCp;

    /**
     * レスポンス情報です。
     */
    private SupportEntryResBO resBO;

    /**
     * リクエスト情報です。
     */
    private SupportEntryReqBO reqBO = new SupportEntryReqBO();

    /**
     * 初期データBOです。
     */
    private SupportEntryBO initDataBO = new SupportEntryBO();

    /**
     * 登録／変更データBOです。
     */
    private SupportEntryBO wkDataBO = new SupportEntryBO();

    /**
     * 東西端末区分です。
     */
    private int opcKbn = NullValueConstants.INT_NULL;

    /**
     * 関連ファイル呼び出す情報です。
     */
    private RelatedFileCP relatedFile;

    /**
     * 対応先検索の子画面から遷移パラメータを受けるためのインターフェースです。
     */
    final ICoressShareSrchCallBack callBackFrame = this;
    // IV-V1-2-1 削除開始
    ///**
    // * 対応先検索の子画面から受け取った遷移パラメータです。
    // */
    //private List delivListCoress = null;
    // IV-V1-2-1 削除終了
    /**
     * Calendarインスタンスです。
     */
    private Calendar gCalendar = Calendar.getInstance();
    // IV-V1-2-1 削除開始
    ///**
    // * 対応先検索画面です。
    // */
    //private CoressShareSrchCL coressShareSrchCL = null;
    // IV-V1-2-1 削除終了
    /**
     * 関連ファイル画面です。
     */
    private RelatedFileCL relatedFileCL = null;

    /**
     * ダイアログの処理種別コードです。
     */
    private int dialogKind = 0;

    /**
     * ダイアログの処理種別コード（登録完了OK）です。
     */
    private static final int DIALOG_KIND_REGOK = 1;

    /**
     * ダイアログの処理種別コード（変更情報取得失敗）です。
     */
    private static final int DIALOG_KIND_NODATA = 2;
    // IV-V1-2-1 削除開始
    ///**
    // * デバッグログの出力を行うための MessageHandlingHelper です。
    // */
    //private static final MessageHandlingHelper MHH = MessageHandlerUtil
            //.getMessageHandlingHelper(SupportHistoryEntryCL.class);
    // IV-V1-2-1 削除終了
    // 連絡票235 追加開始
    /**
     * 表示対象外対応区分設定のファイル名を指定します。
     */
    private static final String XMLNAME = "ExcludeTaiokubun.xml";

    /**
     * 表示対象外対応区分設定ファイルの取得に失敗した場合に出力するダイアログの埋め込み文字列です。
     */
    private static final String[] MSG_FILE_NAME = {"表示対象外対応区分設定"};

    // 連絡票235 追加終了

    /**
     * <p>[概 要] ダイアログのボタン押下結果を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param answer ダイアログのボタン押下結果
     */
    public void receiveDialogAnswer(int answer) {
        dialogAnswer = answer;
        if (dialogKind != 0) {
            if (dialogKind == DIALOG_KIND_REGOK && answer == DialogConstants.OK_OPTION) {
                // 画面を閉じます。
                closeActionPerformed();
                // 対応一覧画面の再表示
                if (parentFrame != null && parentFrame.isDisplayable()) {
                    if (parentFrame instanceof SupportInfoListCL) {
                        ((SupportInfoListCL) parentFrame).doRefreshAction();
                    } else if (parentFrame instanceof SupportInfoSrchListCL) {
                        ((SupportInfoSrchListCL) parentFrame).doRefreshAction();
                    }
                }
            } else if (dialogKind == DIALOG_KIND_NODATA && answer == DialogConstants.OK_OPTION) {
                // 画面を閉じます。
                closeActionPerformed();
                // 対応詳細画面の再表示
                if (parentFrame != null && parentFrame.isDisplayable()) {
                    if (parentFrame instanceof SupportInfoCL) {
                        ((SupportInfoCL) parentFrame).doRefreshAction();
                    }
                }
          }
        } else if ((answer == DialogConstants.YES_OPTION || answer == DialogConstants.OK_OPTION)
                && endFlg) {
            // 画面を閉じます。
            closeActionPerformed();
        }
        endFlg = false;
    }

    /**
     * <p>[概 要] 処理完了ダイアログを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ダイアログ
     */
    public BaseDialog resultDialog() {
        if (dialogShowFlag) {
            dialogShowFlag = false;
            return dialog;
        }
        dialogShowFlag = false;
        return null;
    }

    /**
     * <p>[概 要] 画面終了時に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void closeActionPerformed() {
        // 画面を廃棄します。
        dispose();
        // CWK2-0075 PT2　追加開始
        disposeInstance();
        // CWK2-0075 PT2　追加終了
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
            label1.setBounds(10, 8, 65, 25);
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
            text1.setBounds(75, 8, 80, 25);
            text1.setEditable(false);
            text1.setLimitLen(11, false);
            text1.setFocusable(false);
        }
        return text1;
    }

    /**
     * <p>[概 要] 対応区分ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応区分ラベル
     */
    private BaseLabel getLabel2() {
        if (label2 == null) {
            label2 = new BaseLabel();
            label2.setBounds(220, 8, 70, 25);
            label2.setText("対応区分：");
            label2.setFont(FontFactory.getDefaultBoldFont());
        }
        return label2;
    }

    /**
     * <p>[概 要] 対応区分コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応区分コンボボックス
     */
    private BaseComboBox getSupportTypeComboBox() {
        if (supportTypeComboBox == null) {
            supportTypeComboBox = new BaseComboBox();
            supportTypeComboBox.setBounds(290, 8, 110, 25);
            supportTypeComboBox.setEditable(false);
            supportTypeComboBox.setLimitLen(20, false);
        }
        return supportTypeComboBox;
    }

    /**
     * <p>[概 要] 対応日時ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応日時ラベル
     */
    private BaseLabel getLabel3() {
        if (label3 == null) {
            label3 = new BaseLabel();
            label3.setBounds(10, 8, 70, 25);
            label3.setText("対応日時：");
            label3.setFont(FontFactory.getDefaultBoldFont());
        }
        return label3;
    }

    /**
     * <p>[概 要] 対応日時（時）スピンボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応日時（時）スピンボタン
     */
    protected BaseSpinner gettaioDateHHSpinner() {
        if (taioDateHHSpinner == null) {
            taioDateHHSpinner = new BaseSpinner();

            // スピンボタンの範囲を設定
            taioDateHHSpinner.setDefinition(0, 0, 23, 1, "#00");
            taioDateHHSpinner.setBounds(250, 8, 40, 25);
            // 初期値を設定
            taioDateHHSpinner.setValue(new Integer(0));
        }
        return taioDateHHSpinner;
    }

    /**
     * <p>[概 要] 対応時ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応時ラベル
     */
    private BaseLabel getLabel4() {
        if (label4 == null) {
            label4 = new BaseLabel();
            label4.setBounds(295, 10, 20, 25);
            label4.setText("時");
        }
        return label4;
    }

    /**
     * <p>[概 要] 対応日時（分）スピンボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応日時（分）スピンボタン
     */
    protected BaseSpinner gettaioDateMMSpinner() {
        if (taioDateMMSpinner == null) {
            taioDateMMSpinner = new BaseSpinner();

            // スピンボタンの範囲を設定
            taioDateMMSpinner.setDefinition(0, 0, 59, 1, "#00");
            taioDateMMSpinner.setBounds(315, 8, 40, 25);
            // 初期値を設定
            taioDateMMSpinner.setValue(new Integer(0));
        }
        return taioDateMMSpinner;
    }

    /**
     * <p>[概 要] 対応日時（分）ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応日時（分）ラベル
     */
    private BaseLabel getLabel5() {
        if (label5 == null) {
            label5 = new BaseLabel();
            label5.setBounds(355, 10, 25, 20);
            label5.setText("分");
        }
        return label5;
    }

    /**
     * <p>[概 要] カレンダのパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return カレンダのパネル
     */
    private BaseCalendarPanel getCalendarDialog() {
        if (calendarDialog == null) {
            calendarDialog = new BaseCalendarPanel();
            // IV-V1-2-1 削除行
            //SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd");
            calendarDialog.setLocation(75, 5);
        }
        return calendarDialog;
    }

    /**
     * <p>[概 要] YYYY/MM/DDラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return YYYY/MM/DDラベル
     */
    private BaseLabel getLabel6() {
        if (label6 == null) {
            label6 = new BaseLabel();
            label6.setBounds(90, 30, 90, 20);
            label6.setText("YYYY/MM/DD");
        }
        return label6;
    }

    /**
     * <p>[概 要] ユーザコードラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザコードラベル
     */
    private BaseLabel getLabel7() {
        if (label7 == null) {
            label7 = new BaseLabel();
            label7.setBounds(10, 20, 100, 25);
            label7.setText("ユーザコード：");
        }
        return label7;
    }

    /**
     * <p>[概 要] ユーザコードテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザコードテキストフィールド
     */
    private BaseTextField getText3() {
        if (text3 == null) {
            text3 = new BaseTextField();
            text3.setBounds(120, 20, 105, 25);
            text3.setEditable(true);
            text3.setLimitLen(15, false);
        }
        return text3;
    }

    /**
     * <p>[概 要] 対応先コード変換ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseButton 対応先コード変換ボタン
     */
    private BaseButton getButton2() {
        if (button2 == null) {
            button2 = new BaseButton();
            button2.setBounds(235, 20, 95, 25);
            button2.setText("コード変換");
            button2.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // ユーザ検索処理
                    getUserData(1);
                }
            });
        }
        return button2;
    }

    /**
     * <p>[概 要] 対応先会社名ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応先会社名ラベル
     */
    private BaseLabel getLabel8() {
        if (label8 == null) {
            label8 = new BaseLabel();
            label8.setBounds(10, 53, 65, 25);
            label8.setText("会社名：");
        }
        return label8;
    }

    /**
     * <p>[概 要] 対応先会社名テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応先会社名テキストフィールド
     */
    private BaseTextField getText4() {
        if (text4 == null) {
            text4 = new BaseTextField();
            text4.setBounds(120, 53, 375, 25);
            text4.setEditable(true);
            text4.setLimitLen(60, false);
        }
        return text4;
    }

    /**
     * <p>[概 要] 対応先部署名ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応先部署名ラベル
     */
    private BaseLabel getLabel9() {
        if (label9 == null) {
            label9 = new BaseLabel();
            label9.setBounds(10, 86, 65, 25);
            label9.setText("部署名：");
        }
        return label9;
    }

    /**
     * <p>[概 要] 対応先部署名テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応先部署名テキストフィールド
     */
    private BaseTextField getText5() {
        if (text5 == null) {
            text5 = new BaseTextField();
            text5.setBounds(120, 86, 375, 25);
            text5.setEditable(true);
            text5.setLimitLen(60, false);
        }
        return text5;
    }

    /**
     * <p>[概 要] 対応先検索ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseButton 対応先検索ボタン
     */
    // IV-V1-2-1 削除開始
//    private BaseButton getButton3() {
//        if (button3 == null) {
//            button3 = new BaseButton();
//            button3.setBounds(510, 85, 95, 25);
//            button3.setText("対応先検索");
//
//            final AbstractFrame thisFrame = this;
//            button3.addActionListener(new ActionListener() {
//                public void actionPerformed(ActionEvent e) {
//                    if (coressShareSrchCL != null) {
//                        if (coressShareSrchCL.isDisplayable()) {
//                            return;
//                        }
//                    }
//                    coressShareSrchCL = new CoressShareSrchCL(callBackFrame);
//                    CoressShareSrchCP newCp = new CoressShareSrchCP();
//
//                    // 本画面のCPからnewCpへセットします。（エリアから～）
//                    // 東西ＯＰＣ識別ＣＤをセットします。
//                    newCp.setOpcSbtCd(opcKbn);
//                    // ブッロク支店をセットします。
//                    newCp.setSitenCd(initDataBO.getSitenCd());
//                    // 県域支店をセットします。
//                    newCp.setEigyoCd(initDataBO.getEigyoCd());
//                    // サービスセンタをセットします。
//                    newCp.setScCd(initDataBO.getScCd());
//                    // ビルIDをセットします。
//                    newCp.setBillId(initDataBO.getBillId());
//                    // フロアＣＤをセットします。
//                    newCp.setFloorCd(initDataBO.getFloorCd());
//                    // 設備ＩＤをセットします。
//                    newCp.setSetubigouki(initDataBO.getSotiId());
//                    // 対応先検索画面に表示します。
//                    if (MHH.isDebug()) {
//                        MHH.debug("[対応履歴登録画面]⇒[対応先検索]: " + newCp);
//                    }
//                    coressShareSrchCL.receiveParameter(thisFrame, newCp);
//                    coressShareSrchCL.setVisible(true);
//                }
//            });
//        }
//
//      return button3;
//    }
    // IV-V1-2-1 削除終了
    /**
     * <p>[概 要] 対応先担当者名ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応先担当者名ラベル
     */
    private BaseLabel getLabel10() {
        if (label10 == null) {
            label10 = new BaseLabel();
            label10.setBounds(10, 120, 65, 25);
            label10.setText("担当者名：");
        }
        return label10;
    }

    /**
     * <p>[概 要] 対応先担当者名テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応先担当者名テキストフィールド
     */
    private BaseTextField getText6() {
        if (text6 == null) {
            text6 = new BaseTextField();
            text6.setBounds(120, 120, 255, 25);
            text6.setEditable(true);
            text6.setLimitLen(40, false);
        }
        return text6;
    }

    /**
     * <p>[概 要] 連絡番号ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡番号ラベル
     */
    private BaseLabel getLabel11() {
        if (label11 == null) {
            label11 = new BaseLabel();
            label11.setBounds(10, 154, 65, 25);
            label11.setText("連絡番号：");
        }
        return label11;
    }

    /**
     * <p>[概 要] 対応先連絡番号テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応先連絡番号テキストフィールド
     */
    private BaseTextField getText7() {
        if (text7 == null) {
            text7 = new BaseTextField();
            text7.setBounds(120, 154, 315, 25);
            text7.setEditable(true);
            text7.setLimitLen(50, false);
        }
        return text7;
    }

    /**
     * <p>[概 要] 連絡方向ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡方向ラベル
     */
    private BaseLabel getLabel12() {
        if (label12 == null) {
            label12 = new BaseLabel();
            label12.setBounds(15, 320, 65, 25);
            label12.setText("連絡方向：");
        }
        return label12;

    }

    /**
     * <p>[概 要] 連絡方向コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡方向コンボボックス
     */
    private BaseComboBox getContactDirectionComboBox() {
        if (contactDirectionComboBox == null) {
            contactDirectionComboBox = new BaseComboBox();
            contactDirectionComboBox.setBounds(80, 320, 55, 25);
            Font font = new Font(contactDirectionComboBox.getFont()
                    .getFontName(),
                    Font.BOLD,
                    contactDirectionComboBox.getFont().getSize() + 8);
            contactDirectionComboBox.setFont(font);
            contactDirectionComboBox.setAlignmentX(Component.CENTER_ALIGNMENT);
        }
        return contactDirectionComboBox;
    }

    /**
     * <p>[概 要] 連絡手段ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡手段ラベル
     */
    private BaseLabel getLabel13() {
        if (label13 == null) {
            label13 = new BaseLabel();
            label13.setBounds(175, 320, 65, 25);
            label13.setText("連絡手段：");
        }
        return label13;
    }

    /**
     * <p>[概 要] 連絡手段コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡手段コンボボックス
     */
    private BaseComboBox getContactMethodComboBox() {
        if (contactMethodComboBox == null) {
            contactMethodComboBox = new BaseComboBox();
            contactMethodComboBox.setBounds(240, 320, 70, 25);
            contactMethodComboBox.setEditable(false);
            contactMethodComboBox.setLimitLen(6, false);
            contactMethodComboBox
            .addItemListener(new java.awt.event.ItemListener() {
                public void itemStateChanged(java.awt.event.ItemEvent e) {
                    if (e.getStateChange() == ItemEvent.SELECTED) {
                        combChgContactResultActionPerformed();
                    }
                }
            });
        }
        return contactMethodComboBox;
    }

    /**
     * <p>[概 要] 連絡結果ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡結果ラベル
     */
    private BaseLabel getLabel14() {
        if (label14 == null) {
            label14 = new BaseLabel();
            label14.setBounds(350, 320, 65, 25);
            label14.setText("連絡結果：");
        }
        return label14;
    }

    /**
     * <p>[概 要] 連絡結果コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡結果コンボボックス
     */
    private BaseComboBox getContactResultComboBox() {
        if (contactResultComboBox == null) {
            contactResultComboBox = new BaseComboBox();
            contactResultComboBox.setBounds(420, 320, 60, 25);
            contactResultComboBox.setEditable(false);
            contactResultComboBox.setLimitLen(8, false);
            contactResultComboBox
            .addItemListener(new java.awt.event.ItemListener() {
                public void itemStateChanged(java.awt.event.ItemEvent e) {
                    if (e.getStateChange() == ItemEvent.SELECTED) {
                        combChgContactResultActionPerformed();
                    }
                }
            });
        }
        return contactResultComboBox;
    }

    /**
     * <p>[概 要] 連絡結果コンボボックス選択値が変更された場合、呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void combChgContactResultActionPerformed() {

        // 連絡結果が未選択または連絡OKの場合、NG要因コンボボックスが不活性
        int idx1 = contactResultComboBox.getSelectedIndex();
        int idx2 = contactMethodComboBox.getSelectedIndex();
        if (idx1 <= 0 || idx2 <= 0 || Integer.parseInt(contactMethodComboBox.getSelectedCode())
                != RenrakusCdConstants.TEL
                || Integer.parseInt(contactResultComboBox.getSelectedCode())
                != RenrakuKekaConstants.ERROR) {
            // 連絡結果の内容を変わったら、NG要因をクリアします。
            String wkcode = nGFactorComboBox.getSelectedCode();
            if (wkcode != null && wkcode.length() > 0) {
                nGFactorComboBox.setSelectedIndex(0);
            }
            nGFactorComboBox.setEnabled(false);
        } else {
            // NG要因を活性化にします。
            nGFactorComboBox.setEnabled(true);
        }
    }

    /**
     * <p>[概 要] ＮＧ原因ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＮＧ原因ラベル
     */
    private BaseLabel getLabel15() {
        if (label15 == null) {
            label15 = new BaseLabel();
            label15.setBounds(530, 320, 65, 25);
            label15.setText("ＮＧ原因：");
        }
        return label15;
    }

    /**
     * <p>[概 要] ＮＧ原因コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＮＧ原因コンボボックス
     */
    private BaseComboBox getNGFactorComboBox() {
        if (nGFactorComboBox == null) {
            nGFactorComboBox = new BaseComboBox();
            nGFactorComboBox.setBounds(600, 320, 95, 25);
            nGFactorComboBox.setLimitLen(10, false);
            nGFactorComboBox.setEditable(false);
        }
        return nGFactorComboBox;
    }

    /**
     * <p>[概 要] 対応元ユーザコードラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応元ユーザコードラベル
     */
    private BaseLabel getLabel16() {
        if (label16 == null) {
            label16 = new BaseLabel();
            label16.setBounds(10, 20, 100, 25);
            label16.setText("ユーザコード：");
        }
        return label16;
    }

    /**
     * <p>[概 要] 対応元ユーザコードテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応元ユーザコードテキストフィールド
     */

    private BaseTextField getText8() {
        if (text8 == null) {
            text8 = new BaseTextField();
            text8.setBounds(120, 20, 105, 25);
            text8.setEditable(true);
            text8.setLimitLen(15, false);
        }
        return text8;
    }

    /**
     * <p>[概 要] コード変換ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseButton コード変換ボタン
     */
    private BaseButton getButton4() {
        if (button4 == null) {
            button4 = new BaseButton();
            button4.setBounds(235, 20, 95, 25);
            button4.setText("コード変換");
            button4.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // ユーザ検索処理
                    getUserData(2);
                }
            });
        }
        return button4;
    }

    /**
     * <p>[概 要] 対応元会社名ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応元会社名ラベル
     */

    private BaseLabel getLabel17() {
        if (label17 == null) {
            label17 = new BaseLabel();
            label17.setBounds(10, 53, 65, 25);
            label17.setText("会社名：");
        }
        return label17;
    }

    /**
     * <p>[概 要] 対応元会社名テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応元会社名テキストフィールド
     */
    private BaseTextField getText9() {
        if (text9 == null) {
            text9 = new BaseTextField();
            text9.setBounds(120, 53, 375, 25);
            text9.setEditable(true);
            text9.setLimitLen(60, false);
        }
        return text9;
    }

    /**
     * <p>[概 要] 対応元部署名ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応元部署名ラベル
     */
    private BaseLabel getLabel18() {
        if (label18 == null) {
            label18 = new BaseLabel();
            label18.setBounds(10, 86, 65, 25);
            label18.setText("部署名：");
        }
        return label18;
    }

    /**
     * <p>[概 要] 対応元部署名テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応元部署名テキストフィールド
     */
    private BaseTextField getText10() {
        if (text10 == null) {
            text10 = new BaseTextField();
            text10.setBounds(120, 86, 375, 25);
            text10.setEditable(true);
            text10.setLimitLen(60, false);
        }
        return text10;
    }

    /**
     * <p>[概 要] 対応元担当者名ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応元担当者名ラベル
     */
    private BaseLabel getLabel19() {
        if (label19 == null) {
            label19 = new BaseLabel();
            label19.setBounds(10, 120, 65, 25);
            label19.setText("担当者名：");
        }
        return label19;
    }

    /**
     * <p>[概 要] 対応元担当者名テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応元担当者名テキストフィールド
     */

    private BaseTextField getText11() {
        if (text11 == null) {
            text11 = new BaseTextField();
            text11.setBounds(120, 120, 255, 25);
            text11.setEditable(true);
            text11.setLimitLen(40, false);
        }
        return text11;
    }

    /**
     * <p>[概 要] 対応内容ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応内容ラベル
     */

    private BaseLabel getLabel20() {
        if (label20 == null) {
            label20 = new BaseLabel();

            label20.setBounds(15, 510, 65, 25);
            label20.setText("対応内容：");
        }
        return label20;
    }

    /**
     * <p>[概 要] 対応内容テキストエリアを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応内容テキストエリア
     */

    protected BaseTextArea getnaiyouTextArea() {
        if (naiyouTextArea == null) {
            naiyouTextArea = new BaseTextArea();
            naiyouTextArea.setBounds(80, 515, 615, 70);
            naiyouTextArea.setLimitLen(400);
        }
        return naiyouTextArea;
    }

    /**
     * <p>[概 要] 関連ファイルボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseButton 関連ファイルボタン
     */

    private BaseButton getButton6() {
        if (button6 == null) {
            button6 = new BaseButton();
            button6.setBounds(10, 597, 110, 25);
            button6.setText("関連ファイル");
            final AbstractFrame newParentFrame = this;
            button6.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    if (relatedFileCL != null) {
                        if (relatedFileCL.isDisplayable()) {
                            return;
                        }
                    }
                    if (relatedFile == null) {
                        relatedFile = new RelatedFileCP();
                        relatedFile.setTaiouRId(initDataBO.getTaiouRid());
                        relatedFile.setTaiouNo(initDataBO.getTaiouNo());
                        relatedFile.setSitenNm(initDataBO.getSitenNm());
                        relatedFile.setEigyoNm(initDataBO.getEigyoNm());
                        relatedFile.setScNm(initDataBO.getScNm());
                        relatedFile.setBillNm(initDataBO.getBillTaNm());
                        relatedFile.setFloorNm(initDataBO.getFloorTaNm());
                        relatedFile.setTaiouSotNm(initDataBO.getTaiouSotNm());
                        relatedFile.setSotNm2(initDataBO.getSotNm2());
                        relatedFile.setGoki(initDataBO.getGoki());
                    }
                    relatedFileCL = new RelatedFileCL();
                    relatedFileCL.receiveParameter(newParentFrame, relatedFile);
                    relatedFileCL.setVisible(true);
                }
            });
        }
        return button6;
    }

    /**
     * <p>[概 要] 関連ファイルテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 関連ファイルテキストフィールド
     */
    private BaseTextField getText13() {
        if (text13 == null) {
            text13 = new BaseTextField();
            text13.setBounds(130, 597, 38, 25);
            text13.setEditable(false);
            text13.setLimitLen(32, false);
            text13.setFocusable(false);
        }
        return text13;
    }

    /**
     * <p>[概 要] 登録ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseButton 登録ボタン
     */

    private BaseButton getButton7() {
        if (button7 == null) {
            button7 = new BaseButton();
            button7.setBounds(10, 630, 100, 25);
            button7.setText("登録");
            button7.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // 激甚フラグチェック
                    if (isGekijin(opcKbn)) {
                        return;
                    }
                    doRegistInfo();
                }
            });

        }
        return button7;
    }

    /**
     * <p>[概 要] 登録を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void doRegistInfo() {
        // 対応区分の必須チェック
        int idx = supportTypeComboBox.getSelectedIndex();
        if (idx <= 0) {
            // 確認メッセージを表示します。
            SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
            dialog = BaseDialog.createDialog(this,
                    this.getTitle(),
                    sdf.format(new Date()),
                    DialogConstants.BUTTON_KIND_OK,
                    DialogConstants.MESSAGE_KIND_ERROR,
                    INPUT_REQUIRED_ERROR,
                    new String[] {"対応区分"});
            endFlg = false;

            // ダイアログを表示します。
            dialog.showDialog();
            return;
        }

        // 対応日時の必須チェック
        String taiouTime = calendarDialog.getDate();
        if (taiouTime == null || StringUtil.rtrim(taiouTime).length() <= 0) {
            SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
            dialog = BaseDialog.createDialog(this,
                    this.getTitle(),
                    sdf.format(new Date()),
                    DialogConstants.BUTTON_KIND_OK,
                    DialogConstants.MESSAGE_KIND_ERROR,
                    INPUT_REQUIRED_ERROR,
                    new String[] {"対応日時"});
            endFlg = false;

            // ダイアログを表示します。
            dialog.showDialog();
            return;
        }

        // 対応情報要求種別CD
        if (paramCp.getTaiouId() == NullValueConstants.LONG_NULL) {
            reqBO.setReqSbtCd(SupportInfoReqSbtCdConstants.INSERT);
        } else {
            reqBO.setReqSbtCd(SupportInfoReqSbtCdConstants.INSERT_R);
        }

        // 対応区分
        if (supportTypeComboBox.getSelectedIndex() > 0) {
            String code = supportTypeComboBox.getSelectedCode();
            initDataBO.setTaiouKbn(Integer.parseInt(code));
        }

        // 対応日時
        String[] taiouDt = taiouTime.split("/");
        gCalendar.set(Integer.parseInt(taiouDt[0]),
                Integer.parseInt(taiouDt[1]) - 1,
                Integer.parseInt(taiouDt[2]),
                ((Integer) taioDateHHSpinner.getValue()).intValue(),
                ((Integer) taioDateMMSpinner.getValue()).intValue(),
                0);

        Timestamp taiouMdt = new Timestamp(gCalendar.getTimeInMillis());
        // 未来日時チェック
        Timestamp nowTime = new Timestamp((new Date()).getTime());
        if (taiouMdt.after(nowTime)) {
            SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
            dialog = BaseDialog.createDialog(this,
                    this.getTitle(),
                    sdf.format(new Date()),
                    DialogConstants.BUTTON_KIND_OK,
                    DialogConstants.MESSAGE_KIND_ERROR,
                    IS_FUTURETIME_ERROR,
                    new String[] {"対応日時"});
            endFlg = false;

            // ダイアログを表示します。
            dialog.showDialog();
            return;
        }
        initDataBO.setTaiouMdt(taiouMdt);

        // 会社名（対応先）
        initDataBO.setAudiCompNm(trimAll(text4.getText()));

        // 部署名（対応先）
        initDataBO.setAudiBumnNm(trimAll(text5.getText()));

        // 担当者名（対応先）
        initDataBO.setAudiTaioTaNm(trimAll(text6.getText()));

        // 連絡番号（対応先）
        initDataBO.setAudiTel(trimAll(text7.getText()));

        // 連絡方向コンボボックス
        if (contactDirectionComboBox.getSelectedIndex() > -1) {
            String code = contactDirectionComboBox.getSelectedCode();
            initDataBO.setRenrakuDom(Integer.parseInt(code));
        } else {
            initDataBO.setRenrakuDom(NullValueConstants.INT_NULL);
        }

        // 連絡手段コンボボックス
        if (contactMethodComboBox.getSelectedIndex() > 0) {
            String code = contactMethodComboBox.getSelectedCode();
            initDataBO.setRenrakusCd(Integer.parseInt(code));
        } else {
            initDataBO.setRenrakusCd(NullValueConstants.INT_NULL);
        }

        // 連絡結果コンボボックス
        if (contactResultComboBox.getSelectedIndex() > 0) {
            String code = contactResultComboBox.getSelectedCode();
            initDataBO.setRenrakuKeka(Integer.parseInt(code));
        } else {
            initDataBO.setRenrakuKeka(NullValueConstants.INT_NULL);
        }

        // ＮＧ要因コンボボックス
        if (nGFactorComboBox.getSelectedIndex() > 0) {
            initDataBO.setNgYouin(nGFactorComboBox.getSelectedItem().toString());
        } else {
            initDataBO.setNgYouin(null);
        }

        // 会社名（対応元）
        initDataBO.setJisya(trimAll(text9.getText()));

        // 部署名（対応元）
        initDataBO.setJibmn(trimAll(text10.getText()));

        // 担当者名（対応元）
        initDataBO.setTaiouNm(trimAll(text11.getText()));

        // 対応内容
        initDataBO.setTaiouNaiyo(trimAll(naiyouTextArea.getText()));

        // 対応基本ID存在する場合（対応詳細画面から遷移）、警報IDをクリアします。
        if (paramCp.getTaiouId() != NullValueConstants.LONG_NULL) {
            initDataBO.setKeihoId(NullValueConstants.LONG_NULL);
        }
        // 端末情報からセット
        // 発行支店コード
        int[] sitenhCd = ClientCommonInfo.getInstance().getSitenCd();
        if (sitenhCd != null) {
            initDataBO.setHaSitenCd(sitenhCd[0]);
        } else {
            initDataBO.setHaSitenCd(NullValueConstants.INT_NULL);
        }
        // 発行者ユーザ区分
        initDataBO.setHaUserkbnCd(ClientCommonInfo.getInstance().getUserKbnCd());

        //ユーザIDをセット
        ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();
        initDataBO.setUserId(clientInfo.getPersonalUserId());

        // 関連ファイル
        if (relatedFile != null) {

            // CWK2-0089 SI3 リソース改善 追加行
            BufferedInputStream input = null;
            try {
                String path = "";

                String[] delFileRId = relatedFile.getDelFileRId();
                String[] tempFilePath = relatedFile.getTempFilePath();

                int count = 0;
                if (delFileRId != null) {
                    count += delFileRId.length;
                }
                if (tempFilePath != null) {
                    count += tempFilePath.length;
                }

                if (count > 0) {
                    long[] tempFileRid = new long[count];
                    String[] tempFileFlg = new String[count];
                    String[] tempFileName = new String[count];
                    byte[][] tempFileContent = new byte[count][];

                    count = 0;
                    if (delFileRId != null) {
                        for (int i = 0; i < delFileRId.length; i++) {
                            tempFileRid[i] = Long.parseLong(delFileRId[i]);
                            tempFileFlg[i] = "0"; //削除
                            tempFileName[i] = "";
                            tempFileContent[i] = null;
                        }
                        count = delFileRId.length;
                    }

                    if (tempFilePath != null) {
                        for (int i = 0; i < tempFilePath.length; i++) {
                            path = tempFilePath[i];

                            tempFileRid[count + i] = NullValueConstants.LONG_NULL;
                            tempFileFlg[count + i] = "1"; //追加
                            // CWK2-0122SI4 修正開始
//                            tempFileName[count + i] = path;
                            tempFileName[count + i] = relatedFile.getTempFileName()[i];
                            // CWK2-0122SI4 修正終了

                            File file = new File(path);
                            long len = file.length();

                            // CWK2-0089 SI3 リソース改善 修正行
//                            BufferedInputStream input = new BufferedInputStream(new FileInputStream(path));
                            input = new BufferedInputStream(new FileInputStream(path));
                            byte[] data = new byte[(int) len];
                            input.read(data);
                            input.close();

                            tempFileContent[count + i] = data;
                        }
                    }

                    initDataBO.setTempFileFlg(tempFileFlg);
                    initDataBO.setTempFileName(tempFileName);
                    initDataBO.setTempFileRid(tempFileRid);
                    initDataBO.setTempFile(tempFileContent);
                    // CWK2-0122SI4 修正開始
                    initDataBO.setTempFilePath(tempFilePath);
                    initDataBO.setRelatedFileFlg(true);
                    // CWK2-0122SI4 修正終了
                } else {
                    initDataBO.setTempFileFlg(null);
                    initDataBO.setTempFileName(null);
                    initDataBO.setTempFileRid(null);
                    initDataBO.setTempFile(null);
                }
            } catch (IOException ex) {
                SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
                dialog = BaseDialog.createDialog(this,
                        this.getTitle(),
                        sdf.format(new Date()),
                        DialogConstants.BUTTON_KIND_OK,
                        DialogConstants.MESSAGE_KIND_ERROR,
                        FILE_READ_ERROR,
                        ex.getMessage());
                endFlg = false;

                // ダイアログを表示します。
                dialog.showDialog();
                // エラーを出力します。
                fatalErrorLog(ex, FILE_READ_ERROR);
                return;

                // CWK2-0089 SI3 リソース改善 修正開始
                } finally {

                    // 出力ストリームがある場合
                    if (input != null) {

                        try {

                            // 出力ストリームを閉じる
                            input.close();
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
        }

        // 送信用BO生成
        reqBO.setEntryData(initDataBO);

        // 警報内容名称、警報種別名称、対応分類名称を設定します。
        reqBO.setKeihouNm(wkDataBO.getKeihouTaNm());
        reqBO.setTaioubunruiNm(wkDataBO.getTaioubunruiNm());
        reqBO.setKeihousbtNm(wkDataBO.getKeihousbtNm());
        // ビル資産管理会社履歴IDを設定します。
        reqBO.setSisnkaiBkRid(wkDataBO.getSisnkaiBkRid());

        // 呼び出し画面を設定
        reqBO.setCallOrigin(SupportEntryReqBO.CALL_ORIGIN_TAIOU_R);
        // 対応情報要求種別CD
        if (paramCp.getTaiouId() == NullValueConstants.LONG_NULL) {
            reqBO.setReqSbtCd(SupportInfoReqSbtCdConstants.INSERT);
        } else {
            reqBO.setReqSbtCd(SupportInfoReqSbtCdConstants.INSERT_R);
        }

        // 電文ＩＤをセット
        reqBO.setMessageId(MESSAGE_ID);

        // 処理区分をセット
        reqBO.setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_2);

        // 東西ＯＰＣ識別ＣＤをセット
        reqBO.setOpcSbtCd(opcKbn);

        // 送信元機能名をセット
        reqBO.setSenderFunctionName(this.getTitle());

        // 送信機能IDをセット
        reqBO.setSenderFunctionId(FUNCTION_ID);

        // 表示情報取得処理を非同期で行うスレッド
        endFlg = true;
        SComEventThread thrd = new SComEventThread(this, reqBO);
        thrd.start();

        // 対応完了者を登録します。
        setTaiouEndInfo();

        // CWK2-0123 PT2削除開始
        // CWK2-0015 FC 追加開始
//        disposeInstance();
        // CWK2-0015 FC 追加終了
        // CWK2-0123 PT2削除終了
    }

    /**
     * <p>[概 要] 閉じるボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseButton 閉じるボタン
     */
    private BaseButton getButton8() {
        if (button8 == null) {
            button8 = new BaseButton();
            button8.setLocation(590, 630);
            button8.setText("閉じる");
            // CWK2-0123 PT2 修正開始
//            // CWK2-0015 FC 追加開始
            button8.addActionListener(new CloseButtonActionAdapter(this));
//            button8.addActionListener(new CloseButtonActionAdapter(this) {
//                public void actionPerformed(ActionEvent e) {
//                    disposeInstance();
//                    super.actionPerformed(e);
//                }
//            });
//            // CWK2-0015 FC 追加終了
            // CWK2-0123 PT2 修正終了
        }
        return button8;
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param iconifiedFlag フラグ
     */
    protected SupportHistoryEntryCL(boolean iconifiedFlag) {
        super(iconifiedFlag);
    }

    // CWK2-0082 MA 追加開始
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] CWK2-0082 MA 対応により追加。</p>
     * @param newTaiouNo 対応番号
     */
    protected SupportHistoryEntryCL(String newTaiouNo) {
        super(true);
        initialize();
        taiouNo = newTaiouNo;
    }
    // CWK2-0082 MA 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SupportHistoryEntryCL() {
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
        this.setFunctionId(FUNCTION_ID);

        // タイトル
        this.setTitle(FUNCTION_NAME);
        this.setContentPane(getMainPanel());

        // 実行時及び本番環境ではコメントアウト(VisualEditor編集用)
        // this.setSize(715, 690);
        // 実行時及び本番環境ではコメント解除(実行時及び本番環境用)
        //IV-V1-2-1 修正行
        // this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 715, 695));
        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 715 + GraphicsUtil.WINDOW_MARGIN_LEFT
             + GraphicsUtil.WINDOW_MARGIN_RIGHT, 695 + GraphicsUtil.WINDOW_MARGIN_TOP + GraphicsUtil.WINDOW_MARGIN_BOTTOM));

        // ボタン非活性
        button6.setEnabled(false);
        button7.setEnabled(false);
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

            mainPanel.add(getPanel1(), null);
            mainPanel.add(getPanel2(), null);
            mainPanel.add(getPanel3(), null);
            mainPanel.add(getPanel4(), null);

            mainPanel.add(getLabel20(), null);
            mainPanel.add(getnaiyouTextArea(), null);
            mainPanel.add(getButton6(), null);
            mainPanel.add(getText13(), null);

            mainPanel.add(getButton7(), null);
            mainPanel.add(getButton8(), null);

            mainPanel.add(getLabel12(), null);
            mainPanel.add(getContactDirectionComboBox(), null);
            mainPanel.add(getLabel13(), null);
            mainPanel.add(getContactMethodComboBox(), null);
            mainPanel.add(getLabel14(), null);
            mainPanel.add(getContactResultComboBox(), null);
            mainPanel.add(getLabel15(), null);
            mainPanel.add(getNGFactorComboBox(), null);

        }
        return mainPanel;
    }

    /**
     * <p>[概 要] 対応番号パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応番号パネル
     */
    private BasePanel getPanel1() {
        if (panel1 == null) {
            panel1 = new BasePanel();
            panel1.setLayout(null);
            BaseTitledBorder tb = new BaseTitledBorder("");
            panel1.setBorder(tb);
            panel1.setBounds(10, 10, 690, 40);

            panel1.add(getLabel1(), null);
            panel1.add(getText1(), null);

            panel1.add(getLabel2(), null);
            panel1.add(getSupportTypeComboBox(), null);

        }
        return panel1;
    }

    /**
     * <p>[概 要] 対応日時パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応日時パネル
     */

    private BasePanel getPanel2() {
        if (panel2 == null) {
            panel2 = new BasePanel();
            panel2.setLayout(null);
            BaseTitledBorder tb = new BaseTitledBorder("");
            panel2.setBorder(tb);
            panel2.setBounds(10, 60, 690, 50);

            panel2.add(getLabel3(), null);
            panel2.add(getCalendarDialog(), null);
            panel2.add(getLabel6(), null);

            panel2.add(getLabel4(), null);
            panel2.add(gettaioDateHHSpinner(), null);

            panel2.add(getLabel5(), null);
            panel2.add(gettaioDateMMSpinner(), null);
        }

        return panel2;
    }

    /**
     * <p>[概 要] 対応先パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応先パネル
     */

    private BasePanel getPanel3() {
        if (panel3 == null) {
            panel3 = new BasePanel();
            panel3.setLayout(null);
            BaseTitledBorder tb = new BaseTitledBorder("対応先");
            panel3.setBorder(tb);
            panel3.setBounds(10, 120, 690, 190);

            panel3.add(getLabel7(), null);
            panel3.add(getText3(), null);
            panel3.add(getButton2(), null);

            panel3.add(getLabel8(), null);
            panel3.add(getText4(), null);

            panel3.add(getLabel9(), null);
            panel3.add(getText5(), null);
            
            // IV-V1-2-1 削除開始
            // panel3.add(getButton3(), null);
            // IV-V1-2-1 削除終了
            
            panel3.add(getLabel10(), null);
            panel3.add(getText6(), null);

            panel3.add(getLabel11(), null);
            panel3.add(getText7(), null);

        }

        return panel3;
    }

    /**
     * <p>[概 要] 対応元パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応元パネル
     */

    private BasePanel getPanel4() {
        if (panel4 == null) {
            panel4 = new BasePanel();
            panel4.setLayout(null);
            BaseTitledBorder tb = new BaseTitledBorder("対応元");
            panel4.setBorder(tb);
            panel4.setBounds(10, 350, 690, 155);

            panel4.add(getLabel16(), null);
            panel4.add(getText8(), null);
            panel4.add(getButton4(), null);

            panel4.add(getLabel17(), null);
            panel4.add(getText9(), null);

            panel4.add(getLabel18(), null);
            panel4.add(getText10(), null);

            panel4.add(getLabel19(), null);
            panel4.add(getText11(), null);

        }
        return panel4;
    }

    /**
     * <p>[概要]サーバからのメッセージ受信通知を受けます。</p>
     * <p>[詳細]特にありません。</p>
     * <p>[備考]特にありません。</p>
     * @param message メッセージ。
     */

    public void receiveMessage(ICsMessage message) {
        if (message != null) {

            int desType = reqBO.getDesisionType();
            resBO = (SupportEntryResBO) message;

            // 画面の初期表示
            if (desType == AbstractSupportRequestMsgBO.DESISION_TYPE_P_1) {
                if (resBO.isProcessResultError()) {
                    endFlg = true;
                    // データ存在しない場合
                    if (SEARCH_RESULT_ZERO.equals(resBO.getDialogMessageId())
                            || SEARCH_RESULT_NOTEXIST.equals(resBO.getDialogMessageId())
                            || SEARCH_RESULT_DELETED.equals(resBO.getDialogMessageId())) {
                        dialogKind = DIALOG_KIND_NODATA;
                    }
                    return;
                }
                // 初期データを表示します。
                endFlg = false;
                showInitData();
            } else if (desType == AbstractSupportRequestMsgBO.DESISION_TYPE_P_2) {
                if (resBO.isProcessResultError()) {
                    endFlg = true;
                    // データ存在しない場合
                    if (SEARCH_RESULT_ZERO.equals(resBO.getDialogMessageId())
                            || SEARCH_RESULT_NOTEXIST.equals(resBO.getDialogMessageId())
                            || SEARCH_RESULT_DELETED.equals(resBO.getDialogMessageId())) {
                        dialogKind = DIALOG_KIND_NODATA;
                    }
                    return;
                }
                // 更新処理完了後、関連ファイルリストをクリアします。
                endFlg = false;
                String msgId = null;
                String msgNaiyo = null;

                // 登録結果OK→メッセージ表示、終了
                if (paramCp.getTaiouId() == NullValueConstants.LONG_NULL) {
                    if (resBO.getBasicNewFlg() == SupportEntryResBO.BASIC_NEW_FLG_ON) {
                        msgId = TOUROKU_BASIC_DIALOG;
                    } else {
                        msgId = TOUROKU_HISTORY_DIALOG;
                    }
                    msgNaiyo = resBO.getTaiouNo();

                    SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
                    dialog = BaseDialog.createDialog(this,
                            this.getTitle(),
                            sdf.format(new Date()),
                            DialogConstants.BUTTON_KIND_OK,
                            DialogConstants.MESSAGE_KIND_INFORMATION,
                            msgId,
                            new String[] {msgNaiyo});

                    // ダイアログを表示します。
                    dialogKind = DIALOG_KIND_REGOK;
                    dialogShowFlag = true;
                } else {
                    // 画面を閉じます。
                    closeActionPerformed();
                    // 対応一覧画面の再表示
                    if (parentFrame != null && parentFrame.isDisplayable()) {
                        if (parentFrame instanceof SupportInfoCL) {
                            ((SupportInfoCL) parentFrame).doRefreshAction();
                        }
                    }
                }
            }
        }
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

        // 画面間パラメータを格納
        parentFrame = newParentFrame;
        if (newParameter != null) {
            paramCp = (SupportEntryCP) newParameter;

            // 東西識別区分を取得します。
            if (paramCp.getOpcSbtCd() != NullValueConstants.INT_NULL) {
                opcKbn = paramCp.getOpcSbtCd();
            } else {
                opcKbn = Integer.parseInt(ClientCommonInfo.getInstance().getConnOpcKbn());
            }

            // データBOの取得
            if (paramCp.getEntryData() != null) {
                initDataBO = paramCp.getEntryData();
            }

            // 情報表示処理実行
            getInitData();

            // ボタン活性
            button6.setEnabled(true);
            button7.setEnabled(true);
        }
    }

    /**
     * <p>[概 要] 初期データ取得を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */

    private void getInitData() {

        // 電文ＩＤをセット
        reqBO.setMessageId(MESSAGE_ID);

        // 処理区分をセット
        reqBO.setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_1);

        // 東西ＯＰＣ識別ＣＤをセット
        reqBO.setOpcSbtCd(opcKbn);

        // 送信元機能名をセット
        reqBO.setSenderFunctionName(this.getTitle());

        // 送信機能IDをセット
        reqBO.setSenderFunctionId(FUNCTION_ID);

        // 対応基本IDをセット
        reqBO.setTaiouId(paramCp.getTaiouId());

        // 対応履歴IDをセット
        reqBO.setTaiouRid(paramCp.getTaiouRid());

        // 呼び出し画面を設定
        reqBO.setCallOrigin(SupportEntryReqBO.CALL_ORIGIN_TAIOU_R);

        // 対応情報要求種別CD
        reqBO.setReqSbtCd(SupportInfoReqSbtCdConstants.INSERT_R);

        // 表示情報取得処理を非同期で行うスレッド
        endFlg = true;
        SComEventThread thrd = new SComEventThread(this, reqBO);
        thrd.start();
    }

    /**
     * <p>[概 要] 初期データ表示を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */

    private void showInitData() {
        // コンボボックスデータBOを作成します。
        SupportEntryComboBO comboBO = resBO.getComboData();

        // データBOの取得
        if (resBO.getEntryData() != null) {
            initDataBO = resBO.getEntryData();
            wkDataBO = resBO.getWkData();
        }

        // 対応区分リスト
        List supportTypeList = comboBO.getSupportTypeList();
        // 連絡手段リスト
        List contactMethodList = comboBO.getContactMethodList();
        // 連絡結果リスト
        List contactResultList = comboBO.getContactResultList();
        // NG要因リスト
        List nGFactorList = comboBO.getNGFactorList();

        // 対応区分
        supportTypeComboBox.removeAllBaseComboBoxItem();

        // 連絡票235 追加開始
        // xmlリストから取得したvalueを格納リスト
        List excldarylst = new ArrayList();

        // xmlファイルのデータを取得するためにXMLファイルを管理するクラスを呼び出します
        try {
            excldarylst = ReadComboValueManager.getXmlVal(this, XMLNAME, null);
        } catch (ComwareConfigAccessException e) {
            // ファイルアクセスに失敗した場合、
            // ダイアログを出力してファイルを読み込まないで処理を進める
            SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
            dialog = BaseDialog.createDialog(this, this.getTitle(), sdf.format(new Date()),
                    DialogConstants.BUTTON_KIND_OK, DialogConstants.MESSAGE_KIND_ERROR,
                    FILE_READ_ERROR, MSG_FILE_NAME);
            dialog.showDialog();
        }
        // 連絡票235 追加終了

        String taiouKbn = "";
        if (initDataBO != null && initDataBO.getTaiouKbn() != NullValueConstants.INT_NULL) {
            taiouKbn = Integer.toString(initDataBO.getTaiouKbn());
        }
        // 初期表示させる項目がコンボボックスの上から何番目かを表す。
        int idx = 0;
        // 連絡票235 追加開始
        // 初期表示の対応区分がDBの対応区分と一致した時にtrueになります。
        boolean selectflg = false;
        // 初期表示させる対応区分がない場合、
        // 初期表示する対応区分の位置を調整する必要が無いためselectflgをtrueにます。
        if (taiouKbn.isEmpty()) {
            selectflg = true;
        }
        // 連絡票235 追加終了
        if (supportTypeList != null && supportTypeList.size() > 0) {
            supportTypeComboBox.addBaseComboBoxItem(new BaseComboBoxItem("", ""));
            // DBから取得した対応区分の数分繰り返す
            for (int i = 0; i < supportTypeList.size(); i++) {
                Map wkMap = (Map) supportTypeList.get(i);
                String cd = wkMap.get("CD").toString();
                String nm = wkMap.get("NM").toString();
                // 初期表示させる対応区分CDがDBから取得した対応区分と一致した場合、
                // コンボボックスに初期表示する対応区分の位置を調整する。
                if (taiouKbn.equals(cd)) {
                // 連絡票235 修正開始
                    //idx = i + 1;
                    ++idx;
                    selectflg = true;
                // コンボボックスに表示させない対応区分であるか判定します。
                } else if (excldarylst.contains(cd)) {
                    // 表示させない対応区分はコンボボックスに追加せずに次へいきます。
                    continue;
                // まだ初期表示させる対応区分が存在しない場合、
                // コンボボックスに初期表示する対応区分の位置を調整する。
                } else if (!selectflg) {
                    ++idx;
                }
                // 連絡票235 修正終了
                // コンボボックスに表示対象の対応区分を追加
                supportTypeComboBox.addBaseComboBoxItem(new BaseComboBoxItem(nm,
                        cd));
            }
            // 連絡票235 追加開始
            // 初期表示させる対応区分がDBに存在しなかった場合、初期表示の対応区分を空欄に設定
            if (!selectflg) {
                idx = 0;
            }
            // 連絡票235 追加終了
            
            // 初期表示の対応区分を設定
            supportTypeComboBox.setSelectedIndex(idx);
        }

        // 連絡方向コンボボックス
        contactDirectionComboBox.removeAllBaseComboBoxItem();
        contactDirectionComboBox.addBaseComboBoxItem(new BaseComboBoxItem("",
                "" + RenrakuDomConstants.INIT));
        contactDirectionComboBox.addBaseComboBoxItem(new BaseComboBoxItem("↑",
                "" + RenrakuDomConstants.LEFT));
        contactDirectionComboBox.addBaseComboBoxItem(new BaseComboBoxItem("↓",
                "" + RenrakuDomConstants.RIGHT));
        int renDirct = initDataBO.getRenrakuDom();
        idx = 0;
        if (renDirct == RenrakuDomConstants.LEFT) {
            idx = 1;
        } else if (renDirct == RenrakuDomConstants.RIGHT) {
            idx = 2;
        }
        contactDirectionComboBox.setSelectedIndex(idx);

        // 連絡手段コンボボックス
        int renrakuSCd = initDataBO.getRenrakusCd();
        idx = 0;
        contactMethodComboBox.removeAllBaseComboBoxItem();
        if (contactMethodList != null && contactMethodList.size() > 0) {
            contactMethodComboBox.addBaseComboBoxItem(new BaseComboBoxItem("",
                    ""));
            for (int i = 0; i < contactMethodList.size(); i++) {
                Map wkMap = (Map) contactMethodList.get(i);
                String cd = wkMap.get("CD").toString();
                String nm = wkMap.get("NM").toString();
                if (renrakuSCd == Integer.parseInt(cd)) {
                    idx = i + 1;
                }
                contactMethodComboBox.addBaseComboBoxItem(new BaseComboBoxItem(nm,
                        cd));
            }
            contactMethodComboBox.setSelectedIndex(idx);
        }
        // 連絡結果コンボボックス
        int renrakuKeka = initDataBO.getRenrakuKeka();
        idx = 0;
        contactResultComboBox.removeAllBaseComboBoxItem();
        if (contactResultList != null && contactResultList.size() > 0) {
            contactResultComboBox.addBaseComboBoxItem(new BaseComboBoxItem("",
                    ""));
            for (int i = 0; i < contactResultList.size(); i++) {
                Map wkMap = (Map) contactResultList.get(i);
                String cd = wkMap.get("CD").toString();
                String nm = wkMap.get("NM").toString();
                if (renrakuKeka == Integer.parseInt(cd)) {
                    idx = i + 1;
                }
                contactResultComboBox.addBaseComboBoxItem(new BaseComboBoxItem(nm,
                        cd));
            }
            contactResultComboBox.setSelectedIndex(idx);
        }

        // ＮＧ要因コンボボックス
        String ngYouin = initDataBO.getNgYouin();
        idx = 0;
        nGFactorComboBox.removeAllBaseComboBoxItem();
        if (nGFactorList != null && nGFactorList.size() > 0) {
            nGFactorComboBox.addBaseComboBoxItem(new BaseComboBoxItem("", ""));
            for (int i = 0; i < nGFactorList.size(); i++) {
                Map wkMap = (Map) nGFactorList.get(i);
                String cd = wkMap.get("CD").toString();
                String nm = wkMap.get("NM").toString();
                if (ngYouin != null && nm.equals(ngYouin)) {
                    idx = i + 1;
                }
                nGFactorComboBox.addBaseComboBoxItem(new BaseComboBoxItem(nm,
                        cd));
            }
            nGFactorComboBox.setSelectedIndex(idx);
        }
        // 連絡結果とNG要因の整合性をとるため
        combChgContactResultActionPerformed();

        // 対応番号
        text1.setText(initDataBO.getTaiouNo());

        // 対応日時（基本登録から遷移した場合、対応日時＝発生日時、
        // それ以外の場合初期表示＝現在日時 2005/07/16 唐）
        Timestamp taiouMdt = initDataBO.getTaiouMdt();
        if (taiouMdt == null) {
            taiouMdt = new Timestamp((new Date()).getTime());
        }
        gCalendar.setTime(taiouMdt);
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd");

        // 対応日時（年月日）
        calendarDialog.setDate(dateFormat.format(taiouMdt));
        // 対応日時（時）
        taioDateHHSpinner.setValue(new Integer(gCalendar.get(Calendar.HOUR_OF_DAY)));
        // 対応日時（分）
        taioDateMMSpinner.setValue(new Integer(gCalendar.get(Calendar.MINUTE)));

        // ユーザコード（対応先）
        text3.setText("");

        // 会社名（対応先）
        text4.setText(initDataBO.getAudiCompNm());

        // 部署名（対応先）
        text5.setText(initDataBO.getAudiBumnNm());

        // 担当者名（対応先）
        text6.setText(initDataBO.getAudiTaioTaNm());

        // 連絡番号（対応先）
        text7.setText(initDataBO.getAudiTel());

        // ユーザコード（対応元）
        text8.setText("");

        ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();
        if (initDataBO != null && initDataBO.getTaiouNm() != null
                && initDataBO.getTaiouNm().length() > 0) {
            // 会社名（対応元）
            text9.setText(initDataBO.getJisya());
            // 部署名（対応元）
            text10.setText(initDataBO.getJibmn());
            // 担当者名（対応元）
            text11.setText(initDataBO.getTaiouNm());
        } else {
            if (clientInfo.isPersonalized()) {
                // 会社名（対応元）
                text9.setText(clientInfo.getCompanyNm());
                // 部署名（対応元）
                text10.setText(clientInfo.getBusyoNm());
                // 担当者名（対応元）
                text11.setText(clientInfo.getPersonalUserName());
            } else {
                // キャッシュエリアより対応完了者情報を取得
                CacheObject co = CacheObject.getInstance();
                SupportEndCP endCp = (SupportEndCP) co.getAttribute(ClientUtil.SUPPORT_END_BO);
                if (endCp != null) {
                    // 会社名（対応元）
                    text9.setText(endCp.getTaiouEndKnm());
                    // 部署名（対応元）
                    text10.setText(endCp.getTaiouEndBnm());
                    // 担当者名（対応元）
                    text11.setText(endCp.getTaiouEndNm());
                }
            }
        }

        // 対応内容
        naiyouTextArea.setText(initDataBO.getTaiouNaiyo());

        // 関連ファイル
        int fileNum = initDataBO.getTempFileNum();
        if (fileNum > 0) {
            text13.setText("有り");
        }
    }

    /**
     * <p>[概 要] ユーザ検索を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param idx 上下区分
     */

    private void getUserData(int idx) {

        // サーバエラーを無視します。
        endFlg = false;

        // 端末共通情報を取得
        String uid = "";
        if (idx == 1) {
            uid = trimAll(text3.getText());
        } else {
            uid = trimAll(text8.getText());
        }

        if (uid == null || uid.trim().length() == 0) {
            return;
        }

        ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();

        // 認証APIを取得
        SSOFacade ssof = SSOFacade.getInstance(clientInfo.getAccessTicket());
        // CWK2-0082 MA 修正開始
//        Map userInf = ssof.getAttribute(uid, clientInfo.getAccessTicket());
//
//        if (userInf != null) {
//            // ユーザIDを設定
//            String cpnm = (String) userInf.get(ClientUtil.ATTR_COMPANY_NM);
//            String bsnm = (String) userInf.get(ClientUtil.ATTR_BUSYO_NM);
//            String ttnm = (String) userInf.get(ClientUtil.ATTR_USER_NAME);
//
//            // 対応先情報
//            if (idx == 1) {
//                text4.setText(cpnm);
//                text5.setText(bsnm);
//                text6.setText(ttnm);
//
//                // 対応元情報
//            } else {
//                text9.setText(cpnm);
//                text10.setText(bsnm);
//                text11.setText(ttnm);
//            }
//        }
        if (ssof != null) {
            Map userInf = ssof.getAttribute(uid, clientInfo.getAccessTicket());

            if (userInf != null) {
                // ユーザIDを設定
                String cpnm = (String) userInf.get(ClientUtil.ATTR_COMPANY_NM);
                String bsnm = (String) userInf.get(ClientUtil.ATTR_BUSYO_NM);
                String ttnm = (String) userInf.get(ClientUtil.ATTR_USER_NAME);

                // 対応先情報
                if (idx == 1) {
                    text4.setText(cpnm);
                    text5.setText(bsnm);
                    text6.setText(ttnm);

                    // 対応元情報
                } else {
                    text9.setText(cpnm);
                    text10.setText(bsnm);
                    text11.setText(ttnm);
                }
            } else {
                // 認証API 情報取得エラー時
                showApiErrorDialog();
            }
        } else {
            // 認証API 情報取得エラー時
            showApiErrorDialog();
        }
        // CWK2-0082 MA 修正終了
    }

    /**
     * <p>[概 要] 子画面から遷移パラメータを受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param cp 結果
     */

    public void relatedFileCallBack(RelatedFileCP cp) {
        if (cp != null) {
            // 関連ファイル数をセットします。
            relatedFile.setFileCount(cp.getFileCount());
            // 関連パースをセットします。
            relatedFile.setTempFilePath(cp.getTempFilePath());
            // 削除ファイルリストをセットします。
            relatedFile.setDelFileRId(cp.getDelFileRId());
            // CWK2-0122SI4 修正開始
            // 関連ファイル名をセットします。
            relatedFile.setTempFileName(cp.getTempFileName());
            // CWK2-0122SI4 修正終了
            if (relatedFile.getFileCount() > 0) {
                text13.setText("有り");
            } else {
                text13.setText("");
            }
        }
    }

    /**
     * <p>[概 要] 対応先検索子画面から遷移パラメータを受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDelivList 結果
     */
    public void coressShareSrchCallBack(List newDelivList) {
      // IV-V1-2-1 削除開始
//        delivListCoress = newDelivList;
//        // 戻り値が取得できた場合、戻り値を設定します。
//        if (delivListCoress.size() > 0) {
//            CoressShareSrchCP coressDataCp = (CoressShareSrchCP) delivListCoress.get(0);
//
//            if (MHH.isDebug()) {
//                MHH.debug("対応先検索戻りパラメータ:" + coressDataCp.toString());
//            }
//            // 対応先検索リストを該当画面に設定
//            // 対応先会社名を設定します。
//            text4.setText(coressDataCp.getKaishaCd());
//            // 対応先部署名を設定します。
//            text5.setText(coressDataCp.getBushoNm());
//            // 対応先担当者名を設定します。
//            text6.setText(coressDataCp.getTantouNm());
//            // 対応先連絡番号を設定します。
//            text7.setText(coressDataCp.getTelno());
//        }
     // IV-V1-2-1 削除終了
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

            // ダイアログを表示します。
            dialog.showDialog();
            return true;
        }
        return false;
    }

    // CWK2-0082 MA 追加開始
    /**
     * <p>[概 要] 認証API 情報取得エラー時に表示するダイアログです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] CWK2-0082 MA 対応により追加。</p>
     */
    private void showApiErrorDialog() {
        SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");

        BaseDialog apiDialog = null;
        apiDialog = BaseDialog.createDialog(
                this,
                this.getTitle(),
                sdf.format(new Date()),
                DialogConstants.BUTTON_KIND_OK,
                DialogConstants.MESSAGE_KIND_WARNING,
                API_GETINFOMATION_ERROR);
        apiDialog.showDialog();
    }
    // CWK2-0082 MA 追加終了

    /**
     * <p>[概 要] 対応完了者情報を保存します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void setTaiouEndInfo() {
        // 端末情報で、個人ユーザかどうかを判断します。
        ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();
        if (clientInfo.isPersonalized()) {
            return;
        }

        // 対応完了者情報保存
        CacheObject co = CacheObject.getInstance();
        SupportEndCP taiouEndCP = new SupportEndCP();

        // 担当者名（対応元）をセット
        String wkStr = trimAll(text11.getText());
        if (wkStr != null && wkStr.trim().length() > 0) {
            taiouEndCP.setTaiouEndNm(wkStr.trim());
        } else {
            taiouEndCP.setTaiouEndNm(null);
        }
        // 部署名（対応元）をセット
        wkStr = trimAll(text10.getText());
        if (wkStr != null && wkStr.trim().length() > 0) {
            taiouEndCP.setTaiouEndBnm(wkStr.trim());
        } else {
            taiouEndCP.setTaiouEndBnm(null);
        }
        // 会社名（対応元）をセット
        wkStr = trimAll(text9.getText());
        if (wkStr != null && wkStr.trim().length() > 0) {
            taiouEndCP.setTaiouEndKnm(wkStr.trim());
        } else {
            taiouEndCP.setTaiouEndKnm(null);
        }
        co.setAttribute(ClientUtil.SUPPORT_END_BO, taiouEndCP);
    }

    /**
     * <p>[概 要] エラーログを出します。</p>
     * <p>[詳 細] Exceptionを受け取りファイルに出力します。</p>
     * <p>[備 考] 例外ありのFATAL ERRORを出力します。</p>
     * @param e Exception（エラー）
     * @param messageId メッセージID
     */
    private void fatalErrorLog(Exception e, String messageId) {
        // ログ出力
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
        logHelper.setMessageId(messageId);
        logHelper.setException(e);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] Stringの半角、全角スペースをTrimして返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param string Trim変換したいString
     * @return Trim後値
     */
    private String trimAll(String string) {
        String rtn = null;
        if (string != null) {
            rtn = StringUtil.rtrim(StringUtil.ltrim(string));
            if (rtn == null || rtn.length() == 0) {
                rtn = null;
            }
        }
        return rtn;
    }

    /**
     * <p> [概 要] このクラスのインスタンスを返します。</p>
     * <p> [詳 細] このクラスのインスタンスはこのメソッドでのみ取得可能です。</p>
     * <p> [備 考] CWK2-0075 PT2対応により追加。</p>
     * @param taiouNo 対応番号
     * @return このクラスのインスタンス
     */
    public static SupportHistoryEntryCL getInstance(String taiouNo) {
        taiouNoList.add(taiouNo);
        // CWK2-0082 MA 修正行
//        return new SupportHistoryEntryCL();
        return new SupportHistoryEntryCL(taiouNo);
    }

    /**
     * <p> [概 要] 対応番号のインスタンスが作成されているかどうかを判定します。</p>
     * <p> [詳 細] 特にありません。</p>
     * <p> [備 考] CWK2-0075 PT2対応により追加。</p>
     * @param taiouNo 対応番号
     * @return このクラスのインスタンスが作成されているかを表すフラグ
     */
    public static boolean isExistInstance(String taiouNo) {
        for (Iterator i = taiouNoList.iterator(); i.hasNext();) {
            String taiouNo1 = (String)i.next();
            if (taiouNo.equals(taiouNo1)) {
                return true;
            }
        }
        return false;
    }

    /**
     * <p> [概 要] 対応番号のインスタンスが作成されている場合、警告メッセージを返します。</p>
     * <p> [詳 細] 特にありません。 </p>
     * <p> [備 考] CWK2-0075 PT2対応により追加。 </p>
     * @param taiouNo 対応番号
     * @return 警告メッセージId
     */
    public static String[] getAlarmMessageId(String taiouNo) {
        String[] msgId = new String[] {"", ""};
        if (isExistInstance(taiouNo)) {

            msgId[0] = DIFFERENT_ERROR;
        }
        return msgId;
    }

    /**
     * <p> [概 要] 対応番号のインスタンスを開放します。</p>
     * <p> [詳 細] 特にありません。 </p>
     * <p> [備 考] CWK2-0075 PT2対応により追加。</p>
     */
    public void disposeInstance() {
        // CWK2-0123 PT2 修正開始
//        int i = taiouNoList.indexOf(text1.getText());
//        taiouNoList.remove(i);
        // CWK2-0082 MA 修正行
//        taiouNoList.remove(text1.getText());
        taiouNoList.remove(taiouNo);
        // CWK2-0123 PT2 修正終了
    }

    /**
     * <p> [概 要] このクラスのインスタンスを返します。</p>
     * <p> [詳 細] このクラスのインスタンスはこのメソッドでのみ取得可能です。</p>
     * <p> [備 考] CWK2-0015 FC 対応により追加。</p>
     *             CWK2-0075 PT2対応により削除。</p>
     * @return このクラスのインスタンス
     */
//    public static SupportHistoryEntryCL getInstance() {
//        // インスタンスが作成されていなければ新たに作成する。
//        if (!isExistInstance()) {
//            SupportHistoryEntryCL.thisInstance = new SupportHistoryEntryCL();
//        }
//
//        return thisInstance;
//    }

    /**
     * <p> [概 要] このクラスのインスタンスが作成されているかどうかを判定します。</p>
     * <p> [詳 細] 特にありません。</p>
     * <p> [備 考] CWK2-0015 FC 対応により追加。</p>
     *             CWK2-0075 PT2対応により削除。</p>
     * @return このクラスのインスタンスが作成されているかを表すフラグ
     */
//    public static boolean isExistInstance() {
//        return thisInstance == null ? false : true;
//    }

    /**
     * <p> [概 要] このクラスのインスタンスが作成されている場合、警告メッセージを返します。</p>
     * <p> [詳 細] 特にありません。 </p>
     * <p> [備 考] CWK2-0015 FC 対応により追加。 </p>
     *             CWK2-0075 PT2対応により削除。</p>
     * @return 警告メッセージId
     */
//    public static String[] getAlarmMessageId() {
//        String[] msgId = new String[] { "", ""};
//        if (isExistInstance()) {
//
//            msgId[0] = DIFFERENT_ERROR;
//        }
//        return msgId;
//    }

    /**
     * <p> [概 要] このクラスのインスタンスを開放します。</p>
     * <p> [詳 細] 特にありません。 </p>
     * <p> [備 考] CWK2-0015 FC 対応により追加。</p>
     *             CWK2-0075 PT2対応により削除。</p>
     */
//    public static void disposeInstance() {
//        thisInstance = null;
//    }
}

/*
 * $Log: SupportHistoryEntryCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */

