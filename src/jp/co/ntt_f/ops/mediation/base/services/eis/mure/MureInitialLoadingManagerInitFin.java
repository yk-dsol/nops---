package jp.co.ntt_f.ops.mediation.base.services.eis.mure;

import java.io.File;
import java.util.Hashtable;

import jp.co.nttcom.parts.string.ComwarePrimitiveCheckException;
import jp.co.nttcom.parts.string.PrimitiveChecker;
import jp.co.nttcom.raspberry.services.control.ComwareAppInitFinException;
import jp.co.nttcom.raspberry.services.control.IRaspberryFinalizer;
import jp.co.nttcom.raspberry.services.control.IRaspberryInitializer;

/**
 * <p>[概 要] MureInitialLoadingManager の初期処理、および終了処理を定義します。</p>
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
 *         <td>MureInitialLoadingManager の設定ファイルのファイル名です。
 *             パスを含める必要はないので注意して下さい。
 *         </td>
 *     </tr>
 * </table>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] CWK2-0004SP 対応により追加。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/03/06 重井 真 初版
 */
public final class MureInitialLoadingManagerInitFin
    implements IRaspberryInitializer, IRaspberryFinalizer
{

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MureInitialLoadingManagerInitFin.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 設定ファイルのファイル名をパラメータマップから取得するためのキーです。
     */
    private static final String CONFIG_FILE = "CONFIG_FILE";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MureInitialLoadingManagerInitFin() {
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

        try {
            // 設定ファイル名が指定されていることを確認する
            PrimitiveChecker.checkString(configFile, 1, Integer.MAX_VALUE);
        } catch (ComwarePrimitiveCheckException checkEx) {
            throw new ComwareAppInitFinException(checkEx, checkEx.getMessage());
        }

        String configPath = (String)args.get(IRaspberryInitializer.CONFIG_PATH_KEY);

        StringBuffer sb = new StringBuffer();

        sb.append(configPath);
        sb.append(File.separator);
        sb.append(configFile);

        String fileName = new String(sb);

        MureInitialLoadingManager manager = MureInitialLoadingManager.getInstance();
        manager.initialize(fileName);

    }

    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param args 終了処理に与えられるパラメータを格納した Hashtable
     * @throws ComwareAppInitFinException 終了処理に失敗した場合
     */
    public void terminate(Hashtable args) throws ComwareAppInitFinException {

        MureInitialLoadingManager manager = MureInitialLoadingManager.getInstance();
        manager.terminate();

    }

}

/*
 * $Log: MureInitialLoadingManagerInitFin.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
