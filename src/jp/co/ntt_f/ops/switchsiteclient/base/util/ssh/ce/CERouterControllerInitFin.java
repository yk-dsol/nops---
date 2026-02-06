package jp.co.ntt_f.ops.switchsiteclient.base.util.ssh.ce;

import jp.co.nttcom.raspberry.services.control.ComwareAppInitFinException;
import jp.co.nttcom.raspberry.services.control.IRaspberryFinalizer;
import jp.co.nttcom.raspberry.services.control.IRaspberryInitializer;

import java.util.Hashtable;

/**
 * <p>[概 要] CERouterController の初期処理・終了処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2017/06/02 III-V1-5-1 新規。</p>
 * <p>Copyright(c) 2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 2017/06/02 土屋 裕児
 */
public class CERouterControllerInitFin implements IRaspberryInitializer, IRaspberryFinalizer {

    /**
     * 履歴情報格納変数です。.
     */
    private static final String rcsid = "$Id: CERouterControllerInitFin.java,v 1.2 2017/06/14 04:42:11 y-tuchiya Exp $";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     */
    public CERouterControllerInitFin() {
    }
    
    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     * @param args 初期処理に必要なパラメータを格納した Hashtable
     * @throws ComwareAppInitFinException 初期処理に失敗した場合
     */
    public void initialize(Hashtable args) throws ComwareAppInitFinException {
        CERouterController proxy = CERouterController.getInstance();
        proxy.initialize(args);
    }
    
    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] 何もしませんん。</p>
     * <p>[備 考] 特にありません。</p>.
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     * @param args 終了処理に必要なパラメータを格納した Hashtable
     * @throws ComwareAppInitFinException 終了処理に失敗した場合
     */
    public void terminate(Hashtable args) throws ComwareAppInitFinException {
        // 何もしません。
    }
}
