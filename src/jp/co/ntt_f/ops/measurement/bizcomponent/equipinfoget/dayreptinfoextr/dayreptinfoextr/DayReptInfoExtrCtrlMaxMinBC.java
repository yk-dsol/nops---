package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.dayreptinfoextr.dayreptinfoextr;

import java.math.BigDecimal;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.measurement.bizcomponent.base.AbstractMeasurementBusinessComponent;
import jp.co.ntt_f.ops.message.eis.node.DayReptInfoExtrMsgBO;
import jp.co.ntt_f.ops.message.eis.node.group.DayReptInfoExtrMsgGroup;
import jp.co.ntt_f.ops.message.eis.node.group.MaxMinKeisokuGroup;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 日報情報採取制御処理（最大最小値のみ）クラスです。</p>
 * <p>[詳 細] 日報情報採取制御処理（最大最小値のみ）を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/11/14 CWK2-0081PT 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 平田 幸士
 */
final class DayReptInfoExtrCtrlMaxMinBC extends AbstractMeasurementBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DayReptInfoExtrCtrlMaxMinBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(DayReptInfoExtrCtrlMaxMinBC.class);

    /**
     * 日報情報採取制御処理の実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "日報情報採取制御処理（最大最小値のみ）";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public DayReptInfoExtrCtrlMaxMinBC() {

        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public DayReptInfoExtrCtrlMaxMinBC(BusinessComponentContext context) {

        super(context);
    }

    /**
     * <p>[概 要] 日報情報採取制御処理（最大最小値のみ）を行います。</p>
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

        if (MHH.isDebug()) {
            MHH.debug("日報情報採取（最大最小値のみ）電文[" + recvBO.toString() + "]");
        }
        // 日報情報と最大最小値の日付情報が異なる場合
        if (!compareClockInfo(recvBO.getTeikokuValClockInfo().getValue(),
                       recvBO.getMaxMinValClockInfo().getValue())) {

            // 最大最小値計測情報ごとに処理
            for (int i = 0, max = recvBO.getMaxMinKeisokuGroupList().size(); i < max; i++) {

                DayReptInfoExtrMsgGroup group = (DayReptInfoExtrMsgGroup)recvBO.getGroupList().get(i);
                MaxMinKeisokuGroup maxMinGroup = (MaxMinKeisokuGroup)
                            recvBO.getMaxMinKeisokuGroupList().get(i);

                // 処理対象情報判定要求処理呼び出し
                TargetInfoJudgeReqBO judgeBO = editTargetInfoJudge(recvBO, group,
                                null, recvBO.getMaxMinValClockInfo().getValue());
                context.put(TargetInfoJudgeReqBO.PARAM_KEY, judgeBO);
                MonitorEquipSpecifyBO monitorBO = actTargetInfoJudge(context);
                if (MHH.isDebug()) {
                    MHH.debug("処理対象情報判定処理結果情報 [ " + monitorBO.toString() + " ]");
                }

                // 最大最小値更新処理呼び出し
                MaxValMinValUpdReqBO maxMinReqBO = editMaxValMinValUpd(
                                recvBO.getMaxMinValClockInfo().getValue(), monitorBO, maxMinGroup);
                context.put(MaxValMinValUpdReqBO.PARAM_KEY, maxMinReqBO);
                long nippoSakuinId = actMaxValMinValUpd(context);
                if (MHH.isDebug()) {
                    MHH.debug("日報・月報記録索引ID [ " + nippoSakuinId + " ]");
                }

                // 日報・月報情報索引処理呼び出し
                DayReptMonthReptInfoIndexReqBO dayReptMonthReptReqBO =
                            editDayReptMonthReptInfoIndex(recvBO, monitorBO, nippoSakuinId);
                context.put(DayReptMonthReptInfoIndexReqBO.PARAM_KEY, dayReptMonthReptReqBO);
                actDayReptMonthReptInfoIndex(context);
            }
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
     * <p>[概 要] 最大値最小値更新要求情報を編集します。</p>
     * <p>[詳 細] 日報情報採取電文、監視装置特定情報を基に最大値最小値更新要求情報を編集します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param clockInfo 時計情報
     * @param monitorBO 監視装置特定情報
     * @param maxMinGroup 最大最小値計測情報
     * @return 最大値最小値更新要求情報
     */
    private MaxValMinValUpdReqBO editMaxValMinValUpd(String clockInfo, MonitorEquipSpecifyBO monitorBO,
                    MaxMinKeisokuGroup maxMinGroup) {

        MaxValMinValUpdReqBO updReqBO = new MaxValMinValUpdReqBO();
        // 処理区分を設定
        updReqBO.setProcDiv(monitorBO.getProcDiv());
        // 日報・月報記録索引IDを設定
        updReqBO.setNippoSakuinId(monitorBO.getNippoSakuinId());
        // 時計情報を設定
        updReqBO.setClockInfo(clockInfo);
        //最小値計測値エラーコードを設定
        updReqBO.setMinKeisokuErrCd(maxMinGroup.getMinKeisokuErrCd().getValue());
        // 最小値を設定
        updReqBO.setMin(new BigDecimal(maxMinGroup.getMin().getValue()));
        // 最小値時刻を設定
        updReqBO.setMinHm(maxMinGroup.getMinHm().getValue());
        //最大値計測値エラーコードを設定
        updReqBO.setMaxKeisokuErrCd(maxMinGroup.getMaxKeisokuErrCd().getValue());
        // 最大値を設定
        updReqBO.setMax(new BigDecimal(maxMinGroup.getMax().getValue()));
        // 最大値時刻
        updReqBO.setMaxHm(maxMinGroup.getMaxHm().getValue());

        return updReqBO;
    }

    /**
     * <p>[概 要] 最大値最小値更新処理を実行します。</p>
     * <p>[詳 細] 最大値最小値更新要求編集結果を基に最大値最小値更新処理を呼び出します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 取得依頼受付処理に失敗した場合
     * @throws EscapeBusinessComponentException 取得依頼受付処理に失敗した場合
     * @return 日報・月報記録索引ID
    */
    private long actMaxValMinValUpd(BusinessComponentContext context)
                                    throws BusinessComponentException, EscapeBusinessComponentException {

        MaxMinValUpdBC recBC = new MaxMinValUpdBC(context);
        // 最大値最小値更新処理実行
        recBC.action();

        // 日報・月報記録索引IDを設定
        return ((Long)context.get(MaxMinValUpdBC.NIPPO_SAKUIN_ID_KEY)).longValue();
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
 * $Log: DayReptInfoExtrCtrlMaxMinBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */