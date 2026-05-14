package jp.co.ntt_f.ops.client.support.support.supportcontact.makercontactlist;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;

import javax.swing.AbstractButton;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.SwingUtilities;

import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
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
// IV-V1-2-1 修正行
// import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
// CWK2-0051 PT2 追加行
import jp.co.ntt_f.ops.client.common.transitioncontrol.AlreadyCreatedException;
// CWK2-0050 PT2 追加行
import jp.co.ntt_f.ops.client.common.transitioncontrol.FrameFactory;
// CWK2-0051 PT2 追加行
import jp.co.ntt_f.ops.client.common.transitioncontrol.TransitionException;
import jp.co.ntt_f.ops.client.support.base.AbstractSupportFrame;
import jp.co.ntt_f.ops.client.support.common.IMessageReceiver;
import jp.co.ntt_f.ops.client.support.common.IParameterReceiver;
import jp.co.ntt_f.ops.client.support.common.SComEventThread;
import jp.co.ntt_f.ops.client.support.common.SComFomatter;
import jp.co.ntt_f.ops.client.support.common.SComTableRowGroupActionListener;
import jp.co.ntt_f.ops.client.support.common.StringSplitter;
import jp.co.ntt_f.ops.client.support.contact.contactlist.contactlist.ContactListCL;
import jp.co.ntt_f.ops.client.support.contact.contactlist.contactlist.ContactListCP;
import jp.co.ntt_f.ops.client.support.support.supportcontact.faxcontact.FaxContactCL;
import jp.co.ntt_f.ops.client.support.support.supportcontact.faxcontact.FaxContactCP;
import jp.co.ntt_f.ops.client.support.support.supportcontact.faxcontact.FaxTransmissionInfo;
import jp.co.ntt_f.ops.client.support.support.supportcontact.mailcontact.MailContactCL;
import jp.co.ntt_f.ops.client.support.support.supportcontact.mailcontact.MailContactCP;
import jp.co.ntt_f.ops.client.support.support.supportcontact.mailcontact.MailTransmissionInfo;
import jp.co.ntt_f.ops.client.support.support.supportcontact.telcontactmaker.TelContactMakerCL;
import jp.co.ntt_f.ops.client.support.support.supportcontact.telcontactmaker.TelContactMakerCP;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.RenrakuKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.SupportRenrakuKbnCdConstants;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.common.SComContactHeaderGetResBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.makercontactlist.MakerContactListReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.makercontactlist.MakerContactListResBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

// IV-V1-2-1 削除開始
// import com.klg.jclass.table.JCCellRange;
// import com.klg.jclass.table.JCTableEnum;
// IV-V1-2-1 削除終了

/**
 * <p>[概 要] メーカ連絡先一覧画面です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1, WebLogic 14.1.2</p>
 * <p>[履 歴] 2006/04/25 CWK2-0176 SI4 対応。
 *            2006/05/08 CWK2-0210 SI4 対応。
 *            2006/05/08 CWK2-0215 SI4 対応。
 *            2006/05/09 CWK2-0221 SI4 対応。
 *            2006/05/22 CWK2-0145 SI4 対応。
 *            2006/05/30 CWK2-0071 FC, CWK2-0072 FC, CWK2-0073 FC 対応。
 *            2006/06/27 CWK2-0050 PT2 対応。
 *            2006/07/04 CWK2-0051 PT2 対応。
 *            2006/07/10 CWK2-0003 PT3 対応。
 *            2006/08/31 CWK2-0077MA 対応。
 *            2006/09/20 CWK2-0170MA 対応。
 *            2007/02/13 v2_2-25 変更。
 *            2026/03/11 IV-V1-2-1 削除</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 唐 俊輝 初版
 * @author 2006/04/25 辻本 雅章 CWK2-0176 SI4
 * @author 2006/05/08 辻本 雅章 CWK2-0210 SI4
 * @author 2006/05/08 辻本 雅章 CWK2-0215 SI4
 * @author 2006/05/09 森 美也子 CWK2-0221 SI4
 * @author 2006/05/22 辻本 雅章 CWK2-0145 SI4
 * @author 2006/05/30 辻本 雅章 CWK2-0071 FC, CWK2-0072 FC, CWK2-0073 FC
 * @author 2006/06/27 和泉 龍   CWK2-0050 PT2
 * @author 2006/07/04 西村 正英 CWK2-0051 PT2
 * @author 2006/07/10 山口 優   CWK2-0051 PT2
 * @author 2006/08/31 内海 淳 CWK2-0077MA 対応
 * @author 2006/09/20 武正 貴嗣 CWK2-0170MA 対応
 * @author 2007/02/13 松島 寿   v2_2-25 変更
 * @author 2026/03/11 久保田 萌美 IV-V1-2-1 削除
 */
