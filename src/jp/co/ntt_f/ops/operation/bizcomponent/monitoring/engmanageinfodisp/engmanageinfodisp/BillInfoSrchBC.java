package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.engmanageinfodisp.engmanageinfodisp;

import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
// CWK2-0279 PT2 追加開始
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
// CWK2-0279 PT2 追加終了
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.common.constants.EngineFlgConstants;
// CWK2-0042 PT2 削除行
//import jp.co.ntt_f.ops.common.constants.NullValueConstants;
// CWK2-0279 PT2 追加開始
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoDtSbtFlgConstants;
// CWK2-0279 PT2 追加終了
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.PaddingCharConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.SouchiCondConstants;
import jp.co.ntt_f.ops.common.constants.TikiTansiSbtCdConstants;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.message.cs.monitoring.engmanageinfodisp.engmanageinfodisp.BillInfoBO;
import jp.co.ntt_f.ops.message.cs.monitoring.engmanageinfodisp.engmanageinfodisp.EngEquipInfoBO;
import jp.co.ntt_f.ops.message.cs.monitoring.engmanageinfodisp.engmanageinfodisp.EngManageInfoDispReqMsgBO;
import jp.co.ntt_f.ops.message.cs.monitoring.engmanageinfodisp.engmanageinfodisp.EngManageInfoDispRsltMsgBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
// CWK2-0279 PT2 削除開始
//import jp.co.ntt_f.ops.operation.bizcomponent.monitoring.bkupequipinf.bkupequipinf.BEInfoSrchSisnCdBO;
//import jp.co.ntt_f.ops.operation.bizcomponent.monitoring.bkupequipinf.bkupequipinf.ESisnKaiGetDAO;
// CWK2-0279 PT2 削除終了
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] ＥＮＧ管理情報検索コンポーネントです。</p>
 * <p>[詳 細] ＥＮＧ管理情報検索を担うクラスです。各DAOクラスを呼び出し、検索結果を返します。</p>
 * <p>[備 考] ＥＮＧ管理情報検索トランザクションクラスから呼び出されます。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/02/15 CWK2-0089 SI3 対応。
 *            2006/05/29 CWK2-0042 PT2 対応。
 *            2006/07/13 CWK2-0279 PT2 対応。
 *            2007/09/18 v3_1-99 変更。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 橋本 浩一
 * @author 2006/02/15 橋本 浩一 CWK2-0089 SI3 バグ修正
 * @author 2006/05/29 原口 雅則 CWK2-0042 PT2 バグ修正
 * @author 2006/07/13 原口 雅則 CWK2-0279 PT2 バグ修正
 * @author 2007/09/18 方 頴慧 v3_1-99 変更
 */
