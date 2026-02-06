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
 * <p>[概 要] 発生中警報Ｅに警報情報を登録するビジネスコンポーネントです。</p>
 * <p>[詳 細] 判定後発生・復旧フラグにより登録もしくは削除を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 */
final class UdgenAlarmEntryBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: UdgenAlarmEntryBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 発生中警報Ｅ登録処理をコンテキストにマッピングする際のキーです。
     */
    public static final String UDGEN_ALARM_ENTRY = "UDGEN_ALARM_ENTRY";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "発生中警報Ｅ登録処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(UdgenAlarmEntryBC.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newContext 共有オブジェクト格納オブジェクト
     */
    public UdgenAlarmEntryBC(BusinessComponentContext newContext) {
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

                //発生警報の場合、発生中警報Ｅに警報情報登録
                if (bkupREAlarmInfoBO.getHanteiHeHuFlg() == HeHuFlgConstants.GENERATING) {

                    //発生中警報Ｅ登録用ＢＯ設定
                    AlarmEntryBO entryBO = new AlarmEntryBO();
                    entryBO.setKeihoId(bkupREAlarmInfoBO.getKeihoId());
                    entryBO.setKhatuDt(bkupREAlarmInfoBO.getTourokuMdt());
                    entryBO.setSitenCd(bkupREAlarmInfoBO.getAlarmInfoGroup().getSitenCd().getValue());
                    entryBO.setEigyoCd(bkupREAlarmInfoBO.getAlarmInfoGroup().getEigyoCd().getValue());
                    entryBO.setScCd(bkupREAlarmInfoBO.getAlarmInfoGroup().getScCd().getValue());
                    entryBO.setBilId(bkupREAlarmInfoBO.getAlarmInfoGroup().getBillId().getValue());
                    entryBO.setBlrankCd(bkupREAlarmInfoBO.getAlarmInfoGroup().getBlrankCd().getValue());
                    entryBO.setFloorCd(bkupREAlarmInfoBO.getAlarmInfoGroup().getFloorCd().getValue());
                    entryBO.setFloorNm(bkupREAlarmInfoBO.getAlarmInfoGroup().getFloorNm().getValue());
                    entryBO.setXferId(bkupREAlarmInfoBO.getAlarmInfoGroup().getXferId().getValue());
                    entryBO.setSotiId(bkupREAlarmInfoBO.getAlarmInfoGroup().getSotiId().getValue());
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
                    entryBO.setMbFlg(bkupREAlarmInfoBO.getAlarmInfoGroup().getMbFlg().getValue());
                    entryBO.setTidenMskFlg(bkupREAlarmInfoBO.getAlarmInfoGroup().getTidenMskFlg().getValue());
                    entryBO.setTidenMskcFlg(bkupREAlarmInfoBO.getTidenMskcFlg());
                    entryBO.setKeihoMskFlg(bkupREAlarmInfoBO.getAlarmInfoGroup().getKeihoMskFlg().getValue());
                    entryBO.setKeihoMskcFlg(bkupREAlarmInfoBO.getKeihoMskcFlg());
                    entryBO.setSinsetuFlg(bkupREAlarmInfoBO.getAlarmInfoGroup().getSinsetuFlg().getValue());
                    entryBO.setEnsikenFlg(bkupREAlarmInfoBO.getEnSikenFlg());
                    entryBO.setTushincFlg(bkupREAlarmInfoBO.getTushincFlg());
                    entryBO.setHoudenFlg(bkupREAlarmInfoBO.getHoudenFlg());
                    entryBO.setKyoyuFlg(bkupREAlarmInfoBO.getKyoyuFlg());
                    entryBO.setKeisokuGid(bkupREAlarmInfoBO.getKeisokuGid());

                    //登録処理
                    UdgenAlarmInsertDAO udgenInsertDAO = new UdgenAlarmInsertDAO();
                    udgenInsertDAO.insert(conn, entryBO);


                //復旧警報の場合、発生中警報Ｅの警報情報削除
                } else if (bkupREAlarmInfoBO.getHanteiHeHuFlg() == HeHuFlgConstants.RESTORATION) {

                    //発生中警報Ｅ削除用ＢＯ設定
                    AlarmEntryBO entryBO = new AlarmEntryBO();
                    entryBO.setKeihoId(bkupREAlarmInfoBO.getHAKeihoId());

                    //削除処理
                    UdgenAlarmDeleteDAO udgenDeleteDAO = new UdgenAlarmDeleteDAO();
                    udgenDeleteDAO.delete(conn, entryBO);

                }
            }
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }
}

/*
 * $Log: UdgenAlarmEntryBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */