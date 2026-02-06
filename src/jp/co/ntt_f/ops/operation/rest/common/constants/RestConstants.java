package jp.co.ntt_f.ops.operation.rest.common.constants;

/**
 * <p>[概 要] RESTの定数クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, WebLogic 12.2.1</p>
 * <p>Copyright(c) 2021 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * 
 * @author 陳 ろ
 */
public class RestConstants {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * HTTPヘッダのMEDIA TYPEです。
     */
    public static final String MEDIA_TYPE_JSON_UTF8 = "application/json; charset=UTF-8";

    /**
     * HTTPヘッダのVERSION定義用キーです。
     */
    public static final String HEADER_VERSION_NAME = "X-version";

    /**
     * HTTPヘッダのVERSIONです。
     */
    public static final String HEADER_VERSION_V1 = "v1";

    /**
     * HTTPヘッダのVARY定義用キーです。
     */
    public static final String HEADER_VARY_NAME = "Vary";

    /**
     * HTTPヘッダのVARYです。
     */
    public static final String HEADER_VARY_ACCEPT_ENCODING = "Accept-Encoding";

    /**
     * JSONデータのMEDIA TYPE定義用キーです。
     */
    public static final String MEDIA_TYPE_KEY = "eclipselink.media-type";

    /**
     * JSONデータのROOT定義用キーです。
     */
    public static final String ROOT_ELEMENT_KEY = "eclipselink.json.include-root";

    /**
     * RESTログ出力用ドメイン名です。
     */
    public static final String REST_DOMAIN = "REST";
}

/*
 * $Log$
 */