public class BillInfoSrchBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BillInfoSrchBC.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ＥＮＧ管理情報検索処理ビジネスコンポーネント";

    // CWK2-0279 PT2 追加開始
    /**
     * ヒント句（検索）です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment("BillInfoSrchBC");
    // CWK2-0279 PT2 追加終了

    /**
     * 画面用のエラーメッセージＩＤ（該当データ無し）です。
     */
    private static final String NODATA_ERROR = "CZ00106";

    /**
     * エラーメッセージＩＤ（該当データ無し）です。
     */
    private static final String NODATA_ERROR_LOG = "LZ00108";

    /**
     * 該当データ無しの時のメインの対象テーブル名です。
     */
    private static final String E_KIKIBILL = "E_KIKIBILL";

    /**
     * 装置状態 文言 停止中です。
     */
    private static final String A_SOUCHI_COND1 = "停止中";

    /**
     * 装置状態 文言 運転中です。
     */
    private static final String A_SOUCHI_COND2 = "運転中";

    /**
     * 装置状態 文言 故障です。
     */
    private static final String A_SOUCHI_COND3 = "故障　";
    //v3_1-99 変更開始
    ///**
    // * 運転可能残時間  文言 算出不能です。
    // */
    //private static final String CALC_ERROR = "算出不能";
    /**
     * 運転可能残時間  文言 未設定です。
     */
    private static final String CALC_ERROR = "未設定";
    //v3_1-99 変更終了
    /**
     * 運転可能残時間  文言 なしの場合です。
     */
    private static final String CALC_ZERO = " 0:00 H";

    /**
     * 運転可能初期時間 0分 の場合です。
     */
    private static final int INIT_MIN = 0;

    /**
     * 運転可能初期時間 59999分 の場合です。
     */
    private static final int INIT_MAX = 59999;

    /**
     * 運転時間計算用日付フォーマットです。
     */
    private static final String DATE_FORMAT = "yyyyMMddHHmmss";
    //v3_1-99 追加開始
    /**
     * 分表示の文字列長です。
     */
    private static final int LEN_MINUTE_DISP = 2;
    //v3_1-99 追加終了
    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(BillInfoSrchBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public BillInfoSrchBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "開始");
        }

        try {
            // 要求電文の取得
            EngManageInfoDispReqMsgBO req = (EngManageInfoDispReqMsgBO) context
                            .get(ICsMessage.REQUEST_MESSAGE_KEY);

            // 結果電文を生成
            EngManageInfoDispRsltMsgBO rslt = new EngManageInfoDispRsltMsgBO(req);

            // 結果電文補助Hapクラスを生成
            HashMap map = new HashMap();

            // ビル取得処理
            List lstBill = (List)selectBillInfo(context,
                        req,
                        rslt,
                        map);

                BillInfoBO billInfoBOSet = (BillInfoBO)lstBill.get(0);
                // ビルランクの設定
                String getKey = Integer.toString(billInfoBOSet.getBlRankCd());
                String blRankNm = (String)map.get(getKey);
                if (blRankNm == null) {
                    // 全角の"？"一文字代入
                    blRankNm = PaddingCharConstants.DOUBLE_QUEST;
                }
                billInfoBOSet.setSBlRankCd(blRankNm);

                // データ（ヘッダ）を応答に設定
                if (MHH.isDebug()) {
                    MHH.debug("データ（ヘッダ）" + billInfoBOSet.toString());
                }
                rslt.setBillInfoBO(billInfoBOSet);

                if (MHH.isDebug()) {
                    MHH.debug("共有ビル取得処理のための判定:エンジン有無:" + billInfoBOSet.getEnginFlg());
                }
                // 初期値設定
                rslt.setListEmInfoDispBO(new ArrayList());
                // 配下の情報取得処理のための判定
                if (billInfoBOSet.getEnginFlg() == EngineFlgConstants.EXIST_COMMON) {
                    // エンジン有(共有)の場合に共有ビル取得処理を行なう
                    // ビル取得処理
                    ArrayList lstTree = (ArrayList)selectBillTree(context,
                                req,
                                rslt,
                                map);
                    int iBillTreeCnt = lstTree.size();
                    if (iBillTreeCnt > 0) {
                        rslt.setListEmInfoDispBO(lstTree);
                    }
                }

                // 初期値設定
                rslt.setListEngEquipInfoBO(new ArrayList());
                if (billInfoBOSet.getEnginFlg() == EngineFlgConstants.EXIST
                        || billInfoBOSet.getEnginFlg() == EngineFlgConstants.EXIST_COMMON) {
                    // エンジン有か、ないしはエンジン有(共有)の場合に設備運転状態取得処理を行なう
                    // 設備運転状態取得処理
                    List lstOpeSttnEdit = (List)selectEquipOpeSttn(context,
                                req,
                                rslt);
                    int lstOpeSttnCnt = lstOpeSttnEdit.size();
                    if (lstOpeSttnCnt > 0) {
                        ArrayList arrayOpeSttnEdit = (ArrayList)udStateGet(context,
                                req,
                                rslt,
                                map,
                                lstOpeSttnCnt,
                                lstOpeSttnEdit);
                        if (arrayOpeSttnEdit.size() > 0) {
                            // 再セット
                            rslt.setListEngEquipInfoBO(arrayOpeSttnEdit);
                        }
                    }
                }

            // 処理ステータスを結果電文へ格納
            rslt.setProcessResult(ProcessResultConstants.NORMAL);

            // 結果電文をコンポーネントコンテキストに格納
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, rslt);

        } catch (ClassCastException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (BusinessComponentException e) {
            throw e;
        } catch (EscapeBusinessComponentException e) {
            throw e;
        } catch (Exception e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "終了");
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
     * <p>[概 要] 配下の情報取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param req 要求電文オブジェクト格納オブジェクト
     * @param rslt 結果電文オブジェクト格納オブジェクト
     * @param map 結果電文補助Hapオブジェクト格納オブジェクト
     * @param iEquipOpeSttnCnt 設備運転状態オブジェクト件数
     * @param lstOpeSttn 設備運転状態オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @return 設備運転状態
     */
    private Collection udStateGet(BusinessComponentContext context,
            EngManageInfoDispReqMsgBO req,
            EngManageInfoDispRsltMsgBO rslt,
            HashMap map,
            int iEquipOpeSttnCnt,
            List lstOpeSttn) throws BusinessComponentException, EscapeBusinessComponentException
    {

        // CWK2-0279 PT2 削除行
        //Calendar cal = Calendar.getInstance();

        ArrayList arrayOpeSttnEdit = new ArrayList();
        try {
            // CWK2-0279 PT2 削除行
            //int opeSttnEditSetCnt = 0;
            for (int i = 0; i < iEquipOpeSttnCnt; i++) {
                EngEquipInfoBO beInfoReqBOdbSet = new EngEquipInfoBO();
                beInfoReqBOdbSet = (EngEquipInfoBO)lstOpeSttn.get(i);
                // 設備運転状態から発生中警報取得を行う
                List lstUdgenAlarm = (List)selectUdgenAlarm(context,
                        req,
                        rslt,
                        beInfoReqBOdbSet.getSotiId());
                int lstUdgenAlarmCnt = lstUdgenAlarm.size();
                if (lstUdgenAlarmCnt < 1) {
                    // 発生中警報データが無いので該当なしの処理
                    if (beInfoReqBOdbSet.getIEquipStat() == SouchiCondConstants.STOP) {
                        // 停止中の場合のみセットを行う
                        beInfoReqBOdbSet.setEquipStat(A_SOUCHI_COND1);
                        beInfoReqBOdbSet.setOpeEnableDate("");
                        beInfoReqBOdbSet.setOpeEnableInitTime("");
                        arrayOpeSttnEdit.add(beInfoReqBOdbSet);
                        // CWK2-0279 PT2 削除行
                        //opeSttnEditSetCnt++;
                    }
                } else {
                    EngEquipInfoBO ebUdAlarm = (EngEquipInfoBO) lstUdgenAlarm.get(0);
                    // 地気端子種別ＣＤ判定
                    if (ebUdAlarm.getGroundTermKindCd() == TikiTansiSbtCdConstants.ENGINE_TROUBLE
                            || ebUdAlarm.getGroundTermKindCd() == TikiTansiSbtCdConstants.ENGINE_OPERATION) {
                        // エンジン故障かエンジン運転の場合に設定処理を行なう
                        if (MHH.isDebug()) {
                            MHH.debug("発生中警報取得処理:エンジン状態(エンジン運転(" + TikiTansiSbtCdConstants.ENGINE_OPERATION + "),"
                                    + "エンジン故障(" + TikiTansiSbtCdConstants.ENGINE_TROUBLE + ")) = "
                                    + ebUdAlarm.getGroundTermKindCd()
                                    + ":装置状態(停止中(" + SouchiCondConstants.STOP + "),"
                                    + "運転中(" + SouchiCondConstants.RUNNING + "),"
                                    + "発生時刻が不明(" + SouchiCondConstants.RUNNING_UNKNOWN + ")) = "
                                    + beInfoReqBOdbSet.getIEquipStat()
                                    + ":運転可能日時 = "
                                    + beInfoReqBOdbSet.getDtOpeEnableDate()
                                    + ":運転可能初期時間 = " + beInfoReqBOdbSet.getIOpeEnableInitTime());
                        }
                        // 装置状態が運転中ないしは発生時刻不明のときは再セットを行う
                        // CWK2-0042 PT2 修正開始
                        //if ((beInfoReqBOdbSet.getIEquipStat() == SouchiCondConstants.RUNNING
                        //        || beInfoReqBOdbSet.getIEquipStat() == SouchiCondConstants.RUNNING_UNKNOWN)
                        //    && beInfoReqBOdbSet.getIOpeEnableInitTime() != NullValueConstants.INT_NULL) {
                        //    // 運転可能初期時間が論理エラー値でなければ処理を行う
                        if (beInfoReqBOdbSet.getIEquipStat() == SouchiCondConstants.RUNNING
                                || beInfoReqBOdbSet.getIEquipStat() == SouchiCondConstants.RUNNING_UNKNOWN) {
                        // CWK2-0042 PT2 修正終了
                            if (ebUdAlarm.getGroundTermKindCd() == TikiTansiSbtCdConstants.ENGINE_TROUBLE) {
                                // エンジン故障
                                beInfoReqBOdbSet.setEquipStat(A_SOUCHI_COND3);
                            } else {
                                // エンジン運転
                                beInfoReqBOdbSet.setEquipStat(A_SOUCHI_COND2);
                            }
                            String textDate = ebUdAlarm.getAlarmGenDate();
                            //v3_1-99 変更開始
                            //if (beInfoReqBOdbSet.getIEquipStat() == SouchiCondConstants.RUNNING) {
                                // CWK2-0279 PT2 修正開始
                                //// 運転中（エンジン）
                                //if (beInfoReqBOdbSet.getIOpeEnableInitTime() >= INIT_MIN
                                //        && beInfoReqBOdbSet.getIOpeEnableInitTime() <= INIT_MAX) {
                                //    // 運転可能初期時間が正常値の範囲内
                                //    SimpleDateFormat dateformatter = new SimpleDateFormat();
                                //    dateformatter.setLenient(true);
                                //    dateformatter.applyPattern(DATE_FORMAT);
                                //    Date dat = dateformatter.parse(beInfoReqBOdbSet.getDtOpeEnableDate());
                                //    Calendar calwk = Calendar.getInstance();
                                //    calwk.setTime(dat);
                                //    beInfoReqBOdbSet.setOpeEnableDate(textDate);
                                //    if (cal.getTime().after(calwk.getTime())) {
                                //        // 運転時間<=EJBマシン時間
                                //        if (MHH.isDebug()) {
                                //            MHH.debug("運転時間<=EJBマシン時間");
                                //        }
                                //        beInfoReqBOdbSet.setOpeEnableInitTime(CALC_ZERO);
                                //    } else {
                                //        // 運転時間>EJBマシン時間
                                //        if (MHH.isDebug()) {
                                //            MHH.debug("運転時間>EJBマシン時間");
                                //        }
                                //        long lnow = (cal.getTime()).getTime();
                                //        long lend = (calwk.getTime()).getTime();
                                //        if (MHH.isDebug()) {
                                //            MHH.debug("lnow =" + lnow + ": lend = " + lend);
                                //        }
                                //        double laftermm = Math.floor((lend - lnow) / (60 * 60 * 1000));
                                //        double lafterdd = Math.ceil(
                                //                ((lend - lnow) - (laftermm * 60 * 60 * 1000))
                                //                / (60 * 1000));
                                //        // CWK2-0089 SI3 修正開始
                                //        // int imm = (new Double(laftermm).toString()).indexOf('.');
                                //        // int idd = (new Double(lafterdd).toString()).indexOf('.');
                                //        // String mm = (new Double(laftermm).toString()).substring(0, imm);
                                //        // String dd = (new Double(lafterdd).toString()).substring(0, idd);
                                //        int imm = Double.toString(laftermm).indexOf('.');
                                //        int idd = Double.toString(lafterdd).indexOf('.');
                                //        String mm = Double.toString(laftermm).substring(0, imm);
                                //        String dd = Double.toString(lafterdd).substring(0, idd);
                                //        // CWK2-0089 SI3 修正終了
                                //        // 分が60分を超えている場合の再計算の対応
                                //        int ddWk = Integer.parseInt(dd);
                                //        mm = (ddWk >= 60) ? String.valueOf((Integer.parseInt(mm) + 1)) : mm;
                                //        dd = (ddWk >= 60) ? String.valueOf((ddWk - 60)) : dd;
                                //        StringBuffer sbCalcDate = new StringBuffer(StringUtil.leftPadding(
                                //                mm, PaddingCharConstants.PADDING_CHAR, 2));
                                //        sbCalcDate.append(":")
                                //                  .append(StringUtil.leftPadding(dd, "0", 2)).append(" H");
                                //        beInfoReqBOdbSet.setOpeEnableInitTime(sbCalcDate.toString());
                                //    }
                                //} else {
                                //    // 運転可能初期時間が正常値の範囲外
                                //    beInfoReqBOdbSet.setOpeEnableDate(textDate);
                                //    beInfoReqBOdbSet.setOpeEnableInitTime(
                                //    StringUtil.rightPadding(CALC_ERROR, PaddingCharConstants.PADDING_CHAR, 14));
                                //}
                                // ＥＮＧ運転可能時間
                                //beInfoReqBOdbSet.setOpeEnableInitTime(createOpeEnableInitTime(beInfoReqBOdbSet));
                                // CWK2-0279 PT2 修正終了
                            //} else {
                                // 発生時刻不明
                                // CWK2-0279 PT2 削除開始
                                //StringBuffer sbtxtData = new StringBuffer("(");
                                //sbtxtData.append(textDate).append(")");
                                //beInfoReqBOdbSet.setOpeEnableDate(sbtxtData.toString());
                                // CWK2-0279 PT2 削除終了
                                //beInfoReqBOdbSet.setOpeEnableInitTime(StringUtil.rightPadding(
                                //        CALC_ERROR, PaddingCharConstants.PADDING_CHAR, 14));
                            //}
                            // ＥＮＧ運転可能時間
                            beInfoReqBOdbSet.setOpeEnableInitTime(createOpeEnableInitTime(beInfoReqBOdbSet));
                            //v3_1-99 変更終了

                            // CWK2-0279 PT2 追加開始
                            // 警報発生日時
                            StringBuffer sb = new StringBuffer(textDate);
                            if (ebUdAlarm.getKeihodtSbt() == KeihoDtSbtFlgConstants.INIT_INFO) {
                                // 初期情報の場合
                                // ()で括る
                                sb.insert(0, "(").append(")");
                            }
                            beInfoReqBOdbSet.setOpeEnableDate(sb.toString());
                            // CWK2-0279 PT2 追加開始

                            arrayOpeSttnEdit.add(beInfoReqBOdbSet);
                            // CWK2-0279 PT2 削除行
                            //opeSttnEditSetCnt++;
                        } else if (ebUdAlarm.getGroundTermKindCd() == TikiTansiSbtCdConstants.ENGINE_TROUBLE
                                && beInfoReqBOdbSet.getIEquipStat() == SouchiCondConstants.STOP) {
                            // エンジン故障で停止の場合には設定を行なう
                            beInfoReqBOdbSet.setEquipStat(A_SOUCHI_COND3);
                            beInfoReqBOdbSet.setOpeEnableDate("");
                            beInfoReqBOdbSet.setOpeEnableInitTime("");
                            arrayOpeSttnEdit.add(beInfoReqBOdbSet);
                            // CWK2-0279 PT2 削除行
                            //opeSttnEditSetCnt++;
                        }
                    }
                }
            }
        } catch (ParseException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (Exception e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
        return arrayOpeSttnEdit;
    }

    /**
     * <p>[概 要] ビル取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param req 要求電文オブジェクト格納オブジェクト
     * @param rslt 結果電文オブジェクト格納オブジェクト
     * @param map 結果電文補助Hapオブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @return ビル情報
     */
    private Collection selectBillInfo(
            BusinessComponentContext context,
            EngManageInfoDispReqMsgBO req,
            EngManageInfoDispRsltMsgBO rslt,
            HashMap map)
    throws BusinessComponentException, EscapeBusinessComponentException {

        List array = new ArrayList();
        // ビル取得処理
        try {
            // コネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // 共通情報取得
            String userId = req.getUserId();

            // 画面からの検索条件取得
            String billId = req.getBillId();

            // エラー時のメッセージ
            String [] strErrMessageValues = new String[2];
            strErrMessageValues[0] = E_KIKIBILL;
            strErrMessageValues[1] = billId;

            // ＤＢ検索オブジェクトを生成
            InfoSrchBillIdBO beInfoSrchBillIdBO = new InfoSrchBillIdBO();

            // ログ出力情報格納
            beInfoSrchBillIdBO.setUserId(userId);

            // 検索条件格納
            beInfoSrchBillIdBO.setBillId(billId);

            // ビル取得処理実行
            BillInfoGetDAO billInfoGetDAO = new BillInfoGetDAO(userId);
            array = (List) billInfoGetDAO.select(conn, beInfoSrchBillIdBO);
            // ビル取得取得処理実行結果受け取り件数判定
            int billInfoGetCnt = array.size();
            if (billInfoGetCnt > 0) {
                // ビルランク取得
                selectBillRank(conn, map);
            } else {
                // ログ出力
                ErrorLogHelper logHelper = new ErrorLogHelper();
                logHelper.setExecutorName(FUNCTION_NAME);
                logHelper.setUserId(req.getUserId());
                logHelper.setMessageId(NODATA_ERROR_LOG);
                logHelper.setMessageValues(strErrMessageValues);
                logHelper.writeLog();
                // エラー情報を結果電文へ格納
                rslt.setDialogMessageId(NODATA_ERROR);
                rslt.setDialogMessage(MessageHandlerUtil.getMessage(NODATA_ERROR));
                rslt.setProcessResult(ProcessResultConstants.ERROR);
                // 結果電文をコンポーネントコンテキストに格納
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, rslt);
                throw new EscapeBusinessComponentException();
            }
        } catch (ClassCastException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (Exception e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
        return array;
    }

    /**
     * <p>[概 要] 共有ビル取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param req 要求電文オブジェクト格納オブジェクト
     * @param rslt 結果電文オブジェクト格納オブジェクト
     * @param map 結果電文補助Hapオブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @return 共有ビル情報
     */
    private Collection selectBillTree(
            BusinessComponentContext context,
            EngManageInfoDispReqMsgBO req,
            EngManageInfoDispRsltMsgBO rslt,
            HashMap map) throws BusinessComponentException, EscapeBusinessComponentException
    {
        ArrayList billInfoGetListEdit = new ArrayList();
        // 共有ビル情報取得処理
        try {
            // コネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // 共通情報取得
            String userId = req.getUserId();

            // 画面からの検索条件取得
            String billId = req.getBillId();

            // ＤＢ検索オブジェクトを生成
            InfoSrchBillIdBO beInfoSrchBillIdBO = new InfoSrchBillIdBO();

            // ログ出力情報格納
            beInfoSrchBillIdBO.setUserId(userId);

            // 検索条件格納
            beInfoSrchBillIdBO.setBillId(billId);

            // 共有ビル取得処理実行
            BillTreeGetDAO billTreeGetDAO = new BillTreeGetDAO(userId);
            ArrayList billInfoGetList = (ArrayList) billTreeGetDAO.select(conn, beInfoSrchBillIdBO);
            // ビル取得取得処理実行結果受け取り件数判定
            int billTreeGetCnt = billInfoGetList.size();
            if (billTreeGetCnt > 0) {

                // 不足データを補うためにcreateBodyBillBO処理
                billInfoGetListEdit = (ArrayList)createBodyBillBO (
                    billTreeGetCnt,
                    billInfoGetList,
                    context,
                    req,
                    rslt,
                    map);
            }

        } catch (ClassCastException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (Exception e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
        return billInfoGetListEdit;
    }

    /**
     * <p>[概 要] 設備運転状態取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param req 要求電文オブジェクト格納オブジェクト
     * @param rslt 結果電文オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @return 設備運転状態
     */
    private Collection selectEquipOpeSttn(
            BusinessComponentContext context,
            EngManageInfoDispReqMsgBO req,
            EngManageInfoDispRsltMsgBO rslt) throws BusinessComponentException, EscapeBusinessComponentException
    {
        List eoSttnGetListEdit = new ArrayList();
        // 設備運転状態取得処理
        try {
            // コネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // 共通情報取得
            String userId = req.getUserId();

            // 画面からの検索条件取得
            String billId = req.getBillId();

            // ＤＢ検索オブジェクトを生成
            InfoSrchBillIdBO beInfoSrchBillIdBO = new InfoSrchBillIdBO();

            // ログ出力情報格納
            beInfoSrchBillIdBO.setUserId(userId);

            // 検索条件格納
            beInfoSrchBillIdBO.setBillId(billId);

            // 設備運転状態取得処理実行
            EquipOpeSttnGetDAO eoSttnGetDAO = new EquipOpeSttnGetDAO();
            List eoSttnGetList = (List) eoSttnGetDAO.select(conn, beInfoSrchBillIdBO);

            // 設備運転状態取得処理実行結果受け取り件数判定
            int eoSttnGetCnt = eoSttnGetList.size();
            if (eoSttnGetCnt > 0) {
                // 不足データを補うためにcreateBodyBillBOeoSttn処理
                eoSttnGetListEdit = (List)createBodyBillBOeoSttn (
                    eoSttnGetCnt,
                    eoSttnGetList,
                    context,
                    req,
                    rslt);
            }

        } catch (ClassCastException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (Exception e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
        return eoSttnGetListEdit;
    }

    /**
     * <p>[概 要] 発生中警報取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param req 要求電文オブジェクト格納オブジェクト
     * @param rslt 結果電文オブジェクト格納オブジェクト
     * @param sotiId 監視装置ID
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @return 共有ビル情報
     */
    private Collection selectUdgenAlarm(
            BusinessComponentContext context,
            EngManageInfoDispReqMsgBO req,
            EngManageInfoDispRsltMsgBO rslt,
            String sotiId) throws BusinessComponentException, EscapeBusinessComponentException
    {
        ArrayList udgenAlarmGetList = new ArrayList();
        // 設備運転状態取得処理
        try {
            // コネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // 共通情報取得
            String userId = req.getUserId();

            // 画面からの検索条件取得
            String billId = req.getBillId();

            // ＤＢ検索オブジェクトを生成
            InfoSrchBillIdBO beInfoSrchBillIdBO = new InfoSrchBillIdBO();

            // ログ出力情報格納
            beInfoSrchBillIdBO.setUserId(userId);

            // 検索条件格納
            beInfoSrchBillIdBO.setBillId(billId);
            beInfoSrchBillIdBO.setSotiId(sotiId);

            // 発生中警報取得処理実行
            // CWK2-0279 PT2 修正開始
            //UdgenAlarmGetDAO udgenAlarmGetDAO = new UdgenAlarmGetDAO();
            UdgenAlarmGetDAO udgenAlarmGetDAO = new UdgenAlarmGetDAO(userId);
            // CWK2-0279 PT2 修正終了
            udgenAlarmGetList = (ArrayList) udgenAlarmGetDAO.select(conn, beInfoSrchBillIdBO);
        } catch (ClassCastException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (Exception e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
        return udgenAlarmGetList;
    }

    /**
     * <p>[概 要] 共有ビル情報取得データ編集処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billTreeGetCnt 処理結果格納オブジェクト件数
     * @param getArrayData 処理結果格納オブジェクト
     * @param context 共有オブジェクト格納オブジェクト
     * @param req 要求電文オブジェクト格納オブジェクト
     * @param rslt 結果電文オブジェクト格納オブジェクト
     * @param map 結果電文補助Hapオブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @return 共有ビル情報取得データ
     */
    private Collection createBodyBillBO(
            int billTreeGetCnt,
            List getArrayData,
            BusinessComponentContext context,
            EngManageInfoDispReqMsgBO req,
            EngManageInfoDispRsltMsgBO rslt,
            HashMap map) throws BusinessComponentException, EscapeBusinessComponentException
    {
        ArrayList edtList = new ArrayList();

        // 監視装置の取得処理
        try {

            for (int i = 0; i < billTreeGetCnt; i++) {

                BillInfoBO billInfoBO  = (BillInfoBO) getArrayData.get(i);
                // ビルランクの設定
                String getKey = Integer.toString(billInfoBO.getBlRankCd());
                String sisnkaiCd = (String)map.get(getKey);
                if (sisnkaiCd == null) {
                    // 全角の"？"一文字代入
                    sisnkaiCd = PaddingCharConstants.DOUBLE_QUEST;
                }
                billInfoBO.setSBlRankCd(sisnkaiCd);

                // 資産管理会社名称（ビル）取得のために資産管理会社CDを取得
                String sisnKaiCdBill = eSisnKaiGet(
                        billInfoBO.getSisnkaiCd(),
                        context,
                        req,
                        rslt);
                billInfoBO.setSisnKaiCdBill(sisnKaiCdBill);
                edtList.add(billInfoBO);
            }
        } catch (ClassCastException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (Exception e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
        return edtList;
    }

    /**
     * <p>[概 要] 設備運転状態取得データ編集処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billTreeGetCnt 処理結果格納オブジェクト件数
     * @param getArrayData 処理結果格納オブジェクト
     * @param context 共有オブジェクト格納オブジェクト
     * @param req 要求電文オブジェクト格納オブジェクト
     * @param rslt 結果電文オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @return 設備運転状態取得データ
     */
    private Collection createBodyBillBOeoSttn(
            int billTreeGetCnt,
            List getArrayData,
            BusinessComponentContext context,
            EngManageInfoDispReqMsgBO req,
            EngManageInfoDispRsltMsgBO rslt) throws BusinessComponentException, EscapeBusinessComponentException
    {
        ArrayList edtList = new ArrayList();

        // 監視装置の取得処理
        try {

            for (int i = 0; i < billTreeGetCnt; i++) {

                EngEquipInfoBO billInfoBO  = (EngEquipInfoBO) getArrayData.get(i);
                // 資産管理会社名称（ビル）取得のために資産管理会社CDを取得

                String sisnKaiCdBill = eSisnKaiGet(
                        billInfoBO.getSisnkaiCd(),
                        context,
                        req,
                        rslt);

                billInfoBO.setSisnKaiCdBill(sisnKaiCdBill);
                edtList.add(billInfoBO);
            }
        } catch (ClassCastException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (Exception e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
        return edtList;
    }

    /**
     * <p>[概 要] 資産管理会社取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sisnkaiCd 資産管理会社CD
     * @param context 共有オブジェクト格納オブジェクト
     * @param req 要求電文オブジェクト格納オブジェクト
     * @param rslt 結果電文オブジェクト格納オブジェクト
     * @return 資産管理会社
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private String eSisnKaiGet(
            int sisnkaiCd,
            BusinessComponentContext context,
            EngManageInfoDispReqMsgBO req,
            EngManageInfoDispRsltMsgBO rslt)
    throws BusinessComponentException, EscapeBusinessComponentException
    {
        // CWK2-0279 PT2 修正開始
        //String sisnKaiCdBill = "";
        //// 資産管理会社取得処理
        //try {
        //    // コネクションの取得
        //    DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);
        //
        //    // 共通情報取得
        //    String userId = req.getUserId();
        //
        //    // 資産管理会社名称取得のためのＤＢ検索オブジェクトを生成
        //    BEInfoSrchSisnCdBO beInfoSrchSisnCdBO = new BEInfoSrchSisnCdBO();
        //    beInfoSrchSisnCdBO.setUserId(userId);
        //
        //    // 監視装置の取得処理
        //    beInfoSrchSisnCdBO.setUserId(userId);
        //    beInfoSrchSisnCdBO.setSisnkaiCd(sisnkaiCd);
        //
        //    // 資産管理会社名称（ビル）取得処理実行
        //    ESisnKaiGetDAO eSisnKaiGetDAO = new ESisnKaiGetDAO();
        //    List eSisnKaiGetList = (List) eSisnKaiGetDAO.select(conn, beInfoSrchSisnCdBO);
        //
        //    int eSisnKaiGetListCnt = ((Integer) eSisnKaiGetList.get(0)).intValue();
        //    if (eSisnKaiGetListCnt > 0) {
        //        List eSisnKaiGetListNest = (List) eSisnKaiGetList.get(1);
        //        BEInfoSrchSisnCdBO beInfoReqBOdbSet = (BEInfoSrchSisnCdBO)eSisnKaiGetListNest.get(0);
        //        sisnKaiCdBill = beInfoReqBOdbSet.getSisnKaiCdNm();
        //    } else {
        //        // 全角"？"で資産管理会社名称（ビル）を埋める
        //        sisnKaiCdBill = StringUtil.rightPadding(
        //                PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 40);
        //    }
        //
        //} catch (ClassCastException e) {
        //    throw new BusinessComponentException(e.getMessage(), e);
        //} catch (SQLException e) {
        //    throw new BusinessComponentException(e.getMessage(), e);
        //} catch (Exception e) {
        //    throw new BusinessComponentException(e.getMessage(), e);
        //}
        //return sisnKaiCdBill;

        // コネクションの取得
        DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

        String sisnkaiNm = null;

        try {

            SelectClause select = new SelectClause();
            WhereClause where = new WhereClause();
            HintClause hint = new HintClause();
            hint.setComment(HINT_SEL);

            select.column("A_SISNKAI_NM");

            where.intColumn("A_SISNKAI_CD").equal(sisnkaiCd);
            where.intColumn("A_GENYOU_FLG").equal(GenyouFlgConstants.FLAG_ON);

            Iterator it = SimpleSQLExecuter.select(conn, "E_SISNKAI", select, where, hint).iterator();

            if (it.hasNext()) {
                HashMap map = (HashMap) it.next();
                sisnkaiNm = (String) map.get("A_SISNKAI_NM");
            } else {
                sisnkaiNm = StringUtil.rightPadding("", PaddingCharConstants.DOUBLE_QUEST, 40);
            }

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
        return sisnkaiNm;
        // CWK2-0279 PT2 修正終了
    }

    /**
     * <p>[概 要] ビルランク取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param map ビルランクHapオブジェクト格納オブジェクト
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
     * <p>[概 要] ＥＮＧ運転可能残時間を生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0279 PT2 対応により追加。</p>
     * @param engEquipInfoBO ＥＮＧ管理情報結果電文
     * @return ＥＮＧ運転可能残時間
     * @throws ParseException 運転可能日時の変換に失敗した場合
     */
    private String createOpeEnableInitTime(EngEquipInfoBO engEquipInfoBO)
    throws ParseException {
        
        //v3_1-99 削除行
        //Calendar cal = Calendar.getInstance();
        //v3_1-99 追加開始
        //運転可能初期時間がnullの場合
        if (engEquipInfoBO.getIOpeEnableInitTime() == NullValueConstants.INT_NULL) {

            // 「未設定」テキストを返す
            return CALC_ERROR;
        // 運転可能初期時間が0分以下の場合
        } else if (engEquipInfoBO.getIOpeEnableInitTime() <= INIT_MIN) {

            // 「0:00 H」テキストを返す
            return CALC_ZERO;
        }
        //v3_1-99 追加終了
        // 運転中（エンジン）
        if (engEquipInfoBO.getIOpeEnableInitTime() >= INIT_MIN
                && engEquipInfoBO.getIOpeEnableInitTime() <= INIT_MAX) {
            // 運転可能初期時間が正常値の範囲内
            //v3_1-99 変更開始
            //SimpleDateFormat dateformatter = new SimpleDateFormat();
            //dateformatter.setLenient(true);
            //dateformatter.applyPattern(DATE_FORMAT);
            //Date dat = dateformatter.parse(engEquipInfoBO.getDtOpeEnableDate());
            //Calendar calwk = Calendar.getInstance();
            //calwk.setTime(dat);
            //if (cal.getTime().after(calwk.getTime())) {
            //    // 運転時間<=EJBマシン時間
            //    if (MHH.isDebug()) {
            //        MHH.debug("運転時間<=EJBマシン時間");
            //    }
            //    return CALC_ZERO;
            //}
            //
            //// 運転時間>EJBマシン時間
            //if (MHH.isDebug()) {
            //    MHH.debug("運転時間>EJBマシン時間");
            //}
            //long lnow = (cal.getTime()).getTime();
            //long lend = (calwk.getTime()).getTime();
            //if (MHH.isDebug()) {
            //    MHH.debug("lnow =" + lnow + ": lend = " + lend);
            //}
            //double laftermm = Math.floor((lend - lnow) / (60 * 60 * 1000));
            //double lafterdd = Math.ceil(
            //        ((lend - lnow) - (laftermm * 60 * 60 * 1000))
            //        / (60 * 1000));
            //int imm = Double.toString(laftermm).indexOf('.');
            //int idd = Double.toString(lafterdd).indexOf('.');
            //String mm = Double.toString(laftermm).substring(0, imm);
            //String dd = Double.toString(lafterdd).substring(0, idd);
            //
            //// 分が60分を超えている場合の再計算の対応
            //int ddWk = Integer.parseInt(dd);
            //mm = (ddWk >= 60) ? String.valueOf((Integer.parseInt(mm) + 1)) : mm;
            //dd = (ddWk >= 60) ? String.valueOf((ddWk - 60)) : dd;
            //StringBuffer sbCalcDate = new StringBuffer(StringUtil.leftPadding(
            //        mm, PaddingCharConstants.PADDING_CHAR, 2));
            //sbCalcDate.append(":")
            //          .append(StringUtil.leftPadding(dd, "0", 2)).append(" H");
            //return sbCalcDate.toString();

            try {

                // 分を時間で割る
                int intHour = engEquipInfoBO.getIOpeEnableInitTime() / 60;
                int intMinute = engEquipInfoBO.getIOpeEnableInitTime() % 60;

                // 「hh:mm H」の型を初期化
                StringBuffer hhmmH = new StringBuffer();
                // 文字変換
                hhmmH.append(intHour);
                hhmmH.append(":");
                hhmmH.append(StringUtil.leftPadding(String.valueOf(intMinute), "0", LEN_MINUTE_DISP));
                hhmmH.append(" H");

                return hhmmH.toString();
            } catch (Exception e) {

                // 「未設定」テキストを返す
                return CALC_ERROR;
            }
            //v3_1-99 変更終了

        }

        // 運転可能初期時間が正常値の範囲外
        return StringUtil.rightPadding(CALC_ERROR, PaddingCharConstants.PADDING_CHAR, 14);
    }
}

/*
 * $Log: BillInfoSrchBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
