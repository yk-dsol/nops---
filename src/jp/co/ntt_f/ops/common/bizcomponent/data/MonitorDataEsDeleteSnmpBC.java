package jp.co.ntt_f.ops.common.bizcomponent.data;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] SNMPの差分のデータを削除するビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 */
public final class MonitorDataEsDeleteSnmpBC extends AbstractBusinessComponent {
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitorDataEsDeleteSnmpBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(MonitorDataEsDeleteSnmpBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SNMP差分データ削除処理";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * 接続の取得に失敗した場合に出力する異常ログのメッセージ ID です。
     */
    private static final String CONNECTION_TIMEOUT_ERROR = "LZ00112";


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public MonitorDataEsDeleteSnmpBC(BusinessComponentContext context) {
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

        DataSakuseiBO dbo = null;
        dbo = (DataSakuseiBO)context.get(DataSakuseiBO.DATASAKUSEI_MESSAGE_KEY);

        // ワークテーブルとＣＳＶファイルを削除します
        MonitorDataCreateCommon common = new MonitorDataCreateCommon();

        // 監視設備
        common.deleteEsTable(context, dbo, "ES_SOTI");

        // ＳＮＭＰ装置・通信サーバ管理
        common.deleteEsTable(context, dbo, "ES_SNMP_MED");

        // ＳＮＭＰ装置運転状態
        common.deleteEsTable(context, dbo, "ES_SNMP_OPE");

        // 地気
        common.deleteEsTable(context, dbo, "ES_CHIKI");

        // 計測
        common.deleteEsTable(context, dbo, "ES_KEISOKU");

        // マクロ警報
        common.deleteEsTable(context, dbo, "ES_MACRO_KEIHO");

        // マクロ警報条件
        common.deleteEsTable(context, dbo, "ES_MACRO_KEIHJ");

        // 簡易ＲＥ収容情報
        common.deleteEsTable(context, dbo, "ES_KANNI_SYUU");

        // ビル・フロア対応
        common.deleteEsTable(context, dbo, "ES_BLFLOOR_TAIO");

        // 設備運転状態
        common.deleteEsTable(context, dbo, "ES_UNTEN_TM_KS");

        // 蓄電池名称
        common.deleteEsTable(context, dbo, "ES_BATT_NM_KS");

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
 * $Log: MonitorDataEsDeleteSnmpBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

