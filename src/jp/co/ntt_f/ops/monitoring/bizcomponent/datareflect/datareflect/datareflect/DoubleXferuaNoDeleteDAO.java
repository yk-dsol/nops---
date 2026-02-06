package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.datareflect;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
// CWK2-0147MA 削除行
//import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractDeleteDAO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.common.DoubleXferuaNoTargetUtil;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 情報転送装置Enの情報転送装置UAの更新処理です。</p>
 * <p>[詳 細] 不要になった情報転送装置Enの情報転送装置UA = 99 のレコードを削除します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/09/08 CWK2-0147 MA 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 * @author 2006/09/08 津崎 真一 CWK2-0147 MA 故障対応
 */
public final class DoubleXferuaNoDeleteDAO extends AbstractDeleteDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DoubleXferuaNoDeleteDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "情報転送装置UA一時退避(削除)機能";

    /**
     * ヒント句です。
     */
    private static final String HINT =
        DBUtil.createDelHint("", "DoubleXferuaNoDeleteDAO");

    /**
     * 削除用SQL文です。
     */
    private static final String SQL =
        "DELETE "
        + HINT + " "
        + "FROM "
        +     "E_XFER "
        + "WHERE "
        +     "A_XFER_ID = ? "
// CWK2-0147MA 削除開始
        //+     "AND "
        //+     "A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_OFF + " "
// CWK2-0147MA 削除終了
        +     "AND "
        +     "A_XFERUA_NO = " + DoubleXferuaNoTargetUtil.TEMP_XFERUA_NO;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザ ID
     */
    public DoubleXferuaNoDeleteDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] 実行する SQL を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL 実行する SQL
     */
    protected String createSql(IBusinessObject bo) {
        return SQL;
    }

    /**
     * <p>[概 要] SQL のパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
      */
    protected PreparedStatement setParameter(PreparedStatement ps,
                    IBusinessObject bo) throws SQLException {
        DataSakuseiBO reqBo = (DataSakuseiBO)bo;
        int index = 0;
        ps.setString(++index, reqBo.getDataSatblId());
        return ps;
    }
}

/*
 * $Log: DoubleXferuaNoDeleteDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
