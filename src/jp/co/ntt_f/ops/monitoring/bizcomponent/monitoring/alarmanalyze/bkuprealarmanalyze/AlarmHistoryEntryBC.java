package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.bkuprealarmanalyze;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.ntt_f.ops.monitoring.common.constants.MonitoringMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.message.EditMsgAlarmInfoBO;
import jp.co.ntt_f.ops.monitoring.common.message.group.EditBkupREAlarmInfoBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 警報履歴Ｅに警報情報を登録するビジネスコンポーネントです。</p>
 * <p>[詳 細] 判定後発生・復旧フラグにより登録もしくは更新を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
final class AlarmHistoryEntryBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmHistoryEntryBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 警報履歴Ｅ登録処理をコンテキストにマッピングする際のキーです。
     */
    public static final String ALARM_HISTORY_ENTRY = "ALARM_HISTORY_ENTRY";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "警報履歴Ｅ登録処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(AlarmHistoryEntryBC.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newContext 共有オブジェクト格納オブジェクト
     */
    public AlarmHistoryEntryBC(BusinessComponentContext newContext) {
        super(newContext);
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
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newContext 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行を中途終了する場合
     */
    protected void doMain(BusinessComponentContext newContext)
    throws BusinessComponentException, EscapeBusinessComponentException {

        try {

            //コネクション取得
            DBConnection conn = (DBConnection) newContext.get(DB_CONNECTION_KEY);

            //編集用警報情報電文取得
            EditMsgAlarmInfoBO editMsgAlarmInfoBO =
                (EditMsgAlarmInfoBO) newContext.get(MonitoringMsgKeyConstants.EDIT_ALARM_MSG_KEY);

            for (int i = 0; i < editMsgAlarmInfoBO.getEditAlarmInfoList().size(); i++) {

                //編集用簡易ＲＥ警報情報電文取得
                EditBkupREAlarmInfoBO bkupREAlarmInfoBO =
                    (EditBkupREAlarmInfoBO) editMsgAlarmInfoBO.getEditAlarmInfoList().get(i);

                //発生警報もしくは復旧警報の場合、警報履歴Ｅに警報情報登録
                if (bkupREAlarmInfoBO.getHanteiHeHuFlg() == HeHuFlgConstants.GENERATING
                        || bkupREAlarmInfoBO.getHanteiHeHuFlg() == HeHuFlgConstants.RESTORATION) {

                    //警報履歴Ｅ登録用ＢＯ設定
                    AlarmEntryBO entryBO = new AlarmEntryBO();
                    entryBO.setKeihoId(bkupREAlarmInfoBO.getKeihoId());
                    entryBO.setHanteiHehuFlg(bkupREAlarmInfoBO.getHanteiHeHuFlg());
                    entryBO.setKhatuDt(bkupREAlarmInfoBO.getTourokuMdt());
                    entryBO.setSitenCd(bkupREAlarmInfoBO.getAlarmInfoGroup().getSitenCd().getValue());
                    entryBO.setSitenRid(bkupREAlarmInfoBO.getAlarmInfoGroup().getSitenRid().getValue());
                    entryBO.setEigyoCd(bkupREAlarmInfoBO.getAlarmInfoGroup().getEigyoCd().getValue());
                    entryBO.setEigyoRid(bkupREAlarmInfoBO.getAlarmInfoGroup().getEigyoRid().getValue());
                    entryBO.setScCd(bkupREAlarmInfoBO.getAlarmInfoGroup().getScCd().getValue());
                    entryBO.setScRid(bkupREAlarmInfoBO.getAlarmInfoGroup().getScRid().getValue());
                    entryBO.setBilId(bkupREAlarmInfoBO.getAlarmInfoGroup().getBillId().getValue());
                    entryBO.setBilRid(bkupREAlarmInfoBO.getAlarmInfoGroup().getBillRid().getValue());
                    entryBO.setBlrankCd(bkupREAlarmInfoBO.getAlarmInfoGroup().getBlrankCd().getValue());
                    entryBO.setFloorCd(bkupREAlarmInfoBO.getAlarmInfoGroup().getFloorCd().getValue());
                    entryBO.setFloorNm(bkupREAlarmInfoBO.getAlarmInfoGroup().getFloorNm().getValue());
                    entryBO.setSotiId(bkupREAlarmInfoBO.getAlarmInfoGroup().getSotiId().getValue());
                    entryBO.setKsouchiRid(bkupREAlarmInfoBO.getAlarmInfoGroup().getKsouchiRid().getValue());
                    entryBO.setSisnkaiBkRid(bkupREAlarmInfoBO.getAlarmInfoGroup().getSisnkaiBkRid().getValue());
                    entryBO.setSisnkaiSoCd(bkupREAlarmInfoBO.getAlarmInfoGroup().getSisnkaiSoCd().getValue());
                    entryBO.setSisnkaiSoRid(bkupREAlarmInfoBO.getAlarmInfoGroup().getSisnkaiSoRid().getValue());
                    entryBO.setSisnjghbCd(bkupREAlarmInfoBO.getAlarmInfoGroup().getSisnjghbCd().getValue());
                    entryBO.setSisnjgbuCd(bkupREAlarmInfoBO.getAlarmInfoGroup().getSisnjgbuCd().getValue());
                    entryBO.setSisnjgshCd(bkupREAlarmInfoBO.getAlarmInfoGroup().getSisnjgshCd().getValue());
                    entryBO.setSisnjgshRid(bkupREAlarmInfoBO.getAlarmInfoGroup().getSisnjgshRid().getValue());
                    entryBO.setMbFlg(bkupREAlarmInfoBO.getAlarmInfoGroup().getMbFlg().getValue());
                    entryBO.setKeihouCd(bkupREAlarmInfoBO.getAlarmInfoGroup().getKeihouCd().getValue());
                    entryBO.setKeihouNm(bkupREAlarmInfoBO.getAlarmInfoGroup().getKeihouNm().getValue());
                    entryBO.setKeihouSbtCd(bkupREAlarmInfoBO.getAlarmInfoGroup().getKeihouSbtCd().getValue());
                    entryBO.setKeihouSbtNm(bkupREAlarmInfoBO.getAlarmInfoGroup().getKeihouSbtNm().getValue());
                    entryBO.setTikitansiSbtCd(bkupREAlarmInfoBO.getAlarmInfoGroup().getTikitansiSbtCd().getValue());
                    entryBO.setKeihoDtSbt(bkupREAlarmInfoBO.getAlarmInfoGroup().getKeihodtSbt().getValue());
                    entryBO.setKeihoSibtCd(bkupREAlarmInfoBO.getAlarmInfoGroup().getKeihoSibtCd().getValue());
                    entryBO.setKeihoSistCd(bkupREAlarmInfoBO.getAlarmInfoGroup().getKeihoSistCd().getValue());
                    entryBO.setTaioubunruiCd(bkupREAlarmInfoBO.getAlarmInfoGroup().getTaioubunruiCd().getValue());
                    entryBO.setTaioubunruiNm(bkupREAlarmInfoBO.getAlarmInfoGroup().getTaioubunruiNm().getValue());
                    entryBO.setTidenMskFlg(bkupREAlarmInfoBO.getAlarmInfoGroup().getTidenMskFlg().getValue());
                    entryBO.setTidenmatiFlg(bkupREAlarmInfoBO.getTidenmatiFlg());
                    entryBO.setTidenMskcFlg(bkupREAlarmInfoBO.getTidenMskcFlg());
                    entryBO.setKeihoMskFlg(bkupREAlarmInfoBO.getAlarmInfoGroup().getKeihoMskFlg().getValue());
                    entryBO.setKeihoMskcFlg(bkupREAlarmInfoBO.getKeihoMskcFlg());
                    entryBO.setBkeiFlg(bkupREAlarmInfoBO.getBkeiFlg());
                    entryBO.setSinsetuFlg(bkupREAlarmInfoBO.getAlarmInfoGroup().getSinsetuFlg().getValue());
                    entryBO.setResikenFlg(bkupREAlarmInfoBO.getReSikenFlg());
                    entryBO.setSikenFlg(bkupREAlarmInfoBO.getSikenFlg());
                    entryBO.setEnsikenFlg(bkupREAlarmInfoBO.getEnSikenFlg());
                    entryBO.setTushincFlg(bkupREAlarmInfoBO.getTushincFlg());
                    entryBO.setHoudenmatiFlg(bkupREAlarmInfoBO.getHoudenmatiFlg());
                    entryBO.setHoudenFlg(bkupREAlarmInfoBO.getHoudenFlg());
                    entryBO.setTaiotyuFlg(bkupREAlarmInfoBO.getTaiocyuFlg());
                    entryBO.setYokukaiSbt(bkupREAlarmInfoBO.getYokukaiSbtCd());
                    entryBO.setYokukaiMdt(bkupREAlarmInfoBO.getYokukaiMdt());
                    entryBO.setUnitSu(bkupREAlarmInfoBO.getAlarmInfoGroup().getUnitSu().getValue());
                    entryBO.setKyoyuFlg(bkupREAlarmInfoBO.getKyoyuFlg());
                    entryBO.setMikakuFlg(bkupREAlarmInfoBO.getMikakuFlg());
                    entryBO.setKeisokuGid(bkupREAlarmInfoBO.getKeisokuGid());

                    if (bkupREAlarmInfoBO.getHanteiHeHuFlg() == HeHuFlgConstants.RESTORATION) {
                    //復旧警報の場合は発生警報ＩＤを登録します。
                        entryBO.setGenId(bkupREAlarmInfoBO.getHAKeihoId());
                    }

                    //登録処理
                    AlarmHistoryInsertDAO historyInsertDAO = new AlarmHistoryInsertDAO();
                    historyInsertDAO.insert(conn, entryBO);


                    //復旧警報の場合は警報履歴Ｅの更新処理も行う
                    if (bkupREAlarmInfoBO.getHanteiHeHuFlg() == HeHuFlgConstants.RESTORATION) {

                        //警報履歴Ｅ更新用ＢＯ設定
                        AlarmEntryBO entryBO2 = new AlarmEntryBO();
                        entryBO2.setKeihoId(bkupREAlarmInfoBO.getHAKeihoId());
                        entryBO2.setRecvId(bkupREAlarmInfoBO.getKeihoId());

                        //更新処理
                        AlarmHistoryUpdateDAO historyUpdateDAO = new AlarmHistoryUpdateDAO();
                        historyUpdateDAO.update(conn, entryBO2);
                    }
                }
            }
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }
}

/*
 * $Log: AlarmHistoryEntryBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */