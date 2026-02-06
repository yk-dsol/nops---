package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.initialloadingrequest;

import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
// III-V1-5-1 追加行
import jp.co.ntt_f.ops.base.message.eis.items.common.OpcSbtCd;
import jp.co.ntt_f.ops.base.message.eis.items.node.TermId;
import jp.co.ntt_f.ops.base.message.eis.items.node.UserKbnCd;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingCommunicationBC;
//III-V1-5-1 追加行
import jp.co.ntt_f.ops.publishing.common.services.station.AlarmPublisherManager;
import jp.co.ntt_f.ops.message.eis.node.InitialLoadingEisBO;

/**
 * <p>[概 要] 初期ロード要求機能のコンポーネントクラスです。</p>
 * <p>[詳 細] 初期ロード配信するサーバを検索し、対象サーバにマルチキャストします。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1</p>
 * <p>[履 歴] 2017/06/12 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.5 $</p>
 * @author 笹本 雅也
 * @author 2017/06/12 田頭 翼 III-V1-5-1 変更
 * @see AbstractPublishingCommunicationBC
 */
public final class InitialLoadingRequestBC extends AbstractPublishingCommunicationBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InitialLoadingRequestBC.java,v 1.5 2017/07/10 08:16:44 t.tagashira Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(InitialLoadingRequestBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "初期ロード要求処理";

    /**
     * 初期ロード要求する端末の端末管理ＩＤのキー名です。
     */
    public static final String LOAD_REQ_TERM_ID = "LOAD_REQ_TERM_ID";

    /**
     * 初期ロード要求する端末のユーザ区分ＣＤのキー名です。
     */
    public static final String LOAD_REQ_USERKBN_CD = "LOAD_REQ_USERKBN_CD";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public InitialLoadingRequestBC() {
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public InitialLoadingRequestBC(BusinessComponentContext componentContext) {
        super(componentContext);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param  context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(getFunctionName() + "開始");
        }

        //電文設定
        InitialLoadingEisBO message = new InitialLoadingEisBO();
        UserKbnCd userkbnCd = ((UserKbnCd)context.get(LOAD_REQ_USERKBN_CD));
        TermId termId = (TermId)context.get(LOAD_REQ_TERM_ID);

        // III-V1-5-1 修正開始
        Integer opcSbtCd = (Integer)context.get(OPC_SBT_CD_KEY);
        if(opcSbtCd == null) {
            // 端末配信機能格納クラスから東西OPC識別コードを取得
            AlarmPublisherManager publishManager = AlarmPublisherManager.getInstance();
            opcSbtCd = new Integer (publishManager.getOpcSbtCd(termId.toString()));
        }
        if (userkbnCd.getValue() == UserDivCdConstants.REGULATION_TERMINAL_USER) {
            termId = new TermId("");
        }
        message.setOpcSbtCd(new OpcSbtCd(opcSbtCd.intValue()));
        // III-V1-5-1 追加終了

        // 端末管理ＩＤが設定されていない場合は、空文字を設定する
        if (termId == null) {
            termId = new TermId("");
        }

        if (MHH.isDebug()) {
            MHH.debug("初期ロード要求端末：termId = " + termId + ", userkbnCd = " + userkbnCd);
        }

        message.setLoadTermId(termId);
        message.setLoadUserKbnCd(userkbnCd);
        createPublishingEisMessage(message);

        //ブロードキャスト電文送信
        try {
            eisBroadcast(context, message);
        } catch (EscapeBusinessComponentException e) {
            // ブロードキャストに失敗しても処理を続行する
        }

        if (MHH.isDebug()) {
            MHH.debug(getFunctionName() + "終了");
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
 * $Log: InitialLoadingRequestBC.java,v $
 * Revision 1.5  2017/07/10 08:16:44  t.tagashira
 * 東西OPC識別コードの設定処理修正
 *
 */
