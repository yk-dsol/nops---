package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.ntt_f.ops.common.bizcomponent.data.MonitorDataCreateCommon;
import jp.co.ntt_f.ops.common.bizcomponent.data.MonitorDataCreateSnmpMdbMessageBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] ＳＮＭＰのＣＳＶファイルを削除するビジネスコンポーネントです。</p>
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
public final class MonitorDataCsvDeleteSnmpBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitorDataCsvDeleteSnmpBC.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(MonitorDataCsvDeleteSnmpBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ＳＮＭＰ・ＣＳＶファイル削除機能";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public MonitorDataCsvDeleteSnmpBC(BusinessComponentContext context) {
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

        MonitorDataCreateSnmpMdbMessageBO req = (MonitorDataCreateSnmpMdbMessageBO) context
                        .get(ICsMessage.REQUEST_MESSAGE_KEY);

        DataSakuseiBO dbo = req.getDataSakuseiBO();
        String userID = dbo.getDataYoukyuId(); // 作成要求者ＩＤ

        // ワークテーブルとＣＳＶファイルを削除します
        MonitorDataCreateCommon common = new MonitorDataCreateCommon();

        String kansiCSVFileName = req.getKansiCSVFileName(); // 監視設備テーブルのＣＳＶファイルの名前
        String snmpJotaiCSVFileName = req.getSnmpJotaiCSVFileName(); // ＳＮＭＰ状態テーブルのＣＳＶファイルの名前
        String snmpMngCSVFileName = req.getSnmpMngCSVFileName(); // ＳＮＭＰ－ＭＩＢ管理テーブルのＣＳＶファイルの名前
        String tikiinfoCSVFileName = req.getTikiinfoCSVFileName(); // 地気テーブルのＣＳＶファイルの名前
        String keisokuinfoCSVFileName = req.getKeisokuinfoCSVFileName(); // 計測テーブルのＣＳＶファイルの名前
        String macroCSVFileName = req.getMacroCSVFileName(); // マクロ警報テーブルのＣＳＶファイルの名前
        String macrojyokenCSVFileName = req.getMacrojyokenCSVFileName(); // マクロ警報条件テーブルのＣＳＶファイルの名前
        String kbfloorCSVFileName = req.getKbfloorCSVFileName(); // ビル・フロア対応テーブルのＣＳＶファイルの名前
        String battInfoCSVFileName = req.getBattInfoCSVFileName(); // 蓄電池情報テーブルのＣＳＶファイルの名前
        String sotiHCSVFileName = req.getSotiHCSVFileName(); // 装置情報テーブルのＣＳＶファイルの名前
        String sotiEngineCSVFileName = req.getSotiEngineCSVFileName(); // 装置・エンジン情報テーブルのＣＳＶファイルの名前
        String hojiKanriCSVFileName = req.getHojiKanriCSVFileName(); // 耐用保持時間管理テーブルのＣＳＶファイルの名前
        String kskSetteiCSVFileName = req.getKskSetteiCSVFileName(); // 計測対象収容管理テーブルのＣＳＶファイルの名前
        String kaniresyuyoCSVFileName = req.getKaniresyuyoCSVFileName(); // 簡易RE収容情報テーブルのＣＳＶファイルの名前
        String kansikoseiCSVFileName = req.getKansikoseiCSVFileName(); // 監視設備構成のＣＳＶファイルの名前
        // CWK2-0026S後 削除開始
        //// CWK2-0063MA 追加開始
        //// String comnVerCSVFileName = req.getComnVerCSVFileName(); // 共通バージョン情報のＣＳＶファイルの名前
        //// CWK2-0063MA 追加終了
        // CWK2-0026S後 削除終了

        // 監視設備
        common.deleteCSV(userID, kansiCSVFileName);

        // ＳＮＭＰ状態
        common.deleteCSV(userID, snmpJotaiCSVFileName);

        // ＳＮＭＰ－ＭＩＢ管理
        common.deleteCSV(userID, snmpMngCSVFileName);

        // 地気
        common.deleteCSV(userID, tikiinfoCSVFileName);

        // 計測
        common.deleteCSV(userID, keisokuinfoCSVFileName);

        // マクロ警報
        common.deleteCSV(userID, macroCSVFileName);

        // マクロ警報条件
        common.deleteCSV(userID, macrojyokenCSVFileName);

        // ビル・フロア対応
        common.deleteCSV(userID, kbfloorCSVFileName);

        // 蓄電池情報
        common.deleteCSV(userID, battInfoCSVFileName);

        // 装置情報
        common.deleteCSV(userID, sotiHCSVFileName);

        // 装置・エンジン情報
        common.deleteCSV(userID, sotiEngineCSVFileName);

        // 耐用保持時間管理
        common.deleteCSV(userID, hojiKanriCSVFileName);

        // 計測対象収容管理
        common.deleteCSV(userID, kskSetteiCSVFileName);

        // 簡易RE収容情報
        common.deleteCSV(userID, kaniresyuyoCSVFileName);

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
 * $Log: MonitorDataCsvDeleteSnmpBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */

