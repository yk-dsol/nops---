package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.alarmanalyzenotice;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.TushinCFlgConstants;
import jp.co.ntt_f.ops.message.eis.node.items.KeihouSbtCd;
import jp.co.ntt_f.ops.message.eis.node.items.TikitansiSbtCd;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.ntt_f.ops.monitoring.common.constants.MonitoringMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.message.EditMsgAlarmInfoBO;
import jp.co.ntt_f.ops.monitoring.common.message.common.AbstractEditAlarmInfoGroup;
import jp.co.ntt_f.ops.monitoring.common.message.group.EditAlarmInfoList;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 判定後発生・復旧フラグ編集処理クラスです。</p>
 * <p>[詳 細] 地気端子と警報種別ＣＤで判定し、判定後発生・復旧フラグの編集処理を行います。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 大介
 */
final class HanteiHeHuFlgEditBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: HanteiHeHuFlgEditBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "判定後発生・復旧フラグ編集処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(HanteiHeHuFlgEditBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public HanteiHeHuFlgEditBC(BusinessComponentContext context) {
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

        // 編集用警報電文を受取ります。
        EditMsgAlarmInfoBO editMsgAlarmInfoBO
            = (EditMsgAlarmInfoBO)context.get(MonitoringMsgKeyConstants.EDIT_ALARM_MSG_KEY);

        // 編集用警報情報のリストを取得します。
        EditAlarmInfoList editAlarmInfoLst = editMsgAlarmInfoBO.getEditAlarmInfoList();

        // 受取った編集用警報数分繰り返す。
        for (int i = 0; i < editAlarmInfoLst.size(); i++) {

            AbstractEditAlarmInfoGroup editAlarmInfoGBO = editAlarmInfoLst.get(i);

            if (editAlarmInfoGBO.getHanteiHeHuFlg()  == HeHuFlgConstants.GENERATING
                || editAlarmInfoGBO.getHanteiHeHuFlg()  == HeHuFlgConstants.RESTORATION) {

                if (MHH.isDebug()) {
                    MHH.debug("|" + FUNCTION_NAME + "| 判定後発生・復旧フラグ(処理前) >>> " + editAlarmInfoGBO.getHanteiHeHuFlg());
                }

                // 警報情報より地気端子種別ＣＤと警報種別ＣＤを取得します。
                TikitansiSbtCd tikitansiSbtCd = editAlarmInfoGBO.getAlarmInfoGroup().getTikitansiSbtCd();
                KeihouSbtCd keihouSbtCd = editAlarmInfoGBO.getAlarmInfoGroup().getKeihouSbtCd();

                if (keihouSbtCd.isUS()
                    && (!(tikitansiSbtCd.isEngTrbl() || tikitansiSbtCd.isEngWork()
                          || tikitansiSbtCd.isCharge() || tikitansiSbtCd.isDischarge()))) {

                    editAlarmInfoGBO.setHanteiHeHuFlg(NullValueConstants.INT_NULL);
                } else if (editAlarmInfoGBO.getTushincFlg()  == TushinCFlgConstants.MASK
                            && editAlarmInfoGBO.getHanteiHeHuFlg() == HeHuFlgConstants.GENERATING) {
                    editAlarmInfoGBO.setHanteiHeHuFlg(NullValueConstants.INT_NULL);
                }

                if (MHH.isDebug()) {
                    MHH.debug("|" + FUNCTION_NAME + "| 判定後発生・復旧フラグ(処理後) >>> " + editAlarmInfoGBO.getHanteiHeHuFlg());
                }

            }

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

}

/*
 * $Log: HanteiHeHuFlgEditBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
