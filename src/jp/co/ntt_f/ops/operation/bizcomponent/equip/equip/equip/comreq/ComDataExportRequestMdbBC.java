package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.comreq;

import java.rmi.RemoteException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.mdb.equip.equip.equip.comreq.ComDataCreateMdbMessageBO;
import jp.co.ntt_f.ops.sophia.operation.rmi.equip.ISophiaComDataExportRMI;
import jp.co.ntt_f.ops.sophia.operation.rmi.equip.SophiaComDataExportRmiRequestBO;
import jp.co.ntt_f.ops.sophia.operation.rmi.equip.SophiaComDataExportRmiResponseBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 全国共通データ変更要求のＭＤＢビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 松田 哲郎
 */
public final class ComDataExportRequestMdbBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ComDataExportRequestMdbBC.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(ComDataExportRequestMdbBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "全国共通データ変更要求応答ＭＤＢ機能";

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
    public ComDataExportRequestMdbBC(BusinessComponentContext context) {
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
            MHH.debug("Start " + this.getClass().getName());

            MHH.debug("****** ComDataExportRequestMdbBC.doMain ******");
        }

        // 全国共通 messageBo
        ComDataCreateMdbMessageBO commdbMessageBO =
                    (ComDataCreateMdbMessageBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        // リモートオブジェクトの取得
        ISophiaComDataExportRMI comObj = (ISophiaComDataExportRMI)
                            getRemoteObject(ISophiaComDataExportRMI.SOPHIACOMDATAEXPORT_RMI);
        if (MHH.isDebug()) {
            MHH.debug("****** ComDataExportRequestMdbBC.doMain Step 2 ******");
        }
        // 依頼電文(BO)
        SophiaComDataExportRmiRequestBO comReqBo = new SophiaComDataExportRmiRequestBO();
        // 応答電文(BO)
        SophiaComDataExportRmiResponseBO comResBo = new SophiaComDataExportRmiResponseBO();

        if (MHH.isDebug()) {
            MHH.debug("ComDataCreateMdbMessageBO: " + commdbMessageBO.getListBil().toString() + "@@@@@");
        }

        comReqBo.setListBil(commdbMessageBO.getListBil());
        if (MHH.isDebug()) {
            MHH.debug("ComDataCreateMdbMessageBO: " + comReqBo.getListBil().toString() + "@@@@@");
        }
        comReqBo.setOpcSbtCd(commdbMessageBO.getOpcSbtCd());

        try {
            comResBo = (SophiaComDataExportRmiResponseBO)comObj.getData(comReqBo);

            // 処理結果
            String processResult = comResBo.getProcessResult();
            if (processResult.equals((ProcessResultConstants.ERROR))) {
                writeFatalLog(context);
                commdbMessageBO.setProcessResult(processResult);
            } else {
                commdbMessageBO.setSitenhisCSVFileName(comResBo.getSitenhisCSVFileName());          // ブロック支店履歴テーブル
                commdbMessageBO.setEigyohisCSVFileName(comResBo.getEigyohisCSVFileName());          // 県域支店履歴テーブル
                commdbMessageBO.setSchisCSVFileName(comResBo.getSchisCSVFileName());                // サービスセンタ履歴テーブル
                commdbMessageBO.setSisnkaiCSVFileName(comResBo.getSisnkaiCSVFileName());            // 資産管理会社履歴テーブル
                commdbMessageBO.setSisnjghbhisCSVFileName(comResBo.getSisnjghbhisCSVFileName());    // 資産管理事業本部履歴テーブル
                commdbMessageBO.setSisnjgbuhisCSVFileName(comResBo.getSisnjgbuhisCSVFileName());    // 資産管理事業部履歴テーブル
                commdbMessageBO.setSisnjgshhisCSVFileName(comResBo.getSisnjgshhisCSVFileName());    // 資産管理事業所履歴テーブル
                commdbMessageBO.setSeigyogrpCSVFileName(comResBo.getSeigyogrpCSVFileName());        // 制御設備グループテーブル
                commdbMessageBO.setSeigyokomokuCSVFileName(comResBo.getSeigyokomokuCSVFileName());  // 制御項目テーブル
                commdbMessageBO.setSikengrpCSVFileName(comResBo.getSikengrpCSVFileName());          // 試験設備グループ
                commdbMessageBO.setSikenkomokuCSVFileName(comResBo.getSikenkomokuCSVFileName());    // 試験項目
                commdbMessageBO.setSindangrpCSVFileName(comResBo.getSindangrpCSVFileName());        // 診断設備グループ
                commdbMessageBO.setSindankeisokuCSVFileName(comResBo.getSindankeisokuCSVFileName());// 診断計測
                commdbMessageBO.setSindannaiyoCSVFileName(comResBo.getSindannaiyoCSVFileName());    // 診断内容
                commdbMessageBO.setKyokyuCSVFileName(comResBo.getKyokyuCSVFileName());              // 供給先
                commdbMessageBO.setKeisokutaniCSVFileName(comResBo.getKeisokutaniCSVFileName());    // 計測単位
                commdbMessageBO.setKeisokunaiyoCSVFileName(comResBo.getKeisokunaiyoCSVFileName());  // 計測内容
                commdbMessageBO.setKeihosbtCSVFileName(comResBo.getKeihosbtCSVFileName());          // 警報種別
                commdbMessageBO.setKeihonaiyoCSVFileName(comResBo.getKeihonaiyoCSVFileName());      // 警報内容
                commdbMessageBO.setFloorCSVFileName(comResBo.getFloorCSVFileName());                // フロア名
                commdbMessageBO.setSotikbnCSVFileName(comResBo.getSotikbnCSVFileName());            // 装置区分
                commdbMessageBO.setSotignCSVFileName(comResBo.getSotignCSVFileName());              // 装置群名
                commdbMessageBO.setSotisbtCSVFileName(comResBo.getSotisbtCSVFileName());            // 装置種別群名
                commdbMessageBO.setSotibunruiCSVFileName(comResBo.getSotibunruiCSVFileName());      // 装置分類
                commdbMessageBO.setTaiobunruiCSVFileName(comResBo.getTaiobunruiCSVFileName());      // 対応分類
                commdbMessageBO.setTikitansisbtCSVFileName(comResBo.getTikitansisbtCSVFileName());  // 地気端子種別
                commdbMessageBO.setComnVerCSVFileName(comResBo.getComnVerCSVFileName());            // 共通データバージョン情報
                commdbMessageBO.setProcessResult(processResult);
            }

        } catch (RemoteException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (MHH.isDebug()) {
            MHH.debug(" ComDataExportRequestMdbBC.doMain stepOut ");

            MHH.debug("End   " + this.getClass().getName());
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

    /**
     * <p>[概 要] 異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    private void writeFatalLog(BusinessComponentContext context) {
        AbstractCsMessage req = (AbstractCsMessage)
                            context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(CONNECTION_TIMEOUT_ERROR);
        logHelper.writeLog();
    }
}

/*
 * $Log: ComDataExportRequestMdbBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
