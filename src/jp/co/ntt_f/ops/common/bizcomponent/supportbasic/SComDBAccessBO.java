package jp.co.ntt_f.ops.common.bizcomponent.supportbasic;

import java.util.List;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;

/**
 * <p>[概 要] 汎用DBアクセス用BOです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 宋 万発
 */
public class SComDBAccessBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComDBAccessBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * SQLです。
     */
    private String sql;

    /**
     * カラムIDです。
     */
    private String[] col;

    /**
     * SQL置換パラメータです。
     */
    private Object[] par;

    /**
     * MAX件数です。
     */
    private int maxCount = 0;

    /**
     * 結果（件数）です。
     */
    private int resultCount;

    /**
     * 結果（データ）です。
     */
    private List resultList;

    /**
     * コンストラクタ。
     */
    public SComDBAccessBO() {
    }

    /**
     * <p>[概 要] コピーコンストラクタです。</p>
     * <p>[詳 細] 電文共通項目のみコピーします。
     *            また、発生時刻を設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage コピーの基になるメッセージ
     */
    public SComDBAccessBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] SQLを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return SQL
     */
    public String getSql() {
        return sql;
    }

    /**
     * <p>[概 要] SQLを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSql SQL
     */
    public void setSql(String newSql) {
        sql = newSql;
    }

    /**
     * <p>[概 要] カラムIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return カラムID
     */
    public String[] getCol() {
        return col;
    }

    /**
     * <p>[概 要] カラムIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCol カラムID
     */
    public void setCol(String[] newCol) {
        col = newCol;
    }

    /**
     * <p>[概 要] SQL置換パラメータを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return SQL置換パラメータ
     */
    public Object[] getPar() {
        return par;
    }

    /**
     * <p>[概 要] SQL置換パラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPar SQL置換パラメータ
     */
    public void setPar(Object[] newPar) {
        par = newPar;
    }

    /**
     * <p>[概 要] MAX件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return MAX件数
     */
    public int getMaxCount() {
        return maxCount;
    }

    /**
     * <p>[概 要] MAX件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMaxCount MAX件数
     */
    public void setMaxCount(int newMaxCount) {
        maxCount = newMaxCount;
    }

    /**
     * <p>[概 要] 結果（件数）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 結果（件数）
     */
    public int getResultCount() {
        return resultCount;
    }

    /**
     * <p>[概 要] 結果（件数）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResultCount 結果（件数）
     */
    public void setResultCount(int newResultCount) {
        resultCount = newResultCount;
    }

    /**
     * <p>[概 要] 結果（データ）を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 結果（データ）
     */
    public List getResultList() {
        return resultList;
    }

    /**
     * <p>[概 要] 結果（データ）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResultList 結果（データ）
     */
    public void setResultList(List newResultList) {
        resultList = newResultList;
    }

}

/*
 * $Log: SComDBAccessBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
