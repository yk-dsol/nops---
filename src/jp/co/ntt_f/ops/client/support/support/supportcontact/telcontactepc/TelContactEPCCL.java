package jp.co.ntt_f.ops.client.support.support.supportcontact.telcontactepc;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import javax.swing.AbstractButton;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.SwingUtilities;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
// IV-V1-2-1 修正行
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCheckBox;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBox;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseComboBoxItem;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseRadioButton;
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
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTextArea;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTextField;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.support.base.AbstractSupportFrame;
import jp.co.ntt_f.ops.client.support.common.IMessageReceiver;
import jp.co.ntt_f.ops.client.support.common.IParameterReceiver;
import jp.co.ntt_f.ops.client.support.common.ReadComboValueManager;
import jp.co.ntt_f.ops.client.support.common.SComEventThread;
import jp.co.ntt_f.ops.client.support.common.SComFomatter;
import jp.co.ntt_f.ops.client.support.common.SComTableRowGroupActionListener;
import jp.co.ntt_f.ops.client.support.common.StringSplitter;
import jp.co.ntt_f.ops.client.support.support.supportcontact.telcancel.TelCallEventThread;
import jp.co.ntt_f.ops.client.support.support.supportcontact.telcancel.TelCancelCL;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.RenrakuKekaConstants;
import jp.co.ntt_f.ops.message.cs.support.common.AbstractSupportRequestMsgBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.epccontactlist.EPCContactListResBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.telcancel.TelCancelResBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.telcontact.TelCallResBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.telcontactepc.TelContactEPCDataBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.telcontactepc.TelContactEPCReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.telcontactepc.TelContactEPCResBO;
import jp.co.nttcom.parts.io.ComwareConfigAccessException;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
// IV-V1-2-1 削除開始
// import com.klg.jclass.table.JCCellBorder;
// import com.klg.jclass.table.JCCellRange;
// import com.klg.jclass.table.JCTableEnum;
// IV-V1-2-1 削除終了

/**
 * <p>[概 要] 電話連絡(電力会社)画面です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1, WebLogic 14.1.2</p>
 * <p>[履 歴] 2006/05/10 CWK2-0221 SI4 対応。
 *            2006/05/18 CWK2-0005 PT2 対応。
 *            2006/05/20 CWK2-0145 SI4 対応。
 *            2006/08/03 CWK2-0081 MA 対応。
 *            2006/08/08 CWK2-0006 FC2 対応。
 *            2006/09/20 CWK2-0170 MA 対応。
 *            2012/09/24 CWII-1596 SIバグ修正。
 *            2026/03/13 IV-V1-2-1 削除</p>
 * <p>Copyright(c) 2005, 2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 柳 立川 初版
 * @author 2006/05/10 武正 貴嗣 CWK2-0221 SI4 対応
 * @author 2006/05/18 武正 貴嗣 CWK2-0005 PT2 対応
 * @author 2006/05/20 辻本 雅章 CWK2-0145 SI4 対応
 * @author 2006/08/03 武正 貴嗣 CWK2-0081 MA 対応
 * @author 2006/08/08 武正 貴嗣 CWK2-0006 FC2 対応
 * @author 2006/09/20 山口 優 CWK2-0170 MA 対応
 * @author 2012/09/24 林 範そく CWII-1596 SIバグ修正
 * @author 2026/03/13 西川 徹   IV-V1-2-1 削除
 */
