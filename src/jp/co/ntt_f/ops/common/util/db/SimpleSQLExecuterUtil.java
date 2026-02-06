package jp.co.ntt_f.ops.common.util.db;

import java.math.BigDecimal;
import jp.co.ntt_f.ops.base.util.db.InsertClause;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;


/**
 * <p>[概 要] 列値がNULLなら論理的NULL値に変換します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉
 */
public final class SimpleSQLExecuterUtil {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SimpleSQLExecuterUtil.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private SimpleSQLExecuterUtil() {
    }

    /**
     * <p>[概 要] 列値がNULLならint型の論理的NULL値にします。</p>
     * <p>[詳 細] 列値がNULL以外ならint型に変換して返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param val SimpleSQLExecuterで取得したオブジェクト
     * @return 列値。値が SQL NULL の場合、返される値は NULL
     */
    public static int getIntNull(Object val) {
        if (val == null) {
            return NullValueConstants.INT_NULL;
        } else {
            return ((BigDecimal) val).intValue();
        }
    }

    /**
     * <p>[概 要] 列値がNULLならlong型の論理的NULL値にします。</p>
     * <p>[詳 細] 列値がNULL以外ならlong型に変換して返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param val SimpleSQLExecuterで取得したオブジェクト
     * @return 列値。値が SQL NULL の場合、返される値は NULL
     */
    public static long getLongNull(Object val) {
        if (val == null) {
            return NullValueConstants.LONG_NULL;
        } else {
            return ((BigDecimal) val).longValue();
        }
    }

    /**
     * <p>[概 要] 列値がNULLならshort型の論理的NULL値にします。</p>
     * <p>[詳 細] 列値がNULL以外ならshort型に変換して返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param val SimpleSQLExecuterで取得したオブジェクト
     * @return 列値。値が SQL NULL の場合、返される値は NULL
     */
    public static long getShortNull(Object val) {
        if (val == null) {
            return NullValueConstants.SHORT_NULL;
        } else {
            return ((BigDecimal) val).shortValue();
        }
    }

    /**
     * <p>[概 要] 設定する値が論理的NULL値ならばDBにNULLを登録します。</p>
     * <p>[詳 細] 設定する値が論理的NULL値以外ならばそのまま登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param insert INSERT文
     * @param columnName 列名
     * @param val 設定する値
     */
    public static void setIntNull(InsertClause insert, String columnName, int val) {
        if (val == NullValueConstants.INT_NULL) {
            insert.intColumn(columnName).setNull();
        } else {
            insert.intColumn(columnName).setValue(val);
        }
    }

    /**
     * <p>[概 要] 設定する値が論理的NULL値ならばDBにNULLを登録します。</p>
     * <p>[詳 細] 設定する値が論理的NULL値以外ならばそのまま登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param insert INSERT文
     * @param columnName 列名
     * @param val 設定する値
     */
    public static void setLongNull(InsertClause insert, String columnName, long val) {
        if (val == NullValueConstants.LONG_NULL) {
            insert.longColumn(columnName).setNull();
        } else {
            insert.longColumn(columnName).setValue(val);
        }
    }

    /**
     * <p>[概 要] 設定する値が論理的NULL値ならばDBにNULLを登録します。</p>
     * <p>[詳 細] 設定する値が論理的NULL値以外ならばそのまま登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param insert INSERT文
     * @param columnName 列名
     * @param val 設定する値
     */
    public static void setShortNull(InsertClause insert, String columnName, short val) {
        if (val == NullValueConstants.SHORT_NULL) {
            insert.shortColumn(columnName).setNull();
        } else {
            insert.shortColumn(columnName).setValue(val);
        }
    }

    /**
     * <p>[概 要] 設定する値が論理的NULL値ならばDBにNULLを入れて更新します。</p>
     * <p>[詳 細] 設定する値が論理的NULL値以外ならばそのまま更新します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param update UPDATE文
     * @param columnName 列名
     * @param val 設定する値
     */
    public static void setIntNull(UpdateClause update, String columnName, int val) {
        if (val == NullValueConstants.INT_NULL) {
            update.intColumn(columnName).setNull();
        } else {
            update.intColumn(columnName).setValue(val);
        }
    }

    /**
     * <p>[概 要] 設定する値が論理的NULL値ならばDBにNULLを入れて更新します。</p>
     * <p>[詳 細] 設定する値が論理的NULL値以外ならばそのまま更新します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param update UPDATE文
     * @param columnName 列名
     * @param val 設定する値
     */
    public static void setLongNull(UpdateClause update, String columnName, long val) {
        if (val == NullValueConstants.LONG_NULL) {
            update.longColumn(columnName).setNull();
        } else {
            update.longColumn(columnName).setValue(val);
        }
    }

    /**
     * <p>[概 要] 設定する値が論理的NULL値ならばDBにNULLを入れて更新します。</p>
     * <p>[詳 細] 設定する値が論理的NULL値以外ならばそのまま更新します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param update UPDATE文
     * @param columnName 列名
     * @param val 設定する値
     */
    public static void setShortNull(UpdateClause update, String columnName, short val) {
        if (val == NullValueConstants.SHORT_NULL) {
            update.shortColumn(columnName).setNull();
        } else {
            update.shortColumn(columnName).setValue(val);
        }
    }
}
/*
 * $Log: SimpleSQLExecuterUtil.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
