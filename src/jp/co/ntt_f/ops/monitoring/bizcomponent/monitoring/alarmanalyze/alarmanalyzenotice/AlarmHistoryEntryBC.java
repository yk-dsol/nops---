package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.alarmanalyzenotice;

import java.sql.SQLException;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.TushinCFlgConstants;
import jp.co.ntt_f.ops.message.eis.node.items.KeihoSistCd;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.ntt_f.ops.monitoring.common.constants.MonitoringMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.message.common.AbstractEditAlarmInfoGroup;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 警報履歴登録更新処理クラスです。</p>
 * <p>[詳 細] 警報履歴テーブルへの登録更新処理を行います。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>[履 歴] 2005/12/27 CWK2-0408 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 大介
 */
final class AlarmHistoryEntryBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmHistoryEntryBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "警報履歴登録処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(AlarmHistoryEntryBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public AlarmHistoryEntryBC(BusinessComponentContext context) {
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

        long wkHAKeihoId;

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "開始");
        }

        // 警報情報を受取ります。
        AbstractEditAlarmInfoGroup recvAlarmInfoBO
            = (AbstractEditAlarmInfoGroup)context.get(MonitoringMsgKeyConstants.EDIT_ALARM_GROUP_KEY);

        // コネクションの取得を行います。
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // 警報履歴の登録処理と更新処理を生成します。
        AlarmHistoryEntryDAO alarmHistoryInsertDAO = new AlarmHistoryEntryDAO(null);
        AlarmHistoryRestUpdDAO alarmHistoryRestUpdDAO = new AlarmHistoryRestUpdDAO(null);
        // 警報履歴・配信対象区分更新処理を生成します。
        AlarmHistoryMikakuFlgUpdDAO alarmHistoryMikakuFlgUpdDAO = new AlarmHistoryMikakuFlgUpdDAO(null);
        // 通信異常管理検索処理を生成します。
        TushinMngSelectDAO tushinMngSelectDAO = new TushinMngSelectDAO(null);

        // 警報履歴更新用ビジネスオブジェクトを生成します。
        AlarmHistoryRestUpdBO alarmHistoryRestUpdBO = new AlarmHistoryRestUpdBO();

        try {
            // 警報識別詳細ＣＤを取得します。
            KeihoSistCd keihoSist = recvAlarmInfoBO.getAlarmInfoGroup().getKeihoSistCd();
            if (keihoSist.isReCommTrbl() || keihoSist.isSluCommTrbl()
                || keihoSist.isMluCommTrbl() || keihoSist.isFuCommTrbl()
                || keihoSist.isEquipCommTrbll() || keihoSist.isSnmpCommTrbl()) {
            // 警報識別詳細ＣＤがＭＵＲＥ通信異常を除く通信異常の場合に処理を行います。

                if (recvAlarmInfoBO.getHanteiHeHuFlg() == HeHuFlgConstants.GENERATING) {
                // 発生警報の場合の処理です。

                    // 発生中警報ＩＤを格納用変数に退避させます。
                    wkHAKeihoId = recvAlarmInfoBO.getHAKeihoId();
                    // 発生中警報ＩＤにＮＵＬＬ値を設定します。
                    recvAlarmInfoBO.setHAKeihoId(NullValueConstants.LONG_NULL);

                    if (recvAlarmInfoBO.getTushincFlg() == TushinCFlgConstants.MASK) {
                    // 発生警報でかつ、通信異常マスク中フラグがマスク中の場合の処理です。

                        // 警報履歴・配信対象区分更新処理です。
                        MHH.debug("AlarmHistoryMikakuFlgUpdDAO 起動：");
                        alarmHistoryMikakuFlgUpdDAO.update(conn, recvAlarmInfoBO, true);

                        // 登録処理です。
                        MHH.debug("AlarmHistoryInsertDAO 起動：");
                        alarmHistoryInsertDAO.insert(conn, recvAlarmInfoBO);

                    } else if (recvAlarmInfoBO.getTushincFlg() == TushinCFlgConstants.NORMAL) {
                    // 発生警報でかつ、通信異常マスク中フラグが通常の場合の処理です。

                        // 登録処理です。
                        MHH.debug("AlarmHistoryInsertDAO 起動：");
                        alarmHistoryInsertDAO.insert(conn, recvAlarmInfoBO);
                    }

                    // 退避させていた発生中警報を元に戻します。
                    recvAlarmInfoBO.setHAKeihoId(wkHAKeihoId);
                } else if (recvAlarmInfoBO.getHanteiHeHuFlg() == HeHuFlgConstants.RESTORATION) {
                // 復旧警報の場合の処理です。

                    if (recvAlarmInfoBO.getTushincFlg() == TushinCFlgConstants.MASK) {
                    // 復旧警報でかつ、通信異常マスク中フラグがマスク中の場合の処理です。

                        /*
                         * 警報履歴Ｅの登録を行います。
                         */
                        // 発生中警報ＩＤを格納用変数に退避させます。
                        wkHAKeihoId = recvAlarmInfoBO.getHAKeihoId();
                        // 発生中警報ＩＤにＮＵＬＬ値を設定します。
                        recvAlarmInfoBO.setHAKeihoId(NullValueConstants.LONG_NULL);
                        MHH.debug("AlarmHistoryInsertDAO 起動：");
                        alarmHistoryInsertDAO.insert(conn, recvAlarmInfoBO);
                        // 退避させていた発生中警報を元に戻します。
                        recvAlarmInfoBO.setHAKeihoId(wkHAKeihoId);

                        /*
                         * 警報履歴Ｅの復旧警報ＩＤ更新処理を行います。
                         */
                        // 通信異常管理より発生警報ＩＤと復旧警報ＩＤを取得します。
                        TushinMngSelectBO tushinMngSelectBO = new TushinMngSelectBO();
                        tushinMngSelectBO.setKeihoId(recvAlarmInfoBO.getHAKeihoId());

                        MHH.debug("TimeThrhldAlarmTimerSelectDAO 起動：");
                        List tushinMngSelectLst = (List)tushinMngSelectDAO.select(conn, tushinMngSelectBO);

                        if (tushinMngSelectLst.size()  <= 0) {
                            // 通信異常管理テーブルに対象データが存在しない場合、処理を終了します。
                            throw new EscapeBusinessComponentException();
                        }

                        TushinMngSelectBO rowTushinMngSelect = (TushinMngSelectBO)tushinMngSelectLst.get(0);

                        // 更新条件に警報履歴の警報ＩＤ ＝ 通信異常管理の発生警報ＩＤとします。
                        alarmHistoryRestUpdBO.setKeihoId(rowTushinMngSelect.getGenKeihoId());
                        // 更新項目として警報履歴の復旧警報ＩＤに通信異常管理の復旧警報ＩＤを設定します。
                        alarmHistoryRestUpdBO.setRecvKeihoId(rowTushinMngSelect.getRestKeihoId());
                        // 更新項目として警報履歴のレコード更新者に電文のレコード更新者を設定します。
                        alarmHistoryRestUpdBO.setRecUpdateId(recvAlarmInfoBO.getRecUpdateId());
                        // 警報履歴の更新を行います。
                        MHH.debug("AlarmHistoryInsertDAO 起動：");
                        alarmHistoryRestUpdDAO.update(conn, alarmHistoryRestUpdBO);
                    }
                }

            } else {
            // 上記以外の警報の場合の処理です。

                if (recvAlarmInfoBO.getHanteiHeHuFlg() == HeHuFlgConstants.GENERATING) {
                // 発生警報の場合の処理です。

                    /*
                     * 警報履歴Ｅの登録を行います。
                     */
                    MHH.debug("AlarmHistoryInsertDAO 起動：");
                    alarmHistoryInsertDAO.insert(conn, recvAlarmInfoBO);
                } else if (recvAlarmInfoBO.getHanteiHeHuFlg() == HeHuFlgConstants.RESTORATION) {
                // 復旧警報の場合の処理です。

                    /*
                     * 警報履歴Ｅの登録を行います。
                     */
                    MHH.debug("AlarmHistoryInsertDAO 起動：");
                    alarmHistoryInsertDAO.insert(conn, recvAlarmInfoBO);

                    /*
                     * 警報履歴Ｅの復旧警報ＩＤ更新処理を行います。
                     */
                    // 更新条件に警報履歴の警報ＩＤ ＝ 電文の発生警報ＩＤとします。
                    alarmHistoryRestUpdBO.setKeihoId(recvAlarmInfoBO.getHAKeihoId());
                    // 更新項目として警報履歴の復旧警報ＩＤに電文の警報ＩＤを設定します。
                    alarmHistoryRestUpdBO.setRecvKeihoId(recvAlarmInfoBO.getKeihoId());
                    // 更新項目として警報履歴のレコード更新者に電文のレコード更新者を設定します。
                    alarmHistoryRestUpdBO.setRecUpdateId(recvAlarmInfoBO.getRecUpdateId());

                    MHH.debug("AlarmHistoryInsertDAO 起動：");
                    alarmHistoryRestUpdDAO.update(conn, alarmHistoryRestUpdBO);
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
 * $Log: AlarmHistoryEntryBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
