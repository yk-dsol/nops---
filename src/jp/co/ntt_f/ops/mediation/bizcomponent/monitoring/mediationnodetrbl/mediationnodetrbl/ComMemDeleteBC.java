package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.mediationnodetrbl.mediationnodetrbl;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.AbstractMonitorMediationBC;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 共有メモリ削除処理クラスです。</p>
 * <p>[詳 細] 新たに収容された通信サーバに対し、
 *            ＳＮＭＰ、簡易ＲＥの警報情報を保持する共有メモリを削除します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伴 宏瑛
 */
public final class ComMemDeleteBC extends AbstractMonitorMediationBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ComMemDeleteBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "共有メモリ削除処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(ComMemDeleteBC.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ComMemDeleteBC() {
        super();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public ComMemDeleteBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newContext 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext newContext)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "開始");
            MHH.debug("激甚状態:" + newContext.get(GEKIJIN_FLG_KEY));
        }

        // 激甚状態による処理の実行可否チェック
        int intGekijinFlg = ((Integer)newContext.get(GEKIJIN_FLG_KEY)).intValue();
        switch (intGekijinFlg) {
            case GekijinFlgConstants.USUALLY_OPERATION: // 0
            case GekijinFlgConstants.SEVERE_OPERATION:  // 1
            case GekijinFlgConstants.CHANGE_RECEIPT:    // 2
            case GekijinFlgConstants.RETURN_DELIVERY:   // 4
                break;
            default:
                if (MHH.isDebug()) {
                    MHH.debug("激甚切り替え中のため処理を行いませんでした。(" + intGekijinFlg + ")");
                }
                return;
        }

        // ＳＮＭＰの共有メモリを削除
        jp.co.ntt_f.ops.snmp.bizcomponent.mline.monitoring.msgctrl.snmpinfocollect.CommonMemoryHolder snmpComMem;
        snmpComMem = jp.co.ntt_f.ops.snmp.bizcomponent.mline.monitoring.msgctrl.snmpinfocollect.
                CommonMemoryHolder.getInstance(newContext);
        snmpComMem.clearMemory();

        // 簡易ＲＥの共有メモリを削除
        jp.co.ntt_f.ops.snmp.bizcomponent.bline.monitoring.msgctrl.backupreinfocollect.CommonMemoryHolder bkreComMem;
        bkreComMem = jp.co.ntt_f.ops.snmp.bizcomponent.bline.monitoring.msgctrl.backupreinfocollect.
                CommonMemoryHolder.getInstance(newContext);
        bkreComMem.clearMemory();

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
 * $Log: ComMemDeleteBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
