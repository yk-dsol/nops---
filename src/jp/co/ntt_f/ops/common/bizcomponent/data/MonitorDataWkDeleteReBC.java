package jp.co.ntt_f.ops.common.bizcomponent.data;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] ＲＥのＷＫのデータを削除するビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中村 哲也
 */
public final class MonitorDataWkDeleteReBC extends AbstractBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitorDataWkDeleteReBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelperです。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(MonitorDataWkDeleteReBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ＲＥ・ＷＫデータ削除処理";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージIDです。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * 接続の取得に失敗した場合に出力する異常ログのメッセージIDです。
     */
    private static final String CONNECTION_TIMEOUT_ERROR = "LZ00112";


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public MonitorDataWkDeleteReBC(BusinessComponentContext context) {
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

        // ワークテーブルを削除します
        MonitorDataCreateCommon common = new MonitorDataCreateCommon();

        // ＲＥ
        common.deleteWkTable(context, dbo, "TW_RE");
        // ＲＥ構成
        common.deleteWkTable(context, dbo, "TW_REKOUSEI");
        // Ｉ／Ｉ／Ｆ変換ユニット
        common.deleteWkTable(context, dbo, "TW_IFUNIT");
        // 監視設備
        common.deleteWkTable(context, dbo, "TW_KANSI_KS");
        // 地気
        common.deleteWkTable(context, dbo, "TW_TIKIINFO_KS");
        // 計測
        common.deleteWkTable(context, dbo, "TW_KEISOKUINFO");
        // マクロ警報
        common.deleteWkTable(context, dbo, "TW_MACRO");
        // マクロ警報条件
        common.deleteWkTable(context, dbo, "TW_MACROJYOKEN");
        // リレー制御
        common.deleteWkTable(context, dbo, "TW_RELAY_CTRL");
        // シリアル制御
        common.deleteWkTable(context, dbo, "TW_SERIAL_CTRL");
        // 監視設備階層
        common.deleteWkTable(context, dbo, "TW_KANSIKAISO");
        // センサー情報
        common.deleteWkTable(context, dbo, "TW_SENSOR");
        // 簡易ＲＥ収容情報
        common.deleteWkTable(context, dbo, "TW_KANIRESYUYO");
        // ビル・フロア対応
        common.deleteWkTable(context, dbo, "TW_KBFLOOR");
        // 装置情報
        common.deleteWkTable(context, dbo, "TW_SOTI_H_KS");
        // 内訳本体情報
        common.deleteWkTable(context, dbo, "TW_SOTI_U");
        // 構成品情報
        common.deleteWkTable(context, dbo, "TW_SOTI_K");
        // 装置・エンジン情報
        common.deleteWkTable(context, dbo, "TW_SOTI_ENGINE_KS");
        // 耐用保持時間管理
        common.deleteWkTable(context, dbo, "TW_HOJI_KANRI_KS");
        // 計測対象収容情報
        common.deleteWkTable(context, dbo, "TW_KSK_SETTEI_KS");
        // 蓄電池情報
        common.deleteWkTable(context, dbo, "TW_BATT_INFO_KS");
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
 * $Log: MonitorDataWkDeleteReBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

