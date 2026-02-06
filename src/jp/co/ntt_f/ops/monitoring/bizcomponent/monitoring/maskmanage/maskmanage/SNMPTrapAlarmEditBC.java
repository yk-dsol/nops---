package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.EnsikenFlgConstants;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.HoudenFlgConstants;
import jp.co.ntt_f.ops.common.constants.HoudenmatiFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoMskcFlgConstants;
import jp.co.ntt_f.ops.common.constants.TidenMskcFlgConstants;
import jp.co.ntt_f.ops.common.constants.TidenmatiFlgConstants;
import jp.co.ntt_f.ops.common.constants.YokukaiSbtCdConstants;
import jp.co.ntt_f.ops.message.eis.node.items.MsgKind;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.ntt_f.ops.monitoring.common.constants.MonitoringMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.message.EditMsgAlarmInfoBO;
import jp.co.ntt_f.ops.monitoring.common.message.common.AbstractEditAlarmInfoGroup;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] SNMPTrap警報の各マスク中フラグを編集します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 */
final class SNMPTrapAlarmEditBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SNMPTrapAlarmEditBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SNMPTrap警報編集処理";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SNMPTrapAlarmEditBC.class);


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public SNMPTrapAlarmEditBC(BusinessComponentContext context) {
        super(context);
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
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        MHH.debug(FUNCTION_NAME + " 開始");


        // コンテキストから警報情報電文を取り出します。
        EditMsgAlarmInfoBO msg
            = (EditMsgAlarmInfoBO)context.get(MonitoringMsgKeyConstants.EDIT_ALARM_MSG_KEY);

        for (int i = 0; i < msg.getEditAlarmInfoList().size(); i++) {

            AbstractEditAlarmInfoGroup edit = msg.getEditAlarmInfoList().get(i);

            MsgKind msgKind = edit.getAlarmInfoGroup().getMsgKind();  // 電文種別
            int hehu = edit.getHanteiHeHuFlg();                       // 判定後発生・復旧フラグ

            // SNMPTrap警報で
            if (msgKind.isSnmpTrap()) {
                // 判定後発生・復旧フラグが"発生""復旧"の場合のみ
                if (hehu == HeHuFlgConstants.GENERATING
                        || hehu == HeHuFlgConstants.RESTORATION) {

                    MHH.debug("SNMPTrap警報: マスク中フラグをすべて初期値に編集します。");

                    // すべて通常値をセットします。
                    edit.setTidenmatiFlg(TidenmatiFlgConstants.FLG_NOT_WAIT);        // 停電待ちフラグ
                    edit.setHoudenmatiFlg(HoudenmatiFlgConstants.NOT_HOUDEN_MATI);   // 放電待ちフラグ
                    edit.setEnSikenFlg(EnsikenFlgConstants.FLG_NON_TEST);            // 遠隔試験中フラグ
                    edit.setHoudenFlg(HoudenFlgConstants.GENERAL);                   // 放電マスク中フラグ
                    edit.setTidenMskcFlg(TidenMskcFlgConstants.FLG_GENERAL);         // 停電マスク中フラグ
                    edit.setKeihoMskcFlg(KeihoMskcFlgConstants.NOMAL);               // 警報マスク中フラグ
                    edit.setYokukaiSbtCd(YokukaiSbtCdConstants.NON_SETUP);           // 抑止解除種別CD
                    edit.setYokukaiMdt(edit.getTourokuMdt());                        // 確認決定日時 = 電文 登録日時
                }
            }
        }

        MHH.debug(FUNCTION_NAME + " 終了");
    }

}

/*
 * $Log: SNMPTrapAlarmEditBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
