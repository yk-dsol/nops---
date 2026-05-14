package jp.co.ntt_f.ops.client.support.support.supportbasic.scblexbizmonitortarget;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
// IV-V1-2-1 削除行
//import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.base.util.GraphicsUtil;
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
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.base.util.FontFactory;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.common.transitioncontrol.FrameFactory;
import jp.co.ntt_f.ops.client.support.base.AbstractSupportFrame;
import jp.co.ntt_f.ops.client.support.common.IMessageReceiver;
import jp.co.ntt_f.ops.client.support.common.IMsgDialogCallBack;
import jp.co.ntt_f.ops.client.support.common.IParameterReceiver;
import jp.co.ntt_f.ops.client.support.common.ReadComboValueManager;
import jp.co.ntt_f.ops.client.support.common.SComEventThread;
import jp.co.ntt_f.ops.client.support.common.StringSplitter;
import jp.co.ntt_f.ops.client.support.support.supportbasic.supportinfolist.SupportInfoListCL;
import jp.co.ntt_f.ops.client.support.support.supportbasic.supportinfosrchlist.SupportInfoSrchListCL;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.SupportInfoReqSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.TaiouJyoutaiCdConstants;
import jp.co.ntt_f.ops.message.cs.support.common.AbstractSupportRequestMsgBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportEntryBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportEntryComboBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportEntryReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportEntryResBO;
import jp.co.nttcom.parts.io.ComwareConfigAccessException;
//IV-V1-2-1 削除行
//import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttf.sso.wrapper.SSOFacade;

/**
 * <p>[概 要] 対応情報変更(ＢＬ・業拡[監視対象])2/2画面です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/02/20 CWK2-0089 SI3 リソース改善 対応。
 *            2006/05/22 CWK2-0060 FC  対応。
 *            2006/06/28 CWK2-0019 FC  対応。
 *            2006/08/08 CWK2-0082 MA  対応。</p>
 *            2026/04/15 IV-V1-2-1 対応。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 唐 俊輝 初版
 * @author 2006/02/20 千葉 哲也 CWK2-0089 SI3 リソース改善対応
 * @author 2006/05/22 内海 淳   CWK2-0060 FC  対応
 * @author 2006/06/28 相原 淳二 CWK2-0019 FC  対応
 * @author 2006/08/08 山口 優   CWK2-0082 MA  コード変換異常処理対応
 * @author 2026/04/15 久保田 萌実 IV-V1-2-1 変更
 */
public class ScBlExbizMonitorTarget2CL
            extends AbstractSupportFrame
            implements IMessageReceiver, IParameterReceiver, IMsgDialogCallBack {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ScBlExbizMonitorTarget2CL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 対応情報登録(ＢＬ・業拡[監視対象])2/2 の機能 ID です。
     */
    private static final String FUNCTION_ID = "F010608";

    /**
     * 電文ID です。
     */
    private static final String MESSAGE_ID = "BF0507";

    // CWK2-0082 MA 削除開始
//    /**
//     * 必須入力チェック です。
//     */
//    private static final String HISS_ERROR_MESSAGE_ID = "CF16002";
    // CWK2-0082 MA 削除終了

    /**
     * 入力必須チェックに失敗した場合に出力するダイアログのメッセージＩＤです。
     */
    private static final String INDISP_WARNING_DIALOG = "CZ00001";

    /**
     * 画面名 です。
     */
    //  リソース改善 修正行
//    private static final String FUNCTION_NM = "対応情報変更(ＢＬ・業拡[監視対象])2/2";
    private static final String FUNCTION_NAME = "対応情報変更(ＢＬ・業拡[監視対象])2/2";

    /**
     * 集計区分コンボボックスのXMLファイル名です。
     */
    private static final String TOTAL_DIV_XML = "totaldiv.xml";

    // CWK2-0082 MA 削除開始
//    /**
//     * 更新が正常に完了のメッセージＩＤです。
//     */
//    private static final String REGIST_FINISHED_DIALOG = "CZ00015";
    // CWK2-0082 MA 削除終了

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
    // IV-V1-2-1 削除開始
    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    //private static final MessageHandlingHelper MHH = MessageHandlerUtil
    //                .getMessageHandlingHelper(ScBlExbizMonitorTarget2CL.class);
    // IV-V1-2-1 削除終了
    /**
     * 親画面です。
     */
    private AbstractFrame parentFrame = null;

    /**
     * 変更が成功した場合フラグを立てます。
     */
    private boolean endFlg = false;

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

    // CWK2-0082 MA 削除開始
//    /**
//     * ダイアログの処理種別コード（変更完了OK）です。
//     */
//    private static final int DIALOG_KIND_REGOK = 1;
    // CWK2-0082 MA 削除終了

    /**
     * ダイアログの処理種別コード（変更情報取得失敗）です。
     */
    private static final int DIALOG_KIND_NODATA = 2;

    /**
     * 親画面の親画面です。
     */
    private AbstractFrame olderParentFrame = null;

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
     * 更新ボタンです。
     */
    private BaseButton renewButton = null;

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
     * 完了者コード変換ボタンです。
     */
    private BaseButton kanCdConversionButton = null;

    /**
     * 完了者担当者名テキストフィールドです。
     */
    private BaseTextField kanTantoNmTextField = null;

    /**
     * 完了者部署名テキストフィールド です。
     */
    private BaseTextField kanBumnNmTextField = null;

    /**
     * 完了者会社名テキストフィールドです。
     */
    private BaseTextField kanCompNmTextField = null;

    /**
     * 完了者ユーザコードテキストフィールドです。
     */
    private BaseTextField kanUserCdTextField = null;

    /**
     * 記事テキストエリアです。
     */
    private BaseTextArea kijiTextArea = null;

    /**
     * 発行者パネルです。
     */
    private BasePanel haPanel = null;

    /**
     * 完了者パネルです。
     */
    private BasePanel kanPanel = null;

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

    /**
     * 完了者ユーザコードラベルです。
     */
    private BaseLabel kanUserCdLabel = null;

    /**
     * 完了者会社名ラベルです。
     */
    private BaseLabel kanCompNmLabel = null;

    /**
     * 完了者部署名ラベルです。
     */
    private BaseLabel kanBumnNmLabel = null;

    /**
     * 完了者担当者名ラベルです。
     */
    private BaseLabel kanTantoNmLabel = null;

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ScBlExbizMonitorTarget2CL() {
        super(true);
        initialize();
    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initialize() {

        // タイトル
        this.setTitle("対応情報変更(ＢＬ・業拡[監視対象])2/2");

        // 位置とサイズを設定(VisualEditorでは動的な処理を認識しない為、下記を規約とする)
        // 実行時及び商用環境にはコメントアウト(VisualEditor編集用)
        this.setContentPane(getMainPanel());
        // IV-V1-2-1 変更行
        // this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 735, 580));
        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 735 + GraphicsUtil.WINDOW_MARGIN_RIGHT + GraphicsUtil.WINDOW_MARGIN_LEFT,  580 + GraphicsUtil.WINDOW_MARGIN_TOP + GraphicsUtil.WINDOW_MARGIN_BOTTOM));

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
        // 完了者ユーザコードテキストフィールドを設定します。
        order.addOrderComponent(getKanUserCdTextField());
        // 完了者コード変換ボタンを設定します。
        order.addOrderComponent(getKanCdConversionButton());
        // 完了者会社名テキストフィールドを設定します。
        order.addOrderComponent(getKanCompNmTextField());
        // 完了者部署名テキストフィールドを設定します。
        order.addOrderComponent(getKanBumnNmTextField());
        // 完了者担当者名テキストフィールドを設定します。
        order.addOrderComponent(getKanTantoNmTextField());
        // 更新ボタンフォーカスを設定します。
        order.addOrderComponent(getRenewButton());
        // 戻るボタンフォーカスを設定します。
        order.addOrderComponent(getBackButton());
        // 閉じるボタンフォーカスを設定します。
        order.addOrderComponent(getCloseButton());
        // フォーカストラヴァーサルポリシーをフレームに設定
        this.setFocusTraversalPolicy(order);

        // ボタンの不活性を設定します。
        haCdConversionButton.setEnabled(false);
        kanCdConversionButton.setEnabled(false);
        renewButton.setEnabled(false);
        backButton.setEnabled(false);
        closeButton.setEnabled(false);
    }

    /**
     * <p>[概 要] ダイアログのボタン押下結果を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param answer ボタン押下結果
     */
    public void receiveDialogAnswer(int answer) {
        if (dialogKind != 0) {
            if (dialogKind == DIALOG_KIND_NODATA && answer == DialogConstants.OK_OPTION) {
                // 画面を閉じます。
                closeActionPerformed();
                // 対応一覧画面の再表示
                if (olderParentFrame != null && olderParentFrame.isDisplayable()) {
                    if (olderParentFrame instanceof SupportInfoListCL) {
                        ((SupportInfoListCL) olderParentFrame).doRefreshAction();
                    } else if (olderParentFrame instanceof SupportInfoSrchListCL) {
                        ((SupportInfoSrchListCL) olderParentFrame).doRefreshAction();
                    }
                }
            }
        } else {
            if (answer == DialogConstants.OK_OPTION && endFlg) {
                // 更新が成功してＯＫが押されたとき処理を終了する。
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
     * <p>概 要] 画面終了時に呼ばれます。</p>
     * <p>詳 細] 特にありません。</p>
     * <p>備 考] 特にありません。</p>
     */
    public void closeActionPerformed() {
        if (parentFrame != null) {
            ((ScBlExbizMonitorTarget1CL) parentFrame).dispose();
            // CWK2-0019 FC 追加開始
            // 画面を閉じたことを通知する。
            FrameFactory.close(parentFrame);
            // CWK2-0019 FC 追加終了
        }
        // フレームを破棄
        dispose();
    }

    /**
     * <p>[概 要] 1/2の画面からパラメータを受け取ります。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParentFrame フレーム
     * @param newParameter パラメータ
     */
    public void receiveParameter(AbstractFrame newParentFrame, Object newParameter) {
        parentFrame = newParentFrame;
        if (newParameter != null) {
            // 画面間パラメータを取得します。
            if (parentFrame != null) {
                // 画面表示
                doInitDisplay((SupportEntryBO) newParameter);
            }
            // ボタン活性を設定します。
            haCdConversionButton.setEnabled(true);
            renewButton.setEnabled(true);
            backButton.setEnabled(true);
            closeButton.setEnabled(true);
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
        List teidenList = ((ScBlExbizMonitorTarget1CL) parentFrame).getTeidenGeninList();
        if (teidenList != null && teidenList.size() > 0) {
            String selCode = "";
            if (initDataBO.getTidenGeinCd() != NullValueConstants.INT_NULL) {
                selCode = String.valueOf(initDataBO.getTidenGeinCd());
            }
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
        // 対応発行者名称をセット
        if (initDataBO.getTaiouHakkouNm() != null) {
            haTantoNmTextField.setText(initDataBO.getTaiouHakkouNm());
        }
        // 対応発行者部署名称をセット
        if (initDataBO.getTaiouHakkouBnm() != null) {
            haBumnNmTextField.setText(initDataBO.getTaiouHakkouBnm());
        }
        // 対応発行者会社名称をセット
        if (initDataBO.getTaiouHakkouKnm() != null) {
            haCompNmTextField.setText(initDataBO.getTaiouHakkouKnm());
        }
        // ユーザIDをセット
        haUserCdTextField.setText("");

        // 完了者ユーザコードをセット
        // 完了者会社名をセット
        if (initDataBO.getTaiouEndKnm() != null) {
            kanCompNmTextField.setText(initDataBO.getTaiouEndKnm());
        }
        // 完了者部署名をセット
        if (initDataBO.getTaiouEndBnm() != null) {
            kanBumnNmTextField.setText(initDataBO.getTaiouEndBnm());
        }
        // 完了者担当者名をセット
        if (initDataBO.getTaiouEndNm() != null) {
            kanTantoNmTextField.setText(initDataBO.getTaiouEndNm());
        }
        if (initDataBO.getTaiouJyoutai() != TaiouJyoutaiCdConstants.FIN) {
            // 完了者パネルを非活性で設定します。
            kanPanel.enableInputMethods(false);
            kanUserCdLabel.setEnabled(false);
            kanCompNmLabel.setEnabled(false);
            kanBumnNmLabel.setEnabled(false);
            kanTantoNmLabel.setEnabled(false);
            kanTantoNmTextField.setEnabled(false);
            kanTantoNmTextField.setEditable(false);
            kanBumnNmTextField.setEnabled(false);
            kanBumnNmTextField.setEditable(false);
            kanCompNmTextField.setEnabled(false);
            kanCompNmTextField.setEditable(false);
            kanUserCdTextField.setEnabled(false);
            kanUserCdTextField.setEditable(false);
            kanCdConversionButton.setEnabled(false);
        } else {
            kanCdConversionButton.setEnabled(true);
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

        // 更新ができているか判断
        String errMsgId = resBO.getDialogMessageId();
        if (resBO.getProcessResult().equals(ProcessResultConstants.ERROR)) {
            if (SEARCH_RESULT_DELETED.equals(errMsgId)
                    || SEARCH_RESULT_ZERO.equals(errMsgId)
                    || SEARCH_RESULT_NOTEXIST.equals(errMsgId)) {
                dialogKind = DIALOG_KIND_NODATA;
                endFlg = true;
            } else {
                dialogKind = 0;
                endFlg = false;
            }
        } else {
            // 画面を閉じます。
            closeActionPerformed();
            // 対応一覧画面の再表示
            if (olderParentFrame != null && olderParentFrame.isDisplayable()) {
                if (olderParentFrame instanceof SupportInfoListCL) {
                    ((SupportInfoListCL) olderParentFrame).doRefreshAction();
                } else if (olderParentFrame instanceof SupportInfoSrchListCL) {
                    ((SupportInfoSrchListCL) olderParentFrame).doRefreshAction();
                }
            }
        }
    }

    // CWK2-0082 MA 削除開始
//    /**
//     * <p>[概 要] サーバ処理エラーの場合ボタン等を非活性にします。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param isDisabled 不活性フラグ
//     */
//    private void allSetEnabled(boolean isDisabled) {
//        renewButton.setEnabled(!isDisabled);
//        backButton.setEnabled(!isDisabled);
//        haCdConversionButton.setEnabled(!isDisabled);
//        kanCdConversionButton.setEnabled(!isDisabled);
//        tidenGainComboBox.setEditable(!isDisabled);
//        syukeiKbnComboBox.setEditable(!isDisabled);
//    }
    // CWK2-0082 MA 削除終了

    /**
     * <p>[概 要] 変更ボタンを押下時の処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     */
    private void entryBtnActionPerformed(ActionEvent e) {
        // 入力チェックを行います。
        if (!isInputChkOk()) {
            return;
        }
        // リクエストBO
        SupportEntryReqBO reqBO = new SupportEntryReqBO();
        SupportEntryBO entryDataBO = getInputDataBO();
        // 警報ID存在する場合、警報IDのクリアかどうか
        if (parentFrame != null) {
            ((ScBlExbizMonitorTarget1CL) parentFrame).clearKeihouId(entryDataBO);
        }

        // 入力情報をセットします。
        reqBO.setEntryData(entryDataBO);
        // 呼び出し元をセットする。
        reqBO.setCallOrigin(SupportEntryReqBO.CALL_ORIGIN_INDIVIDUAL);
        // 対応要求種別CDをセット
        reqBO.setReqSbtCd(SupportInfoReqSbtCdConstants.UPDATE);
        // 電文IDセット
        reqBO.setMessageId(MESSAGE_ID);
        // 東西ＯＰＣ識別ＣＤをセット
        reqBO.setOpcSbtCd(entryDataBO.getOpcSbtCd());
        // 送信元機能名をセット
        reqBO.setSenderFunctionName(FUNCTION_ID);
        // 処理区分をセット
        reqBO.setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_2);

        // 登録スレッド起動
        SComEventThread thrd = new SComEventThread(this, reqBO, true);
        thrd.start();
    }

    // CWK2-0082 MA 削除開始
//    /**
//     * <p>[概 要] テキストフィールドの入力情報を取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param textField テキストフィールド
//     * @return テキストフィールドの入力情報
//     */
//    private String getTextFieldText(BaseTextField textField) {
//        return trimAll(textField.getText());
//    }
    // CWK2-0082 MA 削除終了

    // CWK2-0082 MA 削除開始
//    /**
//     * <p>[概 要] 入力情報が変わったかどうかを判断します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param oldInputInfo 変更前の情報
//     * @param newInputInfo 変更後の情報
//     * @return 変更したかどうか
//     */
//    private boolean isInputChanged(String oldInputInfo, String newInputInfo) {
//        oldInputInfo = trimAll(oldInputInfo);
//        newInputInfo = trimAll(newInputInfo);
//        oldInputInfo = (oldInputInfo == null) ? "" : oldInputInfo;
//        newInputInfo = (newInputInfo == null) ? "" : newInputInfo;
//        return !oldInputInfo.equals(newInputInfo);
//    }
    // CWK2-0082 MA 削除終了

    /**
     * <p>[概 要] 画面入力項目の入力チェックです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return チェック結果
     */
    private boolean isInputChkOk() {
        // 発行担当者名の必須チェック
        String wkStr = trimAll(haTantoNmTextField.getText());
        if (wkStr == null || StringUtil.rtrim(wkStr).length() <= 0) {
            showErrorMsgDlg(INDISP_WARNING_DIALOG, new String[] {"対応発行担当者名"});
            return false;
        }
        // 完了者存在の場合のみ
        if (kanTantoNmTextField.isEditable()) {
            // 完了者担当者名の必須チェック
            wkStr = trimAll(kanTantoNmTextField.getText());
            if (wkStr == null || StringUtil.rtrim(wkStr).length() <= 0) {
                showErrorMsgDlg(INDISP_WARNING_DIALOG,
                        new String[] {"対応完了担当者名"});
                return false;
            }
        }
        return true;
    }

    /**
     * <p>[概 要] 変更ボタンを押下時の処理です。</p>
     * <p>[詳 細] 画面へ入力した値を変更します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return データBO
     */
    private SupportEntryBO getInputDataBO() {
        // データBO
        SupportEntryBO initDataBO = new SupportEntryBO();
        if (parentFrame != null
                && ((ScBlExbizMonitorTarget1CL) parentFrame).getInitDataBO() != null) {
            initDataBO = ((ScBlExbizMonitorTarget1CL) parentFrame).getInitDataBO();
        }
        // 停電情報セット
        initDataBO.setTidenGeinCd(getComboSelCode(tidenGainComboBox));

        // 集計区分情報セット
        BaseComboBoxItem syuukei = (BaseComboBoxItem) syukeiKbnComboBox.getSelectedItem();
        if (syuukei != null && syuukei.toString().length() > 0) {
            initDataBO.setSyukeiKbn(syuukei.toString());
        } else {
            initDataBO.setSyukeiKbn(null);
        }
        // 記事内容をセット
        String wkStr = trimAll(kijiTextArea.getText());
        if (wkStr != null && wkStr.trim().length() > 0) {
            initDataBO.setKiji400(wkStr.trim());
        } else {
            initDataBO.setKiji400(null);
        }
        // 対応発行者名称をセット
        wkStr = trimAll(haTantoNmTextField.getText());
        if (wkStr != null && wkStr.trim().length() > 0) {
            initDataBO.setTaiouHakkouNm(wkStr.trim());
        } else {
            initDataBO.setTaiouHakkouNm(null);
        }
        // 対応発行者部署名称をセット
        wkStr = trimAll(haBumnNmTextField.getText());
        if (wkStr != null && wkStr.trim().length() > 0) {
            initDataBO.setTaiouHakkouBnm(wkStr.trim());
        } else {
            initDataBO.setTaiouHakkouBnm(null);
        }
        // 対応発行者会社名称をセット
        wkStr = trimAll(haCompNmTextField.getText());
        if (wkStr != null && wkStr.trim().length() > 0) {
            initDataBO.setTaiouHakkouKnm(wkStr.trim());
        } else {
            initDataBO.setTaiouHakkouKnm(null);
        }

        // 対応完了者名称をセット
        wkStr = trimAll(kanTantoNmTextField.getText());
        if (wkStr != null && wkStr.trim().length() > 0) {
            initDataBO.setTaiouEndNm(wkStr.trim());
        } else {
            initDataBO.setTaiouEndNm(null);
        }
        // 対応完了者部署名称をセット
        wkStr = trimAll(kanBumnNmTextField.getText());
        if (wkStr != null && wkStr.trim().length() > 0) {
            initDataBO.setTaiouEndBnm(wkStr.trim());
        } else {
            initDataBO.setTaiouEndBnm(null);
        }
        // 対応完了者会社名称をセット
        wkStr = trimAll(kanCompNmTextField.getText());
        if (wkStr != null && wkStr.trim().length() > 0) {
            initDataBO.setTaiouEndKnm(wkStr.trim());
        } else {
            initDataBO.setTaiouEndKnm(null);
        }
        return initDataBO;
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

    // CWK2-0082 MA 削除開始
//    /**
//     * <p>[概 要] 確認ダイアログを表示します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param errKind エラーの種類
//     * @param errText エラーメッセージ文
//     */
//    private void showInformMsgDlg(String errKind, String[] errText) {
//
//        SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
//        BaseDialog dialog = BaseDialog.createDialog(this,
//                this.getTitle(),
//                sdf.format(new Date()),
//                DialogConstants.BUTTON_KIND_OK,
//                DialogConstants.MESSAGE_KIND_INFORMATION,
//                errKind,
//                errText);
//
//        // ダイアログを表示します。
//        dialog.showDialog();
//    }
    // CWK2-0082 MA 削除終了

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

    // CWK2-0082 MA 削除開始
//    /**
//     * <p>[概 要] エラーダイアログを表示します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param errKind エラーの種類
//     */
//    private void showErrorMsgDlg(String errKind) {
//        showErrorMsgDlg(errKind, null);
//    }
    // CWK2-0082 MA 削除終了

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
     * <p>[概 要] 発行者コード変換ボタン押下時の処理です。</p>
     * <p>[詳 細] 処理の実装はサブクラスにて行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newE アクションリスナー
     */
    private void haCdConversionButtonActionPerformed(ActionEvent newE) {
        // 端末共通情報を取得します。
        String uid = "";
        // ユーザコードを設定します。
        uid = trimAll(haUserCdTextField.getText());

        //CWK2-0060FC 追加開始
        if (uid == null || uid.trim().length() == 0) {
            return;
        }
        //CWK2-0060FC 追加終了

        // 認証APIを取得します。
        SSOFacade ssof = SSOFacade.getInstance(ClientCommonInfo.getInstance()
                .getAccessTicket());
        // CWK2-0082 MA 修正開始
//        Map userInf = ssof.getAttribute(uid, ClientCommonInfo.getInstance()
//                .getAccessTicket());
//
//        if (userInf != null) {
//            // ユーザ情報を取得を設定します。
//            String cpnm = (String) userInf.get(ClientUtil.ATTR_COMPANY_NM);
//            String bsnm = (String) userInf.get(ClientUtil.ATTR_BUSYO_NM);
//            String ttnm = (String) userInf.get(ClientUtil.ATTR_USER_NAME);
//
//            // 相手名に設定します。
//            haTantoNmTextField.setText(ttnm);
//            // 会社名に設定します。
//            haCompNmTextField.setText(cpnm);
//            // 部門名に設定します。
//            haBumnNmTextField.setText(bsnm);
//        }
        if (ssof != null) {
            Map userInf = ssof.getAttribute(uid, ClientCommonInfo.getInstance()
                    .getAccessTicket());

            if (userInf != null) {
                // ユーザ情報を取得を設定します。
                String cpnm = (String) userInf.get(ClientUtil.ATTR_COMPANY_NM);
                String bsnm = (String) userInf.get(ClientUtil.ATTR_BUSYO_NM);
                String ttnm = (String) userInf.get(ClientUtil.ATTR_USER_NAME);

                // 相手名に設定します。
                haTantoNmTextField.setText(ttnm);
                // 会社名に設定します。
                haCompNmTextField.setText(cpnm);
                // 部門名に設定します。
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
     * <p>[概 要] 完了者ユーザコードテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 完了者ユーザコードテキストフィールド
     */
    private BaseTextField getKanUserCdTextField() {
        if (kanUserCdTextField == null) {
            kanUserCdTextField = new BaseTextField();
            kanUserCdTextField.setBounds(105, 20, 100, 25);
            kanUserCdTextField.setLimitLen(15, false);
            kanUserCdTextField.setEditable(true);
        }
        return kanUserCdTextField;
    }

    /**
     * <p>[概 要] 完了者会社名テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 完了者会社名テキストフィールド
     */
    private BaseTextField getKanCompNmTextField() {
        if (kanCompNmTextField == null) {
            kanCompNmTextField = new BaseTextField();
            kanCompNmTextField.setBounds(105, 55, 255, 25);
            kanCompNmTextField.setLimitLen(40, false);
            kanCompNmTextField.setEditable(true);
        }
        return kanCompNmTextField;
    }

    /**
     * <p>[概 要] 完了者部署名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 完了者部署名テキストフィールド
     */
    private BaseTextField getKanBumnNmTextField() {
        if (kanBumnNmTextField == null) {
            kanBumnNmTextField = new BaseTextField();
            kanBumnNmTextField.setBounds(105, 90, 375, 25);
            kanBumnNmTextField.setLimitLen(60, false);
            kanBumnNmTextField.setEditable(true);
        }
        return kanBumnNmTextField;
    }

    /**
     * <p>[概 要] 完了者担当者名テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 完了者担当者名テキストフィールド
     */
    private BaseTextField getKanTantoNmTextField() {
        if (kanTantoNmTextField == null) {
            kanTantoNmTextField = new BaseTextField();
            kanTantoNmTextField.setBounds(105, 125, 200, 25);
            kanTantoNmTextField.setLimitLen(30, false);
            kanTantoNmTextField.setEditable(true);
        }
        return kanTantoNmTextField;
    }

    /**
     * <p>[概 要] 完了者コード変換ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 完了者コード変換ボタン
     */
    private BaseButton getKanCdConversionButton() {
        if (kanCdConversionButton == null) {
            kanCdConversionButton = new BaseButton();
            kanCdConversionButton.setLocation(230, 18);
            kanCdConversionButton.setText("コード変換");
            kanCdConversionButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // ボタン押下時処理
                    kanCdConversionButtonActionPerformed(e);
                }
            });
        }
        return kanCdConversionButton;
    }

    /**
     * <p>[概 要] 完了者コード変換ボタン押下時の処理です。</p>
     * <p>[詳 細] 処理の実装はサブクラスにて行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newE アクションリスナー
     */
    private void kanCdConversionButtonActionPerformed(ActionEvent newE) {
        // 端末共通情報を取得します。
        String uid = "";
        // ユーザコードを設定します。
        uid = trimAll(kanUserCdTextField.getText());

        //CWK2-0060FC 追加開始
        if (uid == null || uid.trim().length() == 0) {
            return;
        }
        //CWK2-0060FC 追加終了

        // 認証APIを取得します。
        SSOFacade ssof = SSOFacade.getInstance(ClientCommonInfo.getInstance()
                .getAccessTicket());
        // CWK2-0082 MA 修正開始
//        Map userInf = ssof.getAttribute(uid, ClientCommonInfo.getInstance()
//                .getAccessTicket());
//
//        if (userInf != null) {
//            // ユーザ情報を取得を設定します。
//            String cpnm = (String) userInf.get(ClientUtil.ATTR_COMPANY_NM);
//            String bsnm = (String) userInf.get(ClientUtil.ATTR_BUSYO_NM);
//            String ttnm = (String) userInf.get(ClientUtil.ATTR_USER_NAME);
//
//            // 相手名に設定します。
//            kanTantoNmTextField.setText(ttnm);
//            // 会社名に設定します。
//            kanCompNmTextField.setText(cpnm);
//            // 部門名に設定します。
//            kanBumnNmTextField.setText(bsnm);
//        }
        if (ssof != null) {
            Map userInf = ssof.getAttribute(uid, ClientCommonInfo.getInstance()
                    .getAccessTicket());

            if (userInf != null) {
                // ユーザ情報を取得を設定します。
                String cpnm = (String) userInf.get(ClientUtil.ATTR_COMPANY_NM);
                String bsnm = (String) userInf.get(ClientUtil.ATTR_BUSYO_NM);
                String ttnm = (String) userInf.get(ClientUtil.ATTR_USER_NAME);

                // 相手名に設定します。
                kanTantoNmTextField.setText(ttnm);
                // 会社名に設定します。
                kanCompNmTextField.setText(cpnm);
                // 部門名に設定します。
                kanBumnNmTextField.setText(bsnm);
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
     * <p>[概 要] 更新ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 更新ボタン
     */
    private BaseButton getRenewButton() {
        if (renewButton == null) {
            renewButton = new BaseButton();
            renewButton.setBounds(15, 515, 110, 25);
            renewButton.setText("更新");
            renewButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    SupportEntryBO entryDataBO = ((ScBlExbizMonitorTarget1CL) parentFrame).getInitDataBO();
                    // 激甚フラグチェック
                    if (isGekijin(entryDataBO.getOpcSbtCd())) {
                        return;
                    }
                    // 画面遷移処理
                    entryBtnActionPerformed(e);
                }
            });
        }
        return renewButton;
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
            backButton.setBounds(340, 515, 110, 25);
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
     * <p>[概 要] 戻るボタンを押下時の処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void backBtnActionPerformed() {
        // 入力チェックを行います。
        if (!isInputChkOk()) {
            return;
        }
        // 画面情報をセットします。
        getInputDataBO();
        if (parentFrame != null) {
            parentFrame.setVisible(true);
        }
        this.dispose();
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
            closeButton.setLocation(605, 515);
            closeButton.addActionListener(new CloseButtonActionAdapter(this));
        }
        return closeButton;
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
            mainPanel.add(getKanUserPanel(), null);
            mainPanel.add(getRenewButton(), null);
            mainPanel.add(getBackButton(), null);
            mainPanel.add(getCloseButton(), null);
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
            tidenGainPanel.setBounds(15, 10, 700, 142);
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
            haPanel.setBounds(15, 167, 702, 165);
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
     * <p>[概 要] 完了者パネルを返します。</p>
     * <p>[詳 細] ユーザコード、会社名、部署名、担当者名の各テキストフィールドと コード変換ボタンをレイアウトします。</p>
     * <p>[備 考] 画面によっては「対応元」の表示にも用います。</p>
     * @return 完了者パネル
     */
    private BasePanel getKanUserPanel() {
        if (kanPanel == null) {
            kanPanel = new BasePanel();
            kanUserCdLabel = new BaseLabel();
            kanCompNmLabel = new BaseLabel();
            kanBumnNmLabel = new BaseLabel();
            kanTantoNmLabel = new BaseLabel();
            BaseTitledBorder tb = new BaseTitledBorder("完了者");
            kanPanel.setLayout(null);
            kanPanel.setBorder(tb);
            kanPanel.setBounds(15, 342, 702, 165);
            kanUserCdLabel.setBounds(15, 20, 90, 25);
            kanUserCdLabel.setText("ユーザコード：");
            kanCompNmLabel.setBounds(15, 55, 60, 25);
            kanCompNmLabel.setText("会社名：");
            kanBumnNmLabel.setBounds(15, 90, 60, 25);
            kanBumnNmLabel.setText("部署名：");
            kanTantoNmLabel.setBounds(15, 125, 65, 25);
            kanTantoNmLabel.setText("担当者名：");
            kanTantoNmLabel.setFont(FontFactory.getDefaultBoldFont());
            kanPanel.add(kanUserCdLabel, null);
            kanPanel.add(kanCompNmLabel, null);
            kanPanel.add(kanBumnNmLabel, null);
            kanPanel.add(kanTantoNmLabel, null);
            kanPanel.add(getKanUserCdTextField(), null);
            kanPanel.add(getKanCompNmTextField(), null);
            kanPanel.add(getKanBumnNmTextField(), null);
            kanPanel.add(getKanTantoNmTextField(), null);
            kanPanel.add(getKanCdConversionButton(), null);
        }
        return kanPanel;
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
        // CWK2-0082 MA 削除行
//        String bkcode = "";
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
            warningLogHelper.setMessageValues(new String[] {"修正区分コンボボックス作成"});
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

    /**
     * <p>[概 要] 親画面の親画面をセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParentFrame 親画面の親画面
     */
    public void setOlderParentFrame(AbstractFrame newParentFrame) {
        olderParentFrame = newParentFrame;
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
}

/*
 * $Log: ScBlExbizMonitorTarget2CL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
