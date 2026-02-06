package jp.co.ntt_f.ops.client.support.support.alarm.termalarmsetup;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.sql.Time;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;

import javax.swing.ButtonGroup;
import javax.swing.JSpinner;

import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCalendarPanel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseRadioButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseSpinner;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTextArea;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTextField;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTitledBorder;
import jp.co.ntt_f.ops.client.base.net.CommunicationClient;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.support.base.AbstractSupportFrame;
import jp.co.ntt_f.ops.client.support.common.IMessageReceiver;
import jp.co.ntt_f.ops.client.support.common.SComEventThread;
// CWK2-0146SP 削除行
//import jp.co.ntt_f.ops.client.support.support.alarm.alarmnotice.AlarmNoticeCL;
import jp.co.ntt_f.ops.client.support.support.alarm.alarmnotice.AlarmNoticeCP;
//CWK2-0146SP 追加行
import jp.co.ntt_f.ops.client.support.support.alarm.alarmnotice.AlarmNoticeHistoryManage;
import jp.co.ntt_f.ops.client.support.support.alarm.alarmsetuplist.AlarmSetupListCL;
import jp.co.ntt_f.ops.common.constants.AlmKidoFlgConstants;
import jp.co.ntt_f.ops.common.constants.AlmSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.support.alarm.termalarmsetup.TermAlarmSetupBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] アラーム設定画面です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2005/09/16 F0407-0017 対応。
 *            2006/05/26 CWK2-0104FC 対応。
 *            2006/06/01 CWK2-0150FC 対応。
 *            2006/07/14 CWK2-0149FC 対応。
 *            2006/07/21 CWK2-0146SP 対応。
 *            2006/08/17 CWK2-0030MA 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 李 昭連 初版
 * @author 2006/05/26 藤本 勇人 CWK2-0104FC 対応
 * @author 2006/06/01 山中 泉   CWK2-0150FC 対応
 * @author 2006/07/14 内海 淳 CWK2-0149FC 対応
 * @author 2006/07/21 藤本 勇人 CWK2-0146SP 対応
 * @author 2006/08/17 内海 淳 CWK2-0030MA 対応
 */
public final class TermAlarmSetupCL extends AbstractSupportFrame implements IMessageReceiver {

    /**
     * 履歴情報格納変数です。
     */
    private static final String RCSID  = "$Id: TermAlarmSetupCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * アラーム設定のIDです。
     */
    private static final String FUNCTION_ID = "F040500";

    /**
     * アラーム設定のIDです。
     */
    private static final String FUNCTION_NAME = "アラーム設定";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
      MessageHandlerUtil.getMessageHandlingHelper(TermAlarmSetupCL.class);

    /**
     * ダイアログです。
     */
    private BaseDialog dialog = null;

    /**
     * 入力必須チェックに失敗した場合に出力するダイアログのメッセージＩＤです。
     */
    private static final String INDISP_WARNING_DIALOG = "CZ00001";

    /**
     * 入力桁数チェックに失敗した場合に出力するダイアログのメッセージＩＤです。
     */
    private static final String PLACE_WARNING_DIALOG = "CZ00004";

    /**
     * 入力範囲チェックに失敗した場合に出力するダイアログのメッセージＩＤです。
     */
    private static final String HANI_WARNING_DIALOG = "CZ00009";

    /**
     * スピンボタン時分入力範囲チェックに失敗した場合に出力するダイアログのメッセージＩＤです。
     */
    private static final String HANI_SPN_WARNING_DIALOG = "CF43003";

    /**
     * 未来の日付チェックに失敗した場合に出力するダイアログのメッセージＩＤです。
     */
    private static final String MIRAI_WARNING_DIALOG = "CZ00022";

    /**
     * 時間幅の入力数字0000チェック場合に出力するダイアログのメッセージＩＤです。
     */
    private static final String ZERO_WARNING_DIALOG = "CF43001";

    /**
     * 通知内容の改行入力チェックエラーに出力するダイアログのメッセージＩＤです。
     */
    private static final String CNTNTS_RTN_WARNING_DIALOG = "CF43002";

    /**
     * アラーム種別（端末アラーム）です。
     */
    public static final String ALM_SBT_CD_ALARM  = "端末";

    /**
     * アラーム種別（システム）です。
     */
    public static final String ALM_SBT_CD_SYSTEM  = "システム";

    /**
     * 改行コードです。
     */
    private static final String NR = System.getProperty("line.separator");

    /**
     * ビルランクがNULLの場合の定数です<br>
     * 「？」(全角クエスチョン)or「」(空文字)。
     */
    private static final String STR_NO_DATA = "";

    /**
     * パネルです。
     */
    private BasePanel jContentPane = null;

    /**
     * 対応番号ID です。
     */
    private BaseLabel supportNo = null;

    /**
     * エリアのラベルです。
     */
    private BaseLabel areaLabel = null;

    /**
     * 県域のラベルです。
     */
    private BaseLabel kenikiLabel = null;

    /**
     * サービスセンタのラベルです。
     */
    private BaseLabel serviceCenterLabel = null;

    /**
     * ビルのラベルです。
     */
    private BaseLabel billLabel = null;

    /**
     * 設備・号器のラベルです。
     */
    private BaseLabel equipLabel = null;

    /**
     * 設備管理会社のラベルです。
     */
    private BaseLabel equipManageLabel = null;

    /**
     * アラーム名称のラベルです。
     */
    private BaseLabel alarmNm = null;

    /**
     * アラーム種別のラベルです。
     */
    private BaseLabel alarmSyu = null;

    /**
     * アラーム内容のラベルです。
     */
    private BaseLabel alarmContentsLabel = null;

    /**
     * 通知間隔時間のラベルです。
     */
    private BaseLabel tuchiIntvalLabel = null;

    /**
     * 通知間隔の時のラベルです。
     */
    private BaseLabel tIntervalLabel = null;

    /**
     * 通知間隔の分のラベルです。
     */
    private BaseLabel mIntervalLabel = null;

    /**
     * 簡易起動時間のラベルです。
     */
    private BaseLabel kinnKidoLabel = null;

    /**
     * 簡易起動時間の時ラベルです。
     */
    private BaseLabel tCalendarLabel = null;

    /**
     * 簡易起動時間の分ラベルです。
     */
    private BaseLabel mCalendarLabel = null;

    /**
     * 対応番号のテキストフィールドです。
     */
    private BaseTextField supportTextField = null;

    /**
     * エリアのテキストフィールドです。
     */
    private BaseTextField areaTextField = null;

    /**
     * 県域のテキストフィールドです。
     */
    private BaseTextField kenikiTextField = null;

    /**
     * サービスセンタのテキストフィールドです。
     */
    private BaseTextField serviceCenTextField = null;

    /**
     * ビルのテキストフィールドです。
     */
    private BaseTextField billTextField = null;

    /**
     * 設備・号器のテキストフィールドです。
     */
    private BaseTextField equipTextField = null;

    /**
     * 通知内容のテキストフィールドです。
     */
    private BaseTextArea alarmConTentsTextArea = null;

    //CWK2-0104FC 追加開始
    /**
     * 通知内容のコメント（１行目）です。
     */
    private BaseLabel alarmConTentsComment1Label = null;

    /**
     * 通知内容のコメント（２行目）です。
     */
    private BaseLabel alarmConTentsComment2Label = null;
    //CWK2-0104FC 追加終了

    /**
     * 設備管理会社のテキストフィールドです。
     */
    private BaseTextField equipManageTextField = null;

    /**
     * アラーム名称のテキストフィールドです。
     */
    private BaseTextField alarmNmTextField = null;

    /**
     * アラーム種別のテキストフィールドです。
     */
    private BaseTextField alarmSyuTextField = null;

    /**
     * 実行ボタンです。
     */
    private BaseButton executeButton = null;

    /**
     * 閉じるボタンです。
     */
    private BaseButton closeButton = null;

    /**
     * 通知時隔パネル選択のラジオボタンです。
     */
    private BaseRadioButton intervalRadioButton = null;

    /**
     * 簡易起動日時パネル選択のラジオボタンです。
     */
    private BaseRadioButton kanniKidoRadioButton = null;

    /**
     * 繰り返し有効フラグの後のラジオボタンです。
     */
    private BaseRadioButton afterRadioButton = null;

    /**
     * 繰り返し有効フラグの毎のラジオブタンです。
     */
    private BaseRadioButton dailyRadioButton = null;

    /**
     * 繰り返し有効フラグの後のラベルです。
     */
    private BaseLabel afterFlagLabel = null;

    /**
     * 繰り返し有効フラグの毎のラベルです。
     */
    private BaseLabel dailyFlagLabel = null;

    /**
     * 通知時隔のパネルです。
     */
    private BasePanel panelInput = null;

    /**
     * 簡易起動日時のパネルです。
     */
    private BasePanel panelInput1 = null;

