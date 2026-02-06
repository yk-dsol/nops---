package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.datareflect;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractInsertDAO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.common.DoubleXferuaNoTargetUtil;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 情報転送装置Enの情報転送装置UAの更新処理です。</p>
 * <p>[詳 細] 情報転送装置UAが重複している場合に99に更新します。
 *            実際には履歴化の関係上INSERTします。(最終的には情報転送装置UA = 99 のレコードは削除)</p>
 * <p>[備 考] データ作成により、情報転送装置UAを入れ替える場合があります。
 *            その場合、RE単位で肩たたきが行われる為、一時的にセンタ接続装置以下に重複した
 *            情報転送装置UAが存在します。その場合、業務側がどちらの情報転送装置を取得するのか
 *            判断がつかなくなる為、他方を情報転送装置UAを99にします。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 */
public final class DoubleXferuaNoInsertDAO extends AbstractInsertDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DoubleXferuaNoInsertDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "情報転送装置UA一時退避(追加)機能";

    /**
     * ヒント句です。
     */
    private static final String HINT =
        DBUtil.createInsHint("", "DoubleXferuaNoInsertDAO");

    /**
     * 追加用SQL文です。
     */
    private static final String SQL =
        "INSERT "
        + HINT + " "
        + "INTO "
        +     "E_XFER ( "
        +         "A_XFER_RID, "
        +         "A_CENTER_DIV_ID, "
        +         "A_XFERUA_NO, "
        +         "A_XFER_ID, "
        +         "A_BILL_ID, "
        +         "A_FLOOR_CD, "
        +         "A_XFER_CNM, "
        +         "A_XFER_KNM, "
        +         "A_GOKI, "
        +         "A_RESBT_CD, "
        +         "A_TAIOUBUNRUI_CD, "
        +         "A_KIKI_CD, "
        +         "A_SISNKAI_CD, "
        +         "A_SISNJGHB_CD, "
        +         "A_SISNJGBU_CD, "
        +         "A_SISNJGSH_CD, "
        +         "A_OBLINE_FLG, "
        +         "A_SETUBI_ID, "
        +         "A_GENYOU_FLG, "
        +         "A_YUKO_FROM_DT, "
        +         "A_YUKO_END_DT, "
        +         "A_DATA_TIMESTANP, "
        +         "A_REC_TIMESTAMP, "
        +         "A_REC_UPDATE_ID "
        +         ") "
        +         "SELECT "
        +             "A_XFER_RID_SEQ.NEXTVAL, "
        +             "A_CENTER_DIV_ID, "
        +             DoubleXferuaNoTargetUtil.TEMP_XFERUA_NO + ", "
        +             "A_XFER_ID, "
        +             "A_BILL_ID, "
        +             "A_FLOOR_CD, "
        +             "A_XFER_CNM, "
        +             "A_XFER_KNM, "
        +             "A_GOKI, "
        +             "A_RESBT_CD, "
        +             "A_TAIOUBUNRUI_CD, "
        +             "A_KIKI_CD, "
        +             "A_SISNKAI_CD, "
        +             "A_SISNJGHB_CD, "
        +             "A_SISNJGBU_CD, "
        +             "A_SISNJGSH_CD, "
        +             "A_OBLINE_FLG, "
        +             "A_SETUBI_ID, "
        +             "A_GENYOU_FLG, "
        +             "A_YUKO_FROM_DT, "
        +             "A_YUKO_END_DT, "
        +             "A_DATA_TIMESTANP, "
        +             "SYSDATE, "
        +             "'" + FunctionConstants.DATA_REFLECT_ID  + "' "
        +         "FROM "
        +             "E_XFER "
        +         "WHERE "
        +             "ROWID IN ( "
        +                 DoubleXferuaNoTargetUtil.getSQL()
        +             ") ";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザ ID
     */
    public DoubleXferuaNoInsertDAO(String userId) {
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
        int index = 0;
        DoubleXferuaNoTargetUtil.setParameter(ps, index, bo);
        return ps;
    }
}

/*
 * $Log: DoubleXferuaNoInsertDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
