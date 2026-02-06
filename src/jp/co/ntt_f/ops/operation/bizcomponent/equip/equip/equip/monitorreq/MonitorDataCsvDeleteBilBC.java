package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.ntt_f.ops.common.bizcomponent.data.MonitorDataCreateBilMdbMessageBO;
import jp.co.ntt_f.ops.common.bizcomponent.data.MonitorDataCreateCommon;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] ビルのＣＳＶファイルを削除するビジネスコンポーネントです。</p>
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
public final class MonitorDataCsvDeleteBilBC extends AbstractOperationBusinessComponent {
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitorDataCsvDeleteBilBC.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(MonitorDataCsvDeleteBilBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ビル・ＣＳＶファイル削除機能";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public MonitorDataCsvDeleteBilBC(BusinessComponentContext context) {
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

        MonitorDataCreateBilMdbMessageBO req = (MonitorDataCreateBilMdbMessageBO) context
                        .get(ICsMessage.REQUEST_MESSAGE_KEY);
        DataSakuseiBO dbo = req.getDataSakuseiBO();

        String userID = dbo.getDataYoukyuId();

        // ＣＳＶファイルを削除します
        MonitorDataCreateCommon common = new MonitorDataCreateCommon();

        String kikiCSVFileName = req.getKikiCSVFileName();          // 機器設置ビル管理テーブルのＣＳＶファイルの名前
        String kanCSVFileName = req.getKanCSVFileName();            // 簡易ＲＥテーブルのＣＳＶファイルの名前
        String kaniresCSVFileName = req.getKaniresCSVFileName();    // 簡易ＲＥ収容情報テーブルのＣＳＶファイルの名前
        String shareCSVFileName = req.getShareCSVFileName();        // 停電／エンジン共有ビルテーブルのＣＳＶファイルの名前
        String kbfloorCSVFileName = req.getKbfloorCSVFileName();    // ビル・フロア対応テーブルのＣＳＶファイルの名前
        String sotihCSVFileName = req.getSotihCSVFileName();        // 装置情報テーブルのＣＳＶファイルの名前
        String sotiuCSVFileName = req.getSotiuCSVFileName();        // 内訳本体情報テーブルのＣＳＶファイルの名前
        String sotikCSVFileName = req.getSotikCSVFileName();        // 構成品情報テーブルのＣＳＶファイルの名前
        // CWK2-0026S後 削除開始
		//// CWK2-0063MA 追加開始
		////String comnVerCSVFileName = req.getComnVerCSVFileName();    // 共通バージョン情報テーブルのＣＳＶファイルの名前
		//// CWK2-0063MA 追加終了
        // CWK2-0026S後 削除終了

        // 機器設置ビル管理
        common.deleteCSV(userID, kikiCSVFileName);

        // 簡易ＲＥ
        common.deleteCSV(userID, kanCSVFileName);

        // 易ＲＥ収容情報
        common.deleteCSV(userID, kaniresCSVFileName);

        // 停電／エンジン共有ビル
        common.deleteCSV(userID, shareCSVFileName);

        // ビル・フロア対応
        common.deleteCSV(userID, kbfloorCSVFileName);

        // 装置情報
        common.deleteCSV(userID, sotihCSVFileName);

        // 内訳本体情報
        common.deleteCSV(userID, sotiuCSVFileName);

        // 構成品情報
        common.deleteCSV(userID, sotikCSVFileName);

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
 * $Log: MonitorDataCsvDeleteBilBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
