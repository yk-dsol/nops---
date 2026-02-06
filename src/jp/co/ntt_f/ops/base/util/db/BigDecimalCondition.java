package jp.co.ntt_f.ops.base.util.db;

import java.math.BigDecimal;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;

/**
 * <p>[概 要] WHERE 節作成補助クラスです。</p>
 * <p>[詳 細] 項目名、式、パラメータのリストに値を格納します。</p>
 *            BigDecimal 型の項目用です。
 *            select xxx from xxx where (格納情報)
 *            update xxx set xxx where (格納情報)</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 */
public final class BigDecimalCondition extends AbstractCondition {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BigDecimalCondition.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnList 項目名リスト
     * @param operatorList 式リスト
     * @param paramList パラメータリスト
     */
    BigDecimalCondition(ArrayList columnList, ArrayList operatorList, ArrayList paramList) {
        super(columnList, operatorList, paramList);
    }

    /**
     * <p>[概 要] preparedStatement にパラメータを設定します。</p>
     * <p>[詳 細] SimpleSQLExecuter より呼び出されます。</p>
     * <p>[備 考] 特にありません。</p>
     * @param preparedStatement PreparedStatement オブジェクト
     * @param index パラメータインデックス
     * @param parameter パラメータ値
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void setParameter(PreparedStatement preparedStatement
                            , int index
                            , Object parameter) throws SQLException {
        preparedStatement.setBigDecimal(index, ((BigDecimal)parameter));
    }

    /**
     * <p>[概 要] 「項目 BETWEEN xxx AND xxx 」で検索します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param param0 パラメータ値
     * @param param1 パラメータ値
     */
    public void between(BigDecimal param0, BigDecimal param1) {
        super.between();
        addParam(param0);
        addParam(param1);
    }

    /**
     * <p>[概 要] 「項目 IN (xxx, xxx, …) 」で検索します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param params パラメータ値
     */
    public void in(BigDecimal[] params) {
        super.in(params.length);
        for (int i = 0; i < params.length; i++) {
            addParam(params[i]);
        }
    }

    /**
     * <p>[概 要] 「項目 NOT IN (xxx, xxx, …) 」で検索します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param params パラメータ値
     */
    public void notIn(BigDecimal[] params) {
        super.notIn(params.length);
        for (int i = 0; i < params.length; i++) {
            addParam(params[i]);
        }
    }

    /**
     * <p>[概 要] 「項目 = xxx 」で検索します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param param パラメータ値
     */
    public void equal(BigDecimal param) {
        super.equal();
        addParam(param);
    }

    /**
     * <p>[概 要] 「項目 <> xxx 」で検索します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param param パラメータ値
     */
    public void notEqual(BigDecimal param) {
        super.notEqual();
        addParam(param);
    }

    /**
     * <p>[概 要] 「項目 < xxx 」で検索します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param param パラメータ値
     */
    public void lessThan(BigDecimal param) {
        super.lessThan();
        addParam(param);
    }

    /**
     * <p>[概 要] 「項目 > xxx 」で検索します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param param パラメータ値
     */
    public void greaterThan(BigDecimal param) {
        super.greaterThan();
        addParam(param);
    }

    /**
     * <p>[概 要] 「項目 <= xxx 」で検索します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param param パラメータ値
     */
    public void lessThanEqual(BigDecimal param) {
        super.lessThanEqual();
        addParam(param);
    }

    /**
     * <p>[概 要] 「項目 >= xxx 」で検索します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param param パラメータ値
     */
    public void greaterThanEqual(BigDecimal param) {
        super.greaterThanEqual();
        addParam(param);
    }

    /**
     * <p>[概 要] データ型をチェックします。</p>
     * <p>[詳 細] SimpleSQLExecuter より呼び出されます。
     *            引数に渡されたデータ型が許容されるかどうかを判定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param type java.sql.Types からの SQL の型
     * @return OK なら true 、エラーなら false
     */
    public boolean checkDataType(int type) {
        if (type == Types.DECIMAL) { return true; }
        return false;
    }
}

/*
 * $Log: BigDecimalCondition.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
