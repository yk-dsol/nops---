package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.fixedgetinforeflect;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.mdb.equip.equip.equip.fixedgetinforeflect.GetDataReflectMdbMessageBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 定期取得データ反映処理呼出(営業所毎)ビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上野 克彦
 */
public final class GetDataReflectEigyoCdMdbBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GetDataReflectEigyoCdMdbBC.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(GetDataReflectEigyoCdMdbBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "定期取得データ反映(営業所毎)呼出処理";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public GetDataReflectEigyoCdMdbBC(BusinessComponentContext context) {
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

        GetDataReflectMdbMessageBO reqBo =
                    (GetDataReflectMdbMessageBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        if (MHH.isDebug()) {
            MHH.debug("◇データ作成スキーマ名◇dataSaNm = " + reqBo.getDataSaNm());
            MHH.debug("◇東西OPC識別CD◇opcSbtCd = " + reqBo.getOpcSbtCd());
            MHH.debug("◇データ作成要求者ID◇userId = " + reqBo.getUserId());
        }

        int eigyoCd = ((EEigyoBO)context.get(EEigyoBO.PARAM_KEY)).getEigyoCd();

        // 県域支店CDの引渡
        reqBo.setEigyoCd(eigyoCd);

        try {
            // 差分更新
            IBusinessComponent rbc = new GetDataReflectMdbBC(context);
            rbc.action();

            if (reqBo.getProcessResult().equals(ProcessResultConstants.NORMAL)) {

                // 非同期処理データロード
                IBusinessComponent ibc = new GetDataImportBC(context);
                ibc.action();

                if (reqBo.getProcessResult().equals(ProcessResultConstants.NORMAL)) {

                    // 差分比較更新
                    IBusinessComponent mbc = new GetDataMergeBC(context);
                    mbc.action();

                    if (reqBo.getProcessResult().equals(ProcessResultConstants.NORMAL)) {

                        // データ作成完了通知
                        IBusinessComponent nbc = new GetDataNoticeBC(context);
                        nbc.action();
                    }
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("◇処理結果(差分更新機能)◇ステータス = " + reqBo.getProcessResult());
                }
            }
        } finally {

            // 定期取得ESテーブル削除
            IBusinessComponent desbc = new GetDataDeleteEsBC(context);
            desbc.action();

            // 定期取得CSVファイル・WKテーブル削除
            IBusinessComponent dbc = new GetDataDeleteCsvWkBC(context);
            dbc.action();

            if (MHH.isDebug()) {
                MHH.debug("＿▼" + FUNCTION_NAME + " 終了▼＿");
            }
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
 * $Log: GetDataReflectEigyoCdMdbBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
