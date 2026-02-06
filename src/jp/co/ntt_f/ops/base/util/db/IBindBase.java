package jp.co.ntt_f.ops.base.util.db;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 * <p>[概 要] バインド時にデータの型に依存する処理で使用されるインターフェースです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 */
public interface IBindBase {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IBindBase.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] preparedStatement にパラメータを設定します。</p>
     * <p>[詳 細] SimpleSQLExecuter より呼び出されます。</p>
     * <p>[備 考] 特にありません。</p>
     * @param preparedStatement PreparedStatement オブジェクト
     * @param index パラメータインデックス
     * @param parameter パラメータ値
     * @throws SQLException データベースアクセスエラーの場合
     */
    void setParameter(PreparedStatement preparedStatement
                            , int index
                            , Object parameter) throws SQLException;

    /**
     * <p>[概 要] データ型をチェックします。</p>
     * <p>[詳 細] SimpleSQLExecuter より呼び出されます。
     *            引数に渡されたデータ型が許容されるかどうかを判定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param type java.sql.Types からの SQL の型
     * @return OK なら true 、エラーなら false
     */
    boolean checkDataType(int type);

}

/*
 * $Log: IBindBase.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
