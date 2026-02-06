package jp.co.ntt_f.ops.common.bizcomponent.monitorcooperdat;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] ブロック支店情報取得用BOです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 平野 学
 */
public class SComBlockDataBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComBlockDataBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 東西OPC識別CDです。
     */
    private int opssbtCd = NullValueConstants.INT_NULL;

    /**
     * ブロック支店CDです。
     */
    private int sitenCd = NullValueConstants.INT_NULL;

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
        opssbtCd = newGykFlg;
    }

    /**
     * 検索結果を保持するArrayListです。
     */
    private ArrayList result = null;

    /**
     * 検索結果用ArrayList内のマップから現用フラグを取得するためのキーです。（2005/5/21 宋）
     */
    public static final String GENYOU_FLG = "GENYOU_FLG";

    /**
     * 検索結果用ArrayList内のマップからブロック支店コードを取得するためのキーです。
     */
    public static final String SHITEN_CODE = "SHITEN_CODE";

    /**
     * 検索結果用ArrayList内のマップから東西ＯＰＣ識別ＣＤを取得するためのキーです。
     */
    public static final String OPSSBT_CD = "OPSSBT_CD";

    /**
     * 検索結果用ArrayList内のマップからブロック支店名称を取得するためのキーです。
     */
    public static final String SHITEN_NAME = "SHITEN_NAME";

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
    private SComBlockDataBO() {
        super();
    }

    /**
     * <p>[概 要] コピーコンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 対象の電文
     */
    public SComBlockDataBO(AbstractCsMessage requestMessage) {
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
     * @param index 行インデックス
     * @return int ブロック支店CD
     */
    public int getSitenCd(int index) {
        HashMap row = (HashMap) result.get(index);
        Integer shitenCd = (Integer) row.get(SHITEN_CODE);
        return shitenCd.intValue();
    }

    /**
     * <p>[概 要] 現用フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param index 行インデックス
     * @return int 現用フラグ
     */
    public int getGenyouFlg(int index) {
        HashMap row = (HashMap) result.get(index);
        Integer genyouFlg = (Integer) row.get(GENYOU_FLG);
        return genyouFlg.intValue();
    }

    /**
     * <p>[概 要] 東西OPC識別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param index 行インデックス
     * @return int 東西OPC識別CD
     */
    public int getOpssbtCd(int index) {
        HashMap row = (HashMap) result.get(index);
        Integer opsSbtCd = (Integer) row.get(OPSSBT_CD);
        return opsSbtCd.intValue();
    }

    /**
     * <p>[概 要] ブロック支店名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param index 行インデックス
     * @return ブロック支店名称
     */
    public String getSitenNm(int index) {
        HashMap row = (HashMap) result.get(index);
        String sitenNm = (String) row.get(SHITEN_NAME);
        return sitenNm;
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
        sb.append(", sitenCd = ");
        sb.append(sitenCd);
        sb.append(", gykFlg = ");
        sb.append(gykFlg);

        return sb.toString();

    }
}

/*
 * $Log: SComBlockDataBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
