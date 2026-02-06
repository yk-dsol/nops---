package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.alarmanalyzeentry;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.ntt_f.ops.monitoring.common.constants.MonitoringMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.message.EditMsgAlarmInfoBO;
import jp.co.ntt_f.ops.monitoring.common.message.common.AbstractEditAlarmInfoGroup;
import jp.co.ntt_f.ops.monitoring.common.message.group.EditAlarmInfoList;
import jp.co.ntt_f.ops.monitoring.common.message.group.EditGroundAlarmInfoBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] Ｔｒａｐ警報チェック処理クラスです。</p>
 * <p>[詳 細] Ｔｒａｐ警報の要否をチェックします。
 *            必要な場合は、Ｔｒａｐ警報の発生・復旧のペアを作成します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伴 宏瑛
 */
public final class TrapAlarmCheckBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TrapAlarmCheckBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "Ｔｒａｐ警報チェック処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(TrapAlarmCheckBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public TrapAlarmCheckBC(BusinessComponentContext context) {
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

        // 編集用警報情報電文の取得
        EditMsgAlarmInfoBO editMsgAlarmInfoBO
            = (EditMsgAlarmInfoBO)context.get(MonitoringMsgKeyConstants.EDIT_ALARM_MSG_KEY);

        // 警報一覧を取得
        EditAlarmInfoList editAlarmInfoList = editMsgAlarmInfoBO.getEditAlarmInfoList();

        // 先頭の警報を取得
        AbstractEditAlarmInfoGroup leadEditAlarm = editAlarmInfoList.get(0);

        // 警報一覧の先頭がＴｒａｐ警報でなければ当処理を終了する。
        if (!leadEditAlarm.getAlarmInfoGroup().getMsgKind().isSnmpTrap()) {
            return;
        }

        // Ｔｒａｐ警報以外の警報の有無フラグ
        boolean blnAlarmExists = false;

        // 警報数を取得
        int intEditAlarmCount = editAlarmInfoList.size();

        // 以下、警報数分だけ繰り返す
        for (int i = 1; i < intEditAlarmCount; i++) {

            // 編集用警報情報を取得
            AbstractEditAlarmInfoGroup editAlarmInfoGroup = editAlarmInfoList.get(i);

            // 判定後発生・復旧フラグが発生または復旧の場合
            if (editAlarmInfoGroup.getHanteiHeHuFlg() == HeHuFlgConstants.GENERATING
                    || editAlarmInfoGroup.getHanteiHeHuFlg() == HeHuFlgConstants.RESTORATION) {

                // Ｔｒａｐ警報以外の警報ありに設定
                blnAlarmExists = true;

                break;
            }

        }

        // Ｔｒａｐ警報以外の警報がある場合
        if (blnAlarmExists) {

            // Ｔｒａｐ警報の判定後発生・復旧フラグをなしに設定
            leadEditAlarm.setHanteiHeHuFlg(NullValueConstants.INT_NULL);

        } else {

            // Ｔｒａｐ警報の発生警報情報から復旧警報情報を作成
            EditGroundAlarmInfoBO editGroundAlarmInfoBO = new EditGroundAlarmInfoBO();
            editGroundAlarmInfoBO.setAlarmInfoGroup(leadEditAlarm.getAlarmInfoGroup());

            // Ｔｒａｐ警報の発生警報情報の判定後発生・復旧フラグを発生に設定
            leadEditAlarm.setHanteiHeHuFlg(HeHuFlgConstants.GENERATING);

            // Ｔｒａｐ警報の復旧警報情報の判定後発生・復旧フラグを復旧に設定
            editGroundAlarmInfoBO.setHanteiHeHuFlg(HeHuFlgConstants.RESTORATION);

            // Ｔｒａｐ警報の発生警報情報より復旧警報情報のフラグを設定
            editGroundAlarmInfoBO.setTourokuMdt(leadEditAlarm.getTourokuMdt());
            editGroundAlarmInfoBO.setBkeiFlg(leadEditAlarm.getBkeiFlg());
            editGroundAlarmInfoBO.setTushincFlg(leadEditAlarm.getTushincFlg());
            editGroundAlarmInfoBO.setTaiocyuFlg(leadEditAlarm.getTaiocyuFlg());
            editGroundAlarmInfoBO.setMikakuFlg(leadEditAlarm.getMikakuFlg());
            editGroundAlarmInfoBO.setRecUpdateId(leadEditAlarm.getRecUpdateId());

            // 作成した復旧警報情報を発生警報情報の次に追加
            editAlarmInfoList.add(1, editGroundAlarmInfoBO);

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
 * $Log: TrapAlarmCheckBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
