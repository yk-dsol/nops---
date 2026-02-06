
package jp.co.ntt_f.ops.snmp.bizcomponent.bline.monitoring.msgctrl.backupreinfocollect;

import java.util.ArrayList;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.PduTypeConstants;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.AbstractMonitorMediationBC;
import jp.co.ntt_f.ops.snmp.common.constants.BackupRECommenSendFlgConstants;
import jp.co.ntt_f.ops.snmp.common.constants.BackupREObjectValueConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 状態変化判定処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 兼子 英明
 */
public class StatChgJudgeProcBC extends AbstractMonitorMediationBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: StatChgJudgeProcBC.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "状態変化判定処理";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(StatChgJudgeProcBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    public StatChgJudgeProcBC(BusinessComponentContext context) {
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
     * <p>[概 要] 状態変化判定処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @throws BusinessComponentException 業務処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務処理を中途終了する場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        // 状態変化判定処理情報のBO作成
        StatChgJudgeProcBO statChgJudgeProcBO
        = (StatChgJudgeProcBO)context.get(StatChgJudgeProcBO.BINDING_KEY);

        // 共有メモリより発生中警報情報を取得
        CommonMemoryHolder comMem = CommonMemoryHolder.getInstance(context);
        // 共有メモリから状態を取得
        CommonMemoryInfo commeminfo  =
            comMem.get(statChgJudgeProcBO.getKannireId(), statChgJudgeProcBO.getOid());

        ArrayList statChgJudgeProcList = new ArrayList();

        // 発生中警報：該当データなし
        if (commeminfo == null) {
            // デバッグログを出力
            if (MHH.isDebug()) {
                MHH.debug("【新規：" + statChgJudgeProcBO.getOidvalue()
                        + "|" + statChgJudgeProcBO.getKannireId()
                        + "|" + statChgJudgeProcBO.getOid() + "】");
            }
            if (statChgJudgeProcBO.getOidvalue().equals(BackupREObjectValueConstants.GENERATING)) {
                // 発生／復旧
                statChgJudgeProcBO.setHaFuKbn(HeHuFlgConstants.GENERATING);
                // 発生日時
                statChgJudgeProcBO.setHatuDt(statChgJudgeProcBO.getOidDt());
            } else if (statChgJudgeProcBO.getOidvalue().equals(BackupREObjectValueConstants.RESTORATION)) {
                // 発生／復旧
                statChgJudgeProcBO.setHaFuKbn(HeHuFlgConstants.RESTORATION);
                // 発生日時
                statChgJudgeProcBO.setHatuDt(statChgJudgeProcBO.getOidDt());
            } else {
                statChgJudgeProcList.add(statChgJudgeProcBO);
                context.put(StatChgJudgeProcBO.BINDING_KEY, statChgJudgeProcList);
                return;
            }
            // 共有メモリ更新
            commeminfo = new CommonMemoryInfo();
            commeminfo.setKannireId(statChgJudgeProcBO.getKannireId());
            commeminfo.setOid(statChgJudgeProcBO.getOid());
            commeminfo.setHaFuKbn(statChgJudgeProcBO.getHaFuKbn());
            commeminfo.setGetdate(statChgJudgeProcBO.getOidDt());
            commeminfo.setSendflg(BackupRECommenSendFlgConstants.FLAG_ON);
            comMem.put(statChgJudgeProcBO.getKannireId(), statChgJudgeProcBO.getOid(), commeminfo);
            statChgJudgeProcList.add(statChgJudgeProcBO);
            context.put(StatChgJudgeProcBO.BINDING_KEY, statChgJudgeProcList);
            if (MHH.isDebug()) {
                MHH.debug("共有メモリ " + commeminfo.toString());
                MHH.debug("状態変化判定処理情報 " + statChgJudgeProcBO.toString());
            }
            return;

        // 発生中警報：「発生」  今回の警報：「発生」
        } else if (commeminfo.getHaFuKbn() == HeHuFlgConstants.GENERATING
                && statChgJudgeProcBO.getOidvalue().equals(BackupREObjectValueConstants.GENERATING)) {
            // デバッグログを出力
            if (MHH.isDebug()) {
                MHH.debug("【発生⇒発生:" + statChgJudgeProcBO.getKannireId()
                        + "|" + statChgJudgeProcBO.getOid() + "】");
            }
            if ((statChgJudgeProcBO.getPduType().equals(PduTypeConstants.TRAP))
                 || ((!statChgJudgeProcBO.getPduType().equals(PduTypeConstants.TRAP))
                      && commeminfo.getGetdate().compareTo(statChgJudgeProcBO.getOidDt()) < 0)) {
                // 共有メモリ更新
                commeminfo.setGetdate(statChgJudgeProcBO.getOidDt());
                commeminfo.setSendflg(BackupRECommenSendFlgConstants.FLAG_OFF);
                comMem.put(statChgJudgeProcBO.getKannireId(), statChgJudgeProcBO.getOid(), commeminfo);
            }
            statChgJudgeProcList.add(statChgJudgeProcBO);
            context.put(StatChgJudgeProcBO.BINDING_KEY, statChgJudgeProcList);
            if (MHH.isDebug()) {
                MHH.debug("共有メモリ " + commeminfo.toString());
                MHH.debug("状態変化判定処理情報 " + statChgJudgeProcBO.toString());
            }
            return;

        // 発生中警報：「復旧」  今回の警報：「復旧」
        } else if (commeminfo.getHaFuKbn() == HeHuFlgConstants.RESTORATION
                && statChgJudgeProcBO.getOidvalue().equals(BackupREObjectValueConstants.RESTORATION)) {
            // デバッグログを出力
            if (MHH.isDebug()) {
                MHH.debug("【復旧⇒復旧|" + statChgJudgeProcBO.getKannireId()
                        + "|" + statChgJudgeProcBO.getOid() + "】");
            }
            if ((statChgJudgeProcBO.getPduType().equals(PduTypeConstants.TRAP))
                 || ((!statChgJudgeProcBO.getPduType().equals(PduTypeConstants.TRAP))
                      && commeminfo.getGetdate().compareTo(statChgJudgeProcBO.getOidDt()) < 0)) {
                // 共有メモリ更新
                commeminfo.setGetdate(statChgJudgeProcBO.getOidDt());
                commeminfo.setSendflg(BackupRECommenSendFlgConstants.FLAG_OFF);
                comMem.put(statChgJudgeProcBO.getKannireId(), statChgJudgeProcBO.getOid(), commeminfo);
            }
            statChgJudgeProcList.add(statChgJudgeProcBO);
            context.put(StatChgJudgeProcBO.BINDING_KEY, statChgJudgeProcList);
            if (MHH.isDebug()) {
                MHH.debug("共有メモリ " + commeminfo.toString());
                MHH.debug("状態変化判定処理情報 " + statChgJudgeProcBO.toString());
            }
            return;

        // 発生中警報：「復旧」  今回の警報：「発生」
        } else if (commeminfo.getHaFuKbn() == HeHuFlgConstants.RESTORATION
                && statChgJudgeProcBO.getOidvalue().equals(BackupREObjectValueConstants.GENERATING)) {
            // デバッグログを出力
            if (MHH.isDebug()) {
                MHH.debug("【復旧⇒発生|" + statChgJudgeProcBO.getKannireId()
                        + "|" + statChgJudgeProcBO.getOid() + "】");
            }
            if ((statChgJudgeProcBO.getPduType().equals(PduTypeConstants.TRAP))
                 || ((!statChgJudgeProcBO.getPduType().equals(PduTypeConstants.TRAP))
                      && commeminfo.getGetdate().compareTo(statChgJudgeProcBO.getOidDt()) < 0)) {
                // 発生／復旧
                statChgJudgeProcBO.setHaFuKbn(HeHuFlgConstants.GENERATING);
                // 発生日時
                statChgJudgeProcBO.setHatuDt(statChgJudgeProcBO.getOidDt());
                statChgJudgeProcList.add(statChgJudgeProcBO);
                context.put(StatChgJudgeProcBO.BINDING_KEY, statChgJudgeProcList);
                // 共有メモリ更新
                commeminfo.setHaFuKbn(HeHuFlgConstants.GENERATING);
                commeminfo.setGetdate(statChgJudgeProcBO.getOidDt());
                commeminfo.setSendflg(BackupRECommenSendFlgConstants.FLAG_ON);
            } else {
                statChgJudgeProcList.add(statChgJudgeProcBO);
                context.put(StatChgJudgeProcBO.BINDING_KEY, statChgJudgeProcList);
                if (MHH.isDebug()) {
                    MHH.debug("共有メモリ " + commeminfo.toString());
                    MHH.debug("状態変化判定処理情報 " + statChgJudgeProcBO.toString());
                }
                return;
            }
            comMem.put(statChgJudgeProcBO.getKannireId(), statChgJudgeProcBO.getOid(), commeminfo);
            if (MHH.isDebug()) {
                MHH.debug("共有メモリ " + commeminfo.toString());
                MHH.debug("状態変化判定処理情報 " + statChgJudgeProcBO.toString());
            }
            return;

        // 発生中警報：「発生」  今回の警報：「復旧」
        } else if (commeminfo.getHaFuKbn() == HeHuFlgConstants.GENERATING
                && statChgJudgeProcBO.getOidvalue().equals(BackupREObjectValueConstants.RESTORATION)) {
            // デバッグログを出力
            if (MHH.isDebug()) {
                MHH.debug("【発生⇒復旧|" + statChgJudgeProcBO.getKannireId()
                        + "|" + statChgJudgeProcBO.getOid() + "】");
            }
            if ((statChgJudgeProcBO.getPduType().equals(PduTypeConstants.TRAP))
                 || ((!statChgJudgeProcBO.getPduType().equals(PduTypeConstants.TRAP))
                      && commeminfo.getGetdate().compareTo(statChgJudgeProcBO.getOidDt()) < 0)) {
                // 発生／復旧
                statChgJudgeProcBO.setHaFuKbn(HeHuFlgConstants.RESTORATION);
                // 発生日時
                statChgJudgeProcBO.setHatuDt(statChgJudgeProcBO.getOidDt());
                statChgJudgeProcList.add(statChgJudgeProcBO);
                context.put(StatChgJudgeProcBO.BINDING_KEY, statChgJudgeProcList);
                // 共有メモリ更新
                commeminfo.setHaFuKbn(HeHuFlgConstants.RESTORATION);
                commeminfo.setGetdate(statChgJudgeProcBO.getOidDt());
                commeminfo.setSendflg(BackupRECommenSendFlgConstants.FLAG_ON);
            } else {
                statChgJudgeProcList.add(statChgJudgeProcBO);
                context.put(StatChgJudgeProcBO.BINDING_KEY, statChgJudgeProcList);
                if (MHH.isDebug()) {
                    MHH.debug("共有メモリ " + commeminfo.toString());
                    MHH.debug("状態変化判定処理情報 " + statChgJudgeProcBO.toString());
                }
                return;
            }
            comMem.put(statChgJudgeProcBO.getKannireId(), statChgJudgeProcBO.getOid(), commeminfo);
            if (MHH.isDebug()) {
                MHH.debug("共有メモリ " + commeminfo.toString());
                MHH.debug("状態変化判定処理情報 " + statChgJudgeProcBO.toString());
            }
            return;

        // 条件に合致しない場合
        } else {
            // デバッグログを出力
            if (MHH.isDebug()) {
                MHH.debug("【不正：" + statChgJudgeProcBO.getOidvalue()
                        + "|" + statChgJudgeProcBO.getKannireId()
                        + "|" + statChgJudgeProcBO.getOid() + "】");
            }
            context.put(StatChgJudgeProcBO.BINDING_KEY, statChgJudgeProcList);
            if (MHH.isDebug()) {
                MHH.debug("共有メモリ " + commeminfo.toString());
                MHH.debug("状態変化判定処理情報 " + statChgJudgeProcBO.toString());
            }
        }

    }

}

/*
 * $Log: StatChgJudgeProcBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
