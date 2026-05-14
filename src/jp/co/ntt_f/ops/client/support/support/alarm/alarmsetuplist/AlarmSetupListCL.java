package jp.co.ntt_f.ops.client.support.support.alarm.alarmsetuplist;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.sql.Time;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
// CWK2-0030 MA 追加行
import java.util.List;

import javax.swing.SwingUtilities;

import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
// CWK2-0073 SP 追加開始
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
// CWK2-0073 SP 追加終了
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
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
// IV-V1-2-1 削除開始
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableCellInfo;
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRow;
// import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRowGroup;
// IV-V1-2-1 削除終了
// IV-V1-2-1 追加開始
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableCellInfo;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRowGroup;
// IV-V1-2-1 追加終了
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTextField;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.common.transitioncontrol.FrameFactory;
import jp.co.ntt_f.ops.client.support.base.AbstractSupportFrame;
import jp.co.ntt_f.ops.client.support.common.IMessageReceiver;
import jp.co.ntt_f.ops.client.support.common.IParameterReceiver;
import jp.co.ntt_f.ops.client.support.common.SComEventThread;
import jp.co.ntt_f.ops.client.support.common.SComFomatter;
import jp.co.ntt_f.ops.client.support.common.StringSplitter;
import jp.co.ntt_f.ops.client.support.support.alarm.termalarmsetup.TermAlarmParamCP;
import jp.co.ntt_f.ops.client.support.support.alarm.termalarmsetup.TermAlarmSetupCL;
// CWK2-0030 MA 追加行
import jp.co.ntt_f.ops.common.bizcomponent.alarm.SComAlarmDelInfoBO;
import jp.co.ntt_f.ops.common.constants.AlmSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.AlmStEdFlgConstants;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.message.cs.support.alarm.alarmsetuplist.AlarmSetupListBO;
import jp.co.ntt_f.ops.message.cs.support.common.AbstractSupportRequestMsgBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

// IV-V1-2-1 削除開始
// import com.klg.jclass.table.JCCellRange;
// import com.klg.jclass.table.JCTableEnum;
// IV-V1-2-1 削除終了

/**
 * <p>[概 要] アラーム設定一覧画面です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1, WebLogic 14.1.2</p>
 * <p>[履 歴] 2006/04/17 CWK2-0073 SP 対応。
 *            2006/05/26 CWK2-0076 FC 対応。
 *            2006/06/06 CWK2-0149 FC 対応。
 *            2006/06/28 CWK2-0019 FC 対応。
 *            2006/07/14 CWK2-0149 FC 対応。
 *            2006/08/04 CWK2-0057 MA 対応。
 *            2006/08/14 CWK2-0030 MA 対応。
 *            2026/02/13 IV-V1-2-1 削除。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 李 昭連 初版
 * @author 2006/4/17 前田 淳子  CWK2-0073 SP 対応
 * @author 2006/05/26 藤本 勇人 CWK2-0076 FC 対応
 * @author 2006/06/01 山中 泉   CWK2-0149 FC 対応
 * @author 2006/06/28 相原 淳二 CWK2-0019 FC 対応
 * @author 2006/07/14 内海 淳   CWK2-0149 FC 対応
 * @author 2006/08/04 山口 優   CWK2-0057 MA 対応
 * @author 2006/08/14 山口 優   CWK2-0030 MA 対応
 * @author 2026/02/13 久保田 萌実   IV-V1-2-1 削除
 */
public class AlarmSetupListCL extends AbstractSupportFrame implements IMessageReceiver, IParameterReceiver {

    /**
     * 履歴情報格納変数です。
     */
    private static final String RCSID  = "$Id: AlarmSetupListCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログの出力を行うためのMessageHandlingHelperです。
     */
    private static final MessageHandlingHelper MHH
       = MessageHandlerUtil.getMessageHandlingHelper(AlarmSetupListCL.class);

    /**
     * 実行機能IDです。
     */
    private static final String FUNCTION_ID = "F040600";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "アラーム設定一覧";

    /**
     * 削除選択した場合確認するため出力するダイアログのメッセージＩＤです。
     */
    private static final String DELETE_CONFIRM_DIALOG = "CZ00016";

    /**
     * 削除選択した場合確認するため出力するダイアログのメッセージです。
     */
    private static final String[] DELETE_MESSAGE = {"アラームの削除"};

    // CWK2-0073 SP 追加開始
    /**
     * 選択数上限値エラーのメッセージＩＤです。
     */
    private static final String SELECT_UPPER_LIMIT_ERROR = "CF00001";

    /**
     * 選択できる上限値のデフォルト値です。
     */
    private static final int DEFAULT_SELECT_UPPER_LIMIT = 500;
    // CWK2-0073 SP 追加終了

    /**
     * 改行コードです。
     */
    private String nr = System.getProperty("line.separator");

    /**
     * アラーム開始フラグの定数定義です。
     */
    private int kaisi = AlmStEdFlgConstants.FLG_KAISHI;

    /**
     * アラーム完了フラグの定数定義です。
     */
    private int kanryo = AlmStEdFlgConstants.FLG_KANRYO;

    /**
     * アラーム種別コードの簡易定数定義です。
     */
    private static final int SBT_ALM = AlmSbtCdConstants.CD_ALM;

    /**
     * アラーム種別コードのシステム定数定義です。
     */
    private static final int SBT_SYSTEM = AlmSbtCdConstants.CD_SYSTEM;

    /**
     * ビルランクがNULLの場合の定数です<br>
     * 「？」(全角クエスチョン)or「」(空文字)。
     */
    private static final String STR_NO_DATA = "";

    /**
     * パネルです。
     */
    private BasePanel baseContentPane = null;

    /**
     * 対応番号のラベルです。
     */
    private BaseLabel supportNoLabel = null;

    /**
     * エリアのラベルです。
     */
    private BaseLabel areaLabel = null;

    /**
     * 県域のラベルです。
     */
    private BaseLabel preregiLabel = null;

    /**
     * サービスセンタのラベルです。
     */
    private BaseLabel servcntLabel = null;

    /**
     * ビルのラベルです。
     */
    private BaseLabel billLabel = null;

    /**
     * フロアのラベルです。
     */
    private BaseLabel floorLabel = null;

    /**
     * 設備・号器のラベルです。
     */
    private BaseLabel equipLabel  = null;

    /**
     * 新規設定のボタンです。
     */
    private BaseButton newSetupButton = null;

    /**
     * 設定変更のボタンです。
     */
    private BaseButton setChgButton = null;

    /**
     * 設定削除のボタンです。
     */
    private BaseButton setDelButton = null;

    /**
     * 閉めるのボタンです。
     */
    private BaseButton closeButton = null;

    /**
     * 対応番号のテキストフィルドです。
     */
    private BaseTextField supportNoTxtFld = null;

    /**
     * エリアのテキストフィルドです。
     */
    private BaseTextField areaTxtFld = null;

    /**
     * 県域のテキストフィルドです。
     */
    private BaseTextField preregiTxtFld = null;

    /**
     * サービスセンタのテキストフィルドです。
     */
    private BaseTextField servcntTxtFld = null;

    /**
     * ビルのテキストフィルドです。
     */
    private BaseTextField billTxtFld = null;

    /**
     * フロアのテキストフィルドです。
     */
    private BaseTextField floorTxtFld = null;

    /**
     * 設備・号器のテキストフィルドです。
     */
    private BaseTextField equipTxtFld = null;

    /**
     * テーブルです。
     */
    private BaseTable table = null;

    /**
     * テーブルです。
     */
    private BaseTable table2 = null;

    // CWK2-0057 MA 追加開始
    /**
     * 設定削除用のダイアログです。
     */
    private BaseDialog deleteDialog = null;
    // CWK2-0057 MA 追加終了

    /**
     * 画面間パラメを取得です。
     */
    private  AlarmSetParamCP  paramCp = null;

    /**
     * 画面間パラメを取得です。
     */
    private  TermAlarmParamCP  cp = null;

    /**
     * チェックボックス選択個数です。
     */
    private int checkCount = 0;

    /**
     * テーブルのデータです。
     */
    private int dataTableLength = 0;

    /**
     * アラーム設定一覧電文です。
     */
    private AlarmSetupListBO req = null;

    /**
     * 詳細行格納変数です。
     */
    private ArrayList list = new ArrayList();

    /**
     * チェックボックス格納リストです。
     */
    private ArrayList checkBoxList = new ArrayList();

    /**
     * サーバから取得した検索結果格納リストです。
     */
    private  ArrayList listData = new ArrayList();

    /**
     * 処理結果です。
     */
    private boolean result;

    /**
     * ダイアログ判断フラグです。
     */
    private int dialogFlg = 0;

    /**
     * 初期表示フラグです。
     */
    private boolean initFlg = true;

    /**
     * 削除ダイアログです。
     */
    private static final int DIALOG_DELETE = 0;

    /**
     * 激甚チェックです。
     */
    private static final int DIALOG_GEKIJIN = 1;

    /**
     * テーブル行の高さです。
     */
    private static final int TABLE_ROW_HEIGHT = 21;