    /**
     * 時間スピンボタンです。
     */
    private BaseSpinner spinnerHour = null;

    /**
     * 分のスピンボタンです。
     */
    private BaseSpinner spinnerMinute = null;

    /**
     * 通知時隔の時間スピンボタンです。
     */
    private BaseSpinner spinnerHour2 = null;

    /**
     * 通知時隔の分のスピンボタンです。
     */
    private BaseSpinner spinnerMinute2 = null;

    /**
     * カレンダのパネルです。
     */
    private BaseCalendarPanel calendarDialog = null;

    /**
     * 画面間パラメータを取得です。
     */
    private  TermAlarmParamCP cp = null;

    /**
     * タイマ計算の簡易起動日時です。
     */
    private Time kanniKidoMdt = null;

    /**
     * 登録値を格納するBOです。
     */
    private TermAlarmSetupBO setupBO = null;

    //CWK2-0030MA 追加開始
    /**
     * アラームタイマ情報格納BOです。
     */
    private TermAlarmSetupBO alarmTimerBO = null;
    //CWK2-0030MA 追加終了

    /**
     * サーバ処理結果を格納するレスポンスBOです。
     */
    private TermAlarmSetupBO resBO = null;

    /**
     * アラーム設定一覧の画面です。
     */
    private AlarmSetupListCL almListCL = null;

    /**
     * アラーム番号です。
     */
    private long almID = NullValueConstants.LONG_NULL;

    /**
     * 選択ラジオボタン判断値です。
     */
    private boolean select;

    /**
     * Calendarインスタンスです。
     */
    private Calendar gCalendar = Calendar.getInstance();

    /**
     * アラーム通知タイマーです。
     */
    private Timer myTimer = new Timer(true);

    /**
     * アラーム通知タイマータスクです。
     */
    private TimerTask refreshDisp = null;

    /**
     * アラーム通知タイマータスクです。
     */
    private long delayTime = 0;

    /**
     * サーバエラー発生フラグです。
     */
    private boolean errFlg = false;

    /**
     * 起動されている端末アラーム設定画面を保持するMAPです。
     */
    private static Map clMap = new HashMap();

    /**
     * この画面に対応するアラーム設定IDです。
     */
    private long thisAlarmSetId = NullValueConstants.LONG_NULL;

    /**
     * <p>[概 要] [端末アラーム設定画面]の画面間パラメータです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParameter 画面間パラメータ
     */
    public void receiveParameter(Object newParameter) {
        receiveParameter(null, newParameter);
    }

    /**
     * <p>[概 要] [端末アラーム設定画面]の画面間パラメータです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParameter 画面間パラメータ
     * @param newParentFrame 親画面
     */
    public void receiveParameter(AbstractFrame newParentFrame, Object newParameter) {

        if (newParentFrame instanceof AlarmSetupListCL) {
            almListCL = (AlarmSetupListCL)newParentFrame;
        }
        if (newParameter instanceof TermAlarmParamCP) {
            cp = (TermAlarmParamCP)newParameter;
            pramChk(cp);
        }
    }

