package jp.co.ntt_f.ops.client.support.support.supportbasic.seblexbizmonitortarget;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
// IV-V1-2-1 削除行
//import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
//CWK2-0089 SI3 リソース改善 対応により追加
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBox;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBoxItem;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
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
import jp.co.ntt_f.ops.client.support.common.StringSplitter;
import jp.co.ntt_f.ops.client.support.support.makeropen.makeropensetuplist.IMakerOpenSetupListCallBack;
import jp.co.ntt_f.ops.client.support.support.supportbasic.common.SupportBasicMakerRelatedCP;
import jp.co.ntt_f.ops.client.support.support.supportbasic.common.SupportBasicTroubleRelatedCP;
import jp.co.ntt_f.ops.client.support.support.supportbasic.common.SupportEndCP;
import jp.co.ntt_f.ops.client.support.support.supportbasic.common.SupportEntryCP;
import jp.co.ntt_f.ops.client.support.support.supportbasic.supporthistoryentry.SupportHistoryEntryCL;
import jp.co.ntt_f.ops.client.support.support.supportbasic.supportinfolist.SupportInfoListCL;
import jp.co.ntt_f.ops.client.support.support.supportbasic.supportinfosrchlist.SupportInfoSrchListCL;
import jp.co.ntt_f.ops.client.support.support.troublecard.troublecardlist.ITroubleCardListCallBack;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.JohosbtCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.SupportInfoReqSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.TaiouKbnConstants;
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
 * <p>[概 要] 対応情報登録(ＢＬ・業拡[監視対象])2/2です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1, WebLogic 14.1.2</p>
 * <p>[履 歴] 2006/02/20 CWK2-0089 SI3 対応。
 *            2006/05/22 CWK2-0060FC   対応。
 * 　　　　　 2006/05/24 CWK2-0152 FC  対応。
 * 　　　　　 2006/06/05 CWK2-0076 PT2 対応。
 *            2006/08/08 CWK2-0082 MA  対応。
 *            2009/09/01 v4-3-3 削除。
 *            2026/03/06 IV-V1-2-1 削除。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 唐 俊輝 初版
 * @author 2006/02/20 千葉 哲也 CWK2-0089 SI3 リソース改善対応
 * @author 2006/05/22 内海 淳   CWK2-0060 FC  対応
 * @author 2006/05/24 相原 淳二 CWK2-0152 FC  バグ修正
 * @author 2006/06/05 相原 淳二 CWK2-0076 PT2 バグ修正
 * @author 2006/08/08 山口 優   CWK2-0082 MA  コード変換異常処理対応
 * @author 2009/09/01 阿部 雄太 v4-3-3 削除
 * @author 2026/03/06 西川 徹   IV-V1-2-1 削除
 */
