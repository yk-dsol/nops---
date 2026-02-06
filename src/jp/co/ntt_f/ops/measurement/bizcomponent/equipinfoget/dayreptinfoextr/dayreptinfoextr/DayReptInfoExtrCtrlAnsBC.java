package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.dayreptinfoextr.dayreptinfoextr;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.measurement.bizcomponent.base.AbstractMeasurementBusinessComponent;
import jp.co.ntt_f.ops.message.eis.node.DayReptInfoExtrMsgBO;
import jp.co.ntt_f.ops.message.eis.node.group.DayReptInfoExtrMsgGroup;
import jp.co.ntt_f.ops.message.eis.node.group.MaxMinKeisokuGroup;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 日報情報採取制御処理クラスです。</p>
 * <p>[詳 細] 日報情報採取制御処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/11/14 CWK2-0081 PT 対応。
 *            2006/09/21 CWK2-0116 FC2 対応。
 *            2006/12/27 CWK2-0039 S後 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 平田 幸士
 * @author 2006/09/21 野崎 啓史 CWK2-0116 FC2 故障対応
 * @author 2006/12/27 野崎 啓史 CWK2-0039 S後 故障対応
 */
final class DayReptInfoExtrCtrlAnsBC extends AbstractMeasurementBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DayReptInfoExtrCtrlAnsBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(DayReptInfoExtrCtrlAnsBC.class);

    /**
     * 日報情報採取制御処理の実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "日報情報採取制御処理";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public DayReptInfoExtrCtrlAnsBC() {

        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public DayReptInfoExtrCtrlAnsBC(BusinessComponentContext context) {

        super(context);
    }

    /**
     * <p>[概 要] 日報情報採取制御処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 取得依頼受付処理に失敗した場合
     * @throws EscapeBusinessComponentException 取得依頼受付処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        // 日報情報採取電文を取得
        DayReptInfoExtrMsgBO recvBO = (DayReptInfoExtrMsgBO)
                                                   context.get(IEisMessage.RECEIVED_MESSAGE_KEY);

// CWK2-0039S後 削除開始
//        try {
//
//            // DBコネクションの取得
//            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
// CWK2-0039S後 削除終了

            if (MHH.isDebug()) {
                MHH.debug("日報情報採取電文[" + recvBO.toString() + "]");
            }
// CWK2-0039S後 削除開始
//            String oid = null;
//
//            if (recvBO.getGroupList().size() > 0) {
//                // 定刻計測点情報が存在する場合
//
//                // 日報情報採取電文・OIDを設定
//                oid = ((DayReptInfoExtrMsgGroup)recvBO.getGroupList().get(0)).getOid().getValue();
//            }
//
//            // 処理結果の判定
//            if ((oid == null || oid.equals("")) && (recvBO.getProcResult().isAbnormal())) {
//                // 「異常値」の場合
//
//                // 定刻計測点数ごとに処理
//                for (int i = 0, max = recvBO.getGroupList().size(); i < max; i++) {
//
//                    DayReptInfoExtrMsgGroup group = (DayReptInfoExtrMsgGroup)recvBO.getGroupList().get(i);
//                    if (!group.getKeisokuErrCd().isNormal()) {
//                        // 日報情報記録異常更新処理
//                        updateDayReptInfoTrbl(conn, recvBO, group);
//                    }
//                }
//                // 処理を終了
//                return;
//            }
// CWK2-0039S後 削除終了

            // 定刻計測点数ごとに処理
            for (int i = 0; i < recvBO.getGroupList().size(); i++) {

                DayReptInfoExtrMsgGroup group = (DayReptInfoExtrMsgGroup)recvBO.getGroupList().get(i);
                MaxMinKeisokuGroup maxMinGroup;

                if (recvBO.getMaxMinKeisokuGroupList().size() > i) {

                    // 最大最小値計測情報を取得
                    maxMinGroup = (MaxMinKeisokuGroup)recvBO.getMaxMinKeisokuGroupList().get(i);
                } else {
                    maxMinGroup = new MaxMinKeisokuGroup();
                }

                // 処理対象情報判定要求処理呼び出し
                TargetInfoJudgeReqBO targetBO = editTargetInfoJudge(recvBO, group,
                                group.getOid().getValue(), recvBO.getTeikokuValClockInfo().getValue());
                context.put(TargetInfoJudgeReqBO.PARAM_KEY, targetBO);
                MonitorEquipSpecifyBO monitorBO = actTargetInfoJudge(context);
                if (MHH.isDebug()) {
                    MHH.debug("処理対象情報判定処理結果情報 [ " + monitorBO.toString() + " ]");
                }

                // 日報情報記録処理呼び出し
                DayReptInfoRecReqBO dayReptRecReqBO = editDayReptInfoRec(recvBO, monitorBO, group, maxMinGroup);
                context.put(DayReptInfoRecReqBO.PARAM_KEY, dayReptRecReqBO);
                long nippoSakuinId = actDayReptInfoRec(context);
                if (MHH.isDebug()) {
                    MHH.debug("日報・月報記録索引ID [ " + nippoSakuinId + " ]");
                }

                // 日報・月報情報索引処理呼び出し
                DayReptMonthReptInfoIndexReqBO dayReptMonthReptReqBO
                        = editDayReptMonthReptInfoIndex(recvBO, monitorBO, nippoSakuinId);
                context.put(DayReptMonthReptInfoIndexReqBO.PARAM_KEY, dayReptMonthReptReqBO);
                actDayReptMonthReptInfoIndex(context);

            }

// CWK2-0039S後 削除開始
//        } catch (SQLException e) {
//            // データベース異常
//            throw new BusinessComponentException(e.getMessage(), e);
//
//        }
// CWK2-0039S後 削除終了
    }

    /**
     * <p>[概 要] 日報情報記録をエラー更新します。</p>
     * <p>[詳 細] 日報情報採取電文を基に日報情報記録をエラー更新します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param recvBO 日報情報採取電文
     * @param group 定刻計測情報
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void updateDayReptInfoTrbl(DBConnection conn, DayReptInfoExtrMsgBO recvBO, DayReptInfoExtrMsgGroup group)
                                            throws SQLException {

       DayReptInfoRecErrUpdBO errUpdBO = new DayReptInfoRecErrUpdBO();

       // 時計情報を設定
       errUpdBO.setClockInfo(recvBO.getTeikokuValClockInfo().getValue());
       // 監視装置IDを設定
       errUpdBO.setSotiId(group.getSotiId().getValue());
       // 計測端子番号を設定
       errUpdBO.setKeisokuNo(group.getKeisokuNo().getValue());
       // 計測値エラーコードを設定
       errUpdBO.setKeisokuErrCd(group.getKeisokuErrCd().getValue());
       // レコード更新者を設定
       errUpdBO.setRecUpdateId(DayReptInfoExtrConstants.FUNCTION_ID);

       // 日報情報記録エラー更新オブジェクト
       DayReptInfoRecUpdErrDAO errUpdDAO = new DayReptInfoRecUpdErrDAO(recvBO.getUserId());

       // 日報情報記録エラー更新処理
       int count = errUpdDAO.update(conn, errUpdBO, true);
       if (count == 0) {
           // 更新情報が0件の場合

           // CWK2-0116FC2 修正行
           //DayReptInfoExtrLog.writeDBErrorLog(FUNCTION_NAME,
           DayReptInfoExtrLog.writeDBWarningLog(FUNCTION_NAME,
                           recvBO.getUserId(),
                           "E_NIP_GEP_IDX, E_NIPPO",
                           "A_SOTI_ID = "
                           + errUpdBO.getSotiId()
                           + ", A_KEISOKU_DT = "
                           + errUpdBO.getClockInfoDate());
       }

    }

    /**
     * <p>[概 要] 処理対象情報判定要求を編集します。</p>
     * <p>[詳 細] 日報情報採取電文を処理対象情報判定要求情報を編集します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param msgBO 日報情報採取電文
     * @param group 定刻計測情報
     * @param oid OID
     * @param clockInfo 時計情報
     * @return 処理対象情報判定要求情報
     */
    private TargetInfoJudgeReqBO editTargetInfoJudge(DayReptInfoExtrMsgBO msgBO, DayReptInfoExtrMsgGroup group,
                                                            String oid, String clockInfo) {

        TargetInfoJudgeReqBO judgeReqBo = new TargetInfoJudgeReqBO();
        // 監視装置IDを設定
        judgeReqBo.setSotiId(group.getSotiId().getValue());
        // 計測端子番号を設定
        judgeReqBo.setKeisokuNo(group.getKeisokuNo().getValue());
        // OIDを設定
        judgeReqBo.setOid(oid);
        // 時計情報を設定
        judgeReqBo.setClockInfo(clockInfo);
        // ユーザIDを設定
        judgeReqBo.setUserId(msgBO.getUserId());

        return judgeReqBo;
    }

    /**
     * <p>[概 要] 処理対象情報判定処理を実行します。</p>
     * <p>[詳 細] 処理対象情報判定要求編集結果を基に処理対象情報判定処理を呼び出します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 取得依頼受付処理に失敗した場合
     * @throws EscapeBusinessComponentException 取得依頼受付処理に失敗した場合
     * @return 監視装置特定情報
     */
    private MonitorEquipSpecifyBO actTargetInfoJudge(BusinessComponentContext context)
                            throws BusinessComponentException, EscapeBusinessComponentException {

        // 処理対象情報判定処理を呼び出す
        TargetInfoJudgeBC judgeBC = new TargetInfoJudgeBC(context);
        judgeBC.action();

        // 監視装置特定情報を取得
        return (MonitorEquipSpecifyBO)context.get(MonitorEquipSpecifyBO.PARAM_KEY);
    }

    /**
     * <p>[概 要] 日報情報記録要求情報を編集します。</p>
     * <p>[詳 細] 日報情報採取電文、監視装置特定情報を基に日報情報記録要求情報を編集します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param msgBO 日報情報採取電文
     * @param monitorBO 監視装置特定情報
     * @param group 定刻計測情報
     * @param maxMinGroup 最大最小値計測情報
     * @return 日報情報記録要求情報
     */
    private DayReptInfoRecReqBO editDayReptInfoRec(DayReptInfoExtrMsgBO msgBO, MonitorEquipSpecifyBO monitorBO,
                                                    DayReptInfoExtrMsgGroup group, MaxMinKeisokuGroup maxMinGroup) {

        DayReptInfoRecReqBO recReqBO = new DayReptInfoRecReqBO();
        // 処理区分を設定
        recReqBO.setProcDiv(monitorBO.getProcDiv());
        // 日報・月報記録索引IDを設定
        recReqBO.setNippoSakuinId(monitorBO.getNippoSakuinId());
        //時計情報（定刻値採取日時）を設定
        recReqBO.setClockInfo(msgBO.getTeikokuValClockInfo().getValue());
        //計測値を設定
        recReqBO.setKeisoku(group.getKeisoku().getValue());
        //計測値エラーコードを設定
        recReqBO.setKeisokuErrCd(group.getKeisokuErrCd().getValue());
        //新設中試験モードフラグを設定
        recReqBO.setSinsetuFlg(monitorBO.getSinsetuFlg());
        //運用開始日時を設定
        recReqBO.setUnyoFromDt(monitorBO.getUnyoFromDt());
        //監視装置IDを設定
        recReqBO.setSotiId(group.getSotiId().getValue());
        //計測端子IDを設定
        recReqBO.setKeisokuNo(Integer.valueOf(group.getKeisokuNo().toString()).intValue());
        //Oidを設定
        recReqBO.setOid(group.getOid().toString());

        if (compareClockInfo(msgBO.getTeikokuValClockInfo().getValue(), msgBO.getMaxMinValClockInfo().getValue())) {
            // 時計情報と時計情報（最大最小）が一致する場合
            //最小値計測値エラーコードを設定
            recReqBO.setMinKeisokuErrCd(maxMinGroup.getMinKeisokuErrCd().getValue());
            //最小値を設定
            recReqBO.setMin(maxMinGroup.getMin().getValue());
            //最小値時刻を設定
            recReqBO.setMinHm(maxMinGroup.getMinHm().getValue());
            //最大値計測値エラーコードを設定
            recReqBO.setMaxKeisokuErrCd(maxMinGroup.getMaxKeisokuErrCd().getValue());
            //最大値を設定
            recReqBO.setMax(maxMinGroup.getMax().getValue());
            //最大値時刻
            recReqBO.setMaxHm(maxMinGroup.getMaxHm().getValue());
        }
        // ユーザIDを設定
        recReqBO.setUserId(msgBO.getUserId());

        return recReqBO;
    }

    /**
     * <p>[概 要] 日報情報記録処理を実行します。</p>
     * <p>[詳 細] 日報情報記録要求編集結果を基に日報情報記録処理を呼び出します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 取得依頼受付処理に失敗した場合
     * @throws EscapeBusinessComponentException 取得依頼受付処理に失敗した場合
     * @return 日報・月報記録索引ID
     */
    private long actDayReptInfoRec(BusinessComponentContext context)
                                throws BusinessComponentException, EscapeBusinessComponentException {

        DayReptInfoRecBC recBC = new DayReptInfoRecBC(context);
        // 日報情報記録処理実行
        recBC.action();

        // 日報・月報記録索引IDを設定
        return ((Long)context.get(DayReptInfoRecBC.NIPPO_SAKUIN_ID_KEY)).longValue();
    }

    /**
     * <p>[概 要] 日報／月報情報索引要求情報を編集します。</p>
     * <p>[詳 細] 監視装置特定情報、日報情報記録処理を基に日報／月報情報索引要求情報を編集します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param msgBO 日報情報採取電文
     * @param monitorEquipBO 監視装置特定情報
     * @param nippoSakuinId 日報月報記録索引ID
     * @return 処理対象情報判定要求情報
     */
    private DayReptMonthReptInfoIndexReqBO editDayReptMonthReptInfoIndex
                     (DayReptInfoExtrMsgBO msgBO, MonitorEquipSpecifyBO monitorEquipBO, long nippoSakuinId) {

        DayReptMonthReptInfoIndexReqBO reqBO = new DayReptMonthReptInfoIndexReqBO();
        // 日報・月報記録索引ＩＤを設定
        reqBO.setNippoSakuinId(nippoSakuinId);
        // ブロック支店ＣＤを設定
        reqBO.setSitenCd(monitorEquipBO.getSitenCd());
        // 県域支店ＣＤを設定
        reqBO.setEigyoCd(monitorEquipBO.getEigyoCd());
        // サービスセンタＣＤを設定
        reqBO.setScCd(monitorEquipBO.getScCd());
        // ビルＩＤを設定
        reqBO.setBillId(monitorEquipBO.getBillId());
        // ビル履歴ＩＤを設定
        reqBO.setBillRid(monitorEquipBO.getBillRid());
        // 設置フロアＣＤを設定
        reqBO.setFloorCd(monitorEquipBO.getFloorCd());
        // 設置フロア名称を設定
        reqBO.setFloorNm(monitorEquipBO.getFloorNm());
        // 監視装置ＩＤを設定
        reqBO.setSotiId(monitorEquipBO.getSotiId());
        // 監視装置履歴ＩＤを設定
        reqBO.setKsouchiRid(monitorEquipBO.getKsouchiRid());
        // 資産管理会社履歴ＩＤ（ビル）を設定
        reqBO.setSisnkaiBkRid(monitorEquipBO.getSisnkaiBkRid());
        // 資産管理会社ＣＤ（装置）を設定
        reqBO.setSisnkaiSoCd(monitorEquipBO.getSisnkaiCd());
        // 資産管理会社履歴ＩＤ（装置）を設定
        reqBO.setSisnkaiSoRid(monitorEquipBO.getSisnkaiSoRid());
        // 資産管理事業本部ＣＤを設定
        reqBO.setSisnjghbCd(monitorEquipBO.getSisnjghbCd());
        // 資産管理事業部ＣＤを設定
        reqBO.setSisnjgbuCd(monitorEquipBO.getSisnjgbuCd());
        // 資産管理事業所ＣＤを設定
        reqBO.setSisnjgshCd(monitorEquipBO.getSisnjgshCd());
        // 計測端子番号を設定
        reqBO.setKeisokuNo(monitorEquipBO.getKeisokuNo());
        // 計測内容ＣＤを設定
        reqBO.setKeisokuCd(monitorEquipBO.getKeisokuCd());
        // 計測内容名称を設定
        reqBO.setKeisokuNm(monitorEquipBO.getKeisokuNm());
        // 計測端子種別ＣＤを設定
        reqBO.setKeisokutansisbtCd(monitorEquipBO.getKeisokutansisbtCd());
        // 計測単位ＣＤを設定
        reqBO.setKeisokutaniCd(monitorEquipBO.getKeisokutaniCd());
        // 計測単位名称を設定
        reqBO.setKeisokutaniNm(monitorEquipBO.getKeisokutaniNm());
        // 極性を設定
        reqBO.setKyokusei(monitorEquipBO.getKyokusei());
        // 倍率を設定
        reqBO.setBairitu(monitorEquipBO.getBairitu());
        // 補正値を設定
        reqBO.setHosei(monitorEquipBO.getHosei());
        // 定格容量値を設定
        reqBO.setTeikaku(monitorEquipBO.getTeikaku());
        // ユーザIDを設定
        reqBO.setUserId(msgBO.getUserId());
        // 処理区分を設定
        reqBO.setProcDiv(monitorEquipBO.getProcDiv());

        return reqBO;

    }

    /**
     * <p>[概 要] 日報／月報情報索引処理を実行します。</p>
     * <p>[詳 細] 日報／月報情報索引要求編集結果を基に日報／月報情報索引処理を呼び出します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 取得依頼受付処理に失敗した場合
     * @throws EscapeBusinessComponentException 取得依頼受付処理に失敗した場合
     */
    private void actDayReptMonthReptInfoIndex(BusinessComponentContext context)
                            throws BusinessComponentException, EscapeBusinessComponentException {

        DayReptMonthReptInfoIndexBC indexBC = new DayReptMonthReptInfoIndexBC(context);
        // 日報／月報情報索引処理を実行
        indexBC.action();

    }

    /**
     * <p>[概 要] 時計情報（定刻計測点数)の比較結果を返します。</p>
     * <p>[詳 細] 時計情報（定刻計測点数)と時計情報（最大最小計測点数）
     *            を比較し、その比較結果を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param teikokuClockInfo 時計情報（定刻計測点数）
     * @param maxMinClockInfo 時計情報（最大最小計測点数）
     * @return 比較結果
     */
    private boolean compareClockInfo(String teikokuClockInfo, String maxMinClockInfo) {

        if (MHH.isDebug()) {
            MHH.debug("時計情報 [ " + teikokuClockInfo + " ]");
            MHH.debug("時計情報（最大最小） [ " + maxMinClockInfo + " ]");
        }
        return (teikokuClockInfo.substring(0, 8).equals(maxMinClockInfo.subSequence(0, 8)));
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


}
/*
 * $Log: DayReptInfoExtrCtrlAnsBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */