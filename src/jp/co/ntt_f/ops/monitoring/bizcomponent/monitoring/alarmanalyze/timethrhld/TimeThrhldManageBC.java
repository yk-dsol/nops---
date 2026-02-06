package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.timethrhld;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.eis.node.group.GroundAlarmInfoBO;
import jp.co.ntt_f.ops.message.eis.node.items.KeihouSbtCd;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.ntt_f.ops.monitoring.common.constants.MonitoringMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.message.group.EditGroundAlarmInfoBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 時間しきい値管理処理クラスです。</p>
 * <p>[詳 細] 警報分析登録機能から時間しきい値地気電文を受信し、
 *            監視タイマ管理機能へ時間しきい値タイマの設定・タイマ管理テーブルの更新と、
 *            受信電文を編集して警報分析登録機能へ送信する。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 大介
 */
public final class TimeThrhldManageBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "&Id&";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "時間しきい値管理処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(TimeThrhldManageBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public TimeThrhldManageBC(BusinessComponentContext context) {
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

        // 警報情報（地気）電文の取得します。
        EditGroundAlarmInfoBO editGroundAlarmInfoBO
            = (EditGroundAlarmInfoBO)context.get(MonitoringMsgKeyConstants.EDIT_ALARM_GROUP_KEY);
        if (MHH.isDebug()) {
            MHH.debug("|" + FUNCTION_NAME + "|受信電文 >>>" + editGroundAlarmInfoBO.toString());
        }

        // 警報情報より警報種別ＣＤを取得します。
        KeihouSbtCd keihouSbtCd = editGroundAlarmInfoBO.getAlarmInfoGroup().getKeihouSbtCd();

        // 警報種別ＣＤにより処理を分岐します。
        if (keihouSbtCd.isSMJ() || keihouSbtCd.isMJ()
             || keihouSbtCd.isMN() || keihouSbtCd.isST() || keihouSbtCd.isUS() || keihouSbtCd.isPowerfail()) {
            // 警報種別ＣＤが'SMJ','MJ','MN','ST','US'の場合は発生・復旧チェックを実行します。
            GenRestConfirmBC confirmBC = new GenRestConfirmBC(context);
            confirmBC.action();
        } else {
            // 発生中警報ＩＤと判定後発生・復旧フラグを未設定で設定します。
            String[] messageValue = new String[]{
                    "時間しきい値"
                  , "警報種別ＣＤ = " + keihouSbtCd.getValue()
                  , "地気"
                  , "地気ＩＤ = " + ((GroundAlarmInfoBO)editGroundAlarmInfoBO.getAlarmInfoGroup()).getChikiId()};
            writeWarningLog("LZ00109", messageValue);

            editGroundAlarmInfoBO.setHAKeihoId(NullValueConstants.LONG_NULL);
            editGroundAlarmInfoBO.setHanteiHeHuFlg(NullValueConstants.INT_NULL);
        }
        if (MHH.isDebug()) {
            MHH.debug("|" + FUNCTION_NAME + "|編集後電文| >>> "
                      + "判定後発生・復旧フラグ = [" + editGroundAlarmInfoBO.getHanteiHeHuFlg() + "],"
                      + "発生中警報ＩＤ = [" + editGroundAlarmInfoBO.getHAKeihoId() + "]");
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
 * $Log: TimeThrhldManageBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
