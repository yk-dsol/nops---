package jp.co.ntt_f.ops.base.services.eis.outbound;

import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.services.control.ComwareAppInitFinException;
import jp.co.nttcom.raspberry.services.control.IRaspberryFinalizer;
import jp.co.nttcom.raspberry.services.control.IRaspberryInitializer;

/**
 * <p>[概 要] Eis発呼の初期処理、および終了処理を定義します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上田 友彦
 */
public final class OutBoundEisApplicationInitFin
    implements IRaspberryInitializer, IRaspberryFinalizer
{

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OutBoundEisApplicationInitFin.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログ出力用の MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(OutBoundEisApplicationInitFin.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public OutBoundEisApplicationInitFin() {
    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 設定ファイルから取得した、パラメータを、
     *            Eis発呼の初期処理終了処理管理に初期処理を依頼します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param args 初期処理に必要なパラメータを格納した Hashtable
     * @throws ComwareAppInitFinException 初期処理に失敗した場合
     */
    public void initialize(Hashtable args) throws ComwareAppInitFinException {

        Map newArgs = new HashMap(args);
        try {
            // パラメータマップの内容を検証する
            OutBoundEisApplicationParameters params = OutBoundEisApplicationParametersValidator.validateInit(newArgs);

            OutBoundEisApplicationManager manager = OutBoundEisApplicationManager.getInstance();
            manager.initialize(params);
        } catch (OutBoundManagerException e) {
            throw new ComwareAppInitFinException(e, e.getMessage());
        }

    }

    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] 設定ファイルから取得した、パラメータを、
     *            Eis発呼の初期処理終了処理管理に終了処理を依頼します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param args 終了処理に必要なパラメータを格納した Hashtable
     * @throws ComwareAppInitFinException 終了処理に失敗した場合
     */
    public void terminate(Hashtable args) throws ComwareAppInitFinException {

        Map newArgs = new HashMap(args);
        try {
            // パラメータマップの内容を検証する
            OutBoundEisApplicationParameters params = OutBoundEisApplicationParametersValidator.validateTerm(newArgs);

            OutBoundEisApplicationManager manager = OutBoundEisApplicationManager.getInstance();
            manager.terminate(params);
        } catch (OutBoundManagerException e) {
            throw new ComwareAppInitFinException(e, e.getMessage());
        }

    }
}

/*
 * $Log: OutBoundEisApplicationInitFin.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
