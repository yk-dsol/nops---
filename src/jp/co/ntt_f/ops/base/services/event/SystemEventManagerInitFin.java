package jp.co.ntt_f.ops.base.services.event;

import java.io.File;
import java.util.Hashtable;

import jp.co.nttcom.raspberry.services.control.ComwareAppInitFinException;
import jp.co.nttcom.raspberry.services.control.IRaspberryFinalizer;
import jp.co.nttcom.raspberry.services.control.IRaspberryInitializer;

/**
 * <p>[概 要] システムイベントマネージャの初期処理、および終了処理を実行します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <b>パラメータ</b>
 * <table border="1">
 *     <tr>
 *         <th>パラメータ名</th>
 *         <th>初期処理</th>
 *         <th>終了処理</th>
 *         <th>パラメータ内容</th>
 *     <tr>
 *         <td>CONFIG_FILE</td>
 *         <td width="10%" align="center">必須</td>
 *         <td width="10%" align="center">不要</td>
 *         <td>システムイベント機能の設定ファイルのファイル名です。
 *             パスを含める必要はないので注意して下さい。
 *         </td>
 *     </tr>
 * </table>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public final class SystemEventManagerInitFin
    implements IRaspberryInitializer, IRaspberryFinalizer
{

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SystemEventManagerInitFin.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 設定ファイルのパスをパラメータマップから取得するためのキーです。
     */
    private static final String CONFIG_PATH = "CONFIG_PATH";

    /**
     * 設定ファイルのファイル名をパラメータマップから取得するためのキーです。
     */
    private static final String CONFIG_FILE = "CONFIG_FILE";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SystemEventManagerInitFin() {
    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param args 初期処理に与えられるパラメータを格納した Hashtable
     * @throws ComwareAppInitFinException 初期処理に失敗した場合
     */
    public void initialize(Hashtable args) throws ComwareAppInitFinException {

        String configFile = (String)args.get(CONFIG_FILE);

        if ((configFile == null) || (configFile.length() == 0)) {
            throw new ComwareAppInitFinException(CONFIG_FILE + " is not omissible");
        }

        String configPath = (String)args.get(CONFIG_PATH);

        StringBuffer sb = new StringBuffer();

        sb.append(configPath);
        sb.append(File.separator);
        sb.append(configFile);

        String absoluteFile = new String(sb);

        SystemEventManager manager = SystemEventManager.getInstance();
        manager.initialize(absoluteFile);

    }

    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param args 終了処理に与えられるパラメータを格納した Hashtable
     * @throws ComwareAppInitFinException 終了処理に失敗した場合
     */
    public void terminate(Hashtable args) throws ComwareAppInitFinException {
    }

}

/*
 * $Log: SystemEventManagerInitFin.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
