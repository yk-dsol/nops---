package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.dayreptinfoextr.dayreptinfoextr;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Iterator;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.measurement.bizcomponent.base.AbstractMeasurementBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 処理対象情報判定処理クラスです。</p>
 * <p>[詳 細] 処理対象情報判定処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/11/14 CWK2-0081 PT 対応。
 *            2006/08/24 CWK2-0091 FC2 対応。
 *            2006/09/21 CWK2-0116 FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福島 徹
 * @author 2006/08/24 野崎 啓史 CWK2-0091 FC2 故障対応
 * @author 2006/09/21 野崎 啓史 CWK2-0116 FC2 故障対応
 */
final class TargetInfoJudgeBC extends AbstractMeasurementBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TargetInfoJudgeBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(TargetInfoJudgeBC.class);

    /**
     * 処理対象情報判定処理の実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "処理対象情報判定処理";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public TargetInfoJudgeBC() {

        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public TargetInfoJudgeBC(BusinessComponentContext context) {

        super(context);
    }

    /**
     * <p>[概 要] 処理対象情報判定処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 取得依頼受付処理に失敗した場合
     * @throws EscapeBusinessComponentException 取得依頼受付処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        // 処理対象情報判定要求を取得
        TargetInfoJudgeReqBO reqBO = (TargetInfoJudgeReqBO)
                                                   context.get(TargetInfoJudgeReqBO.PARAM_KEY);

        try {

            // DBコネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            if (MHH.isDebug()) {
                MHH.debug(FUNCTION_NAME + "要求情報[" + reqBO.toString() + "]");
            }
            // 監視装置情報取得を呼び出す
            MonitorEquipSpecifyDAO monitorEquipDAO = new MonitorEquipSpecifyDAO(reqBO.getUserId());
            Iterator it = monitorEquipDAO.select(conn, reqBO).iterator();

            if (it.hasNext()) {
                MonitorEquipSpecifyBO monitorBO = (MonitorEquipSpecifyBO)it.next();
                if (MHH.isDebug()) {
                   MHH.debug("監視装置情報 [ " + monitorBO.toString() + "]");
                }
                // 比較対象情報を編集
                CompareJudgeInfoGetBO compareBO = editCompareJudge(monitorBO, reqBO);

                // 比較対象情報取得を呼び出す
                CompareJudgeInfoGetDAO compareDAO = new CompareJudgeInfoGetDAO(reqBO.getUserId());
                ArrayList compareList = (ArrayList)compareDAO.select(conn, compareBO);

                if (compareList.size() > 0) {
                    // 比較対象が存在する場合

                    // 1件目（最新）との比較を行う
                    CompareJudgeInfoGetBO resultBO = (CompareJudgeInfoGetBO)compareList.get(0);
                    if (MHH.isDebug()) {
                        MHH.debug("比較判定情報（最新）[ " + resultBO.toString() + " ]");
                    }
                    // 比較対象情報の判定
                    int procDiv = compareDayReptInfo(monitorBO, resultBO);
                    if (MHH.isDebug()) {
                        MHH.debug("比較判定結果（最新）[ " + procDiv + " ]");
                    }
                    monitorBO.setProcDiv(procDiv);  // 判定結果を処理区分に設定
                    // 日報・月報記録索引IDを設定
                    monitorBO.setNippoSakuinId(resultBO.getNippoSakuinId());

                    // ＣＤ・名称いずれかが一致しなかった場合
                    if (procDiv != DayReptInfoExtrConstants.DAYREPTREC_UPD
                            && procDiv != DayReptInfoExtrConstants.DAYREPTREC_ENTRY) {
                        // 2件目以降が存在すれば比較を行う
                        for (int i = 1; i < compareList.size(); i++) {
                            resultBO = (CompareJudgeInfoGetBO)compareList.get(i);
                            if (MHH.isDebug()) {
                                MHH.debug("比較判定情報（最新以外）" + i + "件目[ " + resultBO.toString() + " ]");
                            }

                            // 比較対象情報の判定
                            procDiv = compareDayReptInfo(monitorBO, resultBO);
                            if (MHH.isDebug()) {
                                MHH.debug("比較判定結果（最新以外）" + i + "件目[ " + procDiv + " ]");
                            }
                            // ＣＤ・名称とも一致した場合のみ2件目以降のデータを更新対象とする
                            if (procDiv == DayReptInfoExtrConstants.DAYREPTREC_UPD
                                    || procDiv == DayReptInfoExtrConstants.DAYREPTREC_ENTRY) {
                                monitorBO.setProcDiv(procDiv);
                                // 日報・月報記録索引IDを設定
                                monitorBO.setNippoSakuinId(resultBO.getNippoSakuinId());
                                break;
                            }
                        }
                    }

                } else {
                    // 比較対象が存在しない場合

                    // 処理区分に「索引（新規）、日報記録（新規）」を設定
                    monitorBO.setProcDiv(DayReptInfoExtrConstants.INDEX_DAYREPTREC_ENTRY_VALID);
                }
                if (MHH.isDebug()) {
                    MHH.debug("処理区分 [ " + monitorBO.getProcDiv() + " ]");
                }
                context.put(MonitorEquipSpecifyBO.PARAM_KEY, monitorBO);

            } else {
                // 監視装置特定処理でデータなし
                if (MHH.isDebug()) {
                    MHH.debug(FUNCTION_NAME + "監視装置特定処理でデータなしのため終了");
                }
                writeEquipSpecifyErrLog(reqBO);
                throw new EscapeBusinessComponentException();
            }

        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);

        }
    }

    /**
     * <p>[概 要] 比較対象情報を編集します。</p>
     * <p>[詳 細] 監視装置特定情報を基に比較対象情報を編集します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param monitorBO  監視装置特定情報
     * @param reqBO  処理対象情報判定要求情報
     * @return 比較対象情報
     */
    private CompareJudgeInfoGetBO editCompareJudge(MonitorEquipSpecifyBO monitorBO, TargetInfoJudgeReqBO reqBO) {

        if (MHH.isDebug()) {
            MHH.debug("比較対象情報の編集 開始");
        }
        // 比較対象情報
        CompareJudgeInfoGetBO compareBO = new CompareJudgeInfoGetBO();
        compareBO.setSitenCd(monitorBO.getSitenCd());
        compareBO.setEigyoCd(monitorBO.getEigyoCd());
        compareBO.setScCd(monitorBO.getScCd());
        compareBO.setBillId(monitorBO.getBillId());
        compareBO.setSotiId(monitorBO.getSotiId());
        compareBO.setKeisokuNo(monitorBO.getKeisokuNo());

        compareBO.setKeisokuCd(monitorBO.getKeisokuCd());
        compareBO.setSisnkaiSoCd(monitorBO.getSisnkaiCd());
        compareBO.setClockInfo(reqBO.getClockInfo());

        if (reqBO.getOid() == null || reqBO.getOid().equals("")) {
            // SNMP装置以外の場合
            compareBO.setNeededSNMPEquip(false);
        } else {
            // SNMP装置の場合
            compareBO.setNeededSNMPEquip(true);

        }
        return compareBO;

    }

    /**
     * <p>[概 要] 比較対象情報の判定結果を返します。</p>
     * <p>[詳 細] 比較対象情報を判定し、その結果を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param monitorBO  監視装置情報
     * @param compareBO  比較判定情報
     * @return 判定結果
     */
    private int compareDayReptInfo(MonitorEquipSpecifyBO monitorBO, CompareJudgeInfoGetBO compareBO) {

        if (MHH.isDebug()) {
            MHH.debug("比較対象情報の判定処理 開始");
        }

        // 各ＣＤ項目の内容を比較
        if ((monitorBO.getSitenCd() != compareBO.getSitenCd())
            || (monitorBO.getEigyoCd() != compareBO.getEigyoCd())
            || (monitorBO.getScCd() != compareBO.getScCd())
            || (!monitorBO.getBillId().equals(compareBO.getBillId()))
            || (!monitorBO.getSotiId().equals(compareBO.getSotiId()))
            || (monitorBO.getSisnkaiCd() != compareBO.getSisnkaiSoCd())
            || (monitorBO.getKeisokuCd() != compareBO.getKeisokuCd())
            || (monitorBO.getKeisokutansisbtCd() != compareBO.getKeisokutansisbtCd())
            || (monitorBO.getKeisokutaniCd() != compareBO.getKeisokutaniCd())
            || (!ObjectCompareUtil.isStringCompare(monitorBO.getKyokusei(), compareBO.getKyokusei()))
            || (!ObjectCompareUtil.isBigDecimalCompare(monitorBO.getBairitu(), compareBO.getBairitu()))
            || (!ObjectCompareUtil.isBigDecimalCompare(monitorBO.getHosei(), compareBO.getHosei()))
            || (!ObjectCompareUtil.isBigDecimalCompare(monitorBO.getTeikaku(), compareBO.getTeikaku()))) {

            // 処理区分「索引・日報記録（新規）（無効）」を返す
            return DayReptInfoExtrConstants.INDEX_DAYREPTREC_ENTRY_INVALID;
        }

        // 各名称項目の内容を比較
        if ((monitorBO.getBillRid() != compareBO.getBillRid())
            || (monitorBO.getFloorCd() != compareBO.getFloorCd())
            || (!ObjectCompareUtil.isStringCompare(monitorBO.getFloorNm(), compareBO.getFloorNm()))
            || (monitorBO.getKsouchiRid() != compareBO.getKsouchiRid())
            || (monitorBO.getSisnkaiBkRid() != compareBO.getSisnkaiBkRid())
            || (monitorBO.getSisnkaiSoRid() != compareBO.getSisnkaiSoRid())
            || (monitorBO.getSisnjghbCd() != compareBO.getSisnjghbCd())
            || (monitorBO.getSisnjgbuCd() != compareBO.getSisnjgbuCd())
            || (monitorBO.getSisnjgshCd() != compareBO.getSisnjgshCd())
            || (!ObjectCompareUtil.isStringCompare(monitorBO.getKeisokuNm(), compareBO.getKeisokuNm()))
            || (!ObjectCompareUtil.isStringCompare(monitorBO.getKeisokutaniNm(), compareBO.getKeisokutaniNm()))) {

            if (compareBO.getNippoKirokuId() == NullValueConstants.LONG_NULL) {
                // 名称変更かつ処理日付の日報情報記録が存在しない場合
                // 処理区分「索引・日報記録（新規）（有効）（日報記録ＩＤ継続使用）」を返す
                return DayReptInfoExtrConstants.INDEX_DAYREPT_ENTRY_SAKUIN_USE;
            } else {
                // 名称変更かつ処理日付の日報情報記録が存在する場合
                // 処理区分「索引（新規）」を返す
                return DayReptInfoExtrConstants.INDEX_ENTRY;
            }
        }
        if (compareBO.getNippoKirokuId() == NullValueConstants.LONG_NULL) {
            // ＣＤ・名称が一致し、処理日付の日報情報記録が存在しない場合
            // 処理区分に「日報記録（新規）」を返す
            return DayReptInfoExtrConstants.DAYREPTREC_ENTRY;
        } else {
            // ＣＤ・名称が一致し、処理日付の日報情報記録が存在する場合
            // 処理区分「日報（更新）」を返す
            return DayReptInfoExtrConstants.DAYREPTREC_UPD;
        }
    }

    /**
     * <p>[概 要] 監視装置特定処理でのエラーログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqBO 処理対象情報判定要求BO
     */
    private void writeEquipSpecifyErrLog(TargetInfoJudgeReqBO reqBO) {

        StringBuffer selectKey = new StringBuffer("A_SOTI_ID = ");
        selectKey.append(reqBO.getSotiId());
        if (reqBO.getOid() == null || reqBO.getOid().equals("")) {
            // OIDが未設定の場合
            selectKey.append(", A_KEISOKU_NO = ");
            selectKey.append(reqBO.getKeisokuNo());
        } else {
            selectKey.append(", A_OID = ");
            selectKey.append(reqBO.getOid());
        }
        selectKey.append(", A_GENYOU_FLG = ");
        selectKey.append(GenyouFlgConstants.FLAG_ON);

        // CWK2-0116FC2 修正行
        //DayReptInfoExtrLog.writeDBErrorLog(FUNCTION_NAME,
        DayReptInfoExtrLog.writeDBWarningLog(FUNCTION_NAME,
                        reqBO.getUserId(),
                        " E_KEISOKU, E_KEISOKUNAIYO, "
                        + " E_KEISOKU_TANI, E_SOTI, "
                        + " E_STFOOR, E_SITEN, "
                        + " E_EIGYO, E_SC, "
                        + " E_KIKIBILL, E_SISNKAI, "
                        + " E_SISNKAI, E_SISNJGSH ",
                        selectKey.toString()
                        );
        return;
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
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 開始ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/08/24 CWK2-0091 FC2 対応により追加。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 初期処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理の実行に失敗した場合
     */
    protected void init(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException
    {
        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "を開始します。");
        }
    }

    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 終了ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/08/24 CWK2-0091 FC2 対応により追加。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException
    {
        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "が終了しました。");
        }
    }
}
/*
 * $Log: TargetInfoJudgeBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */