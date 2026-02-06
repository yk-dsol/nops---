package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.macroalarmconddisp.macroalarmconddisp;

// CWK2-0206 PT2 追加行
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
//CW22-0151SI 追加行
// v3_2-35 追加開始
import jp.co.ntt_f.ops.common.bizcomponent.supportclassification.SupportInfoMonitorSelectDAO;
import jp.co.ntt_f.ops.common.bizcomponent.supportclassification.SupportInfoSelectInputBO;
import jp.co.ntt_f.ops.common.bizcomponent.supportclassification.SupportInfoSelectResultBO;
// v3_2-35 追加終了
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.PaddingCharConstants;
// CWK2-0138 PT2 追加行
import jp.co.ntt_f.ops.common.constants.SikikhKbnConstants;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
// CWK2-0138 PT2 追加開始
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
// CWK2-0138 PT2 追加終了
// CWK2-0136 FC2 削除行
//import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// CWK2-0136 FC2 追加行
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.message.cs.monitoring.macroalarmconddisp.macroalarmconddisp.MacroAlarmReqMsgBO;
import jp.co.ntt_f.ops.message.cs.monitoring.macroalarmconddisp.macroalarmconddisp.MacroAlarmCondDispBO;
import jp.co.ntt_f.ops.message.cs.monitoring.macroalarmconddisp.macroalarmconddisp.MacroCondSrcBO;
import jp.co.ntt_f.ops.message.cs.monitoring.macroalarmconddisp.macroalarmconddisp.MacroAlarmGenCondBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] マクロ警報条件表示の情報取得ビジネスコンポーネントクラスです。</p>
 * <p>[詳 細] マクロ警報条件表示の情報取得ビジネスコンポーネントを担うクラスです。
 * <p>        各DAOクラスを呼び出し、検索結果を返します。</p>
 * <p>[備 考] マクロ警報条件表示の情報取得トランザクションクラスから呼び出されます。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/05/09 CWK2-0244 SI4 対応。
 *            2006/06/16 CWK2-0138 PT2 対応。
 *            2006/06/29 CWK2-0242 PT2 対応。
 *            2006/07/06 CWK2-0206 PT2 対応。
 *            2006/07/21 CWK2-0003 MA(CWK2-0058 PT3) 対応。
 *            2006/09/11 CWK2-0136 FC2 対応。
 *            2007/01/30 v2_2-15 変更。
 *            2007/05/14 CW22-0151SI 変更。
 *            2008/01/28 v3_2-35 変更。</p>
 * <p>Copyright(c) 2005,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 橋本 浩一
 * @author 2006/05/09 橋本 浩一 CWK2-0244 SI4 バグ修正
 * @author 2006/06/16 原口 雅則 CWK2-0138 PT2 バグ修正
 * @author 2006/06/29 原口 雅則 CWK2-0242 PT2 バグ修正
 * @author 2006/07/06 原口 雅則 CWK2-0206 PT2 バグ修正
 * @author 2006/07/21 梶村 健太 CWK2-0003 MA(CWK2-0058 PT3) バグ修正
 * @author 2006/09/11 梶村 健太 CWK2-0136 FC2 メッセージ修正
 * @author 2007/12/30 鄭林琳 v2_2-15 変更
 * @author 2007/05/14 方頴慧 CW22-0151SI 変更
 * @author 2008/01/28 井堀 亮佑 v3_2-35 変更
 */