public class SeBlExbizMonitorTarget2CL extends AbstractSupportFrame
    implements IMessageReceiver, IParameterReceiver,
    IMakerOpenSetupListCallBack, ITroubleCardListCallBack, IMsgDialogCallBack {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SeBlExbizMonitorTarget2CL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 対応情報登録(ＢＬ・業拡[監視対象])2/2 の機能 ID です。
     */
    private static final String FUNCTION_ID = "F010602";

    // CWK2-0089 SI3 リソース改善 追加開始
    /**
     * 機能名に画面名を設定します。
     */
    private static final String FUNCTION_NAME = "対応情報登録(ＢＬ・業拡[監視対象])2/2";
    // CWK2-0089 SI3 リソース改善 追加終了

    /**
     * 登録時電文ID です。
     */
    private static final String MESSAGE_ID = "BF0501";

    /**
     * 入力必須チェックに失敗した場合に出力するダイアログのメッセージＩＤです。
     */
    private static final String INDISP_WARNING_DIALOG = "CZ00001";

    /**
     * 登録が正常に完了のメッセージＩＤです。
     */
    private static final String REGIST_FINISHED_DIALOG = "CZ00015";

    // CWK2-0082 MA 追加開始
    /**
     * 認証APIでユーザ情報取得失敗したときに出力するメッセージIDです。
     */
    private static final String API_GETINFOMATION_ERROR = "CI01001";
    // CWK2-0082 MA 追加終了

    /**
     * 基本追加完了のダイアログのメッセージＩＤです。
     */
    private static final String TOUROKU_BASIC_DIALOG = "CF16009";

    /**
     * 履歴追加完了のダイアログのメッセージＩＤです。
     */
    private static final String TOUROKU_HISTORY_DIALOG = "CF16010";

    // CWK2-0076 PT2 追加開始
    /**
     * 複数画面が起動された時の警告メッセージＩＤです。
     */
    private static final String DIFFERENT_ERROR = "CF16017";

    /**
     * このクラスの唯一のインスタンスを格納する変数です。
     */
    private static SeBlExbizMonitorTarget2CL thisInstance = null;

    // CWK2-0076 PT2 追加終了
    /**
     * 集計区分コンボボックスのXMLファイル名です。
     */
    private static final String TOTAL_DIV_XML = "totaldiv.xml";
    // IV-V1-2-1 削除開始
    ///**
    // * デバッグログの出力を行うための MessageHandlingHelper です。
    // */
    //private static final MessageHandlingHelper MHH
            //= MessageHandlerUtil.getMessageHandlingHelper(SeBlExbizMonitorTarget2CL.class);
    // IV-V1-2-1 削除終了
    /**
     * メインパネルです。
     */
    private BasePanel mainPanel = null;

    /**
     * 戻るボタンです。
     */
    private BaseButton backButton = null;

    /**
     * 閉じるボタンです。
     */
    private BaseButton closeButton = null;

    /**
     * 次へボタンです。
     */
    private BaseButton nextButton = null;

    /**
     * 停電原因パネルです。
     */
    private BasePanel tidenGainPanel = null;

    /**
     * 集計区分ラベルです。
     */
    private BaseLabel syukeiKbnLabel = null;

    /**
     * 停電原因ラベルです。
     */
    private BaseLabel tidenGainLabel = null;

    /**
     * 記事ラベルです。
     */
    private BaseLabel kijiLabel = null;

    /**
     * 停電原因コンボボックスです。
     */
    private BaseComboBox tidenGainComboBox = null;

    /**
     * 集計区分コンボボックスです。
     */
    private BaseComboBox syukeiKbnComboBox = null;

    /**
     * 登録ボタンです。
     */
    private BaseButton entryButton = null;

    /**
     * 発行者コード変換ボタンです。
     */
    private BaseButton haCdConversionButton = null;

    /**
     * 発行者担当者名テキストフィールドです。
     */
    private BaseTextField haTantoNmTextField = null;

    /**
     * 発行者部署名テキストフィールド です。
     */
    private BaseTextField haBumnNmTextField = null;

    /**
     * 発行者会社名テキストフィールドです。
     */
    private BaseTextField haCompNmTextField = null;

    /**
     * 発行者ユーザコードテキストフィールドです。
     */
    private BaseTextField haUserCdTextField = null;

    /**
     * 記事テキストエリアです。
     */
    private BaseTextArea kijiTextArea = null;

    /**
     * 発行者パネルです。
     */
    private BasePanel haPanel = null;

    /**
     * 発行者ユーザコードラベルです。
     */
    private BaseLabel haUserCdLabel = null;

    /**
     * 発行者会社名ラベルです。
     */
    private BaseLabel haCompNmLabel = null;

    /**
     * 発行者部署名ラベルです。
     */
    private BaseLabel haBumnNmLabel = null;

    /**
     * 発行者担当者名ラベルです。
     */
    private BaseLabel haTantoNmLabel = null;

    // v4-3-3 削除開始
    /**
     * ＦＤＣボタンです。
     */
    //private BaseButton fdcButton = null;
    // v4-3-3 削除終了

    // IV-V1-2-1 削除開始
    /**
     * メーカ公開ボタンです。
     */
    // private BaseButton makerKoukaiButton = null;
    // IV-V1-2-1 削除終了

    /**
     * 登録が成功した場合フラグを立てます。
     */
    private boolean endFlg = false;

    /**
     * 親画面です。
     */
    private AbstractFrame parentFrame = null;

    /**
     * ダイアログ表示フラグです。
     */
    private boolean dialogShowFlag = false;

    /**
     * ダイアログです。
     */
    private BaseDialog theDialog;

    /**
     * ダイアログの処理種別コードです。
     */
    private int dialogKind = 0;

    /**
     * ダイアログの処理種別コード（登録完了OK）です。
     */
    private static final int DIALOG_KIND_REGOK = 1;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SeBlExbizMonitorTarget2CL() {
        super(true);
        initialize();
    }

    /**
     * <p>[概 要] 画面終了時に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void closeActionPerformed() {
        // 処理終了場合、チェックします。
        if (parentFrame != null) {
            ((SeBlExbizMonitorTarget1CL) parentFrame).dispose();
            // CWK2-0076 PT2 追加開始
            // 対応情報登録(ＢＬ・業拡[監視対象])1/2画面のインスタンスを開放
            SeBlExbizMonitorTarget1CL.disposeInstance();
            // CWK2-0076 PT2 追加終了
        }
        dispose();
        // CWK2-0076 PT2 追加開始
        // 対応情報登録(ＢＬ・業拡[監視対象])1/2画面のインスタンスを開放
        SeBlExbizMonitorTarget2CL.disposeInstance();
        // CWK2-0076 PT2 追加終了
    }

    /**
     * <p>[概 要] 次へボタン押下時の処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void nextBtnActionPerformed() {
        // 入力チェックを行います。
        if (!isInputChkOk(2)) {
            return;
        }
        // CWK2-0152 FC 修正開始
        // F010700 「対応履歴登録」画面が表示されているか確認。
        String taiouNo = "";
        String[] msgId = SupportHistoryEntryCL.getAlarmMessageId(taiouNo);
        if (msgId[0].length() > 0) {
            SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
            BaseDialog dialog = BaseDialog.createDialog(this,
                    this.getTitle(),
                    sdf.format(new Date()),
                    DialogConstants.BUTTON_KIND_OK,
                    DialogConstants.MESSAGE_KIND_WARNING,
                    msgId[0]);
            dialog.showDialog();
        } else {
          SupportHistoryEntryCL frame = SupportHistoryEntryCL.getInstance(taiouNo);
          SupportEntryCP cp = new SupportEntryCP();

          // 警報IDをクリアかどうか
          AbstractFrame olderParent = null;
          if (parentFrame != null) {
              ((SeBlExbizMonitorTarget1CL) parentFrame).clearKeihouId();
              olderParent = ((SeBlExbizMonitorTarget1CL) parentFrame).getParentFrame();
          }
          SupportEntryBO entryDataBO = getInputDataBO();

          // 対応区分セット
          switch (entryDataBO.getJohosbtCd()) {
              case JohosbtCdConstants.ALARM://警報の場合
                  entryDataBO.setTaiouKbn(TaiouKbnConstants.ALARM_GEN);
                  break;
              case JohosbtCdConstants.DECLARATION://申告の場合
                  entryDataBO.setTaiouKbn(TaiouKbnConstants.DECLARATION);
                  break;
              case JohosbtCdConstants.INQUIRY://問い合せの場合
                  entryDataBO.setTaiouKbn(TaiouKbnConstants.REQ);
                  break;
              case JohosbtCdConstants.WORK_DISCOVERY://作業発見の場合
                  entryDataBO.setTaiouKbn(TaiouKbnConstants.WORK_DISCOVERY);
                  break;
              default:
                  break;
          }

          // 対応日時を発生日時でセットします。
          entryDataBO.setTaiouMdt(entryDataBO.getHatuDt());

          // 対応発行者→対応元へコピーします。
          entryDataBO.setJisya(entryDataBO.getTaiouHakkouKnm());
          entryDataBO.setJibmn(entryDataBO.getTaiouHakkouBnm());
          entryDataBO.setTaiouNm(entryDataBO.getTaiouHakkouNm());


          cp.setGamenId(FUNCTION_ID);

          cp.setEntryData(entryDataBO);
          cp.setOpcSbtCd(entryDataBO.getOpcSbtCd());

          frame.receiveParameter(olderParent, cp);
          frame.setVisible(true);
          closeActionPerformed();
        }
//        SupportHistoryEntryCL frame = new SupportHistoryEntryCL();
//        SupportEntryCP cp = new SupportEntryCP();
//
//        // 警報IDをクリアかどうか
//        AbstractFrame olderParent = null;
//        if (parentFrame != null) {
//            ((SeBlExbizMonitorTarget1CL) parentFrame).clearKeihouId();
//            olderParent = ((SeBlExbizMonitorTarget1CL) parentFrame).getParentFrame();
//        }
//        SupportEntryBO entryDataBO = getInputDataBO();
//
//        // 対応区分セット
//        switch (entryDataBO.getJohosbtCd()) {
//            case JohosbtCdConstants.ALARM://警報の場合
//                entryDataBO.setTaiouKbn(TaiouKbnConstants.ALARM_GEN);
//                break;
//            case JohosbtCdConstants.DECLARATION://申告の場合
//                entryDataBO.setTaiouKbn(TaiouKbnConstants.DECLARATION);
//                break;
//            case JohosbtCdConstants.INQUIRY://問い合せの場合
//                entryDataBO.setTaiouKbn(TaiouKbnConstants.REQ);
//                break;
//            case JohosbtCdConstants.WORK_DISCOVERY://作業発見の場合
//                entryDataBO.setTaiouKbn(TaiouKbnConstants.WORK_DISCOVERY);
//                break;
//            default:
//                break;
//        }
//
//        // 対応日時を発生日時でセットします。
//        entryDataBO.setTaiouMdt(entryDataBO.getHatuDt());
//
//        // 対応発行者→対応元へコピーします。
//        entryDataBO.setJisya(entryDataBO.getTaiouHakkouKnm());
//        entryDataBO.setJibmn(entryDataBO.getTaiouHakkouBnm());
//        entryDataBO.setTaiouNm(entryDataBO.getTaiouHakkouNm());
//
//
//        cp.setGamenId(FUNCTION_ID);
//
//        cp.setEntryData(entryDataBO);
//        cp.setOpcSbtCd(entryDataBO.getOpcSbtCd());
//
//        frame.receiveParameter(olderParent, cp);
//        frame.setVisible(true);
//        closeActionPerformed();
        // CWK2-0152 FC 修正終了
    }

    /**
     * <p>[概 要] ダイアログのボタン押下結果を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param answer ボタン押下結果
     */
    public void receiveDialogAnswer(int answer) {
        if (dialogKind != 0) {
            if (dialogKind == DIALOG_KIND_REGOK && answer == DialogConstants.OK_OPTION) {
                  // 画面を閉じます。
                  closeActionPerformed();
                  // 対応一覧画面の再表示
                  AbstractFrame olderParent = null;
                  if (parentFrame != null) {
                      olderParent = ((SeBlExbizMonitorTarget1CL) parentFrame).getParentFrame();
                  }
                  if (olderParent != null && olderParent.isDisplayable()) {
                      if (olderParent instanceof SupportInfoListCL) {
                          ((SupportInfoListCL) olderParent).doRefreshAction();
                      } else if (olderParent instanceof SupportInfoSrchListCL) {
                          ((SupportInfoSrchListCL) olderParent).doRefreshAction();
                      }
                  }
              }
        } else {
            if (answer == DialogConstants.OK_OPTION && endFlg) {
                // ＯＫが押されたとき処理を終了する。
                closeActionPerformed();
            }
        }
        dialogKind = 0;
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
            return theDialog;
        }
        dialogShowFlag = false;
        return null;
    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initialize() {
        // タイトル
        this.setTitle("対応情報登録(ＢＬ・業拡[監視対象])2/2");

        // 位置とサイズを設定(VisualEditorでは動的な処理を認識しない為、下記を規約とする)
        // 実行時及び商用環境にはコメントアウト(VisualEditor編集用)
        this.setContentPane(getMainPanel());
        //IV-V1-2-1 修正行
        //this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 735, 412));
        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 735 + GraphicsUtil.WINDOW_MARGIN_LEFT
             + GraphicsUtil.WINDOW_MARGIN_RIGHT, 412 + GraphicsUtil.WINDOW_MARGIN_TOP + GraphicsUtil.WINDOW_MARGIN_BOTTOM));

        // フォーカストラヴァーサルポリシーを生成
        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
        // 停電原因コンボボックスフォーカスを設定します。
        order.addOrderComponent(getTidenGainComboBox());
        // 集計区分コンボボックスフォーカスを設定します。
        order.addOrderComponent(getSyukeiKbnComboBox());
        // 記事テキストエリアフォーカスを設定します。
        order.addOrderComponent(getKijiTextArea().getTextArea());
        // ユーザコードテキストフィールドフォーカスを設定します。
        order.addOrderComponent(getHaUserCdTextField());
        // コード変更フォーカスを設定します。
        order.addOrderComponent(getHaCdConversionButton());
        // 会社名テキストフィールドフォーカスを設定します。
        order.addOrderComponent(getHaCompNmTextField());
        // 部署名テキストフィールドフォーカスを設定します。
        order.addOrderComponent(getHaBumnNmTextField());
        // 担当者名テキストフィールドフォーカスを設定します。
        order.addOrderComponent(getHaTantoNmTextField());
        // 登録ボタンフォーカスを設定します。
        order.addOrderComponent(getEntryButton());
        // FDCボタンフォーカスを設定します。
        // v4-3-3 削除行
        //order.addOrderComponent(getFdcButton());
        
        // IV-V1-2-1 削除開始
