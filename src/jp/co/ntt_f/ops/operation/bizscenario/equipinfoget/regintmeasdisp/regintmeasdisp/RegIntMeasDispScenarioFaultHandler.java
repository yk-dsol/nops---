package jp.co.ntt_f.ops.operation.bizscenario.equipinfoget.regintmeasdisp.regintmeasdisp;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.business.common.AbstractScenarioFaultHandler;
import jp.co.nttcom.raspberry.business.common.ComwareFaultHandlerException;
import jp.co.nttcom.raspberry.business.common.ScenarioContext;


/**
 * <p>[概 要] シナリオフォルトハンドラクラスです。</p>
 * <p>[詳 細] シナリオ全体に対するフォルトハンドラです。</p>
 * <p>[備 考] 自動生成されたソースです。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author NTTコムウェア RaspberryAutoCreate
 * @author NTTコムウェア
 */
public class RegIntMeasDispScenarioFaultHandler extends
    AbstractScenarioFaultHandler {

    /**
     * 履歴情報格納変数。
     */
    private static final String rcsid = "$Id: RegIntMeasDispScenarioFaultHandler.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(RegIntMeasDispScenarioFaultHandler.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "定間隔計測表示シナリオフォルトハンドラ";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public RegIntMeasDispScenarioFaultHandler() {

        super();
    }


    /**
     * <p>[概 要] handleFaultメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param scenarioContext シナリオコンテキスト
     * @param nestedException 例外
     * @throws ComwareFaultHandlerException フォルトハンドラがスローする例外
     */
    public void handleFault(ScenarioContext scenarioContext,
        Exception nestedException) throws ComwareFaultHandlerException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "開始");
        }

        setBizState("ERROR");

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "終了");
        }
    }
}

/*
 * $Log: RegIntMeasDispScenarioFaultHandler.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
