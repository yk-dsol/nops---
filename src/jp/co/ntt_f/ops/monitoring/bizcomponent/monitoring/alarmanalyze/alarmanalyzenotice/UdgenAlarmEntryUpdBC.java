package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.alarmanalyzenotice;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.TushinCFlgConstants;
import jp.co.ntt_f.ops.message.eis.node.items.KeihoSistCd;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.ntt_f.ops.monitoring.common.constants.MonitoringMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.message.common.AbstractEditAlarmInfoGroup;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 発生中警報登録更新処理クラスです。</p>
 * <p>[詳 細] 発生中警報テーブルへの登録更新処理を行います。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 大介
 */
final class UdgenAlarmEntryUpdBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: UdgenAlarmEntryUpdBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "発生中警報登録更新処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(UdgenAlarmEntryUpdBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public UdgenAlarmEntryUpdBC(BusinessComponentContext context) {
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
        AbstractEditAlarmInfoGroup recvAlarmInfoBO
            = (AbstractEditAlarmInfoGroup)context.get(MonitoringMsgKeyConstants.EDIT_ALARM_GROUP_KEY);
        // コネクションの取得を行います。
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // 発生中警報の登録処理と更新処理を生成します。
        UdgenAlarmEntryDAO udgenAlarmInsertDAO = new UdgenAlarmEntryDAO(null);
        UdgenAlarmDeleteDAO udgenAlarmDeleteDAO = new UdgenAlarmDeleteDAO(null);
        // 発生中警報・通信異常マスク中フラグ更新処理を生成します。
        UdgenAlarmTushincFlgUpdDAO udgenAlarmTushincFlgUpdDAO = new UdgenAlarmTushincFlgUpdDAO(null);

        try {

            // 警報識別詳細ＣＤを取得します。
            KeihoSistCd keihoSist = recvAlarmInfoBO.getAlarmInfoGroup().getKeihoSistCd();
            if (keihoSist.isReCommTrbl() || keihoSist.isSluCommTrbl()
                || keihoSist.isMluCommTrbl() || keihoSist.isFuCommTrbl()
                || keihoSist.isEquipCommTrbll() || keihoSist.isSnmpCommTrbl()) {
            // 警報識別詳細ＣＤがＭＵＲＥ通信異常と基板異常を除く通信異常の場合に処理を行います。

                if (recvAlarmInfoBO.getHanteiHeHuFlg() == HeHuFlgConstants.GENERATING
                    && recvAlarmInfoBO.getTushincFlg() == TushinCFlgConstants.NORMAL) {
                // 発生警報でかつ、通信異常マスク中フラグが通常の場合の処理です。

                    // 発生中警報登録処理です。
                    MHH.debug("UdgenAlarmInsertDAO 起動：");
                    udgenAlarmInsertDAO.insert(conn, recvAlarmInfoBO);
                } else if (recvAlarmInfoBO.getHanteiHeHuFlg() == HeHuFlgConstants.RESTORATION) {
                // 復旧警報の場合の処理です。

                    if (recvAlarmInfoBO.getTushincFlg() == TushinCFlgConstants.MASK) {
                    // 復旧警報でかつ、通信異常マスク中フラグがマスク中の場合の処理です。

                        // 発生中警報・通信異常マスク中フラグ更新処理です。
                        MHH.debug("udgenAlarmTushincFlgUpdDAO 起動：");
                        udgenAlarmTushincFlgUpdDAO.update(conn, recvAlarmInfoBO);
                    }
                }
            } else {
            // 上記以外の警報の場合の処理です。

                if (recvAlarmInfoBO.getHanteiHeHuFlg() == HeHuFlgConstants.GENERATING) {
                // 発生警報の場合の処理です。

                    // 発生中警報登録処理です。
                    MHH.debug("UdgenAlarmInsertDAO 起動：");
                    udgenAlarmInsertDAO.insert(conn, recvAlarmInfoBO);
                } else if (recvAlarmInfoBO.getHanteiHeHuFlg() == HeHuFlgConstants.RESTORATION) {
                // 復旧警報の場合の処理です。

                    // 発生中警報削除処理です。
                    MHH.debug("UdgenAlarmDeleteDAO 起動：");
                    udgenAlarmDeleteDAO.delete(conn, recvAlarmInfoBO);
                }
            }
        } catch (SQLException e) {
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
}

/*
 * $Log: UdgenAlarmEntryUpdBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