    /**
     * <p>[概 要] アラーム設定一覧から取得したパラメータの画面表示です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParameter 画面間パラメータ
     */
    public void pramChk(TermAlarmParamCP newParameter) {

        cp = newParameter;

        // 対応番号を設定します。
        supportTextField.setText(cp.getTaiouNo());
        // エリア表示を設定します。
        areaTextField.setText(cp.getSitenNm());
        // 県域を設定します。
        kenikiTextField.setText(cp.getEigyoNm());
        // CWK2-0146SP 修正開始
        //// サービスセンタを設定します。
        //serviceCenTextField.setText(cp.getScNm());
        //// フロアを設定します。
        //equipManageTextField.setText(cp.getFloorNm());
        // サービスセンタを設定します。
        if (cp.getScNm() == null || cp.getScNm().length() == 0) {
            serviceCenTextField.setText("－");
        } else {
            serviceCenTextField.setText(cp.getScNm());
        }
        // フロアを設定します。
        if (cp.getFloorNm() == null || cp.getFloorNm().length() == 0) {
            equipManageTextField.setText("－");
        } else {
            equipManageTextField.setText(cp.getFloorNm());
        }
        // CWK2-0146SP 修正終了

        // ビルを設定します。
        String bilRank = cp.getBilRank();
        if (bilRank == null) {
            bilRank = STR_NO_DATA;
        } else if (bilRank.equals("　")) {
            // 全角スペースは空文字
            bilRank = "";
        }
        String billNm = cp.getBillNm();
        // CWK2-0146SP 修正開始
        //if (billNm == null) {
        //    billNm = "";
        //}
        //billTextField.setText(bilRank + billNm);
        if (billNm == null || billNm.length() == 0) {
            billTextField.setText("－");
        } else {
            billTextField.setText(bilRank + billNm);
        }
        // CWK2-0146SP 修正終了

        //CWK2-0149FC 削除開始
        //// 設備・号器を設定します。
        //String sotiId = cp.getSotiId();
        //if (sotiId != null) {
        //    // 装置IDが設定有り(監視対象)
        //CWK2-0149FC 削除終了
        int intGoki = cp.getGoki();
        String goki;
        if (intGoki == NullValueConstants.INT_NULL) {
            //CWK2-0149FC 修正開始
            //goki = "";
            goki = "-";
            //CWK2-0149FC 修正終了
        } else {
            goki = Integer.toString(cp.getGoki());
        }
        //CWK2-0149FC 修正開始
        //equipTextField.setText(StringUtil.rightPadding(cp.getSotiNm(), " ", 62)
        //        + StringUtil.leftPadding(goki, " ", 4));
        equipTextField.setText(StringUtil.rightPadding(
                StringUtil.rtrim(cp.getSotiNm()), " ", 80)
                + " " + StringUtil.leftPadding(goki, " ", 4));
        //} else {
        //    // 装置IDが設定無し(監視対象外)
        //
        //    equipTextField.setText(cp.getSotiNm());
        //}
        //CWK2-0149FC 修正終了

        if (cp.getAlmsId() != NullValueConstants.LONG_NULL) {
            // アラーム名称を設定します。
            alarmNmTextField.setText(cp.getAlmNm());
            // 通知内容を設定します。
            alarmConTentsTextArea.setText(cp.getTuchiNm());
            // 通知時間を設定します。
            SimpleDateFormat sdfTime = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
            if (cp.getTuchiMtm() != null) {
                // 通知時間が設定されている場合です。
                kanniKidoRadioButton.setSelected(true);
                selectCheck(false);
                // 通知時間を画面に表示します。
                String timeString = sdfTime.format(new Date(cp.getTuchiMtm().getTime()));
                spinnerHour.setValue(new Integer(timeString.substring(11, 13)));
                spinnerMinute.setValue(new Integer(timeString.substring(14, 16)));
                SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd");
                calendarDialog.setDate(dateFormat.format(cp.getTuchiMtm()));
            }

            // 通知間隔を設定します。
            if (cp.getTuchiIntval() != null && cp.getTuchiIntval().length() > 0) {
                // 通知間隔が設定されている場合です。
                intervalRadioButton.setSelected(true);
                selectCheck(true);
                // 通知間隔値を画面に表示します。
                String timInteval = (cp.getTuchiIntval());
                //tIntervalTextField.setText(timInteval.substring(0, 2));
                //mIntervalTextField.setText(timInteval.substring(2, 4));
                spinnerHour2.setValue(new Integer(timInteval.substring(0, 2)));
                spinnerMinute2.setValue(new Integer(timInteval.substring(2, 4)));

                // 繰り返し有効フラグを表示します。
                if (cp.getOrikaeFlg() == 0) {
                    afterRadioButton.setSelected(true);
                } else {
                    dailyRadioButton.setSelected(true);
                }
            }

            // 実行ボタンの制御をします。
            if (cp.getAlmNm() != null && cp.getAlmNm().trim().length() > 0
                    && cp.getTuchiNm() != null && cp.getTuchiNm().trim().length() > 0) {
                executeButton.setEnabled(true);
            } else {
                executeButton.setEnabled(false);
            }
        }

        // アラーム種別がシステムの場合は、システムを設定します。
        if (cp.getAlmSbt() == AlmSbtCdConstants.CD_SYSTEM) {
            alarmSyuTextField.setText(ALM_SBT_CD_SYSTEM);
        } else {
            // その他の場合は、アラームを設定します。
            alarmSyuTextField.setText(ALM_SBT_CD_ALARM);
        }

        // アラーム種別がシステムの場合は、日時選択を不可にします。
        if (cp.getAlmSbt() == AlmSbtCdConstants.CD_SYSTEM) {
            kanniKidoRadioButton.setEnabled(false);
        }

    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private TermAlarmSetupCL() {
        super(true);
        initialize();
    }

    /**
     * <p>[概 要] 変更可能判断です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSelect コンポ活性化判断
     */
    private void selectCheck (boolean newSelect) {
        spinnerHour2.setEnabled(newSelect);
        spinnerMinute2.setEnabled(newSelect);
        afterRadioButton.setEnabled(newSelect);
        dailyRadioButton.setEnabled(newSelect);
        calendarDialog.getCalendarBtn().setEnabled(!newSelect);
        calendarDialog.getDateTxtFld().setEnabled(!newSelect);
        spinnerHour.setEnabled(!newSelect);
        spinnerMinute.setEnabled(!newSelect);
    }

    /**
     * <p>[概 要] サーバからのメッセージ受信通知を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param message サーバからのメッセージ
     */
    public void receiveMessage(ICsMessage message) {
        if (MHH.isDebug()) {
            MHH.debug("=>受信メッセージ:" + message.toString());
        }
        this.setEnabled(true);
        // サーバでの正常終了／異常終了の判定をします。
        if (!message.isProcessResultError()) {
            // 正常終了の場合です。

            resBO = (TermAlarmSetupBO)message;
            almID = resBO.getAlmsId();
            thisAlarmSetId = almID;

            if (almID != NullValueConstants.LONG_NULL) {
                // 画面をマップに登録します。
                if (MHH.isDebug()) {
                    MHH.debug("アラーム番号:" + thisAlarmSetId + "でアラーム設定画面を保存しました。");
                }
                TermAlarmSetupCL.clMap.put(Long.toString(thisAlarmSetId), this);
                // 次回通知時間と現在日付の差を取得し、次回通知時刻とする。
                delayTime = resBO.getTuchiMtm().getTime() - new Date().getTime();
                if (delayTime <= 0) {
                    // 次回通知時刻が現在の時間よりも過去になってしまった場合、一分後に通知する。
                    delayTime = 60 * 1000;
                }

                // アラーム種別の判断
                if (resBO.getAlmSbt() == AlmSbtCdConstants.CD_ALM) {
                    //CWK2-0030MA 追加開始
                    // パラメータ設定
                    alarmTimerBO = setupBOCopy(setupBO);
                    //CWK2-0030MA 追加終了
                    // タイマーで起動するタスクを設定します。
                    callAlarmNotice(delayTime);
                }

                // アラーム設定一覧画面初期化と、自画面の消去を行います
                doBackAlmSetup();

            } else {
                // エラーフラグをtrueにします。
                errFlg = true;
            }

        } else {
            // 異常終了の場合です。
            errFlg = true;
        }
    }

    //CWK2-0030MA 追加開始
    /**
     * <p>[概 要] アラーム設定ＢＯのコピーＢＯを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param valueBO コピー元アラーム設定ＢＯ
     * @return コピー後アラーム設定ＢＯ
     */
    private TermAlarmSetupBO setupBOCopy(TermAlarmSetupBO valueBO) {
        TermAlarmSetupBO returnBO = new TermAlarmSetupBO();
        returnBO.setAlmNm(valueBO.getAlmNm());
        returnBO.setKanniKidoMdt(valueBO.getKanniKidoMdt());
        returnBO.setTuchiIntval(valueBO.getTuchiIntval());
        returnBO.setTuchiMtm(valueBO.getTuchiMtm());
        returnBO.setOrikaeFlg(valueBO.getOrikaeFlg());
        returnBO.setTuchiNm(valueBO.getTuchiNm());
        returnBO.setTaiouId(valueBO.getTaiouId());
        returnBO.setAlmSbt(valueBO.getAlmSbt());
        returnBO.setAlmKidoFlg(valueBO.getAlmKidoFlg());
        returnBO.setAlmsId(valueBO.getAlmsId());
        returnBO.setRedoFlg(valueBO.getRedoFlg());
        returnBO.setInitFlg(valueBO.getInitFlg());
        returnBO.setGekijinFlg(valueBO.isGekijinFlg());
        return returnBO;
    }
    //CWK2-0030MA 追加終了

    /**
     * <p>[概 要] アラーム設定画面の初期処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initialize() {

        // 機能IDを設定します。
        this.setFunctionId(FUNCTION_ID);
        // タイトルを設定します。
        this.setTitle(FUNCTION_NAME);

        // 実行時及び本番環境ではコメントアウト(VisualEditor編集用)
        //this.setBounds(0, 0, 886, 395);
        // 実行時及び本番環境ではコメント解除(実行時及び本番環境用)
        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 886, 402));

        // メインパネルをコンテンツに設定します。
        this.setContentPane(getJContentPane());

        // CWK2-0104FC 追加開始
        // フォーカストラヴァーサルポリシーを生成します。
        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
        order.addOrderComponent(getAlarmNmTextField());
        order.addOrderComponent(getAlarmConTextArea().getTextArea());
        order.addOrderComponent(getBaseRadioButton());
        order.addOrderComponent(((JSpinner.NumberEditor)getSpinnerHour2().getEditor()).getTextField());
        order.addOrderComponent(((JSpinner.NumberEditor)getSpinnerMinute2().getEditor()).getTextField());
        order.addOrderComponent(getAfterRadioButton());
        order.addOrderComponent(getDailyRadioButton());
        order.addOrderComponent(getBaseRadioButton1());
        order.addOrderComponent(getCalendarDialog().getDateTxtFld());
        order.addOrderComponent(getCalendarDialog().getCalendarBtn());
        order.addOrderComponent(((JSpinner.NumberEditor)getSpinnerHour().getEditor()).getTextField());
        order.addOrderComponent(((JSpinner.NumberEditor)getSpinnerMinute().getEditor()).getTextField());
        order.addOrderComponent(getExecuteButton());
        order.addOrderComponent(getCloseButton());
        this.setFocusTraversalPolicy(order);
        // CWK2-0104FC 追加終了

        // ラジオボタングループを設定します。
        ButtonGroup group1 = new ButtonGroup();
        group1 = new ButtonGroup();
        group1.add(intervalRadioButton);
        group1.add(kanniKidoRadioButton);
        //group1.getSelection();

        ButtonGroup group2 = new ButtonGroup();
        group2.add(afterRadioButton);
        group2.add(dailyRadioButton);
        //group2.getSelection();

        alarmNmTextField.requestFocus();
        // 実行ボタンを不活性にします。
        executeButton.setEnabled(false);
        // 通知間隔を設定します。
        kanniKidoRadioButton.setSelected(false);
        intervalRadioButton.setSelected(true);
        selectCheck(true);
        // 繰り返しフラグを設定します。
        afterRadioButton.setSelected(true);
        dailyRadioButton.setSelected(false);

//        // アラーム種別がシステムの場合は、日時選択を不可にします。
//        if (cp.getAlmSbt() == AlmSbtCdConstants.CD_SYSTEM) {
//            kanniKidoRadioButton.setEnabled(false);
//        }

    }

    /**
     * <p>[概 要] コンテントペインを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return コンテントペイン
     */
    private BasePanel getJContentPane() {
        if (jContentPane == null) {
            jContentPane = new BasePanel();
            jContentPane.setLayout(null);
            jContentPane.add(getSupportNoLabel(), null);
            jContentPane.add(getAreaLabel(), null);
            jContentPane.add(getKenikiLabel(), null);
            jContentPane.add(getServiceCenterLabel(), null);
            jContentPane.add(getBillLabel(), null);
            jContentPane.add(getEquipLabel(), null);
            jContentPane.add(getEquipManageLabel(), null);
            jContentPane.add(getAlarmNmLabel(), null);
            jContentPane.add(getAlarmContentsLabel(), null);
            // CWK2-0104FC 追加開始
            jContentPane.add(getAlarmConTentsComment1Label(), null);
            jContentPane.add(getAlarmConTentsComment2Label(), null);
            // CWK2-0104FC 追加終了
            jContentPane.add(getSupportTextField(), null);
            jContentPane.add(getAreaTextField(), null);
            jContentPane.add(getKenikiTextField(), null);
            jContentPane.add(getServiceCenTextField(), null);
            jContentPane.add(getBillTextField(), null);
            jContentPane.add(getEquipTextField(), null);
            jContentPane.add(getEquipManageTextField(), null);
            jContentPane.add(getAlarmNmTextField(), null);
            jContentPane.add(getAlarmSyuLabel(), null);
            jContentPane.add(getAlarmSyuTextField(), null);
            jContentPane.add(getAlarmConTextArea(), null);
            // 時間・日時ラジオボタンです。
            jContentPane.add(getBaseRadioButton(), null);
            jContentPane.add(getBaseRadioButton1(), null);
            // 時間設定用パネルです。
            jContentPane.add(getPanelInput(), null);
            jContentPane.add(getPanelInput1(), null);
            jContentPane.add(getExecuteButton(), null);
            jContentPane.add(getCloseButton(), null);
        }
        return jContentPane;
    }

    /**
     * <p>[概 要] 対応番号ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応番号ラベル
     */
    private BaseLabel getSupportNoLabel() {
        if (supportNo == null) {
            supportNo = new BaseLabel();
            supportNo.setBounds(12, 12, 110, 25);
            supportNo.setText("対応番号：");
        }
        return  supportNo;
    }

    /**
     * <p>[概 要] エリアラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エリアラベル
     */
    private BaseLabel getAreaLabel() {
        if (areaLabel == null) {
            areaLabel = new BaseLabel();
            areaLabel.setBounds(12, 42, 110, 25);
            areaLabel.setText("エリア：");
        }
        return  areaLabel;
    }

    /**
     * <p>[概 要] 県域ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域ラベル
     */
    private BaseLabel getKenikiLabel() {
        if (kenikiLabel == null) {
            kenikiLabel = new BaseLabel();
            kenikiLabel.setBounds(214, 42, 48, 25);
            kenikiLabel.setText("県域：");
        }
        return  kenikiLabel;
    }

    /**
     * <p>[概 要] サービスセンタラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタラベル
     */
    private BaseLabel getServiceCenterLabel() {
        if (serviceCenterLabel == null) {
            serviceCenterLabel = new BaseLabel();
            serviceCenterLabel.setBounds(335, 42, 108, 25);
            serviceCenterLabel.setText("サービスセンタ：");
        }
        return  serviceCenterLabel;
    }

    /**
     * <p>[概 要] ビルラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルラベル
     */
    private BaseLabel getBillLabel() {
        if (billLabel == null) {
            billLabel = new BaseLabel();
            billLabel.setBounds(570, 42, 48, 25);
            billLabel.setText("ビル：");
        }
        return  billLabel;
    }

    /**
     * <p>[概 要] フロアラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フロアラベル
     */
    private BaseLabel getEquipManageLabel() {
        if (equipManageLabel == null) {
            equipManageLabel = new BaseLabel();
            equipManageLabel.setBounds(12, 72, 110, 25);
            equipManageLabel.setText("フロア：");
        }
        return  equipManageLabel;
    }

    /**
     * <p>[概 要] 設備・号器ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備・号器ラベル
     */
    private BaseLabel getEquipLabel() {
        if (equipLabel == null) {
            equipLabel = new BaseLabel();
            equipLabel.setBounds(12, 102, 110, 25);
            equipLabel.setText("設備・号器：");
        }
        return  equipLabel;
    }

    /**
     * <p>[概 要] アラーム名称ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return アラーム名称ラベル
     */
    private BaseLabel getAlarmNmLabel() {
        if (alarmNm == null) {
            alarmNm = new BaseLabel();
            alarmNm.setBounds(12, 132, 100, 25);
            alarmNm.setText("アラーム名称：");
            Font font = new Font(alarmNm.getFont().getFontName(),
                    Font.BOLD, alarmNm.getFont().getSize() + 1);
            alarmNm.setFont(font);
        }
        return  alarmNm;
    }

    /**
     * <p>[概 要] アラーム種別ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return アラーム種別ラベル
     */
    private BaseLabel getAlarmSyuLabel() {
        if (alarmSyu == null) {
            alarmSyu = new BaseLabel();
            alarmSyu.setBounds(324, 132, 100, 25);
            alarmSyu.setText("アラーム種別：");
        }
        return  alarmSyu;
    }

    /**
     * <p>[概 要] 通知内容ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通知内容ラベル
     */
    private BaseLabel getAlarmContentsLabel() {
        if (alarmContentsLabel == null) {
            alarmContentsLabel = new BaseLabel();
            alarmContentsLabel.setBounds(12, 162, 96, 25);
            alarmContentsLabel.setText("通知内容：");
            Font font = new Font(alarmContentsLabel.getFont().getFontName(),
                    Font.BOLD, alarmContentsLabel.getFont().getSize() + 1);
            alarmContentsLabel.setFont(font);
        }
        return  alarmContentsLabel;
    }

    // CWK2-0104FC 追加開始
    /**
     * <p>[概 要] 通知内容コメントラベル（１行目）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通知内容コメントラベル（１行目）
     */
    private BaseLabel getAlarmConTentsComment1Label() {
        if (alarmConTentsComment1Label == null) {
            alarmConTentsComment1Label = new BaseLabel();
            alarmConTentsComment1Label.setBounds(12, 250, 300, 50);
            alarmConTentsComment1Label.setText("※通知内容には改行を入力しないで下さい。");
        }
        return  alarmConTentsComment1Label;
    }

    /**
     * <p>[概 要] 通知内容コメントラベル（２行目）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通知内容コメントラベル（２行目）
     */
    private BaseLabel getAlarmConTentsComment2Label() {
        if (alarmConTentsComment2Label == null) {
            alarmConTentsComment2Label = new BaseLabel();
            alarmConTentsComment2Label.setBounds(12, 270, 300, 50);
            alarmConTentsComment2Label.setText("　設定登録時にエラーとなります。");
        }
        return  alarmConTentsComment2Label;
    }
    // CWK2-0104FC 追加終了

    /**
     * <p>[概 要] 時間ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間ラベル
     */
    private BaseLabel getTuchiIntvalLabel() {
        if (tuchiIntvalLabel == null) {
            tuchiIntvalLabel = new BaseLabel();
            tuchiIntvalLabel.setBounds(12, 27, 48, 25);
            tuchiIntvalLabel.setText("時間：");
        }
        return  tuchiIntvalLabel;
    }

    /**
     * <p>[概 要] 時間ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間ラベル
     */
    private BaseLabel getTIntervalLabel() {
        if (tIntervalLabel == null) {
            tIntervalLabel = new BaseLabel();
            tIntervalLabel.setBounds(120, 27, 42, 25);
            tIntervalLabel.setText("時間");
        }
        return  tIntervalLabel;
    }

    /**
     * <p>[概 要] 分ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 分ラベル
     */
    private BaseLabel getMIntervalLabel() {
        if (mIntervalLabel == null) {
            mIntervalLabel = new BaseLabel();
            mIntervalLabel.setBounds(224, 27, 24, 25);
            mIntervalLabel.setText("分");
        }
        return  mIntervalLabel;
    }

    /**
     * <p>[概 要] 通知時間の日時ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通知時間の日時ラベル
     */
    private BaseLabel getKinnKidoLabel() {
        if (kinnKidoLabel == null) {
            kinnKidoLabel = new BaseLabel();
            kinnKidoLabel.setBounds(12, 12, 48, 25);
            kinnKidoLabel.setText("日時：");
        }
        return  kinnKidoLabel;
    }

    /**
     * <p>[概 要] 通知時間の時ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通知時間の時ラベル
     */
    private BaseLabel getTCalendarLabel() {
        if (tCalendarLabel == null) {
            tCalendarLabel = new BaseLabel();
            tCalendarLabel.setBounds(292, 12, 24, 25);
            tCalendarLabel.setText("時");
        }
        return  tCalendarLabel;
    }

    /**
     * <p>[概 要] 通知時間の分ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通知時間の分ラベル
     */
    private BaseLabel getMCalendarLabel() {
        if (mCalendarLabel == null) {
            mCalendarLabel = new BaseLabel();
            mCalendarLabel.setBounds(376, 12, 24, 25);
            mCalendarLabel.setText("分");
        }
        return  mCalendarLabel;
    }

    /**
     * <p>[概 要] 入力項目パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 入力項目パネル
     */
    private BasePanel getPanelInput() {
        if (panelInput == null) {
            dailyFlagLabel = new BaseLabel();
            afterFlagLabel = new BaseLabel();
            panelInput = new BasePanel();
            BaseTitledBorder tb = new BaseTitledBorder("");
            panelInput.setBorder(tb);
            panelInput.setLayout(null);
            panelInput.setBounds(416, 191, 323, 78);
            panelInput.add(getSpinnerHour2(), null);
            panelInput.add(getSpinnerMinute2(), null);
            panelInput.add(getAfterRadioButton(), null);
            panelInput.add(getDailyRadioButton(), null);
            panelInput.add(afterFlagLabel, null);
            panelInput.add(dailyFlagLabel, null);
            panelInput.add(getTuchiIntvalLabel(), null);
            panelInput.add(getTIntervalLabel(), null);
            panelInput.add(getMIntervalLabel(), null);
        }
        return panelInput;
    }

    /**
     * <p>[概 要] 通知時間のパネルです。
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通知時間のパネル
     */
    private BasePanel getPanelInput1() {
        if (panelInput1 == null) {
            panelInput1 = new BasePanel();
            panelInput1.setBounds(416, 277, 412, 48);
            panelInput1.setLayout(null);
            BaseTitledBorder tb = new BaseTitledBorder("");
            panelInput1.setBorder(tb);
            panelInput1.add(getCalendarDialog(), null);
            panelInput1.add(getSpinnerHour(), null);
            panelInput1.add(getSpinnerMinute(), null);
            panelInput1.add(getKinnKidoLabel(), null);
            panelInput1.add(getTCalendarLabel(), null);
            panelInput1.add(getMCalendarLabel(), null);
        }
        return panelInput1;
    }

    /**
     * <p>[概 要] 対応番号テキストフィールドを返します。</p>
     * <p>[詳 細] 入力文字16バイト制限です。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応番号テキストフィールド
     */
    private BaseTextField getSupportTextField() {
        if (supportTextField == null) {
            supportTextField = new BaseTextField();
            supportTextField.setBounds(128, 12, 80, 25);
            supportTextField.setLimitLen(16, false);
            supportTextField.setEditable(false);
            // フォーカスしない
            supportTextField.setFocusable(false);
        }
        return supportTextField;
    }

    /**
     * <p>[概 要] エリアテキストフィールドを返します。</p>
     * <p>[詳 細] 入力文字10バイト制限です。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エリアテキストフィールド
     */
    private BaseTextField getAreaTextField() {
        if (areaTextField == null) {
            areaTextField = new BaseTextField();
            areaTextField.setBounds(128, 42, 80, 25);
            areaTextField.setLimitLen(10, false);
            areaTextField.setEditable(false);
            // フォーカスしない
            areaTextField.setFocusable(false);
        }
        return areaTextField;
    }

    /**
     * <p>[概 要] 県域テキストフィールドを返します。</p>
     * <p>[詳 細] 入力文字10バイト制限です。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域テキストフィールド
     */
    private BaseTextField getKenikiTextField() {
        if (kenikiTextField == null) {
            kenikiTextField = new BaseTextField();
            kenikiTextField.setBounds(250, 42, 80, 25);
            kenikiTextField.setLimitLen(10, false);
            kenikiTextField.setEditable(false);
            // フォーカスしない
            kenikiTextField.setFocusable(false);
        }
        return kenikiTextField;
    }

    /**
     * <p>[概 要] サービスセンタテキストフィールドを返します。</p>
     * <p>[詳 細] 入力文字20バイト制限です。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタテキストフィル
     */
    private BaseTextField getServiceCenTextField() {
        if (serviceCenTextField == null) {
            serviceCenTextField = new BaseTextField();
            serviceCenTextField.setBounds(435, 42, 130, 25);
            serviceCenTextField.setLimitLen(20, false);
            serviceCenTextField.setEditable(false);
            // フォーカスしない
            serviceCenTextField.setFocusable(false);
        }
        return serviceCenTextField;
    }

    /**
     * <p>[概 要] ビルテキストフィールドを返します。</p>
     * <p>[詳 細] 入力文字40バイト制限です。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルテキストフィールド
     */
    private BaseTextField getBillTextField() {
        if (billTextField == null) {
            billTextField = new BaseTextField();
            // CWK2-0150 FC 修正開始
//            billTextField.setBounds(614, 42, 184, 25);
//            billTextField.setLimitLen(26, false);
            billTextField.setBounds(614, 42, 252, 25);
            billTextField.setLimitLen(40, false);
            // CWK2-0150 FC 修正終了
            billTextField.setEditable(false);
            // フォーカスしない
            billTextField.setFocusable(false);
        }
        return billTextField;
    }

    /**
     * <p>[概 要] フロアテキストフィールドを返します。</p>
     * <p>[詳 細] 入力文字40バイト制限です。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フロアテキストフィールド
     */
    private BaseTextField getEquipManageTextField() {
        if (equipManageTextField == null) {
            equipManageTextField = new BaseTextField();
            equipManageTextField.setBounds(128, 72, 250, 25);
            equipManageTextField.setLimitLen(40, false);
            equipManageTextField.setEditable(false);
            // フォーカスしない
            equipManageTextField.setFocusable(false);
        }
        return equipManageTextField;
    }

    /**
     * <p>[概 要] 設備・号器テキストフィールドを返します。</p>
     * <p>[詳 細] 入力文字80バイト制限です。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備・号器テキストフィールド
     */
    private BaseTextField getEquipTextField() {
        if (equipTextField == null) {
            equipTextField = new BaseTextField();
            // CWK2-0150SP 修正開始
//            equipTextField.setBounds(128, 102, 500, 25);
//            equipTextField.setLimitLen(80, false);
            equipTextField.setBounds(128, 102, 522, 25);
            equipTextField.setLimitLen(85, false);
            // CWK2-0150SP 修正終了
            equipTextField.setEditable(false);
            // フォーカスしない
            equipTextField.setFocusable(false);
        }
        return equipTextField;
    }

    /**
     * <p>[概 要] アラーム名称テキストフィールドを返します。</p>
     * <p>[詳 細] 入力文字30バイト制限です。</p>
     * <p>[備 考] 特にありません。</p>
     * @return アラーム名称テキストフィールド
     */
    private BaseTextField getAlarmNmTextField() {
        if (alarmNmTextField == null) {
            alarmNmTextField = new BaseTextField();
            alarmNmTextField.setLimitLen(30, false);
            alarmNmTextField.setEditable(true);
            alarmNmTextField.setBounds(128, 132, 190, 25);
            alarmNmTextField.addKeyListener (new KeyListener() {
                public void keyPressed(KeyEvent newE) {
                }
                public void keyTyped(KeyEvent newE) {
                }
                public void keyReleased(KeyEvent newE) {
                    // アラーム名称を取得
                    String alNm = alarmNmTextField.getText();
                    // 通知内容を取得
                    String alNaiyo = alarmConTentsTextArea.getText();
                    if (alNm != null && alNm.trim().length() > 0
                            && alNaiyo != null && alNaiyo.trim().length() > 0) {
                        executeButton.setEnabled(true);
                    } else {
                        executeButton.setEnabled(false);
                    }
                }
            });
        }
        return alarmNmTextField;
    }

    /**
     * <p>[概 要] アラーム種別テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return アラーム種別テキストフィールド
     */
    private BaseTextField getAlarmSyuTextField() {
        if (alarmSyuTextField == null) {
            alarmSyuTextField = new BaseTextField();
            alarmSyuTextField.setLimitLen(10, false);
            alarmSyuTextField.setEditable(false);
            alarmSyuTextField.setBounds(430, 133, 60, 25);
            // フォーカスしない
            alarmSyuTextField.setFocusable(false);
        }
        return alarmSyuTextField;
    }

    /**
     * <p>[概 要] 通知内容テキストフィールドを返します。</p>
     * <p>[詳 細] 入力文200バイト制限です。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通知内容テキストフィールド
     */
    private BaseTextArea getAlarmConTextArea() {
        if (alarmConTentsTextArea == null) {
            alarmConTentsTextArea = new BaseTextArea();
            alarmConTentsTextArea.setBounds(12, 192, 328, 72);
            alarmConTentsTextArea.setLimitLen(200);
            alarmConTentsTextArea.getTextArea().addKeyListener (new KeyListener() {
                public void keyReleased(KeyEvent newE) {
                    // アラーム名称を取得します。
                    String alNm = alarmNmTextField.getText();
                    // 通知内容を取得します。
                    String alNaiyo = alarmConTentsTextArea.getText();
                    if (alNm != null && alNm.trim().length() > 0
                            && alNaiyo != null && alNaiyo.trim().length() > 0) {
                        executeButton.setEnabled(true);
                    } else {
                        executeButton.setEnabled(false);
                    }
                }
                public void keyPressed(KeyEvent newE) {
                }
                public void keyTyped(KeyEvent newE) {
                }
            });
        }
        return alarmConTentsTextArea;
    }

    /**
     * <p>[概 要] 実行ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行ボタン
     * @see ButtonGroup
     */
    private BaseButton getExecuteButton() {
        if (executeButton == null) {
            executeButton = new BaseButton();
            executeButton.setBounds(13, 337, 96, 25);
            executeButton.setText("実  行");
            executeButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // 激甚フラグチェックをします。
                    if (isGekijin(cp.getWeOpcFlg())) {
                        return;
                    }
                    executeActionPerformed();
                }
            });
        }
        return executeButton;
    }

    /**
     * <p>[概 要] 閉じる押下時に呼ばれます。<p>
     * <p>[詳 細] 特にありません。<p>
     * <p>[備 考] 特にありません。<p>
     */
    public void doCloseActionPerformed() {
        // アラーム設定一覧画面を起動します。
        doBackAlmSetup();
    }

    /**
     * <p>[概 要] アラーム設定画面を起動します。<p>
     * <p>[詳 細] 特にありません。<p>
     * <p>[備 考] 特にありません。<p>
     */
    public void doBackAlmSetup() {
        if (almListCL != null) {
            almListCL.callBack();
            almListCL.setVisible(true);
        }

        // 画面閉じます。
        closeActionPerformed();
    }

    /**
     * <p>[概 要] 閉じるボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 閉じるボタン
     * @see ButtonGroup
     */
    private BaseButton getCloseButton() {
        if (closeButton == null) {
            closeButton = new BaseButton();
            closeButton.setLocation(755, 337);
            closeButton.setText("閉じる");
            closeButton.addActionListener(new CloseButtonActionAdapter(this));
        }
        return closeButton;
    }

    /**
     * <p>[概 要] 時間ラジオボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時間選択ラジオボタン
     */
    private BaseRadioButton getBaseRadioButton() {
        if (intervalRadioButton == null) {
            intervalRadioButton = new BaseRadioButton();
            intervalRadioButton.setBounds(388, 218, 24, 25);
        }
        intervalRadioButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                selectCheck(true); // 時間選択の場合です。
            }
        });
        return intervalRadioButton;
    }

    /**
     * <p>[概 要] 日付ラジオボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 日付ラジオボタン
     */
    private BaseRadioButton getBaseRadioButton1() {
        if (kanniKidoRadioButton == null) {
            kanniKidoRadioButton = new BaseRadioButton();
            kanniKidoRadioButton.setBounds(388, 291, 24, 25);
        }
        kanniKidoRadioButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                selectCheck(false); // 日付選択の場合です。
            }
        });
        return kanniKidoRadioButton;
    }

    /**
     * <p>[概 要] 通知時間の後ラジオボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通知時間の後ラジオボタン
     */
    private BaseRadioButton getAfterRadioButton() {
        if (afterRadioButton == null) {
            afterRadioButton = new BaseRadioButton();
            afterRadioButton.setText("後");
            afterRadioButton.setBounds(260, 12, 46, 25);
        }
        return afterRadioButton;
    }

    /**
     * <p>[概 要] 通知時間の毎ラジオボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通知時間の毎ラジオボタン
     */
    private BaseRadioButton getDailyRadioButton() {
        if (dailyRadioButton == null) {
            dailyRadioButton = new BaseRadioButton();
            dailyRadioButton.setText("毎");
            dailyRadioButton.setBounds(260, 42, 46, 25);
        }
        return dailyRadioButton;
    }

    /**
     * <p>[概 要] 時スピンボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時スピンボタン
     */
    private BaseSpinner getSpinnerHour() {
        if (spinnerHour == null) {
            spinnerHour = new BaseSpinner();
            // スピンボタンの範囲を設定します。
            spinnerHour.setDefinition(0, 0, 23, 1, "#00");
            // 初期値を設定します。
            spinnerHour.setValue(new Integer(0));
            spinnerHour.setLocation(238, 12);
            // スピンボタンを短くしたい為、サイズを変更しています。
            // 基本的にはデフォルトサイズを使用して下さい。
            spinnerHour.setSize(48, 25);
        }
        return spinnerHour;
    }

    /**
     * <p>[概 要] 分スピンボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 分スピンボタン
     */
    private BaseSpinner getSpinnerMinute() {
        if (spinnerMinute == null) {
            spinnerMinute = new BaseSpinner();
            // スピンボタンの範囲を設定します。
            spinnerMinute.setDefinition(0, 0, 59, 1, "#00");
            // 初期値を設定
            spinnerMinute.setValue(new Integer(0));
            spinnerMinute.setLocation(322, 12);
            // スピンボタンを短くしたい為、サイズを変更しています。
            // 基本的にはデフォルトサイズを使用して下さい。
            spinnerMinute.setSize(48, 25);
        }
        return spinnerMinute;
    }

    /**
     * <p>[概 要] カレンダパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return カレンダパネル
     */
    private BaseCalendarPanel getCalendarDialog() {
        if (calendarDialog == null) {
            calendarDialog = new BaseCalendarPanel();
            calendarDialog.setLocation(66, 11);
        }
        return calendarDialog;
    }

    /**
     * <p>[概 要] 通知間隔指定用の時スピンボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 時スピンボタン
     */
    private BaseSpinner getSpinnerHour2() {
        if (spinnerHour2 == null) {
            spinnerHour2 = new BaseSpinner();
            // スピンボタンの範囲を設定します。
            spinnerHour2.setDefinition(0, 0, 24, 1, "#00");
            // 初期値を設定します。
            spinnerHour2.setValue(new Integer(0));
            spinnerHour2.setLocation(66, 27);
            // スピンボタンを短くしたい為、サイズを変更しています。
            // 基本的にはデフォルトサイズを使用して下さい。
            spinnerHour2.setSize(48, 25);
        }
        return spinnerHour2;
    }

    /**
     * <p>[概 要] 通知間隔指定用の分スピンボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 分スピンボタン
     */
    private BaseSpinner getSpinnerMinute2() {
        if (spinnerMinute2 == null) {
            spinnerMinute2 = new BaseSpinner();
            // スピンボタンの範囲を設定します。
            spinnerMinute2.setDefinition(0, 0, 59, 1, "#00");
            // 初期値を設定
            spinnerMinute2.setValue(new Integer(0));
            spinnerMinute2.setLocation(168, 27);
            // スピンボタンを短くしたい為、サイズを変更しています。
            // 基本的にはデフォルトサイズを使用して下さい。
            spinnerMinute2.setSize(48, 25);
        }
        return spinnerMinute2;
    }

    /**
     * <p>[概 要] ダイアログのボタンが押下されたときのアクションを行います。</p>
     * <p>[詳 細] 何もしません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param answer ボタン押下結果
     */
    public void receiveDialogAnswer(int answer) {
        // エラーの場合、画面を閉じます。
        if (errFlg) {
            // タイマーをキャンセルします。
            alarmNoticeCanCel();
        }
    }

    /**
     * <p>[概 要] 画面終了時に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void closeActionPerformed() {
        // フレームを破棄
        this.dispose();
    }

    /**
     * <p>[概 要] 変更パラメータを格納します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return パラメータ
     */
    private AlarmNoticeCP setValueBO() {

        AlarmNoticeCP paramBO =  new AlarmNoticeCP();
        // 画面間パラメータを設定します。

        paramBO.setSitenCd(cp.getSitenCd());
        paramBO.setSitenNm(cp.getSitenNm());
        paramBO.setEigyoCd(cp.getEigyoCd());
        paramBO.setEigyoNm(cp.getEigyoNm());
        paramBO.setScCd(cp.getScCd());
        paramBO.setScNm(cp.getScNm());
        paramBO.setBillId(cp.getBillId());
        paramBO.setBillNm(cp.getBillNm());
        paramBO.setBilRank(cp.getBilRank());
        paramBO.setFloorCd(cp.getFloorCd());
        paramBO.setFloorNm(cp.getFloorNm());
        paramBO.setSotiId(cp.getSotiId());
        paramBO.setSotiNm(cp.getSotiNm());
        paramBO.setGoki(cp.getGoki());
        paramBO.setSisnkaiCd(cp.getSisnkaiCd());
        paramBO.setSisnkaiNm(cp.getSisnkaiNm());
        paramBO.setTaiouId(cp.getTaiouId());
        paramBO.setTaiouNo(cp.getTaiouNo());
        paramBO.setAlmSbt(cp.getAlmSbt());
        paramBO.setAlmKidoFlg(cp.getAlmKidoFlg());
        paramBO.setWeOpcFlg(cp.getWeOpcFlg());

        // アラームIDを設定します。
        paramBO.setAlmsId(almID);

        // 通知名称と通知内容を設定します。
        //CWK2-0030MA 修正開始
        ////CWK2-0146SP 修正開始
        ////paramBO.setAlmNm(alarmNmTextField.getText());
        ////paramBO.setTuchiNm(alarmConTentsTextArea.getText());
        //paramBO.setAlmNm(setupBO.getAlmNm());
        //paramBO.setTuchiNm(setupBO.getTuchiNm());
        ////CWK2-0146SP 修正終了
        paramBO.setAlmNm(alarmTimerBO.getAlmNm());
        paramBO.setTuchiNm(alarmTimerBO.getTuchiNm());
        //CWK2-0030MA 修正終了

        // 前回通知時の情報をセットします。
        paramBO.setTuchiMtm(resBO.getTuchiMtm());
        paramBO.setKnniKidoMdt(resBO.getKanniKidoMdt());
        //CWK2-0030MA 修正開始
        //paramBO.setOrikaeFlg(setupBO.getOrikaeFlg());
        //paramBO.setTuchiIntval(setupBO.getTuchiIntval());
        paramBO.setOrikaeFlg(alarmTimerBO.getOrikaeFlg());
        paramBO.setTuchiIntval(alarmTimerBO.getTuchiIntval());
        //CWK2-0030MA 修正終了
        return paramBO;
    }

    /**
     * <p>[概 要] チェック条件の対するダイアログを表示を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dialogChk ダイアログ
     * @param message ダイアログメッセージ
     * @param str 表示メッセージ
     */
    public void errorDialog(BaseDialog dialogChk, String message, String[] str) {
        SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
        dialogChk = BaseDialog.createDialog(this, this.getTitle(), sdf.format(new Date()),
                DialogConstants.BUTTON_KIND_OK, DialogConstants.MESSAGE_KIND_WARNING, message, str);
        // ダイアログを表示します。
        dialogChk.showDialog();
        return;
    }

    /**
     * <p>[概 要] 実行ボタンを押下した後の処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void executeActionPerformed() {
        ClientCommonInfo comm = ClientCommonInfo.getInstance();
        setupBO = new TermAlarmSetupBO();
        // アラーム名称画面入力チェックをします。
        String alamNm = alarmNmTextField.getText();
        if (alamNm == null || "".equals(StringUtil.rtrim(alamNm))) {
            errorDialog(dialog, INDISP_WARNING_DIALOG, new String[]{"アラーム名称"});
            return;
        }
        // アラーム名称をセットします。
        setupBO.setAlmNm(alamNm);

        // 通知内容画面入力チェックをします。
        String tuchiNm = alarmConTentsTextArea.getText();
        if (tuchiNm == null || "".equals(StringUtil.rtrim(tuchiNm))) {
            errorDialog(dialog, INDISP_WARNING_DIALOG, new String[]{"通知内容"});
            return;
        } else if (tuchiNm.indexOf("\n") >= 0) {
            errorDialog(dialog, CNTNTS_RTN_WARNING_DIALOG, new String[]{"通知内容"});
            return;
        } else if ((StringUtil.rtrim(tuchiNm)).getBytes().length > 200) {
            errorDialog(dialog, PLACE_WARNING_DIALOG, new String[]{"通知内容", "200"});
            return;
        }

        // 通知内容をセットします。
        setupBO.setTuchiNm(tuchiNm);

        // 通知時隔の時、画面入力チェックをします。
        if (intervalRadioButton.isEnabled() && intervalRadioButton.isSelected()) {
            // 通知時隔の時のチェックをします。
            if (spinnerHour2.getValue() == null
                    || StringUtil.rtrim(spinnerHour2.getValue().toString()).length() <= 0) {
                errorDialog(dialog, INDISP_WARNING_DIALOG, new String[]{"アラーム通知時間"});
                return;
            }
            // 通知時隔の分のチェックをします。
            if (spinnerMinute2.getValue() == null
                    || StringUtil.rtrim(spinnerMinute2.getValue().toString()).length() <= 0) {
                errorDialog(dialog, INDISP_WARNING_DIALOG, new String[]{"アラーム通知時間"});
                return;
            }
            int tInterval = Integer.parseInt(spinnerHour2.getValue().toString());
            int mInterval = Integer.parseInt(spinnerMinute2.getValue().toString());
            if (tInterval < 0 || tInterval > 24) {
                errorDialog(dialog, HANI_WARNING_DIALOG, new String[]{"アラーム通知時間", "0" , "24"});
                return;
            }
            if (mInterval < 0 || mInterval > 59) {
                errorDialog(dialog, HANI_WARNING_DIALOG, new String[]{"アラーム通知時間", "0" , "59"});
                return;
            }
            if (tInterval == 24 && mInterval > 0) {
                errorDialog(dialog, HANI_SPN_WARNING_DIALOG, new String[]{"アラーム通知時間"});
                return;
            }
            // 通知時隔の0000入力チェックをします。
            int chkZero = tInterval  +  mInterval;
            if (chkZero <= 0) {
                errorDialog(dialog, ZERO_WARNING_DIALOG, new String[]{"0000"});
                return;
            }

            // 通知時隔をセットします。
            String hr = spinnerHour2.getValue().toString();
            if (hr.length() == 1) {
                hr = "0" + hr;
            }
            String mt = spinnerMinute2.getValue().toString();
            if (mt.length() == 1) {
                mt = "0" + mt;
            }
            setupBO.setTuchiIntval(hr + mt);

            // 繰り返し有効をセットします。
            if (afterRadioButton.isSelected()) {
                setupBO.setOrikaeFlg(0);
            } else if (dailyRadioButton.isSelected()) {
                setupBO.setOrikaeFlg(1);
            }
            // 現在日時をセットします。
            gCalendar.setTime(new Date());
            gCalendar.set(Calendar.SECOND, 0);
            gCalendar.set(Calendar.MILLISECOND, 0);
            Time nowMdt = new Time(gCalendar.getTimeInMillis());

            // 通知時間をセットします。
            setupBO.setKanniKidoMdt(nowMdt);
            // 次回通知時間をセットします。
            long nextTime = nowMdt.getTime() + (tInterval * 60 + mInterval) * 60 * 1000;
            setupBO.setTuchiMtm(new Time(nextTime));
        }

        if (kanniKidoRadioButton.isEnabled() && kanniKidoRadioButton.isSelected()) {
            // 通知時間の日付を取得します。
            String calendarCheck = calendarDialog.getDate();
            if (calendarCheck == null || StringUtil.rtrim(calendarCheck).length() == 0) {
                errorDialog(dialog, INDISP_WARNING_DIALOG, new String[]{"通知日時"});
                return;
            }

            // 通知時間を取得します。
            String year =  calendarCheck.substring(0, 4);
            String month = calendarCheck.substring(5, 7);
            String day = calendarCheck.substring(8, 10);
            int sppinerHour = Integer.parseInt(spinnerHour.getValue().toString());
            int sppinerMin = Integer.parseInt(spinnerMinute.getValue().toString());

            // 現在日時を取得します。
            gCalendar.setTime(new Date());
            gCalendar.set(Calendar.SECOND, 0);
            gCalendar.set(Calendar.MILLISECOND, 0);
            Time nowMdt = new Time(gCalendar.getTimeInMillis());

            // 通知日時を取得します。
            Time endMdt = null;
            gCalendar.set(Integer.parseInt(year), Integer.parseInt(month) - 1,
                    Integer.parseInt(day), sppinerHour, sppinerMin, 0);
            gCalendar.set(Calendar.MILLISECOND, 0);
            endMdt = new Time(gCalendar.getTimeInMillis());

            // 通知日時 > 現在日時の場合の処理です。
            if (endMdt.before(nowMdt)) {
                // 確認メッセージを表示します。
                errorDialog(dialog, MIRAI_WARNING_DIALOG, new String[]{"通知日時"});
                return;
            }
            // 通知時間をセットします。
            setupBO.setKanniKidoMdt(nowMdt);
            // 次回通知時間をセットします。
            setupBO.setTuchiMtm(endMdt);

            // 繰り返し無効をセットします。
            setupBO.setOrikaeFlg(0);

            if (cp.getAlmsId() != NullValueConstants.LONG_NULL) {
                setupBO.setTuchiIntval(null);
            }

        }
        // 初期フラグをセットします。
        setupBO.setInitFlg(true);

        // アラーム種別セットします。
        int almSbt = 0;
        if (cp.getAlmSbt() == NullValueConstants.INT_NULL) {
            // 設定されていない場合は、「アラーム」を設定します。
            almSbt = AlmSbtCdConstants.CD_ALM;
        } else {
            // その他の場合は、画面間パラメータを設定します。
            almSbt = cp.getAlmSbt();
        }
        setupBO.setAlmSbt(almSbt);

        // アラーム起動フラグの設定処理です。
        int almKidoFlg = 0;
        if (cp.getAlmKidoFlg() == NullValueConstants.INT_NULL) {
            // 設定されていない場合は、「未使用」を設定します。
            almKidoFlg = AlmKidoFlgConstants.FLG_MISIYOU;
        } else {
            // その他の場合は、画面間パラメータを設定します。
            almKidoFlg = cp.getAlmKidoFlg();
        }
        setupBO.setAlmKidoFlg(almKidoFlg);

        // アラーム番号です。
        setupBO.setAlmsId(cp.getAlmsId());
        // 対応基本IDをセットします。
        setupBO.setTaiouId(cp.getTaiouId());
        // 東西ＯＰＣ識別ＣＤをセットします。
        setupBO.setOpcSbtCd(cp.getWeOpcFlg());
        // 端末IDをセットします。
        setupBO.setTermId(comm.getTermId());
        // 送信元機能名をセットします。
        setupBO.setSenderFunctionName(FUNCTION_ID);
        // 送信元機能名をセットします。
        setupBO.setSenderFunctionName(this.getTitle());
        // 激甚判定フラグをセットします。
        if ((cp.getWeOpcFlg() == OpsSbtCdConstants.EAST
                && ClientCommonInfo.getInstance().getEastOpcSvreFlag() == GekijinFlgConstants.CHANGE_DELIVERY)
                || (cp.getWeOpcFlg() == OpsSbtCdConstants.WEST
                    && ClientCommonInfo.getInstance().getWestOpcSvreFlag() == GekijinFlgConstants.CHANGE_DELIVERY)) {
            setupBO.setGekijinFlg(true);
        } else {
            setupBO.setGekijinFlg(false);
        }
        // サーバ側処理を非同期で行うスレッドを生成します。
        // CWK2-0146SP 修正開始
        //SComEventThread thrd = new SComEventThread(this, setupBO, true, false, true);
        SComEventThread thrd = new SComEventThread(this, setupBO, true, true, true);
        // CWK2-0146SP 修正終了
        thrd.start();

        this.setEnabled(false);
    }

    /**
     * <p>[概 要] アラーム通知機能を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sleepTime 間隔時間（ミリ秒）
     */
    private void callAlarmNotice(long sleepTime) {

        // リフレッシュのタスクを生成します。
        refreshDisp = new TimerTask() {
            public void run() {
                getInfoFromServer();
            }
        };

        // 現在実行中のタイマーを終了させます。
        cancelTimer();
        // 新しいタイマーを作成します。
        myTimer = new Timer(true);
        // タスクのスケジュール
        myTimer.schedule(refreshDisp, sleepTime);

        // タイマーのスケジュールに追加します。
        if (MHH.isDebug()) {
            //CWK2-0030MA 修正開始
            //MHH.debug("アラーム名：" + setupBO.getAlmNm() + "の次回起動は" + sleepTime + "ms秒後です。");
            MHH.debug("アラーム名：" + alarmTimerBO.getAlmNm() + "の次回起動は" + sleepTime + "ms秒後です。");
            //CWK2-0030MA 修正終了
        }
    }

    /**
     * <p>[概 要] 画面終了時に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void alarmNoticeCanCel() {
        if (MHH.isDebug()) {
            MHH.debug("=>アラーム通知のためのタスクを終了しました。");
        }
        cancelRefreshDisp();
        cancelTimer();
        closeActionPerformed();
    }

    /**
     * <p>[概 要] スレッドを終了させます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void cancelRefreshDisp() {
        // スレッドを終了させます。
        if (refreshDisp != null) {
            refreshDisp.cancel();
            refreshDisp = null;
        }
    }

    /**
     * <p>[概 要] タイマーを終了させます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void cancelTimer() {
        // タイマーを終了させます。
        if (myTimer != null) {
            myTimer.cancel();
            myTimer = null;
        }
    }

    /**
     * <p>[概 要] アラーム通知画面の表示を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void displayAlarmNotice() {
        // アラーム通知画面呼び出します。
        // CWK2-0146SP 修正開始
        AlarmNoticeHistoryManage.getInstance().receiveParameter(this, setValueBO());
        //AlarmNoticeCL alarmNotice = new AlarmNoticeCL();
        //alarmNotice.setVisible(true);
        //alarmNotice.receiveParameter(this, setValueBO());
        // CWK2-0146SP 修正終了
    }

    /**
     * <p>[概 要] サーバの情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void getInfoFromServer() {
        try {
            //CWK2-0030MA 修正開始
            //// 初期フラグを設定します。
            //setupBO.setInitFlg(false);
            //// 前回通知時間を設定します。
            //setupBO.setTuchiMtm(resBO.getTuchiMtm());
            //// 次回通知時間を設定します。
            //setupBO.setKanniKidoMdt(resBO.getKanniKidoMdt());
            //// 端末IDの再設定を設定します。
            //setupBO.setTermId(ClientCommonInfo.getInstance().getTermId());
            //// 東西ＯＰＣ識別ＣＤをセットを設定します。
            //setupBO.setOpcSbtCd(cp.getWeOpcFlg());
            //// アラームIDを取得します。
            //if (resBO != null) {
            //    setupBO.setAlmsId(resBO.getAlmsId());
            //}
            //// CS通信処理を設定します。
            //resBO =  (TermAlarmSetupBO)CommunicationClient.getInstance().sendReceiveByTempraryPath(setupBO);
            ClientCommonInfo comm = ClientCommonInfo.getInstance();
            TermAlarmSetupBO reqBO = setupBOCopy(alarmTimerBO);
            // 初期フラグを設定します。
            reqBO.setInitFlg(false);
            // 前回通知時間を設定します。
            reqBO.setTuchiMtm(resBO.getTuchiMtm());
            // 次回通知時間を設定します。
            reqBO.setKanniKidoMdt(resBO.getKanniKidoMdt());
            // 端末IDの再設定を設定します。
            reqBO.setTermId(ClientCommonInfo.getInstance().getTermId());
            // 東西ＯＰＣ識別ＣＤをセットを設定します。
            reqBO.setOpcSbtCd(cp.getWeOpcFlg());
            // アラームIDを取得します。
            if (resBO != null) {
                reqBO.setAlmsId(resBO.getAlmsId());
            }
            // 端末IDをセットします。
            setupBO.setTermId(comm.getTermId());
            // 送信元機能名をセットします。
            setupBO.setSenderFunctionName(FUNCTION_ID);
            // 送信元機能名をセットします。
            setupBO.setSenderFunctionName(this.getTitle());
            // 激甚判定フラグをセットします。
            if ((cp.getWeOpcFlg() == OpsSbtCdConstants.EAST
                    && ClientCommonInfo.getInstance().getEastOpcSvreFlag() == GekijinFlgConstants.CHANGE_DELIVERY)
                    || (cp.getWeOpcFlg() == OpsSbtCdConstants.WEST
                    && ClientCommonInfo.getInstance().getWestOpcSvreFlag() == GekijinFlgConstants.CHANGE_DELIVERY)) {
                setupBO.setGekijinFlg(true);
            } else {
                setupBO.setGekijinFlg(false);
            }
            // CS通信処理を設定します。
            resBO = (TermAlarmSetupBO)CommunicationClient.getInstance().sendReceiveByTempraryPath(reqBO);
            //CWK2-0030MA 修正終了
            if (resBO != null) {
                almID = resBO.getAlmsId();

                if (almID != NullValueConstants.LONG_NULL
                        && resBO.getProcessResult() != ProcessResultConstants.ERROR) {
                    // 検索の結果、通知画面を表示できる場合を設定します。

                    // アラーム通知画面を表示を設定します。
                    displayAlarmNotice();

                    // 繰り返しの場合の処理です。
                    if (resBO.getOrikaeFlg() == 1) {
                        // 再通知フラグが有効の場合のみ通知時隔を取得します。
                        //CWK2-0030MA 修正開始
                        //String tkk = setupBO.getTuchiIntval();
                        String tkk = alarmTimerBO.getTuchiIntval();
                        //CWK2-0030MA 修正終了
                        // 間隔時間を計算します。
                        delayTime = (Integer.parseInt(tkk.substring(0, 2)) * 60
                                + Integer.parseInt(tkk.substring(2, 4))) * 60 * 1000;
                        if (delayTime > 0) {
                            // 新規タスクを実行します。
                            callAlarmNotice(delayTime);
                            return;
                        }
                    }
                }
            }
            alarmNoticeCanCel();
        } catch (Exception e) {
            alarmNoticeCanCel();
        }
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
            errFlg = false;

            // ダイアログを表示します。
            dialog.showDialog();
            return true;
        }
        return false;
    }

    /**
     * <p>[概 要] 画面が起動中であるかをチェックします。</p>
     * <p>[詳 細] アラーム設定IDに対応する端末アラーム設定画面が既に起動されていれば、
     * そのフレームを返します。起動されてなければnullを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param key 画面に対応するアラーム設定ID
     * @return 起動中フレーム
     */
    public static TermAlarmSetupCL getInstance(long key) {

        // アラーム設定IDに紐付く端末アラーム設定画面が存在するかをチェック
        String strKey = Long.toString(key);
        if (clMap.containsKey(strKey)) {
            if (MHH.isDebug()) {
                MHH.debug("アラーム番号:" + strKey + "のアラーム設定画面を再表示します。");
            }
            // マップから画面を取得
            return (TermAlarmSetupCL)clMap.get(strKey);

        } else {
            return getInstance();
        }
    }

    /**
     * <p>[概 要] 新規に画面を起動します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 起動中フレーム
     */
    public static TermAlarmSetupCL getInstance() {
        if (MHH.isDebug()) {
            MHH.debug("アラーム設定画面を新規作成します。");
        }
        return new TermAlarmSetupCL();
    }

    /**
     * <p>[概 要] 指定されたアラーム番号の画面をマップから消去します。</p>
     * <p>[詳 細]  特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param key アラーム設定ID
     */
    public static void removeInstance(long key) {
        String strKey = Long.toString(key);
        if (MHH.isDebug()) {
            MHH.debug("アラーム番号:" + strKey + "のアラーム設定画面を削除します。");
        }
        // 起動中情報をクリア
        clMap.remove(strKey);
    }
}

/*
 * $Log: TermAlarmSetupCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