    /**
     * <p>[概 要] [アラーム設定画面]の画面間パラメータです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParameter 画面間パラメータ
     */
    public void receiveParameter(Object newParameter) {
      // IV-V1-2-1 削除開始
//      receiveParameter(null, newParameter);
      // IV-V1-2-1 削除終了
    }
    /**
     * <p>[概 要] [アラーム設定画面]の画面間パラメータです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParameter 画面間パラメータ
     * @param newParentFrame 親画面
     */
    public void receiveParameter(AbstractFrame newParentFrame, Object newParameter) {
        // IV-V1-2-1 削除開始
//        if (newParameter instanceof AlarmSetParamCP) {
//            paramCp =  (AlarmSetParamCP)newParameter;
//            if (paramCp.getWeOpcFlg() == NullValueConstants.INT_NULL) {
//                paramCp.setWeOpcFlg(Integer.parseInt(
//                        ClientCommonInfo.getInstance().getConnOpcKbn()));
//            }
//            setParm(paramCp);
//        }
//        //データ取得処理を行います。
//        select();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 対応情報画面から取得したパラメータの画面表示です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * @param newParameter 画面間パラメータ
     * @return result 処理結果
     */
    public boolean setParm(AlarmSetParamCP newParameter) {
        // IV-V1-2-1 削除開始
//        paramCp = newParameter;
//        supportNoTxtFld.setText(paramCp.getTaiouNo());
//        areaTxtFld.setText(paramCp.getSitenNm());
//        preregiTxtFld.setText(paramCp.getEigyoNm());
//        servcntTxtFld.setText(paramCp.getScNm());
//        floorTxtFld.setText(paramCp.getFloorNm());
//
//        // ビルランク + ビル名称の編集
//        String bilRank = paramCp.getBilRank();
//        if (bilRank == null) {
//            bilRank = STR_NO_DATA;
//        } else if (bilRank.equals("　")) {
//            // 全角スペースは空文字
//            bilRank = "";
//        }
//        String billNm = paramCp.getBillNm();
//        if (billNm == null) {
//            billNm = "";
//        }
//        billTxtFld.setText(bilRank + billNm);
//
//        //CWK2-0149FC 削除開始
//        //// 設備名称 + 号器の編集
//        //String sotiId = paramCp.getSotiId();
//        //if (sotiId != null) {
//        //    // 装置IDが設定有り(監視対象)
//        //CWK2-0149FC 削除終了
//        int intGoki = paramCp.getGoki();
//        String goki;
//        if (intGoki == NullValueConstants.INT_NULL) {
//            //CWK2-0149FC 修正開始
//            //goki = "";
//            goki = "-";
//            //CWK2-0149FC 修正終了
//        } else {
//            goki = Integer.toString(paramCp.getGoki());
//        }
//        //CWK2-0149FC 修正開始
//        //equipTxtFld.setText(StringUtil.rightPadding(paramCp.getSotiNm(), " ", 62)
//        //        + StringUtil.leftPadding(goki, " ", 4));
//        equipTxtFld.setText(StringUtil.rightPadding(
//                StringUtil.rtrim(paramCp.getSotiNm()), " ", 80)
//                + " " + StringUtil.leftPadding(goki, " ", 4));
//        //} else {
//        //    // 装置IDが設定無し(監視対象外)
//        //
//        //    equipTxtFld.setText(paramCp.getSotiNm());
//        //}
//        //CWK2-0149FC 修正終了
        // IV-V1-2-1 削除終了
        return result;
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AlarmSetupListCL() {
        super(true);
        initialize();
    }

    /**
     * <p>[概 要] アラーム設定一覧画面の初期処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initialize() {
        // IV-V1-2-1 削除開始
//        //ボタンの有効・無効の制御をします。
//        buttonController();
//
//        // 機能IDを設定します。
//        this.setFunctionId(FUNCTION_ID);
//
//        // タイトルを設定します。
//        this.setTitle(FUNCTION_NAME);
//
//        // 実行時及び本番環境ではコメントアウト(VisualEditor編集用)
//        //this.setBounds(0, 0, 1030, 586);
//        // 実行時及び本番環境ではコメント解除(実行時及び本番環境用)
//        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 1030, 586));
//
//        // メインパネルをコンテンツに設定します。
//        this.setContentPane(getJContentPane());
//
//        // フォーカスオーダの設定をします。
//        this.setFocusOrder();
        // IV-V1-2-1 削除終了 
    }

    /**
     * <p>[概 要] フォーカスオーダを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
     private void setFocusOrder() {
         // IV-V1-2-1 削除開始 
//         // フォーカストラヴァーサルポリシーを生成します。
//         BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
//         // 「新規設定」をフォーカスオーダー次に設定します。
//         order.addOrderComponent(newSetupButton);
//         // 「設定変更」をフォーカスオーダー次に設定します
//         order.addOrderComponent(setChgButton);
//         // 「設定削除」をフォーカスオーダー次に設定します
//         order.addOrderComponent(setDelButton);
//         // 「閉めるボタン」をフォーカスオーダー次に設定します
//         order.addOrderComponent(closeButton);
//
//         //  フォーカストラヴァーサルポリシーをフレームに設定します
//         this.setFocusTraversalPolicy(order);
         // IV-V1-2-1 削除終了
     }


    /**
     * <p>[概 要] 画面終了時に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void closeActionPerformed() {
        // IV-V1-2-1 削除開始 
//        // フレームを破棄します。
//         dispose();
//
//         // CWK2-0019 FC 追加開始
//         // 画面を閉じたことを通知する。
//         FrameFactory.close(this);
//         // CWK2-0019 FC 追加終了
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] サーバからのメッセージ受信通知を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param message サーバからのメッセージ
     */
    public void receiveMessage(ICsMessage message) {
        // IV-V1-2-1 削除開始 
//        if (req.getDesisionType() == AbstractSupportRequestMsgBO.DESISION_TYPE_P_1) {
//
//            if ((ArrayList)((AlarmSetupListBO)message).getResult() != null) {
//
//                listData = (ArrayList)((AlarmSetupListBO)message).getResult();
//
//                if (MHH.isDebug()) {
//                    MHH.debug("アラーム一覧の検索結果：" + listData.size() + "件");
//                }
//
//                // AWTイベントディスパッチスレッドで非同期的に実行します。
//                SwingUtilities.invokeLater(new Runnable() {
//                    public void run() {
//                        // テーブルを再度ペイントします。
//                        dataTableLength = listData.size();
//                        // テーブルのデータを生成します。
//                        createTableData(listData);
//                        //初期表示フラグを設定します。
//                        initFlg = false;
//                    }
//                });
//            }
//        }
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 画面内のコンポーネントを初期状態にします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initializeComponent() {
        // IV-V1-2-1 削除開始
//        // チェックボックス選択個数を初期化します。
//        checkCount = 0;
//        // チェックボックスリストを初期化します。
//        checkBoxList.clear();
//        // テーブルからすべてのデータを削除します。
//        getTable().removeAllData();
//        // テーブルからすべてのデータを削除します。
//        getTable2().removeAllData();
//        // ボタンの状態を初期化します。
//        buttonController();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 取得データを画面間パラメータで格納します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 画面間受け取るパラメータ
     */
    private TermAlarmParamCP setValue() {

        // IV-V1-2-1 削除開始
        // cp = new TermAlarmParamCP();

        // //ブロック支店ＣＤをセットします。
        // cp.setSitenCd(paramCp.getSitenCd());
        // //エリアをセットします。
        // cp.setSitenNm(paramCp.getSitenNm());
        // //県域支店ＣＤをセットします。
        // cp.setEigyoCd(paramCp.getEigyoCd());
        // //県域をセットします。
        // cp.setEigyoNm(paramCp.getEigyoNm());
        // //サービスセンタＣＤをセットします。
        // cp.setScCd(paramCp.getScCd());
        // //サービスセンタをセットします。
        // cp.setScNm(paramCp.getScNm());
        // //ビルＩＤをセットします。
        // cp.setBillId(paramCp.getBillId());
        // //ビルをセットします。
        // cp.setBillNm(paramCp.getBillNm());
        // //ビルランクをセットします。
        // cp.setBilRank(paramCp.getBilRank());
        // //フロアＣＤをセットします。
        // cp.setFloorCd(paramCp.getFloorCd());
        // //フロア名称をセットします。
        // cp.setFloorNm(paramCp.getFloorNm());
        // //監視設備ＩＤをセットします。
        // cp.setSotiId(paramCp.getSotiId());
        // //設備をセットします。
        // cp.setSotiNm(paramCp.getSotiNm());
        // //号器をセットします。
        // cp.setGoki(paramCp.getGoki());
        // //資産管理会社CDをセットします。
        // cp.setSisnkaiCd(paramCp.getSisnkaiCd());
        // //資産管理会社をセットします。
        // cp.setSisnkaiNm(paramCp.getSisnkaiNm());
        // //対応番号をセットします。
        // cp.setTaiouNo(paramCp.getTaiouNo());
        // //対応基本ＩＤをセットします。
        // cp.setTaiouId(paramCp.getTaiouId());
        // //東西OPC区分をセットします。
        // cp.setWeOpcFlg(paramCp.getWeOpcFlg());
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return cp;
        return null;
        // IV-V1-2-1 変更終了
     }

    /**
     * <p>[概 要] 変更するデータの情報を画面間パラメータで格納します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void infoModifyStart() {
        // IV-V1-2-1 削除開始
//        cp = setValue();
//        HashMap sysResult = new HashMap();
//
//        for (int i = 0; i < checkBoxList.size(); i++) {
//
//            // チェックされたレコードの場合です。
//            if (((BaseCheckBox)checkBoxList.get(i)).isSelected()) {
//
//                sysResult = (HashMap)list.get(i);
//
//                //アラーム設定ＩDをセットします。
//                if (sysResult.get(AlarmSetupListBO.SETLIST_A_ALMS_ID) != null) {
//                    cp.setAlmsId(Long.parseLong((String)sysResult.get(AlarmSetupListBO.SETLIST_A_ALMS_ID)));
//                }
//
//                //アラーム種別をセットします。
//                if (sysResult.get(AlarmSetupListBO.SETLIST_A_ALM_SBT) != null) {
//                    cp.setAlmSbt(Integer.parseInt((String)sysResult.get(AlarmSetupListBO.SETLIST_A_ALM_SBT)));
//                }
//                //アラーム名称をセットします。
//                if (sysResult.get(AlarmSetupListBO.SETLIST_A_ALM_NM) != null) {
//                    cp.setAlmNm((String)sysResult.get(AlarmSetupListBO.SETLIST_A_ALM_NM));
//                }
//
//                //簡易起動日時をセットします。
//                if (sysResult.get(AlarmSetupListBO.SETLIST_A_KANNI_KIDO_MDT) != null) {
//                    Calendar cal = Calendar.getInstance();
//                    String hiduke = (String)sysResult.get(AlarmSetupListBO.SETLIST_A_KANNI_KIDO_MDT);
//                    cal.set(Calendar.YEAR, Integer.parseInt(hiduke.substring(0, 4)));
//                    cal.set(Calendar.MONTH, Integer.parseInt(hiduke.substring(5, 7)) - 1);
//                    cal.set(Calendar.DAY_OF_MONTH, Integer.parseInt(hiduke.substring(8, 10)));
//                    cal.set(Calendar.HOUR_OF_DAY, Integer.parseInt(hiduke.substring(11, 13)));
//                    cal.set(Calendar.MINUTE, Integer.parseInt(hiduke.substring(14, 16)));
//
//                    //簡易起動日時をセットします。
//                    cp.setKnniKidoMdt(new Time(cal.getTimeInMillis()));
//                }
//
//                //通知間隔をセットします。
//                if (sysResult.get(AlarmSetupListBO.SETLIST_A_TUCHI_INTVAL) != null) {
//                    cp.setTuchiIntval((String)sysResult.get(AlarmSetupListBO.SETLIST_A_TUCHI_INTVAL));
//                }
//
//                //通知時間をセットします。
//                if (sysResult.get(AlarmSetupListBO.SETLIST_A_TUCHI_MTM) != null) {
//                    Calendar calAlm = Calendar.getInstance();
//                    String hidukeAlm = (String)sysResult.get(AlarmSetupListBO.SETLIST_A_TUCHI_MTM);
//                    calAlm.set(Calendar.YEAR, Integer.parseInt(hidukeAlm.substring(0, 4)));
//                    calAlm.set(Calendar.MONTH, Integer.parseInt(hidukeAlm.substring(5, 7)) - 1);
//                    calAlm.set(Calendar.DAY_OF_MONTH, Integer.parseInt(hidukeAlm.substring(8, 10)));
//                    calAlm.set(Calendar.HOUR_OF_DAY, Integer.parseInt(hidukeAlm.substring(11, 13)));
//                    calAlm.set(Calendar.MINUTE, Integer.parseInt(hidukeAlm.substring(14, 16)));
//                    //通知時間をセットします。
//                    cp.setTuchiMtm(new Time(calAlm.getTimeInMillis()));
//                }
//
//                //繰り返し有効フラグをセットします。
//                if (sysResult.get(AlarmSetupListBO.SETLIST_A_ORIKAE_FLG) != null) {
//                    cp.setOrikaeFlg(Integer.parseInt((String)sysResult.get(AlarmSetupListBO.SETLIST_A_ORIKAE_FLG)));
//                }
//                //通知内容をセットします。
//                if (sysResult.get(AlarmSetupListBO.SETLIST_A_TUCHI_NM) != null) {
//                    cp.setTuchiNm((String)sysResult.get(AlarmSetupListBO.SETLIST_A_TUCHI_NM));
//                }
//                //アラーム起動フラグをセットします。
//                if (sysResult.get(AlarmSetupListBO.SETLIST_A_ALM_KIDO_FLG) != null) {
//                    cp.setAlmKidoFlg(Integer.parseInt((String)sysResult.get(AlarmSetupListBO.SETLIST_A_ALM_KIDO_FLG)));
//                }
//                break;
//            }
//        }
//        //アラーム設定画面を呼び出します。
//        TermAlarmSetupCL frame = TermAlarmSetupCL.getInstance(cp.getAlmsId());
//        frame.receiveParameter(this, cp);
//        frame.setVisible(true);
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] アラーム一覧画面から「閉じる」ボタンが押下された後に実行されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void callBack() {
        // IV-V1-2-1 削除開始
//        select();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 検索処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void select() {
        // IV-V1-2-1 削除開始
//        // リクエストBOを取得します。
//        AbstractSupportRequestMsgBO reqSelect = getRequest(AbstractSupportRequestMsgBO.DESISION_TYPE_P_1);
//        // サーバ側処理を非同期で行うスレッドを生成します。
//        SComEventThread thrd = new SComEventThread(this, reqSelect);
//        thrd.start();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 削除処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void delProcess() {
        // IV-V1-2-1 削除開始
//        // リクエストBOを取得します。
//        AbstractSupportRequestMsgBO reqDel = getRequest(AbstractSupportRequestMsgBO.DESISION_TYPE_P_2);
//        // サーバ側処理を非同期で行うスレッドを生成します。
//        AlarmSetupDeleteEventThread thrd = new AlarmSetupDeleteEventThread(this, reqDel);
//        thrd.start();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] コンテントペインを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return コンテントペイン
     */
    private BasePanel getJContentPane() {

        // IV-V1-2-1 削除開始
        // if (baseContentPane == null) {
        //     baseContentPane = new BasePanel();
        //     baseContentPane.setLayout(null);
        //     baseContentPane.add(getSupportNoLabel(), null);
        //     baseContentPane.add(getAreaLabel() , null);
        //     baseContentPane.add(getPreregiLabel() , null);
        //     baseContentPane.add(getServcntLabel() , null);
        //     baseContentPane.add(getBillLabel() , null);
        //     baseContentPane.add(getFloorLabel() , null);
        //     baseContentPane.add(getEquipLabel() , null);
        //     baseContentPane.add(getNewSetButton(), null);
        //     baseContentPane.add(getSetChagButton(), null);
        //     baseContentPane.add(getSetDelButton(), null);
        //     baseContentPane.add(getSupportTxtFld(), null);
        //     baseContentPane.add(getAreaTxtFld(), null);
        //     baseContentPane.add(getPreregiTxtFld(), null);
        //     baseContentPane.add(getServcntTxtFld(), null);
        //     baseContentPane.add(getBillTxtFld(), null);
        //     baseContentPane.add(getFloorTxtFld(), null);
        //     baseContentPane.add(getEquipTxtFld(), null);
        //     baseContentPane.add(getTable(), null);
        //     baseContentPane.add(getTable2(), null);
        //     baseContentPane.add(getCloseButton(), null);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return baseContentPane;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 対応番号ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応番号ラベル
     */
    private BaseLabel getSupportNoLabel() {
        // IV-V1-2-1 削除開始
        // if (supportNoLabel == null) {
        //     supportNoLabel = new BaseLabel();
        //     supportNoLabel.setBounds(12, 12, 70, 25);
        //     supportNoLabel.setText("対応番号：");
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return supportNoLabel;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] エリアラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エリアラベル
     */
    private BaseLabel getAreaLabel() {
        // IV-V1-2-1 削除開始
        // if (areaLabel == null) {
        //     areaLabel = new BaseLabel();
        //     areaLabel.setBounds(12, 43, 70, 25);
        //     areaLabel.setText("エリア：");
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return areaLabel;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 県域ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域ラベル
     */
    private BaseLabel getPreregiLabel() {
        // IV-V1-2-1 削除開始
        // if (preregiLabel == null) {
        //     preregiLabel = new BaseLabel();
        //     preregiLabel.setBounds(180, 43, 48, 25);
        //     preregiLabel.setText("県域：");

        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return preregiLabel;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] サービスセンタラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタラベル
     */
    private BaseLabel getServcntLabel() {
        // IV-V1-2-1 削除開始
        // if (servcntLabel == null) {
        //     servcntLabel = new BaseLabel();
        //     servcntLabel.setBounds(326, 43, 108, 25);
        //     servcntLabel.setText("サービスセンタ：");
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return  servcntLabel;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] ビルラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルラベル
     */
    private BaseLabel getBillLabel() {
        // IV-V1-2-1 削除開始
        // if (billLabel == null) {
        //     billLabel = new BaseLabel();
        //     billLabel.setBounds(600, 43, 48, 25);
        //     billLabel.setText("ビル：");
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return  billLabel;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] フロアラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フロアラベル
     */
    private BaseLabel getFloorLabel() {
        // IV-V1-2-1 削除開始
        // if (floorLabel == null) {
        //     floorLabel = new BaseLabel();
        //     floorLabel.setBounds(12, 74, 70, 25);
        //     floorLabel.setText("フロア：");
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return  floorLabel;
        return null;
        // IV-V1-2-1 変更修正開始
    }

    /**
     * <p>[概 要] 設備・号器ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備・号器ラベル
     */
    private BaseLabel getEquipLabel() {
        // IV-V1-2-1 削除開始
        // if (equipLabel == null) {
        //     equipLabel = new BaseLabel();
        //     equipLabel.setBounds(352, 74, 82, 25);
        //     equipLabel.setText("設備・号器：");
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始        
//        return  equipLabel;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 新規設定ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 新規設定ボタン
     */
    private BaseButton getNewSetButton() {
        // IV-V1-2-1 削除開始
        // if (newSetupButton == null) {
        //     newSetupButton = new BaseButton();
        //     newSetupButton.setBounds(12, 523, 96, 25);
        //     newSetupButton.setText("新規設定");
        //     newSetupButton.addActionListener(new ActionListener() {
        //         public void actionPerformed(ActionEvent e) {
        //             // 激甚フラグをチェックします。
        //             if (isGekijin(paramCp.getWeOpcFlg())) {
        //                 return;
        //             }
        //             setAddNewBtnActnPerformed();
        //         }
        //     });
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return newSetupButton;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 設定変更ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定変更ボタン
     */
    private BaseButton getSetChagButton() {
        // IV-V1-2-1 削除開始
        // if (setChgButton == null) {
        //     setChgButton = new BaseButton();
        //     setChgButton.setBounds(120, 523, 96, 25);
        //     setChgButton.setText("設定変更");
        //     setChgButton.addActionListener(new ActionListener() {
        //         public void actionPerformed(ActionEvent e) {
        //             // 激甚フラグをチェックします。
        //             if (isGekijin(paramCp.getWeOpcFlg())) {
        //                 return;
        //             }
        //             setChgBtnActnPerformed();
        //         }
        //     });
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return setChgButton;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 新規ボタン押下時の処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void setAddNewBtnActnPerformed() {
        // IV-V1-2-1 削除開始
//        // 新規アラーム設定画面を開きます。
//        TermAlarmSetupCL frame = TermAlarmSetupCL.getInstance();
//        frame.receiveParameter(this, setValue());
//        frame.setVisible(true);
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 設定変更ボタン押下時の処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void setChgBtnActnPerformed() {
        // IV-V1-2-1 削除開始
//        選択された情報変更プロセスを行います。
//        infoModifyStart();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 設定削除ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設定削除ボタン
     */
    private BaseButton getSetDelButton() {
        // IV-V1-2-1 削除開始
        // if (setDelButton == null) {
        //     setDelButton = new BaseButton();
        //     setDelButton.setBounds(228, 523, 96, 25);
        //     setDelButton.setText("設定削除");
        //     setDelButton.addActionListener(new ActionListener() {
        //         public void actionPerformed(ActionEvent e) {
        //             // 激甚フラグをチェックします。
        //             if (isGekijin(paramCp.getWeOpcFlg())) {
        //                 return;
        //             }
        //             // CWK2-0073 SP 追加開始
        //             if (!checkUpperLimitValue()) {
        //                 showLimitErrorDialog();
        //                 return;
        //             }
        //             // CWK2-0073 SP 追加終了
        //             setDelBtnActnPerformed();
        //         }
        //     });
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return setDelButton;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 設定削除ボタン押下時の処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void setDelBtnActnPerformed() {
        // IV-V1-2-1 削除開始
//        //削除確認ログを出力します。
//        alamDelete();
        // IV-V1-2-1 削除開始
        
    }

    /**
     * <p>[概 要] チェック条件の対するダイアログを表示を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void alamDelete() {
        // IV-V1-2-1 削除開始
//        // CWK2-0057 MA 追加開始
//        // アラーム削除ダイアログが表示可能かを判定します。
//        if (deleteDialog != null && deleteDialog.isDisplayable()) {
//            if (MHH.isDebug()) {
//                MHH.debug("アラーム削除確認ダイアログは起動済みです。");
//            }
//            return;
//        }
//        // CWK2-0057 MA 追加終了
//        SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
//        // ダイアログを生成します。
//        // CWK2-0057 MA 修正開始
////        BaseDialog dialog = BaseDialog.createDialog(this,
////                        this.getTitle(),
////                        sdf.format(new Date()),
////                        DialogConstants.BUTTON_KIND_YESNO,
////                        DialogConstants.MESSAGE_KIND_QUESTION,
////                        DELETE_CONFIRM_DIALOG,
////                        DELETE_MESSAGE);
////        // ダイアログを表示します。
////        dialog.showDialog();
//        // ダイアログを生成します。
//        deleteDialog = BaseDialog.createDialog(this,
//                this.getTitle(),
//                sdf.format(new Date()),
//                DialogConstants.BUTTON_KIND_YESNO,
//                DialogConstants.MESSAGE_KIND_QUESTION,
//                DELETE_CONFIRM_DIALOG,
//                DELETE_MESSAGE);
//        // ダイアログを表示します。
//        deleteDialog.showDialog();
//        // CWK2-0057 MA 修正終了
//        dialogFlg = DIALOG_DELETE;
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] ダイアログのボタンが押下されたときのアクションを行います。</p>
     * <p>[詳 細] 何もしません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param answer ボタン押下結果
     */
    public void receiveDialogAnswer(int answer) {
        // IV-V1-2-1 削除開始
//        if (dialogFlg == DIALOG_DELETE && answer == DialogConstants.YES_OPTION) {
//            // 削除確認ダイアログで「YES」ボタンが押下された場合
//            // 削除プロセスを行います。
//            delProcess();
//        } else if (initFlg) {
//            // 初期表示フラグを設定します。
//            initFlg = false;
//            // 画面を閉じます。
//            closeActionPerformed();
//        }
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 閉じるボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 閉じるボタン
     */
    private BaseButton getCloseButton() {
        // IV-V1-2-1 削除開始
        // if (closeButton == null) {
        //     closeButton = new BaseButton();
        //     closeButton.setText("閉じる");
        //     closeButton.setLocation(900, 523);
        //     closeButton.addActionListener(new CloseButtonActionAdapter(this));
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return closeButton;
        return null;
    	// IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 対応番号のテキストフィルドを返します。</p>
     * <p>[詳 細]特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応番号テキストフィルド
     */
    private BaseTextField getSupportTxtFld() {
        // IV-V1-2-1 削除開始
        // if (supportNoTxtFld == null) {
        //     supportNoTxtFld = new BaseTextField();
        //     supportNoTxtFld.setBounds(88, 12, 80, 25);
        //     supportNoTxtFld.setEditable(false);
        //     supportNoTxtFld.setLimitLen(11, false);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return supportNoTxtFld;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] エリアのテキストフィルドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エリアテキストフィルド
     */
    private BaseTextField getAreaTxtFld() {
        // IV-V1-2-1 削除開始
        // if (areaTxtFld == null) {
        //     areaTxtFld = new BaseTextField();
        //     areaTxtFld.setBounds(88, 43, 80, 25);
        //     areaTxtFld.setEditable(false);
        //     areaTxtFld.setLimitLen(10, false);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return areaTxtFld;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 県域のテキストフィルドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域テキストフィルド
     */
    private BaseTextField getPreregiTxtFld() {
        // IV-V1-2-1 削除開始
        // if (preregiTxtFld == null) {
        //     preregiTxtFld = new BaseTextField();
        //     preregiTxtFld.setBounds(234, 43, 80, 25);
        //     preregiTxtFld.setEditable(false);
        //     preregiTxtFld.setLimitLen(10, false);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return preregiTxtFld;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] サービスセンタのテキストフィルドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタテキストフィルド
     */
    private BaseTextField getServcntTxtFld() {
        // IV-V1-2-1 削除開始
        // if (servcntTxtFld == null) {
        //     servcntTxtFld = new BaseTextField();
        //     servcntTxtFld.setBounds(440, 43, 145, 25);
        //     servcntTxtFld.setEditable(false);
        //     servcntTxtFld.setLimitLen(20, false);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return servcntTxtFld;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] ビルのテキストフィルドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルテキストフィルド
     */
    private BaseTextField getBillTxtFld() {
        // IV-V1-2-1 削除開始
//         if (billTxtFld == null) {
//             billTxtFld = new BaseTextField();
//             // CWK2-0149 FC 修正開始
// //            billTxtFld.setBounds(650, 43, 184, 25);
//             billTxtFld.setBounds(650, 43, 252, 25);
//             // CWK2-0149 FC 修正終了
//             billTxtFld.setEditable(false);
//             // CWK2-0149 FC 修正開始
// //            billTxtFld.setLimitLen(26, false);
//             billTxtFld.setLimitLen(40, false);
//             // CWK2-0149 FC 修正終了
//         }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return billTxtFld;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] フロアのテキストフィルドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フロアテキストフィルド
     */
    private BaseTextField getFloorTxtFld() {
        // IV-V1-2-1 削除開始
        // if (floorTxtFld == null) {
        //     floorTxtFld = new BaseTextField();
        //     floorTxtFld.setBounds(88, 74, 252, 25);
        //     floorTxtFld.setEditable(false);
        //     floorTxtFld.setLimitLen(40, false);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return floorTxtFld;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] 設備・号器のテキストフィルドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備・号器テキストフィルド
     */
    private BaseTextField getEquipTxtFld() {
        // IV-V1-2-1 削除開始
//         if (equipTxtFld == null) {
//             equipTxtFld = new BaseTextField();
//             // CWK2-0149 FC 修正開始
// //            equipTxtFld.setBounds(440, 74, 500, 25);
//             equipTxtFld.setBounds(440, 74, 522, 25);
//             // CWK2-0149 FC 修正終了
//             equipTxtFld.setEditable(false);
//             // CWK2-0149 FC 修正開始
// //            equipTxtFld.setLimitLen(80, false);
//             equipTxtFld.setLimitLen(85, false);
//             // CWK2-0149 FC 修正終了
//         }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return equipTxtFld;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] テーブルカラムヘッダのデータです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public static final String[][] TABLE_COLUMN_HEDAER = {
            {"選択" , "アラーム種別" , "アラーム名称" , "起動契機" , "解除契機" , "通知設定時間" , "通知内容"},
            {"" ,             "" ,            "" ,         "" ,        "" , "次回通知時間" ,        ""}};

    /**
     * テーブルカラムヘッダの数です。
     */
    private static final int TABLE_COLUMN_SIZE = TABLE_COLUMN_HEDAER[0].length;

    /**
     * データ追加時の改行数です。
     */
    private static final int INCREMENT_GAP = 4;

    /**
     * グループ化行数です。
     */
    private static final int ROW_GROUP_SIZE = 4;

    /**
     * <p>[概 要] テーブルを返します。</p>
     * <p>[詳 細] カラムヘッダの設定まで行ってください。</p>
     * <p>[備 考] 特にありません。</p>
     * @return テーブル
     */
    private BaseTable getTable() {
        // IV-V1-2-1 削除開始
        // if (table == null) {
        //     table = new BaseTable();
        //     createTable();
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return table;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] テーブルを返します。</p>
     * <p>[詳 細] カラムヘッダの設定まで行ってください。</p>
     * <p>[備 考] 特にありません。</p>
     * @return テーブル
     */
    private BaseTable getTable2() {
        // IV-V1-2-1 削除開始
        // if (table2 == null) {
        //     table2 = new BaseTable();
        //     createTable(table2);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return table2;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] テーブルを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void createTable() {
        // IV-V1-2-1 削除開始
//        createTable(table);
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] テーブルを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param target テーブル
     */
    private void createTable(BaseTable target) {
        // IV-V1-2-1 削除開始
//        // ヘッダ情報を取得します。
//        createTableHeader(target);
//        target.setEnabled(true);
//        target.setBounds(12, 111, 1000, 394);
//
//        // 行選択不可に設定します。
//        target.setSelectionPolicy(JCTableEnum.SELECT_NONE);
//
//        int rowCnt = TABLE_COLUMN_HEDAER.length;
//        int endRow   = rowCnt + dataTableLength;
//        while (rowCnt < endRow) {
//            rowCnt += ROW_GROUP_SIZE;
//        }
//
//        target.repaint();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] ヘッダーセルを結合します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void addSpannedRange() {
        // IV-V1-2-1 削除開始
//        addSpannedRange(table);
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] ヘッダーセルを結合します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param target テーブル
     */
    private void addSpannedRange(BaseTable target) {
        // IV-V1-2-1 削除開始
//        target.addSpannedRange(new JCCellRange(0, 0, 1, 0));
//        target.addSpannedRange(new JCCellRange(0, 1, 1, 1));
//        target.addSpannedRange(new JCCellRange(0, 2, 1, 2));
//        target.addSpannedRange(new JCCellRange(0, 3, 1, 3));
//        target.addSpannedRange(new JCCellRange(0, 4, 1, 4));
//        target.addSpannedRange(new JCCellRange(0, 6, 1, 6));
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] テーブルを返します。</p>
     * <p>[詳 細] カラムヘッダの設定まで行ってください。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void createTableHeader() {
        // IV-V1-2-1 削除開始
//        createTableHeader(table);
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] テーブルを返します。</p>
     * <p>[詳 細] カラムヘッダの設定まで行ってください。</p>
     * <p>[備 考] 特にありません。</p>
     * @param target テーブル
     */
    private void createTableHeader(BaseTable target) {
        // IV-V1-2-1 削除開始
//        target.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());
//        // ヘッダ行(複数行のヘッダをグループ化するためにBaseTableRowGroupを用いる)
//        BaseTableRowGroup columnHeader = new BaseTableRowGroup(TABLE_COLUMN_SIZE);
//
//        // ボーダーサイドです。
//        int cellBorderSide;
//
//        // セルスタイル激甚フラグをチェックします。
//        BaseCellStyle cellStyle;
//
//        // データ行激甚フラグをチェックします。
//        BaseTableRow tablerow;
//
//        for (int i = 0; i < TABLE_COLUMN_HEDAER.length; i++) {
//
//            // カラム数を指定して、行のインスタンスを作成します。
//            tablerow = new BaseTableRow(TABLE_COLUMN_SIZE);
//            // テーブル行の高さを設定します。
//            tablerow.setHeight(TABLE_ROW_HEIGHT);
//
//            for (int j = 0; j < TABLE_COLUMN_SIZE; j++) {
//
//                // データをセットします。
//                tablerow.setValueAt(TABLE_COLUMN_HEDAER[i][j], j);
//
//                // セルスタイルを作成し以下設定します。
//                cellStyle = new BaseCellStyle();
//
//                // カラムのボーダー設定変数です。
//                cellBorderSide = 0;
//                // 左右のボーダー有りを設定します。
//                cellBorderSide = cellBorderSide
//                            | JCTableEnum.BORDERSIDE_LEFT | JCTableEnum.BORDERSIDE_RIGHT;
//
//                if (i == 0) {
//                    // 上下のボーダー有りを設定します。
//                    cellBorderSide = cellBorderSide
//                                | JCTableEnum.BORDERSIDE_TOP;
//                    if (j == 0 || j == 1 || j == 2 || j == 3 || j == 4 || j == 6) {
//                        cellBorderSide = cellBorderSide
//                        | JCTableEnum.BORDERSIDE_BOTTOM;
//                    }
//                } if (i == 1) {
//                    cellBorderSide = cellBorderSide
//                                | JCTableEnum.BORDERSIDE_BOTTOM;
//                }
//
//                // カラムヘッダセルのボーダーサイド設定します。
//                cellStyle.setCellBorderSides(cellBorderSide);
//
//                // セルの編集不可に設定します。
//                cellStyle.setEditable(false);
//
//                // タイトルの位置を中央に設定。
//                cellStyle.setHorizontalAlignment(JCTableEnum.CENTER);
//                cellStyle.setVerticalAlignment(JCTableEnum.CENTER);
//
//                // スタイルをセットします。
//                tablerow.setCellStyleAt(cellStyle, j);
//            }
//
//            // 作成した行をヘッダーに設定します。
//            columnHeader.addTableRow(tablerow);
//        }
//
//        // カラムの幅を作成します。
//        int[] columnWidth = {36, 84, 190, 168, 84, 108,  310};
//        // テーブルにヘッダを追加します。
//        target.setColumnHeader(columnHeader, columnWidth);
//        addSpannedRange(target);
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概要]表示情報をテーブルデータに加工します。</p>
     * <p>[詳細]特にありません。</p>
     * <p>[備考]特にありません。</p>
     * @param sysResult 表示情報リスト
     * @param key 処理データ区分キー
     * @param level アラーム起動設定フラグ区分
     * @return returnValue
     */
    public String valueData(HashMap sysResult, String key, int level) {

        // IV-V1-2-1 削除開始
//         String returnValue = null;
//         int kubun = Integer.parseInt((String)sysResult.get(AlarmSetupListBO.SETLIST_A_ALM_KIDO_FLG));
//         String almSbt = (String)sysResult.get(AlarmSetupListBO.SETLIST_A_ALM_SBT);
//         if (almSbt == null) {
//             // ありえないのでとりあえずハイフン
//             returnValue = SComFomatter.FULL_HYPHEN;
//             return returnValue;
//         }
//         int iAlmSbt = new Integer(almSbt).intValue();
//         // 端末アラームの場合の設定
//         if (iAlmSbt == SBT_ALM) {
//             // 端末1行目はハイフンで、2行目以降は空文字
//             if (level == 0) {
//                 returnValue = SComFomatter.FULL_HYPHEN;
//             } else {
//                 returnValue = "";
//             }
//             return returnValue;
//         } else if (iAlmSbt == SBT_SYSTEM) {
//         // システムアラームの場合の設定
//             if (kubun == 1) {
//                 if (key.equals("kidoKeiyaku")) {
//                     if (level == 0) {
//                         if ((String)sysResult.get(AlarmSetupListBO.SETLIST_A_ALMKIDOUMEI) != null) {
//                             returnValue = (String)sysResult.get(AlarmSetupListBO.SETLIST_A_ALMKIDOUMEI);
//                         }
//                     } else if (level == 1) {
//                         if ((String)sysResult.get(AlarmSetupListBO.SETLIST_A_KEIHOUSBT_NM) != null) {
//                             returnValue = (String)sysResult.get(AlarmSetupListBO.SETLIST_A_KEIHOUSBT_NM);
//                         }
//                     } else if (level == 2) {
//                         if ((String)sysResult.get(AlarmSetupListBO.SETLIST_A_KEIHOU_NM) != null) {
//                             returnValue = (String)sysResult.get(AlarmSetupListBO.SETLIST_A_KEIHOU_NM);
//                         }
//                     } else if (level == 3) {
//                         returnValue = "";
//                     }
//                 } else if (key.equals("kaiJo")) {
//                     if (level == 0) {
//                         returnValue = "対応進捗";
//                     } else if (level == 1) {
//                         if ((String)sysResult.get(AlarmSetupListBO.SETLIST_A_SINCYOKU_E_NM) != null) {
//                             returnValue = (String)sysResult.get(AlarmSetupListBO.SETLIST_A_SINCYOKU_E_NM);
//                         }
//                     } else if (level == 2) {
//                        if ((String)sysResult.get(AlarmSetupListBO.SETLIST_A_ST_ED_E_FLG) != null) {
//                             returnValue = (String)sysResult.get(AlarmSetupListBO.SETLIST_A_ST_ED_E_FLG);
//                             if (((new Integer(returnValue).intValue())) == kaisi) {
//                                 returnValue = "開始";
//                             } else if (((new Integer(returnValue).intValue())) == kanryo) {
//                                 returnValue = "完了";
//                             }
//                        }
//                     } else if (level == 3) {
//                         returnValue = "";
//                     }
//                 }
//             }
//             if (kubun == 2) {
//                 if (key.equals("kidoKeiyaku")) {
//                     if (level == 0) {
//                         if ((String)sysResult.get(AlarmSetupListBO.SETLIST_A_ALMKIDOUMEI) != null) {
//                             returnValue = (String)sysResult.get(AlarmSetupListBO.SETLIST_A_ALMKIDOUMEI);
//                         }
//                     } else if (level == 1) {
//                         if ((String)sysResult.get(AlarmSetupListBO.SETLIST_A_KEIHOUSBT_NM) != null) {
//                             returnValue = (String)sysResult.get(AlarmSetupListBO.SETLIST_A_KEIHOUSBT_NM);
//                         }
//                     } else if (level == 2) {
//                         if ((String)sysResult.get(AlarmSetupListBO.SETLIST_A_KEIHOU_NM) != null) {
//                             returnValue = (String)sysResult.get(AlarmSetupListBO.SETLIST_A_KEIHOU_NM);
//                         }
//                     } else if (level == 3) {
//                         if ((String)sysResult.get(AlarmSetupListBO.SETLIST_A_KEIHO_SIST_NM) != null) {
//                             returnValue = (String)sysResult.get(AlarmSetupListBO.SETLIST_A_KEIHO_SIST_NM);
//                         }
//                     }
//                 } else if (key.equals("kaiJo")) {
//                     if (level == 0) {
//                         returnValue = "対応進捗";
//                     } else if (level == 1) {
//                         if ((String)sysResult.get(AlarmSetupListBO.SETLIST_A_SINCYOKU_E_NM) != null) {
//                             returnValue = (String)sysResult.get(AlarmSetupListBO.SETLIST_A_SINCYOKU_E_NM);
//                         }
//                     } else if (level == 2) {
//                         if ((String)sysResult.get(AlarmSetupListBO.SETLIST_A_ST_ED_E_FLG) != null) {
//                             returnValue = (String)sysResult.get(AlarmSetupListBO.SETLIST_A_ST_ED_E_FLG);
//                             if (((new Integer(returnValue).intValue())) == kaisi) {
//                                 returnValue = "開始";
//                             } else if (((new Integer(returnValue).intValue())) == kanryo) {
//                                 returnValue = "完了";
//                             }
//                         }
//                     } else if (level == 3) {
//                         returnValue = "";
//                     }
//                 }
//             }
//             if (kubun == 3) {
//                 if (key.equals("kidoKeiyaku")) {
//                     if (level == 0) {
//                         if ((String)sysResult.get(AlarmSetupListBO.SETLIST_A_ALMKIDOUMEI) != null) {
//                              returnValue = (String)sysResult.get(AlarmSetupListBO.SETLIST_A_ALMKIDOUMEI);
//                         }
//                     } else if (level == 1) {
//                         if ((String)sysResult.get(AlarmSetupListBO.SETLIST_A_KEIHOUSBT_NM) != null) {
//                             returnValue = (String)sysResult.get(AlarmSetupListBO.SETLIST_A_KEIHOUSBT_NM);
//                         }
//                     } else if (level == 2) {
//                         if ((String)sysResult.get(AlarmSetupListBO.SETLIST_A_KEIHOU_NM) != null) {
//                             returnValue = (String)sysResult.get(AlarmSetupListBO.SETLIST_A_KEIHOU_NM);
//                         }
//                     } else if (level == 3) {
//                         returnValue = "";
//                     }
//                 } else if (key.equals("kaiJo")) {
//                     if (level == 0) {
//                         returnValue = "対応進捗";
//                     } else if (level == 1) {
//                         if ((String)sysResult.get(AlarmSetupListBO.SETLIST_A_SINCYOKU_E_NM) != null) {
//                             returnValue = (String)sysResult.get(AlarmSetupListBO.SETLIST_A_SINCYOKU_E_NM);
//                         }
//                     } else if (level == 2) {
//                         if ((String)sysResult.get(AlarmSetupListBO.SETLIST_A_ST_ED_E_FLG) != null) {
//                             returnValue = (String)sysResult.get(AlarmSetupListBO.SETLIST_A_ST_ED_E_FLG);
//                             if (((new Integer(returnValue).intValue())) == kaisi) {
//                                 returnValue = "開始";
//                             } else if (((new Integer(returnValue).intValue())) == kanryo) {
//                                 returnValue = "完了";
//                             }
//                         }
//                     } else if (level == 3) {
//                         returnValue = "";
//                     }
//                 }
//             }
//             if (kubun == 4) {
//                 if (key.equals("kidoKeiyaku")) {
//                     if (level == 0) {
//                         if ((String)sysResult.get(AlarmSetupListBO.SETLIST_A_ALMKIDOUMEI) != null) {
//                             returnValue = (String)sysResult.get(AlarmSetupListBO.SETLIST_A_ALMKIDOUMEI);
//                         }
//                     } else if (level == 1) {
//                         if ((String)sysResult.get(AlarmSetupListBO.SETLIST_A_SINCYOKU_S_NM) != null) {
//                             returnValue = (String)sysResult.get(AlarmSetupListBO.SETLIST_A_SINCYOKU_S_NM);
//                         }
//                     } else if (level == 2) {
//                         if ((String)sysResult.get(AlarmSetupListBO.SETLIST_A_ST_ED_S_FLG) != null) {
//                             returnValue = (String)sysResult.get(AlarmSetupListBO.SETLIST_A_ST_ED_S_FLG);
//                             if (((new Integer(returnValue).intValue())) == kaisi) {
//                                   returnValue =  "開始";
//                             } else if (((new Integer(returnValue).intValue())) == kanryo) {
//                                  returnValue =  "完了";
//                             }
//                         }
//                     } else if (level == 3) {
//                         returnValue = "";
//                     }
//                 } else if (key.equals("kaiJo")) {
//                     if (level == 0) {
//                         returnValue = "対応進捗";
//                     } else if (level == 1) {
//                         if ((String)sysResult.get(AlarmSetupListBO.SETLIST_A_SINCYOKU_E_NM) != null) {
//                             returnValue = (String)sysResult.get(AlarmSetupListBO.SETLIST_A_SINCYOKU_E_NM);
//                         }
//                     } else if (level == 2) {
//                        if ((String)sysResult.get(AlarmSetupListBO.SETLIST_A_ST_ED_E_FLG) != null) {
//                             returnValue = (String)sysResult.get(AlarmSetupListBO.SETLIST_A_ST_ED_E_FLG);
//                             if (((new Integer(returnValue).intValue())) == kaisi) {
//                                 returnValue = "開始";
//                             } else if (((new Integer(returnValue).intValue())) == kanryo) {
//                                 returnValue = "完了";
//                             }
//                        }
//                     } else if (level == 3) {
//                         returnValue = "";
//                     }
//                 }
//             }
//         } else {
//             // その他の種別はありえない
//             returnValue = SComFomatter.FULL_HYPHEN;
//         }
//         // IV-V1-2-1 変更開始
// //        return returnValue;
//         return null;
//         // IV-V1-2-1 変更終了
//     }

//     /**
//      * <p>[概 要] テーブル1列目のチェックボックスを作成します。</p>
//      * <p>[詳 細] 特にありません。</p>
//      * <p>[備 考] 特にありません。</p>
//      * @return チェックボックス
//      */
//     private BaseCheckBox createCheckBox() {
//         // チェックボックスを作成します。
//         BaseCheckBox checkBox = new BaseCheckBox();
//         // チェックボックスを非選択状態に設定します。
//         checkBox.setSelected(false);
//         // チェックボックスを透明化に設定します。
//         checkBox.setOpaque(false);
//         //チェックボックスにアクションを追加します。
//         checkBox.addItemListener(new ItemListener() {
//             public void itemStateChanged(ItemEvent e) {
//                 changeCheckCount(e.getStateChange());
//             }
//         });
//         // サイズを設定します。
//         checkBox.setSize(20, 15);
//         // IV-V1-2-1 変更開始
// //        return checkBox;
//         return null;
//         // IV-V1-2-1 変更終了
//     }

//     /**
//      * <p>[概 要] 通知間隔を表示用に変換します。</p>
//      * <p>[詳 細] 特にありません。</p>
//      * <p>[備 考] 特にありません。</p>
//      * @param str DBから取得した通知時間(4桁数字)文字列
//      * @param orikaeFlg 繰り返し有効フラグ
//      * @return 表示用の通知時間
//      */
//     private String getFormattedInterval(String str, String orikaeFlg) {
//         String ret = "";
//         if (str != null && str.length() > 0) {
//             try {
//                 // 時間です。
//                 int hour = new Integer(str.substring(0, 2)).intValue();
//                 if (hour > 0) {
//                     ret += String.valueOf(hour) + "時間";
//                 }
//                 // 分です。
//                 int min = new Integer(str.substring(2, 4)).intValue();
//                 if (min > 0) {
//                     ret += min + "分";
//                 }
//                 // 繰り返し有効フラグによる表示形式。
//                 if (orikaeFlg != null && orikaeFlg.equals("1")) {
//                     ret += "毎";
//                 } else {
//                     ret += "後";
//                 }
//             } catch (NumberFormatException e) {
//                 // 数値変換エラー時は何もしない
//             }
//         }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return ret;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概 要] ヘッダ以外の行は、スパンレンジ（セルの結合情報）を初期化します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initializeSpannedRange() {
        // IV-V1-2-1 削除開始
//        // ヘッダの行数だけスタート行数に加えます。
//        int startRow = TABLE_COLUMN_HEDAER.length;
//        //Collection con = table.getSpannedRanges();
//        Collection con = getBufferTable().getSpannedRanges();
//        if (con != null) {
//            Iterator itr = con.iterator();
//            while (itr.hasNext()) {
//                JCCellRange range = ( JCCellRange )itr.next();
//                if (range.start_row >= startRow) {
//                    //table.removeSpannedRange(range);
//                    getBufferTable().removeSpannedRange(range);
//                }
//            }
//        }
        // IV-V1-2-1 削除終了
    }
    /**
     * <p>[概 要] バッファテーブルを返しますです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return バッファテーブル
     */
    private BaseTable getBufferTable() {

        // IV-V1-2-1 削除終了
        // BaseTable bufferTable;
        // if (table.isVisible()) {
        //     bufferTable = table2;
        // } else {
        //     bufferTable = table;
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return bufferTable;
        return null;
        // IV-V1-2-1 変更終了
    }

    /**
     * <p>[概要]表示情報をテーブルデータ表示します。</p>
     * <p>[詳細]特にありません。</p>
     * <p>[備考]特にありません。</p>
     * @param dataList 表示情報リスト
     */
    private void createTableData(ArrayList dataList) {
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
//        list = dataList;
//        bufferTable.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());
//        checkBoxList.clear();
//        // ボーダーサイドです。
//        int cellBorderSide = 0;
//        // セルスタイルです。
//        BaseCellStyle cellStyle = null;
//        // 明細行グループを生成します。
//        BaseTableRowGroup columnData = null;
//        // データ行です。
//        BaseTableRow tablerow = null;
//        // 検索データを取得します。
//        HashMap sysResult = new HashMap();
//        // ヘッダ以外の行の場合は、スパンレンジ（セルの結合情報）を削除（初期化）します。
//        initializeSpannedRange();
//
//        ArrayList tableRows = new ArrayList();
//
//        // 取得行データを4行で表示します。
//        for (int i = 0; i < (list.size() * 4); i++) {
//            if (i % 4 == 0) {
//                sysResult = (HashMap)list.get(i / 4);
//                // 明細行グループを初期化します。
//                columnData = new BaseTableRowGroup(TABLE_COLUMN_SIZE, ROW_GROUP_SIZE, INCREMENT_GAP);
//            }
//            // カラム数を指定して、行のインスタンスを作成します。
//            tablerow = new BaseTableRow(TABLE_COLUMN_SIZE);
//
//            for (int j = 0; j < TABLE_COLUMN_SIZE; j++) {
//                // データをセットします。
//                if (j == 0 && columnData.getGroupRowCount() == 0) {
//                    // チェックボックスを作成します。
//                    BaseCheckBox checkBox = createCheckBox();
//                    // チェックボックスをリストに格納します。
//                    checkBoxList.add(checkBox);
//                    // パネルをアイテムに設置します。
//                    tablerow.setValueAt(checkBox, j);
//                }
//
//                // 通知内容をセットします。
//                String[] naiyo = null;
//                if (sysResult.get(AlarmSetupListBO.SETLIST_A_TUCHI_NM) != null) {
//                    naiyo = StringSplitter.split((String)sysResult.get(AlarmSetupListBO.SETLIST_A_TUCHI_NM), 50, nr);
//                }
//
//                if (i % 4 == 0) {
//                    if (j == 1) {
//                        //アラーム種別を表示します。
//                        String sbtCd = (String)sysResult.get(AlarmSetupListBO.SETLIST_A_ALM_SBT);
//                        if (sysResult.get(AlarmSetupListBO.SETLIST_A_ALM_SBT) != null) {
//                            int almKindFlg = new Integer(sbtCd).intValue();
//                            if (almKindFlg == SBT_ALM) {
//                                tablerow.setValueAt("端末", j);
//                            } else if (almKindFlg == SBT_SYSTEM) {
//                                tablerow.setValueAt("システム", j);
//                            }
//                        }
//                     } else if (j == 2) {
//                         //アラーム名称を表示します。
//                         if (sysResult.get(AlarmSetupListBO.SETLIST_A_ALM_NM) != null) {
//                             tablerow.setValueAt(sysResult.get(AlarmSetupListBO.SETLIST_A_ALM_NM), j);
//                         }
//                     } else if (j == 3) {
//                         //アラーム起動設定内容します。(起動契約１行目)
//                         tablerow.setValueAt(valueData(sysResult, "kidoKeiyaku", i % 4) , j);
//                     } else if (j == 4) {
//                         //解除契機を表示します。(解除契機の１行目)
//                         tablerow.setValueAt(valueData(sysResult, "kaiJo", i % 4) , j);
//                     } else if (j == 5) {
//                         //通知時間(通知設定時間１行目)を表示します。
//                         if (sysResult.get(AlarmSetupListBO.SETLIST_A_TUCHI_INTVAL) != null) {
//                             // 通知間隔を取得します。
//                             String tuchiIntval = (String)sysResult.get(AlarmSetupListBO.SETLIST_A_TUCHI_INTVAL);
//                             if (tuchiIntval != null && tuchiIntval.length() > 0) {
//                                 // 繰り返し有効フラグを取得します。
//                                 String orikaeFlg = (String)sysResult.get(AlarmSetupListBO.SETLIST_A_ORIKAE_FLG);
//                                 // テーブルに追加します。
//                                 tablerow.setValueAt(getFormattedInterval(tuchiIntval, orikaeFlg), j);
//                             }
//                         // CWK2-0076FC 追加開始
//                         } else {
//                             // 端末アラームかつ、通知間隔の設定が無い場合は、時間指定とし、
//                             // 通知設定時間に次回通知時間を設定する。
//                             String sbtCd = (String)sysResult.get(AlarmSetupListBO.SETLIST_A_ALM_SBT);
//                             if (sbtCd != null && Integer.parseInt(sbtCd) == SBT_ALM
//                                     && sysResult.get(AlarmSetupListBO.SETLIST_A_TUCHI_INTVAL) == null) {
//
//                                 if (sysResult.get(AlarmSetupListBO.SETLIST_A_TUCHI_MTM) != null) {
//                                     String time = (String)sysResult.get(AlarmSetupListBO.SETLIST_A_TUCHI_MTM);
//                                     tablerow.setValueAt(time.substring(0, 4) + "/" + time.substring(5, 7)
//                                             + "/" + time.substring(8, 16), j);
//                                 }
//
//                             }
//                         // CWK2-0076FC 追加終了
//                         }
//                     } else if (j == 6) {
//                         // 通知内容を表示します。
//                         if (naiyo != null && naiyo.length > 0) {
//                             tablerow.setValueAt(naiyo[0], j);
//                         }
//                      } else if (j > 0) {
//                          tablerow.setValueAt("", j);
//                      }
//                 } else if (i % 4 == 1) {
//                     if (j == 3) {
//                         // アラーム起動設定内容を表示します。(起動契約2行目)
//                         tablerow.setValueAt(valueData(sysResult, "kidoKeiyaku", i % 4) , j);
//                     } else if (j == 4) {
//                         // 解除契機を表示します。(解除契機の2行目)
//                         tablerow.setValueAt(valueData(sysResult, "kaiJo", i % 4) , j);
//                     } else if (j == 5) {
//                         // 次回通知時間を表示します。
//                         // CWK2-0076FC 追加開始
//                         if (sysResult.get(AlarmSetupListBO.SETLIST_A_TUCHI_INTVAL) != null) {
//                         // CWK2-0076FC 追加終了
//                             if (sysResult.get(AlarmSetupListBO.SETLIST_A_TUCHI_MTM) != null) {
//                                 String time = (String)sysResult.get(AlarmSetupListBO.SETLIST_A_TUCHI_MTM);
//                                 tablerow.setValueAt(time.substring(0, 4) + "/" + time.substring(5, 7)
//                                         + "/" + time.substring(8, 16), j);
//                             }
//                         // CWK2-0076FC 追加開始
//                         }
//                         // CWK2-0076FC 追加終了
//                     } else if (j == 6) {
//                         // 通知内容を表示します。
//                         if (naiyo != null && naiyo.length > 1) {
//                             tablerow.setValueAt(naiyo[1], j);
//                         }
//                     } else if (j > 0) {
//                         tablerow.setValueAt("　", j);
//                     }
//                 } else if (i % 4 == 2) {
//                     if (j == 3) {
//                         // アラーム起動設定内容を表示します。(起動契約3行目)
//                         tablerow.setValueAt(valueData(sysResult, "kidoKeiyaku", i % 4), j);
//                     } else if (j == 4) {
//                         // 解除契機を表示を表示します。(解除契機の3行目)
//                         tablerow.setValueAt(valueData(sysResult, "kaiJo", i % 4), j);
//                     } else if (j == 6) {
//                         // 通知内容を表示します。
//                         if (naiyo != null && naiyo.length > 2) {
//                             tablerow.setValueAt(naiyo[2], j);
//                         }
//                     } else if (j > 0) {
//                         tablerow.setValueAt("　", j);
//                     }
//                 } else if (i % 4 == 3) {
//                     if (j == 3) {
//                         //アラーム起動設定内容を表示します。(起動契約4行目)
//                         tablerow.setValueAt(valueData(sysResult, "kidoKeiyaku", i % 4) , j);
//                     } else if (j == 4) {
//                         // 解除契機を表示を表示します。(解除契機の4行目)
//                         tablerow.setValueAt(valueData(sysResult, "kaiJo", i % 4), j);
//                     } else if (j == 6) {
//                         // 通知内容を表示します。
//                         if (naiyo != null && naiyo.length > 3) {
//                             tablerow.setValueAt(naiyo[3], j);
//                         }
//                     } else if (j > 0) {
//                         tablerow.setValueAt("　", j);
//                     }
//                 }
//
//                 // セルスタイルを作成し以下を設定します。
//                 cellStyle = new BaseCellStyle();
//                 // カラムのボーダー設定変数
//                 cellBorderSide = 0;
//                 cellBorderSide = cellBorderSide
//                                     | JCTableEnum.BORDERSIDE_LEFT | JCTableEnum.BORDERSIDE_RIGHT;
//
//                 // 4の倍数行目なら下ボーダー有りに設定します。
//                 if (columnData.getGroupRowCount() == (ROW_GROUP_SIZE - 1)) {
//                     cellBorderSide = cellBorderSide
//                                     | JCTableEnum.BORDERSIDE_BOTTOM;
//                 } else if (columnData.getGroupRowCount() == 0 && i != 0) {
//                     cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_TOP;
//                 }
//
//                 // ボーダーサイド設定します。
//                 cellStyle.setCellBorderSides(cellBorderSide);
//                 // セルの編集可不可を設定します。
//                 if (j == 0 && columnData.getGroupRowCount() == 0) {
//                     // チェックボックスの場合はセルの編集を可能にします。
//                     cellStyle.setEditable(true);
//                     //チェックボックスの場合スタイルを再設定（セル結合を考慮）
//                     cellBorderSide = 0;
//                     cellBorderSide = cellBorderSide
//                     | JCTableEnum.BORDERSIDE_LEFT
//                     | JCTableEnum.BORDERSIDE_RIGHT
//                     | JCTableEnum.BORDERSIDE_BOTTOM
//                     | JCTableEnum.BORDERSIDE_TOP;
//                     cellStyle.setCellBorderSides(cellBorderSide);
//
//                 } else {
//                     // チェックボックス以外の場合はセルの編集を不可にします。
//                     cellStyle.setEditable(false);
//                 }
//                 // セル内のレイアウトを設定します。
//                 cellStyle.setVerticalAlignment(BaseLabel.LEFT);
//                 // スタイルをセットします。
//                 tablerow.setCellStyleAt(cellStyle, j);
//            }
//            columnData.addTableRow(tablerow);
//            if (i % 4 == 3) {
//                // テーブルに追加します。
//                tableRows.add(columnData);
//            }
//        }
//        bufferTable.addTableRowGroups(tableRows);
//
//        // 明細部の結合です。
//        // ヘッダの行数だけスタート行数に加えます。
//        int startRow = TABLE_COLUMN_HEDAER.length;
//        int endRow = 0;
//        // 行グループの件数分繰り返す
//        for (int i = 0; i < checkBoxList.size(); i++) {
//            endRow = startRow + INCREMENT_GAP - 1;
//            // 結合を設定します。
//            bufferTable.addSpannedRange(new JCCellRange(startRow, 0, endRow, 0));
//            // スタート行数に行グループの行数を加えます。
//            startRow += bufferTable.getTableRowGroup(i).getGroupRowCount();
//        }
//        viewTable.setVisible(false);
//        bufferTable.setVisible(true);
//        viewTable.removeAllData();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] チェックボックス選択個数を更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param state チェックボックス選択区分
     */
    private void changeCheckCount(int state) {
        // IV-V1-2-1 削除開始
//        // チェックボックス選択区分の判定をします。
//        if (state == ItemEvent.SELECTED) {
//            // 選択の場合です。
//            checkCount++;
//        } else {
//            // 非選択の場合です。
//            checkCount--;
//        }
//        // ボタン制御を行います。
//        buttonController();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] ボタンの有効・無効の制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void buttonController() {
        // IV-V1-2-1 削除開始
//        if (checkCount > 1) {
//            getNewSetButton().setEnabled(true);
//            getSetChagButton().setEnabled(false);
//            getSetDelButton().setEnabled(true);
//        } else if (checkCount == 1) {
//            getNewSetButton().setEnabled(true);
//            getSetChagButton().setEnabled(true);
//            getSetDelButton().setEnabled(true);
//        } else {
//            getNewSetButton().setEnabled(true);
//            getSetChagButton().setEnabled(false);
//            getSetDelButton().setEnabled(false);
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
        // IV-V1-2-1 削除開始
//        if ((opcSbtCd == OpsSbtCdConstants.EAST
//            && ClientCommonInfo.getInstance().getEastOpcSvreFlag() == GekijinFlgConstants.CHANGE_DELIVERY)
//            || (opcSbtCd == OpsSbtCdConstants.WEST
//                && ClientCommonInfo.getInstance().getWestOpcSvreFlag() == GekijinFlgConstants.CHANGE_DELIVERY)) {
//            SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
//            BaseDialog dialog = BaseDialog.createDialog(this,
//                    this.getTitle(),
//                    sdf.format(new Date()),
//                    DialogConstants.BUTTON_KIND_OK,
//                    DialogConstants.MESSAGE_KIND_ERROR,
//                    "CZ00116");
//
//            // ダイアログを表示します。
//            dialog.showDialog();
//            dialogFlg = DIALOG_GEKIJIN;
//            return true;
//        }
        // IV-V1-2-1 削除終了
        return false;
    }

    /**
     * <p>[概 要] リクエストBOに値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param desisionType メッセージＩＤ
     * @return リクエストメッセージ
     */
    AbstractSupportRequestMsgBO getRequest(int desisionType) {

        // IV-V1-2-1 削除開始
//         // 返却用リクエストメッセージです。
//         AbstractSupportRequestMsgBO request = null;
//         ClientCommonInfo comm = ClientCommonInfo.getInstance();

//         // 実行する機能により作成するBOを切り替えます。
//         if (desisionType == AbstractSupportRequestMsgBO.DESISION_TYPE_P_1) {

//             // 初期処理の場合です。
//             // リクエストＢＯを作成します。
//             req = new AlarmSetupListBO();

//             // 処理分岐区分を設定します。
//             req.setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_1);
//             req.setTaiouId(paramCp.getTaiouId());
//             req.setTermId(comm.getTermId());
//             request = req;

//             // コンポーネントの状態を初期化します。
//             initializeComponent();

//         } else {
//             // 選択された項目の削除の場合です。
//             // リクエストＢＯを作成します。
//             req = new AlarmSetupListBO();
//             // CWK2-0030 MA 修正開始
// //            HashMap sysResult = new HashMap();
// //            ArrayList delAlmIdList = new ArrayList();
// //            for (int i = 0; i < checkBoxList.size(); i++) {
// //                 String id = null;
// //                // チェックされたレコードの場合です。
// //                if (((BaseCheckBox)checkBoxList.get(i)).isSelected()) {
// //                    sysResult = (HashMap)list.get(i);
// //                    id = (String)sysResult.get(AlarmSetupListBO.SETLIST_A_ALMS_ID);
// //                    delAlmIdList.add(id);
// //
// //                    // アラーム設定画面を削除
// //                    TermAlarmSetupCL.removeInstance(Long.parseLong(id));
// //                }
// //            }
//             HashMap sysResult = null;
//             List almDelInfoList = new ArrayList();
//             for (int i = 0; i < checkBoxList.size(); i++) {
//                 // チェックされていないレコードの場合、次のレコードを読みます。
//                 if (!((BaseCheckBox)checkBoxList.get(i)).isSelected()) {
//                     continue;
//                 }
//                 sysResult = (HashMap)list.get(i);
//                 // 削除情報の設定を行います。
//                 SComAlarmDelInfoBO delInfo = new SComAlarmDelInfoBO();
//                 delInfo.setAlmId((String)sysResult.get(AlarmSetupListBO.SETLIST_A_ALMS_ID));
//                 delInfo.setAlmNm((String)sysResult.get(AlarmSetupListBO.SETLIST_A_ALM_NM));
//                 delInfo.setAlmSbt((String)sysResult.get(AlarmSetupListBO.SETLIST_A_ALM_SBT));
//                 almDelInfoList.add(delInfo);

//                 // アラーム設定画面を削除
//                 TermAlarmSetupCL.removeInstance(Long.parseLong(delInfo.getAlmId()));
//             }
//             // CWK2-0030 MA 修正終了
//             // 対応IDをセットします。
//             req.setTaiouId(paramCp.getTaiouId());
//             req.setTermId(comm.getTermId());
//             // アラームリスト格納します。
//             // CWK2-0030 MA 修正行
// //            req.setAlmIdList(delAlmIdList);
//             req.setAlarmDelInfoList(almDelInfoList);
//             // 処理分岐区分格納します。
//             req.setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_2);
//             request = req;
//         }
//         // 東西ＯＰＣ識別ＣＤ格納します。
//         request.setOpcSbtCd(paramCp.getWeOpcFlg());

//         // 送信元機能ID格納します。
//         request.setSenderFunctionId(FUNCTION_ID);
//         // 送信元機能名格納します。
//         request.setSenderFunctionName(this.getTitle());
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return request;
        return null;
        // IV-V1-2-1 変更終了
    }

    // CWK2-0073 SP 追加開始
    /**
     * <p>[概 要] 上限値チェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return チェック結果
     */
    private boolean checkUpperLimitValue() {
        // IV-V1-2-1 削除開始
//        int selection = 0;
//        boolean[] idx = getSelectedIndex();
//        for (int i = 0; i < idx.length; i++) {
//            if (idx[i]) {
//                selection++;
//            }
//        }
//        if (MHH.isDebug()) {
//            MHH.debug("選択数 = " + selection);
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
//        if (selection > limit) {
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
//        // 選択数の上限値を取得
//        String limit = AdhocConfigMap.get(AdhocConfigMapKeys.SELECT_UPPER_LIMIT_VALUE);
//        if (limit == null) {
//            limit = String.valueOf(DEFAULT_SELECT_UPPER_LIMIT);
//        }
//        SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
//
//        BaseDialog errorDialog = BaseDialog.createDialog(this,
//                this.getTitle(),
//                sdf.format(new Date()),
//                DialogConstants.BUTTON_KIND_OK,
//                DialogConstants.MESSAGE_KIND_WARNING,
//                SELECT_UPPER_LIMIT_ERROR,
//                new String[]{limit});
//
//        errorDialog.showDialog();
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
        // boolean[] selList = new boolean[checkBoxList.size()];
        // for (int i = 0; i < checkBoxList.size(); i++) {
        //     BaseCheckBox checkBox = (BaseCheckBox) checkBoxList.get(i);
        //     selList[i] = checkBox.isSelected();
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return selList;
        return null;
        // IV-V1-2-1 変更終了
    }
    // CWK2-0073 SP 追加終了
}

/*
 * $Log: AlarmSetupListCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */