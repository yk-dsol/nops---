package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.ntt_f.ops.common.bizcomponent.data.MonitorDataCreateCommon;
import jp.co.ntt_f.ops.common.bizcomponent.data.MonitorDataCreateReMdbMessageBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] ＲＥのＣＳＶファイルを削除するビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/10/06 CWK2-0063MA 対応。
 *            2006/12/15 CWK2-026S後 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中村 哲也
 * @author 2006/10/06 広瀬 直之 CWK2-0063MA
 * @author 2006/12/15 中村 哲也 CWK2-0026S後
 */
public final class MonitorDataCsvDeleteReBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitorDataCsvDeleteReBC.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelperです。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(MonitorDataCsvDeleteReBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ＲＥ・ＣＳＶファイル削除機能";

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
    public MonitorDataCsvDeleteReBC(BusinessComponentContext context) {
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

        MonitorDataCreateReMdbMessageBO req = (MonitorDataCreateReMdbMessageBO)
        context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        DataSakuseiBO dbo = req.getDataSakuseiBO();
        String userID = dbo.getDataYoukyuId();

        // ＣＳＶファイルを削除します
        MonitorDataCreateCommon common = new MonitorDataCreateCommon();

        String reCSVFileName = req.getReCSVFileName(); // ＲＥのＣＳＶファイルの名前
        String rekouseiCSVFileName = req.getRekouseiCSVFileName(); // ＲＥ構成のＣＳＶファイルの名前
        String ifuniCSVFileName = req.getIfuniCSVFileName(); // Ｉ／Ｉ／Ｆ変換ユニットのＣＳＶファイルの名前
        String kansiCSVFileName = req.getKansiCSVFileName(); // 監視設備のＣＳＶファイルの名前
        String tikiinfoCSVFileName = req.getTikiinfoCSVFileName(); // 地気のＣＳＶファイルの名前
        String keisokuinfoCSVFileName = req.getKeisokuinfoCSVFileName(); // 計測のＣＳＶファイルの名前
        String macroCSVFileName = req.getMacroCSVFileName(); // マクロ警報のＣＳＶファイルの名前
        String macrojyokenCSVFileName = req.getMacrojyokenCSVFileName(); // マクロ警報条件のＣＳＶファイルの名前
        String relayCSVFileName = req.getRelayCSVFileName(); // リレー制御のＣＳＶファイルの名前
        String serialCSVFileName = req.getSerialCSVFileName(); // シリアル制御のＣＳＶファイルの名前
        String kansikaisoCSVFileName = req.getKansikaisoCSVFileName(); // 監視設備階層のＣＳＶファイルの名前
        String sensorCSVFileName = req.getSensorCSVFileName(); // センサー情報のＣＳＶファイルの名前
        String kaniresyuyoCSVFileName = req.getKaniresyuyoCSVFileName(); // 簡易ＲＥ収容情報のＣＳＶファイルの名前
        String kbfloorCSVFileName = req.getKbfloorCSVFileName(); // ビル・フロア対応のＣＳＶファイルの名前
        String sotihCSVFileName = req.getSotihCSVFileName(); // 装置情報のＣＳＶファイルの名前
        String sotiuCSVFileName = req.getSotiuCSVFileName(); // 内訳本体情報のＣＳＶファイルの名前
        String sotikCSVFileName = req.getSotikCSVFileName(); // 構成品情報のＣＳＶファイルの名前
        String sotiengineCSVFileName = req.getSotiengineCSVFileName(); // 装置・エンジン情報のＣＳＶファイルの名前
        String hojikanriCSVFileName = req.getHojikanriCSVFileName(); // 耐用保持時間管理のＣＳＶファイルの名前
        String ksksetteiCSVFileName = req.getKsksetteiCSVFileName(); // 計測対象収容情報のＣＳＶファイルの名前
        String battinfoCSVFileName = req.getBatinfoCSVFileName(); // 蓄電池情報のＣＳＶファイルの名前
        String kansikoseiCSVFileName = req.getKansikoseiCSVFileName(); // 監視設備構成のＣＳＶファイルの名前
        // CWK2-0026S後 削除開始
		//// CWK2-0063MA 追加開始
		//// String comnVerCSVFileName = req.getComnVerCSVFileName(); // 共通バージョン情報のＣＳＶファイルの名前
		//// CWK2-0063MA 追加終了
        // CWK2-0026S後 削除開始

        // ＲＥ
        common.deleteCSV(userID, reCSVFileName);
        // ＲＥ構成
        common.deleteCSV(userID, rekouseiCSVFileName);
        // Ｉ／Ｉ／Ｆ変換ユニット
        common.deleteCSV(userID, ifuniCSVFileName);
        // 監視設備
        common.deleteCSV(userID, kansiCSVFileName);
        // 地気
        common.deleteCSV(userID, tikiinfoCSVFileName);
        // 計測
        common.deleteCSV(userID, keisokuinfoCSVFileName);
        // マクロ警報
        common.deleteCSV(userID, macroCSVFileName);
        // マクロ警報条件
        common.deleteCSV(userID, macrojyokenCSVFileName);
        // リレー制御
        common.deleteCSV(userID, relayCSVFileName);
        // シリアル制御
        common.deleteCSV(userID, serialCSVFileName);
        // 監視設備階層
        common.deleteCSV(userID, kansikaisoCSVFileName);
        // センサー情報
        common.deleteCSV(userID, sensorCSVFileName);
        // 簡易ＲＥ収容情報
        common.deleteCSV(userID, kaniresyuyoCSVFileName);
        // ビル・フロア対応
        common.deleteCSV(userID, kbfloorCSVFileName);
        // 装置情報
        common.deleteCSV(userID, sotihCSVFileName);
        // 内訳本体情報
        common.deleteCSV(userID, sotiuCSVFileName);
        // 構成品情報
        common.deleteCSV(userID, sotikCSVFileName);
        // 装置・エンジン情報
        common.deleteCSV(userID, sotiengineCSVFileName);
        // 耐用保持時間管理
        common.deleteCSV(userID, hojikanriCSVFileName);
        // 計測対象収容情報
        common.deleteCSV(userID, ksksetteiCSVFileName);
        // 蓄電池情報
        common.deleteCSV(userID, battinfoCSVFileName);
        // 監視設備構成情報
        common.deleteCSV(userID, kansikoseiCSVFileName);
        // CWK2-0026S後 削除開始
		//// CWK2-0063MA 追加開始
		//// 共通バージョン情報
		//// common.deleteCSV(userID, comnVerCSVFileName);
		//// CWK2-0063MA 追加終了
        // CWK2-0026S後 削除終了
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
 * $Log: MonitorDataCsvDeleteReBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */

