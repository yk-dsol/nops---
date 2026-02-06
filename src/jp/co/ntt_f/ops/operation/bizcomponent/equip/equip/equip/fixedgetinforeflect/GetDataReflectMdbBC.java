package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.fixedgetinforeflect;

import java.rmi.RemoteException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.common.EquipLogUtil;
import jp.co.ntt_f.ops.operation.mdb.equip.equip.equip.fixedgetinforeflect.GetDataReflectMdbMessageBO;
import jp.co.ntt_f.ops.sophia.operation.rmi.equip.ISophiaExportFixedReflectRMI;
import jp.co.ntt_f.ops.sophia.operation.rmi.equip.SophiaExportFixedReflectRmiRequestBO;
import jp.co.ntt_f.ops.sophia.operation.rmi.equip.SophiaExportFixedReflectRmiResponseBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 定期取得データ反映処理CSV(SOPHIA)出力要求ビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上野 克彦
 */
public final class GetDataReflectMdbBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GetDataReflectMdbBC.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(GetDataReflectMdbBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "差分更新機能";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public GetDataReflectMdbBC(BusinessComponentContext context) {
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

        // 非同期処理データ変更要求メッセージ
        GetDataReflectMdbMessageBO reqBo =
                    (GetDataReflectMdbMessageBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        // リモートオブジェクトの取得
        ISophiaExportFixedReflectRMI rmiObj = (ISophiaExportFixedReflectRMI)
                            getRemoteObject(ISophiaExportFixedReflectRMI.SOPHIAEXPORTFIXEDREFLECT_RMI);

        try {

            int eigyoCd = reqBo.getEigyoCd();
            String userId = reqBo.getUserId();

            if (MHH.isDebug()) {
                MHH.debug("◇県域支店CD◇eigyoCd = " + eigyoCd);
            }

            // 依頼電文(BO)
            SophiaExportFixedReflectRmiRequestBO fixReqBo = new SophiaExportFixedReflectRmiRequestBO();
            // 応答電文(BO)
            SophiaExportFixedReflectRmiResponseBO fixResBo = new SophiaExportFixedReflectRmiResponseBO();

            fixReqBo.setDataSaNm(reqBo.getDataSaNm());              // データ作成スキーマ名
            fixReqBo.setOpcSbtCd(reqBo.getOpcSbtCd());              // 東西OPS識別CD
            fixReqBo.setUserId(reqBo.getUserId());                  // データ作成要求者ID
            fixReqBo.setEigyoCd(eigyoCd);                           // 県域支店CD
            DistrbGroupJudgeBO distrbBo = (DistrbGroupJudgeBO) context.get(DistrbGroupJudgeBO.PARAM_KEY);
            fixReqBo.setKinouCd(distrbBo.getKinouCd());             // 機能CD

            if (MHH.isDebug()) {
                MHH.debug("◇依頼電文◇" + fixReqBo.toString());
            }

            fixResBo = (SophiaExportFixedReflectRmiResponseBO)rmiObj.getData(fixReqBo);

            // 処理結果
            String processResult = fixResBo.getProcessResult();
            if (MHH.isDebug()) {
                MHH.debug("◇処理結果(RMI)◇ステータス = " + processResult);
            }

            // リモート側でエラーの場合
            if (processResult.equals((ProcessResultConstants.ERROR))) {
                EquipLogUtil.writeConnTimeoutFatalLog(FUNCTION_NAME, userId);
                reqBo.setProcessResult(processResult);
            } else {
                reqBo.setProcessResult(processResult);
                reqBo.setSotiCSVFileName(fixResBo.getSotiCSVFileName());
                reqBo.setKansiCSVFileName(fixResBo.getKansiCSVFileName());
                reqBo.setTikiCSVFileName(fixResBo.getTikiCSVFileName());
                reqBo.setKanCSVFileName(fixResBo.getKanCSVFileName());
                reqBo.setSotiengCSVFileName(fixResBo.getSotiengCSVFileName());
                reqBo.setSotihCSVFileName(fixResBo.getSotihCSVFileName());
                reqBo.setHojiCSVFileName(fixResBo.getHojiCSVFileName());
                reqBo.setKskCSVFileName(fixResBo.getKskCSVFileName());
                reqBo.setBattCSVFileName(fixResBo.getBattCSVFileName());
                reqBo.setTokuteiCSVFileName(fixResBo.getTokuteiCSVFileName());
                reqBo.setSguyoteiCSVFileName(fixResBo.getSguyoteiCSVFileName());
                reqBo.setGyksotiCSVFileName(fixResBo.getGyksotiCSVFileName());
                reqBo.setSysTime(fixResBo.getSysTime());
            }

            if (MHH.isDebug()) {
                MHH.debug("＿▼" + FUNCTION_NAME + " 終了▼＿");
            }

        } catch (RemoteException e) {
            throw new BusinessComponentException(e.getMessage(), e);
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
 * $Log: GetDataReflectMdbBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
