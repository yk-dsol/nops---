package jp.co.ntt_f.ops.switchsiteclient.base.util.db;

import java.util.Hashtable;

import jp.co.nttcom.raspberry.services.control.ComwareAppInitFinException;
import jp.co.nttcom.raspberry.services.control.IRaspberryFinalizer;
import jp.co.nttcom.raspberry.services.control.IRaspberryInitializer;

/**
 * <p>[概 要] Oracle12cDataSourceController の初期処理・終了処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2017/05/11 III-V1-5-1 新規</p>
 * <p>Copyright(c) 2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1 $</p>
 * @author 2017/05/11 土屋 裕児 初版
 */
public final class SwitchSiteDataSourceControllerInitFin
    implements IRaspberryInitializer, IRaspberryFinalizer
{

    /**
     * 履歴情報格納変数です。.
     */
    private static final String rcsid = "$Id: SwitchSiteDataSourceControllerInitFin.java,v 1.1 2017/06/14 04:42:10 y-tuchiya Exp $";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/05/11 III-V1-5-1 新規</p>
     */
    public SwitchSiteDataSourceControllerInitFin() {
    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>.
     * <p>[履 歴] 2017/05/11 III-V1-5-1 新規</p>
     * @param args 初期処理に必要なパラメータを格納した Hashtable
     * @throws ComwareAppInitFinException 初期処理に失敗した場合
     */
    public void initialize(Hashtable args) throws ComwareAppInitFinException {
        SwitchSiteDataSourceController dsc = SwitchSiteDataSourceController.getInstance();
        dsc.initialize(args);
    }

    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>.
     * <p>[履 歴] 2017/05/11 III-V1-5-1 新規</p>
     * @param args 終了処理に必要なパラメータを格納した Hashtable
     * @throws ComwareAppInitFinException 終了処理に失敗した場合
     */
    public void terminate(Hashtable args) throws ComwareAppInitFinException {
        SwitchSiteDataSourceController dsc = SwitchSiteDataSourceController.getInstance();
        dsc.terminate(args);
    }

}

/*
 * $Log: SwitchSiteDataSourceControllerInitFin.java,v $
 * Revision 1.1  2017/06/14 04:42:10  y-tuchiya
 * III-V1-5-1 サイト切替切戻機能 コメント反映(ログ、ダイアログは除く)
 *
 */
