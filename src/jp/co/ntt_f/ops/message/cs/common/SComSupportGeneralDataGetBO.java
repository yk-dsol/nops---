package jp.co.ntt_f.ops.message.cs.common;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] コンボボックスのデータソース取得用ビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 平野 学
 */
public class SComSupportGeneralDataGetBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComSupportGeneralDataGetBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 検索結果を保持するArrayListです。
     */
    ArrayList result = null;

    /**
     * 取得モードです。
     */
    private int mode = NullValueConstants.INT_NULL;

    /**
     * 検索結果からモードを取得するためのキーです。
     */
    public static final String KEY_MODE = "MODE";

    /**
     * 検索結果からコード値を取得するためのキーです。
     */
    public static final String KEY_CODE = "CODE";

    /**
     * 検索結果からコード値を取得するためのキーです。
     */
    public static final String KEY_VALUE = "NAME";

    /**
     * 東西OPC識別CDです。
     */
    private int opssbtCd = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private SComSupportGeneralDataGetBO() {
        super();
        result = new ArrayList();
    }

    /**
     * <p>[概 要] コピーコンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @param requestMessage
     *            対象の電文
     */
    public SComSupportGeneralDataGetBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
        result = new ArrayList();
    }

    /**
     * <p>[概 要] 取得モードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 取得モード
     */
    public int getMode() {
        return mode;
    }

    /**
     * <p>[概 要] 取得モードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMode 取得モード
     */
    public void setMode(int newMode) {
        mode = newMode;
    }

    /**
     * <p>[概 要] 検索結果１レコード分のMapを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] キーにはこのクラスの定数を使用してください。</p>
     * @param map 検索結果１レコード分のMap
     */
    public void addResult(Map map) {
        result.add(map);
    }

    /**
     * <p>[概 要] 検索結果のMapを格納したListを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 検索結果１レコード分のMap
     */
    public List getResult() {
        return result;
    }

    /**
     * <p>[概 要] 東西OPC識別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     *
     * @return 東西OPC識別CD
     */
    public int getOpssbtCd() {
        return opssbtCd;
    }

    /**
     * <p>[概 要] 東西OPC識別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpssbtCd 東西OPC識別CD
     */
    public void setOpssbtCd(int newOpssbtCd) {
        opssbtCd = newOpssbtCd;
    }

    /**
     * <p>[概 要] 行インデックスindexに格納されているkeyを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param index 行インデックス
     * @return String 文字列
     */
    public String getKey(int index) {
        String key = null;
        HashMap row = (HashMap) result.get(index);
        key = (String) row.get(KEY_CODE);
        return key;
    }

    /**
     * <p>[概 要] 行インデックスindexに格納されているvalueを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param index 行インデックス
     * @return String 文字列
     */
    public String getValue(int index) {
        String value = null;
        HashMap row = (HashMap) result.get(index);
        value = (String) row.get(KEY_VALUE);
        return value;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append(super.toString());
        sb.append(", opssbtCd = ");
        sb.append(opssbtCd);

        for (Iterator it = result.iterator(); it.hasNext();) {
            HashMap row = (HashMap) it.next();
            String key = (String) row.get(KEY_CODE);
            String val = (String) row.get(KEY_VALUE);
            if (key != null && val != null) {
               sb.append("\n\tkey=" + key + "\tval=" + val);
            }
        }

        return sb.toString();
    }
}

/*
 * $Log: SComSupportGeneralDataGetBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
