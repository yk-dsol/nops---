package jp.co.ntt_f.ops.client.support.support.makeropen.makeropensetuplist;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.swing.SwingUtilities;

import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
//CWK2-0070SP 追加開始
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
//CWK2-0070SP 追加終了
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
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.support.base.AbstractSupportFrame;
import jp.co.ntt_f.ops.client.support.common.IMessageReceiver;
import jp.co.ntt_f.ops.client.support.common.IParameterReceiver;
import jp.co.ntt_f.ops.client.support.common.SComEventThread;
import jp.co.ntt_f.ops.client.support.common.SComFomatter;
import jp.co.ntt_f.ops.client.support.common.SortUtil;
import jp.co.ntt_f.ops.client.support.support.makeropen.allmakerlist.AllMakerListCL;
import jp.co.ntt_f.ops.client.support.support.makeropen.allmakerlist.AllMakerListCP;
import jp.co.ntt_f.ops.client.support.support.makeropen.allmakerlist.IAllMakerListCallBack;
import jp.co.ntt_f.ops.client.support.support.supportbasic.common.SupportBasicMakerRelatedCP;
import jp.co.ntt_f.ops.client.support.support.supportbasic.supportinfo.SupportInfoCL;
import jp.co.ntt_f.ops.client.support.support.supportbasic.supportinfolist.SupportInfoListCL;
import jp.co.ntt_f.ops.client.support.support.supportbasic.supportinfosrchlist.SupportInfoSrchListCL;
import jp.co.ntt_f.ops.client.support.support.supportbasic.supportoutofareainfolist.MonitorOutAreaMainSupportInfoListCL;
//CWK2-0083PT2 削除
//import jp.co.ntt_f.ops.client.support.support.troublecard.troublecardlist.TroubleCardListCL;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.JohoSbtFlgConstants;
//CWK2-0083PT2 追加
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.support.common.AbstractSupportRequestMsgBO;
import jp.co.ntt_f.ops.message.cs.support.makeropen.makeropensetuplist.MakerOpenSetupChangeBO;
import jp.co.ntt_f.ops.message.cs.support.makeropen.makeropensetuplist.MakerOpenSetupListBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

// IV-V1-2-1 削除行
// import com.klg.jclass.table.JCTableEnum;

/**
 * <p>[概 要] メーカ公開一覧画面です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[履 歴] 2006/03/10 CWK2-0166PT 対応。
 *    　　　　2006/04/17 CWK2-0070SP対応。
 *            2006/06/03 CWK2-0083PT2 対応。
 *            2006/06/15 CWK2-0154 PT2 対応。
 *            2026/02/13 IV-V1-2-1 削除。
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1, WebLogic 14.1.2</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 遠藤 充浩 初版
 * @author 2006/03/10 内海 淳 CWK2-0166PT 対応
 * @author 2006/04/17 中村 哲也 CWK2-0070SP対応
 * @author 2006/06/03 内海 淳 CWK2-0083PT2 対応
 * @author 2006/06/15 武正 貴嗣 CWK2-0154 PT2 対応
 * @author 2026/02/13 久保田 萌実 IV-V1-2-1 削除
 */
public class MakerOpenSetupListCL extends AbstractSupportFrame implements
        IMessageReceiver, IParameterReceiver, IAllMakerListCallBack {

    /**
     * 実行区分：通常です。
     */
    private static final int EXEC_KBN_NORMAL = 0;
    /**
     * 実行区分：初期表示です。
     */
    private static final int EXEC_KBN_INIT = 1;
    /**
     * 実行区分です。
     */
    private int execKbn = EXEC_KBN_NORMAL;

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MakerOpenSetupListCL.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    //CWK2-0083PT2 修正開始
    //// CWK2-0070SP 追加開始
    ///**
    // * デバッグログを出力するための MessageHandlingHelper です。
    // */
    //private static final MessageHandlingHelper MHH
    //    = MessageHandlerUtil.getMessageHandlingHelper(TroubleCardListCL.class);
    //// CWK2-0070SP 追加終了
    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(MakerOpenSetupListCL.class);
    //CWK2-0083PT2 修正終了

    /**
     * 画面IDです。
     */
    private static final String FUNCTION_ID = "F050100";

    /**
     * 画面名です。
     */
    private static final String FUNCTION_NAME = "メーカ公開設定一覧";

    /**
     * 検索結果がゼロ件だった場合のメッセージIDです。
     */
    private static final String SEARCH_RESULT_ZERO = "CZ00013";

    // CWK2-0070SP 追加開始
    /**
     * 選択数上限値エラーのメッセージＩＤです。
     */
    private static final String SELECT_UPPER_LIMIT_ERROR = "CF00001";

    /**
     * 選択できる上限値のデフォルト値です。
     */
    private static final int DEFAULT_SELECT_UPPER_LIMIT = 500;
    // CWK2-0070SP 追加終了

    // CWK2-0154 PT2 追加開始
    /**
     * 他端末で対応基本情報が削除された場合のメッセージＩＤです。
     */
    private static final String NO_TAIOUID_ERR_MESSAGE = "CZ00121";

    /**
     * 他端末で対応基本情報が削除された場合のフラグです。
     */
    private boolean noTaiouIdFlg = false;
    // CWK2-0154 PT2 追加終了

    /**
     * ダイアログです。
     */
    private BaseDialog dialog = null;

    /**
     * コンテントペインです。
     */
    private BasePanel baseContentPane = null;

    /**
     * 対応番号ラベルです。
     */
    private BaseLabel taiouNoLabel = null;
    /**
     * 対応番号テキストフィールドです。
     */
    private BaseTextField taiouNoTextField = null;
    /**
     * エリアラベルです。
     */
    private BaseLabel areaLabel = null;
    /**
     * エリアテキストフィールドです。
     */
    private BaseTextField areaTextField = null;
    /**
     * 県域ラベルです。
     */
    private BaseLabel kenikiLabel = null;
    /**
     * 県域テキストフィールドです。
     */
    private BaseTextField kenikiTextField = null;
    /**
     * サービスセンタラベルです。
     */
    private BaseLabel scLabel = null;
    /**
     * サービスセンタテキストフィールドです。
     */
    private BaseTextField scTextField = null;
    /**
     * ビルラベルです。
     */
    private BaseLabel billLabel = null;
    /**
     * ビルテキストフィールドです。
     */
    private BaseTextField billTextField = null;
    /**
     * フロアラベルです。
     */
    private BaseLabel floorLabel = null;
    /**
     * フロアテキストフィールドです。
     */
    private BaseTextField floorTextField = null;
    /**
     * 設備・号器ラベルです。
     */
    private BaseLabel setubiGokiLabel = null;
    /**
     * 設備・号器テキストフィールドです。
     */
    private BaseTextField setubiGokiTextField = null;
    /**
     * 公開ボタンです。
     */
    private BaseButton publishButton = null;
    /**
     * 解除ボタンです。
     */
    private BaseButton releaseButton = null;
    /**
     * 検索ボタンです。
     */
    private BaseButton searchButton = null;
    /**
     * 閉じるボタンです。
     */
    private BaseButton closeButton = null;
    /**
     * チェックボックス選択個数です。
     */
    private int checkCount = 0;
    /**
     * チェックボックス格納リストです。
     */
    private List checkBoxList = new ArrayList();

    /**
     * テーブルです。
     */
    private BaseTable table;

    /**
     * テーブル（バッファ用）です。
     */
    private BaseTable table2;

    /**
     * テーブルカラムヘッダです。
     */
    public static final String[][] TABLE_COLUMN_HEDAER = {
            {"選択", "メーカ名", "公開状態"}};

    /**
     * １行の高さです。
     */
    private static final int ROW_HEIGHT = 21;
    /**
     * ヘッダ部の１行の高さです。
     */
    private static final int HEADER_ROW_HEIGHT = 21;

    /**
     * テーブルカラムヘッダの数です。
     */
    private static final int TABLE_COLUMN_SIZE = TABLE_COLUMN_HEDAER[0].length;

    /**
     * テーブルの幅です。
     */
    private static final int TABLE_WIDTH = 323;

    /**
     * 行グループのサイズです。
     */
    private static final int ROW_GROUP_SIZE = 2;

    /**
     * 表示可能最大行数です。
     */
    private static final int MAX_TABLE_ROW  = 10;

    /**
     * データ追加時の改行数です。
     */
    private static final int INCREMENT_GAP = 1;

    /**
     * 前画面からのパラメータです。
     */
    private MakerOpenSetupListCP cp;

    /**
     * 前画面のインスタンスです。
     */
    private AbstractFrame parentFrame;

    /**
     * 検索実行時のレスポンスＢＯです。
     */
    private MakerOpenSetupListBO res;

    /**
     * 関連付けモード時、既に公開済みとみなすメーカ情報を保持します。
     */
    private List publishedMakerList = new ArrayList();

    /**
     * 画面起動後公開・解除ボタンが押下されたかを保持するフラグです（true:変更あり、false:変更なし）。
     */
    private boolean bStatusUpdateFlg = false;

    /**
     * <p>[概 要] ダイアログのボタン押下結果を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param answer ボタン押下結果
     */
    public void receiveDialogAnswer(int answer) {
        // IV-V1-2-1 削除開始
//        if (execKbn == EXEC_KBN_INIT) {
//            execKbn = EXEC_KBN_NORMAL;
//            closeActionPerformed();
//        // CWK2-0154 PT2 修正開始
////        }
//        // 他端末により対応基本情報が削除されていた場合は、画面を消去します。
//        } else if (noTaiouIdFlg) {
//            noTaiouIdFlg = false;
//            closeActionPerformed();
//        }
//        // CWK2-0154 PT2 修正終了
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 前画面のインスタンスとパラメータを受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParentFrame 前画面のインスタンス
     * @param parameter 前画面から受け取った画面間パラメータ
     */
    public void receiveParameter(AbstractFrame newParentFrame, Object parameter) {
        // IV-V1-2-1 削除開始
//        if (newParentFrame != null) {
//            // 呼び出し元フレームを格納
//            parentFrame = newParentFrame;
//            // 呼び出し元フレームをロックする
//            parentFrame.setEnabled(false);
//        }
//        receiveParameter(parameter);
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 前画面からパラメータを受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param parameter 前画面から受け取った画面間パラメータ
     */
    public void receiveParameter(Object parameter) {
         // IV-V1-2-1 削除開始
//         if (parameter != null) {
//            // 画面間パラメータを格納
//            cp = (MakerOpenSetupListCP)parameter;
//            // コンポーネントに値を設定
//            setComponentValue();
//        }
//
//        /*
//         * 関連付けモードだった場合、かつ対応情報登録からのコールバックがあるならば、公開済みメーカ設定する。
//         */
//        if (cp.getReturnCallBackCP() != null && cp.getKidoMode() == MakerOpenSetupListCP.KIDO_FLG_RELATION) {
//            // 対応情報登録画面からのコールバックがある場合
//
//            SupportBasicMakerRelatedCP taiouCallBack = cp.getReturnCallBackCP();
//            // CP格納用配列を作成
//            String[] makerNmArray = taiouCallBack.getMakerNm();
//            int[] makerCdArray = taiouCallBack.getMakerCd();
//
//            // 公開済みのメーカを保持するリスト
//            List callBackInfo = new ArrayList();
//            // コールバックの件数分ループする
//            for (int arrayCnt = 0; arrayCnt < makerCdArray.length; arrayCnt++) {
//                Map record = new HashMap();
//                record.put(MakerOpenSetupListBO.MAKER_CD_KEY,      Integer.toString(makerCdArray[arrayCnt]));
//                record.put(MakerOpenSetupListBO.MAKER_NM_KEY,      makerNmArray[arrayCnt]);
//                record.put(MakerOpenSetupListBO.PUBLISH_STATE_KEY, "1");
//                callBackInfo.add(record);
//            }
//            publishedMakerList = callBackInfo;
//        }
//        bStatusUpdateFlg = false; //初期状態false：変更なしに設定
//
//        // 検索を実行
//        initialSearch();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 画面間パラメータを各コンポーネントに設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void setComponentValue() {
        // IV-V1-2-1 削除開始
//        taiouNoTextField.setText(SComFomatter.n2HalfDisp(cp.getTaiouNo()));
//        areaTextField.setText(SComFomatter.n2FullDisp(cp.getArea()));
//        kenikiTextField.setText(SComFomatter.n2FullDisp(cp.getKeniki()));
//        scTextField.setText(SComFomatter.n2FullDisp(cp.getSc()));
//        billTextField.setText(SComFomatter.n2FullDisp(cp.getBill()));
//        //CWK2-0166PT 追加
//        floorTextField.setText(SComFomatter.n2HalfDisp(cp.getFloor()));
//        //CWK2-0083PT2 修正開始
//        //setubiGokiTextField.setText(StringUtil.rightPadding(SComFomatter.n2FullDisp(cp.getSetubi()), " ", 61) + cp.getGoki());
//        // 設備名称 + 号器の編集
//        int intGoki = cp.getGoki();
//        String goki;
//        if (intGoki == NullValueConstants.INT_NULL) {
//            goki = "";
//        } else {
//            goki = Integer.toString(intGoki);
//        }
//        setubiGokiTextField.setText(StringUtil.rightPadding(cp.getSetubi(), " ", 61)
//                + " " + StringUtil.leftPadding(goki, " ", 4));
//        //CWK2-0083PT2 修正終了
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 画面終了時に呼ばれます。</p>
     * <p>[詳 細] 画面終了処理の前に、画面生成時に登録した CS 間メッセージのリスナーを削除します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void closeActionPerformed() {
         // IV-V1-2-1 削除開始
//        if (cp.getKidoMode() == MakerOpenSetupListCP.KIDO_FLG_RELATION) {
//            // 関連付けモードの場合呼び元画面にCPを返す
//
//            // チェックされたレコードのリストを作成
//            List selectedList = new ArrayList();
//            List lst = res.getResult();
//            for (int i = 0; i < checkBoxList.size(); i++) {
//                // 関連付け、関連解除フラグの設定
//                String publishState = (String)((Map)lst.get(i)).get(MakerOpenSetupListBO.PUBLISH_STATE_KEY);
//                if (publishState.equals(Integer.toString(JohoSbtFlgConstants.FLAG_ON))) {
//                    // 登録用レコードリストに追加
//                    selectedList.add(lst.get(i));
//                }
//            }
//
//            SupportBasicMakerRelatedCP callBackCp = new SupportBasicMakerRelatedCP();
//
//            // CP格納用配列を作成
//            int[]  makerCdArry = new int[selectedList.size()];
//            String[] makerNmArry = new String[selectedList.size()];
//
//            for (int i = 0; i < selectedList.size(); i++) {
//                Map record = (Map)selectedList.get(i);
//                makerCdArry[i] = Integer.parseInt((String)record.get(MakerOpenSetupListBO.MAKER_CD_KEY));
//                makerNmArry[i] = (String)record.get(MakerOpenSetupListBO.MAKER_NM_KEY);
//            }
//            callBackCp.setMakerCd(makerCdArry);
//            callBackCp.setMakerNm(makerNmArry);
//            callBackCp.setMakerNum(selectedList.size());
//
//            IMakerOpenSetupListCallBack parent = (IMakerOpenSetupListCallBack)parentFrame;
//            parent.makerOpenSetupListCallBack(callBackCp);
//        }
//
//        if (parentFrame != null) {
//            // 呼び出し元フレームのロックを解除します。
//            parentFrame.setEnabled(true);
//
//            // 何らかの更新があった場合、画面をリフレッシュします。
//            if (bStatusUpdateFlg) {
//
//                if (parentFrame instanceof SupportInfoSrchListCL) {
//                    // 呼び出し元画面が対応情報検索一覧の場合
//                    ((SupportInfoSrchListCL)parentFrame).doRefreshAction(false);
//
//                } else if (parentFrame instanceof SupportInfoListCL) {
//                    // 呼び出し元画面が対応情報一覧の場合
//                    ((SupportInfoListCL)parentFrame).doRefreshAction(false);
//
//                } else if (parentFrame instanceof MonitorOutAreaMainSupportInfoListCL) {
//                    // 呼び出し元画面が監視対象エリア外重要対応情報一覧の場合
//                    ((MonitorOutAreaMainSupportInfoListCL)parentFrame).doRefreshAction(false);
//
//                } else if (parentFrame instanceof SupportInfoCL) {
//                    // 呼び出し元画面が対応情報詳細の場合
//                    ((SupportInfoCL)parentFrame).doRefreshAction(false);
//                }
//
//            }
//            // 呼び出し元フレームを前面に表示します。
//            parentFrame.toFront();
//        }
//
//        // 終了処理です。
//        dispose();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 検索ボタン押下時に呼ばれます。</p>
     * <p>[詳 細] 全メーカ検索画面を呼び出します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void searchButtonActionPerformed() {
        // IV-V1-2-1 削除開始
//        execKbn = EXEC_KBN_NORMAL;
//        AllMakerListCL frame = new AllMakerListCL();
//        AllMakerListCP nextFrameCp = new AllMakerListCP();
//        nextFrameCp.setTaiouId(cp.getTaiouId());
//        nextFrameCp.setKidoMode(cp.getKidoMode());
//        nextFrameCp.setOpcSbtCd(cp.getOpcSbtCd());
//        frame.receiveParameter(this, nextFrameCp);
//        frame.setVisible(true);
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] サーバからレスポンスメッセージを受け取ります。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResponse レスポンスメッセージ前画面から受け取った画面間パラメータ
     */
    public void receiveMessage(ICsMessage newResponse) {
        // IV-V1-2-1 削除開始
//        if (newResponse == null) {
//            return;
//        }
//        // レスポンスの判別
//        if (newResponse instanceof MakerOpenSetupListBO) {
//            // 初期表示の０件エラーは画面を閉じない
//            MakerOpenSetupListBO makerOpenSetupListBO = (MakerOpenSetupListBO) newResponse;
//            if (makerOpenSetupListBO.getDialogMessageId() != null
//                    && makerOpenSetupListBO.getDialogMessageId().equals(SEARCH_RESULT_ZERO)) {
//                execKbn = EXEC_KBN_NORMAL;
//            }
//            // レスポンスメッセージを取得
//            res = (MakerOpenSetupListBO)newResponse;
//            // コンポーネントの状態を初期化
//            initializeComponent();
//            // テーブルにデータを設定する。
//            // AWTイベントディスパッチスレッドで非同期的に実行
//            SwingUtilities.invokeLater(new Runnable() {
//                public void run() {
//                    // テーブルを再度ペイント
//                     createTable();
//                }
//            });
//
//        } else {
//            MakerOpenSetupChangeBO bo = (MakerOpenSetupChangeBO) newResponse;
//            // エラー時は初期検索を行なわない
//            if (!bo.getProcessResult().equals(ProcessResultConstants.ERROR)) {
//                // 公開または解除を行ったときは初期検索処理を実行する。
//                initialSearch();
//            // CWK2-0154 PT2 修正開始
////            }
//            } else if (ProcessResultConstants.ERROR.equals(bo.getProcessResult())) {
//                // 対応基本情報が他端末により消されていた場合
//                if (NO_TAIOUID_ERR_MESSAGE.equals(bo.getDialogMessageId())) {
//                    noTaiouIdFlg = true;
//                }
//            }
//            // CWK2-0154 PT2 修正終了
//        }
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MakerOpenSetupListCL() {
        super(true);
        initialize();
        // 実行区分を初期表示とする
        execKbn = EXEC_KBN_INIT;
    }

    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initialize() {
        // IV-V1-2-1 削除開始
//        // 機能IDを設定
//        setFunctionId(FUNCTION_ID);
//        this.setTitle(FUNCTION_NAME);
//
//        // 実行時及び商用環境ではコメント解除(実行時及び商用環境用)
//        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 554, 472));
//
//        this.setContentPane(getBaseContentPane());
//        // コンポーネントの状態を初期化
//        initializeComponent();
//        // フォーカストラヴァーサルポリシーを生成
//        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
//        // フォーカスオーダーを設定
//        order.addOrderComponent(getCloseButton());
//        order.addOrderComponent(getPublishButton());
//        order.addOrderComponent(getReleaseButton());
//        order.addOrderComponent(getSearchButton());
//        this.setFocusTraversalPolicy(order);
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] コンテントペインを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return コンテントペイン
     */
    private BasePanel getBaseContentPane() {
        // IV-V1-2-1 削除開始
        // if (baseContentPane == null) {
        //     setubiGokiLabel = new BaseLabel();
        //     floorLabel = new BaseLabel();
        //     billLabel = new BaseLabel();
        //     scLabel = new BaseLabel();
        //     kenikiLabel = new BaseLabel();
        //     areaLabel = new BaseLabel();
        //     taiouNoLabel = new BaseLabel();
        //     baseContentPane = new BasePanel();
        //     baseContentPane.setLayout(null);
        //     taiouNoLabel.setText("対応番号：");
        //     taiouNoLabel.setBounds(12, 12, 84, 25);
        //     areaLabel.setText("エリア：");
        //     areaLabel.setBounds(12, 43, 84, 25);
        //     kenikiLabel.setText("県域：");
        //     kenikiLabel.setBounds(320, 43, 48, 25);
        //     scLabel.setText("サービスセンタ：");
        //     scLabel.setBounds(12, 74, 108, 25);
        //     billLabel.setText("ビル：");
        //     billLabel.setSize(84, 25);
        //     billLabel.setLocation(12, 105);
        //     floorLabel.setText("フロア：");
        //     floorLabel.setBounds(320, 105, 60, 25);
        //     setubiGokiLabel.setText("設備・号器：");
        //     setubiGokiLabel.setSize(84, 25);
        //     setubiGokiLabel.setLocation(12, 136);
        //     baseContentPane.add(taiouNoLabel, null);
        //     baseContentPane.add(getTaiouNoTextField(), null);
        //     baseContentPane.add(areaLabel, null);
        //     baseContentPane.add(getAreaTextField(), null);
        //     baseContentPane.add(kenikiLabel, null);
        //     baseContentPane.add(getKenikiTextField(), null);
        //     baseContentPane.add(scLabel, null);
        //     baseContentPane.add(getScTextField(), null);
        //     baseContentPane.add(billLabel, null);
        //     baseContentPane.add(getBillTextField(), null);
        //     baseContentPane.add(floorLabel, null);
        //     baseContentPane.add(getFloorTextField(), null);
        //     baseContentPane.add(setubiGokiLabel, null);
        //     baseContentPane.add(getSetubiGokiTextField(), null);
        //     baseContentPane.add(getPublishButton(), null);
        //     baseContentPane.add(getReleaseButton(), null);
        //     baseContentPane.add(getSearchButton(), null);
        //     baseContentPane.add(getCloseButton(), null);
        //     baseContentPane.add(getTable(), null);
        //     baseContentPane.add(getTable2(), null);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return baseContentPane;
        return null;
        // IV-V1-2-1 変更終了
    }
    /**
     * <p>[概 要] 対応番号テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応番号テキストフィールド
     */
    private BaseTextField getTaiouNoTextField() {
        // IV-V1-2-1 削除開始
        // if (taiouNoTextField == null) {
        //     taiouNoTextField = new BaseTextField();
        //     taiouNoTextField.setLimitLen(11, false);
        //     taiouNoTextField.setBounds(126, 12, 78, 25);
        //     taiouNoTextField.setEditable(false);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return taiouNoTextField;
        return null;
        // IV-V1-2-1 変更終了
    }
    /**
     * <p>[概 要] エリアテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エリアテキストフィールド
     */
    private BaseTextField getAreaTextField() {
        // IV-V1-2-1 削除開始
        // if (areaTextField == null) {
        //     areaTextField = new BaseTextField();
        //     areaTextField.setLimitLen(10, false);
        //     areaTextField.setBounds(126, 43, 72, 25);
        //     areaTextField.setEditable(false);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return areaTextField;
        return null;
        // IV-V1-2-1 変更終了
    }
    /**
     * <p>[概 要] 県域テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域テキストフィールド
     */
    private BaseTextField getKenikiTextField() {
        // IV-V1-2-1 削除開始
        // if (kenikiTextField == null) {
        //     kenikiTextField = new BaseTextField();
        //     kenikiTextField.setLimitLen(10, false);
        //     kenikiTextField.setBounds(386, 43, 72, 25);
        //     kenikiTextField.setEditable(false);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return kenikiTextField;
        return null;
        // IV-V1-2-1 変更終了
    }
    /**
     * <p>[概 要] サービスセンタテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタテキストフィールド
     */
    private BaseTextField getScTextField() {
        // IV-V1-2-1 削除開始
        // if (scTextField == null) {
        //     scTextField = new BaseTextField();
        //     scTextField.setLimitLen(20, false);
        //     scTextField.setBounds(126, 74, 132, 25);
        //     scTextField.setEditable(false);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return scTextField;
        return null;
        // IV-V1-2-1 変更終了
    }
    /**
     * <p>[概 要] ビルテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルテキストフィールド
     */
    private BaseTextField getBillTextField() {
        // IV-V1-2-1 削除開始
        // if (billTextField == null) {
        //     billTextField = new BaseTextField();
        //     billTextField.setLimitLen(26, false);
        //     billTextField.setBounds(126, 105, 184, 25);
        //     billTextField.setEditable(false);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return billTextField;
        return null;
        // IV-V1-2-1 変更終了
    }
    /**
     * <p>[概 要] フロアテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フロアテキストフィールド
     */
    private BaseTextField getFloorTextField() {
        // IV-V1-2-1 削除開始
        // if (floorTextField == null) {
        //     floorTextField = new BaseTextField();
        //     floorTextField.setLimitLen(10, false);
        //     floorTextField.setBounds(386, 105, 72, 25);
        //     floorTextField.setEditable(false);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return floorTextField;
        return null;
        // IV-V1-2-1 変更終了
    }
    /**
     * <p>[概 要] 設備・号器テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備・号器テキストフィールド
     */
    private BaseTextField getSetubiGokiTextField() {
        // IV-V1-2-1 削除開始
        // if (setubiGokiTextField == null) {
        //     setubiGokiTextField = new BaseTextField();
        //     setubiGokiTextField.setLimitLen(66, false);
        //     //CWK2-0083PT2 修正
        //     //setubiGokiTextField.setBounds(126, 136, 400, 25);
        //     setubiGokiTextField.setBounds(126, 136, 410, 25);
        //     setubiGokiTextField.setEditable(false);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return setubiGokiTextField;
        return null;
        // IV-V1-2-1 変更終了
    }
    /**
     * <p>[概 要] 公開ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 公開ボタン
     */
    private BaseButton getPublishButton() {
        // IV-V1-2-1 削除開始
        // if (publishButton == null) {
        //     publishButton = new BaseButton();
        //     publishButton.setLocation(12, 408);
        //     publishButton.setText("公　開");
        //     publishButton.addActionListener(new ActionListener() {
        //         public void actionPerformed(ActionEvent e) {
        //             // 激甚フラグチェック
        //             if (isGekijin(cp.getOpcSbtCd())) {
        //                 return;
        //             }
        //             publicStateChange(MakerOpenSetupChangeBO.ENTRY);
        //         }
        //     });
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return publishButton;
        return null;
        // IV-V1-2-1 変更終了
    }
    /**
     * <p>[概 要] 解除ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 解除ボタン
     */
    private BaseButton getReleaseButton() {
        // IV-V1-2-1 削除開始
        // if (releaseButton == null) {
        //     releaseButton = new BaseButton();
        //     releaseButton.setLocation(128, 408);
        //     releaseButton.setText("解　除");
        //     releaseButton.addActionListener(new ActionListener() {
        //         public void actionPerformed(ActionEvent e) {
        //             // 激甚フラグチェック
        //             if (isGekijin(cp.getOpcSbtCd())) {
        //                 return;
        //             }
        //             publicStateChange(MakerOpenSetupChangeBO.DELETE);
        //         }
        //     });
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return releaseButton;
        return null;
        // IV-V1-2-1 変更終了
    }
    /**
     * <p>[概 要] 検索ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 検索ボタン
     */
    private BaseButton getSearchButton() {
        // IV-V1-2-1 削除開始
        // if (searchButton == null) {
        //     searchButton = new BaseButton();
        //     searchButton.setLocation(244, 408);
        //     searchButton.setText("検　索");
        //     searchButton.addActionListener(new ActionListener() {
        //         public void actionPerformed(ActionEvent e) {
        //             // 画面終了処理
        //             searchButtonActionPerformed();
        //         }
        //     });
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return searchButton;
        return null;
        // IV-V1-2-1 変更終了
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
        //     closeButton.setLocation(424, 408);
        //     closeButton.addActionListener(new CloseButtonActionAdapter(this));
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return closeButton;
        return null;
        // IV-V1-2-1 変更終了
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
//        // ボタンの状態を初期化します。
//        searchButton.setEnabled(true);
//        publishButton.setEnabled(false);
//        releaseButton.setEnabled(false);
        // IV-V1-2-1 削除終了
    }
    /**
     * <p>[概 要] テーブルのインスタンスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return テーブル
     */
    private BaseTable getTable() {
        // IV-V1-2-1 削除開始
        // if (table == null) {
        //     table = new BaseTable();
        //     createTable(table);
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return table;
        return null;
        // IV-V1-2-1 変更終了
    }
    /**
     * <p>[概 要] テーブル2のインスタンスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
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
//        BaseTable target = null;
//        if (table.isVisible()) {
//            target = table2;
//        } else {
//            target = table;
//        }
//        createTable(target);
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
//        // 行選択不可
//        target.setSelectionPolicy(JCTableEnum.SELECT_NONE);
//
//        target.setEnabled(true);
//        target.setLocation(143, 167);
//
//        // ヘッダ情報を取得
//        createTableHeader(target);
//
//        // テーブルの高さを設定
//        target.setSize(TABLE_WIDTH, ROW_HEIGHT * (MAX_TABLE_ROW + TABLE_COLUMN_HEDAER.length));
//
//        // 検索結果が存在する場合は、明細行の編集を行う。
//        if (res != null) {
//
//            // 明細行を取得
//            createTableData();
//        }
//
//        target.repaint();
//        target.setVisible(true);
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] テーブルのヘッダを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param target テーブル
     */
    private void createTableHeader(BaseTable target) {
        // IV-V1-2-1 削除開始
//        target.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());
//
//        // ヘッダ行(複数行のヘッダをグループ化するためにBaseTableRowGroupを用いる)
//        BaseTableRowGroup headerGroup = new BaseTableRowGroup(TABLE_COLUMN_SIZE);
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
//        for (int i = 0; i < TABLE_COLUMN_HEDAER.length; i++) {
//
//            // カラム数を指定して、行のインスタンスを作成
//            tablerow = new BaseTableRow(TABLE_COLUMN_SIZE);
//            tablerow.setHeight(HEADER_ROW_HEIGHT);
//            for (int j = 0; j < TABLE_COLUMN_SIZE; j++) {
//
//                // カラム名称をセット
//                tablerow.setValueAt(TABLE_COLUMN_HEDAER[i][j], j);
//
//                // セルスタイルを作成し以下設定する。
//                cellStyle = new BaseCellStyle();
//
//                // カラムのボーダー設定変数を初期化
//                cellBorderSide = 0;
//
//                // 上下左右のボーダー有り。
//                cellBorderSide = cellBorderSide
//                                | JCTableEnum.BORDERSIDE_LEFT
//                                | JCTableEnum.BORDERSIDE_RIGHT
//                                | JCTableEnum.BORDERSIDE_TOP
//                                | JCTableEnum.BORDERSIDE_BOTTOM;
//
//                // 水平位置を中央に設定
//                cellStyle.setHorizontalAlignment(BaseLabel.CENTER);
//
//                // カラムヘッダセルのボーダーサイド設定
//                cellStyle.setCellBorderSides(cellBorderSide);
//
//                // セルの編集不可に設定。
//                cellStyle.setEditable(false);
//
//                // セルボーダーの参考
//                // くぼんで表示されるボーダーを作成。 JCTableEnum.BORDER_ETCHED_IN
//                // 浮き出して表示されるボーダーを作成。JCTableEnum.BORDER_ETCHED_OUT
//                // 内部のセルおよびラベルがくぼんで表示されるフレームボーダーを作成。 JCTableEnum.BORDER_FRAME_IN
//                // 内部のセルおよびラベルがくぼんで表示されるボーダーを作成。 JCTableEnum.BORDER_IN
//                // 内部のセルおよびラベルが浮き出して表示されるフレームボーダーを作成。 JCTableEnum.BORDER_FRAME_OUT
//                // 内部のセルおよびラベルが浮き出して表示されるボーダーを作成。 JCTableEnum.BORDER_OUT
//                // 凹凸のないフレームボーダーを作成。 JCTableEnum.BORDER_PLAIN
//                // 幅の細いフレームボーダーを作成。 JCTableEnum.BORDER_THIN
//                // フレームボーダーを表示しない（デフォルト）。 JCTableEnum.BORDER_NONE
//
//                // スタイルをセット
//                tablerow.setCellStyleAt(cellStyle, j);
//            }
//
//            // 作成した行をヘッダーに設定
//            headerGroup.addTableRow(tablerow);
//        }
//
//        // カラムの幅を作成。
//        int[] columnWidth = {36, 156, 60};
//        // テーブルにヘッダを追加。
//        target.setColumnHeader(headerGroup, columnWidth);
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] テーブルの明細行を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void createTableData() {

        // IV-V1-2-1 削除開始
//        // 可視テーブル
//        final BaseTable viewTable;
//        // バッファテーブル
//        final BaseTable bufferTable;
//
//        if (table.isVisible()) {
//            viewTable = table;
//            bufferTable = table2;
//        } else {
//            viewTable = table2;
//            bufferTable = table;
//        }
//
//        bufferTable.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());
//
//        // レスポンスからデータリストを取得
//        List tableData = res.getResult();
//
//        // ボーダーサイド。
//        int cellBorderSide;
//
//        // セルスタイル
//        BaseCellStyle cellStyle;
//
//        // 明細行グループ
//        BaseTableRowGroup rowGroup = null;
//
//        // データ行
//        BaseTableRow tablerow;
//
//        List tableRows = new ArrayList();
//
//        // 取得したレコード数のループ
//        for (int i = 0; i < res.getRecordCount(); i++) {
//
//            // 明細行グループ
//            rowGroup = new BaseTableRowGroup(TABLE_COLUMN_SIZE, MAX_TABLE_ROW, INCREMENT_GAP);
//            // レコード情報を取得
//            HashMap record = (HashMap)tableData.get(i);
//            // カラム数を指定して、行のインスタンスを作成
//            tablerow = new BaseTableRow(TABLE_COLUMN_SIZE);
//            tablerow.setHeight(ROW_HEIGHT);
//            for (int j = 0; j < TABLE_COLUMN_SIZE; j++) {
//
//                // データをセット
//                if (j == 0) {
//                    // １列目だった場合チェックボックスを配置
//
//                    // チェックボックスを作成。
//                    BaseCheckBox checkBox = new BaseCheckBox();
//                    // チェックボックスを非選択状態に設定
//                    checkBox.setSelected(false);
//                    // チェックボックスを透明化に設定
//                    checkBox.setOpaque(false);
//                    // チェックボックスにアクションを追加
//                    checkBox.addItemListener(new ItemListener() {
//                        public void itemStateChanged(ItemEvent e) {
//                            changeCheckCount(e);
//                        }
//                    });
//                    // サイズを設定
//                    checkBox.setSize(20, 15);
//                    // チェックボックスをリストに格納
//                    checkBoxList.add(checkBox);
//                    // パネルをアイテムに設置
//                    tablerow.setValueAt(checkBox, j);
//
//                } else if (j == 1) {
//                    // メーカ名をセルにセット
//                    tablerow.setValueAt(record.get(MakerOpenSetupListBO.MAKER_NM_KEY), j);
//                } else {
//                    // 公開状態を設定
//                    String publishState = (String)record.get(MakerOpenSetupListBO.PUBLISH_STATE_KEY);
//                    if (publishState.equals(Integer.toString(JohoSbtFlgConstants.FLAG_ON))) {
//                        tablerow.setValueAt("●", j);
//                    } else {
//                         tablerow.setValueAt("", j);
//                    }
//                }
//
//                // セルスタイルを作成し以下設定する。
//                cellStyle = new BaseCellStyle();
//
//                // カラムのボーダー設定変数
//                cellBorderSide = 0;
//
//                // 左右のボーダー有り。
//                cellBorderSide = cellBorderSide
//                                | JCTableEnum.BORDERSIDE_LEFT
//                                | JCTableEnum.BORDERSIDE_RIGHT
//                                | JCTableEnum.BORDERSIDE_TOP
//                                | JCTableEnum.BORDERSIDE_BOTTOM;
//
//                // ボーダーサイド設定
//                cellStyle.setCellBorderSides(cellBorderSide);
//
//                // セルの編集可不可設定
//                if (j == 0) {
//                    // チェックボックスの場合はセルの編集を可能にする
//                    cellStyle.setEditable(true);
//
//                } else {
//                    // チェックボックスの場合はセルの編集を不可にする
//                    cellStyle.setEditable(false);
//                }
//
//                // セル内のレイアウト
//                if (j == 0 || j == 2) {
//                    // 選択、公開状態の場合
//                    // 水平位置を中央に設定
//                    cellStyle.setHorizontalAlignment(BaseLabel.CENTER);
//
//                } else {
//
//                    // 水平位置を左に設定
//                    cellStyle.setHorizontalAlignment(BaseLabel.LEFT);
//                }
//
//                // 垂直位置を中央に設定
//                cellStyle.setVerticalAlignment(BaseLabel.CENTER);
//
//                // セルボーダーの参考
//                // くぼんで表示されるボーダーを作成。 JCTableEnum.BORDER_ETCHED_IN
//                // 浮き出して表示されるボーダーを作成。JCTableEnum.BORDER_ETCHED_OUT
//                // 内部のセルおよびラベルがくぼんで表示されるフレームボーダーを作成。 JCTableEnum.BORDER_FRAME_IN
//                // 内部のセルおよびラベルがくぼんで表示されるボーダーを作成。 JCTableEnum.BORDER_IN
//                // 内部のセルおよびラベルが浮き出して表示されるフレームボーダーを作成。 JCTableEnum.BORDER_FRAME_OUT
//                // 内部のセルおよびラベルが浮き出して表示されるボーダーを作成。 JCTableEnum.BORDER_OUT
//                // 凹凸のないフレームボーダーを作成。 JCTableEnum.BORDER_PLAIN
//                // 幅の細いフレームボーダーを作成。 JCTableEnum.BORDER_THIN
//                // フレームボーダーを表示しない（デフォルト）。 JCTableEnum.BORDER_NONE
//
//                // スタイルをセット
//                tablerow.setCellStyleAt(cellStyle, j);
//            }
//
//            rowGroup.addTableRow(tablerow);
//
//            // リストに追加。
//            tableRows.add(rowGroup);
//        }
//        bufferTable.addTableRowGroups(tableRows);
//        bufferTable.setVisible(true);
//        viewTable.setVisible(false);
//        viewTable.removeAllData();
        // IV-V1-2-1 削除終了
    }

    // CWK2-0070SP 追加開始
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
    // CWK2-0070SP 追加終了

   /**
    * <p>[概 要] チェックボックス選択個数を更新します。</p>
    * <p>[詳 細] 特にありません。</p>
    * <p>[備 考] 特にありません。</p>
    * @param e チェックボックス押下時のイベント
    */
    private void changeCheckCount(ItemEvent e) {
         // IV-V1-2-1 削除開始
//        // チェックボックス選択区分の判定
//        if (e.getStateChange() == ItemEvent.SELECTED) {
//
//            // 選択の場合
//            checkCount++;
//
//        } else {
//
//            // 非選択の場合
//            checkCount--;
//        }
//
//        // チェックボックス選択数が0個から1個になった場合
//        if (checkCount == 1 && e.getStateChange() == ItemEvent.SELECTED) {
//            BaseCheckBox chkBox = (BaseCheckBox)e.getSource();
//            List lst = res.getResult();
//
//            // チェックされたボタンの公開状態を取得
//            boolean publishFlg = true;
//            for (int i = 0; i < checkBoxList.size(); i++) {
//                // チェックされたレコードの場合
//                if (chkBox.equals(checkBoxList.get(i))) {
//                    String publishState = (String)((Map)lst.get(i)).get(MakerOpenSetupListBO.PUBLISH_STATE_KEY);
//                    publishFlg = publishState.equals(Integer.toString(JohoSbtFlgConstants.FLAG_ON));
//                }
//            }
//            // 選択したチェックボックス以外のチェックボックスの活性化、非活性化を行う。
//            for (int i = 0; i < checkBoxList.size(); i++) {
//                // チェックされたレコードの場合
//                String publishState = (String)((Map)lst.get(i)).get(MakerOpenSetupListBO.PUBLISH_STATE_KEY);
//                boolean targetPublishFlg = publishState.equals(Integer.toString(JohoSbtFlgConstants.FLAG_ON));
//                ((BaseCheckBox)checkBoxList.get(i)).setEnabled(publishFlg == targetPublishFlg);
//            }
//
//            // 変更されたチェックボックスがにより、押下可能にするボタンを変更する。
//            getReleaseButton().setEnabled(publishFlg);
//            getPublishButton().setEnabled(!publishFlg);
//
//
//        // チェックボックス選択数が0個になった場合
//        } else if (checkCount == 0) {
//            // 全てのチェックボックスを活性化させる
//            for (int i = 0; i < checkBoxList.size(); i++) {
//                ((BaseCheckBox)checkBoxList.get(i)).setEnabled(true);
//            }
//            getReleaseButton().setEnabled(false);
//            getPublishButton().setEnabled(false);
//        }
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 検索処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initialSearch() {
         // IV-V1-2-1 削除開始
//        // リクエストＢＯを作成
//        MakerOpenSetupListBO req = new MakerOpenSetupListBO();
//
//        /*
//         * 関連付けモードの場合、既に公開済みとなっているメーカをリクエストに設定する。
//         */
//        if (cp.getKidoMode() == MakerOpenSetupListCP.KIDO_FLG_RELATION) {
//            if (res != null) {
//                // 既に一覧表示がされている場合（検索を一度でも行なっている場合）
//                for (int i = 0; i < res.getRecordCount(); i++) {
//                    Map record = (Map)res.getResult().get(i);
//                    String publishState = (String)record.get(MakerOpenSetupListBO.PUBLISH_STATE_KEY);
//                    if (publishState.equals(Integer.toString(JohoSbtFlgConstants.FLAG_ON))) {
//                        //  画面上で公開済みとなっているメーカを公開済みリストに追加する。
//                        publishedMakerList.add(record);
//                    }
//                }
//            }
//
//            // 公開済みメーカをリクエストBOに設定
//            req.setPuslishMakerList(publishedMakerList);
//        }
//
//        // 処理分岐区分を設定
//        req.setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_1);
//        req.setTaiouId(cp.getTaiouId());
//        req.setKansiSetubiId(cp.getKanshiSetubiId());
//        req.setTaiouSotisbtCd(new Integer(cp.getTaiouSotiSbtCd()));
//        req.setEigyoCd(cp.getEigyoCd());
//
//        // 共通部分を設定
//        // 東西ＯＰＣ識別ＣＤをセット
//        req.setOpcSbtCd(cp.getOpcSbtCd());
//        // 送信元機能名をセット
//        req.setSenderFunctionName(FUNCTION_NAME);
//        req.setSenderFunctionId(FUNCTION_ID);
//
//        // サーバ側処理を非同期で行うスレッド
//        SComEventThread thrd = new SComEventThread(this, req);
//        thrd.start();
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 公開状態変更を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param state 公開状態変更区分
     */
    private void publicStateChange(int state) {
        // IV-V1-2-1 削除開始
//        execKbn = EXEC_KBN_NORMAL;
//
//        // CWK2-0070SP 追加開始
//        if (!checkUpperLimitValue()) {
//            showLimitErrorDialog();
//            return;
//        }
//        // CWK2-0070SP 追加終了
//
//        bStatusUpdateFlg = true; // 変更ありに設定
//
//        // チェックされたレコードのリストを作成
//        List selectedList = new ArrayList();
//        List result = res.getResult();
//
//        // 起動モード判定
//        if (cp.getKidoMode() == MakerOpenSetupListCP.KIDO_FLG_RELATION) {
//            /*
//             * 関連付けモードの場合
//             */
//            if (state == MakerOpenSetupChangeBO.ENTRY) {
//                // 公開の場合
//                for (int i = 0; i < checkBoxList.size(); i++) {
//                    // チェックされたレコードの場合
//                    if (((BaseCheckBox)checkBoxList.get(i)).isSelected()) {
//                        Map record = (Map)result.get(i);
//                        // 該当のレコードの公開状態を公開ありに設定する
//                        record.put(MakerOpenSetupListBO.PUBLISH_STATE_KEY,
//                                                        Integer.toString(JohoSbtFlgConstants.FLAG_ON));
//                    }
//                }
//
//            } else {
//                // 公開解除の場合
//                for (int i = 0; i < checkBoxList.size(); i++) {
//                    // チェックされたレコードの場合
//                    if (((BaseCheckBox)checkBoxList.get(i)).isSelected()) {
//                        Map record = (Map)result.get(i);
//
//                        // 該当のレコードの公開状態を公開なしに設定する
//                        if (record.containsKey(MakerOpenSetupListBO.KANA_KEY)) {
//                            // 設備に紐付くデータだった場合は公開状態をなしにする。
//                            record.put(MakerOpenSetupListBO.PUBLISH_STATE_KEY,
//                                       Integer.toString(JohoSbtFlgConstants.FLAG_OFF));
//                        } else {
//                            // 設備に紐付かないデータだった場合はレコードごと破棄する
//                            result.remove(i);
//                            checkBoxList.remove(i);
//                            i--;
//                        }
//                    }
//                }
//            }
//
//            // コンポーネントの状態を初期化
//            initializeComponent();
//            // 並べ替え
//            sort(result);
//            // 一覧情報を設定しなおす（レコードカウントの更新）
//            res.setResult(result);
//
//            // AWTイベントディスパッチスレッドで非同期的に実行
//            SwingUtilities.invokeLater(new Runnable() {
//                public void run() {
//                    // テーブルを再度ペイント
//                     createTable();
//                }
//            });
//
//        } else {
//            /*
//             * 発行修正モードの場合
//             */
//            for (int i = 0; i < checkBoxList.size(); i++) {
//                // チェックされたレコードの場合
//                if (((BaseCheckBox)checkBoxList.get(i)).isSelected()) {
//                    // 登録用レコードリストに追加
//                    selectedList.add(result.get(i));
//                }
//            }
//            // 発行修正モードの場合、サーバへ問い合わせる
//            // リクエストBOを取得
//            MakerOpenSetupChangeBO req = new MakerOpenSetupChangeBO();
//
//            // 処理分岐区分を設定
//            req.setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_2);
//
//            // リクエストに値を設定
//            req.setTaiouId(cp.getTaiouId());
//            req.setTaiouId(cp.getTaiouId());
//            req.setRecordList(selectedList);
//            req.setChangeDiv(state);
//
//            // 共通部分を設定
//            // 東西ＯＰＣ識別ＣＤをセット
//            req.setOpcSbtCd(cp.getOpcSbtCd());
//            // 送信元機能名をセット
//            req.setSenderFunctionName(FUNCTION_NAME);
//
//            // サーバ側処理を非同期で行うスレッド
//            SComEventThread thrd = new SComEventThread(this, req);
//            thrd.start();
//        }
        // IV-V1-2-1 削除終了
    }

    /**
     * <p>[概 要] 全メーカ検索画面からの返却パラメータを受けます。</p>
     * <p>[詳 細] 全メーカ検索画面で公開処理が行なわれた際に、呼び出されます。
     * 発行修正モードで全メーカ検索を行なった場合はnullが渡されます。
     * 関連付けモードで全メーカ検索を行なった場合はnullが渡される事はありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param callBack 全メーカ検索画面から受け取った遷移パラメータ情報
     */
    public void allMakerListCallBack(List callBack) {
         // IV-V1-2-1 削除開始
//        /*
//         * 全メーカ検索からのコールバックがあるならば、
//         * コールバックを公開済みメーカとしてリクエストBOに追加する。
//         */
//        if (callBack != null) {
//            // コールバックされたリストは全て公開済みのメーカとして扱う。
//            for (int i = 0; i < callBack.size(); i++) {
//                Map record = (Map)callBack.get(i);
//                record.put(MakerOpenSetupListBO.PUBLISH_STATE_KEY,
//                           Integer.toString(JohoSbtFlgConstants.FLAG_ON));
//            }
//            publishedMakerList = callBack;
//        }
//        initialSearch();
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

    // CWK2-0070SP 追加開始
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
        // IV-V1-2-1 削除終了
    }
    // CWK2-0070SP 追加終了

    /**
     * <p>[概 要] 並べ替えを実行します。</p>
     * <p>[詳 細] リストが空である、または要素数が１の場合はソートを行ないません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param source 並べ替え前のリスト
     * @return 並べ替え後のリスト
     */
    private List sort(List source) {

        // IV-V1-2-1 削除開始
        // // 並べ替え実行オブジェクト
        // SortUtil sortObj = null;

        // // 結果返却用リスト
        // List returnList = null;

        // // 並べ替えの必要があるかどうかを判定
        // if (source != null && source.size() >= 2) {
        //     sortObj = new SortUtil();
        //     sortObj.addDescOrder(MakerOpenSetupListBO.PUBLISH_STATE_KEY);
        //     returnList = sortObj.sort(source);
        // } else {
        //     returnList = source;
        // }
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 変更開始
//        return returnList;
        return null;
        // IV-V1-2-1 変更終了
    }
}

/*
 * $Log: MakerOpenSetupListCL.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */