package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.synchroctrl.synchroctrl;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.message.eis.node.MsgAlarmInfoBO;
import jp.co.ntt_f.ops.message.eis.node.common.AbstractAlarmInfoGroup;
import jp.co.ntt_f.ops.message.eis.node.group.AlarmInfoList;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 監視処理同期制御処理クラスです。</p>
 * <p>[詳 細] 警報の処理において、同期制御を行います。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伴 宏瑛
 */
public final class SynchroCtrlBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SynchroCtrlBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "監視処理同期制御処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SynchroCtrlBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public SynchroCtrlBC(BusinessComponentContext context) {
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

        // コネクションの取得
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // 警報情報電文の取得
        MsgAlarmInfoBO msgAlarmInfoBO
            = (MsgAlarmInfoBO)context.get(IEisMessage.RECEIVED_MESSAGE_KEY);

        if (MHH.isDebug()) {
            MHH.debug("監視処理同期制御処理が受信した電文: " + msgAlarmInfoBO);
        }

        AlarmInfoList alarmInfoList = msgAlarmInfoBO.getAlarmInfoList();

        // リストの初期サイズ
        int initSize = alarmInfoList.size();
        // 削除リスト
        List delList = new ArrayList();
        // 削除インデックス
        int delIndex = 0;

        for (int index = 0; index < initSize; index++) {

            AbstractAlarmInfoGroup infoGroup = (AbstractAlarmInfoGroup)alarmInfoList.get(index);
            // 情報転送装置ＩＤを判定電文に格納します。
            RegulationStateJudgeBO judgeBo = new RegulationStateJudgeBO();
            judgeBo.setXferId(infoGroup.getXferId().getValue());
            context.put(RegulationStateJudgeBO.PARAM_KEY, judgeBo);

            if (MHH.isDebug()) {
                MHH.debug("◆■◆■◆電文種別 = " + infoGroup.getMsgKind());
            }
            // 警報情報電文より電文種別を取得します。
            if (isPluralRE(infoGroup)) {
                // 複数ＲＥ
                if (MHH.isDebug()) {
                    MHH.debug("●複数ＲＥ対象");
                }

                // 業務規制状態を判定します。
                RegulationStateJudgeBC judgeBc = new RegulationStateJudgeBC(context);
                judgeBc.action();

                // チェック結果が「電文破棄対象」
                if (((RegulationStateJudgeBO)
                        context.get(RegulationStateJudgeBO.PARAM_KEY)).isAnnulment()) {

                    if (MHH.isDebug()) {
                        MHH.debug("●電文破棄対象");
                    }

                    // 警報情報電文の該当する警報情報を削除します。
                    delList.add(delIndex, new Integer(index));
                    delIndex++;

                    continue;

                }

                if (MHH.isDebug()) {
                    MHH.debug("●電文破棄対象外");
                }

            } else if (isSinguralRE(infoGroup)) {
                // 単数ＲＥ
                if (MHH.isDebug()) {
                    MHH.debug("●単数ＲＥ対象");
                }

                // 業務規制状態を判定します。
                RegulationStateJudgeBC judgeBc = new RegulationStateJudgeBC(context);
                judgeBc.action();

                // チェック結果が「電文破棄対象」
                if (((RegulationStateJudgeBO)
                        context.get(RegulationStateJudgeBO.PARAM_KEY)).isAnnulment()) {

                    if (MHH.isDebug()) {
                        MHH.debug("●電文破棄対象");
                    }

                    // 処理を抜けます。
                    return;

                }

                if (MHH.isDebug()) {
                    MHH.debug("●電文破棄対象外");
                }

            } else {
                if (MHH.isDebug()) {
                    MHH.debug("□判定対象外");
                }

                continue;
            }
        }

        // リストより破棄対象電文を削除します。
        for (int i = delList.size() - 1; i >= 0; i--) {
            int del = ((Integer)delList.get(i)).intValue();
            if (MHH.isDebug()) {
                MHH.debug("□□削除警報 = " + alarmInfoList.get(del));
            }
            alarmInfoList.remove(del);
        }

        // 警報情報電文の全警報情報の内、複数のＲＥを対象とする全ての警報情報で指定
        // されたＲＥが全て「電文破棄対象」の場合、処理を終了します。
        if (delList.size() == initSize) {
            throw new EscapeBusinessComponentException();
        }

        SynchroCtrlLockGetBO synchroCtrlLockGetBO = new SynchroCtrlLockGetBO();
        SynchroCtrlLockGetDAO synchroCtrlLockGetDAO = new SynchroCtrlLockGetDAO(null);
        SynchroCtrlBillLockGetDAO synchroCtrlBillLockGetDAO = new SynchroCtrlBillLockGetDAO(null);

        // 【ロックパフォーマンス測定用】
        String strThisThreadName = null;
        long lngCurrTime = 0;
        if (MHH.isDebug()) {
            strThisThreadName = Thread.currentThread().getName();
            lngCurrTime = System.currentTimeMillis();
            MHH.debug("▲SynchroCtrl開始-1[" + strThisThreadName + "]");
        }

        AbstractAlarmInfoGroup group = (AbstractAlarmInfoGroup)msgAlarmInfoBO.getAlarmInfoList().get(0);
        synchroCtrlLockGetBO.setBillId(group.getBillId().getValue());
        try {
            synchroCtrlLockGetDAO.select(conn, synchroCtrlLockGetBO);
            synchroCtrlBillLockGetDAO.select(conn, synchroCtrlLockGetBO);
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        // 【ロックパフォーマンス測定用】
        if (MHH.isDebug()) {
            MHH.debug("▲SynchroCtrl終了-1[" + strThisThreadName + "] "
                    + (System.currentTimeMillis() - lngCurrTime) + "mSec");
        }

        // 受信した警報情報電文に対して編集を行っている場合、コンテキストの情報を
        // 更新します。
        if (delList.size() != 0) {
            context.put(MsgAlarmInfoBO.RECEIVED_MESSAGE_KEY, msgAlarmInfoBO);
        }

    }

    /**
     * <p>[概 要] 複数ＲＥの判定を行います。</p>
     * <p>[詳 細] 警報情報電文より複数ＲＥ対象か否かを判定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param  infoGroup 電文項目
     * @return 判定結果
     */
    private boolean isPluralRE(final AbstractAlarmInfoGroup infoGroup) {
        boolean check = false;
        if (infoGroup.getMsgKind().isREComm()) {
            // ＲＥ通信異常電文
            check = true;
            if (MHH.isDebug()) {
                MHH.debug("□ＲＥ通信異常電文");
            }
        } else if (infoGroup.getMsgKind().isUnitComm()) {
            // ＵＮＩＴ通信異常電文
            if (infoGroup.getKeihodtSbt().isInit()) {
                // 初期情報
                check = true;
                if (MHH.isDebug()) {
                    MHH.debug("□ＵＮＩＴ通信異常電文(初期)");
                }
            }
        } else if (infoGroup.getMsgKind().isRegulation()) {
            // 業務規制電文
            check = true;
            if (MHH.isDebug()) {
                MHH.debug("□業務規制電文");
            }
        }
        return check;
    }

    /**
     * <p>[概 要] 単数ＲＥの判定を行います。</p>
     * <p>[詳 細] 警報情報電文より単数ＲＥ対象か否かを判定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param  infoGroup 電文項目
     * @return 判定結果
     */
    private boolean isSinguralRE(final AbstractAlarmInfoGroup infoGroup) {
        boolean check = false;
        if (infoGroup.getMsgKind().isGroundInit()) {
            // 地気初期電文
            check = true;
            if (MHH.isDebug()) {
                MHH.debug("□地気初期電文");
            }

        } else if (infoGroup.getMsgKind().isGroundChg()) {
            // 地気変化電文
            check = true;
            if (MHH.isDebug()) {
                MHH.debug("□地気変化電文");
            }

        } else if (infoGroup.getMsgKind().isMeasInit()) {
            // 計測しきい値逸脱初期電文
            check = true;
            if (MHH.isDebug()) {
                MHH.debug("□計測しきい値逸脱初期電文");
            }

        } else if (infoGroup.getMsgKind().isMeasChg()) {
            // 計測しきい値逸脱変化電文
            check = true;
            if (MHH.isDebug()) {
                MHH.debug("□計測しきい値逸脱変化電文");
            }

        } else if (infoGroup.getMsgKind().isUnitComm()) {
            // ＵＮＩＴ通信異常電文
            if (infoGroup.getKeihodtSbt().isChg()) {
                check = true;
                if (MHH.isDebug()) {
                    MHH.debug("□ＵＮＩＴ通信異常電文(変化)");
                }

            }
        }

        return check;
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
 * $Log: SynchroCtrlBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
