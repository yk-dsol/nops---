package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.fixedgetinforeflect;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.comreq.ComDataExportRequestMdbBC;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.comreq.ComDataImportBC;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.comreq.ComDataMergeBC;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.comreq.ComDataWkCsvDeleteBC;
// CWK2-0063MA 追加開始
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.comreq.ComExclusCheckBC;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.comreq.ComExclusCheckBO;
// CWK2-0063MA 追加終了
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.comreq.VersionDataImportBC;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.comreq.VersionDataMergeBC;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.comreq.VersionExportRequestBC;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 全国共通データ変更要求処理のＭＤＢビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/10/19 CWK2-0063MA 対応。
 *            2006/12/15 CWK2-0026S後 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 * @author 2006/10/19 広瀬 直之 CWK2-0063MA
 * @author 2006/12/14 中村 哲也 CWK2-0026S後
 */
public final class ComDataCreateMdbBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ComDataCreateMdbBC.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(ComDataCreateMdbBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "全国共通データ変更要求応答機能";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public ComDataCreateMdbBC(BusinessComponentContext context) {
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
            MHH.debug("＿▲(定期取得前処理用)" + FUNCTION_NAME + " 開始▲＿");
        }

        AbstractCsMessage req =
                    (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        // CWK2-0026S後 追加開始
        ComExclusCheckBO chkBO = new ComExclusCheckBO();
        chkBO.setUserId(req.getUserId());
        chkBO.setExclusSbt(ComExclusCheckBO.EXCLUS_NOWAIT);
        context.put(ComExclusCheckBO.PARAM_KEY, chkBO);
        // CWK2-0026S後 追加終了

        // CWK2-0063MA 追加開始
        // 排他制御
        IBusinessComponent comExclusCheckBC = new ComExclusCheckBC(context);
        comExclusCheckBC.action();
        ComExclusCheckBO comExclusCheckBO = (ComExclusCheckBO) context.get(ComExclusCheckBO.PARAM_KEY);
        if (!comExclusCheckBO.getContinueFlg()) {
            if (MHH.isDebug()) {
                MHH.debug("▼(定期取得前処理用)" + FUNCTION_NAME + " 終了▼(排他制御⇒未処理)");
            }
            return;
        }
        // CWK2-0063MA 追加終了

        try {
            // バージョン情報の検索
            IBusinessComponent bbc = new VersionExportRequestBC(context);
            bbc.action();

            if (req.getProcessResult().equals(ProcessResultConstants.NORMAL)) {

                // 共通バージョンデータのロード
                IBusinessComponent verDIbc = new VersionDataImportBC(context);
                verDIbc.action();

                // バージョン比較
                IBusinessComponent verDMbc = new VersionDataMergeBC(context);
                verDMbc.action();

                // 全国共通データの抽出
                IBusinessComponent comdermBc = new ComDataExportRequestMdbBC(context);
                comdermBc.action();

                if (req.getProcessResult().equals(ProcessResultConstants.NORMAL)) {

                    // 全国共通データのロード
                    IBusinessComponent comDIbc = new ComDataImportBC(context);
                    comDIbc.action();

                    // 差分比較
                    IBusinessComponent comDMbc = new ComDataMergeBC(context);
                    comDMbc.action();
                }
            }

            if (MHH.isDebug()) {
                MHH.debug("＿▼(定期取得前処理用)" + FUNCTION_NAME + " 終了▼＿");
            }

        } finally {
            // WKデータ・CSVファイル削除
            IBusinessComponent wcbc = new ComDataWkCsvDeleteBC(context);
            wcbc.action();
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
 * $Log: ComDataCreateMdbBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
