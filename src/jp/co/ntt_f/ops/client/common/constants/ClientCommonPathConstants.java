package jp.co.ntt_f.ops.client.common.constants;

import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;

/**
 * <p>[概 要] 端末共通パスの定数定義クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] 不変 - このクラスはインスタンス化できません。
 *            また、このクラスに定義される定数も全て不変です。
 *            外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 西村 正英
 */
public final class ClientCommonPathConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ClientCommonPathConstants.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * システムプロパティ raspberry.home であることを示します。
     */
    private static final String RB_HOME = System.getProperty("raspberry.home");

    /**
     * 端末共通パスが「IE の実行ファイル」であることを示します。
     */
    public static final String IE_FILE_PATH = AdhocConfigMap.get(AdhocConfigMapKeys.IE_FILE_PATH);

    /**
     * 端末共通パスが「システムフォルダ」であることを示します。
     */
    public static final String SYSTEM_FOLDER_PATH = AdhocConfigMap.get(AdhocConfigMapKeys.SYSTEM_FOLDER_PATH);

    /**
     * 端末共通パスが「アプリケーションルートディレクトリ」であることを示します。
     */
    public static final String OPS_ROOT_PATH = RB_HOME + ClientUtil.FILE_SEPARATOR + "kshome";

    /**
     * 端末共通パスが「帳票 HTML 出力ディレクトリ」であることを示します。
     */
    public static final String HTML_PATH = OPS_ROOT_PATH + ClientUtil.FILE_SEPARATOR + "html";

    /**
     * 端末共通パスが「入力履歴ファイル出力ディレクトリ」であることを示します。
     */
    public static final String INH_PATH = OPS_ROOT_PATH + ClientUtil.FILE_SEPARATOR + "inh";

    /**
     * 端末共通パスが「帳票 XSLT 格納ディレクトリ」であることを示します。
     */
    public static final String XSLT_PATH = OPS_ROOT_PATH + ClientUtil.FILE_SEPARATOR + "xslt";

    /**
     * 端末共通パスが「クライアント設定ファイル格納ディレクトリ」であることを示します。
     */
    public static final String CONFIG_PATH = OPS_ROOT_PATH + ClientUtil.FILE_SEPARATOR + "config";

    /**
     * 端末共通パスが「アプリケーション設定ファイル格納ディレクトリ」であることを示します。
     */
    public static final String AP_CONFIG_PATH = OPS_ROOT_PATH + ClientUtil.FILE_SEPARATOR + "apconfig";

    /**
     * 端末共通パスが「激甚切替／切戻リソース格納ディレクトリ」であることを示します。
     */
    public static final String GEKIJIN_CONFIG_PATH = OPS_ROOT_PATH + ClientUtil.FILE_SEPARATOR + "gekijin";

    /**
     * 端末共通パスが「イメージディレクトリ」であることを示します。
     */
    public static final String IMAGE_PATH = OPS_ROOT_PATH + ClientUtil.FILE_SEPARATOR + "image";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 外部からのインスタンス化を禁止します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private ClientCommonPathConstants() {
    }
}

/*
 * $Log: ClientCommonPathConstants.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */