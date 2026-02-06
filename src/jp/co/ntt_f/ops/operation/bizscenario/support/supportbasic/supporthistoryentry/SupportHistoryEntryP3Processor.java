package jp.co.ntt_f.ops.operation.bizscenario.support.supportbasic.supporthistoryentry;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.business.common.AbstractProcessor;
import jp.co.nttcom.raspberry.business.common.ComwareScenarioNodeException;
import jp.co.nttcom.raspberry.business.common.ScenarioContext;


/**
 * <p>[概 要] プロセッサクラスです。</p>
 * <p>[詳 細] 業務処理を実施します。</p>
 * <p>[備 考] 自動生成されたソースです。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author NTTコムウェア RaspberryAutoCreate
 * @author NTTコムウェア
 */
public class SupportHistoryEntryP3Processor extends AbstractProcessor {

    /**
     * 履歴情報格納変数。
     */
    private static final String rcsid = "$Id: SupportHistoryEntryP3Processor.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 実行機能名を格納です。
     */
    private static final String FUNCTION_NAME = "対応履歴登録プロセッサ";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SupportHistoryEntryP3Processor.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SupportHistoryEntryP3Processor() {
        super();
    }


    /**
     * <p>[概 要] processメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param scenarioContext シナリオコンテキスト
     * @throws ComwareScenarioNodeException シナリオノードがスローする例外
     */
    public void process(ScenarioContext scenarioContext)
    throws ComwareScenarioNodeException {
        if (MHH.isDebug()) {
            MHH.debug("Start " + this.getClass().getName());
        }
        if (MHH.isDebug()) {
            MHH.debug("End   " + this.getClass().getName());
        }
    }
}


/*
 * $Log: SupportHistoryEntryP3Processor.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