//        // メーカ公開ボタンフォーカスを設定します。
//        order.addOrderComponent(getMakerKoukaiButton());
        // IV-V1-2-1 削除終了
        
        // 戻るボタンフォーカスを設定します。
        order.addOrderComponent(getBackButton());
        // 次へボタンフォーカスを設定します。
        order.addOrderComponent(getNextButton());
        // 閉じるボタンフォーカスを設定します。
        order.addOrderComponent(getCloseButton());
        // フォーカストラヴァーサルポリシーをフレームに設定
        this.setFocusTraversalPolicy(order);

        // ボタンの不活性を設定します。
        haCdConversionButton.setEnabled(false);
        entryButton.setEnabled(false);
        backButton.setEnabled(false);
        nextButton.setEnabled(false);
    }
    /**
     * <p>[概 要] 1/2の画面からパラメータを受け取ります。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParentFrame フレーム
     * @param newParameter パラメータ
     */
    public void receiveParameter(AbstractFrame newParentFrame,
            Object newParameter) {
        parentFrame = newParentFrame;
        if (newParameter != null) {
            // 画面間パラメータを取得します。
            if (newParameter != null) {
                // 画面表示
                doInitDisplay((SupportEntryBO) newParameter);
            }
            // ボタン活性を設定します。
            haCdConversionButton.setEnabled(true);
            entryButton.setEnabled(true);
            backButton.setEnabled(true);
            nextButton.setEnabled(true);
        }
    }
    /**
     * <p>[概 要] 1/2の画面からパラメータを受け取ります。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParameter パラメータ
     */
    public void receiveParameter(Object newParameter) {
        receiveParameter(null, newParameter);
    }

    /**
     * <p>[概 要] 画面の初期表示を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initDataBO 初期表示データ
     */
    public void doInitDisplay(SupportEntryBO initDataBO) {
        if (initDataBO == null) {
            return;
        }

        // 停電コンボボックスの作成
        List teidenList = ((SeBlExbizMonitorTarget1CL) parentFrame).getTeidenGeninList();
        if (teidenList != null && teidenList.size() > 0) {
            String selCode = "";
            setComboboxList(tidenGainComboBox,
                    teidenList,
                    SupportEntryComboBO.TIDEN_GEIN,
                    SupportEntryComboBO.TIDEN_GEIN_CD,
                    selCode,
                    null);
        }
        // 集計区分コンボボックスの作成
        setCombSyukeiKbn(initDataBO.getSyukeiKbn());
        // 記事
        if (initDataBO.getKiji400() != null) {
            kijiTextArea.setText(initDataBO.getKiji400());
        }

        ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();
        if (clientInfo.isPersonalized()) {
            //対応発行者名称をセット
            haTantoNmTextField.setText(clientInfo.getPersonalUserName());
            //対応発行者部署名称をセット
            haBumnNmTextField.setText(clientInfo.getBusyoNm());
            //対応発行者会社名称をセット
            haCompNmTextField.setText(clientInfo.getCompanyNm());
        } else {
            // キャッシュエリアより対応完了者情報を取得
            CacheObject co = CacheObject.getInstance();
            SupportEndCP endCp = (SupportEndCP) co.getAttribute(ClientUtil.SUPPORT_END_BO);
            if (endCp != null) {
                //対応発行者名称をセット
                haTantoNmTextField.setText(endCp.getTaiouEndNm());
                //対応発行者部署名称をセット
                haBumnNmTextField.setText(endCp.getTaiouEndBnm());
                //対応発行者会社名称をセット
                haCompNmTextField.setText(endCp.getTaiouEndKnm());
            }
        }
    }

    /**
     * <p>[概 要] サーバからのレスポンスメッセージを受信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param message レスポンスメッセージ
     */
    public void receiveMessage(ICsMessage message) {
        // レスポンスメッセージを取得します。
        SupportEntryResBO resBO = (SupportEntryResBO) message;

        //登録ができているか判断
        if (resBO.getProcessResult().equals(ProcessResultConstants.ERROR)) {
            endFlg = false;
        } else {
            endFlg = true;
            // エラーメッセージ
            String errMsg = "登録";
            String msgId = REGIST_FINISHED_DIALOG;
            if (resBO.getTaiouNo() != null) {
                errMsg = resBO.getTaiouNo();
                if (resBO.getBasicNewFlg() == SupportEntryResBO.BASIC_NEW_FLG_ON) {
                    msgId = TOUROKU_BASIC_DIALOG;
                } else {
                    msgId = TOUROKU_HISTORY_DIALOG;
                }
            }
            SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
            theDialog = BaseDialog.createDialog(this,
                    this.getTitle(),
                    sdf.format(new Date()),
                    DialogConstants.BUTTON_KIND_OK,
                    DialogConstants.MESSAGE_KIND_INFORMATION,
                    msgId,
                    new String[] {errMsg});
            dialogKind = DIALOG_KIND_REGOK;
            dialogShowFlag = true;
        }
    }

    /**
     * <p>[概 要] 登録ボタン押下時の処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    private void entryBtnActionPerformed(ActionEvent e) {
        // 入力チェックを行います。
        if (!isInputChkOk(1)) {
            return;
        }
        // リクエストBO
        SupportEntryReqBO reqBO = new SupportEntryReqBO();
        // 警報IDをクリアかどうか
        if (parentFrame != null) {
            ((SeBlExbizMonitorTarget1CL) parentFrame).clearKeihouId();
        }

        SupportEntryBO entryDataBO = getInputDataBO();
        // 入力情報をセットします。
        reqBO.setEntryData(entryDataBO);
        //呼び出し元をセットする。
        reqBO.setCallOrigin(SupportEntryReqBO.CALL_ORIGIN_INDIVIDUAL);
        //対応要求種別CDをセット
        reqBO.setReqSbtCd(SupportInfoReqSbtCdConstants.INSERT);
        //電文IDセット
        reqBO.setMessageId(MESSAGE_ID);
        //東西ＯＰＣ識別ＣＤをセット
        reqBO.setOpcSbtCd(entryDataBO.getOpcSbtCd());
        //送信元機能名をセット
        reqBO.setSenderFunctionName(FUNCTION_ID);
        // 処理区分をセット
        reqBO.setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_2);
        //登録スレッド起動
        SComEventThread thrd = new SComEventThread(this, reqBO, true);
        thrd.start();

        // 対応完了者を登録します。
        setTaiouEndInfo();

        // CWK2-0076 PT2 追加開始
        // 対応情報登録(ＢＬ・業拡[監視対象])1/2画面のインスタンスを開放
        SeBlExbizMonitorTarget1CL.disposeInstance();
        // 対応情報登録(ＢＬ・業拡[監視対象])2/2画面のインスタンスを開放
        SeBlExbizMonitorTarget2CL.disposeInstance();
        // CWK2-0076 PT2 追加終了
    }

    /**
     * <p>[概 要] 画面入力項目の入力チェックです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param optType 操作種別
     * @return チェック結果
     */
    private boolean isInputChkOk(int optType) {
        // 発行担当者名の必須チェック
        String wkStr = trimAll(haTantoNmTextField.getText());
        if (wkStr == null || StringUtil.rtrim(wkStr).length() <= 0) {
            showErrorMsgDlg(INDISP_WARNING_DIALOG, new String[] {"対応発行担当者名"});
            return false;
        }
        return true;
    }

    /**
     * <p>[概 要] 登録ボタン押下時の処理です。</p>
     * <p>[詳 細] 画面へ入力した値を登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return データBO
     */
    private SupportEntryBO getInputDataBO() {
        // データBO
        SupportEntryBO initDataBO = new SupportEntryBO();
        if (parentFrame != null
                && ((SeBlExbizMonitorTarget1CL) parentFrame).getInitDataBO() != null) {
            initDataBO = ((SeBlExbizMonitorTarget1CL) parentFrame).getInitDataBO();
        }
        //停電情報セット
        initDataBO.setTidenGeinCd(getComboSelCode(tidenGainComboBox));

        //集計区分情報セット
        BaseComboBoxItem syuukei = (BaseComboBoxItem) syukeiKbnComboBox.getSelectedItem();
        if (syuukei != null && syuukei.toString().length() > 0) {
            initDataBO.setSyukeiKbn(syuukei.toString());
        } else {
            initDataBO.setSyukeiKbn(null);
        }

        //対応発行者名称をセット
        String wkStr = trimAll(haTantoNmTextField.getText());
        if (wkStr != null && wkStr.trim().length() > 0) {
            initDataBO.setTaiouHakkouNm(wkStr.trim());
        } else {
            initDataBO.setTaiouHakkouNm(null);
        }
        //対応発行者部署名称をセット
        wkStr = trimAll(haBumnNmTextField.getText());
        if (wkStr != null && wkStr.trim().length() > 0) {
            initDataBO.setTaiouHakkouBnm(wkStr.trim());
        } else {
            initDataBO.setTaiouHakkouBnm(null);
        }
        //対応発行者会社名称をセット
        wkStr = trimAll(haCompNmTextField.getText());
        if (wkStr != null && wkStr.trim().length() > 0) {
            initDataBO.setTaiouHakkouKnm(wkStr.trim());
        } else {
            initDataBO.setTaiouHakkouKnm(null);
        }

        //ユーザIDをセット
        ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();
        initDataBO.setUserId(clientInfo.getPersonalUserId());

        // 記事
        wkStr = trimAll(kijiTextArea.getText());
        if (wkStr != null && wkStr.trim().length() > 0) {
            initDataBO.setKiji400(wkStr.trim());
        } else {
            initDataBO.setKiji400(null);
        }

        // FDCをチェック
        SeBlExbizMonitorTarget1CL cl = (SeBlExbizMonitorTarget1CL)parentFrame;
        SupportBasicTroubleRelatedCP dataFDC = cl.getTroubleCardCallBackCp();

        // メーカチェック
        SupportBasicMakerRelatedCP dataMaker = cl.getMakerCallBackCp();

        // 故障カードが設定されている場合
        if (dataFDC != null && dataFDC.getFdcInfoNum() > 0) {
            int[] fdcCd = new int[(int)dataFDC.getFdcInfoNum()];
            long[] fdcId = new long[(int)dataFDC.getFdcInfoNum()];
            for (int i = 0; i < fdcCd.length; i++) {
                fdcCd[i] = 1;
                fdcId[i] = 0;
            }
            initDataBO.setFdcCd(fdcCd);
            initDataBO.setFdcId(fdcId);
            initDataBO.setCardNo(dataFDC.getCardNo());
            initDataBO.setSophiaCardNo(dataFDC.getSophiaCardNo());
            initDataBO.setFdcInfoNum(dataFDC.getFdcInfoNum());
        }

        // メーカ公開が設定されている場合
        if (dataMaker != null && dataMaker.getMakerNum() > 0) {
            int[] makerKbnFlg = new int[(int)dataMaker.getMakerNum()];
            for (int i = 0; i < makerKbnFlg.length; i++) {
                makerKbnFlg[i] = 1;
            }
            initDataBO.setMakerKbnFlg(makerKbnFlg);
            initDataBO.setMakerCd(dataMaker.getMakerCd());
            initDataBO.setMakerNm(dataMaker.getMakerNm());
            initDataBO.setMakerNum(dataMaker.getMakerNum());
        }
        return initDataBO;
    }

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

        //対応発行者名称をセット
        String wkStr = trimAll(haTantoNmTextField.getText());
        if (wkStr != null && wkStr.trim().length() > 0) {
            taiouEndCP.setTaiouEndNm(wkStr.trim());
        } else {
            taiouEndCP.setTaiouEndNm(null);
        }
        //対応発行者部署名称をセット
        wkStr = trimAll(haBumnNmTextField.getText());
        if (wkStr != null && wkStr.trim().length() > 0) {
            taiouEndCP.setTaiouEndBnm(wkStr.trim());
        } else {
            taiouEndCP.setTaiouEndBnm(null);
        }
        //対応発行者会社名称をセット
        wkStr = trimAll(haCompNmTextField.getText());
        if (wkStr != null && wkStr.trim().length() > 0) {
            taiouEndCP.setTaiouEndKnm(wkStr.trim());
        } else {
            taiouEndCP.setTaiouEndKnm(null);
        }
        co.setAttribute(ClientUtil.SUPPORT_END_BO, taiouEndCP);
    }

    /**
     * <p>[概 要] コンボボックスの選択値を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param combBox エラーの種類
     * @return 選択されたコード値
     */
    private int getComboSelCode(BaseComboBox combBox) {
        int selectedIdx = combBox.getSelectedIndex();
        int wkSelCd = NullValueConstants.INT_NULL;
        if (selectedIdx > 0) {
            wkSelCd = Integer.parseInt(combBox.getSelectedCode());
        }
        return wkSelCd;
    }

    /**
     * <p>[概 要] エラーダイアログを表示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param errKind エラーの種類
     * @param errText エラーメッセージ文
     */
    private void showErrorMsgDlg(String errKind, String[] errText) {

        SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
        BaseDialog dialog = BaseDialog.createDialog(this,
                this.getTitle(),
                sdf.format(new Date()),
                DialogConstants.BUTTON_KIND_OK,
                DialogConstants.MESSAGE_KIND_ERROR,
                errKind,
                errText);

        // ダイアログを表示します。
        dialog.showDialog();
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
            mainPanel.add(getTidenGainPanel(), null);
            mainPanel.add(getHaPanel(), null);
            mainPanel.add(getEntryButton(), null);
            mainPanel.add(getBackButton(), null);
            mainPanel.add(getCloseButton(), null);
            mainPanel.add(getNextButton(), null);
            // v4-3-3 削除行
            //mainPanel.add(getFdcButton(), null);
            
            // IV-V1-2-1 削除開始
            // mainPanel.add(getMakerKoukaiButton(), null);
            // IV-V1-2-1 削除終了
        }
        return mainPanel;
    }

    /**
     * <p>[概 要] 停電原因パネルを返します。</p>
     * <p>[詳 細] 停電原因、 集計区分のコンボボックスと 記事テキストエリアをレイアウトします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電原因パネル
     */
    private BasePanel getTidenGainPanel() {
        if (tidenGainPanel == null) {
            tidenGainPanel = new BasePanel();
            syukeiKbnLabel = new BaseLabel();
            kijiLabel = new BaseLabel();
            tidenGainLabel = new BaseLabel();
            tidenGainPanel.setBounds(15, 10, 700, 147);
            BaseTitledBorder tb = new BaseTitledBorder("");
            tidenGainPanel.setLayout(null);
            tidenGainPanel.setBorder(tb);
            tidenGainLabel.setBounds(10, 15, 65, 25);

            syukeiKbnLabel.setBounds(250, 15, 65, 25);
            syukeiKbnLabel.setText("集計区分：");
            kijiLabel.setBounds(10, 50, 50, 25);
            kijiLabel.setText("記事：");
            tidenGainPanel.add(syukeiKbnLabel, null);
            tidenGainPanel.add(kijiLabel, null);
            tidenGainPanel.add(getKijiTextArea(), null);
            tidenGainLabel.setText("停電原因：");
            tidenGainPanel.add(tidenGainLabel, null);
            tidenGainPanel.add(getTidenGainComboBox(), null);
            tidenGainPanel.add(getSyukeiKbnComboBox(), null);
        }
        return tidenGainPanel;
    }

    /**
     * <p>[概 要] 発行者パネルを返します。</p>
     * <p>[詳 細] ユーザコード、会社名、部署名、担当者名の各テキストフィールドと コード変換ボタンをレイアウトします。</p>
     * <p>[備 考] 画面によっては「対応元」の表示にも用います。</p>
     * @return 発行者パネル
     */
    private BasePanel getHaPanel() {
        if (haPanel == null) {
            haPanel = new BasePanel();
            haUserCdLabel = new BaseLabel();
            haCompNmLabel = new BaseLabel();
            haBumnNmLabel = new BaseLabel();
            haTantoNmLabel = new BaseLabel();
            BaseTitledBorder tb = new BaseTitledBorder("発行者");
            haPanel.setLayout(null);
            haPanel.setBorder(tb);
            haPanel.setBounds(15, 167, 702, 170);
            haUserCdLabel.setBounds(15, 20, 90, 25);
            haUserCdLabel.setText("ユーザコード：");
            haCompNmLabel.setBounds(15, 55, 60, 25);
            haCompNmLabel.setText("会社名：");
            haBumnNmLabel.setBounds(15, 90, 60, 25);
            haBumnNmLabel.setText("部署名：");
            haTantoNmLabel.setBounds(15, 125, 65, 25);
            haTantoNmLabel.setText("担当者名：");
            haTantoNmLabel.setFont(FontFactory.getDefaultBoldFont());
            haPanel.add(haUserCdLabel, null);
            haPanel.add(haCompNmLabel, null);
            haPanel.add(haBumnNmLabel, null);
            haPanel.add(haTantoNmLabel, null);
            haPanel.add(getHaUserCdTextField(), null);
            haPanel.add(getHaCompNmTextField(), null);
            haPanel.add(getHaBumnNmTextField(), null);
            haPanel.add(getHaTantoNmTextField(), null);
            haPanel.add(getHaCdConversionButton(), null);
        }
        return haPanel;
    }

    /**
     * <p>[概 要] 戻るボタンを返します。</p>
     * <p>[詳 細] 戻るボタン専用のアクションリスナーを登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 戻るボタン
     */
    private BaseButton getBackButton() {
        if (backButton == null) {
            backButton = new BaseButton();
            backButton.setBounds(365, 347, 100, 25);
            backButton.setText("戻る");
            backButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // 画面遷移処理
                    backBtnActionPerformed();
                }
            });
        }
        return backButton;
    }

    /**
     * <p>[概 要] 閉じるボタンを返します。</p>
     * <p>[詳 細] 閉じるボタン専用のアクションリスナーを登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 閉じるボタン
     */
    private BaseButton getCloseButton() {
        if (closeButton == null) {
            closeButton = new BaseButton("閉じる");
            closeButton.setLocation(605, 347);
            // CWK2-0076 PT2 追加開始
            //closeButton.addActionListener(new CloseButtonActionAdapter(this));
            closeButton.addActionListener(new CloseButtonActionAdapter(this) {
                public void actionPerformed(ActionEvent newE) {
                    // 対応情報登録(ＢＬ・業拡[監視対象])1/2画面のインスタンスを開放
                    SeBlExbizMonitorTarget1CL.disposeInstance();
                    // 対応情報登録(ＢＬ・業拡[監視対象])2/2画面のインスタンスを開放
                    SeBlExbizMonitorTarget2CL.disposeInstance();
                    super.actionPerformed(newE);
                }
            });
            // CWK2-0076 PT2 追加終了
        }
        return closeButton;
    }

    /**
     * <p>[概 要] 戻るボタン押下時の処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void backBtnActionPerformed() {
        if (parentFrame != null) {
            parentFrame.setVisible(true);
        }
        this.dispose();
    }

    /**
     * <p>[概 要] 次へボタンを返します。</p>
     * <p>[詳 細] 次へボタン専用のアクションリスナーを登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 次へボタン
     */
    private BaseButton getNextButton() {
        if (nextButton == null) {
            nextButton = new BaseButton();
            nextButton.setText("対応履歴設定");
            nextButton.setBounds(480, 347, 110, 25);
            nextButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // 画面遷移処理
                    nextBtnActionPerformed();
                }
            });
        }
        return nextButton;
    }

    /**
     * <p>[概 要] 停電原因コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電原因コンボボックス
     */
    private BaseComboBox getTidenGainComboBox() {
        if (tidenGainComboBox == null) {
            tidenGainComboBox = new BaseComboBox();
            tidenGainComboBox.setBounds(75, 15, 155, 25);
            tidenGainComboBox.setLimitLen(20, false);
        }
        return tidenGainComboBox;
    }

    /**
     * <p>[概 要] 集計区分コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 集計区分コンボボックス
     */
    private BaseComboBox getSyukeiKbnComboBox() {
        if (syukeiKbnComboBox == null) {
            syukeiKbnComboBox = new BaseComboBox();
            syukeiKbnComboBox.setBounds(315, 15, 155, 25);
            syukeiKbnComboBox.setLimitLen(20, false);
        }
        return syukeiKbnComboBox;
    }

    /**
     * <p>[概 要] 記事テキストエリアを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 記事テキストエリア
     */
    private BaseTextArea getKijiTextArea() {
        if (kijiTextArea == null) {
            kijiTextArea = new BaseTextArea();
            kijiTextArea.setLimitLen(400);
            kijiTextArea.setEditable(true);
            kijiTextArea.setBounds(75, 50, 605, 80);
        }
        return kijiTextArea;
    }

    /**
     * <p>[概 要] 発行者ユーザコードテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発行者ユーザコードテキストフィールド
     */
    private BaseTextField getHaUserCdTextField() {
        if (haUserCdTextField == null) {
            haUserCdTextField = new BaseTextField();
            haUserCdTextField.setBounds(105, 20, 100, 25);
            haUserCdTextField.setLimitLen(15, false);
            haUserCdTextField.setEditable(true);
        }
        return haUserCdTextField;
    }

    /**
     * <p>[概 要] 発行者会社名テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発行者会社名テキストフィールド
     */
    private BaseTextField getHaCompNmTextField() {
        if (haCompNmTextField == null) {
            haCompNmTextField = new BaseTextField();
            haCompNmTextField.setBounds(105, 55, 255, 25);
            haCompNmTextField.setLimitLen(40, false);
            haCompNmTextField.setEditable(true);
        }
        return haCompNmTextField;
    }

    /**
     * <p>[概 要] 発行者部署名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発行者部署名テキストフィールド
     */
    private BaseTextField getHaBumnNmTextField() {
        if (haBumnNmTextField == null) {
            haBumnNmTextField = new BaseTextField();
            haBumnNmTextField.setBounds(105, 90, 375, 25);
            haBumnNmTextField.setLimitLen(60, false);
            haBumnNmTextField.setEditable(true);
        }
        return haBumnNmTextField;
    }

    /**
     * <p>[概 要] 発行者担当者名テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発行者担当者名テキストフィールド
     */
    private BaseTextField getHaTantoNmTextField() {
        if (haTantoNmTextField == null) {
            haTantoNmTextField = new BaseTextField();
            haTantoNmTextField.setBounds(105, 125, 200, 25);
            haTantoNmTextField.setLimitLen(30, false);
            haTantoNmTextField.setEditable(true);
        }
        return haTantoNmTextField;
    }

    /**
     * <p>[概 要] 発行者コード変換ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発行者コード変換ボタン
     */
    private BaseButton getHaCdConversionButton() {
        if (haCdConversionButton == null) {
            haCdConversionButton = new BaseButton();
            haCdConversionButton.setLocation(230, 18);
            haCdConversionButton.setText("コード変換");
            haCdConversionButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // ボタン押下時処理
                    haCdConversionButtonActionPerformed(e);
                }
            });
        }
        return haCdConversionButton;
    }

    /**
     * <p>[概 要] 登録ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 登録ボタン
     */
    private BaseButton getEntryButton() {
        if (entryButton == null) {
            entryButton = new BaseButton();
            entryButton.setBounds(15, 347, 100, 25);
            entryButton.setText("登録");
            entryButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    SupportEntryBO entryDataBO = ((SeBlExbizMonitorTarget1CL) parentFrame).getInitDataBO();
                    // 激甚フラグチェック
                    if (isGekijin(entryDataBO.getOpcSbtCd())) {
                        return;
                    }
                    // 画面遷移処理
                    entryBtnActionPerformed(e);
                }
            });
        }
        return entryButton;
    }

    /**
     * <p>[概 要] ＦＤＣボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2009/09/01 v4-3-3 削除。</p>
     * @return ＦＤＣボタン
     */
    //protected BaseButton getFdcButton() {
    //    if (fdcButton == null) {
    //        fdcButton = new BaseButton();
    //        fdcButton.setBounds(135, 347, 100, 25);
    //        fdcButton.setText("ＦＤＣ");
    //        fdcButton.addActionListener(new ActionListener() {
    //            public void actionPerformed(ActionEvent e) {
    //                // ボタン押下時処理
    //                fdcButtonActionPerformed(e);
    //            }
    //        });
    //
    //    }
    //    return fdcButton;
    //}

    /**
     * <p>[概 要] FDCボタン押下時の処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2009/09/01 v4-3-3 削除。</p>
     * @param e イベントアクション
     */
    //private void fdcButtonActionPerformed(ActionEvent e) {
    //    ((SeBlExbizMonitorTarget1CL) parentFrame).fdcButtonActionPerformed(this, e);
    //}

    /**
     * <p>[概 要] 子画面（故障カード）から遷移パラメータを受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 故障カード検索画面呼び出しに必要です。</p>
     * @param newCallBackCp 故障カード一覧の画面間パラメータ
     */
    public void troubleCardListCallBack(SupportBasicTroubleRelatedCP newCallBackCp) {
        ((SeBlExbizMonitorTarget1CL) parentFrame).troubleCardListCallBack(newCallBackCp);
    }

    /**
     * <p>[概 要] メーカ公開ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メーカ公開ボタン
     */
    protected BaseButton getMakerKoukaiButton() {
      // IV-V1-2-1 削除開始
//        if (makerKoukaiButton == null) {
//            makerKoukaiButton = new BaseButton();
//            makerKoukaiButton.setBounds(245, 347, 100, 25);
//            makerKoukaiButton.setText("メーカ公開");
//            makerKoukaiButton.addActionListener(new ActionListener() {
//                public void actionPerformed(ActionEvent e) {
//                    // ボタン押下時処理
//                    makerKoukaiButtonActionPerformed(e);
//                }
//            });
//        }
      // IV-V1-2-1 削除終了
      
      // IV-V1-2-1 変更開始
      // return makerKoukaiButton;
      return null;
      // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] メーカ公開ボタン押下時の処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e イベントアクション
     */
    protected void makerKoukaiButtonActionPerformed(ActionEvent e) {
      // IV-V1-2-1 削除開始
      // ((SeBlExbizMonitorTarget1CL) parentFrame).makerKoukaiButtonActionPerformed(this, e);
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 子画面（メーカ公開）から遷移パラメータを受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] メーカ公開検索画面呼び出しに必要です。</p>
     * @param newCallBackCp メーカ公開一覧の画面間パラメータ
     */
    public void makerOpenSetupListCallBack(SupportBasicMakerRelatedCP newCallBackCp) {
        ((SeBlExbizMonitorTarget1CL) parentFrame).makerOpenSetupListCallBack(newCallBackCp);
    }

    /**
     * <p>[概 要] 前画面の情報種別が警報以外の場合、FDCボタンが無効にします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *  <p>[履 歴] 2009/09/01 v4-3-3 削除。</p>
     * @param isEnabled 活性化フラグ
     */
    //protected void controlEnabledFDC(boolean isEnabled) {
    //    fdcButton.setEnabled(isEnabled);
    //}

    /**
     * <p>[概 要] 発行者コード変換ボタン押下時の処理です。</p>
     * <p>[詳 細] 処理の実装はサブクラスにて行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newE アクションリスナー
     */
    private void haCdConversionButtonActionPerformed(ActionEvent newE) {
        //端末共通情報を取得します。
        String uid = "";
        //ユーザコードを設定します。
        uid = trimAll(haUserCdTextField.getText());

        //CWK2-0060FC 追加開始
        if (uid == null || uid.trim().length() == 0) {
            return;
        }
        //CWK2-0060FC 追加終了

        //認証APIを取得します。
        SSOFacade ssof = SSOFacade.getInstance(ClientCommonInfo.getInstance()
                .getAccessTicket());
        // CWK2-0082 MA 修正開始
//        Map userInf = ssof.getAttribute(uid, ClientCommonInfo.getInstance()
//                .getAccessTicket());
//
//        if (userInf != null) {
//            //ユーザ情報を取得を設定します。
//            String cpnm = (String) userInf.get(ClientUtil.ATTR_COMPANY_NM);
//            String bsnm = (String) userInf.get(ClientUtil.ATTR_BUSYO_NM);
//            String ttnm = (String) userInf.get(ClientUtil.ATTR_USER_NAME);
//
//            //相手名に設定します。
//            haTantoNmTextField.setText(ttnm);
//            //会社名に設定します。
//            haCompNmTextField.setText(cpnm);
//            //部門名に設定します。
//            haBumnNmTextField.setText(bsnm);
//        }
        if (ssof != null) {
            Map userInf = ssof.getAttribute(uid, ClientCommonInfo.getInstance()
                    .getAccessTicket());

            if (userInf != null) {
                //ユーザ情報を取得を設定します。
                String cpnm = (String) userInf.get(ClientUtil.ATTR_COMPANY_NM);
                String bsnm = (String) userInf.get(ClientUtil.ATTR_BUSYO_NM);
                String ttnm = (String) userInf.get(ClientUtil.ATTR_USER_NAME);

                //相手名に設定します。
                haTantoNmTextField.setText(ttnm);
                //会社名に設定します。
                haCompNmTextField.setText(cpnm);
                //部門名に設定します。
                haBumnNmTextField.setText(bsnm);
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
     * <p>[概 要] コンボボックスの選択肢リストを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param comboBox コンボボックス
     * @param dataList データリスト
     * @param keyView 表示内容キー
     * @param keyCode コードキー
     * @param selCode 選択状態
     * @param addCode 付加情報
     */
    private void setComboboxList(BaseComboBox comboBox,
            List dataList,
            String keyView,
            String keyCode,
            String selCode,
            String addCode) {
        // 一旦すべて削除
        comboBox.setEnabled(true);
        comboBox.removeAllItems();

        // 空の要素を追加
        BaseComboBoxItem empty = new BaseComboBoxItem("");
        comboBox.addBaseComboBoxItem(empty);
        int idx = 0;
        if (dataList != null) {
            for (int i = 0; i < dataList.size(); i++) {
                Map row = (Map) dataList.get(i);
                String code = null;
                if (row.get(keyCode) != null) {
                    code = row.get(keyCode).toString();
                }
                // 表示名称を取得します。
                String view = null;
                if (row.get(keyView) != null) {
                    view = row.get(keyView).toString();
                }

                // 選択状態を判断します。
                if (idx == 0 && selCode != null && code != null
                        && (selCode.trim()).equals(code.trim())) {
                    idx = i + 1;
                }
                BaseComboBoxItem item = new BaseComboBoxItem(view, code);
                comboBox.addBaseComboBoxItem(item);
            }
        }
        comboBox.setSelectedIndex(idx);
    }

    /**
     * <p>[概 要] 集計区分コンボボックスを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param syukeiKbn 集計区分
     */
    private void setCombSyukeiKbn(String syukeiKbn) {
        // XMLファイルを管理するクラスからの戻り値です。
        String[][] strs = null;
        try {
            strs = ReadComboValueManager.getComboValues(this, TOTAL_DIV_XML, false);
        } catch (ComwareConfigAccessException e) {
            // CWK2-0089 SI3 リソース改善 追加開始
            // 警告ログを出力
            WarningLogHelper warningLogHelper = new WarningLogHelper();
            warningLogHelper.setExecutorName(FUNCTION_NAME);
            warningLogHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            warningLogHelper.setMessageId("LF16002");
            warningLogHelper.setMessageValues(new String[] {"集計区分コンボボックス作成"});
            warningLogHelper.setException(e);
            warningLogHelper.writeLog();
            // CWK2-0089 SI3 リソース改善 追加終了
        }
        if (strs != null) {
            // 空の要素を追加
            int idx = 0;
            BaseComboBoxItem empty = new BaseComboBoxItem("");
            syukeiKbnComboBox.addBaseComboBoxItem(empty);
            for (int i = 0; i < strs.length; i++) {
                String view = trimAll(strs[i][1]);
                if (view != null && view.length() > 0) {
                    if (view.getBytes().length > 20) {
                        String[] temp = StringSplitter.split(view, 20);
                        view = temp[0];
                    }
                } else {
                    view = "";
                }
                BaseComboBoxItem item = new BaseComboBoxItem(view,
                        strs[i][0]);
                syukeiKbnComboBox.addBaseComboBoxItem(item);
                if (syukeiKbn != null && syukeiKbn.equals(view)) {
                    idx = i + 1;
                }
            }
            syukeiKbnComboBox.setSelectedIndex(idx);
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
            BaseDialog dialog = BaseDialog.createDialog(this,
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
     * <p> [備 考] CWK2-0076 PT2 対応により追加。</p>
     * @return このクラスのインスタンス
     */
    public static SeBlExbizMonitorTarget2CL getInstance() {
        // インスタンスが作成されていなければ新たに作成する。
        if (!isExistInstance()) {
            SeBlExbizMonitorTarget2CL.thisInstance  = new SeBlExbizMonitorTarget2CL();
        }

        return thisInstance;
    }

    /**
     * <p> [概 要] このクラスのインスタンスが作成されているかどうかを判定します。</p>
     * <p> [詳 細] 特にありません。</p>
     * <p> [備 考] CWK2-0076 PT2 対応により追加。</p>
     * @return このクラスのインスタンスが作成されているかを表すフラグ
     */
    public static boolean isExistInstance() {
        return thisInstance == null ? false : true;
    }

    /**
     * <p> [概 要] このクラスのインスタンスが作成されている場合、警告メッセージを返します。</p>
     * <p> [詳 細] 特にありません。 </p>
     * <p> [備 考] CWK2-0076 PT2 対応により追加。 </p>
     * @return 警告メッセージId
     */
    public static String[] getAlarmMessageId() {
        String[] msgId = new String[] {"", ""};
        if (isExistInstance()) {

            msgId[0] = DIFFERENT_ERROR;
        }
        return msgId;
    }

    /**
     * <p> [概 要] このクラスのインスタンスを開放します。</p>
     * <p> [詳 細] 特にありません。 </p>
     * <p> [備 考] CWK2-0076 PT2 対応により追加。</p>
     */
    public static void disposeInstance() {
        thisInstance = null;
    }
}

/*
 * $Log: SeBlExbizMonitorTarget2CL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