public class TelContactEPCCL extends AbstractSupportFrame implements
        IParameterReceiver, IMessageReceiver {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TelContactEPCCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 機能IDに画面IDを設定します。
     */
    private static final String FUNCTION_ID = "F020601";

    /**
     * メッセージIDです。
     */
    private static final String MESSAGE_ID = "BF2106";

    /**
     * メッセージIDです。
     */
    private static final String MESSAGE_ID_CANCEL = "BF2113";

    /**
     * 必須入力エラーのメッセージＩＤです。
     */
    private static final String INDISP_WARNING_DIALOG = "CZ00001";

    /**
     * 必須入力エラーのメッセージＩＤです。
     */
    private static final String CHECKBOX_WARNING_DIALOG = "CZ00002";

    /**
     * パラメータエラーのメッセージＩＤです。
     */
    private static final String NO_TELNUM_DIALOG = "CZ00001";

    // CWK2-0006 FC2 削除開始
//    /**
//     * コンボボックスデータ存在しないエラーのメッセージＩＤです。
//     */
//    private static final String NO_COMBBOX_DIALOG = "CZ00001";
//
//    /**
//     * 電話発信処理正常のメッセージＩＤです。
//     */
//    private static final String CALL_SUCCESS_MESSAGE = "CF26001";
    // CWK2-0006 FC2 削除終了

    /**
     * 切断処理正常のメッセージＩＤです。
     */
    private static final String DISCNCT_SUCCESS_MESSAGE = "CF26003";

    /**
     * 登録処理正常のメッセージＩＤです。
     */
    private static final String ENTRY_SUCCESS_MESSAGE = "CF26005";

    // CWK2-0006 FC2 削除開始
//    /**
//     * 電話発信処理異常のメッセージＩＤです。
//     */
//    private static final String CALL_FAILURE_MESSAGE = "CF26024";
    // CWK2-0006 FC2 削除終了

    /**
     * 電話切断処理異常のメッセージＩＤです。
     */
    private static final String DISCNCT_FAILURE_MESSAGE = "CF26025";

    /**
     * 電話キャンセル処理異常のメッセージＩＤです。
     */
    private static final String CANCEL_FAILURE_MESSAGE = "CF26027";

    // CWK2-0006 FC2 削除開始
//    /**
//     * 電話キャンセル処理正常のメッセージＩＤです。
//     */
//    private static final String CANCEL_SUCCESS_MESSAGE = "CF26028";
    // CWK2-0006 FC2 削除終了

    /**
     * 内線番号取得エラーのメッセージＩＤです。
     */
    private static final String EXTENSION_NUM_MESSAGE = "CF26029";

    // CWK2-0006 FC2 削除開始
//    /**
//     * 内線番号取得時のExceptionが発生した時のメッセージＩＤです。
//     */
//    private static final String EXTENSION_EXCEPTION_MESSAGE = "CY00004";
    // CWK2-0006 FC2 削除終了

    /**
     * 機能名に画面名を設定します。
     */
    private static final String FUNCTION_NAME = "電話連絡（電力会社）";

    /**
     * 必須エラーのメッセージＩＤです。
     */
    private static final String PARAM_ERROR_DIALOG = "CF26041";

    /**
     * 必須エラーの埋め込みメッセージです。
     */
    private static final String[] PARAM_ERROR_MESSAGE = {"電話番号", FUNCTION_NAME};

    //*******************テーブル項目***********************
    /**
     * テーブルカラムヘッダです。
     */
    public static final String[] TABLE_COLUMN_HEDAER = {"選択", "ビル名", "連絡者",
            "連絡相手先",  "停電原因", "連絡内容", ""};

    /**
     * テーブルカラムヘッダの数です。
     */
    public static final int TABLE_COLUMN_SIZE = TABLE_COLUMN_HEDAER.length;

    /**
     * テーブルカラムの幅です。
     */
    int[] columnWidth = {33, 250, 190, 190, 130, 250, 60};

    /**
     * グループ化行数です。
     */
    int rowGroupSize = 1;

    /**
     * グループ化行数です。
     */
    private static final int ROW_GROUP_SIZE = 1;

    /**
     * テーブルデータ追加時の改行数
     */
    private static final int INCREMENT_GAP = 1;

    /**
     * １行の高さです。
     */
    private static final int ROW_HEIGHT = 22;

    //*****************************************************
    /**
     * 受取情報です。
     */
    private TelContactEPCCP cp = null;

    /**
     * リクエスト情報です。
     */
    private TelContactEPCReqBO reqBO = null;

    /**
     * 結果情報です。
     */
    private TelContactEPCResBO resultBO = null;

    // CWK2-0006 FC2 削除開始
//    /**
//     * 親画面です。
//     */
//    private AbstractFrame parentFrame = null;
    // CWK2-0006 FC2 削除終了

    /**
     * メインパネルです。
     */
    private BasePanel mainPanel = null;

    /**
     * テーブルです。
     */
    private BaseTable table = null;

    /**
     * 連絡先ラベルです。
     */
    private BaseLabel label1 = null;

    /**
     * 連絡元ラベルです。
     */
    private BaseLabel label2 = null;

    // CWK2-0006 FC2 削除開始
//    /**
//     * 連絡結果ラベルです。
//     */
//    private BaseLabel label3 = null;
    // CWK2-0006 FC2 削除終了

    /**
     * 連絡結果ラベルです。
     */
    private BaseLabel label4 = null;

    /**
     * 停電原因ラベルです。
     */
    private BaseLabel label5 = null;

    /**
     * 連絡内容ラベルです。
     */
    private BaseLabel label6 = null;

    // CWK2-0006 FC2 削除開始
//    /**
//     * NG要因コンボボックスです。
//     */
//    private BaseComboBox ngResultBox = null;
    // CWK2-0006 FC2 削除終了

    /**
     * 連絡先会社名テキストフィールドです。
     */
    private BaseTextField contactSCompany = null;

    /**
     * 連絡先部署名称テキストフィールドです。
     */
    private BaseTextField contactSPost = null;

    /**
     * 連絡先相手名称テキストフィールドです。
     */
    private BaseTextField contactSName = null;

    /**
     * 連絡元会社名テキストフィールドです。
     */
    private BaseTextField contactMCompany = null;

    /**
     * 連絡元部署名称テキストフィールドです。
     */
    private BaseTextField contactMPost = null;

    /**
     * 連絡元担当者名称テキストフィールドです。
     */
    private BaseTextField contactMName = null;

    /**
     *  電話番号（会社昼間)ラジオボタンです。
     */
    private BaseRadioButton contactNumber1RBtn = null;

    /**
     * 電話番号（会社昼間)ラベルです。
     */
    private BaseLabel dayTelNumText = null;

    /**
     * 電話番号（会社夜間）ラジオボタンです。
     */
    private BaseRadioButton contactNumber2RBtn = null;

    /**
     * 電話番号（会社夜間）ラベルです。
     */
    private BaseLabel nightTelNumText = null;

    /**
     * 電話番号（携帯）ラジオボタンです。
     */
    private BaseRadioButton contactNumber3RBtn = null;

    /**
     * 電話番号（携帯）ラジオボタンです。
     */
    private BaseLabel mobileTelNumText = null;

    /**
     * 電話番号（自宅）ラジオボタンです。
     */
    private BaseRadioButton contactNumber4RBtn = null;

    /**
     * 電話番号（自宅）ラジオボタンです。
     */
    private BaseLabel homeTelNumText = null;

    /**
     * ラジオボタンです。
     */
    private ButtonGroup groupNumber = new ButtonGroup();

    /**
     * 連絡結果コンボボックスです。
     */
    private BaseComboBox contactResultCBox = null;

    /**
     * 停電原因コンボボックスです。
     */
    private BaseComboBox blackoutResultCBox = null;

    /**
     * 連絡内容テキストエリアです。
     */
    private BaseTextArea textAreaContent = null;

    /**
     * 閉じるボタンです。
     */
    private BaseButton closeBtn = null;

    /**
     * 発信ボタンです。
     */
    private BaseButton callBtn = null;

    /**
     * 切断ボタンです。
     */
    private BaseButton discnctBtn = null;

    /**
     * 登録ボタンです。
     */
    private BaseButton entryBtn = null;

    // CWK2-0006 FC2 削除開始
//    /**
//     * ダイアログ回答です。
//     */
//    private int dialogAnswer = 0;
    // CWK2-0006 FC2 削除終了

    /**
     * ダイアログです。
     */
    private BaseDialog dialog = null;

    /**
     * メッセージラベルです。
     */
    private BaseLabel messagelabel = null;

    /**
     * 連絡先テキストフィールドチェック変数です。
     */
    private String entryErrMsg = null;

    /**
     * 終了フラグです。
     */
    private boolean endFlg = true;

    /**
     * 連絡結果リストの退避です。
     */
    private List cntResultList = null;

    /**
     * 停電原因リストの退避です。
     */
    private List teidenList = null;

    /**
     * 連絡情報リストの退避です。
     */
    private List conInfoResultList = null;

    /**
     * 電話存在フラグです。
     */
    private boolean telExistFlg = false;

    /**
     * 選択部品リストです。
     */
    List checkBoxList = new ArrayList();

    /**
     * 連絡日時です。
     */
    private Timestamp renrakuDt = null;

    /**
     * 内線番号のXMLファイル名です。
     */
    private static final String XMLNAME = "extensionNum.xml";

    /**
     * 発信した電話番号です。
     */
    private String callTelNumber = null;

    /**
     * NG要因です。
     */
    private String ngYouinCd = null;

    /**
     * キャンセルフレームです。
     */
    private TelCancelCL cancelFrame = null;

    /**
     * キャンセルフラグです。
     */
    private boolean cancelFlg = false;

    /**
     * 東西OPC識別CDです。
     */
    private int opcSbtCd = NullValueConstants.INT_NULL;

    /**
     * 連絡結果（リスト）です。
     */
    List contactResultList = null;

    // CWK2-0081 MA 追加開始
    /**
     * チェックボックス選択個数です。
     */
    private int checkCount = 0;

    /**
     * 選択されたチェックボックス保存領域です。
     */
    private List chkboxResv = new ArrayList();
    // CWK2-0081 MA 追加終了

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(TelContactEPCCL.class);

    /**
     * <p>概 要] ダイアログのボタン押下結果を受けます。</p>
     * <p>詳 細] 特にありません。</p>
     * <p>備 考] 特にありません。</p>
     * @param answer ボタン押下結果
     */
    public void receiveDialogAnswer(int answer) {
        // CWK2-0006 FC2 削除開始
//        dialogAnswer = answer;
        // CWK2-0006 FC2 削除終了
        if ((answer == DialogConstants.YES_OPTION || answer == DialogConstants.OK_OPTION)
                && endFlg) {
            // キャンセルフレームを消します。
            if (cancelFrame != null) {
                cancelFrame.closeActionPerformed();
                cancelFrame = null;
            }
            //画面を閉じます。
            closeActionPerformed();
        }
    }

    /**
     * <p>概 要] 画面終了時に呼ばれます。</p>
     * <p>詳 細] 特にありません。</p>
     * <p>備 考] 特にありません。</p>
     */
    public void closeActionPerformed() {
        //フレームを破棄
        // IV-V1-2-1 削除行
        //dispose();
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
//        // 内線番号を取得します。
//        String extensionNum = getExtensionNum();
//        if (extensionNum == null || extensionNum.equals("")) {
//            // 画面を閉じます。
//            endFlg = true;
//            return;
//        }
//
//        // CWK2-0006 FC2 削除行
////        parentFrame = newParentFrame;
//
//        if (newParameter != null) {
//            cp = (TelContactEPCCP) newParameter;
//
//            // 必須チェックを行います。
//            if (!paramChk()) {
//                errorMultiMsgDialog(PARAM_ERROR_DIALOG, PARAM_ERROR_MESSAGE);
//                return;
//            }
//            // 東西OPC識別CDを設定します。
//            if (cp.getOpcSbtCd() != NullValueConstants.INT_NULL) {
//                opcSbtCd = cp.getOpcSbtCd();
//            }
//
//            // 画面間パラメータを画面に表示します。
//            // 連絡先(会社名)テキストフィールドです。
//            contactSCompany.setText(cp.getRenrakuCompNm());
//
//            // 連絡先(部署名)テキストフィールドです。
//            contactSPost.setText(cp.getRenrakuBumnNm());
//
//            // 連絡先(相手名)テキストフィールドです。
//            contactSName.setText(cp.getRenrakuAiteNm());
//
//            // 電話番号（会社昼間）です。
//            if (cp.getTel1() == null || cp.getTel1().length() <= 0) {
//                contactNumber1RBtn.setEnabled(false);
//            } else {
//                telExistFlg = true;
//                dayTelNumText.setText(cp.getTel1());
//            }
//
//            // 電話番号（会社夜間）です。
//            if (cp.getTel2() == null || cp.getTel2().length() <= 0) {
//                contactNumber2RBtn.setEnabled(false);
//            } else {
//                telExistFlg = true;
//                nightTelNumText.setText(cp.getTel2());
//            }
//
//            // 電話番号（携帯）です。
//            if (cp.getTel3() == null || cp.getTel3().length() <= 0) {
//                contactNumber3RBtn.setEnabled(false);
//            } else {
//                telExistFlg = true;
//                mobileTelNumText.setText(cp.getTel3());
//            }
//
//            // 電話番号（自宅）です。
//            if (cp.getTel4() == null || cp.getTel4().length() <= 0) {
//                contactNumber4RBtn.setEnabled(false);
//            } else {
//                telExistFlg = true;
//                homeTelNumText.setText(cp.getTel4());
//            }
//
//            // チェックボックスの選択を設定します。
//            setDefultCheck();
//
//            // 担当者情報を格納します。
//            ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();
//            // 連絡元会社名称を設定します。
//            contactMCompany.setText(clientInfo.getCompanyNm());
//            // 連絡元部署名称を設定します。
//            contactMPost.setText(clientInfo.getBusyoNm());
//            // 連絡元担当者名称を表示します。
//            if (clientInfo.getPersonalUserName() != null) {
//                contactMName.setText(clientInfo.getPersonalUserName());
//            } else {
//                contactMName.setText(clientInfo.getUserName());
//            }
//
//            // ビル情報をセットします。
//            List billInfoList = cp.getBillInfo();
//            conInfoResultList = new ArrayList();
//            if (billInfoList != null && billInfoList.size() > 0) {
//                for (int i = 0; i < billInfoList.size(); i++) {
//                    Map dataMap = (Map)billInfoList.get(i);
//                    TelContactEPCDataBO telDataBO = new TelContactEPCDataBO();
//                    // ビルIDをセットします。
//                    telDataBO.setBillId((String)dataMap.get(EPCContactListResBO.BILL_ID));
//                    // ビル名称をセットします。
//                    telDataBO.setBillNm((String)dataMap.get(EPCContactListResBO.BILL_NM));
//                    // 警報IDをセットします。
//                    if (dataMap.get(EPCContactListResBO.KEIHO_ID) != null) {
//                        telDataBO.setKeihoId(Long
//                                .parseLong((String)dataMap.get(EPCContactListResBO.KEIHO_ID)));
//                    }
//                    // 対応基本IDをセットします。
//                    if (dataMap.get(EPCContactListResBO.TAIOU_ID) != null) {
//                        telDataBO.setTaiouId(Long
//                                .parseLong((String)dataMap.get(EPCContactListResBO.TAIOU_ID)));
//                    }
//                    conInfoResultList.add(telDataBO);
//                }
//            }
//
//            //AWTイベントディスパッチスレッドで非同期的に実行
//            SwingUtilities.invokeLater(new Runnable() {
//                public void run() {
//                    // テーブルデータを再表示します。
//                    showContactData();
//                }
//            });
//
//            telExistFlg = true;
//            if (!telExistFlg) {
//                // エラーメッセージを表示します。
//                SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
//                dialog = BaseDialog.createDialog(this, this.getTitle(), sdf
//                        .format(new Date()), DialogConstants.BUTTON_KIND_OK,
//                        DialogConstants.MESSAGE_KIND_ERROR, NO_TELNUM_DIALOG,
//                        new String[] {"連絡番号"});
//
//                // ダイアログを表示します。
//                dialog.showDialog();
//                // フレームを破棄
//                dispose();
//            }
//            // 停電原因、連絡結果コンボボックスを作成します。
//            getInitData();
//        }
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 必須チェックを行います。</p>
     * <p>[詳 細] 電話番号がすべて設定されていない場合、エラーとします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 必須チェック結果 true:チェックOK false:チェックNG
     */
    private boolean paramChk() {
      // IV-V1-2-1 削除開始
//        // 電話番号がすべてNullもしくは空文字の場合エラーとします。
//        if ((cp.getTel1() == null || cp.getTel1().equals(""))
//         && (cp.getTel2() == null || cp.getTel2().equals(""))
//         && (cp.getTel3() == null || cp.getTel3().equals(""))
//         && (cp.getTel4() == null || cp.getTel4().equals(""))) {
//            endFlg = true;
//            return false;
//        }
      // IV-V1-2-1 削除終了
      return true;
    }

    /**
     * <p>[概要]チェックボックスの選択を設定します。</p>
     * <p>[詳細]特にありません。</p>
     * <p>[備考]特にありません。</p>
     */
    public void setDefultCheck() {
      // IV-V1-2-1 削除開始
//        // 電話番号が設定されている先頭の番号をデフォルトとして設定します。
//        if (contactNumber1RBtn.isEnabled()) {
//            contactNumber1RBtn.setSelected(true);
//            return;
//        }
//        if (contactNumber2RBtn.isEnabled()) {
//            contactNumber2RBtn.setSelected(true);
//            return;
//        }
//        if (contactNumber3RBtn.isEnabled()) {
//            contactNumber3RBtn.setSelected(true);
//            return;
//        }
//        if (contactNumber4RBtn.isEnabled()) {
//            contactNumber4RBtn.setSelected(true);
//            return;
//        }
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 初期データの取得をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void getInitData() {
      // IV-V1-2-1 削除開始
//        // リクエストＢＯを作成
//        reqBO = new TelContactEPCReqBO();
//
//        // メッセージIDをセットする
//        reqBO.setMessageId(MESSAGE_ID);
//        // 電力会社IDをBOにセット
//        reqBO.setEpcCompanyId(cp.getEpcCompanyId());
//        // 電文ＩＤをセット
//        reqBO.setMessageId(MESSAGE_ID);
//
//        // 共通部分を設定
//        // 東西ＯＰＣ識別ＣＤをセット
//        reqBO.setOpcSbtCd(opcSbtCd);
//
//        // 送信元機能名をセット
//        reqBO.setSenderFunctionName(FUNCTION_NAME);
//
//        // 送信機能IDをセット
//        reqBO.setSenderFunctionId(FUNCTION_ID);
//
//        // 処理区分をセット
//        reqBO.setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_4);
//
//        // 初期表示フラグをセット
//        reqBO.setInitFlg(0);
//
//        // ビル情報（配列）をセットします。
//        reqBO.setBillIds(cp.getBillIds());
//
//        // 対応ID（配列）をセットします。
//        reqBO.setTaiouIds(cp.getTaiouIds());
//        reqBO.setEpcCompanyId(cp.getEpcCompanyId());
//
//        // 表示情報取得処理を非同期で行うスレッド
//        SComEventThread thrd = new SComEventThread(this, reqBO);
//        thrd.start();
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 画面間パラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param message 画面間パラメータ
     */
    public void receiveMessage(ICsMessage message) {
      // IV-V1-2-1 削除開始
//        if (MHH.isDebug()) {
//            MHH.debug("メッセージID:" + message.getMessageId());
//        }
//
//        if (message.getMessageId() == null) {
//            return;
//        }
//
//        if (message.getMessageId().equals(MESSAGE_ID)) {
//            resultBO = (TelContactEPCResBO) message;
//            if (MHH.isDebug()) {
//                MHH.debug("TelContactEPCResBO = " + resultBO);
//            }
//
//            // エラーコードで画面終了するかどうかを判断します。
//            int desType = reqBO.getDesisionType();
//            String errCd = resultBO.getProcessResult();
//            if (resultBO.isProcessResultError()) {
//                if (errCd.equals(ProcessResultConstants.ERROR)) {
//
//                    // CWK2-0170 MA 修正開始
////                    contactResultCBox.setSelectedIndex(1);
//                    if (contactResultCBox.getItemCount() != 0
//                      && desType != AbstractSupportRequestMsgBO.DESISION_TYPE_P_3) {
//                        contactResultCBox.setSelectedIndex(1);
//                    }
//                    // CWK2-0170 MA 修正終了
//
//                    // キャンセルフレームを消します。
//                    if (cancelFrame != null) {
//                        cancelFrame.closeActionPerformed();
//                        cancelFrame = null;
//                    }
//                    return;
//                }
//            }
//
//            if (desType == AbstractSupportRequestMsgBO.DESISION_TYPE_P_1) {
//                // キャンセル済みでない場合は、メッセージ出力処理をします。
//                if (!cancelFlg) {
//                    contactResultCBox.setSelectedIndex(1);
//                    // 発信処理が正常終了する場合
//                    // 連絡結果をセットします。
//                    int idx = 0;
//                    int renrakuKekka = resultBO.getRenrakuKekkaCd();
//                    if (cntResultList != null && cntResultList.size() > 0) {
//                        for (int i = 0; i < cntResultList.size(); i++) {
//                            Map wkMap = (Map) cntResultList.get(i);
//                            String cd = wkMap.get("CD").toString();
//                            if (renrakuKekka == Integer.parseInt(cd)) {
//                                idx = i;
//                            }
//                        }
//                        contactResultCBox.setSelectedIndex(idx);
//                    }
//
//                    // NG要因のコードです。
//                    ngYouinCd = resultBO.getNgYouinCd();
//
//                    // 連絡結果によって分岐します。
//                    if (renrakuKekka == RenrakuKekaConstants.SUCCESS) {
//                        // 接続先電話番号を設定します。
//                        callTelNumber = resultBO.getSetsuzokuTel();
//                        if (MHH.isDebug()) {
//                           MHH.debug(this.getTitle() + ":接続先電話番号 = " + callTelNumber);
//                        }
//                        // ボタンの制御をします。
//                        callBtn.setEnabled(true);
//                        discnctBtn.setEnabled(true);
//                        // CWK2-0081 MA 修正開始
//                        if (checkCount > 0) {
//                            entryBtn.setEnabled(true);
//                        } else {
//                            entryBtn.setEnabled(false);
//                        }
//                        // CWK2-0081 MA 修正終了
//                        closeBtn.setEnabled(true);
//
//                    } else {
//
//                        // ボタンの制御をします。
//                        callBtn.setEnabled(true);
//                        // CWK2-0006 FC2 修正開始
////                        discnctBtn.setEnabled(false);
//                        discnctBtn.setEnabled(true);
//                        // CWK2-0006 FC2 修正終了
//                        // CWK2-0081 MA 修正開始
//                        if (checkCount > 0) {
//                            entryBtn.setEnabled(true);
//                        } else {
//                            entryBtn.setEnabled(false);
//                        }
//                        // CWK2-0081 MA 修正終了
//                        closeBtn.setEnabled(true);
//                    }
//                    // 状況メッセージを表示します。
//                    if (ngYouinCd != null && !ngYouinCd.equals("")) {
//                        messagelabel.setText(getCtiReceiveMessage(Integer.parseInt(ngYouinCd)));
//                    }
//                }
//
//            } else if (desType == AbstractSupportRequestMsgBO.DESISION_TYPE_P_2) {
//                // 切断処理が正常終了する場合
//
//                // 切断の結果コードを取得します。
//                String kekkaCd = resultBO.getKekkaCd();
//                // 成功の場合の処理です。
//                if (kekkaCd != null && kekkaCd.equals(String.valueOf(RenrakuKekaConstants.SUCCESS))) {
//                    // ボタン活性／非活性を設定します。
//                    callBtn.setEnabled(true);
//                    discnctBtn.setEnabled(true);
//                    // CWK2-0081 MA 修正開始
//                    if (checkCount > 0) {
//                        entryBtn.setEnabled(true);
//                    } else {
//                        entryBtn.setEnabled(false);
//                    }
//                    closeBtn.setEnabled(true);
//                    // CWK2-0081 MA 修正終了
//
//                    // 正常の場合、メッセージを表示します。
//                    String dispMessage = MessageHandlerUtil.getMessage(DISCNCT_SUCCESS_MESSAGE, null);
//                    messagelabel.setText(dispMessage);
//                } else {
//                    // ＮＧの場合、エラーメッセージを表示します。
//                    String dispMessage = MessageHandlerUtil.getMessage(DISCNCT_FAILURE_MESSAGE, null);
//                    messagelabel.setText(dispMessage);
//                }
//
//
//            } else if (desType == AbstractSupportRequestMsgBO.DESISION_TYPE_P_3) {
//                // 登録処理が正常終了する場合
//
//                // CWK2-0145 SI4 修正開始
//                List inResultList = resultBO.getTelContactEntryList();
//                TelContactEPCDataBO[] successArray
//                        = (TelContactEPCDataBO[]) inResultList.toArray(new TelContactEPCDataBO[inResultList.size()]);
//                // CWK2-0145 SI4 修正終了
//
//                // 画面データをテーブルに反映します。
//                if (checkBoxList != null && checkBoxList.size() > 0) {
//                    for (int i = 0; i < checkBoxList.size(); i++) {
//                        BaseCheckBox chkBox = (BaseCheckBox) checkBoxList.get(i);
//                        if (chkBox.isSelected()) {
//                            TelContactEPCDataBO tableBo = (TelContactEPCDataBO) conInfoResultList
//                                    .get(i);
//                            // CWK2-0145 SI4 修正開始
////                            // 連絡相手先をセットします。
////                            tableBo.setRenrakuAiteNm(reqBO.getRenrakuAiteNm());
////                            // 連絡内容をセットします。
////                            tableBo.setRenrakuNaiyo(reqBO.getRenrakuNaiyo());
////                            // 連絡者をセットします。
////                            tableBo.setRenrakuSya(reqBO.getJikkouNm());
////                            // 停電原因をセットします。
////                            int teiden  = blackoutResultCBox.getSelectedIndex();
////                            if (teiden > 0 && teidenList != null && teidenList.size() > 0) {
////                                Map wkMap = (Map)teidenList.get(teiden - 1);
////                                tableBo.setTidenGein((String)wkMap.get(TelContactEPCResBO.TIDEN_GEIN));
////                            }
//                            TelContactEPCDataBO insertedData
//                                = searchTelContactEPCDataBO(tableBo, successArray);
//
//                            // 登録が成功された明細データのみ、表示を更新します。
//                            if (insertedData != null) {
//                                // 発行された対応基本ＩＤを設定します。
//                                tableBo.setTaiouId(insertedData.getTaiouId());
//                                // 連絡相手先をセットします。
//                                tableBo.setRenrakuAiteNm(reqBO.getRenrakuAiteNm());
//                                // 連絡内容をセットします。
//                                tableBo.setRenrakuNaiyo(reqBO.getRenrakuNaiyo());
//                                // 連絡者をセットします。
//                                tableBo.setRenrakuSya(reqBO.getJikkouNm());
//                                // 停電原因をセットします。
//                                int teiden  = blackoutResultCBox.getSelectedIndex();
//                                if (teiden > 0 && teidenList != null && teidenList.size() > 0) {
//                                    Map wkMap = (Map)teidenList.get(teiden - 1);
//                                    tableBo.setTidenGein((String)wkMap.get(TelContactEPCResBO.TIDEN_GEIN));
//                                }
//                            }
//
//                            // CWK2-0145 SI4 修正終了
//                        }
//                    }
//                }
//
//                //AWTイベントディスパッチスレッドで非同期的に実行
//                SwingUtilities.invokeLater(new Runnable() {
//                    public void run() {
//                        // テーブルデータを再表示します。
//                        showContactData();
//                    }
//                });
//
//                // ボタンの制御をします。
//                callBtn.setEnabled(true);
//                discnctBtn.setEnabled(true);
//                // CWK2-0081 MA 修正開始
////                entryBtn.setEnabled(false);
//                if (checkCount > 0) {
//                    entryBtn.setEnabled(true);
//                } else {
//                    entryBtn.setEnabled(false);
//                }
//                // CWK2-0081 MA 修正終了
//                closeBtn.setEnabled(true);
//
//                // 接続先番号をクリアします。
//                callTelNumber = null;
//
//                // 正常の場合、メッセージを表示します。
//                String dispMessage = MessageHandlerUtil.getMessage(ENTRY_SUCCESS_MESSAGE, null);
//                messagelabel.setText(dispMessage);
//
//            } else if (desType == AbstractSupportRequestMsgBO.DESISION_TYPE_P_4) {
//                // 初期表示マスタデータ存在しないばあい
//                if (errCd.equals(TelContactEPCResBO.RESULT_NO_MASTER_DATA)) {
//                    endFlg = true;
//                    return;
//                }
//                // Local変数の初期化
//                endFlg = false;
//
//                // 初期表示処理が正常終了する場合
//                if (reqBO.getInitFlg() == 0) {
//                    // ヘッダ情報を表示します。
//                    showBasicData();
//                }
//
//                //ボタンの活性／非活性の制御
//                if (telExistFlg) {
//                    callBtn.setEnabled(true);
//                    // CWK2-0081 MA 修正開始
////                    entryBtn.setEnabled(false);
//                    if (checkCount > 0) {
//                        entryBtn.setEnabled(true);
//                    } else {
//                        entryBtn.setEnabled(false);
//                    }
//                    // CWK2-0081 MA 修正終了
//                }
//            }
//        // キャンセルの場合の処理です。
//        } else if (message.getMessageId().equals(MESSAGE_ID_CANCEL)) {
//            // キャンセル処理の場合です。
//            // 発呼済みでない場合は、メッセージ出力処理をします。
//            if (cancelFrame != null) {
//                // 正常の場合の処理です。
//                if (message.isProcessResultNormal()) {
//                    TelCancelResBO res = (TelCancelResBO)message;
//                    // キャンセルの結果コードを取得します。
//                    String kekkaCd = res.getKekkaCd();
//                    // 成功の場合の処理です。
//                    if (kekkaCd != null && kekkaCd.equals(String.valueOf(RenrakuKekaConstants.SUCCESS))) {
//                        // ボタンの制御をします。
//                        callBtn.setEnabled(true);
//                        // CWK2-0006 FC2 修正開始
////                        discnctBtn.setEnabled(false);
//                        discnctBtn.setEnabled(true);
//                        // CWK2-0006 FC2 修正終了
//                        // CWK2-0081 MA 修正開始
////                        entryBtn.setEnabled(false);
//                        if (checkCount > 0) {
//                            entryBtn.setEnabled(true);
//                        } else {
//                            entryBtn.setEnabled(false);
//                        }
//                        // CWK2-0081 MA 修正終了
//
//                        // 正常の場合、メッセージを表示します。
//                        String dispMessage = MessageHandlerUtil.getMessage(TelCallResBO.CTI_CANCEL_MESSAGE, null);
//                        messagelabel.setText(dispMessage);
//
//                        // キャンセルフラグをtrueにします。
//                        cancelFlg = true;
//
//                        // キャンセルした場合は"不出"を登録します。
//                        ngYouinCd = "3";
//
//                    // 失敗の場合の処理です。
//                    } else {
//                        // ＮＧの場合、エラーメッセージを表示します。
//                        String dispMessage = MessageHandlerUtil.getMessage(CANCEL_FAILURE_MESSAGE, null);
//                        messagelabel.setText(dispMessage);
//                    }
//                } else {
//                    // ＮＧの場合、エラーメッセージを表示します。
//                    String dispMessage = MessageHandlerUtil.getMessage(CANCEL_FAILURE_MESSAGE, null);
//                    messagelabel.setText(dispMessage);
//                }
//            }
//        }
//        // キャンセルフレームを消します。
//        if (cancelFrame != null) {
//            cancelFrame.closeActionPerformed();
//            cancelFrame = null;
//        }
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 登録された結果の電話連絡（電力会社）の詳細データの配列に、<br/>
     *            第１引数のデータ（ビルデータ詳細 BO ）が含まれるかを判断します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] もし、見つからなかった場合、 null が戻されます。</p>
     * <p>[履 歴] CWK2-0145 SI4 対応により追加。</p>
     * @param tableBo ビルデータ詳細 BO
     * @param successArray 登録が成功したビルデータ詳細 BO の配列
     * @return 第１引数と同じ、登録が成功したビルデータ詳細 BO
     */
    private TelContactEPCDataBO searchTelContactEPCDataBO(
            TelContactEPCDataBO tableBo,
            TelContactEPCDataBO[] successArray) {
      // IV-V1-2-1 削除開始
//        long keihoId = tableBo.getKeihoId();
//        String billId = tableBo.getBillId();
//
//        TelContactEPCDataBO successBo = null;
//        for (int i = 0;  successBo == null && i < successArray.length; i++) {
//            // 警報ＩＤとビルＩＤが同じ場合
//            if (successArray[i].getKeihoId() == keihoId
//                    && successArray[i].getBillId().equals(billId)) {
//                successBo = successArray[i];
//            }
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return successBo;
      return null;
    }

    /**
     * <p>[概要]CTIからの応答メッセージを設定します。</p>
     * <p>[詳細]特にありません。</p>
     * <p>[備考]特にありません。</p>
     * @param iCtiReceiveCode CTIからの応答コード
     * @return 応答コードに対応したメッセージ文字列
     */
    public String getCtiReceiveMessage(int iCtiReceiveCode) {
      // IV-V1-2-1 削除開始
//        // メッセージを格納します。
//        String strCtiReceiveMessage = "";
//
//        // 応答コードからメッセージを設定します。
//        if (iCtiReceiveCode == TelCallResBO.CTI_SUCCESS_CODE) {
//            strCtiReceiveMessage = MessageHandlerUtil.getMessage(TelCallResBO.CTI_SUCCESS_MESSAGE, null);
//        } else if (iCtiReceiveCode == TelCallResBO.CTI_TALK_CODE) {
//            strCtiReceiveMessage = MessageHandlerUtil.getMessage(TelCallResBO.CTI_TALK_MESSAGE, null);
//        } else if (iCtiReceiveCode == TelCallResBO.CTI_NOTELNUMBER_CODE) {
//            strCtiReceiveMessage = MessageHandlerUtil.getMessage(TelCallResBO.CTI_NOTELNUMBER_MESSAGE, null);
//        } else if (iCtiReceiveCode == TelCallResBO.CTI_CALLTIMEOUT_CODE) {
//            strCtiReceiveMessage = MessageHandlerUtil.getMessage(TelCallResBO.CTI_CALLTIMEOUT_MESSAGE, null);
//        } else if (iCtiReceiveCode == TelCallResBO.CTI_CALLERRER_CODE) {
//            strCtiReceiveMessage = MessageHandlerUtil.getMessage(TelCallResBO.CTI_CALLERRER_MESSAGE, null);
//        } else if (iCtiReceiveCode == TelCallResBO.CTI_ORIGINCALLBUSSY_CODE) {
//            strCtiReceiveMessage = MessageHandlerUtil.getMessage(TelCallResBO.CTI_ORIGINCALLBUSSY_MESSAGE, null);
//        } else if (iCtiReceiveCode == TelCallResBO.CTI_ORIGINCALLTIMEOUT_CODE) {
//            strCtiReceiveMessage = MessageHandlerUtil.getMessage(TelCallResBO.CTI_ORIGINCALLTIMEOUT_MESSAGE, null);
//        } else if (iCtiReceiveCode == TelCallResBO.CTI_CANCEL_CODE) {
//            strCtiReceiveMessage = MessageHandlerUtil.getMessage(TelCallResBO.CTI_CANCEL_MESSAGE, null);
//        } else if (iCtiReceiveCode == TelCallResBO.CTI_BADPARMETER_CODE) {
//            strCtiReceiveMessage = MessageHandlerUtil.getMessage(TelCallResBO.CTI_BADPARMETER_MESSAGE, null);
//        } else if (iCtiReceiveCode == TelCallResBO.CTI_DISPOSENG_CODE) {
//            strCtiReceiveMessage = MessageHandlerUtil.getMessage(TelCallResBO.CTI_DISPOSENG_MESSAGE, null);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return strCtiReceiveMessage;
      return null;
    }

    /**
     * <p>[概 要] 連絡情報の設定を行います。</p>
     * <p>[詳 細] 詳細情報の設定まで行ってください。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void showContactData() {
      // IV-V1-2-1 削除開始
//        // テーブル情報をセットします。
//        table.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());
//        table.removeAllData();
//        checkBoxList.clear();
//
//        // 対応履歴（リスト）を取得します。
//        if (conInfoResultList != null && conInfoResultList.size() > 0) {
//            if (MHH.isDebug()) {
//                MHH.debug("conInfoResultList = " + conInfoResultList.size());
//            }
//            for (int i = 0; i < conInfoResultList.size(); i++) {
//                table.addTableRowGroup(getGroupRows(
//                        (TelContactEPCDataBO) conInfoResultList.get(i), i));
//            }
//            // 線を引くため、空の行を作成します。
//            // カラム数を指定して、行のインスタンスを作成
//            BaseTableRow tablerow = new BaseTableRow(TABLE_COLUMN_SIZE);
//            BaseTableRowGroup columnData = new BaseTableRowGroup(
//                    TABLE_COLUMN_SIZE, 1);
//            tablerow.setHeight(2);
//            for (int j = 0; j < TABLE_COLUMN_SIZE; j++) {
//                //セルスタイルを作成し以下設定する。
//                BaseCellStyle cellStyle = new BaseCellStyle();
//                int cellBorderSide = 0;
//                if (j != 16) {
//                    cellBorderSide = cellBorderSide
//                            | JCTableEnum.BORDERSIDE_RIGHT;
//                }
//                if (j == 0) {
//                    cellBorderSide = cellBorderSide
//                            | JCTableEnum.BORDERSIDE_LEFT;
//                }
//                cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_BOTTOM;
//                cellStyle.setCellBorderSides(cellBorderSide);
//
//                //チェックボックス列以外、セルの編集不可に設定。
//                if (j == 0) {
//                    cellStyle.setEditable(true);
//                } else {
//                    cellStyle.setEditable(false);
//                }
//                cellStyle.setCellBorder(new JCCellBorder(
//                        JCTableEnum.BORDER_PLAIN));
//                //背景色
//                cellStyle.setEditable(false);
//                cellStyle.setBackground(Color.WHITE);
//                //前景色(文字色)を黒に設定
//                cellStyle.setForeground(Color.BLACK);
//                //スタイルをセット
//                tablerow.setCellStyleAt(cellStyle, j);
//            }
//            columnData.addTableRow(tablerow);
//            table.addTableRowGroup(columnData);
//        }
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概要]表示情報をテーブルデータに加工します。</p>
     * <p>[詳細]特にありません。</p>
     * <p>[備考]特にありません。</p>
     * @param dataBO 連絡詳細データ
     * @param idx スタイルタイプ
     * @return 詳細データ行。
     */
    private BaseTableRowGroup getGroupRows(TelContactEPCDataBO dataBO, int idx) {
      // IV-V1-2-1 削除開始
//        // 行のサイズを設定します。
//        rowGroupSize = ROW_GROUP_SIZE;
//        // 詳細行を生成します。
//        BaseTableRowGroup columnData = new BaseTableRowGroup(TABLE_COLUMN_SIZE,
//                rowGroupSize, INCREMENT_GAP);
//        BaseTableRow tablerow = new BaseTableRow(TABLE_COLUMN_SIZE);
//        // 高さを設定します。
//        tablerow.setHeight(ROW_HEIGHT);
//
//        // 選択チェックボックス
//        //チェックボックスを作成
//        final BaseCheckBox checkBox = new BaseCheckBox();
//        ActionDispatcher eventDispatcher = new ActionDispatcher(checkBox);
//        checkBoxList.add(checkBox);
//
//        // チェックボックスを非選択状態に設定
//        checkBox.setSelected(false);
//        // チェックボックスを透明化に設定
//        checkBox.setOpaque(false);
//
//        // サイズを設定
//        checkBox.setSize(20, 15);
//
//        // CWK2-0081 MA 追加開始
//        // チェックボックスにアクションを追加
//        checkBox.addActionListener(new ActionListener() {
//            public void actionPerformed(ActionEvent e) {
//                if (checkBox.isSelected()) {
//                    // 選択の場合
//                    checkCount++;
//                } else {
//                    // 選択の場合
//                    checkCount--;
//                }
//                if (checkCount > 0) {
//                    entryBtn.setEnabled(true);
//                } else {
//                    entryBtn.setEnabled(false);
//                }
//            }
//        });
//
//        // チェックボックスをアイテムに設置
//        tablerow.setValueAt(checkBox, 0);
//
//        // ビル名称
//        tablerow.setValueAt(SComFomatter.n2FullDisp(dataBO.getBillNm()), 1);
//
//        // 連絡者
//        tablerow.setValueAt(dataBO.getRenrakuSya(), 2);
//
//        // 連絡相手先
//        tablerow.setValueAt(dataBO.getRenrakuAiteNm(), 3);
//
//        // 停電原因
//        tablerow.setValueAt(dataBO.getTidenGein(), 4);
//
//        String[] naiyo = null;
//        // CWK2-0221 SI4 修正開始
////        naiyo = StringSplitter.split(dataBO.getRenrakuNaiyo(), 40, System.getProperty("line.separator"));
//        String renrakuNaiyo = dataBO.getRenrakuNaiyo();
//        if (renrakuNaiyo != null) {
//            String[] temp = renrakuNaiyo.split("\n", -1);
//            List naiyoList = new ArrayList();
//            for (int loop1 = 0; loop1 < temp.length; loop1++) {
//                String[] temp2 = StringSplitter.split(temp[loop1], 40);
//                for (int loop2 = 0; loop2 < temp2.length; loop2++) {
//                    naiyoList.add(temp2[loop2]);
//                }
//            }
//            naiyo = (String[]) naiyoList.toArray(new String[0]);
//        } else {
//            naiyo = new String[0];
//        }
//        // CWK2-0221 SI4 修正終了
//        // 連絡内容を４０文字で詳細行グループの行数を取得します。
//        if (naiyo.length > rowGroupSize) {
//            rowGroupSize = naiyo.length;
//        } else {
//            rowGroupSize = ROW_GROUP_SIZE;
//        }
//
//        if (naiyo != null && naiyo.length > 0) {
//            // 連絡内容
//            tablerow.setValueAt(naiyo[0], 5);
//        } else {
//            // 連絡内容
//            tablerow.setValueAt("", 5);
//        }
//
//
//        if (rowGroupSize > ROW_GROUP_SIZE) {
//            // 全詳細行非表示ボタンを生成
//            //全詳細行非表示ボタンを生成
//            BaseButton buttonAllHidden = new BaseButton("▼");
//            buttonAllHidden.setBorder(BorderFactory.createEmptyBorder());
//            buttonAllHidden.setOpaque(false);
//            // 全詳細行非表示ボタンのアクションを追加
//            // ボタンのアクションを追加
//            buttonAllHidden
//                    .addActionListener(new SComTableRowGroupActionListener(
//                            columnData, buttonAllHidden, ROW_GROUP_SIZE, table, 6, false));
//
//            // 全詳細行非表示ボタンのサイズを設定
//            buttonAllHidden.setSize(48, 20);
//
//            // パネルをアイテムに設置
//            tablerow.setValueAt(buttonAllHidden, 6);
//        }
//
//        for (int n = 0; n < TABLE_COLUMN_SIZE; n++) {
//            //セルスタイルを作成し以下設定する。
//            BaseCellStyle cellStyle = new BaseCellStyle();
//
//            //カラムのボーダー設定変数
//            int cellBorderSide = 0;
//            if (n == 5) {
//                cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_LEFT;
//            } else if (n == 6) {
//                cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_RIGHT;
//            } else {
//                cellBorderSide =
//                    cellBorderSide | JCTableEnum.BORDERSIDE_LEFT
//                                   | JCTableEnum.BORDERSIDE_RIGHT;
//            }
//
//            if (idx != 0) {
//                cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_TOP;
//            }
//            cellStyle.setCellBorderSides(cellBorderSide);
//
//            //チェックボックス以外の場合はセルの編集を不可にする
//            cellStyle.setEditable(false);
//
//            //垂直位置を中央に設定
//            cellStyle.setVerticalAlignment(BaseLabel.CENTER);
//
//            //水平位置の指定
//            if (n == 0) {
//                cellStyle.setHorizontalAlignment(BaseLabel.CENTER);
//            } else {
//                cellStyle.setHorizontalAlignment(BaseLabel.LEFT);
//            }
//            tablerow.setCellStyleAt(cellStyle, n);
//        }
//        columnData.addTableRow(tablerow);
//
//        if (rowGroupSize > ROW_GROUP_SIZE) {
//            for (int i = 1; i < rowGroupSize; i++) {
//                tablerow = new BaseTableRow(TABLE_COLUMN_SIZE);
//                // 高さを設定します。
//                tablerow.setHeight(ROW_HEIGHT);
//                for (int n = 0; n < TABLE_COLUMN_SIZE; n++) {
//                    // 内容を設定します。
//                    if (n == 5) {
//                        tablerow.setValueAt(naiyo[i], n);
//                    } else {
//                        tablerow.setValueAt("", n);
//                    }
//                    //セルスタイルを作成し以下設定する。
//                    BaseCellStyle cellStyle = new BaseCellStyle();
//
//                    //カラムのボーダー設定変数
//                    int cellBorderSide = 0;
//
//                    if (n == 5) {
//                        cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_LEFT;
//                    } else if (n == 6) {
//                        cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_RIGHT;
//                    } else {
//                        cellBorderSide =
//                            cellBorderSide | JCTableEnum.BORDERSIDE_LEFT
//                                           | JCTableEnum.BORDERSIDE_RIGHT;
//                    }
//
//                    cellStyle.setCellBorderSides(cellBorderSide);
//
//                    //チェックボックス以外の場合はセルの編集を不可にする
//                    cellStyle.setEditable(false);
//
//                    //垂直位置を中央に設定
//                    cellStyle.setVerticalAlignment(BaseLabel.CENTER);
//
//                    //水平位置の指定
//                    if (n == 0) {
//                        cellStyle.setHorizontalAlignment(BaseLabel.CENTER);
//                    } else {
//                        cellStyle.setHorizontalAlignment(BaseLabel.LEFT);
//                    }
//                    tablerow.setCellStyleAt(cellStyle, n);
//                }
//                if (i > 0) {
//                    // チェックボックスをアイテムに設置
//                    tablerow.setValueAt(eventDispatcher, 0);
//                    tablerow.setHidden(true);
//                }
//                columnData.addTableRow(tablerow);
//            }
//        }
//        for (int j = 0; j < chkboxResv.size(); j++) {
//            TelContactEPCDataBO resvInfo = (TelContactEPCDataBO) chkboxResv.get(j);
//            if (dataBO.getTaiouId() == resvInfo.getTaiouId()
//             && dataBO.getKeihoId() == resvInfo.getKeihoId()
//             && dataBO.getBillId() != null
//             && dataBO.getBillId().equals(resvInfo.getBillId())) {
//                checkBox.setSelected(true);
//            }
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return columnData;
      return null;
    }

    /**
     * <p>[概 要] 連絡先ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡先ラベル
     */
    private BaseLabel getLabel1() {
      // IV-V1-2-1 削除開始
//        if (label1 == null) {
//            label1 = new BaseLabel();
//            label1.setBounds(10, 5, 50, 25);
//            label1.setText("連絡先 :");
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return label1;
      return null;
    }

    /**
     * <p>[概 要] 連絡先会社名テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡先会社名テキストフィールド
     */
    private BaseTextField getcontactSCompany() {
      // IV-V1-2-1 削除開始
//        if (contactSCompany == null) {
//
//            contactSCompany = new BaseTextField();
//            // 文字数制限
//            contactSCompany.setBounds(10, 30, 250, 25);
//            contactSCompany.setEditable(true);
//            contactSCompany.setLimitLen(40, false);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return contactSCompany;
      return null;
    }

    /**
     * <p>[概 要] 連絡先部署名称テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡先部署名称テキストフィールド
     */
    private BaseTextField getcontactSPost() {
      // IV-V1-2-1 削除開始
//        if (contactSPost == null) {
//
//            contactSPost = new BaseTextField();
//            // 文字数制限
//            contactSPost.setBounds(10, 60, 370, 25);
//            contactSPost.setEditable(true);
//            contactSPost.setLimitLen(60, false);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return contactSPost;
      return null;
    }

    /**
     * <p>[概 要] 連絡先担当者名称テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡先担当者名称テキストフィールド
     */
    private BaseTextField getcontactSName() {
      // IV-V1-2-1 削除開始
//        if (contactSName == null) {
//
//            contactSName = new BaseTextField();
//            // 文字数制限
//            contactSName.setBounds(10, 90, 190, 25);
//            contactSName.setEditable(true);
//            contactSName.setLimitLen(30, false);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return contactSName;
      return null;
    }

    /**
     * <p>[概 要] 連絡元ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡元ラベル
     */
    private BaseLabel getLabel2() {
      // IV-V1-2-1 削除開始
//        if (label2 == null) {
//            label2 = new BaseLabel();
//            label2.setBounds(405, 5, 50, 25);
//            label2.setText("連絡元 :");
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return label2;
      return null;
    }

    /**
     * <p>[概 要] 連絡元会社名称テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡元会社名称テキストフィールド
     */
    private BaseTextField getContactMCompany() {
      // IV-V1-2-1 削除開始
//        if (contactMCompany == null) {
//
//            contactMCompany = new BaseTextField();
//            // 文字数制限
//            contactMCompany.setBounds(405, 30, 250, 25);
//            contactMCompany.setEditable(true);
//            contactMCompany.setLimitLen(40, false);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return contactMCompany;
      return null;
    }

    /**
     * <p>[概 要] 連絡元部署名称テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡元部署名称テキストフィールド
     */
    private BaseTextField getContactMPost() {
      // IV-V1-2-1 削除開始
//        if (contactMPost == null) {
//
//            contactMPost = new BaseTextField();
//            // 文字数制限
//            contactMPost.setBounds(405, 60, 370, 25);
//            contactMPost.setEditable(true);
//            contactMPost.setLimitLen(60, false);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return contactMPost;
      return null;
    }

    /**
     * <p>[概 要] 連絡元担当者名称テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡元担当者名称テキストフィールド
     */
    private BaseTextField getContactMName() {
      // IV-V1-2-1 削除開始
//        if (contactMName == null) {
//
//            contactMName = new BaseTextField();
//            // 文字数制限
//            contactMName.setBounds(405, 90, 190, 25);
//            contactMName.setEditable(true);
//            contactMName.setLimitLen(30, false);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return contactMName;
      return null;
    }

    /**
     * <p>[概 要] 電話番号（会社昼間）ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 電話番号（会社昼間）ラベル
     */
    private BaseLabel getDayLabel() {
      // IV-V1-2-1 削除開始
//        if (dayTelNumText == null) {
//            dayTelNumText = new BaseLabel();
//            dayTelNumText.setBounds(190, 120, 110, 25);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return dayTelNumText;
      return null;
    }

    /**
     * <p>[概 要] 電話番号（会社夜間）ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 電話番号（会社夜間）ラベル
     */
    private BaseLabel getNightLabel() {
      // IV-V1-2-1 削除開始
//        if (nightTelNumText == null) {
//            nightTelNumText = new BaseLabel();
//            // CWK2-0005 PT2 修正開始
////            nightTelNumText.setBounds(440, 120, 110, 25);
//            nightTelNumText.setBounds(500, 120, 110, 25);
//            // CWK2-0005 PT2 修正終了
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return nightTelNumText;
      return null;
    }

    /**
     * <p>[概 要] 電話番号（携帯）ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 電話番号（携帯）ラベル
     */
    private BaseLabel getMotelPhoneLabel() {
      // IV-V1-2-1 削除開始
//        if (mobileTelNumText == null) {
//            mobileTelNumText = new BaseLabel();
//            mobileTelNumText.setBounds(190, 150, 110, 25);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return mobileTelNumText;
      return null;
    }

    /**
     * <p>[概 要] 電話番号（自宅）ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 電話番号（自宅）ラベル
     */
    private BaseLabel getHomeTelLabel() {
      // IV-V1-2-1 削除開始
//        if (homeTelNumText == null) {
//            homeTelNumText = new BaseLabel();
//            // CWK2-0005 PT2 修正開始
////            homeTelNumText.setBounds(440, 150, 110, 25);
//            homeTelNumText.setBounds(500, 150, 110, 25);
//            // CWK2-0005 PT2 修正終了
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return homeTelNumText;
      return null;
    }

    /**
     * <p>[概 要] 連絡結果ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡結果ラベル
     */
    private BaseLabel getLabel4() {
      // IV-V1-2-1 削除開始
//        if (label4 == null) {
//            label4 = new BaseLabel();
//            label4.setBounds(10, 480, 70, 25);
//            label4.setText("連絡結果 :");
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return label4;
      return null;
    }

    /**
     * <p>[概 要] 停電原因ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電原因ラベル
     */
    private BaseLabel getLabel5() {
      // IV-V1-2-1 削除開始
//        if (label5 == null) {
//            label5 = new BaseLabel();
//            label5.setBounds(170, 480, 85, 25);
//            label5.setText("停電原因 :");
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return label5;
      return null;
    }

    /**
     * <p>[概 要] 連絡内容ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡内容ラベル
     */
    private BaseLabel getLabel6() {
      // IV-V1-2-1 削除開始
//        if (label6 == null) {
//            label6 = new BaseLabel();
//            label6.setBounds(10, 510, 70, 25);
//            label6.setText("連絡内容 :");
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return label6;
      return null;
    }

    /**
     * <p>[概 要] ラジオボタン連絡番号1を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡先番号（昼）ラジオボタン
     */
    private BaseRadioButton getContactNumber1RBtn() {
      // IV-V1-2-1 削除開始
//        if (contactNumber1RBtn == null) {
//            contactNumber1RBtn = new BaseRadioButton();
//            contactNumber1RBtn.setText("電話番号（会社昼間） :");
//            contactNumber1RBtn.setBounds(10, 120, 180, 25);
//
//            groupNumber.add(contactNumber1RBtn);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return contactNumber1RBtn;
      return null;
    }

    /**
     * <p>[概 要] ラジオボタン連絡番号2を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡先番号（夜）ラジオボタン
     */
    private BaseRadioButton getContactNumber2RBtn() {
      // IV-V1-2-1 削除開始
//        if (contactNumber2RBtn == null) {
//            contactNumber2RBtn = new BaseRadioButton();
//            contactNumber2RBtn.setText("電話番号（会社夜間） :");
//
//            contactNumber2RBtn.setBounds(320, 120, 180, 25);
//            groupNumber.add(contactNumber2RBtn);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return contactNumber2RBtn;
      return null;
    }

    /**
     * <p>[概 要] ラジオボタン連絡番号3を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 携帯電話番号ラジオボタン
     */
    private BaseRadioButton getContactNumber3RBtn() {
      // IV-V1-2-1 削除開始
//        if (contactNumber3RBtn == null) {
//            contactNumber3RBtn = new BaseRadioButton();
//            contactNumber3RBtn.setText("電話番号（携帯）     :");
//            contactNumber3RBtn.setBounds(10, 150, 180, 25);
//            groupNumber.add(contactNumber3RBtn);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return contactNumber3RBtn;
      return null;
    }

    /**
     * <p>[概 要] ラジオボタン連絡番号4を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 自宅電話番号ラジオボタン
     */
    private BaseRadioButton getContactNumber4RBtn() {
      // IV-V1-2-1 削除開始
//        if (contactNumber4RBtn == null) {
//            contactNumber4RBtn = new BaseRadioButton();
//            contactNumber4RBtn.setText("電話番号（自宅）     :");
//            contactNumber4RBtn.setBounds(320, 150, 180, 25);
//            groupNumber.add(contactNumber4RBtn);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return contactNumber4RBtn;
      return null;
    }

    /**
     * <p>[概 要] 連絡結果コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡結果コンボボックス
     */
    protected BaseComboBox getContactResultCBox() {
      // IV-V1-2-1 削除開始
//        if (contactResultCBox == null) {
//            contactResultCBox = new BaseComboBox();
//            contactResultCBox.setBounds(85, 480, 65, 25);
//            // CWK2-0081 MA 追加開始
//            contactResultCBox.addItemListener(new ItemListener() {
//                public void itemStateChanged(ItemEvent e) {
//                    if (e.getStateChange() == ItemEvent.SELECTED) {
//                        contactResultCBoxChangeActionPerformed();
//                    }
//                }
//            });
//            // CWK2-0081 MA 追加終了
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return contactResultCBox;
      return null;
    }

    /**
     * <p>[概 要] コンボボックス選択値が変更された場合、呼ばれます。</p>
     * <p>[詳 細] 発信処理後に連絡結果を変更した場合は、正常(空)を設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * CWK2-0081 MAにより追加
     */
    protected void contactResultCBoxChangeActionPerformed() {
      // IV-V1-2-1 削除行
      // ngYouinCd = String.valueOf(RenrakuKekaConstants.SUCCESS);
    }

    /**
     * <p>[概 要] 停電原因コンボボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電原因コンボボックス
     */
    protected BaseComboBox getBlackoutResultCBox() {
      // IV-V1-2-1 削除開始
//      if (blackoutResultCBox == null) {
//            blackoutResultCBox = new BaseComboBox();
//            // CWII-1596 SI 修正行
//            //blackoutResultCBox.setBounds(240, 480, 148, 25);
//            blackoutResultCBox.setBounds(240, 480, 168, 25);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return blackoutResultCBox;
      return null;
    }

    /**
     * <p>[概 要] 連絡内容テキストエリアを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡内容テキストエリア
     */
    private BaseTextArea getTextAreaContent() {
      // IV-V1-2-1 削除開始
//        if (textAreaContent == null) {
//            textAreaContent = new BaseTextArea();
//            textAreaContent.setLimitLen(200);
//            textAreaContent.setBounds(85, 510, 380, 55);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return textAreaContent;
      return null;
    }

    /**
     * <p>[概 要] メッセージラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メッセージラベル
     */
    private BaseLabel getmessagelabel() {
      // IV-V1-2-1 削除開始
//        if (messagelabel == null) {
//            messagelabel = new BaseLabel();
//            messagelabel.setBounds(10, 570, 390, 25);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return messagelabel;
      return null;
    }

    /**
     * <p>[概 要] 閉じるボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseButton 閉じるボタン
     */
    private BaseButton getCloseBtn() {
      // IV-V1-2-1 削除開始
//        if (closeBtn == null) {
//            closeBtn = new BaseButton("閉じる");
//            closeBtn.setLocation(680, 600);
//            // アクションリスナーに規定アダプターを追加します。
//            closeBtn.addActionListener(new CloseButtonActionAdapter(this));
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return closeBtn;
      return null;
    }

    /**
     * <p>[概 要] 発信ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseButton 発信ボタン
     */
    private BaseButton getCallBtn() {
      // IV-V1-2-1 削除開始
//        if (callBtn == null) {
//            callBtn = new BaseButton("発 信");
//            callBtn.setLocation(10, 600);
//            callBtn.addActionListener(new ActionListener() {
//                public void actionPerformed(ActionEvent e) {
//                    callBtnActnPerformed();
//                }
//            });
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return callBtn;
      return null;
    }

    /**
     * <p>[概 要] 発信ボタン押下時の処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void callBtnActnPerformed() {
      // IV-V1-2-1 削除開始
//        if (!contactNumber1RBtn.isSelected()
//                && !contactNumber2RBtn.isSelected()
//                && !contactNumber3RBtn.isSelected()
//                && !contactNumber4RBtn.isSelected()) {
//
//            //確認メッセージを表示します。
//            SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
//            dialog = BaseDialog.createDialog(this, this.getTitle(), sdf
//                    .format(new Date()), DialogConstants.BUTTON_KIND_OK,
//                    DialogConstants.MESSAGE_KIND_ERROR, INDISP_WARNING_DIALOG,
//                    new String[] {"連絡番号"});
//
//            // ダイアログを表示します。
//            dialog.showDialog();
//            return;
//        }
//
//        // 電文ＩＤをセット
//        reqBO.setMessageId(MESSAGE_ID);
//
//        // 処理区分をセット
//        reqBO.setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_1);
//
//        // 東西ＯＰＣ識別ＣＤをセット
//        reqBO.setOpcSbtCd(opcSbtCd);
//        // 送信元機能名をセット
//        reqBO.setSenderFunctionName(FUNCTION_NAME);
//
//        // 送信機能IDをセット
//        reqBO.setSenderFunctionId(FUNCTION_ID);
//
//        // 連絡元電話番号(内線番号)を設定します。
//        // 内線番号を取得します。
//        String extensionNum = getExtensionNum();
//        if (extensionNum == null || extensionNum.equals("")) {
//            // 電話発信処理を行いません。
//            return;
//        } else {
//            reqBO.setMyTelNumber(extensionNum);
//        }
//
//        // 連絡先電話番号を設定します。
//        if (contactNumber1RBtn.isSelected()) {
//            callTelNumber = dayTelNumText.getText();
//        } else if (contactNumber2RBtn.isSelected()) {
//            callTelNumber = nightTelNumText.getText();
//        } else if (contactNumber3RBtn.isSelected()) {
//            callTelNumber = mobileTelNumText.getText();
//        } else if (contactNumber4RBtn.isSelected()) {
//            callTelNumber = homeTelNumText.getText();
//        }
//        reqBO.setTelNumber(callTelNumber);
//
//        // 初期処理フラグ
//        reqBO.setInitFlg(1);
//
//        // 連絡日時をクリアします。
//        renrakuDt = null;
//
//        // サーバ処理実行します。
//        // 電話用のイベントスレッドを起動します。
//        TelCallEventThread thrd = new TelCallEventThread(this, reqBO);
//        thrd.start();
//
//        // キャンセルダイアログを表示します。
//        cancelFrame = new TelCancelCL();
//        cancelFrame.receiveParameter(this, reqBO);
//        cancelFrame.setVisible(true);
//
//        // キャンセルフラグをfalseにします。
//        cancelFlg = false;
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 切断ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseButton 切断ボタン
     */
    private BaseButton getDiscnctBtn() {
      // IV-V1-2-1 削除開始
//        if (discnctBtn == null) {
//            discnctBtn = new BaseButton("切 断");
//            discnctBtn.setLocation(126, 600);
//            discnctBtn.addActionListener(new ActionListener() {
//                public void actionPerformed(ActionEvent e) {
//                    discnctBtnActnPerformed();
//                }
//            });
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return discnctBtn;
      return null;
    }

    /**
     * <p>[概 要] 切断ボタン押下時の処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void discnctBtnActnPerformed() {
      // IV-V1-2-1 削除開始
//        // 発信されてない場合は処理を行いません。
//        if (ngYouinCd == null) {
//            return;
//        }
//
//        //状況表示ラベル
//        messagelabel.setText("");
//
//        // 電文ＩＤをセット
//        reqBO.setMessageId(MESSAGE_ID);
//
//        // 処理区分をセット
//        reqBO.setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_2);
//
//        // 東西ＯＰＣ識別ＣＤをセット
//        reqBO.setOpcSbtCd(opcSbtCd);
//
//        // 送信元機能名をセット
//        reqBO.setSenderFunctionName(FUNCTION_NAME);
//
//        // 送信機能IDをセット
//        reqBO.setSenderFunctionId(FUNCTION_ID);
//
//        // 初期処理フラグ
//        reqBO.setInitFlg(1);
//
//        // 連絡元電話番号(内線番号)を設定します。
//        // 内線番号を取得します。
//        String extensionNum = getExtensionNum();
//        if (extensionNum == null || extensionNum.equals("")) {
//            // 電話切断処理を行いません。
//            return;
//        } else {
//            reqBO.setMyTelNumber(extensionNum);
//        }
//
//        // 表示情報取得処理を非同期で行うスレッド
//        SComEventThread thrd = new SComEventThread(this, reqBO);
//        thrd.start();
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 登録ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseButton 登録ボタン
     */
    private BaseButton getEntryBtn() {
      // IV-V1-2-1 削除開始
//        if (entryBtn == null) {
//            entryBtn = new BaseButton("登 録");
//            entryBtn.setLocation(242, 600);
//            entryBtn.addActionListener(new ActionListener() {
//                public void actionPerformed(ActionEvent e) {
//                    // 激甚フラグチェック
//                    if (isGekijin(opcSbtCd)) {
//                        return;
//                    }
//                    entryBtnActnPerformed();
//                }
//            });
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return entryBtn;
      return null;
    }

    /**
     * <p>[概 要] 登録ボタン押下時の処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void entryBtnActnPerformed() {
      // IV-V1-2-1 削除開始
//        //入力チェック
//        entryErrMsg = "";
//
//        // 入力チェックをします。
//        if ("".equals(StringUtil.rtrim(contactMName.getText()))) {
//            entryErrMsg = entryErrMsg
//                    + MessageHandlerUtil.getMessage(INDISP_WARNING_DIALOG,
//                            new String[] {"連絡者名"}) + ClientUtil.LINE_SEPARATOR;
//        }
//
//        if ("".equals(StringUtil.rtrim(textAreaContent.getText()))) {
//            entryErrMsg = entryErrMsg
//                    + MessageHandlerUtil.getMessage(INDISP_WARNING_DIALOG,
//                            new String[] {"連絡内容"}) + ClientUtil.LINE_SEPARATOR;
//        }
//
//        // チェックボックスの選択があるか
//        boolean isChecked = false;
//        if (checkBoxList != null && checkBoxList.size() > 0) {
//            for (int i = 0; i < checkBoxList.size(); i++) {
//                BaseCheckBox chkBox = (BaseCheckBox) checkBoxList.get(i);
//                if (chkBox.isSelected()) {
//                    isChecked = true;
//                    break;
//                }
//            }
//        }
//
//        // チェックボックスが選択されていない
//        if (!isChecked) {
//            entryErrMsg = entryErrMsg
//                    + MessageHandlerUtil.getMessage(CHECKBOX_WARNING_DIALOG,
//                            new String[] {"チェックボックス"}) + ClientUtil.LINE_SEPARATOR;
//        }
//
//        if (entryErrMsg != null && !"".equals(StringUtil.rtrim(entryErrMsg))) {
//            SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
//            dialog = BaseDialog.createDialog(this, this.getTitle(), sdf
//                    .format(new Date()), DialogConstants.BUTTON_KIND_OK,
//                    DialogConstants.MESSAGE_KIND_WARNING,
//                    INDISP_WARNING_DIALOG, entryErrMsg);
//
//            // ダイアログを表示します。
//            dialog.showDialog();
//            return;
//        } else {
//
//            // 画面データをBOにセットします。
//            ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();
//
//            // 画面内の情報を格納します。
//            // 連絡先会社名称を設定します。
//            reqBO.setRenrakuCompNm(contactSCompany.getText());
//            // 連絡先部署名称を設定します。
//            reqBO.setRenrakuBumnNm(contactSPost.getText());
//            // 連絡先担当者名称を設定します。
//            reqBO.setRenrakuAiteNm(contactSName.getText());
//
//            // 対応元会社名称を設定します。
//            reqBO.setTaiouCompNm(clientInfo.getCompanyNm());
//            // 対応元部署名称を設定します。
//            reqBO.setTaiouBumnNm(clientInfo.getBusyoNm());
//            // 対応元担当者名称を設定します。
//            if (clientInfo.getPersonalUserName() != null) {
//                reqBO.setTaioumotoNm(clientInfo.getPersonalUserName());
//            } else {
//                reqBO.setTaioumotoNm(clientInfo.getUserName());
//            }
//
//            // 実行者会社名称を設定します。
//            reqBO.setJikkouCompNm(contactMCompany.getText());
//            // 実行者部署名称を設定します。
//            reqBO.setJikkouBumnNm(contactMPost.getText());
//            // 実行者名称を設定します。
//            if (contactMName.getText() != null && !"".equals(StringUtil.rtrim(contactMName.getText()))) {
//                reqBO.setJikkouNm(contactMName.getText());
//            } else {
//                if (clientInfo.getPersonalUserName() != null) {
//                    reqBO.setJikkouNm(clientInfo.getPersonalUserName());
//                } else {
//                    reqBO.setJikkouNm(clientInfo.getUserName());
//                }
//            }
//            // 連絡内容を設定します。
//            reqBO.setRenrakuNaiyo(textAreaContent.getText());
//
//            String code1 = contactResultCBox.getSelectedCode();
//            reqBO.setRenrakuKekaCd(Integer.parseInt(code1));
//
//            // 停電原因コンボボックス
//            if (blackoutResultCBox.getSelectedIndex() > 0) {
//                String code = blackoutResultCBox.getSelectedCode();
//                reqBO.setTidenGeinCd(Integer.parseInt(code));
//            }
//
//            // NG要因を設定します。
//            reqBO.setNgYouinCd(ngYouinCd);
//
//            // 連絡日時をセット
//            reqBO.setRenrakuDt(renrakuDt);
//
//            // 電文ＩＤをセット
//            reqBO.setMessageId(MESSAGE_ID);
//
//            // 処理区分をセット
//            reqBO.setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_3);
//
//            // 東西ＯＰＣ識別ＣＤをセット
//            reqBO.setOpcSbtCd(opcSbtCd);
//            // 送信元機能名をセット
//            reqBO.setSenderFunctionName(FUNCTION_NAME);
//
//            // 送信機能IDをセット
//            reqBO.setSenderFunctionId(FUNCTION_ID);
//
//            // 初期処理フラグ
//            reqBO.setInitFlg(1);
//
//            // 初期情報の設定です。
//            // ビル情報（配列）をセットします。
//            reqBO.setBillIds(cp.getBillIds());
//
//            // 画面IDをセット
//            reqBO.setGamenId(cp.getGamenId());
//
//            // 対応ID（配列）をセットします。
//            reqBO.setTaiouIds(cp.getTaiouIds());
//
//            // 連絡先IDをセットします。
//            reqBO.setEpcCompanyId(cp.getEpcCompanyId());
//
//            // データBOの生成
//            List dataList = new ArrayList();
//            // CWK2-0081 MA 追加行
//            chkboxResv.clear();
//            if (checkBoxList != null && checkBoxList.size() > 0) {
//                for (int i = 0; i < checkBoxList.size(); i++) {
//                    BaseCheckBox chkBox = (BaseCheckBox) checkBoxList.get(i);
//                    if (chkBox.isSelected()) {
//                        TelContactEPCDataBO dataBo = new TelContactEPCDataBO();
//                        TelContactEPCDataBO tableBo = (TelContactEPCDataBO) conInfoResultList
//                                .get(i);
//                        // 対応基本IDをセットします。
//                        dataBo.setTaiouId(tableBo.getTaiouId());
//                        // 警報IDをセットします。
//                        dataBo.setKeihoId(tableBo.getKeihoId());
//                        // ビルIDをセットします。
//                        dataBo.setBillId(tableBo.getBillId());
//                        // ビル名称をセットします。
//                        if (tableBo.getBillTaNm() != null) {
//                            dataBo.setBillTaNm(tableBo.getBillNm());
//                        }
//                        dataList.add(dataBo);
//
//                        // 選択されているチェックボックスだったら、該当レコードのキー項目を取得
//                        chkboxResv.add(tableBo);
//                    }
//                }
//                reqBO.setTelContactEntryList(dataList);
//            }
//
//            // 端末情報からセット
//            // 端末種別名称を設定します。
//            reqBO.setTermKindName(clientInfo.getTermKindName());
//            // 発行支店コード
//            int[] sitenhCd = clientInfo.getSitenCd();
//            if (sitenhCd != null) {
//                reqBO.setHaSitenCd(sitenhCd[0]);
//            } else {
//                reqBO.setHaSitenCd(NullValueConstants.INT_NULL);
//            }
//            // 発行者ユーザ区分
//            reqBO.setHaUserKbnCd(clientInfo.getUserKbnCd());
//
//            // イベント履歴登録用の情報を設定する。
//            // エリア
//            if (cp.getSitenCd() != NullValueConstants.INT_NULL) {
//                reqBO.setSitenCd(cp.getSitenCd());
//            }
//            // 県域
//            if (cp.getEigyoCd() != NullValueConstants.INT_NULL) {
//                reqBO.setEigyoCd(cp.getEigyoCd());
//            }
//            // サービスセンタ
//            if (cp.getScCd() != NullValueConstants.INT_NULL) {
//                reqBO.setScCd(cp.getScCd());
//            }
//            // 監視装置ID
//            if (cp.getSotiId() != null) {
//                reqBO.setSotiId(cp.getSotiId());
//            }
//            // 設置フロアＣＤ
//            if (cp.getFloorCd() != NullValueConstants.INT_NULL) {
//                reqBO.setFloorCd(cp.getFloorCd());
//            }
//            // 設置フロア名称
//            if (cp.getFloorTaNm() != null) {
//                reqBO.setFloorTaNm(cp.getFloorTaNm());
//            }
//            // 警報内容
//            if (cp.getKeihouNm() != null) {
//                reqBO.setKeihouNm(cp.getKeihouNm());
//            }
//            // 警報種別
//            if (cp.getKeihousbtNm() != null) {
//                reqBO.setKeihousbtNm(cp.getKeihousbtNm());
//            }
//            // 資産管理事業所ＣＤ
//            if (cp.getSisnjgshCd() != NullValueConstants.INT_NULL) {
//                reqBO.setSisnjgshCd(cp.getSisnjgshCd());
//            }
//            // 資産管理会社ＣＤ（ビル）
//            if (cp.getSisnkaiCd() != NullValueConstants.INT_NULL) {
//                reqBO.setSisnkaiCd(cp.getSisnkaiCd());
//            }
//            // 資産管理会社ＣＤ（混在）
//            if (cp.getSisnkaiSotaCd() != NullValueConstants.INT_NULL) {
//                reqBO.setSisnkaiSotaCd(cp.getSisnkaiSotaCd());
//            }
//            // 資産管理会社名称（混在）
//            if (cp.getSisnkaiTaNm() != null) {
//                reqBO.setSisnkaiTaNm(cp.getSisnkaiTaNm());
//            }
//            // 対応分類名称
//            if (cp.getTaioubunruiNm() != null) {
//                reqBO.setTaioubunruiNm(cp.getTaioubunruiNm());
//            }
//            // 対応装置名称
//            if (cp.getTaiouSotNm() != null) {
//                reqBO.setTaiouSotNm(cp.getTaiouSotNm());
//            }
//
//            // CWK2-0081 MA 追加開始
//            // 連絡先電話番号を設定します。
//            if (contactNumber1RBtn.isSelected()) {
//                callTelNumber = dayTelNumText.getText();
//            } else if (contactNumber2RBtn.isSelected()) {
//                callTelNumber = nightTelNumText.getText();
//            } else if (contactNumber3RBtn.isSelected()) {
//                callTelNumber = mobileTelNumText.getText();
//            } else if (contactNumber4RBtn.isSelected()) {
//                callTelNumber = homeTelNumText.getText();
//            }
//            reqBO.setTelNumber(callTelNumber);
//            // CWK2-0081 MA 追加終了
//            if (MHH.isDebug()) {
//                MHH.debug("電話連絡リクエスト情報" + reqBO.toString());
//            }
//            // 表示情報取得処理を非同期で行うスレッド
//            SComEventThread thrd = new SComEventThread(this, reqBO);
//            thrd.start();
//
//            // 状況表示ラベル
//            messagelabel.setText("");
//        }
//        //エラーメッセージ初期化
//        entryErrMsg = "";
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] メインパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BasePanel メインパネル
     */
    private BasePanel getMainPanel() {
      // IV-V1-2-1 削除開始
//        if (mainPanel == null) {
//            mainPanel = new BasePanel();
//            mainPanel.setLayout(null);
//            mainPanel.add(getCloseBtn(), null);
//            mainPanel.add(getCallBtn(), null);
//            mainPanel.add(getDiscnctBtn(), null);
//            mainPanel.add(getEntryBtn(), null);
//            mainPanel.add(getLabel1(), null);
//            mainPanel.add(getcontactSCompany(), null);
//            mainPanel.add(getcontactSPost(), null);
//            mainPanel.add(getcontactSName(), null);
//            mainPanel.add(getLabel2(), null);
//            mainPanel.add(getContactMCompany(), null);
//            mainPanel.add(getContactMPost(), null);
//            mainPanel.add(getContactMName(), null);
//            mainPanel.add(getLabel4(), null);
//            mainPanel.add(getLabel5(), null);
//            mainPanel.add(getLabel6(), null);
//            mainPanel.add(getContactNumber1RBtn(), null);
//            mainPanel.add(getDayLabel(), null);
//            mainPanel.add(getContactNumber2RBtn(), null);
//            mainPanel.add(getNightLabel(), null);
//            mainPanel.add(getContactNumber3RBtn(), null);
//            mainPanel.add(getMotelPhoneLabel(), null);
//            mainPanel.add(getContactNumber4RBtn(), null);
//            mainPanel.add(getHomeTelLabel(), null);
//            mainPanel.add(getContactResultCBox(), null);
//            mainPanel.add(getBlackoutResultCBox(), null);
//            mainPanel.add(getTextAreaContent(), null);
//            mainPanel.add(getTable(), null);
//            mainPanel.add(getmessagelabel(), null);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return mainPanel;
      return null;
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
//
//            table = new BaseTable();
//            createTableHeader();
//
//            table.setEnabled(true);
//            table.setBounds(10, 180, 780, 290);
//            table.setVertSBDisplay(JCTableEnum.SBDISPLAY_AS_NEEDED);
//
//            table.repaint();
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return table;
      return null;
    }

    /**
     * <p>[概 要] テーブルのヘッダ行を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void createTableHeader() {
      // IV-V1-2-1 削除開始
//        // 名称まで固定
//        table.setFrozenColumns(2);
//        table.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());
//        //ヘッダ行(複数行のヘッダをグループ化するためにBaseTableRowGroupを用いる)
//        BaseTableRowGroup columnHeader = new BaseTableRowGroup(
//                TABLE_COLUMN_SIZE);
//        //ボーダーサイド。
//        int cellBorderSide;
//        //セルスタイル
//        BaseCellStyle cellStyle;
//        //データ行
//        BaseTableRow tablerow;
//
//        //カラム数を指定して、行のインスタンスを作成
//        tablerow = new BaseTableRow(TABLE_COLUMN_SIZE);
//        tablerow.setHeight(ROW_HEIGHT);
//
//        for (int j = 0; j < TABLE_COLUMN_SIZE; j++) {
//            // カラム名称をセット
//            tablerow.setValueAt(TABLE_COLUMN_HEDAER[j], j);
//            // セルスタイルを作成し以下設定する。
//            cellStyle = new BaseCellStyle();
//            // カラムのボーダー設定変数を初期化
//            cellBorderSide = 0;
//            if (j == 5) {
//                cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_LEFT;
//            } else if (j == 6) {
//                cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_RIGHT;
//            } else {
//                cellBorderSide =
//                    cellBorderSide | JCTableEnum.BORDERSIDE_LEFT
//                                   | JCTableEnum.BORDERSIDE_RIGHT;
//            }
//
//            //上下側にセルボーダーを設定。
//            cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_BOTTOM
//                    | JCTableEnum.BORDERSIDE_TOP;
//
//            //カラムヘッダセルのボーダーサイド設定
//            cellStyle.setCellBorderSides(cellBorderSide);
//            //水平位置を中央に設定
//            cellStyle.setHorizontalAlignment(BaseLabel.CENTER);
//            //セルの編集不可に設定。
//            cellStyle.setEditable(false);
//            //スタイルをセット
//            tablerow.setCellStyleAt(cellStyle, j);
//        }
//        //作成した行をヘッダーに設定
//        columnHeader.addTableRow(tablerow);
//
//        //テーブルにヘッダを追加。
//        table.setColumnHeader(columnHeader, columnWidth);
//
//        // テーブルが選択できないように設定
//        table.setSelectionPolicy(JCTableEnum.SELECT_NONE);
//
//        // テーブルのカラムヘッダーのスパン(マージ)を設定
//        table.addSpannedRange(new JCCellRange(0, 5, 0, 6));
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param iconifiedFlag フラグです。
     */
    protected TelContactEPCCL(boolean iconifiedFlag) {
        super(iconifiedFlag);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public TelContactEPCCL() {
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
//        this.setFunctionId(FUNCTION_ID);
//
//        // タイトル
//        this.setTitle(FUNCTION_NAME);
//
//        // 実行時及び本番環境ではコメントアウト(VisualEditor編集用)
//        //this.setBounds(0, 0, 810, 665);
//        // 実行時及び本番環境ではコメント解除(実行時及び本番環境用)
//        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 810, 665));
//
//        // 東西OPC識別CDを設定します。
//        // デフォルトは共通端末情報から取得します。
//        opcSbtCd = Integer.parseInt(ClientCommonInfo.getInstance().getConnOpcKbn());
//
//        this.setContentPane(getMainPanel());
//
//        //フォーカストラヴァーサルポリシーを生成
//        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
//
//        //フォーカスオーダーを設定
//        order.addOrderComponent(getcontactSCompany());
//        order.addOrderComponent(getcontactSPost());
//        order.addOrderComponent(getcontactSName());
//        order.addOrderComponent(getContactMCompany());
//        order.addOrderComponent(getContactMPost());
//        order.addOrderComponent(getContactMName());
//
//        order.addOrderComponent(getContactNumber1RBtn());
//        order.addOrderComponent(getContactNumber2RBtn());
//        order.addOrderComponent(getContactNumber3RBtn());
//        order.addOrderComponent(getContactNumber4RBtn());
//
//        order.addOrderComponent(getContactResultCBox());
//        order.addOrderComponent(getBlackoutResultCBox());
//        order.addOrderComponent(getTextAreaContent().getTextArea());
//        order.addOrderComponent(getCallBtn());
//        order.addOrderComponent(getDiscnctBtn());
//        order.addOrderComponent(getEntryBtn());
//        order.addOrderComponent(getCloseBtn());
//
//        this.setFocusTraversalPolicy(order);
//
//        //ボタン非活性
//        callBtn.setEnabled(true);
//        discnctBtn.setEnabled(true);
//        entryBtn.setEnabled(false);
//        closeBtn.setEnabled(true);
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>概 要] 画面ヘッダ情報の設定を行います。</p>
     * <p>詳 細] 特にありません。</p>
     * <p>備 考] 特にありません。</p>
     */
    private void showBasicData() {
      // IV-V1-2-1 削除開始
//        // 初期のみ下記のコンボボックスをセットします。
//        Map tDMap = null;
//        String wkcode = "";
//        String wkname = "";
//
//        // 連絡結果コンボボックスです。
//        List contactresultList = resultBO.getContactresultList();
//        // 連絡結果を退避します。
//        cntResultList = contactresultList;
//
//        contactResultCBox.removeAllBaseComboBoxItem();
//        if (contactresultList != null && contactresultList.size() > 0) {
//            for (int i = 0; i < contactresultList.size(); i++) {
//                Map wkMap = (Map) contactresultList.get(i);
//                String cd = wkMap.get("CD").toString();
//                String nm = wkMap.get("NM").toString();
//                contactResultCBox.addBaseComboBoxItem(new BaseComboBoxItem(nm,
//                        cd));
//            }
//            contactResultCBox.setSelectedIndex(0);
//        }
//
//        // 停電原因コンボボックスです。
//        List tidenGeinList = resultBO.getTidenGeinList();
//        // 停電原因を退避します。
//        teidenList = tidenGeinList;
//        if (tidenGeinList != null && tidenGeinList.size() > 0) {
//            blackoutResultCBox
//                    .addBaseComboBoxItem(new BaseComboBoxItem("", ""));
//            for (int i = 0; i < tidenGeinList.size(); i++) {
//                tDMap = (Map) tidenGeinList.get(i);
//                wkcode = tDMap.get(TelContactEPCResBO.TIDEN_GEIN_CD).toString();
//                wkname = tDMap.get(TelContactEPCResBO.TIDEN_GEIN).toString();
//                blackoutResultCBox.addBaseComboBoxItem(new BaseComboBoxItem(
//                        wkname, wkcode));
//            }
//            blackoutResultCBox.setSelectedIndex(0);
//        }
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 内線番号を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 内線番号
     */
    private String getExtensionNum() {
      // IV-V1-2-1 削除開始
//        // 返却値格納用です。
//        String extensionNum = null;
//        // XMLファイルを管理するクラスからの戻り値です。
//        String[][] strs = null;
//
//        try {
//            strs = ReadComboValueManager.getComboValues(this, XMLNAME, "内線番号");
//        } catch (ComwareConfigAccessException e) {
//            // CWK2-0006 FC2 修正開始
////            writeErrorLog(e, EXTENSION_EXCEPTION_MESSAGE);
//            errorDialog(EXTENSION_NUM_MESSAGE);
//            // CWK2-0006 FC2 修正終了
//            return null;
//        }
//
//        if (strs != null && strs[0][1] != null && !strs[0][1].equals("")) {
//            // 内線番号は現状1件しか返しません。
//            extensionNum = strs[0][1];
//            if (MHH.isDebug()) {
//                MHH.debug("内線番号：" + extensionNum);
//            }
//        } else {
//            // 内線番号が取得できない場合、エラーメッセージを表示します。
//            errorDialog(EXTENSION_NUM_MESSAGE);
//        }
      // IV-V1-2-1 削除終了

      // IV-V1-2-1 変更行
      // return extensionNum;
      return null;
    }

    /**
     * <p>[概 要] 激甚フラグチェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param opcSbtKbn 東西OPC識別コード
     * @return チェック結果
     */
    private boolean isGekijin(int opcSbtKbn) {
      // IV-V1-2-1 削除開始
//        if ((opcSbtKbn == OpsSbtCdConstants.EAST
//            && ClientCommonInfo.getInstance().getEastOpcSvreFlag() == GekijinFlgConstants.CHANGE_DELIVERY)
//            || (opcSbtKbn == OpsSbtCdConstants.WEST
//                && ClientCommonInfo.getInstance().getWestOpcSvreFlag() == GekijinFlgConstants.CHANGE_DELIVERY)) {
//            SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
//            dialog = BaseDialog.createDialog(this,
//                    this.getTitle(),
//                    sdf.format(new Date()),
//                    DialogConstants.BUTTON_KIND_OK,
//                    DialogConstants.MESSAGE_KIND_ERROR,
//                    "CZ00116");
//
//            // ダイアログを表示します。
//            dialog.showDialog();
//            return true;
//        }
      // IV-V1-2-1 削除終了
        return false;
    }

    /**
     * <p>[概 要] Errorダイアログを表示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージID
     */
    public void errorDialog(String messageId) {
      // IV-V1-2-1 削除開始
//        if (!this.isVisible()) {
//            this.setVisible(true);
//        }
//        // ダイアログを生成します。
//        SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
//        dialog = BaseDialog.createDialog(this, this.getTitle(),
//                sdf.format(new Date()), DialogConstants.BUTTON_KIND_OK,
//                DialogConstants.MESSAGE_KIND_WARNING, messageId);
//        // ダイアログを表示します。
//        dialog.showDialog();
      // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] Errorダイアログを表示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージID
     * @param massage メッセージに埋め込む文字列(配列)
     */
    public void errorMultiMsgDialog(String messageId, String[] massage) {
      // IV-V1-2-1 削除開始
//        if (!this.isVisible()) {
//            this.setVisible(true);
//        }
//        // ダイアログを生成します。
//        dialog = BaseDialog.createDialog(this, this.getTitle(),
//                ClientUtil.SYSTEM_DATE_FORMAT.format(new Date()),
//                DialogConstants.BUTTON_KIND_OK,
//                DialogConstants.MESSAGE_KIND_WARNING, messageId, massage);
//
//        // ダイアログを表示します。
//        dialog.showDialog();
      // IV-V1-2-1 削除終了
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
     * <p>[概 要] 電話連絡(電力会社)機能で使用するチェックボックスのディスパッチャーです。</p>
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
        private static final String rcsid = "$Id: TelContactEPCCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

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
}

/*
 * $Log: TelContactEPCCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