public class MacroAlarmCondDispBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MacroAlarmCondDispBC.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "マクロ警報条件表示情報取得処理";

    /**
     * 画面用のエラーメッセージＩＤ（該当データ無し）です。
     */
    private static final String NODATA_ERROR = "CZ00106";

    /**
     * エラーメッセージＩＤ（該当データ無し）です。
     */
    private static final String NODATA_ERROR_LOG = "LZ00108";

    // CWK2-0242 PT2 追加開始
    /**
     * マクロ警報条件のデータ不整合の場合のメッセージＩＤです。
     */
    private static final String MACRO_COND_INVALID_ERROR = "CA01014";
    // CWK2-0242 PT2 追加終了

    /**
     * 該当データ無しの時のメインの対象テーブル名です。
     */
    private static final String E_KEIHOR = "E_KEIHOR";

    /**
     * 発生・復旧フラグ 0：復旧です。
     */
    private static final int HEHUCD_HU = 0;

    // v3_2-35 追加開始
    /**
     * 発生・復旧フラグ 1：発生です。
     */
    private static final int HEHUCD_HA = 1;
    // v3_2-35 追加終了

    /**
     * 復旧場合の表示日時です。
     */
    //v2_2-15 変更行
    //private static final String HEHUCD_HU_DT = "--/-- --:--";
    private static final String HEHUCD_HU_DT = "--/-- --:--:--";

    /**
     * 0件の場合の表示日時です。
     */
    //v2_2-15 変更行
    //private static final String HEHUCD_ZERO_DT = "??/?? ??:??";
    private static final String HEHUCD_ZERO_DT = "??/?? ??:??:??";

    // CWK2-0244 SI4 追加開始
    /**
     * しきい値警報区分変換テーブルのデータです。
     */
    private static final int[][] SIKIKHKBN_TO_KEIHOSISTCD = {
        {1, 0}, // 地気
        {2, 5}, // 時間しきい値１
        {3, 6}, // 時間しきい値２
        {4, 1}, // 監視上限しきい値（監視上限）
        {5, 2}, // 監視下限しきい値（監視下限）
        {6, 3}, // 保全上限しきい値（保全上限）
        {7, 4}  // 保全下限しきい値（保全下限）
    };

    /**
     * しきい値警報区分変換テーブルのデータサイズです。
     */
    private static final int SIKIKHKBN_TO_KEIHOSISTCD_LEN = SIKIKHKBN_TO_KEIHOSISTCD.length;
    // CWK2-0244 SI4 追加終了

    // v3_2-35 追加開始
    /**
     * しきい値警報区分変換テーブルのデータです。
     */
    private static final int[][] SIKIKHKBN_TO_KEIHOSIBTCD = {
        {1, 1}, // 地気　⇒　地気変化
        {2, 3}, // 時間しきい値１　⇒　時間しきい値警報
        {3, 3}, // 時間しきい値２　⇒　時間しきい値警報
        {4, 2}, // 監視上限しきい値　⇒　計測しきい値警報
        {5, 2}, // 監視下限しきい値　⇒　計測しきい値警報
        {6, 2}, // 保全上限しきい値　⇒　計測しきい値警報
        {7, 2}  // 保全下限しきい値　⇒　計測しきい値警報
    };
    /**
     * しきい値警報区分変換テーブルのデータサイズです。
     */
    private static final int SIKIKHKBN_TO_KEIHOSIBTCD_LEN = SIKIKHKBN_TO_KEIHOSIBTCD.length;
    // v3_2-35 追加終了

    // CWK2-0138 PT2 追加開始
    /**
     * ヒント句（検索）です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment("MacroAlarmCondDispBC");
    // CWK2-0138 PT2 追加終了

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(MacroAlarmCondDispBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public MacroAlarmCondDispBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。 </p>
     * <p>[詳 細] 特にありません。</P>
     * <p>[備 考] 特にありません。 </p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context) throws
                        BusinessComponentException, EscapeBusinessComponentException {

        try {
            if (MHH.isDebug()) {
                MHH.debug("マクロ警報条件表示取得処理実行:Start " + this.getClass().getName());
            }

            // 要求電文の取得
            MacroAlarmReqMsgBO req = (MacroAlarmReqMsgBO) context
                .get(ICsMessage.REQUEST_MESSAGE_KEY);

            // 結果電文を生成
            MacroAlarmCondDispBO bo = new MacroAlarmCondDispBO(req);

            // コネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            //マクロ成立条件件数
            int macroCnt = 0;

            //マクロ成立条件監視装置ID
            String macroSotiId = "";

            // 結果電文補助Hapクラスを生成 ビルランク用
            HashMap map = new HashMap();

            // 結果電文補助Hapクラスを生成 発生復旧フラグ用
            HashMap mapHaFu = new HashMap();

            // マクロ警報情報格納用BO
            MacroAlarmGenCondBO macroAlarmBO = new MacroAlarmGenCondBO();

            // マクロ警報情報取得処理実行
            MacroAlarmInfoGetDAO infoGetDAO = new MacroAlarmInfoGetDAO();
            List macroList = (List)infoGetDAO.select(conn, req);
            int macroAlarmCnt = macroList.size();

            if (MHH.isDebug()) {
                MHH.debug("マクロ警報情報取得処理実行 macroAlarmCnt = " + macroAlarmCnt);
            }
            if (macroAlarmCnt < 1) {
                //0件時マクロ警報発生条件情報エラー処理
                macroAlarmCondDispErr(
                        context,
                        req,
                        bo);
            // マクロ警報情報が取得出来た場合処理を続行します。
            } else {

                // マクロ警報情報格納用BOを抽出結果から取得
                macroAlarmBO = (MacroAlarmGenCondBO)macroList.get(0);

                // マクロ警報発生条件取得処理に使用する検索条件取得処理の実行
                MacroCondSrcDAO macroCondSrcDAO = new MacroCondSrcDAO();
                List macroHeaderSrcList = (List)macroCondSrcDAO.select(conn, req);

                // CWK2-0242 PT2 追加開始
                if (!macroCondNullCheck(macroHeaderSrcList)) {

                    // 警告情報を結果電文へ格納
                    bo.setDialogMessageId(MACRO_COND_INVALID_ERROR);
                    bo.setDialogMessage(MessageHandlerUtil.getMessage(MACRO_COND_INVALID_ERROR));
                    bo.setProcessResult(ProcessResultConstants.ERROR);
                    // 結果電文をコンポーネントコンテキストに格納
                    context.put(ICsMessage.RESPONSE_MESSAGE_KEY, bo);

                    throw new EscapeBusinessComponentException();
                }
                // CWK2-0242 PT2 追加終了

                // マクロ警報発生条件取得件数
                int macroHeaderSrcListCnt = macroHeaderSrcList.size();

                if (MHH.isDebug()) {
                    MHH.debug("マクロ警報・マクロ警報発生条件取得件数 macroHeaderSrcListCnt = " + macroHeaderSrcListCnt);
                }

                // ビルランク取得処理
                selectBillRank(conn, map);
                // 発生復旧取得処理
                selectHeFu(context,
                        req,
                        mapHaFu);

                // ビルランクの取得
                String getKey = Integer.toString(macroAlarmBO.getBlRankCD());
                String sisnkaiCd = getValueBillRank(getKey, map);
                // ビルランクの設定
                macroAlarmBO.setBlRankNM(sisnkaiCd);

                // 発生復旧の取得
                String getKeyHaFu = Integer.toString(macroAlarmBO.getHeHuFlg());
                String sisnkaiCdHaFu = getValueHeFu(getKeyHaFu, mapHaFu);
                // 発生復旧の設定
                macroAlarmBO.setHeHuNM(sisnkaiCdHaFu);

                if (macroAlarmBO.getKeihoSibtCD() == KeihoSibtCdConstants.TIME_THRESHOLD) {
                    // 時間しきい値警報の場合に
                    //  時間しきい値履歴取得
                    MacroTimeSikiBO macroTmSikiHeader = new MacroTimeSikiBO();
                    //CW22-0151SI 修正開始
                    //selectMacroTimeSiki(context,
                    //        req,
                    //        macroTmSikiHeader);
                    long keihoID = req.getAlarmHistoryID();
                    selectMacroTimeSiki(context,
                            req,
                            macroTmSikiHeader,keihoID);
                    //CW22-0151SI 修正終了
                    macroAlarmBO.setTm1Value(macroTmSikiHeader.getTm1Value());
                    macroAlarmBO.setTm2Value(macroTmSikiHeader.getTm2Value());
                }

                // マクロ警報発生条件取得処理に使用する検索条件が取得出来た際
                // 取得し件数分だけマクロ警報発生条件を取得します。
                if (macroHeaderSrcListCnt > 0) {

                    // マクロ警報発生条件格納用リスト
                    List macroGenList = new ArrayList();

                    // マクロ警報発生条件取得処理に使用する検索条件ＢＯ
                    MacroCondSrcBO macroSrcBO = new MacroCondSrcBO();

                    // マクロ警報発生条件取得ＤＡＯの宣言
                    MacroAlarmGenCondDAO genCondDAO = new MacroAlarmGenCondDAO();

                    // マクロ警報履歴情報取得ＤＡＯの宣言
                    MacroMeasHistoryDAO genHistryDAO = new MacroMeasHistoryDAO();

                    for (int i = 0; i < macroHeaderSrcListCnt; i++) {

                        // 検索条件の取り出し
                        macroSrcBO = (MacroCondSrcBO)macroHeaderSrcList.get(i);

                        // CWK2-0244 SI4 追加開始
                        macroSrcBO.setKeihoSistCD(sikikhkbnToKeihosistCd(macroSrcBO.getSikikhKbn()));
                        // CWK2-0244 SI4 追加終了

                        // v3_2-35 追加開始
                        macroSrcBO.setKeihoSibtCD(sikikhkbnToKeihosibtCd(macroSrcBO.getSikikhKbn()));
                        // v3_2-35 追加終了

                        // マクロ警報発生条件格納用BO
                        MacroAlarmGenCondBO genCondBO = new MacroAlarmGenCondBO();

                        // マクロ警報発生条件取得処理実行
                        List macroGenHeaderList = (List)genCondDAO.select(conn, macroSrcBO);
                        int genCondCnt = macroGenHeaderList.size();

                        if (MHH.isDebug()) {
                            MHH.debug("マクロ警報・マクロ警報発生条件件数 genCondCnt = " + genCondCnt);
                        }
                        if (genCondCnt > 0) {
                            // マクロ警報発生条件が取得出来た場合に処理を続行します。
                            genCondBO = (MacroAlarmGenCondBO)macroGenHeaderList.get(0);

                            // ビルランクの取得
                            getKey = Integer.toString(genCondBO.getBlRankCD());
                            sisnkaiCd = getValueBillRank(getKey, map);
                            // ビルランクの設定
                            genCondBO.setBlRankNM(sisnkaiCd);

                            // 発生復旧の取得
                            getKeyHaFu = Integer.toString(genCondBO.getHeHuFlg());
                            sisnkaiCdHaFu = getValueHeFu(getKeyHaFu, mapHaFu);
                            genCondBO.setHeHuNM(sisnkaiCdHaFu);
                            //CW22-0151SI 修正開始
                            // 発生場合時間しきい値履歴取得
                            int heHuFlg = genCondBO.getHeHuFlg();
                            if (heHuFlg == HeHuFlgConstants.GENERATING) {
                            //CW22-0151SI 修正終了
                                if (genCondBO.getKeihoSibtCD() == KeihoSibtCdConstants.TIME_THRESHOLD) {
                                    // 時間しきい値警報の場合に
                                    // 時間しきい値履歴取得
                                    MacroTimeSikiBO macroTmSikiHeader = new MacroTimeSikiBO();
                                    //CW22-0151SI 修正開始
                                    //selectMacroTimeSiki(context,
                                    //        req,
                                    //        macroTmSikiHeader);
                                    long keihoID = genCondBO.getKeihoID();
                                    selectMacroTimeSiki(context,
                                            req,
                                            macroTmSikiHeader, keihoID);
                                    //CW22-0151SI 修正終了
                                    genCondBO.setTm1Value(macroTmSikiHeader.getTm1Value());
                                    genCondBO.setTm2Value(macroTmSikiHeader.getTm2Value());
                                }
                            //CW22-0151SI 修正開始
                            }
                            //CW22-0151SI 修正終了
                            // マクロ警報発生条件取得処理で警報計測値グループＩＤが
                            // 取得出来た場合警報計測値履歴情報を取得します。
                            if (genCondBO.getKeisokuGID() != NullValueConstants.LONG_NULL) {

                                if (MHH.isDebug()) {
                                    MHH.debug("マクロ警報発生条件・警報計測値履歴情報を取得");
                                }
                                // 警報計測値履歴情報取得実行
                                List genHistoryList = (List)genHistryDAO.select(conn, genCondBO);
                                // 警報計測値履歴情報をマクロ警報情報に追加
                                genCondBO.setDetailList(genHistoryList);
                                if (genHistoryList.size() > 0) {
                                    //マクロ成立条件件数
                                    macroCnt++;
                                    //マクロ成立条件監視装置ID
                                    macroSotiId = genCondBO.getSotiID();
                                }
                            }

                            // マクロ警報発生条件発生復旧の取得
                            String getSrcKeyHaFu = Integer.toString(macroSrcBO.getHeHuFlg());
                            String sisnkaiCdSrcHaFu = getValueHeFu(getSrcKeyHaFu, mapHaFu);
                            genCondBO.setSrcHeHuNM(sisnkaiCdSrcHaFu);

                            // マクロ警報発生条件をListに追加
                            macroGenList.add(genCondBO);
                        } else {
                            // マクロ警報発生条件格納用BO
                            MacroAlarmGenCondBO genMacroCondBO = new MacroAlarmGenCondBO();

                            // マクロ警報・マクロ警報発生条件件数0件時データをセットする
                            genMacroCondBO = getGenCondCntZeroBO(context,
                                    req,
                                    macroSrcBO,
                                    map,
                            // v3_2-35 追加開始
                                    //mapHaFu);
                                    mapHaFu,
                                    macroAlarmBO);
                            // v3_2-35 追加終了

                            // マクロ警報発生条件をListに追加
                            macroGenList.add(genMacroCondBO);
                        }
                    }
                // 取得したマクロ警報発生条件情報を結果電文に追加
                bo.setMacroAlarmGenCondList(macroGenList);
                }
                // マクロの成立条件が１つでかつ
                // マクロ警報とマクロ警報条件の設備が同一設備であった場合で
                // マクロ警報取得処理で警報計測値グループＩＤが
                // 取得出来た場合警報計測値履歴情報を取得します。
                if (macroCnt == 1
                        && macroAlarmBO.getSotiID().equals(macroSotiId)
                        && macroAlarmBO.getKeisokuGID() != NullValueConstants.LONG_NULL) {
                    if (MHH.isDebug()) {
                        MHH.debug("マクロ警報・警報計測値履歴情報を取得");
                    }

                    // 警報計測値履歴情報取得実行
                    MacroMeasHistoryDAO alarmHistryDAO = new MacroMeasHistoryDAO();
                    List genHistoryList = (List)alarmHistryDAO.select(conn, macroAlarmBO);
                    // 警報計測値履歴情報をマクロ警報情報に追加
                    macroAlarmBO.setDetailList(genHistoryList);
                }

                // 取得したマクロ情報を結果電文に追加
                bo.setMacroAlarmBO(macroAlarmBO);

            }

            // 処理ステータスを結果電文へ格納
            bo.setProcessResult(ProcessResultConstants.NORMAL);

            //値を設定 クライアント側へ送信
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, bo);

            if (MHH.isDebug()) {
                MHH.debug("マクロ警報条件表示取得処理実行:End " +  this.getClass().getName());
            }
        } catch (ClassCastException e) {
            if (MHH.isDebug()) {
                MHH.debug("ClassCastException IN: Error:doMain " + e.toString());
            }
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (SQLException e) {
            if (MHH.isDebug()) {
                MHH.debug("SQLException IN:MacroAlarmCondDispBC Error: " + e.toString());
            }
            throw new BusinessComponentException(e.getMessage(), e);
        // CWK2-0242 PT2 追加開始
        } catch (EscapeBusinessComponentException e) {

            throw e;
        // CWK2-0242 PT2 追加終了
        } catch (Exception e) {
            if (MHH.isDebug()) {
                MHH.debug("Exception IN: Error:doMain " + e.toString());
            }
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] しきい値警報区分から警報識別詳細ＣＤへの変換処理です。</p>
     * <p>[詳 細] このクラスで定義している変換テーブルに従い、値を変換します。</p>
     * <p>[備 考] しきい値警報区分は警報識別詳細ＣＤに必ず変換されます。
     *            万が一変換できない場合は論理ヌル値を返します。</p>
     * <p>[履 歴] CWK2-0244 SI4対応により追加。</p>
     * @param sikikhkbn  しきい値警報区分
     * @return keihosistCd 警報識別詳細ＣＤ
     */
    private int sikikhkbnToKeihosistCd(int sikikhkbn) {
        int keihosistCd = NullValueConstants.INT_NULL;
        for (int i = 0; i < SIKIKHKBN_TO_KEIHOSISTCD_LEN; i++) {
            if (sikikhkbn == SIKIKHKBN_TO_KEIHOSISTCD[i][0]) {
                keihosistCd = SIKIKHKBN_TO_KEIHOSISTCD[i][1];
                break;
            }
        }
        return keihosistCd;
    }

    /**
     * <p>[概 要] しきい値警報区分から警報識別ＣＤへの変換処理です。</p>
     * <p>[詳 細] このクラスで定義している変換テーブルに従い、値を変換します。</p>
     * <p>[備 考] しきい値警報区分は警報識別ＣＤに必ず変換されます。
     *            万が一変換できない場合は論理null値を返します。</p>
     * <p>[履 歴] v3_2-35 対応により追加。</p>
     * @param sikikhkbn  しきい値警報区分
     * @return keihosibtCd 警報識別ＣＤ
     */
    private int sikikhkbnToKeihosibtCd(int sikikhkbn) {
        int keihosibtCd = NullValueConstants.INT_NULL;
        for (int i = 0; i < SIKIKHKBN_TO_KEIHOSIBTCD_LEN; i++) {
            if (sikikhkbn == SIKIKHKBN_TO_KEIHOSIBTCD[i][0]) {
                keihosibtCd = SIKIKHKBN_TO_KEIHOSIBTCD[i][1];
                break;
            }
        }
        return keihosibtCd;
    }

    /**
     * <p>[概 要] 時間しきい値履歴取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param req 要求電文オブジェクト格納オブジェクト
     * @param macroTmSiki 時間しきい値履歴検索格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException ＳＱＬ実行に失敗した場合
     */
    //CW22-0151SI修正開始
    //private void selectMacroTimeSiki(
    //        BusinessComponentContext context,
    //        MacroAlarmReqMsgBO req,
    //        MacroTimeSikiBO macroTmSiki)
    //throws BusinessComponentException, EscapeBusinessComponentException, SQLException {
    private void selectMacroTimeSiki(
            BusinessComponentContext context,
            MacroAlarmReqMsgBO req,
            MacroTimeSikiBO macroTmSiki,long  keihoID)
    throws BusinessComponentException, EscapeBusinessComponentException, SQLException {
    //CW22-0151SI修正終了           
        // 時間しきい値履歴取得処理
        try {
            // コネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // 共通情報取得
            String userId = req.getUserId();

            // ログ出力情報格納
            macroTmSiki.setUserId(userId);
            //CW22-0151SI 修正開始
            // 警報ＩＤ取得パラメータ格納
            //macroTmSiki.setAlarmID(req.getAlarmHistoryID());
            macroTmSiki.setAlarmID(keihoID);
            //CW22-0151SI 修正終了

            if (MHH.isDebug()) {
                MHH.debug("時間しきい値履歴取得処理実行パラメータ:userId" + userId);
                MHH.debug("時間しきい値履歴取得処理実行:IN ");
            }
            // 時間しきい値履歴取得処理に使用する検索条件取得処理の実行
            MacroTimeSikiDAO macroTimeSikiDAO = new MacroTimeSikiDAO();
            List macroTmSikiHeaderList = (List)macroTimeSikiDAO.select(conn, macroTmSiki);
            if (MHH.isDebug()) {
                MHH.debug("時間しきい値履歴取得処理実行:OUT");
            }

            // マクロ警報発生条件取得件数
            int macroTmSikiHeaderListCnt = macroTmSikiHeaderList.size();
            if (MHH.isDebug()) {
                MHH.debug("時間しきい値履歴取得結果:macroTmSikiHeaderListCnt = " + macroTmSikiHeaderListCnt);
            }
            if (macroTmSikiHeaderListCnt > 0) {
                macroTmSiki = (MacroTimeSikiBO) macroTmSikiHeaderList.get(0);
                if (MHH.isDebug()) {
                    MHH.debug("時間しきい値履歴取得結果:MacroTimeSikiBO = " + macroTmSiki.toString());
                }
            }
        } catch (SQLException e) {
            if (MHH.isDebug()) {
                MHH.debug("SQLException IN: Error: " + e.toString());
            }
            throw e;
        } catch (Exception e) {
            if (MHH.isDebug()) {
                MHH.debug("Exception IN: Error: " + e.toString());
            }
            throw new BusinessComponentException(e.getMessage(), e);
        }
        if (MHH.isDebug()) {
            MHH.debug("selectMacroTimeSiki success");
        }

    }

    /**
     * <p>[概 要] 実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }

    /**
     * <p>[概 要] 0件時マクロ警報発生条件情報エラー処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param req 結果電文格納オブジェクト
     * @param bo 要求電文格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void macroAlarmCondDispErr(
            BusinessComponentContext context,
            MacroAlarmReqMsgBO req,
            MacroAlarmCondDispBO bo) throws
            BusinessComponentException {

        // エラー時のメッセージ
        String [] strErrMessageValues = new String[2];
        strErrMessageValues[0] = E_KEIHOR;
        // 警報履歴ＩＤ
        strErrMessageValues[1] = String.valueOf(req.getAlarmHistoryID());

        if (MHH.isDebug()) {
            MHH.debug("マクロ警報情報取得処理実行:DATA Not FOUNT");
            MHH.debug("エラー情報を結果電文へ格納:start ");
        }
        // ログ出力
        // CWK2-0136 FC2 修正開始
        //ErrorLogHelper logHelper = new ErrorLogHelper();
        WarningLogHelper logHelper = new WarningLogHelper();
        // CWK2-0136 FC2 修正終了
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(NODATA_ERROR_LOG);
        logHelper.setMessageValues(strErrMessageValues);
        logHelper.writeLog();
        // エラー情報を結果電文へ格納
        bo.setDialogMessageId(NODATA_ERROR);
        bo.setDialogMessage(MessageHandlerUtil.getMessage(NODATA_ERROR));
        bo.setProcessResult(ProcessResultConstants.ERROR);
        // 結果電文をコンポーネントコンテキストに格納
        context.put(ICsMessage.RESPONSE_MESSAGE_KEY, bo);
        if (MHH.isDebug()) {
            MHH.debug("エラー情報を結果電文へ格納:end ");
        }
        StringBuffer sbError = new StringBuffer(FUNCTION_NAME);
        sbError.append(":件数0件");
        throw new BusinessComponentException(sbError.toString());
    }

    /**
     * <p>[概 要] 0件時マクロ警報発生条件情報設定処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param genCondZeroBO マクロ警報発生条件情報
     */
    private void getGenCondZeroBO(
            MacroAlarmGenCondBO genCondZeroBO)
    {
        // 警報発生・復旧日時
        genCondZeroBO.setKhafuDT(HEHUCD_ZERO_DT);
        // 監視装置ＩＤ
        genCondZeroBO.setSotiID("");
        // 発生・復旧名称（警報履歴）
        genCondZeroBO.setHeHuNM(StringUtil.leftPadding(
                PaddingCharConstants.DOUBLE_QUEST,
                PaddingCharConstants.DOUBLE_QUEST,
                4));
        // ビルランク名称
        genCondZeroBO.setBlRankNM(PaddingCharConstants.DOUBLE_QUEST);
        // 設置フロア名称
        genCondZeroBO.setFloorNM(StringUtil.leftPadding(
                PaddingCharConstants.DOUBLE_QUEST,
                PaddingCharConstants.DOUBLE_QUEST,
                10));
        // 警報内容名称設定
        genCondZeroBO.setKeihouNM(StringUtil.leftPadding(
                PaddingCharConstants.DOUBLE_QUEST,
                PaddingCharConstants.DOUBLE_QUEST,
                30));
        // 警報種別名称設定
        genCondZeroBO.setKeihouSbtNM(StringUtil.leftPadding(
                PaddingCharConstants.DOUBLE_QUEST,
                PaddingCharConstants.DOUBLE_QUEST,
                10));
        // 警報日時識別
        genCondZeroBO.setKeihoDtSbt(NullValueConstants.INT_NULL);
        // 対応分類名称
        // CWK2-0206 PT2 修正開始
        //genCondZeroBO.setTaioubunruiNM(PaddingCharConstants.DOUBLE_HYPHEN);
        genCondZeroBO.setTaioubunruiNM(StringUtil.rightPadding("", PaddingCharConstants.DOUBLE_QUEST, 30));
        // CWK2-0206 PT2 修正終了
        // ブロック支店名称
        genCondZeroBO.setSitenNM(StringUtil.leftPadding(
                PaddingCharConstants.DOUBLE_QUEST,
                PaddingCharConstants.DOUBLE_QUEST,
                10));
        // 県域支店名称
        genCondZeroBO.setEigyoNM(StringUtil.leftPadding(
                PaddingCharConstants.DOUBLE_QUEST,
                PaddingCharConstants.DOUBLE_QUEST,
                10));
        // サービスセンタ名称
        genCondZeroBO.setScNM(StringUtil.leftPadding(
                PaddingCharConstants.DOUBLE_QUEST,
                PaddingCharConstants.DOUBLE_QUEST,
                20));
        // ビル名称
        genCondZeroBO.setBillNM(StringUtil.leftPadding(
                PaddingCharConstants.DOUBLE_QUEST,
                PaddingCharConstants.DOUBLE_QUEST,
                24));
        // 監視装置名称（共有）
        genCondZeroBO.setSotNM1(StringUtil.leftPadding(
                PaddingCharConstants.DOUBLE_QUEST,
                PaddingCharConstants.DOUBLE_QUEST,
                30));
        // 監視装置名称（個別）
        genCondZeroBO.setSotNM2(PaddingCharConstants.DOUBLE_HYPHEN);
        // 号器
        genCondZeroBO.setGoki(NullValueConstants.INT_NULL);
        // 資産管理会社名称（ビル）
        genCondZeroBO.setSisnkaiBkNM(StringUtil.leftPadding(
                PaddingCharConstants.DOUBLE_QUEST,
                PaddingCharConstants.DOUBLE_QUEST,
                40));
        // 資産管理会社名称（装置）
        genCondZeroBO.setSisnkaiSoNM(StringUtil.leftPadding(
                PaddingCharConstants.DOUBLE_QUEST,
                PaddingCharConstants.DOUBLE_QUEST,
                40));
        // 件数
        genCondZeroBO.setRowCnt(NullValueConstants.INT_NULL); // 件数
    }

    /**
     * <p>[概 要] 復旧0件時マクロ警報発生条件情報設定処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param req 要求電文オブジェクト格納オブジェクト
     * @param macroSrcBO マクロ警報発生条件取得検索条件
     * @param map ビルランク格納Map
     * @param mapHaFu 発生復旧格納Map
     * @param macroAlarmBO マクロ警報情報オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException SQL異常
     * @return マクロ警報発生条件情報
     */
    private MacroAlarmGenCondBO getGenCondCntZeroBO(BusinessComponentContext context,
            MacroAlarmReqMsgBO req,
            MacroCondSrcBO macroSrcBO,
            HashMap map,
            // v3_2-35 追加終了
            // HashMap mapHaFu)
            HashMap mapHaFu,
            MacroAlarmGenCondBO macroAlarmBO)
            // v3_2-35 追加終了
    throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        // 戻り値のマクロ警報発生条件情報
        MacroAlarmGenCondBO macroAlarm = new MacroAlarmGenCondBO();
        int srcHeHuNM = macroSrcBO.getHeHuFlg();
        if (MHH.isDebug()) {
            MHH.debug("マクロ警報・0件時マクロ警報発生条件発生復旧データの取得");
        }
        // マクロ警報発生条件発生復旧の取得
        String getSrcKeyHaFu = Integer.toString(macroSrcBO.getHeHuFlg());
        String sisnkaiCdSrcHaFu = getValueHeFu(getSrcKeyHaFu, mapHaFu);

        // v3_2-35 変更開始
        // if (srcHeHuNM == HEHUCD_HU) {
        // マクロ警報発生条件が復旧、且つマクロ警報が発生の場合
        if (srcHeHuNM == HEHUCD_HU
                && macroAlarmBO.getHeHuFlg() == HEHUCD_HA) {
        // v3_2-35 変更終了
            if (MHH.isDebug()) {
                MHH.debug("0件時マクロ警報発生条件発生復旧データの取得:復旧");
            }
            // 復旧以外で0件の場合
            // マクロ警報発生条件データをセットする
            macroAlarm = getGenCondHuBO(context,
                    req,
                    macroSrcBO,
                    map,
                    mapHaFu);
        } else {
            if (MHH.isDebug()) {
                MHH.debug("0件時マクロ警報発生条件発生復旧データの取得:復旧以外");
            }
            // 復旧以外で0件の場合
            // マクロ警報発生条件データをセットする
            getGenCondZeroBO(macroAlarm);
        }
        macroAlarm.setSrcHeHuNM(sisnkaiCdSrcHaFu);
        return macroAlarm;

    }

    /**
     * <p>[概 要] 復旧0件時マクロ警報発生条件情報設定処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param req 要求電文オブジェクト格納オブジェクト
     * @param macroSrcBO マクロ警報発生条件取得検索条件
     * @param map ビルランク格納Map
     * @param mapHaFu 発生復旧格納Map
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException SQL異常
     * @return マクロ警報発生条件情報
     */
    private MacroAlarmGenCondBO getGenCondHuBO(BusinessComponentContext context,
            MacroAlarmReqMsgBO req,
            MacroCondSrcBO macroSrcBO,
            HashMap map,
            HashMap mapHaFu)
    throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        if (MHH.isDebug()) {
            MHH.debug("0件時マクロ警報発生条件発生復旧データの取得:復旧");
        }

        // コネクションの取得
        DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

        // 戻り値のマクロ警報発生条件情報
        MacroAlarmGenCondBO macroAlarm = new MacroAlarmGenCondBO();

        // マクロ条件ビル情報取得
        MacroAlarmBillInfoGetDAO maBillInfo = new MacroAlarmBillInfoGetDAO();

        List billInfoList = (List)maBillInfo.select(conn, macroSrcBO);
        int macroAlarmCnt = billInfoList.size();
        if (MHH.isDebug()) {
            MHH.debug("0件時マクロ警報発生条件発生復旧データの取得:マクロ条件ビル情報取得");
            MHH.debug("0件時マクロ警報発生条件発生復旧データの取得:macroAlarmCnt = " + macroAlarmCnt);
        }
        if (macroAlarmCnt > 0) {
            // 監視装置情報からマクロ条件データを作成
            MacroAlarmGenCondBO srcBO = (MacroAlarmGenCondBO)billInfoList.get(0);
            // 警報発生・復旧日時
            macroAlarm.setKhafuDT(HEHUCD_HU_DT);
            // 発生・復旧名称（警報履歴）
            macroAlarm.setHeHuNM("");
            // ビルランク名称
            String billRank = getValueBillRank(String.valueOf(srcBO.getBlRankCD()), map);
            macroAlarm.setBlRankNM(billRank);
            // 設置フロア名称
            macroAlarm.setFloorNM(srcBO.getFloorNM());
            // 警報日時識別
            macroAlarm.setKeihoDtSbt(NullValueConstants.INT_NULL);
            // ブロック支店名称
            macroAlarm.setSitenNM(srcBO.getSitenNM());
            // 県域支店名称
            macroAlarm.setEigyoNM(srcBO.getEigyoNM());
            // サービスセンタ名称
            macroAlarm.setScNM(srcBO.getScNM());
            // ビル名称
            macroAlarm.setBillNM(srcBO.getBillNM());
            // 監視装置名称（共有）
            macroAlarm.setSotNM1(srcBO.getSotNM1());
            // 監視装置名称（個別）
            macroAlarm.setSotNM2(srcBO.getSotNM2());
            // 号器
            macroAlarm.setGoki(srcBO.getGoki());
            // 資産管理会社名称（ビル）
            macroAlarm.setSisnkaiBkNM(srcBO.getSisnkaiBkNM());
            // 資産管理会社名称（装置）
            macroAlarm.setSisnkaiSoNM(srcBO.getSisnkaiSoNM());
            // 警報内容名称設定
            // CWK2-0138 PT2 修正開始
            //String keihounaiyoNM = selecKeihouNaiyoNM(context,
            //        req,
            //        macroSrcBO);
            String keihounaiyoNM = getKeihouNaiyo(conn, req, macroSrcBO);
            // CWK2-0138 PT2 修正終了
            macroAlarm.setKeihouNM(keihounaiyoNM);
            // 警報種別ＣＤ
            macroAlarm.setKeihouSbtCD(macroSrcBO.getKeihouSbtCD());
            // 警報種別名称設定
            String keihouSbtNM = selecKeihouSbtNM(context,
                    req,
                    macroSrcBO);
            macroAlarm.setKeihouSbtNM(keihouSbtNM);
            // v3_2-35 変更開始
            // //対応分類名称設定
            // // CWk2-0206 PT2 修正開始
            // //String taioubunruiNM = selecTaioubunruiNM(context,
            // //        req,
            // //        macroSrcBO);
            // String taioubunruiNM = getTaioBunrui(conn, macroSrcBO);
            // // CWk2-0206 PT2 修正終了
            // macroAlarm.setTaioubunruiNM(taioubunruiNM);
            if (srcBO.getSisnkaiBillCd() == NullValueConstants.INT_NULL) {
                macroAlarm.setTaioubunruiCD(NullValueConstants.INT_NULL);
                macroAlarm.setTaioubunruiNM(PaddingCharConstants.DOUBLE_HYPHEN);
            } else {
                SupportInfoSelectInputBO inputBo = new SupportInfoSelectInputBO();
                inputBo.setSotiId(macroSrcBO.getSotiID());
                inputBo.setSisnkaiBillCd(srcBO.getSisnkaiBillCd());
                inputBo.setSisnkaiSotCdw(srcBO.getSisnkaiSoCd());
                inputBo.setBillIdw(macroSrcBO.getBillID());
                inputBo.setKeihouCdw(macroSrcBO.getKeihouCD());
                inputBo.setKeihousbtCdw(macroSrcBO.getKeihouSbtCD());
                inputBo.setKeihoSibtCdw(macroSrcBO.getKeihoSibtCD());
                inputBo.setKeihoSistCdw(macroSrcBO.getKeihoSistCD());
                SupportInfoMonitorSelectDAO selectDAO = new SupportInfoMonitorSelectDAO(null);
                List taiouBunruiList = (List) selectDAO.select(conn, inputBo);
                SupportInfoSelectResultBO taiouBunruiBo = (SupportInfoSelectResultBO)taiouBunruiList.get(0);
                macroAlarm.setTaioubunruiCD(taiouBunruiBo.getTaioubunruiCd());
                macroAlarm.setTaioubunruiNM(taiouBunruiBo.getTaioubunruiNm());
            }
            // v3_2-35 変更終了

            // 件数
            macroAlarm.setRowCnt(1);
            if (MHH.isDebug()) {
                MHH.debug("0件時マクロ警報発生条件発生復旧データの取得:keihounaiyoNM = " + keihounaiyoNM);
                MHH.debug("0件時マクロ警報発生条件発生復旧データの取得:keihouSbtNM = " + keihouSbtNM);
                // v3_2-35 変更開始
                // MHH.debug("0件時マクロ警報発生条件発生復旧データの取得:taioubunruiNM = " + taioubunruiNM);
                MHH.debug("0件時マクロ警報発生条件発生復旧データの取得:taioubunruiNM = " + macroAlarm.getTaioubunruiNM());
                // v3_2-35 変更終了
            }
        } else {
            // 0件時マクロ警報発生条件情報設定処理を行なう
            getGenCondZeroBO(macroAlarm);
        }

        return macroAlarm;

    }

    /**
     * <p>[概 要] 警報内容名称取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param req 要求電文オブジェクト格納オブジェクト
     * @param macroSrcBO マクロ警報発生条件取得検索条件
     * @throws SQLException ＳＱＬ実行に失敗した場合
     * @return 警報内容名称
     */
    // CWK2-0138 PT2 修正開始
    //private String selecKeihouNaiyoNM(
    //        BusinessComponentContext context,
    //        MacroAlarmReqMsgBO req,
    //        MacroCondSrcBO macroSrcBO)
    //throws BusinessComponentException, EscapeBusinessComponentException, SQLException
    private String selecKeihouNaiyoNM(
            DBConnection conn,
            MacroAlarmReqMsgBO req,
            MacroCondSrcBO macroSrcBO)
    throws SQLException
    // CWK2-0138 PT2 修正終了
    {
        // 警報内容名称
        // CWK2-0138 PT2 修正開始
        //String keihouNaiyoNM = "";
        String keihouNaiyoNM = null;
        // CWK2-0138 PT2 修正終了
        // 警報内容名称取得処理
        // Cwk2-0138 PT2 削除行
        //try {
            // CWK2-0138 PT2 削除開始
            //// コネクションの取得
            //DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);
            // CWK2-0138 PT2 削除終了

            // 共通情報取得
            String userId = req.getUserId();

            // 警報内容名称取得のためのＤＢ検索オブジェクト
            MacroKeihoBO macroKeihoBO = new MacroKeihoBO();

            // ログ出力情報格納
            macroKeihoBO.setUserId(userId);

            // 警報内容名称取得パラメータ(警報内容ＣＤ)格納
            int keihouNaiyoCD = macroSrcBO.getKeihouCD();
            macroKeihoBO.setKeihouCD(keihouNaiyoCD);

            // 警報内容名称取得処理実行
            MacroAlarmKeihouNaiyoGetDAO macroAlarmKeihouNaiyo = new MacroAlarmKeihouNaiyoGetDAO();
            if (MHH.isDebug()) {
                MHH.debug("警報内容名称取得処理実行パラメータ:userId = " + userId);
                MHH.debug("警報内容名称取得処理実行パラメータ:keihouNaiyoCD = " + keihouNaiyoCD);
                MHH.debug("警報内容名称取得処理実行:IN ");
            }
            List macroAlarmKeihouNaiyoList = (List) macroAlarmKeihouNaiyo.select(conn, macroKeihoBO);
            if (MHH.isDebug()) {
                MHH.debug("警報内容名称取得処理実行:OUT");
            }
            // 警報内容名称取得処理実行結果受け取り件数判定
            int macroAlarmKeihouNaiyoListCnt = macroAlarmKeihouNaiyoList.size();
            if (MHH.isDebug()) {
                MHH.debug("警報内容名称取得処理結果:start:macroAlarmKeihouNaiyoListCnt = " + macroAlarmKeihouNaiyoListCnt);
            }
            if (macroAlarmKeihouNaiyoListCnt > 0) {
                MacroKeihoBO macroKeihoSbtBO = (MacroKeihoBO) macroAlarmKeihouNaiyoList.get(0);
                keihouNaiyoNM = macroKeihoSbtBO.getKeihouNM();
            // CWK2-0138 PT2 削除開始
            //} else {
            //    keihouNaiyoNM = StringUtil.rightPadding(
            //            PaddingCharConstants.DOUBLE_QUEST,
            //            PaddingCharConstants.DOUBLE_QUEST,
            //            30);
            // CWK2-0138 PT2 削除終了
            }
        // CWK2-0138 PT2 削除開始
        //} catch (ClassCastException e) {
        //    if (MHH.isDebug()) {
        //        MHH.debug("ClassCastException IN: Error: " + e.toString());
        //    }
        //    throw new BusinessComponentException(e.getMessage(), e);
        //} catch (SQLException e) {
        //    if (MHH.isDebug()) {
        //        MHH.debug("SQLException IN: Error: " + e.toString());
        //    }
        //    throw e;
        //} catch (Exception e) {
        //    if (MHH.isDebug()) {
        //        MHH.debug("Exception IN: Error: " + e.toString());
        //    }
        //    throw new BusinessComponentException(e.getMessage(), e);
        //}
        // CWK2-0138 PT2 削除終了
        if (MHH.isDebug()) {
            MHH.debug("selecKeihouNaiyoNM success");
        }
        return keihouNaiyoNM;
    }

    /**
     * <p>[概 要] 警報種別名称取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param req 要求電文オブジェクト格納オブジェクト
     * @param macroSrcBO マクロ警報発生条件取得検索条件
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException ＳＱＬ実行に失敗した場合
     * @return 警報種別名称
     */
    private String selecKeihouSbtNM(
            BusinessComponentContext context,
            MacroAlarmReqMsgBO req,
            MacroCondSrcBO macroSrcBO)
    throws BusinessComponentException, EscapeBusinessComponentException, SQLException
    {
        // 警報種別名称
        String keihouSbtNM = "";
        // 警報種別名称取得処理
        try {
            // コネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // 共通情報取得
            String userId = req.getUserId();

            // 警報種別名称取得のためのＤＢ検索オブジェクト
            MacroKeihoBO macroKeihoBO = new MacroKeihoBO();

            // ログ出力情報格納
            macroKeihoBO.setUserId(userId);

            // 警報種別名称取得パラメータ(警報種別ＣＤ)格納
            int keihouSbtCD = macroSrcBO.getKeihouSbtCD();
            macroKeihoBO.setKeihouSbtCD(keihouSbtCD);

            // 警報種別名称取得処理実行
            MacroAlarmKeihouSbtGetDAO macroAlarmKeihouSbt = new MacroAlarmKeihouSbtGetDAO();
            if (MHH.isDebug()) {
                MHH.debug("警報種別名称取得処理実行パラメータ:userId = " + userId);
                MHH.debug("警報種別名称取得処理実行パラメータ:keihouSbtCD = " + keihouSbtCD);
                MHH.debug("警報種別名称取得処理実行:IN ");
            }
            List macroAlarmKeihouSbtList = (List) macroAlarmKeihouSbt.select(conn, macroKeihoBO);
            if (MHH.isDebug()) {
                MHH.debug("警報種別名称取得処理実行:OUT");
            }
            // 警報種別取得処理実行結果受け取り件数判定
            int macroAlarmKeihouSbtListCnt = macroAlarmKeihouSbtList.size();
            if (MHH.isDebug()) {
                MHH.debug("警報種別名称取得処理結果:start:macroAlarmKeihouSbtListCnt = " + macroAlarmKeihouSbtListCnt);
            }
            if (macroAlarmKeihouSbtListCnt > 0) {
                MacroKeihoBO macroKeihoSbtBO = (MacroKeihoBO) macroAlarmKeihouSbtList.get(0);
                keihouSbtNM = macroKeihoSbtBO.getKeihouSbtNM();
            } else {
                keihouSbtNM = StringUtil.rightPadding(
                        PaddingCharConstants.DOUBLE_QUEST,
                        PaddingCharConstants.DOUBLE_QUEST,
                        10);
            }
        } catch (ClassCastException e) {
            if (MHH.isDebug()) {
                MHH.debug("ClassCastException IN: Error: " + e.toString());
            }
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (SQLException e) {
            if (MHH.isDebug()) {
                MHH.debug("SQLException IN: Error: " + e.toString());
            }
            throw e;
        } catch (Exception e) {
            if (MHH.isDebug()) {
                MHH.debug("Exception IN: Error: " + e.toString());
            }
            throw new BusinessComponentException(e.getMessage(), e);
        }
        if (MHH.isDebug()) {
            MHH.debug("selecKeihouSbtNM success");
        }
        return keihouSbtNM;
    }

    /**
     * <p>[概 要] 対応分類名称取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0206 PT2 対応により削除。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param req 要求電文オブジェクト格納オブジェクト
     * @param macroSrcBO マクロ警報発生条件取得検索条件
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException ＳＱＬ実行に失敗した場合
     * @return 対応分類名称
     */
    //private String selecTaioubunruiNM(
    //        BusinessComponentContext context,
    //        MacroAlarmReqMsgBO req,
    //        MacroCondSrcBO macroSrcBO)
    //throws BusinessComponentException, EscapeBusinessComponentException, SQLException
    //{
    //    // 対応分類名称
    //    String taioubunruiNM = "";
    //    // 対応分類名称取得処理
    //    try {
    //        // コネクションの取得
    //        DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);
    //
    //        // 共通情報取得
    //        String userId = req.getUserId();
    //
    //        // 対応分類名称取得のためのＤＢ検索オブジェクト
    //        MacroKeihoBO macroKeihoBO = new MacroKeihoBO();
    //
    //        // ログ出力情報格納
    //        macroKeihoBO.setUserId(userId);
    //
    //        // 対応分類名称取得パラメータ(地気ＩＤ)格納
    //        String chikiId = macroSrcBO.getChikiId();
    //        macroKeihoBO.setChikiId(chikiId);
    //
    //        // 対応分類名称取得処理実行
    //        MacroAlarmChikiTaioGetDAO macroAlarmChikiTaio = new MacroAlarmChikiTaioGetDAO();
    //        if (MHH.isDebug()) {
    //            MHH.debug("対応分類名称取得処理実行パラメータ:userId = " + userId);
    //            MHH.debug("対応分類名称取得処理実行パラメータ:chikiId = " + chikiId);
    //            MHH.debug("対応分類名称取得処理実行:IN ");
    //        }
    //        List macroAlarmChikiTaioList = (List) macroAlarmChikiTaio.select(conn, macroKeihoBO);
    //        if (MHH.isDebug()) {
    //            MHH.debug("対応分類名称取得処理実行:OUT");
    //        }
    //        // 対応分類名称取得処理実行結果受け取り件数判定
    //        int macroAlarmChikiTaioListCnt = macroAlarmChikiTaioList.size();
    //        if (MHH.isDebug()) {
    //            MHH.debug("対応分類名称取得処理結果:start:macroAlarmChikiTaioListCnt = " + macroAlarmChikiTaioLis//tCnt);
    //        }
    //        if (macroAlarmChikiTaioListCnt > 0) {
    //            MacroKeihoBO macroChikiTaioBO = (MacroKeihoBO) macroAlarmChikiTaioList.get(0);
    //            taioubunruiNM = macroChikiTaioBO.getTaioubunruiNM();
    //        } else {
    //            taioubunruiNM = PaddingCharConstants.DOUBLE_HYPHEN;
    //        }
    //    } catch (ClassCastException e) {
    //        if (MHH.isDebug()) {
    //            MHH.debug("ClassCastException IN: Error: " + e.toString());
    //        }
    //        throw new BusinessComponentException(e.getMessage(), e);
    //    } catch (SQLException e) {
    //        if (MHH.isDebug()) {
    //            MHH.debug("SQLException IN: Error: " + e.toString());
    //        }
    //        throw e;
    //    } catch (Exception e) {
    //        if (MHH.isDebug()) {
    //            MHH.debug("Exception IN: Error: " + e.toString());
    //        }
    //        throw new BusinessComponentException(e.getMessage(), e);
    //    }
    //    if (MHH.isDebug()) {
    //        MHH.debug("selecTaioubunruiNM success");
    //    }
    //    return taioubunruiNM;
    //}

    /**
     * <p>[概 要] 発生／復旧区分取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param key 抽出キー
     * @param map 発生／復旧区分Hapオブジェクト
     * @return 発生／復旧区分
     */
    private String getValueHeFu(
            String key,
            HashMap map)
    {
        String sisnkaiCdHaFu = (String)map.get(key);
        if (sisnkaiCdHaFu == null) {
            // 全角の"？"二文字代入
            sisnkaiCdHaFu = StringUtil.rightPadding(
                    PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 4);
            if (MHH.isDebug()) {
                MHH.debug("発生復旧の取得処理:全角の？一文字代入");
            }
        }
        return sisnkaiCdHaFu;
    }

    /**
     * <p>[概 要] 発生／復旧区分取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param req 要求電文オブジェクト格納オブジェクト
     * @param map 発生／復旧区分Hapオブジェクト
     * @throws SQLException ＳＱＬ実行に失敗した場合
     */
    private void selectHeFu(
            BusinessComponentContext context,
            MacroAlarmReqMsgBO req,
            HashMap map)
    throws SQLException
    {
        // コネクションの取得
        DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

        // 発生／復旧区分取得処理
        Iterator it = MultipurpCodeManager.getMultipurpCodeIt(conn, MultipurpCodeManager.GEN_REST_KBN);
        HashMap data = null;

        if (it != null) {
            while (it.hasNext()) {
                data = (HashMap) it.next();
                map.put(data.get(MultipurpCodeManager.CODE_PROP),
                        data.get(MultipurpCodeManager.CODE_PROP1));
            }
        }
        if (MHH.isDebug()) {
            MHH.debug("mapHeHuFlg = " + map.toString());
        }

    }

    /**
     * <p>[概 要] ビルランク取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param key 抽出キー
     * @param map ビルランクHapオブジェクト
     * @return ビルランク
     */
    private String getValueBillRank(
            String key,
            HashMap map)
    {
        String sisnkaiCd = "";
        sisnkaiCd = (String)map.get(key);
        if (sisnkaiCd == null) {
            // 全角の"？"一文字代入
            sisnkaiCd = PaddingCharConstants.DOUBLE_QUEST;
            if (MHH.isDebug()) {
                MHH.debug("ビルランクの取得処理:全角の？一文字代入");
            }
        }
        return sisnkaiCd;
    }

    /**
     * <p>[概 要] ビルランク取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param map ビルランクHapオブジェクト
     * @throws SQLException ＳＱＬ実行に失敗した場合
     */
    private void selectBillRank(
            DBConnection conn,
            HashMap map) throws SQLException
    {
        // ビルランク取得処理
        Iterator it = MultipurpCodeManager.getMultipurpCodeIt(conn, MultipurpCodeManager.BILL_RANK);
        HashMap data = null;

        if (it != null) {
            while (it.hasNext()) {
                data = (HashMap) it.next();
                map.put(data.get(MultipurpCodeManager.CODE_PROP),
                        data.get(MultipurpCodeManager.CODE_PROP_NM));
            }
        }
        if (MHH.isDebug()) {
            MHH.debug("mapBlrank = " + map.toString());
        }

    }

    /**
     * <p>[概 要] 警報内容を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0138 PT2 対応により追加。</p>
     * @param conn ＤＢコネクション
     * @param request マクロ警報情報表示要求電文
     * @param macroCondSrcBo マクロ警報発生条件検索条件
     * @return 警報内容
     * @throws SQLException ビル情報の取得に失敗した場合
     */
    private String getKeihouNaiyo(DBConnection conn,
            MacroAlarmReqMsgBO request,
            MacroCondSrcBO macroCondSrcBo)
    throws SQLException {

        String keihouNaiyo1 = null;
        String keihouNaiyo2 = null;
        StringBuffer sb = new StringBuffer();

        // しきい値警報区分の判定
        switch (macroCondSrcBo.getSikikhKbn()) {

        case SikikhKbnConstants.GROUND:
            // 地気

            keihouNaiyo1 = selecKeihouNaiyoNM(conn, request, macroCondSrcBo);
            keihouNaiyo2 = new String();
            break;

        case SikikhKbnConstants.TIME_THRHID1:
        case SikikhKbnConstants.TIME_THRHID2:
            // 時間しきい値１
            // 時間しきい値２

            keihouNaiyo1 = selecKeihouNaiyoNM(conn, request, macroCondSrcBo);
            keihouNaiyo2 = getAlarmSbtDetail(conn, sikikhkbnToKeihosistCd(macroCondSrcBo.getSikikhKbn()));
            break;

        case SikikhKbnConstants.MONITOR_MAX:
        case SikikhKbnConstants.MONITOR_MIN:
        case SikikhKbnConstants.MAINTENANCE_MAX:
        case SikikhKbnConstants.MAINTENANCE_MIN:
            // 監視上限しきい値
            // 監視下限しきい値
            // 保全上限しきい値
            // 保全下限しきい値

            keihouNaiyo1 = selKeisokuNaiyo(conn, macroCondSrcBo.getKeihouCD());
            keihouNaiyo2 = getAlarmSbtDetail(conn, sikikhkbnToKeihosistCd(macroCondSrcBo.getSikikhKbn()));
            break;

        default:
            // 上記以外

            break;
        }

        if (keihouNaiyo1 == null || keihouNaiyo2 == null) {
            sb.append(StringUtil.rightPadding("", PaddingCharConstants.DOUBLE_QUEST, 30));
        } else {
            sb.append(keihouNaiyo1);
            sb.append(keihouNaiyo2);
        }
        return sb.toString();
    }

    /**
     * <p>[概 要] 警報識別詳細編集文字列を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0138 PT2 対応により追加。</p>
     * @param conn ＤＢコネクション
     * @param keihoSistCd 警報識別詳細ＣＤ
     * @return 編集文字列
     * @throws SQLException 編集文字列の取得に失敗した場合
     */
    private String getAlarmSbtDetail(DBConnection conn, int keihoSistCd)
    throws SQLException {

        // 汎用コードマスタよりコード属性３を取得する。
        return MultipurpCodeManager.getMultipurpCode(conn,
                MultipurpCodeManager.ALARM_SBT_DETAIL,
                String.valueOf(keihoSistCd),
                MultipurpCodeManager.CODE_PROP3);
    }

    /**
     * <p>[概 要] 計測内容名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0138 PT2 対応により追加。</p>
     * @param conn ＤＢコネクション
     * @param keisokuCd 計測内容ＣＤ
     * @return 計測内容名称
     * @throws SQLException 計測内容名称の取得に失敗した場合
     */
    private String selKeisokuNaiyo(DBConnection conn, int keisokuCd) throws SQLException {

        String keisokuNm = null;

        SelectClause select = new SelectClause();
        WhereClause where = new WhereClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_SEL);

        select.column("A_KEISOKU_NM");

        where.intColumn("A_KEISOKU_CD").equal(keisokuCd);

        Iterator it = SimpleSQLExecuter.select(conn, "E_KEISOKUNAIYO", select, where, hint).iterator();

        if (it.hasNext()) {
            HashMap map = (HashMap) it.next();
            keisokuNm = (String) map.get("A_KEISOKU_NM");
        }
        return keisokuNm;
    }

    /**
     * <p>[概 要] マクロ警報発生条件のnullチェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0242 PT2 対応により追加。</p>
     * @param macroCondSrcList マクロ警報発生条件
     * @return チェック結果
     */
    private boolean macroCondNullCheck(List macroCondSrcList) {

        int size = macroCondSrcList.size();
        for (int i = 0; i < size; i++) {

            MacroCondSrcBO macroCondSrcBO = (MacroCondSrcBO) macroCondSrcList.get(i);

            // 警報種別ＣＤと警報内容ＣＤのnullチェック
            if (macroCondSrcBO.getKeihouSbtCD() == NullValueConstants.INT_NULL
                    || macroCondSrcBO.getKeihouCD() == NullValueConstants.INT_NULL) {

                return false;
            }
        }
        return true;
    }

    /**
     * <p>[概 要] 対応分類を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0206 PT2 対応により追加。
     *            2008/01/28 v3_2-35 削除</p>
     * @param conn ＤＢコネクション
     * @param macroCondSrcBo マクロ警報発生条件検索条件
     * @return 警報内容
     * @throws SQLException 対応分類の取得に失敗した場合
     */
    //    private String getTaioBunrui(DBConnection conn,
    //            MacroCondSrcBO macroCondSrcBo)
    //    throws SQLException {
    //
    //        MacroKeihoBO macroKeihoBO = null;
    //
    //        // CWK2-0003 MA(CWK2-0058 PT3) 修正開始
    //        //macroKeihoBO = selectChiki(conn, macroCondSrcBo);
    //
    //        // しきい値警報区分の判定
    //        switch (macroCondSrcBo.getSikikhKbn()) {
    //
    //        case SikikhKbnConstants.GROUND:
    //        case SikikhKbnConstants.TIME_THRHID1:
    //        case SikikhKbnConstants.TIME_THRHID2:
    //            // 地気
    //            // 時間しきい値１
    //            // 時間しきい値２
    //
    //            // 地気検索
    //            macroKeihoBO = selectChiki(conn, macroCondSrcBo);
    //            break;
    //
    //        case SikikhKbnConstants.MONITOR_MAX:
    //        case SikikhKbnConstants.MONITOR_MIN:
    //        case SikikhKbnConstants.MAINTENANCE_MAX:
    //        case SikikhKbnConstants.MAINTENANCE_MIN:
    //            // 監視上限しきい値
    //            // 監視下限しきい値
    //            // 保全上限しきい値
    //            // 保全下限しきい値
    //
    //            // 計測検索
    //            macroKeihoBO = selectKeisoku(conn, macroCondSrcBo);
    //            break;
    //
    //        default:
    //            // 上記以外
    //
    //            break;
    //        }
    //        // CWK2-0003 MA(CWK2-0058 PT3) 修正終了
    //
    //        // 地気、計測が取得できなかった場合 "－" を返却
    //        if (macroKeihoBO == null) {
    //            return PaddingCharConstants.DOUBLE_HYPHEN;
    //        }
    //
    //        int taiouBunruiCd = NullValueConstants.INT_NULL;
    //        taiouBunruiCd = getTaiouBunruiCd(macroCondSrcBo, macroKeihoBO);
    //
    //        // 対応分類ＣＤ = null の場合 "－" を返却
    //        if (taiouBunruiCd == NullValueConstants.INT_NULL) {
    //            return PaddingCharConstants.DOUBLE_HYPHEN;
    //        }
    //
    //        // 対応分類名称を取得
    //        return selectTaioBunrui(conn, taiouBunruiCd);
    //    }

    /**
     * <p>[概 要] 地気の検索を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0206 PT2 対応により追加。
     *            2008/01/28 v3_2-35 削除</p>
     * @param conn ＤＢコネクション
     * @param condition 検索条件
     * @return 検索結果
     * @throws SQLException 地気の取得に失敗した場合
     */
    //    private MacroKeihoBO selectChiki(DBConnection conn, MacroCondSrcBO condition) throws SQLException {
    //
    //        MacroKeihoBO result = null;
    //
    //        SelectClause select = new SelectClause();
    //        WhereClause where = new WhereClause();
    //        HintClause hint = new HintClause();
    //        hint.setComment(HINT_SEL);
    //
    //        select.column("A_TAIOUBUNRUI_CD");
    //        // CWK2-0003 MA(CWK2-0058 PT3) 追加開始
    //        select.column("A_TM1_THBRI_CD");
    //        select.column("A_TM2_THBRI_CD");
    //        // CWK2-0003 MA(CWK2-0058 PT3) 追加終了
    //        where.stringColumn("A_CHIKI_ID").equal(condition.getChikiId());
    //
    //        Iterator it = SimpleSQLExecuter.select(conn, "E_CHIKI", select, where, hint).iterator();
    //
    //        if (it.hasNext()) {
    //
    //            result = new MacroKeihoBO();
    //            BigDecimal taioubunruiCd = null;
    //            HashMap map = (HashMap) it.next();
    //            taioubunruiCd = (BigDecimal) map.get("A_TAIOUBUNRUI_CD");
    //            if (taioubunruiCd != null) {
    //                result.setTaioubunruiCD(taioubunruiCd.intValue());
    //            }
    //            // CWK2-0003 MA(CWK2-0058 PT3) 追加開始
    //            BigDecimal tm1TaioubunruiCd = (BigDecimal) map.get("A_TM1_THBRI_CD");
    //            if (tm1TaioubunruiCd != null) {
    //                result.setTm1TaioubunruiCD(tm1TaioubunruiCd.intValue());
    //            }
    //            BigDecimal tm2TaioubunruiCd = (BigDecimal) map.get("A_TM2_THBRI_CD");
    //            if (tm2TaioubunruiCd != null) {
    //                result.setTm2TaioubunruiCD(tm2TaioubunruiCd.intValue());
    //            }
    //            // CWK2-0003 MA(CWK2-0058 PT3) 追加終了
    //        }
    //
    //        return result;
    //    }

    /**
     * <p>[概 要] 計測の検索を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0003 MA(CWK2-0058 PT3) 対応により追加。
     *            2008/01/28 v3_2-35 削除</p>
     * @param conn ＤＢコネクション
     * @param condition 検索条件
     * @return 検索結果
     * @throws SQLException 計測の取得に失敗した場合
     */
    //    private MacroKeihoBO selectKeisoku(DBConnection conn, MacroCondSrcBO condition) throws SQLException {
    //
    //        MacroKeihoBO result = null;
    //
    //        SelectClause select = new SelectClause();
    //        WhereClause where = new WhereClause();
    //        HintClause hint = new HintClause();
    //        hint.setComment(HINT_SEL);
    //
    //        select.column("A_KN_UP_THBRI_CD");
    //        select.column("A_KN_DN_THBRI_CD");
    //        select.column("A_HZ_UP_THBRI_CD");
    //        select.column("A_HZ_DN_THBRI_CD");
    //        where.stringColumn("A_KEISOKU_ID").equal(condition.getKeisokuId());
    //
    //        Iterator it = SimpleSQLExecuter.select(conn, "E_KEISOKU", select, where, hint).iterator();
    //
    //        if (it.hasNext()) {
    //
    //            result = new MacroKeihoBO();
    //            HashMap map = (HashMap) it.next();
    //            BigDecimal knUpTaioubunruiCd = (BigDecimal) map.get("A_KN_UP_THBRI_CD");
    //            if (knUpTaioubunruiCd != null) {
    //                result.setKnUpTaioubunruiCD(knUpTaioubunruiCd.intValue());
    //            }
    //            BigDecimal knDnTaioubunruiCd = (BigDecimal) map.get("A_KN_DN_THBRI_CD");
    //            if (knDnTaioubunruiCd != null) {
    //                result.setKnDnTaioubunruiCD(knDnTaioubunruiCd.intValue());
    //            }
    //            BigDecimal hzUpTaioubunruiCd = (BigDecimal) map.get("A_HZ_UP_THBRI_CD");
    //            if (hzUpTaioubunruiCd != null) {
    //                result.setHzUpTaioubunruiCD(hzUpTaioubunruiCd.intValue());
    //            }
    //            BigDecimal hzDnTaioubunruiCd = (BigDecimal) map.get("A_HZ_DN_THBRI_CD");
    //            if (hzDnTaioubunruiCd != null) {
    //                result.setHzDnTaioubunruiCD(hzDnTaioubunruiCd.intValue());
    //            }
    //        }
    //
    //        return result;
    //    }

    /**
     * <p>[概 要] 対応分類ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0206 PT2 対応により追加。</p>
     *            2008/01/28 v3_2-35 削除
     * @param macroCondSrcBo マクロ警報発生条件検索条件
     * @param macroKeihoBO 検索条件格納クラス
     * @return 対応分類ＣＤ
     */
    //    private int getTaiouBunruiCd(MacroCondSrcBO macroCondSrcBo, MacroKeihoBO macroKeihoBO) {
    //
    //        // CWK2-0003 MA(CWK2-0058 PT3) 修正開始
    //        // しきい値警報区分の判定
    //        switch (macroCondSrcBo.getSikikhKbn()) {
    //
    //        case SikikhKbnConstants.GROUND:
    //            // 地気
    //
    //            return macroKeihoBO.getTaioubunruiCD();
    //        case SikikhKbnConstants.TIME_THRHID1:
    //            // 時間しきい値１
    //
    //            return macroKeihoBO.getTm1TaioubunruiCD();
    //        case SikikhKbnConstants.TIME_THRHID2:
    //            // 時間しきい値２
    //
    //            return macroKeihoBO.getTm2TaioubunruiCD();
    //        case SikikhKbnConstants.MONITOR_MAX:
    //            // 監視上限しきい値
    //
    //            return macroKeihoBO.getKnUpTaioubunruiCD();
    //        case SikikhKbnConstants.MONITOR_MIN:
    //            // 監視下限しきい値
    //
    //            return macroKeihoBO.getKnDnTaioubunruiCD();
    //        case SikikhKbnConstants.MAINTENANCE_MAX:
    //            // 保全上限しきい値
    //
    //            return macroKeihoBO.getHzUpTaioubunruiCD();
    //        case SikikhKbnConstants.MAINTENANCE_MIN:
    //            // 保全下限しきい値
    //
    //            return macroKeihoBO.getHzDnTaioubunruiCD();
    //
    //        default:
    //            // 上記以外
    //
    //            return NullValueConstants.INT_NULL;
    //        }
    //        //return macroKeihoBO.getTaioubunruiCD();
    //        // CWK2-0003 MA(CWK2-0058 PT3) 修正終了
    //    }

    /**
     * <p>[概 要] 対応分類名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0206 PT2 対応により追加。</p>
     *            2008/01/28 v3_2-35 削除
     * @param conn ＤＢコネクション
     * @param taioubunruiCd 対応分類ＣＤ
     * @return 対応分類名称
     * @throws SQLException 対応分類名称の取得に失敗した場合
     */
    //    private String selectTaioBunrui(DBConnection conn, int taioubunruiCd) throws SQLException {
    //
    //        String result = null;
    //
    //        SelectClause select = new SelectClause();
    //        WhereClause where = new WhereClause();
    //        HintClause hint = new HintClause();
    //        hint.setComment(HINT_SEL);
    //
    //        select.column("A_TAIOUBUNRUI_NM");
    //
    //        where.intColumn("A_TAIOUBUNRUI_CD").equal(taioubunruiCd);
    //
    //        Iterator it = SimpleSQLExecuter.select(conn, "E_TAIO_BUNRUI", select, where, hint).iterator();
    //
    //        if (it.hasNext()) {
    //
    //            HashMap map = (HashMap) it.next();
    //            result = (String) map.get("A_TAIOUBUNRUI_NM");
    //        }
    //
    //        if (result == null) {
    //            result = StringUtil.rightPadding("", PaddingCharConstants.DOUBLE_QUEST, 30);
    //        }
    //        return result;
    //    }
}

/*
 * $Log: MacroAlarmCondDispBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
