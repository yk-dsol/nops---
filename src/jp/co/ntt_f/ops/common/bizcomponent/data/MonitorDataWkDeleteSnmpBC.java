package jp.co.ntt_f.ops.common.bizcomponent.data;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] SNMPのＷＫのデータを削除するビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 */
public final class MonitorDataWkDeleteSnmpBC extends AbstractBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitorDataWkDeleteSnmpBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(MonitorDataWkDeleteSnmpBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SNMPＷＫデータ削除処理";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public MonitorDataWkDeleteSnmpBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException  業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("＿▲" + FUNCTION_NAME + " 開始▲＿");
        }

        DataSakuseiBO dbo = (DataSakuseiBO)context.get(DataSakuseiBO.DATASAKUSEI_MESSAGE_KEY);

        // ワークテーブルとＣＳＶファイルを削除します
        MonitorDataCreateCommon common = new MonitorDataCreateCommon();

        // 監視設備
        common.deleteWkTable(context, dbo, "TW_KANSI_KS");

        // ＳＮＭＰ状態
        common.deleteWkTable(context, dbo, "TW_SNMP_JOTAI");

        // ＳＮＭＰ－ＭＩＢ管理
        common.deleteWkTable(context, dbo, "TW_SNMP_MNG");

        // 地気
        common.deleteWkTable(context, dbo, "TW_TIKIINFO_KS");

        // 計測
        common.deleteWkTable(context, dbo, "TW_KEISOKUINFO");

        // マクロ警報
        common.deleteWkTable(context, dbo, "TW_MACRO");

        // マクロ警報条件
        common.deleteWkTable(context, dbo, "TW_MACROJYOKEN");

        // ビル・フロア対応
        common.deleteWkTable(context, dbo, "TW_KBFLOOR");

        // 蓄電池情報
        common.deleteWkTable(context, dbo, "TW_BATT_INFO_KS");

        // 装置情報
        common.deleteWkTable(context, dbo, "TW_SOTI_H_KS");

        // 装置・エンジン情報
        common.deleteWkTable(context, dbo, "TW_SOTI_ENGINE_KS");

        // 耐用保持時間管理
        common.deleteWkTable(context, dbo, "TW_HOJI_KANRI_KS");

        // 計測対象収容管理
        common.deleteWkTable(context, dbo, "TW_KSK_SETTEI_KS");

        // 簡易RE収容情報
        common.deleteWkTable(context, dbo, "TW_KANIRESYUYO");

        // 監視設備構成情報
        common.deleteWkTable(context, dbo, "TW_KANSIKOSEI_KS");

        if (MHH.isDebug()) {
            MHH.debug("＿▼" + FUNCTION_NAME + " 終了▼＿");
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
 * $Log: MonitorDataWkDeleteSnmpBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

