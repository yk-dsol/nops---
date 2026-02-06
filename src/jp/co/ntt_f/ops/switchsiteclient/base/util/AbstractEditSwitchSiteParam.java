package jp.co.ntt_f.ops.switchsiteclient.base.util;

import jp.co.ntt_f.ops.switchsiteclient.base.log.LogHelperWrapper;
import jp.co.nttcom.parts.string.ComwarePrimitiveCheckException;
import jp.co.nttcom.parts.string.PrimitiveChecker;
import jp.co.nttcom.raspberry.services.control.ComwareAppInitFinException;

import java.util.HashMap;
import java.util.Hashtable;

/**
 * <p>[概 要] サイト切替のパラメータ取得の抽象クラスです。</p>
 * <p>[詳 細] サイト切替切戻の各処理のテンプレート処理を行う。<br>
 *            initializeメソッド実行時に以下の順に処理を実行します。<br>
 *            １．パラメータ取得 【実装必須】<br>
 *            サブクラスにおいて業務ロジックは実装必須す。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2017/06/02 III-V1-5-1 新規。</p>
 * <p>Copyright(c) 2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.3 $</p>
 * @author 2017/06/02 土屋 裕児
 */
public abstract class AbstractEditSwitchSiteParam implements ISwitchSiteParam {
    
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractEditSwitchSiteParam.java,v 1.3 2017/06/29 09:00:38 y-tuchiya Exp $";
    
    /**
     * パラメータを実行するサーバ単位でまとめたマップ
     */
    protected static HashMap paramMap = new HashMap();
    
    /**
     * ログ出力用インスタンス
     */
    protected final LogHelperWrapper logHelper = new LogHelperWrapper();

    /**
     * <p>[概 要] コンストラクタ。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/01 III-V1-5-1 新規</p>
     */
    public AbstractEditSwitchSiteParam() {
    }
    
    /**
     * <p>[概 要] パラメータを取得処理(テンプレート処理)を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     * @param args 初期処理に必要なパラメータを格納したマップ
     * @throws ComwareAppInitFinException パラメータ値が不正な場合
     */
    public void initialize(Hashtable args) throws ComwareAppInitFinException {
        editParam(args);
    }
    
    /**
     * <p>[概 要] パラメータ取得の抽象メソッド。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] サブクラスにて実装してください。</p>.
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     * @param args 初期処理に必要なパラメータを格納したマップ
     * @throws ComwareAppInitFinException パラメータ値が不正な場合
     */
    abstract protected void editParam (Hashtable args)  throws ComwareAppInitFinException;
    
    /**
     * <p>[概 要] 文字列パラメータの妥当性を検証します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] isRequiredParameter が false の場合はパラメータ値が null、<br>
     *           または空文字列であっても不正なパラメータ値とはなりません。</p>
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     * @param paramName パラメータ名
     * @param paramValue パラメータ値
     * @param isRequiredParameter 必須パラメータなら true、そうでなければ false
     * @throws ComwareAppInitFinException パラメータ値が不正な場合
     */
    protected void checkString(String paramName, String paramValue,
            boolean isRequiredParameter) throws ComwareAppInitFinException {
        if (!isRequiredParameter) {
            if ((paramValue == null) || (paramValue.length() == 0)) {
                return;
            }
        }
        try {
            PrimitiveChecker.checkString(paramValue, 1, Integer.MAX_VALUE);
        } catch (ComwarePrimitiveCheckException checkEx) {
            throw new ComwareAppInitFinException(checkEx,
                    "parameter error : " + paramName);
        }
    }

    /**
     * <p>[概 要] パラメータのマップを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>.
     * <p>[履 歴] 2017/06/02 III-V1-5-1 新規</p>
     * @return pramMap パラメータを実行するサーバ単位でまとめたマップ
     */
    public static HashMap getParamMap() {
        return paramMap;
    }
}
