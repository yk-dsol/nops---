package jp.co.ntt_f.ops.common.bizcomponent.monitorcooperdat;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] サービスセンタ情報取得用BOです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 平野 学
 */
public class SComServcntDataBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComServcntDataBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 東西OPC識別CDです。
     */
    private int opssbtCd = NullValueConstants.INT_NULL;

    /**
     * ブロック支店CDです。
     */
    private int sitenCd = NullValueConstants.INT_NULL;

    /**
     * 県域支店CDです。
     */
    private int eigyoCd = NullValueConstants.INT_NULL;

    /**
     * 業拡用組織フラグです。
     */
    private int gykFlg = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] 業拡用組織フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 業拡用組織フラグ
     */
    public int getGykFlg() {
        return gykFlg;
    }

    /**
     * <p>[概 要] 業拡用組織フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGykFlg 業拡用組織フラグ
     */
    public void setGykFlg(int newGykFlg) {
        gykFlg = newGykFlg;
    }

    /**
     * 検索結果を保持するArrayListです。
     */
    private ArrayList result = null;

    /**
     * 検索結果用ArrayList内のマップから県域支店コードを取得するためのキーです。
     */
    public static final String EIGYO_CD = "EIGYO_CD";

    /**
     * 検索結果用ArrayList内のマップからサービスセンタコードを取得するためのキーです。
     */
    public static final String SC_CODE = "SC_CODE";

    /**
     * 検索結果用ArrayList内のマップからサービスセンタ名称を取得するためのキーです。
     */
    public static final String SC_NAME = "SC_NAME";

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
     * @return 検索結果のMapを格納したList
     */
    public List getResult() {
        return result;
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private SComServcntDataBO() {
        super();
    }

    /**
     * <p>[概 要] コピーコンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 対象の電文
     */
    public SComServcntDataBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
        result = new ArrayList();
    }

    /**
     * <p>[概 要] 東西OPC識別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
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
     * <p>[概 要] ブロック支店CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店CD
     */
    public int getSitenCd() {
        return sitenCd;
    }

    /**
     * <p>[概 要] ブロック支店CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenCd ブロック支店CD
     */
    public void setSitenCd(int newSitenCd) {
        sitenCd = newSitenCd;
    }

    /**
     * <p>[概 要] 県域支店CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店CD
     */
    public int getEigyoCd() {
        return eigyoCd;
    }

    /**
     * <p>[概 要] 県域支店CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoCd 県域支店CD
     */
    public void setEigyoCd(int newEigyoCd) {
        eigyoCd = newEigyoCd;
    }

    /**
     * <p>[概 要] サービスセンタCDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param index 行インデックス
     * @return サービスセンタCD
     */
    public int getScCd(int index) {
        HashMap row = (HashMap) result.get(index);
        Integer scCd = (Integer) row.get(SC_CODE);
        return scCd.intValue();
    }

    /**
     * <p>[概 要] サービスセンタ名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param index 行インデックス
     * @return サービスセンタ名称
     */
    public String getScNm(int index) {
        HashMap row = (HashMap) result.get(index);
        String scNm = (String) row.get(SC_NAME);
        return scNm;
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
        sb.append(", sitenCd = ");
        sb.append(sitenCd);
        sb.append(", eigyoCd = ");
        sb.append(eigyoCd);
        sb.append(", gykFlg = ");
        sb.append(gykFlg);

        return sb.toString();

    }
}

/*
 * $Log: SComServcntDataBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