public class MakerContactListCL extends AbstractSupportFrame implements
        IMessageReceiver, IParameterReceiver {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MakerContactListCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 機能IDに画面IDを設定します。
     */
    private static final String FUNCTION_ID = "F020500";

    // CWK2-0050 PT2 削除開始
//    /**
//     * 閉じるの確認のダイアログのメッセージＩＤです。
//     */
//    private static final String CLOSE_QUESTION_DIALOG = "CF25002";
    // CWK2-0050 PT2 削除終了

    /**
     * パラメータ不正の場合、ダイアログのメッセージＩＤです。
     */
    private static final String PARAM_ERROR_DIALOG = "CF25003";

    /**
     * 機能名に画面名を設定します。
     */
    private static final String FUNCTION_NAME = "メーカ連絡先一覧";

    /**
     * メッセージIDです。
     */
    private static final String MESSAGE_ID = "BF2104";

    /**
     * テーブルカラムヘッダ名称です。
     */
    public static final String[][] TABLE_COLUMN_HEDAER =
            {{"選択", "連　　絡　　先", "情報連絡状況", "", "", "", "", "情報配信状況", "", ""},
             {"", "", "連絡日時", "連絡結果", "連絡相手名", "連絡内容", "", "配信日時",
                    "配信手段", "配信結果"},
             {"", "", "", "", "", "", "", "", "", ""}
            };

    /**
     * カラムの幅です。
     */
    // CWK2-0071 FC, CWK2-0072 FC 修正開始
//    private static final int[] COLUMN_WIDTH = {30, 370, 90, 105, 380, 250, 60, 80, 80, 105};
    private static final int[] COLUMN_WIDTH = {30, 370, 72, 108, 192, 246, 24, 72, 60, 60};
    // CWK2-0071 FC, CWK2-0072 FC 修修正終了

    /**
     * テーブルカラムヘッダの数です。
     */
    private static final int TABLE_COLUMN_SIZE = 10;

    // CWK2-0050 PT2 削除開始
//    /**
//     * 表示可能最大行数です。
//     */
//    private static final int MAX_TABLE_ROW = 100;
    // CWK2-0050 PT2 削除終了

    /**
     * データ追加時の改行数です。
     */
    private static final int INCREMENT_GAP = 3;

    /**
     * テーブル行の高さです。
     */
    private static final int TABLE_ROW_HEIGHT = 21;

    // CWK2-0050 PT2 削除開始
//    /**
//     * 親画面です。
//     */
//    private AbstractFrame parentFrame = null;
    // CWK2-0050 PT2 削除終了

    /**
     * メインパネルです。
     */
    private BasePanel mainPanel = null;

    /**
     * 対応番号ラベルです。
     */
    private BaseLabel labelTaiouNo = null;

    /**
     * 対応番号テキストフィールドです。
     */
    private BaseTextField textTaiouNo = null;

    /**
     * エリアラベルです。
     */
    private BaseLabel labelArea = null;

    /**
     * エリアテキストフィールドです。
     */
    private BaseTextField textArea = null;

    /**
     * 県域ラベルです。
     */
    private BaseLabel labelPrereg = null;

    /**
     * 県域テキストフィールドです。
     */
    private BaseTextField textPrereg = null;

    /**
     * サービスセンタラベルです。
     */
    private BaseLabel labelServCnt = null;

    /**
     * サービスセンタテキストフィールドです。
     */
    private BaseTextField textServCnt = null;

    /**
     * ビルラベルです。
     */
    private BaseLabel labelBil = null;

    /**
     * ビルテキストフィールドです。
     */
    private BaseTextField textBil = null;

    /**
     * 資産管理会社（ビル）ラベルです。
     */
    private BaseLabel labelMngComp = null;

    /**
     * 資産管理会社（ビル）テキストフィールドです。
     */
    private BaseTextField textMngComp = null;

    /**
     * フロアラベルです。
     */
    private BaseLabel labelFloor = null;

    /**
     * フロアテキストフィールドです。
     */
    private BaseTextField textFloor = null;

    /**
     * 設備・号器ラベルです。
     */
    private BaseLabel labelSetubi = null;

    /**
     * 設備・号器テキストフィールドです。
     */
    private BaseTextField textSetubi = null;

    /**
     * 資産管理会社（設備）ラベルです。
     */
    private BaseLabel labelMngComp2 = null;

    /**
     * 資産管理会社（設備）テキストフィールドです。
     */
    private BaseTextField textMngComp2 = null;

    /**
     * 資産管理事業所（設備）ラベルです。
     */
    private BaseLabel labelMngOffice = null;

    /**
     * 資産管理事業所（設備）テキストフィールドです。
     */
    private BaseTextField textMngOffice = null;

    /**
     * 電話ボタンです。
     */
    private BaseButton telButton = null;

    /**
     * メールボタンです。
     */
    private BaseButton mailButton = null;

    /**
     * FAXボタンです。
     */
    private BaseButton faxButton = null;

    /**
     * 再表示ボタンです。
     */
    private BaseButton refleshButton = null;

    /**
     * 閉じるボタンです。
     */
    private BaseButton closeButton = null;

    /**
     * 確定ボタンです。
     */
    private BaseButton contactListBtn = null;

    /**
     * テーブル
     */
    private BaseTable table;

    /**
     * テーブル
     */
    private BaseTable table2;

    /**
     * メーカ連絡先一覧画面の受取情報です。
     */
    private MakerContactListInitCP paramCp;

    /**
     * メーカ連絡先一覧画面レスポンス情報です。
     */
    private MakerContactListResBO resBO;

    /**
     * 自動再表示タイマーです。
     */
    private Timer myTimer;

    /**
     * 自動再表示タイマータスクです。
     */
    private TimerTask refreshDisp = null;

    /**
     * スリープ時間です。
     */
    private long sleepTime = 0;

    /**
     * チェックボックスのリストです。
     */
    private List checkBoxList = new ArrayList();

    /**
     * 他画面へ遷移するため、詳細情報リスト（退避）です。
     */
    private List selDataList = new ArrayList();

    /**
     * 選択されたチェックボックスのINDEXです。
     */
    private int selCheckBoxIndex = 0;

    /**
     * チェックボックス選択個数です。
     */
    private int checkCount = 0;

    // CWK2-0050 PT2 削除開始
//    /**
//     * ダイアログ回答です。
//     */
//    private int dialogAnswer;
    // CWK2-0050 PT2 削除終了

    /**
     * ダイアログです。
     */
    private BaseDialog dialog;

    /**
     * 初期表示フラグです。
     */
    private boolean initFlg = true;

    // CWK2-0210 SI4 修正開始（フラグを追加）
    /**
     * ヘッダ情報検索異常フラグです。
     */
    private boolean errHeaderFlg = false;
    // CWK2-0210 SI4 修正終了

    // CWK2-0050 PT2 削除開始
//    /**
//     * 改行コードです。
//     */
//    private String nr = System.getProperty("line.separator");
    // CWK2-0050 PT2 削除終了

    /**
     * 実行区分（初期処理）です。
     */
    private static final int EXEC_KBN_INIT = 0;

    /**
     * 実行区分（タイマーによる更新）です。
     */
    private static final int EXEC_KBN_TIMER = 1;

    /**
     * 実行区分（再表示ボタン押下）です。
     */
    private static final int EXEC_KBN_USER = 2;

    /**
     * 実行区分です。
     */
    private int execKbn = EXEC_KBN_INIT;

    /**
     * スクロールバーの垂直位置保存用です。
     */
    protected int sbVertValue = 0;

    /**
     * スクロールバーの水平位置保存用です。
     */
    protected int sbHorizValue = 0;

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(MakerContactListCL.class);

    /**
     * チェックされたレコードを識別するためのキー項目です。
     */
    private List checkedRecordKeys = new ArrayList();

    /**
     * 画面の表示を抑止する為のロックフラグです。
     */
    private boolean dispLock = false;

    /**
     * セルの拡張／縮小状態をレコードのキーと関連付けて保持するマップです。
     */
    private Map hiddenCellFlgMap = new HashMap();

    /**
     * <p>[概 要] ダイアログのボタン押下結果を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param answer ボタン押下結果
     */
    public void receiveDialogAnswer(int answer) {
      // IV-V1-2-1 削除開始
//        // CWK2-0050 PT2 削除行
////        dialogAnswer = answer;
//        if ((answer == DialogConstants.YES_OPTION || answer == DialogConstants.OK_OPTION)
//        // CWK2-0210 SI4 修正開始
////                && initFlg) {
//                // ヘッダー取得異常の場合は画面を閉じる。
//                && (initFlg || errHeaderFlg)) {
//        // CWK2-0210 SI4 修正終了
//
//            // 画面を閉じます。
//            closeActionPerformed();
//        //CWK2-0077MA 追加開始
//        } else {
//            // 画面の再表示フラグを解除します
//            releaseDispLock();
//            // 再表示ボタンを活性化させます。
//            refleshButton.setEnabled(true);
//            // タイマー処理を開始します。
//            doRefreshDisplay();
//        //CWK2-0077MA 追加終了
//        }
//        initFlg = false;
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 画面終了時に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void closeActionPerformed() {
      // IV-V1-2-1 削除開始
//        // スレッドを終了させます。
//        if (refreshDisp != null) {
//            refreshDisp.cancel();
//            refreshDisp = null;
//        }
//        // タイマーを終了させます。
//        if (myTimer != null) {
//            myTimer.cancel();
//            myTimer = null;
//        }
//        dispose();
//        // CWK2-0050 PT2 追加開始
//        // 画面を閉じたことを通知する。
//        FrameFactory.close(this);
//        // CWK2-0050 PT2 追加終了
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 画面間パラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParameter 画面間パラメータ
     */
    public void receiveParameter(Object newParameter) {
      // IV-V1-2-1 削除行
      // receiveParameter(null, newParameter);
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
//
//        // CWK2-0050 PT2 削除行
////        parentFrame = newParentFrame;
//        if (newParameter != null) {
//            // 画面間パラメータを格納します。
//            paramCp = (MakerContactListInitCP) newParameter;
//            initFlg = true;
//            execKbn = EXEC_KBN_INIT;
//
//            // 情報表示処理実行
//            getInitData();
//
//            // 連絡先ボタン活性化
//            contactListBtn.setEnabled(true);
//        }
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0050 PT2 対応により削除。</p>
     * @param iconifiedFlag フラグです。
     */
//    protected MakerContactListCL(boolean iconifiedFlag) {
//        super(iconifiedFlag);
//    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MakerContactListCL() {
        super(true);
        initialize();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0050 PT2 対応により削除。</p>
     * @param parameters 画面間パラメータ
     */
//    public MakerContactListCL(MakerContactListInitCP parameters) {
//        super(true);
//        initialize();
//        receiveParameter(parameters);
//    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initialize() {
      // IV-V1-2-1 削除開始
//        // 機能IDを設定
//        this.setFunctionId(FUNCTION_ID);
//
//        // タイトル
//        this.setTitle(FUNCTION_NAME);
//
//        // 実行時及び本番環境ではコメントアウト(VisualEditor編集用)
//        // this.setBounds(0, 0, 990, 570);
//        // 実行時及び本番環境ではコメント解除(実行時及び本番環境用)
//        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 990, 595));
//
//        this.setContentPane(getMainPanel());
//
//        // フォーカストラヴァーサルポリシーを生成
//        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
//        // フォーカスオーダーを設定
//        // 連絡先ボタン
//        order.addOrderComponent(getContactListBtn());
//        // 再表示ボタン
//        order.addOrderComponent(getRefleshButton());
//        // 閉じるボタン
//        order.addOrderComponent(getCloseBtn());
//        // 電話ボタン
//        order.addOrderComponent(getTelBtn());
//        // メールボタン
//        order.addOrderComponent(getMailBtn());
//        // FAXボタン
//        order.addOrderComponent(getFaxBtn());
//        this.setFocusTraversalPolicy(order);
//
//        // ボタン非活性
//        // メールボタン非活性
//        mailButton.setEnabled(false);
//        // 電話ボタン非活性
//        telButton.setEnabled(false);
//        // FAXボタン非活性
//        faxButton.setEnabled(false);
//        // 連絡先ボタン非活性
//        contactListBtn.setEnabled(false);
//        // 再表示ボタン活性
//        refleshButton.setEnabled(true);
//        // 選択されたチェックボックスの数を初期状態に戻ります。
//        checkCount = 0;
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 画面間パラメータからリクエストBOに初期情報をセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return DBアクセスを実行したかをあらわすフラグ
     */
    private boolean getInitData() {
      // IV-V1-2-1 削除開始
//        // 画面の再表示フラグを設定します
//        if (!getDispLock()) {
//            return false;
//        }
//
//        // タイマー抑制の場合、実行せず、タイマー再設定のみを行います。
//        if (execKbn == EXEC_KBN_TIMER && !isEnabled()) {
//            doRefreshDisplay();
//            return false;
//        }
//
//        // 既存のチェック済みレコード
//        checkedRecordKeys.clear();
//        // チェックされているレコードのキー項目を取得
//        for (int i = 0; i < selDataList.size(); i++) {
//            BaseCheckBox checkBox  = (BaseCheckBox)checkBoxList.get(i);
//            if (checkBox.isSelected()) {
//                // 選択されているチェックボックスだったら、該当レコードのキー項目を取得
//                Map record = (Map)resBO.getResult().get(i);
//                checkedRecordKeys.add(record.get(MakerContactListResBO.RENRAKU_KEY));
//            }
//        }
//
//        // スクロールバーの値を取得します。
//        BaseTable viewTable;
//        // 表示テーブルが可視の場合
//        if (table.isVisible()) {
//            viewTable = table;
//        } else {
//            viewTable = table2;
//        }
//        sbVertValue = viewTable.getVertSB().getValue();
//        sbHorizValue = viewTable.getHorizSB().getValue();
//
//        // 入力パラメータのチェックフラグ
//        boolean checkFlg = initFlg;
//
//        // 入力パラメータが不整合かどうか。
//        boolean noparam = false;
//
//        // リクエストBOを作成
//        MakerContactListReqBO req = new MakerContactListReqBO();
//
//        // 対応基本IDをBOにセット
//        long taiouId = paramCp.getTaiouId();
//        if (taiouId != NullValueConstants.LONG_NULL) {
//            req.setTaiouId(paramCp.getTaiouId());
//        }
//        // ブロック支店CDをBOにセット
//        if (paramCp.getSitenCd() == NullValueConstants.INT_NULL && checkFlg) {
//            noparam = true;
//        }
//        req.setSitenCd(paramCp.getSitenCd());
//
//        // 県域支店CDをBOにセット
//        if (paramCp.getEigyoCd() == NullValueConstants.INT_NULL && checkFlg) {
//            noparam = true;
//        }
//        req.setEigyoCd(paramCp.getEigyoCd());
//
//        // サービスセンタCDをBOにセット
//        if (paramCp.getScCd() == NullValueConstants.INT_NULL && checkFlg) {
//            noparam = true;
//        }
//        req.setScCd(paramCp.getScCd());
//
//        // ビルIDをBOにセット
//        if (paramCp.getBillId() == null && checkFlg) {
//            noparam = true;
//        }
//        req.setBillId(paramCp.getBillId());
//
//        // 監視装置IDをBOにセット
//        if (paramCp.getSotiId() == null && checkFlg) {
//            noparam = true;
//        }
//        req.setSotiId(paramCp.getSotiId());
//
//        // 警報IDをBOにセット
//        req.setKeihoId(paramCp.getKeihoId());
//
//        // パラメータが不整合の場合、確認メッセージを表示します。
//        if (noparam) {
//            // 確認メッセージを表示します。
//            SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
//            dialog = BaseDialog.createDialog(this, this.getTitle(), sdf
//                    .format(new Date()), DialogConstants.BUTTON_KIND_OK,
//                    DialogConstants.MESSAGE_KIND_ERROR, PARAM_ERROR_DIALOG);
//
//            // ダイアログを表示します。
//            dialog.showDialog();
//            return false;
//        }
//
//        // タイマー値は０の場合、タイマー取得フラグを０でセットします。
//        if (sleepTime == 0) {
//            req.setTimerFlg(0);
//        } else {
//            req.setTimerFlg(1);
//        }
//
//        // 電文ＩＤをセット
//        req.setMessageId(MESSAGE_ID);
//
//        // 共通部分を設定
//        // 東西ＯＰＣ識別ＣＤをセット
//        if (paramCp.getOpcSbtCd() != NullValueConstants.INT_NULL) {
//            req.setOpcSbtCd(paramCp.getOpcSbtCd());
//        } else {
//            req.setOpcSbtCd(Integer.parseInt(ClientCommonInfo.getInstance().getConnOpcKbn()));
//        }
//
//        // 送信元機能名をセット
//        req.setSenderFunctionName(FUNCTION_NAME);
//
//        // 送信機能IDをセット
//        req.setSenderFunctionId(FUNCTION_ID);
//
//        //実行区分をセット
//        req.setExecKbn(execKbn);
//
//        // 表示情報取得処理を非同期で行うスレッド
//        SComEventThread thrd;
//        if (execKbn == EXEC_KBN_TIMER) {
//            // CWK2-0215 SI4 修正開始
////            thrd = new SComEventThread(this, req, true, false);
//            thrd = new SComEventThread(this, req, true, false, true);
//            // CWK2-0215 SI4 修正終了
//        } else {
//            thrd = new SComEventThread(this, req);
//        }
//        thrd.start();
      // IV-V1-2-1 削除終了
        return true;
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
//
//            mainPanel = new BasePanel();
//            mainPanel.setLayout(null);
//            mainPanel.setSize(960, 510);
//            // 対応番号テキストフィールドを追加します。
//            mainPanel.add(getTextTaiouNo(), null);
//            // エリアテキストフィールドを追加します。
//            mainPanel.add(getTextArea(), null);
//            // 県域テキストフィールドを追加します。
//            mainPanel.add(getTextPrereg(), null);
//            // サービスセンタテキストフィールドを追加します。
//            mainPanel.add(getTextServCnt(), null);
//            // ビル名称テキストフィールドを追加します。
//            mainPanel.add(getTextBil(), null);
//            // 資産管理会社（ビル）テキストフィールドを追加します。
//            mainPanel.add(getTextMngComp(), null);
//            // フロアテキストフィールドを追加します。
//            mainPanel.add(getTextFloor(), null);
//            // 設備・号器テキストフィールドを追加します。
//            mainPanel.add(getTextSetubi(), null);
//            // 資産管理会社（設備）テキストフィールドを追加します。
//            mainPanel.add(getTextMngComp2(), null);
//            // 資産管理事務所（設備）テキストフィールドを追加します。
//            mainPanel.add(getTextMngOffice(), null);
//
//            // 対応番号ラベルを追加します。
//            mainPanel.add(getLabelTaiouNo(), null);
//            // エリアラベルを追加します。
//            mainPanel.add(getLabelArea(), null);
//            // 県域ラベルを追加します。
//            mainPanel.add(getLabelPrereg(), null);
//            // サービスセンタラベルを追加します。
//            mainPanel.add(getLabelServCnt(), null);
//            // ビル名称ラベルを追加します。
//            mainPanel.add(getLabelBil(), null);
//            // 資産管理会社（ビル）ラベルを追加します。
//            mainPanel.add(getLabelMngComp(), null);
//            // フロアラベルを追加します。
//            mainPanel.add(getLabelFloor(), null);
//            // 設備・号器ラベルを追加します。
//            mainPanel.add(getLabelSetubi(), null);
//            // 資産管理会社（設備）ラベルを追加します。
//            mainPanel.add(getLabelMngComp2(), null);
//            // 資産管理事務所（設備）ラベルを追加します。
//            mainPanel.add(getLabelMngOffice(), null);
//
//            // テーブルを追加します。
//            mainPanel.add(getTable(), null);
//            // テーブルを追加します。
//            mainPanel.add(getTable2(), null);
//            // 閉じるボタンを追加します。
//            mainPanel.add(getCloseBtn(), null);
//            // 電話ボタンを追加します。
//            mainPanel.add(getTelBtn(), null);
//            // FAXボタンを追加します。
//            mainPanel.add(getFaxBtn(), null);
//            // メールボタンを追加します。
//            mainPanel.add(getMailBtn(), null);
//            // 再表示ボタンを追加します。
//            mainPanel.add(getRefleshButton(), null);
//            // 連絡ボタンを追加します。
//            mainPanel.add(getContactListBtn(), null);
//
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return mainPanel;
      return null;
    }

    /**
     * <p>[概 要] 対応番号ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応番号ラベル
     */
    private BaseLabel getLabelTaiouNo() {
      // IV-V1-2-1 削除開始
//        if (labelTaiouNo == null) {
//            labelTaiouNo = new BaseLabel();
//            labelTaiouNo.setBounds(23, 50, 61, 25);
//            labelTaiouNo.setText("対応番号：");
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return labelTaiouNo;
      return null;
    }

    /**
     * <p>[概 要] 対応番号テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応番号テキストフィールド
     */
    private BaseTextField getTextTaiouNo() {
      // IV-V1-2-1 削除開始
//        if (textTaiouNo == null) {
//            textTaiouNo = new BaseTextField();
//            textTaiouNo.setBounds(91, 50, 76, 25);
//            textTaiouNo.setEditable(false);
//            textTaiouNo.setLimitLen(11, false);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return textTaiouNo;
      return null;
    }

    /**
     * <p>[概 要] エリアラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エリアラベル
     */
    private BaseLabel getLabelArea() {
      // IV-V1-2-1 削除開始
//        if (labelArea == null) {
//            labelArea = new BaseLabel();
//            labelArea.setBounds(182, 50, 50, 25);
//            labelArea.setText("エリア：");
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return labelArea;
      return null;
    }

    /**
     * <p>[概 要] エリアテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エリアテキストフィールド
     */
    private BaseTextField getTextArea() {
      // IV-V1-2-1 削除開始
//        if (textArea == null) {
//            textArea = new BaseTextField();
//            textArea.setEditable(false);
//            textArea.setBounds(237, 50, 70, 25);
//            textArea.setEditable(false);
//            textArea.setLimitLen(10, false);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return textArea;
      return null;
    }

    /**
     * <p>[概 要] 県域ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域ラベル
     */
    private BaseLabel getLabelPrereg() {
      // IV-V1-2-1 削除開始
//        if (labelPrereg == null) {
//            labelPrereg = new BaseLabel();
//            labelPrereg.setBounds(325, 50, 40, 25);
//            labelPrereg.setText("県域：");
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return labelPrereg;
      return null;
    }

    /**
     * <p>[概 要] 県域テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域テキストフィールド
     */
    private BaseTextField getTextPrereg() {
      // IV-V1-2-1 削除開始
//        if (textPrereg == null) {
//            textPrereg = new BaseTextField();
//            textPrereg.setBounds(367, 50, 70, 25);
//            textPrereg.setEditable(false);
//            textPrereg.setLimitLen(10, false);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return textPrereg;
      return null;
    }

    /**
     * <p>[概 要] サービスセンタラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタラベル
     */
    private BaseLabel getLabelServCnt() {
      // IV-V1-2-1 削除開始
//        if (labelServCnt == null) {
//            labelServCnt = new BaseLabel();
//            labelServCnt.setBounds(455, 50, 100, 25);
//            labelServCnt.setText("サービスセンタ：");
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return labelServCnt;
      return null;
    }

    /**
     * <p>[概 要] サービスセンタテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタテキストフィールド
     */
    private BaseTextField getTextServCnt() {
      // IV-V1-2-1 削除開始
//        if (textServCnt == null) {
//            textServCnt = new BaseTextField();
//            textServCnt.setBounds(558, 50, 130, 25);
//            textServCnt.setEditable(false);
//            textServCnt.setLimitLen(20, false);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return textServCnt;
      return null;
    }

    /**
     * <p>[概 要] ビルラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルラベル
     */
    private BaseLabel getLabelBil() {
      // IV-V1-2-1 削除開始
//        if (labelBil == null) {
//            labelBil = new BaseLabel();
//            labelBil.setBounds(23, 80, 40, 25);
//            labelBil.setText("ビル：");
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return labelBil;
      return null;
    }

    /**
     * <p>[概 要] ビルテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルテキストフィールド
     */
    private BaseTextField getTextBil() {
      // IV-V1-2-1 削除開始
//        if (textBil == null) {
//            textBil = new BaseTextField();
//            textBil.setBounds(66, 80, 184, 25);
//            textBil.setEditable(false);
//            textBil.setLimitLen(26, false);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return textBil;
      return null;
    }

    /**
     * <p>[概 要] 資産管理会社（ビル）ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社（ビル）ラベル
     */
    private BaseLabel getLabelMngComp() {
      // IV-V1-2-1 削除開始
//        if (labelMngComp == null) {
//            labelMngComp = new BaseLabel();
//            labelMngComp.setBounds(270, 80, 85, 25);
//            labelMngComp.setText("資産管理会社：");
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return labelMngComp;
      return null;
    }

    /**
     * <p>[概 要] 資産管理会社（ビル）テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社（ビル）テキストフィールド
     */
    private BaseTextField getTextMngComp() {
      // IV-V1-2-1 削除開始
//        if (textMngComp == null) {
//            textMngComp = new BaseTextField();
//            textMngComp.setBounds(360, 80, 250, 25);
//            textMngComp.setEditable(false);
//            textMngComp.setLimitLen(40, false);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return textMngComp;
      return null;
    }

    /**
     * <p>[概 要] フロアラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フロアラベル
     */
    private BaseLabel getLabelFloor() {
      // IV-V1-2-1 削除開始
//        if (labelFloor == null) {
//            labelFloor = new BaseLabel();
//            labelFloor.setBounds(23, 110, 60, 25);
//            labelFloor.setText("フロア：");
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return labelFloor;
      return null;
    }

    /**
     * <p>[概 要] フロアテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フロアテキストフィールド
     */
    private BaseTextField getTextFloor() {
      // IV-V1-2-1 削除開始
//        if (textFloor == null) {
//            textFloor = new BaseTextField();
//            textFloor.setBounds(76, 110, 72, 25);
//            textFloor.setEditable(false);
//            textFloor.setLimitLen(10, false);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return textFloor;
      return null;
    }

    /**
     * <p>[概 要] 設備・号器ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備・号器ラベル
     */
    private BaseLabel getLabelSetubi() {
      // IV-V1-2-1 削除開始
//        if (labelSetubi == null) {
//            labelSetubi = new BaseLabel();
//            labelSetubi.setBounds(160, 110, 66, 25);
//            labelSetubi.setText("設備･号器：");
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return labelSetubi;
      return null;
    }

    /**
     * <p>[概 要] 設備・号器テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備・号器テキストフィールド
     */
    private BaseTextField getTextSetubi() {
      // IV-V1-2-1 削除開始
//        if (textSetubi == null) {
//            textSetubi = new BaseTextField();
//            textSetubi.setBounds(232, 110, 490, 25);
//            textSetubi.setEditable(false);
//            textSetubi.setLimitLen(80, false);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return textSetubi;
      return null;
    }

    /**
     * <p>[概 要] 資産管理会社（設備）ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社（設備）ラベル
     */
    private BaseLabel getLabelMngComp2() {
      // IV-V1-2-1 削除開始
//        if (labelMngComp2 == null) {
//            labelMngComp2 = new BaseLabel();
//            labelMngComp2.setBounds(23, 140, 85, 25);
//            labelMngComp2.setText("資産管理会社：");
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return labelMngComp2;
      return null;
    }

    /**
     * <p>[概 要] 資産管理会社（設備）テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社（設備）テキストフィールド
     */
    private BaseTextField getTextMngComp2() {
      // IV-V1-2-1 削除開始
//        if (textMngComp2 == null) {
//            textMngComp2 = new BaseTextField();
//            textMngComp2.setBounds(111, 140, 250, 25);
//            textMngComp2.setEditable(false);
//            textMngComp2.setLimitLen(40, false);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return textMngComp2;
      return null;
    }

    /**
     * <p>[概 要] 資産管理事業所ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業所ラベル
     */
    private BaseLabel getLabelMngOffice() {
      // IV-V1-2-1 削除開始
//        if (labelMngOffice == null) {
//            labelMngOffice = new BaseLabel();
//            labelMngOffice.setBounds(380, 140, 100, 25);
//            labelMngOffice.setText("資産管理事業所：");
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return labelMngOffice;
      return null;
    }

    /**
     * <p>[概 要] 資産管理事業所テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業所テキストフィールド
     */
    private BaseTextField getTextMngOffice() {
      // IV-V1-2-1 削除開始
//        if (textMngOffice == null) {
//            textMngOffice = new BaseTextField();
//            textMngOffice.setBounds(481, 140, 250, 25);
//            textMngOffice.setEditable(false);
//            textMngOffice.setLimitLen(40, false);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return textMngOffice;
      return null;
    }

    /**
     * <p>[概 要] 電話ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 電話ボタン
     */
    private BaseButton getTelBtn() {
      // IV-V1-2-1 削除開始
//        if (telButton == null) {
//            telButton = new BaseButton();
//            telButton.setLocation(12, 10);
//            telButton.setText("電　話");
//            telButton.addActionListener(new ActionListener() {
//                public void actionPerformed(ActionEvent e) {
//                    // 激甚フラグチェック
//                    if (isGekijin(paramCp.getOpcSbtCd())) {
//                        return;
//                    }
//                    // 電話送信画面へ遷移します
//                    goToTelContact();
//                }
//            });
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return telButton;
      return null;
    }

    /**
     * <p>[概 要] 電話送信画面へ遷移します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void goToTelContact() {
      // IV-V1-2-1 削除開始
//        // 電話送信画面へ遷移用CP
//        TelContactMakerCP telCp = new TelContactMakerCP();
//        Map selDataMap = (Map) selDataList.get(selCheckBoxIndex);
//
//        // 東西OPC識別CDを設定します。
//        telCp.setOpcSbtCd(paramCp.getOpcSbtCd());
//        // 対応基本IDをセットします。
//        if (paramCp.getTaiouId() != NullValueConstants.LONG_NULL) {
//            telCp.setTaiouId(paramCp.getTaiouId());
//        }
//        // 画面IDをセットします。
//        telCp.setGamenId(paramCp.getGamenId());
//        // 連絡先IDをセットします。
//        telCp.setRenrakuId(null);
//        // 連絡先区分をセットします。
//        telCp.setRenrakuKbn(SupportRenrakuKbnCdConstants.MAKER);
//        // 警報IDをセットします。
//        telCp.setKeihoId(paramCp.getKeihoId());
//        // ビルIDをセットします。
//        telCp.setBillId(paramCp.getBillId());
//        // 監視装置IDをセットします。
//        telCp.setSotiId(paramCp.getSotiId());
//        if (resBO != null && resBO.getHeaderInfo() != null) {
//            Map headerInfo = resBO.getHeaderInfo();
//            if (headerInfo.get(SComContactHeaderGetResBO.GOKI) != null) {
//                // 号器をセットします。
//                telCp.setGoki(Integer.parseInt((String) headerInfo.get(SComContactHeaderGetResBO.GOKI)));
//            }
//        }
//        // 連絡先会社名称をセットします。
//        telCp.setRenrakuCompNm(SComFomatter.convertToNull((String) selDataMap.get(MakerContactListResBO.KAISYA_NM)));
//        // 連絡先部署名称をセットします。
//        telCp.setRenrakuBumnNm(SComFomatter.convertToNull((String) selDataMap.get(MakerContactListResBO.RENRAKU_NM)));
//        // 連絡先相手名称をセットします。
//        telCp.setRenrakuAiteNm(SComFomatter.convertToNull((String) selDataMap.get(MakerContactListResBO.TANTO_NM)));
//        // 連絡先番号（昼）をセットします。
//        telCp.setTelCompDay(SComFomatter.convertToNull((String) selDataMap.get(MakerContactListResBO.TEL1)));
//
//        // メーカ名CD(sophaiデータ:会社ＣＤ)をセットします。
//        if (selDataMap != null && selDataMap.get(MakerContactListResBO.KAISYA_CD) != null) {
//            telCp.setMakerCd(Integer.parseInt((String)selDataMap.get(MakerContactListResBO.KAISYA_CD)));
//        } else {
//            telCp.setMakerCd(NullValueConstants.INT_NULL);
//        }
//
//        // メーカ連絡先CD(sophaiデータ:メーカ連絡KEY)をセットします。
//        if (selDataMap != null && selDataMap.get(MakerContactListResBO.RENRAKU_KEY) != null) {
//            telCp.setMakerrenCd(Integer.parseInt((String)selDataMap.get(MakerContactListResBO.RENRAKU_KEY)));
//        } else {
//            telCp.setMakerrenCd(NullValueConstants.INT_NULL);
//        }
//
//        // 対応画面フラグをセットします。
//        telCp.setTaiouGamenFlg(true);
//
//        // エリア
//        if (paramCp.getSitenCd() != NullValueConstants.INT_NULL) {
//            telCp.setSitenCd(paramCp.getSitenCd());
//        }
//        // 県域
//        if (paramCp.getEigyoCd() != NullValueConstants.INT_NULL) {
//            telCp.setEigyoCd(paramCp.getEigyoCd());
//        }
//        // サービスセンタ
//        if (paramCp.getScCd() != NullValueConstants.INT_NULL) {
//            telCp.setScCd(paramCp.getScCd());
//        }
//        // 監視装置ID
//        if (paramCp.getSotiId() != null) {
//            telCp.setSotiId(paramCp.getSotiId());
//        }
//        // ビル名称
//        if (paramCp.getBillTaNm() != null) {
//            telCp.setBillTaNm(SComFomatter.convertToNull(paramCp.getBillTaNm()));
//        }
//        // 設置フロアＣＤ
//        if (paramCp.getFloorCd() != NullValueConstants.INT_NULL) {
//            telCp.setFloorCd(paramCp.getFloorCd());
//        }
//        // 設置フロア名称
//        if (paramCp.getFloorTaNm() != null) {
//            telCp.setFloorTaNm(SComFomatter.convertToNull(paramCp.getFloorTaNm()));
//        }
//        // 警報内容
//        if (paramCp.getKeihouTaNm() != null) {
//            telCp.setKeihouNm(SComFomatter.convertToNull(paramCp.getKeihouTaNm()));
//        }
//        // 警報種別
//        if (paramCp.getKeihousbtNm() != null) {
//            telCp.setKeihousbtNm(SComFomatter.convertToNull(paramCp.getKeihousbtNm()));
//        }
//        // 資産管理事業所ＣＤ
//        if (paramCp.getSisnjgshCd() != NullValueConstants.INT_NULL) {
//            telCp.setSisnjgshCd(paramCp.getSisnjgshCd());
//        }
//        // 資産管理会社ＣＤ（ビル）
//        if (paramCp.getSisnkaiCd() != NullValueConstants.INT_NULL) {
//            telCp.setSisnkaiCd(paramCp.getSisnkaiCd());
//        }
//        // 資産管理会社ＣＤ（混在）
//        if (paramCp.getSisnkaiSotaCd() != NullValueConstants.INT_NULL) {
//            telCp.setSisnkaiSotaCd(paramCp.getSisnkaiSotaCd());
//        }
//        // 資産管理会社名称（混在）
//        if (paramCp.getSisnkaiTaNm() != null) {
//            telCp.setSisnkaiTaNm(SComFomatter.convertToNull(paramCp.getSisnkaiTaNm()));
//        }
//        // 対応分類名称
//        if (paramCp.getTaioubunruiNm() != null) {
//            telCp.setTaioubunruiNm(SComFomatter.convertToNull(paramCp.getTaioubunruiNm()));
//        }
//        // 対応装置名称
//        if (paramCp.getTaiouSotNm() != null) {
//            telCp.setTaiouSotNm(SComFomatter.convertToNull(paramCp.getTaiouSotNm()));
//        }
//        // ビルID
//        if (paramCp.getBillId() != null) {
//            telCp.setBillId(paramCp.getBillId());
//        }
//        // 監視装置ID
//        if (paramCp.getSotiId() != null) {
//            telCp.setSotiId(paramCp.getSotiId());
//        }
//
//        if (MHH.isDebug()) {
//            MHH.debug("画面間パラメータ[メーカ連絡先一覧→電話連絡画面]：" + telCp.toString());
//        }
//
//        // 電話連絡画面を起動します。
//        TelContactMakerCL telCl = new TelContactMakerCL();
//        telCl.receiveParameter(telCp);
//        if (!telCl.isVisible()) {
//            telCl.setVisible(true);
//        }
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] メールボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メールボタン
     */
    private BaseButton getMailBtn() {
      // IV-V1-2-1 削除開始
//        if (mailButton == null) {
//            mailButton = new BaseButton();
//            mailButton.setLocation(128, 10);
//            mailButton.setText("メール");
//            mailButton.addActionListener(new ActionListener() {
//                public void actionPerformed(ActionEvent e) {
//                    // 激甚フラグチェック
//                    if (isGekijin(paramCp.getOpcSbtCd())) {
//                        return;
//                    }
//                    // メール送信画面へ遷移します
//                    goToMailContact();
//                }
//            });
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return mailButton;
      return null;
    }

    /**
     * <p>[概 要] メール送信画面へ遷移します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void goToMailContact() {
      // IV-V1-2-1 削除開始
//        // メール送信画面インスタンスを生成します。
//        for (int i = 0; i < checkBoxList.size(); i++) {
//            BaseCheckBox checkBox = (BaseCheckBox) checkBoxList.get(i);
//            if (checkBox.isSelected()) {
//                // メール送信画面インスタンスを生成します。
//                MailContactCL mailContact = new MailContactCL();
//                MailContactCP mailCp = new MailContactCP();
//                Map selDataMap = (Map) selDataList.get(i);
//
//                // 東西OPC識別CDを設定します。
//                mailCp.setOpcSbtCd(paramCp.getOpcSbtCd());
//                // CWK2-0145 SI4 修正開始
////                // 対応基本IDをセットします。
////                if (paramCp.getTaiouId() != NullValueConstants.LONG_NULL) {
////                    mailCp.setTaiouId(paramCp.getTaiouId());
////                }
//                // 送信情報データ数
//                final int dataCnt = 1;
//                // 送信情報
//                mailCp.setTransmitInfo(getMailTrnsInfo(dataCnt));
//                // CWK2-0145 SI4 修正終了
//                // 画面IDをセットします。
//                mailCp.setGamenId(paramCp.getGamenId());
//                // 連絡先IDをセットします。
//                mailCp.setRenrakuId(null);
//                // 連絡先区分をセットします。
//                mailCp.setRenrakuKbn(SupportRenrakuKbnCdConstants.MAKER);
//                // 警報IDをセットします。
//                mailCp.setKeihoId(paramCp.getKeihoId());
//                // ビルIDをセットします。
//                mailCp.setBillId(paramCp.getBillId());
//                // 監視装置IDをセットします。
//                mailCp.setSotiId(paramCp.getSotiId());
//                // CWK2-0145 SI4 修正開始
////                if (resBO != null && resBO.getHeaderInfo() != null) {
////                    Map headerInfo = resBO.getHeaderInfo();
////                    if (headerInfo.get(SComContactHeaderGetResBO.GOKI) != null) {
////                        // 号器をセットします。
////                        mailCp.setGoki(Integer.parseInt((String) headerInfo.get(SComContactHeaderGetResBO.GOKI)));
////                    }
////                }
//                // CWK2-0145 SI4 修正終了
//                // 連絡先会社名称をセットします。
//                mailCp.setRenrakuCompNm(SComFomatter.convertToNull((String) selDataMap.get(MakerContactListResBO.KAISYA_NM)));
//                // 連絡先部署名称をセットします。
//                mailCp.setRenrakuBumnNm(SComFomatter.convertToNull((String) selDataMap.get(MakerContactListResBO.RENRAKU_NM)));
//                // 連絡先相手名称をセットします。
//                mailCp.setRenrakuAiteNm(SComFomatter.convertToNull((String) selDataMap.get(MakerContactListResBO.TANTO_NM)));
//                // メールアドレスをセットします。
//                mailCp.setMailAddress(0, (String) selDataMap.get(MakerContactListResBO.MAIL1));
//                // 添付ファイル数をセットします。
//                mailCp.setTempFileCnt(paramCp.getTempFileCnt());
//                // 添付ファイルをセットします。
//                mailCp.setTempFile(paramCp.getTempFile());
//                // XMLファイル内容（iモード用）をセットします。
//                mailCp.setXmlTextIMode(paramCp.getImImageXml());
//                // XMLファイル内容（通常メール用）をセットします。
//                mailCp.setXmlTextMail(paramCp.getPcImageXml());
//                // XSLTファイル名（iモード用）をセットします。
//                mailCp.setXslFileIMode(paramCp.getImXsltFileNm());
//                // XSLTファイル名（通常メール用）をセットします。
//                mailCp.setXslFileMail(paramCp.getPcXsltFileNm());
//
//                // メーカ名CD(sophaiデータ:会社ＣＤ)をセットします。
//                if (selDataMap != null && selDataMap.get(MakerContactListResBO.KAISYA_CD) != null) {
//                    mailCp.setMakerCd(Integer.parseInt((String)selDataMap.get(MakerContactListResBO.KAISYA_CD)));
//                } else {
//                    mailCp.setMakerCd(NullValueConstants.INT_NULL);
//                }
//
//                // メーカ連絡先CD(sophaiデータ:メーカ連絡KEY)をセットします。
//                if (selDataMap != null && selDataMap.get(MakerContactListResBO.RENRAKU_KEY) != null) {
//                    mailCp.setMakerrenCd(Integer.parseInt((String)selDataMap.get(MakerContactListResBO.RENRAKU_KEY)));
//                } else {
//                    mailCp.setMakerrenCd(NullValueConstants.INT_NULL);
//                }
//
//                // 対応画面フラグをセットします。
//                mailCp.setTaiouGamenFlg(true);
//
//                // v2_2-25 追加開始
//                // ブロック支店ＣＤをセットします。
//                if (paramCp.getSitenCd() != NullValueConstants.INT_NULL) {
//                    mailCp.setSitenCd(paramCp.getSitenCd());
//                }
//                // 県域支店ＣＤをセットします。
//                if (paramCp.getEigyoCd() != NullValueConstants.INT_NULL) {
//                    mailCp.setEigyoCd(paramCp.getEigyoCd());
//                }
//                // サービスセンタＣＤをセットします。
//                if (paramCp.getScCd() != NullValueConstants.INT_NULL) {
//                    mailCp.setScCd(paramCp.getScCd());
//                }
//                // v2_2-25 追加終了
//
//                // CWK2-0145 SI4 修正開始（削除）
////                // エリア
////                if (paramCp.getSitenCd() != NullValueConstants.INT_NULL) {
////                    mailCp.setSitenCd(paramCp.getSitenCd());
////                }
////                // 県域
////                if (paramCp.getEigyoCd() != NullValueConstants.INT_NULL) {
////                    mailCp.setEigyoCd(paramCp.getEigyoCd());
////                }
////                // サービスセンタ
////                if (paramCp.getScCd() != NullValueConstants.INT_NULL) {
////                    mailCp.setScCd(paramCp.getScCd());
////                }
////                // ビル名称
////                if (paramCp.getBillTaNm() != null) {
////                    mailCp.setBillTaNm(SComFomatter.convertToNull(paramCp.getBillTaNm()));
////                }
////                // 設置フロアＣＤ
////                if (paramCp.getFloorCd() != NullValueConstants.INT_NULL) {
////                    mailCp.setFloorCd(paramCp.getFloorCd());
////                }
////                // 設置フロア名称
////                if (paramCp.getFloorTaNm() != null) {
////                    mailCp.setFloorTaNm(SComFomatter.convertToNull(paramCp.getFloorTaNm()));
////                }
////                // 警報内容
////                if (paramCp.getKeihouTaNm() != null) {
////                    mailCp.setKeihouNm(SComFomatter.convertToNull(paramCp.getKeihouTaNm()));
////                }
////                // 警報種別
////                if (paramCp.getKeihousbtNm() != null) {
////                    mailCp.setKeihousbtNm(SComFomatter.convertToNull(paramCp.getKeihousbtNm()));
////                }
////                // 資産管理事業所ＣＤ
////                if (paramCp.getSisnjgshCd() != NullValueConstants.INT_NULL) {
////                    mailCp.setSisnjgshCd(paramCp.getSisnjgshCd());
////                }
////                // 資産管理会社ＣＤ（ビル）
////                if (paramCp.getSisnkaiCd() != NullValueConstants.INT_NULL) {
////                    mailCp.setSisnkaiCd(paramCp.getSisnkaiCd());
////                }
////                // 資産管理会社ＣＤ（混在）
////                if (paramCp.getSisnkaiSotaCd() != NullValueConstants.INT_NULL) {
////                    mailCp.setSisnkaiSotaCd(paramCp.getSisnkaiSotaCd());
////                }
////                // 資産管理会社名称（混在）
////                if (paramCp.getSisnkaiTaNm() != null) {
////                    mailCp.setSisnkaiTaNm(SComFomatter.convertToNull(paramCp.getSisnkaiTaNm()));
////                }
////                // 対応分類名称
////                if (paramCp.getTaioubunruiNm() != null) {
////                    mailCp.setTaioubunruiNm(SComFomatter.convertToNull(paramCp.getTaioubunruiNm()));
////                }
////                // 対応装置名称
////                if (paramCp.getTaiouSotNm() != null) {
////                    mailCp.setTaiouSotNm(SComFomatter.convertToNull(paramCp.getTaiouSotNm()));
////                }
//                // CWK2-0145 SI4 修正終了（削除）
//
//                if (MHH.isDebug()) {
//                    MHH.debug("画面間パラメータ[メーカ連絡先一覧→メール送信画面]：" + mailCp.toString());
//                }
//
//                // メール送信画面を表示します。
//                // CWK2-0176 SI4 修正開始
////                mailContact.receiveParameter(this, mailCp);
//                mailContact.receiveParameter(mailCp);
//                // CWK2-0176 SI4 修正終了
//                if (!mailContact.isVisible()) {
//                    mailContact.setVisible(true);
//                }
//            }
//        }
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] FAXボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return FAXボタン
     */
    private BaseButton getFaxBtn() {
      // IV-V1-2-1 削除開始
//        if (faxButton == null) {
//            faxButton = new BaseButton();
//            faxButton.setLocation(244, 10);
//            faxButton.setText("FAX");
//            faxButton.addActionListener(new ActionListener() {
//                public void actionPerformed(ActionEvent e) {
//                    // 激甚フラグチェック
//                    if (isGekijin(paramCp.getOpcSbtCd())) {
//                        return;
//                    }
//                    // FAX送信画面へ遷移します
//                    goToFaxContact();
//                }
//            });
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return faxButton;
      return null;
    }

    /**
     * <p>[概 要] FAX送信画面へ遷移します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void goToFaxContact() {
      // IV-V1-2-1 削除開始
//        for (int i = 0; i < checkBoxList.size(); i++) {
//            BaseCheckBox checkBox = (BaseCheckBox) checkBoxList.get(i);
//            if (checkBox.isSelected()) {
//                FaxContactCP faxParam = new FaxContactCP();
//                // FAX画面のパラメータをセットします。
//                Map selDataMap = (Map) selDataList.get(i);
//
//                // 東西OPC識別CDを設定します。
//                faxParam.setOpcSbtCd(paramCp.getOpcSbtCd());
//                // CWK2-0145 SI4 修正開始
////                // 対応基本IDをセットします。
////                if (paramCp.getTaiouId() != NullValueConstants.LONG_NULL) {
////                    faxParam.setTaiouId(paramCp.getTaiouId());
////                }
//                // 送信情報データ数
//                int dataCnt = 1;
//                // 送信情報
//                faxParam.setTransmitInfo(getFaxTrnsInfo(dataCnt));
//                // CWK2-0145 SI4 修正終了
//                // 画面IDをセットします。
//                faxParam.setGamenId(paramCp.getGamenId());
//                // 連絡先IDをセットします。
//                faxParam.setRenrakuId(null);
//                // 連絡先区分をセットします。
//                faxParam.setRenrakuKbn(SupportRenrakuKbnCdConstants.MAKER);
//                // 警報IDをセットします。
//                faxParam.setKeihoId(paramCp.getKeihoId());
//                // ビルIDをセットします。
//                faxParam.setBillId(paramCp.getBillId());
//                // 監視装置IDをセットします。
//                faxParam.setSotiId(paramCp.getSotiId());
//                // CWK2-0145 SI4 修正開始
////                if (resBO != null && resBO.getHeaderInfo() != null) {
////                    Map headerInfo = resBO.getHeaderInfo();
////                    // 号器をセットします。
////                    if (headerInfo.get(SComContactHeaderGetResBO.GOKI) != null) {
////                        // 号器をセットします。
////                        faxParam.setGoki(Integer.parseInt((String) headerInfo.get(SComContactHeaderGetResBO.GOKI)));
////                    }
////                }
//                // CWK2-0145 SI4 修正終了
//                // 連絡先会社名称をセットします。
//                faxParam.setRenrakuCompNm(SComFomatter.convertToNull((String) selDataMap.get(MakerContactListResBO.KAISYA_NM)));
//                // 連絡先部署名称をセットします。
//                faxParam.setRenrakuBumnNm(SComFomatter.convertToNull((String) selDataMap.get(MakerContactListResBO.RENRAKU_NM)));
//                // 連絡先相手名称をセットします。
//                faxParam.setRenrakuAiteNm(SComFomatter.convertToNull((String) selDataMap.get(MakerContactListResBO.TANTO_NM)));
//                // ファクス番号をセットします。
//                faxParam.setFaxNum((String) selDataMap.get(MakerContactListResBO.FAX));
//                // 添付ファイル数をセットします。
//                faxParam.setTempFileCnt(paramCp.getTempFileCnt());
//                // 添付ファイルをセットします。
//                faxParam.setTempFile(paramCp.getTempFile());
//                // XMLファイル内容（iモード用）をセットします。
//                faxParam.setXmlTextIMode(paramCp.getImImageXml());
//                // XMLファイル内容（通常メール用）をセットします。
//                faxParam.setXmlTextMail(paramCp.getPcImageXml());
//                // XSLTファイル名（iモード用）をセットします。
//                faxParam.setXslFileIMode(paramCp.getImXsltFileNm());
//                // XSLTファイル名（通常メール用）をセットします。
//                faxParam.setXslFileMail(paramCp.getPcXsltFileNm());
//
//                // メーカ名CD(sophaiデータ:会社ＣＤ)をセットします。
//                if (selDataMap != null && selDataMap.get(MakerContactListResBO.KAISYA_CD) != null) {
//                    faxParam.setMakerCd(Integer.parseInt((String)selDataMap.get(MakerContactListResBO.KAISYA_CD)));
//                } else {
//                    faxParam.setMakerCd(NullValueConstants.INT_NULL);
//                }
//
//                // メーカ連絡先CD(sophaiデータ:メーカ連絡KEY)をセットします。
//                if (selDataMap != null && selDataMap.get(MakerContactListResBO.RENRAKU_KEY) != null) {
//                    faxParam.setMakerrenCd(Integer.parseInt((String)selDataMap.get(MakerContactListResBO.RENRAKU_KEY)));
//                } else {
//                    faxParam.setMakerrenCd(NullValueConstants.INT_NULL);
//                }
//
//                // 対応画面フラグをセットします。
//                faxParam.setTaiouGamenFlg(true);
//
//                // CWK2-0145 SI4 修正開始
////                // エリア
////                if (paramCp.getSitenCd() != NullValueConstants.INT_NULL) {
////                    faxParam.setSitenCd(paramCp.getSitenCd());
////                }
////                // 県域
////                if (paramCp.getEigyoCd() != NullValueConstants.INT_NULL) {
////                    faxParam.setEigyoCd(paramCp.getEigyoCd());
////                }
////                // サービスセンタ
////                if (paramCp.getScCd() != NullValueConstants.INT_NULL) {
////                    faxParam.setScCd(paramCp.getScCd());
////                }
////                // ビル名称
////                if (paramCp.getBillTaNm() != null) {
////                    faxParam.setBillTaNm(SComFomatter.convertToNull(paramCp.getBillTaNm()));
////                }
////                // 設置フロアＣＤ
////                if (paramCp.getFloorCd() != NullValueConstants.INT_NULL) {
////                    faxParam.setFloorCd(paramCp.getFloorCd());
////                }
////                // 設置フロア名称
////                if (paramCp.getFloorTaNm() != null) {
////                    faxParam.setFloorTaNm(SComFomatter.convertToNull(paramCp.getFloorTaNm()));
////                }
////                // 警報内容
////                if (paramCp.getKeihouTaNm() != null) {
////                    faxParam.setKeihouNm(SComFomatter.convertToNull(paramCp.getKeihouTaNm()));
////                }
////                // 警報種別
////                if (paramCp.getKeihousbtNm() != null) {
////                    faxParam.setKeihousbtNm(SComFomatter.convertToNull(paramCp.getKeihousbtNm()));
////                }
////                // 資産管理事業所ＣＤ
////                if (paramCp.getSisnjgshCd() != NullValueConstants.INT_NULL) {
////                    faxParam.setSisnjgshCd(paramCp.getSisnjgshCd());
////                }
////                // 資産管理会社ＣＤ（ビル）
////                if (paramCp.getSisnkaiCd() != NullValueConstants.INT_NULL) {
////                    faxParam.setSisnkaiCd(paramCp.getSisnkaiCd());
////                }
////                // 資産管理会社ＣＤ（混在）
////                if (paramCp.getSisnkaiSotaCd() != NullValueConstants.INT_NULL) {
////                    faxParam.setSisnkaiSotaCd(paramCp.getSisnkaiSotaCd());
////                }
////                // 資産管理会社名称（混在）
////                if (paramCp.getSisnkaiTaNm() != null) {
////                    faxParam.setSisnkaiTaNm(SComFomatter.convertToNull(paramCp.getSisnkaiTaNm()));
////                }
////                // 対応分類名称
////                if (paramCp.getTaioubunruiNm() != null) {
////                    faxParam.setTaioubunruiNm(SComFomatter.convertToNull(paramCp.getTaioubunruiNm()));
////                }
////                // 対応装置名称
////                if (paramCp.getTaiouSotNm() != null) {
////                    faxParam.setTaiouSotNm(SComFomatter.convertToNull(paramCp.getTaiouSotNm()));
////                }
//                // CWK2-0145 SI4 修正終了
//
//                if (MHH.isDebug()) {
//                    MHH.debug("画面間パラメータ[メーカ連絡先一覧→FAX送信画面]：" + faxParam.toString());
//                }
//
//                // FAX画面を起動します。
//                FaxContactCL faxCL = new FaxContactCL();
//                // CWK2-0176 SI4 修正開始
////                faxCL.receiveParameter(this, faxParam);
//                faxCL.receiveParameter(faxParam);
//                // CWK2-0176 SI4 修正終了
//                if (!faxCL.isVisible()) {
//                    faxCL.setVisible(true);
//                }
//            }
//        }
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 再表示ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 再表示ボタン
     */
    private BaseButton getRefleshButton() {
      // IV-V1-2-1 削除開始
//        if (refleshButton == null) {
//            refleshButton = new BaseButton();
//            refleshButton.setLocation(860, 10);
//            refleshButton.setText("再表示");
//            refleshButton.addActionListener(new ActionListener() {
//                public void actionPerformed(ActionEvent e) {
//                    // 再表示実行
//                    if (refreshDisp != null) {
//                        // 現在実行中のタスクを削除します。
//                        refreshDisp.cancel();
//                    }
//                    execKbn = EXEC_KBN_USER;
//                    getInitData();
//                }
//            });
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return refleshButton;
      return null;
    }

    /**
     * <p>[概 要] 連絡先一覧ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡先一覧ボタン
     */
    private BaseButton getContactListBtn() {
      // IV-V1-2-1 削除開始
//        if (contactListBtn == null) {
//            contactListBtn = new BaseButton();
//            contactListBtn.setText("連絡先一覧");
//            contactListBtn.setLocation(744, 10);
//            contactListBtn.addActionListener(new ActionListener() {
//                public void actionPerformed(ActionEvent e) {
//                    // 連絡先一覧画面へ遷移します
//                    goToContactList();
//                }
//            });
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return contactListBtn;
      return null;
    }

    /**
     * <p>[概 要] 連絡先一覧ボタン押下する時の処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void goToContactList() {
      // IV-V1-2-1 削除開始
//        ContactListCP contactCp = new ContactListCP();
//
//        // 東西OPC識別CDを設定します。
//        contactCp.setOpcSbtCd(paramCp.getOpcSbtCd());
//        // 対応基本IDをセットします。
//        contactCp.setTaiouId(paramCp.getTaiouId());
//        // 画面IDをセットします。
//        contactCp.setGamenId(paramCp.getGamenId());
//        // 連絡先区分をセットします。
//        contactCp.setRenrakuKbn(RenrakuKbnCdConstants.MAKER);
//        // 警報IDをセットします。
//        contactCp.setKeihoId(paramCp.getKeihoId());
//        // エリアCDをセットします。
//        contactCp.setSitenCd(paramCp.getSitenCd());
//        // 県域支店CDをセットします。
//        contactCp.setEigyoCd(paramCp.getEigyoCd());
//        // サービスセンタをセットします。
//        contactCp.setScCd(paramCp.getScCd());
//        // ビルIDをセットします。
//        contactCp.setBillId(paramCp.getBillId());
//        // 監視装置IDをセットします。
//        contactCp.setSotiId(paramCp.getSotiId());
//        if (resBO != null && resBO.getHeaderInfo() != null) {
//            Map headerInfo = resBO.getHeaderInfo();
//            // 号器をセットします。
//            if (headerInfo.get(SComContactHeaderGetResBO.GOKI) != null) {
//                // 号器をセットします。
//                contactCp.setGoki(Integer.parseInt((String) headerInfo.get(SComContactHeaderGetResBO.GOKI)));
//            }
//            if (headerInfo.get(SComContactHeaderGetResBO.FLOOR_CD) != null) {
//                // フロアをセットします。
//                contactCp.setFloorCd(Integer.parseInt((String) headerInfo.get(SComContactHeaderGetResBO.FLOOR_CD)));
//            }
//        }
//        // 添付ファイル数をセットします。
//        contactCp.setTempFileCnt(paramCp.getTempFileCnt());
//        // 添付ファイルをセットします。
//        contactCp.setTempFile(paramCp.getTempFile());
//        // i-mode出力用帳票出力イメージXMLをセットします。
//        contactCp.setImImageXml(paramCp.getImImageXml());
//        // PC画面出力用XMLファイル内容をセットします。
//        contactCp.setPcImageXml(paramCp.getPcImageXml());
//        // i-mode出力用XSLTファイル名をセットします。
//        contactCp.setImXsltFileNm(paramCp.getImXsltFileNm());
//        // PC画面出力用XSLTファイル名をセットします。
//        contactCp.setPcXsltFileNm(paramCp.getPcXsltFileNm());
//
//        // 対応画面フラグをセットします。
//        contactCp.setTaiouGamenFlg(true);
//
//        if (MHH.isDebug()) {
//            MHH.debug("メーカ連絡先一覧→連絡先一覧:" + contactCp.toString());
//        }
//
//        // CWK2-0051 PT2 修正開始
//        // 連絡先一覧画面を起動します。
////        ContactListCL contactCl = new ContactListCL();
//        ContactListCL contactCl = null;
//        try {
//            contactCl = (ContactListCL)FrameFactory.createOrShow(this, ContactListCL.class, contactCp);
//        } catch (AlreadyCreatedException e1) {
//            // 他で既に開かれている。
//            return;
//        } catch (TransitionException e1) {
//            // ログ出力、ダイアログ表示は共通部品で実施。
//            return;
//        }
//        // CWK2-0051 PT2 修正終了
//        contactCl.receiveParameter(contactCp);
//        contactCl.setVisible(true);
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 閉じるボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 閉じるボタン
     */
    private BaseButton getCloseBtn() {
      // IV-V1-2-1 削除開始
//        if (closeButton == null) {
//            closeButton = new BaseButton();
//            closeButton.setText("閉じる");
//            closeButton.setLocation(860, 527);
//            closeButton.addActionListener(new CloseButtonActionAdapter(this));
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return closeButton;
      return null;
    }

    /**
     * <p>[概 要] 閉じるボタン押下時の処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e 閉じるボタン
     */
    protected void closeButtonActionPerformed(ActionEvent e) {
      // IV-V1-2-1 削除行
//        // 画面を閉じます。
//        closeActionPerformed();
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
//            table.setBounds(10, 180, 950, 332);
//        }
//        table.setVisible(true);
//        table.repaint();
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return table;
      return null;
    }

    /**
     * <p>[概 要] テーブルを返します。</p>
     * <p>[詳 細] カラムヘッダの設定まで行ってください。</p>
     * <p>[備 考] 特にありません。</p>
     * @return テーブル
     */
    private BaseTable getTable2() {
      // IV-V1-2-1 削除開始
//        if (table2 == null) {
//            table2 = new BaseTable();
//            createTableHeader(table2);
//            table2.setEnabled(true);
//            table2.setBounds(10, 180, 950, 332);
//        }
//        table2.setVisible(false);
//        table2.repaint();
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return table2;
      return null;
    }

    /**
     * <p>[概 要] テーブルヘッダを設定ます。</p>
     * <p>[詳 細] カラムヘッダの設定まで行ってください。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void createTableHeader() {
      // IV-V1-2-1 削除行
      // createTableHeader(table);
    }

    /**
     * <p>[概 要] テーブルヘッダを設定ます。</p>
     * <p>[詳 細] カラムヘッダの設定まで行ってください。</p>
     * <p>[備 考] 特にありません。</p>
     * @param target 表示用テーブル
     */
    private void createTableHeader(BaseTable target) {
      // IV-V1-2-1 削除開始
//        // 連絡先まで固定
//        target.setFrozenColumns(2);
//        target.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());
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
//        BaseTableRow tablerow = null;
//
//        for (int i = 0; i < TABLE_COLUMN_HEDAER.length; i++) {
//            // カラム数を指定して、行のインスタンスを作成
//            tablerow = new BaseTableRow(TABLE_COLUMN_SIZE);
//            // テーブル行の高さを設定します。
//            tablerow.setHeight(TABLE_ROW_HEIGHT);
//
//            for (int j = 0; j < TABLE_COLUMN_SIZE; j++) {
//
//                // 行オブジェクトにテキストを設定
//                tablerow.setValueAt(TABLE_COLUMN_HEDAER[i][j], j);
//
//                // セルスタイルを作成し以下設定する。
//                cellStyle = new BaseCellStyle();
//
//                // カラムのボーダー設定変数
//                cellBorderSide = 0;
//
//                // セルの左右側ボーダの設定
//                if (j != 6) {
//                    cellBorderSide = cellBorderSide
//                            | JCTableEnum.BORDERSIDE_LEFT | JCTableEnum.BORDERSIDE_RIGHT;
//                }
//
//                // セルの上下のボーダーの設定
//                cellBorderSide = cellBorderSide
//                | JCTableEnum.BORDERSIDE_TOP
//                | JCTableEnum.BORDERSIDE_BOTTOM;
//
//                // タイトルの位置を中央に設定。
//                cellStyle.setHorizontalAlignment(JCTableEnum.CENTER);
//                cellStyle.setVerticalAlignment(JCTableEnum.CENTER);
//
//                // セルスタイルにセルボーダーサイドを設定
//                cellStyle.setCellBorderSides(cellBorderSide);
//                // セルスタイルにセルの編集不可を設定
//                cellStyle.setEditable(false);
//
//                // スタイルをセット
//                tablerow.setCellStyleAt(cellStyle, j);
//            }
//
//            // 作成した行をヘッダーに設定
//            columnHeader.addTableRow(tablerow);
//        }
//
//        // テーブルにヘッダを追加。
//        target.setColumnHeader(columnHeader, COLUMN_WIDTH);
//
//        // テーブルのカラムヘッダーのスパン(マージ)を設定
//        target.addSpannedRange(new JCCellRange(0, 0, 2, 0));
//        // １行目３列目～１行目７列目マージします。
//        target.addSpannedRange(new JCCellRange(0, 2, 0, 6));
//        // １行目８列目～１行目１０列目マージ
//        target.addSpannedRange(new JCCellRange(0, 7, 0, 9));
//        // １行目２列目～３行目２列目マージします。
//        target.addSpannedRange(new JCCellRange(0, 1, 2, 1));
//        // ２行目３列目～３行目３列目マージマージします。
//        target.addSpannedRange(new JCCellRange(1, 2, 2, 2));
//        // ２行目４列目～３行目４列目マージマージします。
//        target.addSpannedRange(new JCCellRange(1, 3, 2, 3));
//        // ２行目５列目～３行目５列目マージマージします。
//        target.addSpannedRange(new JCCellRange(1, 4, 2, 4));
//        // ２行目６列目～３行目７列目マージマージします。
//        target.addSpannedRange(new JCCellRange(1, 5, 2, 6));
//        // ２行目８列目～３行目８列目マージマージします。
//        target.addSpannedRange(new JCCellRange(1, 7, 2, 7));
//        // ２行目９列目～３行目９列目マージマージします。
//        target.addSpannedRange(new JCCellRange(1, 8, 2, 8));
//        // ２行目１０列目～３行目１０列目マージマージします。
//        target.addSpannedRange(new JCCellRange(1, 9, 2, 9));
//        target.setSelectionPolicy(JCTableEnum.SELECT_NONE);
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] テーブルの詳細データを設定します。</p>
     * <p>[詳 細] カラムヘッダの設定まで行ってください。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void showTableData() {
      // IV-V1-2-1 削除開始
//        // 可視テーブル
//        final BaseTable viewTable;
//        // バッファテーブル
//        final BaseTable bufferTable;
//
//        // 表示テーブルが可視の場合
//        if (table.isVisible()) {
//            viewTable = table;
//            bufferTable = table2;
//        } else {
//            viewTable = table2;
//            bufferTable = table;
//        }
//
//        // テーブルの初期化です。
//        bufferTable.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());
//        bufferTable.removeAllData();
//        checkBoxList.clear();
//
//        // 詳細データがあれば、テーブルに表示します。
//        List dataList = resBO.getResult();
//
//        if (dataList != null && dataList.size() > 0) {
//            int mainMaxSize = dataList.size();
//            ArrayList tableRows = new ArrayList(mainMaxSize);
//
//            for (int i = 0; i < dataList.size(); i++) {
//                Map dataMap = (HashMap) dataList.get(i);
//                if (dataMap != null) {
//                    tableRows.add(getGroupRows(dataMap, i, bufferTable));
//                }
//            }
//            bufferTable.addTableRowGroups(tableRows);
//
//            // 明細部の結合です。
//            int startRow = 0;
//            int endRow = 0;
//            // ヘッダの行数だけスタート行数に加えます。
//            startRow = TABLE_COLUMN_HEDAER.length;
//
//            // スパンレンジ（セルの結合情報）をヘッダ以外の場合はセルの結合情報を削除します。
//            Collection con = bufferTable.getSpannedRanges();
//            if (con != null) {
//                Iterator itr = con.iterator();
//                while (itr.hasNext()) {
//                    JCCellRange range = ( JCCellRange )itr.next();
//                    if (range.start_row >= startRow) {
//                        bufferTable.removeSpannedRange(range);
//                    }
//
//                }
//            }
//            // 行グループの件数分繰り返す
//            for (int i = 0; i < dataList.size(); i++) {
//                endRow = startRow + INCREMENT_GAP - 1;
//                // 結合を設定します。
//                bufferTable.addSpannedRange(new JCCellRange(startRow, 0, endRow, 0));
//                // スタート行数に行グループの行数を加えます。
//                startRow += bufferTable.getTableRowGroup(i).getGroupRowCount();
//            }
//
//            // スクロールバーの位置を設定します。
//            bufferTable.getVertSB().setValue(sbVertValue);
//            bufferTable.getHorizSB().setValue(sbHorizValue);
//        }
//        viewTable.setVisible(false);
//        bufferTable.setVisible(true);
//        viewTable.removeAllData();
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] ヘッダ情報を画面に表示します。</p>
     * <p>[詳 細] カラムヘッダの設定まで行ってください。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void showHeadInfo() {
      // IV-V1-2-1 削除開始
//        Map headerInfo = resBO.getHeaderInfo();
//
//        // 画面間パラメータに対応基本IDを渡す。
//        if (headerInfo.containsKey(SComContactHeaderGetResBO.TAIOU_ID)) {
//            String paramTaiouId = (String) headerInfo.get(SComContactHeaderGetResBO.TAIOU_ID);
//            if (paramTaiouId != null && (new Long(paramTaiouId)).longValue() != NullValueConstants.LONG_NULL) {
//                paramCp.setTaiouId(new Long(paramTaiouId).longValue());
//            }
//        }
//
//        // 対応番号
//        textTaiouNo.setText((String) headerInfo
//                .get(SComContactHeaderGetResBO.TAIOU_NO));
//        // フロア
//        textFloor.setText((String) headerInfo
//                .get(SComContactHeaderGetResBO.FLOOR_TA_NM));
//        // エリア
//        textArea.setText((String) headerInfo
//                .get(SComContactHeaderGetResBO.SITEN_NM));
//        // 資産管理会社（ビル）
//        textMngComp.setText((String) headerInfo
//                .get(SComContactHeaderGetResBO.SISNKAI_NM));
//        // 県域
//        textPrereg.setText((String) headerInfo
//                .get(SComContactHeaderGetResBO.EIGYO_NM));
//
//        // 設備・号器の表示ロジック
//        // 設備名称取得
//        String setubi = "";
//        String sotNm = null;
//        String sotNm2 = null;
//        sotNm = (String) headerInfo.get(SComContactHeaderGetResBO.TAIOU_SOT_NM);
//        sotNm2 = (String) headerInfo.get(SComContactHeaderGetResBO.SOT_NM2);
//        setubi = ((sotNm == null) ? "" : sotNm)
//        + " "
//        + ((sotNm2 == null) ? "" : sotNm2);
//
//        // 号器を取得
//        String goki = (String) headerInfo.get(SComContactHeaderGetResBO.GOKI);
//        // CWK2-0170 MA 修正開始
////        if (setubi.length() > 1) {
//        if ("？？？？？？？？？？？？？？？".equals(sotNm)) {
//            for (int i = 0; i < 33; i++) {
//                textSetubi.setText("？？？？？？？？？？？？？？？？？？？？？？？？？？？？？？？？？？？？？？？？");
//            }
//        } else if (setubi.length() > 1) {
//        // CWK2-0170 MA 修正終了
//            textSetubi.setText(SComFomatter.padding(setubi, 75, " ", true) + " "
//                    + SComFomatter.padding(goki, 4, " ", false));
//        } else {
//            textSetubi.setText(" ");
//        }
//        // 資産管理事務所（設備）
//        textMngOffice.setText((String)headerInfo.get(SComContactHeaderGetResBO.SISNJGSH_NM));
//        // 資産管理会社（設備）
//        textMngComp2.setText((String) headerInfo.get(SComContactHeaderGetResBO.SISNKAI_SO_NM));
//        // ビル名称
//        textBil.setText((String) headerInfo.get(SComContactHeaderGetResBO.BILL_TA_NM));
//         // ビル名称ツールチップ
//        textBil.setToolTipText((String) headerInfo.get(SComContactHeaderGetResBO.BILL_KNM));
//        // サービスセンタ
//        textServCnt.setText((String) headerInfo.get(SComContactHeaderGetResBO.SC_NM));
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概要]サーバからのメッセージ受信通知を受けます。</p>
     * <p>[詳細]特にありません。</p>
     * <p>[備考]特にありません。</p>
     * @param message メッセージ。
     */
    public void receiveMessage(ICsMessage message) {
      // IV-V1-2-1 削除開始
//        // 受信メッセージIDの確認
//        if (message.getMessageId().equals(MESSAGE_ID)) {
//            // 受信メッセージを取得します。
//            resBO = (MakerContactListResBO) message;
//            if (MHH.isDebug()) {
//                MHH.debug("resBO = " + resBO);
//            }
//            // 処理結果を取得します
//            if (!resBO.isProcessResultNormal()) {
//                String errCd = resBO.getProcessResult();
//                // システムエラー、タイマーなしとヘッダ情報なしの場合画面を閉じます。
//                // CWK2-0210 SI4 修正開始
////                if (errCd.equals(ProcessResultConstants.ERROR)
////                        || errCd.equals(MakerContactListResBO.RESULT_NO_TIMER_DATA)
////                        || errCd.equals(MakerContactListResBO.RESULT_NO_HEADER_DATA)) {
////                    return;
////                }
//                if (errCd.equals(ProcessResultConstants.ERROR)
//                        || errCd.equals(MakerContactListResBO.RESULT_NO_TIMER_DATA)) {
//                    return;
//                } else if (errCd.equals(MakerContactListResBO.RESULT_NO_HEADER_DATA)) {
//                    errHeaderFlg = true;
//                    return;
//                }
//                // CWK2-0210 SI4 修正終了
//            }
//
//            // 詳細情報退避
//            selDataList = resBO.getResult();
//
//            // ボタン制御
//            buttonController();
//            // 初期表示フラグ
//            if (initFlg) {
//                initFlg = false;
//                // ヘッダ情報を変数に格納します。
//                Map headerInfo = resBO.getHeaderInfo();
//
//                // スリープ時間をセットします。
//                String strTime = (String) headerInfo
//                        .get(SComContactHeaderGetResBO.TIMER);
//                if (strTime != null && strTime.length() > 0) {
//                    sleepTime = Long.parseLong(strTime) * 1000;
//                }
//            }
//
//            // 画面の再表示フラグを解除します
//            releaseDispLock();
//
//            SwingUtilities.invokeLater(new Runnable() {
//                public void run() {
//                    // ヘッダ情報を表示します。
//                    showHeadInfo();
//
//                    // テーブルのデータを生成
//                    showTableData();
//
//                    // 自動再表示処理を起動します。
//                    doRefreshDisplay();
//                }
//            });
//        }
//
//        // 再表示ボタンを活性化
//        getRefleshButton().setEnabled(true);
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] ボタンの有効・無効の制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param idx ボタン選択
     * @param addOrDelFlg ボタン制御有効・無効フラグ
     */
    private void buttonController(int idx, boolean addOrDelFlg) {
      // IV-V1-2-1 削除開始
//        // １件のみの場合、チェックされているデータを特定します。
//        if (checkCount == 1) {
//            for (int i = 0; i < checkBoxList.size(); i++) {
//                BaseCheckBox checkBox = (BaseCheckBox) checkBoxList.get(i);
//                if (checkBox.isSelected()) {
//                    selCheckBoxIndex = i;
//                    break;
//                }
//            }
//        } else {
//            // チェックボックスが複数件または０件の場合
//            selCheckBoxIndex = -1;
//        }
//
//        if (checkCount == 1) {
//            // １件データが選択されていた場合
//            // 電話ボタンボタン活性化
//            getTelBtn().setEnabled(true);
//            // FAXボタン活性化
//            getFaxBtn().setEnabled(true);
//            // 電話ボタン、FAXボタン、メールボタン活性化
//            getMailBtn().setEnabled(true);
//        } else if (checkCount > 1) {
//            // 複数件データが選択されていた場合
//            // メールボタン活性化
//            getMailBtn().setEnabled(true);
//            // 電話ボタン非活性化
//            getTelBtn().setEnabled(false);
//            // FAXボタン非活性化
//            getFaxBtn().setEnabled(true);
//        } else if (checkCount < 1) {
//            // データが選択されていない場合
//            // メールボタン非活性化
//            getMailBtn().setEnabled(false);
//            // 電話ボタン非活性化
//            getTelBtn().setEnabled(false);
//            // FAXボタン非活性化
//            getFaxBtn().setEnabled(false);
//        }
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] ボタンの有効・無効の制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void buttonController() {
      // IV-V1-2-1 削除行
      // buttonController(0, false);
    }

    /**
     * <p>[概要]表示情報をテーブルデータに加工します。</p>
     * <p>[詳細]特にありません。</p>
     * <p>[備考]特にありません。</p>
     * @param dataMap 詳細データマップ
     * @param rowIndex インディクス
     * @param bufferTable データ表示用テーブル
     * @return 詳細データ行。
     */
    private BaseTableRowGroup getGroupRows(Map dataMap, int rowIndex, BaseTable bufferTable) {
      // IV-V1-2-1 削除開始
//        // 詳細データGroup行数
//        int rowGroupSize = 3;
//
//        // セルスタイル
//        BaseCellStyle cellStyle;
//
//        // ボーダーサイド。
//        int cellBorderSide;
//
//        BaseTableRowGroup columnData = null;
//        // 連絡内容
//        String[] naiyo = null;
//        // 連絡情報
//        HashMap renrakuMap = null;
//        // 配信情報
//        HashMap haishinMap = null;
//        if (dataMap != null) {
//            renrakuMap = (HashMap) dataMap.get("RENRAKU");
//            haishinMap = (HashMap) dataMap.get("HAISHIN");
//            // 連絡情報が存在する場合、連絡内容を取得します。
//            if (renrakuMap != null) {
//                String renrakuNaiyo = (String) renrakuMap
//                        .get(MakerContactListResBO.RENRAKU_NAIYO);
//                // CWK2-0221 SI4 修正開始
////                naiyo = StringSplitter.split(renrakuNaiyo, 40, nr);
//
//                String[] temp = renrakuNaiyo.split("\n", -1);
//                List naiyoList = new ArrayList();
//                for (int i = 0; i < temp.length; i++) {
//                    String[] temp2 = StringSplitter.split(temp[i], 40);
//                    for (int j = 0; j < temp2.length; j++) {
//                        naiyoList.add(temp2[j]);
//                    }
//                }
//                naiyo = (String[]) naiyoList.toArray(new String[0]);
//                // CWK2-0221 SI4 修正終了
//
//                // 連絡内容を４０文字で詳細行グループの行数を取得します。
//                if (naiyo.length > rowGroupSize) {
//                    rowGroupSize = naiyo.length;
//                }
//            }
//        } else {
//            return null;
//        }
//        // 詳細行グループ
//        columnData = new BaseTableRowGroup(TABLE_COLUMN_SIZE, rowGroupSize,
//                INCREMENT_GAP);
//
//        String key = dataMap.get(MakerContactListResBO.RENRAKU_KEY).toString();
//        // セルを拡張するか、縮小するかのフラグです。
//        boolean hiddenFlg = true;
//        if (hiddenCellFlgMap.containsKey(key)) {
//            // キーが存在するならばマップに格納されたフラグを設定
//            hiddenFlg = ((Boolean)hiddenCellFlgMap.get(key)).booleanValue();
//        } else {
//            // キーが存在しないならば縮小表示とする
//            hiddenFlg = true;
//        }
//        if (MHH.isDebug()) {
//            MHH.debug("[" + key + "]のレコードは" + (!hiddenFlg ? "拡張" : "縮小") + "表示します。");
//        }
//        // チェックボックスを作成
//        final BaseCheckBox checkBox = new BaseCheckBox();
//        ActionDispatcher eventDispatcher = new ActionDispatcher(checkBox);
//
//        // 詳細行の内容をセットします。
//        for (int i = 0; i < rowGroupSize; i++) {
//            BaseTableRow tablerow = new BaseTableRow(TABLE_COLUMN_SIZE);
//            // テーブル行の高さを設定します。
//            tablerow.setHeight(TABLE_ROW_HEIGHT);
//            String dt1 = "";
//            String dt2 = "";
//
//            // １行目
//            if (i == 0) {
//                final int selIndex = rowIndex;
//
//                // チェックボックスを非選択状態に設定
//                checkBox.setSelected(false);
//                // チェックボックスを透明化に設定
//                checkBox.setOpaque(false);
//
//                // サイズを設定
//                checkBox.setSize(20, 15);
//
//                // チェックボックスにアクションを追加
//                checkBox.addActionListener(new ActionListener() {
//                    public void actionPerformed(ActionEvent e) {
//                        // チェック有無判断
//                        if (checkBox.isSelected()) {
//                            // 選択の場合
//                            checkCount++;
//                        } else {
//                            // 非選択の場合
//                            checkCount--;
//                        }
//                        // ボタン制御を行う
//                        buttonController(selIndex, checkBox.isSelected());
//                    }
//                });
//                // チェックボックスをアイテムに設置
//                tablerow.setValueAt(checkBox, 0);
//
//                // チェックボックスのリストに格納
//                checkBoxList.add(checkBox);
//
//                // 前回一覧表示されていたときにチェックされていたレコードならば、チェックする
//                String thisRecordKey = dataMap.get(MakerContactListResBO.RENRAKU_KEY).toString();
//                for (int keyCnt = 0; keyCnt < checkedRecordKeys.size(); keyCnt++) {
//                    String checkKey = checkedRecordKeys.get(keyCnt).toString();
//                    if (thisRecordKey.equals(checkKey)) {
//                        checkBox.setSelected(true);
//                        break;
//                    }
//                }
//                // 連絡先会社名称をセットします。
//                tablerow.setValueAt(SComFomatter.n2FullDisp(dataMap
//                        .get(MakerContactListResBO.KAISYA_NM)), 1);
//                if (renrakuMap != null) {
//                    // CWK2-0003 PT3 修正開始
////                    // 対応元会社名称をセットします。
////                    tablerow.setValueAt(SComFomatter.n2FullDisp(renrakuMap
////                            .get(MakerContactListResBO.TAIOU_COMP_NM)), 4);
//                    // 連絡先相手名称をセットします。
//                    tablerow.setValueAt(SComFomatter.n2FullDisp(renrakuMap
//                            .get(MakerContactListResBO.RENRAKU_AITE_NM)), 4);
//                    // CWK2-0003 PT3 修正終了
//                    // 連絡結果名称をセットします。
//                    String keka = (String) renrakuMap
//                            .get(MakerContactListResBO.RENRAKU_KEKA);
//                    // NG要因をセットします。
//                    String ngyoyin = (String) renrakuMap
//                            .get(MakerContactListResBO.NG_YOUIN);
//                    if (ngyoyin != null && ngyoyin.length() > 0) {
//                        if (keka != null && keka.length() > 0) {
//                            keka = keka + "：" + ngyoyin;
//                        }
//                    }
//                    tablerow.setValueAt(SComFomatter.n2FullDisp(keka), 3);
//                    // 連絡日時をセットします。
//                    dt1 = convTimeStamp(renrakuMap
//                            .get(MakerContactListResBO.RENRAKU_DT));
//                    tablerow.setValueAt(dt1.substring(0, 10), 2);
//                } else {
//                    tablerow.setValueAt(SComFomatter.n2HalfDisp(null), 2);
//                    tablerow.setValueAt(SComFomatter.n2FullDisp(null), 3);
//                    tablerow.setValueAt(SComFomatter.n2FullDisp(null), 4);
//                }
//                // 連絡内容をセットします。
//                if (naiyo != null) {
//                    tablerow.setValueAt(naiyo[0], 5);
//                }
//
//                if (rowGroupSize > 3) {
//                    String hiddenBtnText = hiddenFlg ? SComTableRowGroupActionListener.OPEN_UP_TEXT
//                            : SComTableRowGroupActionListener.NARROW_DOWN_TEXT;
//                    // 全詳細行非表示ボタンを生成
//                    BaseButton buttonAllHidden = new BaseButton(hiddenBtnText);
//                    buttonAllHidden.setBorder(BorderFactory.createEmptyBorder());
//                    buttonAllHidden.setOpaque(false);
//                    // 全詳細行非表示ボタンのアクションを追加
//                    // ボタンのアクションを追加
//                    buttonAllHidden
//                            .addActionListener(new HiddenButtonActionListener(
//                                    columnData, buttonAllHidden, 3, bufferTable, 6, false, key));
//
//                    // 全詳細行非表示ボタンのサイズを設定
//                    buttonAllHidden.setSize(26, 20);
//                    // ボタンをアイテムに設置
//                    tablerow.setValueAt(buttonAllHidden, 6);
//                }
//                // 配信情報がある場合
//                if (haishinMap != null) {
//                    // 配信日時をセットします。
//                    dt2 = convTimeStamp(haishinMap
//                            .get(MakerContactListResBO.RENRAKU_DT));
//                    tablerow.setValueAt(dt2.substring(0, 10), 7);
//                    // 配信結果をセットします。
//                    String keka = (String) haishinMap
//                            .get(MakerContactListResBO.RENRAKU_KEKA);
//                    // NG要因をセットします。
//                    String ngyoyin = (String) haishinMap
//                            .get(MakerContactListResBO.NG_YOUIN);
//                    if (ngyoyin != null && ngyoyin.length() > 0) {
//                        if (keka != null && keka.length() > 0) {
//                            keka = keka + "：" + ngyoyin;
//                        }
//                    }
//                    // 自動手動区分をセットします。
//                    tablerow.setValueAt(SComFomatter.n2FullDisp(keka), 9);
//                    tablerow.setValueAt(SComFomatter.n2FullDisp(haishinMap
//                            .get(MakerContactListResBO.SOSHIN_CD)), 8);
//                } else {
//                    tablerow.setValueAt(SComFomatter.n2FullDisp(null), 7);
//                    tablerow.setValueAt(SComFomatter.n2FullDisp(null), 8);
//                    tablerow.setValueAt(SComFomatter.n2FullDisp(null), 9);
//                }
//
//            } else if (i == 1) {
//                // 連絡先部署名称
//                tablerow.setValueAt(SComFomatter.n2FullDisp(dataMap
//                        .get(MakerContactListResBO.RENRAKU_NM)), 1);
//                if (renrakuMap != null) {
//                    // CWK2-0003 PT3 削除開始
////                    // 対応元部署名称
////                    tablerow.setValueAt(SComFomatter.n2FullDisp(renrakuMap
////                            .get(MakerContactListResBO.TAIOU_BUMN_NM)), 4);
//                    // CWK2-0003 PT3 削除終了
//                    // 連絡日時（２行目）
//                    dt1 = convTimeStamp(renrakuMap
//                            .get(MakerContactListResBO.RENRAKU_DT));
//                    tablerow.setValueAt(dt1.substring(11), 2);
//                }
//                // 連絡内容（２行目）
//                if (naiyo != null && naiyo.length > 1) {
//                    tablerow.setValueAt(naiyo[1], 5);
//                }
//                // 配信情報が存在する場合
//                if (haishinMap != null) {
//                    // 配信日時
//                    dt2 = convTimeStamp(haishinMap
//                            .get(MakerContactListResBO.RENRAKU_DT));
//                    tablerow.setValueAt(dt2.substring(11), 7);
//                    // 自動手動区分
//                    tablerow.setValueAt(SComFomatter.n2FullDisp(haishinMap
//                            .get(MakerContactListResBO.AUTO_KBN_CD)), 8);
//                }
//
//            } else if (i == 2) {
//                // 連絡先相手名称
//                tablerow.setValueAt(SComFomatter.n2FullDisp(dataMap
//                        .get(MakerContactListResBO.TANTO_NM)), 1);
//                // CWK2-0003 PT3 削除開始
////                // 対応元相手名称
////                if (renrakuMap != null) {
////                    tablerow.setValueAt(renrakuMap
////                            .get(MakerContactListResBO.TAIOUMOTO_NM), 4);
////                } else {
////                    tablerow.setValueAt(SComFomatter.n2FullDisp(null), 4);
////                }
//                // CWK2-0003 PT3 削除終了
//                // 連絡内容（３行目）
//                if (naiyo != null && naiyo.length > 2) {
//                    tablerow.setValueAt(naiyo[2], 5);
//                }
//            } else {
//                // チェックボックスをアイテムに設置
//                tablerow.setValueAt(eventDispatcher, 0);
//                // ４行目以上の場合、初期は非表示します。
//                tablerow.setHidden(hiddenFlg);
//                bufferTable.setRowHidden(6, hiddenFlg);
//
//                // 連絡内容（４行目以上）
//                if (naiyo != null && naiyo.length > i) {
//                    tablerow.setValueAt(naiyo[i], 5);
//                }
//            }
//
//            for (int j = 0; j < TABLE_COLUMN_SIZE; j++) {
//                // セルスタイルを作成し以下設定する。
//                cellStyle = new BaseCellStyle();
//
//                // カラムのボーダー設定変数
//                cellBorderSide = 0;
//                // セルの左右のボーダーの設定
//                if (j != 6) {
//                    cellBorderSide = cellBorderSide
//                            | JCTableEnum.BORDERSIDE_LEFT;
//                }
//                if (j != 5) {
//                    cellBorderSide = cellBorderSide
//                            | JCTableEnum.BORDERSIDE_RIGHT;
//                }
//                // セルの上下のボーダーの設定
//                if (i == 0 && rowIndex != 0) {
//                    cellBorderSide = cellBorderSide
//                            | JCTableEnum.BORDERSIDE_TOP;
//                } else if (i == rowGroupSize - 1) {
//                    cellBorderSide = cellBorderSide
//                    | JCTableEnum.BORDERSIDE_BOTTOM;
//                }
//                cellStyle.setCellBorderSides(cellBorderSide);
//
//                // セルの編集可不可設定
//                cellStyle.setEditable(false);
//
//                // セル内のレイアウト
//                // 垂直位置を中央に設定
//                cellStyle.setVerticalAlignment(BaseLabel.CENTER);
//
//                // 水平位置の指定
//                if (j == 0) {
//                    // 選択の場合水平位置を中央揃え
//                    cellStyle.setHorizontalAlignment(BaseLabel.CENTER);
//                } else {
//                    // その他は左揃え
//                    cellStyle.setHorizontalAlignment(BaseLabel.LEFT);
//                }
//                // スタイルをセット
//                tablerow.setCellStyleAt(cellStyle, j);
//            }
//            // 詳細データ行を追加します。
//            columnData.addTableRow(tablerow);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return columnData;
      return null;
        
    }

    /**
     * <p>[概 要] 激甚フラグチェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param opcSbtCd 東西OPC識別コード
     * @return チェック結果
     */
    private boolean isGekijin(int opcSbtCd) {
      // IV-V1-2-1 削除開始
//        if ((opcSbtCd == OpsSbtCdConstants.EAST
//            && ClientCommonInfo.getInstance().getEastOpcSvreFlag() == GekijinFlgConstants.CHANGE_DELIVERY)
//            || (opcSbtCd == OpsSbtCdConstants.WEST
//                && ClientCommonInfo.getInstance().getWestOpcSvreFlag() == GekijinFlgConstants.CHANGE_DELIVERY)) {
//            SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
//            dialog = BaseDialog.createDialog(this,
//                    this.getTitle(),
//                    sdf.format(new Date()),
//                    DialogConstants.BUTTON_KIND_OK,
//                    DialogConstants.MESSAGE_KIND_ERROR,
//                    "CZ00116");
//
//
//            dialog.showDialog();
//            return true;
//        }
      // IV-V1-2-1 削除終了
        return false;
    }

    /**
     * <p>[概 要] タイムスタンプをYYYY/MM/DD HH:mmの形で返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ts 変換前の日付
     * @return String 変換後の日付
     */
    private String convTimeStamp(Object ts) {
      // IV-V1-2-1 削除開始
//        String tmp = "";
//        if (ts != null) {
//            if (ts instanceof String) {
//                tmp = (String) ts;
//            } else {
//                tmp = ts.toString();
//            }
//        }
//        String ret = tmp.replaceAll("-", "/");
//        if (ret.length() > 16) {
//            ret = ret.substring(0, 16);
//        }
      // IV-V1-2-1 削除終了
      // return ret;
      return null;
    }

    /**
     * <p>[概 要] リフレッシュ機能を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void doRefreshDisplay() {
      // IV-V1-2-1 削除開始
//        // リフレッシュ機能を開始します。
//        if (myTimer == null) {
//            myTimer = new Timer(true);
//        }
//        // リフレッシュのタスクを生成します。
//        refreshDisp = new TimerTask() {
//            public void run() {
//                execKbn = EXEC_KBN_TIMER;
//                // 再表示ボタンを制御
//                getRefleshButton().setEnabled(!getInitData());
//            }
//        };
//        // タイマーのスケジュールに追加します。
//        myTimer.schedule(refreshDisp, sleepTime);
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] すぐにリフレッシュを実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0176SI4対応により削除。</p>
     */
//    public void reflesh() {
//        // リフレッシュ機能を開始します。
//        if (myTimer == null) {
//            myTimer = new Timer(true);
//        }
//
//        refreshDisp = new TimerTask() {
//            public void run() {
//                execKbn = EXEC_KBN_TIMER;
//                // 再表示ボタンを制御
//                getRefleshButton().setEnabled(!getInitData());
//            }
//        };
//
//        myTimer.schedule(refreshDisp, 0);
//    }

    /**
     * <p>[概 要] 画面をロックします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ロックできたらtrue, 既にロックされていた場合はfalse
     */
    private synchronized boolean getDispLock() {
      // IV-V1-2-1 削除開始
//        if (dispLock) {
//            // 既にロックされていた場合
//            return false;
//        } else {
//            // ロックできた場合
//            dispLock = true;
//            return true;
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 追加行
      return true;
    }

    /**
     * <p>[概 要] 画面のロックを開放します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private synchronized void releaseDispLock() {
      // IV-V1-2-1 削除行
      // dispLock = false;
    }

//     /**
//      * <p>[概 要] セルに埋め込むボタンのアクションリスナのクラスです。</p>
//      * <p>[詳 細] セル拡張、縮小の状態をキーに紐付けて保存します。</p>
//      * <p>[備 考] 明細行の一番左側に選択チェックボックスがあるテーブルのみ使用して下さい。</p>
//      * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
//      * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
//      * <p>$Revision: 1.1.1.1 $</p>
//      * @author 遠藤 充浩
//      */
//     private class HiddenButtonActionListener extends SComTableRowGroupActionListener {

//         /**
//          * 履歴情報格納変数です。
//          */
//         private static final String rcsid = "$Id: MakerContactListCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

//         /**
//          * 拡張状態を保持するためのキーオブジェクトです。
//          */
//         private Object key = null;

//         /**
//          * <p>[概 要] コンストラクタです。</p>
//          * <p>[詳 細] 変更したいボタンのインデックスを指定します。</p>
//          * <p>[備 考] 行にボタンが2つの場合です。</p>
//          * @param group 明細行グループ
//          * @param button ボタンを設定した行グループ
//          * @param pointInt group行のポイント位置
//          * @param table テーブル
//          * @param intJ ボタン位置
//          * @param panelFlg パネルがあるかどうか。
//          * @param key レコードのキー
//          */
//         public HiddenButtonActionListener(IBaseTableRowGroup group, BaseButton button, int pointInt,
//                                                 BaseTable table, int intJ, boolean panelFlg, String key) {
//             super(group, button, pointInt, table, intJ, panelFlg);
//             this.key = key;
//         }

//         /**
//          * <p>[概 要] セルに埋め込むボタンのアクションを実行します。</p>
//          * <p>[詳 細] 特にありません。</p>
//          * <p>[備 考] 特にありません。</p>
//          * @param event アクションイベント
//          */
//         public void actionPerformed(ActionEvent event) {
//           // IV-V1-2-1 削除開始
// //            super.actionPerformed(event);
// //
// //            // セル状態フラグを取得
// //            boolean hiddenFlg = group.getTableRow(pointInt).isHidden();
// //            // 拡張表示中の場合
// //            hiddenCellFlgMap
// //                .put(key, new Boolean(hiddenFlg));
// //
// //            if (MHH.isDebug()) {
// //                MHH.debug("[" + key + "]のレコードが" + (!hiddenFlg ? "拡張" : "縮小") + "表示になりました。");
// //            }
//           // IV-V1-2-1 削除終了
//         }
//     }

    /**
     * <p>[概 要] メーカ連絡先一覧機能で使用するチェックボックスのディスパッチャーです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 西村 正英
     */
    private final class ActionDispatcher extends JButton {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: MakerContactListCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

        /**
         * ディスパッチ対象です。
         */
        private AbstractButton dispatchTarget = null;

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newDispatchTarget ディスパッチ対象
         */
        ActionDispatcher(AbstractButton newDispatchTarget) {

            this.dispatchTarget = newDispatchTarget;
            setOpaque(false);
            setFocusable(false);
            addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent e) {

                    eventDispatch();
                }
            });
        }

        /**
         * <p>[概 要] ディスパッチ対象のイベントを実行します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        private void eventDispatch() {
          // IV-V1-2-1 削除行
          // dispatchTarget.doClick();
        }
    }

    /**
     * <p>[概 要] メールボタン押下時の画面受取パラメータの送信情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0145 SI4 対応により追加。</p>
     * @param dataCnt 送信情報データ数
     * @return メール送信画面の画面受取パラメータ項目の送信情報
     */
    private MailTransmissionInfo[] getMailTrnsInfo(int dataCnt) {
      // IV-V1-2-1 削除開始
//        // 画面受取パラメータ項目の送信情報
//        MailTransmissionInfo[] mailTrnsInfo = new MailTransmissionInfo[dataCnt];
//
//        // 送信情報の生成
//        mailTrnsInfo[0] = new MailTransmissionInfo();
//
//        // 送信情報.対応基本IDをセットします。
//        mailTrnsInfo[0].setTaiouId(paramCp.getTaiouId());
//
//        // 送信情報.警報IDをセットします。
//        mailTrnsInfo[0].setKeihoId(paramCp.getKeihoId());
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return mailTrnsInfo;
      return null;
    }

    /**
     * <p>[概 要] FAXボタン押下時の画面受取パラメータの送信情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0145 SI4 対応により追加。</p>
     * @param dataCnt 送信情報データ数
     * @return FAX送信画面の画面受取パラメータ項目の送信情報
     */
    private FaxTransmissionInfo[] getFaxTrnsInfo(int dataCnt) {
      // IV-V1-2-1 削除開始
//        // 画面受取パラメータ項目の送信情報
//        FaxTransmissionInfo[] faxTrnsInfo = new FaxTransmissionInfo[dataCnt];
//
//        // 送信情報の生成
//        faxTrnsInfo[0] = new FaxTransmissionInfo();
//
//        // 送信情報.対応基本IDをセットします。
//        faxTrnsInfo[0].setTaiouId(paramCp.getTaiouId());
//
//        // 送信情報.警報IDをセットします。
//        faxTrnsInfo[0].setKeihoId(paramCp.getKeihoId());
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return faxTrnsInfo;
      return null;
    }
}

/*
 * $Log: MakerContactListCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
